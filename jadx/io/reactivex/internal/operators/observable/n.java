package io.reactivex.internal.operators.observable;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableBufferBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T, U extends Collection<? super T>, Open, Close> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<U> f101884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.g0<? extends Open> f101885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super Open, ? extends io.reactivex.g0<? extends Close>> f101886d;

    /* JADX INFO: compiled from: ObservableBufferBoundary.java */
    static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f101887m = -8466418554264089604L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super C> f101888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Callable<C> f101889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.g0<? extends Open> f101890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.o<? super Open, ? extends io.reactivex.g0<? extends Close>> f101891d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101895h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101897j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f101898k;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final io.reactivex.internal.queue.c<C> f101896i = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f101892e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101893f = new AtomicReference<>();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Map<Long, C> f101899l = new LinkedHashMap();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.internal.util.c f101894g = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableBufferBoundary.java */
        static final class C1118a<Open> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Open>, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101900b = -8498650778633225126L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, ?, Open, ?> f101901a;

            C1118a(a<?, ?, Open, ?> aVar) {
                this.f101901a = aVar;
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return get() == io.reactivex.internal.disposables.d.DISPOSED;
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                lazySet(io.reactivex.internal.disposables.d.DISPOSED);
                this.f101901a.e(this);
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                lazySet(io.reactivex.internal.disposables.d.DISPOSED);
                this.f101901a.a(this, th);
            }

            @Override // io.reactivex.i0
            public void onNext(Open open) {
                this.f101901a.d(open);
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.i0<? super C> i0Var, io.reactivex.g0<? extends Open> g0Var, qb.o<? super Open, ? extends io.reactivex.g0<? extends Close>> oVar, Callable<C> callable) {
            this.f101888a = i0Var;
            this.f101889b = callable;
            this.f101890c = g0Var;
            this.f101891d = oVar;
        }

        void a(io.reactivex.disposables.c cVar, Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f101893f);
            this.f101892e.b(cVar);
            onError(th);
        }

        void b(b<T, C> bVar, long j10) {
            boolean z10;
            this.f101892e.b(bVar);
            if (this.f101892e.g() == 0) {
                io.reactivex.internal.disposables.d.a(this.f101893f);
                z10 = true;
            } else {
                z10 = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f101899l;
                    if (map == null) {
                        return;
                    }
                    this.f101896i.offer(map.remove(Long.valueOf(j10)));
                    if (z10) {
                        this.f101895h = true;
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super C> i0Var = this.f101888a;
            io.reactivex.internal.queue.c<C> cVar = this.f101896i;
            int iAddAndGet = 1;
            while (!this.f101897j) {
                boolean z10 = this.f101895h;
                if (z10 && this.f101894g.get() != null) {
                    cVar.clear();
                    io.reactivex.internal.util.c cVar2 = this.f101894g;
                    cVar2.getClass();
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                C cPoll = cVar.poll();
                boolean z11 = cPoll == null;
                if (z10 && z11) {
                    i0Var.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    i0Var.onNext(cPoll);
                }
            }
            cVar.clear();
        }

        void d(Open open) {
            try {
                C cCall = this.f101889b.call();
                io.reactivex.internal.functions.b.g(cCall, "The bufferSupplier returned a null Collection");
                C c10 = cCall;
                io.reactivex.g0<? extends Close> g0VarApply = this.f101891d.apply(open);
                io.reactivex.internal.functions.b.g(g0VarApply, "The bufferClose returned a null ObservableSource");
                io.reactivex.g0<? extends Close> g0Var = g0VarApply;
                long j10 = this.f101898k;
                this.f101898k = 1 + j10;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.f101899l;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j10), c10);
                        b bVar = new b(this, j10);
                        this.f101892e.c(bVar);
                        g0Var.b(bVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                io.reactivex.internal.disposables.d.a(this.f101893f);
                onError(th2);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (io.reactivex.internal.disposables.d.a(this.f101893f)) {
                this.f101897j = true;
                this.f101892e.dispose();
                synchronized (this) {
                    this.f101899l = null;
                }
                if (getAndIncrement() != 0) {
                    this.f101896i.clear();
                }
            }
        }

        void e(C1118a<Open> c1118a) {
            this.f101892e.b(c1118a);
            if (this.f101892e.g() == 0) {
                io.reactivex.internal.disposables.d.a(this.f101893f);
                this.f101895h = true;
                c();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101893f.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101892e.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f101899l;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.f101896i.offer(it.next());
                    }
                    this.f101899l = null;
                    this.f101895h = true;
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101894g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f101892e.dispose();
            synchronized (this) {
                this.f101899l = null;
            }
            this.f101895h = true;
            c();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f101899l;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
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
            if (io.reactivex.internal.disposables.d.f(this.f101893f, cVar)) {
                C1118a c1118a = new C1118a(this);
                this.f101892e.c(c1118a);
                this.f101890c.b(c1118a);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableBufferBoundary.java */
    static final class b<T, C extends Collection<? super T>> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f101902c = -8498650778633225126L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T, C, ?, ?> f101903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101904b;

        b(a<T, C, ?, ?> aVar, long j10) {
            this.f101903a = aVar;
            this.f101904b = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar != dVar) {
                lazySet(dVar);
                this.f101903a.b(this, this.f101904b);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                lazySet(dVar);
                this.f101903a.a(this, th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar != dVar) {
                lazySet(dVar);
                cVar.dispose();
                this.f101903a.b(this, this.f101904b);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    public n(io.reactivex.g0<T> g0Var, io.reactivex.g0<? extends Open> g0Var2, qb.o<? super Open, ? extends io.reactivex.g0<? extends Close>> oVar, Callable<U> callable) {
        super(g0Var);
        this.f101885c = g0Var2;
        this.f101886d = oVar;
        this.f101884b = callable;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super U> i0Var) {
        a aVar = new a(i0Var, this.f101885c, this.f101886d, this.f101884b);
        i0Var.onSubscribe(aVar);
        this.f101221a.b(aVar);
    }
}