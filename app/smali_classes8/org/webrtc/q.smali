.class public final synthetic Lorg/webrtc/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/camera/core/u2$c;


# instance fields
.field public final synthetic a:Lorg/webrtc/CameraXSession;

.field public final synthetic b:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/CameraXSession;Ljava/util/concurrent/Executor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/webrtc/q;->a:Lorg/webrtc/CameraXSession;

    .line 6
    iput-object p2, p0, Lorg/webrtc/q;->b:Ljava/util/concurrent/Executor;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/camera/core/r3;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/webrtc/q;->a:Lorg/webrtc/CameraXSession;

    .line 3
    iget-object v1, p0, Lorg/webrtc/q;->b:Ljava/util/concurrent/Executor;

    .line 5
    invoke-static {v0, v1, p1}, Lorg/webrtc/CameraXSession;->d(Lorg/webrtc/CameraXSession;Ljava/util/concurrent/Executor;Landroidx/camera/core/r3;)V

    .line 8
    return-void
.end method
