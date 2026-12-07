.class public final synthetic Lorg/webrtc/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/CameraXSession;

.field public final synthetic b:Landroidx/camera/core/y;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/CameraXSession;Landroidx/camera/core/y;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/webrtc/j;->a:Lorg/webrtc/CameraXSession;

    .line 6
    iput-object p2, p0, Lorg/webrtc/j;->b:Landroidx/camera/core/y;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/webrtc/j;->a:Lorg/webrtc/CameraXSession;

    .line 3
    iget-object v1, p0, Lorg/webrtc/j;->b:Landroidx/camera/core/y;

    .line 5
    invoke-static {v0, v1}, Lorg/webrtc/CameraXSession;->a(Lorg/webrtc/CameraXSession;Landroidx/camera/core/y;)V

    .line 8
    return-void
.end method
