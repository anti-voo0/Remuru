package io.reactivex.processors;

import androidx.compose.animation.core.a2;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.k;
import io.reactivex.internal.util.q;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: BehaviorProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends c<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final Object[] f103462h = new Object[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final a[] f103463i = new a[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final a[] f103464j = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ReadWriteLock f103466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Lock f103467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Lock f103468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicReference<Object> f103469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicReference<Throwable> f103470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f103471g;

    /* JADX INFO: compiled from: BehaviorProcessor.java */
    static final class a<T> extends AtomicLong implements w, a.InterfaceC1138a<Object> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f103472i = 3293175281126227086L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f103473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f103474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f103475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f103476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.internal.util.a<Object> f103477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f103478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f103479g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f103480h;

        a(v<? super T> vVar, b<T> bVar) {
            this.f103473a = vVar;
            this.f103474b = bVar;
        }

        void a() {
            if (this.f103479g) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f103479g) {
                        return;
                    }
                    if (this.f103475c) {
                        return;
                    }
                    b<T> bVar = this.f103474b;
                    Lock lock = bVar.f103467c;
                    lock.lock();
                    this.f103480h = bVar.f103471g;
                    Object obj = bVar.f103469e.get();
                    lock.unlock();
                    this.f103476d = obj != null;
                    this.f103475c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b() {
            io.reactivex.internal.util.a<Object> aVar;
            while (!this.f103479g) {
                synchronized (this) {
                    try {
                        aVar = this.f103477e;
                        if (aVar == null) {
                            this.f103476d = false;
                            return;
                        }
                        this.f103477e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.d(this);
            }
        }

        void c(Object obj, long j10) {
            if (this.f103479g) {
                return;
            }
            if (!this.f103478f) {
                synchronized (this) {
                    try {
                        if (this.f103479g) {
                            return;
                        }
                        if (this.f103480h == j10) {
                            return;
                        }
                        if (this.f103476d) {
                            io.reactivex.internal.util.a<Object> aVar = this.f103477e;
                            if (aVar == null) {
                                aVar = new io.reactivex.internal.util.a<>(4);
                                this.f103477e = aVar;
                            }
                            aVar.c(obj);
                            return;
                        }
                        this.f103475c = true;
                        this.f103478f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f103479g) {
                return;
            }
            this.f103479g = true;
            this.f103474b.q(this);
        }

        public boolean d() {
            return get() == 0;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }

        @Override // io.reactivex.internal.util.a.InterfaceC1138a, qb.r
        public boolean test(Object obj) {
            if (this.f103479g) {
                return true;
            }
            if (q.l(obj)) {
                this.f103473a.onComplete();
                return true;
            }
            if (q.n(obj)) {
                this.f103473a.onError(q.i(obj));
                return true;
            }
            long j10 = get();
            if (j10 == 0) {
                cancel();
                this.f103473a.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
            this.f103473a.onNext(obj);
            if (j10 == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
    }

    b() {
        this.f103469e = new AtomicReference<>();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f103466b = reentrantReadWriteLock;
        this.f103467c = reentrantReadWriteLock.readLock();
        this.f103468d = reentrantReadWriteLock.writeLock();
        this.f103465a = new AtomicReference<>(f103463i);
        this.f103470f = new AtomicReference<>();
    }

    @pb.f
    @pb.d
    public static <T> b<T> j() {
        return new b<>();
    }

    @pb.f
    @pb.d
    public static <T> b<T> k(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultValue is null");
        return new b<>(t10);
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        Object obj = this.f103469e.get();
        if (q.n(obj)) {
            return q.i(obj);
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return q.l(this.f103469e.get());
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103465a.get().length != 0;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return q.n(this.f103469e.get());
    }

    boolean i(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103465a.get();
            if (aVarArr == f103464j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103465a, aVarArr, aVarArr2));
        return true;
    }

    @pb.g
    public T l() {
        T t10 = (T) this.f103469e.get();
        if (q.l(t10) || q.n(t10)) {
            return null;
        }
        return t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public Object[] m() {
        Object[] objArr = f103462h;
        Object[] objArrN = n(objArr);
        return objArrN == objArr ? new Object[0] : objArrN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public T[] n(T[] tArr) {
        Object obj = this.f103469e.get();
        if (obj == null || q.l(obj) || q.n(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = obj;
            return tArr2;
        }
        tArr[0] = obj;
        if (tArr.length != 1) {
            tArr[1] = 0;
        }
        return tArr;
    }

    public boolean o() {
        Object obj = this.f103469e.get();
        return (obj == null || q.l(obj) || q.n(obj)) ? false : true;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (a2.a(this.f103470f, null, k.f103352a)) {
            q qVar = q.COMPLETE;
            for (a<T> aVar : t(qVar)) {
                aVar.c(qVar, this.f103471g);
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!a2.a(this.f103470f, null, th)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        Object objG = q.g(th);
        for (a<T> aVar : t(objG)) {
            aVar.c(objG, this.f103471g);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103470f.get() != null) {
            return;
        }
        r(t10);
        for (a<T> aVar : this.f103465a.get()) {
            aVar.c(t10, this.f103471g);
        }
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103470f.get() != null) {
            wVar.cancel();
        } else {
            wVar.request(Long.MAX_VALUE);
        }
    }

    public boolean p(T t10) {
        if (t10 == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        a<T>[] aVarArr = this.f103465a.get();
        for (a<T> aVar : aVarArr) {
            if (aVar.d()) {
                return false;
            }
        }
        r(t10);
        for (a<T> aVar2 : aVarArr) {
            aVar2.c(t10, this.f103471g);
        }
        return true;
    }

    void q(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103465a.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f103463i;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103465a, aVarArr, aVarArr2));
    }

    void r(Object obj) {
        Lock lock = this.f103468d;
        lock.lock();
        this.f103471g++;
        this.f103469e.lazySet(obj);
        lock.unlock();
    }

    int s() {
        return this.f103465a.get().length;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        if (i(aVar)) {
            if (aVar.f103479g) {
                q(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = this.f103470f.get();
        if (th == k.f103352a) {
            vVar.onComplete();
        } else {
            vVar.onError(th);
        }
    }

    a<T>[] t(Object obj) {
        a<T>[] andSet = this.f103465a.get();
        a<T>[] aVarArr = f103464j;
        if (andSet != aVarArr && (andSet = this.f103465a.getAndSet(aVarArr)) != aVarArr) {
            r(obj);
        }
        return andSet;
    }

    b(T t10) {
        this();
        AtomicReference<Object> atomicReference = this.f103469e;
        io.reactivex.internal.functions.b.g(t10, "defaultValue is null");
        atomicReference.lazySet(t10);
    }
}