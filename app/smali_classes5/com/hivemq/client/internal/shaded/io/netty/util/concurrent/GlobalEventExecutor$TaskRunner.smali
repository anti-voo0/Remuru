.class final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;
.super Ljava/lang/Object;
.source "GlobalEventExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "TaskRunner"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->takeTask()Ljava/lang/Runnable;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    :try_start_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractEventExecutor;->runTask(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    goto :goto_1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 17
    move-result-object v2

    .line 18
    const-string v3, "Unexpected exception from the global event executor: "

    .line 20
    invoke-interface {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    :goto_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 25
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->quietPeriodTask:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFutureTask;

    .line 27
    if-eq v0, v1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 32
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractScheduledEventExecutor;->scheduledTaskQueue:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PriorityQueue;

    .line 34
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->taskQueue:Ljava/util/concurrent/BlockingQueue;

    .line 36
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 42
    const/4 v0, 0x1

    .line 43
    if-eqz v1, :cond_2

    .line 45
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 48
    move-result v1

    .line 49
    if-ne v1, v0, :cond_0

    .line 51
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 53
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 56
    move-result-object v1

    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 61
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 63
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->taskQueue:Ljava/util/concurrent/BlockingQueue;

    .line 65
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor$TaskRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 74
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_0

    .line 84
    :goto_2
    return-void
.end method
