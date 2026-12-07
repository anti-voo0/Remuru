package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableGroupJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p1<TLeft, TRight, TLeftEnd, TRightEnd, R> extends io.reactivex.internal.operators.flowable.a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends TRight> f99921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> f99922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> f99923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.c<? super TLeft, ? super io.reactivex.l<TRight>, ? extends R> f99924e;

    /* JADX INFO: compiled from: FlowableGroupJoin.java */
    static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements org.reactivestreams.w, b {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99925o = -6071216598687999801L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f99926p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f99927q = 2;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final Integer f99928r = 3;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final Integer f99929s = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99930a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> f99937h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> f99938i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final qb.c<? super TLeft, ? super io.reactivex.l<TRight>, ? extends R> f99939j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f99941l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f99942m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile boolean f99943n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f99931b = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.disposables.b f99933d = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f99932c = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map<Integer, io.reactivex.processors.h<TRight>> f99934e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Map<Integer, TRight> f99935f = new LinkedHashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<Throwable> f99936g = new AtomicReference<>();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicInteger f99940k = new AtomicInteger(2);

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super TLeft, ? super io.reactivex.l<TRight>, ? extends R> cVar) {
            this.f99930a = vVar;
            this.f99937h = oVar;
            this.f99938i = oVar2;
            this.f99939j = cVar;
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void a(Throwable th) {
            if (!io.reactivex.internal.util.k.a(this.f99936g, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99940k.decrementAndGet();
                g();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void b(Throwable th) {
            if (io.reactivex.internal.util.k.a(this.f99936g, th)) {
                g();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void c(boolean z10, Object obj) {
            synchronized (this) {
                try {
                    this.f99932c.f(z10 ? f99926p : f99927q, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99943n) {
                return;
            }
            this.f99943n = true;
            f();
            if (getAndIncrement() == 0) {
                this.f99932c.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void d(boolean z10, c cVar) {
            synchronized (this) {
                try {
                    this.f99932c.f(z10 ? f99928r : f99929s, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // io.reactivex.internal.operators.flowable.p1.b
        public void e(d dVar) {
            this.f99933d.b(dVar);
            this.f99940k.decrementAndGet();
            g();
        }

        void f() {
            this.f99933d.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.queue.c<Object> cVar = this.f99932c;
            org.reactivestreams.v<? super R> vVar = this.f99930a;
            int iAddAndGet = 1;
            while (!this.f99943n) {
                if (this.f99936g.get() != null) {
                    cVar.clear();
                    f();
                    h(vVar);
                    return;
                }
                boolean z10 = this.f99940k.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z11 = num == null;
                if (z10 && z11) {
                    Iterator<io.reactivex.processors.h<TRight>> it = this.f99934e.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.f99934e.clear();
                    this.f99935f.clear();
                    this.f99933d.dispose();
                    vVar.onComplete();
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == f99926p) {
                        io.reactivex.processors.h hVarJ = io.reactivex.processors.h.j();
                        int i10 = this.f99941l;
                        this.f99941l = i10 + 1;
                        this.f99934e.put(Integer.valueOf(i10), (io.reactivex.processors.h<TRight>) hVarJ);
                        try {
                            org.reactivestreams.u uVarApply = this.f99937h.apply(objPoll);
                            io.reactivex.internal.functions.b.g(uVarApply, "The leftEnd returned a null Publisher");
                            org.reactivestreams.u uVar = uVarApply;
                            c cVar2 = new c(this, true, i10);
                            this.f99933d.c(cVar2);
                            uVar.subscribe(cVar2);
                            if (this.f99936g.get() != null) {
                                cVar.clear();
                                f();
                                h(vVar);
                                return;
                            }
                            try {
                                R rApply = this.f99939j.apply(objPoll, hVarJ);
                                io.reactivex.internal.functions.b.g(rApply, "The resultSelector returned a null value");
                                if (this.f99931b.get() == 0) {
                                    i(new MissingBackpressureException("Could not emit value due to lack of requests"), vVar, cVar);
                                    return;
                                }
                                vVar.onNext(rApply);
                                io.reactivex.internal.util.d.e(this.f99931b, 1L);
                                Iterator<TRight> it2 = this.f99935f.values().iterator();
                                while (it2.hasNext()) {
                                    hVarJ.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                i(th, vVar, cVar);
                                return;
                            }
                        } catch (Throwable th2) {
                            i(th2, vVar, cVar);
                            return;
                        }
                    } else if (num == f99927q) {
                        int i11 = this.f99942m;
                        this.f99942m = i11 + 1;
                        this.f99935f.put(Integer.valueOf(i11), (TRight) objPoll);
                        try {
                            org.reactivestreams.u uVarApply2 = this.f99938i.apply(objPoll);
                            io.reactivex.internal.functions.b.g(uVarApply2, "The rightEnd returned a null Publisher");
                            org.reactivestreams.u uVar2 = uVarApply2;
                            c cVar3 = new c(this, false, i11);
                            this.f99933d.c(cVar3);
                            uVar2.subscribe(cVar3);
                            if (this.f99936g.get() != null) {
                                cVar.clear();
                                f();
                                h(vVar);
                                return;
                            } else {
                                Iterator<io.reactivex.processors.h<TRight>> it3 = this.f99934e.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            i(th3, vVar, cVar);
                            return;
                        }
                    } else if (num == f99928r) {
                        c cVar4 = (c) objPoll;
                        io.reactivex.processors.h<TRight> hVarRemove = this.f99934e.remove(Integer.valueOf(cVar4.f99947c));
                        this.f99933d.a(cVar4);
                        if (hVarRemove != null) {
                            hVarRemove.onComplete();
                        }
                    } else if (num == f99929s) {
                        c cVar5 = (c) objPoll;
                        this.f99935f.remove(Integer.valueOf(cVar5.f99947c));
                        this.f99933d.a(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        void h(org.reactivestreams.v<?> vVar) {
            Throwable thC = io.reactivex.internal.util.k.c(this.f99936g);
            Iterator<io.reactivex.processors.h<TRight>> it = this.f99934e.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thC);
            }
            this.f99934e.clear();
            this.f99935f.clear();
            vVar.onError(thC);
        }

        void i(Throwable th, org.reactivestreams.v<?> vVar, rb.o<?> oVar) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.util.k.a(this.f99936g, th);
            oVar.clear();
            f();
            h(vVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99931b, j10);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableGroupJoin.java */
    interface b {
        void a(Throwable th);

        void b(Throwable th);

        void c(boolean z10, Object obj);

        void d(boolean z10, c cVar);

        void e(d dVar);
    }

    /* JADX INFO: compiled from: FlowableGroupJoin.java */
    static final class c extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99944d = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f99945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f99946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99947c;

        c(b bVar, boolean z10, int i10) {
            this.f99945a = bVar;
            this.f99946b = z10;
            this.f99947c = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99945a.d(this.f99946b, this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99945a.b(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            if (io.reactivex.internal.subscriptions.j.a(this)) {
                this.f99945a.d(this.f99946b, this);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: FlowableGroupJoin.java */
    static final class d extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f99948c = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f99949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f99950b;

        d(b bVar, boolean z10) {
            this.f99949a = bVar;
            this.f99950b = z10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99949a.e(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99949a.a(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            this.f99949a.c(this.f99950b, obj);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public p1(io.reactivex.l<TLeft> lVar, org.reactivestreams.u<? extends TRight> uVar, qb.o<? super TLeft, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super TLeft, ? super io.reactivex.l<TRight>, ? extends R> cVar) {
        super(lVar);
        this.f99921b = uVar;
        this.f99922c = oVar;
        this.f99923d = oVar2;
        this.f99924e = cVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        a aVar = new a(vVar, this.f99922c, this.f99923d, this.f99924e);
        vVar.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        aVar.f99933d.c(dVar);
        d dVar2 = new d(aVar, false);
        aVar.f99933d.c(dVar2);
        this.f98956a.subscribe((io.reactivex.q) dVar);
        this.f99921b.subscribe(dVar2);
    }
}