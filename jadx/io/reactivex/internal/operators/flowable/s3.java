package io.reactivex.internal.operators.flowable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f100127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f100128c;

    /* JADX INFO: compiled from: FlowableSingle.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.f<T> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f100129q = -5526049321428043809L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final T f100130m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final boolean f100131n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        org.reactivestreams.w f100132o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f100133p;

        a(org.reactivestreams.v<? super T> vVar, T t10, boolean z10) {
            super(vVar);
            this.f100130m = t10;
            this.f100131n = z10;
        }

        @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            this.f100132o.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100133p) {
                return;
            }
            this.f100133p = true;
            T t10 = this.f103329c;
            this.f103329c = null;
            if (t10 == null) {
                t10 = this.f100130m;
            }
            if (t10 != null) {
                d(t10);
            } else if (this.f100131n) {
                this.f103328b.onError(new NoSuchElementException());
            } else {
                this.f103328b.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100133p) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100133p = true;
                this.f103328b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100133p) {
                return;
            }
            if (this.f103329c == null) {
                this.f103329c = t10;
                return;
            }
            this.f100133p = true;
            this.f100132o.cancel();
            this.f103328b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100132o, wVar)) {
                this.f100132o = wVar;
                this.f103328b.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public s3(io.reactivex.l<T> lVar, T t10, boolean z10) {
        super(lVar);
        this.f100127b = t10;
        this.f100128c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100127b, this.f100128c));
    }
}