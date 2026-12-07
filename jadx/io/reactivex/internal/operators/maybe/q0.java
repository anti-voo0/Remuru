package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeIgnoreElementCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q0<T> extends io.reactivex.c implements rb.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100865a;

    /* JADX INFO: compiled from: MaybeIgnoreElementCompletable.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f100866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100867b;

        a(io.reactivex.f fVar) {
            this.f100866a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100867b.dispose();
            this.f100867b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100867b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100867b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100866a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100867b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100866a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100867b, cVar)) {
                this.f100867b = cVar;
                this.f100866a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100867b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100866a.onComplete();
        }
    }

    public q0(io.reactivex.y<T> yVar) {
        this.f100865a = yVar;
    }

    @Override // rb.c
    public io.reactivex.s<T> b() {
        return io.reactivex.plugins.a.Q(new p0(this.f100865a));
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f100865a.subscribe(new a(fVar));
    }
}