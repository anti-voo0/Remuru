package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleDelayWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T, U> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<U> f102863b;

    /* JADX INFO: compiled from: SingleDelayWithSingle.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<U>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102864c = -8565274649390031272L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.q0<T> f102866b;

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.q0<T> q0Var) {
            this.f102865a = n0Var;
            this.f102866b = q0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102865a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f102865a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(U u10) {
            this.f102866b.subscribe(new io.reactivex.internal.observers.z(this, this.f102865a));
        }
    }

    public j(io.reactivex.q0<T> q0Var, io.reactivex.q0<U> q0Var2) {
        this.f102862a = q0Var;
        this.f102863b = q0Var2;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102863b.subscribe(new a(n0Var, this.f102862a));
    }
}