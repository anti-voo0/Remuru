package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableMaterialize.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y1<T> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.a0<T>> {

    /* JADX INFO: compiled from: ObservableMaterialize.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.a0<T>> f102509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102510b;

        a(io.reactivex.i0<? super io.reactivex.a0<T>> i0Var) {
            this.f102509a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102510b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102510b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102509a.onNext(io.reactivex.a0.a());
            this.f102509a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102509a.onNext(io.reactivex.a0.b(th));
            this.f102509a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102509a.onNext(io.reactivex.a0.c(t10));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102510b, cVar)) {
                this.f102510b = cVar;
                this.f102509a.onSubscribe(this);
            }
        }
    }

    public y1(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.a0<T>> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}