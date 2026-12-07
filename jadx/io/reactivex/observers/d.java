package io.reactivex.observers;

import io.reactivex.v;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableMaybeObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d<T> implements v<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f103405a = new AtomicReference<>();

    protected void a() {
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        io.reactivex.internal.disposables.d.a(this.f103405a);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103405a.get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.v
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.util.i.c(this.f103405a, cVar, getClass());
    }
}