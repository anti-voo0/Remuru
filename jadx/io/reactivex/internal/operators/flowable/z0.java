package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f100565b;

    /* JADX INFO: compiled from: FlowableFilter.java */
    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.r<? super T> f100566f;

        a(rb.a<? super T> aVar, qb.r<? super T> rVar) {
            super(aVar);
            this.f100566f = rVar;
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
            rb.l<T> lVar = this.f103215c;
            qb.r<? super T> rVar = this.f100566f;
            while (true) {
                T tPoll = lVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (rVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.f103217e == 2) {
                    lVar.request(1L);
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
                return this.f103213a.tryOnNext(null);
            }
            try {
                return this.f100566f.test(t10) && this.f103213a.tryOnNext((Object) t10);
            } catch (Throwable th) {
                d(th);
                return true;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableFilter.java */
    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> implements rb.a<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.r<? super T> f100567f;

        b(org.reactivestreams.v<? super T> vVar, qb.r<? super T> rVar) {
            super(vVar);
            this.f100567f = rVar;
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
            rb.l<T> lVar = this.f103220c;
            qb.r<? super T> rVar = this.f100567f;
            while (true) {
                T tPoll = lVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (rVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.f103222e == 2) {
                    lVar.request(1L);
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
                this.f103218a.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.f100567f.test(t10);
                if (zTest) {
                    this.f103218a.onNext((Object) t10);
                }
                return zTest;
            } catch (Throwable th) {
                d(th);
                return true;
            }
        }
    }

    public z0(io.reactivex.l<T> lVar, qb.r<? super T> rVar) {
        super(lVar);
        this.f100565b = rVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f100565b));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100565b));
        }
    }
}