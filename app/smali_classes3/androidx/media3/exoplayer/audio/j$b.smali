.class final Landroidx/media3/exoplayer/audio/j$b;
.super Landroid/media/AudioDeviceCallback;
.source "AudioCapabilitiesReceiver.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/j;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/j;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j$b;->a:Landroidx/media3/exoplayer/audio/j;

    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/j$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j$b;-><init>(Landroidx/media3/exoplayer/audio/j;)V

    return-void
.end method


# virtual methods
.method public onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/j$b;->a:Landroidx/media3/exoplayer/audio/j;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/j;->g(Landroidx/media3/exoplayer/audio/j;)V

    .line 6
    return-void
.end method

.method public onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j$b;->a:Landroidx/media3/exoplayer/audio/j;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/j;->d(Landroidx/media3/exoplayer/audio/j;)Landroid/media/AudioDeviceInfo;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Landroidx/media3/common/util/r1;->A([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/j$b;->a:Landroidx/media3/exoplayer/audio/j;

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/audio/j;->e(Landroidx/media3/exoplayer/audio/j;Landroid/media/AudioDeviceInfo;)Landroid/media/AudioDeviceInfo;

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/j$b;->a:Landroidx/media3/exoplayer/audio/j;

    .line 21
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/j;->g(Landroidx/media3/exoplayer/audio/j;)V

    .line 24
    return-void
.end method
