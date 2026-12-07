package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSequenceEqual.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p3<T> extends io.reactivex.l<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super T, ? super T> f99961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99962d;

    /* JADX INFO: compiled from: FlowableSequenceEqual.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<Boolean> implements b {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final long f99963t = -6178010334400373240L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final qb.d<? super T, ? super T> f99964m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final c<T> f99965n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final c<T> f99966o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final io.reactivex.internal.util.c f99967p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final AtomicInteger f99968q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        T f99969r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        T f99970s;

        a(org.reactivestreams.v<? super Boolean> vVar, int i10, qb.d<? super T, ? super T> dVar) {
            super(vVar);
            this.f99964m = dVar;
            this.f99968q = new AtomicInteger();
            this.f99965n = new c<>(this, i10);
            this.f99966o = new c<>(this, i10);
            this.f99967p = new io.reactivex.internal.util.c();
        }

        @Override // io.reactivex.internal.operators.flowable.p3.b
        public void a(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99967p;
            cVar.getClass();
            if (io.reactivex.internal.util.k.a(cVar, th)) {
                b();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p3.b
        public void b() {
            if (this.f99968q.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                rb.o<T> oVar = this.f99965n.f99976e;
                rb.o<T> oVar2 = this.f99966o.f99976e;
                if (oVar != null && oVar2 != null) {
                    while (!g()) {
                        if (this.f99967p.get() != null) {
                            k();
                            org.reactivestreams.v<? super T> vVar = this.f103328b;
                            io.reactivex.internal.util.c cVar = this.f99967p;
                            n.a(cVar, cVar, vVar);
                            return;
                        }
                        boolean z10 = this.f99965n.f99977f;
                        T tPoll = this.f99969r;
                        if (tPoll == null) {
                            try {
                                tPoll = oVar.poll();
                                this.f99969r = tPoll;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                k();
                                io.reactivex.internal.util.c cVar2 = this.f99967p;
                                cVar2.getClass();
                                io.reactivex.internal.util.k.a(cVar2, th);
                                org.reactivestreams.v<? super T> vVar2 = this.f103328b;
                                io.reactivex.internal.util.c cVar3 = this.f99967p;
                                n.a(cVar3, cVar3, vVar2);
                                return;
                            }
                        }
                        boolean z11 = tPoll == null;
                        boolean z12 = this.f99966o.f99977f;
                        T tPoll2 = this.f99970s;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = oVar2.poll();
                                this.f99970s = tPoll2;
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                k();
                                io.reactivex.internal.util.c cVar4 = this.f99967p;
                                cVar4.getClass();
                                io.reactivex.internal.util.k.a(cVar4, th2);
                                org.reactivestreams.v<? super T> vVar3 = this.f103328b;
                                io.reactivex.internal.util.c cVar5 = this.f99967p;
                                n.a(cVar5, cVar5, vVar3);
                                return;
                            }
                        }
                        boolean z13 = tPoll2 == null;
                        if (z10 && z12 && z11 && z13) {
                            d(Boolean.TRUE);
                            return;
                        }
                        if (z10 && z12 && z11 != z13) {
                            k();
                            d(Boolean.FALSE);
                            return;
                        }
                        if (!z11 && !z13) {
                            try {
                                if (!this.f99964m.a(tPoll, tPoll2)) {
                                    k();
                                    d(Boolean.FALSE);
                                    return;
                                } else {
                                    this.f99969r = null;
                                    this.f99970s = null;
                                    this.f99965n.c();
                                    this.f99966o.c();
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                k();
                                io.reactivex.internal.util.c cVar6 = this.f99967p;
                                cVar6.getClass();
                                io.reactivex.internal.util.k.a(cVar6, th3);
                                org.reactivestreams.v<? super T> vVar4 = this.f103328b;
                                io.reactivex.internal.util.c cVar7 = this.f99967p;
                                n.a(cVar7, cVar7, vVar4);
                                return;
                            }
                        }
                    }
                    this.f99965n.b();
                    this.f99966o.b();
                    return;
                }
                if (g()) {
                    this.f99965n.b();
                    this.f99966o.b();
                    return;
                } else if (this.f99967p.get() != null) {
                    k();
                    org.reactivestreams.v<? super T> vVar5 = this.f103328b;
                    io.reactivex.internal.util.c cVar8 = this.f99967p;
                    n.a(cVar8, cVar8, vVar5);
                    return;
                }
                iAddAndGet = this.f99968q.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            c<T> cVar = this.f99965n;
            cVar.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar);
            c<T> cVar2 = this.f99966o;
            cVar2.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar2);
            if (this.f99968q.getAndIncrement() == 0) {
                this.f99965n.b();
                this.f99966o.b();
            }
        }

        void k() {
            c<T> cVar = this.f99965n;
            cVar.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar);
            this.f99965n.b();
            c<T> cVar2 = this.f99966o;
            cVar2.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar2);
            this.f99966o.b();
        }

        void l(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
            uVar.subscribe(this.f99965n);
            uVar2.subscribe(this.f99966o);
        }
    }

    /* JADX INFO: compiled from: FlowableSequenceEqual.java */
    interface b {
        void a(Throwable th);

        void b();
    }

    /* JADX INFO: compiled from: FlowableSequenceEqual.java */
    static final class c<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99971h = 4804128302091633067L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f99972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f99975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile rb.o<T> f99976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f99977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f99978g;

        c(b bVar, int i10) {
            this.f99972a = bVar;
            this.f99974c = i10 - (i10 >> 2);
            this.f99973b = i10;
        }

        public void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        void b() {
            rb.o<T> oVar = this.f99976e;
            if (oVar != null) {
                oVar.clear();
            }
        }

        public void c() {
            if (this.f99978g != 1) {
                long j10 = this.f99975d + 1;
                if (j10 < this.f99974c) {
                    this.f99975d = j10;
                } else {
                    this.f99975d = 0L;
                    get().request(j10);
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99977f = true;
            this.f99972a.b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99972a.a(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99978g != 0 || this.f99976e.offer(t10)) {
                this.f99972a.b();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(3);
                    if (iE == 1) {
                        this.f99978g = iE;
                        this.f99976e = lVar;
                        this.f99977f = true;
                        this.f99972a.b();
                        return;
                    }
                    if (iE == 2) {
                        this.f99978g = iE;
                        this.f99976e = lVar;
                        wVar.request(this.f99973b);
                        return;
                    }
                }
                this.f99976e = new io.reactivex.internal.queue.b(this.f99973b);
                wVar.request(this.f99973b);
            }
        }
    }

    public p3(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, qb.d<? super T, ? super T> dVar, int i10) {
        this.f99959a = uVar;
        this.f99960b = uVar2;
        this.f99961c = dVar;
        this.f99962d = i10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Boolean> vVar) {
        a aVar = new a(vVar, this.f99962d, this.f99961c);
        vVar.onSubscribe(aVar);
        aVar.l(this.f99959a, this.f99960b);
    }
}