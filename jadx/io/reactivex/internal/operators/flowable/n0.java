package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDetach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableDetach.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        org.reactivestreams.v<? super T> f99771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f99772b;

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99771a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            org.reactivestreams.w wVar = this.f99772b;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f99772b = hVar;
            this.f99771a = hVar;
            wVar.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            org.reactivestreams.v<? super T> vVar = this.f99771a;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f99772b = hVar;
            this.f99771a = hVar;
            vVar.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            org.reactivestreams.v<? super T> vVar = this.f99771a;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f99772b = hVar;
            this.f99771a = hVar;
            vVar.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99771a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99772b, wVar)) {
                this.f99772b = wVar;
                this.f99771a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99772b.request(j10);
        }
    }

    public n0(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}