.class public final synthetic Landroidx/camera/core/imagecapture/e1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/imagecapture/f1;

.field public final synthetic b:Landroidx/camera/core/ImageCaptureException;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/imagecapture/f1;Landroidx/camera/core/ImageCaptureException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/imagecapture/e1;->a:Landroidx/camera/core/imagecapture/f1;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/imagecapture/e1;->b:Landroidx/camera/core/ImageCaptureException;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/imagecapture/e1;->a:Landroidx/camera/core/imagecapture/f1;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/imagecapture/e1;->b:Landroidx/camera/core/ImageCaptureException;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/imagecapture/f1;->a(Landroidx/camera/core/imagecapture/f1;Landroidx/camera/core/ImageCaptureException;)V

    .line 8
    return-void
.end method
