package io.reactivex.internal.observers;

/* JADX INFO: compiled from: BlockingFirstObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends e<T> {
    public f() {
        super(1);
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        if (this.f98665a == null) {
            this.f98666b = th;
        }
        countDown();
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        if (this.f98665a == null) {
            this.f98665a = t10;
            this.f98667c.dispose();
            countDown();
        }
    }
}