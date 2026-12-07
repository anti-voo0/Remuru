package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes5.dex */
abstract class CompleteChannelFuture extends CompleteFuture<Void> implements ChannelFuture {
    private final Channel channel;

    protected CompleteChannelFuture(Channel channel, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.channel = (Channel) ObjectUtil.checkNotNull(channel, "channel");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> await() throws InterruptedException {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> awaitUninterruptibly() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public Channel channel() {
        return this.channel;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture
    protected EventExecutor executor() {
        EventExecutor eventExecutorExecutor = super.executor();
        return eventExecutorExecutor == null ? channel().eventLoop() : eventExecutorExecutor;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Void getNow() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public boolean isVoid() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> sync() throws InterruptedException {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> syncUninterruptibly() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.CompleteFuture, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }
}