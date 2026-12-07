.class public final synthetic Landroidx/camera/core/imagecapture/r0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Landroidx/camera/core/imagecapture/t0;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/imagecapture/t0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/imagecapture/r0;->a:Landroidx/camera/core/imagecapture/t0;

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/imagecapture/r0;->a:Landroidx/camera/core/imagecapture/t0;

    .line 3
    invoke-static {v0, p1}, Landroidx/camera/core/imagecapture/t0;->i(Landroidx/camera/core/imagecapture/t0;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 6
    const-string p1, "CaptureCompleteFuture"

    .line 8
    return-object p1
.end method
