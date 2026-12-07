package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l0<T, K> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, K> f101805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super K, ? super K> f101806c;

    /* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
    static final class a<T, K> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, K> f101807f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.d<? super K, ? super K> f101808g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        K f101809h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f101810i;

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super T, K> oVar, qb.d<? super K, ? super K> dVar) {
            super(i0Var);
            this.f101807f = oVar;
            this.f101808g = dVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f98658d) {
                return;
            }
            if (this.f98659e != 0) {
                this.f98655a.onNext((Object) t10);
                return;
            }
            try {
                K kApply = this.f101807f.apply(t10);
                if (this.f101810i) {
                    boolean zA = this.f101808g.a(this.f101809h, kApply);
                    this.f101809h = kApply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.f101810i = true;
                    this.f101809h = kApply;
                }
                this.f98655a.onNext((Object) t10);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            while (true) {
                T tPoll = this.f98657c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f101807f.apply(tPoll);
                if (!this.f101810i) {
                    this.f101810i = true;
                    this.f101809h = kApply;
                    return tPoll;
                }
                if (!this.f101808g.a(this.f101809h, kApply)) {
                    this.f101809h = kApply;
                    return tPoll;
                }
                this.f101809h = kApply;
            }
        }
    }

    public l0(io.reactivex.g0<T> g0Var, qb.o<? super T, K> oVar, qb.d<? super K, ? super K> dVar) {
        super(g0Var);
        this.f101805b = oVar;
        this.f101806c = dVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101805b, this.f101806c));
    }
}