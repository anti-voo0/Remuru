package io.reactivex.internal.operators.observable;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m4<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @pb.g
    final io.reactivex.g0<?>[] f101868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @pb.g
    final Iterable<? extends io.reactivex.g0<?>> f101869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @pb.f
    final qb.o<? super Object[], R> f101870d;

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = m4.this.f101870d.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f101872h = 1577321883966341961L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], R> f101874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c[] f101875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceArray<Object> f101876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f101878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101879g;

        b(io.reactivex.i0<? super R> i0Var, qb.o<? super Object[], R> oVar, int i10) {
            this.f101873a = i0Var;
            this.f101874b = oVar;
            c[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c(this, i11);
            }
            this.f101875c = cVarArr;
            this.f101876d = new AtomicReferenceArray<>(i10);
            this.f101877e = new AtomicReference<>();
            this.f101878f = new io.reactivex.internal.util.c();
        }

        void a(int i10) {
            c[] cVarArr = this.f101875c;
            for (int i11 = 0; i11 < cVarArr.length; i11++) {
                if (i11 != i10) {
                    c cVar = cVarArr[i11];
                    cVar.getClass();
                    io.reactivex.internal.disposables.d.a(cVar);
                }
            }
        }

        void b(int i10, boolean z10) {
            if (z10) {
                return;
            }
            this.f101879g = true;
            a(i10);
            io.reactivex.internal.util.l.a(this.f101873a, this, this.f101878f);
        }

        void c(int i10, Throwable th) {
            this.f101879g = true;
            io.reactivex.internal.disposables.d.a(this.f101877e);
            a(i10);
            io.reactivex.internal.util.l.c(this.f101873a, th, this, this.f101878f);
        }

        void d(int i10, Object obj) {
            this.f101876d.set(i10, obj);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f101877e);
            for (c cVar : this.f101875c) {
                cVar.getClass();
                io.reactivex.internal.disposables.d.a(cVar);
            }
        }

        void e(io.reactivex.g0<?>[] g0VarArr, int i10) {
            c[] cVarArr = this.f101875c;
            AtomicReference<io.reactivex.disposables.c> atomicReference = this.f101877e;
            for (int i11 = 0; i11 < i10 && !io.reactivex.internal.disposables.d.b(atomicReference.get()) && !this.f101879g; i11++) {
                g0VarArr[i11].b(cVarArr[i11]);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101877e.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101879g) {
                return;
            }
            this.f101879g = true;
            a(-1);
            io.reactivex.internal.util.l.a(this.f101873a, this, this.f101878f);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101879g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f101879g = true;
            a(-1);
            io.reactivex.internal.util.l.c(this.f101873a, th, this, this.f101878f);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101879g) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f101876d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i10 = 0;
            objArr[0] = t10;
            while (i10 < length) {
                Object obj = atomicReferenceArray.get(i10);
                if (obj == null) {
                    return;
                }
                i10++;
                objArr[i10] = obj;
            }
            try {
                R rApply = this.f101874b.apply(objArr);
                io.reactivex.internal.functions.b.g(rApply, "combiner returned a null value");
                io.reactivex.internal.util.l.e(this.f101873a, rApply, this, this.f101878f);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101877e, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    static final class c extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f101880d = 3256684027868224024L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<?, ?> f101881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101883c;

        c(b<?, ?> bVar, int i10) {
            this.f101881a = bVar;
            this.f101882b = i10;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101881a.b(this.f101882b, this.f101883c);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101881a.c(this.f101882b, th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            if (!this.f101883c) {
                this.f101883c = true;
            }
            this.f101881a.d(this.f101882b, obj);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    public m4(@pb.f io.reactivex.g0<T> g0Var, @pb.f io.reactivex.g0<?>[] g0VarArr, @pb.f qb.o<? super Object[], R> oVar) {
        super(g0Var);
        this.f101868b = g0VarArr;
        this.f101869c = null;
        this.f101870d = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        int length;
        io.reactivex.g0<?>[] g0VarArr = this.f101868b;
        if (g0VarArr == null) {
            g0VarArr = new io.reactivex.g0[8];
            try {
                length = 0;
                for (io.reactivex.g0<?> g0Var : this.f101869c) {
                    if (length == g0VarArr.length) {
                        g0VarArr = (io.reactivex.g0[]) Arrays.copyOf(g0VarArr, (length >> 1) + length);
                    }
                    int i10 = length + 1;
                    g0VarArr[length] = g0Var;
                    length = i10;
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.disposables.e.k(th, i0Var);
                return;
            }
        } else {
            length = g0VarArr.length;
        }
        if (length == 0) {
            new w1(this.f101221a, new a()).H5(i0Var);
            return;
        }
        b bVar = new b(i0Var, this.f101870d, length);
        i0Var.onSubscribe(bVar);
        bVar.e(g0VarArr, length);
        this.f101221a.b(bVar);
    }

    public m4(@pb.f io.reactivex.g0<T> g0Var, @pb.f Iterable<? extends io.reactivex.g0<?>> iterable, @pb.f qb.o<? super Object[], R> oVar) {
        super(g0Var);
        this.f101868b = null;
        this.f101869c = iterable;
        this.f101870d = oVar;
    }
}