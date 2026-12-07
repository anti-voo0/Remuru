.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.super Ljava/lang/Object;
.source "ChannelPipeline.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;",
        "Ljava/lang/Iterable<",
        "Ljava/util/Map$Entry<",
        "Ljava/lang/String;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
        ">;>;"
    }
.end annotation


# virtual methods
.method public abstract addAfter(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addAfter(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addBefore(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public varargs abstract addFirst(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addFirst(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public varargs abstract addFirst([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public varargs abstract addLast(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public varargs abstract addLast([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract context(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract context(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;"
        }
    .end annotation
.end method

.method public abstract context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract first()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract firstContext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract get(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract get(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract last()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract lastContext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
.end method

.method public abstract names()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract remove(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract removeFirst()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract removeLast()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract replace(Ljava/lang/Class;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract replace(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
.end method

.method public abstract replace(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract toMap()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ">;"
        }
    .end annotation
.end method
