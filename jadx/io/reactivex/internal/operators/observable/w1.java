package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w1<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends U> f102410b;

    /* JADX INFO: compiled from: ObservableMap.java */
    static final class a<T, U> extends io.reactivex.internal.observers.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, ? extends U> f102411f;

        a(io.reactivex.i0<? super U> i0Var, qb.o<? super T, ? extends U> oVar) {
            super(i0Var);
            this.f102411f = oVar;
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
                this.f98655a.onNext(null);
                return;
            }
            try {
                U uApply = this.f102411f.apply(t10);
                io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
                this.f98655a.onNext((Object) uApply);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public U poll() throws Exception {
            T tPoll = this.f98657c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f102411f.apply(tPoll);
            io.reactivex.internal.functions.b.g(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public w1(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends U> oVar) {
        super(g0Var);
        this.f102410b = oVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super U> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102410b));
    }
}