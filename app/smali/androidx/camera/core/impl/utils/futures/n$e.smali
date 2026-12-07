.class final Landroidx/camera/core/impl/utils/futures/n$e;
.super Ljava/lang/Object;
.source "Futures.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/utils/futures/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field final a:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation
.end field

.field final b:Landroidx/camera/core/impl/utils/futures/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/utils/futures/c<",
            "-TV;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/util/concurrent/Future;Landroidx/camera/core/impl/utils/futures/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Future<",
            "TV;>;",
            "Landroidx/camera/core/impl/utils/futures/c<",
            "-TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/impl/utils/futures/n$e;->a:Ljava/util/concurrent/Future;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/n$e;->a:Ljava/util/concurrent/Future;

    .line 3
    invoke-static {v0}, Landroidx/camera/core/impl/utils/futures/n;->l(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 9
    invoke-interface {v1, v0}, Landroidx/camera/core/impl/utils/futures/c;->onSuccess(Ljava/lang/Object;)V

    .line 12
    return-void

    .line 13
    :catch_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :catch_1
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :catch_2
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 21
    invoke-interface {v1, v0}, Landroidx/camera/core/impl/utils/futures/c;->onFailure(Ljava/lang/Throwable;)V

    .line 24
    return-void

    .line 25
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 28
    move-result-object v1

    .line 29
    if-nez v1, :cond_0

    .line 31
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 33
    invoke-interface {v1, v0}, Landroidx/camera/core/impl/utils/futures/c;->onFailure(Ljava/lang/Throwable;)V

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 39
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/utils/futures/c;->onFailure(Ljava/lang/Throwable;)V

    .line 42
    :goto_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    const-class v1, Landroidx/camera/core/impl/utils/futures/n$e;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ","

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/n$e;->b:Landroidx/camera/core/impl/utils/futures/c;

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
