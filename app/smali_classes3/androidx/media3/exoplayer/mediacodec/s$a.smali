.class Landroidx/media3/exoplayer/mediacodec/s$a;
.super Ljava/lang/Object;
.source "LoudnessCodecController.java"

# interfaces
.implements Landroid/media/LoudnessCodecController$OnLoudnessCodecUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/mediacodec/s;->e(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/mediacodec/s;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/mediacodec/s;)V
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
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/s$a;->a:Landroidx/media3/exoplayer/mediacodec/s;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onLoudnessCodecUpdate(Landroid/media/MediaCodec;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/s$a;->a:Landroidx/media3/exoplayer/mediacodec/s;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/s;->a(Landroidx/media3/exoplayer/mediacodec/s;)Landroidx/media3/exoplayer/mediacodec/s$b;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/mediacodec/s$b;->b(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
