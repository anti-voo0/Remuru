package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableCountSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0<T> extends io.reactivex.k0<Long> implements rb.b<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99268a;

    /* JADX INFO: compiled from: FlowableCountSingle.java */
    static final class a implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Long> f99269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f99270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f99271c;

        a(io.reactivex.n0<? super Long> n0Var) {
            this.f99269a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99270b.cancel();
            this.f99270b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99270b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99270b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99269a.onSuccess(Long.valueOf(this.f99271c));
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99270b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99269a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            this.f99271c++;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99270b, wVar)) {
                this.f99270b = wVar;
                this.f99269a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public f0(io.reactivex.l<T> lVar) {
        this.f99268a = lVar;
    }

    @Override // rb.b
    public io.reactivex.l<Long> c() {
        return io.reactivex.plugins.a.P(new e0(this.f99268a));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Long> n0Var) {
        this.f99268a.subscribe((io.reactivex.q) new a(n0Var));
    }
}