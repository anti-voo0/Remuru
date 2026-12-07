package io.reactivex.internal.operators.flowable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableSingleSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u3<T> extends io.reactivex.k0<T> implements rb.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f100238b;

    /* JADX INFO: compiled from: FlowableSingleSingle.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f100239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f100240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f100242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        T f100243e;

        a(io.reactivex.n0<? super T> n0Var, T t10) {
            this.f100239a = n0Var;
            this.f100240b = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100241c.cancel();
            this.f100241c = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100241c == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100242d) {
                return;
            }
            this.f100242d = true;
            this.f100241c = io.reactivex.internal.subscriptions.j.CANCELLED;
            T t10 = this.f100243e;
            this.f100243e = null;
            if (t10 == null) {
                t10 = this.f100240b;
            }
            if (t10 != null) {
                this.f100239a.onSuccess(t10);
            } else {
                this.f100239a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100242d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100242d = true;
            this.f100241c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100239a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100242d) {
                return;
            }
            if (this.f100243e == null) {
                this.f100243e = t10;
                return;
            }
            this.f100242d = true;
            this.f100241c.cancel();
            this.f100241c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100239a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100241c, wVar)) {
                this.f100241c = wVar;
                this.f100239a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public u3(io.reactivex.l<T> lVar, T t10) {
        this.f100237a = lVar;
        this.f100238b = t10;
    }

    @Override // rb.b
    public io.reactivex.l<T> c() {
        return io.reactivex.plugins.a.P(new s3(this.f100237a, this.f100238b, true));
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f100237a.subscribe((io.reactivex.q) new a(n0Var, this.f100238b));
    }
}