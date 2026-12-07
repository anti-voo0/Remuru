package io.reactivex.internal.subscribers;

import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: SubscriberResourceWrapper.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.q<T>, io.reactivex.disposables.c, w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f103309c = -8612022020200669122L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.v<? super T> f103310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<w> f103311b = new AtomicReference<>();

    public v(org.reactivestreams.v<? super T> vVar) {
        this.f103310a = vVar;
    }

    public void a(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.disposables.d.e(this, cVar);
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        io.reactivex.internal.subscriptions.j.a(this.f103311b);
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103311b.get() == io.reactivex.internal.subscriptions.j.CANCELLED;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        io.reactivex.internal.disposables.d.a(this);
        this.f103310a.onComplete();
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.disposables.d.a(this);
        this.f103310a.onError(th);
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        this.f103310a.onNext(t10);
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.h(this.f103311b, wVar)) {
            this.f103310a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (io.reactivex.internal.subscriptions.j.j(j10)) {
            this.f103311b.get().request(j10);
        }
    }
}