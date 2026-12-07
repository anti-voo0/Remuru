package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableAny.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends io.reactivex.internal.operators.flowable.a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f99496b;

    /* JADX INFO: compiled from: FlowableAny.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<Boolean> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f99497p = -2311252482644620661L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final qb.r<? super T> f99498m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        org.reactivestreams.w f99499n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f99500o;

        a(org.reactivestreams.v<? super Boolean> vVar, qb.r<? super T> rVar) {
            super(vVar);
            this.f99498m = rVar;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f99499n.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99500o) {
                return;
            }
            this.f99500o = true;
            d(Boolean.FALSE);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99500o) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99500o = true;
                this.f103328b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99500o) {
                return;
            }
            try {
                if (this.f99498m.test(t10)) {
                    this.f99500o = true;
                    this.f99499n.cancel();
                    d(Boolean.TRUE);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99499n.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99499n, wVar)) {
                this.f99499n = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public i(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        super(lVar);
        this.f99496b = rVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super Boolean> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99496b));
    }
}