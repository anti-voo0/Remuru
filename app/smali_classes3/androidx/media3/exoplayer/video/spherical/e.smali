.class final Landroidx/media3/exoplayer/video/spherical/e;
.super Ljava/lang/Object;
.source "Projection.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/spherical/e$c;,
        Landroidx/media3/exoplayer/video/spherical/e$b;,
        Landroidx/media3/exoplayer/video/spherical/e$a;
    }
.end annotation


# static fields
.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static final g:I = 0x2

.field public static final h:I = 0x2

.field public static final i:I = 0x3


# instance fields
.field public final a:Landroidx/media3/exoplayer/video/spherical/e$b;

.field public final b:Landroidx/media3/exoplayer/video/spherical/e$b;

.field public final c:I

.field public final d:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/spherical/e$b;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p1, p2}, Landroidx/media3/exoplayer/video/spherical/e;-><init>(Landroidx/media3/exoplayer/video/spherical/e$b;Landroidx/media3/exoplayer/video/spherical/e$b;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/video/spherical/e$b;Landroidx/media3/exoplayer/video/spherical/e$b;I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/video/spherical/e;->a:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/video/spherical/e;->b:Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 5
    iput p3, p0, Landroidx/media3/exoplayer/video/spherical/e;->c:I

    if-ne p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Landroidx/media3/exoplayer/video/spherical/e;->d:Z

    return-void
.end method

.method public static a(FIIFFI)Landroidx/media3/exoplayer/video/spherical/e;
    .locals 33

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    move/from16 v4, p4

    .line 11
    const/4 v5, 0x0

    .line 12
    cmpl-float v6, v0, v5

    .line 14
    const/4 v8, 0x1

    .line 15
    if-lez v6, :cond_0

    .line 17
    move v6, v8

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v6, 0x0

    .line 20
    :goto_0
    invoke-static {v6}, Lcom/google/common/base/j0;->d(Z)V

    .line 23
    if-lt v1, v8, :cond_1

    .line 25
    move v6, v8

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v6, 0x0

    .line 28
    :goto_1
    invoke-static {v6}, Lcom/google/common/base/j0;->d(Z)V

    .line 31
    if-lt v2, v8, :cond_2

    .line 33
    move v6, v8

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    const/4 v6, 0x0

    .line 36
    :goto_2
    invoke-static {v6}, Lcom/google/common/base/j0;->d(Z)V

    .line 39
    cmpl-float v6, v3, v5

    .line 41
    if-lez v6, :cond_3

    .line 43
    const/high16 v6, 0x43340000    # 180.0f

    .line 45
    cmpg-float v6, v3, v6

    .line 47
    if-gtz v6, :cond_3

    .line 49
    move v6, v8

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/4 v6, 0x0

    .line 52
    :goto_3
    invoke-static {v6}, Lcom/google/common/base/j0;->d(Z)V

    .line 55
    cmpl-float v5, v4, v5

    .line 57
    if-lez v5, :cond_4

    .line 59
    const/high16 v5, 0x43b40000    # 360.0f

    .line 61
    cmpg-float v5, v4, v5

    .line 63
    if-gtz v5, :cond_4

    .line 65
    move v5, v8

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    const/4 v5, 0x0

    .line 68
    :goto_4
    invoke-static {v5}, Lcom/google/common/base/j0;->d(Z)V

    .line 71
    float-to-double v5, v3

    .line 72
    invoke-static {v5, v6}, Ljava/lang/Math;->toRadians(D)D

    .line 75
    move-result-wide v5

    .line 76
    double-to-float v3, v5

    .line 77
    float-to-double v4, v4

    .line 78
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 81
    move-result-wide v4

    .line 82
    double-to-float v4, v4

    .line 83
    int-to-float v5, v1

    .line 84
    div-float v5, v3, v5

    .line 86
    int-to-float v6, v2

    .line 87
    div-float v6, v4, v6

    .line 89
    add-int/lit8 v9, v2, 0x1

    .line 91
    mul-int/lit8 v10, v9, 0x2

    .line 93
    const/4 v11, 0x2

    .line 94
    add-int/2addr v10, v11

    .line 95
    mul-int/2addr v10, v1

    .line 96
    mul-int/lit8 v12, v10, 0x3

    .line 98
    new-array v12, v12, [F

    .line 100
    mul-int/2addr v10, v11

    .line 101
    new-array v10, v10, [F

    .line 103
    const/4 v13, 0x0

    .line 104
    const/4 v14, 0x0

    .line 105
    const/4 v15, 0x0

    .line 106
    :goto_5
    if-ge v13, v1, :cond_b

    .line 108
    int-to-float v7, v13

    .line 109
    mul-float/2addr v7, v5

    .line 110
    const/high16 v16, 0x40000000    # 2.0f

    .line 112
    div-float v17, v3, v16

    .line 114
    sub-float v7, v7, v17

    .line 116
    add-int/lit8 v8, v13, 0x1

    .line 118
    int-to-float v11, v8

    .line 119
    mul-float/2addr v11, v5

    .line 120
    sub-float v11, v11, v17

    .line 122
    const/4 v1, 0x0

    .line 123
    :goto_6
    if-ge v1, v9, :cond_a

    .line 125
    move/from16 v17, v3

    .line 127
    move/from16 p4, v4

    .line 129
    const/4 v3, 0x2

    .line 130
    const/4 v4, 0x0

    .line 131
    :goto_7
    if-ge v4, v3, :cond_9

    .line 133
    if-nez v4, :cond_5

    .line 135
    move v3, v7

    .line 136
    :goto_8
    move/from16 v18, v5

    .line 138
    goto :goto_9

    .line 139
    :cond_5
    move v3, v11

    .line 140
    goto :goto_8

    .line 141
    :goto_9
    int-to-float v5, v1

    .line 142
    mul-float/2addr v5, v6

    .line 143
    const v19, 0x40490fdb    # (float)Math.PI

    .line 146
    add-float v19, v5, v19

    .line 148
    div-float v20, p4, v16

    .line 150
    move/from16 v21, v5

    .line 152
    sub-float v5, v19, v20

    .line 154
    add-int/lit8 v19, v14, 0x1

    .line 156
    move/from16 v20, v6

    .line 158
    move/from16 v22, v7

    .line 160
    float-to-double v6, v0

    .line 161
    move-wide/from16 v23, v6

    .line 163
    float-to-double v5, v5

    .line 164
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 167
    move-result-wide v25

    .line 168
    mul-double v25, v25, v23

    .line 170
    move-wide/from16 v27, v5

    .line 172
    float-to-double v5, v3

    .line 173
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 176
    move-result-wide v29

    .line 177
    move-wide/from16 v31, v5

    .line 179
    mul-double v5, v29, v25

    .line 181
    double-to-float v3, v5

    .line 182
    neg-float v3, v3

    .line 183
    aput v3, v12, v14

    .line 185
    add-int/lit8 v3, v14, 0x2

    .line 187
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->sin(D)D

    .line 190
    move-result-wide v5

    .line 191
    mul-double v5, v5, v23

    .line 193
    double-to-float v5, v5

    .line 194
    aput v5, v12, v19

    .line 196
    add-int/lit8 v5, v14, 0x3

    .line 198
    invoke-static/range {v27 .. v28}, Ljava/lang/Math;->cos(D)D

    .line 201
    move-result-wide v6

    .line 202
    mul-double v6, v6, v23

    .line 204
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->cos(D)D

    .line 207
    move-result-wide v23

    .line 208
    mul-double v6, v6, v23

    .line 210
    double-to-float v6, v6

    .line 211
    aput v6, v12, v3

    .line 213
    add-int/lit8 v3, v15, 0x1

    .line 215
    div-float v6, v21, p4

    .line 217
    aput v6, v10, v15

    .line 219
    add-int/lit8 v6, v15, 0x2

    .line 221
    add-int v7, v13, v4

    .line 223
    int-to-float v7, v7

    .line 224
    mul-float v7, v7, v18

    .line 226
    div-float v7, v7, v17

    .line 228
    aput v7, v10, v3

    .line 230
    if-nez v1, :cond_6

    .line 232
    if-eqz v4, :cond_7

    .line 234
    :cond_6
    if-ne v1, v2, :cond_8

    .line 236
    const/4 v3, 0x1

    .line 237
    if-ne v4, v3, :cond_8

    .line 239
    :cond_7
    const/4 v3, 0x3

    .line 240
    invoke-static {v12, v14, v12, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 243
    add-int/lit8 v14, v14, 0x6

    .line 245
    const/4 v3, 0x2

    .line 246
    invoke-static {v10, v15, v10, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 249
    add-int/lit8 v15, v15, 0x4

    .line 251
    goto :goto_a

    .line 252
    :cond_8
    const/4 v3, 0x2

    .line 253
    move v14, v5

    .line 254
    move v15, v6

    .line 255
    :goto_a
    add-int/lit8 v4, v4, 0x1

    .line 257
    move/from16 v5, v18

    .line 259
    move/from16 v6, v20

    .line 261
    move/from16 v7, v22

    .line 263
    goto/16 :goto_7

    .line 265
    :cond_9
    move/from16 v18, v5

    .line 267
    move/from16 v20, v6

    .line 269
    move/from16 v22, v7

    .line 271
    add-int/lit8 v1, v1, 0x1

    .line 273
    move/from16 v4, p4

    .line 275
    move/from16 v3, v17

    .line 277
    goto/16 :goto_6

    .line 279
    :cond_a
    move/from16 v1, p1

    .line 281
    move v13, v8

    .line 282
    const/4 v8, 0x1

    .line 283
    const/4 v11, 0x2

    .line 284
    goto/16 :goto_5

    .line 286
    :cond_b
    new-instance v0, Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 288
    const/4 v1, 0x0

    .line 289
    const/4 v3, 0x1

    .line 290
    invoke-direct {v0, v1, v12, v10, v3}, Landroidx/media3/exoplayer/video/spherical/e$c;-><init>(I[F[FI)V

    .line 293
    new-instance v1, Landroidx/media3/exoplayer/video/spherical/e;

    .line 295
    new-instance v2, Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 297
    filled-new-array {v0}, [Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 300
    move-result-object v0

    .line 301
    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/video/spherical/e$b;-><init>([Landroidx/media3/exoplayer/video/spherical/e$c;)V

    .line 304
    move/from16 v0, p5

    .line 306
    invoke-direct {v1, v2, v2, v0}, Landroidx/media3/exoplayer/video/spherical/e;-><init>(Landroidx/media3/exoplayer/video/spherical/e$b;Landroidx/media3/exoplayer/video/spherical/e$b;I)V

    .line 309
    return-object v1
.end method

.method public static b(I)Landroidx/media3/exoplayer/video/spherical/e;
    .locals 6

    .prologue
    .line 1
    const/high16 v3, 0x43340000    # 180.0f

    .line 3
    const/high16 v4, 0x43b40000    # 360.0f

    .line 5
    const/high16 v0, 0x42480000    # 50.0f

    .line 7
    const/16 v1, 0x24

    .line 9
    const/16 v2, 0x48

    .line 11
    move v5, p0

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/video/spherical/e;->a(FIIFFI)Landroidx/media3/exoplayer/video/spherical/e;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
