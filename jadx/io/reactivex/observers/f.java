package io.reactivex.observers;

import io.reactivex.n0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableSingleObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f<T> implements n0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f103407a = new AtomicReference<>();

    protected void a() {
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        io.reactivex.internal.disposables.d.a(this.f103407a);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103407a.get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.n0
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.util.i.c(this.f103407a, cVar, getClass());
    }
}