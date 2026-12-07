.class public final Lj7/a;
.super Ljava/lang/Object;
.source "Detector.java"


# instance fields
.field private final a:Lcom/google/zxing/common/b;

.field private final b:Lh7/c;


# direct methods
.method public constructor <init>(Lcom/google/zxing/common/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 6
    new-instance v0, Lh7/c;

    .line 8
    invoke-direct {v0, p1}, Lh7/c;-><init>(Lcom/google/zxing/common/b;)V

    .line 11
    iput-object v0, p0, Lj7/a;->b:Lh7/c;

    .line 13
    return-void
.end method

.method private a([Lcom/google/zxing/p;)Lcom/google/zxing/p;
    .locals 12

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v0, p1, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    aget-object v2, p1, v1

    .line 7
    const/4 v3, 0x2

    .line 8
    aget-object v4, p1, v3

    .line 10
    const/4 v5, 0x3

    .line 11
    aget-object p1, p1, v5

    .line 13
    invoke-direct {p0, v0, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 16
    move-result v5

    .line 17
    invoke-direct {p0, v2, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 20
    move-result v6

    .line 21
    add-int/2addr v6, v1

    .line 22
    shl-int/2addr v6, v3

    .line 23
    invoke-static {v0, v2, v6}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 26
    move-result-object v6

    .line 27
    add-int/2addr v5, v1

    .line 28
    shl-int/lit8 v3, v5, 0x2

    .line 30
    invoke-static {v4, v2, v3}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 33
    move-result-object v3

    .line 34
    invoke-direct {p0, v6, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 37
    move-result v5

    .line 38
    invoke-direct {p0, v3, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 41
    move-result v7

    .line 42
    new-instance v8, Lcom/google/zxing/p;

    .line 44
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 47
    move-result v9

    .line 48
    invoke-virtual {v4}, Lcom/google/zxing/p;->c()F

    .line 51
    move-result v10

    .line 52
    invoke-virtual {v2}, Lcom/google/zxing/p;->c()F

    .line 55
    move-result v11

    .line 56
    sub-float/2addr v10, v11

    .line 57
    add-int/2addr v5, v1

    .line 58
    int-to-float v5, v5

    .line 59
    div-float/2addr v10, v5

    .line 60
    add-float/2addr v10, v9

    .line 61
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 64
    move-result v9

    .line 65
    invoke-virtual {v4}, Lcom/google/zxing/p;->d()F

    .line 68
    move-result v4

    .line 69
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 72
    move-result v11

    .line 73
    sub-float/2addr v4, v11

    .line 74
    div-float/2addr v4, v5

    .line 75
    add-float/2addr v4, v9

    .line 76
    invoke-direct {v8, v10, v4}, Lcom/google/zxing/p;-><init>(FF)V

    .line 79
    new-instance v4, Lcom/google/zxing/p;

    .line 81
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 84
    move-result v5

    .line 85
    invoke-virtual {v0}, Lcom/google/zxing/p;->c()F

    .line 88
    move-result v9

    .line 89
    invoke-virtual {v2}, Lcom/google/zxing/p;->c()F

    .line 92
    move-result v10

    .line 93
    sub-float/2addr v9, v10

    .line 94
    add-int/2addr v7, v1

    .line 95
    int-to-float v1, v7

    .line 96
    div-float/2addr v9, v1

    .line 97
    add-float/2addr v9, v5

    .line 98
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 101
    move-result p1

    .line 102
    invoke-virtual {v0}, Lcom/google/zxing/p;->d()F

    .line 105
    move-result v0

    .line 106
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 109
    move-result v2

    .line 110
    sub-float/2addr v0, v2

    .line 111
    div-float/2addr v0, v1

    .line 112
    add-float/2addr v0, p1

    .line 113
    invoke-direct {v4, v9, v0}, Lcom/google/zxing/p;-><init>(FF)V

    .line 116
    invoke-direct {p0, v8}, Lj7/a;->e(Lcom/google/zxing/p;)Z

    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_1

    .line 122
    invoke-direct {p0, v4}, Lj7/a;->e(Lcom/google/zxing/p;)Z

    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_0

    .line 128
    goto :goto_1

    .line 129
    :cond_0
    const/4 p1, 0x0

    .line 130
    return-object p1

    .line 131
    :cond_1
    invoke-direct {p0, v4}, Lj7/a;->e(Lcom/google/zxing/p;)Z

    .line 134
    move-result p1

    .line 135
    if-nez p1, :cond_2

    .line 137
    goto :goto_0

    .line 138
    :cond_2
    invoke-direct {p0, v6, v8}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 141
    move-result p1

    .line 142
    invoke-direct {p0, v3, v8}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 145
    move-result v0

    .line 146
    add-int/2addr p1, v0

    .line 147
    invoke-direct {p0, v6, v4}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 150
    move-result v0

    .line 151
    invoke-direct {p0, v3, v4}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 154
    move-result v1

    .line 155
    add-int/2addr v0, v1

    .line 156
    if-le p1, v0, :cond_3

    .line 158
    :goto_0
    return-object v8

    .line 159
    :cond_3
    :goto_1
    return-object v4
.end method

.method private c([Lcom/google/zxing/p;)[Lcom/google/zxing/p;
    .locals 12

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v1, p1, v0

    .line 4
    const/4 v2, 0x1

    .line 5
    aget-object v3, p1, v2

    .line 7
    const/4 v4, 0x3

    .line 8
    aget-object v5, p1, v4

    .line 10
    const/4 v6, 0x2

    .line 11
    aget-object p1, p1, v6

    .line 13
    invoke-direct {p0, v1, v3}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 16
    move-result v7

    .line 17
    invoke-direct {p0, v3, v5}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 20
    move-result v8

    .line 21
    invoke-direct {p0, v5, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 24
    move-result v9

    .line 25
    invoke-direct {p0, p1, v1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 28
    move-result v10

    .line 29
    const/4 v11, 0x4

    .line 30
    new-array v11, v11, [Lcom/google/zxing/p;

    .line 32
    aput-object p1, v11, v0

    .line 34
    aput-object v1, v11, v2

    .line 36
    aput-object v3, v11, v6

    .line 38
    aput-object v5, v11, v4

    .line 40
    if-le v7, v8, :cond_0

    .line 42
    aput-object v1, v11, v0

    .line 44
    aput-object v3, v11, v2

    .line 46
    aput-object v5, v11, v6

    .line 48
    aput-object p1, v11, v4

    .line 50
    move v7, v8

    .line 51
    :cond_0
    if-le v7, v9, :cond_1

    .line 53
    aput-object v3, v11, v0

    .line 55
    aput-object v5, v11, v2

    .line 57
    aput-object p1, v11, v6

    .line 59
    aput-object v1, v11, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    move v9, v7

    .line 63
    :goto_0
    if-le v9, v10, :cond_2

    .line 65
    aput-object v5, v11, v0

    .line 67
    aput-object p1, v11, v2

    .line 69
    aput-object v1, v11, v6

    .line 71
    aput-object v3, v11, v4

    .line 73
    :cond_2
    return-object v11
.end method

.method private d([Lcom/google/zxing/p;)[Lcom/google/zxing/p;
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v1, p1, v0

    .line 4
    const/4 v2, 0x1

    .line 5
    aget-object v3, p1, v2

    .line 7
    const/4 v4, 0x2

    .line 8
    aget-object v5, p1, v4

    .line 10
    const/4 v6, 0x3

    .line 11
    aget-object v7, p1, v6

    .line 13
    invoke-direct {p0, v1, v7}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 16
    move-result v8

    .line 17
    add-int/2addr v8, v2

    .line 18
    shl-int/2addr v8, v4

    .line 19
    invoke-static {v3, v5, v8}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 22
    move-result-object v9

    .line 23
    invoke-static {v5, v3, v8}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 26
    move-result-object v8

    .line 27
    invoke-direct {p0, v9, v1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 30
    move-result v9

    .line 31
    invoke-direct {p0, v8, v7}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 34
    move-result v8

    .line 35
    if-ge v9, v8, :cond_0

    .line 37
    aput-object v1, p1, v0

    .line 39
    aput-object v3, p1, v2

    .line 41
    aput-object v5, p1, v4

    .line 43
    aput-object v7, p1, v6

    .line 45
    return-object p1

    .line 46
    :cond_0
    aput-object v3, p1, v0

    .line 48
    aput-object v5, p1, v2

    .line 50
    aput-object v7, p1, v4

    .line 52
    aput-object v1, p1, v6

    .line 54
    return-object p1
.end method

.method private e(Lcom/google/zxing/p;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    if-ltz v0, :cond_0

    .line 10
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 13
    move-result v0

    .line 14
    iget-object v2, p0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 16
    invoke-virtual {v2}, Lcom/google/zxing/common/b;->l()I

    .line 19
    move-result v2

    .line 20
    int-to-float v2, v2

    .line 21
    cmpg-float v0, v0, v2

    .line 23
    if-gez v0, :cond_0

    .line 25
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 28
    move-result v0

    .line 29
    cmpl-float v0, v0, v1

    .line 31
    if-lez v0, :cond_0

    .line 33
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 36
    move-result p1

    .line 37
    iget-object v0, p0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 39
    invoke-virtual {v0}, Lcom/google/zxing/common/b;->h()I

    .line 42
    move-result v0

    .line 43
    int-to-float v0, v0

    .line 44
    cmpg-float p1, p1, v0

    .line 46
    if-gez p1, :cond_0

    .line 48
    const/4 p1, 0x1

    .line 49
    return p1

    .line 50
    :cond_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method private static f(Lcom/google/zxing/p;FF)Lcom/google/zxing/p;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/p;->c()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/zxing/p;->d()F

    .line 8
    move-result p0

    .line 9
    cmpg-float p1, v0, p1

    .line 11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 13
    if-gez p1, :cond_0

    .line 15
    sub-float/2addr v0, v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    add-float/2addr v0, v1

    .line 18
    :goto_0
    cmpg-float p1, p0, p2

    .line 20
    if-gez p1, :cond_1

    .line 22
    sub-float/2addr p0, v1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    add-float/2addr p0, v1

    .line 25
    :goto_1
    new-instance p1, Lcom/google/zxing/p;

    .line 27
    invoke-direct {p1, v0, p0}, Lcom/google/zxing/p;-><init>(FF)V

    .line 30
    return-object p1
.end method

.method private static g(Lcom/google/zxing/common/b;Lcom/google/zxing/p;Lcom/google/zxing/p;Lcom/google/zxing/p;Lcom/google/zxing/p;II)Lcom/google/zxing/common/b;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/zxing/common/i;->b()Lcom/google/zxing/common/i;

    .line 4
    move-result-object v1

    .line 5
    move/from16 v3, p5

    .line 7
    int-to-float v0, v3

    .line 8
    const/high16 v2, 0x3f000000    # 0.5f

    .line 10
    sub-float v7, v0, v2

    .line 12
    move/from16 v4, p6

    .line 14
    int-to-float v0, v4

    .line 15
    sub-float v10, v0, v2

    .line 17
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/p;->c()F

    .line 20
    move-result v13

    .line 21
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/p;->d()F

    .line 24
    move-result v14

    .line 25
    invoke-virtual/range {p4 .. p4}, Lcom/google/zxing/p;->c()F

    .line 28
    move-result v15

    .line 29
    invoke-virtual/range {p4 .. p4}, Lcom/google/zxing/p;->d()F

    .line 32
    move-result v16

    .line 33
    invoke-virtual/range {p3 .. p3}, Lcom/google/zxing/p;->c()F

    .line 36
    move-result v17

    .line 37
    invoke-virtual/range {p3 .. p3}, Lcom/google/zxing/p;->d()F

    .line 40
    move-result v18

    .line 41
    invoke-virtual/range {p2 .. p2}, Lcom/google/zxing/p;->c()F

    .line 44
    move-result v19

    .line 45
    invoke-virtual/range {p2 .. p2}, Lcom/google/zxing/p;->d()F

    .line 48
    move-result v20

    .line 49
    const/high16 v8, 0x3f000000    # 0.5f

    .line 51
    const/high16 v11, 0x3f000000    # 0.5f

    .line 53
    const/high16 v5, 0x3f000000    # 0.5f

    .line 55
    const/high16 v6, 0x3f000000    # 0.5f

    .line 57
    move v9, v7

    .line 58
    move v12, v10

    .line 59
    move-object/from16 v2, p0

    .line 61
    invoke-virtual/range {v1 .. v20}, Lcom/google/zxing/common/i;->c(Lcom/google/zxing/common/b;IIFFFFFFFFFFFFFFFF)Lcom/google/zxing/common/b;

    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method

.method private static h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/zxing/p;->c()F

    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    add-int/lit8 p2, p2, 0x1

    .line 12
    int-to-float p2, p2

    .line 13
    div-float/2addr v0, p2

    .line 14
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 17
    move-result p1

    .line 18
    invoke-virtual {p0}, Lcom/google/zxing/p;->d()F

    .line 21
    move-result v1

    .line 22
    sub-float/2addr p1, v1

    .line 23
    div-float/2addr p1, p2

    .line 24
    new-instance p2, Lcom/google/zxing/p;

    .line 26
    invoke-virtual {p0}, Lcom/google/zxing/p;->c()F

    .line 29
    move-result v1

    .line 30
    add-float/2addr v1, v0

    .line 31
    invoke-virtual {p0}, Lcom/google/zxing/p;->d()F

    .line 34
    move-result p0

    .line 35
    add-float/2addr p0, p1

    .line 36
    invoke-direct {p2, v1, p0}, Lcom/google/zxing/p;-><init>(FF)V

    .line 39
    return-object p2
.end method

.method private i([Lcom/google/zxing/p;)[Lcom/google/zxing/p;
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-object v0, p1, v0

    .line 4
    const/4 v1, 0x1

    .line 5
    aget-object v2, p1, v1

    .line 7
    const/4 v3, 0x2

    .line 8
    aget-object v4, p1, v3

    .line 10
    const/4 v5, 0x3

    .line 11
    aget-object p1, p1, v5

    .line 13
    invoke-direct {p0, v0, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 16
    move-result v5

    .line 17
    add-int/2addr v5, v1

    .line 18
    invoke-direct {p0, v4, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 21
    move-result v6

    .line 22
    add-int/2addr v6, v1

    .line 23
    shl-int/2addr v6, v3

    .line 24
    invoke-static {v0, v2, v6}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 27
    move-result-object v6

    .line 28
    shl-int/2addr v5, v3

    .line 29
    invoke-static {v4, v2, v5}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 32
    move-result-object v5

    .line 33
    invoke-direct {p0, v6, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 36
    move-result v6

    .line 37
    add-int/lit8 v7, v6, 0x1

    .line 39
    invoke-direct {p0, v5, p1}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 42
    move-result v5

    .line 43
    add-int/lit8 v8, v5, 0x1

    .line 45
    and-int/lit8 v9, v7, 0x1

    .line 47
    if-ne v9, v1, :cond_0

    .line 49
    add-int/lit8 v7, v6, 0x2

    .line 51
    :cond_0
    and-int/lit8 v6, v8, 0x1

    .line 53
    if-ne v6, v1, :cond_1

    .line 55
    add-int/lit8 v8, v5, 0x2

    .line 57
    :cond_1
    invoke-virtual {v0}, Lcom/google/zxing/p;->c()F

    .line 60
    move-result v1

    .line 61
    invoke-virtual {v2}, Lcom/google/zxing/p;->c()F

    .line 64
    move-result v5

    .line 65
    add-float/2addr v5, v1

    .line 66
    invoke-virtual {v4}, Lcom/google/zxing/p;->c()F

    .line 69
    move-result v1

    .line 70
    add-float/2addr v1, v5

    .line 71
    invoke-virtual {p1}, Lcom/google/zxing/p;->c()F

    .line 74
    move-result v5

    .line 75
    add-float/2addr v5, v1

    .line 76
    const/high16 v1, 0x40800000    # 4.0f

    .line 78
    div-float/2addr v5, v1

    .line 79
    invoke-virtual {v0}, Lcom/google/zxing/p;->d()F

    .line 82
    move-result v6

    .line 83
    invoke-virtual {v2}, Lcom/google/zxing/p;->d()F

    .line 86
    move-result v9

    .line 87
    add-float/2addr v9, v6

    .line 88
    invoke-virtual {v4}, Lcom/google/zxing/p;->d()F

    .line 91
    move-result v6

    .line 92
    add-float/2addr v6, v9

    .line 93
    invoke-virtual {p1}, Lcom/google/zxing/p;->d()F

    .line 96
    move-result v9

    .line 97
    add-float/2addr v9, v6

    .line 98
    div-float/2addr v9, v1

    .line 99
    invoke-static {v0, v5, v9}, Lj7/a;->f(Lcom/google/zxing/p;FF)Lcom/google/zxing/p;

    .line 102
    move-result-object v0

    .line 103
    invoke-static {v2, v5, v9}, Lj7/a;->f(Lcom/google/zxing/p;FF)Lcom/google/zxing/p;

    .line 106
    move-result-object v1

    .line 107
    invoke-static {v4, v5, v9}, Lj7/a;->f(Lcom/google/zxing/p;FF)Lcom/google/zxing/p;

    .line 110
    move-result-object v2

    .line 111
    invoke-static {p1, v5, v9}, Lj7/a;->f(Lcom/google/zxing/p;FF)Lcom/google/zxing/p;

    .line 114
    move-result-object p1

    .line 115
    shl-int/lit8 v4, v8, 0x2

    .line 117
    invoke-static {v0, v1, v4}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 120
    move-result-object v5

    .line 121
    shl-int/lit8 v3, v7, 0x2

    .line 123
    invoke-static {v5, p1, v3}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 126
    move-result-object v5

    .line 127
    invoke-static {v1, v0, v4}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 130
    move-result-object v6

    .line 131
    invoke-static {v6, v2, v3}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 134
    move-result-object v6

    .line 135
    invoke-static {v2, p1, v4}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 138
    move-result-object v7

    .line 139
    invoke-static {v7, v1, v3}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 142
    move-result-object v1

    .line 143
    invoke-static {p1, v2, v4}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 146
    move-result-object p1

    .line 147
    invoke-static {p1, v0, v3}, Lj7/a;->h(Lcom/google/zxing/p;Lcom/google/zxing/p;I)Lcom/google/zxing/p;

    .line 150
    move-result-object p1

    .line 151
    filled-new-array {v5, v6, v1, p1}, [Lcom/google/zxing/p;

    .line 154
    move-result-object p1

    .line 155
    return-object p1
.end method

.method private j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/p;->c()F

    .line 6
    move-result v1

    .line 7
    float-to-int v1, v1

    .line 8
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/p;->d()F

    .line 11
    move-result v2

    .line 12
    float-to-int v2, v2

    .line 13
    invoke-virtual/range {p2 .. p2}, Lcom/google/zxing/p;->c()F

    .line 16
    move-result v3

    .line 17
    float-to-int v3, v3

    .line 18
    invoke-virtual/range {p2 .. p2}, Lcom/google/zxing/p;->d()F

    .line 21
    move-result v4

    .line 22
    float-to-int v4, v4

    .line 23
    sub-int v5, v4, v2

    .line 25
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 28
    move-result v5

    .line 29
    sub-int v6, v3, v1

    .line 31
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 34
    move-result v6

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x1

    .line 37
    if-le v5, v6, :cond_0

    .line 39
    move v5, v8

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v5, v7

    .line 42
    :goto_0
    if-eqz v5, :cond_1

    .line 44
    move/from16 v16, v2

    .line 46
    move v2, v1

    .line 47
    move/from16 v1, v16

    .line 49
    move/from16 v16, v4

    .line 51
    move v4, v3

    .line 52
    move/from16 v3, v16

    .line 54
    :cond_1
    sub-int v6, v3, v1

    .line 56
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 59
    move-result v6

    .line 60
    sub-int v9, v4, v2

    .line 62
    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    .line 65
    move-result v9

    .line 66
    neg-int v10, v6

    .line 67
    div-int/lit8 v10, v10, 0x2

    .line 69
    const/4 v11, -0x1

    .line 70
    if-ge v2, v4, :cond_2

    .line 72
    move v12, v8

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move v12, v11

    .line 75
    :goto_1
    if-ge v1, v3, :cond_3

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    move v8, v11

    .line 79
    :goto_2
    iget-object v11, v0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 81
    if-eqz v5, :cond_4

    .line 83
    move v13, v2

    .line 84
    goto :goto_3

    .line 85
    :cond_4
    move v13, v1

    .line 86
    :goto_3
    if-eqz v5, :cond_5

    .line 88
    move v14, v1

    .line 89
    goto :goto_4

    .line 90
    :cond_5
    move v14, v2

    .line 91
    :goto_4
    invoke-virtual {v11, v13, v14}, Lcom/google/zxing/common/b;->e(II)Z

    .line 94
    move-result v11

    .line 95
    :goto_5
    if-eq v1, v3, :cond_b

    .line 97
    iget-object v13, v0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 99
    if-eqz v5, :cond_6

    .line 101
    move v14, v2

    .line 102
    goto :goto_6

    .line 103
    :cond_6
    move v14, v1

    .line 104
    :goto_6
    if-eqz v5, :cond_7

    .line 106
    move v15, v1

    .line 107
    goto :goto_7

    .line 108
    :cond_7
    move v15, v2

    .line 109
    :goto_7
    invoke-virtual {v13, v14, v15}, Lcom/google/zxing/common/b;->e(II)Z

    .line 112
    move-result v13

    .line 113
    if-eq v13, v11, :cond_8

    .line 115
    add-int/lit8 v7, v7, 0x1

    .line 117
    move v11, v13

    .line 118
    :cond_8
    add-int/2addr v10, v9

    .line 119
    if-lez v10, :cond_a

    .line 121
    if-eq v2, v4, :cond_9

    .line 123
    add-int/2addr v2, v12

    .line 124
    sub-int/2addr v10, v6

    .line 125
    goto :goto_8

    .line 126
    :cond_9
    return v7

    .line 127
    :cond_a
    :goto_8
    add-int/2addr v1, v8

    .line 128
    goto :goto_5

    .line 129
    :cond_b
    return v7
.end method


# virtual methods
.method public b()Lcom/google/zxing/common/g;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lj7/a;->b:Lh7/c;

    .line 3
    invoke-virtual {v0}, Lh7/c;->c()[Lcom/google/zxing/p;

    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lj7/a;->c([Lcom/google/zxing/p;)[Lcom/google/zxing/p;

    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lj7/a;->d([Lcom/google/zxing/p;)[Lcom/google/zxing/p;

    .line 14
    invoke-direct {p0, v0}, Lj7/a;->a([Lcom/google/zxing/p;)Lcom/google/zxing/p;

    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x3

    .line 19
    aput-object v1, v0, v2

    .line 21
    if-eqz v1, :cond_3

    .line 23
    invoke-direct {p0, v0}, Lj7/a;->i([Lcom/google/zxing/p;)[Lcom/google/zxing/p;

    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v4, v0, v1

    .line 30
    const/4 v1, 0x1

    .line 31
    aget-object v5, v0, v1

    .line 33
    const/4 v3, 0x2

    .line 34
    aget-object v6, v0, v3

    .line 36
    aget-object v7, v0, v2

    .line 38
    invoke-direct {p0, v4, v7}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 41
    move-result v0

    .line 42
    add-int/lit8 v2, v0, 0x1

    .line 44
    invoke-direct {p0, v6, v7}, Lj7/a;->j(Lcom/google/zxing/p;Lcom/google/zxing/p;)I

    .line 47
    move-result v8

    .line 48
    add-int/lit8 v9, v8, 0x1

    .line 50
    and-int/lit8 v10, v2, 0x1

    .line 52
    if-ne v10, v1, :cond_0

    .line 54
    add-int/lit8 v2, v0, 0x2

    .line 56
    :cond_0
    and-int/lit8 v0, v9, 0x1

    .line 58
    if-ne v0, v1, :cond_1

    .line 60
    add-int/lit8 v9, v8, 0x2

    .line 62
    :cond_1
    mul-int/lit8 v0, v2, 0x4

    .line 64
    mul-int/lit8 v1, v9, 0x7

    .line 66
    if-ge v0, v1, :cond_2

    .line 68
    mul-int/lit8 v0, v9, 0x4

    .line 70
    mul-int/lit8 v1, v2, 0x7

    .line 72
    if-ge v0, v1, :cond_2

    .line 74
    invoke-static {v2, v9}, Ljava/lang/Math;->max(II)I

    .line 77
    move-result v2

    .line 78
    move v8, v2

    .line 79
    move v9, v8

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    move v8, v2

    .line 82
    :goto_0
    iget-object v3, p0, Lj7/a;->a:Lcom/google/zxing/common/b;

    .line 84
    invoke-static/range {v3 .. v9}, Lj7/a;->g(Lcom/google/zxing/common/b;Lcom/google/zxing/p;Lcom/google/zxing/p;Lcom/google/zxing/p;Lcom/google/zxing/p;II)Lcom/google/zxing/common/b;

    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lcom/google/zxing/common/g;

    .line 90
    filled-new-array {v4, v5, v6, v7}, [Lcom/google/zxing/p;

    .line 93
    move-result-object v2

    .line 94
    invoke-direct {v1, v0, v2}, Lcom/google/zxing/common/g;-><init>(Lcom/google/zxing/common/b;[Lcom/google/zxing/p;)V

    .line 97
    return-object v1

    .line 98
    :cond_3
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 101
    move-result-object v0

    .line 102
    throw v0
.end method
