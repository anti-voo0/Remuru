.class public Landroidx/media3/exoplayer/audio/q1;
.super Ljava/lang/Object;
.source "DefaultAudioTrackProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/o1$f;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private d(Landroidx/media3/common/h;Z)Landroid/media/AudioAttributes;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/q1;->e()Landroid/media/AudioAttributes;

    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/h;->d()Landroid/media/AudioAttributes;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private e()Landroid/media/AudioAttributes;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    .line 3
    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x10

    .line 13
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method private f(Landroid/media/AudioTrack$Builder;Z)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/audio/a1;->a(Landroid/media/AudioTrack$Builder;Z)Landroid/media/AudioTrack$Builder;

    .line 4
    return-void
.end method


# virtual methods
.method public final b(Landroidx/media3/exoplayer/audio/AudioSink$a;Landroidx/media3/common/h;ILandroid/content/Context;)Landroid/media/AudioTrack;
    .locals 3
    .param p4    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->b:I

    .line 3
    iget v1, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->c:I

    .line 5
    iget v2, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->a:I

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->c0(III)Landroid/media/AudioFormat;

    .line 10
    move-result-object v0

    .line 11
    iget-boolean v1, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->d:Z

    .line 13
    invoke-direct {p0, p2, v1}, Landroidx/media3/exoplayer/audio/q1;->d(Landroidx/media3/common/h;Z)Landroid/media/AudioAttributes;

    .line 16
    move-result-object p2

    .line 17
    new-instance v1, Landroid/media/AudioTrack$Builder;

    .line 19
    invoke-direct {v1}, Landroid/media/AudioTrack$Builder;-><init>()V

    .line 22
    invoke-virtual {v1, p2}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2, v0}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    .line 29
    move-result-object p2

    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p2, v0}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    .line 34
    move-result-object p2

    .line 35
    iget v0, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->f:I

    .line 37
    invoke-virtual {p2, v0}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2, p3}, Landroid/media/AudioTrack$Builder;->setSessionId(I)Landroid/media/AudioTrack$Builder;

    .line 44
    move-result-object p2

    .line 45
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    const/16 v0, 0x1d

    .line 49
    if-lt p3, v0, :cond_0

    .line 51
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/AudioSink$a;->e:Z

    .line 53
    invoke-static {p2, p1}, Landroidx/media3/exoplayer/audio/a1;->a(Landroid/media/AudioTrack$Builder;Z)Landroid/media/AudioTrack$Builder;

    .line 56
    :cond_0
    const/16 p1, 0x22

    .line 58
    if-lt p3, p1, :cond_1

    .line 60
    if-eqz p4, :cond_1

    .line 62
    invoke-static {p2, p4}, Landroidx/media3/exoplayer/audio/b1;->a(Landroid/media/AudioTrack$Builder;Landroid/content/Context;)Landroid/media/AudioTrack$Builder;

    .line 65
    :cond_1
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/audio/q1;->c(Landroid/media/AudioTrack$Builder;)Landroid/media/AudioTrack$Builder;

    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method

.method protected c(Landroid/media/AudioTrack$Builder;)Landroid/media/AudioTrack$Builder;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method
