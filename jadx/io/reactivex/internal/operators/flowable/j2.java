package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableNever.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j2 extends io.reactivex.l<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.l<Object> f99567a = new j2();

    private j2() {
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Object> vVar) {
        vVar.onSubscribe(io.reactivex.internal.subscriptions.g.INSTANCE);
    }
}