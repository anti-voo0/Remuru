package io.reactivex.internal.operators.flowable;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: FlowableSkipLast.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f100415b;

    /* JADX INFO: compiled from: FlowableSkipLast.java */
    static final class a<T> extends ArrayDeque<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100416d = -3807491841935125653L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100419c;

        a(org.reactivestreams.v<? super T> vVar, int i10) {
            super(i10);
            this.f100417a = vVar;
            this.f100418b = i10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100419c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100417a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100417a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100418b == size()) {
                this.f100417a.onNext(poll());
            } else {
                this.f100419c.request(1L);
            }
            offer(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100419c, wVar)) {
                this.f100419c = wVar;
                this.f100417a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100419c.request(j10);
        }
    }

    public w3(io.reactivex.l<T> lVar, int i10) {
        super(lVar);
        this.f100415b = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100415b));
    }
}