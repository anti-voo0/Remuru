.class public Landroidx/media3/exoplayer/audio/t1;
.super Ljava/lang/Object;
.source "ForwardingAudioOutputProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioOutputProvider;


# instance fields
.field private final d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 6
    return-void
.end method


# virtual methods
.method public h(Landroidx/media3/common/util/k;)V
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->h(Landroidx/media3/common/util/k;)V

    .line 6
    return-void
.end method

.method public i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->i(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->j(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V

    .line 6
    return-void
.end method

.method public k(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutputProvider$InitializationException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->k(Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;)Landroidx/media3/exoplayer/audio/AudioOutput;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public l(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/audio/AudioOutputProvider$ConfigurationException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->l(Landroidx/media3/exoplayer/audio/AudioOutputProvider$b;)Landroidx/media3/exoplayer/audio/AudioOutputProvider$e;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->m(Landroidx/media3/exoplayer/audio/AudioOutputProvider$d;)V

    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/t1;->d:Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioOutputProvider;->release()V

    .line 6
    return-void
.end method
