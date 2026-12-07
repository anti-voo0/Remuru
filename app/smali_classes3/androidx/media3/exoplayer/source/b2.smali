.class public final Landroidx/media3/exoplayer/source/b2;
.super Landroidx/media3/exoplayer/source/a0;
.source "TimelineWithUpdatedMediaItem.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final f:Landroidx/media3/common/z0;


# direct methods
.method private constructor <init>(Landroidx/media3/common/o4;Landroidx/media3/common/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;-><init>(Landroidx/media3/common/o4;)V

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/source/b2;->f:Landroidx/media3/common/z0;

    .line 6
    return-void
.end method

.method public static D(Landroidx/media3/common/o4;Landroidx/media3/common/z0;)Landroidx/media3/exoplayer/source/b2;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/media3/exoplayer/source/b2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/media3/exoplayer/source/b2;

    .line 7
    check-cast p0, Landroidx/media3/exoplayer/source/b2;

    .line 9
    iget-object p0, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/common/o4;

    .line 11
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/b2;-><init>(Landroidx/media3/common/o4;Landroidx/media3/common/z0;)V

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/source/b2;

    .line 17
    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/source/b2;-><init>(Landroidx/media3/common/o4;Landroidx/media3/common/z0;)V

    .line 20
    return-object v0
.end method


# virtual methods
.method public x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/a0;->x(ILandroidx/media3/common/o4$d;J)Landroidx/media3/common/o4$d;

    .line 4
    iget-object p1, p0, Landroidx/media3/exoplayer/source/b2;->f:Landroidx/media3/common/z0;

    .line 6
    iput-object p1, p2, Landroidx/media3/common/o4$d;->c:Landroidx/media3/common/z0;

    .line 8
    iget-object p1, p1, Landroidx/media3/common/z0;->b:Landroidx/media3/common/z0$h;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p1, Landroidx/media3/common/z0$h;->i:Ljava/lang/Object;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iput-object p1, p2, Landroidx/media3/common/o4$d;->b:Ljava/lang/Object;

    .line 18
    return-object p2
.end method
