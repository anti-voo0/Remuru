.class final Landroidx/media3/exoplayer/source/ads/j$c;
.super Ljava/lang/Object;
.source "ServerSideAdInsertionMediaSource.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/q1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/ads/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/source/ads/j$b;

.field private final b:I


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/source/ads/j$b;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/ads/j$c;->a:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 6
    iput p2, p0, Landroidx/media3/exoplayer/source/ads/j$c;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public b()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$c;->a:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/source/ads/j$b;->a:Landroidx/media3/exoplayer/source/ads/j$e;

    .line 5
    iget v1, p0, Landroidx/media3/exoplayer/source/ads/j$c;->b:I

    .line 7
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/ads/j$e;->w(I)V

    .line 10
    return-void
.end method

.method public isReady()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$c;->a:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/source/ads/j$b;->a:Landroidx/media3/exoplayer/source/ads/j$e;

    .line 5
    iget v1, p0, Landroidx/media3/exoplayer/source/ads/j$c;->b:I

    .line 7
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/ads/j$e;->t(I)Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public o(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 6

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/ads/j$c;->a:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    iget-object v0, v1, Landroidx/media3/exoplayer/source/ads/j$b;->a:Landroidx/media3/exoplayer/source/ads/j$e;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/source/ads/j$c;->b:I

    .line 7
    move-object v3, p1

    .line 8
    move-object v4, p2

    .line 9
    move v5, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/source/ads/j$e;->D(Landroidx/media3/exoplayer/source/ads/j$b;ILandroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public r(J)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/ads/j$c;->a:Landroidx/media3/exoplayer/source/ads/j$b;

    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/source/ads/j$b;->a:Landroidx/media3/exoplayer/source/ads/j$e;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/source/ads/j$c;->b:I

    .line 7
    invoke-virtual {v1, v0, v2, p1, p2}, Landroidx/media3/exoplayer/source/ads/j$e;->K(Landroidx/media3/exoplayer/source/ads/j$b;IJ)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method
