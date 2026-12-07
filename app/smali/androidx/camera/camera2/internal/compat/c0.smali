.class Landroidx/camera/camera2/internal/compat/c0;
.super Landroidx/camera/camera2/internal/compat/g0;
.source "CameraDeviceCompatApi23Impl.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x17
.end annotation


# direct methods
.method constructor <init>(Landroid/hardware/camera2/CameraDevice;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Landroid/hardware/camera2/CameraDevice;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/camera/camera2/internal/compat/g0;-><init>(Landroid/hardware/camera2/CameraDevice;Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method static h(Landroid/hardware/camera2/CameraDevice;Landroid/os/Handler;)Landroidx/camera/camera2/internal/compat/c0;
    .locals 2
    .param p0    # Landroid/hardware/camera2/CameraDevice;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/camera2/internal/compat/c0;

    .line 3
    new-instance v1, Landroidx/camera/camera2/internal/compat/g0$a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/camera/camera2/internal/compat/g0$a;-><init>(Landroid/os/Handler;)V

    .line 8
    invoke-direct {v0, p0, v1}, Landroidx/camera/camera2/internal/compat/g0;-><init>(Landroid/hardware/camera2/CameraDevice;Ljava/lang/Object;)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public b(Landroidx/camera/camera2/internal/compat/params/q;)V
    .locals 4
    .param p1    # Landroidx/camera/camera2/internal/compat/params/q;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/camera2/internal/compat/CameraAccessExceptionCompat;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/compat/g0;->a:Landroid/hardware/camera2/CameraDevice;

    .line 3
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/compat/g0;->d(Landroid/hardware/camera2/CameraDevice;Landroidx/camera/camera2/internal/compat/params/q;)V

    .line 6
    new-instance v0, Landroidx/camera/camera2/internal/compat/c$c;

    .line 8
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/compat/params/q;->a()Ljava/util/concurrent/Executor;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/compat/params/q;->f()Landroid/hardware/camera2/CameraCaptureSession$StateCallback;

    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v0, v1, v2}, Landroidx/camera/camera2/internal/compat/c$c;-><init>(Ljava/util/concurrent/Executor;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;)V

    .line 19
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/compat/params/q;->c()Ljava/util/List;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, Landroidx/camera/camera2/internal/compat/g0;->g(Ljava/util/List;)Ljava/util/List;

    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Landroidx/camera/camera2/internal/compat/g0;->b:Ljava/lang/Object;

    .line 29
    check-cast v2, Landroidx/camera/camera2/internal/compat/g0$a;

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    iget-object v2, v2, Landroidx/camera/camera2/internal/compat/g0$a;->a:Landroid/os/Handler;

    .line 36
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/compat/params/q;->b()Landroidx/camera/camera2/internal/compat/params/j;

    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_0

    .line 42
    :try_start_0
    invoke-virtual {v3}, Landroidx/camera/camera2/internal/compat/params/j;->e()Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/hardware/camera2/params/InputConfiguration;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    iget-object v3, p0, Landroidx/camera/camera2/internal/compat/g0;->a:Landroid/hardware/camera2/CameraDevice;

    .line 53
    invoke-virtual {v3, p1, v1, v0, v2}, Landroid/hardware/camera2/CameraDevice;->createReprocessableCaptureSession(Landroid/hardware/camera2/params/InputConfiguration;Ljava/util/List;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;Landroid/os/Handler;)V

    .line 56
    return-void

    .line 57
    :catch_0
    move-exception p1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/compat/params/q;->e()I

    .line 62
    move-result p1

    .line 63
    const/4 v3, 0x1

    .line 64
    if-ne p1, v3, :cond_1

    .line 66
    iget-object p1, p0, Landroidx/camera/camera2/internal/compat/g0;->a:Landroid/hardware/camera2/CameraDevice;

    .line 68
    invoke-virtual {p1, v1, v0, v2}, Landroid/hardware/camera2/CameraDevice;->createConstrainedHighSpeedCaptureSession(Ljava/util/List;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;Landroid/os/Handler;)V

    .line 71
    return-void

    .line 72
    :cond_1
    iget-object p1, p0, Landroidx/camera/camera2/internal/compat/g0;->a:Landroid/hardware/camera2/CameraDevice;

    .line 74
    invoke-virtual {p0, p1, v1, v0, v2}, Landroidx/camera/camera2/internal/compat/g0;->f(Landroid/hardware/camera2/CameraDevice;Ljava/util/List;Landroid/hardware/camera2/CameraCaptureSession$StateCallback;Landroid/os/Handler;)V
    :try_end_0
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    return-void

    .line 78
    :goto_0
    invoke-static {p1}, Landroidx/camera/camera2/internal/compat/CameraAccessExceptionCompat;->f(Landroid/hardware/camera2/CameraAccessException;)Landroidx/camera/camera2/internal/compat/CameraAccessExceptionCompat;

    .line 81
    move-result-object p1

    .line 82
    throw p1
.end method
