package io.reactivex.internal.operators.flowable;

import io.reactivex.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableBufferTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f100041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f100042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f100043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Callable<U> f100044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f100045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f100046h;

    /* JADX INFO: compiled from: FlowableBufferTimed.java */
    static final class a<T, U extends Collection<? super T>> extends io.reactivex.internal.subscribers.n<T, U, U> implements org.reactivestreams.w, Runnable, io.reactivex.disposables.c {
        final Callable<U> D2;
        final long E2;
        final TimeUnit F2;
        final int G2;
        final boolean H2;
        final j0.c I2;
        U J2;
        io.reactivex.disposables.c K2;
        org.reactivestreams.w L2;
        long M2;
        long N2;

        a(org.reactivestreams.v<? super U> vVar, Callable<U> callable, long j10, TimeUnit timeUnit, int i10, boolean z10, j0.c cVar) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.D2 = callable;
            this.E2 = j10;
            this.F2 = timeUnit;
            this.G2 = i10;
            this.H2 = z10;
            this.I2 = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.A2) {
                return;
            }
            this.A2 = true;
            dispose();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            synchronized (this) {
                this.J2 = null;
            }
            this.L2.cancel();
            this.I2.dispose();
        }

        @Override // io.reactivex.internal.subscribers.n, io.reactivex.internal.util.u
        public boolean e(org.reactivestreams.v vVar, Object obj) {
            vVar.onNext((Collection) obj);
            return true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.I2.isDisposed();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean j(org.reactivestreams.v<? super U> vVar, U u10) {
            vVar.onNext(u10);
            return true;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            U u10;
            synchronized (this) {
                u10 = this.J2;
                this.J2 = null;
            }
            if (u10 != null) {
                this.f103263z2.offer(u10);
                this.B2 = true;
                if (b()) {
                    io.reactivex.internal.util.v.e(this.f103263z2, this.f103262y2, false, this, this);
                }
                this.I2.dispose();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            synchronized (this) {
                this.J2 = null;
            }
            this.f103262y2.onError(th);
            this.I2.dispose();
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x0077
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // org.reactivestreams.v
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U extends java.util.Collection<? super T> r0 = r7.J2     // Catch: java.lang.Throwable -> L72
                if (r0 != 0) goto Lc
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r0 = move-exception
                r8 = r0
                r1 = r7
                goto L75
            Lc:
                r0.add(r8)     // Catch: java.lang.Throwable -> L72
                int r8 = r0.size()     // Catch: java.lang.Throwable -> L72
                int r1 = r7.G2     // Catch: java.lang.Throwable -> L72
                if (r8 >= r1) goto L19
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L19:
                r8 = 0
                r7.J2 = r8     // Catch: java.lang.Throwable -> L72
                long r1 = r7.M2     // Catch: java.lang.Throwable -> L72
                r3 = 1
                long r1 = r1 + r3
                r7.M2 = r1     // Catch: java.lang.Throwable -> L72
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L72
                boolean r8 = r7.H2
                if (r8 == 0) goto L2d
                io.reactivex.disposables.c r8 = r7.K2
                r8.dispose()
            L2d:
                r8 = 0
                r7.h(r0, r8, r7)
                java.util.concurrent.Callable<U extends java.util.Collection<? super T>> r8 = r7.D2     // Catch: java.lang.Throwable -> L63
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L63
                java.lang.String r0 = "The supplied buffer is null"
                io.reactivex.internal.functions.b.g(r8, r0)     // Catch: java.lang.Throwable -> L63
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L63
                monitor-enter(r7)
                r7.J2 = r8     // Catch: java.lang.Throwable -> L5c
                long r0 = r7.N2     // Catch: java.lang.Throwable -> L5c
                long r0 = r0 + r3
                r7.N2 = r0     // Catch: java.lang.Throwable -> L5c
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L5c
                boolean r8 = r7.H2
                if (r8 == 0) goto L5a
                io.reactivex.j0$c r0 = r7.I2
                long r2 = r7.E2
                java.util.concurrent.TimeUnit r6 = r7.F2
                r4 = r2
                r1 = r7
                io.reactivex.disposables.c r8 = r0.d(r1, r2, r4, r6)
                r1.K2 = r8
                return
            L5a:
                r1 = r7
                return
            L5c:
                r0 = move-exception
                r1 = r7
            L5e:
                r8 = r0
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L61
                throw r8
            L61:
                r0 = move-exception
                goto L5e
            L63:
                r0 = move-exception
                r1 = r7
                r8 = r0
                io.reactivex.exceptions.a.b(r8)
                r7.cancel()
                org.reactivestreams.v<? super V> r0 = r1.f103262y2
                r0.onError(r8)
                return
            L72:
                r0 = move-exception
                r1 = r7
            L74:
                r8 = r0
            L75:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L77
                throw r8
            L77:
                r0 = move-exception
                goto L74
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.r.a.onNext(java.lang.Object):void");
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.L2, wVar)) {
                this.L2 = wVar;
                try {
                    U uCall = this.D2.call();
                    io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                    this.J2 = uCall;
                    this.f103262y2.onSubscribe(this);
                    j0.c cVar = this.I2;
                    long j10 = this.E2;
                    this.K2 = cVar.d(this, j10, j10, this.F2);
                    wVar.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.I2.dispose();
                    wVar.cancel();
                    io.reactivex.internal.subscriptions.g.b(th, this.f103262y2);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U uCall = this.D2.call();
                io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                U u10 = uCall;
                synchronized (this) {
                    U u11 = this.J2;
                    if (u11 != null && this.M2 == this.N2) {
                        this.J2 = u10;
                        h(u11, false, this);
                    }
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                this.f103262y2.onError(th);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableBufferTimed.java */
    static final class b<T, U extends Collection<? super T>> extends io.reactivex.internal.subscribers.n<T, U, U> implements org.reactivestreams.w, Runnable, io.reactivex.disposables.c {
        final Callable<U> D2;
        final long E2;
        final TimeUnit F2;
        final io.reactivex.j0 G2;
        org.reactivestreams.w H2;
        U I2;
        final AtomicReference<io.reactivex.disposables.c> J2;

        b(org.reactivestreams.v<? super U> vVar, Callable<U> callable, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.J2 = new AtomicReference<>();
            this.D2 = callable;
            this.E2 = j10;
            this.F2 = timeUnit;
            this.G2 = j0Var;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.A2 = true;
            this.H2.cancel();
            io.reactivex.internal.disposables.d.a(this.J2);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.internal.subscribers.n, io.reactivex.internal.util.u
        public /* bridge */ /* synthetic */ boolean e(org.reactivestreams.v vVar, Object obj) {
            j(vVar, (Collection) obj);
            return true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.J2.get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean j(org.reactivestreams.v<? super U> vVar, U u10) {
            this.f103262y2.onNext((Object) u10);
            return true;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.J2);
            synchronized (this) {
                try {
                    U u10 = this.I2;
                    if (u10 == null) {
                        return;
                    }
                    this.I2 = null;
                    this.f103263z2.offer(u10);
                    this.B2 = true;
                    if (b()) {
                        io.reactivex.internal.util.v.e(this.f103263z2, this.f103262y2, false, null, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.J2);
            synchronized (this) {
                this.I2 = null;
            }
            this.f103262y2.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.I2;
                    if (u10 != null) {
                        u10.add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.H2, wVar)) {
                this.H2 = wVar;
                try {
                    U uCall = this.D2.call();
                    io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                    this.I2 = uCall;
                    this.f103262y2.onSubscribe(this);
                    if (!this.A2) {
                        wVar.request(Long.MAX_VALUE);
                        io.reactivex.j0 j0Var = this.G2;
                        long j10 = this.E2;
                        io.reactivex.disposables.c cVarH = j0Var.h(this, j10, j10, this.F2);
                        if (androidx.compose.animation.core.a2.a(this.J2, null, cVarH)) {
                            return;
                        }
                        cVarH.dispose();
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    io.reactivex.internal.subscriptions.g.b(th, this.f103262y2);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U uCall = this.D2.call();
                io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        U u11 = this.I2;
                        if (u11 == null) {
                            return;
                        }
                        this.I2 = u10;
                        g(u11, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f103262y2.onError(th2);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableBufferTimed.java */
    static final class c<T, U extends Collection<? super T>> extends io.reactivex.internal.subscribers.n<T, U, U> implements org.reactivestreams.w, Runnable {
        final Callable<U> D2;
        final long E2;
        final long F2;
        final TimeUnit G2;
        final j0.c H2;
        final List<U> I2;
        org.reactivestreams.w J2;

        /* JADX INFO: compiled from: FlowableBufferTimed.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final U f100047a;

            a(U u10) {
                this.f100047a = u10;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.I2.remove(this.f100047a);
                }
                c cVar = c.this;
                cVar.h(this.f100047a, false, cVar.H2);
            }
        }

        c(org.reactivestreams.v<? super U> vVar, Callable<U> callable, long j10, long j11, TimeUnit timeUnit, j0.c cVar) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.D2 = callable;
            this.E2 = j10;
            this.F2 = j11;
            this.G2 = timeUnit;
            this.H2 = cVar;
            this.I2 = new LinkedList();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.A2 = true;
            this.J2.cancel();
            this.H2.dispose();
            l();
        }

        @Override // io.reactivex.internal.subscribers.n, io.reactivex.internal.util.u
        public boolean e(org.reactivestreams.v vVar, Object obj) {
            vVar.onNext((Collection) obj);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean j(org.reactivestreams.v<? super U> vVar, U u10) {
            vVar.onNext(u10);
            return true;
        }

        void l() {
            synchronized (this) {
                this.I2.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.I2);
                this.I2.clear();
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                this.f103263z2.offer((U) ((Collection) obj));
            }
            this.B2 = true;
            if (b()) {
                io.reactivex.internal.util.v.e(this.f103263z2, this.f103262y2, false, this.H2, this);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.B2 = true;
            this.H2.dispose();
            l();
            this.f103262y2.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.I2.iterator();
                    while (it.hasNext()) {
                        it.next().add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.J2, wVar)) {
                this.J2 = wVar;
                try {
                    U uCall = this.D2.call();
                    io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                    U u10 = uCall;
                    this.I2.add(u10);
                    this.f103262y2.onSubscribe(this);
                    wVar.request(Long.MAX_VALUE);
                    j0.c cVar = this.H2;
                    long j10 = this.F2;
                    cVar.d(this, j10, j10, this.G2);
                    this.H2.c(new a(u10), this.E2, this.G2);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.H2.dispose();
                    wVar.cancel();
                    io.reactivex.internal.subscriptions.g.b(th, this.f103262y2);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.A2) {
                return;
            }
            try {
                U uCall = this.D2.call();
                io.reactivex.internal.functions.b.g(uCall, "The supplied buffer is null");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        if (this.A2) {
                            return;
                        }
                        this.I2.add(u10);
                        this.H2.c(new a(u10), this.E2, this.G2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f103262y2.onError(th2);
            }
        }
    }

    public r(io.reactivex.l<T> lVar, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, Callable<U> callable, int i10, boolean z10) {
        super(lVar);
        this.f100040b = j10;
        this.f100041c = j11;
        this.f100042d = timeUnit;
        this.f100043e = j0Var;
        this.f100044f = callable;
        this.f100045g = i10;
        this.f100046h = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        long j10 = this.f100040b;
        if (j10 == this.f100041c && this.f100045g == Integer.MAX_VALUE) {
            this.f98956a.subscribe((io.reactivex.q) new b(new io.reactivex.subscribers.e(vVar, false), this.f100044f, j10, this.f100042d, this.f100043e));
            return;
        }
        j0.c cVarD = this.f100043e.d();
        long j11 = this.f100040b;
        long j12 = this.f100041c;
        if (j11 == j12) {
            this.f98956a.subscribe((io.reactivex.q) new a(new io.reactivex.subscribers.e(vVar, false), this.f100044f, j11, this.f100042d, this.f100045g, this.f100046h, cVarD));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new c(new io.reactivex.subscribers.e(vVar, false), this.f100044f, j11, j12, this.f100042d, cVarD));
        }
    }
}