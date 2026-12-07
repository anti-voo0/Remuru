.class public Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
.super Ljava/lang/Object;
.source "NettyEventLoopProvider.java"


# annotations
.annotation build Lcom/hivemq/client/internal/annotations/ThreadSafe;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;,
        Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$EpollHolder;
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private static final LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory<",
            "*>;"
        }
    .end annotation
.end field

.field private final entries:Ljava/util/Map;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/util/concurrent/Executor;",
            "Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;",
            ">;"
        }
    .end annotation
.end field

.field private final eventLoopGroupFactory:Ljava/util/function/BiFunction;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/BiFunction<",
            "Ljava/lang/Integer;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/logging/InternalLoggerFactory;->getLogger(Ljava/lang/Class;)Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 9
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.channel.epoll.Epoll"

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/util/ClassUtil;->isAvailable(Ljava/lang/String;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-static {}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$EpollHolder;->access$000()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->nioEventLoopProvider()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->INSTANCE:Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 30
    return-void
.end method

.method private constructor <init>(Ljava/util/function/BiFunction;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)V
    .locals 1
    .param p1    # Ljava/util/function/BiFunction;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/BiFunction<",
            "Ljava/lang/Integer;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->entries:Ljava/util/Map;

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->eventLoopGroupFactory:Ljava/util/function/BiFunction;

    .line 5
    iput-object p2, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;

    return-void
.end method

.method synthetic constructor <init>(Ljava/util/function/BiFunction;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;-><init>(Ljava/util/function/BiFunction;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)V

    return-void
.end method

.method static synthetic access$200()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->nioEventLoopProvider()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static nioEventLoopProvider()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/netty/a;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v2, Lcom/hivemq/client/internal/netty/b;

    .line 10
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;-><init>(Ljava/util/function/BiFunction;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)V

    .line 16
    return-object v0
.end method


# virtual methods
.method public declared-synchronized acquireEventLoop(Ljava/util/concurrent/Executor;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 5
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->entries:Ljava/util/Map;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;

    .line 10
    if-nez v0, :cond_3

    .line 12
    if-nez p1, :cond_0

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->eventLoopGroupFactory:Ljava/util/function/BiFunction;

    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object p2

    .line 20
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;

    .line 22
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;

    .line 24
    const-string v3, "com.hivemq.client.mqtt"

    .line 26
    const/16 v4, 0xa

    .line 28
    invoke-direct {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;-><init>(Ljava/lang/String;I)V

    .line 31
    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    .line 34
    invoke-interface {v0, p2, v1}, Ljava/util/function/BiFunction;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 45
    if-eqz v0, :cond_2

    .line 47
    move-object v0, p1

    .line 48
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 50
    if-eqz p2, :cond_1

    .line 52
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->executorCount()I

    .line 55
    move-result v1

    .line 56
    if-eq v1, p2, :cond_1

    .line 58
    sget-object v1, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 60
    const-string v2, "Tried to use a different amount of Netty threads for the provided event loop. Using {} threads instead of {}"

    .line 62
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->executorCount()I

    .line 65
    move-result v3

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v3

    .line 70
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    move-result-object p2

    .line 74
    invoke-interface {v1, v2, v3, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    :cond_1
    move-object p2, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->eventLoopGroupFactory:Ljava/util/function/BiFunction;

    .line 81
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object p2

    .line 85
    invoke-interface {v0, p2, p1}, Ljava/util/function/BiFunction;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 91
    :goto_0
    new-instance v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;

    .line 93
    const/4 v1, 0x0

    .line 94
    invoke-direct {v0, p2, v1}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$1;)V

    .line 97
    iget-object p2, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->entries:Ljava/util/Map;

    .line 99
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    goto :goto_1

    .line 103
    :cond_3
    if-eqz p2, :cond_4

    .line 105
    iget-object p1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 107
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->executorCount()I

    .line 110
    move-result p1

    .line 111
    if-eq p1, p2, :cond_4

    .line 113
    sget-object p1, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->LOGGER:Lcom/hivemq/client/internal/logging/InternalLogger;

    .line 115
    const-string v1, "Tried to use a different amount of Netty threads for the same executor. Using {} threads instead of {}"

    .line 117
    iget-object v2, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 119
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->executorCount()I

    .line 122
    move-result v2

    .line 123
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    move-result-object v2

    .line 127
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object p2

    .line 131
    invoke-interface {p1, v1, v2, p2}, Lcom/hivemq/client/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    :cond_4
    iget p1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->referenceCount:I

    .line 136
    add-int/lit8 p1, p1, 0x1

    .line 138
    iput p1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->referenceCount:I

    .line 140
    :goto_1
    iget-object p1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 142
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;->next()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 145
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    monitor-exit p0

    .line 147
    return-object p1

    .line 148
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    throw p1
.end method

.method public getChannelFactory()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;

    .line 3
    return-object v0
.end method

.method public declared-synchronized releaseEventLoop(Ljava/util/concurrent/Executor;)V
    .locals 7
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->entries:Ljava/util/Map;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;

    .line 10
    iget v1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->referenceCount:I

    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 14
    iput v1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->referenceCount:I

    .line 16
    if-nez v1, :cond_0

    .line 18
    iget-object v1, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->entries:Ljava/util/Map;

    .line 20
    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 25
    if-nez p1, :cond_0

    .line 27
    iget-object v1, v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    .line 29
    sget-object v6, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    const-wide/16 v2, 0x0

    .line 33
    const-wide/16 v4, 0x0

    .line 35
    invoke-virtual/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->shutdownGracefully(JJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p1, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    :goto_0
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw p1
.end method
