package io.reactivex.internal.subscribers;

/* JADX INFO: compiled from: BlockingFirstSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends c<T> {
    public d() {
        super(1);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103223a == null) {
            this.f103224b = th;
        } else {
            io.reactivex.plugins.a.Y(th);
        }
        countDown();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103223a == null) {
            this.f103223a = t10;
            this.f103225c.cancel();
            countDown();
        }
    }
}