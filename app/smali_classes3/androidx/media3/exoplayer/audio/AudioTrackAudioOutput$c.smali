.class final Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutput.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:Landroid/media/AudioTrack;

.field private final b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;

.field private final c:Landroid/os/Handler;

.field private d:Landroid/media/AudioRouting$OnRoutingChangedListener;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->a:Landroid/media/AudioTrack;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;

    .line 5
    invoke-static {}, Landroidx/media3/common/util/r1;->J()Landroid/os/Handler;

    move-result-object p2

    iput-object p2, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->c:Landroid/os/Handler;

    .line 6
    new-instance v0, Landroidx/media3/exoplayer/audio/p0;

    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/audio/p0;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d:Landroid/media/AudioRouting$OnRoutingChangedListener;

    .line 7
    invoke-virtual {p1, v0, p2}, Landroid/media/AudioTrack;->addOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;Landroid/os/Handler;)V

    return-void
.end method

.method synthetic constructor <init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;)V

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;Landroid/media/AudioRouting;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->e(Landroid/media/AudioRouting;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;Landroid/media/AudioRouting;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-interface {p1}, Landroid/media/AudioRouting;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->c:Landroid/os/Handler;

    .line 12
    new-instance v1, Landroidx/media3/exoplayer/audio/q0;

    .line 14
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/q0;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;Landroid/media/AudioDeviceInfo;)V

    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    :cond_0
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d:Landroid/media/AudioRouting$OnRoutingChangedListener;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->b:Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;

    .line 8
    invoke-interface {p0, p1}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;->b(Landroid/media/AudioDeviceInfo;)V

    .line 11
    return-void
.end method

.method static synthetic d(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->f()V

    .line 4
    return-void
.end method

.method private e(Landroid/media/AudioRouting;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d:Landroid/media/AudioRouting$OnRoutingChangedListener;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Landroidx/media3/common/util/c;->a()Ljava/util/concurrent/Executor;

    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Landroidx/media3/exoplayer/audio/r0;

    .line 12
    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/audio/r0;-><init>(Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;Landroid/media/AudioRouting;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 18
    return-void
.end method

.method private f()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->a:Landroid/media/AudioTrack;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d:Landroid/media/AudioRouting$OnRoutingChangedListener;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-virtual {v0, v1}, Landroid/media/AudioTrack;->removeOnRoutingChangedListener(Landroid/media/AudioRouting$OnRoutingChangedListener;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$c;->d:Landroid/media/AudioRouting$OnRoutingChangedListener;

    .line 14
    return-void
.end method
