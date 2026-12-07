package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.impl.e2;
import androidx.camera.core.impl.k2;
import androidx.concurrent.futures.d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: LiveDataObservable.java */
/* JADX INFO: loaded from: classes.dex */
public final class e2<T> implements k2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.lifecycle.b1<b<T>> f4481a = new androidx.lifecycle.b1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mObservers")
    private final Map<k2.a<? super T>, a<T>> f4482b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveDataObservable.java */
    static final class a<T> implements androidx.lifecycle.c1<b<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f4483a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k2.a<? super T> f4484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f4485c;

        a(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 k2.a<? super T> aVar) {
            this.f4485c = executor;
            this.f4484b = aVar;
        }

        public static void a(a aVar, b bVar) {
            if (aVar.f4483a.get()) {
                if (bVar.a()) {
                    aVar.f4484b.a((Object) bVar.e());
                } else {
                    bVar.d().getClass();
                    aVar.f4484b.onError(bVar.d());
                }
            }
        }

        void b() {
            this.f4483a.set(false);
        }

        @Override // androidx.lifecycle.c1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(@androidx.annotation.o0 final b<T> bVar) {
            this.f4485c.execute(new Runnable() { // from class: androidx.camera.core.impl.d2
                @Override // java.lang.Runnable
                public final void run() {
                    e2.a.a(this.f4473a, bVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: LiveDataObservable.java */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final T f4486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private final Throwable f4487b;

        private b(@androidx.annotation.q0 T t10, @androidx.annotation.q0 Throwable th) {
            this.f4486a = t10;
            this.f4487b = th;
        }

        static <T> b<T> b(@androidx.annotation.o0 Throwable th) {
            th.getClass();
            return new b<>(null, th);
        }

        static <T> b<T> c(@androidx.annotation.q0 T t10) {
            return new b<>(t10, null);
        }

        public boolean a() {
            return this.f4487b == null;
        }

        @androidx.annotation.q0
        public Throwable d() {
            return this.f4487b;
        }

        @androidx.annotation.q0
        public T e() {
            if (a()) {
                return this.f4486a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        @androidx.annotation.o0
        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[Result: <");
            if (a()) {
                str = "Value: " + this.f4486a;
            } else {
                str = "Error: " + this.f4487b;
            }
            return android.support.v4.media.c.a(sb2, str, ">]");
        }
    }

    public static /* synthetic */ Object d(final e2 e2Var, final d.a aVar) {
        e2Var.getClass();
        androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.impl.b2
            @Override // java.lang.Runnable
            public final void run() {
                e2.f(this.f4461a, aVar);
            }
        });
        return e2Var + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    public static void f(e2 e2Var, d.a aVar) {
        b<T> bVarF = e2Var.f4481a.f();
        if (bVarF == null) {
            aVar.f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (bVarF.a()) {
            aVar.c(bVarF.e());
        } else {
            bVarF.d().getClass();
            aVar.f(bVarF.d());
        }
    }

    public static /* synthetic */ void g(e2 e2Var, a aVar, a aVar2) {
        if (aVar != null) {
            e2Var.f4481a.p(aVar);
        }
        e2Var.f4481a.l(aVar2);
    }

    @Override // androidx.camera.core.impl.k2
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<T> a() {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.c2
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return e2.d(this.f4466a, aVar);
            }
        });
    }

    @Override // androidx.camera.core.impl.k2
    public void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 k2.a<? super T> aVar) {
        synchronized (this.f4482b) {
            try {
                final a<T> aVar2 = this.f4482b.get(aVar);
                if (aVar2 != null) {
                    aVar2.b();
                }
                final a<T> aVar3 = new a<>(executor, aVar);
                this.f4482b.put(aVar, aVar3);
                androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.impl.a2
                    @Override // java.lang.Runnable
                    public final void run() {
                        e2.g(this.f4449a, aVar2, aVar3);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.k2
    public void c(@androidx.annotation.o0 k2.a<? super T> aVar) {
        synchronized (this.f4482b) {
            try {
                final a<T> aVarRemove = this.f4482b.remove(aVar);
                if (aVarRemove != null) {
                    aVarRemove.b();
                    androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.impl.z1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4961a.f4481a.p(aVarRemove);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public androidx.lifecycle.v0<b<T>> h() {
        return this.f4481a;
    }

    public void i(@androidx.annotation.o0 Throwable th) {
        this.f4481a.o(b.b(th));
    }

    public void j(@androidx.annotation.q0 T t10) {
        this.f4481a.o(b.c(t10));
    }
}