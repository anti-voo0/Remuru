package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableFlatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b1<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f99040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f99042d;

    /* JADX INFO: compiled from: FlowableFlatMapCompletable.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.c<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f99043j = 8443155186132538303L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99044b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f99046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f99047e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f99049g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.reactivestreams.w f99050h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99051i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f99045c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.disposables.b f99048f = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.b1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableFlatMapCompletable.java */
        final class C1072a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99052b = 8606673141535671828L;

            C1072a() {
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return io.reactivex.internal.disposables.d.b(get());
            }

            @Override // io.reactivex.f
            public void onComplete() {
                a aVar = a.this;
                aVar.f99048f.b(this);
                aVar.onComplete();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a aVar = a.this;
                aVar.f99048f.b(this);
                aVar.onError(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(org.reactivestreams.v<? super T> vVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10, int i10) {
            this.f99044b = vVar;
            this.f99046d = oVar;
            this.f99047e = z10;
            this.f99049g = i10;
            lazySet(1);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99051i = true;
            this.f99050h.cancel();
            this.f99048f.dispose();
        }

        @Override // rb.o
        public void clear() {
        }

        void d(a<T>.C1072a c1072a) {
            this.f99048f.b(c1072a);
            onComplete();
        }

        @Override // rb.k
        public int e(int i10) {
            return i10 & 2;
        }

        void g(a<T>.C1072a c1072a, Throwable th) {
            this.f99048f.b(c1072a);
            onError(th);
        }

        @Override // rb.o
        public boolean isEmpty() {
            return true;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.f99049g != Integer.MAX_VALUE) {
                    this.f99050h.request(1L);
                    return;
                }
                return;
            }
            io.reactivex.internal.util.c cVar = this.f99045c;
            cVar.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC != null) {
                this.f99044b.onError(thC);
            } else {
                this.f99044b.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99045c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f99047e) {
                cancel();
                if (getAndSet(0) > 0) {
                    io.reactivex.internal.util.c cVar2 = this.f99045c;
                    cVar2.getClass();
                    this.f99044b.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                return;
            }
            if (decrementAndGet() != 0) {
                if (this.f99049g != Integer.MAX_VALUE) {
                    this.f99050h.request(1L);
                }
            } else {
                io.reactivex.internal.util.c cVar3 = this.f99045c;
                cVar3.getClass();
                this.f99044b.onError(io.reactivex.internal.util.k.c(cVar3));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            try {
                io.reactivex.i iVarApply = this.f99046d.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                getAndIncrement();
                C1072a c1072a = new C1072a();
                if (this.f99051i || !this.f99048f.c(c1072a)) {
                    return;
                }
                iVar.subscribe(c1072a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99050h.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99050h, wVar)) {
                this.f99050h = wVar;
                this.f99044b.onSubscribe(this);
                int i10 = this.f99049g;
                if (i10 == Integer.MAX_VALUE) {
                    wVar.request(Long.MAX_VALUE);
                } else {
                    wVar.request(i10);
                }
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            return null;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
        }
    }

    public b1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10, int i10) {
        super(lVar);
        this.f99040b = oVar;
        this.f99042d = z10;
        this.f99041c = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99040b, this.f99042d, this.f99041c));
    }
}