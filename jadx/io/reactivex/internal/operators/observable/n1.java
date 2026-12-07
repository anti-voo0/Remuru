package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n1<T> extends io.reactivex.c implements rb.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101912a;

    /* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f101913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101914b;

        a(io.reactivex.f fVar) {
            this.f101913a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101914b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101914b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101913a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101913a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f101914b = cVar;
            this.f101913a.onSubscribe(this);
        }
    }

    public n1(io.reactivex.g0<T> g0Var) {
        this.f101912a = g0Var;
    }

    @Override // rb.d
    public io.reactivex.b0<T> a() {
        return io.reactivex.plugins.a.R(new m1(this.f101912a));
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        this.f101912a.b(new a(fVar));
    }
}