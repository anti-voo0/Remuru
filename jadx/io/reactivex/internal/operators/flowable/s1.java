package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableIgnoreElementsCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s1<T> extends io.reactivex.c implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100102a;

    /* JADX INFO: compiled from: FlowableIgnoreElementsCompletable.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f100103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100104b;

        a(io.reactivex.f fVar) {
            this.f100103a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100104b.cancel();
            this.f100104b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100104b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100104b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100103a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100104b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100103a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100104b, wVar)) {
                this.f100104b = wVar;
                this.f100103a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public s1(io.reactivex.l<T> lVar) {
        this.f100102a = lVar;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new r1(this.f100102a));
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f100102a.subscribe((io.reactivex.q) new a(fVar));
    }
}