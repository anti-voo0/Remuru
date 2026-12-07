package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;

/* JADX INFO: loaded from: classes5.dex */
public final class ServerChannelRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
    public ServerChannelRecvByteBufAllocator() {
        super(1, true);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator
    public RecvByteBufAllocator.Handle newHandle() {
        return new DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.ServerChannelRecvByteBufAllocator.1
            @Override // com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator.Handle
            public int guess() {
                return 128;
            }
        };
    }
}