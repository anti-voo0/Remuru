.class final Landroidx/media3/exoplayer/audio/f1;
.super Ljava/lang/Object;
.source "AudioTrackPositionTracker.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/f1$a;
    }
.end annotation


# static fields
.field private static final C:J = 0x989680L

.field private static final D:J = 0xf4240L

.field private static final E:I = 0xa

.field private static final F:J = 0x5L

.field private static final G:J = 0xc8L

.field private static final H:I = 0xa

.field private static final I:I = 0x7530

.field private static final J:I = 0x7a120


# instance fields
.field private A:Z

.field private B:J

.field private final a:Landroidx/media3/exoplayer/audio/f1$a;

.field private final b:Landroidx/media3/common/util/k;

.field private final c:[J

.field private final d:Landroid/media/AudioTrack;

.field private final e:I

.field private final f:J

.field private final g:Z

.field private h:Landroidx/media3/exoplayer/audio/g0;

.field private i:F

.field private j:J

.field private k:J

.field private l:J

.field private m:Ljava/lang/reflect/Method;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:J

.field private o:J

.field private p:J

.field private q:J

.field private r:J

.field private s:I

.field private t:I

.field private u:J

.field private v:J

.field private w:J

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/audio/f1$a;Landroidx/media3/common/util/k;Landroid/media/AudioTrack;III)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/f1;->a:Landroidx/media3/exoplayer/audio/f1$a;

    .line 9
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 11
    iput-object p3, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 13
    :try_start_0
    const-class p2, Landroid/media/AudioTrack;

    .line 15
    const-string v0, "getLatency"

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p2, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/f1;->m:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    :catch_0
    const/16 p2, 0xa

    .line 26
    new-array p2, p2, [J

    .line 28
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/f1;->c:[J

    .line 30
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->z:J

    .line 37
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->y:J

    .line 39
    new-instance p2, Landroidx/media3/exoplayer/audio/g0;

    .line 41
    invoke-direct {p2, p3, p1}, Landroidx/media3/exoplayer/audio/g0;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/f1$a;)V

    .line 44
    iput-object p2, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 46
    invoke-virtual {p3}, Landroid/media/AudioTrack;->getSampleRate()I

    .line 49
    move-result p1

    .line 50
    iput p1, p0, Landroidx/media3/exoplayer/audio/f1;->e:I

    .line 52
    invoke-static {p4}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 55
    move-result p2

    .line 56
    iput-boolean p2, p0, Landroidx/media3/exoplayer/audio/f1;->g:Z

    .line 58
    if-eqz p2, :cond_0

    .line 60
    div-int/2addr p6, p5

    .line 61
    int-to-long p2, p6

    .line 62
    invoke-static {p2, p3, p1}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 65
    move-result-wide p1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move-wide p1, v0

    .line 68
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->f:J

    .line 70
    const-wide/16 p1, 0x0

    .line 72
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 74
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->r:J

    .line 76
    const/4 p3, 0x0

    .line 77
    iput-boolean p3, p0, Landroidx/media3/exoplayer/audio/f1;->A:Z

    .line 79
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->B:J

    .line 81
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 83
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 85
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->o:J

    .line 87
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 89
    const/high16 p1, 0x3f800000    # 1.0f

    .line 91
    iput p1, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 93
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->j:J

    .line 95
    return-void
.end method

.method private c()J
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->f()J

    .line 15
    move-result-wide v0

    .line 16
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->x:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    .line 21
    move-result-wide v0

    .line 22
    return-wide v0

    .line 23
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 25
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 28
    move-result-wide v0

    .line 29
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->p:J

    .line 31
    sub-long v2, v0, v2

    .line 33
    const-wide/16 v4, 0x5

    .line 35
    cmp-long v2, v2, v4

    .line 37
    if-ltz v2, :cond_1

    .line 39
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/audio/f1;->r(J)V

    .line 42
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->p:J

    .line 44
    :cond_1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 46
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->B:J

    .line 48
    add-long/2addr v0, v2

    .line 49
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->r:J

    .line 51
    const/16 v4, 0x20

    .line 53
    shl-long/2addr v2, v4

    .line 54
    add-long/2addr v0, v2

    .line 55
    return-wide v0
.end method

.method private d(J)J
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->t:I

    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 12
    cmp-long p1, p1, v1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->f()J

    .line 19
    move-result-wide p1

    .line 20
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->e:I

    .line 22
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 25
    move-result-wide p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->e()J

    .line 30
    move-result-wide p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/f1;->k:J

    .line 34
    add-long/2addr p1, v3

    .line 35
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 37
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 40
    move-result-wide p1

    .line 41
    :goto_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 43
    sub-long/2addr p1, v3

    .line 44
    const-wide/16 v3, 0x0

    .line 46
    invoke-static {v3, v4, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 49
    move-result-wide p1

    .line 50
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 52
    cmp-long v0, v3, v1

    .line 54
    if-eqz v0, :cond_2

    .line 56
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->x:J

    .line 58
    iget v2, p0, Landroidx/media3/exoplayer/audio/f1;->e:I

    .line 60
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 63
    move-result-wide v0

    .line 64
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 67
    move-result-wide p1

    .line 68
    :cond_2
    return-wide p1
.end method

.method private e()J
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->c()J

    .line 4
    move-result-wide v0

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/audio/f1;->e:I

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private f()J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->w:J

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 18
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 21
    move-result-wide v0

    .line 22
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 25
    move-result-wide v0

    .line 26
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 28
    sub-long/2addr v0, v2

    .line 29
    iget v2, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 31
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 34
    move-result-wide v0

    .line 35
    iget v2, p0, Landroidx/media3/exoplayer/audio/f1;->e:I

    .line 37
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->R(JI)J

    .line 40
    move-result-wide v0

    .line 41
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->w:J

    .line 43
    add-long/2addr v2, v0

    .line 44
    return-wide v2
.end method

.method private j()V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 3
    invoke-interface {v0}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x3e8

    .line 9
    div-long v5, v0, v2

    .line 11
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->l:J

    .line 13
    sub-long v0, v5, v0

    .line 15
    const-wide/16 v2, 0x7530

    .line 17
    cmp-long v0, v0, v2

    .line 19
    if-ltz v0, :cond_2

    .line 21
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->e()J

    .line 24
    move-result-wide v0

    .line 25
    const-wide/16 v2, 0x0

    .line 27
    cmp-long v4, v0, v2

    .line 29
    if-nez v4, :cond_0

    .line 31
    return-void

    .line 32
    :cond_0
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/f1;->c:[J

    .line 34
    iget v7, p0, Landroidx/media3/exoplayer/audio/f1;->s:I

    .line 36
    iget v8, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 38
    invoke-static {v0, v1, v8}, Landroidx/media3/common/util/r1;->M0(JF)J

    .line 41
    move-result-wide v0

    .line 42
    sub-long/2addr v0, v5

    .line 43
    aput-wide v0, v4, v7

    .line 45
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->s:I

    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 49
    const/16 v1, 0xa

    .line 51
    rem-int/2addr v0, v1

    .line 52
    iput v0, p0, Landroidx/media3/exoplayer/audio/f1;->s:I

    .line 54
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->t:I

    .line 56
    if-ge v0, v1, :cond_1

    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 60
    iput v0, p0, Landroidx/media3/exoplayer/audio/f1;->t:I

    .line 62
    :cond_1
    iput-wide v5, p0, Landroidx/media3/exoplayer/audio/f1;->l:J

    .line 64
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->k:J

    .line 66
    const/4 v0, 0x0

    .line 67
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/audio/f1;->t:I

    .line 69
    if-ge v0, v1, :cond_2

    .line 71
    iget-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->k:J

    .line 73
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/f1;->c:[J

    .line 75
    aget-wide v7, v4, v0

    .line 77
    int-to-long v9, v1

    .line 78
    div-long/2addr v7, v9

    .line 79
    add-long/2addr v7, v2

    .line 80
    iput-wide v7, p0, Landroidx/media3/exoplayer/audio/f1;->k:J

    .line 82
    add-int/lit8 v0, v0, 0x1

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-direct {p0, v5, v6}, Landroidx/media3/exoplayer/audio/f1;->l(J)Z

    .line 88
    move-result v10

    .line 89
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 91
    iget v7, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 93
    invoke-direct {p0, v5, v6}, Landroidx/media3/exoplayer/audio/f1;->d(J)J

    .line 96
    move-result-wide v8

    .line 97
    invoke-virtual/range {v4 .. v10}, Landroidx/media3/exoplayer/audio/g0;->i(JFJZ)V

    .line 100
    return-void
.end method

.method private k(J)V
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->j:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v4, v0, v2

    .line 10
    if-eqz v4, :cond_1

    .line 12
    cmp-long v4, p1, v0

    .line 14
    if-gez v4, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sub-long/2addr p1, v0

    .line 18
    iget v0, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 20
    invoke-static {p1, p2, v0}, Landroidx/media3/common/util/r1;->M0(JF)J

    .line 23
    move-result-wide p1

    .line 24
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 26
    invoke-interface {v0}, Landroidx/media3/common/util/k;->currentTimeMillis()J

    .line 29
    move-result-wide v0

    .line 30
    invoke-static {p1, p2}, Landroidx/media3/common/util/r1;->Q2(J)J

    .line 33
    move-result-wide p1

    .line 34
    sub-long/2addr v0, p1

    .line 35
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->j:J

    .line 37
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/f1;->a:Landroidx/media3/exoplayer/audio/f1$a;

    .line 39
    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/audio/f1$a;->a(J)V

    .line 42
    :cond_1
    :goto_0
    return-void
.end method

.method private l(J)Z
    .locals 10

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/audio/f1;->g:Z

    .line 5
    if-eqz v2, :cond_1

    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/f1;->m:Ljava/lang/reflect/Method;

    .line 9
    if-eqz v2, :cond_1

    .line 11
    iget-wide v3, p0, Landroidx/media3/exoplayer/audio/f1;->o:J

    .line 13
    sub-long v3, p1, v3

    .line 15
    const-wide/32 v5, 0x7a120

    .line 18
    cmp-long v3, v3, v5

    .line 20
    if-ltz v3, :cond_1

    .line 22
    const/4 v3, 0x0

    .line 23
    :try_start_0
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-virtual {v2, v4, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/Integer;

    .line 34
    invoke-static {v2}, Landroidx/media3/common/util/r1;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v2

    .line 41
    int-to-long v4, v2

    .line 42
    const-wide/16 v6, 0x3e8

    .line 44
    mul-long/2addr v4, v6

    .line 45
    iget-wide v6, p0, Landroidx/media3/exoplayer/audio/f1;->f:J

    .line 47
    sub-long/2addr v4, v6

    .line 48
    iput-wide v4, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 50
    const-wide/16 v6, 0x0

    .line 52
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 55
    move-result-wide v4

    .line 56
    iput-wide v4, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 58
    const-wide/32 v8, 0x989680

    .line 61
    cmp-long v2, v4, v8

    .line 63
    if-lez v2, :cond_0

    .line 65
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/f1;->a:Landroidx/media3/exoplayer/audio/f1$a;

    .line 67
    invoke-interface {v2, v4, v5}, Landroidx/media3/exoplayer/audio/f1$a;->d(J)V

    .line 70
    iput-wide v6, p0, Landroidx/media3/exoplayer/audio/f1;->n:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    goto :goto_0

    .line 73
    :catch_0
    iput-object v3, p0, Landroidx/media3/exoplayer/audio/f1;->m:Ljava/lang/reflect/Method;

    .line 75
    :cond_0
    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->o:J

    .line 77
    :cond_1
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 79
    cmp-long p1, v0, p1

    .line 81
    if-eqz p1, :cond_2

    .line 83
    const/4 p1, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 p1, 0x0

    .line 86
    :goto_1
    return p1
.end method

.method private o()V
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->k:J

    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, p0, Landroidx/media3/exoplayer/audio/f1;->t:I

    .line 8
    iput v2, p0, Landroidx/media3/exoplayer/audio/f1;->s:I

    .line 10
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->l:J

    .line 12
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->y:J

    .line 19
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->z:J

    .line 21
    return-void
.end method

.method private r(J)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    .line 17
    move-result v0

    .line 18
    int-to-long v2, v0

    .line 19
    const-wide v4, 0xffffffffL

    .line 24
    and-long/2addr v2, v4

    .line 25
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    const/16 v4, 0x1d

    .line 29
    if-gt v0, v4, :cond_3

    .line 31
    const-wide/16 v4, 0x0

    .line 33
    cmp-long v0, v2, v4

    .line 35
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    if-nez v0, :cond_2

    .line 42
    iget-wide v8, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 44
    cmp-long v0, v8, v4

    .line 46
    if-lez v0, :cond_2

    .line 48
    const/4 v0, 0x3

    .line 49
    if-ne v1, v0, :cond_2

    .line 51
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 53
    cmp-long v0, v0, v6

    .line 55
    if-nez v0, :cond_1

    .line 57
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 59
    :cond_1
    :goto_0
    return-void

    .line 60
    :cond_2
    iput-wide v6, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 62
    :cond_3
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 64
    cmp-long v0, p1, v2

    .line 66
    if-lez v0, :cond_5

    .line 68
    iget-boolean v0, p0, Landroidx/media3/exoplayer/audio/f1;->A:Z

    .line 70
    if-eqz v0, :cond_4

    .line 72
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->B:J

    .line 74
    add-long/2addr v0, p1

    .line 75
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->B:J

    .line 77
    const/4 p1, 0x0

    .line 78
    iput-boolean p1, p0, Landroidx/media3/exoplayer/audio/f1;->A:Z

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    iget-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->r:J

    .line 83
    const-wide/16 v0, 0x1

    .line 85
    add-long/2addr p1, v0

    .line 86
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->r:J

    .line 88
    :cond_5
    :goto_1
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 90
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/audio/f1;->A:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0;->d()V

    .line 9
    return-void
.end method

.method public b()J
    .locals 15

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x3

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->j()V

    .line 16
    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 18
    invoke-interface {v1}, Landroidx/media3/common/util/k;->nanoTime()J

    .line 21
    move-result-wide v3

    .line 22
    const-wide/16 v5, 0x3e8

    .line 24
    div-long/2addr v3, v5

    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 27
    invoke-virtual {v1}, Landroidx/media3/exoplayer/audio/g0;->f()Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    iget-object v5, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 35
    iget v6, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 37
    invoke-virtual {v5, v3, v4, v6}, Landroidx/media3/exoplayer/audio/g0;->e(JF)J

    .line 40
    move-result-wide v5

    .line 41
    :goto_0
    move-wide v7, v5

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-direct {p0, v3, v4}, Landroidx/media3/exoplayer/audio/f1;->d(J)J

    .line 46
    move-result-wide v5

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 51
    move-result v0

    .line 52
    if-ne v0, v2, :cond_5

    .line 54
    if-nez v1, :cond_2

    .line 56
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 58
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0;->h()Z

    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 64
    :cond_2
    invoke-direct {p0, v7, v8}, Landroidx/media3/exoplayer/audio/f1;->k(J)V

    .line 67
    :cond_3
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->z:J

    .line 69
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 74
    cmp-long v2, v0, v5

    .line 76
    if-eqz v2, :cond_4

    .line 78
    sub-long v0, v3, v0

    .line 80
    iget-wide v5, p0, Landroidx/media3/exoplayer/audio/f1;->y:J

    .line 82
    sub-long v5, v7, v5

    .line 84
    iget v2, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 86
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->F0(JF)J

    .line 89
    move-result-wide v0

    .line 90
    iget-wide v9, p0, Landroidx/media3/exoplayer/audio/f1;->y:J

    .line 92
    add-long/2addr v9, v0

    .line 93
    sub-long v11, v9, v7

    .line 95
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(J)J

    .line 98
    move-result-wide v11

    .line 99
    const-wide/16 v13, 0x0

    .line 101
    cmp-long v2, v5, v13

    .line 103
    if-eqz v2, :cond_4

    .line 105
    const-wide/32 v5, 0xf4240

    .line 108
    cmp-long v2, v11, v5

    .line 110
    if-gez v2, :cond_4

    .line 112
    const-wide/16 v5, 0xa

    .line 114
    mul-long/2addr v0, v5

    .line 115
    const-wide/16 v5, 0x64

    .line 117
    div-long/2addr v0, v5

    .line 118
    move-wide v5, v9

    .line 119
    sub-long v9, v5, v0

    .line 121
    add-long v11, v5, v0

    .line 123
    invoke-static/range {v7 .. v12}, Landroidx/media3/common/util/r1;->y(JJJ)J

    .line 126
    move-result-wide v7

    .line 127
    :cond_4
    iput-wide v3, p0, Landroidx/media3/exoplayer/audio/f1;->z:J

    .line 129
    iput-wide v7, p0, Landroidx/media3/exoplayer/audio/f1;->y:J

    .line 131
    return-wide v7

    .line 132
    :cond_5
    const/4 v1, 0x1

    .line 133
    if-ne v0, v1, :cond_6

    .line 135
    invoke-direct {p0, v7, v8}, Landroidx/media3/exoplayer/audio/f1;->k(J)V

    .line 138
    :cond_6
    return-wide v7
.end method

.method public g(J)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->c()J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->w:J

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 9
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 19
    iput-wide p1, p0, Landroidx/media3/exoplayer/audio/f1;->x:J

    .line 21
    return-void
.end method

.method public h()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x3

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public i(J)Z
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const-wide/16 v0, 0x0

    .line 14
    cmp-long p1, p1, v0

    .line 16
    if-lez p1, :cond_0

    .line 18
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 20
    invoke-interface {p1}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 23
    move-result-wide p1

    .line 24
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 26
    sub-long/2addr p1, v0

    .line 27
    const-wide/16 v0, 0xc8

    .line 29
    cmp-long p1, p1, v0

    .line 31
    if-ltz p1, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public m()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->o()V

    .line 4
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 6
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    cmp-long v0, v0, v2

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 17
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0;->j()V

    .line 20
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->c()J

    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->w:J

    .line 26
    return-void
.end method

.method public n()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->o()V

    .line 4
    new-instance v0, Landroidx/media3/exoplayer/audio/g0;

    .line 6
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/f1;->d:Landroid/media/AudioTrack;

    .line 8
    iget-object v2, p0, Landroidx/media3/exoplayer/audio/f1;->a:Landroidx/media3/exoplayer/audio/f1$a;

    .line 10
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/audio/g0;-><init>(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/f1$a;)V

    .line 13
    iput-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 15
    const-wide/16 v0, 0x0

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->q:J

    .line 19
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->r:J

    .line 21
    const/4 v2, 0x0

    .line 22
    iput-boolean v2, p0, Landroidx/media3/exoplayer/audio/f1;->A:Z

    .line 24
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->B:J

    .line 26
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 31
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 33
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->v:J

    .line 35
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->o:J

    .line 37
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->n:J

    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 41
    iput v0, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 43
    iput-wide v2, p0, Landroidx/media3/exoplayer/audio/f1;->j:J

    .line 45
    return-void
.end method

.method public p(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/audio/f1;->i:F

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/audio/g0;->j()V

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->o()V

    .line 11
    return-void
.end method

.method public q()V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->b:Landroidx/media3/common/util/k;

    .line 14
    invoke-interface {v0}, Landroidx/media3/common/util/k;->elapsedRealtime()J

    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->u:J

    .line 24
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/f1;->e()J

    .line 27
    move-result-wide v0

    .line 28
    iput-wide v0, p0, Landroidx/media3/exoplayer/audio/f1;->j:J

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/f1;->h:Landroidx/media3/exoplayer/audio/g0;

    .line 32
    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/g0;->j()V

    .line 35
    return-void
.end method
