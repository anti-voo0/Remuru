.class Landroidx/media3/exoplayer/video/k$b;
.super Ljava/lang/Object;
.source "MediaCodecVideoRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/video/k;->K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/mediacodec/u;

.field final synthetic b:I

.field final synthetic c:J

.field final synthetic d:Landroidx/media3/exoplayer/video/k;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/video/k;Landroidx/media3/exoplayer/mediacodec/u;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/video/k$b;->d:Landroidx/media3/exoplayer/video/k;

    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/video/k$b;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 5
    iput p3, p0, Landroidx/media3/exoplayer/video/k$b;->b:I

    .line 7
    iput-wide p4, p0, Landroidx/media3/exoplayer/video/k$b;->c:J

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$b;->d:Landroidx/media3/exoplayer/video/k;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k$b;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/video/k$b;->b:I

    .line 7
    iget-wide v3, p0, Landroidx/media3/exoplayer/video/k$b;->c:J

    .line 9
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/video/k;->H2(Landroidx/media3/exoplayer/mediacodec/u;IJ)V

    .line 12
    return-void
.end method

.method public b(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/k$b;->d:Landroidx/media3/exoplayer/video/k;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/video/k$b;->a:Landroidx/media3/exoplayer/mediacodec/u;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/video/k$b;->b:I

    .line 7
    iget-wide v3, p0, Landroidx/media3/exoplayer/video/k$b;->c:J

    .line 9
    move-wide v5, p1

    .line 10
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/video/k;->o3(Landroidx/media3/exoplayer/mediacodec/u;IJJ)V

    .line 13
    return-void
.end method
