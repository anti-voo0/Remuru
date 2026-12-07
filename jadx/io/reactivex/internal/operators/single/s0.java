package io.reactivex.internal.operators.single;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleTimeout.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f102950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102951e;

    /* JADX INFO: compiled from: SingleTimeout.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, Runnable, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102952g = 37497744973048446L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102954b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1132a<T> f102955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.q0<? extends T> f102956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f102957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final TimeUnit f102958f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.single.s0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SingleTimeout.java */
        static final class C1132a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102959b = 2071387740092105509L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.n0<? super T> f102960a;

            C1132a(io.reactivex.n0<? super T> n0Var) {
                this.f102960a = n0Var;
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f102960a.onError(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(T t10) {
                this.f102960a.onSuccess(t10);
            }
        }

        a(io.reactivex.n0<? super T> n0Var, io.reactivex.q0<? extends T> q0Var, long j10, TimeUnit timeUnit) {
            this.f102953a = n0Var;
            this.f102956d = q0Var;
            this.f102957e = j10;
            this.f102958f = timeUnit;
            if (q0Var != null) {
                this.f102955c = new C1132a<>(n0Var);
            } else {
                this.f102955c = null;
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.d.a(this.f102954b);
            C1132a<T> c1132a = this.f102955c;
            if (c1132a != null) {
                io.reactivex.internal.disposables.d.a(c1132a);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar || !compareAndSet(cVar, dVar)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f102954b);
                this.f102953a.onError(th);
            }
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar || !compareAndSet(cVar, dVar)) {
                return;
            }
            io.reactivex.internal.disposables.d.a(this.f102954b);
            this.f102953a.onSuccess(t10);
        }

        @Override // java.lang.Runnable
        public void run() {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar || !compareAndSet(cVar, dVar)) {
                return;
            }
            if (cVar != null) {
                cVar.dispose();
            }
            io.reactivex.q0<? extends T> q0Var = this.f102956d;
            if (q0Var == null) {
                this.f102953a.onError(new TimeoutException(io.reactivex.internal.util.k.e(this.f102957e, this.f102958f)));
            } else {
                this.f102956d = null;
                q0Var.subscribe(this.f102955c);
            }
        }
    }

    public s0(io.reactivex.q0<T> q0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, io.reactivex.q0<? extends T> q0Var2) {
        this.f102947a = q0Var;
        this.f102948b = j10;
        this.f102949c = timeUnit;
        this.f102950d = j0Var;
        this.f102951e = q0Var2;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        a aVar = new a(n0Var, this.f102951e, this.f102948b, this.f102949c);
        n0Var.onSubscribe(aVar);
        io.reactivex.internal.disposables.d.c(aVar.f102954b, this.f102950d.g(aVar, this.f102948b, this.f102949c));
        this.f102947a.subscribe(aVar);
    }
}