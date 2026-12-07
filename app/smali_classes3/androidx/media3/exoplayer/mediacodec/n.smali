.class public Landroidx/media3/exoplayer/mediacodec/n;
.super Ljava/lang/Object;
.source "ForwardingMediaCodecAdapter.java"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/u;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/mediacodec/u;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/mediacodec/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 6
    return-void
.end method


# virtual methods
.method public a(IILandroidx/media3/decoder/c;JI)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    move v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->a(IILandroidx/media3/decoder/c;JI)V

    .line 11
    return-void
.end method

.method public b(Ljava/util/List;)V
    .locals 1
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

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->b(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->c()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->d(Ljava/lang/Runnable;)V

    .line 6
    return-void
.end method

.method public e(IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/u;->e(IJ)V

    .line 6
    return-void
.end method

.method public f(Landroid/media/MediaCodec$BufferInfo;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->f(Landroid/media/MediaCodec$BufferInfo;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public flush()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->flush()V

    .line 6
    return-void
.end method

.method public g(Landroidx/media3/exoplayer/mediacodec/u$c;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->g(Landroidx/media3/exoplayer/mediacodec/u$c;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getInputBuffer(I)Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getMetrics()Landroid/os/PersistableBundle;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->getMetrics()Landroid/os/PersistableBundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getOutputBuffer(I)Ljava/nio/ByteBuffer;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getOutputFormat()Landroid/media/MediaFormat;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->getOutputFormat()Landroid/media/MediaFormat;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/mediacodec/u$d;Landroid/os/Handler;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/u;->h(Landroidx/media3/exoplayer/mediacodec/u$d;Landroid/os/Handler;)V

    .line 6
    return-void
.end method

.method public i(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->i(I)V

    .line 6
    return-void
.end method

.method public j()V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x23
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->j()V

    .line 6
    return-void
.end method

.method public k(Ljava/util/List;)V
    .locals 1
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

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->k(Ljava/util/List;)V

    .line 6
    return-void
.end method

.method public l(Landroid/view/Surface;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->l(Landroid/view/Surface;)V

    .line 6
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->m()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public queueInputBuffer(IIIJI)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move-wide v4, p4

    .line 7
    move v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->queueInputBuffer(IIIJI)V

    .line 11
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->release()V

    .line 6
    return-void
.end method

.method public releaseOutputBuffer(IZ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 6
    return-void
.end method

.method public setParameters(Landroid/os/Bundle;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/n;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 6
    return-void
.end method
