package io.reactivex.internal.observers;

/* JADX INFO: compiled from: SubscriberCompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T> implements io.reactivex.f, org.reactivestreams.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.v<? super T> f98660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    io.reactivex.disposables.c f98661b;

    public a0(org.reactivestreams.v<? super T> vVar) {
        this.f98660a = vVar;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        this.f98661b.dispose();
    }

    @Override // io.reactivex.f
    public void onComplete() {
        this.f98660a.onComplete();
    }

    @Override // io.reactivex.f
    public void onError(Throwable th) {
        this.f98660a.onError(th);
    }

    @Override // io.reactivex.f
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f98661b, cVar)) {
            this.f98661b = cVar;
            this.f98660a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
    }
}