package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeIsEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r0<T> extends io.reactivex.internal.operators.maybe.a<T, Boolean> {

    /* JADX INFO: compiled from: MaybeIsEmpty.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super Boolean> f100873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100874b;

        a(io.reactivex.v<? super Boolean> vVar) {
            this.f100873a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100874b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100874b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100873a.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100873a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100874b, cVar)) {
                this.f100874b = cVar;
                this.f100873a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100873a.onSuccess(Boolean.FALSE);
        }
    }

    public r0(io.reactivex.y<T> yVar) {
        super(yVar);
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super Boolean> vVar) {
        this.f100599a.subscribe(new a(vVar));
    }
}