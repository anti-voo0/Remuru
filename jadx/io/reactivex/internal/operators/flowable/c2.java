package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c2<T, U> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends U> f99108b;

    /* JADX INFO: compiled from: FlowableMap.java */
    static final class a<T, U> extends io.reactivex.internal.subscribers.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, ? extends U> f99109f;

        a(rb.a<? super U> aVar, qb.o<? super T, ? extends U> oVar) {
            super(aVar);
            this.f99109f = oVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f103216d) {
                return;
            }
            if (this.f103217e != 0) {
                this.f103213a.onNext(null);
                return;
            }
            try {
                U uApply = this.f99109f.apply(t10);
                io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
                this.f103213a.onNext((Object) uApply);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public U poll() throws Exception {
            T tPoll = this.f103215c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f99109f.apply(tPoll);
            io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
            return uApply;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f103216d) {
                return false;
            }
            try {
                U uApply = this.f99109f.apply(t10);
                io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
                return this.f103213a.tryOnNext((Object) uApply);
            } catch (Throwable th) {
                d(th);
                return true;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableMap.java */
    static final class b<T, U> extends io.reactivex.internal.subscribers.b<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, ? extends U> f99110f;

        b(org.reactivestreams.v<? super U> vVar, qb.o<? super T, ? extends U> oVar) {
            super(vVar);
            this.f99110f = oVar;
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
            if (this.f103222e != 0) {
                this.f103218a.onNext(null);
                return;
            }
            try {
                U uApply = this.f99110f.apply(t10);
                io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
                this.f103218a.onNext((Object) uApply);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public U poll() throws Exception {
            T tPoll = this.f103220c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f99110f.apply(tPoll);
            io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public c2(io.reactivex.l<T> lVar, qb.o<? super T, ? extends U> oVar) {
        super(lVar);
        this.f99108b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f99108b));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99108b));
        }
    }
}