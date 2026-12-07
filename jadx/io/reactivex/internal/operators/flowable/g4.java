package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableTakeLastTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f99415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f99416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f99417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f99418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f99419g;

    /* JADX INFO: compiled from: FlowableTakeLastTimed.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f99420m = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f99423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final TimeUnit f99424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.j0 f99425e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f99426f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f99427g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.reactivestreams.w f99428h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicLong f99429i = new AtomicLong();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99430j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99431k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Throwable f99432l;

        a(org.reactivestreams.v<? super T> vVar, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
            this.f99421a = vVar;
            this.f99422b = j10;
            this.f99423c = j11;
            this.f99424d = timeUnit;
            this.f99425e = j0Var;
            this.f99426f = new io.reactivex.internal.queue.c<>(i10);
            this.f99427g = z10;
        }

        boolean a(boolean z10, org.reactivestreams.v<? super T> vVar, boolean z11) {
            if (this.f99430j) {
                this.f99426f.clear();
                return true;
            }
            if (z11) {
                if (!z10) {
                    return false;
                }
                Throwable th = this.f99432l;
                if (th != null) {
                    vVar.onError(th);
                } else {
                    vVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f99432l;
            if (th2 != null) {
                this.f99426f.clear();
                vVar.onError(th2);
                return true;
            }
            if (!z10) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f99421a;
            io.reactivex.internal.queue.c<Object> cVar = this.f99426f;
            boolean z10 = this.f99427g;
            int iAddAndGet = 1;
            do {
                if (this.f99431k) {
                    if (a(cVar.isEmpty(), vVar, z10)) {
                        return;
                    }
                    long j10 = this.f99429i.get();
                    long j11 = 0;
                    while (true) {
                        if (a(cVar.peek() == null, vVar, z10)) {
                            return;
                        }
                        if (j10 != j11) {
                            cVar.poll();
                            vVar.onNext(cVar.poll());
                            j11++;
                        } else if (j11 != 0) {
                            io.reactivex.internal.util.d.e(this.f99429i, j11);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        void c(long j10, io.reactivex.internal.queue.c<Object> cVar) {
            long j11 = this.f99423c;
            long j12 = this.f99422b;
            boolean z10 = j12 == Long.MAX_VALUE;
            while (!cVar.isEmpty()) {
                if (((Long) cVar.peek()).longValue() >= j10 - j11 && (z10 || (cVar.r() >> 1) <= j12)) {
                    return;
                }
                cVar.poll();
                cVar.poll();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99430j) {
                return;
            }
            this.f99430j = true;
            this.f99428h.cancel();
            if (getAndIncrement() == 0) {
                this.f99426f.clear();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            c(this.f99425e.e(this.f99424d), this.f99426f);
            this.f99431k = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99427g) {
                c(this.f99425e.e(this.f99424d), this.f99426f);
            }
            this.f99432l = th;
            this.f99431k = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            io.reactivex.internal.queue.c<Object> cVar = this.f99426f;
            long jE = this.f99425e.e(this.f99424d);
            cVar.f(Long.valueOf(jE), t10);
            c(jE, cVar);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99428h, wVar)) {
                this.f99428h = wVar;
                this.f99421a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99429i, j10);
                b();
            }
        }
    }

    public g4(io.reactivex.l<T> lVar, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
        super(lVar);
        this.f99414b = j10;
        this.f99415c = j11;
        this.f99416d = timeUnit;
        this.f99417e = j0Var;
        this.f99418f = i10;
        this.f99419g = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99414b, this.f99415c, this.f99416d, this.f99417e, this.f99418f, this.f99419g));
    }
}