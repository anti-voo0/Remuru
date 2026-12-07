package io.reactivex.internal.operators.observable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableLastSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u1<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f102296b;

    /* JADX INFO: compiled from: ObservableLastSingle.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f102298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f102300d;

        a(io.reactivex.n0<? super T> n0Var, T t10) {
            this.f102297a = n0Var;
            this.f102298b = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102299c.dispose();
            this.f102299c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102299c == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102299c = io.reactivex.internal.disposables.d.DISPOSED;
            T t10 = this.f102300d;
            if (t10 != null) {
                this.f102300d = null;
                this.f102297a.onSuccess(t10);
                return;
            }
            T t11 = this.f102298b;
            if (t11 != null) {
                this.f102297a.onSuccess(t11);
            } else {
                this.f102297a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102299c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f102300d = null;
            this.f102297a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102300d = t10;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102299c, cVar)) {
                this.f102299c = cVar;
                this.f102297a.onSubscribe(this);
            }
        }
    }

    public u1(io.reactivex.g0<T> g0Var, T t10) {
        this.f102295a = g0Var;
        this.f102296b = t10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102295a.b(new a(n0Var, this.f102296b));
    }
}