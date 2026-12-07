package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x0 extends io.reactivex.l<Object> implements rb.m<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.l<Object> f100466a = new x0();

    private x0() {
    }

    @Override // rb.m, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super Object> vVar) {
        io.reactivex.internal.subscriptions.g.a(vVar);
    }
}