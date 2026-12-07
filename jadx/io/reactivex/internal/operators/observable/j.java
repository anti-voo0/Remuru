package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableAnySingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends io.reactivex.k0<Boolean> implements rb.d<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f101653b;

    /* JADX INFO: compiled from: ObservableAnySingle.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f101654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f101655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101657d;

        a(io.reactivex.n0<? super Boolean> n0Var, qb.r<? super T> rVar) {
            this.f101654a = n0Var;
            this.f101655b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101656c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101656c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101657d) {
                return;
            }
            this.f101657d = true;
            this.f101654a.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101657d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101657d = true;
                this.f101654a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101657d) {
                return;
            }
            try {
                if (this.f101655b.test(t10)) {
                    this.f101657d = true;
                    this.f101656c.dispose();
                    this.f101654a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101656c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101656c, cVar)) {
                this.f101656c = cVar;
                this.f101654a.onSubscribe(this);
            }
        }
    }

    public j(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        this.f101652a = g0Var;
        this.f101653b = rVar;
    }

    @Override // rb.d
    public io.reactivex.b0<Boolean> a() {
        return io.reactivex.plugins.a.R(new i(this.f101652a, this.f101653b));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f101652a.b(new a(n0Var, this.f101653b));
    }
}