.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;
.source "EmbeddedEventLoop.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;


# instance fields
.field private frozenTimestamp:J

.field private startTime:J

.field private final tasks:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private timeFrozen:Z


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;-><init>()V

    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->initialNanoTime()J

    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->startTime:J

    .line 10
    new-instance v0, Ljava/util/ArrayDeque;

    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->tasks:Ljava/util/Queue;

    .line 18
    return-void
.end method


# virtual methods
.method advanceTimeBy(J)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->frozenTimestamp:J

    .line 7
    add-long/2addr v0, p1

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->frozenTimestamp:J

    .line 10
    return-void

    .line 11
    :cond_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->startTime:J

    .line 13
    sub-long/2addr v0, p1

    .line 14
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->startTime:J

    .line 16
    return-void
.end method

.method public awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected cancelScheduledTasks()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->cancelScheduledTasks()V

    .line 4
    return-void
.end method

.method public execute(Ljava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->tasks:Ljava/util/Queue;

    .line 3
    const-string v1, "command"

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method

.method freezeTime()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->getCurrentTimeNanos()J

    .line 8
    move-result-wide v0

    .line 9
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->frozenTimestamp:J

    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 14
    :cond_0
    return-void
.end method

.method protected getCurrentTimeNanos()J
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->frozenTimestamp:J

    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 11
    move-result-wide v0

    .line 12
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->startTime:J

    .line 14
    sub-long/2addr v0, v2

    .line 15
    return-wide v0
.end method

.method hasPendingNormalTasks()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->tasks:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method public inEventLoop()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public inEventLoop(Ljava/lang/Thread;)Z
    .locals 0

    .prologue
    .line 2
    const/4 p1, 0x1

    return p1
.end method

.method public isShutdown()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isShuttingDown()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isTerminated()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    return-object v0
.end method

.method public bridge synthetic next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    return-object v0
.end method

.method nextScheduledTask()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->nextScheduledTaskNano()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->parent()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    return-object v0
.end method

.method public bridge synthetic parent()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    move-result-object v0

    return-object v0
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    invoke-direct {v0, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    move-result-object p1

    invoke-interface {p1, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p2
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    const-string v0, "promise"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    move-result-object v0

    invoke-interface {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p1
.end method

.method runScheduledTasks()J
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->getCurrentTimeNanos()J

    .line 4
    move-result-wide v0

    .line 5
    :goto_0
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->pollScheduledTask(J)Ljava/lang/Runnable;

    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->nextScheduledTaskNano()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    .line 19
    goto :goto_0
.end method

.method runTasks()V
    .locals 1

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->tasks:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 15
    goto :goto_0
.end method

.method public shutdown()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method public shutdownGracefully(JJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw p1
.end method

.method public terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 6
    throw v0
.end method

.method unfreezeTime()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->frozenTimestamp:J

    .line 11
    sub-long/2addr v0, v2

    .line 12
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->startTime:J

    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedEventLoop;->timeFrozen:Z

    .line 17
    :cond_0
    return-void
.end method
