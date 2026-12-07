.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;
.source "SingleThreadEventExecutor.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/OrderedEventExecutor;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$DefaultThreadProperties;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$NonWakeupRunnable;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field static final DEFAULT_MAX_PENDING_EXECUTOR_TASKS:I

.field private static final NOOP_TASK:Ljava/lang/Runnable;

.field private static final PROPERTIES_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;",
            ">;"
        }
    .end annotation
.end field

.field private static final SCHEDULE_PURGE_INTERVAL:J

.field private static final STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;",
            ">;"
        }
    .end annotation
.end field

.field private static final ST_NOT_STARTED:I = 0x1

.field private static final ST_SHUTDOWN:I = 0x4

.field private static final ST_SHUTTING_DOWN:I = 0x3

.field private static final ST_STARTED:I = 0x2

.field private static final ST_TERMINATED:I = 0x5

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final addTaskWakesUp:Z

.field private final executor:Ljava/util/concurrent/Executor;

.field private volatile gracefulShutdownQuietPeriod:J

.field private gracefulShutdownStartTime:J

.field private volatile gracefulShutdownTimeout:J

.field private volatile interrupted:Z

.field private lastExecutionTime:J

.field private final maxPendingTasks:I

.field private final rejectedExecutionHandler:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

.field private final shutdownHooks:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private volatile state:I

.field private final taskQueue:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private final terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "*>;"
        }
    .end annotation
.end field

.field private volatile thread:Ljava/lang/Thread;

.field private final threadLock:Ljava/util/concurrent/CountDownLatch;

.field private volatile threadProperties:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.eventexecutor.maxPendingTasks"

    .line 3
    const v1, 0x7fffffff

    .line 6
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x10

    .line 12
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result v0

    .line 16
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->DEFAULT_MAX_PENDING_EXECUTOR_TASKS:I

    .line 18
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 20
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 23
    move-result-object v1

    .line 24
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 26
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$1;

    .line 28
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$1;-><init>()V

    .line 31
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->NOOP_TASK:Ljava/lang/Runnable;

    .line 33
    const-string v1, "state"

    .line 35
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 38
    move-result-object v1

    .line 39
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 41
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;

    .line 43
    const-string v2, "threadProperties"

    .line 45
    invoke-static {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->PROPERTIES_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 51
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 53
    const-wide/16 v1, 0x1

    .line 55
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 58
    move-result-wide v0

    .line 59
    sput-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->SCHEDULE_PURGE_INTERVAL:J

    .line 61
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;Z)V
    .locals 6

    .prologue
    .line 3
    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->DEFAULT_MAX_PENDING_EXECUTOR_TASKS:I

    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->reject()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    move-result-object v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;ZILcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;ZILcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;)V

    .line 5
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadLock:Ljava/util/concurrent/CountDownLatch;

    .line 6
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 7
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 8
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 9
    iput-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTaskWakesUp:Z

    const/16 p1, 0x10

    .line 10
    invoke-static {p1, p4}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->maxPendingTasks:I

    .line 11
    invoke-static {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/util/concurrent/Executor;

    move-result-object p2

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->executor:Ljava/util/concurrent/Executor;

    .line 12
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->newTaskQueue(I)Ljava/util/Queue;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 13
    const-string p1, "rejectedHandler"

    invoke-static {p5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->rejectedExecutionHandler:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;ZLjava/util/Queue;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;",
            "Ljava/util/concurrent/Executor;",
            "Z",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;",
            ")V"
        }
    .end annotation

    .prologue
    .line 14
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;)V

    .line 15
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadLock:Ljava/util/concurrent/CountDownLatch;

    .line 16
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 17
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 18
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 19
    iput-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTaskWakesUp:Z

    .line 20
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->DEFAULT_MAX_PENDING_EXECUTOR_TASKS:I

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->maxPendingTasks:I

    .line 21
    invoke-static {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/util/concurrent/Executor;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->executor:Ljava/util/concurrent/Executor;

    .line 22
    const-string p1, "taskQueue"

    invoke-static {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Queue;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 23
    const-string p1, "rejectedHandler"

    invoke-static {p5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->rejectedExecutionHandler:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/ThreadFactory;Z)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;

    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    invoke-direct {p0, p1, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;Z)V

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/ThreadFactory;ZILcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V
    .locals 6

    .prologue
    .line 2
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;

    invoke-direct {v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    move-object v0, p0

    move-object v1, p1

    move v3, p3

    move v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;Ljava/util/concurrent/Executor;ZILcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;)V

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/Set;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/lang/Thread;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 3
    return-object p0
.end method

.method static synthetic access$102(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;Ljava/lang/Thread;)Ljava/lang/Thread;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 3
    return-object p1
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->interrupted:Z

    .line 3
    return p0
.end method

.method static synthetic access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 3
    return p0
.end method

.method static synthetic access$500()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    return-object v0
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownStartTime:J

    .line 3
    return-wide v0
.end method

.method static synthetic access$700(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/concurrent/CountDownLatch;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadLock:Ljava/util/concurrent/CountDownLatch;

    .line 3
    return-object p0
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object p0
.end method

.method private doStartThread()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->executor:Ljava/util/concurrent/Executor;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;

    .line 5
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    return-void
.end method

.method private ensureThreadStarted(I)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_1

    .line 4
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->doStartThread()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v1, p0, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 17
    invoke-interface {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 20
    instance-of v1, p1, Ljava/lang/Exception;

    .line 22
    if-nez v1, :cond_0

    .line 24
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 27
    :cond_0
    return v0

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method private execute(Ljava/lang/Runnable;Z)V
    .locals 2

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    move-result v0

    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTask(Ljava/lang/Runnable;)V

    if-nez v0, :cond_0

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->startThread()V

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->removeTask(Ljava/lang/Runnable;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->reject()V

    .line 8
    :cond_0
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTaskWakesUp:Z

    if-nez p1, :cond_1

    if-eqz p2, :cond_1

    .line 9
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->wakeup(Z)V

    :cond_1
    return-void
.end method

.method private execute0(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Async$Schedule;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "task"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->wakesUpForTask(Ljava/lang/Runnable;)Z

    .line 9
    move-result v0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute(Ljava/lang/Runnable;Z)V

    .line 13
    return-void
.end method

.method private executeExpiredScheduledTasks()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->scheduledTaskQueue:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PriorityQueue;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->pollScheduledTask(J)Ljava/lang/Runnable;

    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->safeExecute(Ljava/lang/Runnable;)V

    .line 27
    invoke-virtual {p0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->pollScheduledTask(J)Ljava/lang/Runnable;

    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    const/4 v0, 0x1

    .line 34
    return v0

    .line 35
    :cond_2
    :goto_0
    return v1
.end method

.method private fetchFromScheduledTaskQueue()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->scheduledTaskQueue:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PriorityQueue;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_3

    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 16
    move-result-wide v2

    .line 17
    :cond_1
    invoke-virtual {p0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->pollScheduledTask(J)Ljava/lang/Runnable;

    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_2

    .line 23
    return v1

    .line 24
    :cond_2
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 26
    invoke-interface {v4, v0}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 29
    move-result v4

    .line 30
    if-nez v4, :cond_1

    .line 32
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->scheduledTaskQueue:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PriorityQueue;

    .line 34
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    .line 36
    invoke-interface {v1, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 39
    const/4 v0, 0x0

    .line 40
    return v0

    .line 41
    :cond_3
    :goto_0
    return v1
.end method

.method private lazyExecute0(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Async$Schedule;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "task"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Runnable;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute(Ljava/lang/Runnable;Z)V

    .line 13
    return-void
.end method

.method protected static pollTaskFrom(Ljava/util/Queue;)Ljava/lang/Runnable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;)",
            "Ljava/lang/Runnable;"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    invoke-interface {p0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Runnable;

    .line 7
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    return-object v0
.end method

.method protected static reject()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/util/concurrent/RejectedExecutionException;

    const-string v1, "event executor terminated"

    invoke-direct {v0, v1}, Ljava/util/concurrent/RejectedExecutionException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private runExistingTasksFrom(Ljava/util/Queue;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTaskFrom(Ljava/util/Queue;)Ljava/lang/Runnable;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->maxPendingTasks:I

    .line 11
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 14
    move-result v2

    .line 15
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 18
    move-result v1

    .line 19
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->safeExecute(Ljava/lang/Runnable;)V

    .line 22
    :goto_0
    add-int/lit8 v0, v1, -0x1

    .line 24
    if-lez v1, :cond_1

    .line 26
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/Runnable;

    .line 32
    if-eqz v1, :cond_1

    .line 34
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->safeExecute(Ljava/lang/Runnable;)V

    .line 37
    move v1, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p1, 0x1

    .line 40
    return p1
.end method

.method private runShutdownHooks()Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :cond_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 5
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_1

    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 15
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 20
    invoke-interface {v3}, Ljava/util/Set;->clear()V

    .line 23
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v3

    .line 27
    move v4, v0

    .line 28
    :goto_0
    if-ge v4, v3, :cond_0

    .line 30
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    add-int/lit8 v4, v4, 0x1

    .line 36
    check-cast v1, Ljava/lang/Runnable;

    .line 38
    :try_start_0
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->runTask(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception v1

    .line 43
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 45
    const-string v6, "Shutdown hook raised an exception."

    .line 47
    invoke-interface {v5, v6, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    :goto_1
    const/4 v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    if-eqz v1, :cond_2

    .line 54
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 57
    move-result-wide v2

    .line 58
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    .line 60
    :cond_2
    return v1
.end method

.method private startThread()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v0, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->doStartThread()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 22
    invoke-virtual {v3, p0, v2, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 25
    throw v0

    .line 26
    :cond_0
    return-void
.end method

.method private throwIfInEventLoop(Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/util/concurrent/RejectedExecutionException;

    .line 10
    const-string v1, "Calling "

    .line 12
    const-string v2, " from within the EventLoop is not allowed"

    .line 14
    invoke-static {v1, p1, v2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, p1}, Ljava/util/concurrent/RejectedExecutionException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method


# virtual methods
.method public addShutdownHook(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$2;

    .line 15
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;Ljava/lang/Runnable;)V

    .line 18
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute(Ljava/lang/Runnable;)V

    .line 21
    return-void
.end method

.method protected addTask(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "task"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->offerTask(Ljava/lang/Runnable;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->reject(Ljava/lang/Runnable;)V

    .line 15
    :cond_0
    return-void
.end method

.method protected afterRunningAllTasks()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit"

    .line 3
    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadLock:Ljava/util/concurrent/CountDownLatch;

    .line 14
    invoke-virtual {v0, p1, p2, p3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 17
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isTerminated()Z

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string p2, "cannot await termination of the current thread"

    .line 26
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1
.end method

.method protected cleanup()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected confirmShutdown()Z
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_8

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->cancelScheduledTasks()V

    .line 18
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownStartTime:J

    .line 20
    const-wide/16 v4, 0x0

    .line 22
    cmp-long v0, v2, v4

    .line 24
    if-nez v0, :cond_1

    .line 26
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 29
    move-result-wide v2

    .line 30
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownStartTime:J

    .line 32
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasks()Z

    .line 35
    move-result v0

    .line 36
    const/4 v2, 0x1

    .line 37
    if-nez v0, :cond_5

    .line 39
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runShutdownHooks()Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 49
    move-result-wide v3

    .line 50
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_4

    .line 56
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownStartTime:J

    .line 58
    sub-long v5, v3, v5

    .line 60
    iget-wide v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownTimeout:J

    .line 62
    cmp-long v0, v5, v7

    .line 64
    if-lez v0, :cond_3

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    .line 69
    sub-long/2addr v3, v5

    .line 70
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownQuietPeriod:J

    .line 72
    cmp-long v0, v3, v5

    .line 74
    if-gtz v0, :cond_4

    .line 76
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 78
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 80
    invoke-interface {v0, v2}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 83
    const-wide/16 v2, 0x64

    .line 85
    :try_start_0
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    :catch_0
    return v1

    .line 89
    :cond_4
    :goto_0
    return v2

    .line 90
    :cond_5
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_6

    .line 96
    return v2

    .line 97
    :cond_6
    iget-wide v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownQuietPeriod:J

    .line 99
    cmp-long v0, v6, v4

    .line 101
    if-nez v0, :cond_7

    .line 103
    return v2

    .line 104
    :cond_7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 106
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 108
    invoke-interface {v0, v2}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 111
    return v1

    .line 112
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 114
    const-string v1, "must be invoked from an event loop"

    .line 116
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 119
    throw v0
.end method

.method protected deadlineNanos()J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->peekScheduledTask()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 10
    move-result-wide v0

    .line 11
    sget-wide v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->SCHEDULE_PURGE_INTERVAL:J

    .line 13
    add-long/2addr v0, v2

    .line 14
    return-wide v0

    .line 15
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;->deadlineNanos()J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0
.end method

.method protected delayNanos(J)J
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->initialNanoTime()J

    .line 4
    move-result-wide v0

    .line 5
    sub-long/2addr p1, v0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->peekScheduledTask()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    sget-wide p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->SCHEDULE_PURGE_INTERVAL:J

    .line 14
    return-wide p1

    .line 15
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;->delayNanos(J)J

    .line 18
    move-result-wide p1

    .line 19
    return-wide p1
.end method

.method final drainTasks()I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 4
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/lang/Runnable;

    .line 10
    if-nez v1, :cond_1

    .line 12
    return v0

    .line 13
    :cond_1
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 15
    if-eq v2, v1, :cond_0

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    goto :goto_0
.end method

.method public execute(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute0(Ljava/lang/Runnable;)V

    return-void
.end method

.method protected hasTasks()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method public inEventLoop(Ljava/lang/Thread;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method protected interruptThread()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->interrupted:Z

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 12
    return-void
.end method

.method public invokeAll(Ljava/util/Collection;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;)",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Future<",
            "TT;>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "invokeAll"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->throwIfInEventLoop(Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Ljava/util/concurrent/AbstractExecutorService;->invokeAll(Ljava/util/Collection;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Future<",
            "TT;>;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    const-string v0, "invokeAll"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->throwIfInEventLoop(Ljava/lang/String;)V

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Ljava/util/concurrent/AbstractExecutorService;->invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public invokeAny(Ljava/util/Collection;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "invokeAny"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->throwIfInEventLoop(Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1}, Ljava/util/concurrent/AbstractExecutorService;->invokeAny(Ljava/util/Collection;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public invokeAny(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/util/concurrent/Callable<",
            "TT;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 3
    const-string v0, "invokeAny"

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->throwIfInEventLoop(Ljava/lang/String;)V

    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Ljava/util/concurrent/AbstractExecutorService;->invokeAny(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public isShutdown()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 3
    const/4 v1, 0x4

    .line 4
    if-lt v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public isShuttingDown()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-lt v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public isTerminated()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public lazyExecute(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lazyExecute0(Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method protected newTaskQueue()Ljava/util/Queue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->maxPendingTasks:I

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->newTaskQueue(I)Ljava/util/Queue;

    move-result-object v0

    return-object v0
.end method

.method protected newTaskQueue(I)Ljava/util/Queue;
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
    .line 2
    new-instance v0, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {v0, p1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    return-object v0
.end method

.method final offerTask(Ljava/lang/Runnable;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->reject()V

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 12
    invoke-interface {v0, p1}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method protected peekTask()Ljava/lang/Runnable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    return-object v0
.end method

.method public pendingTasks()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected pollTask()Ljava/lang/Runnable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTaskFrom(Ljava/util/Queue;)Ljava/lang/Runnable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected final reject(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->rejectedExecutionHandler:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    invoke-interface {v0, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;->rejected(Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)V

    return-void
.end method

.method public removeShutdownHook(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->shutdownHooks:Ljava/util/Set;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;

    .line 15
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;Ljava/lang/Runnable;)V

    .line 18
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->execute(Ljava/lang/Runnable;)V

    .line 21
    return-void
.end method

.method protected removeTask(Ljava/lang/Runnable;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    const-string v1, "task"

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method protected abstract run()V
.end method

.method protected runAllTasks()Z
    .locals 3

    .prologue
    const/4 v0, 0x0

    .line 1
    :cond_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->fetchFromScheduledTaskQueue()Z

    move-result v1

    .line 2
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    invoke-virtual {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runAllTasksFrom(Ljava/util/Queue;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    :cond_1
    if-eqz v1, :cond_0

    if-eqz v0, :cond_2

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    move-result-wide v1

    iput-wide v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    .line 4
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->afterRunningAllTasks()V

    return v0
.end method

.method protected runAllTasks(J)Z
    .locals 7

    .prologue
    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->fetchFromScheduledTaskQueue()Z

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTask()Ljava/lang/Runnable;

    move-result-object v0

    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->afterRunningAllTasks()V

    const/4 p1, 0x0

    return p1

    :cond_0
    const-wide/16 v1, 0x0

    cmp-long v3, p1, v1

    if-lez v3, :cond_1

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    move-result-wide v3

    add-long/2addr v3, p1

    goto :goto_0

    :cond_1
    move-wide v3, v1

    :goto_0
    move-wide p1, v1

    .line 9
    :cond_2
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->safeExecute(Ljava/lang/Runnable;)V

    const-wide/16 v5, 0x1

    add-long/2addr p1, v5

    const-wide/16 v5, 0x3f

    and-long/2addr v5, p1

    cmp-long v0, v5, v1

    if-nez v0, :cond_3

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    move-result-wide v5

    cmp-long v0, v5, v3

    if-ltz v0, :cond_3

    goto :goto_1

    .line 11
    :cond_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTask()Ljava/lang/Runnable;

    move-result-object v0

    if-nez v0, :cond_2

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    move-result-wide v5

    .line 13
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->afterRunningAllTasks()V

    .line 14
    iput-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    const/4 p1, 0x1

    return p1
.end method

.method protected final runAllTasksFrom(Ljava/util/Queue;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTaskFrom(Ljava/util/Queue;)Ljava/lang/Runnable;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->safeExecute(Ljava/lang/Runnable;)V

    .line 12
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->pollTaskFrom(Ljava/util/Queue;)Ljava/lang/Runnable;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method protected final runScheduledAndExecutorTasks(I)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :cond_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 5
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->runExistingTasksFrom(Ljava/util/Queue;)Z

    .line 8
    move-result v2

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->executeExpiredScheduledTasks()Z

    .line 12
    move-result v3

    .line 13
    or-int/2addr v2, v3

    .line 14
    if-eqz v2, :cond_1

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 18
    if-lt v1, p1, :cond_0

    .line 20
    :cond_1
    if-lez v1, :cond_2

    .line 22
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 25
    move-result-wide v2

    .line 26
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    .line 28
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->afterRunningAllTasks()V

    .line 31
    if-lez v1, :cond_3

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_3
    return v0
.end method

.method public shutdown()V
    .locals 5
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShutdown()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 11
    move-result v0

    .line 12
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_2

    .line 18
    goto :goto_1

    .line 19
    :cond_2
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 21
    const/4 v2, 0x4

    .line 22
    const/4 v3, 0x1

    .line 23
    if-eqz v0, :cond_3

    .line 25
    goto :goto_0

    .line 26
    :cond_3
    if-eq v1, v3, :cond_4

    .line 28
    const/4 v4, 0x2

    .line 29
    if-eq v1, v4, :cond_4

    .line 31
    const/4 v4, 0x3

    .line 32
    if-eq v1, v4, :cond_4

    .line 34
    const/4 v3, 0x0

    .line 35
    move v2, v1

    .line 36
    :cond_4
    :goto_0
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 38
    invoke-virtual {v4, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1

    .line 44
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->ensureThreadStarted(I)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_5

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    if-eqz v3, :cond_6

    .line 53
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 55
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 57
    invoke-interface {v1, v2}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 60
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTaskWakesUp:Z

    .line 62
    if-nez v1, :cond_6

    .line 64
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->wakeup(Z)V

    .line 67
    :cond_6
    :goto_1
    return-void
.end method

.method public shutdownGracefully(JJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 5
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
    const-string v0, "quietPeriod"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    .line 6
    cmp-long v0, p3, p1

    .line 8
    if-ltz v0, :cond_7

    .line 10
    const-string v0, "unit"

    .line 12
    invoke-static {p5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->inEventLoop()Z

    .line 29
    move-result v0

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->isShuttingDown()Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 36
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_2
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->state:I

    .line 43
    const/4 v2, 0x3

    .line 44
    const/4 v3, 0x1

    .line 45
    if-eqz v0, :cond_3

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    if-eq v1, v3, :cond_4

    .line 50
    const/4 v4, 0x2

    .line 51
    if-eq v1, v4, :cond_4

    .line 53
    const/4 v3, 0x0

    .line 54
    move v2, v1

    .line 55
    :cond_4
    :goto_0
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->STATE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 57
    invoke-virtual {v4, p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_1

    .line 63
    invoke-virtual {p5, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 66
    move-result-wide p1

    .line 67
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownQuietPeriod:J

    .line 69
    invoke-virtual {p5, p3, p4}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 72
    move-result-wide p1

    .line 73
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->gracefulShutdownTimeout:J

    .line 75
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->ensureThreadStarted(I)Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 81
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 83
    return-object p1

    .line 84
    :cond_5
    if-eqz v3, :cond_6

    .line 86
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 88
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 90
    invoke-interface {p1, p2}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 93
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->addTaskWakesUp:Z

    .line 95
    if-nez p1, :cond_6

    .line 97
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->wakeup(Z)V

    .line 100
    :cond_6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_7
    new-instance p5, Ljava/lang/IllegalArgumentException;

    .line 107
    const-string v0, "timeout: "

    .line 109
    const-string v1, " (expected >= quietPeriod ("

    .line 111
    invoke-static {v0, p3, p4, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    move-result-object p3

    .line 115
    const-string p4, "))"

    .line 117
    invoke-static {p3, p1, p2, p4}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 120
    move-result-object p1

    .line 121
    invoke-direct {p5, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    throw p5
.end method

.method protected takeTask()Ljava/lang/Runnable;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 3
    instance-of v1, v0, Ljava/util/concurrent/BlockingQueue;

    .line 5
    if-eqz v1, :cond_5

    .line 7
    check-cast v0, Ljava/util/concurrent/BlockingQueue;

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->peekScheduledTask()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v1, :cond_2

    .line 16
    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/BlockingQueue;->take()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/Runnable;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1

    .line 22
    :try_start_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    .line 24
    if-ne v0, v1, :cond_1

    .line 26
    return-object v2

    .line 27
    :cond_1
    return-object v0

    .line 28
    :catch_0
    move-object v2, v0

    .line 29
    :catch_1
    return-object v2

    .line 30
    :cond_2
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;->delayNanos()J

    .line 33
    move-result-wide v3

    .line 34
    const-wide/16 v5, 0x0

    .line 36
    cmp-long v1, v3, v5

    .line 38
    if-lez v1, :cond_3

    .line 40
    :try_start_2
    sget-object v1, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    invoke-interface {v0, v3, v4, v1}, Ljava/util/concurrent/BlockingQueue;->poll(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Ljava/lang/Runnable;
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2

    .line 48
    move-object v2, v1

    .line 49
    goto :goto_0

    .line 50
    :catch_2
    return-object v2

    .line 51
    :cond_3
    :goto_0
    if-nez v2, :cond_4

    .line 53
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->fetchFromScheduledTaskQueue()Z

    .line 56
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    move-object v2, v1

    .line 61
    check-cast v2, Ljava/lang/Runnable;

    .line 63
    :cond_4
    if-eqz v2, :cond_0

    .line 65
    return-object v2

    .line 66
    :cond_5
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 68
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 71
    throw v0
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object v0
.end method

.method public final threadProperties()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadProperties:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;

    .line 3
    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->NOOP_TASK:Ljava/lang/Runnable;

    .line 11
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->submit(Ljava/lang/Runnable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->thread:Ljava/lang/Thread;

    .line 20
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$DefaultThreadProperties;

    .line 22
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$DefaultThreadProperties;-><init>(Ljava/lang/Thread;)V

    .line 25
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->PROPERTIES_UPDATER:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static {v0, p0, v2, v1}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 34
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->threadProperties:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadProperties;

    .line 36
    return-object v0

    .line 37
    :cond_1
    return-object v1

    .line 38
    :cond_2
    return-object v0
.end method

.method protected updateLastExecutionTime()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->getCurrentTimeNanos()J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->lastExecutionTime:J

    .line 7
    return-void
.end method

.method protected wakesUpForTask(Ljava/lang/Runnable;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method protected wakeup(Z)V
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->taskQueue:Ljava/util/Queue;

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->WAKEUP_TASK:Ljava/lang/Runnable;

    .line 7
    invoke-interface {p1, v0}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 10
    :cond_0
    return-void
.end method
