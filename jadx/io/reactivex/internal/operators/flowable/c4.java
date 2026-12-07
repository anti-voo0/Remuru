package io.reactivex.internal.operators.flowable;

import a0.d;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSwitchMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c4<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f99128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f99130d;

    /* JADX INFO: compiled from: FlowableSwitchMap.java */
    static final class a<T, R> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<R> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99131g = 3837284832786408377L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, R> f99132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile rb.o<R> f99135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f99136e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f99137f;

        a(b<T, R> bVar, long j10, int i10) {
            this.f99132a = bVar;
            this.f99133b = j10;
            this.f99134c = i10;
        }

        public void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        public void b(long j10) {
            if (this.f99137f != 1) {
                get().request(j10);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            b<T, R> bVar = this.f99132a;
            if (this.f99133b == bVar.f99150k) {
                this.f99136e = true;
                bVar.b();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            b<T, R> bVar = this.f99132a;
            if (this.f99133b == bVar.f99150k) {
                io.reactivex.internal.util.c cVar = bVar.f99145f;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!bVar.f99143d) {
                        bVar.f99147h.cancel();
                        bVar.f99144e = true;
                    }
                    this.f99136e = true;
                    bVar.b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(R r10) {
            b<T, R> bVar = this.f99132a;
            if (this.f99133b == bVar.f99150k) {
                if (this.f99137f != 0 || this.f99135d.offer(r10)) {
                    bVar.b();
                } else {
                    onError(new MissingBackpressureException("Queue full?!"));
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f99137f = iE;
                        this.f99135d = lVar;
                        this.f99136e = true;
                        this.f99132a.b();
                        return;
                    }
                    if (iE == 2) {
                        this.f99137f = iE;
                        this.f99135d = lVar;
                        wVar.request(this.f99134c);
                        return;
                    }
                }
                this.f99135d = new io.reactivex.internal.queue.b(this.f99134c);
                wVar.request(this.f99134c);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableSwitchMap.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f99138l = -3491074160481096299L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final a<Object, Object> f99139m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f99141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f99143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f99144e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.reactivestreams.w f99147h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile long f99150k;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicReference<a<T, R>> f99148i = new AtomicReference<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicLong f99149j = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f99145f = new io.reactivex.internal.util.c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f99139m = aVar;
            io.reactivex.internal.subscriptions.j.a(aVar);
        }

        b(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
            this.f99140a = vVar;
            this.f99141b = oVar;
            this.f99142c = i10;
            this.f99143d = z10;
        }

        void a() {
            a<T, R> andSet;
            a<T, R> aVar = this.f99148i.get();
            a<Object, Object> aVar2 = f99139m;
            if (aVar == aVar2 || (andSet = this.f99148i.getAndSet((a<T, R>) aVar2)) == aVar2 || andSet == null) {
                return;
            }
            io.reactivex.internal.subscriptions.j.a(andSet);
        }

        void b() {
            boolean z10;
            d.a aVarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super R> vVar = this.f99140a;
            int iAddAndGet = 1;
            while (!this.f99146g) {
                if (this.f99144e) {
                    if (this.f99143d) {
                        if (this.f99148i.get() == null) {
                            if (this.f99145f.get() == null) {
                                vVar.onComplete();
                                return;
                            } else {
                                io.reactivex.internal.util.c cVar = this.f99145f;
                                n.a(cVar, cVar, vVar);
                                return;
                            }
                        }
                    } else if (this.f99145f.get() != null) {
                        a();
                        io.reactivex.internal.util.c cVar2 = this.f99145f;
                        n.a(cVar2, cVar2, vVar);
                        return;
                    } else if (this.f99148i.get() == null) {
                        vVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = this.f99148i.get();
                rb.o<R> oVar = aVar != null ? aVar.f99135d : null;
                if (oVar != null) {
                    if (aVar.f99136e) {
                        if (this.f99143d) {
                            if (oVar.isEmpty()) {
                                androidx.compose.animation.core.a2.a(this.f99148i, aVar, null);
                            }
                        } else if (this.f99145f.get() != null) {
                            a();
                            io.reactivex.internal.util.c cVar3 = this.f99145f;
                            n.a(cVar3, cVar3, vVar);
                            return;
                        } else if (oVar.isEmpty()) {
                            androidx.compose.animation.core.a2.a(this.f99148i, aVar, null);
                        }
                    }
                    long j10 = this.f99149j.get();
                    long j11 = 0;
                    while (true) {
                        z10 = false;
                        if (j11 != j10) {
                            if (!this.f99146g) {
                                boolean z11 = aVar.f99136e;
                                try {
                                    aVarPoll = oVar.poll();
                                } catch (Throwable th) {
                                    io.reactivex.exceptions.a.b(th);
                                    io.reactivex.internal.subscriptions.j.a(aVar);
                                    io.reactivex.internal.util.c cVar4 = this.f99145f;
                                    cVar4.getClass();
                                    io.reactivex.internal.util.k.a(cVar4, th);
                                    aVarPoll = null;
                                    z11 = true;
                                }
                                boolean z12 = aVarPoll == null;
                                if (aVar != this.f99148i.get()) {
                                    break;
                                }
                                if (z11) {
                                    if (!this.f99143d) {
                                        if (this.f99145f.get() == null) {
                                            if (z12) {
                                                androidx.compose.animation.core.a2.a(this.f99148i, aVar, null);
                                                break;
                                            }
                                        } else {
                                            io.reactivex.internal.util.c cVar5 = this.f99145f;
                                            n.a(cVar5, cVar5, vVar);
                                            return;
                                        }
                                    } else if (z12) {
                                        androidx.compose.animation.core.a2.a(this.f99148i, aVar, null);
                                        break;
                                    }
                                }
                                if (z12) {
                                    break;
                                }
                                vVar.onNext(aVarPoll);
                                j11++;
                            } else {
                                return;
                            }
                        } else {
                            break;
                        }
                    }
                    z10 = true;
                    if (j11 != 0 && !this.f99146g) {
                        if (j10 != Long.MAX_VALUE) {
                            this.f99149j.addAndGet(-j11);
                        }
                        aVar.b(j11);
                    }
                    if (z10) {
                        continue;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99146g) {
                return;
            }
            this.f99146g = true;
            this.f99147h.cancel();
            a();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99144e) {
                return;
            }
            this.f99144e = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (!this.f99144e) {
                io.reactivex.internal.util.c cVar = this.f99145f;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f99143d) {
                        a();
                    }
                    this.f99144e = true;
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            a<T, R> aVar;
            if (this.f99144e) {
                return;
            }
            long j10 = this.f99150k + 1;
            this.f99150k = j10;
            a<T, R> aVar2 = this.f99148i.get();
            if (aVar2 != null) {
                io.reactivex.internal.subscriptions.j.a(aVar2);
            }
            try {
                org.reactivestreams.u<? extends R> uVarApply = this.f99141b.apply(t10);
                io.reactivex.internal.functions.b.g(uVarApply, "The publisher returned is null");
                org.reactivestreams.u<? extends R> uVar = uVarApply;
                a aVar3 = new a(this, j10, this.f99142c);
                do {
                    aVar = this.f99148i.get();
                    if (aVar == f99139m) {
                        return;
                    }
                } while (!androidx.compose.animation.core.a2.a(this.f99148i, aVar, aVar3));
                uVar.subscribe(aVar3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99147h.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99147h, wVar)) {
                this.f99147h = wVar;
                this.f99140a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99149j, j10);
                if (this.f99150k == 0) {
                    this.f99147h.request(Long.MAX_VALUE);
                } else {
                    b();
                }
            }
        }
    }

    public c4(io.reactivex.l<T> lVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
        super(lVar);
        this.f99128b = oVar;
        this.f99129c = i10;
        this.f99130d = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        if (m3.b(this.f98956a, vVar, this.f99128b)) {
            return;
        }
        this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99128b, this.f99129c, this.f99130d));
    }
}