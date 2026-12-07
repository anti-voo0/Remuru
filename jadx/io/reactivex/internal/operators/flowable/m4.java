package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableThrottleLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f99754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f99755e;

    /* JADX INFO: compiled from: FlowableThrottleLatest.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99756o = -8296689127439125014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f99759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f99760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f99761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<T> f99762f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicLong f99763g = new AtomicLong();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.reactivestreams.w f99764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f99766j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99767k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile boolean f99768l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f99769m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f99770n;

        a(org.reactivestreams.v<? super T> vVar, long j10, TimeUnit timeUnit, j0.c cVar, boolean z10) {
            this.f99757a = vVar;
            this.f99758b = j10;
            this.f99759c = timeUnit;
            this.f99760d = cVar;
            this.f99761e = z10;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f99762f;
            AtomicLong atomicLong = this.f99763g;
            org.reactivestreams.v<? super T> vVar = this.f99757a;
            int iAddAndGet = 1;
            while (!this.f99767k) {
                boolean z10 = this.f99765i;
                if (z10 && this.f99766j != null) {
                    atomicReference.lazySet(null);
                    vVar.onError(this.f99766j);
                    this.f99760d.dispose();
                    return;
                }
                boolean z11 = atomicReference.get() == null;
                if (z10) {
                    if (z11 || !this.f99761e) {
                        atomicReference.lazySet(null);
                        vVar.onComplete();
                    } else {
                        T andSet = atomicReference.getAndSet(null);
                        long j10 = this.f99769m;
                        if (j10 != atomicLong.get()) {
                            this.f99769m = j10 + 1;
                            vVar.onNext(andSet);
                            vVar.onComplete();
                        } else {
                            vVar.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                        }
                    }
                    this.f99760d.dispose();
                    return;
                }
                if (z11) {
                    if (this.f99768l) {
                        this.f99770n = false;
                        this.f99768l = false;
                    }
                } else if (!this.f99770n || this.f99768l) {
                    T andSet2 = atomicReference.getAndSet(null);
                    long j11 = this.f99769m;
                    if (j11 == atomicLong.get()) {
                        this.f99764h.cancel();
                        vVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                        this.f99760d.dispose();
                        return;
                    } else {
                        vVar.onNext(andSet2);
                        this.f99769m = j11 + 1;
                        this.f99768l = false;
                        this.f99770n = true;
                        this.f99760d.c(this, this.f99758b, this.f99759c);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99767k = true;
            this.f99764h.cancel();
            this.f99760d.dispose();
            if (getAndIncrement() == 0) {
                this.f99762f.lazySet(null);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99765i = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99766j = th;
            this.f99765i = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99762f.set(t10);
            a();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99764h, wVar)) {
                this.f99764h = wVar;
                this.f99757a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99763g, j10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f99768l = true;
            a();
        }
    }

    public m4(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(lVar);
        this.f99752b = j10;
        this.f99753c = timeUnit;
        this.f99754d = j0Var;
        this.f99755e = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99752b, this.f99753c, this.f99754d.d(), this.f99755e));
    }
}