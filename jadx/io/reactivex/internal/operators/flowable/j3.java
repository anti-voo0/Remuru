package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.f3;

/* JADX INFO: compiled from: FlowableRetryWhen.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.l<Throwable>, ? extends org.reactivestreams.u<?>> f99568b;

    /* JADX INFO: compiled from: FlowableRetryWhen.java */
    static final class a<T> extends f3.c<T, Throwable> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99569o = -2680129890138081029L;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.processors.c<Throwable> cVar, org.reactivestreams.w wVar) {
            super(vVar, cVar, wVar);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99300l.cancel();
            this.f99298j.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            i(th);
        }
    }

    public j3(io.reactivex.l<T> lVar, qb.o<? super io.reactivex.l<Throwable>, ? extends org.reactivestreams.u<?>> oVar) {
        super(lVar);
        this.f99568b = oVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        io.reactivex.processors.c<T> cVarH = io.reactivex.processors.h.k(8).h();
        try {
            org.reactivestreams.u<?> uVarApply = this.f99568b.apply(cVarH);
            io.reactivex.internal.functions.b.g(uVarApply, "handler returned a null Publisher");
            org.reactivestreams.u<?> uVar = uVarApply;
            f3.b bVar = new f3.b(this.f98956a);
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