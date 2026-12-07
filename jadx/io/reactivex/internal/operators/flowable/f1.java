package io.reactivex.internal.operators.flowable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableFlatMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f1<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f99272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99274d;

    /* JADX INFO: compiled from: FlowableFlatMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f99275l = 8600231336733376951L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f99277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99278c;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.q0<? extends R>> f99283h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        org.reactivestreams.w f99285j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99286k;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99279d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f99280e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.internal.util.c f99282g = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f99281f = new AtomicInteger(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference<io.reactivex.internal.queue.c<R>> f99284i = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.f1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableFlatMapSingle.java */
        final class C1076a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<R>, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99287b = -502562646270949838L;

            C1076a() {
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

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar, boolean z10, int i10) {
            this.f99276a = vVar;
            this.f99283h = oVar;
            this.f99277b = z10;
            this.f99278c = i10;
        }

        void a() {
            io.reactivex.internal.queue.c<R> cVar = this.f99284i.get();
            if (cVar != null) {
                cVar.clear();
            }
        }

        void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
        
            if (r10 != r6) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
        
            if (r17.f99286k == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
        
            a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0089, code lost:
        
            if (r17.f99277b != false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0093, code lost:
        
            if (r17.f99282g.get() == null) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0095, code lost:
        
            r2 = r17.f99282g;
            r2.getClass();
            r2 = io.reactivex.internal.util.k.c(r2);
            a();
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
        
            if (r2.get() != 0) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00ad, code lost:
        
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ae, code lost:
        
            r7 = r3.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00b4, code lost:
        
            if (r7 == null) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00ba, code lost:
        
            if (r7.isEmpty() == false) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00bc, code lost:
        
            r13 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00bd, code lost:
        
            if (r6 == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00bf, code lost:
        
            if (r13 == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00c1, code lost:
        
            r2 = r17.f99282g;
            r2.getClass();
            r2 = io.reactivex.internal.util.k.c(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
        
            if (r2 == null) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00cc, code lost:
        
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00cf, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00d0, code lost:
        
            r1.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00d3, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d6, code lost:
        
            if (r10 == 0) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00d8, code lost:
        
            io.reactivex.internal.util.d.e(r17.f99279d, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00e2, code lost:
        
            if (r17.f99278c == Integer.MAX_VALUE) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00e4, code lost:
        
            r17.f99285j.request(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00e9, code lost:
        
            r5 = addAndGet(-r5);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void c() {
            org.reactivestreams.v<? super R> vVar = this.f99276a;
            AtomicInteger atomicInteger = this.f99281f;
            AtomicReference<io.reactivex.internal.queue.c<R>> atomicReference = this.f99284i;
            int iAddAndGet = 1;
            do {
                long j10 = this.f99279d.get();
                long j11 = 0;
                while (true) {
                    boolean z10 = false;
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f99286k) {
                        a();
                        return;
                    }
                    if (!this.f99277b && this.f99282g.get() != null) {
                        io.reactivex.internal.util.c cVar = this.f99282g;
                        cVar.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar);
                        a();
                        vVar.onError(thC);
                        return;
                    }
                    boolean z11 = atomicInteger.get() == 0;
                    io.reactivex.internal.queue.c<R> cVar2 = atomicReference.get();
                    d.a aVarPoll = cVar2 != null ? cVar2.poll() : null;
                    boolean z12 = aVarPoll == null;
                    if (z11 && z12) {
                        io.reactivex.internal.util.c cVar3 = this.f99282g;
                        cVar3.getClass();
                        Throwable thC2 = io.reactivex.internal.util.k.c(cVar3);
                        if (thC2 != null) {
                            vVar.onError(thC2);
                            return;
                        } else {
                            vVar.onComplete();
                            return;
                        }
                    }
                    if (z12) {
                        break;
                    }
                    vVar.onNext(aVarPoll);
                    j11++;
                }
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99286k = true;
            this.f99285j.cancel();
            this.f99280e.dispose();
        }

        io.reactivex.internal.queue.c<R> d() {
            io.reactivex.internal.queue.c<R> cVar;
            do {
                io.reactivex.internal.queue.c<R> cVar2 = this.f99284i.get();
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar = new io.reactivex.internal.queue.c<>(io.reactivex.l.bufferSize());
            } while (!androidx.compose.animation.core.a2.a(this.f99284i, null, cVar));
            return cVar;
        }

        void e(a<T, R>.C1076a c1076a, Throwable th) {
            this.f99280e.b(c1076a);
            io.reactivex.internal.util.c cVar = this.f99282g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f99277b) {
                this.f99285j.cancel();
                this.f99280e.dispose();
            } else if (this.f99278c != Integer.MAX_VALUE) {
                this.f99285j.request(1L);
            }
            this.f99281f.decrementAndGet();
            b();
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void f(a<T, R>.C1076a c1076a, R r10) {
            this.f99280e.b(c1076a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z10 = this.f99281f.decrementAndGet() == 0;
                    if (this.f99279d.get() != 0) {
                        this.f99276a.onNext(r10);
                        io.reactivex.internal.queue.c<R> cVar = this.f99284i.get();
                        if (z10 && (cVar == null || cVar.isEmpty())) {
                            io.reactivex.internal.util.c cVar2 = this.f99282g;
                            cVar2.getClass();
                            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                            if (thC != null) {
                                this.f99276a.onError(thC);
                                return;
                            } else {
                                this.f99276a.onComplete();
                                return;
                            }
                        }
                        io.reactivex.internal.util.d.e(this.f99279d, 1L);
                        if (this.f99278c != Integer.MAX_VALUE) {
                            this.f99285j.request(1L);
                        }
                    } else {
                        io.reactivex.internal.queue.c<R> cVarD = d();
                        synchronized (cVarD) {
                            cVarD.offer(r10);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    io.reactivex.internal.queue.c<R> cVarD2 = d();
                    synchronized (cVarD2) {
                        cVarD2.offer(r10);
                    }
                    this.f99281f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            c();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99281f.decrementAndGet();
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99281f.decrementAndGet();
            io.reactivex.internal.util.c cVar = this.f99282g;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f99277b) {
                this.f99280e.dispose();
            }
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            try {
                io.reactivex.q0<? extends R> q0VarApply = this.f99283h.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                io.reactivex.q0<? extends R> q0Var = q0VarApply;
                this.f99281f.getAndIncrement();
                C1076a c1076a = new C1076a();
                if (this.f99286k || !this.f99280e.c(c1076a)) {
                    return;
                }
                q0Var.subscribe(c1076a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99285j.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99285j, wVar)) {
                this.f99285j = wVar;
                this.f99276a.onSubscribe(this);
                int i10 = this.f99278c;
                if (i10 == Integer.MAX_VALUE) {
                    wVar.request(Long.MAX_VALUE);
                } else {
                    wVar.request(i10);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99279d, j10);
                b();
            }
        }
    }

    public f1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.q0<? extends R>> oVar, boolean z10, int i10) {
        super(lVar);
        this.f99272b = oVar;
        this.f99273c = z10;
        this.f99274d = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99272b, this.f99273c, this.f99274d));
    }
}