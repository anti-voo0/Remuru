.class final Landroidx/media3/exoplayer/audio/j$d;
.super Landroid/content/BroadcastReceiver;
.source "AudioCapabilitiesReceiver.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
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
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/j$d;->a:Landroidx/media3/exoplayer/audio/j;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/j$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/j$d;-><init>(Landroidx/media3/exoplayer/audio/j;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isInitialStickyBroadcast()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/j$d;->a:Landroidx/media3/exoplayer/audio/j;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/j;->b(Landroidx/media3/exoplayer/audio/j;)Ljava/util/List;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/j$d;->a:Landroidx/media3/exoplayer/audio/j;

    .line 15
    invoke-static {v1}, Landroidx/media3/exoplayer/audio/j;->c(Landroidx/media3/exoplayer/audio/j;)Landroidx/media3/common/h;

    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/j$d;->a:Landroidx/media3/exoplayer/audio/j;

    .line 21
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/j;->d(Landroidx/media3/exoplayer/audio/j;)Landroid/media/AudioDeviceInfo;

    .line 24
    move-result-object v3

    .line 25
    invoke-static {p1, p2, v2, v3, v0}, Landroidx/media3/exoplayer/audio/e;->h(Landroid/content/Context;Landroid/content/Intent;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 28
    move-result-object p1

    .line 29
    invoke-static {v1, p1}, Landroidx/media3/exoplayer/audio/j;->f(Landroidx/media3/exoplayer/audio/j;Landroidx/media3/exoplayer/audio/e;)V

    .line 32
    :cond_0
    return-void
.end method
