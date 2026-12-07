package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableConcatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f100438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.internal.util.j f100440d;

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f100441a;

        static {
            int[] iArr = new int[io.reactivex.internal.util.j.values().length];
            f100441a = iArr;
            try {
                iArr[io.reactivex.internal.util.j.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100441a[io.reactivex.internal.util.j.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static abstract class b<T, R> extends AtomicInteger implements io.reactivex.q<T>, f<R>, org.reactivestreams.w {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f100442m = -3511336836796789179L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f100444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f100445c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f100446d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f100447e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f100448f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        rb.o<T> f100449g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f100450h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f100451i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f100453k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f100454l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e<R> f100443a = new e<>(this);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final io.reactivex.internal.util.c f100452j = new io.reactivex.internal.util.c();

        b(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
            this.f100444b = oVar;
            this.f100445c = i10;
            this.f100446d = i10 - (i10 >> 2);
        }

        @Override // io.reactivex.internal.operators.flowable.x.f
        public final void b() {
            this.f100453k = false;
            d();
        }

        abstract void d();

        abstract void e();

        @Override // org.reactivestreams.v
        public final void onComplete() {
            this.f100450h = true;
            d();
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            if (this.f100454l == 2 || this.f100449g.offer(t10)) {
                d();
            } else {
                this.f100447e.cancel();
                onError(new IllegalStateException("Queue full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public final void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100447e, wVar)) {
                this.f100447e = wVar;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f100454l = iE;
                        this.f100449g = lVar;
                        this.f100450h = true;
                        e();
                        d();
                        return;
                    }
                    if (iE == 2) {
                        this.f100454l = iE;
                        this.f100449g = lVar;
                        e();
                        wVar.request(this.f100445c);
                        return;
                    }
                }
                this.f100449g = new io.reactivex.internal.queue.b(this.f100445c);
                e();
                wVar.request(this.f100445c);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static final class c<T, R> extends b<T, R> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f100455p = -2945777694260521066L;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100456n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final boolean f100457o;

        c(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
            super(oVar, i10);
            this.f100456n = vVar;
            this.f100457o = z10;
        }

        @Override // io.reactivex.internal.operators.flowable.x.f
        public void a(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100452j;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f100457o) {
                this.f100447e.cancel();
                this.f100450h = true;
            }
            this.f100453k = false;
            d();
        }

        @Override // io.reactivex.internal.operators.flowable.x.f
        public void c(R r10) {
            this.f100456n.onNext(r10);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100451i) {
                return;
            }
            this.f100451i = true;
            this.f100443a.cancel();
            this.f100447e.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.x.b
        void d() {
            Object objCall;
            if (getAndIncrement() == 0) {
                while (!this.f100451i) {
                    if (!this.f100453k) {
                        boolean z10 = this.f100450h;
                        if (z10 && !this.f100457o && this.f100452j.get() != null) {
                            org.reactivestreams.v<? super R> vVar = this.f100456n;
                            io.reactivex.internal.util.c cVar = this.f100452j;
                            n.a(cVar, cVar, vVar);
                            return;
                        }
                        try {
                            T tPoll = this.f100449g.poll();
                            boolean z11 = tPoll == null;
                            if (z10 && z11) {
                                io.reactivex.internal.util.c cVar2 = this.f100452j;
                                cVar2.getClass();
                                Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                                if (thC != null) {
                                    this.f100456n.onError(thC);
                                    return;
                                } else {
                                    this.f100456n.onComplete();
                                    return;
                                }
                            }
                            if (!z11) {
                                try {
                                    org.reactivestreams.u<? extends R> uVarApply = this.f100444b.apply(tPoll);
                                    io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                                    org.reactivestreams.u<? extends R> uVar = uVarApply;
                                    if (this.f100454l != 1) {
                                        int i10 = this.f100448f + 1;
                                        if (i10 == this.f100446d) {
                                            this.f100448f = 0;
                                            this.f100447e.request(i10);
                                        } else {
                                            this.f100448f = i10;
                                        }
                                    }
                                    if (uVar instanceof Callable) {
                                        try {
                                            objCall = ((Callable) uVar).call();
                                        } catch (Throwable th) {
                                            io.reactivex.exceptions.a.b(th);
                                            io.reactivex.internal.util.c cVar3 = this.f100452j;
                                            cVar3.getClass();
                                            io.reactivex.internal.util.k.a(cVar3, th);
                                            if (!this.f100457o) {
                                                this.f100447e.cancel();
                                                org.reactivestreams.v<? super R> vVar2 = this.f100456n;
                                                io.reactivex.internal.util.c cVar4 = this.f100452j;
                                                n.a(cVar4, cVar4, vVar2);
                                                return;
                                            }
                                            objCall = null;
                                        }
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.f100443a.f()) {
                                            this.f100456n.onNext(objCall);
                                        } else {
                                            this.f100453k = true;
                                            this.f100443a.h(new g(objCall, this.f100443a));
                                        }
                                    } else {
                                        this.f100453k = true;
                                        uVar.subscribe(this.f100443a);
                                    }
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    this.f100447e.cancel();
                                    io.reactivex.internal.util.c cVar5 = this.f100452j;
                                    cVar5.getClass();
                                    io.reactivex.internal.util.k.a(cVar5, th2);
                                    org.reactivestreams.v<? super R> vVar3 = this.f100456n;
                                    io.reactivex.internal.util.c cVar6 = this.f100452j;
                                    n.a(cVar6, cVar6, vVar3);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.b(th3);
                            this.f100447e.cancel();
                            io.reactivex.internal.util.c cVar7 = this.f100452j;
                            cVar7.getClass();
                            io.reactivex.internal.util.k.a(cVar7, th3);
                            org.reactivestreams.v<? super R> vVar4 = this.f100456n;
                            io.reactivex.internal.util.c cVar8 = this.f100452j;
                            n.a(cVar8, cVar8, vVar4);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.x.b
        void e() {
            this.f100456n.onSubscribe(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100452j;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100450h = true;
                d();
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100443a.request(j10);
        }
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static final class d<T, R> extends b<T, R> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f100458p = 7898995095634264146L;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100459n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final AtomicInteger f100460o;

        d(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
            super(oVar, i10);
            this.f100459n = vVar;
            this.f100460o = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.x.f
        public void a(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100452j;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100447e.cancel();
            if (getAndIncrement() == 0) {
                org.reactivestreams.v<? super R> vVar = this.f100459n;
                io.reactivex.internal.util.c cVar2 = this.f100452j;
                n.a(cVar2, cVar2, vVar);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.x.f
        public void c(R r10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f100459n.onNext(r10);
                if (compareAndSet(1, 0)) {
                    return;
                }
                org.reactivestreams.v<? super R> vVar = this.f100459n;
                io.reactivex.internal.util.c cVar = this.f100452j;
                n.a(cVar, cVar, vVar);
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100451i) {
                return;
            }
            this.f100451i = true;
            this.f100443a.cancel();
            this.f100447e.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.x.b
        void d() {
            if (this.f100460o.getAndIncrement() == 0) {
                while (!this.f100451i) {
                    if (!this.f100453k) {
                        boolean z10 = this.f100450h;
                        try {
                            T tPoll = this.f100449g.poll();
                            boolean z11 = tPoll == null;
                            if (z10 && z11) {
                                this.f100459n.onComplete();
                                return;
                            }
                            if (!z11) {
                                try {
                                    org.reactivestreams.u<? extends R> uVarApply = this.f100444b.apply(tPoll);
                                    io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                                    org.reactivestreams.u<? extends R> uVar = uVarApply;
                                    if (this.f100454l != 1) {
                                        int i10 = this.f100448f + 1;
                                        if (i10 == this.f100446d) {
                                            this.f100448f = 0;
                                            this.f100447e.request(i10);
                                        } else {
                                            this.f100448f = i10;
                                        }
                                    }
                                    if (uVar instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) uVar).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (!this.f100443a.f()) {
                                                this.f100453k = true;
                                                this.f100443a.h(new g(objCall, this.f100443a));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.f100459n.onNext(objCall);
                                                if (!compareAndSet(1, 0)) {
                                                    org.reactivestreams.v<? super R> vVar = this.f100459n;
                                                    io.reactivex.internal.util.c cVar = this.f100452j;
                                                    n.a(cVar, cVar, vVar);
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            io.reactivex.exceptions.a.b(th);
                                            this.f100447e.cancel();
                                            io.reactivex.internal.util.c cVar2 = this.f100452j;
                                            cVar2.getClass();
                                            io.reactivex.internal.util.k.a(cVar2, th);
                                            org.reactivestreams.v<? super R> vVar2 = this.f100459n;
                                            io.reactivex.internal.util.c cVar3 = this.f100452j;
                                            n.a(cVar3, cVar3, vVar2);
                                            return;
                                        }
                                    } else {
                                        this.f100453k = true;
                                        uVar.subscribe(this.f100443a);
                                    }
                                } catch (Throwable th2) {
                                    io.reactivex.exceptions.a.b(th2);
                                    this.f100447e.cancel();
                                    io.reactivex.internal.util.c cVar4 = this.f100452j;
                                    cVar4.getClass();
                                    io.reactivex.internal.util.k.a(cVar4, th2);
                                    org.reactivestreams.v<? super R> vVar3 = this.f100459n;
                                    io.reactivex.internal.util.c cVar5 = this.f100452j;
                                    n.a(cVar5, cVar5, vVar3);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            io.reactivex.exceptions.a.b(th3);
                            this.f100447e.cancel();
                            io.reactivex.internal.util.c cVar6 = this.f100452j;
                            cVar6.getClass();
                            io.reactivex.internal.util.k.a(cVar6, th3);
                            org.reactivestreams.v<? super R> vVar4 = this.f100459n;
                            io.reactivex.internal.util.c cVar7 = this.f100452j;
                            n.a(cVar7, cVar7, vVar4);
                            return;
                        }
                    }
                    if (this.f100460o.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.x.b
        void e() {
            this.f100459n.onSubscribe(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100452j;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100443a.cancel();
            if (getAndIncrement() == 0) {
                org.reactivestreams.v<? super R> vVar = this.f100459n;
                io.reactivex.internal.util.c cVar2 = this.f100452j;
                n.a(cVar2, cVar2, vVar);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100443a.request(j10);
        }
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static final class e<R> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<R> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f100461l = 897683679971470653L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final f<R> f100462j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f100463k;

        e(f<R> fVar) {
            super(false);
            this.f100462j = fVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            long j10 = this.f100463k;
            if (j10 != 0) {
                this.f100463k = 0L;
                g(j10);
            }
            this.f100462j.b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            long j10 = this.f100463k;
            if (j10 != 0) {
                this.f100463k = 0L;
                g(j10);
            }
            this.f100462j.a(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(R r10) {
            this.f100463k++;
            this.f100462j.c(r10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            h(wVar);
        }
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    interface f<T> {
        void a(Throwable th);

        void b();

        void c(T t10);
    }

    /* JADX INFO: compiled from: FlowableConcatMap.java */
    static final class g<T> extends AtomicBoolean implements org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f100465b;

        g(T t10, org.reactivestreams.v<? super T> vVar) {
            this.f100465b = t10;
            this.f100464a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j10 <= 0 || !compareAndSet(false, true)) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f100464a;
            vVar.onNext(this.f100465b);
            vVar.onComplete();
        }
    }

    public x(io.reactivex.l<T> lVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
        super(lVar);
        this.f100438b = oVar;
        this.f100439c = i10;
        this.f100440d = jVar;
    }

    public static <T, R> org.reactivestreams.v<T> d(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
        int i11 = a.f100441a[jVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? new d(vVar, oVar, i10) : new c(vVar, oVar, i10, true) : new c(vVar, oVar, i10, false);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        if (m3.b(this.f98956a, vVar, this.f100438b)) {
            return;
        }
        this.f98956a.subscribe(d(vVar, this.f100438b, this.f100439c, this.f100440d));
    }
}