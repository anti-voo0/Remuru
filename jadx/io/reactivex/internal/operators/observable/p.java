package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T, U extends Collection<? super T>, B> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<B> f102017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<U> f102018c;

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.observers.e<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U, B> f102019b;

        a(b<T, U, B> bVar) {
            this.f102019b = bVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102019b.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102019b.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(B b10) {
            this.f102019b.i();
        }
    }

    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.observers.v<T, U, U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {
        final Callable<U> M;
        final io.reactivex.g0<B> Q;
        io.reactivex.disposables.c X;
        io.reactivex.disposables.c Y;
        U Z;

        b(io.reactivex.i0<? super U> i0Var, Callable<U> callable, io.reactivex.g0<B> g0Var) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.M = callable;
            this.Q = g0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.Y.dispose();
            this.X.dispose();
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
            try {
                U uCall = this.M.call();
                io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        U u11 = this.Z;
                        if (u11 == null) {
                            return;
                        }
                        this.Z = u10;
                        f(u11, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                dispose();
                this.F.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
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
                try {
                    U uCall = this.M.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.Z = uCall;
                    a aVar = new a(this);
                    this.Y = aVar;
                    this.F.onSubscribe(this);
                    if (this.H) {
                        return;
                    }
                    this.Q.b(aVar);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.H = true;
                    cVar.dispose();
                    io.reactivex.internal.disposables.e.k(th, this.F);
                }
            }
        }
    }

    public p(io.reactivex.g0<T> g0Var, io.reactivex.g0<B> g0Var2, Callable<U> callable) {
        super(g0Var);
        this.f102017b = g0Var2;
        this.f102018c = callable;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        this.f101221a.b(new b(new io.reactivex.observers.m(i0Var, false), this.f102018c, this.f102017b));
    }
}