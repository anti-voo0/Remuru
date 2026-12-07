package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableSkipWhile.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f100581b;

    /* JADX INFO: compiled from: FlowableSkipWhile.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f100583b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f100585d;

        a(org.reactivestreams.v<? super T> vVar, qb.r<? super T> rVar) {
            this.f100582a = vVar;
            this.f100583b = rVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100584c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100582a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100582a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100585d) {
                this.f100582a.onNext(t10);
                return;
            }
            try {
                if (this.f100583b.test(t10)) {
                    this.f100584c.request(1L);
                } else {
                    this.f100585d = true;
                    this.f100582a.onNext(t10);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100584c.cancel();
                this.f100582a.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100584c, wVar)) {
                this.f100584c = wVar;
                this.f100582a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100584c.request(j10);
        }
    }

    public z3(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        super(lVar);
        this.f100581b = rVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100581b));
    }
}