.class public final synthetic Landroidx/media3/exoplayer/source/preload/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/source/preload/l0;

.field public final synthetic b:J

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/l0;JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/j0;->a:Landroidx/media3/exoplayer/source/preload/l0;

    .line 6
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/preload/j0;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/preload/j0;->c:J

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/preload/j0;->a:Landroidx/media3/exoplayer/source/preload/l0;

    .line 3
    iget-wide v1, p0, Landroidx/media3/exoplayer/source/preload/j0;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/media3/exoplayer/source/preload/j0;->c:J

    .line 7
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/source/preload/l0;->b(Landroidx/media3/exoplayer/source/preload/l0;JJ)V

    .line 10
    return-void
.end method
