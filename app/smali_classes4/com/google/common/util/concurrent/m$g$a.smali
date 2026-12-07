.class Lcom/google/common/util/concurrent/m$g$a;
.super Ljava/lang/Object;
.source "AbstractScheduledService.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/m$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Lcom/google/common/util/concurrent/m$g;


# direct methods
.method constructor <init>(Lcom/google/common/util/concurrent/m$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            "this$1"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 3
    invoke-static {v0}, Lcom/google/common/util/concurrent/m$g;->B(Lcom/google/common/util/concurrent/m$g;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 12
    invoke-static {v0}, Lcom/google/common/util/concurrent/m$g;->C(Lcom/google/common/util/concurrent/m$g;)Lcom/google/common/util/concurrent/m$c;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    invoke-interface {v0}, Lcom/google/common/util/concurrent/m$c;->isCancelled()Z

    .line 22
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    :goto_0
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 27
    invoke-static {v0}, Lcom/google/common/util/concurrent/m$g;->B(Lcom/google/common/util/concurrent/m$g;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 34
    return-void

    .line 35
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 37
    iget-object v0, v0, Lcom/google/common/util/concurrent/m$g;->t:Lcom/google/common/util/concurrent/m;

    .line 39
    invoke-virtual {v0}, Lcom/google/common/util/concurrent/m;->l()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    :try_start_2
    invoke-static {v0}, Lcom/google/common/util/concurrent/f2;->b(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    :try_start_3
    iget-object v1, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 49
    iget-object v1, v1, Lcom/google/common/util/concurrent/m$g;->t:Lcom/google/common/util/concurrent/m;

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 54
    goto :goto_1

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    goto :goto_2

    .line 57
    :catch_0
    move-exception v1

    .line 58
    :try_start_4
    invoke-static {v1}, Lcom/google/common/util/concurrent/f2;->b(Ljava/lang/Throwable;)V

    .line 61
    invoke-static {}, Lcom/google/common/util/concurrent/m;->i()Lcom/google/common/util/concurrent/s1;

    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Lcom/google/common/util/concurrent/s1;->a()Ljava/util/logging/Logger;

    .line 68
    move-result-object v2

    .line 69
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 71
    const-string v4, "Error while attempting to shut down the service after failure."

    .line 73
    invoke-virtual {v2, v3, v4, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    :goto_1
    iget-object v1, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 78
    invoke-virtual {v1, v0}, Lcom/google/common/util/concurrent/q;->t(Ljava/lang/Throwable;)V

    .line 81
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 83
    invoke-static {v0}, Lcom/google/common/util/concurrent/m$g;->C(Lcom/google/common/util/concurrent/m$g;)Lcom/google/common/util/concurrent/m$c;

    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-interface {v0, v1}, Lcom/google/common/util/concurrent/m$c;->cancel(Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 94
    iget-object v0, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 96
    invoke-static {v0}, Lcom/google/common/util/concurrent/m$g;->B(Lcom/google/common/util/concurrent/m$g;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 103
    return-void

    .line 104
    :goto_2
    iget-object v1, p0, Lcom/google/common/util/concurrent/m$g$a;->a:Lcom/google/common/util/concurrent/m$g;

    .line 106
    invoke-static {v1}, Lcom/google/common/util/concurrent/m$g;->B(Lcom/google/common/util/concurrent/m$g;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 113
    throw v0
.end method
