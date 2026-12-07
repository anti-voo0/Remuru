package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleHide.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102843a;

    /* JADX INFO: compiled from: SingleHide.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102845b;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102844a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102845b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102845b.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102844a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102845b, cVar)) {
                this.f102845b = cVar;
                this.f102844a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102844a.onSuccess(t10);
        }
    }

    public g0(io.reactivex.q0<? extends T> q0Var) {
        this.f102843a = q0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102843a.subscribe(new a(n0Var));
    }
}