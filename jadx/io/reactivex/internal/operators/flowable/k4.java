package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableTakeWhile.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f99639b;

    /* JADX INFO: compiled from: FlowableTakeWhile.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f99641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99643d;

        a(org.reactivestreams.v<? super T> vVar, qb.r<? super T> rVar) {
            this.f99640a = vVar;
            this.f99641b = rVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99642c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99643d) {
                return;
            }
            this.f99643d = true;
            this.f99640a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99643d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99643d = true;
                this.f99640a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99643d) {
                return;
            }
            try {
                if (this.f99641b.test(t10)) {
                    this.f99640a.onNext(t10);
                    return;
                }
                this.f99643d = true;
                this.f99642c.cancel();
                this.f99640a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99642c.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99642c, wVar)) {
                this.f99642c = wVar;
                this.f99640a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99642c.request(j10);
        }
    }

    public k4(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        super(lVar);
        this.f99639b = rVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99639b));
    }
}