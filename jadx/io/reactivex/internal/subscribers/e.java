package io.reactivex.internal.subscribers;

/* JADX INFO: compiled from: BlockingLastSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends c<T> {
    public e() {
        super(1);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f103223a = null;
        this.f103224b = th;
        countDown();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        this.f103223a = t10;
    }
}