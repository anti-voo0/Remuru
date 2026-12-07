.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.super Ljava/lang/Object;
.source "SocketChannelConfig.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;


# virtual methods
.method public abstract getReceiveBufferSize()I
.end method

.method public abstract getSendBufferSize()I
.end method

.method public abstract getSoLinger()I
.end method

.method public abstract getTrafficClass()I
.end method

.method public abstract isKeepAlive()Z
.end method

.method public abstract isReuseAddress()Z
.end method

.method public abstract isTcpNoDelay()Z
.end method

.method public abstract setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setSoLinger(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setTrafficClass(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method

.method public abstract setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
.end method
