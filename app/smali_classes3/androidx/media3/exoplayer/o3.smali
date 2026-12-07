.class public final synthetic Landroidx/media3/exoplayer/o3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/exoplayer/video/u;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/r3;

.field public final synthetic b:Landroidx/media3/exoplayer/video/u;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/r3;Landroidx/media3/exoplayer/video/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/o3;->a:Landroidx/media3/exoplayer/r3;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/o3;->b:Landroidx/media3/exoplayer/video/u;

    .line 8
    return-void
.end method


# virtual methods
.method public final j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/o3;->a:Landroidx/media3/exoplayer/r3;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/o3;->b:Landroidx/media3/exoplayer/video/u;

    .line 5
    move-wide v2, p1

    .line 6
    move-wide v4, p3

    .line 7
    move-object v6, p5

    .line 8
    move-object v7, p6

    .line 9
    invoke-static/range {v0 .. v7}, Landroidx/media3/exoplayer/r3;->k(Landroidx/media3/exoplayer/r3;Landroidx/media3/exoplayer/video/u;JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 12
    return-void
.end method
