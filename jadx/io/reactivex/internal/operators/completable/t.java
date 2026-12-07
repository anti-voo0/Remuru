package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f98943a;

    /* JADX INFO: compiled from: CompletableFromPublisher.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f98945b;

        a(io.reactivex.f fVar) {
            this.f98944a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98945b.cancel();
            this.f98945b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98945b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f98944a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f98944a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f98945b, wVar)) {
                this.f98945b = wVar;
                this.f98944a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public t(org.reactivestreams.u<T> uVar) {
        this.f98943a = uVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98943a.subscribe(new a(fVar));
    }
}