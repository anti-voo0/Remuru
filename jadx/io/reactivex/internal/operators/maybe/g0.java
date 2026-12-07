package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapSingleElement.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0<T, R> extends io.reactivex.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f100731b;

    /* JADX INFO: compiled from: MaybeFlatMapSingleElement.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100732c = 4827726964688405508L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f100733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f100734b;

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
            this.f100733a = vVar;
            this.f100734b = oVar;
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
            this.f100733a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100733a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100733a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.q0<? extends R> q0VarApply = this.f100734b.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                q0VarApply.subscribe(new b(this, this.f100733a));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    /* JADX INFO: compiled from: MaybeFlatMapSingleElement.java */
    static final class b<R> implements io.reactivex.n0<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f100735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.v<? super R> f100736b;

        b(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.v<? super R> vVar) {
            this.f100735a = atomicReference;
            this.f100736b = vVar;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f100736b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f100735a, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(R r10) {
            this.f100736b.onSuccess(r10);
        }
    }

    public g0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
        this.f100730a = yVar;
        this.f100731b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f100730a.subscribe(new a(vVar, this.f100731b));
    }
}