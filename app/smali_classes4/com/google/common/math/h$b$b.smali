.class final enum Lcom/google/common/math/h$b$b;
.super Lcom/google/common/math/h$b;
.source "LongMath.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/math/h$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method private g(JJJ)J
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "b",
            "m"
        }
    .end annotation

    .prologue
    .line 1
    sub-long v0, p5, p3

    .line 3
    cmp-long v0, p1, v0

    .line 5
    add-long/2addr p1, p3

    .line 6
    if-ltz v0, :cond_0

    .line 8
    sub-long/2addr p1, p5

    .line 9
    :cond_0
    return-wide p1
.end method

.method private h(JJ)J
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "a",
            "m"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 6
    move-result v1

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v1

    .line 11
    shl-long/2addr p1, v1

    .line 12
    invoke-static {p1, p2, p3, p4}, Lcom/google/common/primitives/y;->k(JJ)J

    .line 15
    move-result-wide p1

    .line 16
    sub-int/2addr v0, v1

    .line 17
    if-gtz v0, :cond_0

    .line 19
    return-wide p1
.end method


# virtual methods
.method b(JJJ)J
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "a",
            "b",
            "m"
        }
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v5, p5

    .line 3
    const/16 v0, 0x20

    .line 5
    ushr-long v1, p1, v0

    .line 7
    ushr-long v3, p3, v0

    .line 9
    const-wide v7, 0xffffffffL

    .line 14
    and-long v9, p1, v7

    .line 16
    and-long v7, p3, v7

    .line 18
    mul-long v11, v1, v3

    .line 20
    invoke-direct {p0, v11, v12, v5, v6}, Lcom/google/common/math/h$b$b;->h(JJ)J

    .line 23
    move-result-wide v11

    .line 24
    mul-long/2addr v1, v7

    .line 25
    add-long/2addr v1, v11

    .line 26
    const-wide/16 v11, 0x0

    .line 28
    cmp-long v0, v1, v11

    .line 30
    if-gez v0, :cond_0

    .line 32
    invoke-static {v1, v2, v5, v6}, Lcom/google/common/primitives/y;->k(JJ)J

    .line 35
    move-result-wide v1

    .line 36
    :cond_0
    mul-long/2addr v3, v9

    .line 37
    add-long/2addr v3, v1

    .line 38
    invoke-direct {p0, v3, v4, v5, v6}, Lcom/google/common/math/h$b$b;->h(JJ)J

    .line 41
    move-result-wide v1

    .line 42
    mul-long/2addr v9, v7

    .line 43
    invoke-static {v9, v10, v5, v6}, Lcom/google/common/primitives/y;->k(JJ)J

    .line 46
    move-result-wide v3

    .line 47
    move-object v0, p0

    .line 48
    invoke-direct/range {v0 .. v6}, Lcom/google/common/math/h$b$b;->g(JJJ)J

    .line 51
    move-result-wide v1

    .line 52
    return-wide v1
.end method

.method d(JJ)J
    .locals 11
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "a",
            "m"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    ushr-long v0, p1, v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr p1, v2

    .line 11
    mul-long v2, v0, v0

    .line 13
    invoke-direct {p0, v2, v3, p3, p4}, Lcom/google/common/math/h$b$b;->h(JJ)J

    .line 16
    move-result-wide v2

    .line 17
    mul-long/2addr v0, p1

    .line 18
    const-wide/16 v4, 0x2

    .line 20
    mul-long/2addr v0, v4

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    cmp-long v4, v0, v4

    .line 25
    if-gez v4, :cond_0

    .line 27
    invoke-static {v0, v1, p3, p4}, Lcom/google/common/primitives/y;->k(JJ)J

    .line 30
    move-result-wide v0

    .line 31
    :cond_0
    add-long/2addr v2, v0

    .line 32
    invoke-direct {p0, v2, v3, p3, p4}, Lcom/google/common/math/h$b$b;->h(JJ)J

    .line 35
    move-result-wide v5

    .line 36
    mul-long/2addr p1, p1

    .line 37
    invoke-static {p1, p2, p3, p4}, Lcom/google/common/primitives/y;->k(JJ)J

    .line 40
    move-result-wide v7

    .line 41
    move-object v4, p0

    .line 42
    move-wide v9, p3

    .line 43
    invoke-direct/range {v4 .. v10}, Lcom/google/common/math/h$b$b;->g(JJJ)J

    .line 46
    move-result-wide p1

    .line 47
    return-wide p1
.end method
