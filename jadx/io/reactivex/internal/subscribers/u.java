package io.reactivex.internal.subscribers;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: StrictSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public class u<T> extends AtomicInteger implements io.reactivex.q<T>, w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f103302g = -4945028590049415624L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.v<? super T> f103303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.internal.util.c f103304b = new io.reactivex.internal.util.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicLong f103305c = new AtomicLong();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<w> f103306d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f103307e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile boolean f103308f;

    public u(org.reactivestreams.v<? super T> vVar) {
        this.f103303a = vVar;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        if (this.f103308f) {
            return;
        }
        io.reactivex.internal.subscriptions.j.a(this.f103306d);
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        this.f103308f = true;
        io.reactivex.internal.util.l.b(this.f103303a, this, this.f103304b);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f103308f = true;
        io.reactivex.internal.util.l.d(this.f103303a, th, this, this.f103304b);
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.util.l.f(this.f103303a, t10, this, this.f103304b);
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103307e.compareAndSet(false, true)) {
            this.f103303a.onSubscribe(this);
            io.reactivex.internal.subscriptions.j.c(this.f103306d, this.f103305c, wVar);
        } else {
            wVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (j10 > 0) {
            io.reactivex.internal.subscriptions.j.b(this.f103306d, this.f103305c, j10);
        } else {
            cancel();
            onError(new IllegalArgumentException(androidx.camera.camera2.internal.u.a("§3.9 violated: positive request amount required but it was ", j10)));
        }
    }
}