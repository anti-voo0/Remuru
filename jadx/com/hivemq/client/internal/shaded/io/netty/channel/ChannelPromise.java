package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise;

/* JADX INFO: loaded from: classes5.dex */
public interface ChannelPromise extends ChannelFuture, Promise<Void> {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> await() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> awaitUninterruptibly();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    Channel channel();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr);

    ChannelPromise setFailure(Throwable th);

    ChannelPromise setSuccess();

    ChannelPromise setSuccess(Void r12);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> sync() throws InterruptedException;

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    Future<Void> syncUninterruptibly();

    boolean trySuccess();

    ChannelPromise unvoid();
}