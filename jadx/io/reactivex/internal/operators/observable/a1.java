package io.reactivex.internal.operators.observable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a1<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f101225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101226c;

    /* JADX INFO: compiled from: ObservableFlatMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101227j = 8600231336733376951L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f101229b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f101233f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f101235h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101236i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f101230c = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f101232e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f101231d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference<io.reactivex.internal.queue.c<R>> f101234g = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapSingle.java */
        final class C1109a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<R>, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101237b = -502562646270949838L;

            C1109a() {
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return io.reactivex.internal.disposables.d.b(get());
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                a.this.e(this, th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                a.this.f(this, r10);
            }
        }

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar, boolean z10) {
            this.f101228a = i0Var;
            this.f101233f = oVar;
            this.f101229b = z10;
        }

        void a() {
            io.reactivex.internal.queue.c<R> cVar = this.f101234g.get();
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
            io.reactivex.i0<? super R> i0Var = this.f101228a;
            AtomicInteger atomicInteger = this.f101231d;
            AtomicReference<io.reactivex.internal.queue.c<R>> atomicReference = this.f101234g;
            int iAddAndGet = 1;
            while (!this.f101236i) {
                if (!this.f101229b && this.f101232e.get() != null) {
                    io.reactivex.internal.util.c cVar = this.f101232e;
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
                    io.reactivex.internal.util.c cVar3 = this.f101232e;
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
                io.reactivex.internal.queue.c<R> cVar2 = this.f101234g.get();
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());
            } while (!androidx.compose.animation.core.a2.a(this.f101234g, null, cVar));
            return cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101236i = true;
            this.f101235h.dispose();
            this.f101230c.dispose();
        }

        void e(a<T, R>.C1109a c1109a, Throwable th) {
            this.f101230c.b(c1109a);
            io.reactivex.internal.util.c cVar = this.f101232e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101229b) {
                this.f101235h.dispose();
                this.f101230c.dispose();
            }
            this.f101231d.decrementAndGet();
            b();
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void f(a<T, R>.C1109a c1109a, R r10) {
            this.f101230c.b(c1109a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.f101228a.onNext(r10);
                    boolean z10 = this.f101231d.decrementAndGet() == 0;
                    io.reactivex.internal.queue.c<R> cVar = this.f101234g.get();
                    if (z10 && (cVar == null || cVar.isEmpty())) {
                        io.reactivex.internal.util.c cVar2 = this.f101232e;
                        cVar2.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                        if (thC != null) {
                            this.f101228a.onError(thC);
                            return;
                        } else {
                            this.f101228a.onComplete();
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
                    this.f101231d.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101236i;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101231d.decrementAndGet();
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101231d.decrementAndGet();
            io.reactivex.internal.util.c cVar = this.f101232e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101229b) {
                this.f101230c.dispose();
            }
            b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                io.reactivex.q0<? extends R> q0VarApply = this.f101233f.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                io.reactivex.q0<? extends R> q0Var = q0VarApply;
                this.f101231d.getAndIncrement();
                C1109a c1109a = new C1109a();
                if (this.f101236i || !this.f101230c.c(c1109a)) {
                    return;
                }
                q0Var.subscribe(c1109a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101235h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101235h, cVar)) {
                this.f101235h = cVar;
                this.f101228a.onSubscribe(this);
            }
        }
    }

    public a1(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar, boolean z10) {
        super(g0Var);
        this.f101225b = oVar;
        this.f101226c = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101225b, this.f101226c));
    }
}