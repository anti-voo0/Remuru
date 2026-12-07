package io.reactivex.observers;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableCompletableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements io.reactivex.f, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.disposables.c> f103404a = new AtomicReference<>();

    protected void a() {
    }

    @Override // io.reactivex.disposables.c
    public final void dispose() {
        io.reactivex.internal.disposables.d.a(this.f103404a);
    }

    @Override // io.reactivex.disposables.c
    public final boolean isDisposed() {
        return this.f103404a.get() == io.reactivex.internal.disposables.d.DISPOSED;
    }

    @Override // io.reactivex.f
    public final void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        io.reactivex.internal.util.i.c(this.f103404a, cVar, getClass());
    }
}