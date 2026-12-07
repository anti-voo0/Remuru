package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleFlatMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<T, R> extends io.reactivex.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f102796b;

    /* JADX INFO: compiled from: SingleFlatMapMaybe.java */
    static final class a<R> implements io.reactivex.v<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.v<? super R> f102798b;

        a(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.v<? super R> vVar) {
            this.f102797a = atomicReference;
            this.f102798b = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f102798b.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f102798b.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f102797a, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(R r10) {
            this.f102798b.onSuccess(r10);
        }
    }

    /* JADX INFO: compiled from: SingleFlatMapMaybe.java */
    static final class b<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102799c = -5843758257109742742L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f102800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f102801b;

        b(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar) {
            this.f102800a = vVar;
            this.f102801b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102800a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f102800a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                io.reactivex.y<? extends R> yVarApply = this.f102801b.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                io.reactivex.y<? extends R> yVar = yVarApply;
                if (isDisposed()) {
                    return;
                }
                yVar.subscribe(new a(this, this.f102800a));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    public b0(io.reactivex.q0<? extends T> q0Var, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar) {
        this.f102796b = oVar;
        this.f102795a = q0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f102795a.subscribe(new b(vVar, this.f102796b));
    }
}