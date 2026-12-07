.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;
.source "MultithreadEventLoopGroup.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;


# static fields
.field private static final DEFAULT_EVENT_LOOP_THREADS:I

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;->availableProcessors()I

    .line 12
    move-result v1

    .line 13
    mul-int/lit8 v1, v1, 0x2

    .line 15
    const-string v2, "com.hivemq.client.internal.shaded.io.netty.eventLoopThreads"

    .line 17
    invoke-static {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v1

    .line 26
    sput v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->DEFAULT_EVENT_LOOP_THREADS:I

    .line 28
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v1

    .line 38
    const-string v2, "-Dio.netty.eventLoopThreads: {}"

    .line 40
    invoke-interface {v0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    :cond_0
    return-void
.end method

.method protected varargs constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    .line 3
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->DEFAULT_EVENT_LOOP_THREADS:I

    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    return-void
.end method

.method protected varargs constructor <init>(ILjava/util/concurrent/Executor;[Ljava/lang/Object;)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    .line 1
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->DEFAULT_EVENT_LOOP_THREADS:I

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/Executor;[Ljava/lang/Object;)V

    return-void
.end method

.method protected varargs constructor <init>(ILjava/util/concurrent/ThreadFactory;[Ljava/lang/Object;)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    .line 2
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->DEFAULT_EVENT_LOOP_THREADS:I

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/ThreadFactory;[Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method protected varargs abstract newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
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
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object p1

    return-object p1
.end method

.method protected newDefaultThreadFactory()Ljava/util/concurrent/ThreadFactory;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v1

    .line 7
    const/16 v2, 0xa

    .line 9
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;-><init>(Ljava/lang/Class;I)V

    .line 12
    return-object v0
.end method

.method public next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 1

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    return-object v0
.end method

.method public bridge synthetic next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    return-object v0
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public register(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method
