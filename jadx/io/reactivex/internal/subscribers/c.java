package io.reactivex.internal.subscribers;

import java.util.concurrent.CountDownLatch;
import org.reactivestreams.w;

/* JADX INFO: compiled from: BlockingBaseSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c<T> extends CountDownLatch implements io.reactivex.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f103223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    w f103225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f103226d;

    public c() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e10) {
                w wVar = this.f103225c;
                this.f103225c = io.reactivex.internal.subscriptions.j.CANCELLED;
                if (wVar != null) {
                    wVar.cancel();
                }
                throw io.reactivex.internal.util.k.f(e10);
            }
        }
        Throwable th = this.f103224b;
        if (th == null) {
            return this.f103223a;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    @Override // org.reactivestreams.v
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.k(this.f103225c, wVar)) {
            this.f103225c = wVar;
            if (this.f103226d) {
                return;
            }
            wVar.request(Long.MAX_VALUE);
            if (this.f103226d) {
                this.f103225c = io.reactivex.internal.subscriptions.j.CANCELLED;
                wVar.cancel();
            }
        }
    }
}