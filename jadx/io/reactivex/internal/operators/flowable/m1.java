package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m1<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99734a;

    public m1(org.reactivestreams.u<? extends T> uVar) {
        this.f99734a = uVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f99734a.subscribe(vVar);
    }
}