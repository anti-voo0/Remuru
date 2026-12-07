package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SingleDoFinally.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f102901b;

    /* JADX INFO: compiled from: SingleDoFinally.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102902d = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.a f102904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102905c;

        a(io.reactivex.n0<? super T> n0Var, qb.a aVar) {
            this.f102903a = n0Var;
            this.f102904b = aVar;
        }

        void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f102904b.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102905c.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102905c.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102903a.onError(th);
            a();
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102905c, cVar)) {
                this.f102905c = cVar;
                this.f102903a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102903a.onSuccess(t10);
            a();
        }
    }

    public o(io.reactivex.q0<T> q0Var, qb.a aVar) {
        this.f102900a = q0Var;
        this.f102901b = aVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102900a.subscribe(new a(n0Var, this.f102901b));
    }
}