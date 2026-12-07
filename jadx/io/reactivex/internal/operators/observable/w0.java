package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w0<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<? extends U>> f102381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f102383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f102384e;

    /* JADX INFO: compiled from: ObservableFlatMap.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102385f = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f102386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U> f102387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f102388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile rb.o<U> f102389d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f102390e;

        a(b<T, U> bVar, long j10) {
            this.f102386a = j10;
            this.f102387b = bVar;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102388c = true;
            this.f102387b.d();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102387b.f102401h;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            b<T, U> bVar = this.f102387b;
            if (!bVar.f102396c) {
                bVar.c();
            }
            this.f102388c = true;
            this.f102387b.d();
        }

        @Override // io.reactivex.i0
        public void onNext(U u10) {
            if (this.f102390e == 0) {
                this.f102387b.i(u10, this);
            } else {
                this.f102387b.d();
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar) && (cVar instanceof rb.j)) {
                rb.j jVar = (rb.j) cVar;
                int iE = jVar.e(7);
                if (iE == 1) {
                    this.f102390e = iE;
                    this.f102389d = jVar;
                    this.f102388c = true;
                    this.f102387b.d();
                    return;
                }
                if (iE == 2) {
                    this.f102390e = iE;
                    this.f102389d = jVar;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableFlatMap.java */
    static final class b<T, U> extends AtomicInteger implements io.reactivex.disposables.c, io.reactivex.i0<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f102391q = -2117620485640801370L;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final a<?, ?>[] f102392r = new a[0];

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final a<?, ?>[] f102393s = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f102394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends U>> f102395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f102396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f102397d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f102398e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile rb.n<U> f102399f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102400g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.util.c f102401h = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102402i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference<a<?, ?>[]> f102403j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        io.reactivex.disposables.c f102404k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f102405l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f102406m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f102407n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Queue<io.reactivex.g0<? extends U>> f102408o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f102409p;

        b(io.reactivex.i0<? super U> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar, boolean z10, int i10, int i11) {
            this.f102394a = i0Var;
            this.f102395b = oVar;
            this.f102396c = z10;
            this.f102397d = i10;
            this.f102398e = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f102408o = new ArrayDeque(i10);
            }
            this.f102403j = new AtomicReference<>(f102392r);
        }

        boolean a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f102403j.get();
                if (aVarArr == f102393s) {
                    aVar.getClass();
                    io.reactivex.internal.disposables.d.a(aVar);
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!androidx.compose.animation.core.a2.a(this.f102403j, aVarArr, aVarArr2));
            return true;
        }

        boolean b() {
            if (this.f102402i) {
                return true;
            }
            Throwable th = this.f102401h.get();
            if (this.f102396c || th == null) {
                return false;
            }
            c();
            io.reactivex.internal.util.c cVar = this.f102401h;
            cVar.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f102394a.onError(thC);
            }
            return true;
        }

        boolean c() {
            a<?, ?>[] andSet;
            this.f102404k.dispose();
            a<?, ?>[] aVarArr = this.f102403j.get();
            a<?, ?>[] aVarArr2 = f102393s;
            if (aVarArr == aVarArr2 || (andSet = this.f102403j.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                io.reactivex.internal.disposables.d.a(aVar);
            }
            return true;
        }

        void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102402i) {
                return;
            }
            this.f102402i = true;
            if (c()) {
                io.reactivex.internal.util.c cVar = this.f102401h;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null || thC == io.reactivex.internal.util.k.f103352a) {
                    return;
                }
                io.reactivex.plugins.a.Y(thC);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0125 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0108 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0107 A[PHI: r4
          0x0107: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:76:0x00e6, B:88:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void e() {
            int size;
            U uPoll;
            boolean z10;
            io.reactivex.i0<? super U> i0Var = this.f102394a;
            int iAddAndGet = 1;
            while (!b()) {
                rb.n<U> nVar = this.f102399f;
                int i10 = 0;
                if (nVar != null) {
                    while (!b()) {
                        U uPoll2 = nVar.poll();
                        if (uPoll2 != null) {
                            i0Var.onNext(uPoll2);
                            i10++;
                        }
                    }
                    return;
                }
                if (i10 == 0) {
                    boolean z11 = this.f102400g;
                    rb.n<U> nVar2 = this.f102399f;
                    a<?, ?>[] aVarArr = this.f102403j.get();
                    int length = aVarArr.length;
                    if (this.f102397d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.f102408o.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z11 && ((nVar2 == null || nVar2.isEmpty()) && length == 0 && size == 0)) {
                        io.reactivex.internal.util.c cVar = this.f102401h;
                        cVar.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar);
                        if (thC != io.reactivex.internal.util.k.f103352a) {
                            if (thC == null) {
                                i0Var.onComplete();
                                return;
                            } else {
                                i0Var.onError(thC);
                                return;
                            }
                        }
                        return;
                    }
                    if (length != 0) {
                        long j10 = this.f102406m;
                        int i11 = this.f102407n;
                        if (length <= i11 || aVarArr[i11].f102386a != j10) {
                            if (length <= i11) {
                                i11 = 0;
                            }
                            for (int i12 = 0; i12 < length && aVarArr[i11].f102386a != j10; i12++) {
                                i11++;
                                if (i11 == length) {
                                    i11 = 0;
                                }
                            }
                            this.f102407n = i11;
                            this.f102406m = aVarArr[i11].f102386a;
                        }
                        for (int i13 = 0; i13 < length; i13++) {
                            if (b()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[i11];
                            rb.o<U> oVar = aVar.f102389d;
                            if (oVar != null) {
                                do {
                                    try {
                                        uPoll = oVar.poll();
                                    } catch (Throwable th) {
                                        io.reactivex.exceptions.a.b(th);
                                        io.reactivex.internal.disposables.d.a(aVar);
                                        io.reactivex.internal.util.c cVar2 = this.f102401h;
                                        cVar2.getClass();
                                        io.reactivex.internal.util.k.a(cVar2, th);
                                        if (b()) {
                                            return;
                                        }
                                        f(aVar);
                                        i10++;
                                        i11++;
                                        if (i11 == length) {
                                        }
                                    }
                                    if (uPoll == null) {
                                        z10 = aVar.f102388c;
                                        rb.o<U> oVar2 = aVar.f102389d;
                                        if (z10 && (oVar2 == null || oVar2.isEmpty())) {
                                            f(aVar);
                                            if (!b()) {
                                                return;
                                            } else {
                                                i10++;
                                            }
                                        }
                                        i11++;
                                        if (i11 != length) {
                                            i11 = 0;
                                        }
                                    } else {
                                        i0Var.onNext(uPoll);
                                    }
                                } while (!b());
                                return;
                            }
                            z10 = aVar.f102388c;
                            rb.o<U> oVar22 = aVar.f102389d;
                            if (z10) {
                                f(aVar);
                                if (!b()) {
                                }
                            }
                            i11++;
                            if (i11 != length) {
                            }
                        }
                        this.f102407n = i11;
                        this.f102406m = aVarArr[i11].f102386a;
                    }
                    if (i10 == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.f102397d != Integer.MAX_VALUE) {
                        h(i10);
                    }
                } else if (this.f102397d != Integer.MAX_VALUE) {
                    h(i10);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void f(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.f102403j.get();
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
                    aVarArr2 = f102392r;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f102403j, aVarArr, aVarArr2));
        }

        void g(io.reactivex.g0<? extends U> g0Var) {
            boolean z10;
            while (g0Var instanceof Callable) {
                if (!j((Callable) g0Var) || this.f102397d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        g0Var = this.f102408o.poll();
                        if (g0Var == null) {
                            z10 = true;
                            this.f102409p--;
                        } else {
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z10) {
                    d();
                    return;
                }
            }
            long j10 = this.f102405l;
            this.f102405l = 1 + j10;
            a<T, U> aVar = new a<>(this, j10);
            if (a(aVar)) {
                g0Var.b(aVar);
            }
        }

        void h(int i10) {
            while (true) {
                int i11 = i10 - 1;
                if (i10 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        io.reactivex.g0<? extends U> g0VarPoll = this.f102408o.poll();
                        if (g0VarPoll == null) {
                            this.f102409p--;
                        } else {
                            g(g0VarPoll);
                        }
                    } finally {
                    }
                }
                i10 = i11;
            }
        }

        void i(U u10, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f102394a.onNext(u10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                rb.o cVar = aVar.f102389d;
                if (cVar == null) {
                    cVar = new io.reactivex.internal.queue.c(this.f102398e);
                    aVar.f102389d = cVar;
                }
                cVar.offer(u10);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102402i;
        }

        boolean j(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f102394a.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    rb.n<U> cVar = this.f102399f;
                    if (cVar == null) {
                        cVar = this.f102397d == Integer.MAX_VALUE ? new io.reactivex.internal.queue.c<>(this.f102398e) : new io.reactivex.internal.queue.b<>(this.f102397d);
                        this.f102399f = cVar;
                    }
                    if (!cVar.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                e();
                return true;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.util.c cVar2 = this.f102401h;
                cVar2.getClass();
                io.reactivex.internal.util.k.a(cVar2, th);
                d();
                return true;
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102400g) {
                return;
            }
            this.f102400g = true;
            d();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102400g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.util.c cVar = this.f102401h;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102400g = true;
                d();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102400g) {
                return;
            }
            try {
                io.reactivex.g0<? extends U> g0VarApply = this.f102395b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                io.reactivex.g0<? extends U> g0Var = g0VarApply;
                if (this.f102397d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i10 = this.f102409p;
                            if (i10 == this.f102397d) {
                                this.f102408o.offer(g0Var);
                                return;
                            }
                            this.f102409p = i10 + 1;
                        } finally {
                        }
                    }
                }
                g(g0Var);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102404k.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102404k, cVar)) {
                this.f102404k = cVar;
                this.f102394a.onSubscribe(this);
            }
        }
    }

    public w0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar, boolean z10, int i10, int i11) {
        super(g0Var);
        this.f102381b = oVar;
        this.f102382c = z10;
        this.f102383d = i10;
        this.f102384e = i11;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super U> i0Var) {
        if (z2.b(this.f101221a, i0Var, this.f102381b)) {
            return;
        }
        this.f101221a.b(new b(i0Var, this.f102381b, this.f102382c, this.f102383d, this.f102384e));
    }
}