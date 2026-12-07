.class final Landroidx/media3/exoplayer/video/x$e;
.super Landroidx/media3/exoplayer/video/x$c;
.source "VideoFrameReleaseHelper.java"

# interfaces
.implements Landroid/view/Choreographer$VsyncCallback;


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x21
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field private final e:Landroid/os/Handler;


# direct methods
.method private constructor <init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/video/x$c;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;Landroidx/media3/exoplayer/video/x$a;)V

    .line 3
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/video/x$e;->e:Landroid/os/Handler;

    return-void
.end method

.method synthetic constructor <init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;Landroidx/media3/exoplayer/video/x$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/video/x$e;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V

    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/video/x$e;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$c;->a:Landroid/view/Choreographer;

    .line 3
    invoke-static {v0, p0}, Landroidx/media3/exoplayer/video/z;->a(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 6
    return-void
.end method


# virtual methods
.method c()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/video/x$c;->c()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$c;->a:Landroid/view/Choreographer;

    .line 6
    invoke-static {v0, p0}, Landroidx/media3/exoplayer/video/z;->a(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 9
    return-void
.end method

.method d()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/video/x$c;->d()V

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$e;->e:Landroid/os/Handler;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$c;->a:Landroid/view/Choreographer;

    .line 12
    invoke-static {v0, p0}, Landroidx/media3/exoplayer/video/d0;->a(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 15
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x$c;->c:J

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x$c;->d:J

    .line 24
    return-void
.end method

.method public onDisplayChanged(I)V
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x$c;->a:Landroid/view/Choreographer;

    .line 5
    invoke-static {p1, p0}, Landroidx/media3/exoplayer/video/z;->a(Landroid/view/Choreographer;Landroid/view/Choreographer$VsyncCallback;)V

    .line 8
    :cond_0
    return-void
.end method

.method public onVsync(Landroid/view/Choreographer$FrameData;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/video/a0;->a(Landroid/view/Choreographer$FrameData;)J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x$c;->c:J

    .line 7
    invoke-static {p1}, Landroidx/media3/exoplayer/video/b0;->a(Landroid/view/Choreographer$FrameData;)[Landroid/view/Choreographer$FrameTimeline;

    .line 10
    move-result-object p1

    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x2

    .line 13
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 18
    if-lt v0, v1, :cond_1

    .line 20
    const/4 v0, 0x1

    .line 21
    aget-object v0, p1, v0

    .line 23
    invoke-static {v0}, Landroidx/media3/exoplayer/video/c0;->a(Landroid/view/Choreographer$FrameTimeline;)J

    .line 26
    move-result-wide v0

    .line 27
    const/4 v4, 0x0

    .line 28
    aget-object p1, p1, v4

    .line 30
    invoke-static {p1}, Landroidx/media3/exoplayer/video/c0;->a(Landroid/view/Choreographer$FrameTimeline;)J

    .line 33
    move-result-wide v4

    .line 34
    sub-long/2addr v0, v4

    .line 35
    const-wide/16 v4, 0x0

    .line 37
    cmp-long p1, v0, v4

    .line 39
    if-nez p1, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-wide v2, v0

    .line 43
    :goto_0
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/x$c;->d:J

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/x$c;->d:J

    .line 48
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x$e;->e:Landroid/os/Handler;

    .line 50
    new-instance v0, Landroidx/media3/exoplayer/video/e0;

    .line 52
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/video/e0;-><init>(Landroidx/media3/exoplayer/video/x$e;)V

    .line 55
    const-wide/16 v1, 0x1f4

    .line 57
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 60
    return-void
.end method
