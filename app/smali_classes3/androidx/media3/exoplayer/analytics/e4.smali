.class public final synthetic Landroidx/media3/exoplayer/analytics/e4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/analytics/f4;

.field public final synthetic b:Landroid/media/metrics/PlaybackStateEvent;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackStateEvent;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/e4;->a:Landroidx/media3/exoplayer/analytics/f4;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/e4;->b:Landroid/media/metrics/PlaybackStateEvent;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/analytics/e4;->a:Landroidx/media3/exoplayer/analytics/f4;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/e4;->b:Landroid/media/metrics/PlaybackStateEvent;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/analytics/f4;->J0(Landroidx/media3/exoplayer/analytics/f4;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 8
    return-void
.end method
