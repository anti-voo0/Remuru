.class public final synthetic Landroidx/media3/exoplayer/source/ads/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/ads/j;

.field public final synthetic b:Lcom/google/common/collect/m6;

.field public final synthetic c:Landroidx/media3/common/o4;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/ads/j;Lcom/google/common/collect/m6;Landroidx/media3/common/o4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/i;->a:Landroidx/media3/exoplayer/source/ads/j;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/ads/i;->b:Lcom/google/common/collect/m6;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/ads/i;->c:Landroidx/media3/common/o4;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/i;->a:Landroidx/media3/exoplayer/source/ads/j;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/i;->b:Lcom/google/common/collect/m6;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/ads/i;->c:Landroidx/media3/common/o4;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/source/ads/j;->v0(Landroidx/media3/exoplayer/source/ads/j;Lcom/google/common/collect/m6;Landroidx/media3/common/o4;)V

    .line 10
    return-void
.end method
