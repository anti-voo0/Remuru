package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableLastMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y1<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f100522a;

    /* JADX INFO: compiled from: FlowableLastMaybe.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f100525c;

        a(io.reactivex.v<? super T> vVar) {
            this.f100523a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100524b.cancel();
            this.f100524b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100524b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100524b = io.reactivex.internal.subscriptions.j.CANCELLED;
            T t10 = this.f100525c;
            if (t10 == null) {
                this.f100523a.onComplete();
            } else {
                this.f100525c = null;
                this.f100523a.onSuccess(t10);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100524b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100525c = null;
            this.f100523a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100525c = t10;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100524b, wVar)) {
                this.f100524b = wVar;
                this.f100523a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public y1(org.reactivestreams.u<T> uVar) {
        this.f100522a = uVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100522a.subscribe(new a(vVar));
    }
}