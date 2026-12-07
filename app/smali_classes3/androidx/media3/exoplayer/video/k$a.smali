.class Landroidx/media3/exoplayer/video/k$a;
.super Ljava/lang/Object;
.source "MediaCodecVideoRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/video/k;->C2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/media3/exoplayer/video/k;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/video/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/b5;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;->a:Landroidx/media3/common/m0;

    .line 5
    const/16 v2, 0x1b59

    .line 7
    invoke-static {v0, p1, v1, v2}, Landroidx/media3/exoplayer/video/k;->u2(Landroidx/media3/exoplayer/video/k;Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/video/k;->v2(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/ExoPlaybackException;)V

    .line 14
    return-void
.end method

.method public j()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/k;->s2(Landroidx/media3/exoplayer/video/k;)Landroid/view/Surface;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/video/k;->F3(II)V

    .line 16
    :cond_0
    return-void
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/k;->r2(Landroidx/media3/exoplayer/video/k;)Landroidx/media3/exoplayer/h5$c;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5$c;->b()V

    .line 12
    :cond_0
    return-void
.end method

.method public onFirstFrameRendered()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/video/k;->s2(Landroidx/media3/exoplayer/video/k;)Landroid/view/Surface;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$a;->b:Landroidx/media3/exoplayer/video/k;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/video/k;->t2(Landroidx/media3/exoplayer/video/k;)V

    .line 14
    :cond_0
    return-void
.end method
