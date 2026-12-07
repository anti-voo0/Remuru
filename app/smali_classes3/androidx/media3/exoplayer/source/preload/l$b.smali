.class public Landroidx/media3/exoplayer/source/preload/l$b;
.super Ljava/lang/Object;
.source "BasePreloadManager.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Landroidx/media3/exoplayer/source/preload/l<",
        "TT;TPreloadStatusT;>.b;>;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/z0;

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private c:Landroidx/media3/exoplayer/source/s0;

.field private d:Z

.field final synthetic e:Landroidx/media3/exoplayer/source/preload/l;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/common/z0;Ljava/lang/Object;Landroidx/media3/exoplayer/source/s0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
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

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/z0;",
            "TT;",
            "Landroidx/media3/exoplayer/source/s0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l$b;->e:Landroidx/media3/exoplayer/source/preload/l;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/l$b;->a:Landroidx/media3/common/z0;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/l$b;->b:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/l$b;->c:Landroidx/media3/exoplayer/source/s0;

    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/source/preload/l$b;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/preload/l<",
            "TT;TPreloadStatusT;>.b;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->e:Landroidx/media3/exoplayer/source/preload/l;

    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/source/preload/l;->b:Landroidx/media3/exoplayer/source/preload/g1;

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/l$b;->b:Ljava/lang/Object;

    .line 7
    iget-object p1, p1, Landroidx/media3/exoplayer/source/preload/l$b;->b:Ljava/lang/Object;

    .line 9
    invoke-interface {v0, v1, p1}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public declared-synchronized b()Landroidx/media3/exoplayer/source/s0;
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->c:Landroidx/media3/exoplayer/source/s0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->d:Z

    .line 3
    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/source/preload/l$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/preload/l$b;->a(Landroidx/media3/exoplayer/source/preload/l$b;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/preload/l$b;->d:Z

    .line 4
    return-void
.end method

.method public declared-synchronized e(Landroidx/media3/exoplayer/source/s0;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l$b;->c:Landroidx/media3/exoplayer/source/s0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method
