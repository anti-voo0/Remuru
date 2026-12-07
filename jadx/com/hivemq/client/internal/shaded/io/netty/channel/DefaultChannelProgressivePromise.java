package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFlushPromiseNotifier;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultChannelProgressivePromise extends DefaultProgressivePromise<Void> implements ChannelProgressivePromise, ChannelFlushPromiseNotifier.FlushCheckpoint {
    private final Channel channel;
    private long checkpoint;

    public DefaultChannelProgressivePromise(Channel channel) {
        this.channel = channel;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public Channel channel() {
        return this.channel;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise
    protected void checkDeadLock() {
        if (channel().isRegistered()) {
            super.checkDeadLock();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise
    protected EventExecutor executor() {
        EventExecutor eventExecutorExecutor = super.executor();
        return eventExecutorExecutor == null ? channel().eventLoop() : eventExecutorExecutor;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFlushPromiseNotifier.FlushCheckpoint
    public long flushCheckpoint() {
        return this.checkpoint;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public boolean isVoid() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFlushPromiseNotifier.FlushCheckpoint
    public ChannelProgressivePromise promise() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public boolean trySuccess() {
        return trySuccess(null);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public ChannelProgressivePromise unvoid() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFlushPromiseNotifier.FlushCheckpoint
    public void flushCheckpoint(long j10) {
        this.checkpoint = j10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.ProgressivePromise
    public ChannelProgressivePromise setProgress(long j10, long j11) {
        super.setProgress(j10, j11);
        return this;
    }

    public DefaultChannelProgressivePromise(Channel channel, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.channel = channel;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise, com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public ChannelProgressivePromise setFailure(Throwable th) {
        super.setFailure(th);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public ChannelProgressivePromise setSuccess() {
        return setSuccess((Void) null);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.ProgressivePromise
    public ChannelProgressivePromise setSuccess(Void r12) {
        super.setSuccess(r12);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> await() throws InterruptedException {
        super.await();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> awaitUninterruptibly() {
        super.awaitUninterruptibly();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> sync() throws InterruptedException {
        super.sync();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultProgressivePromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.DefaultPromise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> syncUninterruptibly() {
        super.syncUninterruptibly();
        return this;
    }
}