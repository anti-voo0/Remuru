package io.reactivex.internal.operators.flowable;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableTakeLast.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99254b;

    /* JADX INFO: compiled from: FlowableTakeLast.java */
    static final class a<T> extends ArrayDeque<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99255h = 7240042530241604978L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f99259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f99260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99261f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicInteger f99262g = new AtomicInteger();

        a(org.reactivestreams.v<? super T> vVar, int i10) {
            this.f99256a = vVar;
            this.f99257b = i10;
        }

        void b() {
            if (this.f99262g.getAndIncrement() == 0) {
                org.reactivestreams.v<? super T> vVar = this.f99256a;
                long jAddAndGet = this.f99261f.get();
                while (!this.f99260e) {
                    if (this.f99259d) {
                        long j10 = 0;
                        while (j10 != jAddAndGet) {
                            if (this.f99260e) {
                                return;
                            }
                            T tPoll = poll();
                            if (tPoll == null) {
                                vVar.onComplete();
                                return;
                            } else {
                                vVar.onNext(tPoll);
                                j10++;
                            }
                        }
                        if (j10 != 0 && jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = this.f99261f.addAndGet(-j10);
                        }
                    }
                    if (this.f99262g.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99260e = true;
            this.f99258c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99259d = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99256a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99257b == size()) {
                poll();
            }
            offer(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99258c, wVar)) {
                this.f99258c = wVar;
                this.f99256a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99261f, j10);
                b();
            }
        }
    }

    public e4(io.reactivex.l<T> lVar, int i10) {
        super(lVar);
        this.f99254b = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99254b));
    }
}