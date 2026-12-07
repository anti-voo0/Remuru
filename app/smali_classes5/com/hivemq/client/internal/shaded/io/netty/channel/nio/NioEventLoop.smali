.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;
.source "NioEventLoop.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final AWAKE:J = -0x1L

.field private static final CLEANUP_INTERVAL:I = 0x100

.field private static final DISABLE_KEY_SET_OPTIMIZATION:Z

.field private static final MIN_PREMATURE_SELECTOR_RETURNS:I = 0x3

.field private static final NONE:J = 0x7fffffffffffffffL

.field private static final SELECTOR_AUTO_REBUILD_THRESHOLD:I

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private cancelledKeys:I

.field private volatile ioRatio:I

.field private needsToSelectAgain:Z

.field private final nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

.field private final provider:Ljava/nio/channels/spi/SelectorProvider;

.field private final selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

.field private final selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

.field private selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

.field private selector:Ljava/nio/channels/Selector;

.field private unwrappedSelector:Ljava/nio/channels/Selector;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.noKeySetOptimization"

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    move-result v0

    .line 16
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->DISABLE_KEY_SET_OPTIMIZATION:Z

    .line 18
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 21
    move-result v0

    .line 22
    const/4 v2, 0x7

    .line 23
    if-ge v0, v2, :cond_0

    .line 25
    const-string v0, "sun.nio.ch.bugLevel"

    .line 27
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_0

    .line 33
    :try_start_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$2;

    .line 35
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$2;-><init>()V

    .line 38
    invoke-static {v0}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v0

    .line 43
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 45
    const-string v3, "Unable to get/set System Property: sun.nio.ch.bugLevel"

    .line 47
    invoke-interface {v2, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    :cond_0
    :goto_0
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.selectorAutoRebuildThreshold"

    .line 52
    const/16 v2, 0x200

    .line 54
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 57
    move-result v0

    .line 58
    const/4 v2, 0x3

    .line 59
    if-ge v0, v2, :cond_1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move v1, v0

    .line 63
    :goto_1
    sput v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->SELECTOR_AUTO_REBUILD_THRESHOLD:I

    .line 65
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 67
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_2

    .line 73
    sget-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->DISABLE_KEY_SET_OPTIMIZATION:Z

    .line 75
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    move-result-object v2

    .line 79
    const-string v3, "-Dio.netty.noKeySetOptimization: {}"

    .line 81
    invoke-interface {v0, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 84
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    move-result-object v1

    .line 88
    const-string v2, "-Dio.netty.selectorAutoRebuildThreshold: {}"

    .line 90
    invoke-interface {v0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    :cond_2
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoopGroup;Ljava/util/concurrent/Executor;Ljava/nio/channels/spi/SelectorProvider;Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->newTaskQueue(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)Ljava/util/Queue;

    .line 4
    move-result-object v4

    .line 5
    invoke-static {p7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->newTaskQueue(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)Ljava/util/Queue;

    .line 8
    move-result-object v5

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v6, p5

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;Ljava/util/concurrent/Executor;ZLjava/util/Queue;Ljava/util/Queue;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V

    .line 17
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$1;

    .line 19
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;)V

    .line 22
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

    .line 24
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    const-wide/16 p5, -0x1

    .line 28
    invoke-direct {p1, p5, p6}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 31
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 33
    const/16 p1, 0x32

    .line 35
    iput p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->ioRatio:I

    .line 37
    const-string p1, "selectorProvider"

    .line 39
    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/nio/channels/spi/SelectorProvider;

    .line 45
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->provider:Ljava/nio/channels/spi/SelectorProvider;

    .line 47
    const-string p1, "selectStrategy"

    .line 49
    invoke-static {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 55
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 57
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->openSelector()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 60
    move-result-object p1

    .line 61
    iget-object p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->selector:Ljava/nio/channels/Selector;

    .line 63
    iput-object p2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 65
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 67
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 69
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->register0(Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 4
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->rebuildSelector0()V

    .line 4
    return-void
.end method

.method private closeAll()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectAgain()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 6
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 15
    move-result v2

    .line 16
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/nio/channels/SelectionKey;

    .line 35
    invoke-virtual {v2}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 38
    move-result-object v3

    .line 39
    instance-of v4, v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 41
    if-eqz v4, :cond_0

    .line 43
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 45
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {v2}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 52
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-static {v3, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 62
    move-result v0

    .line 63
    const/4 v2, 0x0

    .line 64
    :goto_1
    if-ge v2, v0, :cond_2

    .line 66
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v3

    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 72
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 74
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 85
    move-result-object v3

    .line 86
    invoke-interface {v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    return-void
.end method

.method private static handleLoopException(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    const-string v1, "Unexpected exception in the selector loop."

    .line 5
    invoke-interface {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    const-wide/16 v0, 0x3e8

    .line 10
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :catch_0
    return-void
.end method

.method private static invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask<",
            "Ljava/nio/channels/SelectableChannel;",
            ">;",
            "Ljava/nio/channels/SelectionKey;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;->channelUnregistered(Ljava/nio/channels/SelectableChannel;Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception p0

    .line 10
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 12
    const-string p2, "Unexpected exception while running NioTask.channelUnregistered()"

    .line 14
    invoke-interface {p1, p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    return-void
.end method

.method private static newTaskQueue(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)Ljava/util/Queue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;",
            ")",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .prologue
    if-nez p0, :cond_0

    .line 1
    sget p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->DEFAULT_MAX_PENDING_TASKS:I

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->newTaskQueue0(I)Ljava/util/Queue;

    move-result-object p0

    return-object p0

    .line 2
    :cond_0
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->DEFAULT_MAX_PENDING_TASKS:I

    invoke-interface {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;->newTaskQueue(I)Ljava/util/Queue;

    move-result-object p0

    return-object p0
.end method

.method private static newTaskQueue0(I)Ljava/util/Queue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newMpscQueue()Ljava/util/Queue;

    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->newMpscQueue(I)Ljava/util/Queue;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private openSelector()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;
    .locals 5

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->provider:Ljava/nio/channels/spi/SelectorProvider;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/spi/SelectorProvider;->openSelector()Ljava/nio/channels/spi/AbstractSelector;

    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    sget-boolean v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->DISABLE_KEY_SET_OPTIMIZATION:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 13
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;-><init>(Ljava/nio/channels/Selector;)V

    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$3;

    .line 19
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;)V

    .line 22
    invoke-static {v1}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    instance-of v2, v1, Ljava/lang/Class;

    .line 28
    const-string v3, "failed to instrument a special java.util.Set into: {}"

    .line 30
    if-eqz v2, :cond_3

    .line 32
    move-object v2, v1

    .line 33
    check-cast v2, Ljava/lang/Class;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 42
    move-result v4

    .line 43
    if-nez v4, :cond_1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 48
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;-><init>()V

    .line 51
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$4;

    .line 53
    invoke-direct {v4, p0, v2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/lang/Class;Ljava/nio/channels/Selector;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;)V

    .line 56
    invoke-static {v4}, Ljava/security/AccessController;->doPrivileged(Ljava/security/PrivilegedAction;)Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    instance-of v4, v2, Ljava/lang/Exception;

    .line 62
    if-eqz v4, :cond_2

    .line 64
    const/4 v1, 0x0

    .line 65
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 67
    check-cast v2, Ljava/lang/Exception;

    .line 69
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 71
    invoke-interface {v1, v3, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 76
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;-><init>(Ljava/nio/channels/Selector;)V

    .line 79
    return-object v1

    .line 80
    :cond_2
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 82
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 84
    const-string v3, "instrumented a special java.util.Set into: {}"

    .line 86
    invoke-interface {v2, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->trace(Ljava/lang/String;Ljava/lang/Object;)V

    .line 89
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 91
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySetSelector;

    .line 93
    invoke-direct {v3, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySetSelector;-><init>(Ljava/nio/channels/Selector;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;)V

    .line 96
    invoke-direct {v2, v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;-><init>(Ljava/nio/channels/Selector;Ljava/nio/channels/Selector;)V

    .line 99
    return-object v2

    .line 100
    :cond_3
    :goto_0
    instance-of v2, v1, Ljava/lang/Throwable;

    .line 102
    if-eqz v2, :cond_4

    .line 104
    check-cast v1, Ljava/lang/Throwable;

    .line 106
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 108
    invoke-interface {v2, v3, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    :cond_4
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 113
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;-><init>(Ljava/nio/channels/Selector;)V

    .line 116
    return-object v1

    .line 117
    :catch_0
    move-exception v0

    .line 118
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 120
    const-string v2, "failed to open a new selector"

    .line 122
    invoke-direct {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 125
    throw v1
.end method

.method private processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->isValid()Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    :try_start_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, p0, :cond_4

    .line 4
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void

    .line 5
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->readyOps()I

    move-result p2

    and-int/lit8 v1, p2, 0x8

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->interestOps()I

    move-result v1

    and-int/lit8 v1, v1, -0x9

    .line 7
    invoke-virtual {p1, v1}, Ljava/nio/channels/SelectionKey;->interestOps(I)Ljava/nio/channels/SelectionKey;

    .line 8
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;->finishConnect()V

    :cond_1
    and-int/lit8 p1, p2, 0x4

    if-eqz p1, :cond_2

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;->forceFlush()V

    :cond_2
    and-int/lit8 p1, p2, 0x11

    if-nez p1, :cond_3

    if-nez p2, :cond_4

    .line 10
    :cond_3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;->read()V
    :try_end_1
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    .line 11
    :catch_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    :catchall_0
    :cond_4
    return-void
.end method

.method private static processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/channels/SelectionKey;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask<",
            "Ljava/nio/channels/SelectableChannel;",
            ">;)V"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 12
    :try_start_0
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    move-result-object v1

    invoke-interface {p1, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;->channelReady(Ljava/nio/channels/SelectableChannel;Ljava/nio/channels/SelectionKey;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->isValid()Z

    move-result v1

    if-nez v1, :cond_0

    .line 14
    invoke-static {p1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v1

    goto :goto_0

    :catch_0
    move-exception v1

    .line 15
    :try_start_1
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 16
    invoke-static {p1, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_0
    return-void

    .line 17
    :goto_0
    invoke-virtual {p0}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 18
    invoke-static {p1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V

    .line 19
    throw v1
.end method

.method private processSelectedKeys()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKeysOptimized()V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 11
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->selectedKeys()Ljava/util/Set;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKeysPlain(Ljava/util/Set;)V

    .line 18
    return-void
.end method

.method private processSelectedKeysOptimized()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 4
    iget v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;->size:I

    .line 6
    if-ge v0, v2, :cond_2

    .line 8
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;->keys:[Ljava/nio/channels/SelectionKey;

    .line 10
    aget-object v2, v1, v0

    .line 12
    const/4 v3, 0x0

    .line 13
    aput-object v3, v1, v0

    .line 15
    invoke-virtual {v2}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    instance-of v3, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 21
    if-eqz v3, :cond_0

    .line 23
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 25
    invoke-direct {p0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)V

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 31
    invoke-static {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 34
    :goto_1
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->needsToSelectAgain:Z

    .line 36
    if-eqz v1, :cond_1

    .line 38
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectedKeys:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;

    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 42
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/SelectedSelectionKeySet;->reset(I)V

    .line 45
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectAgain()V

    .line 48
    const/4 v0, -0x1

    .line 49
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method private processSelectedKeysPlain(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/nio/channels/SelectionKey;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object p1

    .line 12
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/nio/channels/SelectionKey;

    .line 18
    invoke-virtual {v0}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    .line 25
    instance-of v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 27
    if-eqz v2, :cond_2

    .line 29
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 31
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)V

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 37
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKey(Ljava/nio/channels/SelectionKey;Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 40
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_3

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->needsToSelectAgain:Z

    .line 49
    if-eqz v0, :cond_1

    .line 51
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectAgain()V

    .line 54
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 56
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->selectedKeys()Ljava/util/Set;

    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_4

    .line 66
    :goto_2
    return-void

    .line 67
    :cond_4
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 70
    move-result-object p1

    .line 71
    goto :goto_0
.end method

.method private rebuildSelector0()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_4

    .line 7
    :cond_0
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->openSelector()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;

    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 11
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x0

    .line 20
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_5

    .line 26
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Ljava/nio/channels/SelectionKey;

    .line 32
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->attachment()Ljava/lang/Object;

    .line 35
    move-result-object v5

    .line 36
    :try_start_1
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->isValid()Z

    .line 39
    move-result v6

    .line 40
    if-eqz v6, :cond_1

    .line 42
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 45
    move-result-object v6

    .line 46
    iget-object v7, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 48
    invoke-virtual {v6, v7}, Ljava/nio/channels/SelectableChannel;->keyFor(Ljava/nio/channels/Selector;)Ljava/nio/channels/SelectionKey;

    .line 51
    move-result-object v6

    .line 52
    if-eqz v6, :cond_2

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->interestOps()I

    .line 58
    move-result v6

    .line 59
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 62
    invoke-virtual {v4}, Ljava/nio/channels/SelectionKey;->channel()Ljava/nio/channels/SelectableChannel;

    .line 65
    move-result-object v7

    .line 66
    iget-object v8, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 68
    invoke-virtual {v7, v8, v6, v5}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;ILjava/lang/Object;)Ljava/nio/channels/SelectionKey;

    .line 71
    move-result-object v6

    .line 72
    instance-of v7, v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 74
    if-eqz v7, :cond_3

    .line 76
    move-object v7, v5

    .line 77
    check-cast v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 79
    iput-object v6, v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->selectionKey:Ljava/nio/channels/SelectionKey;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 81
    goto :goto_1

    .line 82
    :catch_0
    move-exception v6

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 86
    goto :goto_0

    .line 87
    :goto_2
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 89
    const-string v8, "Failed to re-register a Channel to the new Selector."

    .line 91
    invoke-interface {v7, v8, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 94
    instance-of v7, v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 96
    if-eqz v7, :cond_4

    .line 98
    check-cast v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 100
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    .line 103
    move-result-object v4

    .line 104
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    .line 107
    move-result-object v5

    .line 108
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 111
    move-result-object v5

    .line 112
    invoke-interface {v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 115
    goto :goto_0

    .line 116
    :cond_4
    check-cast v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;

    .line 118
    invoke-static {v5, v4, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;Ljava/nio/channels/SelectionKey;Ljava/lang/Throwable;)V

    .line 121
    goto :goto_0

    .line 122
    :cond_5
    iget-object v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->selector:Ljava/nio/channels/Selector;

    .line 124
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 126
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$SelectorTuple;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 128
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 130
    :try_start_2
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 133
    goto :goto_3

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 137
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_6

    .line 143
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 145
    const-string v2, "Failed to close the old Selector."

    .line 147
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    :cond_6
    :goto_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 152
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isInfoEnabled()Z

    .line 155
    move-result v1

    .line 156
    if-eqz v1, :cond_7

    .line 158
    new-instance v1, Ljava/lang/StringBuilder;

    .line 160
    const-string v2, "Migrated "

    .line 162
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    const-string v2, " channel(s) to the new Selector."

    .line 170
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    move-result-object v1

    .line 177
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;)V

    .line 180
    :cond_7
    :goto_4
    return-void

    .line 181
    :catch_1
    move-exception v0

    .line 182
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 184
    const-string v2, "Failed to create a new Selector."

    .line 186
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 189
    return-void
.end method

.method private register0(Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/channels/SelectableChannel;",
            "I",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 3
    invoke-virtual {p1, v0, p2, p3}, Ljava/nio/channels/SelectableChannel;->register(Ljava/nio/channels/Selector;ILjava/lang/Object;)Ljava/nio/channels/SelectionKey;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopException;

    .line 10
    const-string p3, "failed to register a channel"

    .line 12
    invoke-direct {p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    throw p2
.end method

.method private select(J)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    cmp-long v0, p1, v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 12
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->select()I

    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const-wide/32 v0, 0xf2eb8

    .line 20
    add-long/2addr p1, v0

    .line 21
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->deadlineToDelayNanos(J)J

    .line 24
    move-result-wide p1

    .line 25
    const-wide/32 v0, 0xf4240

    .line 28
    div-long/2addr p1, v0

    .line 29
    const-wide/16 v0, 0x0

    .line 31
    cmp-long v0, p1, v0

    .line 33
    if-gtz v0, :cond_1

    .line 35
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 37
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->selectNow()I

    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 44
    invoke-virtual {v0, p1, p2}, Ljava/nio/channels/Selector;->select(J)I

    .line 47
    move-result p1

    .line 48
    return p1
.end method

.method private selectAgain()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->needsToSelectAgain:Z

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 6
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->selectNow()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 13
    const-string v2, "Failed to update SelectionKeys."

    .line 15
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    return-void
.end method

.method private unexpectedSelectorWakeup(I)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 8
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 10
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const-string v0, "Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop."

    .line 18
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 21
    :cond_0
    return v1

    .line 22
    :cond_1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->SELECTOR_AUTO_REBUILD_THRESHOLD:I

    .line 24
    if-lez v0, :cond_2

    .line 26
    if-lt p1, v0, :cond_2

    .line 28
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object p1

    .line 34
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 36
    const-string v3, "Selector.select() returned prematurely {} times in a row; rebuilding Selector {}."

    .line 38
    invoke-interface {v0, v3, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->rebuildSelector()V

    .line 44
    return v1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    return p1
.end method


# virtual methods
.method protected afterScheduledTaskSubmitted(J)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 6
    move-result-wide v0

    .line 7
    cmp-long p1, p1, v0

    .line 9
    if-gez p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method protected beforeScheduledTaskSubmitted(J)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 6
    move-result-wide v0

    .line 7
    cmp-long p1, p1, v0

    .line 9
    if-gez p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method cancel(Ljava/nio/channels/SelectionKey;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/nio/channels/SelectionKey;->cancel()V

    .line 4
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->cancelledKeys:I

    .line 6
    const/4 v0, 0x1

    .line 7
    add-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->cancelledKeys:I

    .line 10
    const/16 v1, 0x100

    .line 12
    if-lt p1, v1, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->cancelledKeys:I

    .line 17
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->needsToSelectAgain:Z

    .line 19
    :cond_0
    return-void
.end method

.method protected cleanup()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 10
    const-string v2, "Failed to close a selector."

    .line 12
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    return-void
.end method

.method public getIoRatio()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->ioRatio:I

    .line 3
    return v0
.end method

.method protected newTaskQueue(I)Ljava/util/Queue;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .prologue
    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->newTaskQueue0(I)Ljava/util/Queue;

    move-result-object p1

    return-object p1
.end method

.method public rebuildSelector()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$6;

    .line 9
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$6;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;)V

    .line 12
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute(Ljava/lang/Runnable;)V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->rebuildSelector0()V

    .line 19
    return-void
.end method

.method public register(Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/channels/SelectableChannel;",
            "I",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "ch"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    if-eqz p2, :cond_3

    .line 8
    invoke-virtual {p1}, Ljava/nio/channels/SelectableChannel;->validOps()I

    .line 11
    move-result v0

    .line 12
    not-int v0, v0

    .line 13
    and-int/2addr v0, p2

    .line 14
    if-nez v0, :cond_2

    .line 16
    const-string v0, "task"

    .line 18
    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 27
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->register0(Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 36
    return-void

    .line 37
    :cond_0
    :try_start_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;

    .line 39
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/nio/channels/SelectableChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioTask;)V

    .line 42
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->submit(Ljava/lang/Runnable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    return-void

    .line 50
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    const-string p2, "event loop shut down"

    .line 62
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1

    .line 66
    :cond_2
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 68
    const-string v0, "invalid interestOps: "

    .line 70
    const-string v1, "(validOps: "

    .line 72
    invoke-static {v0, p2, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p1}, Ljava/nio/channels/SelectableChannel;->validOps()I

    .line 79
    move-result p1

    .line 80
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    const/16 p1, 0x29

    .line 85
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    throw p3

    .line 96
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 98
    const-string p2, "interestOps must be non-zero."

    .line 100
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    throw p1
.end method

.method public registeredChannels()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->cancelledKeys:I

    .line 13
    sub-int/2addr v0, v1

    .line 14
    return v0
.end method

.method public registeredChannelsIterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->keys()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop$ChannelsReadOnlyIterator;->empty()Ljava/util/Iterator;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$7;

    .line 20
    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop$7;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;Ljava/util/Set;)V

    .line 23
    return-object v1
.end method

.method protected run()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    :goto_0
    move v1, v0

    .line 3
    :cond_1
    :goto_1
    :try_start_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 5
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->hasTasks()Z

    .line 10
    move-result v4

    .line 11
    invoke-interface {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;->calculateStrategy(Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;Z)I

    .line 14
    move-result v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 15
    const/4 v3, -0x3

    .line 16
    if-eq v2, v3, :cond_3

    .line 18
    const/4 v3, -0x2

    .line 19
    if-eq v2, v3, :cond_2

    .line 21
    const/4 v3, -0x1

    .line 22
    if-eq v2, v3, :cond_3

    .line 24
    goto :goto_5

    .line 25
    :cond_2
    :try_start_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 31
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 34
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 37
    move-result v2
    :try_end_1
    .catch Ljava/lang/Error; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    if-eqz v2, :cond_1

    .line 40
    goto/16 :goto_15

    .line 42
    :catchall_0
    move-exception v2

    .line 43
    goto :goto_2

    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto :goto_3

    .line 46
    :goto_2
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 49
    goto :goto_1

    .line 50
    :goto_3
    throw v0

    .line 51
    :cond_3
    :try_start_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->nextScheduledTaskDeadlineNanos()J

    .line 54
    move-result-wide v3

    .line 55
    const-wide/16 v5, -0x1

    .line 57
    cmp-long v7, v3, v5

    .line 59
    if-nez v7, :cond_4

    .line 61
    const-wide v3, 0x7fffffffffffffffL

    .line 66
    :cond_4
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 68
    invoke-virtual {v7, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/Error; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 71
    :try_start_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->hasTasks()Z

    .line 74
    move-result v7

    .line 75
    if-nez v7, :cond_5

    .line 77
    invoke-direct {p0, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->select(J)I

    .line 80
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 81
    goto :goto_4

    .line 82
    :catchall_1
    move-exception v2

    .line 83
    goto/16 :goto_d

    .line 85
    :cond_5
    :goto_4
    :try_start_4
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 87
    invoke-virtual {v3, v5, v6}, Ljava/util/concurrent/atomic/AtomicLong;->lazySet(J)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_4 .. :try_end_4} :catch_4
    .catch Ljava/lang/Error; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    .line 90
    :goto_5
    add-int/lit8 v3, v1, 0x1

    .line 92
    :try_start_5
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->cancelledKeys:I

    .line 94
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->needsToSelectAgain:Z

    .line 96
    iget v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->ioRatio:I
    :try_end_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Error; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 98
    const/16 v5, 0x64

    .line 100
    if-ne v4, v5, :cond_7

    .line 102
    if-lez v2, :cond_6

    .line 104
    :try_start_6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKeys()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 107
    goto :goto_6

    .line 108
    :catchall_2
    move-exception v1

    .line 109
    :try_start_7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks()Z

    .line 112
    throw v1

    .line 113
    :catchall_3
    move-exception v1

    .line 114
    goto/16 :goto_11

    .line 116
    :catch_1
    move-exception v0

    .line 117
    goto/16 :goto_12

    .line 119
    :catch_2
    move-exception v1

    .line 120
    goto/16 :goto_13

    .line 122
    :cond_6
    :goto_6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks()Z

    .line 125
    move-result v4

    .line 126
    goto :goto_7

    .line 127
    :cond_7
    if-lez v2, :cond_8

    .line 129
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 132
    move-result-wide v5
    :try_end_7
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/Error; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 133
    :try_start_8
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->processSelectedKeys()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 136
    :try_start_9
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 139
    move-result-wide v7

    .line 140
    sub-long/2addr v7, v5

    .line 141
    rsub-int/lit8 v5, v4, 0x64

    .line 143
    int-to-long v5, v5

    .line 144
    mul-long/2addr v7, v5

    .line 145
    int-to-long v4, v4

    .line 146
    div-long/2addr v7, v4

    .line 147
    invoke-virtual {p0, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 150
    move-result v4

    .line 151
    goto :goto_7

    .line 152
    :catchall_4
    move-exception v1

    .line 153
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 156
    move-result-wide v7

    .line 157
    sub-long/2addr v7, v5

    .line 158
    rsub-int/lit8 v2, v4, 0x64

    .line 160
    int-to-long v5, v2

    .line 161
    mul-long/2addr v7, v5

    .line 162
    int-to-long v4, v4

    .line 163
    div-long/2addr v7, v4

    .line 164
    invoke-virtual {p0, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 167
    throw v1

    .line 168
    :cond_8
    const-wide/16 v4, 0x0

    .line 170
    invoke-virtual {p0, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 173
    move-result v4

    .line 174
    :goto_7
    if-nez v4, :cond_b

    .line 176
    if-lez v2, :cond_9

    .line 178
    goto :goto_9

    .line 179
    :cond_9
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->unexpectedSelectorWakeup(I)Z

    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_c

    .line 185
    :cond_a
    :goto_8
    move v3, v0

    .line 186
    goto :goto_a

    .line 187
    :cond_b
    :goto_9
    const/4 v2, 0x3

    .line 188
    if-le v3, v2, :cond_a

    .line 190
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 192
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 195
    move-result v4

    .line 196
    if-eqz v4, :cond_a

    .line 198
    const-string v4, "Selector.select() returned prematurely {} times in a row for Selector {}."

    .line 200
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    move-result-object v1

    .line 204
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 206
    invoke-interface {v2, v4, v1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/lang/Error; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 209
    goto :goto_8

    .line 210
    :cond_c
    :goto_a
    :try_start_a
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 213
    move-result v1

    .line 214
    if-eqz v1, :cond_d

    .line 216
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 219
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 222
    move-result v1
    :try_end_a
    .catch Ljava/lang/Error; {:try_start_a .. :try_end_a} :catch_3
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 223
    if-eqz v1, :cond_d

    .line 225
    goto/16 :goto_15

    .line 227
    :catchall_5
    move-exception v1

    .line 228
    goto :goto_b

    .line 229
    :catch_3
    move-exception v0

    .line 230
    goto :goto_c

    .line 231
    :goto_b
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 234
    :cond_d
    move v1, v3

    .line 235
    goto/16 :goto_1

    .line 237
    :goto_c
    throw v0

    .line 238
    :catchall_6
    move-exception v2

    .line 239
    move v3, v1

    .line 240
    move-object v1, v2

    .line 241
    goto :goto_11

    .line 242
    :catch_4
    move-exception v2

    .line 243
    move v3, v1

    .line 244
    move-object v1, v2

    .line 245
    goto :goto_13

    .line 246
    :catch_5
    move-exception v2

    .line 247
    goto :goto_e

    .line 248
    :goto_d
    :try_start_b
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 250
    invoke-virtual {v3, v5, v6}, Ljava/util/concurrent/atomic/AtomicLong;->lazySet(J)V

    .line 253
    throw v2
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_b .. :try_end_b} :catch_4
    .catch Ljava/lang/Error; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 254
    :goto_e
    :try_start_c
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->rebuildSelector0()V
    :try_end_c
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_c .. :try_end_c} :catch_4
    .catch Ljava/lang/Error; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 257
    :try_start_d
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V
    :try_end_d
    .catch Ljava/nio/channels/CancelledKeyException; {:try_start_d .. :try_end_d} :catch_7
    .catch Ljava/lang/Error; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 260
    :try_start_e
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_0

    .line 266
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 269
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 272
    move-result v1
    :try_end_e
    .catch Ljava/lang/Error; {:try_start_e .. :try_end_e} :catch_6
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 273
    if-eqz v1, :cond_0

    .line 275
    goto/16 :goto_15

    .line 277
    :catchall_7
    move-exception v1

    .line 278
    goto :goto_f

    .line 279
    :catch_6
    move-exception v0

    .line 280
    goto :goto_10

    .line 281
    :goto_f
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 284
    goto/16 :goto_0

    .line 286
    :goto_10
    throw v0

    .line 287
    :catchall_8
    move-exception v1

    .line 288
    move v3, v0

    .line 289
    goto :goto_11

    .line 290
    :catch_7
    move-exception v1

    .line 291
    move v3, v0

    .line 292
    goto :goto_13

    .line 293
    :goto_11
    :try_start_f
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 296
    :try_start_10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 299
    move-result v1

    .line 300
    if-eqz v1, :cond_d

    .line 302
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 305
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 308
    move-result v1
    :try_end_10
    .catch Ljava/lang/Error; {:try_start_10 .. :try_end_10} :catch_8
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 309
    if-eqz v1, :cond_d

    .line 311
    goto :goto_15

    .line 312
    :catchall_9
    move-exception v1

    .line 313
    goto :goto_b

    .line 314
    :catch_8
    move-exception v0

    .line 315
    throw v0

    .line 316
    :catchall_a
    move-exception v0

    .line 317
    goto :goto_14

    .line 318
    :goto_12
    :try_start_11
    throw v0

    .line 319
    :goto_13
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 321
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 324
    move-result v4

    .line 325
    if-eqz v4, :cond_e

    .line 327
    new-instance v4, Ljava/lang/StringBuilder;

    .line 329
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    const-string v5, "CancelledKeyException"

    .line 334
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    const-string v5, " raised by a Selector {} - JDK bug?"

    .line 339
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 345
    move-result-object v4

    .line 346
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 348
    invoke-interface {v2, v4, v5, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 351
    :cond_e
    :try_start_12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 354
    move-result v1

    .line 355
    if-eqz v1, :cond_d

    .line 357
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 360
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 363
    move-result v1
    :try_end_12
    .catch Ljava/lang/Error; {:try_start_12 .. :try_end_12} :catch_9
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 364
    if-eqz v1, :cond_d

    .line 366
    goto :goto_15

    .line 367
    :catchall_b
    move-exception v1

    .line 368
    goto/16 :goto_b

    .line 370
    :catch_9
    move-exception v0

    .line 371
    throw v0

    .line 372
    :goto_14
    :try_start_13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 375
    move-result v1

    .line 376
    if-eqz v1, :cond_f

    .line 378
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->closeAll()V

    .line 381
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 384
    move-result v1
    :try_end_13
    .catch Ljava/lang/Error; {:try_start_13 .. :try_end_13} :catch_a
    .catchall {:try_start_13 .. :try_end_13} :catchall_c

    .line 385
    if-eqz v1, :cond_f

    .line 387
    :goto_15
    return-void

    .line 388
    :catchall_c
    move-exception v1

    .line 389
    goto :goto_16

    .line 390
    :catch_a
    move-exception v0

    .line 391
    goto :goto_17

    .line 392
    :goto_16
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 395
    :cond_f
    throw v0

    .line 396
    :goto_17
    throw v0
.end method

.method selectNow()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 3
    invoke-virtual {v0}, Ljava/nio/channels/Selector;->selectNow()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public selectorProvider()Ljava/nio/channels/spi/SelectorProvider;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->provider:Ljava/nio/channels/spi/SelectorProvider;

    .line 3
    return-object v0
.end method

.method public setIoRatio(I)V
    .locals 3

    .prologue
    .line 1
    if-lez p1, :cond_0

    .line 3
    const/16 v0, 0x64

    .line 5
    if-gt p1, v0, :cond_0

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->ioRatio:I

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 12
    const-string v1, "ioRatio: "

    .line 14
    const-string v2, " (expected: 0 < ioRatio <= 100)"

    .line 16
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method unwrappedSelector()Ljava/nio/channels/Selector;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->unwrappedSelector:Ljava/nio/channels/Selector;

    .line 3
    return-object v0
.end method

.method protected wakeup(Z)V
    .locals 4

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    const-wide/16 v0, -0x1

    .line 7
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndSet(J)J

    .line 10
    move-result-wide v2

    .line 11
    cmp-long p1, v2, v0

    .line 13
    if-eqz p1, :cond_0

    .line 15
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/NioEventLoop;->selector:Ljava/nio/channels/Selector;

    .line 17
    invoke-virtual {p1}, Ljava/nio/channels/Selector;->wakeup()Ljava/nio/channels/Selector;

    .line 20
    :cond_0
    return-void
.end method
