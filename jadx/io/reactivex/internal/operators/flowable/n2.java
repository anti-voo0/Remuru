package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureDrop.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n2<T> extends io.reactivex.internal.operators.flowable.a<T, T> implements qb.g<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f99784b;

    /* JADX INFO: compiled from: FlowableOnBackpressureDrop.java */
    static final class a<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99785e = -6246093802440953054L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f99787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f99788c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99789d;

        a(org.reactivestreams.v<? super T> vVar, qb.g<? super T> gVar) {
            this.f99786a = vVar;
            this.f99787b = gVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99788c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99789d) {
                return;
            }
            this.f99789d = true;
            this.f99786a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99789d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99789d = true;
                this.f99786a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99789d) {
                return;
            }
            if (get() != 0) {
                this.f99786a.onNext(t10);
                io.reactivex.internal.util.d.e(this, 1L);
                return;
            }
            try {
                this.f99787b.accept(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99788c, wVar)) {
                this.f99788c = wVar;
                this.f99786a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }
    }

    public n2(io.reactivex.l<T> lVar) {
        super(lVar);
        this.f99784b = this;
    }

    @Override // qb.g
    public void accept(T t10) {
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99784b));
    }

    public n2(io.reactivex.l<T> lVar, qb.g<? super T> gVar) {
        super(lVar);
        this.f99784b = gVar;
    }
}