.class public final synthetic Landroidx/camera/camera2/internal/f4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/r4;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/concurrent/futures/d$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/r4;ZLandroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/f4;->a:Landroidx/camera/camera2/internal/r4;

    .line 6
    iput-boolean p2, p0, Landroidx/camera/camera2/internal/f4;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/f4;->c:Landroidx/concurrent/futures/d$a;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/f4;->a:Landroidx/camera/camera2/internal/r4;

    .line 3
    iget-boolean v1, p0, Landroidx/camera/camera2/internal/f4;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/f4;->c:Landroidx/concurrent/futures/d$a;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/r4;->b(Landroidx/camera/camera2/internal/r4;ZLandroidx/concurrent/futures/d$a;)V

    .line 10
    return-void
.end method
