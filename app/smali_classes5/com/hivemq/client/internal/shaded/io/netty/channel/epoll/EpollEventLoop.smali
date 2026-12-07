.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;
.source "EpollEventLoop.java"


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final AWAKE:J = -0x1L

.field private static final EPOLL_WAIT_MILLIS_THRESHOLD:J

.field private static final MAX_SCHEDULED_TIMERFD_NS:J = 0x3b9ac9ffL

.field private static final NONE:J = 0x7fffffffffffffffL

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final allowGrowing:Z

.field private final channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;",
            ">;"
        }
    .end annotation
.end field

.field private datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

.field private epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

.field private eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

.field private final events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

.field private volatile ioRatio:I

.field private iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

.field private final nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

.field private pendingWakeup:Z

.field private final selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

.field private final selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

.field private timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.channel.epoll.epollWaitThreshold"

    .line 11
    const-wide/16 v1, 0xa

    .line 13
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getLong(Ljava/lang/String;J)J

    .line 16
    move-result-wide v0

    .line 17
    sput-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->EPOLL_WAIT_MILLIS_THRESHOLD:J

    .line 19
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->ensureAvailability()V

    .line 22
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;Ljava/util/concurrent/Executor;ILcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)V
    .locals 7

    .prologue
    .line 1
    invoke-static {p6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->newTaskQueue(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)Ljava/util/Queue;

    .line 4
    move-result-object v4

    .line 5
    invoke-static {p7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->newTaskQueue(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopTaskQueueFactory;)Ljava/util/Queue;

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
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 19
    const/16 p2, 0x1000

    .line 21
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;-><init>(I)V

    .line 24
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 26
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop$1;

    .line 28
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;)V

    .line 31
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

    .line 33
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 35
    const-wide/16 p5, -0x1

    .line 37
    invoke-direct {p1, p5, p6}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 40
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 42
    const/16 p1, 0x32

    .line 44
    iput p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->ioRatio:I

    .line 46
    const-string p1, "strategy"

    .line 48
    invoke-static {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 54
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 56
    if-nez p3, :cond_0

    .line 58
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->allowGrowing:Z

    .line 61
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 63
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;-><init>(I)V

    .line 66
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    const/4 p1, 0x0

    .line 70
    iput-boolean p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->allowGrowing:Z

    .line 72
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 74
    invoke-direct {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;-><init>(I)V

    .line 77
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 79
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->openFileDescriptors()V

    .line 82
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollWaitNow()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private closeAll()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 10
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 16
    array-length v2, v0

    .line 17
    :goto_0
    if-ge v1, v2, :cond_0

    .line 19
    aget-object v3, v0, v1

    .line 21
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method private epollBusyWait()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollBusyWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private epollWait(J)J
    .locals 11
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
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 12
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 14
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 16
    const/4 v5, 0x0

    .line 17
    sget-wide v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->EPOLL_WAIT_MILLIS_THRESHOLD:J

    .line 19
    const v4, 0x7fffffff

    .line 22
    invoke-static/range {v1 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;IIJ)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1

    .line 27
    :cond_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->deadlineToDelayNanos(J)J

    .line 30
    move-result-wide p1

    .line 31
    const-wide/32 v0, 0x3b9aca00

    .line 34
    div-long v2, p1, v0

    .line 36
    const-wide/32 v4, 0x7fffffff

    .line 39
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 42
    move-result-wide v2

    .line 43
    long-to-int v7, v2

    .line 44
    int-to-long v2, v7

    .line 45
    mul-long/2addr v2, v0

    .line 46
    sub-long/2addr p1, v2

    .line 47
    const-wide/32 v0, 0x3b9ac9ff

    .line 50
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 53
    move-result-wide p1

    .line 54
    long-to-int v8, p1

    .line 55
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 57
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 59
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 61
    sget-wide v9, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->EPOLL_WAIT_MILLIS_THRESHOLD:J

    .line 63
    invoke-static/range {v4 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;IIJ)J

    .line 66
    move-result-wide p1

    .line 67
    return-wide p1
.end method

.method private epollWaitNoTimerChange()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Z)I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method private epollWaitNow()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Z)I

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method private epollWaitTimeboxed()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 5
    const/16 v2, 0x3e8

    .line 7
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)I

    .line 10
    move-result v0

    .line 11
    return v0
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

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->newTaskQueue0(I)Ljava/util/Queue;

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

.method private processReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)Z
    .locals 11

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v1, p2, :cond_6

    .line 6
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->fd(I)I

    .line 9
    move-result v3

    .line 10
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 12
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 15
    move-result v4

    .line 16
    if-ne v3, v4, :cond_0

    .line 18
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 23
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 26
    move-result v4

    .line 27
    if-ne v3, v4, :cond_1

    .line 29
    const/4 v2, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->events(I)I

    .line 34
    move-result v4

    .line 35
    int-to-long v4, v4

    .line 36
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 38
    invoke-interface {v6, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v6

    .line 42
    check-cast v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 44
    if-eqz v6, :cond_4

    .line 46
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    .line 52
    sget v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLERR:I

    .line 54
    sget v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 56
    or-int/2addr v7, v6

    .line 57
    int-to-long v7, v7

    .line 58
    and-long/2addr v7, v4

    .line 59
    const-wide/16 v9, 0x0

    .line 61
    cmp-long v7, v7, v9

    .line 63
    if-eqz v7, :cond_2

    .line 65
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollOutReady()V

    .line 68
    :cond_2
    sget v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 70
    or-int/2addr v6, v7

    .line 71
    int-to-long v6, v6

    .line 72
    and-long/2addr v6, v4

    .line 73
    cmp-long v6, v6, v9

    .line 75
    if-eqz v6, :cond_3

    .line 77
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInReady()V

    .line 80
    :cond_3
    sget v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLRDHUP:I

    .line 82
    int-to-long v6, v6

    .line 83
    and-long/2addr v4, v6

    .line 84
    cmp-long v4, v4, v9

    .line 86
    if-eqz v4, :cond_5

    .line 88
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollRdHupReady()V

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    :try_start_0
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 94
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 97
    move-result v4

    .line 98
    invoke-static {v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlDel(II)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    :catch_0
    :cond_5
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_6
    return v2
.end method


# virtual methods
.method add(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 12
    move-result v1

    .line 13
    iget v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 15
    invoke-static {v1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlAdd(III)V

    .line 18
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 20
    invoke-interface {v1, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;->put(ILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 26
    return-void
.end method

.method protected afterScheduledTaskSubmitted(J)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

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

.method cleanDatagramPacketArray()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 7
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;-><init>()V

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;->clear()V

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 18
    return-object v0
.end method

.method cleanIovArray()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 7
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;-><init>()V

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->clear()V

    .line 16
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 18
    return-object v0
.end method

.method protected cleanup()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->closeFileDescriptors()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->release()V

    .line 12
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;->release()V

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 25
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->free()V

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 32
    if-eqz v2, :cond_2

    .line 34
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 36
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->release()V

    .line 39
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->iovArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 41
    :cond_2
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 43
    if-eqz v2, :cond_3

    .line 45
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;->release()V

    .line 48
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->datagramPacketArray:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 50
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 52
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->free()V

    .line 55
    throw v1
.end method

.method public closeFileDescriptors()V
    .locals 5

    .prologue
    .line 1
    :catch_0
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 3
    if-eqz v0, :cond_3

    .line 5
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollWaitTimeboxed()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    goto :goto_2

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    move v2, v1

    .line 14
    :goto_1
    if-ge v2, v0, :cond_0

    .line 16
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 18
    invoke-virtual {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->fd(I)I

    .line 21
    move-result v3

    .line 22
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 24
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 27
    move-result v4

    .line 28
    if-ne v3, v4, :cond_2

    .line 30
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    :goto_2
    :try_start_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 38
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 41
    goto :goto_3

    .line 42
    :catch_1
    move-exception v0

    .line 43
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 45
    const-string v2, "Failed to close the event fd."

    .line 47
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    :goto_3
    :try_start_2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 52
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 55
    goto :goto_4

    .line 56
    :catch_2
    move-exception v0

    .line 57
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 59
    const-string v2, "Failed to close the timer fd."

    .line 61
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    :goto_4
    :try_start_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 66
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_3

    .line 69
    goto :goto_5

    .line 70
    :catch_3
    move-exception v0

    .line 71
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 73
    const-string v2, "Failed to close the epoll fd."

    .line 75
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    :goto_5
    return-void
.end method

.method public getIoRatio()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->ioRatio:I

    .line 3
    return v0
.end method

.method handleLoopException(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    const-string v1, "Unexpected exception in the selector loop."

    .line 5
    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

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

.method modify(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 12
    move-result v1

    .line 13
    iget p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 15
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlMod(III)V

    .line 18
    return-void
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
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->newTaskQueue0(I)Ljava/util/Queue;

    move-result-object p1

    return-object p1
.end method

.method public openFileDescriptors()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->newEpollCreate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 5
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 6
    :try_start_1
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 8
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->newEventFd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 11
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    :try_start_2
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 14
    :try_start_3
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 17
    move-result v3

    .line 18
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 21
    move-result v4

    .line 22
    sget v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 24
    sget v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 26
    or-int v7, v5, v6

    .line 28
    invoke-static {v3, v4, v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlAdd(III)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 31
    :try_start_4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->newTimerFd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->timerFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 37
    :try_start_5
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 40
    move-result v3

    .line 41
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 44
    move-result v4

    .line 45
    or-int/2addr v5, v6

    .line 46
    invoke-static {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlAdd(III)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v3

    .line 51
    move-object v8, v1

    .line 52
    move-object v1, v0

    .line 53
    move-object v0, v8

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception v3

    .line 56
    :try_start_6
    new-instance v4, Ljava/lang/IllegalStateException;

    .line 58
    const-string v5, "Unable to add timerFd filedescriptor to epoll"

    .line 60
    invoke-direct {v4, v5, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    throw v4

    .line 64
    :catch_1
    move-exception v3

    .line 65
    new-instance v4, Ljava/lang/IllegalStateException;

    .line 67
    const-string v5, "Unable to add eventFd filedescriptor to epoll"

    .line 69
    invoke-direct {v4, v5, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 73
    :catchall_1
    move-exception v3

    .line 74
    move-object v2, v0

    .line 75
    move-object v0, v1

    .line 76
    move-object v1, v2

    .line 77
    goto :goto_0

    .line 78
    :catchall_2
    move-exception v3

    .line 79
    move-object v1, v0

    .line 80
    move-object v2, v1

    .line 81
    :goto_0
    if-eqz v0, :cond_0

    .line 83
    :try_start_7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    .line 86
    :catch_2
    :cond_0
    if-eqz v2, :cond_1

    .line 88
    :try_start_8
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3

    .line 91
    :catch_3
    :cond_1
    if-eqz v1, :cond_2

    .line 93
    :try_start_9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4

    .line 96
    :catch_4
    :cond_2
    throw v3
.end method

.method public registeredChannels()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    move-result v0

    .line 7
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop$ChannelsReadOnlyIterator;->empty()Ljava/util/Iterator;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop$ChannelsReadOnlyIterator;

    .line 16
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 19
    move-result-object v0

    .line 20
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop$ChannelsReadOnlyIterator;-><init>(Ljava/lang/Iterable;)V

    .line 23
    return-object v1
.end method

.method remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 9
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;->remove(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    if-eq v1, p1, :cond_0

    .line 19
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->channels:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;

    .line 21
    invoke-interface {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap;->put(ILjava/lang/Object;)Ljava/lang/Object;

    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isOpen()Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 31
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 33
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 36
    move-result p1

    .line 37
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlDel(II)V

    .line 40
    :cond_1
    return-void
.end method

.method protected run()V
    .locals 12

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    move-wide v2, v0

    .line 7
    :cond_0
    :goto_0
    :try_start_0
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->selectStrategy:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 9
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->selectNowSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->hasTasks()Z

    .line 14
    move-result v6

    .line 15
    invoke-interface {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;->calculateStrategy(Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;Z)I

    .line 18
    move-result v4

    .line 19
    const/4 v5, -0x3

    .line 20
    if-eq v4, v5, :cond_c

    .line 22
    const/4 v5, -0x2

    .line 23
    if-eq v4, v5, :cond_b

    .line 25
    const/4 v5, -0x1

    .line 26
    if-eq v4, v5, :cond_1

    .line 28
    goto/16 :goto_5

    .line 30
    :cond_1
    iget-boolean v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 32
    if-eqz v5, :cond_3

    .line 34
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollWaitTimeboxed()I

    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_2

    .line 40
    goto/16 :goto_5

    .line 42
    :cond_2
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 44
    const-string v6, "Missed eventfd write (not seen after > 1 second)"

    .line 46
    invoke-interface {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 49
    const/4 v5, 0x0

    .line 50
    iput-boolean v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 52
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->hasTasks()Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_3

    .line 58
    goto/16 :goto_5

    .line 60
    :catchall_0
    move-exception v4

    .line 61
    goto/16 :goto_8

    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto/16 :goto_9

    .line 66
    :cond_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->nextScheduledTaskDeadlineNanos()J

    .line 69
    move-result-wide v5

    .line 70
    const-wide/16 v7, -0x1

    .line 72
    cmp-long v9, v5, v7

    .line 74
    if-nez v9, :cond_4

    .line 76
    move-wide v5, v0

    .line 77
    :cond_4
    iget-object v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 79
    invoke-virtual {v9, v5, v6}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    const/4 v9, 0x1

    .line 83
    :try_start_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/SingleThreadEventLoop;->hasTasks()Z

    .line 86
    move-result v10

    .line 87
    if-nez v10, :cond_7

    .line 89
    cmp-long v4, v5, v2

    .line 91
    if-nez v4, :cond_5

    .line 93
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollWaitNoTimerChange()I

    .line 96
    move-result v4

    .line 97
    goto :goto_1

    .line 98
    :catchall_1
    move-exception v4

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    invoke-direct {p0, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollWait(J)J

    .line 103
    move-result-wide v10

    .line 104
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollReady(J)I

    .line 107
    move-result v4

    .line 108
    invoke-static {v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollTimerWasUsed(J)Z

    .line 111
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 112
    if-eqz v2, :cond_6

    .line 114
    move-wide v2, v5

    .line 115
    goto :goto_1

    .line 116
    :cond_6
    move-wide v2, v0

    .line 117
    :cond_7
    :goto_1
    :try_start_2
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 119
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 122
    move-result-wide v5

    .line 123
    cmp-long v5, v5, v7

    .line 125
    if-eqz v5, :cond_8

    .line 127
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 129
    invoke-virtual {v5, v7, v8}, Ljava/util/concurrent/atomic/AtomicLong;->getAndSet(J)J

    .line 132
    move-result-wide v5

    .line 133
    cmp-long v5, v5, v7

    .line 135
    if-nez v5, :cond_d

    .line 137
    :cond_8
    iput-boolean v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 139
    goto :goto_5

    .line 140
    :goto_2
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 142
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 145
    move-result-wide v5

    .line 146
    cmp-long v5, v5, v7

    .line 148
    if-eqz v5, :cond_9

    .line 150
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

    .line 152
    invoke-virtual {v5, v7, v8}, Ljava/util/concurrent/atomic/AtomicLong;->getAndSet(J)J

    .line 155
    move-result-wide v5

    .line 156
    cmp-long v5, v5, v7

    .line 158
    if-nez v5, :cond_a

    .line 160
    :cond_9
    iput-boolean v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->pendingWakeup:Z

    .line 162
    :cond_a
    throw v4
    :try_end_2
    .catch Ljava/lang/Error; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    :cond_b
    :try_start_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 166
    move-result v4

    .line 167
    if-eqz v4, :cond_0

    .line 169
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->closeAll()V

    .line 172
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 175
    move-result v4
    :try_end_3
    .catch Ljava/lang/Error; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 176
    if-eqz v4, :cond_0

    .line 178
    goto/16 :goto_b

    .line 180
    :catchall_2
    move-exception v4

    .line 181
    goto :goto_3

    .line 182
    :catch_1
    move-exception v0

    .line 183
    goto :goto_4

    .line 184
    :goto_3
    invoke-virtual {p0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 187
    goto/16 :goto_0

    .line 189
    :goto_4
    throw v0

    .line 190
    :cond_c
    :try_start_4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->epollBusyWait()I

    .line 193
    move-result v4

    .line 194
    :cond_d
    :goto_5
    iget v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->ioRatio:I
    :try_end_4
    .catch Ljava/lang/Error; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 196
    const/16 v6, 0x64

    .line 198
    if-ne v5, v6, :cond_f

    .line 200
    if-lez v4, :cond_e

    .line 202
    :try_start_5
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 204
    invoke-direct {p0, v5, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->processReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)Z

    .line 207
    move-result v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 208
    if-eqz v5, :cond_e

    .line 210
    move-wide v2, v0

    .line 211
    goto :goto_6

    .line 212
    :catchall_3
    move-exception v4

    .line 213
    :try_start_6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks()Z

    .line 216
    throw v4

    .line 217
    :cond_e
    :goto_6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks()Z

    .line 220
    goto :goto_7

    .line 221
    :cond_f
    if-lez v4, :cond_11

    .line 223
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 226
    move-result-wide v6
    :try_end_6
    .catch Ljava/lang/Error; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 227
    :try_start_7
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 229
    invoke-direct {p0, v8, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->processReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)Z

    .line 232
    move-result v8
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 233
    if-eqz v8, :cond_10

    .line 235
    move-wide v2, v0

    .line 236
    :cond_10
    :try_start_8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 239
    move-result-wide v8

    .line 240
    sub-long/2addr v8, v6

    .line 241
    rsub-int/lit8 v6, v5, 0x64

    .line 243
    int-to-long v6, v6

    .line 244
    mul-long/2addr v8, v6

    .line 245
    int-to-long v5, v5

    .line 246
    div-long/2addr v8, v5

    .line 247
    invoke-virtual {p0, v8, v9}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 250
    goto :goto_7

    .line 251
    :catchall_4
    move-exception v4

    .line 252
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 255
    move-result-wide v8

    .line 256
    sub-long/2addr v8, v6

    .line 257
    rsub-int/lit8 v6, v5, 0x64

    .line 259
    int-to-long v6, v6

    .line 260
    mul-long/2addr v8, v6

    .line 261
    int-to-long v5, v5

    .line 262
    div-long/2addr v8, v5

    .line 263
    invoke-virtual {p0, v8, v9}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 266
    throw v4

    .line 267
    :cond_11
    const-wide/16 v5, 0x0

    .line 269
    invoke-virtual {p0, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks(J)Z

    .line 272
    :goto_7
    iget-boolean v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->allowGrowing:Z

    .line 274
    if-eqz v5, :cond_12

    .line 276
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 278
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length()I

    .line 281
    move-result v5

    .line 282
    if-ne v4, v5, :cond_12

    .line 284
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->events:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;

    .line 286
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->increase()V
    :try_end_8
    .catch Ljava/lang/Error; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 289
    :cond_12
    :try_start_9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 292
    move-result v4

    .line 293
    if-eqz v4, :cond_0

    .line 295
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->closeAll()V

    .line 298
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 301
    move-result v4
    :try_end_9
    .catch Ljava/lang/Error; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 302
    if-eqz v4, :cond_0

    .line 304
    goto :goto_b

    .line 305
    :catch_2
    move-exception v0

    .line 306
    throw v0

    .line 307
    :goto_8
    :try_start_a
    invoke-virtual {p0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->handleLoopException(Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 310
    :try_start_b
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_0

    .line 316
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->closeAll()V

    .line 319
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 322
    move-result v4
    :try_end_b
    .catch Ljava/lang/Error; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 323
    if-eqz v4, :cond_0

    .line 325
    goto :goto_b

    .line 326
    :catch_3
    move-exception v0

    .line 327
    throw v0

    .line 328
    :catchall_5
    move-exception v0

    .line 329
    goto :goto_a

    .line 330
    :goto_9
    :try_start_c
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 331
    :goto_a
    :try_start_d
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 334
    move-result v1

    .line 335
    if-eqz v1, :cond_13

    .line 337
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->closeAll()V

    .line 340
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->confirmShutdown()Z

    .line 343
    move-result v1
    :try_end_d
    .catch Ljava/lang/Error; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 344
    if-eqz v1, :cond_13

    .line 346
    :goto_b
    return-void

    .line 347
    :catchall_6
    move-exception v1

    .line 348
    goto :goto_c

    .line 349
    :catch_4
    move-exception v0

    .line 350
    goto :goto_d

    .line 351
    :goto_c
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->handleLoopException(Ljava/lang/Throwable;)V

    .line 354
    :cond_13
    throw v0

    .line 355
    :goto_d
    throw v0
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
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->ioRatio:I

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

.method protected wakeup(Z)V
    .locals 4

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->nextWakeupNanos:Ljava/util/concurrent/atomic/AtomicLong;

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
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->eventFd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 17
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 20
    move-result p1

    .line 21
    const-wide/16 v0, 0x1

    .line 23
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->eventFdWrite(IJ)V

    .line 26
    :cond_0
    return-void
.end method
