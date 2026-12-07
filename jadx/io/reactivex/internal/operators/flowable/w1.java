package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.operators.flowable.p1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends io.reactivex.internal.operators.flowable.a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends TRight> f100382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> f100383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> f100384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.c<? super TLeft, ? super TRight, ? extends R> f100385e;

    /* JADX INFO: compiled from: FlowableJoin.java */
    static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements org.reactivestreams.w, p1.b {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f100386o = -6071216598687999801L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f100387p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f100388q = 2;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final Integer f100389r = 3;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final Integer f100390s = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100391a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> f100398h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> f100399i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final qb.c<? super TLeft, ? super TRight, ? extends R> f100400j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f100402l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f100403m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile boolean f100404n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f100392b = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.disposables.b f100394d = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f100393c = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map<Integer, TLeft> f100395e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Map<Integer, TRight> f100396f = new LinkedHashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<Throwable> f100397g = new AtomicReference<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicInteger f100401k = new AtomicInteger(2);

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.f100391a = vVar;
            this.f100398h = oVar;
            this.f100399i = oVar2;
            this.f100400j = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void a(Throwable th) {
            if (!io.reactivex.internal.util.k.a(this.f100397g, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100401k.decrementAndGet();
                g();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void b(Throwable th) {
            if (io.reactivex.internal.util.k.a(this.f100397g, th)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void c(boolean z10, Object obj) {
            synchronized (this) {
                try {
                    this.f100393c.f(z10 ? f100387p : f100388q, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100404n) {
                return;
            }
            this.f100404n = true;
            f();
            if (getAndIncrement() == 0) {
                this.f100393c.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void d(boolean z10, p1.c cVar) {
            synchronized (this) {
                try {
                    this.f100393c.f(z10 ? f100389r : f100390s, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void e(p1.d dVar) {
            this.f100394d.b(dVar);
            this.f100401k.decrementAndGet();
            g();
        }

        void f() {
            this.f100394d.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<Object> cVar = this.f100393c;
            org.reactivestreams.v<? super R> vVar = this.f100391a;
            boolean z10 = true;
            int iAddAndGet = 1;
            while (!this.f100404n) {
                if (this.f100397g.get() != null) {
                    cVar.clear();
                    f();
                    h(vVar);
                    return;
                }
                boolean z11 = this.f100401k.get() == 0 ? z10 : false;
                Integer num = (Integer) cVar.poll();
                boolean z12 = num == null ? z10 : false;
                if (z11 && z12) {
                    this.f100395e.clear();
                    this.f100396f.clear();
                    this.f100394d.dispose();
                    vVar.onComplete();
                    return;
                }
                if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == f100387p) {
                        int i10 = this.f100402l;
                        this.f100402l = i10 + 1;
                        this.f100395e.put(Integer.valueOf(i10), (TLeft) objPoll);
                        try {
                            org.reactivestreams.u uVarApply = this.f100398h.apply(objPoll);
                            io.reactivex.internal.functions.b.g(uVarApply, "The leftEnd returned a null Publisher");
                            org.reactivestreams.u uVar = uVarApply;
                            p1.c cVar2 = new p1.c(this, z10, i10);
                            this.f100394d.c(cVar2);
                            uVar.subscribe(cVar2);
                            if (this.f100397g.get() != null) {
                                cVar.clear();
                                f();
                                h(vVar);
                                return;
                            }
                            long j10 = this.f100392b.get();
                            Iterator<TRight> it = this.f100396f.values().iterator();
                            long j11 = 0;
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.f100400j.apply(objPoll, it.next());
                                    io.reactivex.internal.functions.b.g(rApply, "The resultSelector returned a null value");
                                    if (j11 == j10) {
                                        io.reactivex.internal.util.k.a(this.f100397g, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        cVar.clear();
                                        f();
                                        h(vVar);
                                        return;
                                    }
                                    vVar.onNext(rApply);
                                    j11++;
                                } catch (Throwable th) {
                                    i(th, vVar, cVar);
                                    return;
                                }
                            }
                            if (j11 != 0) {
                                io.reactivex.internal.util.d.e(this.f100392b, j11);
                            }
                        } catch (Throwable th2) {
                            i(th2, vVar, cVar);
                            return;
                        }
                    } else if (num == f100388q) {
                        int i11 = this.f100403m;
                        this.f100403m = i11 + 1;
                        this.f100396f.put(Integer.valueOf(i11), (TRight) objPoll);
                        try {
                            org.reactivestreams.u uVarApply2 = this.f100399i.apply(objPoll);
                            io.reactivex.internal.functions.b.g(uVarApply2, "The rightEnd returned a null Publisher");
                            org.reactivestreams.u uVar2 = uVarApply2;
                            p1.c cVar3 = new p1.c(this, false, i11);
                            this.f100394d.c(cVar3);
                            uVar2.subscribe(cVar3);
                            if (this.f100397g.get() != null) {
                                cVar.clear();
                                f();
                                h(vVar);
                                return;
                            }
                            long j12 = this.f100392b.get();
                            Iterator<TLeft> it2 = this.f100395e.values().iterator();
                            long j13 = 0;
                            while (it2.hasNext()) {
                                try {
                                    R rApply2 = this.f100400j.apply(it2.next(), objPoll);
                                    io.reactivex.internal.functions.b.g(rApply2, "The resultSelector returned a null value");
                                    if (j13 == j12) {
                                        io.reactivex.internal.util.k.a(this.f100397g, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        cVar.clear();
                                        f();
                                        h(vVar);
                                        return;
                                    }
                                    vVar.onNext(rApply2);
                                    j13++;
                                } catch (Throwable th3) {
                                    i(th3, vVar, cVar);
                                    return;
                                }
                            }
                            if (j13 != 0) {
                                io.reactivex.internal.util.d.e(this.f100392b, j13);
                            }
                        } catch (Throwable th4) {
                            i(th4, vVar, cVar);
                            return;
                        }
                    } else if (num == f100389r) {
                        p1.c cVar4 = (p1.c) objPoll;
                        this.f100395e.remove(Integer.valueOf(cVar4.f99947c));
                        this.f100394d.a(cVar4);
                    } else if (num == f100390s) {
                        p1.c cVar5 = (p1.c) objPoll;
                        this.f100396f.remove(Integer.valueOf(cVar5.f99947c));
                        this.f100394d.a(cVar5);
                    }
                    z10 = true;
                }
            }
            cVar.clear();
        }

        void h(org.reactivestreams.v<?> vVar) {
            Throwable thC = io.reactivex.internal.util.k.c(this.f100397g);
            this.f100395e.clear();
            this.f100396f.clear();
            vVar.onError(thC);
        }

        void i(Throwable th, org.reactivestreams.v<?> vVar, rb.o<?> oVar) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.util.k.a(this.f100397g, th);
            oVar.clear();
            f();
            h(vVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100392b, j10);
            }
        }
    }

    public w1(io.reactivex.l<TLeft> lVar, org.reactivestreams.u<? extends TRight> uVar, qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(lVar);
        this.f100382b = uVar;
        this.f100383c = oVar;
        this.f100384d = oVar2;
        this.f100385e = cVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        a aVar = new a(vVar, this.f100383c, this.f100384d, this.f100385e);
        vVar.onSubscribe(aVar);
        p1.d dVar = new p1.d(aVar, true);
        aVar.f100394d.c(dVar);
        p1.d dVar2 = new p1.d(aVar, false);
        aVar.f100394d.c(dVar2);
        this.f98956a.subscribe((io.reactivex.q) dVar);
        this.f100382b.subscribe(dVar2);
    }
}