package io.reactivex.internal.operators.observable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o3<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f101988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f101989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f101990d;

    /* JADX INFO: compiled from: ObservableSwitchMap.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<R> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f101991f = 3837284832786408377L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, R> f101992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile rb.o<R> f101995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f101996e;

        a(b<T, R> bVar, long j10, int i10) {
            this.f101992a = bVar;
            this.f101993b = j10;
            this.f101994c = i10;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101993b == this.f101992a.f102008j) {
                this.f101996e = true;
                this.f101992a.b();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101992a.c(this, th);
        }

        @Override // io.reactivex.i0
        public void onNext(R r10) {
            if (this.f101993b == this.f101992a.f102008j) {
                if (r10 != null) {
                    this.f101995d.offer(r10);
                }
                this.f101992a.b();
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(7);
                    if (iE == 1) {
                        this.f101995d = jVar;
                        this.f101996e = true;
                        this.f101992a.b();
                        return;
                    } else if (iE == 2) {
                        this.f101995d = jVar;
                        return;
                    }
                }
                this.f101995d = new io.reactivex.internal.queue.c(this.f101994c);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSwitchMap.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101997k = -3491074160481096299L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final a<Object, Object> f101998l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f102001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f102002d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102004f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102005g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f102006h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile long f102008j;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference<a<T, R>> f102007i = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f102003e = new io.reactivex.internal.util.c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f101998l = aVar;
            io.reactivex.internal.disposables.d.a(aVar);
        }

        b(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, int i10, boolean z10) {
            this.f101999a = i0Var;
            this.f102000b = oVar;
            this.f102001c = i10;
            this.f102002d = z10;
        }

        void a() {
            a<T, R> andSet;
            a<T, R> aVar = this.f102007i.get();
            a<Object, Object> aVar2 = f101998l;
            if (aVar == aVar2 || (andSet = this.f102007i.getAndSet((a<T, R>) aVar2)) == aVar2 || andSet == null) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0010 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00fb A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b() {
            rb.o<R> oVar;
            d.a aVarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super R> i0Var = this.f101999a;
            AtomicReference<a<T, R>> atomicReference = this.f102007i;
            boolean z10 = this.f102002d;
            int iAddAndGet = 1;
            while (!this.f102005g) {
                if (this.f102004f) {
                    boolean z11 = atomicReference.get() == null;
                    if (z10) {
                        if (z11) {
                            Throwable th = this.f102003e.get();
                            if (th != null) {
                                i0Var.onError(th);
                                return;
                            } else {
                                i0Var.onComplete();
                                return;
                            }
                        }
                    } else if (this.f102003e.get() != null) {
                        io.reactivex.internal.util.c cVar = this.f102003e;
                        cVar.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    } else if (z11) {
                        i0Var.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (oVar = aVar.f101995d) != null) {
                    if (aVar.f101996e) {
                        boolean zIsEmpty = oVar.isEmpty();
                        if (z10) {
                            if (zIsEmpty) {
                                androidx.compose.animation.core.a2.a(atomicReference, aVar, null);
                            }
                        } else if (this.f102003e.get() != null) {
                            io.reactivex.internal.util.c cVar2 = this.f102003e;
                            cVar2.getClass();
                            i0Var.onError(io.reactivex.internal.util.k.c(cVar2));
                            return;
                        } else if (zIsEmpty) {
                            androidx.compose.animation.core.a2.a(atomicReference, aVar, null);
                        }
                    }
                    boolean z12 = false;
                    while (!this.f102005g) {
                        if (aVar == atomicReference.get()) {
                            if (!z10 && this.f102003e.get() != null) {
                                io.reactivex.internal.util.c cVar3 = this.f102003e;
                                cVar3.getClass();
                                i0Var.onError(io.reactivex.internal.util.k.c(cVar3));
                                return;
                            }
                            boolean z13 = aVar.f101996e;
                            try {
                                aVarPoll = oVar.poll();
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                io.reactivex.internal.util.c cVar4 = this.f102003e;
                                cVar4.getClass();
                                io.reactivex.internal.util.k.a(cVar4, th2);
                                androidx.compose.animation.core.a2.a(atomicReference, aVar, null);
                                if (z10) {
                                    io.reactivex.internal.disposables.d.a(aVar);
                                } else {
                                    a();
                                    this.f102006h.dispose();
                                    this.f102004f = true;
                                }
                                z12 = true;
                                aVarPoll = null;
                            }
                            boolean z14 = aVarPoll == null;
                            if (z13 && z14) {
                                androidx.compose.animation.core.a2.a(atomicReference, aVar, null);
                            } else if (!z14) {
                                i0Var.onNext(aVarPoll);
                            } else if (!z12) {
                                continue;
                            }
                        }
                        z12 = true;
                        if (!z12) {
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void c(a<T, R> aVar, Throwable th) {
            if (aVar.f101993b == this.f102008j) {
                io.reactivex.internal.util.c cVar = this.f102003e;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f102002d) {
                        this.f102006h.dispose();
                        this.f102004f = true;
                    }
                    aVar.f101996e = true;
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102005g) {
                return;
            }
            this.f102005g = true;
            this.f102006h.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102005g;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102004f) {
                return;
            }
            this.f102004f = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (!this.f102004f) {
                io.reactivex.internal.util.c cVar = this.f102003e;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f102002d) {
                        a();
                    }
                    this.f102004f = true;
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            a<T, R> aVar;
            long j10 = this.f102008j + 1;
            this.f102008j = j10;
            a<T, R> aVar2 = this.f102007i.get();
            if (aVar2 != null) {
                io.reactivex.internal.disposables.d.a(aVar2);
            }
            try {
                io.reactivex.g0<? extends R> g0VarApply = this.f102000b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The ObservableSource returned is null");
                io.reactivex.g0<? extends R> g0Var = g0VarApply;
                a aVar3 = new a(this, j10, this.f102001c);
                do {
                    aVar = this.f102007i.get();
                    if (aVar == f101998l) {
                        return;
                    }
                } while (!androidx.compose.animation.core.a2.a(this.f102007i, aVar, aVar3));
                g0Var.b(aVar3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102006h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102006h, cVar)) {
                this.f102006h = cVar;
                this.f101999a.onSubscribe(this);
            }
        }
    }

    public o3(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, int i10, boolean z10) {
        super(g0Var);
        this.f101988b = oVar;
        this.f101989c = i10;
        this.f101990d = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        if (z2.b(this.f101221a, i0Var, this.f101988b)) {
            return;
        }
        this.f101221a.b(new b(i0Var, this.f101988b, this.f101989c, this.f101990d));
    }
}