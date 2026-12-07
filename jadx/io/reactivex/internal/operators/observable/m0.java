package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoAfterNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f101851b;

    /* JADX INFO: compiled from: ObservableDoAfterNext.java */
    static final class a<T> extends io.reactivex.internal.observers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.g<? super T> f101852f;

        a(io.reactivex.i0<? super T> i0Var, qb.g<? super T> gVar) {
            super(i0Var);
            this.f101852f = gVar;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f98655a.onNext((Object) t10);
            if (this.f98659e == 0) {
                try {
                    this.f101852f.accept(t10);
                } catch (Throwable th) {
                    d(th);
                }
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f98657c.poll();
            if (tPoll != null) {
                this.f101852f.accept(tPoll);
            }
            return tPoll;
        }
    }

    public m0(io.reactivex.g0<T> g0Var, qb.g<? super T> gVar) {
        super(g0Var);
        this.f101851b = gVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101851b));
    }
}