package io.reactivex.internal.operators.observable;

import androidx.camera.camera2.internal.y4;

/* JADX INFO: compiled from: ObservableFromArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c1<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T[] f101339a;

    /* JADX INFO: compiled from: ObservableFromArray.java */
    static final class a<T> extends io.reactivex.internal.observers.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T[] f101341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f101342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f101344e;

        a(io.reactivex.i0<? super T> i0Var, T[] tArr) {
            this.f101340a = i0Var;
            this.f101341b = tArr;
        }

        void a() {
            T[] tArr = this.f101341b;
            int length = tArr.length;
            for (int i10 = 0; i10 < length && !this.f101344e; i10++) {
                T t10 = tArr[i10];
                if (t10 == null) {
                    this.f101340a.onError(new NullPointerException(y4.a("The element at index ", i10, " is null")));
                    return;
                }
                this.f101340a.onNext(t10);
            }
            if (this.f101344e) {
                return;
            }
            this.f101340a.onComplete();
        }

        @Override // rb.o
        public void clear() {
            this.f101342c = this.f101341b.length;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101344e = true;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f101343d = true;
            return 1;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101344e;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101342c == this.f101341b.length;
        }

        @Override // rb.o
        @pb.g
        public T poll() {
            int i10 = this.f101342c;
            T[] tArr = this.f101341b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f101342c = i10 + 1;
            T t10 = tArr[i10];
            io.reactivex.internal.functions.b.g(t10, "The array element is null");
            return t10;
        }
    }

    public c1(T[] tArr) {
        this.f101339a = tArr;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var, this.f101339a);
        i0Var.onSubscribe(aVar);
        if (aVar.f101343d) {
            return;
        }
        aVar.a();
    }
}