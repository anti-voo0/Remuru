.class Landroidx/media3/exoplayer/util/c$a;
.super Ljava/lang/Object;
.source "ReleasableExecutor.java"

# interfaces
.implements Landroidx/media3/exoplayer/util/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/util/c;->Q3(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/concurrent/Executor;

.field final synthetic b:Landroidx/media3/common/util/r;


# direct methods
.method constructor <init>(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/util/c$a;->a:Ljava/util/concurrent/Executor;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/util/c$a;->b:Landroidx/media3/common/util/r;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/c$a;->a:Ljava/util/concurrent/Executor;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/util/c$a;->b:Landroidx/media3/common/util/r;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/util/c$a;->a:Ljava/util/concurrent/Executor;

    .line 5
    invoke-interface {v0, v1}, Landroidx/media3/common/util/r;->accept(Ljava/lang/Object;)V

    .line 8
    return-void
.end method
