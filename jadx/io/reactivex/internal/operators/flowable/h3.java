package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableRetryBiPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.d<? super Integer, ? super Throwable> f99486b;

    /* JADX INFO: compiled from: FlowableRetryBiPredicate.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99487g = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.d<? super Integer, ? super Throwable> f99491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f99492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f99493f;

        a(org.reactivestreams.v<? super T> vVar, qb.d<? super Integer, ? super Throwable> dVar, io.reactivex.internal.subscriptions.i iVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99488a = vVar;
            this.f99489b = iVar;
            this.f99490c = uVar;
            this.f99491d = dVar;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f99489b.e()) {
                    long j10 = this.f99493f;
                    if (j10 != 0) {
                        this.f99493f = 0L;
                        this.f99489b.g(j10);
                    }
                    this.f99490c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99488a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            try {
                qb.d<? super Integer, ? super Throwable> dVar = this.f99491d;
                int i10 = this.f99492e + 1;
                this.f99492e = i10;
                if (dVar.a(Integer.valueOf(i10), th)) {
                    a();
                } else {
                    this.f99488a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f99488a.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99493f++;
            this.f99488a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99489b.h(wVar);
        }
    }

    public h3(io.reactivex.l<T> lVar, qb.d<? super Integer, ? super Throwable> dVar) {
        super(lVar);
        this.f99486b = dVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.i iVar = new io.reactivex.internal.subscriptions.i(false);
        vVar.onSubscribe(iVar);
        new a(vVar, this.f99486b, iVar, this.f98956a).a();
    }
}