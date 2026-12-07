.class public final synthetic Lorg/webrtc/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lorg/webrtc/EglThread$RenderUpdate;


# instance fields
.field public final synthetic a:Lorg/webrtc/EglRenderer;

.field public final synthetic b:Lorg/webrtc/VideoFrame;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/EglRenderer;Lorg/webrtc/VideoFrame;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/webrtc/d0;->a:Lorg/webrtc/EglRenderer;

    .line 6
    iput-object p2, p0, Lorg/webrtc/d0;->b:Lorg/webrtc/VideoFrame;

    .line 8
    iput-wide p3, p0, Lorg/webrtc/d0;->c:J

    .line 10
    return-void
.end method


# virtual methods
.method public final update(Z)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lorg/webrtc/d0;->a:Lorg/webrtc/EglRenderer;

    .line 3
    iget-object v1, p0, Lorg/webrtc/d0;->b:Lorg/webrtc/VideoFrame;

    .line 5
    iget-wide v2, p0, Lorg/webrtc/d0;->c:J

    .line 7
    invoke-static {v0, v1, v2, v3, p1}, Lorg/webrtc/EglRenderer;->g(Lorg/webrtc/EglRenderer;Lorg/webrtc/VideoFrame;JZ)V

    .line 10
    return-void
.end method
