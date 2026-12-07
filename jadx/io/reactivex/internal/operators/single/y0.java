package io.reactivex.internal.operators.single;

import io.reactivex.internal.operators.single.k0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleZipArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y0<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T>[] f103015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f103016b;

    /* JADX INFO: compiled from: SingleZipArray.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = y0.this.f103016b.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    /* JADX INFO: compiled from: SingleZipArray.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f103018e = -5556924161382950569L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f103019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f103020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c<T>[] f103021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object[] f103022d;

        b(io.reactivex.n0<? super R> n0Var, int i10, qb.o<? super Object[], ? extends R> oVar) {
            super(i10);
            this.f103019a = n0Var;
            this.f103020b = oVar;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f103021c = cVarArr;
            this.f103022d = new Object[i10];
        }

        void a(int i10) {
            c<T>[] cVarArr = this.f103021c;
            int length = cVarArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                c<T> cVar = cVarArr[i11];
                cVar.getClass();
                io.reactivex.internal.disposables.d.a(cVar);
            }
            while (true) {
                i10++;
                if (i10 >= length) {
                    return;
                }
                c<T> cVar2 = cVarArr[i10];
                cVar2.getClass();
                io.reactivex.internal.disposables.d.a(cVar2);
            }
        }

        void b(Throwable th, int i10) {
            if (getAndSet(0) <= 0) {
                io.reactivex.plugins.a.Y(th);
            } else {
                a(i10);
                this.f103019a.onError(th);
            }
        }

        void c(T t10, int i10) {
            this.f103022d[i10] = t10;
            if (decrementAndGet() == 0) {
                try {
                    R rApply = this.f103020b.apply(this.f103022d);
                    io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
                    this.f103019a.onSuccess(rApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f103019a.onError(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f103021c) {
                    cVar.getClass();
                    io.reactivex.internal.disposables.d.a(cVar);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    /* JADX INFO: compiled from: SingleZipArray.java */
    static final class c<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103023c = 3323743579927613702L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, ?> f103024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f103025b;

        c(b<T, ?> bVar, int i10) {
            this.f103024a = bVar;
            this.f103025b = i10;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f103024a.b(th, this.f103025b);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f103024a.c(t10, this.f103025b);
        }
    }

    public y0(io.reactivex.q0<? extends T>[] q0VarArr, qb.o<? super Object[], ? extends R> oVar) {
        this.f103015a = q0VarArr;
        this.f103016b = oVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        io.reactivex.q0<? extends T>[] q0VarArr = this.f103015a;
        int length = q0VarArr.length;
        if (length == 1) {
            q0VarArr[0].subscribe(new k0.a(n0Var, new a()));
            return;
        }
        b bVar = new b(n0Var, length, this.f103016b);
        n0Var.onSubscribe(bVar);
        for (int i10 = 0; i10 < length && !bVar.isDisposed(); i10++) {
            io.reactivex.q0<? extends T> q0Var = q0VarArr[i10];
            if (q0Var == null) {
                bVar.b(new NullPointerException("One of the sources is null"), i10);
                return;
            }
            q0Var.subscribe(bVar.f103021c[i10]);
        }
    }
}