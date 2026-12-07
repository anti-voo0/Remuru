package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableElementAtMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v0<T> extends io.reactivex.s<T> implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100281b;

    /* JADX INFO: compiled from: FlowableElementAtMaybe.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f100285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f100286e;

        a(io.reactivex.v<? super T> vVar, long j10) {
            this.f100282a = vVar;
            this.f100283b = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100284c.cancel();
            this.f100284c = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100284c == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100284c = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (this.f100286e) {
                return;
            }
            this.f100286e = true;
            this.f100282a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100286e) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100286e = true;
            this.f100284c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100282a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100286e) {
                return;
            }
            long j10 = this.f100285d;
            if (j10 != this.f100283b) {
                this.f100285d = j10 + 1;
                return;
            }
            this.f100286e = true;
            this.f100284c.cancel();
            this.f100284c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100282a.onSuccess(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100284c, wVar)) {
                this.f100284c = wVar;
                this.f100282a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public v0(io.reactivex.l<T> lVar, long j10) {
        this.f100280a = lVar;
        this.f100281b = j10;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new u0(this.f100280a, this.f100281b, null, false));
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100280a.subscribe((io.reactivex.q) new a(vVar, this.f100281b));
    }
}