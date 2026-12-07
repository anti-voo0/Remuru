package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableSkipLastTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f100479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f100480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f100481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f100482f;

    /* JADX INFO: compiled from: FlowableSkipLastTimed.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f100483l = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f100486c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f100487d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f100488e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f100489f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f100490g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicLong f100491h = new AtomicLong();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f100492i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f100493j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Throwable f100494k;

        a(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
            this.f100484a = vVar;
            this.f100485b = j10;
            this.f100486c = timeUnit;
            this.f100487d = j0Var;
            this.f100488e = new io.reactivex.internal.queue.c<>(i10);
            this.f100489f = z10;
        }

        boolean a(boolean z10, boolean z11, org.reactivestreams.v<? super T> vVar, boolean z12) {
            if (this.f100492i) {
                this.f100488e.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (z12) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f100494k;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f100494k;
            if (th2 != null) {
                this.f100488e.clear();
                vVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        void b() {
            long j10;
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f100484a;
            io.reactivex.internal.queue.c<Object> cVar = this.f100488e;
            boolean z10 = this.f100489f;
            TimeUnit timeUnit = this.f100486c;
            io.reactivex.j0 j0Var = this.f100487d;
            long j11 = this.f100485b;
            int iAddAndGet = 1;
            do {
                long j12 = this.f100491h.get();
                long j13 = 0;
                while (true) {
                    if (j13 == j12) {
                        j10 = 0;
                        break;
                    }
                    boolean z11 = this.f100493j;
                    Long l10 = (Long) cVar.peek();
                    boolean z12 = l10 == null;
                    boolean z13 = (z12 || l10.longValue() <= j0Var.e(timeUnit) - j11) ? z12 : true;
                    j10 = 0;
                    if (a(z11, z13, vVar, z10)) {
                        return;
                    }
                    if (z13) {
                        break;
                    }
                    cVar.poll();
                    vVar.onNext(cVar.poll());
                    j13++;
                }
                if (j13 != j10) {
                    io.reactivex.internal.util.d.e(this.f100491h, j13);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100492i) {
                return;
            }
            this.f100492i = true;
            this.f100490g.cancel();
            if (getAndIncrement() == 0) {
                this.f100488e.clear();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100493j = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100494k = th;
            this.f100493j = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100488e.f(Long.valueOf(this.f100487d.e(this.f100486c)), t10);
            b();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100490g, wVar)) {
                this.f100490g = wVar;
                this.f100484a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100491h, j10);
                b();
            }
        }
    }

    public x3(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
        super(lVar);
        this.f100478b = j10;
        this.f100479c = timeUnit;
        this.f100480d = j0Var;
        this.f100481e = i10;
        this.f100482f = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100478b, this.f100479c, this.f100480d, this.f100481e, this.f100482f));
    }
}