package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDetach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102878a;

    /* JADX INFO: compiled from: SingleDetach.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        io.reactivex.n0<? super T> f102879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102880b;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102879a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102879a = null;
            this.f102880b.dispose();
            this.f102880b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102880b.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102880b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.n0<? super T> n0Var = this.f102879a;
            if (n0Var != null) {
                this.f102879a = null;
                n0Var.onError(th);
            }
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102880b, cVar)) {
                this.f102880b = cVar;
                this.f102879a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102880b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.n0<? super T> n0Var = this.f102879a;
            if (n0Var != null) {
                this.f102879a = null;
                n0Var.onSuccess(t10);
            }
        }
    }

    public l(io.reactivex.q0<T> q0Var) {
        this.f102878a = q0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102878a.subscribe(new a(n0Var));
    }
}