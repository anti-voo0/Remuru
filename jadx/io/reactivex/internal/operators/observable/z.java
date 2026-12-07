package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102530b;

    /* JADX INFO: compiled from: ObservableConcatWithSingle.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102531d = -1953724749712440952L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.q0<? extends T> f102533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102534c;

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.q0<? extends T> q0Var) {
            this.f102532a = i0Var;
            this.f102533b = q0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102534c = true;
            io.reactivex.internal.disposables.d.c(this, null);
            io.reactivex.q0<? extends T> q0Var = this.f102533b;
            this.f102533b = null;
            q0Var.subscribe(this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102532a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102532a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (!io.reactivex.internal.disposables.d.f(this, cVar) || this.f102534c) {
                return;
            }
            this.f102532a.onSubscribe(this);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102532a.onNext(t10);
            this.f102532a.onComplete();
        }
    }

    public z(io.reactivex.b0<T> b0Var, io.reactivex.q0<? extends T> q0Var) {
        super(b0Var);
        this.f102530b = q0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102530b));
    }
}