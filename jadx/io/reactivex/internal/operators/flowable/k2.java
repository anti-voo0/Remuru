package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableObserveOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f99603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99605d;

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    static abstract class a<T> extends io.reactivex.internal.subscriptions.c<T> implements io.reactivex.q<T>, Runnable {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99606o = -8241002408341274697L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j0.c f99607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f99608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f99609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f99610e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99611f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99612g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        rb.o<T> f99613h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99614i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99615j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Throwable f99616k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f99617l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f99618m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f99619n;

        a(j0.c cVar, boolean z10, int i10) {
            this.f99607b = cVar;
            this.f99608c = z10;
            this.f99609d = i10;
            this.f99610e = i10 - (i10 >> 2);
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            if (this.f99614i) {
                return;
            }
            this.f99614i = true;
            this.f99612g.cancel();
            this.f99607b.dispose();
            if (this.f99619n || getAndIncrement() != 0) {
                return;
            }
            this.f99613h.clear();
        }

        @Override // rb.o
        public final void clear() {
            this.f99613h.clear();
        }

        final boolean d(boolean z10, boolean z11, org.reactivestreams.v<?> vVar) {
            if (this.f99614i) {
                clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f99608c) {
                if (!z11) {
                    return false;
                }
                this.f99614i = true;
                Throwable th = this.f99616k;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                this.f99607b.dispose();
                return true;
            }
            Throwable th2 = this.f99616k;
            if (th2 != null) {
                this.f99614i = true;
                clear();
                vVar.onError(th2);
                this.f99607b.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f99614i = true;
            vVar.onComplete();
            this.f99607b.dispose();
            return true;
        }

        @Override // rb.k
        public final int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f99619n = true;
            return 2;
        }

        abstract void g();

        abstract void h();

        @Override // rb.o
        public final boolean isEmpty() {
            return this.f99613h.isEmpty();
        }

        abstract void k();

        final void l() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f99607b.b(this);
        }

        @Override // org.reactivestreams.v
        public final void onComplete() {
            if (this.f99615j) {
                return;
            }
            this.f99615j = true;
            l();
        }

        @Override // org.reactivestreams.v
        public final void onError(Throwable th) {
            if (this.f99615j) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99616k = th;
            this.f99615j = true;
            l();
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            if (this.f99615j) {
                return;
            }
            if (this.f99617l == 2) {
                l();
                return;
            }
            if (!this.f99613h.offer(t10)) {
                this.f99612g.cancel();
                this.f99616k = new MissingBackpressureException("Queue is full?!");
                this.f99615j = true;
            }
            l();
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99611f, j10);
                l();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f99619n) {
                h();
            } else if (this.f99617l == 1) {
                k();
            } else {
                g();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    static final class b<T> extends a<T> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final long f99620r = 644624475404284533L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final rb.a<? super T> f99621p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f99622q;

        b(rb.a<? super T> aVar, j0.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.f99621p = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void g() {
            rb.a<? super T> aVar = this.f99621p;
            rb.o<T> oVar = this.f99613h;
            long j10 = this.f99618m;
            long j11 = this.f99622q;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.f99611f.get();
                while (j10 != j12) {
                    boolean z10 = this.f99615j;
                    try {
                        T tPoll = oVar.poll();
                        boolean z11 = tPoll == null;
                        if (d(z10, z11, aVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        if (aVar.tryOnNext(tPoll)) {
                            j10++;
                        }
                        j11++;
                        if (j11 == this.f99610e) {
                            this.f99612g.request(j11);
                            j11 = 0;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99614i = true;
                        this.f99612g.cancel();
                        oVar.clear();
                        aVar.onError(th);
                        this.f99607b.dispose();
                        return;
                    }
                }
                if (j10 == j12 && d(this.f99615j, oVar.isEmpty(), aVar)) {
                    return;
                }
                int i10 = get();
                if (iAddAndGet == i10) {
                    this.f99618m = j10;
                    this.f99622q = j11;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i10;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void h() {
            int iAddAndGet = 1;
            while (!this.f99614i) {
                boolean z10 = this.f99615j;
                this.f99621p.onNext(null);
                if (z10) {
                    this.f99614i = true;
                    Throwable th = this.f99616k;
                    if (th != null) {
                        this.f99621p.onError(th);
                    } else {
                        this.f99621p.onComplete();
                    }
                    this.f99607b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void k() {
            rb.a<? super T> aVar = this.f99621p;
            rb.o<T> oVar = this.f99613h;
            long j10 = this.f99618m;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.f99611f.get();
                while (j10 != j11) {
                    try {
                        T tPoll = oVar.poll();
                        if (this.f99614i) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f99614i = true;
                            aVar.onComplete();
                            this.f99607b.dispose();
                            return;
                        } else if (aVar.tryOnNext(tPoll)) {
                            j10++;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99614i = true;
                        this.f99612g.cancel();
                        aVar.onError(th);
                        this.f99607b.dispose();
                        return;
                    }
                }
                if (this.f99614i) {
                    return;
                }
                if (oVar.isEmpty()) {
                    this.f99614i = true;
                    aVar.onComplete();
                    this.f99607b.dispose();
                    return;
                } else {
                    int i10 = get();
                    if (iAddAndGet == i10) {
                        this.f99618m = j10;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i10;
                    }
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99612g, wVar)) {
                this.f99612g = wVar;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f99617l = 1;
                        this.f99613h = lVar;
                        this.f99615j = true;
                        this.f99621p.onSubscribe(this);
                        return;
                    }
                    if (iE == 2) {
                        this.f99617l = 2;
                        this.f99613h = lVar;
                        this.f99621p.onSubscribe(this);
                        wVar.request(this.f99609d);
                        return;
                    }
                }
                this.f99613h = new io.reactivex.internal.queue.b(this.f99609d);
                this.f99621p.onSubscribe(this);
                wVar.request(this.f99609d);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f99613h.poll();
            if (tPoll != null && this.f99617l != 1) {
                long j10 = this.f99622q + 1;
                if (j10 == this.f99610e) {
                    this.f99622q = 0L;
                    this.f99612g.request(j10);
                    return tPoll;
                }
                this.f99622q = j10;
            }
            return tPoll;
        }
    }

    /* JADX INFO: compiled from: FlowableObserveOn.java */
    static final class c<T> extends a<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f99623q = -4547113800637756442L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99624p;

        c(org.reactivestreams.v<? super T> vVar, j0.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.f99624p = vVar;
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void g() {
            org.reactivestreams.v<? super T> vVar = this.f99624p;
            rb.o<T> oVar = this.f99613h;
            long j10 = this.f99618m;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f99611f.get();
                while (j10 != jAddAndGet) {
                    boolean z10 = this.f99615j;
                    try {
                        T tPoll = oVar.poll();
                        boolean z11 = tPoll == null;
                        if (d(z10, z11, vVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        vVar.onNext(tPoll);
                        j10++;
                        if (j10 == this.f99610e) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f99611f.addAndGet(-j10);
                            }
                            this.f99612g.request(j10);
                            j10 = 0;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99614i = true;
                        this.f99612g.cancel();
                        oVar.clear();
                        vVar.onError(th);
                        this.f99607b.dispose();
                        return;
                    }
                }
                if (j10 == jAddAndGet && d(this.f99615j, oVar.isEmpty(), vVar)) {
                    return;
                }
                int i10 = get();
                if (iAddAndGet == i10) {
                    this.f99618m = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i10;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void h() {
            int iAddAndGet = 1;
            while (!this.f99614i) {
                boolean z10 = this.f99615j;
                this.f99624p.onNext(null);
                if (z10) {
                    this.f99614i = true;
                    Throwable th = this.f99616k;
                    if (th != null) {
                        this.f99624p.onError(th);
                    } else {
                        this.f99624p.onComplete();
                    }
                    this.f99607b.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.k2.a
        void k() {
            org.reactivestreams.v<? super T> vVar = this.f99624p;
            rb.o<T> oVar = this.f99613h;
            long j10 = this.f99618m;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.f99611f.get();
                while (j10 != j11) {
                    try {
                        T tPoll = oVar.poll();
                        if (this.f99614i) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f99614i = true;
                            vVar.onComplete();
                            this.f99607b.dispose();
                            return;
                        }
                        vVar.onNext(tPoll);
                        j10++;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99614i = true;
                        this.f99612g.cancel();
                        vVar.onError(th);
                        this.f99607b.dispose();
                        return;
                    }
                }
                if (this.f99614i) {
                    return;
                }
                if (oVar.isEmpty()) {
                    this.f99614i = true;
                    vVar.onComplete();
                    this.f99607b.dispose();
                    return;
                } else {
                    int i10 = get();
                    if (iAddAndGet == i10) {
                        this.f99618m = j10;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i10;
                    }
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99612g, wVar)) {
                this.f99612g = wVar;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f99617l = 1;
                        this.f99613h = lVar;
                        this.f99615j = true;
                        this.f99624p.onSubscribe(this);
                        return;
                    }
                    if (iE == 2) {
                        this.f99617l = 2;
                        this.f99613h = lVar;
                        this.f99624p.onSubscribe(this);
                        wVar.request(this.f99609d);
                        return;
                    }
                }
                this.f99613h = new io.reactivex.internal.queue.b(this.f99609d);
                this.f99624p.onSubscribe(this);
                wVar.request(this.f99609d);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T tPoll = this.f99613h.poll();
            if (tPoll != null && this.f99617l != 1) {
                long j10 = this.f99618m + 1;
                if (j10 == this.f99610e) {
                    this.f99618m = 0L;
                    this.f99612g.request(j10);
                    return tPoll;
                }
                this.f99618m = j10;
            }
            return tPoll;
        }
    }

    public k2(io.reactivex.l<T> lVar, io.reactivex.j0 j0Var, boolean z10, int i10) {
        super(lVar);
        this.f99603b = j0Var;
        this.f99604c = z10;
        this.f99605d = i10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        j0.c cVarD = this.f99603b.d();
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new b((rb.a) vVar, cVarD, this.f99604c, this.f99605d));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new c(vVar, cVarD, this.f99604c, this.f99605d));
        }
    }
}