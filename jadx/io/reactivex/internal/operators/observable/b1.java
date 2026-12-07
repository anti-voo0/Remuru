package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFlattenIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b1<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f101296b;

    /* JADX INFO: compiled from: ObservableFlattenIterable.java */
    static final class a<T, R> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f101298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101299c;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f101297a = i0Var;
            this.f101298b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101299c.dispose();
            this.f101299c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101299c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.disposables.c cVar = this.f101299c;
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar) {
                return;
            }
            this.f101299c = dVar;
            this.f101297a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.disposables.c cVar = this.f101299c;
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101299c = dVar;
                this.f101297a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101299c == io.reactivex.internal.disposables.d.DISPOSED) {
                return;
            }
            try {
                io.reactivex.i0<? super R> i0Var = this.f101297a;
                for (R r10 : this.f101298b.apply(t10)) {
                    try {
                        try {
                            io.reactivex.internal.functions.b.g(r10, "The iterator returned a null value");
                            i0Var.onNext(r10);
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f101299c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f101299c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f101299c.dispose();
                onError(th3);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101299c, cVar)) {
                this.f101299c = cVar;
                this.f101297a.onSubscribe(this);
            }
        }
    }

    public b1(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
        super(g0Var);
        this.f101296b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101296b));
    }
}