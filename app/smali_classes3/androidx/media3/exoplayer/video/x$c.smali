.class abstract Landroidx/media3/exoplayer/video/x$c;
.super Ljava/lang/Object;
.source "VideoFrameReleaseHelper.java"

# interfaces
.implements Landroid/hardware/display/DisplayManager$DisplayListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "c"
.end annotation


# instance fields
.field final a:Landroid/view/Choreographer;

.field final b:Landroid/hardware/display/DisplayManager;

.field volatile c:J

.field volatile d:J


# direct methods
.method private constructor <init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/video/x$c;->a:Landroid/view/Choreographer;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/video/x$c;->b:Landroid/hardware/display/DisplayManager;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/x$c;->c:J

    .line 6
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/x$c;->d:J

    return-void
.end method

.method synthetic constructor <init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;Landroidx/media3/exoplayer/video/x$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/video/x$c;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;)V

    return-void
.end method

.method static synthetic a(Landroid/content/Context;)Landroidx/media3/exoplayer/video/x$c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/video/x$c;->b(Landroid/content/Context;)Landroidx/media3/exoplayer/video/x$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static b(Landroid/content/Context;)Landroidx/media3/exoplayer/video/x$c;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "display"

    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/hardware/display/DisplayManager;

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    :try_start_0
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 16
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    const/16 v3, 0x21

    .line 21
    if-lt v2, v3, :cond_1

    .line 23
    new-instance v2, Landroidx/media3/exoplayer/video/x$e;

    .line 25
    invoke-direct {v2, v1, p0, v0}, Landroidx/media3/exoplayer/video/x$e;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;Landroidx/media3/exoplayer/video/x$a;)V

    .line 28
    return-object v2

    .line 29
    :cond_1
    new-instance v2, Landroidx/media3/exoplayer/video/x$d;

    .line 31
    invoke-direct {v2, v1, p0, v0}, Landroidx/media3/exoplayer/video/x$c;-><init>(Landroid/view/Choreographer;Landroid/hardware/display/DisplayManager;Landroidx/media3/exoplayer/video/x$a;)V

    .line 34
    return-object v2

    .line 35
    :catch_0
    move-exception p0

    .line 36
    const-string v1, "VideoFrameReleaseHelper"

    .line 38
    const-string v2, "Vsync sampling disabled due to platform error"

    .line 40
    invoke-static {v1, v2, p0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 43
    return-object v0
.end method


# virtual methods
.method c()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$c;->b:Landroid/hardware/display/DisplayManager;

    .line 3
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, p0, v1}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V

    .line 10
    return-void
.end method

.method d()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x$c;->b:Landroid/hardware/display/DisplayManager;

    .line 3
    invoke-virtual {v0, p0}, Landroid/hardware/display/DisplayManager;->unregisterDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;)V

    .line 6
    return-void
.end method

.method public final onDisplayAdded(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public final onDisplayRemoved(I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
