package io.reactivex.internal.subscribers;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: BlockingSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends AtomicReference<w> implements io.reactivex.q<T>, w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f103227b = -4875965440900746268L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f103228c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Queue<Object> f103229a;

    public f(Queue<Object> queue) {
        this.f103229a = queue;
    }

    public boolean a() {
        return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        if (io.reactivex.internal.subscriptions.j.a(this)) {
            this.f103229a.offer(f103228c);
        }
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        this.f103229a.offer(io.reactivex.internal.util.q.COMPLETE);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f103229a.offer(io.reactivex.internal.util.q.g(th));
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        this.f103229a.offer(t10);
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
            this.f103229a.offer(io.reactivex.internal.util.q.q(this));
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        get().request(j10);
    }
}