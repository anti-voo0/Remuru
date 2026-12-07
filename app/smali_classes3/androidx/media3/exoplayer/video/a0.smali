.class public final synthetic Landroidx/media3/exoplayer/video/a0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static bridge synthetic a(Landroid/view/Choreographer$FrameData;)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/Choreographer$FrameData;->getFrameTimeNanos()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method
