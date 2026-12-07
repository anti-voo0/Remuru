package io.reactivex.internal.operators.flowable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: FlowableLastSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z1<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f100568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f100569b;

    /* JADX INFO: compiled from: FlowableLastSingle.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f100570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f100571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f100573d;

        a(io.reactivex.n0<? super T> n0Var, T t10) {
            this.f100570a = n0Var;
            this.f100571b = t10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100572c.cancel();
            this.f100572c = io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100572c == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100572c = io.reactivex.internal.subscriptions.j.CANCELLED;
            T t10 = this.f100573d;
            if (t10 != null) {
                this.f100573d = null;
                this.f100570a.onSuccess(t10);
                return;
            }
            T t11 = this.f100571b;
            if (t11 != null) {
                this.f100570a.onSuccess(t11);
            } else {
                this.f100570a.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100572c = io.reactivex.internal.subscriptions.j.CANCELLED;
            this.f100573d = null;
            this.f100570a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100573d = t10;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100572c, wVar)) {
                this.f100572c = wVar;
                this.f100570a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public z1(org.reactivestreams.u<T> uVar, T t10) {
        this.f100568a = uVar;
        this.f100569b = t10;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f100568a.subscribe(new a(n0Var, this.f100569b));
    }
}