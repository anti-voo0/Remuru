.class public interface abstract Landroidx/media3/exoplayer/mediacodec/u;
.super Ljava/lang/Object;
.source "MediaCodecAdapter.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/mediacodec/u$c;,
        Landroidx/media3/exoplayer/mediacodec/u$d;,
        Landroidx/media3/exoplayer/mediacodec/u$b;,
        Landroidx/media3/exoplayer/mediacodec/u$a;
    }
.end annotation


# virtual methods
.method public abstract a(IILandroidx/media3/decoder/c;JI)V
.end method

.method public abstract b(Ljava/util/List;)V
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract c()Z
.end method

.method public d(Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 4
    return-void
.end method

.method public abstract e(IJ)V
.end method

.method public abstract f(Landroid/media/MediaCodec$BufferInfo;)I
.end method

.method public abstract flush()V
.end method

.method public g(Landroidx/media3/exoplayer/mediacodec/u$c;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract getInputBuffer(I)Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract getMetrics()Landroid/os/PersistableBundle;
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation
.end method

.method public abstract getOutputBuffer(I)Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end method

.method public abstract getOutputFormat()Landroid/media/MediaFormat;
.end method

.method public abstract h(Landroidx/media3/exoplayer/mediacodec/u$d;Landroid/os/Handler;)V
.end method

.method public abstract i(I)V
.end method

.method public abstract j()V
    .annotation build Landroidx/annotation/x0;
        value = 0x23
    .end annotation
.end method

.method public abstract k(Ljava/util/List;)V
    .annotation build Landroidx/annotation/x0;
        value = 0x1f
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract l(Landroid/view/Surface;)V
.end method

.method public abstract m()I
.end method

.method public abstract queueInputBuffer(IIIJI)V
.end method

.method public abstract release()V
.end method

.method public abstract releaseOutputBuffer(IZ)V
.end method

.method public abstract setParameters(Landroid/os/Bundle;)V
.end method
