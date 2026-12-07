package io.reactivex.internal.observers;

/* JADX INFO: compiled from: BlockingLastObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends e<T> {
    public g() {
        super(1);
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        this.f98665a = null;
        this.f98666b = th;
        countDown();
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        this.f98665a = t10;
    }
}