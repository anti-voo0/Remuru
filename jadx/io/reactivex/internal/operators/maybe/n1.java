package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeToObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n1<T> extends io.reactivex.b0<T> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100840a;

    /* JADX INFO: compiled from: MaybeToObservable.java */
    static final class a<T> extends io.reactivex.internal.observers.l<T> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f100841k = 7603343402964826922L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        io.reactivex.disposables.c f100842j;

        a(io.reactivex.i0<? super T> i0Var) {
            super(i0Var);
        }

        @Override // io.reactivex.internal.observers.l, io.reactivex.disposables.c
        public void dispose() {
            super.dispose();
            this.f100842j.dispose();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            d(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100842j, cVar)) {
                this.f100842j = cVar;
                this.f98688b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            b(t10);
        }
    }

    public n1(io.reactivex.y<T> yVar) {
        this.f100840a = yVar;
    }

    public static <T> io.reactivex.v<T> h8(io.reactivex.i0<? super T> i0Var) {
        return new a(i0Var);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f100840a.subscribe(new a(i0Var));
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100840a;
    }
}