package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableHide.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l1<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: compiled from: ObservableHide.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101812b;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101811a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101812b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101812b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101811a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101811a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101811a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101812b, cVar)) {
                this.f101812b = cVar;
                this.f101811a.onSubscribe(this);
            }
        }
    }

    public l1(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}