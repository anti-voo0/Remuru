package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeToFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m1<T> extends io.reactivex.l<T> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100828a;

    /* JADX INFO: compiled from: MaybeToFlowable.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f100829n = 7603343402964826922L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        io.reactivex.disposables.c f100830m;

        a(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100830m.dispose();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f103328b.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f103328b.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100830m, cVar)) {
                this.f100830m = cVar;
                this.f103328b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            d(t10);
        }
    }

    public m1(io.reactivex.y<T> yVar) {
        this.f100828a = yVar;
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100828a;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f100828a.subscribe(new a(vVar));
    }
}