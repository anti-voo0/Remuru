.class public final synthetic Landroidx/media3/exoplayer/source/preload/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/l;

.field public final synthetic b:Landroidx/media3/exoplayer/source/s0;

.field public final synthetic c:Lcom/google/common/base/k0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/b;->a:Landroidx/media3/exoplayer/source/preload/l;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/b;->b:Landroidx/media3/exoplayer/source/s0;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/b;->c:Lcom/google/common/base/k0;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/b;->a:Landroidx/media3/exoplayer/source/preload/l;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/b;->b:Landroidx/media3/exoplayer/source/s0;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/b;->c:Lcom/google/common/base/k0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/source/preload/l;->h(Landroidx/media3/exoplayer/source/preload/l;Landroidx/media3/exoplayer/source/s0;Lcom/google/common/base/k0;)V

    .line 10
    return-void
.end method
