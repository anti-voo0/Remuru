package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoFinally.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f101905b;

    /* JADX INFO: compiled from: ObservableDoFinally.java */
    static final class a<T> extends io.reactivex.internal.observers.b<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f101906g = 4109457741734051389L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.a f101908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f101909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        rb.j<T> f101910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f101911f;

        a(io.reactivex.i0<? super T> i0Var, qb.a aVar) {
            this.f101907b = i0Var;
            this.f101908c = aVar;
        }

        void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f101908c.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // rb.o
        public void clear() {
            this.f101910e.clear();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101909d.dispose();
            a();
        }

        @Override // rb.k
        public int e(int i10) {
            rb.j<T> jVar = this.f101910e;
            if (jVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int iE = jVar.e(i10);
            if (iE != 0) {
                this.f101911f = iE == 1;
            }
            return iE;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101909d.isDisposed();
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101910e.isEmpty();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101907b.onComplete();
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101907b.onError(th);
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101907b.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101909d, cVar)) {
                this.f101909d = cVar;
                if (cVar instanceof rb.j) {
                    this.f101910e = (rb.j) cVar;
                }
                this.f101907b.onSubscribe(this);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f101910e.poll();
            if (tPoll == null && this.f101911f) {
                a();
            }
            return tPoll;
        }
    }

    public n0(io.reactivex.g0<T> g0Var, qb.a aVar) {
        super(g0Var);
        this.f101905b = aVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101905b));
    }
}