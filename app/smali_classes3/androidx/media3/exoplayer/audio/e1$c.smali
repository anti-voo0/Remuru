.class final Landroidx/media3/exoplayer/audio/e1$c;
.super Ljava/lang/Object;
.source "AudioTrackAudioOutputProvider.java"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/e1;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/e1;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/e1;Landroidx/media3/exoplayer/audio/e1$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e1$c;-><init>(Landroidx/media3/exoplayer/audio/e1;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/e1;->b(Landroidx/media3/exoplayer/audio/e1;)Landroidx/media3/exoplayer/audio/j;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    .line 11
    sget-object v1, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    .line 13
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/e1;->a(Landroidx/media3/exoplayer/audio/e1;Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/e;

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    .line 18
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/e1;->b(Landroidx/media3/exoplayer/audio/e1;)Landroidx/media3/exoplayer/audio/j;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/j;->j(Landroidx/media3/exoplayer/audio/e;)V

    .line 25
    :cond_0
    return-void
.end method

.method public b(Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/e1;->b(Landroidx/media3/exoplayer/audio/e1;)Landroidx/media3/exoplayer/audio/j;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e1$c;->a:Landroidx/media3/exoplayer/audio/e1;

    .line 11
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/e1;->b(Landroidx/media3/exoplayer/audio/e1;)Landroidx/media3/exoplayer/audio/j;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/j;->m(Landroid/media/AudioDeviceInfo;)V

    .line 18
    :cond_0
    return-void
.end method
