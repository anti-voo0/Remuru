package androidx.camera.core.impl;

import androidx.camera.core.impl.k2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: StateObservable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e3<T> implements k2<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f4488g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<Object> f4490b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4489a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f4491c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f4492d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final Map<k2.a<? super T>, b<T>> f4493e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final CopyOnWriteArraySet<b<T>> f4494f = new CopyOnWriteArraySet<>();

    /* JADX INFO: compiled from: StateObservable.java */
    @r5.c
    static abstract class a {
        a() {
        }

        @androidx.annotation.o0
        static a b(@androidx.annotation.o0 Throwable th) {
            return new n(th);
        }

        @androidx.annotation.o0
        public abstract Throwable a();
    }

    /* JADX INFO: compiled from: StateObservable.java */
    private static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Object f4495h = new Object();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f4496i = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f4497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k2.a<? super T> f4498b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicReference<Object> f4500d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f4499c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f4501e = f4495h;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private int f4502f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private boolean f4503g = false;

        b(@androidx.annotation.o0 AtomicReference<Object> atomicReference, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 k2.a<? super T> aVar) {
            this.f4500d = atomicReference;
            this.f4497a = executor;
            this.f4498b = aVar;
        }

        void a() {
            this.f4499c.set(false);
        }

        void b(int i10) {
            synchronized (this) {
                try {
                    if (this.f4499c.get()) {
                        if (i10 <= this.f4502f) {
                            return;
                        }
                        this.f4502f = i10;
                        if (this.f4503g) {
                            return;
                        }
                        this.f4503g = true;
                        try {
                            this.f4497a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f4503g = false;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f4499c.get()) {
                        this.f4503g = false;
                        return;
                    }
                    Object obj = this.f4500d.get();
                    int i10 = this.f4502f;
                    while (true) {
                        if (!Objects.equals(this.f4501e, obj)) {
                            this.f4501e = obj;
                            if (obj instanceof a) {
                                this.f4498b.onError(((a) obj).a());
                            } else {
                                this.f4498b.a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f4502f || !this.f4499c.get()) {
                                    break;
                                }
                                obj = this.f4500d.get();
                                i10 = this.f4502f;
                            } finally {
                            }
                        }
                    }
                    this.f4503g = false;
                } finally {
                }
            }
        }
    }

    e3(@androidx.annotation.q0 Object obj, boolean z10) {
        if (!z10) {
            this.f4490b = new AtomicReference<>(obj);
        } else {
            androidx.core.util.t.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f4490b = new AtomicReference<>(new n((Throwable) obj));
        }
    }

    @androidx.annotation.b0("mLock")
    private void d(@androidx.annotation.o0 k2.a<? super T> aVar) {
        b<T> bVarRemove = this.f4493e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.a();
            this.f4494f.remove(bVarRemove);
        }
    }

    private void h(@androidx.annotation.q0 Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f4489a) {
            try {
                if (Objects.equals(this.f4490b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f4491c + 1;
                this.f4491c = i11;
                if (this.f4492d) {
                    return;
                }
                this.f4492d = true;
                Iterator<b<T>> it2 = this.f4494f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().b(i11);
                    } else {
                        synchronized (this.f4489a) {
                            try {
                                if (this.f4491c == i11) {
                                    this.f4492d = false;
                                    return;
                                } else {
                                    it = this.f4494f.iterator();
                                    i10 = this.f4491c;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.k2
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<T> a() {
        Object obj = this.f4490b.get();
        return obj instanceof a ? androidx.camera.core.impl.utils.futures.n.n(((a) obj).a()) : androidx.camera.core.impl.utils.futures.n.p(obj);
    }

    @Override // androidx.camera.core.impl.k2
    public void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 k2.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f4489a) {
            d(aVar);
            bVar = new b<>(this.f4490b, executor, aVar);
            this.f4493e.put(aVar, bVar);
            this.f4494f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // androidx.camera.core.impl.k2
    public void c(@androidx.annotation.o0 k2.a<? super T> aVar) {
        synchronized (this.f4489a) {
            d(aVar);
        }
    }

    public void e() {
        synchronized (this.f4489a) {
            try {
                Iterator it = new HashSet(this.f4493e.keySet()).iterator();
                while (it.hasNext()) {
                    d((k2.a) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void f(@androidx.annotation.q0 T t10) {
        h(t10);
    }

    void g(@androidx.annotation.o0 Throwable th) {
        h(new n(th));
    }
}