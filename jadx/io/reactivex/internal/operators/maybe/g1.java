package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeSwitchIfEmptySingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g1<T> extends io.reactivex.k0<T> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f100738b;

    /* JADX INFO: compiled from: MaybeSwitchIfEmptySingle.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100739c = 4603919676453758899L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f100740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.q0<? extends T> f100741b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.g1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeSwitchIfEmptySingle.java */
        static final class C1092a<T> implements io.reactivex.n0<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.n0<? super T> f100742a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final AtomicReference<io.reactivex.disposables.c> f100743b;

            C1092a(io.reactivex.n0<? super T> n0Var, AtomicReference<io.reactivex.disposables.c> atomicReference) {
                this.f100742a = n0Var;
                this.f100743b = atomicReference;
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f100742a.onError(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this.f100743b, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(T t10) {
                this.f100742a.onSuccess(t10);
            }
        }

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.q0<? extends T> q0Var) {
            this.f100740a = n0Var;
            this.f100741b = q0Var;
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
            io.reactivex.disposables.c cVar = get();
            if (cVar == io.reactivex.internal.disposables.d.DISPOSED || !compareAndSet(cVar, null)) {
                return;
            }
            this.f100741b.subscribe(new C1092a(this.f100740a, this));
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100740a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100740a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100740a.onSuccess(t10);
        }
    }

    public g1(io.reactivex.y<T> yVar, io.reactivex.q0<? extends T> q0Var) {
        this.f100737a = yVar;
        this.f100738b = q0Var;
    }

    @Override // rb.f
    public io.reactivex.y<T> source() {
        return this.f100737a;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f100737a.subscribe(new a(n0Var, this.f100738b));
    }
}