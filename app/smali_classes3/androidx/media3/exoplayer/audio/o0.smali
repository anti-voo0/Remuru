.class public final synthetic Landroidx/media3/exoplayer/audio/o0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/media/AudioTrack;

.field public final synthetic b:Landroid/os/Handler;

.field public final synthetic c:Landroidx/media3/common/util/b0;


# direct methods
.method public synthetic constructor <init>(Landroid/media/AudioTrack;Landroid/os/Handler;Landroidx/media3/common/util/b0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/o0;->a:Landroid/media/AudioTrack;

    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/o0;->b:Landroid/os/Handler;

    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/audio/o0;->c:Landroidx/media3/common/util/b0;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/o0;->a:Landroid/media/AudioTrack;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/o0;->b:Landroid/os/Handler;

    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/o0;->c:Landroidx/media3/common/util/b0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a(Landroid/media/AudioTrack;Landroid/os/Handler;Landroidx/media3/common/util/b0;)V

    .line 10
    return-void
.end method
