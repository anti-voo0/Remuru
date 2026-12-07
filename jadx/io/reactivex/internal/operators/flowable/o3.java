package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableScanSeed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o3<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<R, ? super T, R> f99872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<R> f99873c;

    /* JADX INFO: compiled from: FlowableScanSeed.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f99874m = -1776795561228106469L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<R, ? super T, R> f99876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final rb.n<R> f99877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f99879e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f99880f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99881g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99882h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Throwable f99883i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        org.reactivestreams.w f99884j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        R f99885k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f99886l;

        a(org.reactivestreams.v<? super R> vVar, qb.c<R, ? super T, R> cVar, R r10, int i10) {
            this.f99875a = vVar;
            this.f99876b = cVar;
            this.f99885k = r10;
            this.f99879e = i10;
            this.f99880f = i10 - (i10 >> 2);
            io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(i10);
            this.f99877c = bVar;
            bVar.offer(r10);
            this.f99878d = new AtomicLong();
        }

        void a() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super R> vVar = this.f99875a;
            rb.n<R> nVar = this.f99877c;
            int i10 = this.f99880f;
            int i11 = this.f99886l;
            int iAddAndGet = 1;
            do {
                long j10 = this.f99878d.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f99881g) {
                        nVar.clear();
                        return;
                    }
                    boolean z10 = this.f99882h;
                    if (z10 && (th = this.f99883i) != null) {
                        nVar.clear();
                        vVar.onError(th);
                        return;
                    }
                    R rPoll = nVar.poll();
                    boolean z11 = rPoll == null;
                    if (z10 && z11) {
                        vVar.onComplete();
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(rPoll);
                    j11++;
                    i11++;
                    if (i11 == i10) {
                        this.f99884j.request(i10);
                        i11 = 0;
                    }
                }
                if (j11 == j10 && this.f99882h) {
                    Throwable th2 = this.f99883i;
                    if (th2 != null) {
                        nVar.clear();
                        vVar.onError(th2);
                        return;
                    } else if (nVar.isEmpty()) {
                        vVar.onComplete();
                        return;
                    }
                }
                if (j11 != 0) {
                    io.reactivex.internal.util.d.e(this.f99878d, j11);
                }
                this.f99886l = i11;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99881g = true;
            this.f99884j.cancel();
            if (getAndIncrement() == 0) {
                this.f99877c.clear();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99882h) {
                return;
            }
            this.f99882h = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99882h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99883i = th;
            this.f99882h = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99882h) {
                return;
            }
            try {
                R rApply = this.f99876b.apply(this.f99885k, t10);
                io.reactivex.internal.functions.b.g(rApply, "The accumulator returned a null value");
                this.f99885k = rApply;
                this.f99877c.offer(rApply);
                a();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f99884j.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99884j, wVar)) {
                this.f99884j = wVar;
                this.f99875a.onSubscribe(this);
                wVar.request(this.f99879e - 1);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99878d, j10);
                a();
            }
        }
    }

    public o3(io.reactivex.l<T> lVar, Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        super(lVar);
        this.f99872b = cVar;
        this.f99873c = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        try {
            R rCall = this.f99873c.call();
            io.reactivex.internal.functions.b.g(rCall, "The seed supplied is null");
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99872b, rCall, io.reactivex.l.bufferSize()));
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}