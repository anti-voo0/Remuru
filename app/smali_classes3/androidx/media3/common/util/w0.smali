.class public Landroidx/media3/common/util/w0;
.super Ljava/lang/Object;
.source "SpeedProviderUtil.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/w0$a;
    }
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

.method public static a(Landroidx/media3/common/audio/e0;J)J
    .locals 8

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    :goto_0
    cmp-long v4, v0, p1

    .line 7
    if-gez v4, :cond_1

    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    const-wide v4, 0x7fffffffffffffffL

    .line 17
    cmp-long v6, v4, v0

    .line 19
    if-lez v6, :cond_0

    .line 21
    const/4 v6, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v6, 0x0

    .line 24
    :goto_1
    invoke-static {v6}, Lcom/google/common/base/j0;->g0(Z)V

    .line 27
    invoke-static {v4, v5, p1, p2}, Ljava/lang/Math;->min(JJ)J

    .line 30
    move-result-wide v6

    .line 31
    sub-long/2addr v6, v0

    .line 32
    long-to-double v0, v6

    .line 33
    const/high16 v6, 0x3f800000    # 1.0f

    .line 35
    float-to-double v6, v6

    .line 36
    div-double/2addr v0, v6

    .line 37
    add-double/2addr v2, v0

    .line 38
    move-wide v0, v4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 43
    move-result-wide p0

    .line 44
    double-to-long p0, p0

    .line 45
    return-wide p0
.end method

.method public static b(Landroidx/media3/common/audio/e0;JI)J
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ltz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    if-lez p3, :cond_1

    .line 17
    move v1, v2

    .line 18
    :cond_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    invoke-static {p1, p2, p3}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    const-wide/16 p0, -0x1

    .line 29
    return-wide p0
.end method

.method public static c(Landroidx/media3/common/audio/e0;JI)F
    .locals 3

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ltz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 15
    if-lez p3, :cond_1

    .line 17
    move v1, v2

    .line 18
    :cond_1
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    invoke-static {p1, p2, p3}, Landroidx/media3/common/util/r1;->k2(JI)J

    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    const/high16 p0, 0x3f800000    # 1.0f

    .line 29
    return p0
.end method
