package com.hivemq.client.internal.shaded.io.netty.channel.socket;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.MessageSizeEstimator;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.WriteBufferWaterMark;

/* JADX INFO: loaded from: classes5.dex */
public interface SocketChannelConfig extends DuplexChannelConfig {
    int getReceiveBufferSize();

    int getSendBufferSize();

    int getSoLinger();

    int getTrafficClass();

    boolean isKeepAlive();

    boolean isReuseAddress();

    boolean isTcpNoDelay();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setAllocator(ByteBufAllocator byteBufAllocator);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig
    SocketChannelConfig setAllowHalfClosure(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setAutoClose(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setAutoRead(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setConnectTimeoutMillis(int i10);

    SocketChannelConfig setKeepAlive(boolean z10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    @Deprecated
    SocketChannelConfig setMaxMessagesPerRead(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setMessageSizeEstimator(MessageSizeEstimator messageSizeEstimator);

    SocketChannelConfig setPerformancePreferences(int i10, int i11, int i12);

    SocketChannelConfig setReceiveBufferSize(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator recvByteBufAllocator);

    SocketChannelConfig setReuseAddress(boolean z10);

    SocketChannelConfig setSendBufferSize(int i10);

    SocketChannelConfig setSoLinger(int i10);

    SocketChannelConfig setTcpNoDelay(boolean z10);

    SocketChannelConfig setTrafficClass(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark writeBufferWaterMark);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannelConfig, com.hivemq.client.internal.shaded.io.netty.channel.ChannelConfig
    SocketChannelConfig setWriteSpinCount(int i10);
}