package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableTakeLastOne.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableTakeLastOne.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f99302n = -5467847744262967226L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        org.reactivestreams.w f99303m;

        a(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f99303m.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            T t10 = this.f103329c;
            if (t10 != null) {
                d(t10);
            } else {
                this.f103328b.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f103329c = null;
            this.f103328b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f103329c = t10;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99303m, wVar)) {
                this.f99303m = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public f4(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}