.class public interface abstract Landroidx/media3/exoplayer/util/c;
.super Ljava/lang/Object;
.source "ReleasableExecutor.java"

# interfaces
.implements Ljava/util/concurrent/Executor;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# direct methods
.method public static Q3(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)Landroidx/media3/exoplayer/util/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/util/concurrent/Executor;",
            ">(TT;",
            "Landroidx/media3/common/util/r<",
            "TT;>;)",
            "Landroidx/media3/exoplayer/util/c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/util/c$a;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/util/c$a;-><init>(Ljava/util/concurrent/Executor;Landroidx/media3/common/util/r;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract release()V
.end method
