package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j4<T, B> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.b0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends io.reactivex.g0<B>> f101707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f101708c;

    /* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
    static final class a<T, B> extends io.reactivex.observers.e<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, B> f101709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101710c;

        a(b<T, B> bVar) {
            this.f101709b = bVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101710c) {
                return;
            }
            this.f101710c = true;
            this.f101709b.c();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101710c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101710c = true;
                this.f101709b.d(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(B b10) {
            if (this.f101710c) {
                return;
            }
            this.f101710c = true;
            dispose();
            this.f101709b.e(this);
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
    static final class b<T, B> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f101711l = 2233020065421370272L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final a<Object, Object> f101712m = new a<>(null);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final Object f101713n = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.b0<T>> f101714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<a<T, B>> f101716c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f101717d = new AtomicInteger(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.a<Object> f101718e = new io.reactivex.internal.queue.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f101719f = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicBoolean f101720g = new AtomicBoolean();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Callable<? extends io.reactivex.g0<B>> f101721h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.disposables.c f101722i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101723j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        io.reactivex.subjects.j<T> f101724k;

        b(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, int i10, Callable<? extends io.reactivex.g0<B>> callable) {
            this.f101714a = i0Var;
            this.f101715b = i10;
            this.f101721h = callable;
        }

        void a() {
            AtomicReference<a<T, B>> atomicReference = this.f101716c;
            a<Object, Object> aVar = f101712m;
            a<T, B> andSet = atomicReference.getAndSet((a<T, B>) aVar);
            if (andSet == null || andSet == aVar) {
                return;
            }
            andSet.dispose();
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super io.reactivex.b0<T>> i0Var = this.f101714a;
            io.reactivex.internal.queue.a<Object> aVar = this.f101718e;
            io.reactivex.internal.util.c cVar = this.f101719f;
            int iAddAndGet = 1;
            while (this.f101717d.get() != 0) {
                io.reactivex.subjects.j<T> jVar = this.f101724k;
                boolean z10 = this.f101723j;
                if (z10 && cVar.get() != null) {
                    aVar.clear();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (jVar != null) {
                        this.f101724k = null;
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
                            this.f101724k = null;
                            jVar.onComplete();
                        }
                        i0Var.onComplete();
                        return;
                    }
                    if (jVar != null) {
                        this.f101724k = null;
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
                } else if (objPoll != f101713n) {
                    jVar.onNext((T) objPoll);
                } else {
                    if (jVar != null) {
                        this.f101724k = null;
                        jVar.onComplete();
                    }
                    if (!this.f101720g.get()) {
                        io.reactivex.subjects.j<T> jVarO8 = io.reactivex.subjects.j.o8(this.f101715b, this);
                        this.f101724k = jVarO8;
                        this.f101717d.getAndIncrement();
                        try {
                            io.reactivex.g0<B> g0VarCall = this.f101721h.call();
                            io.reactivex.internal.functions.b.g(g0VarCall, "The other Callable returned a null ObservableSource");
                            io.reactivex.g0<B> g0Var = g0VarCall;
                            a aVar2 = new a(this);
                            if (androidx.compose.animation.core.a2.a(this.f101716c, null, aVar2)) {
                                g0Var.b(aVar2);
                                i0Var.onNext(jVarO8);
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            cVar.getClass();
                            io.reactivex.internal.util.k.a(cVar, th);
                            this.f101723j = true;
                        }
                    }
                }
            }
            aVar.clear();
            this.f101724k = null;
        }

        void c() {
            this.f101722i.dispose();
            this.f101723j = true;
            b();
        }

        void d(Throwable th) {
            this.f101722i.dispose();
            io.reactivex.internal.util.c cVar = this.f101719f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101723j = true;
                b();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101720g.compareAndSet(false, true)) {
                a();
                if (this.f101717d.decrementAndGet() == 0) {
                    this.f101722i.dispose();
                }
            }
        }

        void e(a<T, B> aVar) {
            androidx.compose.animation.core.a2.a(this.f101716c, aVar, null);
            this.f101718e.offer(f101713n);
            b();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101720g.get();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            a();
            this.f101723j = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            a();
            io.reactivex.internal.util.c cVar = this.f101719f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101723j = true;
                b();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101718e.offer(t10);
            b();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101722i, cVar)) {
                this.f101722i = cVar;
                this.f101714a.onSubscribe(this);
                this.f101718e.offer(f101713n);
                b();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101717d.decrementAndGet() == 0) {
                this.f101722i.dispose();
            }
        }
    }

    public j4(io.reactivex.g0<T> g0Var, Callable<? extends io.reactivex.g0<B>> callable, int i10) {
        super(g0Var);
        this.f101707b = callable;
        this.f101708c = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var) {
        this.f101221a.b(new b(i0Var, this.f101708c, this.f101707b));
    }
}