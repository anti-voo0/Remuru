.class public final synthetic Landroidx/camera/camera2/internal/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/y$b;

.field public final synthetic b:Landroid/hardware/camera2/TotalCaptureResult;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/y$b;Landroid/hardware/camera2/TotalCaptureResult;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/z;->a:Landroidx/camera/camera2/internal/y$b;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/z;->b:Landroid/hardware/camera2/TotalCaptureResult;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/z;->a:Landroidx/camera/camera2/internal/y$b;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/z;->b:Landroid/hardware/camera2/TotalCaptureResult;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/y$b;->a(Landroidx/camera/camera2/internal/y$b;Landroid/hardware/camera2/TotalCaptureResult;)V

    .line 8
    return-void
.end method
