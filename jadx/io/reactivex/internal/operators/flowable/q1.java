package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableHide.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q1<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableHide.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100012b;

        a(org.reactivestreams.v<? super T> vVar) {
            this.f100011a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100012b.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100011a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100011a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100011a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100012b, wVar)) {
                this.f100012b = wVar;
                this.f100011a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100012b.request(j10);
        }
    }

    public q1(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}