package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableAmb.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T>[] f101566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends io.reactivex.g0<? extends T>> f101567b;

    /* JADX INFO: compiled from: ObservableAmb.java */
    static final class a<T> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T>[] f101569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f101570c = new AtomicInteger();

        a(io.reactivex.i0<? super T> i0Var, int i10) {
            this.f101568a = i0Var;
            this.f101569b = new b[i10];
        }

        public void a(io.reactivex.g0<? extends T>[] g0VarArr) {
            b<T>[] bVarArr = this.f101569b;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                bVarArr[i10] = new b<>(this, i11, this.f101568a);
                i10 = i11;
            }
            this.f101570c.lazySet(0);
            this.f101568a.onSubscribe(this);
            for (int i12 = 0; i12 < length && this.f101570c.get() == 0; i12++) {
                g0VarArr[i12].b(bVarArr[i12]);
            }
        }

        public boolean b(int i10) {
            int i11 = this.f101570c.get();
            int i12 = 0;
            if (i11 != 0) {
                return i11 == i10;
            }
            if (!this.f101570c.compareAndSet(0, i10)) {
                return false;
            }
            b<T>[] bVarArr = this.f101569b;
            int length = bVarArr.length;
            while (i12 < length) {
                int i13 = i12 + 1;
                if (i13 != i10) {
                    b<T> bVar = bVarArr[i12];
                    bVar.getClass();
                    io.reactivex.internal.disposables.d.a(bVar);
                }
                i12 = i13;
            }
            return true;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101570c.get() != -1) {
                this.f101570c.lazySet(-1);
                for (b<T> bVar : this.f101569b) {
                    bVar.getClass();
                    io.reactivex.internal.disposables.d.a(bVar);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101570c.get() == -1;
        }
    }

    /* JADX INFO: compiled from: ObservableAmb.java */
    static final class b<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101571e = -1185974347409665484L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f101572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101575d;

        b(a<T> aVar, int i10, io.reactivex.i0<? super T> i0Var) {
            this.f101572a = aVar;
            this.f101573b = i10;
            this.f101574c = i0Var;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101575d) {
                this.f101574c.onComplete();
            } else if (this.f101572a.b(this.f101573b)) {
                this.f101575d = true;
                this.f101574c.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101575d) {
                this.f101574c.onError(th);
            } else if (!this.f101572a.b(this.f101573b)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101575d = true;
                this.f101574c.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101575d) {
                this.f101574c.onNext(t10);
            } else if (!this.f101572a.b(this.f101573b)) {
                get().dispose();
            } else {
                this.f101575d = true;
                this.f101574c.onNext(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    public h(io.reactivex.g0<? extends T>[] g0VarArr, Iterable<? extends io.reactivex.g0<? extends T>> iterable) {
        this.f101566a = g0VarArr;
        this.f101567b = iterable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        int length;
        io.reactivex.g0<? extends T>[] g0VarArr = this.f101566a;
        if (g0VarArr == null) {
            g0VarArr = new io.reactivex.g0[8];
            try {
                length = 0;
                for (io.reactivex.g0<? extends T> g0Var : this.f101567b) {
                    if (g0Var == null) {
                        io.reactivex.internal.disposables.e.k(new NullPointerException("One of the sources is null"), i0Var);
                        return;
                    }
                    if (length == g0VarArr.length) {
                        io.reactivex.g0<? extends T>[] g0VarArr2 = new io.reactivex.g0[(length >> 2) + length];
                        System.arraycopy(g0VarArr, 0, g0VarArr2, 0, length);
                        g0VarArr = g0VarArr2;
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
            io.reactivex.internal.disposables.e.d(i0Var);
        } else if (length == 1) {
            g0VarArr[0].b(i0Var);
        } else {
            new a(i0Var, length).a(g0VarArr);
        }
    }
}