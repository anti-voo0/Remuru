.class final Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutput.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/f1$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)V

    return-void
.end method

.method public static synthetic e(JLandroidx/media3/exoplayer/audio/AudioOutput$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p2, p0, p1}, Landroidx/media3/exoplayer/audio/AudioOutput$a;->a(J)V

    .line 4
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/util/b0;->k()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 15
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;

    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Landroidx/media3/exoplayer/audio/s0;

    .line 21
    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/audio/s0;-><init>(J)V

    .line 24
    const/4 p1, -0x1

    .line 25
    invoke-virtual {v0, p1, v1}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 28
    :cond_0
    return-void
.end method

.method public b(JJJJ)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "Spurious audio timestamp (frame position mismatch): "

    .line 3
    const-string v1, ", "

    .line 5
    invoke-static {v0, p1, p2, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 12
    invoke-static {p1, v1, p5, p6, v1}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 15
    invoke-virtual {p1, p7, p8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 23
    invoke-static {p2}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)J

    .line 26
    move-result-wide p2

    .line 27
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    sget-boolean p2, Landroidx/media3/exoplayer/audio/e1;->r:Z

    .line 36
    if-nez p2, :cond_0

    .line 38
    const-string p2, "AudioTrackAudioOutput"

    .line 40
    invoke-static {p2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$InvalidAudioTrackTimestampException;

    .line 46
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p2
.end method

.method public c(JJJJ)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "Spurious audio timestamp (system clock mismatch): "

    .line 3
    const-string v1, ", "

    .line 5
    invoke-static {v0, p1, p2, v1}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 12
    invoke-static {p1, v1, p5, p6, v1}, Landroidx/media3/exoplayer/audio/t0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    .line 15
    invoke-virtual {p1, p7, p8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$d;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 23
    invoke-static {p2}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->f(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)J

    .line 26
    move-result-wide p2

    .line 27
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    sget-boolean p2, Landroidx/media3/exoplayer/audio/e1;->r:Z

    .line 36
    if-nez p2, :cond_0

    .line 38
    const-string p2, "AudioTrackAudioOutput"

    .line 40
    invoke-static {p2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p2, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$InvalidAudioTrackTimestampException;

    .line 46
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p2
.end method

.method public d(J)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Ignoring impossibly large audio latency: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    const-string p2, "AudioTrackAudioOutput"

    .line 17
    invoke-static {p2, p1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    return-void
.end method
