package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.AbstractFuture;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class VoidChannelPromise extends AbstractFuture<Void> implements ChannelPromise {
    private final Channel channel;
    private final ChannelFutureListener fireExceptionListener;

    public VoidChannelPromise(Channel channel, boolean z10) {
        ObjectUtil.checkNotNull(channel, "channel");
        this.channel = channel;
        if (z10) {
            this.fireExceptionListener = new ChannelFutureListener() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.VoidChannelPromise.1
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(ChannelFuture channelFuture) throws Exception {
                    Throwable thCause = channelFuture.cause();
                    if (thCause != null) {
                        VoidChannelPromise.this.fireException0(thCause);
                    }
                }
            };
        } else {
            this.fireExceptionListener = null;
        }
    }

    private static void fail() {
        throw new IllegalStateException("void future");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireException0(Throwable th) {
        if (this.fireExceptionListener == null || !this.channel.isRegistered()) {
            return;
        }
        this.channel.pipeline().fireExceptionCaught(th);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Throwable cause() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise, com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public Channel channel() {
        return this.channel;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Void getNow() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean isCancellable() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean isSuccess() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture
    public boolean isVoid() {
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public VoidChannelPromise setSuccess() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise
    public boolean setUncancellable() {
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise
    public boolean tryFailure(Throwable th) {
        fireException0(th);
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public boolean trySuccess() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public ChannelPromise unvoid() {
        DefaultChannelPromise defaultChannelPromise = new DefaultChannelPromise(this.channel);
        ChannelFutureListener channelFutureListener = this.fireExceptionListener;
        if (channelFutureListener != null) {
            defaultChannelPromise.addListener((GenericFutureListener<? extends Future<? super Void>>) channelFutureListener);
        }
        return defaultChannelPromise;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise, com.hivemq.client.internal.shaded.io.netty.util.concurrent.ProgressivePromise
    public VoidChannelPromise setSuccess(Void r12) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise
    public boolean trySuccess(Void r12) {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Promise, com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise
    public VoidChannelPromise setFailure(Throwable th) {
        fireException0(th);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        fail();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        fail();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> await() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> awaitUninterruptibly() {
        fail();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> sync() {
        fail();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Future<Void> syncUninterruptibly() {
        fail();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean awaitUninterruptibly(long j10, TimeUnit timeUnit) {
        fail();
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean await(long j10, TimeUnit timeUnit) {
        fail();
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean awaitUninterruptibly(long j10) {
        fail();
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean await(long j10) {
        fail();
        return false;
    }
}