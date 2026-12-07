package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeIgnoreElement.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: compiled from: MaybeIgnoreElement.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100855b;

        a(io.reactivex.v<? super T> vVar) {
            this.f100854a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100855b.dispose();
            this.f100855b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100855b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100855b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100854a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100855b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100854a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100855b, cVar)) {
                this.f100855b = cVar;
                this.f100854a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100855b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100854a.onComplete();
        }
    }

    public p0(io.reactivex.y<T> yVar) {
        super(yVar);
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar));
    }
}