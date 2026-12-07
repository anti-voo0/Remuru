package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g1<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f101522a;

    /* JADX INFO: compiled from: ObservableFromPublisher.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f101524b;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101523a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101524b.cancel();
            this.f101524b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101524b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101523a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f101523a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f101523a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101524b, wVar)) {
                this.f101524b = wVar;
                this.f101523a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public g1(org.reactivestreams.u<? extends T> uVar) {
        this.f101522a = uVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101522a.subscribe(new a(i0Var));
    }
}