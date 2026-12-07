package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T, U> extends io.reactivex.internal.operators.observable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<? extends U>> f102313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f102314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.internal.util.j f102315d;

    /* JADX INFO: compiled from: ObservableConcatMap.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f102316m = -6951100001833242599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends R>> f102318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f102319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f102320d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C1121a<R> f102321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f102322f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        rb.o<T> f102323g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f102324h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102325i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f102326j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f102327k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f102328l;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMap.java */
        static final class C1121a<R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<R> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f102329c = 2620149119579502636L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.i0<? super R> f102330a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<?, R> f102331b;

            C1121a(io.reactivex.i0<? super R> i0Var, a<?, R> aVar) {
                this.f102330a = i0Var;
                this.f102331b = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                a<?, R> aVar = this.f102331b;
                aVar.f102325i = false;
                aVar.a();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                a<?, R> aVar = this.f102331b;
                io.reactivex.internal.util.c cVar = aVar.f102320d;
                cVar.getClass();
                if (!io.reactivex.internal.util.k.a(cVar, th)) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                }
                if (!aVar.f102322f) {
                    aVar.f102324h.dispose();
                }
                aVar.f102325i = false;
                aVar.a();
            }

            @Override // io.reactivex.i0
            public void onNext(R r10) {
                this.f102330a.onNext(r10);
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }
        }

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends R>> oVar, int i10, boolean z10) {
            this.f102317a = i0Var;
            this.f102318b = oVar;
            this.f102319c = i10;
            this.f102322f = z10;
            this.f102321e = new C1121a<>(i0Var, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super R> i0Var = this.f102317a;
            rb.o<T> oVar = this.f102323g;
            io.reactivex.internal.util.c cVar = this.f102320d;
            while (true) {
                if (!this.f102325i) {
                    if (this.f102327k) {
                        oVar.clear();
                        return;
                    }
                    if (!this.f102322f && cVar.get() != null) {
                        oVar.clear();
                        this.f102327k = true;
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                    boolean z10 = this.f102326j;
                    try {
                        T tPoll = oVar.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            this.f102327k = true;
                            cVar.getClass();
                            Throwable thC = io.reactivex.internal.util.k.c(cVar);
                            if (thC != null) {
                                i0Var.onError(thC);
                                return;
                            } else {
                                i0Var.onComplete();
                                return;
                            }
                        }
                        if (!z11) {
                            try {
                                io.reactivex.g0<? extends R> g0VarApply = this.f102318b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                                io.reactivex.g0<? extends R> g0Var = g0VarApply;
                                if (g0Var instanceof Callable) {
                                    try {
                                        a0.d dVar = (Object) ((Callable) g0Var).call();
                                        if (dVar != null && !this.f102327k) {
                                            i0Var.onNext(dVar);
                                        }
                                    } catch (Throwable th) {
                                        io.reactivex.exceptions.a.b(th);
                                        cVar.getClass();
                                        io.reactivex.internal.util.k.a(cVar, th);
                                    }
                                } else {
                                    this.f102325i = true;
                                    g0Var.b(this.f102321e);
                                }
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                this.f102327k = true;
                                this.f102324h.dispose();
                                oVar.clear();
                                cVar.getClass();
                                io.reactivex.internal.util.k.a(cVar, th2);
                                i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        this.f102327k = true;
                        this.f102324h.dispose();
                        cVar.getClass();
                        io.reactivex.internal.util.k.a(cVar, th3);
                        i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102327k = true;
            this.f102324h.dispose();
            C1121a<R> c1121a = this.f102321e;
            c1121a.getClass();
            io.reactivex.internal.disposables.d.a(c1121a);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102327k;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102326j = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102320d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102326j = true;
                a();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102328l == 0) {
                this.f102323g.offer(t10);
            }
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102324h, cVar)) {
                this.f102324h = cVar;
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(3);
                    if (iE == 1) {
                        this.f102328l = iE;
                        this.f102323g = jVar;
                        this.f102326j = true;
                        this.f102317a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iE == 2) {
                        this.f102328l = iE;
                        this.f102323g = jVar;
                        this.f102317a.onSubscribe(this);
                        return;
                    }
                }
                this.f102323g = new io.reactivex.internal.queue.c(this.f102319c);
                this.f102317a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableConcatMap.java */
    static final class b<T, U> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f102332k = 8828587559905699186L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super U> f102333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<? extends U>> f102334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<U> f102335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f102336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        rb.o<T> f102337e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f102338f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102339g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102340h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102341i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f102342j;

        /* JADX INFO: compiled from: ObservableConcatMap.java */
        static final class a<U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<U> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f102343c = -7449079488798789337L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.i0<? super U> f102344a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final b<?, ?> f102345b;

            a(io.reactivex.i0<? super U> i0Var, b<?, ?> bVar) {
                this.f102344a = i0Var;
                this.f102345b = bVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                this.f102345b.b();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                this.f102345b.dispose();
                this.f102344a.onError(th);
            }

            @Override // io.reactivex.i0
            public void onNext(U u10) {
                this.f102344a.onNext(u10);
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }
        }

        b(io.reactivex.i0<? super U> i0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar, int i10) {
            this.f102333a = i0Var;
            this.f102334b = oVar;
            this.f102336d = i10;
            this.f102335c = new a<>(i0Var, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f102340h) {
                if (!this.f102339g) {
                    boolean z10 = this.f102341i;
                    try {
                        T tPoll = this.f102337e.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            this.f102340h = true;
                            this.f102333a.onComplete();
                            return;
                        }
                        if (!z11) {
                            try {
                                io.reactivex.g0<? extends U> g0VarApply = this.f102334b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
                                io.reactivex.g0<? extends U> g0Var = g0VarApply;
                                this.f102339g = true;
                                g0Var.b(this.f102335c);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                dispose();
                                this.f102337e.clear();
                                this.f102333a.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        dispose();
                        this.f102337e.clear();
                        this.f102333a.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f102337e.clear();
        }

        void b() {
            this.f102339g = false;
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102340h = true;
            a<U> aVar = this.f102335c;
            aVar.getClass();
            io.reactivex.internal.disposables.d.a(aVar);
            this.f102338f.dispose();
            if (getAndIncrement() == 0) {
                this.f102337e.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102340h;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102341i) {
                return;
            }
            this.f102341i = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102341i) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102341i = true;
            dispose();
            this.f102333a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102341i) {
                return;
            }
            if (this.f102342j == 0) {
                this.f102337e.offer(t10);
            }
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102338f, cVar)) {
                this.f102338f = cVar;
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(3);
                    if (iE == 1) {
                        this.f102342j = iE;
                        this.f102337e = jVar;
                        this.f102341i = true;
                        this.f102333a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iE == 2) {
                        this.f102342j = iE;
                        this.f102337e = jVar;
                        this.f102333a.onSubscribe(this);
                        return;
                    }
                }
                this.f102337e = new io.reactivex.internal.queue.c(this.f102336d);
                this.f102333a.onSubscribe(this);
            }
        }
    }

    public v(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar, int i10, io.reactivex.internal.util.j jVar) {
        super(g0Var);
        this.f102313b = oVar;
        this.f102315d = jVar;
        this.f102314c = Math.max(8, i10);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super U> i0Var) {
        if (z2.b(this.f101221a, i0Var, this.f102313b)) {
            return;
        }
        if (this.f102315d == io.reactivex.internal.util.j.IMMEDIATE) {
            this.f101221a.b(new b(new io.reactivex.observers.m(i0Var, false), this.f102313b, this.f102314c));
        } else {
            this.f101221a.b(new a(i0Var, this.f102313b, this.f102314c, this.f102315d == io.reactivex.internal.util.j.END));
        }
    }
}