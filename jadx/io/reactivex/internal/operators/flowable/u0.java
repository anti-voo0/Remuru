package io.reactivex.internal.operators.flowable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableElementAt.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f100220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f100221d;

    /* JADX INFO: compiled from: FlowableElementAt.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final long f100222s = 4066607327284737757L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final long f100223m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final T f100224n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final boolean f100225o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        org.reactivestreams.w f100226p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        long f100227q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f100228r;

        a(org.reactivestreams.v<? super T> vVar, long j10, T t10, boolean z10) {
            super(vVar);
            this.f100223m = j10;
            this.f100224n = t10;
            this.f100225o = z10;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100226p.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100228r) {
                return;
            }
            this.f100228r = true;
            T t10 = this.f100224n;
            if (t10 != null) {
                d(t10);
            } else if (this.f100225o) {
                this.f103328b.onError(new NoSuchElementException());
            } else {
                this.f103328b.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100228r) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100228r = true;
                this.f103328b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100228r) {
                return;
            }
            long j10 = this.f100227q;
            if (j10 != this.f100223m) {
                this.f100227q = j10 + 1;
                return;
            }
            this.f100228r = true;
            this.f100226p.cancel();
            d(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100226p, wVar)) {
                this.f100226p = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public u0(io.reactivex.l<T> lVar, long j10, T t10, boolean z10) {
        super(lVar);
        this.f100219b = j10;
        this.f100220c = t10;
        this.f100221d = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100219b, this.f100220c, this.f100221d));
    }
}