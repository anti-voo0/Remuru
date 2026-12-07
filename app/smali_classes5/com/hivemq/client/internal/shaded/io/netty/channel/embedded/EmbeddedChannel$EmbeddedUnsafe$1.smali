.class Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;
.super Ljava/lang/Object;
.source "EmbeddedChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public beginRead()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->beginRead()V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public closeForcibly()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeForcibly()V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public flush()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush()V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->localAddress()Ljava/net/SocketAddress;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method

.method public remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->remoteAddress()Ljava/net/SocketAddress;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;->runPendingTasks()V

    .line 13
    return-void
.end method
