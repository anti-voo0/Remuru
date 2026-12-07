package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f100205b;

    /* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100206d = 1015244841293359600L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f100208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100209c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.t4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableUnsubscribeOn.java */
        final class RunnableC1085a implements Runnable {
            RunnableC1085a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f100209c.cancel();
            }
        }

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.j0 j0Var) {
            this.f100207a = vVar;
            this.f100208b = j0Var;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.f100208b.f(new RunnableC1085a());
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (get()) {
                return;
            }
            this.f100207a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (get()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100207a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (get()) {
                return;
            }
            this.f100207a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100209c, wVar)) {
                this.f100209c = wVar;
                this.f100207a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100209c.request(j10);
        }
    }

    public t4(io.reactivex.l<T> lVar, io.reactivex.j0 j0Var) {
        super(lVar);
        this.f100205b = j0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100205b));
    }
}