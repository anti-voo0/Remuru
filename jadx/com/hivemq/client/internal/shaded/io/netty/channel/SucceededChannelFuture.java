package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;

/* JADX INFO: loaded from: classes5.dex */
final class SucceededChannelFuture extends CompleteChannelFuture {
    SucceededChannelFuture(Channel channel, EventExecutor eventExecutor) {
        super(channel, eventExecutor);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public Throwable cause() {
        return null;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future
    public boolean isSuccess() {
        return true;
    }
}