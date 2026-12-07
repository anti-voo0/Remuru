.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
.source "AbstractEpollChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x404
    name = "AbstractEpollUnsafe"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

.field private final epollInReadyRunnable:Ljava/lang/Runnable;

.field maybeMoreDataToRead:Z

.field readPending:Z

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    .line 6
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$1;

    .line 8
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;)V

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInReadyRunnable:Ljava/lang/Runnable;

    .line 13
    return-void
.end method

.method private clearEpollRdHup()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLRDHUP:I

    .line 5
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearFlag(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception v0

    .line 10
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 12
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 26
    return-void
.end method

.method private doFinishConnect()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->finishConnect()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 13
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 15
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearFlag(I)V

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 20
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Ljava/net/SocketAddress;

    .line 23
    move-result-object v0

    .line 24
    instance-of v0, v0, Ljava/net/InetSocketAddress;

    .line 26
    if-eqz v0, :cond_0

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 30
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Ljava/net/SocketAddress;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/net/InetSocketAddress;

    .line 36
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 38
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 40
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->remoteAddress()Ljava/net/InetSocketAddress;

    .line 43
    move-result-object v2

    .line 44
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelUtil;->computeRemoteAddr(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;

    .line 47
    move-result-object v1

    .line 48
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$402(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;

    .line 51
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;

    .line 57
    const/4 v0, 0x1

    .line 58
    return v0

    .line 59
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 61
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 63
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->setFlag(I)V

    .line 66
    const/4 v0, 0x0

    .line 67
    return v0
.end method

.method private finishConnect()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 5
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    .line 8
    move-result v2

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->doFinishConnect()Z

    .line 12
    move-result v3

    .line 13
    if-nez v3, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 18
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 21
    move-result-object v3

    .line 22
    invoke-direct {p0, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 27
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 35
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 44
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception v2

    .line 49
    :try_start_1
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 51
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 54
    move-result-object v3

    .line 55
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 57
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Ljava/net/SocketAddress;

    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {p0, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->annotateConnectException(Ljava/lang/Throwable;Ljava/net/SocketAddress;)Ljava/lang/Throwable;

    .line 64
    move-result-object v2

    .line 65
    invoke-direct {p0, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 68
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 70
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 73
    move-result-object v2

    .line 74
    if-eqz v2, :cond_2

    .line 76
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 78
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 81
    move-result-object v2

    .line 82
    invoke-interface {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 85
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 87
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 90
    return-void

    .line 91
    :catchall_1
    move-exception v2

    .line 92
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 94
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 97
    move-result-object v3

    .line 98
    if-eqz v3, :cond_3

    .line 100
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 102
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 109
    :cond_3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 111
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 114
    throw v2
.end method

.method private fireEventAndClose(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 17
    return-void
.end method

.method private fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    return-void

    .line 6
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    return-void
.end method

.method private fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    .locals 2

    .prologue
    if-nez p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    move-result v0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->trySuccess()Z

    move-result p1

    if-nez p2, :cond_1

    if-eqz v0, :cond_1

    .line 4
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p2

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    :cond_1
    if-nez p1, :cond_2

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method protected final clearEpollIn0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 6
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 8
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearFlag(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-void

    .line 12
    :catch_0
    move-exception v0

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 15
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 24
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 30
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 41
    return-void
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 5

    .prologue
    .line 1
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 7
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->ensureOpen(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 16
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_3

    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 24
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 30
    invoke-virtual {v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 36
    invoke-direct {p0, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 44
    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 47
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 49
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;

    .line 52
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 54
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getConnectTimeoutMillis()I

    .line 61
    move-result p2

    .line 62
    if-lez p2, :cond_2

    .line 64
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 66
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 69
    move-result-object v1

    .line 70
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$2;

    .line 72
    invoke-direct {v2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;Ljava/net/SocketAddress;)V

    .line 75
    int-to-long v3, p2

    .line 76
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 78
    invoke-interface {v1, v2, v3, v4, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 81
    move-result-object p2

    .line 82
    invoke-static {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$302(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 85
    :cond_2
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;

    .line 87
    invoke-direct {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;)V

    .line 90
    invoke-interface {p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 93
    return-void

    .line 94
    :cond_3
    new-instance p2, Ljava/nio/channels/ConnectionPendingException;

    .line 96
    invoke-direct {p2}, Ljava/nio/channels/ConnectionPendingException;-><init>()V

    .line 99
    throw p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    .line 103
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->annotateConnectException(Ljava/lang/Throwable;Ljava/net/SocketAddress;)Ljava/lang/Throwable;

    .line 106
    move-result-object p1

    .line 107
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 110
    :cond_4
    :goto_1
    return-void
.end method

.method final epollInBefore()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->maybeMoreDataToRead:Z

    .line 4
    return-void
.end method

.method final epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->maybeMoreDataToRead()Z

    .line 6
    move-result v0

    .line 7
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->maybeMoreDataToRead:Z

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isReceivedRdHup()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 17
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->maybeMoreDataToRead:Z

    .line 23
    if-eqz v1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-nez v0, :cond_1

    .line 28
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 34
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 36
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearEpollIn()V

    .line 39
    :cond_1
    return-void

    .line 40
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->executeEpollInReadyRunnable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 43
    return-void
.end method

.method abstract epollInReady()V
.end method

.method final epollOutReady()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->finishConnect()V

    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 15
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isOutputShutdown()Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush0()V

    .line 26
    :cond_1
    return-void
.end method

.method final epollRdHupReady()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->receivedRdHup()V

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInReady()V

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->shutdownInput(Z)V

    .line 24
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollRdHup()V

    .line 27
    return-void
.end method

.method final executeEpollInReadyRunnable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->epollInReadyRunnablePending:Z

    .line 5
    if-nez v1, :cond_1

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isActive()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 15
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->shouldBreakEpollInReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->epollInReadyRunnablePending:Z

    .line 27
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInReadyRunnable:Ljava/lang/Runnable;

    .line 33
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method protected final flush0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 5
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush0()V

    .line 14
    :cond_0
    return-void
.end method

.method newEpollHandle(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 3
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)V

    .line 6
    return-object v0
.end method

.method public bridge synthetic recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    move-result-object v0

    return-object v0
.end method

.method public recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    if-nez v0, :cond_0

    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->newEpollHandle(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->allocHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    return-object v0
.end method

.method shutdownInput(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isInputShutdown()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    :try_start_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 26
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->shutdown(ZZ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/nio/channels/NotYetConnectedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    :catch_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollIn0()V

    .line 35
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 37
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 40
    move-result-object p1

    .line 41
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;

    .line 43
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 46
    goto :goto_0

    .line 47
    :catch_1
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;

    .line 49
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->fireEventAndClose(Ljava/lang/Object;)V

    .line 52
    return-void

    .line 53
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 60
    return-void

    .line 61
    :cond_1
    if-nez p1, :cond_2

    .line 63
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 65
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->inputClosedSeenErrorOnRead:Z

    .line 67
    if-nez v0, :cond_2

    .line 69
    iput-boolean v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->inputClosedSeenErrorOnRead:Z

    .line 71
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 74
    move-result-object p1

    .line 75
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownReadComplete;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownReadComplete;

    .line 77
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 80
    :cond_2
    :goto_0
    return-void
.end method
