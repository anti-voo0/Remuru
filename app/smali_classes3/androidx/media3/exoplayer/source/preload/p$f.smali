.class final Landroidx/media3/exoplayer/source/preload/p$f;
.super Landroidx/media3/exoplayer/source/preload/l$b;
.source "DefaultPreloadManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/source/preload/l<",
        "Ljava/lang/Integer;",
        "Landroidx/media3/exoplayer/source/preload/p$g;",
        ">.b;"
    }
.end annotation


# instance fields
.field public f:Landroidx/media3/exoplayer/source/preload/l0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field final synthetic g:Landroidx/media3/exoplayer/source/preload/p;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/preload/p;Landroidx/media3/common/z0;Landroidx/media3/exoplayer/source/preload/c1;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x0,
            0x0,
            0x0
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$f;->g:Landroidx/media3/exoplayer/source/preload/p;

    .line 3
    invoke-direct {p0, p1, p2, p4, p3}, Landroidx/media3/exoplayer/source/preload/l$b;-><init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic b()Landroidx/media3/exoplayer/source/s0;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/p$f;->f()Landroidx/media3/exoplayer/source/preload/c1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public declared-synchronized e(Landroidx/media3/exoplayer/source/s0;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/preload/p$f;->f()Landroidx/media3/exoplayer/source/preload/c1;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/preload/c1;->q1()V

    .line 9
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/source/preload/l$b;->e(Landroidx/media3/exoplayer/source/s0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw p1
.end method

.method public declared-synchronized f()Landroidx/media3/exoplayer/source/preload/c1;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-super {p0}, Landroidx/media3/exoplayer/source/preload/l$b;->b()Landroidx/media3/exoplayer/source/s0;

    .line 5
    move-result-object v0

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/source/preload/c1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return-object v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw v0
.end method
