package io.reactivex.internal.operators.flowable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableElementAtSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w0<T> extends io.reactivex.k0<T> implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f100375c;

    /* JADX INFO: compiled from: FlowableElementAtSingle.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f100376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final T f100378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f100379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f100380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f100381f;

        a(io.reactivex.n0<? super T> n0Var, long j10, T t10) {
            this.f100376a = n0Var;
            this.f100377b = j10;
            this.f100378c = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100379d.cancel();
            this.f100379d = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100379d == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100379d = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (this.f100381f) {
                return;
            }
            this.f100381f = true;
            T t10 = this.f100378c;
            if (t10 != null) {
                this.f100376a.onSuccess(t10);
            } else {
                this.f100376a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100381f) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100381f = true;
            this.f100379d = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100376a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100381f) {
                return;
            }
            long j10 = this.f100380e;
            if (j10 != this.f100377b) {
                this.f100380e = j10 + 1;
                return;
            }
            this.f100381f = true;
            this.f100379d.cancel();
            this.f100379d = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100376a.onSuccess(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100379d, wVar)) {
                this.f100379d = wVar;
                this.f100376a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public w0(io.reactivex.l<T> lVar, long j10, T t10) {
        this.f100373a = lVar;
        this.f100374b = j10;
        this.f100375c = t10;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new u0(this.f100373a, this.f100374b, this.f100375c, true));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f100373a.subscribe((io.reactivex.q) new a(n0Var, this.f100374b, this.f100375c));
    }
}