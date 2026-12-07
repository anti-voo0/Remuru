package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableReduce.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f100526b;

    /* JADX INFO: compiled from: FlowableReduce.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f100527o = -4663883003264602070L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final qb.c<T, T, T> f100528m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        org.reactivestreams.w f100529n;

        a(org.reactivestreams.v<? super T> vVar, qb.c<T, T, T> cVar) {
            super(vVar);
            this.f100528m = cVar;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100529n.cancel();
            this.f100529n = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            org.reactivestreams.w wVar = this.f100529n;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar == jVar) {
                return;
            }
            this.f100529n = jVar;
            T t10 = this.f103329c;
            if (t10 != null) {
                d(t10);
            } else {
                this.f103328b.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            org.reactivestreams.w wVar = this.f100529n;
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar == jVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100529n = jVar;
                this.f103328b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100529n == io.reactivex.internal.subscriptions.j.CANCELLED) {
                return;
            }
            T t11 = this.f103329c;
            if (t11 == null) {
                this.f103329c = t10;
                return;
            }
            try {
                T tApply = this.f100528m.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The reducer returned a null value");
                this.f103329c = tApply;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100529n.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100529n, wVar)) {
                this.f100529n = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public y2(io.reactivex.l<T> lVar, qb.c<T, T, T> cVar) {
        super(lVar);
        this.f100526b = cVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100526b));
    }
}