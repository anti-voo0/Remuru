package io.reactivex.internal.operators.maybe;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MaybeToSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p1<T> extends io.reactivex.k0<T> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f100857b;

    /* JADX INFO: compiled from: MaybeToSingle.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f100858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f100859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100860c;

        a(io.reactivex.n0<? super T> n0Var, T t10) {
            this.f100858a = n0Var;
            this.f100859b = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100860c.dispose();
            this.f100860c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100860c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100860c = io.reactivex.internal.disposables.d.DISPOSED;
            T t10 = this.f100859b;
            if (t10 != null) {
                this.f100858a.onSuccess(t10);
            } else {
                this.f100858a.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100860c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100858a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100860c, cVar)) {
                this.f100860c = cVar;
                this.f100858a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100860c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100858a.onSuccess(t10);
        }
    }

    public p1(io.reactivex.y<T> yVar, T t10) {
        this.f100856a = yVar;
        this.f100857b = t10;
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100856a;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f100856a.subscribe(new a(n0Var, this.f100857b));
    }
}