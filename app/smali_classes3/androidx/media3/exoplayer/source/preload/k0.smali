.class public final synthetic Landroidx/media3/exoplayer/source/preload/k0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/l0;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/l0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/k0;->a:Landroidx/media3/exoplayer/source/preload/l0;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/preload/k0;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/k0;->a:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/preload/k0;->b:Z

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/preload/l0;->c(Landroidx/media3/exoplayer/source/preload/l0;Z)V

    .line 8
    return-void
.end method
