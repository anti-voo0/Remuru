package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h4<T, B> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.b0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<B> f101599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f101600c;

    /* JADX INFO: compiled from: ObservableWindowBoundary.java */
    static final class a<T, B> extends io.reactivex.observers.e<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, B> f101601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101602c;

        a(b<T, B> bVar) {
            this.f101601b = bVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101602c) {
                return;
            }
            this.f101602c = true;
            this.f101601b.b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101602c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101602c = true;
                this.f101601b.c(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(B b10) {
            if (this.f101602c) {
                return;
            }
            this.f101601b.d();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundary.java */
    static final class b<T, B> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101603k = 2233020065421370272L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final Object f101604l = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.b0<T>> f101605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<T, B> f101607c = new a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101608d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f101609e = new AtomicInteger(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.queue.a<Object> f101610f = new io.reactivex.internal.queue.a<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.internal.util.c f101611g = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicBoolean f101612h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101613i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        io.reactivex.subjects.j<T> f101614j;

        b(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, int i10) {
            this.f101605a = i0Var;
            this.f101606b = i10;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super io.reactivex.b0<T>> i0Var = this.f101605a;
            io.reactivex.internal.queue.a<Object> aVar = this.f101610f;
            io.reactivex.internal.util.c cVar = this.f101611g;
            int iAddAndGet = 1;
            while (this.f101609e.get() != 0) {
                io.reactivex.subjects.j<T> jVar = this.f101614j;
                boolean z10 = this.f101613i;
                if (z10 && cVar.get() != null) {
                    aVar.clear();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (jVar != null) {
                        this.f101614j = null;
                        jVar.onError(thC);
                    }
                    i0Var.onError(thC);
                    return;
                }
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    cVar.getClass();
                    Throwable thC2 = io.reactivex.internal.util.k.c(cVar);
                    if (thC2 == null) {
                        if (jVar != null) {
                            this.f101614j = null;
                            jVar.onComplete();
                        }
                        i0Var.onComplete();
                        return;
                    }
                    if (jVar != null) {
                        this.f101614j = null;
                        jVar.onError(thC2);
                    }
                    i0Var.onError(thC2);
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f101604l) {
                    jVar.onNext((T) objPoll);
                } else {
                    if (jVar != null) {
                        this.f101614j = null;
                        jVar.onComplete();
                    }
                    if (!this.f101612h.get()) {
                        io.reactivex.subjects.j<T> jVarO8 = io.reactivex.subjects.j.o8(this.f101606b, this);
                        this.f101614j = jVarO8;
                        this.f101609e.getAndIncrement();
                        i0Var.onNext(jVarO8);
                    }
                }
            }
            aVar.clear();
            this.f101614j = null;
        }

        void b() {
            io.reactivex.internal.disposables.d.a(this.f101608d);
            this.f101613i = true;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f101608d);
            io.reactivex.internal.util.c cVar = this.f101611g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101613i = true;
                a();
            }
        }

        void d() {
            this.f101610f.offer(f101604l);
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101612h.compareAndSet(false, true)) {
                this.f101607c.dispose();
                if (this.f101609e.decrementAndGet() == 0) {
                    io.reactivex.internal.disposables.d.a(this.f101608d);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101612h.get();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101607c.dispose();
            this.f101613i = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101607c.dispose();
            io.reactivex.internal.util.c cVar = this.f101611g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101613i = true;
                a();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101610f.offer(t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this.f101608d, cVar)) {
                d();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101609e.decrementAndGet() == 0) {
                io.reactivex.internal.disposables.d.a(this.f101608d);
            }
        }
    }

    public h4(io.reactivex.g0<T> g0Var, io.reactivex.g0<B> g0Var2, int i10) {
        super(g0Var);
        this.f101599b = g0Var2;
        this.f101600c = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var) {
        b bVar = new b(i0Var, this.f101600c);
        i0Var.onSubscribe(bVar);
        this.f101599b.b(bVar.f101607c);
        this.f101221a.b(bVar);
    }
}