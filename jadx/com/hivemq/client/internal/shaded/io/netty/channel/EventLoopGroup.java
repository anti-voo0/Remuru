package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutorGroup;

/* JADX INFO: loaded from: classes5.dex */
public interface EventLoopGroup extends EventExecutorGroup {
    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutorGroup
    EventLoop next();

    ChannelFuture register(Channel channel);

    @Deprecated
    ChannelFuture register(Channel channel, ChannelPromise channelPromise);

    ChannelFuture register(ChannelPromise channelPromise);
}