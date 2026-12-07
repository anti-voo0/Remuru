package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: AsyncSubscription.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends AtomicLong implements w, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f103313c = 7028635084060361255L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<w> f103314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f103315b;

    public b() {
        this.f103315b = new AtomicReference<>();
        this.f103314a = new AtomicReference<>();
    }

    public boolean a(io.reactivex.disposables.c cVar) {
        return io.reactivex.internal.disposables.d.c(this.f103315b, cVar);
    }

    public boolean b(io.reactivex.disposables.c cVar) {
        return io.reactivex.internal.disposables.d.e(this.f103315b, cVar);
    }

    public void c(w wVar) {
        j.c(this.f103314a, this, wVar);
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        j.a(this.f103314a);
        io.reactivex.internal.disposables.d.a(this.f103315b);
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103314a.get() == j.CANCELLED;
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        j.b(this.f103314a, this, j10);
    }

    public b(io.reactivex.disposables.c cVar) {
        this();
        this.f103315b.lazySet(cVar);
    }
}