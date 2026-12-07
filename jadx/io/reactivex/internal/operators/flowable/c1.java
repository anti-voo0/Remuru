package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableFlatMapCompletableCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c1<T> extends io.reactivex.c implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f99094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f99096d;

    /* JADX INFO: compiled from: FlowableFlatMapCompletableCompletable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99097i = 8443155186132538303L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f99098a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f99100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f99101d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f99103f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99104g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99105h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.util.c f99099b = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f99102e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableFlatMapCompletableCompletable.java */
        final class C1073a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99106b = 8606673141535671828L;

            C1073a() {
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
                aVar.f99102e.b(this);
                aVar.onComplete();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a aVar = a.this;
                aVar.f99102e.b(this);
                aVar.onError(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10, int i10) {
            this.f99098a = fVar;
            this.f99100c = oVar;
            this.f99101d = z10;
            this.f99103f = i10;
            lazySet(1);
        }

        void a(a<T>.C1073a c1073a) {
            this.f99102e.b(c1073a);
            onComplete();
        }

        void b(a<T>.C1073a c1073a, Throwable th) {
            this.f99102e.b(c1073a);
            onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f99105h = true;
            this.f99104g.cancel();
            this.f99102e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f99102e.isDisposed();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.f99103f != Integer.MAX_VALUE) {
                    this.f99104g.request(1L);
                    return;
                }
                return;
            }
            io.reactivex.internal.util.c cVar = this.f99099b;
            cVar.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC != null) {
                this.f99098a.onError(thC);
            } else {
                this.f99098a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99099b;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f99101d) {
                dispose();
                if (getAndSet(0) > 0) {
                    io.reactivex.internal.util.c cVar2 = this.f99099b;
                    cVar2.getClass();
                    this.f99098a.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                return;
            }
            if (decrementAndGet() != 0) {
                if (this.f99103f != Integer.MAX_VALUE) {
                    this.f99104g.request(1L);
                }
            } else {
                io.reactivex.internal.util.c cVar3 = this.f99099b;
                cVar3.getClass();
                this.f99098a.onError(io.reactivex.internal.util.k.c(cVar3));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            try {
                io.reactivex.i iVarApply = this.f99100c.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                getAndIncrement();
                C1073a c1073a = new C1073a();
                if (this.f99105h || !this.f99102e.c(c1073a)) {
                    return;
                }
                iVar.subscribe(c1073a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99104g.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99104g, wVar)) {
                this.f99104g = wVar;
                this.f99098a.onSubscribe(this);
                int i10 = this.f99103f;
                if (i10 == Integer.MAX_VALUE) {
                    wVar.request(Long.MAX_VALUE);
                } else {
                    wVar.request(i10);
                }
            }
        }
    }

    public c1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10, int i10) {
        this.f99093a = lVar;
        this.f99094b = oVar;
        this.f99096d = z10;
        this.f99095c = i10;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new b1(this.f99093a, this.f99094b, this.f99096d, this.f99095c));
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f99093a.subscribe((io.reactivex.q) new a(fVar, this.f99094b, this.f99096d, this.f99095c));
    }
}