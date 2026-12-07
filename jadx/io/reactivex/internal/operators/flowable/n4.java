package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FlowableTimeInterval.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n4<T> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.schedulers.d<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f99796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f99797c;

    /* JADX INFO: compiled from: FlowableTimeInterval.java */
    static final class a<T> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.schedulers.d<T>> f99798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TimeUnit f99799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.j0 f99800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99801d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99802e;

        a(org.reactivestreams.v<? super io.reactivex.schedulers.d<T>> vVar, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f99798a = vVar;
            this.f99800c = j0Var;
            this.f99799b = timeUnit;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99801d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99798a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99798a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long jE = this.f99800c.e(this.f99799b);
            long j10 = this.f99802e;
            this.f99802e = jE;
            this.f99798a.onNext(new io.reactivex.schedulers.d(t10, jE - j10, this.f99799b));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99801d, wVar)) {
                this.f99802e = this.f99800c.e(this.f99799b);
                this.f99801d = wVar;
                this.f99798a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99801d.request(j10);
        }
    }

    public n4(io.reactivex.l<T> lVar, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(lVar);
        this.f99796b = j0Var;
        this.f99797c = timeUnit;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.schedulers.d<T>> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99797c, this.f99796b));
    }
}