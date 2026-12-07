package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDoFinally.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f100049b;

    /* JADX INFO: compiled from: FlowableDoFinally.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.c<T> implements rb.a<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100050g = 4109457741734051389L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final rb.a<? super T> f100051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.a f100052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f100053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        rb.l<T> f100054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f100055f;

        a(rb.a<? super T> aVar, qb.a aVar2) {
            this.f100051b = aVar;
            this.f100052c = aVar2;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100053d.cancel();
            d();
        }

        @Override // rb.o
        public void clear() {
            this.f100054e.clear();
        }

        void d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f100052c.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // rb.k
        public int e(int i10) {
            rb.l<T> lVar = this.f100054e;
            if (lVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int iE = lVar.e(i10);
            if (iE != 0) {
                this.f100055f = iE == 1;
            }
            return iE;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100054e.isEmpty();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100051b.onComplete();
            d();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100051b.onError(th);
            d();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100051b.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100053d, wVar)) {
                this.f100053d = wVar;
                if (wVar instanceof rb.l) {
                    this.f100054e = (rb.l) wVar;
                }
                this.f100051b.onSubscribe(this);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f100054e.poll();
            if (tPoll == null && this.f100055f) {
                d();
            }
            return tPoll;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100053d.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            return this.f100051b.tryOnNext(t10);
        }
    }

    /* JADX INFO: compiled from: FlowableDoFinally.java */
    static final class b<T> extends io.reactivex.internal.subscriptions.c<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100056g = 4109457741734051389L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.a f100058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f100059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        rb.l<T> f100060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f100061f;

        b(org.reactivestreams.v<? super T> vVar, qb.a aVar) {
            this.f100057b = vVar;
            this.f100058c = aVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100059d.cancel();
            d();
        }

        @Override // rb.o
        public void clear() {
            this.f100060e.clear();
        }

        void d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f100058c.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // rb.k
        public int e(int i10) {
            rb.l<T> lVar = this.f100060e;
            if (lVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int iE = lVar.e(i10);
            if (iE != 0) {
                this.f100061f = iE == 1;
            }
            return iE;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100060e.isEmpty();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100057b.onComplete();
            d();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100057b.onError(th);
            d();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100057b.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100059d, wVar)) {
                this.f100059d = wVar;
                if (wVar instanceof rb.l) {
                    this.f100060e = (rb.l) wVar;
                }
                this.f100057b.onSubscribe(this);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f100060e.poll();
            if (tPoll == null && this.f100061f) {
                d();
            }
            return tPoll;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100059d.request(j10);
        }
    }

    public r0(io.reactivex.l<T> lVar, qb.a aVar) {
        super(lVar);
        this.f100049b = aVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f100049b));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100049b));
        }
    }
}