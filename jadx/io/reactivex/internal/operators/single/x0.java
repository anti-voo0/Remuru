package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleUsing.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x0<T, U> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<U> f103001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super U, ? extends io.reactivex.q0<? extends T>> f103002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super U> f103003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f103004d;

    /* JADX INFO: compiled from: SingleUsing.java */
    static final class a<T, U> extends AtomicReference<Object> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f103005e = -5331524057054083935L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f103006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super U> f103007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f103008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f103009d;

        a(io.reactivex.n0<? super T> n0Var, U u10, boolean z10, qb.g<? super U> gVar) {
            super(u10);
            this.f103006a = n0Var;
            this.f103008c = z10;
            this.f103007b = gVar;
        }

        void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f103007b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f103009d.dispose();
            this.f103009d = io.reactivex.internal.disposables.d.DISPOSED;
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103009d.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f103009d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f103008c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f103007b.accept(andSet);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f103006a.onError(th);
            if (this.f103008c) {
                return;
            }
            a();
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f103009d, cVar)) {
                this.f103009d = cVar;
                this.f103006a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f103009d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f103008c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f103007b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f103006a.onError(th);
                    return;
                }
            }
            this.f103006a.onSuccess(t10);
            if (this.f103008c) {
                return;
            }
            a();
        }
    }

    public x0(Callable<U> callable, qb.o<? super U, ? extends io.reactivex.q0<? extends T>> oVar, qb.g<? super U> gVar, boolean z10) {
        this.f103001a = callable;
        this.f103002b = oVar;
        this.f103003c = gVar;
        this.f103004d = z10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        try {
            U uCall = this.f103001a.call();
            try {
                io.reactivex.q0<? extends T> q0VarApply = this.f103002b.apply(uCall);
                io.reactivex.internal.functions.b.g(q0VarApply, "The singleFunction returned a null SingleSource");
                q0VarApply.subscribe(new a(n0Var, uCall, this.f103004d, this.f103003c));
            } catch (Throwable th) {
                th = th;
                io.reactivex.exceptions.a.b(th);
                if (this.f103004d) {
                    try {
                        this.f103003c.accept(uCall);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                io.reactivex.internal.disposables.e.l(th, n0Var);
                if (this.f103004d) {
                    return;
                }
                try {
                    this.f103003c.accept(uCall);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    io.reactivex.plugins.a.Y(th3);
                }
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            io.reactivex.internal.disposables.e.l(th4, n0Var);
        }
    }
}