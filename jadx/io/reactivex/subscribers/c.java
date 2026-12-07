package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.i;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ResourceSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c<T> implements q<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<w> f103691a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.reactivex.internal.disposables.f f103692b = new io.reactivex.internal.disposables.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f103693c = new AtomicLong();

    public final void a(io.reactivex.disposables.c cVar) {
        io.reactivex.internal.functions.b.g(cVar, "resource is null");
        this.f103692b.c(cVar);
    }

    protected void b() {
        c(Long.MAX_VALUE);
    }

    protected final void c(long j10) {
        j.b(this.f103691a, this.f103693c, j10);
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        if (j.a(this.f103691a)) {
            this.f103692b.dispose();
        }
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103691a.get() == j.CANCELLED;
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (i.d(this.f103691a, wVar, getClass())) {
            long andSet = this.f103693c.getAndSet(0L);
            if (andSet != 0) {
                wVar.request(andSet);
            }
            b();
        }
    }
}