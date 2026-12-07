package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f102346b;

    /* JADX INFO: compiled from: ObservableFilter.java */
    static final class a<T> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.r<? super T> f102347f;

        a(io.reactivex.i0<? super T> i0Var, qb.r<? super T> rVar) {
            super(i0Var);
            this.f102347f = rVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f98659e != 0) {
                this.f98655a.onNext(null);
                return;
            }
            try {
                if (this.f102347f.test(t10)) {
                    this.f98655a.onNext((Object) t10);
                }
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.f98657c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f102347f.test(tPoll));
            return tPoll;
        }
    }

    public v0(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f102346b = rVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102346b));
    }
}