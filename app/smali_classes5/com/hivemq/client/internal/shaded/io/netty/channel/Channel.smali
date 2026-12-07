.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.super Ljava/lang/Object;
.source "Channel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;",
        "Ljava/lang/Comparable<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
.end method

.method public abstract bytesBeforeUnwritable()J
.end method

.method public abstract bytesBeforeWritable()J
.end method

.method public abstract closeFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
.end method

.method public abstract eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
.end method

.method public abstract flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract id()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;
.end method

.method public abstract isActive()Z
.end method

.method public abstract isOpen()Z
.end method

.method public abstract isRegistered()Z
.end method

.method public abstract isWritable()Z
.end method

.method public abstract localAddress()Ljava/net/SocketAddress;
.end method

.method public abstract metadata()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;
.end method

.method public abstract parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
.end method

.method public abstract read()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract remoteAddress()Ljava/net/SocketAddress;
.end method

.method public abstract unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;
.end method
