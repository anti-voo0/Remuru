.class interface abstract Landroidx/camera/camera2/internal/q3;
.super Ljava/lang/Object;
.source "CaptureSessionInterface.java"


# virtual methods
.method public abstract b()Landroidx/camera/core/impl/z2;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract c(Landroidx/camera/core/impl/z2;Landroid/hardware/camera2/CameraDevice;Landroidx/camera/camera2/internal/n5$a;)Lcom/google/common/util/concurrent/t1;
    .param p1    # Landroidx/camera/core/impl/z2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/hardware/camera2/CameraDevice;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/camera2/internal/n5$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/z2;",
            "Landroid/hardware/camera2/CameraDevice;",
            "Landroidx/camera/camera2/internal/n5$a;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end method

.method public abstract close()V
.end method

.method public abstract d(Z)Lcom/google/common/util/concurrent/t1;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e(Landroidx/camera/core/impl/z2;)V
    .param p1    # Landroidx/camera/core/impl/z2;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract f(Ljava/util/List;)V
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/u0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract g()Z
.end method

.method public abstract h()V
.end method

.method public abstract i()Ljava/util/List;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/u0;",
            ">;"
        }
    .end annotation
.end method

.method public abstract j(Ljava/util/Map;)V
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/DeferrableSurface;",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation
.end method
