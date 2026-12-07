.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
.source "AbstractEpollServerChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "EpollServerSocketUnsafe"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final acceptedAddress:[B

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 6
    const/16 p1, 0x1a

    .line 8
    new-array p1, p1, [B

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->acceptedAddress:[B

    .line 12
    return-void
.end method


# virtual methods
.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    return-void
.end method

.method epollInReady()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 9
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->shouldBreakEpollInReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollIn0()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 25
    sget v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 27
    invoke-virtual {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 30
    move-result v2

    .line 31
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->edgeTriggered(Z)V

    .line 34
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 36
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->reset(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->attemptedBytesRead(I)V

    .line 47
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInBefore()V

    .line 50
    :cond_1
    :try_start_0
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 52
    iget-object v4, v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 54
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->acceptedAddress:[B

    .line 56
    invoke-virtual {v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->accept([B)I

    .line 59
    move-result v4

    .line 60
    invoke-virtual {v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead(I)V

    .line 63
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 66
    move-result v4

    .line 67
    const/4 v5, -0x1

    .line 68
    if-ne v4, v5, :cond_2

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-virtual {v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->incMessagesRead(I)V

    .line 74
    const/4 v4, 0x0

    .line 75
    iput-boolean v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 77
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;

    .line 79
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 82
    move-result v6

    .line 83
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel$EpollServerSocketUnsafe;->acceptedAddress:[B

    .line 85
    aget-byte v4, v7, v4

    .line 87
    invoke-virtual {v5, v6, v7, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollServerChannel;->newChildChannel(I[BII)Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 90
    move-result-object v4

    .line 91
    invoke-interface {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 94
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->continueReading()Z

    .line 97
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    if-nez v4, :cond_1

    .line 100
    :goto_0
    const/4 v3, 0x0

    .line 101
    goto :goto_1

    .line 102
    :catchall_0
    move-exception v3

    .line 103
    :goto_1
    :try_start_1
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->readComplete()V

    .line 106
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 109
    if-eqz v3, :cond_3

    .line 111
    invoke-interface {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    goto :goto_2

    .line 115
    :catchall_1
    move-exception v1

    .line 116
    goto :goto_3

    .line 117
    :cond_3
    :goto_2
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 120
    return-void

    .line 121
    :goto_3
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 124
    throw v1
.end method
