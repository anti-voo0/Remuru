package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleDelayWithObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T, U> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<U> f102847b;

    /* JADX INFO: compiled from: SingleDelayWithObservable.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<U>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102848d = -8565274649390031272L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.q0<T> f102850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102851c;

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.q0<T> q0Var) {
            this.f102849a = n0Var;
            this.f102850b = q0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102851c) {
                return;
            }
            this.f102851c = true;
            this.f102850b.subscribe(new io.reactivex.internal.observers.z(this, this.f102849a));
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102851c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102851c = true;
                this.f102849a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(U u10) {
            get().dispose();
            onComplete();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.e(this, cVar)) {
                this.f102849a.onSubscribe(this);
            }
        }
    }

    public h(io.reactivex.q0<T> q0Var, io.reactivex.g0<U> g0Var) {
        this.f102846a = q0Var;
        this.f102847b = g0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102847b.b(new a(n0Var, this.f102846a));
    }
}