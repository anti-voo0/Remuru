.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;
.source "EpollSocketChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EpollSocketChannelUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V

    return-void
.end method


# virtual methods
.method protected prepareToClose()Ljava/util/concurrent/Executor;
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->isOpen()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getSoLinger()I

    .line 18
    move-result v0

    .line 19
    if-lez v0, :cond_0

    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 23
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 29
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel$EpollSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 31
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 34
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    return-object v0

    .line 37
    :catchall_0
    :cond_0
    const/4 v0, 0x0

    .line 38
    return-object v0
.end method
