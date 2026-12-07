package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.channel.MessageSizeEstimator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.WriteBufferWaterMark;

/* JADX INFO: loaded from: classes5.dex */
public interface DomainSocketChannelConfig extends ChannelConfig {
    DomainSocketReadMode getReadMode();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setAutoClose(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setAutoRead(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setConnectTimeoutMillis(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    DomainSocketChannelConfig setMaxMessagesPerRead(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    DomainSocketChannelConfig setReadMode(DomainSocketReadMode domainSocketReadMode);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    DomainSocketChannelConfig setWriteBufferHighWaterMark(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    DomainSocketChannelConfig setWriteBufferLowWaterMark(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DomainSocketChannelConfig setWriteSpinCount(int i10);
}