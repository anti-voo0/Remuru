.class final Landroidx/media3/ui/PlayerView$i;
.super Ljava/lang/Object;
.source "PlayerView.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x22
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/ui/PlayerView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "i"
.end annotation


# instance fields
.field a:Landroid/window/SurfaceSyncGroup;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/ui/PlayerView$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/media3/ui/PlayerView$i;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroidx/media3/ui/PlayerView$i;Landroid/view/SurfaceView;Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-static {p1}, Landroidx/media3/ui/o0;->a(Landroid/view/SurfaceView;)Landroid/view/AttachedSurfaceControl;

    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    const-string v0, "exo-sync-b-334901521"

    .line 13
    invoke-static {v0}, Landroidx/media3/ui/r0;->a(Ljava/lang/String;)Landroid/window/SurfaceSyncGroup;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/media3/ui/PlayerView$i;->a:Landroid/window/SurfaceSyncGroup;

    .line 19
    new-instance p0, Landroidx/camera/camera2/internal/p;

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    invoke-static {v0, p1, p0}, Landroidx/media3/ui/p0;->a(Landroid/window/SurfaceSyncGroup;Landroid/view/AttachedSurfaceControl;Ljava/lang/Runnable;)Z

    .line 27
    move-result p0

    .line 28
    invoke-static {p0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 31
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 34
    invoke-static {}, Landroidx/media3/ui/s0;->a()Landroid/view/SurfaceControl$Transaction;

    .line 37
    move-result-object p0

    .line 38
    invoke-static {p1, p0}, Landroidx/media3/ui/q0;->a(Landroid/view/AttachedSurfaceControl;Landroid/view/SurfaceControl$Transaction;)Z

    .line 41
    return-void
.end method

.method public static synthetic b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic c()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/PlayerView$i;->a:Landroid/window/SurfaceSyncGroup;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/media3/ui/n0;->a(Landroid/window/SurfaceSyncGroup;)V

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/media3/ui/PlayerView$i;->a:Landroid/window/SurfaceSyncGroup;

    .line 11
    :cond_0
    return-void
.end method

.method public e(Landroid/os/Handler;Landroid/view/SurfaceView;Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/ui/t0;

    .line 3
    invoke-direct {v0, p0, p2, p3}, Landroidx/media3/ui/t0;-><init>(Landroidx/media3/ui/PlayerView$i;Landroid/view/SurfaceView;Ljava/lang/Runnable;)V

    .line 6
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    return-void
.end method
