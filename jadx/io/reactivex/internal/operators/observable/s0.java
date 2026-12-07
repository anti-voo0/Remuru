package io.reactivex.internal.operators.observable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAtSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s0<T> extends io.reactivex.k0<T> implements rb.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f102173c;

    /* JADX INFO: compiled from: ObservableElementAtSingle.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final T f102176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102177d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f102178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f102179f;

        a(io.reactivex.n0<? super T> n0Var, long j10, T t10) {
            this.f102174a = n0Var;
            this.f102175b = j10;
            this.f102176c = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102177d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102177d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102179f) {
                return;
            }
            this.f102179f = true;
            T t10 = this.f102176c;
            if (t10 != null) {
                this.f102174a.onSuccess(t10);
            } else {
                this.f102174a.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102179f) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102179f = true;
                this.f102174a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102179f) {
                return;
            }
            long j10 = this.f102178e;
            if (j10 != this.f102175b) {
                this.f102178e = j10 + 1;
                return;
            }
            this.f102179f = true;
            this.f102177d.dispose();
            this.f102174a.onSuccess(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102177d, cVar)) {
                this.f102177d = cVar;
                this.f102174a.onSubscribe(this);
            }
        }
    }

    public s0(io.reactivex.g0<T> g0Var, long j10, T t10) {
        this.f102171a = g0Var;
        this.f102172b = j10;
        this.f102173c = t10;
    }

    @Override // rb.d
    public io.reactivex.b0<T> a() {
        return io.reactivex.plugins.a.R(new q0(this.f102171a, this.f102172b, this.f102173c, true));
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102171a.b(new a(n0Var, this.f102172b, this.f102173c));
    }
}