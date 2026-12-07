package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableGroupJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends io.reactivex.internal.operators.observable.a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends TRight> f101733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> f101734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> f101735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.c<? super TLeft, ? super io.reactivex.b0<TRight>, ? extends R> f101736e;

    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements io.reactivex.disposables.c, b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f101737n = -6071216598687999801L;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Integer f101738o = 1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f101739p = 2;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f101740q = 3;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final Integer f101741r = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101742a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> f101748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> f101749h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.c<? super TLeft, ? super io.reactivex.b0<TRight>, ? extends R> f101750i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f101752k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f101753l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile boolean f101754m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f101744c = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f101743b = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map<Integer, io.reactivex.subjects.j<TRight>> f101745d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map<Integer, TRight> f101746e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<Throwable> f101747f = new AtomicReference<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f101751j = new AtomicInteger(2);

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> oVar, qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> oVar2, qb.c<? super TLeft, ? super io.reactivex.b0<TRight>, ? extends R> cVar) {
            this.f101742a = i0Var;
            this.f101748g = oVar;
            this.f101749h = oVar2;
            this.f101750i = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void a(Throwable th) {
            if (!io.reactivex.internal.util.k.a(this.f101747f, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101751j.decrementAndGet();
                g();
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void b(Throwable th) {
            if (io.reactivex.internal.util.k.a(this.f101747f, th)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void c(boolean z10, Object obj) {
            synchronized (this) {
                try {
                    this.f101743b.f(z10 ? f101738o : f101739p, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void d(boolean z10, c cVar) {
            synchronized (this) {
                try {
                    this.f101743b.f(z10 ? f101740q : f101741r, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101754m) {
                return;
            }
            this.f101754m = true;
            f();
            if (getAndIncrement() == 0) {
                this.f101743b.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.k1.b
        public void e(d dVar) {
            this.f101744c.b(dVar);
            this.f101751j.decrementAndGet();
            g();
        }

        void f() {
            this.f101744c.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<?> cVar = this.f101743b;
            io.reactivex.i0<? super R> i0Var = this.f101742a;
            int iAddAndGet = 1;
            while (!this.f101754m) {
                if (this.f101747f.get() != null) {
                    cVar.clear();
                    f();
                    h(i0Var);
                    return;
                }
                boolean z10 = this.f101751j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z11 = num == null;
                if (z10 && z11) {
                    Iterator<io.reactivex.subjects.j<TRight>> it = this.f101745d.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.f101745d.clear();
                    this.f101746e.clear();
                    this.f101744c.dispose();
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
                    if (num == f101738o) {
                        io.reactivex.subjects.j jVarM8 = io.reactivex.subjects.j.m8();
                        int i10 = this.f101752k;
                        this.f101752k = i10 + 1;
                        this.f101745d.put(Integer.valueOf(i10), (io.reactivex.subjects.j<TRight>) jVarM8);
                        try {
                            io.reactivex.g0 g0VarApply = this.f101748g.apply(objPoll);
                            io.reactivex.internal.functions.b.g(g0VarApply, "The leftEnd returned a null ObservableSource");
                            io.reactivex.g0 g0Var = g0VarApply;
                            c cVar2 = new c(this, true, i10);
                            this.f101744c.c(cVar2);
                            g0Var.b(cVar2);
                            if (this.f101747f.get() != null) {
                                cVar.clear();
                                f();
                                h(i0Var);
                                return;
                            }
                            try {
                                R rApply = this.f101750i.apply(objPoll, jVarM8);
                                io.reactivex.internal.functions.b.g(rApply, "The resultSelector returned a null value");
                                i0Var.onNext(rApply);
                                Iterator<TRight> it2 = this.f101746e.values().iterator();
                                while (it2.hasNext()) {
                                    jVarM8.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                i(th, i0Var, cVar);
                                return;
                            }
                        } catch (Throwable th2) {
                            i(th2, i0Var, cVar);
                            return;
                        }
                    } else if (num == f101739p) {
                        int i11 = this.f101753l;
                        this.f101753l = i11 + 1;
                        this.f101746e.put(Integer.valueOf(i11), (TRight) objPoll);
                        try {
                            io.reactivex.g0 g0VarApply2 = this.f101749h.apply(objPoll);
                            io.reactivex.internal.functions.b.g(g0VarApply2, "The rightEnd returned a null ObservableSource");
                            io.reactivex.g0 g0Var2 = g0VarApply2;
                            c cVar3 = new c(this, false, i11);
                            this.f101744c.c(cVar3);
                            g0Var2.b(cVar3);
                            if (this.f101747f.get() != null) {
                                cVar.clear();
                                f();
                                h(i0Var);
                                return;
                            } else {
                                Iterator<io.reactivex.subjects.j<TRight>> it3 = this.f101745d.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            i(th3, i0Var, cVar);
                            return;
                        }
                    } else if (num == f101740q) {
                        c cVar4 = (c) objPoll;
                        io.reactivex.subjects.j<TRight> jVarRemove = this.f101745d.remove(Integer.valueOf(cVar4.f101758c));
                        this.f101744c.a(cVar4);
                        if (jVarRemove != null) {
                            jVarRemove.onComplete();
                        }
                    } else if (num == f101741r) {
                        c cVar5 = (c) objPoll;
                        this.f101746e.remove(Integer.valueOf(cVar5.f101758c));
                        this.f101744c.a(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        void h(io.reactivex.i0<?> i0Var) {
            Throwable thC = io.reactivex.internal.util.k.c(this.f101747f);
            Iterator<io.reactivex.subjects.j<TRight>> it = this.f101745d.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thC);
            }
            this.f101745d.clear();
            this.f101746e.clear();
            i0Var.onError(thC);
        }

        void i(Throwable th, io.reactivex.i0<?> i0Var, io.reactivex.internal.queue.c<?> cVar) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.util.k.a(this.f101747f, th);
            cVar.clear();
            f();
            h(i0Var);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101754m;
        }
    }

    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    interface b {
        void a(Throwable th);

        void b(Throwable th);

        void c(boolean z10, Object obj);

        void d(boolean z10, c cVar);

        void e(d dVar);
    }

    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    static final class c extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f101755d = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f101756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f101757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101758c;

        c(b bVar, boolean z10, int i10) {
            this.f101756a = bVar;
            this.f101757b = z10;
            this.f101758c = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101756a.d(this.f101757b, this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101756a.b(th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f101756a.d(this.f101757b, this);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableGroupJoin.java */
    static final class d extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f101759c = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f101760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f101761b;

        d(b bVar, boolean z10) {
            this.f101760a = bVar;
            this.f101761b = z10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101760a.e(this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101760a.a(th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            this.f101760a.c(this.f101761b, obj);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    public k1(io.reactivex.g0<TLeft> g0Var, io.reactivex.g0<? extends TRight> g0Var2, qb.o<? super TLeft, ? extends io.reactivex.g0<TLeftEnd>> oVar, qb.o<? super TRight, ? extends io.reactivex.g0<TRightEnd>> oVar2, qb.c<? super TLeft, ? super io.reactivex.b0<TRight>, ? extends R> cVar) {
        super(g0Var);
        this.f101733b = g0Var2;
        this.f101734c = oVar;
        this.f101735d = oVar2;
        this.f101736e = cVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        a aVar = new a(i0Var, this.f101734c, this.f101735d, this.f101736e);
        i0Var.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        aVar.f101744c.c(dVar);
        d dVar2 = new d(aVar, false);
        aVar.f101744c.c(dVar2);
        this.f101221a.b(dVar);
        this.f101733b.b(dVar2);
    }
}