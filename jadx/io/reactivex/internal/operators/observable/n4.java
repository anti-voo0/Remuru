package io.reactivex.internal.operators.observable;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableZip.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n4<T, R> extends io.reactivex.b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T>[] f101927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends io.reactivex.g0<? extends T>> f101928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f101929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f101931e;

    /* JADX INFO: compiled from: ObservableZip.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f101932g = 2983708048395377667L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f101934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b<T, R>[] f101935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final T[] f101936d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f101937e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f101938f;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
            this.f101933a = i0Var;
            this.f101934b = oVar;
            this.f101935c = new b[i10];
            this.f101936d = (T[]) new Object[i10];
            this.f101937e = z10;
        }

        void a() {
            d();
            b();
        }

        void b() {
            for (b<T, R> bVar : this.f101935c) {
                bVar.a();
            }
        }

        boolean c(boolean z10, boolean z11, io.reactivex.i0<? super R> i0Var, boolean z12, b<?, ?> bVar) {
            if (this.f101938f) {
                a();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (z12) {
                if (!z11) {
                    return false;
                }
                Throwable th = bVar.f101942d;
                this.f101938f = true;
                a();
                if (th != null) {
                    i0Var.onError(th);
                } else {
                    i0Var.onComplete();
                }
                return true;
            }
            Throwable th2 = bVar.f101942d;
            if (th2 != null) {
                this.f101938f = true;
                a();
                i0Var.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f101938f = true;
            a();
            i0Var.onComplete();
            return true;
        }

        void d() {
            for (b<T, R> bVar : this.f101935c) {
                bVar.f101940b.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101938f) {
                return;
            }
            this.f101938f = true;
            b();
            if (getAndIncrement() == 0) {
                d();
            }
        }

        public void e() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f101935c;
            io.reactivex.i0<? super R> i0Var = this.f101933a;
            T[] tArr = this.f101936d;
            boolean z10 = this.f101937e;
            int iAddAndGet = 1;
            while (true) {
                int i10 = 0;
                int i11 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i11] == null) {
                        boolean z11 = bVar.f101941c;
                        T tPoll = bVar.f101940b.poll();
                        boolean z12 = tPoll == null;
                        if (c(z11, z12, i0Var, z10, bVar)) {
                            return;
                        }
                        if (z12) {
                            i10++;
                        } else {
                            tArr[i11] = tPoll;
                        }
                    } else if (bVar.f101941c && !z10 && (th = bVar.f101942d) != null) {
                        this.f101938f = true;
                        a();
                        i0Var.onError(th);
                        return;
                    }
                    i11++;
                }
                if (i10 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f101934b.apply(tArr.clone());
                        io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
                        i0Var.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        a();
                        i0Var.onError(th2);
                        return;
                    }
                }
            }
        }

        public void f(io.reactivex.g0<? extends T>[] g0VarArr, int i10) {
            b<T, R>[] bVarArr = this.f101935c;
            int length = bVarArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                bVarArr[i11] = new b<>(this, i10);
            }
            lazySet(0);
            this.f101933a.onSubscribe(this);
            for (int i12 = 0; i12 < length && !this.f101938f; i12++) {
                g0VarArr[i12].b(bVarArr[i12]);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101938f;
        }
    }

    /* JADX INFO: compiled from: ObservableZip.java */
    static final class b<T, R> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T, R> f101939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f101941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f101942d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101943e = new AtomicReference<>();

        b(a<T, R> aVar, int i10) {
            this.f101939a = aVar;
            this.f101940b = new io.reactivex.internal.queue.c<>(i10);
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this.f101943e);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101941c = true;
            this.f101939a.e();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101942d = th;
            this.f101941c = true;
            this.f101939a.e();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101940b.offer(t10);
            this.f101939a.e();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101943e, cVar);
        }
    }

    public n4(io.reactivex.g0<? extends T>[] g0VarArr, Iterable<? extends io.reactivex.g0<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f101927a = g0VarArr;
        this.f101928b = iterable;
        this.f101929c = oVar;
        this.f101930d = i10;
        this.f101931e = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        int length;
        io.reactivex.g0<? extends T>[] g0VarArr = this.f101927a;
        if (g0VarArr == null) {
            g0VarArr = new io.reactivex.g0[8];
            length = 0;
            for (io.reactivex.g0<? extends T> g0Var : this.f101928b) {
                if (length == g0VarArr.length) {
                    io.reactivex.g0<? extends T>[] g0VarArr2 = new io.reactivex.g0[(length >> 2) + length];
                    System.arraycopy(g0VarArr, 0, g0VarArr2, 0, length);
                    g0VarArr = g0VarArr2;
                }
                g0VarArr[length] = g0Var;
                length++;
            }
        } else {
            length = g0VarArr.length;
        }
        if (length == 0) {
            io.reactivex.internal.disposables.e.d(i0Var);
        } else {
            new a(i0Var, this.f101929c, length, this.f101931e).f(g0VarArr, this.f101930d);
        }
    }
}