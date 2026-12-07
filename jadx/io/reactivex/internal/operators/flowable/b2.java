package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableLimit.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99054b;

    /* JADX INFO: compiled from: FlowableLimit.java */
    static final class a<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99055d = 2288246011222124525L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f99057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99058c;

        a(org.reactivestreams.v<? super T> vVar, long j10) {
            this.f99056a = vVar;
            this.f99057b = j10;
            lazySet(j10);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99058c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99057b > 0) {
                this.f99057b = 0L;
                this.f99056a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99057b <= 0) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99057b = 0L;
                this.f99056a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f99057b;
            if (j10 > 0) {
                long j11 = j10 - 1;
                this.f99057b = j11;
                this.f99056a.onNext(t10);
                if (j11 == 0) {
                    this.f99058c.cancel();
                    this.f99056a.onComplete();
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99058c, wVar)) {
                if (this.f99057b == 0) {
                    wVar.cancel();
                    io.reactivex.internal.subscriptions.g.a(this.f99056a);
                } else {
                    this.f99058c = wVar;
                    this.f99056a.onSubscribe(this);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            long j11;
            long j12;
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                do {
                    j11 = get();
                    if (j11 == 0) {
                        return;
                    } else {
                        j12 = j11 <= j10 ? j11 : j10;
                    }
                } while (!compareAndSet(j11, j11 - j12));
                this.f99058c.request(j12);
            }
        }
    }

    public b2(io.reactivex.l<T> lVar, long j10) {
        super(lVar);
        this.f99054b = j10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99054b));
    }
}