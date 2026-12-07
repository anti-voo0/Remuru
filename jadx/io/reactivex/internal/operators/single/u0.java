package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleToFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102974a;

    /* JADX INFO: compiled from: SingleToFlowable.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f102975n = 187782011903685568L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        io.reactivex.disposables.c f102976m;

        a(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f102976m.dispose();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f103328b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102976m, cVar)) {
                this.f102976m = cVar;
                this.f103328b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            d(t10);
        }
    }

    public u0(io.reactivex.q0<? extends T> q0Var) {
        this.f102974a = q0Var;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f102974a.subscribe(new a(vVar));
    }
}