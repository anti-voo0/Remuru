package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableReduceSeedSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a3<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f98995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final R f98996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<R, ? super T, R> f98997c;

    /* JADX INFO: compiled from: FlowableReduceSeedSingle.java */
    static final class a<T, R> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f98998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<R, ? super T, R> f98999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        R f99000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99001d;

        a(io.reactivex.n0<? super R> n0Var, qb.c<R, ? super T, R> cVar, R r10) {
            this.f98998a = n0Var;
            this.f99000c = r10;
            this.f98999b = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99001d.cancel();
            this.f99001d = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99001d == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            R r10 = this.f99000c;
            if (r10 != null) {
                this.f99000c = null;
                this.f99001d = io.reactivex.internal.subscriptions.j.CANCELLED;
                this.f98998a.onSuccess(r10);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99000c == null) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99000c = null;
            this.f99001d = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f98998a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            R r10 = this.f99000c;
            if (r10 != null) {
                try {
                    R rApply = this.f98999b.apply(r10, t10);
                    io.reactivex.internal.functions.b.g(rApply, "The reducer returned a null value");
                    this.f99000c = rApply;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f99001d.cancel();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99001d, wVar)) {
                this.f99001d = wVar;
                this.f98998a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public a3(org.reactivestreams.u<T> uVar, R r10, qb.c<R, ? super T, R> cVar) {
        this.f98995a = uVar;
        this.f98996b = r10;
        this.f98997c = cVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        this.f98995a.subscribe(new a(n0Var, this.f98997c, this.f98996b));
    }
}