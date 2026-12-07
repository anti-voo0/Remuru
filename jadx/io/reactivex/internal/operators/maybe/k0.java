package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeFromCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k0<T> extends io.reactivex.s<T> implements rb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f100787a;

    /* JADX INFO: compiled from: MaybeFromCompletable.java */
    static final class a<T> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100789b;

        a(io.reactivex.v<? super T> vVar) {
            this.f100788a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100789b.dispose();
            this.f100789b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100789b.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f100789b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100788a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f100789b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100788a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100789b, cVar)) {
                this.f100789b = cVar;
                this.f100788a.onSubscribe(this);
            }
        }
    }

    public k0(io.reactivex.i iVar) {
        this.f100787a = iVar;
    }

    @Override // rb.e
    public io.reactivex.i source() {
        return this.f100787a;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100787a.subscribe(new a(vVar));
    }
}