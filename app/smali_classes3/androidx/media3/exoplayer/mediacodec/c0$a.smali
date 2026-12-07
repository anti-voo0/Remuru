.class final Landroidx/media3/exoplayer/mediacodec/c0$a;
.super Ljava/lang/Object;
.source "MediaCodecPerformancePointCoverageProvider.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/mediacodec/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/mediacodec/x;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 8
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/b0;->a()V

    .line 18
    double-to-int p3, p3

    .line 19
    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/a0;->a(III)Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/mediacodec/c0$a;->c(Ljava/util/List;Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)I

    .line 26
    move-result p0

    .line 27
    const/4 p1, 0x1

    .line 28
    if-ne p0, p1, :cond_1

    .line 30
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/c0;->a()Ljava/lang/Boolean;

    .line 33
    move-result-object p1

    .line 34
    if-nez p1, :cond_1

    .line 36
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/c0$a;->d()Z

    .line 39
    move-result p1

    .line 40
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/c0;->b(Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 47
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/c0;->a()Ljava/lang/Boolean;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_1

    .line 57
    return v0

    .line 58
    :cond_1
    return p0

    .line 59
    :cond_2
    :goto_0
    return v0
.end method

.method private static b(Z)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 4
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 7
    const-string v2, "video/avc"

    .line 9
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 12
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 15
    move-result-object v1

    .line 16
    iget-object v2, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 18
    if-eqz v2, :cond_1

    .line 20
    sget-object v2, Landroidx/media3/exoplayer/mediacodec/h0;->a:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 22
    invoke-static {v2, v1, p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->q(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 25
    move-result-object p0

    .line 26
    move v1, v0

    .line 27
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 30
    move-result v2

    .line 31
    if-ge v1, v2, :cond_1

    .line 33
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Landroidx/media3/exoplayer/mediacodec/w;

    .line 39
    iget-object v2, v2, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 41
    if-eqz v2, :cond_0

    .line 43
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Landroidx/media3/exoplayer/mediacodec/w;

    .line 49
    iget-object v2, v2, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 51
    invoke-virtual {v2}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_0

    .line 57
    invoke-static {v2}, Landroidx/media3/exoplayer/mediacodec/x;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;)Ljava/util/List;

    .line 60
    move-result-object v2

    .line 61
    if-eqz v2, :cond_0

    .line 63
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 66
    move-result v3

    .line 67
    if-nez v3, :cond_0

    .line 69
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/b0;->a()V

    .line 72
    const/16 p0, 0x2d0

    .line 74
    const/16 v1, 0x3c

    .line 76
    const/16 v3, 0x500

    .line 78
    invoke-static {v3, p0, v1}, Landroidx/media3/exoplayer/mediacodec/a0;->a(III)Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 81
    move-result-object p0

    .line 82
    invoke-static {v2, p0}, Landroidx/media3/exoplayer/mediacodec/c0$a;->c(Ljava/util/List;Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)I

    .line 85
    move-result p0
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    return p0

    .line 87
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 89
    goto :goto_0

    .line 90
    :catch_0
    :cond_1
    return v0
.end method

.method private static c(Ljava/util/List;Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;",
            ">;",
            "Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Landroidx/media3/exoplayer/mediacodec/y;->a(Ljava/lang/Object;)Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1, p1}, Landroidx/media3/exoplayer/mediacodec/z;->a(Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    const/4 p0, 0x2

    .line 23
    return p0

    .line 24
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method private static d()Z
    .locals 5

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x25

    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    const/4 v1, 0x1

    .line 10
    invoke-static {v1}, Landroidx/media3/exoplayer/mediacodec/c0$a;->b(Z)I

    .line 13
    move-result v3

    .line 14
    const/16 v4, 0x23

    .line 16
    if-lt v0, v4, :cond_2

    .line 18
    if-ne v3, v1, :cond_1

    .line 20
    return v1

    .line 21
    :cond_1
    return v2

    .line 22
    :cond_2
    invoke-static {v2}, Landroidx/media3/exoplayer/mediacodec/c0$a;->b(Z)I

    .line 25
    move-result v0

    .line 26
    const/4 v4, 0x2

    .line 27
    if-ne v0, v4, :cond_4

    .line 29
    if-ne v3, v1, :cond_3

    .line 31
    goto :goto_0

    .line 32
    :cond_3
    return v2

    .line 33
    :cond_4
    :goto_0
    return v1
.end method
