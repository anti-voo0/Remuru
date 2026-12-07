.class final Lcom/google/common/util/concurrent/i2$b;
.super Ljava/lang/Object;
.source "SequentialExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/i2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field a:Ljava/lang/Runnable;
    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final synthetic b:Lcom/google/common/util/concurrent/i2;


# direct methods
.method private constructor <init>(Lcom/google/common/util/concurrent/i2;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            "this$0"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/common/util/concurrent/i2;Lcom/google/common/util/concurrent/i2$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/google/common/util/concurrent/i2$b;-><init>(Lcom/google/common/util/concurrent/i2;)V

    return-void
.end method

.method private a()V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    :try_start_0
    iget-object v2, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 5
    invoke-static {v2}, Lcom/google/common/util/concurrent/i2;->a(Lcom/google/common/util/concurrent/i2;)Ljava/util/Deque;

    .line 8
    move-result-object v2

    .line 9
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    if-nez v0, :cond_1

    .line 12
    :try_start_1
    iget-object v0, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 14
    invoke-static {v0}, Lcom/google/common/util/concurrent/i2;->b(Lcom/google/common/util/concurrent/i2;)Lcom/google/common/util/concurrent/i2$c;

    .line 17
    move-result-object v0

    .line 18
    sget-object v3, Lcom/google/common/util/concurrent/i2$c;->RUNNING:Lcom/google/common/util/concurrent/i2$c;

    .line 20
    if-ne v0, v3, :cond_0

    .line 22
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    if-eqz v1, :cond_2

    .line 25
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 32
    goto :goto_2

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_5

    .line 35
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 37
    invoke-static {v0}, Lcom/google/common/util/concurrent/i2;->d(Lcom/google/common/util/concurrent/i2;)J

    .line 40
    iget-object v0, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 42
    invoke-static {v0, v3}, Lcom/google/common/util/concurrent/i2;->c(Lcom/google/common/util/concurrent/i2;Lcom/google/common/util/concurrent/i2$c;)Lcom/google/common/util/concurrent/i2$c;

    .line 45
    const/4 v0, 0x1

    .line 46
    :cond_1
    iget-object v3, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 48
    invoke-static {v3}, Lcom/google/common/util/concurrent/i2;->a(Lcom/google/common/util/concurrent/i2;)Ljava/util/Deque;

    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v3}, Ljava/util/Deque;->poll()Ljava/lang/Object;

    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ljava/lang/Runnable;

    .line 58
    iput-object v3, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;

    .line 60
    if-nez v3, :cond_3

    .line 62
    iget-object v0, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 64
    sget-object v3, Lcom/google/common/util/concurrent/i2$c;->IDLE:Lcom/google/common/util/concurrent/i2$c;

    .line 66
    invoke-static {v0, v3}, Lcom/google/common/util/concurrent/i2;->c(Lcom/google/common/util/concurrent/i2;Lcom/google/common/util/concurrent/i2$c;)Lcom/google/common/util/concurrent/i2$c;

    .line 69
    monitor-exit v2

    .line 70
    if-eqz v1, :cond_2

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :goto_2
    return-void

    .line 74
    :cond_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 78
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    or-int/2addr v1, v2

    .line 80
    const/4 v2, 0x0

    .line 81
    :try_start_4
    iget-object v3, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;

    .line 83
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 86
    :goto_3
    :try_start_5
    iput-object v2, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 88
    goto :goto_0

    .line 89
    :catchall_1
    move-exception v0

    .line 90
    goto :goto_6

    .line 91
    :catchall_2
    move-exception v0

    .line 92
    goto :goto_4

    .line 93
    :catch_0
    move-exception v3

    .line 94
    :try_start_6
    invoke-static {}, Lcom/google/common/util/concurrent/i2;->e()Lcom/google/common/util/concurrent/s1;

    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v4}, Lcom/google/common/util/concurrent/s1;->a()Ljava/util/logging/Logger;

    .line 101
    move-result-object v4

    .line 102
    sget-object v5, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 104
    new-instance v6, Ljava/lang/StringBuilder;

    .line 106
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    const-string v7, "Exception while executing runnable "

    .line 111
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    iget-object v7, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;

    .line 116
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    move-result-object v6

    .line 123
    invoke-virtual {v4, v5, v6, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 126
    goto :goto_3

    .line 127
    :goto_4
    :try_start_7
    iput-object v2, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;

    .line 129
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 130
    :goto_5
    :try_start_8
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 131
    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 132
    :goto_6
    if-eqz v1, :cond_4

    .line 134
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 141
    :cond_4
    throw v0
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/google/common/util/concurrent/i2$b;->a()V
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    iget-object v1, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 8
    invoke-static {v1}, Lcom/google/common/util/concurrent/i2;->a(Lcom/google/common/util/concurrent/i2;)Ljava/util/Deque;

    .line 11
    move-result-object v1

    .line 12
    monitor-enter v1

    .line 13
    :try_start_1
    iget-object v2, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 15
    sget-object v3, Lcom/google/common/util/concurrent/i2$c;->IDLE:Lcom/google/common/util/concurrent/i2$c;

    .line 17
    invoke-static {v2, v3}, Lcom/google/common/util/concurrent/i2;->c(Lcom/google/common/util/concurrent/i2;Lcom/google/common/util/concurrent/i2$c;)Lcom/google/common/util/concurrent/i2$c;

    .line 20
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/util/concurrent/i2$b;->a:Ljava/lang/Runnable;

    .line 3
    const-string v1, "}"

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    const-string v3, "SequentialExecutorWorker{running="

    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    const-string v2, "SequentialExecutorWorker{state="

    .line 29
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    iget-object v2, p0, Lcom/google/common/util/concurrent/i2$b;->b:Lcom/google/common/util/concurrent/i2;

    .line 34
    invoke-static {v2}, Lcom/google/common/util/concurrent/i2;->b(Lcom/google/common/util/concurrent/i2;)Lcom/google/common/util/concurrent/i2$c;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method
