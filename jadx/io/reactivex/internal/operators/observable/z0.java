package io.reactivex.internal.operators.observable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z0<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f102535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102536c;

    /* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f102537j = 8600231336733376951L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f102539b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f102543f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f102545h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102546i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f102540c = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f102542e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f102541d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<io.reactivex.internal.queue.c<R>> f102544g = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
        final class C1125a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<R>, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102547b = -502562646270949838L;

            C1125a() {
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return io.reactivex.internal.disposables.d.b(get());
            }

            @Override // io.reactivex.v
            public void onComplete() {
                a.this.e(this);
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                a.this.f(this, th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                a.this.g(this, r10);
            }
        }

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar, boolean z10) {
            this.f102538a = i0Var;
            this.f102543f = oVar;
            this.f102539b = z10;
        }

        void a() {
            io.reactivex.internal.queue.c<R> cVar = this.f102544g.get();
            if (cVar != null) {
                cVar.clear();
            }
        }

        void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        void c() {
            io.reactivex.i0<? super R> i0Var = this.f102538a;
            AtomicInteger atomicInteger = this.f102541d;
            AtomicReference<io.reactivex.internal.queue.c<R>> atomicReference = this.f102544g;
            int iAddAndGet = 1;
            while (!this.f102546i) {
                if (!this.f102539b && this.f102542e.get() != null) {
                    io.reactivex.internal.util.c cVar = this.f102542e;
                    cVar.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    a();
                    i0Var.onError(thC);
                    return;
                }
                boolean z10 = atomicInteger.get() == 0;
                io.reactivex.internal.queue.c<R> cVar2 = atomicReference.get();
                d.a aVarPoll = cVar2 != null ? cVar2.poll() : null;
                boolean z11 = aVarPoll == null;
                if (z10 && z11) {
                    io.reactivex.internal.util.c cVar3 = this.f102542e;
                    cVar3.getClass();
                    Throwable thC2 = io.reactivex.internal.util.k.c(cVar3);
                    if (thC2 != null) {
                        i0Var.onError(thC2);
                        return;
                    } else {
                        i0Var.onComplete();
                        return;
                    }
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    i0Var.onNext(aVarPoll);
                }
            }
            a();
        }

        io.reactivex.internal.queue.c<R> d() {
            io.reactivex.internal.queue.c<R> cVar;
            do {
                io.reactivex.internal.queue.c<R> cVar2 = this.f102544g.get();
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());
            } while (!androidx.compose.animation.core.a2.a(this.f102544g, null, cVar));
            return cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102546i = true;
            this.f102545h.dispose();
            this.f102540c.dispose();
        }

        void e(a<T, R>.C1125a c1125a) {
            this.f102540c.b(c1125a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z10 = this.f102541d.decrementAndGet() == 0;
                    io.reactivex.internal.queue.c<R> cVar = this.f102544g.get();
                    if (!z10 || (cVar != null && !cVar.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        c();
                        return;
                    }
                    io.reactivex.internal.util.c cVar2 = this.f102542e;
                    cVar2.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                    if (thC != null) {
                        this.f102538a.onError(thC);
                        return;
                    } else {
                        this.f102538a.onComplete();
                        return;
                    }
                }
            }
            this.f102541d.decrementAndGet();
            b();
        }

        void f(a<T, R>.C1125a c1125a, Throwable th) {
            this.f102540c.b(c1125a);
            io.reactivex.internal.util.c cVar = this.f102542e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f102539b) {
                this.f102545h.dispose();
                this.f102540c.dispose();
            }
            this.f102541d.decrementAndGet();
            b();
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void g(a<T, R>.C1125a c1125a, R r10) {
            this.f102540c.b(c1125a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.f102538a.onNext(r10);
                    boolean z10 = this.f102541d.decrementAndGet() == 0;
                    io.reactivex.internal.queue.c<R> cVar = this.f102544g.get();
                    if (z10 && (cVar == null || cVar.isEmpty())) {
                        io.reactivex.internal.util.c cVar2 = this.f102542e;
                        cVar2.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                        if (thC != null) {
                            this.f102538a.onError(thC);
                            return;
                        } else {
                            this.f102538a.onComplete();
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    io.reactivex.internal.queue.c<R> cVarD = d();
                    synchronized (cVarD) {
                        cVarD.offer(r10);
                    }
                    this.f102541d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102546i;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102541d.decrementAndGet();
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102541d.decrementAndGet();
            io.reactivex.internal.util.c cVar = this.f102542e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f102539b) {
                this.f102540c.dispose();
            }
            b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                io.reactivex.y<? extends R> yVarApply = this.f102543f.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                io.reactivex.y<? extends R> yVar = yVarApply;
                this.f102541d.getAndIncrement();
                C1125a c1125a = new C1125a();
                if (this.f102546i || !this.f102540c.c(c1125a)) {
                    return;
                }
                yVar.subscribe(c1125a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102545h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102545h, cVar)) {
                this.f102545h = cVar;
                this.f102538a.onSubscribe(this);
            }
        }
    }

    public z0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar, boolean z10) {
        super(g0Var);
        this.f102535b = oVar;
        this.f102536c = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102535b, this.f102536c));
    }
}