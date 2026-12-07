package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableSwitchIfEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99062b;

    /* JADX INFO: compiled from: FlowableSwitchIfEmpty.java */
    static final class a<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99064b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99066d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99065c = new io.reactivex.internal.subscriptions.i(false);

        a(org.reactivestreams.v<? super T> vVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99063a = vVar;
            this.f99064b = uVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (!this.f99066d) {
                this.f99063a.onComplete();
            } else {
                this.f99066d = false;
                this.f99064b.subscribe(this);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99063a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99066d) {
                this.f99066d = false;
            }
            this.f99063a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99065c.h(wVar);
        }
    }

    public b4(io.reactivex.l<T> lVar, org.reactivestreams.u<? extends T> uVar) {
        super(lVar);
        this.f99062b = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar, this.f99062b);
        vVar.onSubscribe(aVar.f99065c);
        this.f98956a.subscribe((io.reactivex.q) aVar);
    }
}