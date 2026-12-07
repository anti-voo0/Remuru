.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;
.source "EpollEventLoopGroup.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;)V

    return-void
.end method

.method public constructor <init>(ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;)V
    .locals 1

    .prologue
    .line 6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;

    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->reject()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    move-result-object v1

    filled-new-array {v0, p3, v1}, [Ljava/lang/Object;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;[Ljava/lang/Object;)V

    .line 12
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->reject()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    move-result-object v1

    filled-new-array {v0, p4, v1}, [Ljava/lang/Object;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    .line 14
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0, p4, p5}, [Ljava/lang/Object;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    .line 16
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0, p4, p5, p6}, [Ljava/lang/Object;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    .line 18
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0, p4, p5, p6, p7}, [Ljava/lang/Object;

    move-result-object p4

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    .line 20
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/ThreadFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;I)V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/ThreadFactory;I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/ThreadFactory;ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 9
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->reject()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    move-result-object v0

    filled-new-array {p3, p4, v0}, [Ljava/lang/Object;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;[Ljava/lang/Object;)V

    .line 10
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    return-void
.end method

.method public constructor <init>(ILjava/util/concurrent/ThreadFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/ThreadFactory;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;-><init>(ILjava/util/concurrent/ThreadFactory;I)V

    return-void
.end method


# virtual methods
.method protected varargs newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 2
    aget-object v0, p2, v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x1

    .line 3
    aget-object v1, p2, v1

    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;

    const/4 v2, 0x2

    .line 4
    aget-object v2, p2, v2

    move-object v8, v2

    check-cast v8, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    .line 5
    array-length v2, p2

    const/4 v3, 0x0

    const/4 v4, 0x3

    if-le v2, v4, :cond_0

    .line 6
    aget-object v4, p2, v4

    check-cast v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;

    move-object v9, v4

    goto :goto_0

    :cond_0
    move-object v9, v3

    :goto_0
    const/4 v4, 0x4

    if-le v2, v4, :cond_1

    .line 7
    aget-object p2, p2, v4

    move-object v3, p2

    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;

    :cond_1
    move-object v10, v3

    .line 8
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    .line 9
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;->newSelectStrategy()Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    move-result-object v7

    move-object v4, p0

    move-object v5, p1

    invoke-direct/range {v3 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;Ljava/util/concurrent/Executor;ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)V

    return-object v3
.end method

.method protected bridge synthetic newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoopGroup;->newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object p1

    return-object p1
.end method

.method public setIoRatio(I)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 17
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 19
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->setIoRatio(I)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method
