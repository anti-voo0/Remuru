package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableFlattenIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g1<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f99335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99336c;

    /* JADX INFO: compiled from: FlowableFlattenIterable.java */
    static final class a<T, R> extends io.reactivex.internal.subscriptions.c<R> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99337o = -3096000382929934955L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f99339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f99340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f99341e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99343g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        rb.o<T> f99344h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99345i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99346j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Iterator<? extends R> f99348l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f99349m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f99350n;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicReference<Throwable> f99347k = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99342f = new AtomicLong();

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar, int i10) {
            this.f99338b = vVar;
            this.f99339c = oVar;
            this.f99340d = i10;
            this.f99341e = i10 - (i10 >> 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x0127 A[PHI: r6
          0x0127: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0081, B:68:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<?> vVar = this.f99338b;
            rb.o<T> oVar = this.f99344h;
            boolean z10 = true;
            boolean z11 = this.f99350n != 1;
            Iterator<? extends R> it = this.f99348l;
            int iAddAndGet = 1;
            while (true) {
                if (it == null) {
                    boolean z12 = this.f99345i;
                    try {
                        T tPoll = oVar.poll();
                        if (d(z12, tPoll == null ? z10 : false, vVar, oVar)) {
                            return;
                        }
                        if (tPoll != null) {
                            try {
                                it = this.f99339c.apply(tPoll).iterator();
                                if (it.hasNext()) {
                                    this.f99348l = it;
                                } else {
                                    g(z11);
                                    it = null;
                                }
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f99343g.cancel();
                                io.reactivex.internal.util.k.a(this.f99347k, th);
                                vVar.onError(io.reactivex.internal.util.k.c(this.f99347k));
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f99343g.cancel();
                        io.reactivex.internal.util.k.a(this.f99347k, th2);
                        Throwable thC = io.reactivex.internal.util.k.c(this.f99347k);
                        this.f99348l = null;
                        oVar.clear();
                        vVar.onError(thC);
                        return;
                    }
                }
                if (it != null) {
                    long j10 = this.f99342f.get();
                    long j11 = 0;
                    while (true) {
                        if (j11 == j10) {
                            break;
                        }
                        if (d(this.f99345i, false, vVar, oVar)) {
                            return;
                        }
                        try {
                            R next = it.next();
                            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                            vVar.onNext(next);
                            if (d(this.f99345i, false, vVar, oVar)) {
                                return;
                            }
                            j11++;
                            try {
                                if (!it.hasNext()) {
                                    g(z11);
                                    this.f99348l = null;
                                    it = null;
                                    break;
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                this.f99348l = null;
                                this.f99343g.cancel();
                                io.reactivex.internal.util.k.a(this.f99347k, th3);
                                vVar.onError(io.reactivex.internal.util.k.c(this.f99347k));
                                return;
                            }
                        } catch (Throwable th4) {
                            io.reactivex.exceptions.a.b(th4);
                            this.f99348l = null;
                            this.f99343g.cancel();
                            io.reactivex.internal.util.k.a(this.f99347k, th4);
                            vVar.onError(io.reactivex.internal.util.k.c(this.f99347k));
                            return;
                        }
                    }
                    if (j11 == j10) {
                        if (d(this.f99345i, oVar.isEmpty() && it == null, vVar, oVar)) {
                            return;
                        }
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f99342f.addAndGet(-j11);
                    }
                    if (it != null) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                    z10 = true;
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99346j) {
                return;
            }
            this.f99346j = true;
            this.f99343g.cancel();
            if (getAndIncrement() == 0) {
                this.f99344h.clear();
            }
        }

        @Override // rb.o
        public void clear() {
            this.f99348l = null;
            this.f99344h.clear();
        }

        boolean d(boolean z10, boolean z11, org.reactivestreams.v<?> vVar, rb.o<?> oVar) {
            if (this.f99346j) {
                this.f99348l = null;
                oVar.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f99347k.get() == null) {
                if (!z11) {
                    return false;
                }
                vVar.onComplete();
                return true;
            }
            Throwable thC = io.reactivex.internal.util.k.c(this.f99347k);
            this.f99348l = null;
            oVar.clear();
            vVar.onError(thC);
            return true;
        }

        @Override // rb.k
        public int e(int i10) {
            return ((i10 & 1) == 0 || this.f99350n != 1) ? 0 : 1;
        }

        void g(boolean z10) {
            if (z10) {
                int i10 = this.f99349m + 1;
                if (i10 != this.f99341e) {
                    this.f99349m = i10;
                } else {
                    this.f99349m = 0;
                    this.f99343g.request(i10);
                }
            }
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f99348l == null && this.f99344h.isEmpty();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99345i) {
                return;
            }
            this.f99345i = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99345i || !io.reactivex.internal.util.k.a(this.f99347k, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99345i = true;
                b();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99345i) {
                return;
            }
            if (this.f99350n != 0 || this.f99344h.offer(t10)) {
                b();
            } else {
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99343g, wVar)) {
                this.f99343g = wVar;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(3);
                    if (iE == 1) {
                        this.f99350n = iE;
                        this.f99344h = lVar;
                        this.f99345i = true;
                        this.f99338b.onSubscribe(this);
                        return;
                    }
                    if (iE == 2) {
                        this.f99350n = iE;
                        this.f99344h = lVar;
                        this.f99338b.onSubscribe(this);
                        wVar.request(this.f99340d);
                        return;
                    }
                }
                this.f99344h = new io.reactivex.internal.queue.b(this.f99340d);
                this.f99338b.onSubscribe(this);
                wVar.request(this.f99340d);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f99348l;
            while (true) {
                if (it == null) {
                    T tPoll = this.f99344h.poll();
                    if (tPoll != null) {
                        it = this.f99339c.apply(tPoll).iterator();
                        if (it.hasNext()) {
                            this.f99348l = it;
                            break;
                        }
                        it = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R next = it.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f99348l = null;
            }
            return next;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99342f, j10);
                b();
            }
        }
    }

    public g1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar, int i10) {
        super(lVar);
        this.f99335b = oVar;
        this.f99336c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        io.reactivex.l lVar = this.f98956a;
        if (!(lVar instanceof Callable)) {
            lVar.subscribe((io.reactivex.q) new a(vVar, this.f99335b, this.f99336c));
            return;
        }
        try {
            Object objCall = ((Callable) lVar).call();
            if (objCall == null) {
                io.reactivex.internal.subscriptions.g.a(vVar);
                return;
            }
            try {
                k1.d(vVar, this.f99335b.apply(objCall).iterator());
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.subscriptions.g.b(th, vVar);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.internal.subscriptions.g.b(th2, vVar);
        }
    }
}