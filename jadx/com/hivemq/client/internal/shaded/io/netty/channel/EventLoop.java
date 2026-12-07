package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.concurrent.OrderedEventExecutor;

/* JADX INFO: loaded from: classes5.dex */
public interface EventLoop extends OrderedEventExecutor, EventLoopGroup {
    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor
    EventLoopGroup parent();
}