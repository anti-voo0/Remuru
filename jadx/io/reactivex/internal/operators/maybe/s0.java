package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeIsEmptySingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s0<T> extends io.reactivex.k0<Boolean> implements rb.f<T>, rb.c<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100884a;

    /* JADX INFO: compiled from: MaybeIsEmptySingle.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f100885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100886b;

        a(io.reactivex.n0<? super Boolean> n0Var) {
            this.f100885a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100886b.dispose();
            this.f100886b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100886b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100886b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100885a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100886b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100885a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100886b, cVar)) {
                this.f100886b = cVar;
                this.f100885a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100886b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100885a.onSuccess(Boolean.FALSE);
        }
    }

    public s0(io.reactivex.y<T> yVar) {
        this.f100884a = yVar;
    }

    @Override // rb.c
    public io.reactivex.s<Boolean> b() {
        return io.reactivex.plugins.a.Q(new r0(this.f100884a));
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100884a;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f100884a.subscribe(new a(n0Var));
    }
}