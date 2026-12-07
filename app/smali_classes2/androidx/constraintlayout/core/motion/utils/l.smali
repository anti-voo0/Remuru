.class public Landroidx/constraintlayout/core/motion/utils/l;
.super Ljava/lang/Object;
.source "Oscillator.java"


# static fields
.field public static i:Ljava/lang/String; = null

.field public static final j:I = 0x0

.field public static final k:I = 0x1

.field public static final l:I = 0x2

.field public static final m:I = 0x3

.field public static final n:I = 0x4

.field public static final o:I = 0x5

.field public static final p:I = 0x6

.field public static final q:I = 0x7


# instance fields
.field a:[F

.field b:[D

.field c:[D

.field d:Ljava/lang/String;

.field e:Landroidx/constraintlayout/core/motion/utils/k;

.field f:I

.field g:D

.field private h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "Oscillator"

    sput-object v0, Landroidx/constraintlayout/core/motion/utils/l;->i:Ljava/lang/String;

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v1, v0, [F

    .line 7
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 9
    new-array v1, v0, [D

    .line 11
    iput-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 13
    const-wide v1, 0x401921fb54442d18L    # 6.283185307179586

    .line 18
    iput-wide v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->g:D

    .line 20
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->h:Z

    .line 22
    return-void
.end method


# virtual methods
.method public a(DF)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, 0x1

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 8
    invoke-static {v1, p1, p2}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 11
    move-result v1

    .line 12
    if-gez v1, :cond_0

    .line 14
    neg-int v1, v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 19
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 22
    move-result-object v2

    .line 23
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 25
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 27
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 30
    move-result-object v2

    .line 31
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 33
    new-array v2, v0, [D

    .line 35
    iput-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->c:[D

    .line 37
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 39
    add-int/lit8 v3, v1, 0x1

    .line 41
    sub-int/2addr v0, v1

    .line 42
    add-int/lit8 v0, v0, -0x1

    .line 44
    invoke-static {v2, v1, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 49
    aput-wide p1, v0, v1

    .line 51
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 53
    aput p3, p1, v1

    .line 55
    const/4 p1, 0x0

    .line 56
    iput-boolean p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->h:Z

    .line 58
    return-void
.end method

.method b(D)D
    .locals 10

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmpg-double v2, p1, v0

    .line 5
    if-gtz v2, :cond_0

    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 10
    cmpl-double v2, p1, v0

    .line 12
    if-ltz v2, :cond_1

    .line 14
    return-wide v0

    .line 15
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 17
    invoke-static {v0, p1, p2}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 20
    move-result v0

    .line 21
    if-gez v0, :cond_2

    .line 23
    neg-int v0, v0

    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 26
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 28
    aget v2, v1, v0

    .line 30
    add-int/lit8 v3, v0, -0x1

    .line 32
    aget v1, v1, v3

    .line 34
    sub-float/2addr v2, v1

    .line 35
    float-to-double v4, v2

    .line 36
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 38
    aget-wide v6, v2, v0

    .line 40
    aget-wide v8, v2, v3

    .line 42
    sub-double/2addr v6, v8

    .line 43
    div-double/2addr v4, v6

    .line 44
    mul-double/2addr p1, v4

    .line 45
    float-to-double v0, v1

    .line 46
    mul-double/2addr v4, v8

    .line 47
    sub-double/2addr v0, v4

    .line 48
    add-double/2addr v0, p1

    .line 49
    return-wide v0
.end method

.method c(D)D
    .locals 12

    .prologue
    .line 1
    const-wide/16 v2, 0x0

    .line 3
    cmpg-double v4, p1, v2

    .line 5
    if-gtz v4, :cond_0

    .line 7
    return-wide v2

    .line 8
    :cond_0
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 10
    cmpl-double v4, p1, v2

    .line 12
    if-ltz v4, :cond_1

    .line 14
    return-wide v2

    .line 15
    :cond_1
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 17
    invoke-static {v2, p1, p2}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 20
    move-result v2

    .line 21
    if-gez v2, :cond_2

    .line 23
    neg-int v2, v2

    .line 24
    add-int/lit8 v2, v2, -0x1

    .line 26
    :cond_2
    iget-object v3, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 28
    aget v4, v3, v2

    .line 30
    add-int/lit8 v5, v2, -0x1

    .line 32
    aget v3, v3, v5

    .line 34
    sub-float/2addr v4, v3

    .line 35
    float-to-double v6, v4

    .line 36
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 38
    aget-wide v8, v4, v2

    .line 40
    aget-wide v10, v4, v5

    .line 42
    sub-double/2addr v8, v10

    .line 43
    div-double v8, v6, v8

    .line 45
    iget-object v2, p0, Landroidx/constraintlayout/core/motion/utils/l;->c:[D

    .line 47
    aget-wide v6, v2, v5

    .line 49
    float-to-double v2, v3

    .line 50
    mul-double v4, v8, v10

    .line 52
    sub-double v4, v2, v4

    .line 54
    move-wide v0, p1

    .line 55
    move-wide v2, v10

    .line 56
    invoke-static/range {v0 .. v7}, Lb0/f;->a(DDDD)D

    .line 59
    move-result-wide v4

    .line 60
    mul-double v0, p1, p1

    .line 62
    mul-double v10, v2, v2

    .line 64
    sub-double/2addr v0, v10

    .line 65
    mul-double/2addr v0, v8

    .line 66
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 68
    div-double/2addr v0, v2

    .line 69
    add-double/2addr v0, v4

    .line 70
    return-wide v0
.end method

.method public d(DDD)D
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/l;->c(D)D

    .line 4
    move-result-wide v0

    .line 5
    add-double/2addr p3, v0

    .line 6
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/l;->b(D)D

    .line 9
    move-result-wide p1

    .line 10
    add-double/2addr p1, p5

    .line 11
    iget p5, p0, Landroidx/constraintlayout/core/motion/utils/l;->f:I

    .line 13
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 15
    const-wide/high16 v2, 0x4010000000000000L    # 4.0

    .line 17
    packed-switch p5, :pswitch_data_0

    .line 20
    iget-wide p5, p0, Landroidx/constraintlayout/core/motion/utils/l;->g:D

    .line 22
    mul-double/2addr p1, p5

    .line 23
    mul-double/2addr p5, p3

    .line 24
    invoke-static {p5, p6}, Ljava/lang/Math;->cos(D)D

    .line 27
    move-result-wide p3

    .line 28
    :goto_0
    mul-double/2addr p3, p1

    .line 29
    return-wide p3

    .line 30
    :pswitch_0
    iget-object p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->e:Landroidx/constraintlayout/core/motion/utils/k;

    .line 32
    const-wide/high16 p5, 0x3ff0000000000000L    # 1.0

    .line 34
    rem-double/2addr p3, p5

    .line 35
    const/4 p2, 0x0

    .line 36
    invoke-virtual {p1, p3, p4, p2}, Landroidx/constraintlayout/core/motion/utils/k;->f(DI)D

    .line 39
    move-result-wide p1

    .line 40
    return-wide p1

    .line 41
    :pswitch_1
    mul-double/2addr p1, v2

    .line 42
    mul-double/2addr p3, v2

    .line 43
    add-double/2addr p3, v0

    .line 44
    rem-double/2addr p3, v2

    .line 45
    sub-double/2addr p3, v0

    .line 46
    goto :goto_0

    .line 47
    :pswitch_2
    move-wide p5, p1

    .line 48
    iget-wide p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->g:D

    .line 50
    neg-double v0, p1

    .line 51
    mul-double/2addr p5, v0

    .line 52
    invoke-static/range {p1 .. p6}, Landroidx/compose/animation/core/s0;->a(DDD)D

    .line 55
    move-result-wide p1

    .line 56
    return-wide p1

    .line 57
    :pswitch_3
    move-wide p5, p1

    .line 58
    neg-double p1, p5

    .line 59
    mul-double/2addr p1, v0

    .line 60
    return-wide p1

    .line 61
    :pswitch_4
    move-wide p5, p1

    .line 62
    mul-double p1, p5, v0

    .line 64
    return-wide p1

    .line 65
    :pswitch_5
    move-wide p5, p1

    .line 66
    mul-double p1, p5, v2

    .line 68
    mul-double/2addr p3, v2

    .line 69
    const-wide/high16 p5, 0x4008000000000000L    # 3.0

    .line 71
    add-double/2addr p3, p5

    .line 72
    rem-double/2addr p3, v2

    .line 73
    sub-double/2addr p3, v0

    .line 74
    invoke-static {p3, p4}, Ljava/lang/Math;->signum(D)D

    .line 77
    move-result-wide p3

    .line 78
    goto :goto_0

    .line 79
    :pswitch_6
    const-wide/16 p1, 0x0

    .line 81
    return-wide p1

    .line 17
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e(DD)D
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/l;->c(D)D

    .line 4
    move-result-wide p1

    .line 5
    add-double/2addr p1, p3

    .line 6
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->f:I

    .line 8
    const-wide/high16 v1, 0x4010000000000000L    # 4.0

    .line 10
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 12
    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 17
    iget-wide p3, p0, Landroidx/constraintlayout/core/motion/utils/l;->g:D

    .line 19
    mul-double/2addr p3, p1

    .line 20
    invoke-static {p3, p4}, Ljava/lang/Math;->sin(D)D

    .line 23
    move-result-wide p1

    .line 24
    return-wide p1

    .line 25
    :pswitch_0
    iget-object p3, p0, Landroidx/constraintlayout/core/motion/utils/l;->e:Landroidx/constraintlayout/core/motion/utils/k;

    .line 27
    rem-double/2addr p1, v5

    .line 28
    const/4 p4, 0x0

    .line 29
    invoke-virtual {p3, p1, p2, p4}, Landroidx/constraintlayout/core/motion/utils/k;->c(DI)D

    .line 32
    move-result-wide p1

    .line 33
    return-wide p1

    .line 34
    :pswitch_1
    mul-double/2addr p1, v1

    .line 35
    rem-double/2addr p1, v1

    .line 36
    sub-double/2addr p1, v3

    .line 37
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    .line 40
    move-result-wide p1

    .line 41
    sub-double p1, v5, p1

    .line 43
    mul-double/2addr p1, p1

    .line 44
    :goto_0
    sub-double/2addr v5, p1

    .line 45
    return-wide v5

    .line 46
    :pswitch_2
    iget-wide v0, p0, Landroidx/constraintlayout/core/motion/utils/l;->g:D

    .line 48
    add-double/2addr p3, p1

    .line 49
    mul-double/2addr p3, v0

    .line 50
    invoke-static {p3, p4}, Ljava/lang/Math;->cos(D)D

    .line 53
    move-result-wide p1

    .line 54
    return-wide p1

    .line 55
    :pswitch_3
    mul-double/2addr p1, v3

    .line 56
    add-double/2addr p1, v5

    .line 57
    rem-double/2addr p1, v3

    .line 58
    goto :goto_0

    .line 59
    :pswitch_4
    mul-double/2addr p1, v3

    .line 60
    add-double/2addr p1, v5

    .line 61
    rem-double/2addr p1, v3

    .line 62
    sub-double/2addr p1, v5

    .line 63
    return-wide p1

    .line 64
    :pswitch_5
    mul-double/2addr p1, v1

    .line 65
    add-double/2addr p1, v5

    .line 66
    rem-double/2addr p1, v1

    .line 67
    sub-double/2addr p1, v3

    .line 68
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    .line 71
    move-result-wide p1

    .line 72
    goto :goto_0

    .line 73
    :pswitch_6
    const-wide/high16 p3, 0x3fe0000000000000L    # 0.5

    .line 75
    rem-double/2addr p1, v5

    .line 76
    sub-double/2addr p3, p1

    .line 77
    invoke-static {p3, p4}, Ljava/lang/Math;->signum(D)D

    .line 80
    move-result-wide p1

    .line 81
    return-wide p1

    .line 14
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f()V
    .locals 15

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-wide v4, v0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    iget-object v6, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 8
    array-length v7, v6

    .line 9
    if-ge v3, v7, :cond_0

    .line 11
    aget v6, v6, v3

    .line 13
    float-to-double v6, v6

    .line 14
    add-double/2addr v4, v6

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v3, 0x1

    .line 19
    move-wide v7, v0

    .line 20
    move v6, v3

    .line 21
    :goto_1
    iget-object v9, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 23
    array-length v10, v9

    .line 24
    const/high16 v11, 0x40000000    # 2.0f

    .line 26
    if-ge v6, v10, :cond_1

    .line 28
    add-int/lit8 v10, v6, -0x1

    .line 30
    aget v12, v9, v10

    .line 32
    aget v9, v9, v6

    .line 34
    add-float/2addr v12, v9

    .line 35
    div-float/2addr v12, v11

    .line 36
    iget-object v9, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 38
    aget-wide v13, v9, v6

    .line 40
    aget-wide v10, v9, v10

    .line 42
    sub-double/2addr v13, v10

    .line 43
    float-to-double v9, v12

    .line 44
    mul-double/2addr v13, v9

    .line 45
    add-double/2addr v7, v13

    .line 46
    add-int/lit8 v6, v6, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v6, v2

    .line 50
    :goto_2
    iget-object v9, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 52
    array-length v10, v9

    .line 53
    if-ge v6, v10, :cond_2

    .line 55
    aget v10, v9, v6

    .line 57
    div-double v12, v4, v7

    .line 59
    double-to-float v12, v12

    .line 60
    mul-float/2addr v10, v12

    .line 61
    aput v10, v9, v6

    .line 63
    add-int/lit8 v6, v6, 0x1

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    iget-object v4, p0, Landroidx/constraintlayout/core/motion/utils/l;->c:[D

    .line 68
    aput-wide v0, v4, v2

    .line 70
    move v0, v3

    .line 71
    :goto_3
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 73
    array-length v2, v1

    .line 74
    if-ge v0, v2, :cond_3

    .line 76
    add-int/lit8 v2, v0, -0x1

    .line 78
    aget v4, v1, v2

    .line 80
    aget v1, v1, v0

    .line 82
    add-float/2addr v4, v1

    .line 83
    div-float/2addr v4, v11

    .line 84
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 86
    aget-wide v5, v1, v0

    .line 88
    aget-wide v7, v1, v2

    .line 90
    sub-double/2addr v5, v7

    .line 91
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->c:[D

    .line 93
    aget-wide v7, v1, v2

    .line 95
    float-to-double v9, v4

    .line 96
    mul-double/2addr v5, v9

    .line 97
    add-double/2addr v5, v7

    .line 98
    aput-wide v5, v1, v0

    .line 100
    add-int/lit8 v0, v0, 0x1

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    iput-boolean v3, p0, Landroidx/constraintlayout/core/motion/utils/l;->h:Z

    .line 105
    return-void
.end method

.method public g(ILjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->f:I

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/core/motion/utils/l;->d:Ljava/lang/String;

    .line 5
    if-eqz p2, :cond_0

    .line 7
    invoke-static {p2}, Landroidx/constraintlayout/core/motion/utils/k;->i(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/k;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/motion/utils/l;->e:Landroidx/constraintlayout/core/motion/utils/k;

    .line 13
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "pos ="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->b:[D

    .line 10
    invoke-static {v1}, Ljava/util/Arrays;->toString([D)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, " period="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/l;->a:[F

    .line 24
    invoke-static {v1}, Ljava/util/Arrays;->toString([F)Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
