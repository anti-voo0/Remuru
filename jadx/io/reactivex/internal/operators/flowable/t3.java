package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableSingleMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t3<T> extends io.reactivex.s<T> implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100200a;

    /* JADX INFO: compiled from: FlowableSingleMaybe.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f100202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f100203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f100204d;

        a(io.reactivex.v<? super T> vVar) {
            this.f100201a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100202b.cancel();
            this.f100202b = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100202b == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100203c) {
                return;
            }
            this.f100203c = true;
            this.f100202b = io.reactivex.internal.subscriptions.j.CANCELLED;
            T t10 = this.f100204d;
            this.f100204d = null;
            if (t10 == null) {
                this.f100201a.onComplete();
            } else {
                this.f100201a.onSuccess(t10);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100203c) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100203c = true;
            this.f100202b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100201a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100203c) {
                return;
            }
            if (this.f100204d == null) {
                this.f100204d = t10;
                return;
            }
            this.f100203c = true;
            this.f100202b.cancel();
            this.f100202b = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100201a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100202b, wVar)) {
                this.f100202b = wVar;
                this.f100201a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public t3(io.reactivex.l<T> lVar) {
        this.f100200a = lVar;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new s3(this.f100200a, null, false));
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100200a.subscribe((io.reactivex.q) new a(vVar));
    }
}