package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FutureDisposable.java */
/* JADX INFO: loaded from: classes7.dex */
final class e extends AtomicReference<Future<?>> implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f98589b = 6545242830671168775L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f98590a;

    e(Future<?> future, boolean z10) {
        super(future);
        this.f98590a = z10;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.f98590a);
        }
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        Future<?> future = get();
        return future == null || future.isDone();
    }
}