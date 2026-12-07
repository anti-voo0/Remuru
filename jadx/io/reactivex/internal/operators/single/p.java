package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleDoOnDispose.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f102912b;

    /* JADX INFO: compiled from: SingleDoOnDispose.java */
    static final class a<T> extends AtomicReference<qb.a> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102913c = -8583764624474935784L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102915b;

        a(io.reactivex.n0<? super T> n0Var, qb.a aVar) {
            this.f102914a = n0Var;
            lazySet(aVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            qb.a andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
                this.f102915b.dispose();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102915b.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102914a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102915b, cVar)) {
                this.f102915b = cVar;
                this.f102914a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102914a.onSuccess(t10);
        }
    }

    public p(io.reactivex.q0<T> q0Var, qb.a aVar) {
        this.f102911a = q0Var;
        this.f102912b = aVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102911a.subscribe(new a(n0Var, this.f102912b));
    }
}