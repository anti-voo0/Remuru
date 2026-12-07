package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableCombineLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<T, R> extends io.reactivex.b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T>[] f102274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends io.reactivex.g0<? extends T>> f102275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f102276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f102277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f102278e;

    /* JADX INFO: compiled from: ObservableCombineLatest.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102279c = -4823716997131257941L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, R> f102280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f102281b;

        a(b<T, R> bVar, int i10) {
            this.f102280a = bVar;
            this.f102281b = i10;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102280a.d(this.f102281b);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102280a.e(this.f102281b, th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102280a.f(this.f102281b, t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableCombineLatest.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f102282l = 8567835998786448817L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f102284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<T, R>[] f102285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f102286d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object[]> f102287e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f102288f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102289g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102290h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final io.reactivex.internal.util.c f102291i = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f102292j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f102293k;

        b(io.reactivex.i0<? super R> i0Var, qb.o<? super Object[], ? extends R> oVar, int i10, int i11, boolean z10) {
            this.f102283a = i0Var;
            this.f102284b = oVar;
            this.f102288f = z10;
            this.f102286d = new Object[i10];
            a<T, R>[] aVarArr = new a[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                aVarArr[i12] = new a<>(this, i12);
            }
            this.f102285c = aVarArr;
            this.f102287e = new io.reactivex.internal.queue.c<>(i11);
        }

        void a() {
            for (a<T, R> aVar : this.f102285c) {
                aVar.getClass();
                io.reactivex.internal.disposables.d.a(aVar);
            }
        }

        void b(io.reactivex.internal.queue.c<?> cVar) {
            synchronized (this) {
                this.f102286d = null;
            }
            cVar.clear();
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<Object[]> cVar = this.f102287e;
            io.reactivex.i0<? super R> i0Var = this.f102283a;
            boolean z10 = this.f102288f;
            int iAddAndGet = 1;
            while (!this.f102289g) {
                if (!z10 && this.f102291i.get() != null) {
                    a();
                    b(cVar);
                    io.reactivex.internal.util.c cVar2 = this.f102291i;
                    cVar2.getClass();
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                boolean z11 = this.f102290h;
                Object[] objArrPoll = cVar.poll();
                boolean z12 = objArrPoll == null;
                if (z11 && z12) {
                    b(cVar);
                    io.reactivex.internal.util.c cVar3 = this.f102291i;
                    cVar3.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar3);
                    if (thC == null) {
                        i0Var.onComplete();
                        return;
                    } else {
                        i0Var.onError(thC);
                        return;
                    }
                }
                if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f102284b.apply(objArrPoll);
                        io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
                        i0Var.onNext(rApply);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        io.reactivex.internal.util.c cVar4 = this.f102291i;
                        cVar4.getClass();
                        io.reactivex.internal.util.k.a(cVar4, th);
                        a();
                        b(cVar);
                        io.reactivex.internal.util.c cVar5 = this.f102291i;
                        cVar5.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar5));
                        return;
                    }
                }
            }
            b(cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d(int i10) {
            synchronized (this) {
                try {
                    Object[] objArr = this.f102286d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z10 = objArr[i10] == null;
                    if (!z10) {
                        int i11 = this.f102293k + 1;
                        this.f102293k = i11;
                        if (i11 == objArr.length) {
                            this.f102290h = true;
                        }
                    }
                    if (z10) {
                        a();
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102289g) {
                return;
            }
            this.f102289g = true;
            a();
            if (getAndIncrement() == 0) {
                b(this.f102287e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0011, B:9:0x0015, B:13:0x0019, B:18:0x0022, B:21:0x002c, B:20:0x002a), top: B:31:0x0011 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void e(int i10, Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102291i;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            boolean z10 = true;
            if (this.f102288f) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.f102286d;
                        if (objArr == null) {
                            return;
                        }
                        boolean z11 = objArr[i10] == null;
                        if (!z11) {
                            int i11 = this.f102293k + 1;
                            this.f102293k = i11;
                            if (i11 == objArr.length) {
                                this.f102290h = true;
                            }
                            z10 = z11;
                        }
                    } finally {
                    }
                }
            }
            if (z10) {
                a();
            }
            c();
        }

        void f(int i10, T t10) {
            boolean z10;
            synchronized (this) {
                try {
                    Object[] objArr = this.f102286d;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i10];
                    int i11 = this.f102292j;
                    if (obj == null) {
                        i11++;
                        this.f102292j = i11;
                    }
                    objArr[i10] = t10;
                    if (i11 == objArr.length) {
                        this.f102287e.offer((Object[]) objArr.clone());
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void g(io.reactivex.g0<? extends T>[] g0VarArr) {
            a<T, R>[] aVarArr = this.f102285c;
            int length = aVarArr.length;
            this.f102283a.onSubscribe(this);
            for (int i10 = 0; i10 < length && !this.f102290h && !this.f102289g; i10++) {
                g0VarArr[i10].b(aVarArr[i10]);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102289g;
        }
    }

    public u(io.reactivex.g0<? extends T>[] g0VarArr, Iterable<? extends io.reactivex.g0<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f102274a = g0VarArr;
        this.f102275b = iterable;
        this.f102276c = oVar;
        this.f102277d = i10;
        this.f102278e = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        int length;
        io.reactivex.g0<? extends T>[] g0VarArr = this.f102274a;
        if (g0VarArr == null) {
            g0VarArr = new io.reactivex.g0[8];
            length = 0;
            for (io.reactivex.g0<? extends T> g0Var : this.f102275b) {
                if (length == g0VarArr.length) {
                    io.reactivex.g0<? extends T>[] g0VarArr2 = new io.reactivex.g0[(length >> 2) + length];
                    System.arraycopy(g0VarArr, 0, g0VarArr2, 0, length);
                    g0VarArr = g0VarArr2;
                }
                g0VarArr[length] = g0Var;
                length++;
            }
        } else {
            length = g0VarArr.length;
        }
        int i10 = length;
        if (i10 == 0) {
            io.reactivex.internal.disposables.e.d(i0Var);
        } else {
            new b(i0Var, this.f102276c, i10, this.f102277d, this.f102278e).g(g0VarArr);
        }
    }
}