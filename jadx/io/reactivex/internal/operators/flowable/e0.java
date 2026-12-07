package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableCount.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0<T> extends io.reactivex.internal.operators.flowable.a<T, Long> {

    /* JADX INFO: compiled from: FlowableCount.java */
    static final class a extends io.reactivex.internal.subscriptions.f<Long> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99237o = 4973004223787171406L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        org.reactivestreams.w f99238m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f99239n;

        a(org.reactivestreams.v<? super Long> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f99238m.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            d(Long.valueOf(this.f99239n));
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f103328b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            this.f99239n++;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99238m, wVar)) {
                this.f99238m = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public e0(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super Long> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}