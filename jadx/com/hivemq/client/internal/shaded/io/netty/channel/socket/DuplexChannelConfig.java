package com.hivemq.client.internal.shaded.io.netty.channel.socket;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig;
import com.hivemq.client.internal.shaded.io.netty.channel.MessageSizeEstimator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.WriteBufferWaterMark;

/* JADX INFO: loaded from: classes5.dex */
public interface DuplexChannelConfig extends ChannelConfig {
    boolean isAllowHalfClosure();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    DuplexChannelConfig setAllowHalfClosure(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setAutoClose(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setAutoRead(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    DuplexChannelConfig setMaxMessagesPerRead(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    DuplexChannelConfig setWriteSpinCount(int i10);
}