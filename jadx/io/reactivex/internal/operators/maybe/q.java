package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeDoAfterSuccess.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f100861b;

    /* JADX INFO: compiled from: MaybeDoAfterSuccess.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f100863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100864c;

        a(io.reactivex.v<? super T> vVar, qb.g<? super T> gVar) {
            this.f100862a = vVar;
            this.f100863b = gVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100864c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100864c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100862a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100862a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100864c, cVar)) {
                this.f100864c = cVar;
                this.f100862a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100862a.onSuccess(t10);
            try {
                this.f100863b.accept(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }
    }

    public q(io.reactivex.y<T> yVar, qb.g<? super T> gVar) {
        super(yVar);
        this.f100861b = gVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100861b));
    }
}