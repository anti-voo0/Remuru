package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableUsing.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f4<T, D> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends D> f101491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super D, ? extends io.reactivex.g0<? extends T>> f101492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super D> f101493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f101494d;

    /* JADX INFO: compiled from: ObservableUsing.java */
    static final class a<T, D> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f101495f = 5904473792286235046L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final D f101497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.g<? super D> f101498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f101499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f101500e;

        a(io.reactivex.i0<? super T> i0Var, D d10, qb.g<? super D> gVar, boolean z10) {
            this.f101496a = i0Var;
            this.f101497b = d10;
            this.f101498c = gVar;
            this.f101499d = z10;
        }

        void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f101498c.accept(this.f101497b);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            a();
            this.f101500e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (!this.f101499d) {
                this.f101496a.onComplete();
                this.f101500e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f101498c.accept(this.f101497b);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f101496a.onError(th);
                    return;
                }
            }
            this.f101500e.dispose();
            this.f101496a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (!this.f101499d) {
                this.f101496a.onError(th);
                this.f101500e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f101498c.accept(this.f101497b);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f101500e.dispose();
            this.f101496a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101496a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101500e, cVar)) {
                this.f101500e = cVar;
                this.f101496a.onSubscribe(this);
            }
        }
    }

    public f4(Callable<? extends D> callable, qb.o<? super D, ? extends io.reactivex.g0<? extends T>> oVar, qb.g<? super D> gVar, boolean z10) {
        this.f101491a = callable;
        this.f101492b = oVar;
        this.f101493c = gVar;
        this.f101494d = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        try {
            D dCall = this.f101491a.call();
            try {
                io.reactivex.g0<? extends T> g0VarApply = this.f101492b.apply(dCall);
                io.reactivex.internal.functions.b.g(g0VarApply, "The sourceSupplier returned a null ObservableSource");
                g0VarApply.b(new a(i0Var, dCall, this.f101493c, this.f101494d));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                try {
                    this.f101493c.accept(dCall);
                    io.reactivex.internal.disposables.e.k(th, i0Var);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.internal.disposables.e.k(new CompositeException(th, th2), i0Var);
                }
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            io.reactivex.internal.disposables.e.k(th3, i0Var);
        }
    }
}