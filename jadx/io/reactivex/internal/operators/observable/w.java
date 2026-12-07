package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableConcatMapEager.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f102363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f102364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f102365e;

    /* JADX INFO: compiled from: ObservableConcatMapEager.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c, io.reactivex.internal.observers.t<R> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f102366o = 8080567949447303262L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f102369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f102370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.j f102371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f102372f = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ArrayDeque<io.reactivex.internal.observers.s<R>> f102373g = new ArrayDeque<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        rb.o<T> f102374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.disposables.c f102375i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f102376j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f102377k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile boolean f102378l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        io.reactivex.internal.observers.s<R> f102379m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f102380n;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, int i10, int i11, io.reactivex.internal.util.j jVar) {
            this.f102367a = i0Var;
            this.f102368b = oVar;
            this.f102369c = i10;
            this.f102370d = i11;
            this.f102371e = jVar;
        }

        void a() {
            io.reactivex.internal.observers.s<R> sVar = this.f102379m;
            if (sVar != null) {
                io.reactivex.internal.disposables.d.a(sVar);
            }
            while (true) {
                io.reactivex.internal.observers.s<R> sVarPoll = this.f102373g.poll();
                if (sVarPoll == null) {
                    return;
                } else {
                    io.reactivex.internal.disposables.d.a(sVarPoll);
                }
            }
        }

        @Override // io.reactivex.internal.observers.t
        public void b() {
            R rPoll;
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            rb.o<T> oVar = this.f102374h;
            ArrayDeque<io.reactivex.internal.observers.s<R>> arrayDeque = this.f102373g;
            io.reactivex.i0<? super R> i0Var = this.f102367a;
            io.reactivex.internal.util.j jVar = this.f102371e;
            int iAddAndGet = 1;
            while (true) {
                int i10 = this.f102380n;
                while (i10 != this.f102369c) {
                    if (this.f102378l) {
                        oVar.clear();
                        a();
                        return;
                    }
                    if (jVar == io.reactivex.internal.util.j.IMMEDIATE && this.f102372f.get() != null) {
                        oVar.clear();
                        a();
                        io.reactivex.internal.util.c cVar = this.f102372f;
                        cVar.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                    try {
                        T tPoll = oVar.poll();
                        if (tPoll == null) {
                            break;
                        }
                        io.reactivex.g0<? extends R> g0VarApply = this.f102368b.apply(tPoll);
                        io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                        io.reactivex.g0<? extends R> g0Var = g0VarApply;
                        io.reactivex.internal.observers.s<R> sVar = new io.reactivex.internal.observers.s<>(this, this.f102370d);
                        arrayDeque.offer(sVar);
                        g0Var.b(sVar);
                        i10++;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f102375i.dispose();
                        oVar.clear();
                        a();
                        io.reactivex.internal.util.c cVar2 = this.f102372f;
                        cVar2.getClass();
                        io.reactivex.internal.util.k.a(cVar2, th);
                        io.reactivex.internal.util.c cVar3 = this.f102372f;
                        cVar3.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar3));
                        return;
                    }
                }
                this.f102380n = i10;
                if (this.f102378l) {
                    oVar.clear();
                    a();
                    return;
                }
                if (jVar == io.reactivex.internal.util.j.IMMEDIATE && this.f102372f.get() != null) {
                    oVar.clear();
                    a();
                    io.reactivex.internal.util.c cVar4 = this.f102372f;
                    cVar4.getClass();
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar4));
                    return;
                }
                io.reactivex.internal.observers.s<R> sVar2 = this.f102379m;
                if (sVar2 == null) {
                    if (jVar == io.reactivex.internal.util.j.BOUNDARY && this.f102372f.get() != null) {
                        oVar.clear();
                        a();
                        io.reactivex.internal.util.c cVar5 = this.f102372f;
                        cVar5.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar5));
                        return;
                    }
                    boolean z11 = this.f102376j;
                    io.reactivex.internal.observers.s<R> sVarPoll = arrayDeque.poll();
                    boolean z12 = sVarPoll == null;
                    if (z11 && z12) {
                        if (this.f102372f.get() == null) {
                            i0Var.onComplete();
                            return;
                        }
                        oVar.clear();
                        a();
                        io.reactivex.internal.util.c cVar6 = this.f102372f;
                        cVar6.getClass();
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar6));
                        return;
                    }
                    if (!z12) {
                        this.f102379m = sVarPoll;
                    }
                    sVar2 = sVarPoll;
                }
                if (sVar2 != null) {
                    rb.o<R> oVarC = sVar2.c();
                    while (!this.f102378l) {
                        boolean zB = sVar2.b();
                        if (jVar == io.reactivex.internal.util.j.IMMEDIATE && this.f102372f.get() != null) {
                            oVar.clear();
                            a();
                            io.reactivex.internal.util.c cVar7 = this.f102372f;
                            cVar7.getClass();
                            i0Var.onError(io.reactivex.internal.util.k.c(cVar7));
                            return;
                        }
                        try {
                            rPoll = oVarC.poll();
                            z10 = rPoll == null;
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            io.reactivex.internal.util.c cVar8 = this.f102372f;
                            cVar8.getClass();
                            io.reactivex.internal.util.k.a(cVar8, th2);
                            this.f102379m = null;
                            this.f102380n--;
                        }
                        if (zB && z10) {
                            this.f102379m = null;
                            this.f102380n--;
                        } else if (!z10) {
                            i0Var.onNext(rPoll);
                        }
                    }
                    oVar.clear();
                    a();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.observers.t
        public void c(io.reactivex.internal.observers.s<R> sVar, Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102372f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f102371e == io.reactivex.internal.util.j.IMMEDIATE) {
                this.f102375i.dispose();
            }
            sVar.d();
            b();
        }

        @Override // io.reactivex.internal.observers.t
        public void d(io.reactivex.internal.observers.s<R> sVar) {
            sVar.d();
            b();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102378l) {
                return;
            }
            this.f102378l = true;
            this.f102375i.dispose();
            f();
        }

        @Override // io.reactivex.internal.observers.t
        public void e(io.reactivex.internal.observers.s<R> sVar, R r10) {
            sVar.c().offer(r10);
            b();
        }

        void f() {
            if (getAndIncrement() == 0) {
                do {
                    this.f102374h.clear();
                    a();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102378l;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102376j = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102372f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102376j = true;
                b();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102377k == 0) {
                this.f102374h.offer(t10);
            }
            b();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102375i, cVar)) {
                this.f102375i = cVar;
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(3);
                    if (iE == 1) {
                        this.f102377k = iE;
                        this.f102374h = jVar;
                        this.f102376j = true;
                        this.f102367a.onSubscribe(this);
                        b();
                        return;
                    }
                    if (iE == 2) {
                        this.f102377k = iE;
                        this.f102374h = jVar;
                        this.f102367a.onSubscribe(this);
                        return;
                    }
                }
                this.f102374h = new io.reactivex.internal.queue.c(this.f102370d);
                this.f102367a.onSubscribe(this);
            }
        }
    }

    public w(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, io.reactivex.internal.util.j jVar, int i10, int i11) {
        super(g0Var);
        this.f102362b = oVar;
        this.f102363c = jVar;
        this.f102364d = i10;
        this.f102365e = i11;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102362b, this.f102364d, this.f102365e, this.f102363c));
    }
}