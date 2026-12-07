package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.d4;

/* JADX INFO: compiled from: FlowableTakePublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h4<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f99494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99495b;

    public h4(org.reactivestreams.u<T> uVar, long j10) {
        this.f99494a = uVar;
        this.f99495b = j10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f99494a.subscribe(new d4.a(vVar, this.f99495b));
    }
}