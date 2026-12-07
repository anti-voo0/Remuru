package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableBufferTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T, U extends Collection<? super T>> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f102056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f102057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Callable<U> f102058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f102059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f102060h;

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    static final class a<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.v<T, U, U> implements Runnable, io.reactivex.disposables.c {
        final Callable<U> M;
        final long Q;
        io.reactivex.disposables.c Q1;
        final TimeUnit X;
        final int Y;
        final boolean Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        final j0.c f102061p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        U f102062p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        io.reactivex.disposables.c f102063p2;

        /* JADX INFO: renamed from: w2, reason: collision with root package name */
        long f102064w2;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        long f102065x2;

        a(io.reactivex.i0<? super U> i0Var, Callable<U> callable, long j10, TimeUnit timeUnit, int i10, boolean z10, j0.c cVar) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.M = callable;
            this.Q = j10;
            this.X = timeUnit;
            this.Y = i10;
            this.Z = z10;
            this.f102061p0 = cVar;
        }

        @Override // io.reactivex.internal.observers.v, io.reactivex.internal.util.r
        public void d(io.reactivex.i0 i0Var, Object obj) {
            i0Var.onNext((Collection) obj);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.H) {
                return;
            }
            this.H = true;
            this.f102063p2.dispose();
            this.f102061p0.dispose();
            synchronized (this) {
                this.f102062p1 = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void h(io.reactivex.i0<? super U> i0Var, U u10) {
            i0Var.onNext(u10);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            U u10;
            this.f102061p0.dispose();
            synchronized (this) {
                u10 = this.f102062p1;
                this.f102062p1 = null;
            }
            if (u10 != null) {
                this.G.offer(u10);
                this.I = true;
                if (b()) {
                    io.reactivex.internal.util.v.d(this.G, this.F, false, this, this);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            synchronized (this) {
                this.f102062p1 = null;
            }
            this.F.onError(th);
            this.f102061p0.dispose();
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:45:0x0077
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // io.reactivex.i0
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U extends java.util.Collection<? super T> r0 = r7.f102062p1     // Catch: java.lang.Throwable -> L72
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
                int r1 = r7.Y     // Catch: java.lang.Throwable -> L72
                if (r8 >= r1) goto L19
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L19:
                r8 = 0
                r7.f102062p1 = r8     // Catch: java.lang.Throwable -> L72
                long r1 = r7.f102064w2     // Catch: java.lang.Throwable -> L72
                r3 = 1
                long r1 = r1 + r3
                r7.f102064w2 = r1     // Catch: java.lang.Throwable -> L72
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L72
                boolean r8 = r7.Z
                if (r8 == 0) goto L2d
                io.reactivex.disposables.c r8 = r7.Q1
                r8.dispose()
            L2d:
                r8 = 0
                r7.g(r0, r8, r7)
                java.util.concurrent.Callable<U extends java.util.Collection<? super T>> r8 = r7.M     // Catch: java.lang.Throwable -> L63
                java.lang.Object r8 = r8.call()     // Catch: java.lang.Throwable -> L63
                java.lang.String r0 = "The buffer supplied is null"
                io.reactivex.internal.functions.b.g(r8, r0)     // Catch: java.lang.Throwable -> L63
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L63
                monitor-enter(r7)
                r7.f102062p1 = r8     // Catch: java.lang.Throwable -> L5c
                long r0 = r7.f102065x2     // Catch: java.lang.Throwable -> L5c
                long r0 = r0 + r3
                r7.f102065x2 = r0     // Catch: java.lang.Throwable -> L5c
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L5c
                boolean r8 = r7.Z
                if (r8 == 0) goto L5a
                io.reactivex.j0$c r0 = r7.f102061p0
                long r2 = r7.Q
                java.util.concurrent.TimeUnit r6 = r7.X
                r4 = r2
                r1 = r7
                io.reactivex.disposables.c r8 = r0.d(r1, r2, r4, r6)
                r1.Q1 = r8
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
                io.reactivex.i0 r0 = r1.F
                r0.onError(r8)
                r7.dispose()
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.q.a.onNext(java.lang.Object):void");
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102063p2, cVar)) {
                this.f102063p2 = cVar;
                try {
                    U uCall = this.M.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.f102062p1 = uCall;
                    this.F.onSubscribe(this);
                    j0.c cVar2 = this.f102061p0;
                    long j10 = this.Q;
                    this.Q1 = cVar2.d(this, j10, j10, this.X);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cVar.dispose();
                    io.reactivex.internal.disposables.e.k(th, this.F);
                    this.f102061p0.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U uCall = this.M.call();
                io.reactivex.internal.functions.b.g(uCall, "The bufferSupplier returned a null buffer");
                U u10 = uCall;
                synchronized (this) {
                    U u11 = this.f102062p1;
                    if (u11 != null && this.f102064w2 == this.f102065x2) {
                        this.f102062p1 = u10;
                        g(u11, false, this);
                    }
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                dispose();
                this.F.onError(th);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    static final class b<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.v<T, U, U> implements Runnable, io.reactivex.disposables.c {
        final Callable<U> M;
        final long Q;
        final TimeUnit X;
        final io.reactivex.j0 Y;
        io.reactivex.disposables.c Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        U f102066p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102067p1;

        b(io.reactivex.i0<? super U> i0Var, Callable<U> callable, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.f102067p1 = new AtomicReference<>();
            this.M = callable;
            this.Q = j10;
            this.X = timeUnit;
            this.Y = j0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102067p1);
            this.Z.dispose();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.observers.v, io.reactivex.internal.util.r
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(io.reactivex.i0<? super U> i0Var, U u10) {
            this.F.onNext((Object) u10);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102067p1.get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            U u10;
            synchronized (this) {
                u10 = this.f102066p0;
                this.f102066p0 = null;
            }
            if (u10 != null) {
                this.G.offer(u10);
                this.I = true;
                if (b()) {
                    io.reactivex.internal.util.v.d(this.G, this.F, false, null, this);
                }
            }
            io.reactivex.internal.disposables.d.a(this.f102067p1);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            synchronized (this) {
                this.f102066p0 = null;
            }
            this.F.onError(th);
            io.reactivex.internal.disposables.d.a(this.f102067p1);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.f102066p0;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.Z, cVar)) {
                this.Z = cVar;
                try {
                    U uCall = this.M.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.f102066p0 = uCall;
                    this.F.onSubscribe(this);
                    if (!this.H) {
                        io.reactivex.j0 j0Var = this.Y;
                        long j10 = this.Q;
                        io.reactivex.disposables.c cVarH = j0Var.h(this, j10, j10, this.X);
                        if (androidx.compose.animation.core.a2.a(this.f102067p1, null, cVarH)) {
                            return;
                        }
                        cVarH.dispose();
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    dispose();
                    io.reactivex.internal.disposables.e.k(th, this.F);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u10;
            try {
                U uCall = this.M.call();
                io.reactivex.internal.functions.b.g(uCall, "The bufferSupplier returned a null buffer");
                U u11 = uCall;
                synchronized (this) {
                    try {
                        u10 = this.f102066p0;
                        if (u10 != null) {
                            this.f102066p0 = u11;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (u10 == null) {
                    io.reactivex.internal.disposables.d.a(this.f102067p1);
                } else {
                    f(u10, false, this);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.F.onError(th2);
                dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableBufferTimed.java */
    static final class c<T, U extends Collection<? super T>> extends io.reactivex.internal.observers.v<T, U, U> implements Runnable, io.reactivex.disposables.c {
        final Callable<U> M;
        final long Q;
        final long X;
        final TimeUnit Y;
        final j0.c Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        final List<U> f102068p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        io.reactivex.disposables.c f102069p1;

        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final U f102070a;

            a(U u10) {
                this.f102070a = u10;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f102068p0.remove(this.f102070a);
                }
                c cVar = c.this;
                cVar.g(this.f102070a, false, cVar.Z);
            }
        }

        /* JADX INFO: compiled from: ObservableBufferTimed.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final U f102072a;

            b(U u10) {
                this.f102072a = u10;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f102068p0.remove(this.f102072a);
                }
                c cVar = c.this;
                cVar.g(this.f102072a, false, cVar.Z);
            }
        }

        c(io.reactivex.i0<? super U> i0Var, Callable<U> callable, long j10, long j11, TimeUnit timeUnit, j0.c cVar) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.M = callable;
            this.Q = j10;
            this.X = j11;
            this.Y = timeUnit;
            this.Z = cVar;
            this.f102068p0 = new LinkedList();
        }

        @Override // io.reactivex.internal.observers.v, io.reactivex.internal.util.r
        public void d(io.reactivex.i0 i0Var, Object obj) {
            i0Var.onNext((Collection) obj);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.H) {
                return;
            }
            this.H = true;
            k();
            this.f102069p1.dispose();
            this.Z.dispose();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void h(io.reactivex.i0<? super U> i0Var, U u10) {
            i0Var.onNext(u10);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        void k() {
            synchronized (this) {
                this.f102068p0.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f102068p0);
                this.f102068p0.clear();
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                this.G.offer((U) ((Collection) obj));
            }
            this.I = true;
            if (b()) {
                io.reactivex.internal.util.v.d(this.G, this.F, false, this.Z, this);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.I = true;
            k();
            this.F.onError(th);
            this.Z.dispose();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.f102068p0.iterator();
                    while (it.hasNext()) {
                        it.next().add(t10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102069p1, cVar)) {
                this.f102069p1 = cVar;
                try {
                    U uCall = this.M.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    U u10 = uCall;
                    this.f102068p0.add(u10);
                    this.F.onSubscribe(this);
                    j0.c cVar2 = this.Z;
                    long j10 = this.X;
                    cVar2.d(this, j10, j10, this.Y);
                    this.Z.c(new b(u10), this.Q, this.Y);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cVar.dispose();
                    io.reactivex.internal.disposables.e.k(th, this.F);
                    this.Z.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.H) {
                return;
            }
            try {
                U uCall = this.M.call();
                io.reactivex.internal.functions.b.g(uCall, "The bufferSupplier returned a null buffer");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        if (this.H) {
                            return;
                        }
                        this.f102068p0.add(u10);
                        this.Z.c(new a(u10), this.Q, this.Y);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.F.onError(th2);
                dispose();
            }
        }
    }

    public q(io.reactivex.g0<T> g0Var, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, Callable<U> callable, int i10, boolean z10) {
        super(g0Var);
        this.f102054b = j10;
        this.f102055c = j11;
        this.f102056d = timeUnit;
        this.f102057e = j0Var;
        this.f102058f = callable;
        this.f102059g = i10;
        this.f102060h = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        long j10 = this.f102054b;
        if (j10 == this.f102055c && this.f102059g == Integer.MAX_VALUE) {
            this.f101221a.b(new b(new io.reactivex.observers.m(i0Var, false), this.f102058f, j10, this.f102056d, this.f102057e));
            return;
        }
        j0.c cVarD = this.f102057e.d();
        long j11 = this.f102054b;
        long j12 = this.f102055c;
        if (j11 == j12) {
            this.f101221a.b(new a(new io.reactivex.observers.m(i0Var, false), this.f102058f, j11, this.f102056d, this.f102059g, this.f102060h, cVarD));
        } else {
            this.f101221a.b(new c(new io.reactivex.observers.m(i0Var, false), this.f102058f, j11, j12, this.f102056d, cVarD));
        }
    }
}