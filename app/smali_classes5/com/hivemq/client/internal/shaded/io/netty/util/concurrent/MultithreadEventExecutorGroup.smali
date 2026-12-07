.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutorGroup;
.source "MultithreadEventExecutorGroup.java"


# instance fields
.field private final children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field private final chooser:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory$EventExecutorChooser;

.field private final readonlyChildren:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            ">;"
        }
    .end annotation
.end field

.field private final terminatedChildren:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method protected varargs constructor <init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V
    .locals 4

    .prologue
    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutorGroup;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminatedChildren:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 6
    const-string v0, "nThreads"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    if-nez p2, :cond_0

    .line 7
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->newDefaultThreadFactory()Ljava/util/concurrent/ThreadFactory;

    move-result-object v0

    invoke-direct {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    .line 8
    :cond_0
    new-array v0, p1, [Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p1, :cond_4

    .line 9
    :try_start_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    invoke-virtual {p0, p2, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v3

    aput-object v3, v2, v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    .line 10
    :try_start_1
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string p3, "failed to create a child event loop"

    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    move p2, v0

    :goto_2
    if-ge p2, v1, :cond_1

    .line 11
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    aget-object p3, p3, p2

    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->shutdownGracefully()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    :cond_1
    :goto_3
    if-ge v0, v1, :cond_3

    .line 12
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    aget-object p2, p2, v0

    .line 13
    :goto_4
    :try_start_2
    invoke-interface {p2}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    move-result p3

    if-nez p3, :cond_2

    .line 14
    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/32 v2, 0x7fffffff

    invoke-interface {p2, v2, v3, p3}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_4

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    .line 15
    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 16
    :cond_3
    throw p1

    .line 17
    :cond_4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;->newChooser([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory$EventExecutorChooser;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->chooser:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory$EventExecutorChooser;

    .line 18
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)V

    .line 19
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    array-length p3, p2

    :goto_5
    if-ge v0, p3, :cond_5

    aget-object p4, p2, v0

    .line 20
    invoke-interface {p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object p4

    invoke-interface {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    .line 21
    :cond_5
    new-instance p1, Ljava/util/LinkedHashSet;

    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    array-length p2, p2

    invoke-direct {p1, p2}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 22
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    invoke-static {p1, p2}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 23
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->readonlyChildren:Ljava/util/Set;

    return-void
.end method

.method protected varargs constructor <init>(ILjava/util/concurrent/Executor;[Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultEventExecutorChooserFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultEventExecutorChooserFactory;

    invoke-direct {p0, p1, p2, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V

    return-void
.end method

.method protected varargs constructor <init>(ILjava/util/concurrent/ThreadFactory;[Ljava/lang/Object;)V
    .locals 1

    .prologue
    if-nez p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;

    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ThreadPerTaskExecutor;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    move-object p2, v0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/Executor;[Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminatedChildren:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    return-object p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object p0
.end method


# virtual methods
.method public awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 8
    move-result-wide p1

    .line 9
    add-long/2addr p1, v0

    .line 10
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 12
    array-length v0, p3

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_2

    .line 16
    aget-object v2, p3, v1

    .line 18
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 21
    move-result-wide v3

    .line 22
    sub-long v3, p1, v3

    .line 24
    const-wide/16 v5, 0x0

    .line 26
    cmp-long v5, v3, v5

    .line 28
    if-gtz v5, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 33
    invoke-interface {v2, v3, v4, v5}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->isTerminated()Z

    .line 45
    move-result p1

    .line 46
    return p1
.end method

.method public final executorCount()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public isShutdown()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-interface {v4}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 13
    move-result v4

    .line 14
    if-nez v4, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public isShuttingDown()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->isShuttingDown()Z

    .line 13
    move-result v4

    .line 14
    if-nez v4, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public isTerminated()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-interface {v4}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    .line 13
    move-result v4

    .line 14
    if-nez v4, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->readonlyChildren:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected varargs abstract newChild(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected newDefaultThreadFactory()Ljava/util/concurrent/ThreadFactory;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;

    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultThreadFactory;-><init>(Ljava/lang/Class;)V

    .line 10
    return-object v0
.end method

.method public next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->chooser:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory$EventExecutorChooser;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory$EventExecutorChooser;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public shutdown()V
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->shutdown()V

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method public shutdownGracefully(JJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 9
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->children:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    move-wide v4, p1

    .line 10
    move-wide v6, p3

    .line 11
    move-object v8, p5

    .line 12
    invoke-interface/range {v3 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->shutdownGracefully(JJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object v0
.end method
