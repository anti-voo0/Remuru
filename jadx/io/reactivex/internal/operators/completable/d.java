package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableConcat.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends io.reactivex.i> f98791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f98792b;

    /* JADX INFO: compiled from: CompletableConcat.java */
    static final class a extends AtomicInteger implements io.reactivex.q<io.reactivex.i>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f98793l = 9032184911934499404L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f98795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f98796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C1068a f98797d = new C1068a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicBoolean f98798e = new AtomicBoolean();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f98799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f98800g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        rb.o<io.reactivex.i> f98801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        org.reactivestreams.w f98802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f98803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f98804k;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableConcat.java */
        static final class C1068a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f98805b = -5454794857847146511L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a f98806a;

            C1068a(a aVar) {
                this.f98806a = aVar;
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f98806a.b();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f98806a.c(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }
        }

        a(io.reactivex.f fVar, int i10) {
            this.f98794a = fVar;
            this.f98795b = i10;
            this.f98796c = i10 - (i10 >> 2);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!isDisposed()) {
                if (!this.f98804k) {
                    boolean z10 = this.f98803j;
                    try {
                        io.reactivex.i iVarPoll = this.f98801h.poll();
                        boolean z11 = iVarPoll == null;
                        if (z10 && z11) {
                            if (this.f98798e.compareAndSet(false, true)) {
                                this.f98794a.onComplete();
                                return;
                            }
                            return;
                        } else if (!z11) {
                            this.f98804k = true;
                            iVarPoll.subscribe(this.f98797d);
                            e();
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        c(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        void b() {
            this.f98804k = false;
            a();
        }

        void c(Throwable th) {
            if (!this.f98798e.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f98802i.cancel();
                this.f98794a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(io.reactivex.i iVar) {
            if (this.f98799f != 0 || this.f98801h.offer(iVar)) {
                a();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98802i.cancel();
            io.reactivex.internal.disposables.d.a(this.f98797d);
        }

        void e() {
            if (this.f98799f != 1) {
                int i10 = this.f98800g + 1;
                if (i10 != this.f98796c) {
                    this.f98800g = i10;
                } else {
                    this.f98800g = 0;
                    this.f98802i.request(i10);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f98797d.get());
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f98803j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (!this.f98798e.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f98797d);
                this.f98794a.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f98802i, wVar)) {
                this.f98802i = wVar;
                int i10 = this.f98795b;
                long j10 = i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : i10;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(3);
                    if (iE == 1) {
                        this.f98799f = iE;
                        this.f98801h = lVar;
                        this.f98803j = true;
                        this.f98794a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iE == 2) {
                        this.f98799f = iE;
                        this.f98801h = lVar;
                        this.f98794a.onSubscribe(this);
                        wVar.request(j10);
                        return;
                    }
                }
                if (this.f98795b == Integer.MAX_VALUE) {
                    this.f98801h = new io.reactivex.internal.queue.c(io.reactivex.l.bufferSize());
                } else {
                    this.f98801h = new io.reactivex.internal.queue.b(this.f98795b);
                }
                this.f98794a.onSubscribe(this);
                wVar.request(j10);
            }
        }
    }

    public d(org.reactivestreams.u<? extends io.reactivex.i> uVar, int i10) {
        this.f98791a = uVar;
        this.f98792b = i10;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        this.f98791a.subscribe(new a(fVar, this.f98792b));
    }
}