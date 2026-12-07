.class public abstract Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;
.super Landroidx/media3/exoplayer/b;
.source "MediaCodecRenderer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;,
        Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;,
        Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$b;,
        Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$c;
    }
.end annotation


# static fields
.field private static final A3:I = 0x2

.field private static final B3:I = 0x3

.field private static final C3:I = 0x0

.field private static final D3:I = 0x1

.field private static final E3:I = 0x2

.field private static final F3:[B

.field private static final G3:I = 0x20

.field protected static final n3:Z = false

.field protected static final o3:Ljava/lang/String;

.field protected static final p3:F = -1.0f

.field private static final q3:Ljava/lang/String;

.field private static final r3:J = 0x3e8L

.field private static final s3:I = 0x0

.field private static final t3:I = 0x1

.field private static final u3:I = 0x2

.field private static final v3:I = 0x0

.field private static final w3:I = 0x1

.field private static final x3:I = 0x2

.field private static final y3:I = 0x0

.field private static final z3:I = 0x1


# instance fields
.field private final A:Landroidx/media3/exoplayer/mediacodec/l;

.field private A2:Z

.field private final B:Landroid/media/MediaCodec$BufferInfo;

.field private B2:Z

.field private final C:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;",
            ">;"
        }
    .end annotation
.end field

.field private C2:Z

.field private final D:Landroidx/media3/exoplayer/audio/x1;

.field private D2:Z

.field private final E:Ljava/util/concurrent/atomic/AtomicInteger;

.field private E2:Z

.field private F:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F2:J

.field private G:Landroidx/media3/common/m0;

.field private G2:Z

.field private H:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H2:J

.field private I:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I2:I

.field private J2:I

.field private K2:Ljava/nio/ByteBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L:Landroidx/media3/exoplayer/h5$c;

.field private L2:Z

.field private M:Landroid/media/MediaCrypto;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private M2:Z

.field private N2:Z

.field private O2:Z

.field private P2:Z

.field private Q:J

.field private Q1:Z

.field private Q2:Z

.field private R2:I

.field private S2:I

.field private T2:I

.field private U2:Z

.field private V2:Z

.field private W2:Z

.field private X:F

.field private X2:J

.field private Y:F

.field private Y2:Z

.field private Z:Landroidx/media3/exoplayer/mediacodec/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Z2:Z

.field private a3:Z

.field private b3:Z

.field private c3:Landroidx/media3/exoplayer/ExoPlaybackException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field protected d3:Landroidx/media3/exoplayer/e;

.field private e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

.field private f3:J

.field private g3:Z

.field private h3:Z

.field private i3:Z

.field private j3:J

.field private k3:Landroidx/media3/exoplayer/c;

.field private l3:Landroidx/media3/exoplayer/c;

.field private m3:Lcom/google/common/collect/y6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private p0:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p1:Landroid/media/MediaFormat;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p2:F

.field private final s:Landroid/content/Context;

.field private final t:Landroidx/media3/exoplayer/mediacodec/u$b;

.field private final u:Landroidx/media3/exoplayer/mediacodec/h0;

.field private final v:Z

.field private final w:F

.field private w2:Ljava/util/ArrayDeque;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Landroidx/media3/exoplayer/mediacodec/w;",
            ">;"
        }
    .end annotation
.end field

.field private final x:Landroidx/media3/decoder/DecoderInputBuffer;

.field private x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final y:Landroidx/media3/decoder/DecoderInputBuffer;

.field private y2:Landroidx/media3/exoplayer/mediacodec/w;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final z:Landroidx/media3/decoder/DecoderInputBuffer;

.field private z2:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "MediaCodecRenderer"

    sput-object v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->q3:Ljava/lang/String;

    const-string v0, "MCRdebug"

    sput-object v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->o3:Ljava/lang/String;

    .line 1
    const/16 v0, 0x26

    .line 3
    new-array v0, v0, [B

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F3:[B

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x67t
        0x42t
        -0x40t
        0xbt
        -0x26t
        0x25t
        -0x70t
        0x0t
        0x0t
        0x1t
        0x68t
        -0x32t
        0xft
        0x13t
        0x20t
        0x0t
        0x0t
        0x1t
        0x65t
        -0x78t
        -0x7ct
        0xdt
        -0x32t
        0x71t
        0x18t
        -0x60t
        0x0t
        0x2ft
        -0x41t
        0x1ct
        0x31t
        -0x3dt
        0x27t
        0x5dt
        0x78t
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/b;-><init>(I)V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->s:Landroid/content/Context;

    .line 10
    iput-object p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->t:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 12
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    iput-object p4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->u:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 17
    iput-boolean p5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->v:Z

    .line 19
    iput p6, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w:F

    .line 21
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 28
    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->t()Landroidx/media3/decoder/DecoderInputBuffer;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 34
    new-instance p1, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-direct {p1, p2, p2}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 40
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 42
    new-instance p1, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 44
    const/4 p3, 0x2

    .line 45
    invoke-direct {p1, p3, p2}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(II)V

    .line 48
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 50
    new-instance p1, Landroidx/media3/exoplayer/mediacodec/l;

    .line 52
    invoke-direct {p1}, Landroidx/media3/exoplayer/mediacodec/l;-><init>()V

    .line 55
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 57
    new-instance p3, Landroid/media/MediaCodec$BufferInfo;

    .line 59
    invoke-direct {p3}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 62
    iput-object p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 64
    const/high16 p3, 0x3f800000    # 1.0f

    .line 66
    iput p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X:F

    .line 68
    iput p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y:F

    .line 70
    const-wide p3, -0x7fffffffffffffffL    # -4.9E-324

    .line 75
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q:J

    .line 77
    new-instance p5, Ljava/util/ArrayDeque;

    .line 79
    invoke-direct {p5}, Ljava/util/ArrayDeque;-><init>()V

    .line 82
    iput-object p5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 84
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->a()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 87
    move-result-object p5

    .line 88
    iput-object p5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 90
    invoke-virtual {p1, p2}, Landroidx/media3/decoder/DecoderInputBuffer;->q(I)V

    .line 93
    iget-object p1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 95
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 98
    move-result-object p5

    .line 99
    invoke-virtual {p1, p5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 102
    new-instance p1, Landroidx/media3/exoplayer/audio/x1;

    .line 104
    invoke-direct {p1}, Landroidx/media3/exoplayer/audio/x1;-><init>()V

    .line 107
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D:Landroidx/media3/exoplayer/audio/x1;

    .line 109
    const/high16 p1, -0x40800000    # -1.0f

    .line 111
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 113
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 115
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 117
    const/4 p1, -0x1

    .line 118
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 120
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 122
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H2:J

    .line 124
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 126
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f3:J

    .line 128
    iput-wide p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F2:J

    .line 130
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 132
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 134
    new-instance p1, Landroidx/media3/exoplayer/e;

    .line 136
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 139
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 141
    iput-boolean p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 143
    const-wide/16 p1, 0x0

    .line 145
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 147
    invoke-static {}, Lcom/google/common/collect/y6;->J()Lcom/google/common/collect/y6;

    .line 150
    move-result-object p1

    .line 151
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 153
    sget-object p1, Landroidx/media3/exoplayer/c;->b:Landroidx/media3/exoplayer/c;

    .line 155
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k3:Landroidx/media3/exoplayer/c;

    .line 157
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l3:Landroidx/media3/exoplayer/c;

    .line 159
    return-void
.end method

.method private A0(Landroid/media/MediaFormat;)V
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 12
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/c;->d(Landroid/media/MediaFormat;Ljava/util/Set;)Landroidx/media3/exoplayer/c$b;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroidx/media3/exoplayer/c$b;->a()Landroidx/media3/exoplayer/c;

    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l3:Landroidx/media3/exoplayer/c;

    .line 22
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/c;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    :goto_0
    return-void

    .line 29
    :cond_1
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l3:Landroidx/media3/exoplayer/c;

    .line 31
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B1(Landroidx/media3/exoplayer/c;)V

    .line 34
    return-void
.end method

.method private B0(Ljava/lang/String;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method private static C0(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private static D0(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    const/16 v2, 0x1d

    .line 7
    if-gt v1, v2, :cond_0

    .line 9
    const-string v1, "OMX.broadcom.video_decoder.tunnel"

    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 17
    const-string v1, "OMX.broadcom.video_decoder.tunnel.secure"

    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 25
    const-string v1, "OMX.bcm.vdec.avc.tunnel"

    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 33
    const-string v1, "OMX.bcm.vdec.avc.tunnel.secure"

    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_1

    .line 41
    const-string v1, "OMX.bcm.vdec.hevc.tunnel"

    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_1

    .line 49
    const-string v1, "OMX.bcm.vdec.hevc.tunnel.secure"

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 57
    :cond_0
    const-string v0, "Amazon"

    .line 59
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 67
    const-string v0, "AFTS"

    .line 69
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 77
    iget-boolean p0, p0, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 79
    if-eqz p0, :cond_2

    .line 81
    :cond_1
    const/4 p0, 0x1

    .line 82
    return p0

    .line 83
    :cond_2
    const/4 p0, 0x0

    .line 84
    return p0
.end method

.method private static E0(Ljava/lang/String;)Z
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const-string v0, "c2.android.aac.decoder"

    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private G0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1()V

    .line 7
    return-void
.end method

.method private H0()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    iput v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 8
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B2:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    iput v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 19
    :cond_1
    return v1
.end method

.method private I0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 8
    const/4 v0, 0x3

    .line 9
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N1()V

    .line 15
    return-void
.end method

.method private J0()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 6
    iput v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 8
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B2:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2()V

    .line 24
    :goto_0
    return v1
.end method

.method private J1()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 12
    iput-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P1()V

    .line 17
    return-void

    .line 18
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N1()V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O0()V

    .line 25
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2()V

    .line 28
    return-void

    .line 29
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O0()V

    .line 32
    return-void
.end method

.method private K0(JJ)Z
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v5, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m1()Z

    .line 11
    move-result v1

    .line 12
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    const/4 v15, 0x1

    .line 18
    const/4 v4, 0x0

    .line 19
    if-nez v1, :cond_8

    .line 21
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 23
    invoke-interface {v5, v1}, Landroidx/media3/exoplayer/mediacodec/u;->f(Landroid/media/MediaCodec$BufferInfo;)I

    .line 26
    move-result v1

    .line 27
    if-gez v1, :cond_4

    .line 29
    const/4 v5, -0x2

    .line 30
    if-ne v1, v5, :cond_0

    .line 32
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L1()V

    .line 35
    return v15

    .line 36
    :cond_0
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E2:Z

    .line 38
    if-eqz v1, :cond_2

    .line 40
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 42
    if-nez v1, :cond_1

    .line 44
    iget v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 46
    const/4 v5, 0x2

    .line 47
    if-ne v1, v5, :cond_2

    .line 49
    :cond_1
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 52
    :cond_2
    iget-wide v5, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F2:J

    .line 54
    cmp-long v1, v5, v2

    .line 56
    if-eqz v1, :cond_3

    .line 58
    const-wide/16 v1, 0x64

    .line 60
    add-long/2addr v5, v1

    .line 61
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Landroidx/media3/common/util/k;->currentTimeMillis()J

    .line 68
    move-result-wide v1

    .line 69
    cmp-long v1, v5, v1

    .line 71
    if-gez v1, :cond_3

    .line 73
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 76
    :cond_3
    return v4

    .line 77
    :cond_4
    iget-object v6, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 79
    iget-wide v7, v6, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 81
    iget-wide v9, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 83
    sub-long/2addr v7, v9

    .line 84
    iput-wide v7, v6, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 86
    iget-boolean v7, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D2:Z

    .line 88
    if-eqz v7, :cond_5

    .line 90
    iput-boolean v4, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D2:Z

    .line 92
    invoke-interface {v5, v1, v4}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 95
    return v15

    .line 96
    :cond_5
    iget v7, v6, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 98
    if-nez v7, :cond_6

    .line 100
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 102
    and-int/lit8 v6, v6, 0x4

    .line 104
    if-eqz v6, :cond_6

    .line 106
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 109
    return v4

    .line 110
    :cond_6
    iput v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 112
    invoke-interface {v5, v1}, Landroidx/media3/exoplayer/mediacodec/u;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 115
    move-result-object v1

    .line 116
    iput-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K2:Ljava/nio/ByteBuffer;

    .line 118
    if-eqz v1, :cond_7

    .line 120
    iget-object v6, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 122
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 124
    invoke-virtual {v1, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 127
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K2:Ljava/nio/ByteBuffer;

    .line 129
    iget-object v6, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 131
    iget v7, v6, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 133
    iget v6, v6, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 135
    add-int/2addr v7, v6

    .line 136
    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 139
    :cond_7
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 141
    iget-wide v6, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 143
    invoke-virtual {v0, v6, v7}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->q2(J)V

    .line 146
    :cond_8
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 148
    if-nez v1, :cond_a

    .line 150
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 152
    iget-wide v6, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 154
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 157
    move-result-wide v8

    .line 158
    cmp-long v1, v6, v8

    .line 160
    if-gez v1, :cond_9

    .line 162
    goto :goto_0

    .line 163
    :cond_9
    move v1, v4

    .line 164
    goto :goto_1

    .line 165
    :cond_a
    :goto_0
    move v1, v15

    .line 166
    :goto_1
    iput-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L2:Z

    .line 168
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 170
    invoke-static {v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 173
    move-result-wide v6

    .line 174
    cmp-long v1, v6, v2

    .line 176
    if-eqz v1, :cond_b

    .line 178
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 180
    invoke-static {v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 183
    move-result-wide v1

    .line 184
    iget-object v3, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 186
    iget-wide v6, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 188
    cmp-long v1, v1, v6

    .line 190
    if-gtz v1, :cond_b

    .line 192
    move v13, v15

    .line 193
    goto :goto_2

    .line 194
    :cond_b
    move v13, v4

    .line 195
    :goto_2
    iput-boolean v13, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M2:Z

    .line 197
    iget-object v6, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K2:Ljava/nio/ByteBuffer;

    .line 199
    iget v7, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 201
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 203
    iget v8, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 205
    iget-wide v10, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 207
    iget-boolean v12, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L2:Z

    .line 209
    iget-object v14, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 211
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    const/4 v9, 0x1

    .line 215
    move-wide/from16 v1, p1

    .line 217
    move/from16 v16, v4

    .line 219
    move-wide/from16 v3, p3

    .line 221
    invoke-virtual/range {v0 .. v14}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z

    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_f

    .line 227
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 229
    iget-wide v1, v1, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 231
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G1(J)V

    .line 234
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B:Landroid/media/MediaCodec$BufferInfo;

    .line 236
    iget v1, v1, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 238
    and-int/lit8 v1, v1, 0x4

    .line 240
    if-eqz v1, :cond_c

    .line 242
    move v4, v15

    .line 243
    goto :goto_3

    .line 244
    :cond_c
    move/from16 v4, v16

    .line 246
    :goto_3
    if-nez v4, :cond_d

    .line 248
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V2:Z

    .line 250
    if-eqz v1, :cond_d

    .line 252
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M2:Z

    .line 254
    if-eqz v1, :cond_d

    .line 256
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 259
    move-result-object v1

    .line 260
    invoke-interface {v1}, Landroidx/media3/common/util/k;->currentTimeMillis()J

    .line 263
    move-result-wide v1

    .line 264
    iput-wide v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F2:J

    .line 266
    :cond_d
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V1()V

    .line 269
    if-nez v4, :cond_e

    .line 271
    return v15

    .line 272
    :cond_e
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 275
    :cond_f
    return v16
.end method

.method private L0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)Z
    .locals 5
    .param p3    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ne p3, p4, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x1

    .line 6
    if-eqz p4, :cond_a

    .line 8
    if-nez p3, :cond_1

    .line 10
    goto/16 :goto_0

    .line 12
    :cond_1
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_2

    .line 18
    return v1

    .line 19
    :cond_2
    invoke-interface {p3}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_a

    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_3

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    instance-of v2, v2, Landroidx/media3/exoplayer/drm/y;

    .line 42
    if-nez v2, :cond_4

    .line 44
    return v0

    .line 45
    :cond_4
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->f()Ljava/util/UUID;

    .line 48
    move-result-object v2

    .line 49
    invoke-interface {p3}, Landroidx/media3/exoplayer/drm/DrmSession;->f()Ljava/util/UUID;

    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_5

    .line 59
    return v1

    .line 60
    :cond_5
    sget-object v2, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 62
    invoke-interface {p3}, Landroidx/media3/exoplayer/drm/DrmSession;->f()Ljava/util/UUID;

    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {v2, p3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p3

    .line 70
    if-nez p3, :cond_a

    .line 72
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->f()Ljava/util/UUID;

    .line 75
    move-result-object p3

    .line 76
    invoke-virtual {v2, p3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 79
    move-result p3

    .line 80
    if-eqz p3, :cond_6

    .line 82
    goto :goto_0

    .line 83
    :cond_6
    iget-boolean p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->g:Z

    .line 85
    if-nez p1, :cond_9

    .line 87
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 90
    move-result p1

    .line 91
    const/4 p3, 0x2

    .line 92
    if-eq p1, p3, :cond_8

    .line 94
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 97
    move-result p1

    .line 98
    const/4 p3, 0x3

    .line 99
    if-eq p1, p3, :cond_7

    .line 101
    invoke-interface {p4}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 104
    move-result p1

    .line 105
    const/4 p3, 0x4

    .line 106
    if-ne p1, p3, :cond_9

    .line 108
    :cond_7
    iget-object p1, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-interface {p4, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->i(Ljava/lang/String;)Z

    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_9

    .line 119
    :cond_8
    return v1

    .line 120
    :cond_9
    return v0

    .line 121
    :cond_a
    :goto_0
    return v1
.end method

.method private L1()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W2:Z

    .line 4
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-interface {v1}, Landroidx/media3/exoplayer/mediacodec/u;->getOutputFormat()Landroid/media/MediaFormat;

    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 15
    if-eqz v2, :cond_0

    .line 17
    const-string v2, "width"

    .line 19
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x20

    .line 25
    if-ne v2, v3, :cond_0

    .line 27
    const-string v2, "height"

    .line 29
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 32
    move-result v2

    .line 33
    if-ne v2, v3, :cond_0

    .line 35
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D2:Z

    .line 37
    return-void

    .line 38
    :cond_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 40
    const/16 v3, 0x1d

    .line 42
    if-lt v2, v3, :cond_1

    .line 44
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A0(Landroid/media/MediaFormat;)V

    .line 47
    :cond_1
    iput-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1:Landroid/media/MediaFormat;

    .line 49
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1:Z

    .line 51
    return-void
.end method

.method private M1(I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 7
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 12
    or-int/lit8 p1, p1, 0x4

    .line 14
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 17
    move-result p1

    .line 18
    const/4 v1, -0x5

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne p1, v1, :cond_0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;

    .line 25
    return v2

    .line 26
    :cond_0
    const/4 v0, -0x4

    .line 27
    if-ne p1, v0, :cond_1

    .line 29
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 31
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 39
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 42
    :cond_1
    const/4 p1, 0x0

    .line 43
    return p1
.end method

.method private N0()Z
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    const/4 v7, 0x0

    .line 4
    if-eqz v0, :cond_1a

    .line 6
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 8
    const/4 v8, 0x2

    .line 9
    if-eq v1, v8, :cond_1a

    .line 11
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 13
    if-eqz v1, :cond_0

    .line 15
    goto/16 :goto_3

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 22
    if-gez v1, :cond_2

    .line 24
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->m()I

    .line 27
    move-result v1

    .line 28
    iput v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 30
    if-gez v1, :cond_1

    .line 32
    goto/16 :goto_3

    .line 34
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 36
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/mediacodec/u;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 39
    move-result-object v1

    .line 40
    iput-object v1, v2, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 42
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 44
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 47
    :cond_2
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 49
    const/4 v9, 0x1

    .line 50
    if-ne v1, v9, :cond_4

    .line 52
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E2:Z

    .line 54
    if-eqz v1, :cond_3

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    iput-boolean v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V2:Z

    .line 59
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 61
    const/4 v2, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    const-wide/16 v4, 0x0

    .line 65
    const/4 v6, 0x4

    .line 66
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->queueInputBuffer(IIIJI)V

    .line 69
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U1()V

    .line 72
    :goto_0
    iput v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 74
    return v7

    .line 75
    :cond_4
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C2:Z

    .line 77
    if-eqz v1, :cond_5

    .line 79
    iput-boolean v7, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C2:Z

    .line 81
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 83
    iget-object v1, v1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    sget-object v2, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F3:[B

    .line 90
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 93
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 95
    array-length v3, v2

    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v2, 0x0

    .line 98
    const-wide/16 v4, 0x0

    .line 100
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->queueInputBuffer(IIIJI)V

    .line 103
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U1()V

    .line 106
    iput-boolean v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 108
    return v9

    .line 109
    :cond_5
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 111
    if-ne v1, v9, :cond_7

    .line 113
    move v1, v7

    .line 114
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 116
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    iget-object v2, v2, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 121
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 124
    move-result v2

    .line 125
    if-ge v1, v2, :cond_6

    .line 127
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 129
    iget-object v2, v2, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 131
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    move-result-object v2

    .line 135
    check-cast v2, [B

    .line 137
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 139
    iget-object v3, v3, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 141
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 147
    add-int/lit8 v1, v1, 0x1

    .line 149
    goto :goto_1

    .line 150
    :cond_6
    iput v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 152
    :cond_7
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 154
    iget-object v1, v1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 156
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 162
    move-result v1

    .line 163
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 166
    move-result-object v2

    .line 167
    :try_start_0
    new-instance v3, Landroidx/media3/exoplayer/mediacodec/d0;

    .line 169
    invoke-direct {v3, p0, v2}, Landroidx/media3/exoplayer/mediacodec/d0;-><init>(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;Landroidx/media3/exoplayer/s3;)V

    .line 172
    invoke-interface {v0, v3}, Landroidx/media3/exoplayer/mediacodec/u;->d(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Landroidx/media3/decoder/DecoderInputBuffer$InsufficientCapacityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 175
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 177
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 180
    move-result v3

    .line 181
    const/4 v4, -0x3

    .line 182
    if-ne v3, v4, :cond_8

    .line 184
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_1a

    .line 190
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 193
    move-result-object v0

    .line 194
    iget-wide v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 196
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 199
    return v7

    .line 200
    :cond_8
    const/4 v4, -0x5

    .line 201
    if-ne v3, v4, :cond_a

    .line 203
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 205
    if-ne v0, v8, :cond_9

    .line 207
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 209
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 212
    iput v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 214
    :cond_9
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;

    .line 217
    return v9

    .line 218
    :cond_a
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 220
    invoke-virtual {v2}, Landroidx/media3/decoder/a;->j()Z

    .line 223
    move-result v2

    .line 224
    if-eqz v2, :cond_e

    .line 226
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 229
    move-result-object v1

    .line 230
    iget-wide v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 232
    invoke-static {v1, v2, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 235
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 237
    if-ne v1, v8, :cond_b

    .line 239
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 241
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 244
    iput v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 246
    :cond_b
    iput-boolean v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 248
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 250
    if-nez v1, :cond_c

    .line 252
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 255
    return v7

    .line 256
    :cond_c
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E2:Z

    .line 258
    if-eqz v1, :cond_d

    .line 260
    goto/16 :goto_3

    .line 262
    :cond_d
    iput-boolean v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V2:Z

    .line 264
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 266
    const/4 v2, 0x0

    .line 267
    const/4 v3, 0x0

    .line 268
    const-wide/16 v4, 0x0

    .line 270
    const/4 v6, 0x4

    .line 271
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->queueInputBuffer(IIIJI)V

    .line 274
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U1()V

    .line 277
    return v7

    .line 278
    :cond_e
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 280
    if-nez v2, :cond_f

    .line 282
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 284
    invoke-virtual {v2}, Landroidx/media3/decoder/a;->l()Z

    .line 287
    move-result v2

    .line 288
    if-nez v2, :cond_f

    .line 290
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 292
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 295
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 297
    if-ne v0, v8, :cond_10

    .line 299
    iput v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 301
    return v9

    .line 302
    :cond_f
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 304
    iget-wide v3, v2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 306
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d2(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_11

    .line 312
    :cond_10
    return v9

    .line 313
    :cond_11
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 315
    invoke-virtual {v2}, Landroidx/media3/decoder/DecoderInputBuffer;->s()Z

    .line 318
    move-result v2

    .line 319
    if-eqz v2, :cond_12

    .line 321
    iget-object v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 323
    iget-object v5, v5, Landroidx/media3/decoder/DecoderInputBuffer;->c:Landroidx/media3/decoder/c;

    .line 325
    invoke-virtual {v5, v1}, Landroidx/media3/decoder/c;->b(I)V

    .line 328
    :cond_12
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 330
    if-eqz v1, :cond_13

    .line 332
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 335
    move-result-object v1

    .line 336
    invoke-static {v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;

    .line 339
    move-result-object v5

    .line 340
    iget-object v6, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 342
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 345
    invoke-virtual {v5, v3, v4, v6}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 348
    invoke-static {v1, v9}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->e(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;Z)Z

    .line 351
    iput-boolean v7, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 353
    :cond_13
    iget-wide v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 355
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 358
    move-result-wide v5

    .line 359
    iput-wide v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 361
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 364
    move-result v1

    .line 365
    if-nez v1, :cond_14

    .line 367
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 369
    invoke-virtual {v1}, Landroidx/media3/decoder/a;->m()Z

    .line 372
    move-result v1

    .line 373
    if-eqz v1, :cond_15

    .line 375
    :cond_14
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 378
    move-result-object v1

    .line 379
    iget-wide v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 381
    invoke-static {v1, v5, v6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 384
    :cond_15
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 386
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 389
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 391
    invoke-virtual {v1}, Landroidx/media3/decoder/a;->i()Z

    .line 394
    move-result v1

    .line 395
    if-eqz v1, :cond_16

    .line 397
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 399
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l1(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 402
    :cond_16
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 404
    if-eqz v1, :cond_18

    .line 406
    iget-wide v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 408
    cmp-long v1, v3, v5

    .line 410
    if-gtz v1, :cond_17

    .line 412
    iget-wide v10, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 414
    sub-long/2addr v5, v3

    .line 415
    const-wide/16 v12, 0x1

    .line 417
    add-long/2addr v5, v12

    .line 418
    add-long/2addr v5, v10

    .line 419
    iput-wide v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 421
    :cond_17
    iput-wide v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 423
    iput-boolean v7, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 425
    :cond_18
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 427
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I1(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 430
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 432
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T0(Landroidx/media3/decoder/DecoderInputBuffer;)I

    .line 435
    move-result v6

    .line 436
    iget-wide v10, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 438
    add-long v4, v3, v10

    .line 440
    if-eqz v2, :cond_19

    .line 442
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 444
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 446
    iget-object v3, v2, Landroidx/media3/decoder/DecoderInputBuffer;->c:Landroidx/media3/decoder/c;

    .line 448
    const/4 v2, 0x0

    .line 449
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->a(IILandroidx/media3/decoder/c;JI)V

    .line 452
    goto :goto_2

    .line 453
    :cond_19
    iget v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 455
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 457
    iget-object v2, v2, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 459
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 462
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 465
    move-result v3

    .line 466
    const/4 v2, 0x0

    .line 467
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/u;->queueInputBuffer(IIIJI)V

    .line 470
    :goto_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U1()V

    .line 473
    iput-boolean v9, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 475
    iput v7, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 477
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 479
    iget v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 481
    add-int/2addr v1, v9

    .line 482
    iput v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 484
    return v9

    .line 485
    :catch_0
    move-exception v0

    .line 486
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z1(Ljava/lang/Exception;)V

    .line 489
    invoke-direct {p0, v7}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M1(I)Z

    .line 492
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O0()V

    .line 495
    return v9

    .line 496
    :cond_1a
    :goto_3
    return v7
.end method

.method private N1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 7
    return-void
.end method

.method private O0()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R1()V

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R1()V

    .line 17
    throw v0
.end method

.method private Q0()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h2()Z

    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 17
    return v2

    .line 18
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e2()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 24
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O0()V

    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 30
    :goto_0
    return v1
.end method

.method private Q1()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T1()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P2:Z

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 9
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->f()V

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 14
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 17
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O2:Z

    .line 19
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D:Landroidx/media3/exoplayer/audio/x1;

    .line 21
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/x1;->d()V

    .line 24
    return-void
.end method

.method private R0(Z)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/mediacodec/w;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->u:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 8
    invoke-virtual {p0, v1, v0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z0(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;Z)Ljava/util/List;

    .line 11
    move-result-object v1

    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->u:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p0, p1, v0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z0(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;Z)Ljava/util/List;

    .line 29
    move-result-object p1

    .line 30
    move-object v1, p1

    .line 31
    check-cast v1, Ljava/util/ArrayList;

    .line 33
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    const-string v2, "Drm session requires secure decoder for "

    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    const-string v0, ", but no secure decoder available. Trying to proceed with "

    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    const-string v0, "."

    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    const-string v1, "MediaCodecRenderer"

    .line 70
    invoke-static {v1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    :cond_0
    return-object p1

    .line 74
    :cond_1
    return-object v1
.end method

.method private T1()V
    .locals 3

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    iput-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 11
    move-result-object v2

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 15
    iput-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f3:J

    .line 17
    return-void
.end method

.method private U1()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I2:I

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, v0, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 9
    return-void
.end method

.method private V1()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K2:Ljava/nio/ByteBuffer;

    .line 7
    return-void
.end method

.method private W1(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private X1(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)V
    .locals 4

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long v0, v0, v2

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g3:Z

    .line 19
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 22
    move-result-wide v0

    .line 23
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F1(J)V

    .line 26
    :cond_0
    return-void
.end method

.method private b2(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private c2(J)Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 19
    move-result-wide v0

    .line 20
    sub-long/2addr v0, p1

    .line 21
    iget-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q:J

    .line 23
    cmp-long p1, v0, p1

    .line 25
    if-gez p1, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method

.method private d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->getLast()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 20
    return-object v0
.end method

.method protected static l2(Landroidx/media3/common/m0;)Z
    .locals 1

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0;->Q:I

    .line 3
    if-eqz p0, :cond_1

    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p0, v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method private m1()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 3
    if-ltz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method private n1()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/l;->A()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 14
    move-result-wide v2

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/l;->y()J

    .line 20
    move-result-wide v4

    .line 21
    invoke-direct {p0, v2, v3, v4, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->t1(JJ)Z

    .line 24
    move-result v0

    .line 25
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 27
    iget-wide v4, v4, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 29
    invoke-direct {p0, v2, v3, v4, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->t1(JJ)Z

    .line 32
    move-result v2

    .line 33
    if-ne v0, v2, :cond_1

    .line 35
    return v1

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    return v0
.end method

.method private n2(Landroidx/media3/common/m0;)Z
    .locals 4
    .param p1    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 6
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 8
    const/4 v2, 0x3

    .line 9
    if-eq v0, v2, :cond_5

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y:F

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->c0()[Landroidx/media3/common/m0;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p0, v0, p1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X0(FLandroidx/media3/common/m0;[Landroidx/media3/common/m0;)F

    .line 30
    move-result p1

    .line 31
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 33
    cmpl-float v2, v0, p1

    .line 35
    if-nez v2, :cond_1

    .line 37
    return v1

    .line 38
    :cond_1
    const/high16 v2, -0x40800000    # -1.0f

    .line 40
    cmpl-float v3, p1, v2

    .line 42
    if-nez v3, :cond_2

    .line 44
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I0()V

    .line 47
    const/4 p1, 0x0

    .line 48
    return p1

    .line 49
    :cond_2
    cmpl-float v0, v0, v2

    .line 51
    if-nez v0, :cond_4

    .line 53
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w:F

    .line 55
    cmpl-float v0, p1, v0

    .line 57
    if-lez v0, :cond_3

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return v1

    .line 61
    :cond_4
    :goto_0
    new-instance v0, Landroid/os/Bundle;

    .line 63
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 66
    const-string v2, "operating-rate"

    .line 68
    invoke-virtual {v0, v2, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 71
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-interface {v2, v0}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 79
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 81
    :cond_5
    :goto_1
    return v1
.end method

.method private o1(Landroidx/media3/common/m0;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G0()V

    .line 4
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 6
    const-string v0, "audio/mp4a-latm"

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_0

    .line 15
    const-string v0, "audio/mpeg"

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    const-string v0, "audio/opus"

    .line 25
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_0

    .line 31
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 33
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/mediacodec/l;->B(I)V

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 39
    const/16 v0, 0x20

    .line 41
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/mediacodec/l;->B(I)V

    .line 44
    :goto_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 46
    return-void
.end method

.method private o2(Lcom/google/common/collect/y6;)V
    .locals 5
    .annotation build Landroidx/annotation/x0;
        value = 0x1d
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/common/collect/y6;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    const/16 v1, 0x1f

    .line 14
    if-lt v0, v1, :cond_4

    .line 16
    new-instance v0, Ljava/util/HashSet;

    .line 18
    invoke-direct {v0, p1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 21
    new-instance v1, Ljava/util/HashSet;

    .line 23
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 28
    invoke-virtual {v2}, Lcom/google/common/collect/y6;->l()Lcom/google/common/collect/mb;

    .line 31
    move-result-object v2

    .line 32
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/lang/String;

    .line 44
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_1

    .line 50
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 56
    if-eqz v2, :cond_4

    .line 58
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_3

    .line 64
    new-instance v3, Ljava/util/ArrayList;

    .line 66
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 69
    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/mediacodec/u;->k(Ljava/util/List;)V

    .line 72
    :cond_3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 78
    new-instance v1, Ljava/util/ArrayList;

    .line 80
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 83
    invoke-interface {v2, v1}, Landroidx/media3/exoplayer/mediacodec/u;->b(Ljava/util/List;)V

    .line 86
    :cond_4
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 88
    return-void
.end method

.method private p1(Landroidx/media3/exoplayer/mediacodec/w;Landroid/media/MediaCrypto;)V
    .locals 17
    .param p2    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    const-string v2, "createCodec:"

    .line 7
    iput-object v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 9
    iget-object v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iget-object v4, v0, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 16
    iget v5, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y:F

    .line 18
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->c0()[Landroidx/media3/common/m0;

    .line 21
    move-result-object v6

    .line 22
    invoke-virtual {v1, v5, v3, v6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X0(FLandroidx/media3/common/m0;[Landroidx/media3/common/m0;)F

    .line 25
    move-result v5

    .line 26
    iget v6, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w:F

    .line 28
    cmpg-float v6, v5, v6

    .line 30
    if-gtz v6, :cond_0

    .line 32
    const/high16 v5, -0x40800000    # -1.0f

    .line 34
    :cond_0
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 37
    move-result-object v6

    .line 38
    invoke-interface {v6}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 41
    move-result-wide v6

    .line 42
    move-object/from16 v8, p2

    .line 44
    invoke-virtual {v1, v0, v3, v8, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f1(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroid/media/MediaCrypto;F)Landroidx/media3/exoplayer/mediacodec/u$a;

    .line 47
    move-result-object v8

    .line 48
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    const/16 v10, 0x1f

    .line 52
    if-lt v9, v10, :cond_1

    .line 54
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->b0()Landroidx/media3/exoplayer/analytics/j4;

    .line 57
    move-result-object v11

    .line 58
    invoke-static {v8, v11}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$b;->a(Landroidx/media3/exoplayer/mediacodec/u$a;Landroidx/media3/exoplayer/analytics/j4;)V

    .line 61
    :cond_1
    :try_start_0
    new-instance v11, Ljava/lang/StringBuilder;

    .line 63
    invoke-direct {v11, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object v2

    .line 73
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 76
    iget-object v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->t:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 78
    invoke-interface {v2, v8}, Landroidx/media3/exoplayer/mediacodec/u$b;->a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;

    .line 81
    move-result-object v2

    .line 82
    iput-object v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 84
    new-instance v11, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$c;

    .line 86
    const/4 v12, 0x0

    .line 87
    invoke-direct {v11, v1, v12}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$c;-><init>(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$a;)V

    .line 90
    invoke-interface {v2, v11}, Landroidx/media3/exoplayer/mediacodec/u;->g(Landroidx/media3/exoplayer/mediacodec/u$c;)Z

    .line 93
    move-result v2

    .line 94
    iput-boolean v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G2:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 99
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 102
    move-result-object v2

    .line 103
    invoke-interface {v2}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 106
    move-result-wide v11

    .line 107
    iget-object v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->s:Landroid/content/Context;

    .line 109
    invoke-virtual {v0, v2, v3}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_2

    .line 115
    invoke-static {v3}, Landroidx/media3/common/m0;->l(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 118
    move-result-object v2

    .line 119
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 122
    move-result-object v2

    .line 123
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 125
    const-string v14, "Format exceeds selected codec\'s capabilities [%s, %s]"

    .line 127
    invoke-static {v13, v14, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    move-result-object v2

    .line 131
    const-string v13, "MediaCodecRenderer"

    .line 133
    invoke-static {v13, v2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    :cond_2
    iput v5, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 138
    iput-object v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 140
    const/4 v2, 0x0

    .line 141
    iput v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 143
    invoke-static {v4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E0(Ljava/lang/String;)Z

    .line 146
    move-result v3

    .line 147
    iput-boolean v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A2:Z

    .line 149
    iput-boolean v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B2:Z

    .line 151
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D0(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 154
    move-result v0

    .line 155
    iput-boolean v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E2:Z

    .line 157
    iget-object v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 159
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    invoke-interface {v0}, Landroidx/media3/exoplayer/mediacodec/u;->c()Z

    .line 165
    move-result v0

    .line 166
    const/4 v3, 0x1

    .line 167
    if-eqz v0, :cond_4

    .line 169
    iput-boolean v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q2:Z

    .line 171
    iput v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 173
    iget v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 175
    if-eqz v0, :cond_3

    .line 177
    move v2, v3

    .line 178
    :cond_3
    iput-boolean v2, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C2:Z

    .line 180
    :cond_4
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->getState()I

    .line 183
    move-result v0

    .line 184
    const/4 v2, 0x2

    .line 185
    if-ne v0, v2, :cond_5

    .line 187
    invoke-virtual {v1}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 190
    move-result-object v0

    .line 191
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 194
    move-result-wide v13

    .line 195
    const-wide/16 v15, 0x3e8

    .line 197
    add-long/2addr v13, v15

    .line 198
    iput-wide v13, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H2:J

    .line 200
    :cond_5
    iget-object v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 202
    iget v2, v0, Landroidx/media3/exoplayer/e;->a:I

    .line 204
    add-int/2addr v2, v3

    .line 205
    iput v2, v0, Landroidx/media3/exoplayer/e;->a:I

    .line 207
    sub-long v6, v11, v6

    .line 209
    if-lt v9, v10, :cond_6

    .line 211
    iget-object v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 213
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_6

    .line 219
    iget-object v0, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 221
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    new-instance v2, Ljava/util/ArrayList;

    .line 226
    iget-object v3, v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m3:Lcom/google/common/collect/y6;

    .line 228
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 231
    invoke-interface {v0, v2}, Landroidx/media3/exoplayer/mediacodec/u;->b(Ljava/util/List;)V

    .line 234
    :cond_6
    move-object v2, v4

    .line 235
    move-object v3, v8

    .line 236
    move-wide v4, v11

    .line 237
    invoke-virtual/range {v1 .. v7}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A1(Ljava/lang/String;Landroidx/media3/exoplayer/mediacodec/u$a;JJ)V

    .line 240
    return-void

    .line 241
    :catchall_0
    move-exception v0

    .line 242
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 245
    throw v0
.end method

.method private p2()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Landroidx/media3/exoplayer/drm/y;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    check-cast v0, Landroidx/media3/exoplayer/drm/y;

    .line 21
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/y;->b:[B

    .line 23
    invoke-virtual {v1, v0}, Landroid/media/MediaCrypto;->setMediaDrmSession([B)V
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v0

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 30
    const/16 v2, 0x1776

    .line 32
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 35
    move-result-object v0

    .line 36
    throw v0

    .line 37
    :cond_0
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 39
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 42
    const/4 v0, 0x0

    .line 43
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 45
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 47
    return-void
.end method

.method private q1()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .annotation runtime Lxc/m;
        value = {
            "this.codecDrmSession"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 18
    move-result-object v3

    .line 19
    sget-boolean v4, Landroidx/media3/exoplayer/drm/y;->d:Z

    .line 21
    if-eqz v4, :cond_2

    .line 23
    instance-of v4, v3, Landroidx/media3/exoplayer/drm/y;

    .line 25
    if-eqz v4, :cond_2

    .line 27
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 30
    move-result v4

    .line 31
    if-eq v4, v2, :cond_1

    .line 33
    const/4 v5, 0x4

    .line 34
    if-eq v4, v5, :cond_2

    .line 36
    return v1

    .line 37
    :cond_1
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 46
    iget v2, v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;->a:I

    .line 48
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 51
    move-result-object v0

    .line 52
    throw v0

    .line 53
    :cond_2
    if-nez v3, :cond_4

    .line 55
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 58
    move-result-object v0

    .line 59
    if-eqz v0, :cond_3

    .line 61
    return v2

    .line 62
    :cond_3
    return v1

    .line 63
    :cond_4
    instance-of v0, v3, Landroidx/media3/exoplayer/drm/y;

    .line 65
    if-eqz v0, :cond_5

    .line 67
    check-cast v3, Landroidx/media3/exoplayer/drm/y;

    .line 69
    :try_start_0
    new-instance v0, Landroid/media/MediaCrypto;

    .line 71
    iget-object v1, v3, Landroidx/media3/exoplayer/drm/y;->a:Ljava/util/UUID;

    .line 73
    iget-object v3, v3, Landroidx/media3/exoplayer/drm/y;->b:[B

    .line 75
    invoke-direct {v0, v1, v3}, Landroid/media/MediaCrypto;-><init>(Ljava/util/UUID;[B)V

    .line 78
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    goto :goto_1

    .line 81
    :catch_0
    move-exception v0

    .line 82
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 84
    const/16 v2, 0x1776

    .line 86
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 89
    move-result-object v0

    .line 90
    throw v0

    .line 91
    :cond_5
    :goto_1
    return v2
.end method

.method private t1(JJ)Z
    .locals 2

    .prologue
    .line 1
    cmp-long v0, p3, p1

    .line 3
    if-gez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 11
    const-string v1, "audio/opus"

    .line 13
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-static {p1, p2, p3, p4}, Landroidx/media3/container/j;->g(JJ)Z

    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1

    .line 25
    :cond_0
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public static synthetic u0(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;Landroidx/media3/exoplayer/s3;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, p1, v1, v2}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 9
    move-result p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 13
    return-void
.end method

.method private static u1(Ljava/lang/IllegalStateException;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p0, Landroid/media/MediaCodec$CodecException;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 10
    move-result-object p0

    .line 11
    array-length v0, p0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-lez v0, :cond_1

    .line 15
    aget-object p0, p0, v2

    .line 17
    invoke-virtual {p0}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    const-string v0, "android.media.MediaCodec"

    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 29
    return v1

    .line 30
    :cond_1
    return v2
.end method

.method static synthetic v0(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;)Landroidx/media3/exoplayer/h5$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L:Landroidx/media3/exoplayer/h5$c;

    .line 3
    return-object p0
.end method

.method private x0()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 11
    move-result-object v0

    .line 12
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 14
    invoke-virtual {v2}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 19
    invoke-virtual {v2}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 22
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {p0, v0, v2, v3}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 28
    move-result v2

    .line 29
    const/4 v4, -0x5

    .line 30
    if-eq v2, v4, :cond_c

    .line 32
    const/4 v4, -0x4

    .line 33
    if-eq v2, v4, :cond_3

    .line 35
    const/4 v0, -0x3

    .line 36
    if-ne v2, v0, :cond_2

    .line 38
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 44
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 47
    move-result-object v0

    .line 48
    iget-wide v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 50
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 59
    throw v0

    .line 60
    :cond_3
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 62
    invoke-virtual {v2}, Landroidx/media3/decoder/a;->j()Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_4

    .line 68
    iput-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 70
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 73
    move-result-object v0

    .line 74
    iget-wide v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 76
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 79
    return-void

    .line 80
    :cond_4
    iget-wide v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 82
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 84
    iget-wide v6, v2, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 86
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 89
    move-result-wide v4

    .line 90
    iput-wide v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 92
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->i()Z

    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_5

    .line 98
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 100
    invoke-virtual {v2}, Landroidx/media3/decoder/a;->m()Z

    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_6

    .line 106
    :cond_5
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 109
    move-result-object v2

    .line 110
    iget-wide v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 112
    invoke-static {v2, v4, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->g(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;J)J

    .line 115
    :cond_6
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 117
    const-string v4, "audio/opus"

    .line 119
    if-eqz v2, :cond_8

    .line 121
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 123
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    iput-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 128
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 130
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_7

    .line 136
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 138
    iget-object v2, v2, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 140
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_7

    .line 146
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 148
    iget-object v2, v2, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 150
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    move-result-object v2

    .line 154
    check-cast v2, [B

    .line 156
    invoke-static {v2}, Landroidx/media3/container/j;->f([B)I

    .line 159
    move-result v2

    .line 160
    iget-object v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 162
    invoke-virtual {v5}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v5, v2}, Landroidx/media3/common/m0$b;->e0(I)Landroidx/media3/common/m0$b;

    .line 169
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 172
    move-result-object v2

    .line 173
    iput-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 175
    :cond_7
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 177
    const/4 v5, 0x0

    .line 178
    invoke-virtual {p0, v2, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E1(Landroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 181
    iput-boolean v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 183
    :cond_8
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 185
    invoke-virtual {v2}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 188
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 190
    if-eqz v2, :cond_a

    .line 192
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 194
    invoke-static {v2, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_a

    .line 200
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 202
    invoke-virtual {v2}, Landroidx/media3/decoder/a;->i()Z

    .line 205
    move-result v2

    .line 206
    if-eqz v2, :cond_9

    .line 208
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 210
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 212
    iput-object v3, v2, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 214
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l1(Landroidx/media3/decoder/DecoderInputBuffer;)V

    .line 217
    :cond_9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 220
    move-result-wide v2

    .line 221
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 223
    iget-wide v4, v4, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 225
    invoke-static {v2, v3, v4, v5}, Landroidx/media3/container/j;->g(JJ)Z

    .line 228
    move-result v2

    .line 229
    if-eqz v2, :cond_a

    .line 231
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D:Landroidx/media3/exoplayer/audio/x1;

    .line 233
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 235
    iget-object v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 237
    iget-object v4, v4, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 239
    invoke-virtual {v2, v3, v4}, Landroidx/media3/exoplayer/audio/x1;->a(Landroidx/media3/decoder/DecoderInputBuffer;Ljava/util/List;)V

    .line 242
    :cond_a
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n1()Z

    .line 245
    move-result v2

    .line 246
    if-eqz v2, :cond_b

    .line 248
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 250
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 252
    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/mediacodec/l;->v(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 255
    move-result v2

    .line 256
    if-nez v2, :cond_0

    .line 258
    :cond_b
    iput-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O2:Z

    .line 260
    return-void

    .line 261
    :cond_c
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;

    .line 264
    return-void
.end method

.method private x1(Landroid/media/MediaCrypto;Z)V
    .locals 7
    .param p1    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;,
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_2

    .line 11
    :try_start_0
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R0(Z)Ljava/util/List;

    .line 14
    move-result-object v1

    .line 15
    new-instance v3, Ljava/util/ArrayDeque;

    .line 17
    invoke-direct {v3}, Ljava/util/ArrayDeque;-><init>()V

    .line 20
    iput-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 22
    iget-boolean v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->v:Z

    .line 24
    if-eqz v4, :cond_0

    .line 26
    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->addAll(Ljava/util/Collection;)Z

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    check-cast v1, Ljava/util/ArrayList;

    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_1

    .line 40
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 42
    const/4 v4, 0x0

    .line 43
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroidx/media3/exoplayer/mediacodec/w;

    .line 49
    invoke-virtual {v3, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 52
    :cond_1
    :goto_0
    iput-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    goto :goto_2

    .line 55
    :goto_1
    new-instance v1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 57
    const v2, -0xc34e

    .line 60
    invoke-direct {v1, v0, p1, p2, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Landroidx/media3/common/m0;Ljava/lang/Throwable;ZI)V

    .line 63
    throw v1

    .line 64
    :cond_2
    :goto_2
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 66
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_8

    .line 72
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    :goto_3
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 79
    if-nez v3, :cond_7

    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peekFirst()Ljava/lang/Object;

    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Landroidx/media3/exoplayer/mediacodec/w;

    .line 87
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y1(Landroidx/media3/common/m0;)Z

    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_3

    .line 96
    goto :goto_4

    .line 97
    :cond_3
    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f2(Landroidx/media3/exoplayer/mediacodec/w;)Z

    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_4

    .line 103
    :goto_4
    return-void

    .line 104
    :cond_4
    :try_start_1
    invoke-direct {p0, v3, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1(Landroidx/media3/exoplayer/mediacodec/w;Landroid/media/MediaCrypto;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 107
    goto :goto_3

    .line 108
    :catch_1
    move-exception v4

    .line 109
    new-instance v5, Ljava/lang/StringBuilder;

    .line 111
    const-string v6, "Failed to initialize decoder: "

    .line 113
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    move-result-object v5

    .line 123
    const-string v6, "MediaCodecRenderer"

    .line 125
    invoke-static {v6, v5, v4}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 128
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 131
    new-instance v5, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 133
    invoke-direct {v5, v0, v4, p2, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Landroidx/media3/common/m0;Ljava/lang/Throwable;ZLandroidx/media3/exoplayer/mediacodec/w;)V

    .line 136
    invoke-virtual {p0, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z1(Ljava/lang/Exception;)V

    .line 139
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 141
    if-nez v3, :cond_5

    .line 143
    iput-object v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 145
    goto :goto_5

    .line 146
    :cond_5
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 148
    invoke-static {v3, v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->a(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;)Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 151
    move-result-object v3

    .line 152
    iput-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 154
    :goto_5
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 157
    move-result v3

    .line 158
    if-nez v3, :cond_6

    .line 160
    goto :goto_3

    .line 161
    :cond_6
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x2:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 163
    throw p1

    .line 164
    :cond_7
    iput-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 166
    return-void

    .line 167
    :cond_8
    new-instance p1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    .line 169
    const v1, -0xc34f

    .line 172
    invoke-direct {p1, v0, v2, p2, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Landroidx/media3/common/m0;Ljava/lang/Throwable;ZI)V

    .line 175
    throw p1
.end method

.method private y0(JJ)Z
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 5
    const/4 v15, 0x1

    .line 6
    xor-int/2addr v1, v15

    .line 7
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 10
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 12
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->A()Z

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 21
    iget-object v6, v1, Landroidx/media3/decoder/DecoderInputBuffer;->d:Ljava/nio/ByteBuffer;

    .line 23
    iget v7, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J2:I

    .line 25
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->z()I

    .line 28
    move-result v9

    .line 29
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 31
    iget-wide v10, v1, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 33
    invoke-virtual {v0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 36
    move-result-wide v3

    .line 37
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 39
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->y()J

    .line 42
    move-result-wide v12

    .line 43
    invoke-direct {v0, v3, v4, v12, v13}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->t1(JJ)Z

    .line 46
    move-result v12

    .line 47
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 49
    invoke-virtual {v1}, Landroidx/media3/decoder/a;->j()Z

    .line 52
    move-result v13

    .line 53
    iget-object v14, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 55
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    move-wide/from16 v3, p3

    .line 62
    move v15, v2

    .line 63
    move-wide/from16 v1, p1

    .line 65
    invoke-virtual/range {v0 .. v14}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z

    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_0

    .line 71
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 73
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->y()J

    .line 76
    move-result-wide v1

    .line 77
    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G1(J)V

    .line 80
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 82
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->f()V

    .line 85
    goto :goto_0

    .line 86
    :cond_0
    return v15

    .line 87
    :cond_1
    move v15, v2

    .line 88
    :goto_0
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 90
    if-eqz v1, :cond_2

    .line 92
    const/4 v1, 0x1

    .line 93
    iput-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 95
    return v15

    .line 96
    :cond_2
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O2:Z

    .line 98
    if-eqz v1, :cond_3

    .line 100
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 102
    iget-object v2, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 104
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/mediacodec/l;->v(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    .line 107
    move-result v1

    .line 108
    invoke-static {v1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 111
    iput-boolean v15, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O2:Z

    .line 113
    :cond_3
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P2:Z

    .line 115
    if-eqz v1, :cond_5

    .line 117
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 119
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->A()Z

    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_4

    .line 125
    const/16 v16, 0x1

    .line 127
    return v16

    .line 128
    :cond_4
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G0()V

    .line 131
    iput-boolean v15, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P2:Z

    .line 133
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 136
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 138
    if-nez v1, :cond_5

    .line 140
    return v15

    .line 141
    :cond_5
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x0()V

    .line 144
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 146
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->A()Z

    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_6

    .line 152
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 154
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 157
    :cond_6
    iget-object v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A:Landroidx/media3/exoplayer/mediacodec/l;

    .line 159
    invoke-virtual {v1}, Landroidx/media3/exoplayer/mediacodec/l;->A()Z

    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_7

    .line 165
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 167
    if-nez v1, :cond_7

    .line 169
    iget-boolean v1, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P2:Z

    .line 171
    if-eqz v1, :cond_8

    .line 173
    :cond_7
    const/16 v16, 0x1

    .line 175
    goto :goto_1

    .line 176
    :cond_8
    return v15

    .line 177
    :goto_1
    return v16
.end method


# virtual methods
.method protected A1(Ljava/lang/String;Landroidx/media3/exoplayer/mediacodec/u$a;JJ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected abstract B1(Landroidx/media3/exoplayer/c;)V
.end method

.method protected C1(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;
    .locals 11
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 4
    iget-object v1, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iget-object v2, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 11
    if-eqz v2, :cond_13

    .line 13
    const-string v3, "video/av01"

    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v2

    .line 19
    const/4 v4, 0x0

    .line 20
    if-nez v2, :cond_0

    .line 22
    iget-object v2, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 24
    const-string v5, "video/x-vnd.on2.vp9"

    .line 26
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_0

    .line 32
    iget-object v2, v1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 34
    const-string v5, "video/dolby-vision"

    .line 36
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 42
    invoke-static {v1}, Landroidx/media3/common/util/m;->A(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_1

    .line 52
    :cond_0
    iget-object v2, v1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 54
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_1

    .line 60
    invoke-virtual {v1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1, v4}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 67
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 70
    move-result-object v1

    .line 71
    :cond_1
    move-object v8, v1

    .line 72
    iget-object p1, p1, Landroidx/media3/exoplayer/s3;->a:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 74
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b2(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 77
    iput-object v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 79
    iget-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 81
    if-eqz p1, :cond_2

    .line 83
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P2:Z

    .line 85
    return-object v4

    .line 86
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 88
    if-nez p1, :cond_3

    .line 90
    iput-object v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 92
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 95
    return-object v4

    .line 96
    :cond_3
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    iget-object v7, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 103
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 106
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 108
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 110
    invoke-direct {p0, v1, v8, v2, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)Z

    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_4

    .line 116
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I0()V

    .line 119
    new-instance v5, Landroidx/media3/exoplayer/f;

    .line 121
    iget-object v6, v1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 123
    const/4 v9, 0x0

    .line 124
    const/16 v10, 0x80

    .line 126
    invoke-direct/range {v5 .. v10}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 129
    return-object v5

    .line 130
    :cond_4
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 132
    iget-object v3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 134
    const/4 v4, 0x0

    .line 135
    if-eq v2, v3, :cond_5

    .line 137
    move v2, v0

    .line 138
    goto :goto_0

    .line 139
    :cond_5
    move v2, v4

    .line 140
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d1()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 143
    move-result-object v3

    .line 144
    invoke-static {v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->d(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Z

    .line 147
    move-result v3

    .line 148
    invoke-virtual {p0, v1, v7, v8, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Landroidx/media3/exoplayer/f;

    .line 151
    move-result-object v3

    .line 152
    iget v5, v3, Landroidx/media3/exoplayer/f;->d:I

    .line 154
    const/4 v6, 0x3

    .line 155
    if-eqz v5, :cond_f

    .line 157
    const/16 v9, 0x10

    .line 159
    const/4 v10, 0x2

    .line 160
    if-eq v5, v0, :cond_c

    .line 162
    if-eq v5, v10, :cond_8

    .line 164
    if-ne v5, v6, :cond_7

    .line 166
    invoke-direct {p0, v8}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n2(Landroidx/media3/common/m0;)Z

    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_6

    .line 172
    :goto_1
    move v10, v9

    .line 173
    goto :goto_3

    .line 174
    :cond_6
    iput-object v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 176
    if-eqz v2, :cond_10

    .line 178
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J0()Z

    .line 181
    move-result v0

    .line 182
    if-nez v0, :cond_10

    .line 184
    goto :goto_3

    .line 185
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 187
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 190
    throw p1

    .line 191
    :cond_8
    invoke-direct {p0, v8}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n2(Landroidx/media3/common/m0;)Z

    .line 194
    move-result v5

    .line 195
    if-nez v5, :cond_9

    .line 197
    goto :goto_1

    .line 198
    :cond_9
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q2:Z

    .line 200
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 202
    iget v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 204
    if-eq v5, v10, :cond_b

    .line 206
    if-ne v5, v0, :cond_a

    .line 208
    iget v5, v8, Landroidx/media3/common/m0;->w:I

    .line 210
    iget v9, v7, Landroidx/media3/common/m0;->w:I

    .line 212
    if-ne v5, v9, :cond_a

    .line 214
    iget v5, v8, Landroidx/media3/common/m0;->x:I

    .line 216
    iget v9, v7, Landroidx/media3/common/m0;->x:I

    .line 218
    if-ne v5, v9, :cond_a

    .line 220
    goto :goto_2

    .line 221
    :cond_a
    move v0, v4

    .line 222
    :cond_b
    :goto_2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C2:Z

    .line 224
    iput-object v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 226
    if-eqz v2, :cond_10

    .line 228
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J0()Z

    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_10

    .line 234
    goto :goto_3

    .line 235
    :cond_c
    invoke-direct {p0, v8}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n2(Landroidx/media3/common/m0;)Z

    .line 238
    move-result v0

    .line 239
    if-nez v0, :cond_d

    .line 241
    goto :goto_1

    .line 242
    :cond_d
    iput-object v8, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 244
    if-eqz v2, :cond_e

    .line 246
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J0()Z

    .line 249
    move-result v0

    .line 250
    if-nez v0, :cond_10

    .line 252
    goto :goto_3

    .line 253
    :cond_e
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H0()Z

    .line 256
    move-result v0

    .line 257
    if-nez v0, :cond_10

    .line 259
    goto :goto_3

    .line 260
    :cond_f
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I0()V

    .line 263
    :cond_10
    move v10, v4

    .line 264
    :goto_3
    iget v0, v3, Landroidx/media3/exoplayer/f;->d:I

    .line 266
    if-eqz v0, :cond_12

    .line 268
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 270
    if-ne v0, p1, :cond_11

    .line 272
    iget p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 274
    if-ne p1, v6, :cond_12

    .line 276
    :cond_11
    new-instance v5, Landroidx/media3/exoplayer/f;

    .line 278
    iget-object v6, v1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 280
    const/4 v9, 0x0

    .line 281
    invoke-direct/range {v5 .. v10}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 284
    return-object v5

    .line 285
    :cond_12
    return-object v3

    .line 286
    :cond_13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 288
    const-string v0, "Sample MIME type is null."

    .line 290
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 293
    const/16 v0, 0xfa5

    .line 295
    invoke-virtual {p0, p1, v1, v0}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 298
    move-result-object p1

    .line 299
    throw p1
.end method

.method protected E1(Landroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 0
    .param p2    # Landroid/media/MediaFormat;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected F0(Ljava/lang/Throwable;Landroidx/media3/exoplayer/mediacodec/w;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;
    .locals 1
    .param p2    # Landroidx/media3/exoplayer/mediacodec/w;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;-><init>(Ljava/lang/Throwable;Landroidx/media3/exoplayer/mediacodec/w;)V

    .line 6
    return-object v0
.end method

.method protected F1(J)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected G1(J)V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f3:J

    .line 3
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 19
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->h(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 22
    move-result-wide v0

    .line 23
    cmp-long v0, p1, v0

    .line 25
    if-ltz v0, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X1(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)V

    .line 41
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H1()V

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-void
.end method

.method protected H1()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected I1(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected abstract K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z
    .param p5    # Landroidx/media3/exoplayer/mediacodec/u;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/nio/ByteBuffer;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public M0()V
    .locals 1
    .annotation build Landroidx/media3/common/util/u;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h3:Z

    .line 4
    return-void
.end method

.method public final N(JJ)J
    .locals 6

    .prologue
    .line 1
    iget-boolean v5, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G2:Z

    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a1(JJZ)J

    .line 9
    move-result-wide p1

    .line 10
    return-wide p1
.end method

.method protected O1()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 4
    if-eqz v1, :cond_0

    .line 6
    invoke-interface {v1}, Landroidx/media3/exoplayer/mediacodec/u;->release()V

    .line 9
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 11
    iget v2, v1, Landroidx/media3/exoplayer/e;->b:I

    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 15
    iput v2, v1, Landroidx/media3/exoplayer/e;->b:I

    .line 17
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    iget-object v1, v1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 24
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C1(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_3

    .line 30
    :cond_0
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 32
    :try_start_1
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 34
    if-eqz v1, :cond_1

    .line 36
    invoke-virtual {v1}, Landroid/media/MediaCrypto;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    goto :goto_1

    .line 40
    :catchall_1
    move-exception v1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    :goto_1
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 44
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 47
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S1()V

    .line 50
    return-void

    .line 51
    :goto_2
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 53
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 56
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S1()V

    .line 59
    throw v1

    .line 60
    :goto_3
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 62
    :try_start_2
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 64
    if-eqz v2, :cond_2

    .line 66
    invoke-virtual {v2}, Landroid/media/MediaCrypto;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    goto :goto_4

    .line 70
    :catchall_2
    move-exception v1

    .line 71
    goto :goto_5

    .line 72
    :cond_2
    :goto_4
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 74
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 77
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S1()V

    .line 80
    throw v1

    .line 81
    :goto_5
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 83
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 86
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S1()V

    .line 89
    throw v1
.end method

.method protected final P0()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 10
    :cond_0
    return v0
.end method

.method protected P1()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public R(FF)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X:F

    .line 3
    iput p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y:F

    .line 5
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 7
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n2(Landroidx/media3/common/m0;)Z

    .line 10
    return-void
.end method

.method protected R1()V
    .locals 3
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U1()V

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V1()V

    .line 7
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T1()V

    .line 10
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    iput-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H2:J

    .line 17
    const/4 v2, 0x0

    .line 18
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V2:Z

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F2:J

    .line 22
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->U2:Z

    .line 24
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C2:Z

    .line 26
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D2:Z

    .line 28
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L2:Z

    .line 30
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M2:Z

    .line 32
    iput v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S2:I

    .line 34
    iput v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 36
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q2:Z

    .line 38
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 40
    iput-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->i3:Z

    .line 42
    const-wide/16 v0, 0x0

    .line 44
    iput-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 46
    return-void
.end method

.method public final S()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    return v0
.end method

.method protected final S0()Landroidx/media3/exoplayer/mediacodec/u;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    return-object v0
.end method

.method protected S1()V
    .locals 2
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R1()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c3:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w2:Ljava/util/ArrayDeque;

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 11
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1:Landroid/media/MediaFormat;

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1:Z

    .line 18
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W2:Z

    .line 20
    const/high16 v1, -0x40800000    # -1.0f

    .line 22
    iput v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 24
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z2:I

    .line 26
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A2:Z

    .line 28
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B2:Z

    .line 30
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E2:Z

    .line 32
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G2:Z

    .line 34
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q2:Z

    .line 36
    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->R2:I

    .line 38
    return-void
.end method

.method protected T0(Landroidx/media3/decoder/DecoderInputBuffer;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected final U0()Landroidx/media3/exoplayer/mediacodec/w;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 3
    return-object v0
.end method

.method protected final V0()Landroidx/media3/common/m0;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 3
    return-object v0
.end method

.method protected W0()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2:F

    .line 3
    return v0
.end method

.method protected X0(FLandroidx/media3/common/m0;[Landroidx/media3/common/m0;)F
    .locals 0

    .prologue
    .line 1
    const/high16 p1, -0x40800000    # -1.0f

    .line 3
    return p1
.end method

.method protected final Y0()Landroid/media/MediaFormat;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1:Landroid/media/MediaFormat;

    .line 3
    return-object v0
.end method

.method protected final Y1()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b3:Z

    .line 4
    return-void
.end method

.method protected abstract Z0(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;Z)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Landroidx/media3/common/m0;",
            "Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/mediacodec/w;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation
.end method

.method protected final Z1(Landroidx/media3/exoplayer/ExoPlaybackException;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c3:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 3
    return-void
.end method

.method public final a(Landroidx/media3/common/m0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->u:Landroidx/media3/exoplayer/mediacodec/h0;

    .line 3
    invoke-virtual {p0, v0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I

    .line 6
    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/16 v1, 0xfa2

    .line 11
    invoke-virtual {p0, v0, p1, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 14
    move-result-object p1

    .line 15
    throw p1
.end method

.method protected a1(JJZ)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/h5;->N(JJ)J

    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public a2(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q:J

    .line 3
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 3
    return v0
.end method

.method protected b1()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 3
    return-wide v0
.end method

.method protected c1()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->f(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected d2(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected final e1()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f3:J

    .line 3
    return-wide v0
.end method

.method protected e2()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public f(JJ)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b3:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b3:Z

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->J1()V

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c3:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 13
    if-nez v0, :cond_c

    .line 15
    const/4 v0, 0x1

    .line 16
    :try_start_0
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 18
    if-eqz v2, :cond_1

    .line 20
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P1()V

    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_4

    .line 26
    :catch_1
    move-exception p1

    .line 27
    goto/16 :goto_6

    .line 29
    :cond_1
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 31
    if-nez v2, :cond_2

    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-direct {p0, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M1(I)Z

    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_2

    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w1()V

    .line 44
    iget-boolean v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 46
    if-eqz v2, :cond_4

    .line 48
    const-string v2, "bypassRender"

    .line 50
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 53
    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y0(JJ)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 66
    if-eqz v2, :cond_7

    .line 68
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 75
    move-result-wide v2

    .line 76
    const-string v4, "drainAndFeed"

    .line 78
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 81
    :goto_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->K0(JJ)Z

    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_5

    .line 87
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c2(J)Z

    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_5

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    :goto_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N0()Z

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_6

    .line 100
    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c2(J)Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_6

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 110
    goto :goto_3

    .line 111
    :cond_7
    iget-object p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 113
    iget p4, p3, Landroidx/media3/exoplayer/e;->d:I

    .line 115
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/b;->t0(J)I

    .line 118
    move-result p1

    .line 119
    add-int/2addr p4, p1

    .line 120
    iput p4, p3, Landroidx/media3/exoplayer/e;->d:I

    .line 122
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M1(I)Z

    .line 125
    :goto_3
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 127
    monitor-enter p1

    .line 128
    monitor-exit p1
    :try_end_0
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    return-void

    .line 130
    :goto_4
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->u1(Ljava/lang/IllegalStateException;)Z

    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_b

    .line 136
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->z1(Ljava/lang/Exception;)V

    .line 139
    instance-of p2, p1, Landroid/media/MediaCodec$CodecException;

    .line 141
    if-eqz p2, :cond_8

    .line 143
    move-object p2, p1

    .line 144
    check-cast p2, Landroid/media/MediaCodec$CodecException;

    .line 146
    invoke-virtual {p2}, Landroid/media/MediaCodec$CodecException;->isRecoverable()Z

    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_8

    .line 152
    move v1, v0

    .line 153
    :cond_8
    if-eqz v1, :cond_9

    .line 155
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V

    .line 158
    :cond_9
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->y2:Landroidx/media3/exoplayer/mediacodec/w;

    .line 160
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F0(Ljava/lang/Throwable;Landroidx/media3/exoplayer/mediacodec/w;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    .line 163
    move-result-object p1

    .line 164
    iget p2, p1, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;->c:I

    .line 166
    const/16 p3, 0x44d

    .line 168
    if-ne p2, p3, :cond_a

    .line 170
    const/16 p2, 0xfa6

    .line 172
    goto :goto_5

    .line 173
    :cond_a
    const/16 p2, 0xfa3

    .line 175
    :goto_5
    iget-object p3, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 177
    invoke-virtual {p0, p1, p3, v1, p2}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 180
    move-result-object p1

    .line 181
    throw p1

    .line 182
    :cond_b
    throw p1

    .line 183
    :goto_6
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 185
    invoke-virtual {p1}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 188
    move-result p3

    .line 189
    invoke-static {p3}, Landroidx/media3/common/util/r1;->y0(I)I

    .line 192
    move-result p3

    .line 193
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 196
    move-result-object p1

    .line 197
    throw p1

    .line 198
    :cond_c
    const/4 p1, 0x0

    .line 199
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c3:Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 201
    throw v0
.end method

.method protected abstract f1(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroid/media/MediaCrypto;F)Landroidx/media3/exoplayer/mediacodec/u$a;
    .param p3    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method protected f2(Landroidx/media3/exoplayer/mediacodec/w;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method protected g0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 4
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->a()Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 7
    move-result-object v0

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X1(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 16
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G0()V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q0()Z

    .line 27
    return-void
.end method

.method protected final g1()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected g2()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method protected h0(ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/media3/exoplayer/e;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 8
    return-void
.end method

.method protected final h1()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->i(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected h2()Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->T2:I

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_3

    .line 7
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->A2:Z

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W2:Z

    .line 13
    if-eqz v1, :cond_3

    .line 15
    :cond_0
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->B2:Z

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-boolean v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->V2:Z

    .line 21
    if-eqz v1, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_2

    .line 27
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p2()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    const-string v1, "MediaCodecRenderer"

    .line 34
    const-string v3, "Failed to update the DRM session, releasing the codec instead."

    .line 36
    invoke-static {v1, v3, v0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    return v2

    .line 40
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 41
    return v0

    .line 42
    :cond_3
    :goto_1
    return v2
.end method

.method protected i1()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X:F

    .line 3
    return v0
.end method

.method protected i2(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->v1()Z

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method protected j0(JZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 11
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->getLast()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 17
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 21
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 24
    if-nez p4, :cond_1

    .line 26
    return-void

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Y2:Z

    .line 30
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z2:Z

    .line 32
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b3:Z

    .line 34
    iget-boolean p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 36
    if-eqz p2, :cond_2

    .line 38
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1()V

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->P0()Z

    .line 45
    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 47
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;

    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2}, Landroidx/media3/common/util/b1;->l()I

    .line 54
    move-result p2

    .line 55
    if-lez p2, :cond_3

    .line 57
    const/4 p2, 0x1

    .line 58
    iput-boolean p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->a3:Z

    .line 60
    :cond_3
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 62
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;

    .line 65
    move-result-object p2

    .line 66
    invoke-virtual {p2}, Landroidx/media3/common/util/b1;->c()V

    .line 69
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 71
    invoke-static {p2, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->e(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;Z)Z

    .line 74
    return-void
.end method

.method protected j1()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j3:J

    .line 3
    return-wide v0
.end method

.method protected j2(Landroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method protected final k1()Landroidx/media3/exoplayer/h5$c;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L:Landroidx/media3/exoplayer/h5$c;

    .line 3
    return-object v0
.end method

.method protected abstract k2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation
.end method

.method protected l1(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected m0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G0()V

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->O1()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b2(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b2(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 16
    throw v1
.end method

.method protected final m2()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p0:Landroidx/media3/common/m0;

    .line 3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->n2(Landroidx/media3/common/m0;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected n0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 2
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0xb

    .line 3
    if-eq p1, v0, :cond_3

    .line 5
    const/16 v0, 0x15

    .line 7
    const/16 v1, 0x1d

    .line 9
    if-eq p1, v0, :cond_1

    .line 11
    const/16 v0, 0x16

    .line 13
    if-eq p1, v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    if-lt p1, v1, :cond_2

    .line 20
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    check-cast p2, Lcom/google/common/collect/y6;

    .line 25
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->o2(Lcom/google/common/collect/y6;)V

    .line 28
    return-void

    .line 29
    :cond_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    if-lt p1, v1, :cond_2

    .line 33
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    check-cast p2, Landroidx/media3/exoplayer/c;

    .line 38
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k3:Landroidx/media3/exoplayer/c;

    .line 40
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-virtual {p2}, Landroidx/media3/exoplayer/c;->g()Landroid/os/Bundle;

    .line 47
    move-result-object p2

    .line 48
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 51
    :cond_2
    :goto_0
    return-void

    .line 52
    :cond_3
    check-cast p2, Landroidx/media3/exoplayer/h5$c;

    .line 54
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    iput-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->L:Landroidx/media3/exoplayer/h5$c;

    .line 59
    return-void
.end method

.method protected o0()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    cmp-long p1, v0, v2

    .line 14
    if-nez p1, :cond_0

    .line 16
    new-instance v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 18
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    const/4 v11, 0x0

    .line 24
    move-wide v7, p2

    .line 25
    move-wide/from16 v9, p4

    .line 27
    invoke-direct/range {v4 .. v11}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;-><init>(JJJLandroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$a;)V

    .line 30
    invoke-direct {p0, v4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X1(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)V

    .line 33
    iget-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h3:Z

    .line 35
    if-eqz p1, :cond_2

    .line 37
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H1()V

    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 43
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 49
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 51
    cmp-long p1, v0, v2

    .line 53
    if-eqz p1, :cond_1

    .line 55
    iget-wide v4, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->f3:J

    .line 57
    cmp-long p1, v4, v2

    .line 59
    if-eqz p1, :cond_3

    .line 61
    cmp-long p1, v4, v0

    .line 63
    if-ltz p1, :cond_3

    .line 65
    :cond_1
    new-instance v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 67
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    const/4 v11, 0x0

    .line 73
    move-wide v7, p2

    .line 74
    move-wide/from16 v9, p4

    .line 76
    invoke-direct/range {v4 .. v11}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;-><init>(JJJLandroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$a;)V

    .line 79
    invoke-direct {p0, v4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X1(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)V

    .line 82
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 84
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->c(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)J

    .line 87
    move-result-wide p1

    .line 88
    cmp-long p1, p1, v2

    .line 90
    if-eqz p1, :cond_2

    .line 92
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H1()V

    .line 95
    :cond_2
    return-void

    .line 96
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->C:Ljava/util/ArrayDeque;

    .line 98
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 100
    iget-wide v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->X2:J

    .line 102
    const/4 v7, 0x0

    .line 103
    move-wide v3, p2

    .line 104
    move-wide/from16 v5, p4

    .line 106
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;-><init>(JJJLandroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$a;)V

    .line 109
    invoke-virtual {p1, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 112
    return-void
.end method

.method protected final q2(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/b1;->j(J)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/media3/common/m0;

    .line 13
    if-nez p1, :cond_0

    .line 15
    iget-boolean p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g3:Z

    .line 17
    if-eqz p2, :cond_0

    .line 19
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1:Landroid/media/MediaFormat;

    .line 21
    if-eqz p2, :cond_0

    .line 23
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->e3:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;

    .line 25
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;->b(Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$d;)Landroidx/media3/common/util/b1;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroidx/media3/common/m0;

    .line 35
    :cond_0
    if-eqz p1, :cond_1

    .line 37
    iput-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1:Z

    .line 42
    if-eqz p1, :cond_2

    .line 44
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 46
    if-eqz p1, :cond_2

    .line 48
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->G:Landroidx/media3/common/m0;

    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->p1:Landroid/media/MediaFormat;

    .line 55
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->E1(Landroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 58
    const/4 p1, 0x0

    .line 59
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Q1:Z

    .line 61
    iput-boolean p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g3:Z

    .line 63
    :cond_2
    return-void
.end method

.method protected final r1()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 3
    return v0
.end method

.method protected final s1(Landroidx/media3/common/m0;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j2(Landroidx/media3/common/m0;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method protected final v1()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->f0()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m1()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H2:J

    .line 19
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    cmp-long v0, v0, v2

    .line 26
    if-eqz v0, :cond_1

    .line 28
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 35
    move-result-wide v0

    .line 36
    iget-wide v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H2:J

    .line 38
    cmp-long v0, v0, v2

    .line 40
    if-gez v0, :cond_1

    .line 42
    :cond_0
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    return v0
.end method

.method protected final w0(Landroid/media/MediaFormat;)V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k3:Landroidx/media3/exoplayer/c;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/c;->b(Landroid/media/MediaFormat;)V

    .line 12
    :cond_0
    return-void
.end method

.method protected final w1()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 3
    if-nez v0, :cond_6

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->N2:Z

    .line 7
    if-nez v0, :cond_6

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->F:Landroidx/media3/common/m0;

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_3

    .line 14
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->s1(Landroidx/media3/common/m0;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->o1(Landroidx/media3/common/m0;)V

    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 26
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->W1(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 29
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 31
    if-eqz v1, :cond_2

    .line 33
    invoke-direct {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->q1()Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_5

    .line 39
    :cond_2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 41
    if-eqz v1, :cond_4

    .line 43
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x3

    .line 48
    if-eq v1, v2, :cond_3

    .line 50
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 52
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/DrmSession;->getState()I

    .line 55
    move-result v1

    .line 56
    const/4 v2, 0x4

    .line 57
    if-ne v1, v2, :cond_4

    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception v1

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 64
    iget-object v2, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 66
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/drm/DrmSession;->i(Ljava/lang/String;)Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_4

    .line 75
    const/4 v1, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    const/4 v1, 0x0

    .line 78
    :goto_1
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 80
    invoke-direct {p0, v2, v1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->x1(Landroid/media/MediaCrypto;Z)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 83
    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 85
    if-eqz v0, :cond_6

    .line 87
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->Z:Landroidx/media3/exoplayer/mediacodec/u;

    .line 89
    if-nez v1, :cond_6

    .line 91
    invoke-virtual {v0}, Landroid/media/MediaCrypto;->release()V

    .line 94
    const/4 v0, 0x0

    .line 95
    iput-object v0, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->M:Landroid/media/MediaCrypto;

    .line 97
    return-void

    .line 98
    :goto_2
    const/16 v2, 0xfa1

    .line 100
    invoke-virtual {p0, v1, v0, v2}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 103
    move-result-object v0

    .line 104
    throw v0

    .line 105
    :cond_6
    :goto_3
    return-void
.end method

.method protected y1(Landroidx/media3/common/m0;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method protected z0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Landroidx/media3/exoplayer/f;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f;

    .line 3
    iget-object v1, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    move-object v2, p2

    .line 8
    move-object v3, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 12
    return-object v0
.end method

.method protected z1(Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
