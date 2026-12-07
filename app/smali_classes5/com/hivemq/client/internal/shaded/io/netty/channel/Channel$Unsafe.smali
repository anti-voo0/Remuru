.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;
.super Ljava/lang/Object;
.source "Channel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Unsafe"
.end annotation


# virtual methods
.method public abstract beginRead()V
.end method

.method public abstract bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract closeForcibly()V
.end method

.method public abstract connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract flush()V
.end method

.method public abstract localAddress()Ljava/net/SocketAddress;
.end method

.method public abstract outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;
.end method

.method public abstract recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
.end method

.method public abstract register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method

.method public abstract remoteAddress()Ljava/net/SocketAddress;
.end method

.method public abstract voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
.end method
