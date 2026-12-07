.class Landroidx/media3/exoplayer/mediacodec/i$a;
.super Landroid/os/Handler;
.source "AsynchronousMediaCodecBufferEnqueuer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/mediacodec/i;->start()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/mediacodec/i;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/mediacodec/i;Landroid/os/Looper;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/i$a;->a:Landroidx/media3/exoplayer/mediacodec/i;

    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/i$a;->a:Landroidx/media3/exoplayer/mediacodec/i;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/i;->d(Landroidx/media3/exoplayer/mediacodec/i;Landroid/os/Message;)V

    .line 6
    return-void
.end method
