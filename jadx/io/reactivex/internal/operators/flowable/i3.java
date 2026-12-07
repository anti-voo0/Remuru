package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableRetryPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super Throwable> f99539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f99540c;

    /* JADX INFO: compiled from: FlowableRetryPredicate.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99541g = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.r<? super Throwable> f99545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99546e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f99547f;

        a(org.reactivestreams.v<? super T> vVar, long j10, qb.r<? super Throwable> rVar, io.reactivex.internal.subscriptions.i iVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99542a = vVar;
            this.f99543b = iVar;
            this.f99544c = uVar;
            this.f99545d = rVar;
            this.f99546e = j10;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f99543b.e()) {
                    long j10 = this.f99547f;
                    if (j10 != 0) {
                        this.f99547f = 0L;
                        this.f99543b.g(j10);
                    }
                    this.f99544c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99542a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            long j10 = this.f99546e;
            if (j10 != Long.MAX_VALUE) {
                this.f99546e = j10 - 1;
            }
            if (j10 == 0) {
                this.f99542a.onError(th);
                return;
            }
            try {
                if (this.f99545d.test(th)) {
                    a();
                } else {
                    this.f99542a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f99542a.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99547f++;
            this.f99542a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99543b.h(wVar);
        }
    }

    public i3(io.reactivex.l<T> lVar, long j10, qb.r<? super Throwable> rVar) {
        super(lVar);
        this.f99539b = rVar;
        this.f99540c = j10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.i iVar = new io.reactivex.internal.subscriptions.i(false);
        vVar.onSubscribe(iVar);
        new a(vVar, this.f99540c, this.f99539b, iVar, this.f98956a).a();
    }
}