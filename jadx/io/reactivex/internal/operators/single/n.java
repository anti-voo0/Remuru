package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDoAfterTerminate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f102889b;

    /* JADX INFO: compiled from: SingleDoAfterTerminate.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.a f102891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102892c;

        a(io.reactivex.n0<? super T> n0Var, qb.a aVar) {
            this.f102890a = n0Var;
            this.f102891b = aVar;
        }

        private void a() {
            try {
                this.f102891b.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102892c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102892c.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102890a.onError(th);
            a();
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102892c, cVar)) {
                this.f102892c = cVar;
                this.f102890a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102890a.onSuccess(t10);
            a();
        }
    }

    public n(io.reactivex.q0<T> q0Var, qb.a aVar) {
        this.f102888a = q0Var;
        this.f102889b = aVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102888a.subscribe(new a(n0Var, this.f102889b));
    }
}