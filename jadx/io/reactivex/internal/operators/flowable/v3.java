package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableSkip.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100321b;

    /* JADX INFO: compiled from: FlowableSkip.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f100323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100324c;

        a(org.reactivestreams.v<? super T> vVar, long j10) {
            this.f100322a = vVar;
            this.f100323b = j10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100324c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100322a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100322a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f100323b;
            if (j10 != 0) {
                this.f100323b = j10 - 1;
            } else {
                this.f100322a.onNext(t10);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100324c, wVar)) {
                long j10 = this.f100323b;
                this.f100324c = wVar;
                this.f100322a.onSubscribe(this);
                wVar.request(j10);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100324c.request(j10);
        }
    }

    public v3(io.reactivex.l<T> lVar, long j10) {
        super(lVar);
        this.f100321b = j10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100321b));
    }
}