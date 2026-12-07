package com.hivemq.client.internal.shaded.io.netty.util.concurrent;

/* JADX INFO: loaded from: classes5.dex */
public interface ProgressiveFuture<V> extends Future<V> {
    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> addListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> addListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> await() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> awaitUninterruptibly();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> removeListener(GenericFutureListener<? extends Future<? super V>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... genericFutureListenerArr);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> sync() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    ProgressiveFuture<V> syncUninterruptibly();
}