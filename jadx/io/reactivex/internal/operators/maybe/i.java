package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeCount.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends io.reactivex.k0<Long> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100761a;

    /* JADX INFO: compiled from: MaybeCount.java */
    static final class a implements io.reactivex.v<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Long> f100762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100763b;

        a(io.reactivex.n0<? super Long> n0Var) {
            this.f100762a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100763b.dispose();
            this.f100763b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100763b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100763b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100762a.onSuccess(0L);
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100763b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100762a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100763b, cVar)) {
                this.f100763b = cVar;
                this.f100762a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(Object obj) {
            this.f100763b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100762a.onSuccess(1L);
        }
    }

    public i(io.reactivex.y<T> yVar) {
        this.f100761a = yVar;
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100761a;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Long> n0Var) {
        this.f100761a.subscribe(new a(n0Var));
    }
}