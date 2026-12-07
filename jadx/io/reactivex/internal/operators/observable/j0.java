package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDetach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: compiled from: ObservableDetach.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        io.reactivex.i0<? super T> f101658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f101659b;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101658a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.disposables.c cVar = this.f101659b;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f101659b = hVar;
            this.f101658a = hVar;
            cVar.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101659b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.i0<? super T> i0Var = this.f101658a;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f101659b = hVar;
            this.f101658a = hVar;
            i0Var.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.i0<? super T> i0Var = this.f101658a;
            io.reactivex.internal.util.h hVar = io.reactivex.internal.util.h.INSTANCE;
            this.f101659b = hVar;
            this.f101658a = hVar;
            i0Var.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101658a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101659b, cVar)) {
                this.f101659b = cVar;
                this.f101658a.onSubscribe(this);
            }
        }
    }

    public j0(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}