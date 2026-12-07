package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleFlatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f102995b;

    /* JADX INFO: compiled from: SingleFlatMap.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102996c = 3258103020495908596L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super R> f102997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f102998b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.single.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleFlatMap.java */
        static final class C1133a<R> implements io.reactivex.n0<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final AtomicReference<io.reactivex.disposables.c> f102999a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final io.reactivex.n0<? super R> f103000b;

            C1133a(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.n0<? super R> n0Var) {
                this.f102999a = atomicReference;
                this.f103000b = n0Var;
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f103000b.onError(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this.f102999a, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                this.f103000b.onSuccess(r10);
            }
        }

        a(io.reactivex.n0<? super R> n0Var, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
            this.f102997a = n0Var;
            this.f102998b = oVar;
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
            this.f102997a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f102997a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                io.reactivex.q0<? extends R> q0VarApply = this.f102998b.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The single returned by the mapper is null");
                io.reactivex.q0<? extends R> q0Var = q0VarApply;
                if (isDisposed()) {
                    return;
                }
                q0Var.subscribe(new C1133a(this, this.f102997a));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102997a.onError(th);
            }
        }
    }

    public x(io.reactivex.q0<? extends T> q0Var, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar) {
        this.f102995b = oVar;
        this.f102994a = q0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        this.f102994a.subscribe(new a(n0Var, this.f102995b));
    }
}