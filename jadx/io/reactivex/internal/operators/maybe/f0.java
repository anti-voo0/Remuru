package io.reactivex.internal.operators.maybe;

import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f100710b;

    /* JADX INFO: compiled from: MaybeFlatMapSingle.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100711c = 4827726964688405508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f100712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f100713b;

        a(io.reactivex.n0<? super R> n0Var, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
            this.f100712a = n0Var;
            this.f100713b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100712a.onError(new NoSuchElementException());
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100712a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100712a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.q0<? extends R> q0VarApply = this.f100713b.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                io.reactivex.q0<? extends R> q0Var = q0VarApply;
                if (isDisposed()) {
                    return;
                }
                q0Var.subscribe(new b(this, this.f100712a));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    /* JADX INFO: compiled from: MaybeFlatMapSingle.java */
    static final class b<R> implements io.reactivex.n0<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f100714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.n0<? super R> f100715b;

        b(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.n0<? super R> n0Var) {
            this.f100714a = atomicReference;
            this.f100715b = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f100715b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f100714a, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(R r10) {
            this.f100715b.onSuccess(r10);
        }
    }

    public f0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
        this.f100709a = yVar;
        this.f100710b = oVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        this.f100709a.subscribe(new a(n0Var, this.f100710b));
    }
}