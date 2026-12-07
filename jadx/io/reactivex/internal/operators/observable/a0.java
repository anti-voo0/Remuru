package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableCount.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T> extends io.reactivex.internal.operators.observable.a<T, Long> {

    /* JADX INFO: compiled from: ObservableCount.java */
    static final class a implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Long> f101222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f101224c;

        a(io.reactivex.i0<? super Long> i0Var) {
            this.f101222a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101223b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101223b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101222a.onNext(Long.valueOf(this.f101224c));
            this.f101222a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101222a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            this.f101224c++;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101223b, cVar)) {
                this.f101223b = cVar;
                this.f101222a.onSubscribe(this);
            }
        }
    }

    public a0(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super Long> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}