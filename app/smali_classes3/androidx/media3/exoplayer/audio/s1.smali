.class public Landroidx/media3/exoplayer/audio/s1;
.super Ljava/lang/Object;
.source "ForwardingAudioOutput.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioOutput;


# instance fields
.field private final a:Landroidx/media3/exoplayer/audio/AudioOutput;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutput;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 6
    return-void
.end method


# virtual methods
.method public c(Landroidx/media3/common/l1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->c(Landroidx/media3/common/l1;)V

    .line 6
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->d()Landroidx/media3/common/l1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e(Landroidx/media3/exoplayer/analytics/j4;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->e(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 6
    return-void
.end method

.method public flush()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->flush()V

    .line 6
    return-void
.end method

.method public g(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->g(F)V

    .line 6
    return-void
.end method

.method public i(Landroid/media/AudioDeviceInfo;)V
    .locals 1
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->i(Landroid/media/AudioDeviceInfo;)V

    .line 6
    return-void
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->j()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public k(II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioOutput;->k(II)V

    .line 6
    return-void
.end method

.method public l()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->l()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Z
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/AudioOutput;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public n(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->n(I)V

    .line 6
    return-void
.end method

.method public o()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->o()V

    .line 6
    return-void
.end method

.method public p(Ljava/nio/ByteBuffer;IJ)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutput$WriteException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/audio/AudioOutput;->p(Ljava/nio/ByteBuffer;IJ)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public pause()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->pause()V

    .line 6
    return-void
.end method

.method public play()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->play()V

    .line 6
    return-void
.end method

.method public q(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->q(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V

    .line 6
    return-void
.end method

.method public r(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->r(Landroidx/media3/exoplayer/audio/AudioOutput$a;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->release()V

    .line 6
    return-void
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->s()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public stop()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->stop()V

    .line 6
    return-void
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->t()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput;->u(F)V

    .line 6
    return-void
.end method

.method public v()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->v()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public w()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/s1;->a:Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutput;->w()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
