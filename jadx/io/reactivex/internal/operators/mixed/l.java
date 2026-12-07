package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f101112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f101113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101114d;

    /* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
    static final class a<T> extends AtomicInteger implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f101115l = 3610901111000061034L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f101116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f101117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.j f101118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101119d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C1103a f101120e = new C1103a(this);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f101121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        rb.o<T> f101122g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f101123h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101124i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f101126k;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapCompletable.java */
        static final class C1103a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101127b = 5638352172918776687L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f101128a;

            C1103a(a<?> aVar) {
                this.f101128a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f101128a.b();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f101128a.c(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, io.reactivex.internal.util.j jVar, int i10) {
            this.f101116a = fVar;
            this.f101117b = oVar;
            this.f101118c = jVar;
            this.f101121f = i10;
        }

        void a() {
            io.reactivex.i iVar;
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.util.c cVar = this.f101119d;
            io.reactivex.internal.util.j jVar = this.f101118c;
            while (!this.f101126k) {
                if (!this.f101124i) {
                    if (jVar == io.reactivex.internal.util.j.BOUNDARY && cVar.get() != null) {
                        this.f101126k = true;
                        this.f101122g.clear();
                        this.f101116a.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                    boolean z11 = this.f101125j;
                    try {
                        T tPoll = this.f101122g.poll();
                        if (tPoll != null) {
                            io.reactivex.i iVarApply = this.f101117b.apply(tPoll);
                            io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                            iVar = iVarApply;
                            z10 = false;
                        } else {
                            iVar = null;
                            z10 = true;
                        }
                        if (z11 && z10) {
                            this.f101126k = true;
                            cVar.getClass();
                            Throwable thC = io.reactivex.internal.util.k.c(cVar);
                            if (thC != null) {
                                this.f101116a.onError(thC);
                                return;
                            } else {
                                this.f101116a.onComplete();
                                return;
                            }
                        }
                        if (!z10) {
                            this.f101124i = true;
                            iVar.subscribe(this.f101120e);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f101126k = true;
                        this.f101122g.clear();
                        this.f101123h.dispose();
                        cVar.getClass();
                        io.reactivex.internal.util.k.a(cVar, th);
                        this.f101116a.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f101122g.clear();
        }

        void b() {
            this.f101124i = false;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101119d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101118c != io.reactivex.internal.util.j.IMMEDIATE) {
                this.f101124i = false;
                a();
                return;
            }
            this.f101126k = true;
            this.f101123h.dispose();
            io.reactivex.internal.util.c cVar2 = this.f101119d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f101116a.onError(thC);
            }
            if (getAndIncrement() == 0) {
                this.f101122g.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101126k = true;
            this.f101123h.dispose();
            C1103a c1103a = this.f101120e;
            c1103a.getClass();
            io.reactivex.internal.disposables.d.a(c1103a);
            if (getAndIncrement() == 0) {
                this.f101122g.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101126k;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101125j = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101119d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101118c != io.reactivex.internal.util.j.IMMEDIATE) {
                this.f101125j = true;
                a();
                return;
            }
            this.f101126k = true;
            C1103a c1103a = this.f101120e;
            c1103a.getClass();
            io.reactivex.internal.disposables.d.a(c1103a);
            io.reactivex.internal.util.c cVar2 = this.f101119d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f101116a.onError(thC);
            }
            if (getAndIncrement() == 0) {
                this.f101122g.clear();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (t10 != null) {
                this.f101122g.offer(t10);
            }
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101123h, cVar)) {
                this.f101123h = cVar;
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(3);
                    if (iE == 1) {
                        this.f101122g = jVar;
                        this.f101125j = true;
                        this.f101116a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iE == 2) {
                        this.f101122g = jVar;
                        this.f101116a.onSubscribe(this);
                        return;
                    }
                }
                this.f101122g = new io.reactivex.internal.queue.c(this.f101121f);
                this.f101116a.onSubscribe(this);
            }
        }
    }

    public l(b0<T> b0Var, qb.o<? super T, ? extends io.reactivex.i> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f101111a = b0Var;
        this.f101112b = oVar;
        this.f101113c = jVar;
        this.f101114d = i10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        if (r.a(this.f101111a, this.f101112b, fVar)) {
            return;
        }
        this.f101111a.b(new a(fVar, this.f101112b, this.f101113c, this.f101114d));
    }
}