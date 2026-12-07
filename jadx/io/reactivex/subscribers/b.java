package io.reactivex.subscribers;

import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.i;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: DisposableSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<T> implements q<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<w> f103690a = new AtomicReference<>();

    protected final void a() {
        dispose();
    }

    protected void b() {
        this.f103690a.get().request(Long.MAX_VALUE);
    }

    protected final void c(long j10) {
        this.f103690a.get().request(j10);
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        j.a(this.f103690a);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103690a.get() == j.CANCELLED;
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (i.d(this.f103690a, wVar, getClass())) {
            b();
        }
    }
}