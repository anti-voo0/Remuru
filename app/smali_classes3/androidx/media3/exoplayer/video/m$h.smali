.class final Landroidx/media3/exoplayer/video/m$h;
.super Ljava/lang/Object;
.source "PlaybackVideoGraphWrapper.java"

# interfaces
.implements Landroidx/media3/common/util/e1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/util/e1;

.field private final b:J


# direct methods
.method public constructor <init>(Landroidx/media3/common/util/e1;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/m$h;->a:Landroidx/media3/common/util/e1;

    .line 6
    iput-wide p2, p0, Landroidx/media3/exoplayer/video/m$h;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method public a()J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$h;->a:Landroidx/media3/common/util/e1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/e1;->a()J

    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long v4, v0, v2

    .line 14
    if-nez v4, :cond_0

    .line 16
    return-wide v2

    .line 17
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/m$h;->b:J

    .line 19
    add-long/2addr v0, v2

    .line 20
    return-wide v0
.end method

.method public b()Landroidx/media3/common/util/e1;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/video/m$h;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/m$h;->a:Landroidx/media3/common/util/e1;

    .line 5
    invoke-interface {v1}, Landroidx/media3/common/util/e1;->b()Landroidx/media3/common/util/e1;

    .line 8
    move-result-object v1

    .line 9
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/m$h;->b:J

    .line 11
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/video/m$h;-><init>(Landroidx/media3/common/util/e1;J)V

    .line 14
    return-object v0
.end method

.method public hasNext()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$h;->a:Landroidx/media3/common/util/e1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/e1;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public next()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/m$h;->a:Landroidx/media3/common/util/e1;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/e1;->next()J

    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/m$h;->b:J

    .line 9
    add-long/2addr v0, v2

    .line 10
    return-wide v0
.end method
