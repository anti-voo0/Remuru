.class final Landroidx/camera/core/impl/utils/executor/i$b;
.super Ljava/lang/Object;
.source "SequentialExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/utils/executor/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Landroidx/camera/core/impl/utils/executor/i;


# direct methods
.method constructor <init>(Landroidx/camera/core/impl/utils/executor/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method private a()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    :try_start_0
    iget-object v2, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 5
    iget-object v2, v2, Landroidx/camera/core/impl/utils/executor/i;->a:Ljava/util/Deque;

    .line 7
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    if-nez v0, :cond_1

    .line 10
    :try_start_1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 12
    iget-object v3, v0, Landroidx/camera/core/impl/utils/executor/i;->d:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 14
    sget-object v4, Landroidx/camera/core/impl/utils/executor/i$c;->RUNNING:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 16
    if-ne v3, v4, :cond_0

    .line 18
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    if-eqz v1, :cond_2

    .line 21
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 28
    goto :goto_2

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    goto :goto_3

    .line 31
    :cond_0
    :try_start_2
    iget-wide v5, v0, Landroidx/camera/core/impl/utils/executor/i;->e:J

    .line 33
    const-wide/16 v7, 0x1

    .line 35
    add-long/2addr v5, v7

    .line 36
    iput-wide v5, v0, Landroidx/camera/core/impl/utils/executor/i;->e:J

    .line 38
    iput-object v4, v0, Landroidx/camera/core/impl/utils/executor/i;->d:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 40
    const/4 v0, 0x1

    .line 41
    :cond_1
    iget-object v3, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 43
    iget-object v3, v3, Landroidx/camera/core/impl/utils/executor/i;->a:Ljava/util/Deque;

    .line 45
    invoke-interface {v3}, Ljava/util/Deque;->poll()Ljava/lang/Object;

    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/lang/Runnable;

    .line 51
    if-nez v3, :cond_3

    .line 53
    iget-object v0, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 55
    sget-object v3, Landroidx/camera/core/impl/utils/executor/i$c;->IDLE:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 57
    iput-object v3, v0, Landroidx/camera/core/impl/utils/executor/i;->d:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 59
    monitor-exit v2

    .line 60
    if-eqz v1, :cond_2

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_2
    return-void

    .line 64
    :cond_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 68
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    or-int/2addr v1, v2

    .line 70
    :try_start_4
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 73
    goto :goto_0

    .line 74
    :catchall_1
    move-exception v0

    .line 75
    goto :goto_4

    .line 76
    :catch_0
    move-exception v2

    .line 77
    :try_start_5
    const-string v4, "SequentialExecutor"

    .line 79
    new-instance v5, Ljava/lang/StringBuilder;

    .line 81
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    const-string v6, "Exception while executing runnable "

    .line 86
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    move-result-object v3

    .line 96
    invoke-static {v4, v3, v2}, Landroidx/camera/core/j2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 99
    goto :goto_0

    .line 100
    :goto_3
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 101
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 102
    :goto_4
    if-eqz v1, :cond_4

    .line 104
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 111
    :cond_4
    throw v0
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Landroidx/camera/core/impl/utils/executor/i$b;->a()V
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 8
    iget-object v1, v1, Landroidx/camera/core/impl/utils/executor/i;->a:Ljava/util/Deque;

    .line 10
    monitor-enter v1

    .line 11
    :try_start_1
    iget-object v2, p0, Landroidx/camera/core/impl/utils/executor/i$b;->a:Landroidx/camera/core/impl/utils/executor/i;

    .line 13
    sget-object v3, Landroidx/camera/core/impl/utils/executor/i$c;->IDLE:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 15
    iput-object v3, v2, Landroidx/camera/core/impl/utils/executor/i;->d:Landroidx/camera/core/impl/utils/executor/i$c;

    .line 17
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    throw v0
.end method
