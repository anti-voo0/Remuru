package com.hivemq.client.internal.rx;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import io.reactivex.disposables.c;
import io.reactivex.f;

/* JADX INFO: loaded from: classes5.dex */
public class CompletableFlow implements c {
    private volatile boolean disposed;

    @NotNull
    private final f observer;

    public CompletableFlow(@NotNull f fVar) {
        this.observer = fVar;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.disposed = true;
    }

    public boolean isCancelled() {
        return isDisposed();
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.disposed;
    }

    public void onComplete() {
        this.observer.onComplete();
    }

    public void onError(@NotNull Throwable th) {
        this.observer.onError(th);
    }
}