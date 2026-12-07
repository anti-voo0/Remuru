.class public final Landroidx/media3/exoplayer/mediacodec/w;
.super Ljava/lang/Object;
.source "MediaCodecInfo.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final p:Ljava/lang/String;

.field public static final q:I = -0x1


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Landroid/media/MediaCodecInfo$CodecCapabilities;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field public final k:Z

.field private final l:Z

.field private m:I

.field private n:I

.field private o:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "MediaCodecInfo"

    sput-object v0, Landroidx/media3/exoplayer/mediacodec/w;->p:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZZZZ)V
    .locals 0
    .param p4    # Landroid/media/MediaCodecInfo$CodecCapabilities;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 9
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 11
    iput-object p3, p0, Landroidx/media3/exoplayer/mediacodec/w;->c:Ljava/lang/String;

    .line 13
    iput-object p4, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 15
    iput-boolean p5, p0, Landroidx/media3/exoplayer/mediacodec/w;->h:Z

    .line 17
    iput-boolean p6, p0, Landroidx/media3/exoplayer/mediacodec/w;->i:Z

    .line 19
    iput-boolean p7, p0, Landroidx/media3/exoplayer/mediacodec/w;->j:Z

    .line 21
    iput-boolean p8, p0, Landroidx/media3/exoplayer/mediacodec/w;->e:Z

    .line 23
    iput-boolean p9, p0, Landroidx/media3/exoplayer/mediacodec/w;->f:Z

    .line 25
    iput-boolean p10, p0, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 27
    iput-boolean p11, p0, Landroidx/media3/exoplayer/mediacodec/w;->k:Z

    .line 29
    invoke-static {p2}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 32
    move-result p1

    .line 33
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 35
    const p1, -0x800001

    .line 38
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->o:F

    .line 40
    const/4 p1, -0x1

    .line 41
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->m:I

    .line 43
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->n:I

    .line 45
    return-void
.end method

.method private A(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "NoSupport ["

    .line 3
    const-string v1, "] ["

    .line 5
    invoke-static {v0, p1, v1}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    const-string v0, ", "

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    sget-object v0, Landroidx/media3/common/util/r1;->e:Ljava/lang/String;

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string v0, "]"

    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    const-string v0, "MediaCodecInfo"

    .line 43
    invoke-static {v0, p1}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    return-void
.end method

.method private static B(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "audio/opus"

    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static C(Ljava/lang/String;)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 3
    const-string v1, "SM-T230"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const-string v0, "OMX.MARVELL.VIDEO.HW.CODA7542DECODER"

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method private static D()Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 3
    const-string v1, "Xiaomi"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 11
    const-string v1, "OPPO"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 19
    const-string v1, "realme"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 27
    const-string v1, "motorola"

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 35
    const-string v1, "LENOVO"

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    return v0

    .line 46
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 47
    return v0
.end method

.method private static E(Ljava/lang/String;I)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "video/hevc"

    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_1

    .line 9
    const/4 p0, 0x2

    .line 10
    if-ne p0, p1, :cond_1

    .line 12
    sget-object p0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 14
    const-string p1, "sailfish"

    .line 16
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_0

    .line 22
    const-string p1, "marlin"

    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_1

    .line 30
    :cond_0
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method private static F(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "OMX.MTK.VIDEO.DECODER.HEVC"

    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    const-string p0, "mcv5a"

    .line 11
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public static G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZZ)Landroidx/media3/exoplayer/mediacodec/w;
    .locals 12
    .param p3    # Landroid/media/MediaCodecInfo$CodecCapabilities;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/w;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez p7, :cond_0

    .line 7
    if-eqz p3, :cond_0

    .line 9
    const-string v3, "adaptive-playback"

    .line 11
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    move v8, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v8, v1

    .line 20
    :goto_0
    if-eqz p3, :cond_1

    .line 22
    const-string v3, "tunneled-playback"

    .line 24
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_1

    .line 30
    move v9, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v9, v1

    .line 33
    :goto_1
    if-nez p8, :cond_3

    .line 35
    if-eqz p3, :cond_2

    .line 37
    const-string v3, "secure-playback"

    .line 39
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move v10, v1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    :goto_2
    move v10, v2

    .line 49
    :goto_3
    invoke-static {p3}, Landroidx/media3/exoplayer/mediacodec/w;->q(Landroid/media/MediaCodecInfo$CodecCapabilities;)Z

    .line 52
    move-result v11

    .line 53
    move-object v1, p0

    .line 54
    move-object v2, p1

    .line 55
    move-object v3, p2

    .line 56
    move-object v4, p3

    .line 57
    move/from16 v5, p4

    .line 59
    move/from16 v6, p5

    .line 61
    move/from16 v7, p6

    .line 63
    invoke-direct/range {v0 .. v11}, Landroidx/media3/exoplayer/mediacodec/w;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZZZZ)V

    .line 66
    return-object v0
.end method

.method private static a(Ljava/lang/String;Ljava/lang/String;I)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-gt p2, v0, :cond_4

    .line 4
    if-lez p2, :cond_0

    .line 6
    goto/16 :goto_1

    .line 8
    :cond_0
    const-string v0, "audio/mpeg"

    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_4

    .line 16
    const-string v0, "audio/3gpp"

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_4

    .line 24
    const-string v0, "audio/amr-wb"

    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_4

    .line 32
    const-string v0, "audio/mp4a-latm"

    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_4

    .line 40
    const-string v0, "audio/vorbis"

    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_4

    .line 48
    const-string v0, "audio/opus"

    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_4

    .line 56
    const-string v0, "audio/raw"

    .line 58
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_4

    .line 64
    const-string v0, "audio/flac"

    .line 66
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_4

    .line 72
    const-string v0, "audio/g711-alaw"

    .line 74
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_4

    .line 80
    const-string v0, "audio/g711-mlaw"

    .line 82
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_4

    .line 88
    const-string v0, "audio/gsm"

    .line 90
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_1

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    const-string v0, "audio/ac3"

    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_2

    .line 105
    const/4 p1, 0x6

    .line 106
    goto :goto_0

    .line 107
    :cond_2
    const-string v0, "audio/eac3"

    .line 109
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_3

    .line 115
    const/16 p1, 0x10

    .line 117
    goto :goto_0

    .line 118
    :cond_3
    const/16 p1, 0x1e

    .line 120
    :goto_0
    const-string v0, "AssumedMaxChannelAdjustment: "

    .line 122
    const-string v1, ", ["

    .line 124
    const-string v2, " to "

    .line 126
    invoke-static {v0, p0, v1, p2, v2}, Landroidx/constraintlayout/widget/f;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    const-string p2, "]"

    .line 135
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    move-result-object p0

    .line 142
    const-string p2, "MediaCodecInfo"

    .line 144
    invoke-static {p2, p0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 147
    return p1

    .line 148
    :cond_4
    :goto_1
    return p2
.end method

.method private static b(Landroid/media/MediaCodecInfo$VideoCapabilities;II)Landroid/graphics/Point;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getWidthAlignment()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getHeightAlignment()I

    .line 8
    move-result p0

    .line 9
    new-instance v1, Landroid/graphics/Point;

    .line 11
    invoke-static {p1, v0}, Landroidx/media3/common/util/r1;->q(II)I

    .line 14
    move-result p1

    .line 15
    mul-int/2addr p1, v0

    .line 16
    invoke-static {p2, p0}, Landroidx/media3/common/util/r1;->q(II)I

    .line 19
    move-result p2

    .line 20
    mul-int/2addr p2, p0

    .line 21
    invoke-direct {v1, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    .line 24
    return-object v1
.end method

.method private static d(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/w;->b(Landroid/media/MediaCodecInfo$VideoCapabilities;II)Landroid/graphics/Point;

    .line 4
    move-result-object p1

    .line 5
    iget p2, p1, Landroid/graphics/Point;->x:I

    .line 7
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 9
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 11
    cmpl-double v0, p3, v0

    .line 13
    if-eqz v0, :cond_4

    .line 15
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 17
    cmpg-double v0, p3, v0

    .line 19
    if-gez v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 25
    move-result-wide p3

    .line 26
    invoke-virtual {p0, p2, p1, p3, p4}, Landroid/media/MediaCodecInfo$VideoCapabilities;->areSizeAndRateSupported(IID)Z

    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez v0, :cond_1

    .line 33
    return v1

    .line 34
    :cond_1
    invoke-virtual {p0, p2, p1}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getAchievableFrameRatesFor(II)Landroid/util/Range;

    .line 37
    move-result-object p0

    .line 38
    const/4 p1, 0x1

    .line 39
    if-nez p0, :cond_2

    .line 41
    return p1

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/Double;

    .line 48
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 51
    move-result-wide v2

    .line 52
    cmpg-double p0, p3, v2

    .line 54
    if-gtz p0, :cond_3

    .line 56
    return p1

    .line 57
    :cond_3
    return v1

    .line 58
    :cond_4
    :goto_0
    invoke-virtual {p0, p2, p1}, Landroid/media/MediaCodecInfo$VideoCapabilities;->isSizeSupported(II)Z

    .line 61
    move-result p0

    .line 62
    return p0
.end method

.method private f(II)F
    .locals 5

    .prologue
    .line 1
    const/high16 v0, 0x44800000    # 1024.0f

    .line 3
    float-to-double v1, v0

    .line 4
    invoke-virtual {p0, p1, p2, v1, v2}, Landroidx/media3/exoplayer/mediacodec/w;->y(IID)Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sub-float v2, v0, v1

    .line 14
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 17
    move-result v3

    .line 18
    const/high16 v4, 0x40a00000    # 5.0f

    .line 20
    cmpl-float v3, v3, v4

    .line 22
    if-lez v3, :cond_2

    .line 24
    const/high16 v3, 0x40000000    # 2.0f

    .line 26
    div-float/2addr v2, v3

    .line 27
    add-float/2addr v2, v1

    .line 28
    float-to-double v3, v2

    .line 29
    invoke-virtual {p0, p1, p2, v3, v4}, Landroidx/media3/exoplayer/mediacodec/w;->y(IID)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 35
    move v1, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v0, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return v1
.end method

.method private static g(Landroid/content/Context;Landroid/media/MediaCodecInfo$CodecCapabilities;)[Landroid/media/MediaCodecInfo$CodecProfileLevel;
    .locals 4
    .param p1    # Landroid/media/MediaCodecInfo$CodecCapabilities;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    .line 12
    move-result p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x2

    .line 15
    :goto_0
    const/16 v0, 0x12

    .line 17
    if-le p1, v0, :cond_1

    .line 19
    const/16 p1, 0x10

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/16 p1, 0x8

    .line 24
    :goto_1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->m1(Landroid/content/Context;)Z

    .line 27
    move-result p0

    .line 28
    const/16 v0, 0x402

    .line 30
    if-eqz p0, :cond_2

    .line 32
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 35
    move-result-object p0

    .line 36
    filled-new-array {p0}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    const/16 p0, 0x101

    .line 43
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 46
    move-result-object p0

    .line 47
    const/16 v1, 0x201

    .line 49
    invoke-static {v1, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 52
    move-result-object v1

    .line 53
    const/16 v2, 0x202

    .line 55
    invoke-static {v2, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 58
    move-result-object v2

    .line 59
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 62
    move-result-object v0

    .line 63
    const/16 v3, 0x404

    .line 65
    invoke-static {v3, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 68
    move-result-object p1

    .line 69
    filled-new-array {p0, v1, v2, v0, p1}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method private static h(Landroid/media/MediaCodecInfo$CodecCapabilities;)[Landroid/media/MediaCodecInfo$CodecProfileLevel;
    .locals 2
    .param p0    # Landroid/media/MediaCodecInfo$CodecCapabilities;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getBitrateRange()Landroid/util/Range;

    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/lang/Integer;

    .line 19
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 22
    move-result p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    :goto_0
    const v0, 0xaba9500

    .line 28
    const/4 v1, 0x1

    .line 29
    if-lt p0, v0, :cond_1

    .line 31
    const/16 p0, 0x400

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const v0, 0x7270e00

    .line 37
    if-lt p0, v0, :cond_2

    .line 39
    const/16 p0, 0x200

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const v0, 0x3938700

    .line 45
    if-lt p0, v0, :cond_3

    .line 47
    const/16 p0, 0x100

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const v0, 0x1c9c380

    .line 53
    if-lt p0, v0, :cond_4

    .line 55
    const/16 p0, 0x80

    .line 57
    goto :goto_1

    .line 58
    :cond_4
    const v0, 0x112a880

    .line 61
    if-lt p0, v0, :cond_5

    .line 63
    const/16 p0, 0x40

    .line 65
    goto :goto_1

    .line 66
    :cond_5
    const v0, 0xb71b00

    .line 69
    if-lt p0, v0, :cond_6

    .line 71
    const/16 p0, 0x20

    .line 73
    goto :goto_1

    .line 74
    :cond_6
    const v0, 0x6ddd00

    .line 77
    if-lt p0, v0, :cond_7

    .line 79
    const/16 p0, 0x10

    .line 81
    goto :goto_1

    .line 82
    :cond_7
    const v0, 0x36ee80

    .line 85
    if-lt p0, v0, :cond_8

    .line 87
    const/16 p0, 0x8

    .line 89
    goto :goto_1

    .line 90
    :cond_8
    const v0, 0x1b7740

    .line 93
    if-lt p0, v0, :cond_9

    .line 95
    const/4 p0, 0x4

    .line 96
    goto :goto_1

    .line 97
    :cond_9
    const v0, 0xc3500

    .line 100
    if-lt p0, v0, :cond_a

    .line 102
    const/4 p0, 0x2

    .line 103
    goto :goto_1

    .line 104
    :cond_a
    move p0, v1

    .line 105
    :goto_1
    invoke-static {v1, p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->i(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 108
    move-result-object p0

    .line 109
    filled-new-array {p0}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 112
    move-result-object p0

    .line 113
    return-object p0
.end method

.method private static l(Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "adaptive-playback"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private o(Landroid/content/Context;Landroidx/media3/common/m0;Z)Z
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "video/hevc"

    .line 5
    invoke-static {p2}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 8
    move-result-object v3

    .line 9
    iget-object v4, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 11
    const/4 v5, 0x1

    .line 12
    if-eqz v4, :cond_1

    .line 14
    const-string v6, "video/mv-hevc"

    .line 16
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 22
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/w;->c:Ljava/lang/String;

    .line 24
    invoke-static {v4}, Landroidx/media3/common/h1;->x(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_0

    .line 34
    return v5

    .line 35
    :cond_0
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 41
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->v(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 44
    move-result-object v3

    .line 45
    :cond_1
    if-nez v3, :cond_2

    .line 47
    return v5

    .line 48
    :cond_2
    iget-object v4, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 50
    check-cast v4, Ljava/lang/Integer;

    .line 52
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 55
    move-result v4

    .line 56
    iget-object v3, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 58
    check-cast v3, Ljava/lang/Integer;

    .line 60
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 63
    move-result v3

    .line 64
    const-string v6, "video/dolby-vision"

    .line 66
    iget-object v7, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 68
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_6

    .line 74
    iget-object v6, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 76
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    const/4 v7, -0x1

    .line 80
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 83
    move-result v8

    .line 84
    sparse-switch v8, :sswitch_data_0

    .line 87
    goto :goto_0

    .line 88
    :sswitch_0
    const-string v2, "video/avc"

    .line 90
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_3

    .line 96
    goto :goto_0

    .line 97
    :cond_3
    move v7, v0

    .line 98
    goto :goto_0

    .line 99
    :sswitch_1
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_4

    .line 105
    goto :goto_0

    .line 106
    :cond_4
    move v7, v5

    .line 107
    goto :goto_0

    .line 108
    :sswitch_2
    const-string v2, "video/av01"

    .line 110
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_5

    .line 116
    goto :goto_0

    .line 117
    :cond_5
    move v7, v1

    .line 118
    :goto_0
    packed-switch v7, :pswitch_data_0

    .line 121
    goto :goto_1

    .line 122
    :pswitch_0
    const/16 v0, 0x8

    .line 124
    :pswitch_1
    move v3, v1

    .line 125
    goto :goto_2

    .line 126
    :cond_6
    :goto_1
    move v0, v4

    .line 127
    :goto_2
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 129
    const-string v4, "audio/ac4"

    .line 131
    if-nez v2, :cond_7

    .line 133
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 135
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result v2

    .line 139
    if-nez v2, :cond_7

    .line 141
    const/16 v2, 0x2a

    .line 143
    if-eq v0, v2, :cond_7

    .line 145
    return v5

    .line 146
    :cond_7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/w;->k()[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 149
    move-result-object v2

    .line 150
    iget-object v6, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 152
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_8

    .line 158
    array-length v4, v2

    .line 159
    if-nez v4, :cond_8

    .line 161
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 163
    invoke-static {p1, v2}, Landroidx/media3/exoplayer/mediacodec/w;->g(Landroid/content/Context;Landroid/media/MediaCodecInfo$CodecCapabilities;)[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 166
    move-result-object v2

    .line 167
    :cond_8
    array-length p1, v2

    .line 168
    move v4, v1

    .line 169
    :goto_3
    if-ge v4, p1, :cond_b

    .line 171
    aget-object v6, v2, v4

    .line 173
    iget v7, v6, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 175
    if-ne v7, v0, :cond_a

    .line 177
    iget v6, v6, Landroid/media/MediaCodecInfo$CodecProfileLevel;->level:I

    .line 179
    if-ge v6, v3, :cond_9

    .line 181
    if-nez p3, :cond_a

    .line 183
    :cond_9
    iget-object v6, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 185
    invoke-static {v6, v0}, Landroidx/media3/exoplayer/mediacodec/w;->E(Ljava/lang/String;I)Z

    .line 188
    move-result v6

    .line 189
    if-nez v6, :cond_a

    .line 191
    return v5

    .line 192
    :cond_a
    add-int/2addr v4, v5

    .line 193
    goto :goto_3

    .line 194
    :cond_b
    new-instance p1, Ljava/lang/StringBuilder;

    .line 196
    const-string p3, "codec.profileLevel, "

    .line 198
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    iget-object p2, p2, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 203
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    const-string p2, ", "

    .line 208
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/w;->c:Ljava/lang/String;

    .line 213
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    move-result-object p1

    .line 220
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 223
    return v1

    .line 84
    nop

    :sswitch_data_0
    .sparse-switch
        -0x631b55f6 -> :sswitch_2
        -0x63185e82 -> :sswitch_1
        0x4f62373a -> :sswitch_0
    .end sparse-switch

    .line 118
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private p(Landroidx/media3/common/m0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const-string v1, "audio/flac"

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget p1, p1, Landroidx/media3/common/m0;->J:I

    .line 13
    const/16 v0, 0x16

    .line 15
    if-ne p1, v0, :cond_1

    .line 17
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    const/16 v0, 0x22

    .line 21
    if-ge p1, v0, :cond_1

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 25
    const-string v0, "c2.android.flac.decoder"

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method private static q(Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 2
    .param p0    # Landroid/media/MediaCodecInfo$CodecCapabilities;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x23

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    if-eqz p0, :cond_0

    .line 9
    const-string v0, "detached-surface"

    .line 11
    invoke-virtual {p0, v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/w;->D()Z

    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method private u(Landroidx/media3/common/m0;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 3
    iget-object v1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 13
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->j(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method private static w(Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "secure-playback"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static x(Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "tunneled-playback"

    .line 3
    invoke-virtual {p0, v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private z(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "AssumedSupport ["

    .line 3
    const-string v1, "] ["

    .line 5
    invoke-static {v0, p1, v1}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    const-string v0, ", "

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    sget-object v0, Landroidx/media3/common/util/r1;->e:Ljava/lang/String;

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string v0, "]"

    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    const-string v0, "MediaCodecInfo"

    .line 43
    invoke-static {v0, p1}, Landroidx/media3/common/util/c0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    return-void
.end method


# virtual methods
.method public c(II)Landroid/graphics/Point;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    return-object v1

    .line 14
    :cond_1
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/w;->b(Landroid/media/MediaCodecInfo$VideoCapabilities;II)Landroid/graphics/Point;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public e(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    iget-object v1, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/16 v0, 0x8

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 18
    if-eqz v2, :cond_e

    .line 20
    iget v2, p1, Landroidx/media3/common/m0;->B:I

    .line 22
    iget v3, p2, Landroidx/media3/common/m0;->B:I

    .line 24
    if-eq v2, v3, :cond_1

    .line 26
    or-int/lit16 v0, v0, 0x400

    .line 28
    :cond_1
    iget v2, p1, Landroidx/media3/common/m0;->w:I

    .line 30
    iget v3, p2, Landroidx/media3/common/m0;->w:I

    .line 32
    if-ne v2, v3, :cond_2

    .line 34
    iget v2, p1, Landroidx/media3/common/m0;->x:I

    .line 36
    iget v3, p2, Landroidx/media3/common/m0;->x:I

    .line 38
    if-eq v2, v3, :cond_3

    .line 40
    :cond_2
    const/4 v1, 0x1

    .line 41
    :cond_3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->e:Z

    .line 43
    if-nez v2, :cond_4

    .line 45
    if-eqz v1, :cond_4

    .line 47
    or-int/lit16 v0, v0, 0x200

    .line 49
    :cond_4
    iget-object v2, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 51
    invoke-static {v2}, Landroidx/media3/common/a0;->l(Landroidx/media3/common/a0;)Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_5

    .line 57
    iget-object v2, p2, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 59
    invoke-static {v2}, Landroidx/media3/common/a0;->l(Landroidx/media3/common/a0;)Z

    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_6

    .line 65
    :cond_5
    iget-object v2, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 67
    iget-object v3, p2, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 69
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_6

    .line 75
    or-int/lit16 v0, v0, 0x800

    .line 77
    :cond_6
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 79
    invoke-static {v2}, Landroidx/media3/exoplayer/mediacodec/w;->C(Ljava/lang/String;)Z

    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_7

    .line 85
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0;->h(Landroidx/media3/common/m0;)Z

    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_7

    .line 91
    or-int/lit8 v0, v0, 0x2

    .line 93
    :cond_7
    iget v2, p1, Landroidx/media3/common/m0;->y:I

    .line 95
    const/4 v3, -0x1

    .line 96
    if-eq v2, v3, :cond_8

    .line 98
    iget v4, p1, Landroidx/media3/common/m0;->z:I

    .line 100
    if-eq v4, v3, :cond_8

    .line 102
    iget v3, p2, Landroidx/media3/common/m0;->y:I

    .line 104
    if-ne v2, v3, :cond_8

    .line 106
    iget v2, p2, Landroidx/media3/common/m0;->z:I

    .line 108
    if-ne v4, v2, :cond_8

    .line 110
    if-eqz v1, :cond_8

    .line 112
    or-int/lit8 v0, v0, 0x2

    .line 114
    :cond_8
    if-nez v0, :cond_a

    .line 116
    iget-object v1, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 118
    const-string v2, "video/dolby-vision"

    .line 120
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_a

    .line 126
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 129
    move-result-object v1

    .line 130
    invoke-static {p2}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 133
    move-result-object v2

    .line 134
    if-eqz v1, :cond_9

    .line 136
    if-eqz v2, :cond_9

    .line 138
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 140
    check-cast v1, Ljava/lang/Integer;

    .line 142
    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 144
    invoke-virtual {v1, v2}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 147
    move-result v1

    .line 148
    if-nez v1, :cond_a

    .line 150
    :cond_9
    or-int/lit8 v0, v0, 0x2

    .line 152
    :cond_a
    if-nez v0, :cond_c

    .line 154
    new-instance v1, Landroidx/media3/exoplayer/f;

    .line 156
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 158
    invoke-virtual {p1, p2}, Landroidx/media3/common/m0;->h(Landroidx/media3/common/m0;)Z

    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_b

    .line 164
    const/4 v0, 0x3

    .line 165
    :goto_1
    move v5, v0

    .line 166
    goto :goto_2

    .line 167
    :cond_b
    const/4 v0, 0x2

    .line 168
    goto :goto_1

    .line 169
    :goto_2
    const/4 v6, 0x0

    .line 170
    move-object v3, p1

    .line 171
    move-object v4, p2

    .line 172
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 175
    return-object v1

    .line 176
    :cond_c
    move-object v4, p1

    .line 177
    move-object v5, p2

    .line 178
    :cond_d
    move v7, v0

    .line 179
    goto/16 :goto_3

    .line 181
    :cond_e
    move-object v4, p1

    .line 182
    move-object v5, p2

    .line 183
    iget p1, v4, Landroidx/media3/common/m0;->H:I

    .line 185
    iget p2, v5, Landroidx/media3/common/m0;->H:I

    .line 187
    if-eq p1, p2, :cond_f

    .line 189
    or-int/lit16 v0, v0, 0x1000

    .line 191
    :cond_f
    iget p1, v4, Landroidx/media3/common/m0;->I:I

    .line 193
    iget p2, v5, Landroidx/media3/common/m0;->I:I

    .line 195
    if-eq p1, p2, :cond_10

    .line 197
    or-int/lit16 v0, v0, 0x2000

    .line 199
    :cond_10
    iget p1, v4, Landroidx/media3/common/m0;->J:I

    .line 201
    iget p2, v5, Landroidx/media3/common/m0;->J:I

    .line 203
    if-eq p1, p2, :cond_11

    .line 205
    or-int/lit16 v0, v0, 0x4000

    .line 207
    :cond_11
    if-nez v0, :cond_14

    .line 209
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 211
    const-string p2, "audio/mp4a-latm"

    .line 213
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    move-result p1

    .line 217
    const-string p2, "audio/ac4"

    .line 219
    if-nez p1, :cond_12

    .line 221
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 223
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_14

    .line 229
    :cond_12
    invoke-static {v4}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 232
    move-result-object p1

    .line 233
    invoke-static {v5}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 236
    move-result-object v1

    .line 237
    if-eqz p1, :cond_14

    .line 239
    if-eqz v1, :cond_14

    .line 241
    iget-object v2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 243
    check-cast v2, Ljava/lang/Integer;

    .line 245
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 248
    move-result v2

    .line 249
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 251
    check-cast v3, Ljava/lang/Integer;

    .line 253
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 256
    move-result v3

    .line 257
    const/16 v6, 0x2a

    .line 259
    if-ne v2, v6, :cond_13

    .line 261
    if-ne v3, v6, :cond_13

    .line 263
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 265
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 267
    const/4 v6, 0x3

    .line 268
    const/4 v7, 0x0

    .line 269
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 272
    return-object v2

    .line 273
    :cond_13
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 275
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    move-result p2

    .line 279
    if-eqz p2, :cond_14

    .line 281
    invoke-virtual {p1, v1}, Landroid/util/Pair;->equals(Ljava/lang/Object;)Z

    .line 284
    move-result p1

    .line 285
    if-eqz p1, :cond_14

    .line 287
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 289
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 291
    const/4 v6, 0x3

    .line 292
    const/4 v7, 0x0

    .line 293
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 296
    return-object v2

    .line 297
    :cond_14
    if-nez v0, :cond_16

    .line 299
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 301
    const-string p2, "audio/eac3-joc"

    .line 303
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    move-result p1

    .line 307
    if-nez p1, :cond_15

    .line 309
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 311
    const-string p2, "audio/eac3"

    .line 313
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    move-result p1

    .line 317
    if-eqz p1, :cond_16

    .line 319
    :cond_15
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 321
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 323
    const/4 v6, 0x3

    .line 324
    const/4 v7, 0x0

    .line 325
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 328
    return-object v2

    .line 329
    :cond_16
    invoke-virtual {v4, v5}, Landroidx/media3/common/m0;->h(Landroidx/media3/common/m0;)Z

    .line 332
    move-result p1

    .line 333
    if-nez p1, :cond_17

    .line 335
    or-int/lit8 v0, v0, 0x20

    .line 337
    :cond_17
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 339
    const-string p2, "audio/opus"

    .line 341
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 344
    move-result p1

    .line 345
    if-eqz p1, :cond_18

    .line 347
    or-int/lit8 p1, v0, 0x2

    .line 349
    move v0, p1

    .line 350
    :cond_18
    if-nez v0, :cond_d

    .line 352
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 354
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 356
    const/4 v6, 0x1

    .line 357
    const/4 v7, 0x0

    .line 358
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 361
    return-object v2

    .line 362
    :goto_3
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 364
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 366
    const/4 v6, 0x0

    .line 367
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 370
    return-object v2
.end method

.method public i(II)F
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 3
    const v1, -0x800001

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->o:F

    .line 11
    cmpl-float v1, v0, v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/w;->m:I

    .line 17
    if-ne v1, p1, :cond_1

    .line 19
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/w;->n:I

    .line 21
    if-ne v1, p2, :cond_1

    .line 23
    return v0

    .line 24
    :cond_1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/w;->f(II)F

    .line 27
    move-result v0

    .line 28
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->o:F

    .line 30
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->m:I

    .line 32
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/w;->n:I

    .line 34
    return v0
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getMaxSupportedInstances()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public k()[Landroid/media/MediaCodecInfo$CodecProfileLevel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, v0, Landroid/media/MediaCodecInfo$CodecCapabilities;->profileLevels:[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-object v0

    .line 11
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 14
    return-object v0
.end method

.method public m(I)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const-string p1, "channelCount.caps"

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    const-string p1, "channelCount.aCaps"

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 23
    return v1

    .line 24
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 26
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 28
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    .line 31
    move-result v0

    .line 32
    invoke-static {v2, v3, v0}, Landroidx/media3/exoplayer/mediacodec/w;->a(Ljava/lang/String;Ljava/lang/String;I)I

    .line 35
    move-result v0

    .line 36
    if-ge v0, p1, :cond_2

    .line 38
    const-string v0, "channelCount.support, "

    .line 40
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 47
    return v1

    .line 48
    :cond_2
    const/4 p1, 0x1

    .line 49
    return p1
.end method

.method public n(I)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const-string p1, "sampleRate.caps"

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    const-string p1, "sampleRate.aCaps"

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 23
    return v1

    .line 24
    :cond_1
    invoke-virtual {v0, p1}, Landroid/media/MediaCodecInfo$AudioCapabilities;->isSampleRateSupported(I)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 30
    const-string v0, "sampleRate.support, "

    .line 32
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 39
    return v1

    .line 40
    :cond_2
    const/4 p1, 0x1

    .line 41
    return p1
.end method

.method public r(Landroid/content/Context;Landroidx/media3/common/m0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->u(Landroidx/media3/common/m0;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0, p1, p2, v1}, Landroidx/media3/exoplayer/mediacodec/w;->o(Landroid/content/Context;Landroidx/media3/common/m0;Z)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->p(Landroidx/media3/common/m0;)Z

    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    return v1
.end method

.method public s(Landroid/content/Context;Landroidx/media3/common/m0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->u(Landroidx/media3/common/m0;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/mediacodec/w;->o(Landroid/content/Context;Landroidx/media3/common/m0;Z)Z

    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_1

    .line 16
    return v1

    .line 17
    :cond_1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/w;->p(Landroidx/media3/common/m0;)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v1

    .line 24
    :cond_2
    iget-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 26
    if-eqz p1, :cond_5

    .line 28
    iget p1, p2, Landroidx/media3/common/m0;->w:I

    .line 30
    if-lez p1, :cond_4

    .line 32
    iget v1, p2, Landroidx/media3/common/m0;->x:I

    .line 34
    if-gtz v1, :cond_3

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    iget p2, p2, Landroidx/media3/common/m0;->A:F

    .line 39
    float-to-double v2, p2

    .line 40
    invoke-virtual {p0, p1, v1, v2, v3}, Landroidx/media3/exoplayer/mediacodec/w;->y(IID)Z

    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_4
    :goto_0
    return v0

    .line 46
    :cond_5
    iget p1, p2, Landroidx/media3/common/m0;->I:I

    .line 48
    const/4 v2, -0x1

    .line 49
    if-eq p1, v2, :cond_6

    .line 51
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->n(I)Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_7

    .line 57
    :cond_6
    iget p1, p2, Landroidx/media3/common/m0;->H:I

    .line 59
    if-eq p1, v2, :cond_8

    .line 61
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->m(I)Z

    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_7

    .line 67
    goto :goto_1

    .line 68
    :cond_7
    return v1

    .line 69
    :cond_8
    :goto_1
    return v0
.end method

.method public t()Z
    .locals 6

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_1

    .line 8
    const-string v0, "video/x-vnd.on2.vp9"

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/w;->k()[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 21
    move-result-object v0

    .line 22
    array-length v1, v0

    .line 23
    move v3, v2

    .line 24
    :goto_0
    if-ge v3, v1, :cond_1

    .line 26
    aget-object v4, v0, v3

    .line 28
    iget v4, v4, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 30
    const/16 v5, 0x4000

    .line 32
    if-ne v4, v5, :cond_0

    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public v(Landroidx/media3/common/m0;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/w;->e:Z

    .line 7
    return p1

    .line 8
    :cond_0
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    iget-object p1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 16
    check-cast p1, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result p1

    .line 22
    const/16 v0, 0x2a

    .line 24
    if-ne p1, v0, :cond_1

    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public y(IID)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    const-string p1, "sizeAndRate.caps"

    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 11
    return v1

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    const-string p1, "sizeAndRate.vCaps"

    .line 20
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 23
    return v1

    .line 24
    :cond_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    const/16 v3, 0x1d

    .line 28
    const-string v4, "@"

    .line 30
    const-string v5, "x"

    .line 32
    const/4 v6, 0x1

    .line 33
    if-lt v2, v3, :cond_3

    .line 35
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/c0;->c(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)I

    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x2

    .line 40
    if-ne v2, v3, :cond_2

    .line 42
    return v6

    .line 43
    :cond_2
    if-ne v2, v6, :cond_3

    .line 45
    const-string v0, "sizeAndRate.cover, "

    .line 47
    invoke-static {v0, p1, v5, p2, v4}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 61
    return v1

    .line 62
    :cond_3
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/w;->d(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 65
    move-result v2

    .line 66
    if-nez v2, :cond_6

    .line 68
    if-ge p1, p2, :cond_5

    .line 70
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 72
    invoke-static {v2}, Landroidx/media3/exoplayer/mediacodec/w;->F(Ljava/lang/String;)Z

    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_5

    .line 78
    invoke-static {v0, p2, p1, p3, p4}, Landroidx/media3/exoplayer/mediacodec/w;->d(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_4

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const-string v0, "sizeAndRate.rotated, "

    .line 87
    invoke-static {v0, p1, v5, p2, v4}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object p1

    .line 98
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->z(Ljava/lang/String;)V

    .line 101
    goto :goto_1

    .line 102
    :cond_5
    :goto_0
    const-string v0, "sizeAndRate.support, "

    .line 104
    invoke-static {v0, p1, v5, p2, v4}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1, p3, p4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/w;->A(Ljava/lang/String;)V

    .line 118
    return v1

    .line 119
    :cond_6
    :goto_1
    return v6
.end method
