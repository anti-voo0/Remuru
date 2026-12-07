package io.reactivex.observers;

import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e<T> implements i0<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f103406a = new AtomicReference<>();

    protected void a() {
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        io.reactivex.internal.disposables.d.a(this.f103406a);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103406a.get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.i0
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.util.i.c(this.f103406a, cVar, getClass());
    }
}