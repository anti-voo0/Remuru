package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableAnySingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T> extends io.reactivex.k0<Boolean> implements rb.b<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f99558b;

    /* JADX INFO: compiled from: FlowableAnySingle.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f99559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f99560b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99561c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99562d;

        a(io.reactivex.n0<? super Boolean> n0Var, qb.r<? super T> rVar) {
            this.f99559a = n0Var;
            this.f99560b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99561c.cancel();
            this.f99561c = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99561c == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99562d) {
                return;
            }
            this.f99562d = true;
            this.f99561c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99559a.onSuccess(Boolean.FALSE);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99562d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99562d = true;
            this.f99561c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f99559a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99562d) {
                return;
            }
            try {
                if (this.f99560b.test(t10)) {
                    this.f99562d = true;
                    this.f99561c.cancel();
                    this.f99561c = io.reactivex.internal.subscriptions.j.CANCELLED;
                    this.f99559a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99561c.cancel();
                this.f99561c = io.reactivex.internal.subscriptions.j.CANCELLED;
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99561c, wVar)) {
                this.f99561c = wVar;
                this.f99559a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public j(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        this.f99557a = lVar;
        this.f99558b = rVar;
    }

    @Override // rb.b
    public io.reactivex.l<Boolean> c() {
        return io.reactivex.plugins.a.P(new i(this.f99557a, this.f99558b));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f99557a.subscribe((io.reactivex.q) new a(n0Var, this.f99558b));
    }
}