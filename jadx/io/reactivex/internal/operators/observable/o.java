package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T, U extends Collection<? super T>, B> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends io.reactivex.g0<B>> f101944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<U> f101945c;

    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.observers.e<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U, B> f101946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101947c;

        a(b<T, U, B> bVar) {
            this.f101946b = bVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101947c) {
                return;
            }
            this.f101947c = true;
            this.f101946b.j();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101947c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101947c = true;
                this.f101946b.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(B b10) {
            if (this.f101947c) {
                return;
            }
            this.f101947c = true;
            dispose();
            this.f101946b.j();
        }
    }

    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.observers.v<T, U, U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {
        final Callable<U> M;
        final Callable<? extends io.reactivex.g0<B>> Q;
        io.reactivex.disposables.c X;
        final AtomicReference<io.reactivex.disposables.c> Y;
        U Z;

        b(io.reactivex.i0<? super U> i0Var, Callable<U> callable, Callable<? extends io.reactivex.g0<B>> callable2) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.Y = new AtomicReference<>();
            this.M = callable;
            this.Q = callable2;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.X.dispose();
            i();
            if (b()) {
                this.G.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.v, io.reactivex.internal.util.r
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(io.reactivex.i0<? super U> i0Var, U u10) {
            this.F.onNext((Object) u10);
        }

        void i() {
            io.reactivex.internal.disposables.d.a(this.Y);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        void j() {
            try {
                U uCall = this.M.call();
                io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                U u10 = uCall;
                try {
                    io.reactivex.g0<B> g0VarCall = this.Q.call();
                    io.reactivex.internal.functions.b.g(g0VarCall, "The boundary ObservableSource supplied is null");
                    io.reactivex.g0<B> g0Var = g0VarCall;
                    a aVar = new a(this);
                    if (io.reactivex.internal.disposables.d.c(this.Y, aVar)) {
                        synchronized (this) {
                            try {
                                U u11 = this.Z;
                                if (u11 == null) {
                                    return;
                                }
                                this.Z = u10;
                                g0Var.b(aVar);
                                f(u11, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.H = true;
                    this.X.dispose();
                    this.F.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                dispose();
                this.F.onError(th3);
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            synchronized (this) {
                try {
                    U u10 = this.Z;
                    if (u10 == null) {
                        return;
                    }
                    this.Z = null;
                    this.G.offer(u10);
                    this.I = true;
                    if (b()) {
                        io.reactivex.internal.util.v.d(this.G, this.F, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            dispose();
            this.F.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.Z;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.X, cVar)) {
                this.X = cVar;
                io.reactivex.i0<? super V> i0Var = this.F;
                try {
                    U uCall = this.M.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.Z = uCall;
                    try {
                        io.reactivex.g0<B> g0VarCall = this.Q.call();
                        io.reactivex.internal.functions.b.g(g0VarCall, "The boundary ObservableSource supplied is null");
                        io.reactivex.g0<B> g0Var = g0VarCall;
                        a aVar = new a(this);
                        this.Y.set(aVar);
                        i0Var.onSubscribe(this);
                        if (this.H) {
                            return;
                        }
                        g0Var.b(aVar);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.H = true;
                        cVar.dispose();
                        io.reactivex.internal.disposables.e.k(th, i0Var);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.H = true;
                    cVar.dispose();
                    io.reactivex.internal.disposables.e.k(th2, i0Var);
                }
            }
        }
    }

    public o(io.reactivex.g0<T> g0Var, Callable<? extends io.reactivex.g0<B>> callable, Callable<U> callable2) {
        super(g0Var);
        this.f101944b = callable;
        this.f101945c = callable2;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        this.f101221a.b(new b(new io.reactivex.observers.m(i0Var, false), this.f101945c, this.f101944b));
    }
}