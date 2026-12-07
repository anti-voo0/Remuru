package io.reactivex.internal.subscribers;

import org.reactivestreams.w;

/* JADX INFO: compiled from: DeferredScalarSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h<T, R> extends io.reactivex.internal.subscriptions.f<R> implements io.reactivex.q<T> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f103238o = 2984505488220891551L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected w f103239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected boolean f103240n;

    public h(org.reactivestreams.v<? super R> vVar) {
        super(vVar);
    }

    @Override // io.reactivex.internal.subscriptions.f, org.reactivestreams.w
    public void cancel() {
        super.cancel();
        this.f103239m.cancel();
    }

    public void onComplete() {
        if (this.f103240n) {
            d(this.f103329c);
        } else {
            this.f103328b.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.f103329c = null;
        this.f103328b.onError(th);
    }

    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.k(this.f103239m, wVar)) {
            this.f103239m = wVar;
            this.f103328b.onSubscribe(this);
            wVar.request(Long.MAX_VALUE);
        }
    }
}