.class public final synthetic Landroidx/media3/exoplayer/drm/r0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/drm/v0;

.field public final synthetic b:I

.field public final synthetic c:[B

.field public final synthetic d:Lcom/google/common/util/concurrent/m2;

.field public final synthetic e:Landroidx/media3/common/m0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/v0;I[BLcom/google/common/util/concurrent/m2;Landroidx/media3/common/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/r0;->a:Landroidx/media3/exoplayer/drm/v0;

    .line 6
    iput p2, p0, Landroidx/media3/exoplayer/drm/r0;->b:I

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/r0;->c:[B

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/drm/r0;->d:Lcom/google/common/util/concurrent/m2;

    .line 12
    iput-object p5, p0, Landroidx/media3/exoplayer/drm/r0;->e:Landroidx/media3/common/m0;

    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/r0;->a:Landroidx/media3/exoplayer/drm/v0;

    .line 3
    iget v1, p0, Landroidx/media3/exoplayer/drm/r0;->b:I

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/r0;->c:[B

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/drm/r0;->d:Lcom/google/common/util/concurrent/m2;

    .line 9
    iget-object v4, p0, Landroidx/media3/exoplayer/drm/r0;->e:Landroidx/media3/common/m0;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/drm/v0;->d(Landroidx/media3/exoplayer/drm/v0;I[BLcom/google/common/util/concurrent/m2;Landroidx/media3/common/m0;)V

    .line 14
    return-void
.end method
