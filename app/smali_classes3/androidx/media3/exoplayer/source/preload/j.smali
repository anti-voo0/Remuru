.class public final synthetic Landroidx/media3/exoplayer/source/preload/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/l;

.field public final synthetic b:Landroidx/media3/exoplayer/source/s0;

.field public final synthetic c:Lcom/google/common/base/k0;

.field public final synthetic d:Landroidx/media3/exoplayer/source/preload/PreloadException;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/j;->a:Landroidx/media3/exoplayer/source/preload/l;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/j;->b:Landroidx/media3/exoplayer/source/s0;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/j;->c:Lcom/google/common/base/k0;

    .line 10
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/j;->d:Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/j;->a:Landroidx/media3/exoplayer/source/preload/l;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/j;->b:Landroidx/media3/exoplayer/source/s0;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/j;->c:Lcom/google/common/base/k0;

    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/j;->d:Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/preload/l;->j(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 12
    return-void
.end method
