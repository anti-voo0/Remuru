package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableAllSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends io.reactivex.k0<Boolean> implements rb.b<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f99305b;

    /* JADX INFO: compiled from: FlowableAllSingle.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f99306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f99307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99309d;

        a(io.reactivex.n0<? super Boolean> n0Var, qb.r<? super T> rVar) {
            this.f99306a = n0Var;
            this.f99307b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99308c.cancel();
            this.f99308c = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99308c == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99309d) {
                return;
            }
            this.f99309d = true;
            this.f99308c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99306a.onSuccess(Boolean.TRUE);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99309d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99309d = true;
            this.f99308c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99306a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99309d) {
                return;
            }
            try {
                if (this.f99307b.test(t10)) {
                    return;
                }
                this.f99309d = true;
                this.f99308c.cancel();
                this.f99308c = io.reactivex.internal.subscriptions.j.CANCELLED;
                this.f99306a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99308c.cancel();
                this.f99308c = io.reactivex.internal.subscriptions.j.CANCELLED;
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99308c, wVar)) {
                this.f99308c = wVar;
                this.f99306a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public g(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        this.f99304a = lVar;
        this.f99305b = rVar;
    }

    @Override // rb.b
    public io.reactivex.l<Boolean> c() {
        return io.reactivex.plugins.a.P(new f(this.f99304a, this.f99305b));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f99304a.subscribe((io.reactivex.q) new a(n0Var, this.f99305b));
    }
}