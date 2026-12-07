.class public final Lcom/google/android/material/color/utilities/b;
.super Ljava/lang/Object;
.source "Cam16.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field static final k:[[D

.field static final l:[[D


# instance fields
.field private final a:D

.field private final b:D

.field private final c:D

.field private final d:D

.field private final e:D

.field private final f:D

.field private final g:D

.field private final h:D

.field private final i:D

.field private final j:[D


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v1, v0, [D

    .line 4
    fill-array-data v1, :array_0

    .line 7
    new-array v2, v0, [D

    .line 9
    fill-array-data v2, :array_1

    .line 12
    new-array v3, v0, [D

    .line 14
    fill-array-data v3, :array_2

    .line 17
    filled-new-array {v1, v2, v3}, [[D

    .line 20
    move-result-object v1

    .line 21
    sput-object v1, Lcom/google/android/material/color/utilities/b;->k:[[D

    .line 23
    new-array v1, v0, [D

    .line 25
    fill-array-data v1, :array_3

    .line 28
    new-array v2, v0, [D

    .line 30
    fill-array-data v2, :array_4

    .line 33
    new-array v0, v0, [D

    .line 35
    fill-array-data v0, :array_5

    .line 38
    filled-new-array {v1, v2, v0}, [[D

    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/google/android/material/color/utilities/b;->l:[[D

    .line 44
    return-void

    .line 4
    :array_0
    .array-data 8
        0x3fd9aeb3dd11be6eL    # 0.401288
        0x3fe4ce379b77c02bL    # 0.650173
        -0x4055a6e75ff609ddL    # -0.051461
    .end array-data

    .line 9
    :array_1
    .array-data 8
        -0x402ffb9bed30f063L    # -0.250268
        0x3ff345479d4d8341L    # 1.204414
        0x3fa77a2cecc814d7L    # 0.045854
    .end array-data

    .line 14
    :array_2
    .array-data 8
        -0x409ef8055fbb517aL    # -0.002079
        0x3fa9103c8e25c811L    # 0.048952
        0x3fee800431bde82dL    # 0.953127
    .end array-data

    .line 25
    :array_3
    .array-data 8
        0x3ffdcb079afef467L    # 1.8620678
        -0x400fd1e697792de9L    # -1.0112547
        0x3fc3188d6a8c3ae1L    # 0.14918678
    .end array-data

    .line 30
    :array_4
    .array-data 8
        0x3fd8cd3c1de87346L    # 0.38752654
        0x3fe3e2e5bddf7419L    # 0.62144744
        -0x407d9f0ccb1490dcL    # -0.00897398
    .end array-data

    .line 35
    :array_5
    .array-data 8
        -0x406fc73eee525892L    # -0.0158415
        -0x405e8770215031c7L    # -0.03412294
        0x3ff0cca7787f6d9eL    # 1.0499644
    .end array-data
.end method

.method private constructor <init>(DDDDDDDDD)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v0, v0, [D

    .line 7
    fill-array-data v0, :array_0

    .line 10
    iput-object v0, p0, Lcom/google/android/material/color/utilities/b;->j:[D

    .line 12
    iput-wide p1, p0, Lcom/google/android/material/color/utilities/b;->a:D

    .line 14
    iput-wide p3, p0, Lcom/google/android/material/color/utilities/b;->b:D

    .line 16
    iput-wide p5, p0, Lcom/google/android/material/color/utilities/b;->c:D

    .line 18
    iput-wide p7, p0, Lcom/google/android/material/color/utilities/b;->d:D

    .line 20
    iput-wide p9, p0, Lcom/google/android/material/color/utilities/b;->e:D

    .line 22
    iput-wide p11, p0, Lcom/google/android/material/color/utilities/b;->f:D

    .line 24
    iput-wide p13, p0, Lcom/google/android/material/color/utilities/b;->g:D

    .line 26
    move-wide/from16 p1, p15

    .line 28
    iput-wide p1, p0, Lcom/google/android/material/color/utilities/b;->h:D

    .line 30
    move-wide/from16 p1, p17

    .line 32
    iput-wide p1, p0, Lcom/google/android/material/color/utilities/b;->i:D

    .line 34
    return-void

    .line 7
    :array_0
    .array-data 8
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static b(I)Lcom/google/android/material/color/utilities/b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/color/utilities/v6;->k:Lcom/google/android/material/color/utilities/v6;

    .line 3
    invoke-static {p0, v0}, Lcom/google/android/material/color/utilities/b;->c(ILcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static c(ILcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    const/high16 v1, 0xff0000

    .line 5
    and-int/2addr v1, v0

    .line 6
    shr-int/lit8 v1, v1, 0x10

    .line 8
    const v2, 0xff00

    .line 11
    and-int/2addr v2, v0

    .line 12
    shr-int/lit8 v2, v2, 0x8

    .line 14
    and-int/lit16 v0, v0, 0xff

    .line 16
    invoke-static {v1}, Lcom/google/android/material/color/utilities/c;->n(I)D

    .line 19
    move-result-wide v3

    .line 20
    invoke-static {v2}, Lcom/google/android/material/color/utilities/c;->n(I)D

    .line 23
    move-result-wide v1

    .line 24
    invoke-static {v0}, Lcom/google/android/material/color/utilities/c;->n(I)D

    .line 27
    move-result-wide v5

    .line 28
    const-wide v7, 0x3fda63c2e8477c96L    # 0.41233895

    .line 33
    mul-double/2addr v7, v3

    .line 34
    const-wide v9, 0x3fd6e341ae4b2c79L    # 0.35762064

    .line 39
    mul-double/2addr v9, v1

    .line 40
    add-double/2addr v9, v7

    .line 41
    const-wide v7, 0x3fc71af7273e5d5eL    # 0.18051042

    .line 46
    mul-double/2addr v7, v5

    .line 47
    add-double v11, v7, v9

    .line 49
    const-wide v7, 0x3fcb367a0f9096bcL    # 0.2126

    .line 54
    mul-double/2addr v7, v3

    .line 55
    const-wide v9, 0x3fe6e2eb1c432ca5L    # 0.7152

    .line 60
    mul-double/2addr v9, v1

    .line 61
    add-double/2addr v9, v7

    .line 62
    const-wide v7, 0x3fb27bb2fec56d5dL    # 0.0722

    .line 67
    mul-double/2addr v7, v5

    .line 68
    add-double v13, v7, v9

    .line 70
    const-wide v7, 0x3f93c8fde0401c25L    # 0.01932141

    .line 75
    mul-double/2addr v3, v7

    .line 76
    const-wide v7, 0x3fbe818525c434ceL    # 0.11916382

    .line 81
    mul-double/2addr v1, v7

    .line 82
    add-double/2addr v1, v3

    .line 83
    const-wide v3, 0x3fee693974c0c730L    # 0.95034478

    .line 88
    mul-double/2addr v5, v3

    .line 89
    add-double v15, v5, v1

    .line 91
    move-object/from16 v17, p1

    .line 93
    invoke-static/range {v11 .. v17}, Lcom/google/android/material/color/utilities/b;->h(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;

    .line 96
    move-result-object v0

    .line 97
    return-object v0
.end method

.method static d(DDD)Lcom/google/android/material/color/utilities/b;
    .locals 7

    .prologue
    .line 1
    sget-object v6, Lcom/google/android/material/color/utilities/v6;->k:Lcom/google/android/material/color/utilities/v6;

    .line 3
    move-wide v0, p0

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-static/range {v0 .. v6}, Lcom/google/android/material/color/utilities/b;->e(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static e(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;
    .locals 27

    .prologue
    .line 1
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 4
    move-result-wide v0

    .line 5
    const-wide/high16 v2, 0x4010000000000000L    # 4.0

    .line 7
    div-double v0, v2, v0

    .line 9
    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    .line 11
    div-double v4, p0, v4

    .line 13
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 16
    move-result-wide v6

    .line 17
    mul-double/2addr v6, v0

    .line 18
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 21
    move-result-wide v0

    .line 22
    add-double/2addr v0, v2

    .line 23
    mul-double/2addr v0, v6

    .line 24
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->e()D

    .line 27
    move-result-wide v6

    .line 28
    mul-double v15, v6, v0

    .line 30
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->e()D

    .line 33
    move-result-wide v0

    .line 34
    mul-double v17, v0, p2

    .line 36
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 39
    move-result-wide v0

    .line 40
    div-double v0, p2, v0

    .line 42
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 45
    move-result-wide v4

    .line 46
    mul-double/2addr v0, v4

    .line 47
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 50
    move-result-wide v4

    .line 51
    add-double/2addr v4, v2

    .line 52
    div-double/2addr v0, v4

    .line 53
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 56
    move-result-wide v0

    .line 57
    const-wide/high16 v2, 0x4049000000000000L    # 50.0

    .line 59
    mul-double v19, v0, v2

    .line 61
    invoke-static/range {p4 .. p5}, Ljava/lang/Math;->toRadians(D)D

    .line 64
    move-result-wide v0

    .line 65
    const-wide v2, 0x3ffb333333333334L    # 1.7000000000000002

    .line 70
    mul-double v2, v2, p0

    .line 72
    const-wide v4, 0x3f7cac083126e979L    # 0.007

    .line 77
    mul-double v4, v4, p0

    .line 79
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 81
    add-double/2addr v4, v6

    .line 82
    div-double v21, v2, v4

    .line 84
    const-wide v2, 0x3f9758e219652bd4L    # 0.0228

    .line 89
    mul-double v2, v2, v17

    .line 91
    invoke-static {v2, v3}, Ljava/lang/Math;->log1p(D)D

    .line 94
    move-result-wide v2

    .line 95
    const-wide v4, 0x4045ee08fb823ee0L    # 43.859649122807014

    .line 100
    mul-double/2addr v2, v4

    .line 101
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 104
    move-result-wide v4

    .line 105
    mul-double v23, v4, v2

    .line 107
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 110
    move-result-wide v0

    .line 111
    mul-double v25, v0, v2

    .line 113
    new-instance v8, Lcom/google/android/material/color/utilities/b;

    .line 115
    move-wide/from16 v13, p0

    .line 117
    move-wide/from16 v11, p2

    .line 119
    move-wide/from16 v9, p4

    .line 121
    invoke-direct/range {v8 .. v26}, Lcom/google/android/material/color/utilities/b;-><init>(DDDDDDDDD)V

    .line 124
    return-object v8
.end method

.method public static f(DDD)Lcom/google/android/material/color/utilities/b;
    .locals 7

    .prologue
    .line 1
    sget-object v6, Lcom/google/android/material/color/utilities/v6;->k:Lcom/google/android/material/color/utilities/v6;

    .line 3
    move-wide v0, p0

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-static/range {v0 .. v6}, Lcom/google/android/material/color/utilities/b;->g(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static g(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;
    .locals 4

    .prologue
    .line 1
    invoke-static {p2, p3, p4, p5}, Ljava/lang/Math;->hypot(DD)D

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x3f9758e219652bd4L    # 0.0228

    .line 10
    mul-double/2addr v0, v2

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->expm1(D)D

    .line 14
    move-result-wide v0

    .line 15
    div-double/2addr v0, v2

    .line 16
    invoke-virtual {p6}, Lcom/google/android/material/color/utilities/v6;->e()D

    .line 19
    move-result-wide v2

    .line 20
    div-double/2addr v0, v2

    .line 21
    invoke-static {p4, p5, p2, p3}, Ljava/lang/Math;->atan2(DD)D

    .line 24
    move-result-wide p2

    .line 25
    const-wide p4, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    .line 30
    mul-double/2addr p2, p4

    .line 31
    const-wide/16 p4, 0x0

    .line 33
    cmpg-double p4, p2, p4

    .line 35
    if-gez p4, :cond_0

    .line 37
    const-wide p4, 0x4076800000000000L    # 360.0

    .line 42
    add-double/2addr p2, p4

    .line 43
    :cond_0
    move-wide p4, p2

    .line 44
    const-wide/high16 p2, 0x4059000000000000L    # 100.0

    .line 46
    sub-double p2, p0, p2

    .line 48
    const-wide v2, 0x3f7cac083126e979L    # 0.007

    .line 53
    mul-double/2addr p2, v2

    .line 54
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 56
    sub-double/2addr v2, p2

    .line 57
    div-double/2addr p0, v2

    .line 58
    move-wide p2, v0

    .line 59
    invoke-static/range {p0 .. p6}, Lcom/google/android/material/color/utilities/b;->e(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method static h(DDDLcom/google/android/material/color/utilities/v6;)Lcom/google/android/material/color/utilities/b;
    .locals 37

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/color/utilities/b;->k:[[D

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 6
    aget-wide v3, v2, v1

    .line 8
    mul-double v3, v3, p0

    .line 10
    const/4 v5, 0x1

    .line 11
    aget-wide v6, v2, v5

    .line 13
    mul-double v6, v6, p2

    .line 15
    add-double/2addr v6, v3

    .line 16
    const/4 v3, 0x2

    .line 17
    aget-wide v8, v2, v3

    .line 19
    mul-double v8, v8, p4

    .line 21
    add-double/2addr v8, v6

    .line 22
    aget-object v2, v0, v5

    .line 24
    aget-wide v6, v2, v1

    .line 26
    mul-double v6, v6, p0

    .line 28
    aget-wide v10, v2, v5

    .line 30
    mul-double v10, v10, p2

    .line 32
    add-double/2addr v10, v6

    .line 33
    aget-wide v6, v2, v3

    .line 35
    mul-double v6, v6, p4

    .line 37
    add-double/2addr v6, v10

    .line 38
    aget-object v0, v0, v3

    .line 40
    aget-wide v10, v0, v1

    .line 42
    mul-double v10, v10, p0

    .line 44
    aget-wide v12, v0, v5

    .line 46
    mul-double v12, v12, p2

    .line 48
    add-double/2addr v12, v10

    .line 49
    aget-wide v10, v0, v3

    .line 51
    mul-double v10, v10, p4

    .line 53
    add-double/2addr v10, v12

    .line 54
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 57
    move-result-object v0

    .line 58
    aget-wide v1, v0, v1

    .line 60
    mul-double/2addr v1, v8

    .line 61
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 64
    move-result-object v0

    .line 65
    aget-wide v4, v0, v5

    .line 67
    mul-double/2addr v4, v6

    .line 68
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 71
    move-result-object v0

    .line 72
    aget-wide v6, v0, v3

    .line 74
    mul-double/2addr v6, v10

    .line 75
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 78
    move-result-wide v8

    .line 79
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 82
    move-result-wide v10

    .line 83
    mul-double/2addr v10, v8

    .line 84
    const-wide/high16 v8, 0x4059000000000000L    # 100.0

    .line 86
    div-double/2addr v10, v8

    .line 87
    const-wide v12, 0x3fdae147ae147ae1L    # 0.42

    .line 92
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 95
    move-result-wide v10

    .line 96
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 99
    move-result-wide v14

    .line 100
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 103
    move-result-wide v16

    .line 104
    mul-double v16, v16, v14

    .line 106
    div-double v14, v16, v8

    .line 108
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 111
    move-result-wide v14

    .line 112
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 115
    move-result-wide v16

    .line 116
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(D)D

    .line 119
    move-result-wide v18

    .line 120
    mul-double v18, v18, v16

    .line 122
    move-wide/from16 p0, v8

    .line 124
    div-double v8, v18, p0

    .line 126
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 129
    move-result-wide v8

    .line 130
    invoke-static {v1, v2}, Ljava/lang/Math;->signum(D)D

    .line 133
    move-result-wide v0

    .line 134
    const-wide/high16 v2, 0x4079000000000000L    # 400.0

    .line 136
    mul-double/2addr v0, v2

    .line 137
    mul-double/2addr v0, v10

    .line 138
    const-wide v12, 0x403b2147ae147ae1L    # 27.13

    .line 143
    add-double/2addr v10, v12

    .line 144
    div-double/2addr v0, v10

    .line 145
    invoke-static {v4, v5}, Ljava/lang/Math;->signum(D)D

    .line 148
    move-result-wide v4

    .line 149
    mul-double/2addr v4, v2

    .line 150
    mul-double/2addr v4, v14

    .line 151
    add-double/2addr v14, v12

    .line 152
    div-double/2addr v4, v14

    .line 153
    invoke-static {v6, v7}, Ljava/lang/Math;->signum(D)D

    .line 156
    move-result-wide v6

    .line 157
    mul-double/2addr v6, v2

    .line 158
    mul-double/2addr v6, v8

    .line 159
    add-double/2addr v8, v12

    .line 160
    div-double v10, v6, v8

    .line 162
    const-wide/high16 v2, 0x4026000000000000L    # 11.0

    .line 164
    mul-double v6, v0, v2

    .line 166
    const-wide/high16 v8, -0x3fd8000000000000L    # -12.0

    .line 168
    mul-double/2addr v8, v4

    .line 169
    add-double/2addr v8, v6

    .line 170
    add-double/2addr v8, v10

    .line 171
    div-double/2addr v8, v2

    .line 172
    add-double v14, v0, v4

    .line 174
    const-wide/high16 v12, 0x4000000000000000L    # 2.0

    .line 176
    const-wide/high16 v16, 0x4022000000000000L    # 9.0

    .line 178
    invoke-static/range {v10 .. v17}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 181
    move-result-wide v2

    .line 182
    const-wide/high16 v6, 0x4034000000000000L    # 20.0

    .line 184
    mul-double v14, v0, v6

    .line 186
    mul-double/2addr v4, v6

    .line 187
    add-double/2addr v14, v4

    .line 188
    const-wide/high16 v16, 0x4035000000000000L    # 21.0

    .line 190
    mul-double v16, v16, v10

    .line 192
    add-double v16, v16, v14

    .line 194
    div-double v16, v16, v6

    .line 196
    const-wide/high16 v14, 0x4044000000000000L    # 40.0

    .line 198
    mul-double/2addr v0, v14

    .line 199
    add-double/2addr v0, v4

    .line 200
    add-double/2addr v0, v10

    .line 201
    div-double/2addr v0, v6

    .line 202
    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->atan2(DD)D

    .line 205
    move-result-wide v4

    .line 206
    invoke-static {v4, v5}, Ljava/lang/Math;->toDegrees(D)D

    .line 209
    move-result-wide v4

    .line 210
    const-wide/16 v6, 0x0

    .line 212
    cmpg-double v6, v4, v6

    .line 214
    const-wide v10, 0x4076800000000000L    # 360.0

    .line 219
    if-gez v6, :cond_1

    .line 221
    add-double/2addr v4, v10

    .line 222
    :cond_0
    :goto_0
    move-wide/from16 v19, v4

    .line 224
    goto :goto_1

    .line 225
    :cond_1
    cmpl-double v6, v4, v10

    .line 227
    if-ltz v6, :cond_0

    .line 229
    sub-double/2addr v4, v10

    .line 230
    goto :goto_0

    .line 231
    :goto_1
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->toRadians(D)D

    .line 234
    move-result-wide v4

    .line 235
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->g()D

    .line 238
    move-result-wide v6

    .line 239
    mul-double/2addr v6, v0

    .line 240
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 243
    move-result-wide v0

    .line 244
    div-double/2addr v6, v0

    .line 245
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 248
    move-result-wide v0

    .line 249
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->k()D

    .line 252
    move-result-wide v14

    .line 253
    mul-double/2addr v0, v14

    .line 254
    invoke-static {v6, v7, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 257
    move-result-wide v0

    .line 258
    mul-double v23, v0, p0

    .line 260
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 263
    move-result-wide v0

    .line 264
    const-wide/high16 v6, 0x4010000000000000L    # 4.0

    .line 266
    div-double v0, v6, v0

    .line 268
    div-double v14, v23, p0

    .line 270
    invoke-static {v14, v15}, Ljava/lang/Math;->sqrt(D)D

    .line 273
    move-result-wide v21

    .line 274
    mul-double v21, v21, v0

    .line 276
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 279
    move-result-wide v0

    .line 280
    add-double/2addr v0, v6

    .line 281
    mul-double v0, v0, v21

    .line 283
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->e()D

    .line 286
    move-result-wide v21

    .line 287
    mul-double v25, v21, v0

    .line 289
    const-wide v0, 0x403423d70a3d70a4L    # 20.14

    .line 294
    cmpg-double v0, v19, v0

    .line 296
    if-gez v0, :cond_2

    .line 298
    add-double v10, v19, v10

    .line 300
    goto :goto_2

    .line 301
    :cond_2
    move-wide/from16 v10, v19

    .line 303
    :goto_2
    invoke-static {v10, v11}, Ljava/lang/Math;->toRadians(D)D

    .line 306
    move-result-wide v0

    .line 307
    add-double/2addr v0, v12

    .line 308
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 311
    move-result-wide v0

    .line 312
    const-wide v10, 0x400e666666666666L    # 3.8

    .line 317
    add-double/2addr v0, v10

    .line 318
    const-wide/high16 v10, 0x3fd0000000000000L    # 0.25

    .line 320
    mul-double/2addr v0, v10

    .line 321
    const-wide v10, 0x40ae0c4ec4ec4ec5L    # 3846.153846153846

    .line 326
    mul-double/2addr v0, v10

    .line 327
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->h()D

    .line 330
    move-result-wide v10

    .line 331
    mul-double/2addr v0, v10

    .line 332
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->i()D

    .line 335
    move-result-wide v10

    .line 336
    mul-double/2addr v0, v10

    .line 337
    invoke-static {v8, v9, v2, v3}, Ljava/lang/Math;->hypot(DD)D

    .line 340
    move-result-wide v2

    .line 341
    mul-double/2addr v2, v0

    .line 342
    const-wide v0, 0x3fd3851eb851eb85L    # 0.305

    .line 347
    add-double v16, v16, v0

    .line 349
    div-double v2, v2, v16

    .line 351
    const-wide v0, 0x3fd28f5c28f5c28fL    # 0.29

    .line 356
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->f()D

    .line 359
    move-result-wide v8

    .line 360
    invoke-static {v0, v1, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 363
    move-result-wide v0

    .line 364
    const-wide v8, 0x3ffa3d70a3d70a3dL    # 1.64

    .line 369
    sub-double/2addr v8, v0

    .line 370
    const-wide v0, 0x3fe75c28f5c28f5cL    # 0.73

    .line 375
    invoke-static {v8, v9, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 378
    move-result-wide v0

    .line 379
    const-wide v8, 0x3feccccccccccccdL    # 0.9

    .line 384
    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 387
    move-result-wide v2

    .line 388
    mul-double/2addr v2, v0

    .line 389
    invoke-static {v14, v15}, Ljava/lang/Math;->sqrt(D)D

    .line 392
    move-result-wide v0

    .line 393
    mul-double v21, v0, v2

    .line 395
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->e()D

    .line 398
    move-result-wide v0

    .line 399
    mul-double v27, v0, v21

    .line 401
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 404
    move-result-wide v0

    .line 405
    mul-double/2addr v2, v0

    .line 406
    invoke-virtual/range {p6 .. p6}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 409
    move-result-wide v0

    .line 410
    add-double/2addr v0, v6

    .line 411
    div-double/2addr v2, v0

    .line 412
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 415
    move-result-wide v0

    .line 416
    const-wide/high16 v2, 0x4049000000000000L    # 50.0

    .line 418
    mul-double v29, v0, v2

    .line 420
    const-wide v0, 0x3ffb333333333334L    # 1.7000000000000002

    .line 425
    mul-double v0, v0, v23

    .line 427
    const-wide v2, 0x3f7cac083126e979L    # 0.007

    .line 432
    mul-double v2, v2, v23

    .line 434
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 436
    add-double/2addr v2, v6

    .line 437
    div-double v31, v0, v2

    .line 439
    const-wide v0, 0x3f9758e219652bd4L    # 0.0228

    .line 444
    mul-double v0, v0, v27

    .line 446
    invoke-static {v0, v1}, Ljava/lang/Math;->log1p(D)D

    .line 449
    move-result-wide v0

    .line 450
    const-wide v2, 0x4045ee08fb823ee0L    # 43.859649122807014

    .line 455
    mul-double/2addr v0, v2

    .line 456
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 459
    move-result-wide v2

    .line 460
    mul-double v33, v2, v0

    .line 462
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 465
    move-result-wide v2

    .line 466
    mul-double v35, v2, v0

    .line 468
    new-instance v18, Lcom/google/android/material/color/utilities/b;

    .line 470
    invoke-direct/range {v18 .. v36}, Lcom/google/android/material/color/utilities/b;-><init>(DDDDDDDDD)V

    .line 473
    return-object v18
.end method


# virtual methods
.method public a(Lcom/google/android/material/color/utilities/b;)D
    .locals 8
    .param p1    # Lcom/google/android/material/color/utilities/b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->g:D

    .line 3
    iget-wide v2, p1, Lcom/google/android/material/color/utilities/b;->g:D

    .line 5
    sub-double/2addr v0, v2

    .line 6
    iget-wide v2, p0, Lcom/google/android/material/color/utilities/b;->h:D

    .line 8
    iget-wide v4, p1, Lcom/google/android/material/color/utilities/b;->h:D

    .line 10
    sub-double/2addr v2, v4

    .line 11
    iget-wide v4, p0, Lcom/google/android/material/color/utilities/b;->i:D

    .line 13
    iget-wide v6, p1, Lcom/google/android/material/color/utilities/b;->i:D

    .line 15
    sub-double/2addr v4, v6

    .line 16
    mul-double/2addr v0, v0

    .line 17
    mul-double/2addr v2, v2

    .line 18
    add-double/2addr v2, v0

    .line 19
    mul-double/2addr v4, v4

    .line 20
    add-double/2addr v4, v2

    .line 21
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 24
    move-result-wide v0

    .line 25
    const-wide v2, 0x3fe428f5c28f5c29L    # 0.63

    .line 30
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 33
    move-result-wide v0

    .line 34
    const-wide v2, 0x3ff68f5c28f5c28fL    # 1.41

    .line 39
    mul-double/2addr v0, v2

    .line 40
    return-wide v0
.end method

.method public i()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->h:D

    .line 3
    return-wide v0
.end method

.method public j()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->i:D

    .line 3
    return-wide v0
.end method

.method public k()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->b:D

    .line 3
    return-wide v0
.end method

.method public l()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->a:D

    .line 3
    return-wide v0
.end method

.method public m()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->c:D

    .line 3
    return-wide v0
.end method

.method public n()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->g:D

    .line 3
    return-wide v0
.end method

.method public o()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->e:D

    .line 3
    return-wide v0
.end method

.method public p()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->d:D

    .line 3
    return-wide v0
.end method

.method public q()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/material/color/utilities/b;->f:D

    .line 3
    return-wide v0
.end method

.method public r()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/material/color/utilities/v6;->k:Lcom/google/android/material/color/utilities/v6;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/android/material/color/utilities/b;->s(Lcom/google/android/material/color/utilities/v6;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method s(Lcom/google/android/material/color/utilities/v6;)I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/utilities/b;->j:[D

    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/color/utilities/b;->t(Lcom/google/android/material/color/utilities/v6;[D)[D

    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    aget-wide v1, p1, v0

    .line 10
    const/4 v0, 0x1

    .line 11
    aget-wide v3, p1, v0

    .line 13
    const/4 v0, 0x2

    .line 14
    aget-wide v5, p1, v0

    .line 16
    invoke-static/range {v1 .. v6}, Lcom/google/android/material/color/utilities/c;->f(DDD)I

    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method t(Lcom/google/android/material/color/utilities/v6;[D)[D
    .locals 33

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-wide v4, v0, Lcom/google/android/material/color/utilities/b;->b:D

    .line 5
    const-wide/16 v6, 0x0

    .line 7
    cmpl-double v8, v4, v6

    .line 9
    const-wide/high16 v9, 0x4059000000000000L    # 100.0

    .line 11
    if-eqz v8, :cond_1

    .line 13
    iget-wide v11, v0, Lcom/google/android/material/color/utilities/b;->c:D

    .line 15
    cmpl-double v8, v11, v6

    .line 17
    if-nez v8, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    div-double/2addr v11, v9

    .line 21
    invoke-static {v11, v12}, Ljava/lang/Math;->sqrt(D)D

    .line 24
    move-result-wide v11

    .line 25
    div-double/2addr v4, v11

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    move-wide v4, v6

    .line 28
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->f()D

    .line 31
    move-result-wide v11

    .line 32
    const-wide v13, 0x3fd28f5c28f5c28fL    # 0.29

    .line 37
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 40
    move-result-wide v11

    .line 41
    const-wide v13, 0x3ffa3d70a3d70a3dL    # 1.64

    .line 46
    sub-double/2addr v13, v11

    .line 47
    const-wide v11, 0x3fe75c28f5c28f5cL    # 0.73

    .line 52
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 55
    move-result-wide v11

    .line 56
    div-double/2addr v4, v11

    .line 57
    const-wide v11, 0x3ff1c71c71c71c72L    # 1.1111111111111112

    .line 62
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 65
    move-result-wide v13

    .line 66
    iget-wide v4, v0, Lcom/google/android/material/color/utilities/b;->a:D

    .line 68
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 71
    move-result-wide v4

    .line 72
    const-wide/high16 v11, 0x4000000000000000L    # 2.0

    .line 74
    add-double/2addr v11, v4

    .line 75
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 78
    move-result-wide v11

    .line 79
    const-wide v15, 0x400e666666666666L    # 3.8

    .line 84
    add-double/2addr v11, v15

    .line 85
    const-wide/high16 v15, 0x3fd0000000000000L    # 0.25

    .line 87
    mul-double/2addr v11, v15

    .line 88
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->b()D

    .line 91
    move-result-wide v15

    .line 92
    const/4 v8, 0x2

    .line 93
    const/16 v21, 0x1

    .line 95
    iget-wide v1, v0, Lcom/google/android/material/color/utilities/b;->c:D

    .line 97
    div-double/2addr v1, v9

    .line 98
    const-wide/high16 v17, 0x3ff0000000000000L    # 1.0

    .line 100
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->c()D

    .line 103
    move-result-wide v19

    .line 104
    div-double v17, v17, v19

    .line 106
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->k()D

    .line 109
    move-result-wide v19

    .line 110
    move-wide/from16 v23, v4

    .line 112
    const/16 v22, 0x0

    .line 114
    div-double v3, v17, v19

    .line 116
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 119
    move-result-wide v1

    .line 120
    mul-double/2addr v1, v15

    .line 121
    const-wide v3, 0x40ae0c4ec4ec4ec5L    # 3846.153846153846

    .line 126
    mul-double/2addr v11, v3

    .line 127
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->h()D

    .line 130
    move-result-wide v3

    .line 131
    mul-double/2addr v11, v3

    .line 132
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->i()D

    .line 135
    move-result-wide v3

    .line 136
    mul-double/2addr v11, v3

    .line 137
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->g()D

    .line 140
    move-result-wide v3

    .line 141
    div-double/2addr v1, v3

    .line 142
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->sin(D)D

    .line 145
    move-result-wide v3

    .line 146
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->cos(D)D

    .line 149
    move-result-wide v17

    .line 150
    const-wide v15, 0x3fd3851eb851eb85L    # 0.305

    .line 155
    add-double/2addr v15, v1

    .line 156
    const-wide/high16 v19, 0x4037000000000000L    # 23.0

    .line 158
    mul-double v15, v15, v19

    .line 160
    mul-double v23, v15, v13

    .line 162
    mul-double v19, v19, v11

    .line 164
    const-wide/high16 v15, 0x4026000000000000L    # 11.0

    .line 166
    invoke-static/range {v13 .. v20}, Lb0/g;->a(DDDD)D

    .line 169
    move-result-wide v11

    .line 170
    const-wide/high16 v15, 0x405b000000000000L    # 108.0

    .line 172
    mul-double/2addr v13, v15

    .line 173
    mul-double/2addr v13, v3

    .line 174
    add-double/2addr v13, v11

    .line 175
    div-double v23, v23, v13

    .line 177
    mul-double v17, v17, v23

    .line 179
    mul-double v25, v23, v3

    .line 181
    const-wide v3, 0x407cc00000000000L    # 460.0

    .line 186
    mul-double/2addr v1, v3

    .line 187
    const-wide v3, 0x407c300000000000L    # 451.0

    .line 192
    mul-double v3, v3, v17

    .line 194
    add-double/2addr v3, v1

    .line 195
    const-wide/high16 v11, 0x4072000000000000L    # 288.0

    .line 197
    mul-double v11, v11, v25

    .line 199
    add-double/2addr v11, v3

    .line 200
    const-wide v31, 0x4095ec0000000000L    # 1403.0

    .line 205
    div-double v11, v11, v31

    .line 207
    const-wide v3, 0x408bd80000000000L    # 891.0

    .line 212
    mul-double v3, v3, v17

    .line 214
    sub-double v29, v1, v3

    .line 216
    const-wide v27, 0x4070500000000000L    # 261.0

    .line 221
    invoke-static/range {v25 .. v32}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 224
    move-result-wide v3

    .line 225
    const-wide v13, 0x406b800000000000L    # 220.0

    .line 230
    mul-double v17, v17, v13

    .line 232
    sub-double v29, v1, v17

    .line 234
    const-wide v27, 0x40b89c0000000000L    # 6300.0

    .line 239
    invoke-static/range {v25 .. v32}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 242
    move-result-wide v1

    .line 243
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    .line 246
    move-result-wide v13

    .line 247
    const-wide v15, 0x403b2147ae147ae1L    # 27.13

    .line 252
    mul-double/2addr v13, v15

    .line 253
    invoke-static {v11, v12}, Ljava/lang/Math;->abs(D)D

    .line 256
    move-result-wide v17

    .line 257
    const-wide/high16 v19, 0x4079000000000000L    # 400.0

    .line 259
    sub-double v17, v19, v17

    .line 261
    div-double v13, v13, v17

    .line 263
    invoke-static {v6, v7, v13, v14}, Ljava/lang/Math;->max(DD)D

    .line 266
    move-result-wide v13

    .line 267
    invoke-static {v11, v12}, Ljava/lang/Math;->signum(D)D

    .line 270
    move-result-wide v11

    .line 271
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 274
    move-result-wide v17

    .line 275
    div-double v17, v9, v17

    .line 277
    mul-double v17, v17, v11

    .line 279
    const-wide v11, 0x40030c30c30c30c3L    # 2.380952380952381

    .line 284
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 287
    move-result-wide v13

    .line 288
    mul-double v13, v13, v17

    .line 290
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 293
    move-result-wide v17

    .line 294
    mul-double v17, v17, v15

    .line 296
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(D)D

    .line 299
    move-result-wide v23

    .line 300
    sub-double v23, v19, v23

    .line 302
    move v5, v8

    .line 303
    move-wide/from16 v25, v9

    .line 305
    div-double v8, v17, v23

    .line 307
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(DD)D

    .line 310
    move-result-wide v8

    .line 311
    invoke-static {v3, v4}, Ljava/lang/Math;->signum(D)D

    .line 314
    move-result-wide v3

    .line 315
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 318
    move-result-wide v17

    .line 319
    div-double v17, v25, v17

    .line 321
    mul-double v17, v17, v3

    .line 323
    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 326
    move-result-wide v3

    .line 327
    mul-double v3, v3, v17

    .line 329
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 332
    move-result-wide v8

    .line 333
    mul-double/2addr v8, v15

    .line 334
    invoke-static {v1, v2}, Ljava/lang/Math;->abs(D)D

    .line 337
    move-result-wide v15

    .line 338
    sub-double v19, v19, v15

    .line 340
    div-double v8, v8, v19

    .line 342
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(DD)D

    .line 345
    move-result-wide v6

    .line 346
    invoke-static {v1, v2}, Ljava/lang/Math;->signum(D)D

    .line 349
    move-result-wide v1

    .line 350
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->d()D

    .line 353
    move-result-wide v8

    .line 354
    div-double v9, v25, v8

    .line 356
    mul-double/2addr v9, v1

    .line 357
    invoke-static {v6, v7, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 360
    move-result-wide v1

    .line 361
    mul-double/2addr v1, v9

    .line 362
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 365
    move-result-object v6

    .line 366
    aget-wide v7, v6, v22

    .line 368
    div-double/2addr v13, v7

    .line 369
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 372
    move-result-object v6

    .line 373
    aget-wide v7, v6, v21

    .line 375
    div-double/2addr v3, v7

    .line 376
    invoke-virtual/range {p1 .. p1}, Lcom/google/android/material/color/utilities/v6;->j()[D

    .line 379
    move-result-object v6

    .line 380
    aget-wide v7, v6, v5

    .line 382
    div-double/2addr v1, v7

    .line 383
    sget-object v6, Lcom/google/android/material/color/utilities/b;->l:[[D

    .line 385
    aget-object v7, v6, v22

    .line 387
    aget-wide v8, v7, v22

    .line 389
    mul-double/2addr v8, v13

    .line 390
    aget-wide v10, v7, v21

    .line 392
    mul-double/2addr v10, v3

    .line 393
    add-double/2addr v10, v8

    .line 394
    aget-wide v8, v7, v5

    .line 396
    mul-double/2addr v8, v1

    .line 397
    add-double/2addr v8, v10

    .line 398
    aget-object v7, v6, v21

    .line 400
    aget-wide v10, v7, v22

    .line 402
    mul-double/2addr v10, v13

    .line 403
    aget-wide v15, v7, v21

    .line 405
    mul-double/2addr v15, v3

    .line 406
    add-double/2addr v15, v10

    .line 407
    aget-wide v10, v7, v5

    .line 409
    mul-double/2addr v10, v1

    .line 410
    add-double/2addr v10, v15

    .line 411
    aget-object v6, v6, v5

    .line 413
    aget-wide v15, v6, v22

    .line 415
    mul-double/2addr v13, v15

    .line 416
    aget-wide v15, v6, v21

    .line 418
    mul-double/2addr v3, v15

    .line 419
    add-double/2addr v3, v13

    .line 420
    aget-wide v12, v6, v5

    .line 422
    mul-double/2addr v1, v12

    .line 423
    add-double/2addr v1, v3

    .line 424
    if-eqz p2, :cond_2

    .line 426
    aput-wide v8, p2, v22

    .line 428
    aput-wide v10, p2, v21

    .line 430
    aput-wide v1, p2, v5

    .line 432
    return-object p2

    .line 433
    :cond_2
    const/4 v3, 0x3

    .line 434
    new-array v3, v3, [D

    .line 436
    aput-wide v8, v3, v22

    .line 438
    aput-wide v10, v3, v21

    .line 440
    aput-wide v1, v3, v5

    .line 442
    return-object v3
.end method
