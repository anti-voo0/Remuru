.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.super Ljava/lang/Object;
.source "ChannelHandlerContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;


# virtual methods
.method public abstract alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
.end method

.method public abstract attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
.end method

.method public abstract fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract hasAttr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract isRemoved()Z
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method
