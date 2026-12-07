.class public Landroidx/core/content/res/a;
.super Ljava/lang/Object;
.source "CamColor.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# static fields
.field private static final j:F = 0.2f

.field private static final k:F = 1.0f

.field private static final l:F = 0.4f

.field private static final m:F = 0.01f


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F

.field private final e:F

.field private final f:F

.field private final g:F

.field private final h:F

.field private final i:F


# direct methods
.method constructor <init>(FFFFFFFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/core/content/res/a;->a:F

    .line 6
    iput p2, p0, Landroidx/core/content/res/a;->b:F

    .line 8
    iput p3, p0, Landroidx/core/content/res/a;->c:F

    .line 10
    iput p4, p0, Landroidx/core/content/res/a;->d:F

    .line 12
    iput p5, p0, Landroidx/core/content/res/a;->e:F

    .line 14
    iput p6, p0, Landroidx/core/content/res/a;->f:F

    .line 16
    iput p7, p0, Landroidx/core/content/res/a;->g:F

    .line 18
    iput p8, p0, Landroidx/core/content/res/a;->h:F

    .line 20
    iput p9, p0, Landroidx/core/content/res/a;->i:F

    .line 22
    return-void
.end method

.method private static b(FFF)Landroidx/core/content/res/a;
    .locals 13
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = Infinity
            toInclusive = false
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 100.0
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x42c80000    # 100.0f

    .line 4
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 6
    const/4 v3, 0x0

    .line 7
    move v5, v0

    .line 8
    move-object v4, v3

    .line 9
    move v3, v2

    .line 10
    :goto_0
    sub-float v6, v5, v1

    .line 12
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 15
    move-result v6

    .line 16
    const v7, 0x3c23d70a    # 0.01f

    .line 19
    cmpl-float v6, v6, v7

    .line 21
    if-lez v6, :cond_3

    .line 23
    const/high16 v6, 0x40000000    # 2.0f

    .line 25
    invoke-static {v1, v5, v6, v5}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 28
    move-result v6

    .line 29
    sget-object v7, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 31
    invoke-static {v6, p1, p0, v7}, Landroidx/core/content/res/a;->f(FFFLandroidx/core/content/res/o;)Landroidx/core/content/res/a;

    .line 34
    move-result-object v8

    .line 35
    invoke-virtual {v8, v7}, Landroidx/core/content/res/a;->s(Landroidx/core/content/res/o;)I

    .line 38
    move-result v8

    .line 39
    invoke-static {v8}, Landroidx/core/content/res/b;->b(I)F

    .line 42
    move-result v9

    .line 43
    sub-float v10, p2, v9

    .line 45
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 48
    move-result v10

    .line 49
    const v11, 0x3e4ccccd    # 0.2f

    .line 52
    cmpg-float v11, v10, v11

    .line 54
    if-gez v11, :cond_0

    .line 56
    invoke-static {v8}, Landroidx/core/content/res/a;->c(I)Landroidx/core/content/res/a;

    .line 59
    move-result-object v8

    .line 60
    iget v11, v8, Landroidx/core/content/res/a;->c:F

    .line 62
    iget v12, v8, Landroidx/core/content/res/a;->b:F

    .line 64
    invoke-static {v11, v12, p0, v7}, Landroidx/core/content/res/a;->f(FFFLandroidx/core/content/res/o;)Landroidx/core/content/res/a;

    .line 67
    move-result-object v7

    .line 68
    invoke-virtual {v8, v7}, Landroidx/core/content/res/a;->a(Landroidx/core/content/res/a;)F

    .line 71
    move-result v7

    .line 72
    const/high16 v11, 0x3f800000    # 1.0f

    .line 74
    cmpg-float v11, v7, v11

    .line 76
    if-gtz v11, :cond_0

    .line 78
    move v3, v7

    .line 79
    move-object v4, v8

    .line 80
    move v2, v10

    .line 81
    :cond_0
    cmpl-float v7, v2, v0

    .line 83
    if-nez v7, :cond_1

    .line 85
    cmpl-float v7, v3, v0

    .line 87
    if-nez v7, :cond_1

    .line 89
    return-object v4

    .line 90
    :cond_1
    cmpg-float v7, v9, p2

    .line 92
    if-gez v7, :cond_2

    .line 94
    move v5, v6

    .line 95
    goto :goto_0

    .line 96
    :cond_2
    move v1, v6

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    return-object v4
.end method

.method static c(I)Landroidx/core/content/res/a;
    .locals 14
    .param p0    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [F

    .line 4
    const/4 v1, 0x3

    .line 5
    new-array v2, v1, [F

    .line 7
    sget-object v3, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 9
    invoke-static {p0, v3, v0, v2}, Landroidx/core/content/res/a;->d(ILandroidx/core/content/res/o;[F[F)V

    .line 12
    new-instance v4, Landroidx/core/content/res/a;

    .line 14
    const/4 p0, 0x0

    .line 15
    aget v5, v2, p0

    .line 17
    const/4 v3, 0x1

    .line 18
    aget v6, v2, v3

    .line 20
    aget v7, v0, p0

    .line 22
    aget v8, v0, v3

    .line 24
    const/4 p0, 0x2

    .line 25
    aget v9, v0, p0

    .line 27
    aget v10, v0, v1

    .line 29
    const/4 p0, 0x4

    .line 30
    aget v11, v0, p0

    .line 32
    const/4 p0, 0x5

    .line 33
    aget v12, v0, p0

    .line 35
    const/4 p0, 0x6

    .line 36
    aget v13, v0, p0

    .line 38
    invoke-direct/range {v4 .. v13}, Landroidx/core/content/res/a;-><init>(FFFFFFFFF)V

    .line 41
    return-object v4
.end method

.method static d(ILandroidx/core/content/res/o;[F[F)V
    .locals 21
    .param p0    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p2    # [F
        .annotation build Landroidx/annotation/e1;
            value = 0x7L
        .end annotation
    .end param
    .param p3    # [F
        .annotation build Landroidx/annotation/e1;
            value = 0x3L
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    invoke-static {v0, v1}, Landroidx/core/content/res/b;->f(I[F)V

    .line 8
    sget-object v0, Landroidx/core/content/res/b;->a:[[F

    .line 10
    const/4 v2, 0x0

    .line 11
    aget v3, v1, v2

    .line 13
    aget-object v4, v0, v2

    .line 15
    aget v5, v4, v2

    .line 17
    mul-float/2addr v5, v3

    .line 18
    const/4 v6, 0x1

    .line 19
    aget v7, v1, v6

    .line 21
    aget v8, v4, v6

    .line 23
    mul-float/2addr v8, v7

    .line 24
    add-float/2addr v8, v5

    .line 25
    const/4 v5, 0x2

    .line 26
    aget v9, v1, v5

    .line 28
    aget v4, v4, v5

    .line 30
    mul-float/2addr v4, v9

    .line 31
    add-float/2addr v4, v8

    .line 32
    aget-object v8, v0, v6

    .line 34
    aget v10, v8, v2

    .line 36
    mul-float/2addr v10, v3

    .line 37
    aget v11, v8, v6

    .line 39
    mul-float/2addr v11, v7

    .line 40
    add-float/2addr v11, v10

    .line 41
    aget v8, v8, v5

    .line 43
    mul-float/2addr v8, v9

    .line 44
    add-float/2addr v8, v11

    .line 45
    aget-object v0, v0, v5

    .line 47
    aget v10, v0, v2

    .line 49
    mul-float/2addr v3, v10

    .line 50
    aget v10, v0, v6

    .line 52
    mul-float/2addr v7, v10

    .line 53
    add-float/2addr v7, v3

    .line 54
    aget v0, v0, v5

    .line 56
    mul-float/2addr v9, v0

    .line 57
    add-float/2addr v9, v7

    .line 58
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 61
    move-result-object v0

    .line 62
    aget v0, v0, v2

    .line 64
    mul-float/2addr v0, v4

    .line 65
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 68
    move-result-object v3

    .line 69
    aget v3, v3, v6

    .line 71
    mul-float/2addr v3, v8

    .line 72
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 75
    move-result-object v4

    .line 76
    aget v4, v4, v5

    .line 78
    mul-float/2addr v4, v9

    .line 79
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 82
    move-result v7

    .line 83
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 86
    move-result v8

    .line 87
    mul-float/2addr v8, v7

    .line 88
    float-to-double v7, v8

    .line 89
    const-wide/high16 v9, 0x4059000000000000L    # 100.0

    .line 91
    div-double/2addr v7, v9

    .line 92
    const-wide v11, 0x3fdae147ae147ae1L    # 0.42

    .line 97
    invoke-static {v7, v8, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 100
    move-result-wide v7

    .line 101
    double-to-float v7, v7

    .line 102
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 105
    move-result v8

    .line 106
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 109
    move-result v13

    .line 110
    mul-float/2addr v13, v8

    .line 111
    float-to-double v13, v13

    .line 112
    div-double/2addr v13, v9

    .line 113
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 116
    move-result-wide v13

    .line 117
    double-to-float v8, v13

    .line 118
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 121
    move-result v13

    .line 122
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 125
    move-result v14

    .line 126
    mul-float/2addr v14, v13

    .line 127
    float-to-double v13, v14

    .line 128
    div-double/2addr v13, v9

    .line 129
    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 132
    move-result-wide v11

    .line 133
    double-to-float v11, v11

    .line 134
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 137
    move-result v0

    .line 138
    const/high16 v12, 0x43c80000    # 400.0f

    .line 140
    mul-float/2addr v0, v12

    .line 141
    mul-float/2addr v0, v7

    .line 142
    const v13, 0x41d90a3d    # 27.13f

    .line 145
    add-float/2addr v7, v13

    .line 146
    div-float/2addr v0, v7

    .line 147
    invoke-static {v3}, Ljava/lang/Math;->signum(F)F

    .line 150
    move-result v3

    .line 151
    mul-float/2addr v3, v12

    .line 152
    mul-float/2addr v3, v8

    .line 153
    add-float/2addr v8, v13

    .line 154
    div-float/2addr v3, v8

    .line 155
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 158
    move-result v4

    .line 159
    mul-float/2addr v4, v12

    .line 160
    mul-float/2addr v4, v11

    .line 161
    add-float/2addr v11, v13

    .line 162
    div-float/2addr v4, v11

    .line 163
    const-wide/high16 v7, 0x4026000000000000L    # 11.0

    .line 165
    float-to-double v11, v0

    .line 166
    mul-double/2addr v11, v7

    .line 167
    const-wide/high16 v7, -0x3fd8000000000000L    # -12.0

    .line 169
    float-to-double v13, v3

    .line 170
    mul-double/2addr v13, v7

    .line 171
    add-double/2addr v13, v11

    .line 172
    float-to-double v7, v4

    .line 173
    add-double/2addr v13, v7

    .line 174
    double-to-float v11, v13

    .line 175
    const/high16 v12, 0x41300000    # 11.0f

    .line 177
    div-float/2addr v11, v12

    .line 178
    add-float v12, v0, v3

    .line 180
    float-to-double v12, v12

    .line 181
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 183
    mul-double/2addr v7, v14

    .line 184
    sub-double/2addr v12, v7

    .line 185
    double-to-float v7, v12

    .line 186
    const/high16 v8, 0x41100000    # 9.0f

    .line 188
    div-float/2addr v7, v8

    .line 189
    const/high16 v8, 0x41a00000    # 20.0f

    .line 191
    mul-float v12, v0, v8

    .line 193
    mul-float/2addr v3, v8

    .line 194
    add-float/2addr v12, v3

    .line 195
    const/high16 v13, 0x41a80000    # 21.0f

    .line 197
    mul-float/2addr v13, v4

    .line 198
    add-float/2addr v13, v12

    .line 199
    div-float/2addr v13, v8

    .line 200
    const/high16 v12, 0x42200000    # 40.0f

    .line 202
    mul-float/2addr v0, v12

    .line 203
    add-float/2addr v0, v3

    .line 204
    add-float/2addr v0, v4

    .line 205
    div-float/2addr v0, v8

    .line 206
    float-to-double v3, v7

    .line 207
    move v8, v5

    .line 208
    move/from16 p0, v6

    .line 210
    float-to-double v5, v11

    .line 211
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 214
    move-result-wide v3

    .line 215
    double-to-float v3, v3

    .line 216
    const/high16 v4, 0x43340000    # 180.0f

    .line 218
    mul-float/2addr v3, v4

    .line 219
    const v5, 0x40490fdb    # (float)Math.PI

    .line 222
    div-float/2addr v3, v5

    .line 223
    const/4 v6, 0x0

    .line 224
    cmpg-float v6, v3, v6

    .line 226
    const/high16 v12, 0x43b40000    # 360.0f

    .line 228
    if-gez v6, :cond_0

    .line 230
    add-float/2addr v3, v12

    .line 231
    goto :goto_0

    .line 232
    :cond_0
    cmpl-float v6, v3, v12

    .line 234
    if-ltz v6, :cond_1

    .line 236
    sub-float/2addr v3, v12

    .line 237
    :cond_1
    :goto_0
    mul-float/2addr v5, v3

    .line 238
    div-float/2addr v5, v4

    .line 239
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->f()F

    .line 242
    move-result v4

    .line 243
    mul-float/2addr v0, v4

    .line 244
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->a()F

    .line 247
    move-result v4

    .line 248
    div-float/2addr v0, v4

    .line 249
    move v4, v8

    .line 250
    move-wide/from16 v16, v9

    .line 252
    float-to-double v8, v0

    .line 253
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->b()F

    .line 256
    move-result v0

    .line 257
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->j()F

    .line 260
    move-result v6

    .line 261
    mul-float/2addr v0, v6

    .line 262
    move v10, v12

    .line 263
    move v6, v13

    .line 264
    float-to-double v12, v0

    .line 265
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->pow(DD)D

    .line 268
    move-result-wide v8

    .line 269
    double-to-float v0, v8

    .line 270
    const/high16 v8, 0x42c80000    # 100.0f

    .line 272
    mul-float/2addr v0, v8

    .line 273
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->b()F

    .line 276
    move-result v9

    .line 277
    const/high16 v12, 0x40800000    # 4.0f

    .line 279
    div-float v9, v12, v9

    .line 281
    div-float v8, v0, v8

    .line 283
    move/from16 v18, v10

    .line 285
    move v13, v11

    .line 286
    float-to-double v10, v8

    .line 287
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 290
    move-result-wide v10

    .line 291
    double-to-float v8, v10

    .line 292
    mul-float/2addr v9, v8

    .line 293
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->a()F

    .line 296
    move-result v8

    .line 297
    add-float/2addr v8, v12

    .line 298
    mul-float/2addr v8, v9

    .line 299
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->d()F

    .line 302
    move-result v9

    .line 303
    mul-float/2addr v8, v9

    .line 304
    float-to-double v9, v3

    .line 305
    const-wide v19, 0x403423d70a3d70a4L    # 20.14

    .line 310
    cmpg-double v9, v9, v19

    .line 312
    if-gez v9, :cond_2

    .line 314
    add-float v9, v3, v18

    .line 316
    goto :goto_1

    .line 317
    :cond_2
    move v9, v3

    .line 318
    :goto_1
    float-to-double v9, v9

    .line 319
    const-wide v18, 0x400921fb54442d18L    # Math.PI

    .line 324
    mul-double v9, v9, v18

    .line 326
    const-wide v18, 0x4066800000000000L    # 180.0

    .line 331
    div-double v9, v9, v18

    .line 333
    add-double/2addr v9, v14

    .line 334
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    .line 337
    move-result-wide v9

    .line 338
    const-wide v14, 0x400e666666666666L    # 3.8

    .line 343
    add-double/2addr v9, v14

    .line 344
    double-to-float v9, v9

    .line 345
    const/high16 v10, 0x3e800000    # 0.25f

    .line 347
    mul-float/2addr v9, v10

    .line 348
    const v10, 0x45706276

    .line 351
    mul-float/2addr v9, v10

    .line 352
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->g()F

    .line 355
    move-result v10

    .line 356
    mul-float/2addr v9, v10

    .line 357
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->h()F

    .line 360
    move-result v10

    .line 361
    mul-float/2addr v9, v10

    .line 362
    mul-float v11, v13, v13

    .line 364
    mul-float/2addr v7, v7

    .line 365
    add-float/2addr v7, v11

    .line 366
    float-to-double v10, v7

    .line 367
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 370
    move-result-wide v10

    .line 371
    double-to-float v7, v10

    .line 372
    mul-float/2addr v9, v7

    .line 373
    const v7, 0x3e9c28f6    # 0.305f

    .line 376
    add-float v13, v6, v7

    .line 378
    div-float/2addr v9, v13

    .line 379
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->e()F

    .line 382
    move-result v6

    .line 383
    float-to-double v6, v6

    .line 384
    const-wide v10, 0x3fd28f5c28f5c28fL    # 0.29

    .line 389
    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 392
    move-result-wide v6

    .line 393
    const-wide v10, 0x3ffa3d70a3d70a3dL    # 1.64

    .line 398
    sub-double/2addr v10, v6

    .line 399
    const-wide v6, 0x3fe75c28f5c28f5cL    # 0.73

    .line 404
    invoke-static {v10, v11, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 407
    move-result-wide v6

    .line 408
    double-to-float v6, v6

    .line 409
    float-to-double v9, v9

    .line 410
    const-wide v13, 0x3feccccccccccccdL    # 0.9

    .line 415
    invoke-static {v9, v10, v13, v14}, Ljava/lang/Math;->pow(DD)D

    .line 418
    move-result-wide v9

    .line 419
    double-to-float v7, v9

    .line 420
    mul-float/2addr v6, v7

    .line 421
    float-to-double v9, v0

    .line 422
    div-double v9, v9, v16

    .line 424
    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    .line 427
    move-result-wide v9

    .line 428
    double-to-float v7, v9

    .line 429
    mul-float/2addr v7, v6

    .line 430
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->d()F

    .line 433
    move-result v9

    .line 434
    mul-float/2addr v9, v7

    .line 435
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->b()F

    .line 438
    move-result v10

    .line 439
    mul-float/2addr v6, v10

    .line 440
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->a()F

    .line 443
    move-result v10

    .line 444
    add-float/2addr v10, v12

    .line 445
    div-float/2addr v6, v10

    .line 446
    float-to-double v10, v6

    .line 447
    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    .line 450
    move-result-wide v10

    .line 451
    double-to-float v6, v10

    .line 452
    const/high16 v10, 0x42480000    # 50.0f

    .line 454
    mul-float/2addr v6, v10

    .line 455
    const v10, 0x3fd9999a    # 1.7f

    .line 458
    mul-float/2addr v10, v0

    .line 459
    const v11, 0x3be56042    # 0.007f

    .line 462
    mul-float/2addr v11, v0

    .line 463
    const/high16 v12, 0x3f800000    # 1.0f

    .line 465
    add-float/2addr v11, v12

    .line 466
    div-float/2addr v10, v11

    .line 467
    const v11, 0x3cbac711    # 0.0228f

    .line 470
    mul-float/2addr v11, v9

    .line 471
    add-float/2addr v11, v12

    .line 472
    float-to-double v11, v11

    .line 473
    invoke-static {v11, v12}, Ljava/lang/Math;->log(D)D

    .line 476
    move-result-wide v11

    .line 477
    double-to-float v11, v11

    .line 478
    const v12, 0x422f7048

    .line 481
    mul-float/2addr v11, v12

    .line 482
    float-to-double v12, v5

    .line 483
    invoke-static {v12, v13}, Ljava/lang/Math;->cos(D)D

    .line 486
    move-result-wide v14

    .line 487
    double-to-float v5, v14

    .line 488
    mul-float/2addr v5, v11

    .line 489
    invoke-static {v12, v13}, Ljava/lang/Math;->sin(D)D

    .line 492
    move-result-wide v12

    .line 493
    double-to-float v12, v12

    .line 494
    mul-float/2addr v11, v12

    .line 495
    aput v3, v1, v2

    .line 497
    aput v7, v1, p0

    .line 499
    if-eqz p2, :cond_3

    .line 501
    aput v0, p2, v2

    .line 503
    aput v8, p2, p0

    .line 505
    aput v9, p2, v4

    .line 507
    const/4 v0, 0x3

    .line 508
    aput v6, p2, v0

    .line 510
    const/4 v0, 0x4

    .line 511
    aput v10, p2, v0

    .line 513
    const/4 v0, 0x5

    .line 514
    aput v5, p2, v0

    .line 516
    const/4 v0, 0x6

    .line 517
    aput v11, p2, v0

    .line 519
    :cond_3
    return-void
.end method

.method private static e(FFF)Landroidx/core/content/res/a;
    .locals 1
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 100.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = Infinity
            toInclusive = false
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 3
    invoke-static {p0, p1, p2, v0}, Landroidx/core/content/res/a;->f(FFFLandroidx/core/content/res/o;)Landroidx/core/content/res/a;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static f(FFFLandroidx/core/content/res/o;)Landroidx/core/content/res/a;
    .locals 12
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 100.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = Infinity
            toInclusive = false
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/core/content/res/o;->b()F

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x40800000    # 4.0f

    .line 7
    div-float v0, v1, v0

    .line 9
    float-to-double v4, p0

    .line 10
    const-wide/high16 v6, 0x4059000000000000L    # 100.0

    .line 12
    div-double/2addr v4, v6

    .line 13
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 16
    move-result-wide v6

    .line 17
    double-to-float v2, v6

    .line 18
    mul-float/2addr v0, v2

    .line 19
    invoke-virtual {p3}, Landroidx/core/content/res/o;->a()F

    .line 22
    move-result v2

    .line 23
    add-float/2addr v2, v1

    .line 24
    mul-float/2addr v2, v0

    .line 25
    invoke-virtual {p3}, Landroidx/core/content/res/o;->d()F

    .line 28
    move-result v0

    .line 29
    mul-float/2addr v2, v0

    .line 30
    invoke-virtual {p3}, Landroidx/core/content/res/o;->d()F

    .line 33
    move-result v0

    .line 34
    mul-float/2addr v0, p1

    .line 35
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    move-result-wide v4

    .line 39
    double-to-float v4, v4

    .line 40
    div-float v4, p1, v4

    .line 42
    invoke-virtual {p3}, Landroidx/core/content/res/o;->b()F

    .line 45
    move-result v5

    .line 46
    mul-float/2addr v4, v5

    .line 47
    invoke-virtual {p3}, Landroidx/core/content/res/o;->a()F

    .line 50
    move-result v5

    .line 51
    add-float/2addr v5, v1

    .line 52
    div-float/2addr v4, v5

    .line 53
    float-to-double v4, v4

    .line 54
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 57
    move-result-wide v4

    .line 58
    double-to-float v1, v4

    .line 59
    const/high16 v4, 0x42480000    # 50.0f

    .line 61
    mul-float v6, v1, v4

    .line 63
    const v1, 0x40490fdb    # (float)Math.PI

    .line 66
    mul-float/2addr v1, p2

    .line 67
    const/high16 v4, 0x43340000    # 180.0f

    .line 69
    div-float/2addr v1, v4

    .line 70
    const v4, 0x3fd9999a    # 1.7f

    .line 73
    mul-float/2addr v4, p0

    .line 74
    const v5, 0x3be56042    # 0.007f

    .line 77
    mul-float/2addr v5, p0

    .line 78
    const/high16 v7, 0x3f800000    # 1.0f

    .line 80
    add-float/2addr v5, v7

    .line 81
    div-float v7, v4, v5

    .line 83
    const-wide v4, 0x3f9758e219652bd4L    # 0.0228

    .line 88
    float-to-double v8, v0

    .line 89
    mul-double/2addr v8, v4

    .line 90
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 92
    add-double/2addr v8, v4

    .line 93
    invoke-static {v8, v9}, Ljava/lang/Math;->log(D)D

    .line 96
    move-result-wide v4

    .line 97
    double-to-float v4, v4

    .line 98
    const v5, 0x422f7048

    .line 101
    mul-float/2addr v4, v5

    .line 102
    float-to-double v8, v1

    .line 103
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 106
    move-result-wide v10

    .line 107
    double-to-float v1, v10

    .line 108
    mul-float/2addr v1, v4

    .line 109
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 112
    move-result-wide v8

    .line 113
    double-to-float v5, v8

    .line 114
    mul-float v9, v4, v5

    .line 116
    move v5, v0

    .line 117
    new-instance v0, Landroidx/core/content/res/a;

    .line 119
    move v3, p0

    .line 120
    move v8, v1

    .line 121
    move v4, v2

    .line 122
    move v2, p1

    .line 123
    move v1, p2

    .line 124
    invoke-direct/range {v0 .. v9}, Landroidx/core/content/res/a;-><init>(FFFFFFFFF)V

    .line 127
    return-object v0
.end method

.method public static n(I[F)V
    .locals 2
    .param p0    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p1    # [F
        .annotation build Landroidx/annotation/e1;
            value = 0x3L
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1, p1}, Landroidx/core/content/res/a;->d(ILandroidx/core/content/res/o;[F[F)V

    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-static {p0}, Landroidx/core/content/res/b;->b(I)F

    .line 11
    move-result p0

    .line 12
    aput p0, p1, v0

    .line 14
    return-void
.end method

.method public static q(FFF)I
    .locals 1
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = Infinity
            toInclusive = false
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 100.0
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 3
    invoke-static {p0, p1, p2, v0}, Landroidx/core/content/res/a;->r(FFFLandroidx/core/content/res/o;)I

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method static r(FFFLandroidx/core/content/res/o;)I
    .locals 6
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = Infinity
            toInclusive = false
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 100.0
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    float-to-double v0, p1

    .line 2
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 4
    cmpg-double v0, v0, v2

    .line 6
    if-ltz v0, :cond_7

    .line 8
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 11
    move-result v0

    .line 12
    int-to-double v0, v0

    .line 13
    const-wide/16 v2, 0x0

    .line 15
    cmpg-double v0, v0, v2

    .line 17
    if-lez v0, :cond_7

    .line 19
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 22
    move-result v0

    .line 23
    int-to-double v0, v0

    .line 24
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 26
    cmpl-double v0, v0, v2

    .line 28
    if-ltz v0, :cond_0

    .line 30
    goto :goto_3

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    cmpg-float v1, p0, v0

    .line 34
    if-gez v1, :cond_1

    .line 36
    move p0, v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/high16 v1, 0x43b40000    # 360.0f

    .line 40
    invoke-static {v1, p0}, Ljava/lang/Math;->min(FF)F

    .line 43
    move-result p0

    .line 44
    :goto_0
    const/4 v1, 0x1

    .line 45
    const/4 v2, 0x0

    .line 46
    move-object v3, v2

    .line 47
    move v2, v1

    .line 48
    move v1, v0

    .line 49
    move v0, p1

    .line 50
    :goto_1
    sub-float v4, v1, p1

    .line 52
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result v4

    .line 56
    const v5, 0x3ecccccd    # 0.4f

    .line 59
    cmpl-float v4, v4, v5

    .line 61
    if-ltz v4, :cond_5

    .line 63
    invoke-static {p0, v0, p2}, Landroidx/core/content/res/a;->b(FFF)Landroidx/core/content/res/a;

    .line 66
    move-result-object v4

    .line 67
    const/high16 v5, 0x40000000    # 2.0f

    .line 69
    if-eqz v2, :cond_3

    .line 71
    if-eqz v4, :cond_2

    .line 73
    invoke-virtual {v4, p3}, Landroidx/core/content/res/a;->s(Landroidx/core/content/res/o;)I

    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :cond_2
    invoke-static {p1, v1, v5, v1}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 81
    move-result v0

    .line 82
    const/4 v2, 0x0

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    if-nez v4, :cond_4

    .line 86
    move p1, v0

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    move v1, v0

    .line 89
    move-object v3, v4

    .line 90
    :goto_2
    invoke-static {p1, v1, v5, v1}, Landroidx/compose/animation/r2;->a(FFFF)F

    .line 93
    move-result v0

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    if-nez v3, :cond_6

    .line 97
    invoke-static {p2}, Landroidx/core/content/res/b;->a(F)I

    .line 100
    move-result p0

    .line 101
    return p0

    .line 102
    :cond_6
    invoke-virtual {v3, p3}, Landroidx/core/content/res/a;->s(Landroidx/core/content/res/o;)I

    .line 105
    move-result p0

    .line 106
    return p0

    .line 107
    :cond_7
    :goto_3
    invoke-static {p2}, Landroidx/core/content/res/b;->a(F)I

    .line 110
    move-result p0

    .line 111
    return p0
.end method


# virtual methods
.method a(Landroidx/core/content/res/a;)F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/content/res/a;->l()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/core/content/res/a;->l()F

    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroidx/core/content/res/a;->g()F

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p1}, Landroidx/core/content/res/a;->g()F

    .line 17
    move-result v2

    .line 18
    sub-float/2addr v1, v2

    .line 19
    invoke-virtual {p0}, Landroidx/core/content/res/a;->h()F

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p1}, Landroidx/core/content/res/a;->h()F

    .line 26
    move-result p1

    .line 27
    sub-float/2addr v2, p1

    .line 28
    mul-float/2addr v0, v0

    .line 29
    mul-float/2addr v1, v1

    .line 30
    add-float/2addr v1, v0

    .line 31
    mul-float/2addr v2, v2

    .line 32
    add-float/2addr v2, v1

    .line 33
    float-to-double v0, v2

    .line 34
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 37
    move-result-wide v0

    .line 38
    const-wide v2, 0x3fe428f5c28f5c29L    # 0.63

    .line 43
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 46
    move-result-wide v0

    .line 47
    const-wide v2, 0x3ff68f5c28f5c28fL    # 1.41

    .line 52
    mul-double/2addr v0, v2

    .line 53
    double-to-float p1, v0

    .line 54
    return p1
.end method

.method g()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = -Infinity
        fromInclusive = false
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->h:F

    .line 3
    return v0
.end method

.method h()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = -Infinity
        fromInclusive = false
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->i:F

    .line 3
    return v0
.end method

.method i()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->b:F

    .line 3
    return v0
.end method

.method j()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 360.0
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->a:F

    .line 3
    return v0
.end method

.method k()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 100.0
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->c:F

    .line 3
    return v0
.end method

.method l()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 100.0
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->g:F

    .line 3
    return v0
.end method

.method m()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->e:F

    .line 3
    return v0
.end method

.method o()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->d:F

    .line 3
    return v0
.end method

.method p()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = Infinity
        toInclusive = false
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/core/content/res/a;->f:F

    .line 3
    return v0
.end method

.method s(Landroidx/core/content/res/o;)I
    .locals 17
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->i()F

    .line 4
    move-result v0

    .line 5
    float-to-double v0, v0

    .line 6
    const-wide/16 v2, 0x0

    .line 8
    cmpl-double v0, v0, v2

    .line 10
    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->k()F

    .line 17
    move-result v0

    .line 18
    float-to-double v0, v0

    .line 19
    cmpl-double v0, v0, v2

    .line 21
    if-nez v0, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->i()F

    .line 27
    move-result v0

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->k()F

    .line 31
    move-result v1

    .line 32
    float-to-double v6, v1

    .line 33
    div-double/2addr v6, v4

    .line 34
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 37
    move-result-wide v6

    .line 38
    double-to-float v1, v6

    .line 39
    div-float/2addr v0, v1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 42
    :goto_1
    float-to-double v0, v0

    .line 43
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->e()F

    .line 46
    move-result v6

    .line 47
    float-to-double v6, v6

    .line 48
    const-wide v8, 0x3fd28f5c28f5c28fL    # 0.29

    .line 53
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 56
    move-result-wide v6

    .line 57
    const-wide v8, 0x3ffa3d70a3d70a3dL    # 1.64

    .line 62
    sub-double/2addr v8, v6

    .line 63
    const-wide v6, 0x3fe75c28f5c28f5cL    # 0.73

    .line 68
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 71
    move-result-wide v6

    .line 72
    div-double/2addr v0, v6

    .line 73
    const-wide v6, 0x3ff1c71c71c71c72L    # 1.1111111111111112

    .line 78
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 81
    move-result-wide v0

    .line 82
    double-to-float v0, v0

    .line 83
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->j()F

    .line 86
    move-result v1

    .line 87
    const v6, 0x40490fdb    # (float)Math.PI

    .line 90
    mul-float/2addr v1, v6

    .line 91
    const/high16 v6, 0x43340000    # 180.0f

    .line 93
    div-float/2addr v1, v6

    .line 94
    float-to-double v6, v1

    .line 95
    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    .line 97
    add-double/2addr v8, v6

    .line 98
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 101
    move-result-wide v8

    .line 102
    const-wide v10, 0x400e666666666666L    # 3.8

    .line 107
    add-double/2addr v8, v10

    .line 108
    double-to-float v1, v8

    .line 109
    const/high16 v8, 0x3e800000    # 0.25f

    .line 111
    mul-float/2addr v1, v8

    .line 112
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->a()F

    .line 115
    move-result v8

    .line 116
    invoke-virtual/range {p0 .. p0}, Landroidx/core/content/res/a;->k()F

    .line 119
    move-result v9

    .line 120
    float-to-double v9, v9

    .line 121
    div-double/2addr v9, v4

    .line 122
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->b()F

    .line 125
    move-result v4

    .line 126
    float-to-double v4, v4

    .line 127
    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    .line 129
    div-double/2addr v11, v4

    .line 130
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->j()F

    .line 133
    move-result v4

    .line 134
    float-to-double v4, v4

    .line 135
    div-double/2addr v11, v4

    .line 136
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 139
    move-result-wide v4

    .line 140
    double-to-float v4, v4

    .line 141
    mul-float/2addr v8, v4

    .line 142
    const v4, 0x45706276

    .line 145
    mul-float/2addr v1, v4

    .line 146
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->g()F

    .line 149
    move-result v4

    .line 150
    mul-float/2addr v1, v4

    .line 151
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->h()F

    .line 154
    move-result v4

    .line 155
    mul-float/2addr v1, v4

    .line 156
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->f()F

    .line 159
    move-result v4

    .line 160
    div-float/2addr v8, v4

    .line 161
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 164
    move-result-wide v4

    .line 165
    double-to-float v4, v4

    .line 166
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 169
    move-result-wide v5

    .line 170
    double-to-float v5, v5

    .line 171
    const v6, 0x3e9c28f6    # 0.305f

    .line 174
    add-float/2addr v6, v8

    .line 175
    const/high16 v7, 0x41b80000    # 23.0f

    .line 177
    mul-float/2addr v6, v7

    .line 178
    mul-float/2addr v6, v0

    .line 179
    mul-float/2addr v1, v7

    .line 180
    const/high16 v7, 0x41300000    # 11.0f

    .line 182
    mul-float/2addr v7, v0

    .line 183
    mul-float/2addr v7, v5

    .line 184
    add-float/2addr v7, v1

    .line 185
    const/high16 v1, 0x42d80000    # 108.0f

    .line 187
    mul-float/2addr v0, v1

    .line 188
    mul-float/2addr v0, v4

    .line 189
    add-float/2addr v0, v7

    .line 190
    div-float/2addr v6, v0

    .line 191
    mul-float/2addr v5, v6

    .line 192
    mul-float/2addr v6, v4

    .line 193
    const/high16 v0, 0x43e60000    # 460.0f

    .line 195
    mul-float/2addr v8, v0

    .line 196
    const v0, 0x43e18000    # 451.0f

    .line 199
    mul-float/2addr v0, v5

    .line 200
    add-float/2addr v0, v8

    .line 201
    const/high16 v1, 0x43900000    # 288.0f

    .line 203
    mul-float/2addr v1, v6

    .line 204
    add-float/2addr v1, v0

    .line 205
    const v0, 0x44af6000    # 1403.0f

    .line 208
    div-float/2addr v1, v0

    .line 209
    const v4, 0x445ec000    # 891.0f

    .line 212
    mul-float/2addr v4, v5

    .line 213
    sub-float v4, v8, v4

    .line 215
    const v7, 0x43828000    # 261.0f

    .line 218
    invoke-static {v6, v7, v4, v0}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 221
    move-result v4

    .line 222
    const/high16 v7, 0x435c0000    # 220.0f

    .line 224
    mul-float/2addr v5, v7

    .line 225
    sub-float/2addr v8, v5

    .line 226
    const v5, 0x45c4e000    # 6300.0f

    .line 229
    invoke-static {v6, v5, v8, v0}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 232
    move-result v0

    .line 233
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 236
    move-result v5

    .line 237
    float-to-double v5, v5

    .line 238
    const-wide v7, 0x403b2147ae147ae1L    # 27.13

    .line 243
    mul-double/2addr v5, v7

    .line 244
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 247
    move-result v9

    .line 248
    float-to-double v9, v9

    .line 249
    const-wide/high16 v11, 0x4079000000000000L    # 400.0

    .line 251
    sub-double v9, v11, v9

    .line 253
    div-double/2addr v5, v9

    .line 254
    invoke-static {v2, v3, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 257
    move-result-wide v5

    .line 258
    double-to-float v5, v5

    .line 259
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 262
    move-result v1

    .line 263
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 266
    move-result v6

    .line 267
    const/high16 v9, 0x42c80000    # 100.0f

    .line 269
    div-float v6, v9, v6

    .line 271
    mul-float/2addr v6, v1

    .line 272
    float-to-double v13, v5

    .line 273
    move-wide v15, v7

    .line 274
    const-wide v7, 0x40030c30c30c30c3L    # 2.380952380952381

    .line 279
    invoke-static {v13, v14, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 282
    move-result-wide v13

    .line 283
    double-to-float v1, v13

    .line 284
    mul-float/2addr v6, v1

    .line 285
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 288
    move-result v1

    .line 289
    float-to-double v13, v1

    .line 290
    mul-double/2addr v13, v15

    .line 291
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 294
    move-result v1

    .line 295
    move v5, v9

    .line 296
    float-to-double v9, v1

    .line 297
    sub-double v9, v11, v9

    .line 299
    div-double/2addr v13, v9

    .line 300
    invoke-static {v2, v3, v13, v14}, Ljava/lang/Math;->max(DD)D

    .line 303
    move-result-wide v9

    .line 304
    double-to-float v1, v9

    .line 305
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 308
    move-result v4

    .line 309
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 312
    move-result v9

    .line 313
    div-float v9, v5, v9

    .line 315
    mul-float/2addr v9, v4

    .line 316
    float-to-double v13, v1

    .line 317
    invoke-static {v13, v14, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 320
    move-result-wide v13

    .line 321
    double-to-float v1, v13

    .line 322
    mul-float/2addr v9, v1

    .line 323
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 326
    move-result v1

    .line 327
    float-to-double v13, v1

    .line 328
    mul-double/2addr v13, v15

    .line 329
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 332
    move-result v1

    .line 333
    move v10, v5

    .line 334
    move v4, v6

    .line 335
    float-to-double v5, v1

    .line 336
    sub-double/2addr v11, v5

    .line 337
    div-double/2addr v13, v11

    .line 338
    invoke-static {v2, v3, v13, v14}, Ljava/lang/Math;->max(DD)D

    .line 341
    move-result-wide v1

    .line 342
    double-to-float v1, v1

    .line 343
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 346
    move-result v0

    .line 347
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->c()F

    .line 350
    move-result v2

    .line 351
    div-float v2, v10, v2

    .line 353
    mul-float/2addr v2, v0

    .line 354
    float-to-double v0, v1

    .line 355
    invoke-static {v0, v1, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 358
    move-result-wide v0

    .line 359
    double-to-float v0, v0

    .line 360
    mul-float/2addr v2, v0

    .line 361
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 364
    move-result-object v0

    .line 365
    const/4 v1, 0x0

    .line 366
    aget v0, v0, v1

    .line 368
    div-float v6, v4, v0

    .line 370
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 373
    move-result-object v0

    .line 374
    const/4 v3, 0x1

    .line 375
    aget v0, v0, v3

    .line 377
    div-float/2addr v9, v0

    .line 378
    invoke-virtual/range {p1 .. p1}, Landroidx/core/content/res/o;->i()[F

    .line 381
    move-result-object v0

    .line 382
    const/4 v4, 0x2

    .line 383
    aget v0, v0, v4

    .line 385
    div-float/2addr v2, v0

    .line 386
    sget-object v0, Landroidx/core/content/res/b;->b:[[F

    .line 388
    aget-object v5, v0, v1

    .line 390
    aget v7, v5, v1

    .line 392
    mul-float/2addr v7, v6

    .line 393
    aget v8, v5, v3

    .line 395
    mul-float/2addr v8, v9

    .line 396
    add-float/2addr v8, v7

    .line 397
    aget v5, v5, v4

    .line 399
    mul-float/2addr v5, v2

    .line 400
    add-float/2addr v5, v8

    .line 401
    aget-object v7, v0, v3

    .line 403
    aget v8, v7, v1

    .line 405
    mul-float/2addr v8, v6

    .line 406
    aget v10, v7, v3

    .line 408
    mul-float/2addr v10, v9

    .line 409
    add-float/2addr v10, v8

    .line 410
    aget v7, v7, v4

    .line 412
    mul-float/2addr v7, v2

    .line 413
    add-float/2addr v7, v10

    .line 414
    aget-object v0, v0, v4

    .line 416
    aget v1, v0, v1

    .line 418
    mul-float/2addr v6, v1

    .line 419
    aget v1, v0, v3

    .line 421
    mul-float/2addr v9, v1

    .line 422
    add-float/2addr v9, v6

    .line 423
    aget v0, v0, v4

    .line 425
    mul-float/2addr v2, v0

    .line 426
    add-float/2addr v2, v9

    .line 427
    float-to-double v8, v5

    .line 428
    float-to-double v10, v7

    .line 429
    float-to-double v12, v2

    .line 430
    invoke-static/range {v8 .. v13}, Landroidx/core/graphics/h;->h(DDD)I

    .line 433
    move-result v0

    .line 434
    return v0
.end method

.method t()I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/content/res/o;->k:Landroidx/core/content/res/o;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/core/content/res/a;->s(Landroidx/core/content/res/o;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
