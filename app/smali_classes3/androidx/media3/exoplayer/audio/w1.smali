.class public Landroidx/media3/exoplayer/audio/w1;
.super Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;
.source "MediaCodecAudioRenderer.java"

# interfaces
.implements Landroidx/media3/exoplayer/x3;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/w1$b;
    }
.end annotation


# static fields
.field private static final Y3:Ljava/lang/String;

.field private static final Z3:Ljava/lang/String;


# instance fields
.field private final H3:Landroid/content/Context;

.field private final I3:Landroidx/media3/exoplayer/audio/f0$a;

.field private final J3:Landroidx/media3/exoplayer/audio/AudioSink;

.field private final K3:Landroidx/media3/exoplayer/mediacodec/s;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L3:I

.field private M3:Z

.field private N3:Z

.field private O3:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private P3:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private Q3:J

.field private R3:Z

.field private S3:Z

.field private T3:Z

.field private U3:Z

.field private V3:I

.field private W3:Z

.field private X3:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "v-bits-per-sample"

    sput-object v0, Landroidx/media3/exoplayer/audio/w1;->Z3:Ljava/lang/String;

    const-string v0, "MediaCodecAudioRenderer"

    sput-object v0, Landroidx/media3/exoplayer/audio/w1;->Y3:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;)V
    .locals 7
    .param p3    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$g;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/audio/o1$g;-><init>(Landroid/content/Context;)V

    .line 3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$g;->g()Landroidx/media3/exoplayer/audio/o1;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    .line 4
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V
    .locals 8
    .param p3    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 11
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/u$b;->b(Landroid/content/Context;)Landroidx/media3/exoplayer/mediacodec/u$b;

    move-result-object v2

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    move-object v7, p5

    .line 12
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    return-void
.end method

.method public varargs constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/e;[Landroidx/media3/common/audio/AudioProcessor;)V
    .locals 7
    .param p3    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    new-instance v0, Landroidx/media3/exoplayer/audio/o1$g;

    invoke-direct {v0}, Landroidx/media3/exoplayer/audio/o1$g;-><init>()V

    sget-object v1, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    .line 6
    invoke-static {p5, v1}, Lcom/google/common/base/b0;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Landroidx/media3/exoplayer/audio/e;

    .line 7
    invoke-virtual {v0, p5}, Landroidx/media3/exoplayer/audio/o1$g;->h(Landroidx/media3/exoplayer/audio/e;)Landroidx/media3/exoplayer/audio/o1$g;

    .line 8
    invoke-virtual {v0, p6}, Landroidx/media3/exoplayer/audio/o1$g;->l([Landroidx/media3/common/audio/AudioProcessor;)Landroidx/media3/exoplayer/audio/o1$g;

    .line 9
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/o1$g;->g()Landroidx/media3/exoplayer/audio/o1;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    .line 10
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V
    .locals 8
    .param p4    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 13
    invoke-static {p1}, Landroidx/media3/exoplayer/mediacodec/u$b;->b(Landroid/content/Context;)Landroidx/media3/exoplayer/mediacodec/u$b;

    move-result-object v2

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    .line 14
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;)V
    .locals 10
    .param p5    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    new-instance v0, Landroidx/media3/exoplayer/mediacodec/s;

    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/s;-><init>()V

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move-object v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object v9, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    .line 16
    :goto_1
    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/audio/w1;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;Landroidx/media3/exoplayer/mediacodec/s;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZLandroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;Landroidx/media3/exoplayer/audio/AudioSink;Landroidx/media3/exoplayer/mediacodec/s;)V
    .locals 7
    .param p5    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/audio/f0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Landroidx/media3/exoplayer/mediacodec/s;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x1

    const v6, 0x472c4400    # 44100.0f

    move-object v0, p0

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;-><init>(Landroid/content/Context;ILandroidx/media3/exoplayer/mediacodec/u$b;Landroidx/media3/exoplayer/mediacodec/h0;ZF)V

    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    .line 20
    iput-object p1, v0, Landroidx/media3/exoplayer/audio/w1;->H3:Landroid/content/Context;

    .line 21
    iput-object p7, v0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 22
    iput-object p8, v0, Landroidx/media3/exoplayer/audio/w1;->K3:Landroidx/media3/exoplayer/mediacodec/s;

    const/16 p1, -0x3e8

    .line 23
    iput p1, v0, Landroidx/media3/exoplayer/audio/w1;->V3:I

    .line 24
    new-instance p1, Landroidx/media3/exoplayer/audio/f0$a;

    invoke-direct {p1, p5, p6}, Landroidx/media3/exoplayer/audio/f0$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/f0;)V

    iput-object p1, v0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    iput-wide p1, v0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    return-void
.end method

.method private static A2()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method private B2(Landroidx/media3/common/m0;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->y(Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/audio/q;

    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/q;->a:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    iget-boolean v0, p1, Landroidx/media3/exoplayer/audio/q;->b:Z

    .line 15
    if-eqz v0, :cond_1

    .line 17
    const/16 v0, 0x600

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/16 v0, 0x200

    .line 22
    :goto_0
    iget-boolean p1, p1, Landroidx/media3/exoplayer/audio/q;->c:Z

    .line 24
    if-eqz p1, :cond_2

    .line 26
    or-int/lit16 p1, v0, 0x800

    .line 28
    return p1

    .line 29
    :cond_2
    return v0
.end method

.method private C2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I
    .locals 1

    .prologue
    .line 1
    const-string v0, "OMX.google.raw.decoder"

    .line 3
    iget-object p1, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    iget p1, p2, Landroidx/media3/common/m0;->q:I

    .line 10
    return p1
.end method

.method private static E2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZLandroidx/media3/exoplayer/audio/AudioSink;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/mediacodec/h0;",
            "Landroidx/media3/common/m0;",
            "Z",
            "Landroidx/media3/exoplayer/audio/AudioSink;",
            ")",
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
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p3, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 13
    move-result p3

    .line 14
    if-eqz p3, :cond_1

    .line 16
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->u()Landroidx/media3/exoplayer/mediacodec/w;

    .line 19
    move-result-object p3

    .line 20
    if-eqz p3, :cond_1

    .line 22
    invoke-static {p3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    const/4 p3, 0x0

    .line 28
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->q(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZZ)Ljava/util/List;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method private H2(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->o(I)V

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    const/16 v1, 0x23

    .line 10
    if-lt v0, v1, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->K3:Landroidx/media3/exoplayer/mediacodec/s;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/mediacodec/s;->e(I)V

    .line 19
    :cond_0
    return-void
.end method

.method private I2()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    const/16 v2, 0x23

    .line 12
    if-lt v1, v2, :cond_1

    .line 14
    new-instance v1, Landroid/os/Bundle;

    .line 16
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 19
    iget v2, p0, Landroidx/media3/exoplayer/audio/w1;->V3:I

    .line 21
    neg-int v2, v2

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 26
    move-result v2

    .line 27
    const-string v3, "importance"

    .line 29
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/mediacodec/u;->setParameters(Landroid/os/Bundle;)V

    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method private J2()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/w1;->b()Z

    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/audio/AudioSink;->D(Z)J

    .line 10
    move-result-wide v0

    .line 11
    const-wide/high16 v2, -0x8000000000000000L

    .line 13
    cmp-long v2, v0, v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/w1;->R3:Z

    .line 19
    if-eqz v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/w1;->Q3:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 27
    move-result-wide v0

    .line 28
    :goto_0
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/w1;->Q3:J

    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->R3:Z

    .line 33
    :cond_1
    return-void
.end method

.method static synthetic r2(Landroidx/media3/exoplayer/audio/w1;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->T3:Z

    .line 3
    return p1
.end method

.method static synthetic s2(Landroidx/media3/exoplayer/audio/w1;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 3
    return p1
.end method

.method static synthetic t2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/audio/f0$a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 3
    return-object p0
.end method

.method static synthetic u2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/h5$c;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k1()Landroidx/media3/exoplayer/h5$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic v2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/h5$c;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->k1()Landroidx/media3/exoplayer/h5$c;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic w2(Landroidx/media3/exoplayer/audio/w1;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->l0()V

    .line 4
    return-void
.end method

.method static synthetic x2(Landroidx/media3/exoplayer/audio/w1;)Landroidx/media3/exoplayer/mediacodec/s;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/audio/w1;->K3:Landroidx/media3/exoplayer/mediacodec/s;

    .line 3
    return-object p0
.end method

.method private static y2(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method private static z2(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "OMX.google.opus.decoder"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "c2.android.opus.decoder"

    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string v0, "OMX.google.vorbis.decoder"

    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-string v0, "c2.android.vorbis.decoder"

    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 37
    return p0
.end method


# virtual methods
.method protected A1(Ljava/lang/String;Landroidx/media3/exoplayer/mediacodec/u$a;JJ)V
    .locals 0

    .prologue
    .line 1
    move-object p2, p1

    .line 2
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 4
    invoke-virtual/range {p1 .. p6}, Landroidx/media3/exoplayer/audio/f0$a;->u(Ljava/lang/String;JJ)V

    .line 7
    return-void
.end method

.method protected B1(Landroidx/media3/exoplayer/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->p(Landroidx/media3/exoplayer/c;)V

    .line 6
    return-void
.end method

.method protected C1(Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->v(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method protected D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->O3:Landroidx/media3/common/m0;

    .line 8
    invoke-super {p0, p1}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->D1(Landroidx/media3/exoplayer/s3;)Landroidx/media3/exoplayer/f;

    .line 11
    move-result-object p1

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 14
    invoke-virtual {v1, v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->y(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 17
    return-object p1
.end method

.method protected D2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;[Landroidx/media3/common/m0;)I
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/w1;->C2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;)I

    .line 4
    move-result v0

    .line 5
    array-length v1, p3

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ne v1, v2, :cond_0

    .line 9
    return v0

    .line 10
    :cond_0
    array-length v1, p3

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_2

    .line 14
    aget-object v3, p3, v2

    .line 16
    invoke-virtual {p1, p2, v3}, Landroidx/media3/exoplayer/mediacodec/w;->e(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 19
    move-result-object v4

    .line 20
    iget v4, v4, Landroidx/media3/exoplayer/f;->d:I

    .line 22
    if-eqz v4, :cond_1

    .line 24
    const-string v4, "OMX.google.raw.decoder"

    .line 26
    iget-object v5, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    iget v3, v3, Landroidx/media3/common/m0;->q:I

    .line 33
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 36
    move-result v0

    .line 37
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return v0
.end method

.method protected E1(Landroidx/media3/common/m0;Landroid/media/MediaFormat;)V
    .locals 5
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
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->P3:Landroidx/media3/common/m0;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    move-object p1, v0

    .line 8
    goto/16 :goto_3

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->S0()Landroidx/media3/exoplayer/mediacodec/u;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    goto/16 :goto_3

    .line 18
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 23
    const-string v3, "audio/raw"

    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 31
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const-string v0, "pcm-encoding"

    .line 36
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_3

    .line 42
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 45
    move-result v0

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const-string v0, "v-bits-per-sample"

    .line 49
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_4

    .line 55
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 58
    move-result v0

    .line 59
    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 61
    invoke-static {v0, v4}, Landroidx/media3/common/util/r1;->I0(ILjava/nio/ByteOrder;)I

    .line 64
    move-result v0

    .line 65
    goto :goto_0

    .line 66
    :cond_4
    const/4 v0, 0x2

    .line 67
    :goto_0
    new-instance v4, Landroidx/media3/common/m0$b;

    .line 69
    invoke-direct {v4}, Landroidx/media3/common/m0$b;-><init>()V

    .line 72
    invoke-virtual {v4, v3}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 75
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 78
    iget v0, p1, Landroidx/media3/common/m0;->K:I

    .line 80
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->e0(I)Landroidx/media3/common/m0$b;

    .line 83
    iget v0, p1, Landroidx/media3/common/m0;->L:I

    .line 85
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->f0(I)Landroidx/media3/common/m0$b;

    .line 88
    iget-object v0, p1, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 90
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 93
    iget-object v0, p1, Landroidx/media3/common/m0;->m:Ljava/lang/Object;

    .line 95
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->a0(Ljava/lang/Object;)Landroidx/media3/common/m0$b;

    .line 98
    iget-object v0, p1, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    .line 100
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 103
    iget-object v0, p1, Landroidx/media3/common/m0;->b:Ljava/lang/String;

    .line 105
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 108
    iget-object v0, p1, Landroidx/media3/common/m0;->c:Ljava/util/List;

    .line 110
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->n0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 113
    iget-object v0, p1, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 115
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 118
    iget v0, p1, Landroidx/media3/common/m0;->e:I

    .line 120
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 123
    iget v0, p1, Landroidx/media3/common/m0;->f:I

    .line 125
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 128
    const-string v0, "channel-count"

    .line 130
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 133
    move-result v0

    .line 134
    invoke-virtual {v4, v0}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 137
    const-string v0, "sample-rate"

    .line 139
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 142
    move-result p2

    .line 143
    invoke-virtual {v4, p2}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 146
    invoke-virtual {v4}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 149
    move-result-object p2

    .line 150
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->M3:Z

    .line 152
    if-eqz v0, :cond_6

    .line 154
    iget v0, p2, Landroidx/media3/common/m0;->H:I

    .line 156
    const/4 v3, 0x6

    .line 157
    if-ne v0, v3, :cond_6

    .line 159
    iget v0, p1, Landroidx/media3/common/m0;->H:I

    .line 161
    if-ge v0, v3, :cond_6

    .line 163
    new-array v2, v0, [I

    .line 165
    move v0, v1

    .line 166
    :goto_1
    iget v3, p1, Landroidx/media3/common/m0;->H:I

    .line 168
    if-ge v0, v3, :cond_5

    .line 170
    aput v0, v2, v0

    .line 172
    add-int/lit8 v0, v0, 0x1

    .line 174
    goto :goto_1

    .line 175
    :cond_5
    :goto_2
    move-object p1, p2

    .line 176
    goto :goto_3

    .line 177
    :cond_6
    iget-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->N3:Z

    .line 179
    if-eqz p1, :cond_5

    .line 181
    iget p1, p2, Landroidx/media3/common/m0;->H:I

    .line 183
    invoke-static {p1}, Landroidx/media3/extractor/d1;->a(I)[I

    .line 186
    move-result-object v2

    .line 187
    goto :goto_2

    .line 188
    :goto_3
    :try_start_0
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 190
    const/16 v0, 0x1d

    .line 192
    if-lt p2, v0, :cond_8

    .line 194
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->r1()Z

    .line 197
    move-result p2

    .line 198
    if-eqz p2, :cond_7

    .line 200
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 203
    move-result-object p2

    .line 204
    iget p2, p2, Landroidx/media3/exoplayer/k5;->a:I

    .line 206
    if-eqz p2, :cond_7

    .line 208
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 210
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 213
    move-result-object v0

    .line 214
    iget v0, v0, Landroidx/media3/exoplayer/k5;->a:I

    .line 216
    invoke-interface {p2, v0}, Landroidx/media3/exoplayer/audio/AudioSink;->r(I)V

    .line 219
    goto :goto_4

    .line 220
    :catch_0
    move-exception p1

    .line 221
    goto :goto_5

    .line 222
    :cond_7
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 224
    invoke-interface {p2, v1}, Landroidx/media3/exoplayer/audio/AudioSink;->r(I)V

    .line 227
    :cond_8
    :goto_4
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 229
    invoke-interface {p2, p1, v1, v2}, Landroidx/media3/exoplayer/audio/AudioSink;->u(Landroidx/media3/common/m0;I[I)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 232
    return-void

    .line 233
    :goto_5
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;->a:Landroidx/media3/common/m0;

    .line 235
    const/16 v0, 0x1389

    .line 237
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 240
    move-result-object p1

    .line 241
    throw p1
.end method

.method protected F1(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->E(J)V

    .line 6
    return-void
.end method

.method protected F2(Landroidx/media3/common/m0;Ljava/lang/String;IF)Landroid/media/MediaFormat;
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/media/MediaFormat;

    .line 3
    invoke-direct {v0}, Landroid/media/MediaFormat;-><init>()V

    .line 6
    const-string v1, "mime"

    .line 8
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget p2, p1, Landroidx/media3/common/m0;->H:I

    .line 13
    const-string v1, "channel-count"

    .line 15
    invoke-virtual {v0, v1, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 18
    const-string p2, "sample-rate"

    .line 20
    iget v1, p1, Landroidx/media3/common/m0;->I:I

    .line 22
    invoke-virtual {v0, p2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 25
    iget-object p2, p1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    .line 27
    invoke-static {v0, p2}, Landroidx/media3/common/util/g0;->y(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 30
    const-string p2, "max-input-size"

    .line 32
    invoke-static {v0, p2, p3}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 35
    const-string p2, "priority"

    .line 37
    const/4 p3, 0x0

    .line 38
    invoke-virtual {v0, p2, p3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 41
    const/high16 p2, -0x40800000    # -1.0f

    .line 43
    cmpl-float p2, p4, p2

    .line 45
    if-eqz p2, :cond_0

    .line 47
    const-string p2, "operating-rate"

    .line 49
    invoke-virtual {v0, p2, p4}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 52
    :cond_0
    const-string p2, "audio/ac4"

    .line 54
    iget-object p4, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 56
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_2

    .line 62
    invoke-static {p1}, Landroidx/media3/common/util/m;->z(Landroidx/media3/common/m0;)Landroid/util/Pair;

    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_1

    .line 68
    iget-object p4, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 70
    check-cast p4, Ljava/lang/Integer;

    .line 72
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 75
    move-result p4

    .line 76
    const-string v1, "profile"

    .line 78
    invoke-static {v0, v1, p4}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 81
    iget-object p2, p2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 83
    check-cast p2, Ljava/lang/Integer;

    .line 85
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 88
    move-result p2

    .line 89
    const-string p4, "level"

    .line 91
    invoke-static {v0, p4, p2}, Landroidx/media3/common/util/g0;->t(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 94
    :cond_1
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    const/16 p4, 0x1c

    .line 98
    if-gt p2, p4, :cond_2

    .line 100
    const-string p2, "ac4-is-sync"

    .line 102
    const/4 p4, 0x1

    .line 103
    invoke-virtual {v0, p2, p4}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 106
    :cond_2
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 108
    iget-object p4, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 110
    iget v1, p1, Landroidx/media3/common/m0;->H:I

    .line 112
    iget v2, p1, Landroidx/media3/common/m0;->I:I

    .line 114
    const/4 v3, 0x4

    .line 115
    invoke-static {v3, v1, v2}, Landroidx/media3/common/util/r1;->J0(III)Landroidx/media3/common/m0;

    .line 118
    move-result-object v1

    .line 119
    invoke-interface {p4, v1}, Landroidx/media3/exoplayer/audio/AudioSink;->x(Landroidx/media3/common/m0;)I

    .line 122
    move-result p4

    .line 123
    const/4 v1, 0x2

    .line 124
    if-ne p4, v1, :cond_3

    .line 126
    const-string p4, "pcm-encoding"

    .line 128
    invoke-virtual {v0, p4, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 131
    :cond_3
    const/16 p4, 0x20

    .line 133
    const-string v2, "max-output-channel-count"

    .line 135
    if-lt p2, p4, :cond_4

    .line 137
    const/16 p4, 0x63

    .line 139
    invoke-virtual {v0, v2, p4}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 142
    :cond_4
    const/16 p4, 0x23

    .line 144
    if-lt p2, p4, :cond_5

    .line 146
    iget p2, p0, Landroidx/media3/exoplayer/audio/w1;->V3:I

    .line 148
    neg-int p2, p2

    .line 149
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 152
    move-result p2

    .line 153
    const-string p3, "importance"

    .line 155
    invoke-virtual {v0, p3, p2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 158
    :cond_5
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 160
    const-string p2, "audio/iamf"

    .line 162
    invoke-static {p1, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_7

    .line 168
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 170
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->w()Landroidx/media3/exoplayer/audio/e;

    .line 173
    move-result-object p1

    .line 174
    const-string p2, "channel-mask"

    .line 176
    if-nez p1, :cond_6

    .line 178
    const-string p1, "MediaCodecAudioRenderer"

    .line 180
    const-string p3, "AudioCapabilities from the AudioSink are null, using default stereo output layout."

    .line 182
    invoke-static {p1, p3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    const/16 p1, 0xc

    .line 187
    invoke-virtual {v0, p2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 190
    invoke-virtual {v0, v2, v1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 193
    goto :goto_0

    .line 194
    :cond_6
    invoke-static {p1}, Landroidx/media3/exoplayer/audio/v1;->c(Landroidx/media3/exoplayer/audio/e;)I

    .line 197
    move-result p1

    .line 198
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    .line 201
    move-result p3

    .line 202
    invoke-virtual {v0, p2, p1}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 205
    invoke-virtual {v0, v2, p3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 208
    :cond_7
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->w0(Landroid/media/MediaFormat;)V

    .line 211
    return-object v0
.end method

.method protected G2()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->R3:Z

    .line 4
    return-void
.end method

.method protected H1()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->F()V

    .line 6
    return-void
.end method

.method protected K1(JJLandroidx/media3/exoplayer/mediacodec/u;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/m0;)Z
    .locals 0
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

    .prologue
    .line 1
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 11
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->P3:Landroidx/media3/common/m0;

    .line 13
    const/4 p2, 0x1

    .line 14
    const/4 p3, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 17
    and-int/lit8 p1, p8, 0x2

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-interface {p5, p7, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 27
    return p2

    .line 28
    :cond_0
    if-eqz p12, :cond_2

    .line 30
    if-eqz p5, :cond_1

    .line 32
    invoke-interface {p5, p7, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 35
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 37
    iget p3, p1, Landroidx/media3/exoplayer/e;->f:I

    .line 39
    add-int/2addr p3, p9

    .line 40
    iput p3, p1, Landroidx/media3/exoplayer/e;->f:I

    .line 42
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 44
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->F()V

    .line 47
    return p2

    .line 48
    :cond_2
    :try_start_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 50
    invoke-interface {p1, p6, p10, p11, p9}, Landroidx/media3/exoplayer/audio/AudioSink;->B(Ljava/nio/ByteBuffer;JI)Z

    .line 53
    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    if-eqz p1, :cond_4

    .line 56
    if-eqz p5, :cond_3

    .line 58
    invoke-interface {p5, p7, p3}, Landroidx/media3/exoplayer/mediacodec/u;->releaseOutputBuffer(IZ)V

    .line 61
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 63
    iget p3, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 65
    add-int/2addr p3, p9

    .line 66
    iput p3, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 68
    return p2

    .line 69
    :cond_4
    iput-wide p10, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 71
    return p3

    .line 72
    :catch_0
    move-exception p1

    .line 73
    goto :goto_0

    .line 74
    :catch_1
    move-exception p1

    .line 75
    goto :goto_2

    .line 76
    :goto_0
    iget-boolean p2, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    .line 78
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->r1()Z

    .line 81
    move-result p3

    .line 82
    if-eqz p3, :cond_5

    .line 84
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 87
    move-result-object p3

    .line 88
    iget p3, p3, Landroidx/media3/exoplayer/k5;->a:I

    .line 90
    if-eqz p3, :cond_5

    .line 92
    const/16 p3, 0x138b

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    const/16 p3, 0x138a

    .line 97
    :goto_1
    invoke-virtual {p0, p1, p14, p2, p3}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 100
    move-result-object p1

    .line 101
    throw p1

    .line 102
    :goto_2
    iget-object p2, p0, Landroidx/media3/exoplayer/audio/w1;->O3:Landroidx/media3/common/m0;

    .line 104
    iget-boolean p3, p1, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->b:Z

    .line 106
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->r1()Z

    .line 109
    move-result p4

    .line 110
    if-eqz p4, :cond_6

    .line 112
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 115
    move-result-object p4

    .line 116
    iget p4, p4, Landroidx/media3/exoplayer/k5;->a:I

    .line 118
    if-eqz p4, :cond_6

    .line 120
    const/16 p4, 0x138c

    .line 122
    goto :goto_3

    .line 123
    :cond_6
    const/16 p4, 0x1389

    .line 125
    :goto_3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 128
    move-result-object p1

    .line 129
    throw p1
.end method

.method protected P1()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->C()V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c1()J

    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    cmp-long v0, v0, v2

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->c1()J

    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    return-void

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :goto_0
    iget-object v1, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->c:Landroidx/media3/common/m0;

    .line 31
    iget-boolean v2, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    .line 33
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->r1()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 39
    const/16 v3, 0x138b

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v3, 0x138a

    .line 44
    :goto_1
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/media3/exoplayer/b;->U(Ljava/lang/Throwable;Landroidx/media3/common/m0;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 47
    move-result-object v0

    .line 48
    throw v0
.end method

.method protected X0(FLandroidx/media3/common/m0;[Landroidx/media3/common/m0;)F
    .locals 4

    .prologue
    .line 1
    array-length p2, p3

    .line 2
    const/4 v0, -0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    move v2, v0

    .line 5
    :goto_0
    if-ge v1, p2, :cond_1

    .line 7
    aget-object v3, p3, v1

    .line 9
    iget v3, v3, Landroidx/media3/common/m0;->I:I

    .line 11
    if-eq v3, v0, :cond_0

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 16
    move-result v2

    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ne v2, v0, :cond_2

    .line 22
    const/high16 p1, -0x40800000    # -1.0f

    .line 24
    return p1

    .line 25
    :cond_2
    int-to-float p2, v2

    .line 26
    mul-float/2addr p2, p1

    .line 27
    return p2
.end method

.method protected Z0(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;Z)Ljava/util/List;
    .locals 2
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

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->H3:Landroid/content/Context;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 5
    invoke-static {p1, p2, p3, v1}, Landroidx/media3/exoplayer/audio/w1;->E2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZLandroidx/media3/exoplayer/audio/AudioSink;)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->r(Landroid/content/Context;Ljava/util/List;Landroidx/media3/common/m0;)Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method protected a1(JJZ)J
    .locals 5

    .prologue
    .line 1
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {p3}, Landroidx/media3/exoplayer/audio/AudioSink;->z()Z

    .line 6
    move-result p3

    .line 7
    const-wide p4, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    if-eqz p3, :cond_0

    .line 14
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 16
    cmp-long p3, v0, p4

    .line 18
    if-eqz p3, :cond_0

    .line 20
    const/4 p3, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p3, 0x0

    .line 23
    :goto_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->W3:Z

    .line 25
    const-wide/16 v1, 0x2710

    .line 27
    if-nez v0, :cond_3

    .line 29
    if-nez p3, :cond_2

    .line 31
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    return-wide v1

    .line 39
    :cond_2
    :goto_1
    const-wide/32 p1, 0xf4240

    .line 42
    return-wide p1

    .line 43
    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 45
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->p()J

    .line 48
    move-result-wide v3

    .line 49
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 51
    if-eqz v0, :cond_6

    .line 53
    if-eqz p3, :cond_6

    .line 55
    cmp-long p3, v3, p4

    .line 57
    if-nez p3, :cond_4

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    iget-wide p3, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 62
    sub-long/2addr p3, p1

    .line 63
    invoke-static {v3, v4, p3, p4}, Ljava/lang/Math;->min(JJ)J

    .line 66
    move-result-wide p1

    .line 67
    long-to-float p1, p1

    .line 68
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/w1;->d()Landroidx/media3/common/l1;

    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_5

    .line 74
    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/w1;->d()Landroidx/media3/common/l1;

    .line 77
    move-result-object p2

    .line 78
    iget p2, p2, Landroidx/media3/common/l1;->a:F

    .line 80
    goto :goto_2

    .line 81
    :cond_5
    const/high16 p2, 0x3f800000    # 1.0f

    .line 83
    :goto_2
    div-float/2addr p1, p2

    .line 84
    const/high16 p2, 0x40000000    # 2.0f

    .line 86
    div-float/2addr p1, p2

    .line 87
    float-to-long p1, p1

    .line 88
    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 91
    move-result-wide p1

    .line 92
    return-wide p1

    .line 93
    :cond_6
    :goto_3
    return-wide v1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 9
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->b()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public c(Landroidx/media3/common/l1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->c(Landroidx/media3/common/l1;)V

    .line 6
    return-void
.end method

.method public d()Landroidx/media3/common/l1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->d()Landroidx/media3/common/l1;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected f1(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroid/media/MediaCrypto;F)Landroidx/media3/exoplayer/mediacodec/u$a;
    .locals 2
    .param p3    # Landroid/media/MediaCrypto;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->c0()[Landroidx/media3/common/m0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/audio/w1;->D2(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;[Landroidx/media3/common/m0;)I

    .line 8
    move-result v0

    .line 9
    iput v0, p0, Landroidx/media3/exoplayer/audio/w1;->L3:I

    .line 11
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 13
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/w1;->M3:Z

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/audio/w1;->z2(Ljava/lang/String;)Z

    .line 19
    move-result v0

    .line 20
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->N3:Z

    .line 22
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/w;->c:Ljava/lang/String;

    .line 24
    iget v1, p0, Landroidx/media3/exoplayer/audio/w1;->L3:I

    .line 26
    invoke-virtual {p0, p2, v0, v1, p4}, Landroidx/media3/exoplayer/audio/w1;->F2(Landroidx/media3/common/m0;Ljava/lang/String;IF)Landroid/media/MediaFormat;

    .line 29
    move-result-object p4

    .line 30
    iget-object v0, p1, Landroidx/media3/exoplayer/mediacodec/w;->b:Ljava/lang/String;

    .line 32
    const-string v1, "audio/raw"

    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 40
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_0

    .line 48
    move-object v0, p2

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->P3:Landroidx/media3/common/m0;

    .line 53
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->K3:Landroidx/media3/exoplayer/mediacodec/s;

    .line 55
    invoke-static {p1, p4, p2, p3, v0}, Landroidx/media3/exoplayer/mediacodec/u$a;->a(Landroidx/media3/exoplayer/mediacodec/w;Landroid/media/MediaFormat;Landroidx/media3/common/m0;Landroid/media/MediaCrypto;Landroidx/media3/exoplayer/mediacodec/s;)Landroidx/media3/exoplayer/mediacodec/u$a;

    .line 58
    move-result-object p1

    .line 59
    return-object p1
.end method

.method protected g0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->S3:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->O3:Landroidx/media3/common/m0;

    .line 7
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 17
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 19
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    :try_start_1
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 27
    iget-object v1, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 29
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 36
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 38
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 41
    throw v0

    .line 42
    :catchall_1
    move-exception v0

    .line 43
    :try_start_2
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->g0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 46
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 48
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 50
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 53
    throw v0

    .line 54
    :catchall_2
    move-exception v0

    .line 55
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 57
    iget-object v2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 59
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/audio/f0$a;->w(Landroidx/media3/exoplayer/e;)V

    .line 62
    throw v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 3
    return-object v0
.end method

.method protected h0(ZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->h0(ZZ)V

    .line 4
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 6
    iget-object p2, p0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->d3:Landroidx/media3/exoplayer/e;

    .line 8
    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/audio/f0$a;->x(Landroidx/media3/exoplayer/e;)V

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 14
    move-result-object p1

    .line 15
    iget-boolean p1, p1, Landroidx/media3/exoplayer/k5;->b:Z

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 21
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->v()V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 27
    invoke-interface {p1}, Landroidx/media3/exoplayer/audio/AudioSink;->s()V

    .line 30
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 32
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->b0()Landroidx/media3/exoplayer/analytics/j4;

    .line 35
    move-result-object p2

    .line 36
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->e(Landroidx/media3/exoplayer/analytics/j4;)V

    .line 39
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 41
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 44
    move-result-object p2

    .line 45
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->h(Landroidx/media3/common/util/k;)V

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 50
    new-instance p2, Landroidx/media3/exoplayer/audio/w1$b;

    .line 52
    const/4 v0, 0x0

    .line 53
    invoke-direct {p2, p0, v0}, Landroidx/media3/exoplayer/audio/w1$b;-><init>(Landroidx/media3/exoplayer/audio/w1;Landroidx/media3/exoplayer/audio/w1$a;)V

    .line 56
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->q(Landroidx/media3/exoplayer/audio/AudioSink$b;)V

    .line 59
    return-void
.end method

.method public isReady()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->z()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j()J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/w1;->J2()V

    .line 11
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/w1;->Q3:J

    .line 13
    return-wide v0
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
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->j0(JZZ)V

    .line 4
    iget-object p3, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 6
    invoke-interface {p3}, Landroidx/media3/exoplayer/audio/AudioSink;->flush()V

    .line 9
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/w1;->Q3:J

    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 18
    const/4 p1, 0x0

    .line 19
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->T3:Z

    .line 21
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/w1;->R3:Z

    .line 26
    return-void
.end method

.method protected j2(Landroidx/media3/common/m0;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroidx/media3/exoplayer/k5;->a:I

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/w1;->B2(Landroidx/media3/common/m0;)I

    .line 12
    move-result v0

    .line 13
    and-int/lit16 v1, v0, 0x200

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->W()Landroidx/media3/exoplayer/k5;

    .line 20
    move-result-object v1

    .line 21
    iget v1, v1, Landroidx/media3/exoplayer/k5;->a:I

    .line 23
    const/4 v2, 0x2

    .line 24
    if-eq v1, v2, :cond_0

    .line 26
    and-int/lit16 v0, v0, 0x400

    .line 28
    if-nez v0, :cond_0

    .line 30
    iget v0, p1, Landroidx/media3/common/m0;->K:I

    .line 32
    if-nez v0, :cond_1

    .line 34
    iget v0, p1, Landroidx/media3/common/m0;->L:I

    .line 36
    if-nez v0, :cond_1

    .line 38
    :cond_0
    const/4 p1, 0x1

    .line 39
    return p1

    .line 40
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 42
    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 45
    move-result p1

    .line 46
    return p1
.end method

.method protected k0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->release()V

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    const/16 v1, 0x23

    .line 10
    if-lt v0, v1, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->K3:Landroidx/media3/exoplayer/mediacodec/s;

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0}, Landroidx/media3/exoplayer/mediacodec/s;->c()V

    .line 19
    :cond_0
    return-void
.end method

.method protected k2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    iget v0, p2, Landroidx/media3/common/m0;->Q:I

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v0, v1

    .line 23
    :goto_0
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->l2(Landroidx/media3/common/m0;)Z

    .line 26
    move-result v3

    .line 27
    const/16 v4, 0x8

    .line 29
    const/4 v5, 0x4

    .line 30
    if-eqz v3, :cond_3

    .line 32
    if-eqz v0, :cond_2

    .line 34
    invoke-static {}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->u()Landroidx/media3/exoplayer/mediacodec/w;

    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_3

    .line 40
    :cond_2
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/audio/w1;->B2(Landroidx/media3/common/m0;)I

    .line 43
    move-result v0

    .line 44
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 46
    invoke-interface {v6, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_4

    .line 52
    const/16 p1, 0x20

    .line 54
    invoke-static {v5, v4, p1, v0}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 57
    move-result p1

    .line 58
    return p1

    .line 59
    :cond_3
    move v0, v1

    .line 60
    :cond_4
    const-string v6, "audio/raw"

    .line 62
    iget-object v7, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 64
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_5

    .line 70
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 72
    invoke-interface {v6, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 75
    move-result v6

    .line 76
    if-nez v6, :cond_5

    .line 78
    invoke-static {v2, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 81
    move-result p1

    .line 82
    return p1

    .line 83
    :cond_5
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 85
    iget v7, p2, Landroidx/media3/common/m0;->H:I

    .line 87
    iget v8, p2, Landroidx/media3/common/m0;->I:I

    .line 89
    const/4 v9, 0x2

    .line 90
    invoke-static {v9, v7, v8}, Landroidx/media3/common/util/r1;->J0(III)Landroidx/media3/common/m0;

    .line 93
    move-result-object v7

    .line 94
    invoke-interface {v6, v7}, Landroidx/media3/exoplayer/audio/AudioSink;->a(Landroidx/media3/common/m0;)Z

    .line 97
    move-result v6

    .line 98
    if-nez v6, :cond_6

    .line 100
    invoke-static {v2, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 103
    move-result p1

    .line 104
    return p1

    .line 105
    :cond_6
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 107
    invoke-static {p1, p2, v1, v6}, Landroidx/media3/exoplayer/audio/w1;->E2(Landroidx/media3/exoplayer/mediacodec/h0;Landroidx/media3/common/m0;ZLandroidx/media3/exoplayer/audio/AudioSink;)Ljava/util/List;

    .line 110
    move-result-object p1

    .line 111
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 114
    move-result v6

    .line 115
    if-eqz v6, :cond_7

    .line 117
    invoke-static {v2, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 120
    move-result p1

    .line 121
    return p1

    .line 122
    :cond_7
    if-nez v3, :cond_8

    .line 124
    invoke-static {v9, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 127
    move-result p1

    .line 128
    return p1

    .line 129
    :cond_8
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    move-result-object v3

    .line 133
    check-cast v3, Landroidx/media3/exoplayer/mediacodec/w;

    .line 135
    iget-object v6, p0, Landroidx/media3/exoplayer/audio/w1;->H3:Landroid/content/Context;

    .line 137
    invoke-virtual {v3, v6, p2}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 140
    move-result v6

    .line 141
    if-nez v6, :cond_a

    .line 143
    move v7, v2

    .line 144
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 147
    move-result v8

    .line 148
    if-ge v7, v8, :cond_a

    .line 150
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    move-result-object v8

    .line 154
    check-cast v8, Landroidx/media3/exoplayer/mediacodec/w;

    .line 156
    iget-object v9, p0, Landroidx/media3/exoplayer/audio/w1;->H3:Landroid/content/Context;

    .line 158
    invoke-virtual {v8, v9, p2}, Landroidx/media3/exoplayer/mediacodec/w;->s(Landroid/content/Context;Landroidx/media3/common/m0;)Z

    .line 161
    move-result v9

    .line 162
    if-eqz v9, :cond_9

    .line 164
    move p1, v1

    .line 165
    move-object v3, v8

    .line 166
    goto :goto_2

    .line 167
    :cond_9
    add-int/lit8 v7, v7, 0x1

    .line 169
    goto :goto_1

    .line 170
    :cond_a
    move p1, v2

    .line 171
    move v2, v6

    .line 172
    :goto_2
    if-eqz v2, :cond_b

    .line 174
    goto :goto_3

    .line 175
    :cond_b
    const/4 v5, 0x3

    .line 176
    :goto_3
    if-eqz v2, :cond_c

    .line 178
    invoke-virtual {v3, p2}, Landroidx/media3/exoplayer/mediacodec/w;->v(Landroidx/media3/common/m0;)Z

    .line 181
    move-result p2

    .line 182
    if-eqz p2, :cond_c

    .line 184
    const/16 v4, 0x10

    .line 186
    :cond_c
    iget-boolean p2, v3, Landroidx/media3/exoplayer/mediacodec/w;->h:Z

    .line 188
    if-eqz p2, :cond_d

    .line 190
    const/16 p2, 0x40

    .line 192
    move v3, p2

    .line 193
    goto :goto_4

    .line 194
    :cond_d
    move v3, v1

    .line 195
    :goto_4
    if-eqz p1, :cond_e

    .line 197
    const/16 v1, 0x80

    .line 199
    :cond_e
    const/16 v2, 0x20

    .line 201
    move v10, v5

    .line 202
    move v5, v0

    .line 203
    move v0, v10

    .line 204
    move v10, v4

    .line 205
    move v4, v1

    .line 206
    move v1, v10

    .line 207
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/i5;->t(IIIIII)I

    .line 210
    move-result p1

    .line 211
    return p1
.end method

.method protected l1(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 4

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, v0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 13
    const-string v1, "audio/opus"

    .line 15
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->r1()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:Ljava/nio/ByteBuffer;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    iget-object p1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    iget p1, p1, Landroidx/media3/common/m0;->K:I

    .line 39
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 42
    move-result v1

    .line 43
    const/16 v2, 0x8

    .line 45
    if-ne v1, v2, :cond_0

    .line 47
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 49
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 56
    move-result-wide v0

    .line 57
    const-wide/32 v2, 0xbb80

    .line 60
    mul-long/2addr v0, v2

    .line 61
    const-wide/32 v2, 0x3b9aca00

    .line 64
    div-long/2addr v0, v2

    .line 65
    long-to-int v0, v0

    .line 66
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 68
    invoke-interface {v1, p1, v0}, Landroidx/media3/exoplayer/audio/AudioSink;->k(II)V

    .line 71
    :cond_0
    return-void
.end method

.method protected m0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->T3:Z

    .line 4
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 6
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    iput-wide v1, p0, Landroidx/media3/exoplayer/audio/w1;->X3:J

    .line 13
    :try_start_0
    invoke-super {p0}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->m0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-boolean v1, p0, Landroidx/media3/exoplayer/audio/w1;->S3:Z

    .line 18
    if-eqz v1, :cond_0

    .line 20
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->S3:Z

    .line 22
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 24
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->reset()V

    .line 27
    :cond_0
    return-void

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/w1;->S3:Z

    .line 31
    if-eqz v2, :cond_1

    .line 33
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->S3:Z

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 37
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->reset()V

    .line 40
    :cond_1
    throw v1
.end method

.method public n()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->T3:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/media3/exoplayer/audio/w1;->T3:Z

    .line 6
    return v0
.end method

.method protected n0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 3
    invoke-interface {v0}, Landroidx/media3/exoplayer/audio/AudioSink;->play()V

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->W3:Z

    .line 9
    return-void
.end method

.method public o(ILjava/lang/Object;)V
    .locals 1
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
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_8

    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_7

    .line 7
    const/4 v0, 0x6

    .line 8
    if-eq p1, v0, :cond_6

    .line 10
    const/16 v0, 0xc

    .line 12
    if-eq p1, v0, :cond_5

    .line 14
    const/16 v0, 0x10

    .line 16
    if-eq p1, v0, :cond_4

    .line 18
    const/16 v0, 0x9

    .line 20
    if-eq p1, v0, :cond_3

    .line 22
    const/16 v0, 0xa

    .line 24
    if-eq p1, v0, :cond_2

    .line 26
    const/16 v0, 0x13

    .line 28
    if-eq p1, v0, :cond_1

    .line 30
    const/16 v0, 0x14

    .line 32
    if-eq p1, v0, :cond_0

    .line 34
    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->o(ILjava/lang/Object;)V

    .line 37
    return-void

    .line 38
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 40
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    check-cast p2, Landroidx/media3/exoplayer/audio/AudioOutputProvider;

    .line 45
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->A(Landroidx/media3/exoplayer/audio/AudioOutputProvider;)V

    .line 48
    return-void

    .line 49
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    check-cast p2, Ljava/lang/Integer;

    .line 56
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 59
    move-result p2

    .line 60
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->j(I)V

    .line 63
    return-void

    .line 64
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    check-cast p2, Ljava/lang/Integer;

    .line 69
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 72
    move-result p1

    .line 73
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/w1;->H2(I)V

    .line 76
    return-void

    .line 77
    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    check-cast p2, Ljava/lang/Boolean;

    .line 84
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 87
    move-result p2

    .line 88
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->t(Z)V

    .line 91
    return-void

    .line 92
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 97
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 100
    move-result p1

    .line 101
    iput p1, p0, Landroidx/media3/exoplayer/audio/w1;->V3:I

    .line 103
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/w1;->I2()V

    .line 106
    return-void

    .line 107
    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 109
    check-cast p2, Landroid/media/AudioDeviceInfo;

    .line 111
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->i(Landroid/media/AudioDeviceInfo;)V

    .line 114
    return-void

    .line 115
    :cond_6
    check-cast p2, Landroidx/media3/common/m;

    .line 117
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 119
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->n(Landroidx/media3/common/m;)V

    .line 125
    return-void

    .line 126
    :cond_7
    check-cast p2, Landroidx/media3/common/h;

    .line 128
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 130
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->l(Landroidx/media3/common/h;)V

    .line 136
    return-void

    .line 137
    :cond_8
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 139
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    check-cast p2, Ljava/lang/Float;

    .line 144
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 147
    move-result p2

    .line 148
    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/audio/AudioSink;->g(F)V

    .line 151
    return-void
.end method

.method protected o0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/w1;->J2()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->W3:Z

    .line 7
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/w1;->J3:Landroidx/media3/exoplayer/audio/AudioSink;

    .line 9
    invoke-interface {v1}, Landroidx/media3/exoplayer/audio/AudioSink;->pause()V

    .line 12
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/w1;->U3:Z

    .line 14
    return-void
.end method

.method public z()Landroidx/media3/exoplayer/x3;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method protected z0(Landroidx/media3/exoplayer/mediacodec/w;Landroidx/media3/common/m0;Landroidx/media3/common/m0;Z)Landroidx/media3/exoplayer/f;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/mediacodec/w;->e(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 4
    move-result-object p4

    .line 5
    iget v0, p4, Landroidx/media3/exoplayer/f;->e:I

    .line 7
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer;->s1(Landroidx/media3/common/m0;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const v1, 0x8000

    .line 16
    or-int/2addr v0, v1

    .line 17
    :cond_0
    const-string v1, "OMX.google.raw.decoder"

    .line 19
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    iget v1, p3, Landroidx/media3/common/m0;->q:I

    .line 26
    iget v2, p0, Landroidx/media3/exoplayer/audio/w1;->L3:I

    .line 28
    if-le v1, v2, :cond_1

    .line 30
    or-int/lit8 v0, v0, 0x40

    .line 32
    :cond_1
    move v6, v0

    .line 33
    new-instance v1, Landroidx/media3/exoplayer/f;

    .line 35
    iget-object v2, p1, Landroidx/media3/exoplayer/mediacodec/w;->a:Ljava/lang/String;

    .line 37
    if-eqz v6, :cond_2

    .line 39
    const/4 p1, 0x0

    .line 40
    :goto_0
    move v5, p1

    .line 41
    move-object v3, p2

    .line 42
    move-object v4, p3

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget p1, p4, Landroidx/media3/exoplayer/f;->d:I

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 50
    return-object v1
.end method

.method protected z1(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 3
    const-string v1, "Audio codec error"

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/w1;->I3:Landroidx/media3/exoplayer/audio/f0$a;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/f0$a;->o(Ljava/lang/Exception;)V

    .line 13
    return-void
.end method
