package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableMerge.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends io.reactivex.i> f98753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f98754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f98755c;

    /* JADX INFO: compiled from: CompletableMerge.java */
    static final class a extends AtomicInteger implements io.reactivex.q<io.reactivex.i>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f98756g = -2108443387387077490L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f98758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f98759c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.w f98762f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f98761e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f98760d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableMerge.java */
        final class C1066a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f98763b = 251330541679988317L;

            C1066a() {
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
                a.this.a(this);
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a.this.b(this, th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar, int i10, boolean z10) {
            this.f98757a = fVar;
            this.f98758b = i10;
            this.f98759c = z10;
            lazySet(1);
        }

        void a(C1066a c1066a) {
            this.f98761e.b(c1066a);
            if (decrementAndGet() != 0) {
                if (this.f98758b != Integer.MAX_VALUE) {
                    this.f98762f.request(1L);
                }
            } else {
                Throwable th = this.f98760d.get();
                if (th != null) {
                    this.f98757a.onError(th);
                } else {
                    this.f98757a.onComplete();
                }
            }
        }

        void b(C1066a c1066a, Throwable th) {
            this.f98761e.b(c1066a);
            if (!this.f98759c) {
                this.f98762f.cancel();
                this.f98761e.dispose();
                io.reactivex.internal.util.c cVar = this.f98760d;
                cVar.getClass();
                if (!io.reactivex.internal.util.k.a(cVar, th)) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                } else {
                    if (getAndSet(0) > 0) {
                        io.reactivex.f fVar = this.f98757a;
                        io.reactivex.internal.util.c cVar2 = this.f98760d;
                        cVar2.getClass();
                        fVar.onError(io.reactivex.internal.util.k.c(cVar2));
                        return;
                    }
                    return;
                }
            }
            io.reactivex.internal.util.c cVar3 = this.f98760d;
            cVar3.getClass();
            if (!io.reactivex.internal.util.k.a(cVar3, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (decrementAndGet() != 0) {
                if (this.f98758b != Integer.MAX_VALUE) {
                    this.f98762f.request(1L);
                }
            } else {
                io.reactivex.f fVar2 = this.f98757a;
                io.reactivex.internal.util.c cVar4 = this.f98760d;
                cVar4.getClass();
                fVar2.onError(io.reactivex.internal.util.k.c(cVar4));
            }
        }

        @Override // org.reactivestreams.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(io.reactivex.i iVar) {
            getAndIncrement();
            C1066a c1066a = new C1066a();
            this.f98761e.c(c1066a);
            iVar.subscribe(c1066a);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98762f.cancel();
            this.f98761e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98761e.isDisposed();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (decrementAndGet() == 0) {
                if (this.f98760d.get() == null) {
                    this.f98757a.onComplete();
                    return;
                }
                io.reactivex.f fVar = this.f98757a;
                io.reactivex.internal.util.c cVar = this.f98760d;
                cVar.getClass();
                fVar.onError(io.reactivex.internal.util.k.c(cVar));
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f98759c) {
                io.reactivex.internal.util.c cVar = this.f98760d;
                cVar.getClass();
                if (!io.reactivex.internal.util.k.a(cVar, th)) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                } else {
                    if (decrementAndGet() == 0) {
                        io.reactivex.f fVar = this.f98757a;
                        io.reactivex.internal.util.c cVar2 = this.f98760d;
                        cVar2.getClass();
                        fVar.onError(io.reactivex.internal.util.k.c(cVar2));
                        return;
                    }
                    return;
                }
            }
            this.f98761e.dispose();
            io.reactivex.internal.util.c cVar3 = this.f98760d;
            cVar3.getClass();
            if (!io.reactivex.internal.util.k.a(cVar3, th)) {
                io.reactivex.plugins.a.Y(th);
            } else if (getAndSet(0) > 0) {
                io.reactivex.f fVar2 = this.f98757a;
                io.reactivex.internal.util.c cVar4 = this.f98760d;
                cVar4.getClass();
                fVar2.onError(io.reactivex.internal.util.k.c(cVar4));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f98762f, wVar)) {
                this.f98762f = wVar;
                this.f98757a.onSubscribe(this);
                int i10 = this.f98758b;
                if (i10 == Integer.MAX_VALUE) {
                    wVar.request(Long.MAX_VALUE);
                } else {
                    wVar.request(i10);
                }
            }
        }
    }

    public a0(org.reactivestreams.u<? extends io.reactivex.i> uVar, int i10, boolean z10) {
        this.f98753a = uVar;
        this.f98754b = i10;
        this.f98755c = z10;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        this.f98753a.subscribe(new a(fVar, this.f98754b, this.f98755c));
    }
}