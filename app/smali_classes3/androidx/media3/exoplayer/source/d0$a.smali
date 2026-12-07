.class final Landroidx/media3/exoplayer/source/d0$a;
.super Landroidx/media3/exoplayer/source/a0;
.source "LoopingMediaSource.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;-><init>(Landroidx/media3/common/o4;)V

    .line 4
    return-void
.end method


# virtual methods
.method public l(IIZ)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/common/o4;->l(IIZ)I

    .line 6
    move-result p1

    .line 7
    const/4 p2, -0x1

    .line 8
    if-ne p1, p2, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 12
    invoke-virtual {p1, p3}, Landroidx/media3/common/o4;->h(Z)I

    .line 15
    move-result p1

    .line 16
    :cond_0
    return p1
.end method

.method public u(IIZ)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/common/o4;->u(IIZ)I

    .line 6
    move-result p1

    .line 7
    const/4 p2, -0x1

    .line 8
    if-ne p1, p2, :cond_0

    .line 10
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 12
    invoke-virtual {p1, p3}, Landroidx/media3/common/o4;->j(Z)I

    .line 15
    move-result p1

    .line 16
    :cond_0
    return p1
.end method
