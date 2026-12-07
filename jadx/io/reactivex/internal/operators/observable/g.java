package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableAllSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends io.reactivex.k0<Boolean> implements rb.d<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f101502b;

    /* JADX INFO: compiled from: ObservableAllSingle.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f101503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f101504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101506d;

        a(io.reactivex.n0<? super Boolean> n0Var, qb.r<? super T> rVar) {
            this.f101503a = n0Var;
            this.f101504b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101505c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101505c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101506d) {
                return;
            }
            this.f101506d = true;
            this.f101503a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101506d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101506d = true;
                this.f101503a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101506d) {
                return;
            }
            try {
                if (this.f101504b.test(t10)) {
                    return;
                }
                this.f101506d = true;
                this.f101505c.dispose();
                this.f101503a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101505c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101505c, cVar)) {
                this.f101505c = cVar;
                this.f101503a.onSubscribe(this);
            }
        }
    }

    public g(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        this.f101501a = g0Var;
        this.f101502b = rVar;
    }

    @Override // rb.d
    public io.reactivex.b0<Boolean> a() {
        return io.reactivex.plugins.a.R(new f(this.f101501a, this.f101502b));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f101501a.b(new a(n0Var, this.f101502b));
    }
}