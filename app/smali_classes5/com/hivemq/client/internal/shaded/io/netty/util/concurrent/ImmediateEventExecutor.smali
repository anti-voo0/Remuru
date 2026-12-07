.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;
.source "ImmediateEventExecutor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediateProgressivePromise;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediatePromise;
    }
.end annotation


# static fields
.field private static final DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/util/Queue<",
            "Ljava/lang/Runnable;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;

.field private static final RUNNING:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;

    .line 11
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;-><init>()V

    .line 14
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;

    .line 16
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$1;

    .line 18
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$1;-><init>()V

    .line 21
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 23
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$2;

    .line 25
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$2;-><init>()V

    .line 28
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->RUNNING:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 30
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;

    .line 6
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 8
    new-instance v2, Ljava/lang/UnsupportedOperationException;

    .line 10
    invoke-direct {v2}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 13
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Throwable;)V

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 18
    return-void
.end method


# virtual methods
.method public awaitTermination(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public execute(Ljava/lang/Runnable;)V
    .locals 5

    .prologue
    .line 1
    const-string v0, "Throwable caught while executing Runnable {}"

    .line 3
    const-string v1, "command"

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->RUNNING:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 10
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Ljava/lang/Boolean;

    .line 16
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_2

    .line 22
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->set(Ljava/lang/Object;)V

    .line 27
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 30
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 32
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/util/Queue;

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Ljava/lang/Runnable;

    .line 44
    if-eqz v1, :cond_0

    .line 46
    :try_start_1
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v2

    .line 51
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 53
    invoke-interface {v3, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->RUNNING:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 59
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 61
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->set(Ljava/lang/Object;)V

    .line 64
    goto :goto_2

    .line 65
    :catchall_1
    move-exception v1

    .line 66
    :try_start_2
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 68
    invoke-interface {v2, v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 71
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 73
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/util/Queue;

    .line 79
    :goto_1
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 82
    move-result-object v1

    .line 83
    check-cast v1, Ljava/lang/Runnable;

    .line 85
    if-eqz v1, :cond_0

    .line 87
    :try_start_3
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 90
    goto :goto_1

    .line 91
    :catchall_2
    move-exception v2

    .line 92
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 94
    invoke-interface {v3, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 97
    goto :goto_1

    .line 98
    :goto_2
    return-void

    .line 99
    :catchall_3
    move-exception p1

    .line 100
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 102
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Ljava/util/Queue;

    .line 108
    :goto_3
    invoke-interface {v1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 111
    move-result-object v2

    .line 112
    check-cast v2, Ljava/lang/Runnable;

    .line 114
    if-eqz v2, :cond_1

    .line 116
    :try_start_4
    invoke-interface {v2}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 119
    goto :goto_3

    .line 120
    :catchall_4
    move-exception v3

    .line 121
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 123
    invoke-interface {v4, v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->info(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    goto :goto_3

    .line 127
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->RUNNING:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 129
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 131
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->set(Ljava/lang/Object;)V

    .line 134
    throw p1

    .line 135
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->DELAYED_RUNNABLES:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 137
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Ljava/util/Queue;

    .line 143
    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 146
    return-void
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

.method public newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediateProgressivePromise;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediateProgressivePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 6
    return-object v0
.end method

.method public newPromise()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediatePromise;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor$ImmediatePromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 6
    return-object v0
.end method

.method public shutdown()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    return-void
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->terminationFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 4
    move-result-object p1

    .line 5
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateEventExecutor;->terminationFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    return-object v0
.end method
