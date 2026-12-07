package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableScalarXMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z2 {

    /* JADX INFO: compiled from: ObservableScalarXMap.java */
    public static final class a<T> extends AtomicInteger implements rb.j<T>, Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102559c = 3880992722410194083L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f102560d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f102561e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f102562f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f102563g = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f102565b;

        public a(io.reactivex.i0<? super T> i0Var, T t10) {
            this.f102564a = i0Var;
            this.f102565b = t10;
        }

        @Override // rb.o
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            set(3);
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // rb.o
        public boolean f(T t10, T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // rb.o
        public boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f102565b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f102564a.onNext(this.f102565b);
                if (get() == 2) {
                    lazySet(3);
                    this.f102564a.onComplete();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableScalarXMap.java */
    static final class b<T, R> extends io.reactivex.b0<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f102566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102567b;

        b(T t10, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar) {
            this.f102566a = t10;
            this.f102567b = oVar;
        }

        @Override // io.reactivex.b0
        public void H5(io.reactivex.i0<? super R> i0Var) {
            try {
                io.reactivex.g0<? extends R> g0VarApply = this.f102567b.apply(this.f102566a);
                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                io.reactivex.g0<? extends R> g0Var = g0VarApply;
                if (!(g0Var instanceof Callable)) {
                    g0Var.b(i0Var);
                    return;
                }
                try {
                    Object objCall = ((Callable) g0Var).call();
                    if (objCall == null) {
                        io.reactivex.internal.disposables.e.d(i0Var);
                        return;
                    }
                    a aVar = new a(i0Var, objCall);
                    i0Var.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.disposables.e.k(th, i0Var);
                }
            } catch (Throwable th2) {
                io.reactivex.internal.disposables.e.k(th2, i0Var);
            }
        }
    }

    private z2() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> io.reactivex.b0<U> a(T t10, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar) {
        return io.reactivex.plugins.a.R(new b(t10, oVar));
    }

    public static <T, R> boolean b(io.reactivex.g0<T> g0Var, io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar) {
        if (!(g0Var instanceof Callable)) {
            return false;
        }
        try {
            a0.d dVar = (Object) ((Callable) g0Var).call();
            if (dVar == null) {
                io.reactivex.internal.disposables.e.d(i0Var);
                return true;
            }
            try {
                io.reactivex.g0<? extends R> g0VarApply = oVar.apply(dVar);
                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                io.reactivex.g0<? extends R> g0Var2 = g0VarApply;
                if (!(g0Var2 instanceof Callable)) {
                    g0Var2.b(i0Var);
                    return true;
                }
                try {
                    Object objCall = ((Callable) g0Var2).call();
                    if (objCall == null) {
                        io.reactivex.internal.disposables.e.d(i0Var);
                        return true;
                    }
                    a aVar = new a(i0Var, objCall);
                    i0Var.onSubscribe(aVar);
                    aVar.run();
                    return true;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.disposables.e.k(th, i0Var);
                    return true;
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.internal.disposables.e.k(th2, i0Var);
                return true;
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            io.reactivex.internal.disposables.e.k(th3, i0Var);
            return true;
        }
    }
}