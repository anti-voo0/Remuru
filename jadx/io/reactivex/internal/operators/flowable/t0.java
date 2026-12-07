package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDoOnLifecycle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qb.g<? super org.reactivestreams.w> f100146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qb.q f100147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final qb.a f100148d;

    /* JADX INFO: compiled from: FlowableDoOnLifecycle.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super org.reactivestreams.w> f100150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.q f100151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.a f100152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f100153e;

        a(org.reactivestreams.v<? super T> vVar, qb.g<? super org.reactivestreams.w> gVar, qb.q qVar, qb.a aVar) {
            this.f100149a = vVar;
            this.f100150b = gVar;
            this.f100152d = aVar;
            this.f100151c = qVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            org.reactivestreams.w wVar = this.f100153e;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                this.f100153e = jVar;
                try {
                    this.f100152d.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
                wVar.cancel();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100153e != io.reactivex.internal.subscriptions.j.CANCELLED) {
                this.f100149a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100153e != io.reactivex.internal.subscriptions.j.CANCELLED) {
                this.f100149a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100149a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            try {
                this.f100150b.accept(wVar);
                if (io.reactivex.internal.subscriptions.j.k(this.f100153e, wVar)) {
                    this.f100153e = wVar;
                    this.f100149a.onSubscribe(this);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                wVar.cancel();
                this.f100153e = io.reactivex.internal.subscriptions.j.CANCELLED;
                io.reactivex.internal.subscriptions.g.b(th, this.f100149a);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            try {
                this.f100151c.getClass();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            this.f100153e.request(j10);
        }
    }

    public t0(io.reactivex.l<T> lVar, qb.g<? super org.reactivestreams.w> gVar, qb.q qVar, qb.a aVar) {
        super(lVar);
        this.f100146b = gVar;
        this.f100147c = qVar;
        this.f100148d = aVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100146b, this.f100147c, this.f100148d));
    }
}