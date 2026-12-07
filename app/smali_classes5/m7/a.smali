.class public final Lm7/a;
.super Ljava/lang/Object;
.source "Detector.java"


# static fields
.field private static final a:[I

.field private static final b:[I

.field private static final c:F = 0.42f

.field private static final d:F = 0.8f

.field private static final e:[I

.field private static final f:[I

.field private static final g:I = 0x3

.field private static final h:I = 0x5

.field private static final i:I = 0x19

.field private static final j:I = 0x5

.field private static final k:I = 0xa


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x4

    .line 5
    filled-new-array {v2, v3, v0, v1}, [I

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lm7/a;->a:[I

    .line 11
    const/4 v0, 0x7

    .line 12
    const/4 v1, 0x3

    .line 13
    const/4 v2, 0x6

    .line 14
    const/4 v3, 0x2

    .line 15
    filled-new-array {v2, v3, v0, v1}, [I

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lm7/a;->b:[I

    .line 21
    const/16 v0, 0x8

    .line 23
    new-array v0, v0, [I

    .line 25
    fill-array-data v0, :array_0

    .line 28
    sput-object v0, Lm7/a;->e:[I

    .line 30
    const/16 v0, 0x9

    .line 32
    new-array v0, v0, [I

    .line 34
    fill-array-data v0, :array_1

    .line 37
    sput-object v0, Lm7/a;->f:[I

    .line 39
    return-void

    .line 25
    nop

    :array_0
    .array-data 4
        0x8
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x3
    .end array-data

    .line 34
    :array_1
    .array-data 4
        0x7
        0x1
        0x1
        0x3
        0x1
        0x1
        0x1
        0x2
        0x1
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a([Lcom/google/zxing/p;[Lcom/google/zxing/p;[I)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p2

    .line 3
    if-ge v0, v1, :cond_0

    .line 5
    aget v1, p2, v0

    .line 7
    aget-object v2, p1, v0

    .line 9
    aput-object v2, p0, v1

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void
.end method

.method private static b(ZLcom/google/zxing/common/b;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/google/zxing/common/b;",
            ")",
            "Ljava/util/List<",
            "[",
            "Lcom/google/zxing/p;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    move v3, v2

    .line 9
    :goto_0
    move v4, v3

    .line 10
    :goto_1
    invoke-virtual {p1}, Lcom/google/zxing/common/b;->h()I

    .line 13
    move-result v5

    .line 14
    if-ge v2, v5, :cond_5

    .line 16
    invoke-static {p1, v2, v3}, Lm7/a;->f(Lcom/google/zxing/common/b;II)[Lcom/google/zxing/p;

    .line 19
    move-result-object v3

    .line 20
    aget-object v5, v3, v1

    .line 22
    const/4 v6, 0x1

    .line 23
    if-nez v5, :cond_3

    .line 25
    const/4 v5, 0x3

    .line 26
    aget-object v7, v3, v5

    .line 28
    if-nez v7, :cond_3

    .line 30
    if-eqz v4, :cond_5

    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 35
    move-result v3

    .line 36
    move v4, v1

    .line 37
    :cond_0
    :goto_2
    if-ge v4, v3, :cond_2

    .line 39
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v7

    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 45
    check-cast v7, [Lcom/google/zxing/p;

    .line 47
    aget-object v8, v7, v6

    .line 49
    if-eqz v8, :cond_1

    .line 51
    int-to-float v2, v2

    .line 52
    invoke-virtual {v8}, Lcom/google/zxing/p;->d()F

    .line 55
    move-result v8

    .line 56
    invoke-static {v2, v8}, Ljava/lang/Math;->max(FF)F

    .line 59
    move-result v2

    .line 60
    float-to-int v2, v2

    .line 61
    :cond_1
    aget-object v7, v7, v5

    .line 63
    if-eqz v7, :cond_0

    .line 65
    invoke-virtual {v7}, Lcom/google/zxing/p;->d()F

    .line 68
    move-result v7

    .line 69
    float-to-int v7, v7

    .line 70
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    .line 73
    move-result v2

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    add-int/lit8 v2, v2, 0x5

    .line 77
    move v3, v1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    if-eqz p0, :cond_5

    .line 84
    const/4 v2, 0x2

    .line 85
    aget-object v4, v3, v2

    .line 87
    if-eqz v4, :cond_4

    .line 89
    invoke-virtual {v4}, Lcom/google/zxing/p;->c()F

    .line 92
    move-result v4

    .line 93
    float-to-int v4, v4

    .line 94
    aget-object v2, v3, v2

    .line 96
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 99
    move-result v2

    .line 100
    :goto_3
    float-to-int v2, v2

    .line 101
    move v3, v4

    .line 102
    move v4, v6

    .line 103
    goto :goto_1

    .line 104
    :cond_4
    const/4 v2, 0x4

    .line 105
    aget-object v4, v3, v2

    .line 107
    invoke-virtual {v4}, Lcom/google/zxing/p;->c()F

    .line 110
    move-result v4

    .line 111
    float-to-int v4, v4

    .line 112
    aget-object v2, v3, v2

    .line 114
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 117
    move-result v2

    .line 118
    goto :goto_3

    .line 119
    :cond_5
    return-object v0
.end method

.method public static c(Lcom/google/zxing/c;Ljava/util/Map;Z)Lm7/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;Z)",
            "Lm7/b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/c;->b()Lcom/google/zxing/common/b;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p2, p0}, Lm7/a;->b(ZLcom/google/zxing/common/b;)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0}, Lcom/google/zxing/common/b;->c()Lcom/google/zxing/common/b;

    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/google/zxing/common/b;->o()V

    .line 25
    invoke-static {p2, p0}, Lm7/a;->b(ZLcom/google/zxing/common/b;)Ljava/util/List;

    .line 28
    move-result-object p1

    .line 29
    :cond_0
    new-instance p2, Lm7/b;

    .line 31
    invoke-direct {p2, p0, p1}, Lm7/b;-><init>(Lcom/google/zxing/common/b;Ljava/util/List;)V

    .line 34
    return-object p2
.end method

.method private static d(Lcom/google/zxing/common/b;III[I[I)[I
    .locals 8

    .prologue
    .line 1
    array-length v0, p5

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p5, v1, v0, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 6
    move v0, v1

    .line 7
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/google/zxing/common/b;->e(II)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    if-lez p1, :cond_0

    .line 15
    add-int/lit8 v2, v0, 0x1

    .line 17
    const/4 v3, 0x3

    .line 18
    if-ge v0, v3, :cond_0

    .line 20
    add-int/lit8 p1, p1, -0x1

    .line 22
    move v0, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    array-length v0, p4

    .line 25
    move v2, p1

    .line 26
    move v3, v1

    .line 27
    move v4, v3

    .line 28
    :goto_1
    const v5, 0x3ed70a3d    # 0.42f

    .line 31
    const/4 v6, 0x1

    .line 32
    if-ge p1, p3, :cond_4

    .line 34
    invoke-virtual {p0, p1, p2}, Lcom/google/zxing/common/b;->e(II)Z

    .line 37
    move-result v7

    .line 38
    if-eq v7, v4, :cond_1

    .line 40
    aget v5, p5, v3

    .line 42
    add-int/2addr v5, v6

    .line 43
    aput v5, p5, v3

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    add-int/lit8 v7, v0, -0x1

    .line 48
    if-ne v3, v7, :cond_3

    .line 50
    invoke-static {p5, p4}, Lm7/a;->g([I[I)F

    .line 53
    move-result v7

    .line 54
    cmpg-float v5, v7, v5

    .line 56
    if-gez v5, :cond_2

    .line 58
    filled-new-array {v2, p1}, [I

    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_2
    aget v5, p5, v1

    .line 65
    aget v7, p5, v6

    .line 67
    add-int/2addr v5, v7

    .line 68
    add-int/2addr v2, v5

    .line 69
    add-int/lit8 v5, v3, -0x1

    .line 71
    const/4 v7, 0x2

    .line 72
    invoke-static {p5, v7, p5, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 75
    aput v1, p5, v5

    .line 77
    aput v1, p5, v3

    .line 79
    add-int/lit8 v3, v3, -0x1

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 84
    :goto_2
    aput v6, p5, v3

    .line 86
    xor-int/lit8 v4, v4, 0x1

    .line 88
    :goto_3
    add-int/lit8 p1, p1, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    sub-int/2addr v0, v6

    .line 92
    if-ne v3, v0, :cond_5

    .line 94
    invoke-static {p5, p4}, Lm7/a;->g([I[I)F

    .line 97
    move-result p0

    .line 98
    cmpg-float p0, p0, v5

    .line 100
    if-gez p0, :cond_5

    .line 102
    sub-int/2addr p1, v6

    .line 103
    filled-new-array {v2, p1}, [I

    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_5
    const/4 p0, 0x0

    .line 109
    return-object p0
.end method

.method private static e(Lcom/google/zxing/common/b;IIII[I)[Lcom/google/zxing/p;
    .locals 13

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [Lcom/google/zxing/p;

    .line 4
    move-object/from16 v5, p5

    .line 6
    array-length v1, v5

    .line 7
    new-array v6, v1, [I

    .line 9
    move/from16 v3, p3

    .line 11
    :goto_0
    const/4 v7, 0x1

    .line 12
    const/4 v8, 0x0

    .line 13
    if-ge v3, p1, :cond_2

    .line 15
    move-object v1, p0

    .line 16
    move v4, p2

    .line 17
    move/from16 v2, p4

    .line 19
    invoke-static/range {v1 .. v6}, Lm7/a;->d(Lcom/google/zxing/common/b;III[I[I)[I

    .line 22
    move-result-object v9

    .line 23
    if-eqz v9, :cond_1

    .line 25
    move-object v10, v9

    .line 26
    :goto_1
    move v9, v3

    .line 27
    if-lez v9, :cond_0

    .line 29
    add-int/lit8 v3, v9, -0x1

    .line 31
    move-object v1, p0

    .line 32
    move v4, p2

    .line 33
    move/from16 v2, p4

    .line 35
    move-object/from16 v5, p5

    .line 37
    invoke-static/range {v1 .. v6}, Lm7/a;->d(Lcom/google/zxing/common/b;III[I[I)[I

    .line 40
    move-result-object v11

    .line 41
    if-eqz v11, :cond_0

    .line 43
    move-object v10, v11

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    new-instance v1, Lcom/google/zxing/p;

    .line 47
    aget v2, v10, v8

    .line 49
    int-to-float v2, v2

    .line 50
    int-to-float v3, v9

    .line 51
    invoke-direct {v1, v2, v3}, Lcom/google/zxing/p;-><init>(FF)V

    .line 54
    aput-object v1, v0, v8

    .line 56
    new-instance v1, Lcom/google/zxing/p;

    .line 58
    aget v2, v10, v7

    .line 60
    int-to-float v2, v2

    .line 61
    invoke-direct {v1, v2, v3}, Lcom/google/zxing/p;-><init>(FF)V

    .line 64
    aput-object v1, v0, v7

    .line 66
    move v1, v7

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    add-int/lit8 v3, v3, 0x5

    .line 70
    move-object/from16 v5, p5

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    move v9, v3

    .line 74
    move v1, v8

    .line 75
    :goto_2
    add-int/lit8 v2, v9, 0x1

    .line 77
    if-eqz v1, :cond_5

    .line 79
    const/4 v10, 0x2

    .line 80
    new-array v1, v10, [I

    .line 82
    aget-object v3, v0, v8

    .line 84
    invoke-virtual {v3}, Lcom/google/zxing/p;->c()F

    .line 87
    move-result v3

    .line 88
    float-to-int v3, v3

    .line 89
    aput v3, v1, v8

    .line 91
    aget-object v3, v0, v7

    .line 93
    invoke-virtual {v3}, Lcom/google/zxing/p;->c()F

    .line 96
    move-result v3

    .line 97
    float-to-int v3, v3

    .line 98
    aput v3, v1, v7

    .line 100
    move-object v11, v1

    .line 101
    move v3, v2

    .line 102
    move v12, v8

    .line 103
    :goto_3
    if-ge v3, p1, :cond_4

    .line 105
    aget v2, v11, v8

    .line 107
    move-object v1, p0

    .line 108
    move v4, p2

    .line 109
    move-object/from16 v5, p5

    .line 111
    invoke-static/range {v1 .. v6}, Lm7/a;->d(Lcom/google/zxing/common/b;III[I[I)[I

    .line 114
    move-result-object v2

    .line 115
    if-eqz v2, :cond_3

    .line 117
    aget v1, v11, v8

    .line 119
    aget v4, v2, v8

    .line 121
    sub-int/2addr v1, v4

    .line 122
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 125
    move-result v1

    .line 126
    const/4 v4, 0x5

    .line 127
    if-ge v1, v4, :cond_3

    .line 129
    aget v1, v11, v7

    .line 131
    aget v5, v2, v7

    .line 133
    sub-int/2addr v1, v5

    .line 134
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 137
    move-result v1

    .line 138
    if-ge v1, v4, :cond_3

    .line 140
    move-object v11, v2

    .line 141
    move v12, v8

    .line 142
    goto :goto_4

    .line 143
    :cond_3
    const/16 v1, 0x19

    .line 145
    if-gt v12, v1, :cond_4

    .line 147
    add-int/lit8 v12, v12, 0x1

    .line 149
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 151
    goto :goto_3

    .line 152
    :cond_4
    add-int/2addr v12, v7

    .line 153
    sub-int v2, v3, v12

    .line 155
    new-instance p0, Lcom/google/zxing/p;

    .line 157
    aget p1, v11, v8

    .line 159
    int-to-float p1, p1

    .line 160
    int-to-float v1, v2

    .line 161
    invoke-direct {p0, p1, v1}, Lcom/google/zxing/p;-><init>(FF)V

    .line 164
    aput-object p0, v0, v10

    .line 166
    new-instance p0, Lcom/google/zxing/p;

    .line 168
    aget p1, v11, v7

    .line 170
    int-to-float p1, p1

    .line 171
    invoke-direct {p0, p1, v1}, Lcom/google/zxing/p;-><init>(FF)V

    .line 174
    const/4 p1, 0x3

    .line 175
    aput-object p0, v0, p1

    .line 177
    :cond_5
    sub-int/2addr v2, v9

    .line 178
    const/16 p0, 0xa

    .line 180
    if-ge v2, p0, :cond_6

    .line 182
    const/4 p0, 0x0

    .line 183
    invoke-static {v0, p0}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    :cond_6
    return-object v0
.end method

.method private static f(Lcom/google/zxing/common/b;II)[Lcom/google/zxing/p;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/common/b;->h()I

    .line 4
    move-result v1

    .line 5
    invoke-virtual {p0}, Lcom/google/zxing/common/b;->l()I

    .line 8
    move-result v2

    .line 9
    const/16 v0, 0x8

    .line 11
    new-array v6, v0, [Lcom/google/zxing/p;

    .line 13
    sget-object v5, Lm7/a;->e:[I

    .line 15
    move-object v0, p0

    .line 16
    move v3, p1

    .line 17
    move v4, p2

    .line 18
    invoke-static/range {v0 .. v5}, Lm7/a;->e(Lcom/google/zxing/common/b;IIII[I)[Lcom/google/zxing/p;

    .line 21
    move-result-object p0

    .line 22
    sget-object p1, Lm7/a;->a:[I

    .line 24
    invoke-static {v6, p0, p1}, Lm7/a;->a([Lcom/google/zxing/p;[Lcom/google/zxing/p;[I)V

    .line 27
    const/4 p0, 0x4

    .line 28
    aget-object p1, v6, p0

    .line 30
    if-eqz p1, :cond_0

    .line 32
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 35
    move-result p1

    .line 36
    float-to-int p2, p1

    .line 37
    aget-object p0, v6, p0

    .line 39
    invoke-virtual {p0}, Lcom/google/zxing/p;->d()F

    .line 42
    move-result p0

    .line 43
    float-to-int p1, p0

    .line 44
    move v3, p1

    .line 45
    move v4, p2

    .line 46
    :cond_0
    sget-object v5, Lm7/a;->f:[I

    .line 48
    invoke-static/range {v0 .. v5}, Lm7/a;->e(Lcom/google/zxing/common/b;IIII[I)[Lcom/google/zxing/p;

    .line 51
    move-result-object p0

    .line 52
    sget-object p1, Lm7/a;->b:[I

    .line 54
    invoke-static {v6, p0, p1}, Lm7/a;->a([Lcom/google/zxing/p;[Lcom/google/zxing/p;[I)V

    .line 57
    return-object v6
.end method

.method private static g([I[I)F
    .locals 10

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    move v4, v3

    .line 6
    :goto_0
    if-ge v2, v0, :cond_0

    .line 8
    aget v5, p0, v2

    .line 10
    add-int/2addr v3, v5

    .line 11
    aget v5, p1, v2

    .line 13
    add-int/2addr v4, v5

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 19
    if-ge v3, v4, :cond_1

    .line 21
    return v2

    .line 22
    :cond_1
    int-to-float v3, v3

    .line 23
    int-to-float v4, v4

    .line 24
    div-float v4, v3, v4

    .line 26
    const v5, 0x3f4ccccd    # 0.8f

    .line 29
    mul-float/2addr v5, v4

    .line 30
    const/4 v6, 0x0

    .line 31
    :goto_1
    if-ge v1, v0, :cond_4

    .line 33
    aget v7, p0, v1

    .line 35
    aget v8, p1, v1

    .line 37
    int-to-float v8, v8

    .line 38
    mul-float/2addr v8, v4

    .line 39
    int-to-float v7, v7

    .line 40
    cmpl-float v9, v7, v8

    .line 42
    if-lez v9, :cond_2

    .line 44
    sub-float/2addr v7, v8

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    sub-float v7, v8, v7

    .line 48
    :goto_2
    cmpl-float v8, v7, v5

    .line 50
    if-lez v8, :cond_3

    .line 52
    return v2

    .line 53
    :cond_3
    add-float/2addr v6, v7

    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    div-float/2addr v6, v3

    .line 58
    return v6
.end method
