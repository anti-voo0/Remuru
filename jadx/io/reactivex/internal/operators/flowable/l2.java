package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureBuffer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f99658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f99659e;

    /* JADX INFO: compiled from: FlowableOnBackpressureBuffer.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.c<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f99660l = -2514538129242366402L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final rb.n<T> f99662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f99663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final qb.a f99664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.w f99665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99667h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Throwable f99668i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicLong f99669j = new AtomicLong();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f99670k;

        a(org.reactivestreams.v<? super T> vVar, int i10, boolean z10, boolean z11, qb.a aVar) {
            this.f99661b = vVar;
            this.f99664e = aVar;
            this.f99663d = z11;
            this.f99662c = z10 ? new io.reactivex.internal.queue.c<>(i10) : new io.reactivex.internal.queue.b<>(i10);
        }

        void b() {
            if (getAndIncrement() == 0) {
                rb.n<T> nVar = this.f99662c;
                org.reactivestreams.v<? super T> vVar = this.f99661b;
                int iAddAndGet = 1;
                while (!d(this.f99667h, nVar.isEmpty(), vVar)) {
                    long j10 = this.f99669j.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z10 = this.f99667h;
                        T tPoll = nVar.poll();
                        boolean z11 = tPoll == null;
                        if (d(z10, z11, vVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        vVar.onNext(tPoll);
                        j11++;
                    }
                    if (j11 == j10 && d(this.f99667h, nVar.isEmpty(), vVar)) {
                        return;
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f99669j.addAndGet(-j11);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99666g) {
                return;
            }
            this.f99666g = true;
            this.f99665f.cancel();
            if (this.f99670k || getAndIncrement() != 0) {
                return;
            }
            this.f99662c.clear();
        }

        @Override // rb.o
        public void clear() {
            this.f99662c.clear();
        }

        boolean d(boolean z10, boolean z11, org.reactivestreams.v<? super T> vVar) {
            if (this.f99666g) {
                this.f99662c.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f99663d) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f99668i;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f99668i;
            if (th2 != null) {
                this.f99662c.clear();
                vVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f99670k = true;
            return 2;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f99662c.isEmpty();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99667h = true;
            if (this.f99670k) {
                this.f99661b.onComplete();
            } else {
                b();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99668i = th;
            this.f99667h = true;
            if (this.f99670k) {
                this.f99661b.onError(th);
            } else {
                b();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99662c.offer(t10)) {
                if (this.f99670k) {
                    this.f99661b.onNext(null);
                    return;
                } else {
                    b();
                    return;
                }
            }
            this.f99665f.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.f99664e.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99665f, wVar)) {
                this.f99665f = wVar;
                this.f99661b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            return this.f99662c.poll();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (this.f99670k || !io.reactivex.internal.subscriptions.j.j(j10)) {
                return;
            }
            io.reactivex.internal.util.d.a(this.f99669j, j10);
            b();
        }
    }

    public l2(io.reactivex.l<T> lVar, int i10, boolean z10, boolean z11, qb.a aVar) {
        super(lVar);
        this.f99656b = i10;
        this.f99657c = z10;
        this.f99658d = z11;
        this.f99659e = aVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99656b, this.f99657c, this.f99658d, this.f99659e));
    }
}