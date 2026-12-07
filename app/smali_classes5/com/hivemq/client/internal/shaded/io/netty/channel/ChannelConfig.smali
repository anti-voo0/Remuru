.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.super Ljava/lang/Object;
.source "ChannelConfig.java"


# virtual methods
.method public abstract getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
.end method

.method public abstract getConnectTimeoutMillis()I
.end method

.method public abstract getMaxMessagesPerRead()I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract getMessageSizeEstimator()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;
.end method

.method public abstract getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract getOptions()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getRecvByteBufAllocator()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;",
            ">()TT;"
        }
    .end annotation
.end method

.method public abstract getWriteBufferHighWaterMark()I
.end method

.method public abstract getWriteBufferLowWaterMark()I
.end method

.method public abstract getWriteBufferWaterMark()Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;
.end method

.method public abstract getWriteSpinCount()I
.end method

.method public abstract isAutoClose()Z
.end method

.method public abstract isAutoRead()Z
.end method

.method public abstract setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;TT;)Z"
        }
    .end annotation
.end method

.method public abstract setOptions(Ljava/util/Map;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;*>;)Z"
        }
    .end annotation
.end method

.method public abstract setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method
