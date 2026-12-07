package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.k1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends io.reactivex.internal.operators.observable.a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends TRight> f102133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> f102134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> f102135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.c<? super TLeft, ? super TRight, ? extends R> f102136e;

    /* JADX INFO: compiled from: ObservableJoin.java */
    static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements io.reactivex.disposables.c, k1.b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f102137n = -6071216598687999801L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Integer f102138o = 1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f102139p = 2;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f102140q = 3;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final Integer f102141r = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102142a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> f102148g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> f102149h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.c<? super TLeft, ? super TRight, ? extends R> f102150i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f102152k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f102153l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile boolean f102154m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f102144c = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f102143b = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map<Integer, TLeft> f102145d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map<Integer, TRight> f102146e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<Throwable> f102147f = new AtomicReference<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f102151j = new AtomicInteger(2);

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> oVar, qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> oVar2, qb.c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.f102142a = i0Var;
            this.f102148g = oVar;
            this.f102149h = oVar2;
            this.f102150i = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void a(Throwable th) {
            if (!io.reactivex.internal.util.k.a(this.f102147f, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102151j.decrementAndGet();
                g();
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void b(Throwable th) {
            if (io.reactivex.internal.util.k.a(this.f102147f, th)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void c(boolean z10, Object obj) {
            synchronized (this) {
                try {
                    this.f102143b.f(z10 ? f102138o : f102139p, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void d(boolean z10, k1.c cVar) {
            synchronized (this) {
                try {
                    this.f102143b.f(z10 ? f102140q : f102141r, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102154m) {
                return;
            }
            this.f102154m = true;
            f();
            if (getAndIncrement() == 0) {
                this.f102143b.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void e(k1.d dVar) {
            this.f102144c.b(dVar);
            this.f102151j.decrementAndGet();
            g();
        }

        void f() {
            this.f102144c.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<?> cVar = this.f102143b;
            io.reactivex.i0<? super R> i0Var = this.f102142a;
            int iAddAndGet = 1;
            while (!this.f102154m) {
                if (this.f102147f.get() != null) {
                    cVar.clear();
                    f();
                    h(i0Var);
                    return;
                }
                boolean z10 = this.f102151j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z11 = num == null;
                if (z10 && z11) {
                    this.f102145d.clear();
                    this.f102146e.clear();
                    this.f102144c.dispose();
                    i0Var.onComplete();
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == f102138o) {
                        int i10 = this.f102152k;
                        this.f102152k = i10 + 1;
                        this.f102145d.put(Integer.valueOf(i10), (TLeft) objPoll);
                        try {
                            io.reactivex.g0 g0VarApply = this.f102148g.apply(objPoll);
                            io.reactivex.internal.functions.b.g(g0VarApply, "The leftEnd returned a null ObservableSource");
                            io.reactivex.g0 g0Var = g0VarApply;
                            k1.c cVar2 = new k1.c(this, true, i10);
                            this.f102144c.c(cVar2);
                            g0Var.b(cVar2);
                            if (this.f102147f.get() != null) {
                                cVar.clear();
                                f();
                                h(i0Var);
                                return;
                            }
                            Iterator<TRight> it = this.f102146e.values().iterator();
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.f102150i.apply(objPoll, it.next());
                                    io.reactivex.internal.functions.b.g(rApply, "The resultSelector returned a null value");
                                    i0Var.onNext(rApply);
                                } catch (Throwable th) {
                                    i(th, i0Var, cVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            i(th2, i0Var, cVar);
                            return;
                        }
                    } else if (num == f102139p) {
                        int i11 = this.f102153l;
                        this.f102153l = i11 + 1;
                        this.f102146e.put(Integer.valueOf(i11), (TRight) objPoll);
                        try {
                            io.reactivex.g0 g0VarApply2 = this.f102149h.apply(objPoll);
                            io.reactivex.internal.functions.b.g(g0VarApply2, "The rightEnd returned a null ObservableSource");
                            io.reactivex.g0 g0Var2 = g0VarApply2;
                            k1.c cVar3 = new k1.c(this, false, i11);
                            this.f102144c.c(cVar3);
                            g0Var2.b(cVar3);
                            if (this.f102147f.get() != null) {
                                cVar.clear();
                                f();
                                h(i0Var);
                                return;
                            }
                            Iterator<TLeft> it2 = this.f102145d.values().iterator();
                            while (it2.hasNext()) {
                                try {
                                    R rApply2 = this.f102150i.apply(it2.next(), objPoll);
                                    io.reactivex.internal.functions.b.g(rApply2, "The resultSelector returned a null value");
                                    i0Var.onNext(rApply2);
                                } catch (Throwable th3) {
                                    i(th3, i0Var, cVar);
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            i(th4, i0Var, cVar);
                            return;
                        }
                    } else if (num == f102140q) {
                        k1.c cVar4 = (k1.c) objPoll;
                        this.f102145d.remove(Integer.valueOf(cVar4.f101758c));
                        this.f102144c.a(cVar4);
                    } else {
                        k1.c cVar5 = (k1.c) objPoll;
                        this.f102146e.remove(Integer.valueOf(cVar5.f101758c));
                        this.f102144c.a(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        void h(io.reactivex.i0<?> i0Var) {
            Throwable thC = io.reactivex.internal.util.k.c(this.f102147f);
            this.f102145d.clear();
            this.f102146e.clear();
            i0Var.onError(thC);
        }

        void i(Throwable th, io.reactivex.i0<?> i0Var, io.reactivex.internal.queue.c<?> cVar) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.util.k.a(this.f102147f, th);
            cVar.clear();
            f();
            h(i0Var);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102154m;
        }
    }

    public r1(io.reactivex.g0<TLeft> g0Var, io.reactivex.g0<? extends TRight> g0Var2, qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> oVar, qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> oVar2, qb.c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(g0Var);
        this.f102133b = g0Var2;
        this.f102134c = oVar;
        this.f102135d = oVar2;
        this.f102136e = cVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        a aVar = new a(i0Var, this.f102134c, this.f102135d, this.f102136e);
        i0Var.onSubscribe(aVar);
        k1.d dVar = new k1.d(aVar, true);
        aVar.f102144c.c(dVar);
        k1.d dVar2 = new k1.d(aVar, false);
        aVar.f102144c.c(dVar2);
        this.f101221a.b(dVar);
        this.f102133b.b(dVar2);
    }
}