.class final Landroidx/media3/extractor/mp4/d;
.super Ljava/lang/Object;
.source "FixedSampleSizeRechunker.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp4/d$b;
    }
.end annotation


# static fields
.field private static final a:I = 0x2000


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(I[J[IJ)Landroidx/media3/extractor/mp4/d$b;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    const/16 v1, 0x2000

    .line 5
    div-int v1, v1, p0

    .line 7
    array-length v2, v0

    .line 8
    const/4 v3, 0x0

    .line 9
    move v4, v3

    .line 10
    move v5, v4

    .line 11
    :goto_0
    if-ge v4, v2, :cond_0

    .line 13
    aget v6, v0, v4

    .line 15
    invoke-static {v6, v1}, Landroidx/media3/common/util/r1;->q(II)I

    .line 18
    move-result v6

    .line 19
    add-int/2addr v5, v6

    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-array v7, v5, [J

    .line 25
    new-array v8, v5, [I

    .line 27
    new-array v10, v5, [J

    .line 29
    new-array v11, v5, [I

    .line 31
    move v2, v3

    .line 32
    move v4, v2

    .line 33
    move v5, v4

    .line 34
    move v9, v5

    .line 35
    :goto_1
    array-length v6, v0

    .line 36
    if-ge v3, v6, :cond_2

    .line 38
    aget v6, v0, v3

    .line 40
    aget-wide v12, p1, v3

    .line 42
    :goto_2
    if-lez v6, :cond_1

    .line 44
    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    .line 47
    move-result v14

    .line 48
    aput-wide v12, v7, v5

    .line 50
    mul-int v15, p0, v14

    .line 52
    aput v15, v8, v5

    .line 54
    add-int/2addr v4, v15

    .line 55
    invoke-static {v9, v15}, Ljava/lang/Math;->max(II)I

    .line 58
    move-result v9

    .line 59
    move v15, v1

    .line 60
    int-to-long v0, v2

    .line 61
    mul-long v0, v0, p3

    .line 63
    aput-wide v0, v10, v5

    .line 65
    const/4 v0, 0x1

    .line 66
    aput v0, v11, v5

    .line 68
    aget v0, v8, v5

    .line 70
    int-to-long v0, v0

    .line 71
    add-long/2addr v12, v0

    .line 72
    add-int/2addr v2, v14

    .line 73
    sub-int/2addr v6, v14

    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 76
    move-object/from16 v0, p2

    .line 78
    move v1, v15

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    move v15, v1

    .line 81
    add-int/lit8 v3, v3, 0x1

    .line 83
    move-object/from16 v0, p2

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    int-to-long v0, v2

    .line 87
    mul-long v12, p3, v0

    .line 89
    new-instance v6, Landroidx/media3/extractor/mp4/d$b;

    .line 91
    int-to-long v14, v4

    .line 92
    const/16 v16, 0x0

    .line 94
    invoke-direct/range {v6 .. v16}, Landroidx/media3/extractor/mp4/d$b;-><init>([J[II[J[IJJLandroidx/media3/extractor/mp4/d$a;)V

    .line 97
    return-object v6
.end method
