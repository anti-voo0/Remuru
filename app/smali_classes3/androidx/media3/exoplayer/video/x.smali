.class public final Landroidx/media3/exoplayer/video/x;
.super Ljava/lang/Object;
.source "VideoFrameReleaseHelper.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/x$c;,
        Landroidx/media3/exoplayer/video/x$b;,
        Landroidx/media3/exoplayer/video/x$e;,
        Landroidx/media3/exoplayer/video/x$d;
    }
.end annotation


# static fields
.field private static final A:J = 0x1312d00L

.field private static final B:J = 0x50L

.field private static final u:Ljava/lang/String;

.field private static final v:J = 0x12a05f200L

.field private static final w:F = 0.1f

.field private static final x:F = 1.0f

.field private static final y:I = 0x1e

.field public static final z:J = 0x1f4L
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/media3/exoplayer/video/j;

.field private final b:Landroid/content/Context;

.field private c:Z

.field private d:Landroidx/media3/exoplayer/video/x$c;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:Z

.field private f:Landroid/view/Surface;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:F

.field private h:F

.field private i:F

.field private j:F

.field private k:I

.field private l:J

.field private m:J

.field private n:J

.field private o:J

.field private p:J

.field private q:J

.field private r:J

.field private s:J

.field private t:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "VideoFrameReleaseHelper"

    sput-object v0, Landroidx/media3/exoplayer/video/x;->u:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/video/x;->b:Landroid/content/Context;

    .line 6
    new-instance p1, Landroidx/media3/exoplayer/video/j;

    .line 8
    invoke-direct {p1}, Landroidx/media3/exoplayer/video/j;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 13
    const/high16 p1, -0x40800000    # -1.0f

    .line 15
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->g:F

    .line 17
    const/high16 p1, 0x3f800000    # 1.0f

    .line 19
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->j:F

    .line 21
    const/4 p1, 0x0

    .line 22
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->k:I

    .line 24
    return-void
.end method

.method private static b(JJ)Z
    .locals 0

    .prologue
    .line 1
    sub-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(J)J

    .line 5
    move-result-wide p0

    .line 6
    const-wide/32 p2, 0x1312d00

    .line 9
    cmp-long p0, p0, p2

    .line 11
    if-gtz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method private c()V
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->k:I

    .line 13
    const/high16 v2, -0x80000000

    .line 15
    if-eq v1, v2, :cond_1

    .line 17
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->i:F

    .line 19
    const/4 v2, 0x0

    .line 20
    cmpl-float v1, v1, v2

    .line 22
    if-eqz v1, :cond_1

    .line 24
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iput v2, p0, Landroidx/media3/exoplayer/video/x;->i:F

    .line 33
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 35
    invoke-static {v0, v2}, Landroidx/media3/exoplayer/video/x$b;->a(Landroid/view/Surface;F)V

    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method private d(JJJ)J
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sub-long v1, p1, p3

    .line 5
    div-long v1, v1, p5

    .line 7
    mul-long v1, v1, p5

    .line 9
    add-long v1, v1, p3

    .line 11
    cmp-long v3, p1, v1

    .line 13
    if-gtz v3, :cond_0

    .line 15
    sub-long v3, v1, p5

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    add-long v3, v1, p5

    .line 20
    move-wide v15, v3

    .line 21
    move-wide v3, v1

    .line 22
    move-wide v1, v15

    .line 23
    :goto_0
    sub-long v5, v1, p1

    .line 25
    sub-long v7, p1, v3

    .line 27
    sub-long v9, v5, v7

    .line 29
    invoke-static {v9, v10}, Ljava/lang/Math;->abs(J)J

    .line 32
    move-result-wide v9

    .line 33
    const-wide/16 v11, 0x2

    .line 35
    div-long v11, p5, v11

    .line 37
    cmp-long v11, v9, v11

    .line 39
    if-gez v11, :cond_4

    .line 41
    const-wide/16 v11, 0x4

    .line 43
    div-long v11, p5, v11

    .line 45
    cmp-long v9, v9, v11

    .line 47
    const-wide/16 v13, 0x0

    .line 49
    if-gez v9, :cond_3

    .line 51
    iget-wide v9, v0, Landroidx/media3/exoplayer/video/x;->l:J

    .line 53
    cmp-long v13, v9, v13

    .line 55
    if-eqz v13, :cond_1

    .line 57
    iput-wide v9, v0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    cmp-long v9, v5, v7

    .line 62
    if-gez v9, :cond_2

    .line 64
    neg-long v11, v11

    .line 65
    :cond_2
    iput-wide v11, v0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    iput-wide v13, v0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    iget-wide v9, v0, Landroidx/media3/exoplayer/video/x;->l:J

    .line 73
    iput-wide v9, v0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 75
    :goto_1
    iget-wide v9, v0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 77
    add-long/2addr v5, v9

    .line 78
    cmp-long v5, v5, v7

    .line 80
    if-gez v5, :cond_5

    .line 82
    return-wide v1

    .line 83
    :cond_5
    return-wide v3
.end method

.method private l()V
    .locals 4

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->n:J

    .line 5
    const-wide/16 v2, -0x1

    .line 7
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/x;->r:J

    .line 9
    iput-wide v2, p0, Landroidx/media3/exoplayer/video/x;->o:J

    .line 11
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->l:J

    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 15
    return-void
.end method

.method private o()V
    .locals 5

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_7

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_3

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 14
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/j;->e()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 22
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/j;->b()F

    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget v0, p0, Landroidx/media3/exoplayer/video/x;->g:F

    .line 29
    :goto_0
    iget v2, p0, Landroidx/media3/exoplayer/video/x;->h:F

    .line 31
    cmpl-float v3, v0, v2

    .line 33
    if-nez v3, :cond_2

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    const/high16 v3, -0x40800000    # -1.0f

    .line 38
    cmpl-float v4, v0, v3

    .line 40
    if-eqz v4, :cond_5

    .line 42
    cmpl-float v2, v2, v3

    .line 44
    if-eqz v2, :cond_5

    .line 46
    iget-object v1, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 48
    invoke-virtual {v1}, Landroidx/media3/exoplayer/video/j;->e()Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_3

    .line 54
    iget-object v1, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 56
    invoke-virtual {v1}, Landroidx/media3/exoplayer/video/j;->d()J

    .line 59
    move-result-wide v1

    .line 60
    const-wide v3, 0x12a05f200L

    .line 65
    cmp-long v1, v1, v3

    .line 67
    if-ltz v1, :cond_3

    .line 69
    const v1, 0x3dcccccd    # 0.1f

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 75
    :goto_1
    iget v2, p0, Landroidx/media3/exoplayer/video/x;->h:F

    .line 77
    sub-float v2, v0, v2

    .line 79
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 82
    move-result v2

    .line 83
    cmpl-float v1, v2, v1

    .line 85
    if-ltz v1, :cond_4

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    return-void

    .line 89
    :cond_5
    if-eqz v4, :cond_6

    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget-object v2, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 94
    invoke-virtual {v2}, Landroidx/media3/exoplayer/video/j;->c()I

    .line 97
    move-result v2

    .line 98
    if-lt v2, v1, :cond_7

    .line 100
    :goto_2
    iput v0, p0, Landroidx/media3/exoplayer/video/x;->h:F

    .line 102
    const/4 v0, 0x0

    .line 103
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/x;->p(Z)V

    .line 106
    :cond_7
    :goto_3
    return-void
.end method

.method private p(Z)V
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1e

    .line 5
    if-lt v0, v1, :cond_3

    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 9
    if-eqz v0, :cond_3

    .line 11
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->k:I

    .line 13
    const/high16 v2, -0x80000000

    .line 15
    if-eq v1, v2, :cond_3

    .line 17
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/x;->e:Z

    .line 26
    if-eqz v0, :cond_1

    .line 28
    iget v0, p0, Landroidx/media3/exoplayer/video/x;->h:F

    .line 30
    const/high16 v1, -0x40800000    # -1.0f

    .line 32
    cmpl-float v1, v0, v1

    .line 34
    if-eqz v1, :cond_1

    .line 36
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->j:F

    .line 38
    mul-float/2addr v0, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_0
    if-nez p1, :cond_2

    .line 43
    iget p1, p0, Landroidx/media3/exoplayer/video/x;->i:F

    .line 45
    cmpl-float p1, p1, v0

    .line 47
    if-nez p1, :cond_2

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iput v0, p0, Landroidx/media3/exoplayer/video/x;->i:F

    .line 52
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 54
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/video/x$b;->a(Landroid/view/Surface;F)V

    .line 57
    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public a(JJ)J
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->r:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/j;->e()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 19
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/j;->a()J

    .line 22
    move-result-wide v0

    .line 23
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/x;->n:J

    .line 25
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/x;->r:J

    .line 27
    sub-long/2addr v2, v4

    .line 28
    mul-long/2addr v2, v0

    .line 29
    long-to-float v0, v2

    .line 30
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->j:F

    .line 32
    :goto_0
    div-float/2addr v0, v1

    .line 33
    float-to-long v0, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->t:J

    .line 37
    sub-long v0, p3, v0

    .line 39
    const-wide/16 v2, 0x3e8

    .line 41
    mul-long/2addr v0, v2

    .line 42
    long-to-float v0, v0

    .line 43
    iget v1, p0, Landroidx/media3/exoplayer/video/x;->j:F

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/x;->s:J

    .line 48
    add-long/2addr v2, v0

    .line 49
    invoke-static {p1, p2, v2, v3}, Landroidx/media3/exoplayer/video/x;->b(JJ)Z

    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_1

    .line 55
    move-wide v5, v2

    .line 56
    goto :goto_2

    .line 57
    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->l()V

    .line 60
    :cond_2
    move-wide v5, p1

    .line 61
    :goto_2
    iget-wide p1, p0, Landroidx/media3/exoplayer/video/x;->n:J

    .line 63
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/x;->o:J

    .line 65
    iput-wide v5, p0, Landroidx/media3/exoplayer/video/x;->p:J

    .line 67
    iput-wide p3, p0, Landroidx/media3/exoplayer/video/x;->q:J

    .line 69
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 71
    if-nez p1, :cond_3

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    iget-wide v7, p1, Landroidx/media3/exoplayer/video/x$c;->c:J

    .line 76
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 78
    iget-wide v9, p1, Landroidx/media3/exoplayer/video/x$c;->d:J

    .line 80
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 85
    cmp-long p3, v7, p1

    .line 87
    if-eqz p3, :cond_5

    .line 89
    cmp-long p1, v9, p1

    .line 91
    if-nez p1, :cond_4

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move-object v4, p0

    .line 95
    invoke-direct/range {v4 .. v10}, Landroidx/media3/exoplayer/video/x;->d(JJJ)J

    .line 98
    move-result-wide p1

    .line 99
    const-wide/16 p3, 0x50

    .line 101
    mul-long/2addr v9, p3

    .line 102
    const-wide/16 p3, 0x64

    .line 104
    div-long/2addr v9, p3

    .line 105
    sub-long/2addr p1, v9

    .line 106
    return-wide p1

    .line 107
    :cond_5
    :goto_3
    return-wide v5
.end method

.method public e(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->g:F

    .line 3
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 5
    invoke-virtual {p1}, Landroidx/media3/exoplayer/video/j;->g()V

    .line 8
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->o()V

    .line 11
    return-void
.end method

.method public f(J)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->o:J

    .line 3
    const-wide/16 v2, -0x1

    .line 5
    cmp-long v2, v0, v2

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->r:J

    .line 11
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->p:J

    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->s:J

    .line 15
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->q:J

    .line 17
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->t:J

    .line 19
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->m:J

    .line 21
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->l:J

    .line 23
    :cond_0
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/x;->n:J

    .line 25
    const-wide/16 v2, 0x1

    .line 27
    add-long/2addr v0, v2

    .line 28
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/x;->n:J

    .line 30
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->a:Landroidx/media3/exoplayer/video/j;

    .line 32
    const-wide/16 v1, 0x3e8

    .line 34
    mul-long/2addr p1, v1

    .line 35
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/video/j;->f(J)V

    .line 38
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->o()V

    .line 41
    return-void
.end method

.method public g(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->j:F

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/x;->p(Z)V

    .line 7
    return-void
.end method

.method public h()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->l()V

    .line 4
    return-void
.end method

.method public i()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/x;->e:Z

    .line 4
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->l()V

    .line 7
    iget-boolean v0, p0, Landroidx/media3/exoplayer/video/x;->c:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->b:Landroid/content/Context;

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/video/x$c;->a(Landroid/content/Context;)Landroidx/media3/exoplayer/video/x$c;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/x$c;->c()V

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/video/x;->p(Z)V

    .line 30
    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/video/x;->e:Z

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/x$c;->d()V

    .line 11
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->c()V

    .line 14
    return-void
.end method

.method public k(Landroid/view/Surface;)V
    .locals 1
    .param p1    # Landroid/view/Surface;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/x;->c()V

    .line 9
    iput-object p1, p0, Landroidx/media3/exoplayer/video/x;->f:Landroid/view/Surface;

    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/x;->p(Z)V

    .line 15
    return-void
.end method

.method public m(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/video/x;->k:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/media3/exoplayer/video/x;->k:I

    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/x;->p(Z)V

    .line 12
    return-void
.end method

.method public n(JJ)V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-wide p1, v0, Landroidx/media3/exoplayer/video/x$c;->c:J

    .line 8
    iget-object p1, p0, Landroidx/media3/exoplayer/video/x;->d:Landroidx/media3/exoplayer/video/x$c;

    .line 10
    iput-wide p3, p1, Landroidx/media3/exoplayer/video/x$c;->d:J

    .line 12
    return-void
.end method
