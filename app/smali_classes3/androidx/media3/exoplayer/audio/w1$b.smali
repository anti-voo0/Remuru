.class final Landroidx/media3/exoplayer/audio/w1$b;
.super Ljava/lang/Object;
.source "MediaCodecAudioRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioSink$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/w1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/w1;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/w1;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/w1;Landroidx/media3/exoplayer/audio/w1$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/w1$b;-><init>(Landroidx/media3/exoplayer/audio/w1;)V

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/w1;->s2(Landroidx/media3/exoplayer/audio/w1;Z)Z

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/audio/f0$a;->z(J)V

    .line 16
    return-void
.end method

.method public b(I)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->x2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/mediacodec/s;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 17
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->x2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/mediacodec/s;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/s;->e(I)V

    .line 24
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 26
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->q(I)V

    .line 33
    return-void
.end method

.method public c(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->s(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    return-void
.end method

.method public d(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->t(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    .line 10
    return-void
.end method

.method public e(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->A(Z)V

    .line 10
    return-void
.end method

.method public f(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 3
    const-string v1, "Audio sink error"

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 10
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->r(Ljava/lang/Exception;)V

    .line 17
    return-void
.end method

.method public g()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/w1;->r2(Landroidx/media3/exoplayer/audio/w1;Z)Z

    .line 7
    return-void
.end method

.method public h(IJJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    move-result-object v1

    .line 7
    move v2, p1

    .line 8
    move-wide v3, p2

    .line 9
    move-wide v5, p4

    .line 10
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/f0$a;->B(IJJ)V

    .line 13
    return-void
.end method

.method public i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->w2(Landroidx/media3/exoplayer/audio/w1;)V

    .line 6
    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->v2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/h5$c;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Landroidx/media3/exoplayer/h5$c;->a()V

    .line 12
    :cond_0
    return-void
.end method

.method public k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/w1;->G2()V

    .line 6
    return-void
.end method

.method public l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1$b;->a:Landroidx/media3/exoplayer/audio/w1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->u2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/h5$c;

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
