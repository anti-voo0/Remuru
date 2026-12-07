.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;
.source "EpollDomainSocketChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EpollDomainUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;)V

    return-void
.end method

.method private epollInReadFd()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isInputShutdown()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollIn0()V

    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 27
    sget v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 29
    invoke-virtual {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 32
    move-result v2

    .line 33
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->edgeTriggered(Z)V

    .line 36
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 38
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->reset(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 45
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInBefore()V

    .line 48
    :cond_1
    :try_start_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 50
    iget-object v3, v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 52
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->recvFd()I

    .line 55
    move-result v3

    .line 56
    invoke-virtual {v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead(I)V

    .line 59
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 62
    move-result v3

    .line 63
    const/4 v4, -0x1

    .line 64
    if-eq v3, v4, :cond_3

    .line 66
    if-eqz v3, :cond_2

    .line 68
    const/4 v3, 0x1

    .line 69
    invoke-virtual {v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->incMessagesRead(I)V

    .line 72
    const/4 v3, 0x0

    .line 73
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 75
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 77
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 80
    move-result v4

    .line 81
    invoke-direct {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;-><init>(I)V

    .line 84
    invoke-interface {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 87
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->continueReading()Z

    .line 90
    move-result v3

    .line 91
    if-nez v3, :cond_1

    .line 93
    goto :goto_0

    .line 94
    :catchall_0
    move-exception v3

    .line 95
    goto :goto_1

    .line 96
    :cond_2
    :goto_0
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->readComplete()V

    .line 99
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 105
    return-void

    .line 106
    :cond_3
    :try_start_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 116
    return-void

    .line 117
    :goto_1
    :try_start_2
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->readComplete()V

    .line 120
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 123
    invoke-interface {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 126
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 129
    return-void

    .line 130
    :catchall_1
    move-exception v1

    .line 131
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 134
    throw v1
.end method


# virtual methods
.method epollInReady()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;->$SwitchMap$io$netty$channel$unix$DomainSocketReadMode:[I

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;

    .line 5
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;->getReadMode()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result v1

    .line 17
    aget v0, v0, v1

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_1

    .line 22
    const/4 v1, 0x2

    .line 23
    if-ne v0, v1, :cond_0

    .line 25
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$EpollDomainUnsafe;->epollInReadFd()V

    .line 28
    return-void

    .line 29
    :cond_0
    new-instance v0, Ljava/lang/Error;

    .line 31
    invoke-direct {v0}, Ljava/lang/Error;-><init>()V

    .line 34
    throw v0

    .line 35
    :cond_1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->epollInReady()V

    .line 38
    return-void
.end method
