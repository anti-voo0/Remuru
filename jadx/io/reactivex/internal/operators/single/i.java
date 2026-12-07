package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleDelayWithPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T, U> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f102855b;

    /* JADX INFO: compiled from: SingleDelayWithPublisher.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.q<U>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102856e = -8565274649390031272L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.q0<T> f102858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f102860d;

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.q0<T> q0Var) {
            this.f102857a = n0Var;
            this.f102858b = q0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102860d.cancel();
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102859c) {
                return;
            }
            this.f102859c = true;
            this.f102858b.subscribe(new io.reactivex.internal.observers.z(this, this.f102857a));
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102859c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102859c = true;
                this.f102857a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(U u10) {
            this.f102860d.cancel();
            onComplete();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102860d, wVar)) {
                this.f102860d = wVar;
                this.f102857a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public i(io.reactivex.q0<T> q0Var, org.reactivestreams.u<U> uVar) {
        this.f102854a = q0Var;
        this.f102855b = uVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102855b.subscribe(new a(n0Var, this.f102854a));
    }
}