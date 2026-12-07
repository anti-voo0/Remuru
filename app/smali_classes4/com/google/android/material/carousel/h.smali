.class final Lcom/google/android/material/carousel/h;
.super Ljava/lang/Object;
.source "CarouselStrategyHelper.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(FFI)F
    .locals 1

    .prologue
    .line 1
    add-int/lit8 p2, p2, -0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 7
    move-result p2

    .line 8
    int-to-float p2, p2

    .line 9
    mul-float/2addr p2, p1

    .line 10
    add-float/2addr p2, p0

    .line 11
    return p2
.end method

.method static b(FFI)F
    .locals 0

    .prologue
    .line 1
    if-lez p2, :cond_0

    .line 3
    const/high16 p2, 0x40000000    # 2.0f

    .line 5
    div-float/2addr p1, p2

    .line 6
    add-float/2addr p1, p0

    .line 7
    return p1

    .line 8
    :cond_0
    return p0
.end method

.method static c(Landroid/content/Context;FILcom/google/android/material/carousel/a;)Lcom/google/android/material/carousel/k;
    .locals 21
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/carousel/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    invoke-static/range {p0 .. p0}, Lcom/google/android/material/carousel/h;->f(Landroid/content/Context;)F

    .line 10
    move-result v3

    .line 11
    add-float/2addr v3, v0

    .line 12
    iget v4, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 14
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    .line 17
    move-result v8

    .line 18
    const/high16 v3, 0x40000000    # 2.0f

    .line 20
    div-float v4, v8, v3

    .line 22
    const/4 v5, 0x0

    .line 23
    sub-float v6, v5, v4

    .line 25
    iget v7, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 27
    iget v9, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 29
    invoke-static {v5, v7, v9}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 32
    move-result v11

    .line 33
    iget v7, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 35
    iget v9, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 37
    int-to-float v9, v9

    .line 38
    div-float/2addr v9, v3

    .line 39
    float-to-double v9, v9

    .line 40
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 43
    move-result-wide v9

    .line 44
    double-to-int v9, v9

    .line 45
    invoke-static {v11, v7, v9}, Lcom/google/android/material/carousel/h;->a(FFI)F

    .line 48
    move-result v7

    .line 49
    iget v9, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 51
    iget v10, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 53
    invoke-static {v5, v7, v9, v10}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 56
    move-result v5

    .line 57
    iget v7, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 59
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 61
    invoke-static {v5, v7, v9}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 64
    move-result v12

    .line 65
    iget v7, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 67
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 69
    int-to-float v9, v9

    .line 70
    div-float/2addr v9, v3

    .line 71
    float-to-double v9, v9

    .line 72
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 75
    move-result-wide v9

    .line 76
    double-to-int v9, v9

    .line 77
    invoke-static {v12, v7, v9}, Lcom/google/android/material/carousel/h;->a(FFI)F

    .line 80
    move-result v7

    .line 81
    iget v9, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 83
    iget v10, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 85
    invoke-static {v5, v7, v9, v10}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 88
    move-result v5

    .line 89
    iget v7, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 91
    iget v9, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 93
    invoke-static {v5, v7, v9}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 96
    move-result v13

    .line 97
    iget v7, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 99
    iget v9, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 101
    invoke-static {v13, v7, v9}, Lcom/google/android/material/carousel/h;->a(FFI)F

    .line 104
    move-result v7

    .line 105
    iget v9, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 107
    iget v10, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 109
    invoke-static {v5, v7, v9, v10}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 112
    move-result v5

    .line 113
    iget v7, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 115
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 117
    invoke-static {v5, v7, v9}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 120
    move-result v14

    .line 121
    iget v7, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 123
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 125
    int-to-float v9, v9

    .line 126
    div-float/2addr v9, v3

    .line 127
    float-to-double v9, v9

    .line 128
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 131
    move-result-wide v9

    .line 132
    double-to-int v9, v9

    .line 133
    invoke-static {v14, v7, v9}, Lcom/google/android/material/carousel/h;->a(FFI)F

    .line 136
    move-result v7

    .line 137
    iget v9, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 139
    iget v10, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 141
    invoke-static {v5, v7, v9, v10}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 144
    move-result v5

    .line 145
    iget v7, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 147
    iget v9, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 149
    invoke-static {v5, v7, v9}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 152
    move-result v20

    .line 153
    int-to-float v5, v1

    .line 154
    add-float/2addr v4, v5

    .line 155
    iget v5, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 157
    invoke-static {v8, v5, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 160
    move-result v7

    .line 161
    iget v5, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 163
    iget v9, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 165
    invoke-static {v5, v9, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 168
    move-result v17

    .line 169
    iget v5, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 171
    iget v9, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 173
    invoke-static {v5, v9, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 176
    move-result v16

    .line 177
    new-instance v15, Lcom/google/android/material/carousel/k$b;

    .line 179
    iget v0, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 181
    invoke-direct {v15, v0, v1}, Lcom/google/android/material/carousel/k$b;-><init>(FI)V

    .line 184
    const/4 v9, 0x0

    .line 185
    const/4 v10, 0x1

    .line 186
    move-object v5, v15

    .line 187
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 190
    iget v0, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 192
    if-lez v0, :cond_0

    .line 194
    move v1, v13

    .line 195
    iget v13, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 197
    int-to-float v0, v0

    .line 198
    div-float/2addr v0, v3

    .line 199
    float-to-double v5, v0

    .line 200
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 203
    move-result-wide v5

    .line 204
    double-to-int v0, v5

    .line 205
    move-object v5, v15

    .line 206
    const/4 v15, 0x0

    .line 207
    move-object v10, v5

    .line 208
    move v5, v14

    .line 209
    move v14, v0

    .line 210
    move v0, v12

    .line 211
    move/from16 v12, v17

    .line 213
    invoke-virtual/range {v10 .. v15}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 216
    move-object v15, v10

    .line 217
    move v6, v12

    .line 218
    goto :goto_0

    .line 219
    :cond_0
    move v0, v12

    .line 220
    move v1, v13

    .line 221
    move v5, v14

    .line 222
    move/from16 v6, v17

    .line 224
    :goto_0
    iget v9, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 226
    if-lez v9, :cond_1

    .line 228
    move-object v12, v15

    .line 229
    iget v15, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 231
    int-to-float v9, v9

    .line 232
    div-float/2addr v9, v3

    .line 233
    float-to-double v9, v9

    .line 234
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 237
    move-result-wide v9

    .line 238
    double-to-int v9, v9

    .line 239
    const/16 v17, 0x0

    .line 241
    move v13, v0

    .line 242
    move/from16 v14, v16

    .line 244
    move/from16 v16, v9

    .line 246
    invoke-virtual/range {v12 .. v17}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 249
    move-object v15, v12

    .line 250
    move v0, v14

    .line 251
    goto :goto_1

    .line 252
    :cond_1
    move/from16 v0, v16

    .line 254
    :goto_1
    iget v9, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 256
    iget v10, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 258
    const/16 v18, 0x1

    .line 260
    move-object v12, v15

    .line 261
    const/4 v15, 0x0

    .line 262
    move v14, v1

    .line 263
    move/from16 v16, v9

    .line 265
    move/from16 v17, v10

    .line 267
    move-object v13, v12

    .line 268
    invoke-virtual/range {v13 .. v18}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 271
    move-object v15, v13

    .line 272
    iget v1, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 274
    if-lez v1, :cond_2

    .line 276
    iget v9, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 278
    int-to-float v1, v1

    .line 279
    div-float/2addr v1, v3

    .line 280
    float-to-double v10, v1

    .line 281
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 284
    move-result-wide v10

    .line 285
    double-to-int v1, v10

    .line 286
    const/16 v19, 0x0

    .line 288
    move/from16 v16, v0

    .line 290
    move/from16 v18, v1

    .line 292
    move/from16 v17, v9

    .line 294
    move-object v14, v15

    .line 295
    move v15, v5

    .line 296
    invoke-virtual/range {v14 .. v19}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 299
    move-object v15, v14

    .line 300
    :cond_2
    iget v0, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 302
    if-lez v0, :cond_3

    .line 304
    iget v1, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 306
    int-to-float v0, v0

    .line 307
    div-float/2addr v0, v3

    .line 308
    float-to-double v2, v0

    .line 309
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 312
    move-result-wide v2

    .line 313
    double-to-int v0, v2

    .line 314
    move/from16 v16, v20

    .line 316
    const/16 v20, 0x0

    .line 318
    move/from16 v19, v0

    .line 320
    move/from16 v18, v1

    .line 322
    move/from16 v17, v6

    .line 324
    invoke-virtual/range {v15 .. v20}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 327
    :cond_3
    invoke-virtual {v15, v4, v7, v8}, Lcom/google/android/material/carousel/k$b;->a(FFF)Lcom/google/android/material/carousel/k$b;

    .line 330
    invoke-virtual {v15}, Lcom/google/android/material/carousel/k$b;->i()Lcom/google/android/material/carousel/k;

    .line 333
    move-result-object v0

    .line 334
    return-object v0
.end method

.method static d(Landroid/content/Context;FILcom/google/android/material/carousel/a;I)Lcom/google/android/material/carousel/k;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/carousel/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p4, v0, :cond_0

    .line 4
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/carousel/h;->c(Landroid/content/Context;FILcom/google/android/material/carousel/a;)Lcom/google/android/material/carousel/k;

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0, p1, p2, p3}, Lcom/google/android/material/carousel/h;->e(Landroid/content/Context;FILcom/google/android/material/carousel/a;)Lcom/google/android/material/carousel/k;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method static e(Landroid/content/Context;FILcom/google/android/material/carousel/a;)Lcom/google/android/material/carousel/k;
    .locals 22
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/carousel/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    invoke-static/range {p0 .. p0}, Lcom/google/android/material/carousel/h;->f(Landroid/content/Context;)F

    .line 10
    move-result v3

    .line 11
    add-float/2addr v3, v0

    .line 12
    iget v4, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 14
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    .line 17
    move-result v8

    .line 18
    const/high16 v3, 0x40000000    # 2.0f

    .line 20
    div-float v3, v8, v3

    .line 22
    const/4 v4, 0x0

    .line 23
    sub-float v6, v4, v3

    .line 25
    iget v5, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 27
    iget v7, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 29
    invoke-static {v4, v5, v7}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 32
    move-result v11

    .line 33
    iget v5, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 35
    iget v7, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 37
    invoke-static {v11, v5, v7}, Lcom/google/android/material/carousel/h;->a(FFI)F

    .line 40
    move-result v5

    .line 41
    iget v7, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 43
    iget v9, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 45
    invoke-static {v4, v5, v7, v9}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 48
    move-result v4

    .line 49
    iget v5, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 51
    iget v7, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 53
    invoke-static {v4, v5, v7}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 56
    move-result v15

    .line 57
    iget v5, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 59
    iget v7, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 61
    invoke-static {v4, v15, v5, v7}, Lcom/google/android/material/carousel/h;->j(FFFI)F

    .line 64
    move-result v4

    .line 65
    iget v5, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 67
    iget v7, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 69
    invoke-static {v4, v5, v7}, Lcom/google/android/material/carousel/h;->b(FFI)F

    .line 72
    move-result v17

    .line 73
    int-to-float v4, v1

    .line 74
    add-float/2addr v4, v3

    .line 75
    iget v3, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 77
    invoke-static {v8, v3, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 80
    move-result v7

    .line 81
    iget v3, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 83
    iget v5, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 85
    invoke-static {v3, v5, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 88
    move-result v18

    .line 89
    iget v3, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 91
    iget v5, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 93
    invoke-static {v3, v5, v0}, Lcom/google/android/material/carousel/g;->b(FFF)F

    .line 96
    move-result v0

    .line 97
    new-instance v5, Lcom/google/android/material/carousel/k$b;

    .line 99
    iget v3, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 101
    invoke-direct {v5, v3, v1}, Lcom/google/android/material/carousel/k$b;-><init>(FI)V

    .line 104
    const/4 v9, 0x0

    .line 105
    const/4 v10, 0x1

    .line 106
    invoke-virtual/range {v5 .. v10}, Lcom/google/android/material/carousel/k$b;->d(FFFZZ)Lcom/google/android/material/carousel/k$b;

    .line 109
    move-object/from16 v16, v5

    .line 111
    iget v12, v2, Lcom/google/android/material/carousel/a;->f:F

    .line 113
    iget v13, v2, Lcom/google/android/material/carousel/a;->g:I

    .line 115
    const/4 v14, 0x1

    .line 116
    move v10, v11

    .line 117
    const/4 v11, 0x0

    .line 118
    move-object/from16 v9, v16

    .line 120
    invoke-virtual/range {v9 .. v14}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 123
    move-object v5, v9

    .line 124
    iget v1, v2, Lcom/google/android/material/carousel/a;->d:I

    .line 126
    if-lez v1, :cond_0

    .line 128
    iget v1, v2, Lcom/google/android/material/carousel/a;->e:F

    .line 130
    invoke-virtual {v5, v15, v0, v1}, Lcom/google/android/material/carousel/k$b;->b(FFF)Lcom/google/android/material/carousel/k$b;

    .line 133
    :cond_0
    iget v0, v2, Lcom/google/android/material/carousel/a;->c:I

    .line 135
    if-lez v0, :cond_1

    .line 137
    iget v1, v2, Lcom/google/android/material/carousel/a;->b:F

    .line 139
    const/16 v21, 0x0

    .line 141
    move/from16 v20, v0

    .line 143
    move/from16 v19, v1

    .line 145
    move-object/from16 v16, v5

    .line 147
    invoke-virtual/range {v16 .. v21}, Lcom/google/android/material/carousel/k$b;->h(FFFIZ)Lcom/google/android/material/carousel/k$b;

    .line 150
    :cond_1
    invoke-virtual {v5, v4, v7, v8}, Lcom/google/android/material/carousel/k$b;->a(FFF)Lcom/google/android/material/carousel/k$b;

    .line 153
    invoke-virtual {v5}, Lcom/google/android/material/carousel/k$b;->i()Lcom/google/android/material/carousel/k;

    .line 156
    move-result-object v0

    .line 157
    return-object v0
.end method

.method static f(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->I1:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method static g(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->K1:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method static h(Landroid/content/Context;)F
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object p0

    .line 5
    sget v0, Lk5/a$f;->L1:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method static i([I)I
    .locals 4

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/high16 v1, -0x80000000

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v0, :cond_1

    .line 7
    aget v3, p0, v2

    .line 9
    if-le v3, v1, :cond_0

    .line 11
    move v1, v3

    .line 12
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    return v1
.end method

.method static j(FFFI)F
    .locals 0

    .prologue
    .line 1
    if-lez p3, :cond_0

    .line 3
    const/high16 p0, 0x40000000    # 2.0f

    .line 5
    div-float/2addr p2, p0

    .line 6
    add-float/2addr p2, p1

    .line 7
    return p2

    .line 8
    :cond_0
    return p0
.end method
