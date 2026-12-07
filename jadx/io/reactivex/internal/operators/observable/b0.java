package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableCountSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<T> extends io.reactivex.k0<Long> implements rb.d<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101292a;

    /* JADX INFO: compiled from: ObservableCountSingle.java */
    static final class a implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Long> f101293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f101295c;

        a(io.reactivex.n0<? super Long> n0Var) {
            this.f101293a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101294b.dispose();
            this.f101294b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101294b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101294b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f101293a.onSuccess(Long.valueOf(this.f101295c));
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101294b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f101293a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            this.f101295c++;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101294b, cVar)) {
                this.f101294b = cVar;
                this.f101293a.onSubscribe(this);
            }
        }
    }

    public b0(io.reactivex.g0<T> g0Var) {
        this.f101292a = g0Var;
    }

    @Override // rb.d
    public io.reactivex.b0<Long> a() {
        return io.reactivex.plugins.a.R(new a0(this.f101292a));
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super Long> n0Var) {
        this.f101292a.b(new a(n0Var));
    }
}