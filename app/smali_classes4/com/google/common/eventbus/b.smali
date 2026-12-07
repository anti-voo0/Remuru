.class public Lcom/google/common/eventbus/b;
.super Lcom/google/common/eventbus/f;
.source "AsyncEventBus.java"


# annotations
.annotation runtime Lcom/google/common/eventbus/e;
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/concurrent/Executor;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "identifier",
            "executor"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/eventbus/d;->c()Lcom/google/common/eventbus/d;

    move-result-object v0

    sget-object v1, Lcom/google/common/eventbus/f$a;->a:Lcom/google/common/eventbus/f$a;

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/google/common/eventbus/f;-><init>(Ljava/lang/String;Ljava/util/concurrent/Executor;Lcom/google/common/eventbus/d;Lcom/google/common/eventbus/l;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "executor"
        }
    .end annotation

    .prologue
    .line 3
    invoke-static {}, Lcom/google/common/eventbus/d;->c()Lcom/google/common/eventbus/d;

    move-result-object v0

    sget-object v1, Lcom/google/common/eventbus/f$a;->a:Lcom/google/common/eventbus/f$a;

    const-string v2, "default"

    invoke-direct {p0, v2, p1, v0, v1}, Lcom/google/common/eventbus/f;-><init>(Ljava/lang/String;Ljava/util/concurrent/Executor;Lcom/google/common/eventbus/d;Lcom/google/common/eventbus/l;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Lcom/google/common/eventbus/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "executor",
            "subscriberExceptionHandler"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {}, Lcom/google/common/eventbus/d;->c()Lcom/google/common/eventbus/d;

    move-result-object v0

    const-string v1, "default"

    invoke-direct {p0, v1, p1, v0, p2}, Lcom/google/common/eventbus/f;-><init>(Ljava/lang/String;Ljava/util/concurrent/Executor;Lcom/google/common/eventbus/d;Lcom/google/common/eventbus/l;)V

    return-void
.end method
