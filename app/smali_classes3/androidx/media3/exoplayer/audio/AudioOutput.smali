.class public interface abstract Landroidx/media3/exoplayer/audio/AudioOutput;
.super Ljava/lang/Object;
.source "AudioOutput.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;,
        Landroidx/media3/exoplayer/audio/AudioOutput$a;
    }
.end annotation


# virtual methods
.method public abstract c(Landroidx/media3/common/l1;)V
.end method

.method public abstract d()Landroidx/media3/common/l1;
.end method

.method public e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public abstract flush()V
.end method

.method public abstract g(F)V
.end method

.method public abstract i(Landroid/media/AudioDeviceInfo;)V
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract j()J
.end method

.method public abstract k(II)V
.end method

.method public abstract l()Z
.end method

.method public m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Z
    .locals 0
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;->equals(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public abstract n(I)V
.end method

.method public abstract o()V
.end method

.method public abstract p(Ljava/nio/ByteBuffer;IJ)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;
        }
    .end annotation
.end method

.method public abstract pause()V
.end method

.method public abstract play()V
.end method

.method public abstract q(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
.end method

.method public abstract r(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
.end method

.method public abstract release()V
.end method

.method public abstract s()I
.end method

.method public abstract stop()V
.end method

.method public abstract t()I
.end method

.method public abstract u(F)V
.end method

.method public abstract v()Z
.end method

.method public abstract w()J
.end method
