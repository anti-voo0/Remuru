package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableRepeatWhen.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.l<Object>, ? extends org.reactivestreams.u<?>> f99290b;

    /* JADX INFO: compiled from: FlowableRepeatWhen.java */
    static final class a<T> extends c<T, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99291o = -2680129890138081029L;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.processors.c<Object> cVar, org.reactivestreams.w wVar) {
            super(vVar, cVar, wVar);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            i(0);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99300l.cancel();
            this.f99298j.onError(th);
        }
    }

    /* JADX INFO: compiled from: FlowableRepeatWhen.java */
    static final class b<T, U> extends AtomicInteger implements io.reactivex.q<Object>, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99292e = 2827772011130406689L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.u<T> f99293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99294b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicLong f99295c = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<T, U> f99296d;

        b(org.reactivestreams.u<T> uVar) {
            this.f99293a = uVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99294b);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99296d.cancel();
            this.f99296d.f99298j.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99296d.cancel();
            this.f99296d.f99298j.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.f99294b.get() != io.reactivex.internal.subscriptions.j.CANCELLED) {
                    this.f99293a.subscribe(this.f99296d);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99294b, this.f99295c, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99294b, this.f99295c, j10);
        }
    }

    /* JADX INFO: compiled from: FlowableRepeatWhen.java */
    static abstract class c<T, U> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final long f99297n = -5604623027276966720L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected final org.reactivestreams.v<? super T> f99298j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected final io.reactivex.processors.c<U> f99299k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected final org.reactivestreams.w f99300l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f99301m;

        c(org.reactivestreams.v<? super T> vVar, io.reactivex.processors.c<U> cVar, org.reactivestreams.w wVar) {
            super(false);
            this.f99298j = vVar;
            this.f99299k = cVar;
            this.f99300l = wVar;
        }

        @Override // io.reactivex.internal.subscriptions.i, org.reactivestreams.w
        public final void cancel() {
            super.cancel();
            this.f99300l.cancel();
        }

        protected final void i(U u10) {
            h(io.reactivex.internal.subscriptions.g.INSTANCE);
            long j10 = this.f99301m;
            if (j10 != 0) {
                this.f99301m = 0L;
                g(j10);
            }
            this.f99300l.request(1L);
            this.f99299k.onNext(u10);
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            this.f99301m++;
            this.f99298j.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public final void onSubscribe(org.reactivestreams.w wVar) {
            h(wVar);
        }
    }

    public f3(io.reactivex.l<T> lVar, qb.o<? super io.reactivex.l<Object>, ? extends org.reactivestreams.u<?>> oVar) {
        super(lVar);
        this.f99290b = oVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        io.reactivex.processors.c<T> cVarH = io.reactivex.processors.h.k(8).h();
        try {
            org.reactivestreams.u<?> uVarApply = this.f99290b.apply(cVarH);
            io.reactivex.internal.functions.b.g(uVarApply, "handler returned a null Publisher");
            org.reactivestreams.u<?> uVar = uVarApply;
            b bVar = new b(this.f98956a);
            a aVar = new a(eVar, cVarH, bVar);
            bVar.f99296d = aVar;
            vVar.onSubscribe(aVar);
            uVar.subscribe(bVar);
            bVar.onNext(0);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}