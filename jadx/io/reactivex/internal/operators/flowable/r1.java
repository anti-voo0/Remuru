package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableIgnoreElements.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r1<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableIgnoreElements.java */
    static final class a<T> implements io.reactivex.q<T>, rb.l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100063b;

        a(org.reactivestreams.v<? super T> vVar) {
            this.f100062a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100063b.cancel();
        }

        @Override // rb.o
        public void clear() {
        }

        @Override // rb.k
        public int e(int i10) {
            return i10 & 2;
        }

        @Override // rb.o
        public boolean f(T t10, T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // rb.o
        public boolean isEmpty() {
            return true;
        }

        @Override // rb.o
        public boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100062a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100062a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100063b, wVar)) {
                this.f100063b = wVar;
                this.f100062a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() {
            return null;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
        }
    }

    public r1(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}