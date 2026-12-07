package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0<T, K> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, K> f99911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super K, ? super K> f99912c;

    /* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
    static final class a<T, K> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, K> f99913f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.d<? super K, ? super K> f99914g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        K f99915h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f99916i;

        a(rb.a<? super T> aVar, qb.o<? super T, K> oVar, qb.d<? super K, ? super K> dVar) {
            super(aVar);
            this.f99913f = oVar;
            this.f99914g = dVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10)) {
                return;
            }
            this.f103214b.request(1L);
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f103215c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f99913f.apply(tPoll);
                if (!this.f99916i) {
                    this.f99916i = true;
                    this.f99915h = kApply;
                    return tPoll;
                }
                if (!this.f99914g.a(this.f99915h, kApply)) {
                    this.f99915h = kApply;
                    return tPoll;
                }
                this.f99915h = kApply;
                if (this.f103217e != 1) {
                    this.f103214b.request(1L);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f103216d) {
                return false;
            }
            if (this.f103217e != 0) {
                return this.f103213a.tryOnNext((Object) t10);
            }
            try {
                K kApply = this.f99913f.apply(t10);
                if (this.f99916i) {
                    boolean zA = this.f99914g.a(this.f99915h, kApply);
                    this.f99915h = kApply;
                    if (zA) {
                        return false;
                    }
                } else {
                    this.f99916i = true;
                    this.f99915h = kApply;
                }
                this.f103213a.onNext((Object) t10);
                return true;
            } catch (Throwable th) {
                d(th);
                return true;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableDistinctUntilChanged.java */
    static final class b<T, K> extends io.reactivex.internal.subscribers.b<T, T> implements rb.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, K> f99917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.d<? super K, ? super K> f99918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        K f99919h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f99920i;

        b(org.reactivestreams.v<? super T> vVar, qb.o<? super T, K> oVar, qb.d<? super K, ? super K> dVar) {
            super(vVar);
            this.f99917f = oVar;
            this.f99918g = dVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10)) {
                return;
            }
            this.f103219b.request(1L);
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f103220c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f99917f.apply(tPoll);
                if (!this.f99920i) {
                    this.f99920i = true;
                    this.f99919h = kApply;
                    return tPoll;
                }
                if (!this.f99918g.a(this.f99919h, kApply)) {
                    this.f99919h = kApply;
                    return tPoll;
                }
                this.f99919h = kApply;
                if (this.f103222e != 1) {
                    this.f103219b.request(1L);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f103221d) {
                return false;
            }
            if (this.f103222e != 0) {
                this.f103218a.onNext((Object) t10);
                return true;
            }
            try {
                K kApply = this.f99917f.apply(t10);
                if (this.f99920i) {
                    boolean zA = this.f99918g.a(this.f99919h, kApply);
                    this.f99919h = kApply;
                    if (zA) {
                        return false;
                    }
                } else {
                    this.f99920i = true;
                    this.f99919h = kApply;
                }
                this.f103218a.onNext((Object) t10);
                return true;
            } catch (Throwable th) {
                d(th);
                return true;
            }
        }
    }

    public p0(io.reactivex.l<T> lVar, qb.o<? super T, K> oVar, qb.d<? super K, ? super K> dVar) {
        super(lVar);
        this.f99911b = oVar;
        this.f99912c = dVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f99911b, this.f99912c));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99911b, this.f99912c));
        }
    }
}