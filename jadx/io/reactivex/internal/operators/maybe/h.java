package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeContains.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends io.reactivex.k0<Boolean> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f100745b;

    /* JADX INFO: compiled from: MaybeContains.java */
    static final class a implements io.reactivex.v<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f100746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f100747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100748c;

        a(io.reactivex.n0<? super Boolean> n0Var, Object obj) {
            this.f100746a = n0Var;
            this.f100747b = obj;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100748c.dispose();
            this.f100748c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100748c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100748c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100746a.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100748c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100746a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100748c, cVar)) {
                this.f100748c = cVar;
                this.f100746a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(Object obj) {
            this.f100748c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100746a.onSuccess(Boolean.valueOf(io.reactivex.internal.functions.b.c(obj, this.f100747b)));
        }
    }

    public h(io.reactivex.y<T> yVar, Object obj) {
        this.f100744a = yVar;
        this.f100745b = obj;
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100744a;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f100744a.subscribe(new a(n0Var, this.f100745b));
    }
}