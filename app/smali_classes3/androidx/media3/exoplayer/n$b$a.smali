.class Landroidx/media3/exoplayer/n$b$a;
.super Landroid/media/AudioDeviceCallback;
.source "DefaultSuitableOutputChecker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/n$b;->b(Landroidx/media3/exoplayer/h6$a;Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;Landroidx/media3/common/util/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/n$b;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/n$b;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/n$b$a;->a:Landroidx/media3/exoplayer/n$b;

    .line 3
    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/n$b$a;->a:Landroidx/media3/exoplayer/n$b;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/n$b;->h(Landroidx/media3/exoplayer/n$b;)Landroidx/media3/common/util/g;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b$a;->a:Landroidx/media3/exoplayer/n$b;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/n$b;->g(Landroidx/media3/exoplayer/n$b;)Z

    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 20
    return-void
.end method

.method public onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/n$b$a;->a:Landroidx/media3/exoplayer/n$b;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/n$b;->h(Landroidx/media3/exoplayer/n$b;)Landroidx/media3/common/util/g;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/n$b$a;->a:Landroidx/media3/exoplayer/n$b;

    .line 9
    invoke-static {v0}, Landroidx/media3/exoplayer/n$b;->g(Landroidx/media3/exoplayer/n$b;)Z

    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/g;->g(Ljava/lang/Object;)V

    .line 20
    return-void
.end method
