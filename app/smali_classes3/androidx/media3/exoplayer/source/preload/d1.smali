.class public final synthetic Landroidx/media3/exoplayer/source/preload/d1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/c1$e;

.field public final synthetic b:Landroidx/media3/exoplayer/source/r0;

.field public final synthetic c:Landroidx/media3/exoplayer/source/s0$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/d1;->a:Landroidx/media3/exoplayer/source/preload/c1$e;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/d1;->b:Landroidx/media3/exoplayer/source/r0;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/d1;->c:Landroidx/media3/exoplayer/source/s0$b;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/d1;->a:Landroidx/media3/exoplayer/source/preload/c1$e;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/d1;->b:Landroidx/media3/exoplayer/source/r0;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/d1;->c:Landroidx/media3/exoplayer/source/s0$b;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/source/preload/c1$e;->b(Landroidx/media3/exoplayer/source/preload/c1$e;Landroidx/media3/exoplayer/source/r0;Landroidx/media3/exoplayer/source/s0$b;)V

    .line 10
    return-void
.end method
