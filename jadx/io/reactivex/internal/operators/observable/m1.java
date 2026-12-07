package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableIgnoreElements.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m1<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: compiled from: ObservableIgnoreElements.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101854b;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101853a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101854b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101854b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101853a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101853a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f101854b = cVar;
            this.f101853a.onSubscribe(this);
        }
    }

    public m1(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}