package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.c2;

/* JADX INFO: compiled from: FlowableMapPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e2<T, U> extends io.reactivex.l<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f99245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends U> f99246b;

    public e2(org.reactivestreams.u<T> uVar, qb.o<? super T, ? extends U> oVar) {
        this.f99245a = uVar;
        this.f99246b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        this.f99245a.subscribe(new c2.b(vVar, this.f99246b));
    }
}