.class public abstract Landroidx/media3/exoplayer/video/b;
.super Landroidx/media3/exoplayer/b;
.source "DecoderVideoRenderer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final B2:Ljava/lang/String;

.field private static final C2:I = 0x0

.field private static final D2:I = 0x1

.field private static final E2:I = 0x2


# instance fields
.field private A:Landroidx/media3/decoder/DecoderInputBuffer;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field protected A2:Landroidx/media3/exoplayer/e;

.field private B:Landroidx/media3/decoder/i;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private C:I

.field private D:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Landroid/view/Surface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F:Landroidx/media3/exoplayer/video/t;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private G:Landroidx/media3/exoplayer/video/u;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private H:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private I:Landroidx/media3/exoplayer/drm/DrmSession;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L:I

.field private M:Z

.field private Q:I

.field private Q1:Landroidx/media3/common/b5;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private X:J

.field private Y:J

.field private Z:Z

.field private p0:Z

.field private p1:Z

.field private p2:J

.field private final s:J

.field private final t:I

.field private final u:Landroidx/media3/exoplayer/video/r0$a;

.field private final v:Landroidx/media3/common/util/b1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/b1<",
            "Landroidx/media3/common/m0;",
            ">;"
        }
    .end annotation
.end field

.field private final w:Landroidx/media3/decoder/DecoderInputBuffer;

.field private w2:I

.field private x:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private x2:I

.field private y:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private y2:I

.field private z:Landroidx/media3/decoder/d;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/decoder/d<",
            "Landroidx/media3/decoder/DecoderInputBuffer;",
            "+",
            "Landroidx/media3/decoder/i;",
            "+",
            "Landroidx/media3/decoder/DecoderException;",
            ">;"
        }
    .end annotation
.end field

.field private z2:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "DecoderVideoRenderer"

    sput-object v0, Landroidx/media3/exoplayer/video/b;->B2:Ljava/lang/String;

    return-void
.end method

.method protected constructor <init>(JLandroid/os/Handler;Landroidx/media3/exoplayer/video/r0;I)V
    .locals 1
    .param p3    # Landroid/os/Handler;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/exoplayer/video/r0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/b;-><init>(I)V

    .line 5
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/b;->s:J

    .line 7
    iput p5, p0, Landroidx/media3/exoplayer/video/b;->t:I

    .line 9
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 16
    new-instance p1, Landroidx/media3/common/util/b1;

    .line 18
    invoke-direct {p1}, Landroidx/media3/common/util/b1;-><init>()V

    .line 21
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 23
    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->t()Landroidx/media3/decoder/DecoderInputBuffer;

    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->w:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 29
    new-instance p1, Landroidx/media3/exoplayer/video/r0$a;

    .line 31
    invoke-direct {p1, p3, p4}, Landroidx/media3/exoplayer/video/r0$a;-><init>(Landroid/os/Handler;Landroidx/media3/exoplayer/video/r0;)V

    .line 34
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 36
    const/4 p1, 0x0

    .line 37
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 39
    const/4 p2, -0x1

    .line 40
    iput p2, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 42
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 44
    new-instance p1, Landroidx/media3/exoplayer/e;

    .line 46
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 49
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 51
    return-void
.end method

.method private A0()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private static B0(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, -0x7530

    .line 3
    cmp-long p0, p0, v0

    .line 5
    if-gez p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method private static C0(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/32 v0, -0x7a120

    .line 4
    cmp-long p0, p0, v0

    .line 6
    if-gez p0, :cond_0

    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method private D0(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 9
    return-void
.end method

.method private F0()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/b;->V0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/DrmSession;->c()Landroidx/media3/decoder/b;

    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_3

    .line 21
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 23
    invoke-interface {v1}, Landroidx/media3/exoplayer/drm/DrmSession;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    return-void

    .line 31
    :cond_2
    const/4 v0, 0x0

    .line 32
    :cond_3
    :goto_1
    const/16 v1, 0xfa1

    .line 34
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 37
    move-result-wide v2

    .line 38
    iget-object v4, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-virtual {p0, v4, v0}, Landroidx/media3/exoplayer/video/b;->v0(Landroidx/media3/common/m0;Landroidx/media3/decoder/b;)Landroidx/media3/decoder/d;

    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 49
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 52
    move-result-wide v4

    .line 53
    invoke-interface {v0, v4, v5}, Landroidx/media3/decoder/d;->c(J)V

    .line 56
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 58
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/b;->W0(I)V

    .line 61
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 64
    move-result-wide v6

    .line 65
    iget-object v4, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 67
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    invoke-interface {v0}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 75
    move-result-object v5

    .line 76
    sub-long v8, v6, v2

    .line 78
    invoke-virtual/range {v4 .. v9}, Landroidx/media3/exoplayer/video/r0$a;->l(Ljava/lang/String;JJ)V

    .line 81
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 83
    iget v2, v0, Landroidx/media3/exoplayer/e;->a:I

    .line 85
    add-int/lit8 v2, v2, 0x1

    .line 87
    iput v2, v0, Landroidx/media3/exoplayer/e;->a:I
    :try_end_0
    .catch Landroidx/media3/decoder/DecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    return-void

    .line 90
    :catch_0
    move-exception v0

    .line 91
    goto :goto_2

    .line 92
    :catch_1
    move-exception v0

    .line 93
    goto :goto_3

    .line 94
    :goto_2
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 96
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 99
    move-result-object v0

    .line 100
    throw v0

    .line 101
    :goto_3
    const-string v2, "DecoderVideoRenderer"

    .line 103
    const-string v3, "Video codec error"

    .line 105
    invoke-static {v2, v3, v0}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 108
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 110
    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/video/r0$a;->t(Ljava/lang/Exception;)V

    .line 113
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 115
    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 118
    move-result-object v0

    .line 119
    throw v0
.end method

.method private G0()V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/b;->p2:J

    .line 11
    sub-long v2, v0, v2

    .line 13
    iget-object v4, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 15
    iget v5, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 17
    invoke-virtual {v4, v5, v2, v3}, Landroidx/media3/exoplayer/video/r0$a;->o(IJ)V

    .line 20
    const/4 v2, 0x0

    .line 21
    iput v2, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 23
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->p2:J

    .line 25
    :cond_0
    return-void
.end method

.method private H0()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iput v1, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->D:Ljava/lang/Object;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 14
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/r0$a;->r(Ljava/lang/Object;)V

    .line 17
    :cond_0
    return-void
.end method

.method private I0(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->Q1:Landroidx/media3/common/b5;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget v1, v0, Landroidx/media3/common/b5;->a:I

    .line 7
    if-ne v1, p1, :cond_1

    .line 9
    iget v0, v0, Landroidx/media3/common/b5;->b:I

    .line 11
    if-eq v0, p2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :cond_1
    :goto_0
    new-instance v0, Landroidx/media3/common/b5;

    .line 17
    invoke-direct {v0, p1, p2}, Landroidx/media3/common/b5;-><init>(II)V

    .line 20
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->Q1:Landroidx/media3/common/b5;

    .line 22
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 24
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 27
    return-void
.end method

.method private J0()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->D:Ljava/lang/Object;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 12
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/r0$a;->r(Ljava/lang/Object;)V

    .line 15
    :cond_0
    return-void
.end method

.method private K0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->Q1:Landroidx/media3/common/b5;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/video/r0$a;->v(Landroidx/media3/common/b5;)V

    .line 10
    :cond_0
    return-void
.end method

.method private M0()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->K0()V

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/b;->D0(I)V

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->X0()V

    .line 18
    :cond_0
    return-void
.end method

.method private N0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->Q1:Landroidx/media3/common/b5;

    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/b;->D0(I)V

    .line 8
    return-void
.end method

.method private O0()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->K0()V

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->J0()V

    .line 7
    return-void
.end method

.method private R0(JJ)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;,
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/b;->X:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-nez v0, :cond_0

    .line 12
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/b;->X:J

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    iget-wide v1, v0, Landroidx/media3/decoder/e;->b:J

    .line 21
    sub-long v3, v1, p1

    .line 23
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->A0()Z

    .line 26
    move-result v5

    .line 27
    const/4 v6, 0x1

    .line 28
    if-nez v5, :cond_1

    .line 30
    invoke-static {v3, v4}, Landroidx/media3/exoplayer/video/b;->B0(J)Z

    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_8

    .line 36
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/b;->e1(Landroidx/media3/decoder/i;)V

    .line 39
    return v6

    .line 40
    :cond_1
    iget-object v5, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 42
    invoke-virtual {v5, v1, v2}, Landroidx/media3/common/util/b1;->j(J)Ljava/lang/Object;

    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Landroidx/media3/common/m0;

    .line 48
    if-eqz v5, :cond_2

    .line 50
    iput-object v5, p0, Landroidx/media3/exoplayer/video/b;->y:Landroidx/media3/common/m0;

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object v5, p0, Landroidx/media3/exoplayer/video/b;->y:Landroidx/media3/common/m0;

    .line 55
    if-nez v5, :cond_3

    .line 57
    iget-object v5, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 59
    invoke-virtual {v5}, Landroidx/media3/common/util/b1;->i()Ljava/lang/Object;

    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Landroidx/media3/common/m0;

    .line 65
    iput-object v5, p0, Landroidx/media3/exoplayer/video/b;->y:Landroidx/media3/common/m0;

    .line 67
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->d0()J

    .line 70
    move-result-wide v7

    .line 71
    sub-long/2addr v1, v7

    .line 72
    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/video/b;->c1(J)Z

    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_4

    .line 78
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->y:Landroidx/media3/common/m0;

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/media3/exoplayer/video/b;->T0(Landroidx/media3/decoder/i;JLandroidx/media3/common/m0;)V

    .line 86
    return v6

    .line 87
    :cond_4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 90
    move-result v5

    .line 91
    const/4 v7, 0x2

    .line 92
    if-ne v5, v7, :cond_8

    .line 94
    iget-wide v7, p0, Landroidx/media3/exoplayer/video/b;->X:J

    .line 96
    cmp-long v5, p1, v7

    .line 98
    if-nez v5, :cond_5

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    invoke-virtual {p0, v3, v4, p3, p4}, Landroidx/media3/exoplayer/video/b;->a1(JJ)Z

    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_6

    .line 107
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/video/b;->E0(J)Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_6

    .line 113
    goto :goto_1

    .line 114
    :cond_6
    invoke-virtual {p0, v3, v4, p3, p4}, Landroidx/media3/exoplayer/video/b;->b1(JJ)Z

    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_7

    .line 120
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/b;->x0(Landroidx/media3/decoder/i;)V

    .line 123
    return v6

    .line 124
    :cond_7
    const-wide/16 p1, 0x7530

    .line 126
    cmp-long p1, v3, p1

    .line 128
    if-gez p1, :cond_8

    .line 130
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->y:Landroidx/media3/common/m0;

    .line 132
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    invoke-virtual {p0, v0, v1, v2, p1}, Landroidx/media3/exoplayer/video/b;->T0(Landroidx/media3/decoder/i;JLandroidx/media3/common/m0;)V

    .line 138
    return v6

    .line 139
    :cond_8
    :goto_1
    const/4 p1, 0x0

    .line 140
    return p1
.end method

.method private V0(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private X0()V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/b;->s:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-lez v0, :cond_0

    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 12
    move-result-wide v0

    .line 13
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/b;->s:J

    .line 15
    add-long/2addr v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    :goto_0
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 24
    return-void
.end method

.method private Z0(Landroidx/media3/exoplayer/drm/DrmSession;)V
    .locals 1
    .param p1    # Landroidx/media3/exoplayer/drm/DrmSession;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/exoplayer/drm/DrmSession;->b(Landroidx/media3/exoplayer/drm/DrmSession;Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 8
    return-void
.end method

.method private c1(J)Z
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->getState()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    move v0, v3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 15
    if-eqz v1, :cond_4

    .line 17
    if-eq v1, v3, :cond_3

    .line 19
    const/4 v4, 0x3

    .line 20
    if-ne v1, v4, :cond_2

    .line 22
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 29
    move-result-wide v4

    .line 30
    iget-wide v6, p0, Landroidx/media3/exoplayer/video/b;->z2:J

    .line 32
    sub-long/2addr v4, v6

    .line 33
    if-eqz v0, :cond_1

    .line 35
    invoke-virtual {p0, p1, p2, v4, v5}, Landroidx/media3/exoplayer/video/b;->d1(JJ)Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    return v2

    .line 43
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 48
    throw p1

    .line 49
    :cond_3
    :goto_1
    return v3

    .line 50
    :cond_4
    return v0
.end method

.method private w0(JJ)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;,
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-interface {v0}, Landroidx/media3/decoder/d;->a()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/media3/decoder/i;

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 19
    if-nez v0, :cond_0

    .line 21
    return v1

    .line 22
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 24
    iget v3, v2, Landroidx/media3/exoplayer/e;->f:I

    .line 26
    iget v0, v0, Landroidx/media3/decoder/e;->c:I

    .line 28
    add-int/2addr v3, v0

    .line 29
    iput v3, v2, Landroidx/media3/exoplayer/e;->f:I

    .line 31
    iget v2, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 33
    sub-int/2addr v2, v0

    .line 34
    iput v2, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 36
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 38
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 41
    move-result v0

    .line 42
    const/4 v2, 0x0

    .line 43
    if-eqz v0, :cond_3

    .line 45
    iget p1, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 47
    const/4 p2, 0x2

    .line 48
    if-ne p1, p2, :cond_2

    .line 50
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->S0()V

    .line 53
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->F0()V

    .line 56
    return v1

    .line 57
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 59
    invoke-virtual {p1}, Landroidx/media3/decoder/i;->p()V

    .line 62
    iput-object v2, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 64
    const/4 p1, 0x1

    .line 65
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->p1:Z

    .line 67
    return v1

    .line 68
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/b;->R0(JJ)Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_4

    .line 74
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    iget-wide p2, p2, Landroidx/media3/decoder/e;->b:J

    .line 81
    invoke-virtual {p0, p2, p3}, Landroidx/media3/exoplayer/video/b;->P0(J)V

    .line 84
    iput-object v2, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 86
    :cond_4
    return p1
.end method

.method private y0()Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;,
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_8

    .line 6
    iget v2, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eq v2, v3, :cond_8

    .line 11
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/b;->p0:Z

    .line 13
    if-eqz v2, :cond_0

    .line 15
    goto/16 :goto_0

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 19
    if-nez v2, :cond_1

    .line 21
    invoke-interface {v0}, Landroidx/media3/decoder/d;->d()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/media3/decoder/DecoderInputBuffer;

    .line 27
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto/16 :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    iget v2, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v5, 0x1

    .line 42
    if-ne v2, v5, :cond_2

    .line 44
    const/4 v2, 0x4

    .line 45
    invoke-virtual {v0, v2}, Landroidx/media3/decoder/a;->o(I)V

    .line 48
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 50
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-interface {v2, v0}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 56
    iput-object v4, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 58
    iput v3, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 60
    return v1

    .line 61
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {p0, v2, v0, v1}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 68
    move-result v3

    .line 69
    const/4 v6, -0x5

    .line 70
    if-eq v3, v6, :cond_7

    .line 72
    const/4 v2, -0x4

    .line 73
    if-eq v3, v2, :cond_4

    .line 75
    const/4 v0, -0x3

    .line 76
    if-ne v3, v0, :cond_3

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 84
    throw v0

    .line 85
    :cond_4
    invoke-virtual {v0}, Landroidx/media3/decoder/a;->j()Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_5

    .line 91
    iput-boolean v5, p0, Landroidx/media3/exoplayer/video/b;->p0:Z

    .line 93
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 95
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    invoke-interface {v2, v0}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 101
    iput-object v4, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 103
    return v1

    .line 104
    :cond_5
    iget-boolean v2, p0, Landroidx/media3/exoplayer/video/b;->Z:Z

    .line 106
    if-eqz v2, :cond_6

    .line 108
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 110
    iget-wide v6, v0, Landroidx/media3/decoder/DecoderInputBuffer;->f:J

    .line 112
    iget-object v3, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 114
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    invoke-virtual {v2, v6, v7, v3}, Landroidx/media3/common/util/b1;->a(JLjava/lang/Object;)V

    .line 120
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/b;->Z:Z

    .line 122
    :cond_6
    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->r()V

    .line 125
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 127
    iput-object v1, v0, Landroidx/media3/decoder/DecoderInputBuffer;->b:Landroidx/media3/common/m0;

    .line 129
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-interface {v1, v0}, Landroidx/media3/decoder/d;->b(Ljava/lang/Object;)V

    .line 137
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 139
    add-int/2addr v0, v5

    .line 140
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 142
    iput-boolean v5, p0, Landroidx/media3/exoplayer/video/b;->M:Z

    .line 144
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 146
    iget v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 148
    add-int/2addr v1, v5

    .line 149
    iput v1, v0, Landroidx/media3/exoplayer/e;->c:I

    .line 151
    iput-object v4, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 153
    return v5

    .line 154
    :cond_7
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/video/b;->L0(Landroidx/media3/exoplayer/s3;)V

    .line 157
    return v5

    .line 158
    :cond_8
    :goto_0
    return v1
.end method


# virtual methods
.method protected E0(J)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/b;->t0(J)I

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    return p1

    .line 9
    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 11
    iget v0, p2, Landroidx/media3/exoplayer/e;->j:I

    .line 13
    const/4 v1, 0x1

    .line 14
    add-int/2addr v0, v1

    .line 15
    iput v0, p2, Landroidx/media3/exoplayer/e;->j:I

    .line 17
    iget p2, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 19
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/video/b;->f1(II)V

    .line 22
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->z0()V

    .line 25
    return v1
.end method

.method public F()V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 8
    :cond_0
    return-void
.end method

.method protected L0(Landroidx/media3/exoplayer/s3;)V
    .locals 7
    .annotation build Landroidx/annotation/i;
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
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/b;->Z:Z

    .line 4
    iget-object v4, p1, Landroidx/media3/exoplayer/s3;->b:Landroidx/media3/common/m0;

    .line 6
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    iget-object p1, p1, Landroidx/media3/exoplayer/s3;->a:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 11
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/b;->Z0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 14
    iget-object v3, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 16
    iput-object v4, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 20
    if-nez p1, :cond_0

    .line 22
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->F0()V

    .line 25
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->q(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->I:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 39
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->H:Landroidx/media3/exoplayer/drm/DrmSession;

    .line 41
    if-eq v1, v2, :cond_1

    .line 43
    new-instance v1, Landroidx/media3/exoplayer/f;

    .line 45
    invoke-interface {p1}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    const/4 v5, 0x0

    .line 53
    const/16 v6, 0x80

    .line 55
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-interface {p1}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-virtual {p0, p1, v3, v4}, Landroidx/media3/exoplayer/video/b;->u0(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;

    .line 69
    move-result-object v1

    .line 70
    :goto_0
    iget p1, v1, Landroidx/media3/exoplayer/f;->d:I

    .line 72
    if-nez p1, :cond_3

    .line 74
    iget-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->M:Z

    .line 76
    if-eqz p1, :cond_2

    .line 78
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->S0()V

    .line 84
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->F0()V

    .line 87
    :cond_3
    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 89
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 91
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->q(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/f;)V

    .line 97
    return-void
.end method

.method protected P0(J)V
    .locals 0
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    iget p1, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 3
    add-int/lit8 p1, p1, -0x1

    .line 5
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 7
    return-void
.end method

.method protected Q0(Landroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected S0()V
    .locals 4
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 9
    iput-boolean v1, p0, Landroidx/media3/exoplayer/video/b;->M:Z

    .line 11
    iput v1, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 19
    iget v3, v2, Landroidx/media3/exoplayer/e;->b:I

    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 23
    iput v3, v2, Landroidx/media3/exoplayer/e;->b:I

    .line 25
    invoke-interface {v1}, Landroidx/media3/decoder/d;->release()V

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 32
    invoke-interface {v2}, Landroidx/media3/decoder/d;->getName()Ljava/lang/String;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/video/r0$a;->m(Ljava/lang/String;)V

    .line 39
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 41
    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/b;->V0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 44
    return-void
.end method

.method protected T0(Landroidx/media3/decoder/i;JLandroidx/media3/common/m0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->G:Landroidx/media3/exoplayer/video/u;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->V()Landroidx/media3/common/util/k;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 12
    move-result-wide v3

    .line 13
    const/4 v6, 0x0

    .line 14
    move-wide v1, p2

    .line 15
    move-object v5, p4

    .line 16
    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/video/u;->j(JJLandroidx/media3/common/m0;Landroid/media/MediaFormat;)V

    .line 19
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    move-result-wide p2

    .line 23
    invoke-static {p2, p3}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 26
    move-result-wide p2

    .line 27
    iput-wide p2, p0, Landroidx/media3/exoplayer/video/b;->z2:J

    .line 29
    iget p2, p1, Landroidx/media3/decoder/i;->f:I

    .line 31
    const/4 p3, 0x0

    .line 32
    const/4 p4, 0x1

    .line 33
    if-ne p2, p4, :cond_1

    .line 35
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->E:Landroid/view/Surface;

    .line 37
    if-eqz v0, :cond_1

    .line 39
    move v0, p4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v0, p3

    .line 42
    :goto_0
    if-nez p2, :cond_2

    .line 44
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->F:Landroidx/media3/exoplayer/video/t;

    .line 46
    if-eqz p2, :cond_2

    .line 48
    move p2, p4

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move p2, p3

    .line 51
    :goto_1
    if-nez p2, :cond_3

    .line 53
    if-nez v0, :cond_3

    .line 55
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/b;->x0(Landroidx/media3/decoder/i;)V

    .line 58
    return-void

    .line 59
    :cond_3
    iget v0, p1, Landroidx/media3/decoder/i;->h:I

    .line 61
    iget v1, p1, Landroidx/media3/decoder/i;->i:I

    .line 63
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/video/b;->I0(II)V

    .line 66
    if-eqz p2, :cond_4

    .line 68
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->F:Landroidx/media3/exoplayer/video/t;

    .line 70
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-interface {p2, p1}, Landroidx/media3/exoplayer/video/t;->a(Landroidx/media3/decoder/i;)V

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->E:Landroid/view/Surface;

    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/video/b;->U0(Landroidx/media3/decoder/i;Landroid/view/Surface;)V

    .line 85
    :goto_2
    iput p3, p0, Landroidx/media3/exoplayer/video/b;->x2:I

    .line 87
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 89
    iget p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 91
    add-int/2addr p2, p4

    .line 92
    iput p2, p1, Landroidx/media3/exoplayer/e;->e:I

    .line 94
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->H0()V

    .line 97
    return-void
.end method

.method protected abstract U0(Landroidx/media3/decoder/i;Landroid/view/Surface;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation
.end method

.method protected abstract W0(I)V
.end method

.method protected final Y0(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroid/view/Surface;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Landroid/view/Surface;

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->E:Landroid/view/Surface;

    .line 11
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->F:Landroidx/media3/exoplayer/video/t;

    .line 13
    const/4 v0, 0x1

    .line 14
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v0, p1, Landroidx/media3/exoplayer/video/t;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->E:Landroid/view/Surface;

    .line 23
    move-object v0, p1

    .line 24
    check-cast v0, Landroidx/media3/exoplayer/video/t;

    .line 26
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->F:Landroidx/media3/exoplayer/video/t;

    .line 28
    const/4 v0, 0x0

    .line 29
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->E:Landroid/view/Surface;

    .line 34
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->F:Landroidx/media3/exoplayer/video/t;

    .line 36
    const/4 p1, -0x1

    .line 37
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 39
    move-object p1, v1

    .line 40
    :goto_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->D:Ljava/lang/Object;

    .line 42
    if-eq v0, p1, :cond_4

    .line 44
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->D:Ljava/lang/Object;

    .line 46
    if-eqz p1, :cond_3

    .line 48
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 50
    if-eqz p1, :cond_2

    .line 52
    iget p1, p0, Landroidx/media3/exoplayer/video/b;->C:I

    .line 54
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/video/b;->W0(I)V

    .line 57
    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->M0()V

    .line 60
    return-void

    .line 61
    :cond_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->N0()V

    .line 64
    return-void

    .line 65
    :cond_4
    if-eqz p1, :cond_5

    .line 67
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->O0()V

    .line 70
    :cond_5
    return-void
.end method

.method protected a1(JJ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/b;->C0(J)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/b;->p1:Z

    .line 3
    return v0
.end method

.method protected b1(JJ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/b;->B0(J)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method protected d1(JJ)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/video/b;->B0(J)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const-wide/32 p1, 0x186a0

    .line 10
    cmp-long p1, p3, p1

    .line 12
    if-lez p1, :cond_0

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method protected e1(Landroidx/media3/decoder/i;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 3
    iget v1, v0, Landroidx/media3/exoplayer/e;->f:I

    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 7
    iput v1, v0, Landroidx/media3/exoplayer/e;->f:I

    .line 9
    invoke-virtual {p1}, Landroidx/media3/decoder/i;->p()V

    .line 12
    return-void
.end method

.method public f(JJ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/b;->p1:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_3

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 8
    if-nez v0, :cond_2

    .line 10
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->X()Landroidx/media3/exoplayer/s3;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->w:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 16
    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->f()V

    .line 19
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->w:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/b;->r0(Landroidx/media3/exoplayer/s3;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    .line 25
    move-result v1

    .line 26
    const/4 v2, -0x5

    .line 27
    if-ne v1, v2, :cond_1

    .line 29
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/video/b;->L0(Landroidx/media3/exoplayer/s3;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, -0x4

    .line 34
    if-ne v1, p1, :cond_5

    .line 36
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->w:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 38
    invoke-virtual {p1}, Landroidx/media3/decoder/a;->j()Z

    .line 41
    move-result p1

    .line 42
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 45
    const/4 p1, 0x1

    .line 46
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->p0:Z

    .line 48
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->p1:Z

    .line 50
    return-void

    .line 51
    :cond_2
    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->F0()V

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 56
    if-eqz v0, :cond_5

    .line 58
    :try_start_0
    const-string v0, "drainAndFeed"

    .line 60
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 63
    :goto_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/b;->w0(JJ)Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :goto_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->y0()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_4

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_0
    .catch Landroidx/media3/decoder/DecoderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 82
    monitor-enter p1

    .line 83
    monitor-exit p1

    .line 84
    return-void

    .line 85
    :catch_0
    move-exception p1

    .line 86
    const-string p2, "DecoderVideoRenderer"

    .line 88
    const-string p3, "Video codec error"

    .line 90
    invoke-static {p2, p3, p1}, Landroidx/media3/common/util/c0;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 93
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 95
    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/video/r0$a;->t(Ljava/lang/Exception;)V

    .line 98
    iget-object p2, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 100
    const/16 p3, 0xfa3

    .line 102
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/b;->T(Ljava/lang/Throwable;Landroidx/media3/common/m0;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 105
    move-result-object p1

    .line 106
    throw p1

    .line 107
    :cond_5
    :goto_3
    return-void
.end method

.method protected f1(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 3
    iget v1, v0, Landroidx/media3/exoplayer/e;->h:I

    .line 5
    add-int/2addr v1, p1

    .line 6
    iput v1, v0, Landroidx/media3/exoplayer/e;->h:I

    .line 8
    add-int/2addr p1, p2

    .line 9
    iget p2, v0, Landroidx/media3/exoplayer/e;->g:I

    .line 11
    add-int/2addr p2, p1

    .line 12
    iput p2, v0, Landroidx/media3/exoplayer/e;->g:I

    .line 14
    iget p2, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 16
    add-int/2addr p2, p1

    .line 17
    iput p2, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 19
    iget p2, p0, Landroidx/media3/exoplayer/video/b;->x2:I

    .line 21
    add-int/2addr p2, p1

    .line 22
    iput p2, p0, Landroidx/media3/exoplayer/video/b;->x2:I

    .line 24
    iget p1, v0, Landroidx/media3/exoplayer/e;->i:I

    .line 26
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 29
    move-result p1

    .line 30
    iput p1, v0, Landroidx/media3/exoplayer/e;->i:I

    .line 32
    iget p1, p0, Landroidx/media3/exoplayer/video/b;->t:I

    .line 34
    if-lez p1, :cond_0

    .line 36
    iget p2, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 38
    if-lt p2, p1, :cond_0

    .line 40
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->G0()V

    .line 43
    :cond_0
    return-void
.end method

.method protected g0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 4
    iput-object v0, p0, Landroidx/media3/exoplayer/video/b;->Q1:Landroidx/media3/common/b5;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/video/b;->D0(I)V

    .line 10
    :try_start_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/b;->Z0(Landroidx/media3/exoplayer/drm/DrmSession;)V

    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->S0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 20
    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/video/r0$a;->n(Landroidx/media3/exoplayer/e;)V

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 27
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 29
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/video/r0$a;->n(Landroidx/media3/exoplayer/e;)V

    .line 32
    throw v0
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
    new-instance p1, Landroidx/media3/exoplayer/e;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/video/b;->A2:Landroidx/media3/exoplayer/e;

    .line 8
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->u:Landroidx/media3/exoplayer/video/r0$a;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/r0$a;->p(Landroidx/media3/exoplayer/e;)V

    .line 13
    iput p2, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 15
    return-void
.end method

.method public isReady()Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->x:Landroidx/media3/common/m0;

    .line 3
    const/4 v1, 0x1

    .line 4
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->f0()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 19
    if-eqz v0, :cond_2

    .line 21
    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/video/b;->Q:I

    .line 23
    const/4 v4, 0x3

    .line 24
    if-eq v0, v4, :cond_1

    .line 26
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->A0()Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_2

    .line 32
    :cond_1
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 34
    return v1

    .line 35
    :cond_2
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 37
    cmp-long v0, v4, v2

    .line 39
    const/4 v4, 0x0

    .line 40
    if-nez v0, :cond_3

    .line 42
    return v4

    .line 43
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 46
    move-result-wide v5

    .line 47
    iget-wide v7, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 49
    cmp-long v0, v5, v7

    .line 51
    if-gez v0, :cond_4

    .line 53
    return v1

    .line 54
    :cond_4
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 56
    return v4
.end method

.method protected j0(JZZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->p0:Z

    .line 4
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/b;->p1:Z

    .line 6
    const/4 p2, 0x1

    .line 7
    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/video/b;->D0(I)V

    .line 10
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->X:J

    .line 17
    iput p1, p0, Landroidx/media3/exoplayer/video/b;->x2:I

    .line 19
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 21
    if-eqz p1, :cond_0

    .line 23
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->z0()V

    .line 26
    :cond_0
    if-eqz p3, :cond_1

    .line 28
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->X0()V

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 34
    :goto_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 36
    invoke-virtual {p1}, Landroidx/media3/common/util/b1;->l()I

    .line 39
    move-result p1

    .line 40
    if-lez p1, :cond_2

    .line 42
    iput-boolean p2, p0, Landroidx/media3/exoplayer/video/b;->Z:Z

    .line 44
    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/video/b;->v:Landroidx/media3/common/util/b1;

    .line 46
    invoke-virtual {p1}, Landroidx/media3/common/util/b1;->c()V

    .line 49
    return-void
.end method

.method protected n0()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->w2:I

    .line 4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 7
    move-result-wide v0

    .line 8
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->p2:J

    .line 10
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->z2:J

    .line 20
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
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 4
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/video/b;->Y0(Ljava/lang/Object;)V

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x7

    .line 9
    if-ne p1, v0, :cond_1

    .line 11
    check-cast p2, Landroidx/media3/exoplayer/video/u;

    .line 13
    iput-object p2, p0, Landroidx/media3/exoplayer/video/b;->G:Landroidx/media3/exoplayer/video/u;

    .line 15
    :cond_1
    return-void
.end method

.method protected o0()V
    .locals 2

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/b;->Y:J

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->G0()V

    .line 11
    return-void
.end method

.method protected p0([Landroidx/media3/common/m0;JJLandroidx/media3/exoplayer/source/s0$b;)V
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

.method protected u0(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/exoplayer/f;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/f;

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x1

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/f;-><init>(Ljava/lang/String;Landroidx/media3/common/m0;Landroidx/media3/common/m0;II)V

    .line 11
    return-object v0
.end method

.method protected abstract v0(Landroidx/media3/common/m0;Landroidx/media3/decoder/b;)Landroidx/media3/decoder/d;
    .param p2    # Landroidx/media3/decoder/b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            "Landroidx/media3/decoder/b;",
            ")",
            "Landroidx/media3/decoder/d<",
            "Landroidx/media3/decoder/DecoderInputBuffer;",
            "+",
            "Landroidx/media3/decoder/i;",
            "+",
            "Landroidx/media3/decoder/DecoderException;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/decoder/DecoderException;
        }
    .end annotation
.end method

.method protected x0(Landroidx/media3/decoder/i;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/video/b;->f1(II)V

    .line 6
    invoke-virtual {p1}, Landroidx/media3/decoder/i;->p()V

    .line 9
    return-void
.end method

.method protected z0()V
    .locals 4
    .annotation build Landroidx/annotation/i;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/media3/exoplayer/video/b;->y2:I

    .line 4
    iget v1, p0, Landroidx/media3/exoplayer/video/b;->L:I

    .line 6
    if-eqz v1, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/b;->S0()V

    .line 11
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/b;->F0()V

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->A:Landroidx/media3/decoder/DecoderInputBuffer;

    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 20
    if-eqz v2, :cond_1

    .line 22
    invoke-virtual {v2}, Landroidx/media3/decoder/i;->p()V

    .line 25
    iput-object v1, p0, Landroidx/media3/exoplayer/video/b;->B:Landroidx/media3/decoder/i;

    .line 27
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/video/b;->z:Landroidx/media3/decoder/d;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-interface {v1}, Landroidx/media3/decoder/d;->flush()V

    .line 35
    invoke-virtual {p0}, Landroidx/media3/exoplayer/b;->Z()J

    .line 38
    move-result-wide v2

    .line 39
    invoke-interface {v1, v2, v3}, Landroidx/media3/decoder/d;->c(J)V

    .line 42
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/b;->M:Z

    .line 44
    return-void
.end method
