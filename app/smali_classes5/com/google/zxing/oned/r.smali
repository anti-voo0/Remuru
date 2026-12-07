.class public abstract Lcom/google/zxing/oned/r;
.super Ljava/lang/Object;
.source "OneDReader.java"

# interfaces
.implements Lcom/google/zxing/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private d(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)",
            "Lcom/google/zxing/n;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/c;->e()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual/range {p1 .. p1}, Lcom/google/zxing/c;->d()I

    .line 10
    move-result v2

    .line 11
    new-instance v3, Lcom/google/zxing/common/a;

    .line 13
    invoke-direct {v3, v1}, Lcom/google/zxing/common/a;-><init>(I)V

    .line 16
    const/4 v5, 0x1

    .line 17
    if-eqz v0, :cond_0

    .line 19
    sget-object v6, Lcom/google/zxing/d;->TRY_HARDER:Lcom/google/zxing/d;

    .line 21
    invoke-interface {v0, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 27
    move v6, v5

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v6, 0x0

    .line 30
    :goto_0
    if-eqz v6, :cond_1

    .line 32
    const/16 v7, 0x8

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v7, 0x5

    .line 36
    :goto_1
    shr-int v7, v2, v7

    .line 38
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 41
    move-result v7

    .line 42
    if-eqz v6, :cond_2

    .line 44
    move v6, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v6, 0xf

    .line 48
    :goto_2
    div-int/lit8 v8, v2, 0x2

    .line 50
    const/4 v9, 0x0

    .line 51
    :goto_3
    if-ge v9, v6, :cond_7

    .line 53
    add-int/lit8 v10, v9, 0x1

    .line 55
    div-int/lit8 v11, v10, 0x2

    .line 57
    and-int/lit8 v9, v9, 0x1

    .line 59
    if-nez v9, :cond_3

    .line 61
    goto :goto_4

    .line 62
    :cond_3
    neg-int v11, v11

    .line 63
    :goto_4
    mul-int/2addr v11, v7

    .line 64
    add-int/2addr v11, v8

    .line 65
    if-ltz v11, :cond_7

    .line 67
    if-ge v11, v2, :cond_7

    .line 69
    move-object/from16 v9, p1

    .line 71
    :try_start_0
    invoke-virtual {v9, v11, v3}, Lcom/google/zxing/c;->c(ILcom/google/zxing/common/a;)Lcom/google/zxing/common/a;

    .line 74
    move-result-object v3
    :try_end_0
    .catch Lcom/google/zxing/NotFoundException; {:try_start_0 .. :try_end_0} :catch_5

    .line 75
    const/4 v12, 0x0

    .line 76
    :goto_5
    const/4 v13, 0x2

    .line 77
    if-ge v12, v13, :cond_6

    .line 79
    if-ne v12, v5, :cond_4

    .line 81
    invoke-virtual {v3}, Lcom/google/zxing/common/a;->p()V

    .line 84
    if-eqz v0, :cond_4

    .line 86
    sget-object v13, Lcom/google/zxing/d;->NEED_RESULT_POINT_CALLBACK:Lcom/google/zxing/d;

    .line 88
    invoke-interface {v0, v13}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 91
    move-result v14

    .line 92
    if-eqz v14, :cond_4

    .line 94
    new-instance v14, Ljava/util/EnumMap;

    .line 96
    const-class v15, Lcom/google/zxing/d;

    .line 98
    invoke-direct {v14, v15}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 101
    invoke-virtual {v14, v0}, Ljava/util/EnumMap;->putAll(Ljava/util/Map;)V

    .line 104
    invoke-virtual {v14, v13}, Ljava/util/EnumMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-object v0, v14

    .line 108
    :cond_4
    move-object/from16 v13, p0

    .line 110
    :try_start_1
    invoke-virtual {v13, v11, v3, v0}, Lcom/google/zxing/oned/r;->b(ILcom/google/zxing/common/a;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 113
    move-result-object v14

    .line 114
    if-ne v12, v5, :cond_5

    .line 116
    sget-object v15, Lcom/google/zxing/o;->ORIENTATION:Lcom/google/zxing/o;
    :try_end_1
    .catch Lcom/google/zxing/ReaderException; {:try_start_1 .. :try_end_1} :catch_3

    .line 118
    const/16 v16, 0xb4

    .line 120
    const/16 v17, 0x0

    .line 122
    :try_start_2
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v14, v15, v4}, Lcom/google/zxing/n;->j(Lcom/google/zxing/o;Ljava/lang/Object;)V

    .line 129
    invoke-virtual {v14}, Lcom/google/zxing/n;->f()[Lcom/google/zxing/p;

    .line 132
    move-result-object v4

    .line 133
    if-eqz v4, :cond_5

    .line 135
    new-instance v15, Lcom/google/zxing/p;
    :try_end_2
    .catch Lcom/google/zxing/ReaderException; {:try_start_2 .. :try_end_2} :catch_2

    .line 137
    move/from16 v16, v5

    .line 139
    int-to-float v5, v1

    .line 140
    :try_start_3
    aget-object v18, v4, v17

    .line 142
    invoke-virtual/range {v18 .. v18}, Lcom/google/zxing/p;->c()F

    .line 145
    move-result v18
    :try_end_3
    .catch Lcom/google/zxing/ReaderException; {:try_start_3 .. :try_end_3} :catch_1

    .line 146
    sub-float v18, v5, v18

    .line 148
    const/high16 v19, 0x3f800000    # 1.0f

    .line 150
    move-object/from16 p2, v0

    .line 152
    sub-float v0, v18, v19

    .line 154
    :try_start_4
    aget-object v18, v4, v17
    :try_end_4
    .catch Lcom/google/zxing/ReaderException; {:try_start_4 .. :try_end_4} :catch_0

    .line 156
    move/from16 v20, v1

    .line 158
    :try_start_5
    invoke-virtual/range {v18 .. v18}, Lcom/google/zxing/p;->d()F

    .line 161
    move-result v1

    .line 162
    invoke-direct {v15, v0, v1}, Lcom/google/zxing/p;-><init>(FF)V

    .line 165
    aput-object v15, v4, v17

    .line 167
    new-instance v0, Lcom/google/zxing/p;

    .line 169
    aget-object v1, v4, v16

    .line 171
    invoke-virtual {v1}, Lcom/google/zxing/p;->c()F

    .line 174
    move-result v1

    .line 175
    sub-float/2addr v5, v1

    .line 176
    sub-float v5, v5, v19

    .line 178
    aget-object v1, v4, v16

    .line 180
    invoke-virtual {v1}, Lcom/google/zxing/p;->d()F

    .line 183
    move-result v1

    .line 184
    invoke-direct {v0, v5, v1}, Lcom/google/zxing/p;-><init>(FF)V

    .line 187
    aput-object v0, v4, v16
    :try_end_5
    .catch Lcom/google/zxing/ReaderException; {:try_start_5 .. :try_end_5} :catch_4

    .line 189
    goto :goto_7

    .line 190
    :catch_0
    :goto_6
    move/from16 v20, v1

    .line 192
    goto :goto_8

    .line 193
    :catch_1
    move-object/from16 p2, v0

    .line 195
    goto :goto_6

    .line 196
    :catch_2
    move-object/from16 p2, v0

    .line 198
    move/from16 v20, v1

    .line 200
    move/from16 v16, v5

    .line 202
    goto :goto_8

    .line 203
    :catch_3
    move-object/from16 p2, v0

    .line 205
    move/from16 v20, v1

    .line 207
    move/from16 v16, v5

    .line 209
    const/16 v17, 0x0

    .line 211
    goto :goto_8

    .line 212
    :cond_5
    :goto_7
    return-object v14

    .line 213
    :catch_4
    :goto_8
    add-int/lit8 v12, v12, 0x1

    .line 215
    move-object/from16 v0, p2

    .line 217
    move/from16 v5, v16

    .line 219
    move/from16 v1, v20

    .line 221
    goto/16 :goto_5

    .line 223
    :catch_5
    :cond_6
    move-object/from16 v13, p0

    .line 225
    move/from16 v20, v1

    .line 227
    move/from16 v16, v5

    .line 229
    const/16 v17, 0x0

    .line 231
    move v9, v10

    .line 232
    move/from16 v5, v16

    .line 234
    move/from16 v1, v20

    .line 236
    goto/16 :goto_3

    .line 238
    :cond_7
    move-object/from16 v13, p0

    .line 240
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 243
    move-result-object v0

    .line 244
    throw v0
.end method

.method protected static e([I[IF)F
    .locals 9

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
    mul-float/2addr p2, v4

    .line 27
    const/4 v5, 0x0

    .line 28
    :goto_1
    if-ge v1, v0, :cond_4

    .line 30
    aget v6, p0, v1

    .line 32
    aget v7, p1, v1

    .line 34
    int-to-float v7, v7

    .line 35
    mul-float/2addr v7, v4

    .line 36
    int-to-float v6, v6

    .line 37
    cmpl-float v8, v6, v7

    .line 39
    if-lez v8, :cond_2

    .line 41
    sub-float/2addr v6, v7

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    sub-float v6, v7, v6

    .line 45
    :goto_2
    cmpl-float v7, v6, p2

    .line 47
    if-lez v7, :cond_3

    .line 49
    return v2

    .line 50
    :cond_3
    add-float/2addr v5, v6

    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 53
    goto :goto_1

    .line 54
    :cond_4
    div-float/2addr v5, v3

    .line 55
    return v5
.end method

.method protected static f(Lcom/google/zxing/common/a;I[I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p2, v1, v0, v1}, Ljava/util/Arrays;->fill([IIII)V

    .line 6
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 9
    move-result v2

    .line 10
    if-ge p1, v2, :cond_4

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    xor-int/2addr v3, v4

    .line 18
    :goto_0
    if-ge p1, v2, :cond_1

    .line 20
    invoke-virtual {p0, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 23
    move-result v5

    .line 24
    if-eq v5, v3, :cond_0

    .line 26
    aget v5, p2, v1

    .line 28
    add-int/2addr v5, v4

    .line 29
    aput v5, p2, v1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    if-eq v1, v0, :cond_1

    .line 36
    aput v4, p2, v1

    .line 38
    xor-int/lit8 v3, v3, 0x1

    .line 40
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-eq v1, v0, :cond_3

    .line 45
    sub-int/2addr v0, v4

    .line 46
    if-ne v1, v0, :cond_2

    .line 48
    if-ne p1, v2, :cond_2

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 54
    move-result-object p0

    .line 55
    throw p0

    .line 56
    :cond_3
    :goto_2
    return-void

    .line 57
    :cond_4
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 60
    move-result-object p0

    .line 61
    throw p0
.end method

.method protected static g(Lcom/google/zxing/common/a;I[I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p2

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 5
    move-result v1

    .line 6
    :cond_0
    :goto_0
    if-lez p1, :cond_1

    .line 8
    if-ltz v0, :cond_1

    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 12
    invoke-virtual {p0, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 15
    move-result v2

    .line 16
    if-eq v2, v1, :cond_0

    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 20
    xor-int/lit8 v1, v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    if-gez v0, :cond_2

    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 27
    invoke-static {p0, p1, p2}, Lcom/google/zxing/oned/r;->f(Lcom/google/zxing/common/a;I[I)V

    .line 30
    return-void

    .line 31
    :cond_2
    invoke-static {}, Lcom/google/zxing/NotFoundException;->a()Lcom/google/zxing/NotFoundException;

    .line 34
    move-result-object p0

    .line 35
    throw p0
.end method


# virtual methods
.method public a(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/zxing/c;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)",
            "Lcom/google/zxing/n;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/google/zxing/oned/r;->d(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 4
    move-result-object p1
    :try_end_0
    .catch Lcom/google/zxing/NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    move-exception v0

    .line 7
    if-eqz p2, :cond_2

    .line 9
    sget-object v1, Lcom/google/zxing/d;->TRY_HARDER:Lcom/google/zxing/d;

    .line 11
    invoke-interface {p2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 17
    invoke-virtual {p1}, Lcom/google/zxing/c;->g()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    invoke-virtual {p1}, Lcom/google/zxing/c;->h()Lcom/google/zxing/c;

    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p0, p1, p2}, Lcom/google/zxing/oned/r;->d(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2}, Lcom/google/zxing/n;->e()Ljava/util/Map;

    .line 34
    move-result-object v0

    .line 35
    const/16 v1, 0x10e

    .line 37
    if-eqz v0, :cond_0

    .line 39
    sget-object v2, Lcom/google/zxing/o;->ORIENTATION:Lcom/google/zxing/o;

    .line 41
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 47
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/Integer;

    .line 53
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 56
    move-result v0

    .line 57
    add-int/2addr v0, v1

    .line 58
    rem-int/lit16 v1, v0, 0x168

    .line 60
    :cond_0
    sget-object v0, Lcom/google/zxing/o;->ORIENTATION:Lcom/google/zxing/o;

    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p2, v0, v1}, Lcom/google/zxing/n;->j(Lcom/google/zxing/o;Ljava/lang/Object;)V

    .line 69
    invoke-virtual {p2}, Lcom/google/zxing/n;->f()[Lcom/google/zxing/p;

    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_1

    .line 75
    invoke-virtual {p1}, Lcom/google/zxing/c;->d()I

    .line 78
    move-result p1

    .line 79
    const/4 v1, 0x0

    .line 80
    :goto_0
    array-length v2, v0

    .line 81
    if-ge v1, v2, :cond_1

    .line 83
    new-instance v2, Lcom/google/zxing/p;

    .line 85
    int-to-float v3, p1

    .line 86
    aget-object v4, v0, v1

    .line 88
    invoke-virtual {v4}, Lcom/google/zxing/p;->d()F

    .line 91
    move-result v4

    .line 92
    sub-float/2addr v3, v4

    .line 93
    const/high16 v4, 0x3f800000    # 1.0f

    .line 95
    sub-float/2addr v3, v4

    .line 96
    aget-object v4, v0, v1

    .line 98
    invoke-virtual {v4}, Lcom/google/zxing/p;->c()F

    .line 101
    move-result v4

    .line 102
    invoke-direct {v2, v3, v4}, Lcom/google/zxing/p;-><init>(FF)V

    .line 105
    aput-object v2, v0, v1

    .line 107
    add-int/lit8 v1, v1, 0x1

    .line 109
    goto :goto_0

    .line 110
    :cond_1
    return-object p2

    .line 111
    :cond_2
    throw v0
.end method

.method public abstract b(ILcom/google/zxing/common/a;Ljava/util/Map;)Lcom/google/zxing/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/google/zxing/common/a;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/d;",
            "*>;)",
            "Lcom/google/zxing/n;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;,
            Lcom/google/zxing/ChecksumException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation
.end method

.method public c(Lcom/google/zxing/c;)Lcom/google/zxing/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/NotFoundException;,
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/google/zxing/oned/r;->a(Lcom/google/zxing/c;Ljava/util/Map;)Lcom/google/zxing/n;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public reset()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
