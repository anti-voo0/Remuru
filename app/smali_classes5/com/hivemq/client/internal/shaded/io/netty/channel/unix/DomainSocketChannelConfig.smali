.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.super Ljava/lang/Object;
.source "DomainSocketChannelConfig.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;


# virtual methods
.method public abstract getReadMode()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;
.end method

.method public abstract setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setReadMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method

.method public abstract setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketChannelConfig;
.end method
