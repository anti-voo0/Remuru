package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeFromSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n0<T> extends io.reactivex.s<T> implements rb.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f100837a;

    /* JADX INFO: compiled from: MaybeFromSingle.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100839b;

        a(io.reactivex.v<? super T> vVar) {
            this.f100838a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100839b.dispose();
            this.f100839b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100839b.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f100839b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100838a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100839b, cVar)) {
                this.f100839b = cVar;
                this.f100838a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f100839b = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100838a.onSuccess(t10);
        }
    }

    public n0(io.reactivex.q0<T> q0Var) {
        this.f100837a = q0Var;
    }

    @Override // rb.i
    public io.reactivex.q0<T> source() {
        return this.f100837a;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100837a.subscribe(new a(vVar));
    }
}