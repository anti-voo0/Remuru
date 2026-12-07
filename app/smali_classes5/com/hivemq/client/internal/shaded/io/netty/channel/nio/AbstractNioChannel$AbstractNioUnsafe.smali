.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
.source "AbstractNioChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x404
    name = "AbstractNioUnsafe"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    .line 6
    return-void
.end method

.method private fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    return-void
.end method

.method private fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    .locals 1

    .prologue
    if-nez p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    move-result v0

    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->trySuccess()Z

    move-result p1

    if-nez p2, :cond_1

    if-eqz v0, :cond_1

    .line 3
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p2

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    :cond_1
    if-nez p1, :cond_2

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    :cond_2
    :goto_0
    return-void
.end method

.method private isFlushPending()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->selectionKey()Ljava/nio/channels/SelectionKey;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 16
    move-result v0

    .line 17
    and-int/lit8 v0, v0, 0x4

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return v0
.end method


# virtual methods
.method public final ch()Ljava/nio/channels/SelectableChannel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->javaChannel()Ljava/nio/channels/SelectableChannel;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 16
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_3

    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 24
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 30
    invoke-virtual {v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z

    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 36
    invoke-direct {p0, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p2

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 44
    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 47
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 49
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$302(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;

    .line 52
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 54
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 57
    move-result-object p2

    .line 58
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getConnectTimeoutMillis()I

    .line 61
    move-result p2

    .line 62
    if-lez p2, :cond_2

    .line 64
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 66
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

    .line 69
    move-result-object v1

    .line 70
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe$1;

    .line 72
    invoke-direct {v2, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;Ljava/net/SocketAddress;)V

    .line 75
    int-to-long v3, p2

    .line 76
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 78
    invoke-virtual {v1, v2, v3, v4, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 81
    move-result-object p2

    .line 82
    invoke-static {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$402(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 85
    :cond_2
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe$2;

    .line 87
    invoke-direct {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;)V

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
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->annotateConnectException(Ljava/lang/Throwable;Ljava/net/SocketAddress;)Ljava/lang/Throwable;

    .line 103
    move-result-object p1

    .line 104
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 107
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    .line 110
    :cond_4
    :goto_1
    return-void
.end method

.method public final finishConnect()V
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 5
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 8
    move-result v2

    .line 9
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 11
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->doFinishConnect()V

    .line 14
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 16
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 19
    move-result-object v3

    .line 20
    invoke-direct {p0, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 25
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 31
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 33
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 40
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 42
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v2

    .line 47
    :try_start_1
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 49
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 52
    move-result-object v3

    .line 53
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 55
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Ljava/net/SocketAddress;

    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {p0, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->annotateConnectException(Ljava/lang/Throwable;Ljava/net/SocketAddress;)Ljava/lang/Throwable;

    .line 62
    move-result-object v2

    .line 63
    invoke-direct {p0, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->fulfillConnectPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 68
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_1

    .line 74
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 76
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 79
    move-result-object v2

    .line 80
    invoke-interface {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 83
    :cond_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 85
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 88
    return-void

    .line 89
    :catchall_1
    move-exception v2

    .line 90
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 92
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 95
    move-result-object v3

    .line 96
    if-eqz v3, :cond_2

    .line 98
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 100
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 103
    move-result-object v3

    .line 104
    invoke-interface {v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 107
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 109
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 112
    throw v2
.end method

.method protected final flush0()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->isFlushPending()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush0()V

    .line 10
    :cond_0
    return-void
.end method

.method public final forceFlush()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush0()V

    .line 4
    return-void
.end method

.method protected final removeReadOp()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->selectionKey()Ljava/nio/channels/SelectionKey;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 20
    iget v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readInterestOp:I

    .line 22
    and-int v3, v1, v2

    .line 24
    if-eqz v3, :cond_1

    .line 26
    not-int v2, v2

    .line 27
    and-int/2addr v1, v2

    .line 28
    invoke-virtual {v0, v1}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 31
    :cond_1
    :goto_0
    return-void
.end method
