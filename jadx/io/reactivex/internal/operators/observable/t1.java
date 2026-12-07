package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableLastMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t1<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102219a;

    /* JADX INFO: compiled from: ObservableLastMaybe.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f102220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f102222c;

        a(io.reactivex.v<? super T> vVar) {
            this.f102220a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102221b.dispose();
            this.f102221b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102221b == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102221b = io.reactivex.internal.disposables.d.DISPOSED;
            T t10 = this.f102222c;
            if (t10 == null) {
                this.f102220a.onComplete();
            } else {
                this.f102222c = null;
                this.f102220a.onSuccess(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102221b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f102222c = null;
            this.f102220a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102222c = t10;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102221b, cVar)) {
                this.f102221b = cVar;
                this.f102220a.onSubscribe(this);
            }
        }
    }

    public t1(io.reactivex.g0<T> g0Var) {
        this.f102219a = g0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f102219a.b(new a(vVar));
    }
}