package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleObserveOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f102894b;

    /* JADX INFO: compiled from: SingleObserveOn.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102895e = 3528003840217436037L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f102897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f102898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f102899d;

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.j0 j0Var) {
            this.f102896a = n0Var;
            this.f102897b = j0Var;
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
            this.f102899d = th;
            io.reactivex.internal.disposables.d.c(this, this.f102897b.f(this));
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f102896a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102898c = t10;
            io.reactivex.internal.disposables.d.c(this, this.f102897b.f(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f102899d;
            if (th != null) {
                this.f102896a.onError(th);
            } else {
                this.f102896a.onSuccess(this.f102898c);
            }
        }
    }

    public n0(io.reactivex.q0<T> q0Var, io.reactivex.j0 j0Var) {
        this.f102893a = q0Var;
        this.f102894b = j0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102893a.subscribe(new a(n0Var, this.f102894b));
    }
}