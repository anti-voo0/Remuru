package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes5.dex */
public final class FailedFuture<V> extends CompleteFuture<V> {
    private final Throwable cause;

    public FailedFuture(EventExecutor eventExecutor, Throwable th) {
        super(eventExecutor);
        this.cause = (Throwable) ObjectUtil.checkNotNull(th, "cause");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Throwable cause() {
        return this.cause;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public V getNow() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean isSuccess() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<V> sync() {
        PlatformDependent.throwException(this.cause);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<V> syncUninterruptibly() {
        PlatformDependent.throwException(this.cause);
        return this;
    }
}