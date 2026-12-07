.class Lcom/google/firebase/crashlytics/internal/common/r$b;
.super Ljava/lang/Object;
.source "CrashlyticsController.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/firebase/crashlytics/internal/common/r;->M(Lcom/google/firebase/crashlytics/internal/settings/j;Ljava/lang/Thread;Ljava/lang/Throwable;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/google/android/gms/tasks/Task<",
        "Ljava/lang/Void;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:J

.field final synthetic b:Ljava/lang/Throwable;

.field final synthetic c:Ljava/lang/Thread;

.field final synthetic d:Lcom/google/firebase/crashlytics/internal/settings/j;

.field final synthetic e:Z

.field final synthetic f:Lcom/google/firebase/crashlytics/internal/common/r;


# direct methods
.method constructor <init>(Lcom/google/firebase/crashlytics/internal/common/r;JLjava/lang/Throwable;Ljava/lang/Thread;Lcom/google/firebase/crashlytics/internal/settings/j;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 3
    iput-wide p2, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->a:J

    .line 5
    iput-object p4, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->b:Ljava/lang/Throwable;

    .line 7
    iput-object p5, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->c:Ljava/lang/Thread;

    .line 9
    iput-object p6, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->d:Lcom/google/firebase/crashlytics/internal/settings/j;

    .line 11
    iput-boolean p7, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->e:Z

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    return-void
.end method


# virtual methods
.method public a()Lcom/google/android/gms/tasks/Task;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->a:J

    .line 3
    const-wide/16 v2, 0x3e8

    .line 5
    div-long v8, v0, v2

    .line 7
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 9
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/r;->c(Lcom/google/firebase/crashlytics/internal/common/r;)Ljava/lang/String;

    .line 12
    move-result-object v7

    .line 13
    const/4 v0, 0x0

    .line 14
    if-nez v7, :cond_0

    .line 16
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 19
    move-result-object v1

    .line 20
    const-string v2, "Tried to write a fatal exception while no session was open."

    .line 22
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/g;->d(Ljava/lang/String;)V

    .line 25
    invoke-static {v0}, Lcom/google/android/gms/tasks/Tasks;->forResult(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;

    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 32
    invoke-static {v1}, Lcom/google/firebase/crashlytics/internal/common/r;->g(Lcom/google/firebase/crashlytics/internal/common/r;)Lcom/google/firebase/crashlytics/internal/common/u;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/u;->a()Z

    .line 39
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 41
    invoke-static {v1}, Lcom/google/firebase/crashlytics/internal/common/r;->h(Lcom/google/firebase/crashlytics/internal/common/r;)Lcom/google/firebase/crashlytics/internal/common/v0;

    .line 44
    move-result-object v4

    .line 45
    iget-object v5, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->b:Ljava/lang/Throwable;

    .line 47
    iget-object v6, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->c:Ljava/lang/Thread;

    .line 49
    invoke-virtual/range {v4 .. v9}, Lcom/google/firebase/crashlytics/internal/common/v0;->w(Ljava/lang/Throwable;Ljava/lang/Thread;Ljava/lang/String;J)V

    .line 52
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 54
    iget-wide v2, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->a:J

    .line 56
    invoke-static {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/common/r;->i(Lcom/google/firebase/crashlytics/internal/common/r;J)V

    .line 59
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 61
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->d:Lcom/google/firebase/crashlytics/internal/settings/j;

    .line 63
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/common/r;->v(Lcom/google/firebase/crashlytics/internal/settings/j;)V

    .line 66
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 68
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/i;

    .line 70
    iget-object v3, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 72
    invoke-static {v3}, Lcom/google/firebase/crashlytics/internal/common/r;->j(Lcom/google/firebase/crashlytics/internal/common/r;)Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 75
    move-result-object v3

    .line 76
    invoke-direct {v2, v3}, Lcom/google/firebase/crashlytics/internal/common/i;-><init>(Lcom/google/firebase/crashlytics/internal/common/f0;)V

    .line 79
    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/i;->toString()Ljava/lang/String;

    .line 82
    move-result-object v2

    .line 83
    iget-boolean v3, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->e:Z

    .line 85
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    move-result-object v3

    .line 89
    invoke-static {v1, v2, v3}, Lcom/google/firebase/crashlytics/internal/common/r;->k(Lcom/google/firebase/crashlytics/internal/common/r;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 92
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 94
    invoke-static {v1}, Lcom/google/firebase/crashlytics/internal/common/r;->l(Lcom/google/firebase/crashlytics/internal/common/r;)Lcom/google/firebase/crashlytics/internal/common/a0;

    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/common/a0;->d()Z

    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_1

    .line 104
    invoke-static {v0}, Lcom/google/android/gms/tasks/Tasks;->forResult(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;

    .line 107
    move-result-object v0

    .line 108
    return-object v0

    .line 109
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->f:Lcom/google/firebase/crashlytics/internal/common/r;

    .line 111
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/r;->m(Lcom/google/firebase/crashlytics/internal/common/r;)Lcom/google/firebase/crashlytics/internal/common/p;

    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/p;->c()Ljava/util/concurrent/Executor;

    .line 118
    move-result-object v0

    .line 119
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/r$b;->d:Lcom/google/firebase/crashlytics/internal/settings/j;

    .line 121
    invoke-interface {v1}, Lcom/google/firebase/crashlytics/internal/settings/j;->b()Lcom/google/android/gms/tasks/Task;

    .line 124
    move-result-object v1

    .line 125
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/r$b$a;

    .line 127
    invoke-direct {v2, p0, v0, v7}, Lcom/google/firebase/crashlytics/internal/common/r$b$a;-><init>(Lcom/google/firebase/crashlytics/internal/common/r$b;Ljava/util/concurrent/Executor;Ljava/lang/String;)V

    .line 130
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/tasks/Task;->onSuccessTask(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/SuccessContinuation;)Lcom/google/android/gms/tasks/Task;

    .line 133
    move-result-object v0

    .line 134
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/r$b;->a()Lcom/google/android/gms/tasks/Task;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
