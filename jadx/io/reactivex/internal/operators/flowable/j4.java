package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableTakeUntilPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f99570b;

    /* JADX INFO: compiled from: FlowableTakeUntilPredicate.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f99572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99574d;

        a(org.reactivestreams.v<? super T> vVar, qb.r<? super T> rVar) {
            this.f99571a = vVar;
            this.f99572b = rVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99573c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99574d) {
                return;
            }
            this.f99574d = true;
            this.f99571a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99574d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99574d = true;
                this.f99571a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99574d) {
                return;
            }
            this.f99571a.onNext(t10);
            try {
                if (this.f99572b.test(t10)) {
                    this.f99574d = true;
                    this.f99573c.cancel();
                    this.f99571a.onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99573c.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99573c, wVar)) {
                this.f99573c = wVar;
                this.f99571a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99573c.request(j10);
        }
    }

    public j4(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        super(lVar);
        this.f99570b = rVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99570b));
    }
}