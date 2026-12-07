.class Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;
.super Landroid/media/AudioTrack$StreamEventCallback;
.source "AudioTrackAudioOutput.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

.field final synthetic b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;->a:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 5
    invoke-direct {p0}, Landroid/media/AudioTrack$StreamEventCallback;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onDataRequest(Landroid/media/AudioTrack;I)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;->c:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;

    .line 8
    move-result-object p1

    .line 9
    new-instance p2, Landroidx/media3/exoplayer/audio/w0;

    .line 11
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 14
    const/4 v0, -0x1

    .line 15
    invoke-virtual {p1, v0, p2}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 18
    return-void
.end method

.method public onPresentationEnded(Landroid/media/AudioTrack;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;->c:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;

    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Landroidx/media3/exoplayer/audio/x0;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    const/4 v1, -0x1

    .line 15
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 18
    return-void
.end method

.method public onTearDown(Landroid/media/AudioTrack;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e$a;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$e;->c:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;

    .line 5
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->h(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;)Landroidx/media3/common/util/b0;

    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Landroidx/media3/exoplayer/audio/w0;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    const/4 v1, -0x1

    .line 15
    invoke-virtual {p1, v1, v0}, Landroidx/media3/common/util/b0;->p(ILandroidx/media3/common/util/b0$a;)V

    .line 18
    return-void
.end method
