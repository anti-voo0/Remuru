package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;

/* JADX INFO: loaded from: classes5.dex */
public interface ChannelFuture extends Future<Void> {
    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> await() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> awaitUninterruptibly();

    Channel channel();

    boolean isVoid();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> sync() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> syncUninterruptibly();
}