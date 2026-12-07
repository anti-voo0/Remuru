package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableConcatMapEager.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f100504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.internal.util.j f100507e;

    /* JADX INFO: compiled from: FlowableConcatMapEager.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, io.reactivex.internal.subscribers.l<R> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f100508m = -4255299542215038287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f100510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f100511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f100512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.j f100513e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f100514f = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicLong f100515g = new AtomicLong();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.queue.c<io.reactivex.internal.subscribers.k<R>> f100516h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        org.reactivestreams.w f100517i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f100518j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f100519k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile io.reactivex.internal.subscribers.k<R> f100520l;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, int i11, io.reactivex.internal.util.j jVar) {
            this.f100509a = vVar;
            this.f100510b = oVar;
            this.f100511c = i10;
            this.f100512d = i11;
            this.f100513e = jVar;
            this.f100516h = new io.reactivex.internal.queue.c<>(Math.min(i11, i10));
        }

        @Override // io.reactivex.internal.subscribers.l
        public void a(io.reactivex.internal.subscribers.k<R> kVar) {
            kVar.d();
            b();
        }

        @Override // io.reactivex.internal.subscribers.l
        public void b() {
            io.reactivex.internal.subscribers.k<R> kVarPoll;
            long j10;
            long j11;
            boolean z10;
            rb.o<R> oVarB;
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.internal.subscribers.k<R> kVar = this.f100520l;
            org.reactivestreams.v<? super R> vVar = this.f100509a;
            io.reactivex.internal.util.j jVar = this.f100513e;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.f100515g.get();
                if (kVar != null) {
                    kVarPoll = kVar;
                } else {
                    if (jVar != io.reactivex.internal.util.j.END && this.f100514f.get() != null) {
                        e();
                        io.reactivex.internal.util.c cVar = this.f100514f;
                        n.a(cVar, cVar, vVar);
                        return;
                    }
                    boolean z11 = this.f100519k;
                    kVarPoll = this.f100516h.poll();
                    if (z11 && kVarPoll == null) {
                        io.reactivex.internal.util.c cVar2 = this.f100514f;
                        cVar2.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                        if (thC != null) {
                            vVar.onError(thC);
                            return;
                        } else {
                            vVar.onComplete();
                            return;
                        }
                    }
                    if (kVarPoll != null) {
                        this.f100520l = kVarPoll;
                    }
                }
                if (kVarPoll == null || (oVarB = kVarPoll.b()) == null) {
                    j10 = 0;
                    j11 = 0;
                    z10 = false;
                } else {
                    j11 = 0;
                    while (true) {
                        if (j11 == j12) {
                            j10 = 0;
                            break;
                        }
                        if (this.f100518j) {
                            e();
                            return;
                        }
                        if (jVar == io.reactivex.internal.util.j.IMMEDIATE && this.f100514f.get() != null) {
                            this.f100520l = null;
                            io.reactivex.internal.subscriptions.j.a(kVarPoll);
                            e();
                            io.reactivex.internal.util.c cVar3 = this.f100514f;
                            n.a(cVar3, cVar3, vVar);
                            return;
                        }
                        boolean zA = kVarPoll.a();
                        j10 = 0;
                        try {
                            R rPoll = oVarB.poll();
                            boolean z12 = rPoll == null;
                            if (zA && z12) {
                                this.f100520l = null;
                                this.f100517i.request(1L);
                                kVarPoll = null;
                                z10 = true;
                                break;
                            }
                            if (z12) {
                                break;
                            }
                            vVar.onNext(rPoll);
                            j11++;
                            kVarPoll.c();
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f100520l = null;
                            io.reactivex.internal.subscriptions.j.a(kVarPoll);
                            e();
                            vVar.onError(th);
                            return;
                        }
                    }
                    z10 = false;
                    if (j11 == j12) {
                        if (this.f100518j) {
                            e();
                            return;
                        }
                        if (jVar == io.reactivex.internal.util.j.IMMEDIATE && this.f100514f.get() != null) {
                            this.f100520l = null;
                            kVarPoll.getClass();
                            io.reactivex.internal.subscriptions.j.a(kVarPoll);
                            e();
                            io.reactivex.internal.util.c cVar4 = this.f100514f;
                            n.a(cVar4, cVar4, vVar);
                            return;
                        }
                        boolean zA2 = kVarPoll.a();
                        boolean zIsEmpty = oVarB.isEmpty();
                        if (zA2 && zIsEmpty) {
                            this.f100520l = null;
                            this.f100517i.request(1L);
                            kVarPoll = null;
                            z10 = true;
                        }
                    }
                }
                if (j11 != j10 && j12 != Long.MAX_VALUE) {
                    this.f100515g.addAndGet(-j11);
                }
                if (!z10 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                } else {
                    kVar = kVarPoll;
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.l
        public void c(io.reactivex.internal.subscribers.k<R> kVar, Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100514f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            kVar.d();
            if (this.f100513e != io.reactivex.internal.util.j.END) {
                this.f100517i.cancel();
            }
            b();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100518j) {
                return;
            }
            this.f100518j = true;
            this.f100517i.cancel();
            f();
        }

        @Override // io.reactivex.internal.subscribers.l
        public void d(io.reactivex.internal.subscribers.k<R> kVar, R r10) {
            if (kVar.b().offer(r10)) {
                b();
            } else {
                io.reactivex.internal.subscriptions.j.a(kVar);
                c(kVar, new MissingBackpressureException());
            }
        }

        void e() {
            io.reactivex.internal.subscribers.k<R> kVar = this.f100520l;
            this.f100520l = null;
            if (kVar != null) {
                io.reactivex.internal.subscriptions.j.a(kVar);
            }
            while (true) {
                io.reactivex.internal.subscribers.k<R> kVarPoll = this.f100516h.poll();
                if (kVarPoll == null) {
                    return;
                } else {
                    io.reactivex.internal.subscriptions.j.a(kVarPoll);
                }
            }
        }

        void f() {
            if (getAndIncrement() == 0) {
                do {
                    e();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100519k = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100514f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100519k = true;
                b();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            try {
                org.reactivestreams.u<? extends R> uVarApply = this.f100510b.apply(t10);
                io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                org.reactivestreams.u<? extends R> uVar = uVarApply;
                io.reactivex.internal.subscribers.k<R> kVar = new io.reactivex.internal.subscribers.k<>(this, this.f100512d);
                if (this.f100518j) {
                    return;
                }
                this.f100516h.offer(kVar);
                uVar.subscribe(kVar);
                if (this.f100518j) {
                    io.reactivex.internal.subscriptions.j.a(kVar);
                    f();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100517i.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100517i, wVar)) {
                this.f100517i = wVar;
                this.f100509a.onSubscribe(this);
                int i10 = this.f100511c;
                wVar.request(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : i10);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100515g, j10);
                b();
            }
        }
    }

    public y(io.reactivex.l<T> lVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, int i11, io.reactivex.internal.util.j jVar) {
        super(lVar);
        this.f100504b = oVar;
        this.f100505c = i10;
        this.f100506d = i11;
        this.f100507e = jVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100504b, this.f100505c, this.f100506d, this.f100507e));
    }
}