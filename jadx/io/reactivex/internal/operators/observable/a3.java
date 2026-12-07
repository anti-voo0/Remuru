package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableScan.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f101254b;

    /* JADX INFO: compiled from: ObservableScan.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<T, T, T> f101256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f101258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101259e;

        a(io.reactivex.i0<? super T> i0Var, qb.c<T, T, T> cVar) {
            this.f101255a = i0Var;
            this.f101256b = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101257c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101257c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101259e) {
                return;
            }
            this.f101259e = true;
            this.f101255a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101259e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101259e = true;
                this.f101255a.onError(th);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101259e) {
                return;
            }
            io.reactivex.i0<? super T> i0Var = this.f101255a;
            T t11 = this.f101258d;
            if (t11 == null) {
                this.f101258d = t10;
                i0Var.onNext(t10);
                return;
            }
            try {
                T tApply = this.f101256b.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The value returned by the accumulator is null");
                this.f101258d = tApply;
                i0Var.onNext(tApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101257c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101257c, cVar)) {
                this.f101257c = cVar;
                this.f101255a.onSubscribe(this);
            }
        }
    }

    public a3(io.reactivex.g0<T> g0Var, qb.c<T, T, T> cVar) {
        super(g0Var);
        this.f101254b = cVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101254b));
    }
}