package io.reactivex.internal.operators.observable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableSingleSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g3<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f101538b;

    /* JADX INFO: compiled from: ObservableSingleSingle.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f101539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f101540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f101542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101543e;

        a(io.reactivex.n0<? super T> n0Var, T t10) {
            this.f101539a = n0Var;
            this.f101540b = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101541c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101541c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101543e) {
                return;
            }
            this.f101543e = true;
            T t10 = this.f101542d;
            this.f101542d = null;
            if (t10 == null) {
                t10 = this.f101540b;
            }
            if (t10 != null) {
                this.f101539a.onSuccess(t10);
            } else {
                this.f101539a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101543e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101543e = true;
                this.f101539a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101543e) {
                return;
            }
            if (this.f101542d == null) {
                this.f101542d = t10;
                return;
            }
            this.f101543e = true;
            this.f101541c.dispose();
            this.f101539a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101541c, cVar)) {
                this.f101541c = cVar;
                this.f101539a.onSubscribe(this);
            }
        }
    }

    public g3(io.reactivex.g0<? extends T> g0Var, T t10) {
        this.f101537a = g0Var;
        this.f101538b = t10;
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f101537a.b(new a(n0Var, this.f101538b));
    }
}