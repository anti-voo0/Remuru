package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDoAfterNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f100008b;

    /* JADX INFO: compiled from: FlowableDoAfterNext.java */
    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.g<? super T> f100009f;

        a(rb.a<? super T> aVar, qb.g<? super T> gVar) {
            super(aVar);
            this.f100009f = gVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f103213a.onNext((Object) t10);
            if (this.f103217e == 0) {
                try {
                    this.f100009f.accept(t10);
                } catch (Throwable th) {
                    d(th);
                }
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f103215c.poll();
            if (tPoll != null) {
                this.f100009f.accept(tPoll);
            }
            return tPoll;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // rb.a
        public boolean tryOnNext(T t10) {
            boolean zTryOnNext = this.f103213a.tryOnNext((Object) t10);
            try {
                this.f100009f.accept(t10);
                return zTryOnNext;
            } catch (Throwable th) {
                d(th);
                return zTryOnNext;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableDoAfterNext.java */
    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.g<? super T> f100010f;

        b(org.reactivestreams.v<? super T> vVar, qb.g<? super T> gVar) {
            super(vVar);
            this.f100010f = gVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f103221d) {
                return;
            }
            this.f103218a.onNext((Object) t10);
            if (this.f103222e == 0) {
                try {
                    this.f100010f.accept(t10);
                } catch (Throwable th) {
                    d(th);
                }
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f103220c.poll();
            if (tPoll != null) {
                this.f100010f.accept(tPoll);
            }
            return tPoll;
        }
    }

    public q0(io.reactivex.l<T> lVar, qb.g<? super T> gVar) {
        super(lVar);
        this.f100008b = gVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f100008b));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100008b));
        }
    }
}