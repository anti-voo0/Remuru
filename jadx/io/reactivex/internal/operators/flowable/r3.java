package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableSerialized.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r3<T> extends a<T, T> {
    public r3(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new io.reactivex.subscribers.e(vVar, false));
    }
}