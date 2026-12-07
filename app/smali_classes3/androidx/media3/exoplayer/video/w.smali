.class Landroidx/media3/exoplayer/video/w;
.super Ljava/lang/Object;
.source "VideoFrameReleaseEarlyTimeForecaster.java"


# static fields
.field private static final e:F = 0.2f


# instance fields
.field private a:J

.field private b:J

.field private c:D

.field private d:Landroid/util/Range;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Range<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(F)V
    .locals 6
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    cmpl-float v0, p1, v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    new-instance v0, Landroid/util/Range;

    .line 17
    const-wide/16 v1, 0x0

    .line 19
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 22
    move-result-object v1

    .line 23
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 25
    float-to-double v4, p1

    .line 26
    div-double/2addr v2, v4

    .line 27
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, v1, p1}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 34
    iput-object v0, p0, Landroidx/media3/exoplayer/video/w;->d:Landroid/util/Range;

    .line 36
    invoke-virtual {v0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Ljava/lang/Double;

    .line 42
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 45
    move-result-wide v0

    .line 46
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->c:D

    .line 48
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 53
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->a:J

    .line 55
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->b:J

    .line 57
    return-void
.end method

.method private a(JJ)D
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/w;->a:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v4, v0, v2

    .line 10
    if-eqz v4, :cond_0

    .line 12
    iget-wide v4, p0, Landroidx/media3/exoplayer/video/w;->b:J

    .line 14
    cmp-long v2, v4, v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    cmp-long v2, p1, v0

    .line 20
    if-eqz v2, :cond_0

    .line 22
    sub-long/2addr p3, v4

    .line 23
    long-to-double p3, p3

    .line 24
    sub-long/2addr p1, v0

    .line 25
    long-to-double p1, p1

    .line 26
    div-double/2addr p3, p1

    .line 27
    return-wide p3

    .line 28
    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/video/w;->d:Landroid/util/Range;

    .line 30
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ljava/lang/Double;

    .line 36
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 39
    move-result-wide p1

    .line 40
    return-wide p1
.end method

.method private f(D)V
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/w;->c:D

    .line 3
    const-wide v2, 0x3fe99999a0000000L    # 0.800000011920929

    .line 8
    mul-double/2addr v0, v2

    .line 9
    const-wide v2, 0x3fc99999a0000000L    # 0.20000000298023224

    .line 14
    mul-double/2addr p1, v2

    .line 15
    add-double/2addr p1, v0

    .line 16
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/w;->c:D

    .line 18
    return-void
.end method


# virtual methods
.method public b(JJ)V
    .locals 5

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v2, p1, v0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 12
    move v2, v4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v3

    .line 15
    :goto_0
    invoke-static {v2}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    cmp-long v0, p3, v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    move v3, v4

    .line 23
    :cond_1
    invoke-static {v3}, Lcom/google/common/base/j0;->d(Z)V

    .line 26
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/w;->a(JJ)D

    .line 29
    move-result-wide v0

    .line 30
    iget-object v2, p0, Landroidx/media3/exoplayer/video/w;->d:Landroid/util/Range;

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v2, v0}, Landroid/util/Range;->clamp(Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Ljava/lang/Double;

    .line 42
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 45
    move-result-wide v0

    .line 46
    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/video/w;->f(D)V

    .line 49
    iput-wide p1, p0, Landroidx/media3/exoplayer/video/w;->a:J

    .line 51
    iput-wide p3, p0, Landroidx/media3/exoplayer/video/w;->b:J

    .line 53
    return-void
.end method

.method public c(J)J
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/w;->a:J

    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v4, v0, v2

    .line 10
    if-nez v4, :cond_0

    .line 12
    return-wide v2

    .line 13
    :cond_0
    iget-wide v2, p0, Landroidx/media3/exoplayer/video/w;->b:J

    .line 15
    long-to-double v2, v2

    .line 16
    sub-long/2addr p1, v0

    .line 17
    long-to-double p1, p1

    .line 18
    iget-wide v0, p0, Landroidx/media3/exoplayer/video/w;->c:D

    .line 20
    mul-double/2addr p1, v0

    .line 21
    add-double/2addr p1, v2

    .line 22
    double-to-long p1, p1

    .line 23
    return-wide p1
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/video/w;->d:Landroid/util/Range;

    .line 3
    invoke-virtual {v0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Double;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->c:D

    .line 15
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 20
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->a:J

    .line 22
    iput-wide v0, p0, Landroidx/media3/exoplayer/video/w;->b:J

    .line 24
    return-void
.end method

.method public e(F)V
    .locals 6
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 12
    new-instance v0, Landroid/util/Range;

    .line 14
    const-wide/16 v1, 0x0

    .line 16
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 19
    move-result-object v1

    .line 20
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 22
    float-to-double v4, p1

    .line 23
    div-double/2addr v2, v4

    .line 24
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, v1, p1}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 31
    iput-object v0, p0, Landroidx/media3/exoplayer/video/w;->d:Landroid/util/Range;

    .line 33
    invoke-virtual {p0}, Landroidx/media3/exoplayer/video/w;->d()V

    .line 36
    return-void
.end method
