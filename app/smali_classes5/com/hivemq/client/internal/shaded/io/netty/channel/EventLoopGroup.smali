.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;
.super Ljava/lang/Object;
.source "EventLoopGroup.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;


# virtual methods
.method public abstract next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
.end method

.method public abstract register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract register(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method
