package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFromObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l1<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.reactivex.b0<T> f99653a;

    /* JADX INFO: compiled from: FlowableFromObservable.java */
    static final class a<T> implements io.reactivex.i0<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f99655b;

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99654a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99655b.dispose();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f99654a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f99654a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f99654a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f99655b = cVar;
            this.f99654a.onSubscribe(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
        }
    }

    public l1(io.reactivex.b0<T> b0Var) {
        this.f99653a = b0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f99653a.b(new a(vVar));
    }
}