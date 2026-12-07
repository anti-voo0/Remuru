.class interface abstract Landroidx/media3/exoplayer/mediacodec/v;
.super Ljava/lang/Object;
.source "MediaCodecBufferEnqueuer.java"


# virtual methods
.method public abstract a(IILandroidx/media3/decoder/c;JI)V
.end method

.method public abstract b()V
.end method

.method public abstract c()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract flush()V
.end method

.method public abstract queueInputBuffer(IIIJI)V
.end method

.method public abstract setParameters(Landroid/os/Bundle;)V
.end method

.method public abstract shutdown()V
.end method

.method public abstract start()V
.end method
