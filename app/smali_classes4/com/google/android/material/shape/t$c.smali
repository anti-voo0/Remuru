.class Lcom/google/android/material/shape/t$c;
.super Lcom/google/android/material/shape/t$j;
.source "ShapePath.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/shape/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "c"
.end annotation


# instance fields
.field private final c:Lcom/google/android/material/shape/t$g;

.field private final d:Lcom/google/android/material/shape/t$g;

.field private final e:F

.field private final f:F


# direct methods
.method public constructor <init>(Lcom/google/android/material/shape/t$g;Lcom/google/android/material/shape/t$g;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/material/shape/t$j;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 6
    iput-object p2, p0, Lcom/google/android/material/shape/t$c;->d:Lcom/google/android/material/shape/t$g;

    .line 8
    iput p3, p0, Lcom/google/android/material/shape/t$c;->e:F

    .line 10
    iput p4, p0, Lcom/google/android/material/shape/t$c;->f:F

    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Lcom/google/android/material/shadow/b;ILandroid/graphics/Canvas;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v10, p3

    .line 9
    move-object/from16 v3, p4

    .line 11
    invoke-virtual {v0}, Lcom/google/android/material/shape/t$c;->e()F

    .line 14
    move-result v8

    .line 15
    const/4 v11, 0x0

    .line 16
    cmpl-float v4, v8, v11

    .line 18
    if-lez v4, :cond_0

    .line 20
    goto/16 :goto_1

    .line 22
    :cond_0
    iget-object v4, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 24
    invoke-static {v4}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 27
    move-result v4

    .line 28
    iget v5, v0, Lcom/google/android/material/shape/t$c;->e:F

    .line 30
    sub-float/2addr v4, v5

    .line 31
    float-to-double v4, v4

    .line 32
    iget-object v6, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 34
    invoke-static {v6}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 37
    move-result v6

    .line 38
    iget v7, v0, Lcom/google/android/material/shape/t$c;->f:F

    .line 40
    sub-float/2addr v6, v7

    .line 41
    float-to-double v6, v6

    .line 42
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->hypot(DD)D

    .line 45
    move-result-wide v4

    .line 46
    iget-object v6, v0, Lcom/google/android/material/shape/t$c;->d:Lcom/google/android/material/shape/t$g;

    .line 48
    invoke-static {v6}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 51
    move-result v6

    .line 52
    iget-object v7, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 54
    invoke-static {v7}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 57
    move-result v7

    .line 58
    sub-float/2addr v6, v7

    .line 59
    float-to-double v6, v6

    .line 60
    iget-object v9, v0, Lcom/google/android/material/shape/t$c;->d:Lcom/google/android/material/shape/t$g;

    .line 62
    invoke-static {v9}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 65
    move-result v9

    .line 66
    iget-object v12, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 68
    invoke-static {v12}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 71
    move-result v12

    .line 72
    sub-float/2addr v9, v12

    .line 73
    float-to-double v12, v9

    .line 74
    invoke-static {v6, v7, v12, v13}, Ljava/lang/Math;->hypot(DD)D

    .line 77
    move-result-wide v12

    .line 78
    int-to-double v6, v10

    .line 79
    invoke-static {v4, v5, v12, v13}, Ljava/lang/Math;->min(DD)D

    .line 82
    move-result-wide v14

    .line 83
    invoke-static {v6, v7, v14, v15}, Ljava/lang/Math;->min(DD)D

    .line 86
    move-result-wide v6

    .line 87
    double-to-float v6, v6

    .line 88
    float-to-double v14, v6

    .line 89
    neg-float v7, v8

    .line 90
    const/high16 v9, 0x40000000    # 2.0f

    .line 92
    div-float/2addr v7, v9

    .line 93
    move/from16 v16, v9

    .line 95
    float-to-double v9, v7

    .line 96
    invoke-static {v9, v10}, Ljava/lang/Math;->toRadians(D)D

    .line 99
    move-result-wide v9

    .line 100
    invoke-static {v9, v10}, Ljava/lang/Math;->tan(D)D

    .line 103
    move-result-wide v9

    .line 104
    mul-double/2addr v9, v14

    .line 105
    cmpl-double v7, v4, v9

    .line 107
    if-lez v7, :cond_1

    .line 109
    new-instance v7, Landroid/graphics/RectF;

    .line 111
    sub-double/2addr v4, v9

    .line 112
    double-to-float v4, v4

    .line 113
    invoke-direct {v7, v11, v11, v4, v11}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 116
    iget-object v4, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 118
    invoke-virtual {v4, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 121
    iget-object v4, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 123
    iget v5, v0, Lcom/google/android/material/shape/t$c;->e:F

    .line 125
    iget v11, v0, Lcom/google/android/material/shape/t$c;->f:F

    .line 127
    invoke-virtual {v4, v5, v11}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 130
    iget-object v4, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 132
    invoke-virtual {v0}, Lcom/google/android/material/shape/t$c;->d()F

    .line 135
    move-result v5

    .line 136
    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 139
    iget-object v4, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 141
    move/from16 v11, p3

    .line 143
    invoke-virtual {v2, v3, v4, v7, v11}, Lcom/google/android/material/shadow/b;->b(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;I)V

    .line 146
    goto :goto_0

    .line 147
    :cond_1
    move/from16 v11, p3

    .line 149
    :goto_0
    new-instance v5, Landroid/graphics/RectF;

    .line 151
    mul-float v4, v6, v16

    .line 153
    const/4 v7, 0x0

    .line 154
    invoke-direct {v5, v7, v7, v4, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 157
    iget-object v7, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 159
    invoke-virtual {v7, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 162
    iget-object v7, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 164
    iget-object v2, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 166
    invoke-static {v2}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 169
    move-result v2

    .line 170
    iget-object v3, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 172
    invoke-static {v3}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 175
    move-result v3

    .line 176
    invoke-virtual {v7, v2, v3}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 179
    iget-object v2, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 181
    invoke-virtual {v0}, Lcom/google/android/material/shape/t$c;->d()F

    .line 184
    move-result v3

    .line 185
    invoke-virtual {v2, v3}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 188
    iget-object v2, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 190
    move v7, v4

    .line 191
    neg-double v3, v9

    .line 192
    sub-double/2addr v3, v14

    .line 193
    double-to-float v3, v3

    .line 194
    const/high16 v4, -0x40000000    # -2.0f

    .line 196
    mul-float/2addr v4, v6

    .line 197
    invoke-virtual {v2, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 200
    iget-object v4, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 202
    float-to-int v6, v6

    .line 203
    add-double/2addr v14, v9

    .line 204
    double-to-float v2, v14

    .line 205
    const/4 v3, 0x2

    .line 206
    new-array v3, v3, [F

    .line 208
    const/4 v14, 0x0

    .line 209
    aput v2, v3, v14

    .line 211
    const/4 v2, 0x1

    .line 212
    aput v7, v3, v2

    .line 214
    const/high16 v7, 0x43e10000    # 450.0f

    .line 216
    move-object/from16 v2, p2

    .line 218
    move-wide v14, v9

    .line 219
    move-object v9, v3

    .line 220
    move-object/from16 v3, p4

    .line 222
    invoke-virtual/range {v2 .. v9}, Lcom/google/android/material/shadow/b;->c(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;IFF[F)V

    .line 225
    cmpl-double v4, v12, v14

    .line 227
    if-lez v4, :cond_2

    .line 229
    new-instance v4, Landroid/graphics/RectF;

    .line 231
    sub-double/2addr v12, v14

    .line 232
    double-to-float v5, v12

    .line 233
    const/4 v7, 0x0

    .line 234
    invoke-direct {v4, v7, v7, v5, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 237
    iget-object v5, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 239
    invoke-virtual {v5, v1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 242
    iget-object v1, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 244
    iget-object v5, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 246
    invoke-static {v5}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 249
    move-result v5

    .line 250
    iget-object v6, v0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 252
    invoke-static {v6}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 255
    move-result v6

    .line 256
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 259
    iget-object v1, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 261
    invoke-virtual {v0}, Lcom/google/android/material/shape/t$c;->c()F

    .line 264
    move-result v5

    .line 265
    invoke-virtual {v1, v5}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 268
    iget-object v1, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 270
    double-to-float v5, v14

    .line 271
    const/4 v7, 0x0

    .line 272
    invoke-virtual {v1, v5, v7}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 275
    iget-object v1, v0, Lcom/google/android/material/shape/t$j;->a:Landroid/graphics/Matrix;

    .line 277
    invoke-virtual {v2, v3, v1, v4, v11}, Lcom/google/android/material/shadow/b;->b(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;I)V

    .line 280
    :cond_2
    :goto_1
    return-void
.end method

.method c()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/t$c;->d:Lcom/google/android/material/shape/t$g;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 9
    invoke-static {v1}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 12
    move-result v1

    .line 13
    sub-float/2addr v0, v1

    .line 14
    iget-object v1, p0, Lcom/google/android/material/shape/t$c;->d:Lcom/google/android/material/shape/t$g;

    .line 16
    invoke-static {v1}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 22
    invoke-static {v2}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 25
    move-result v2

    .line 26
    sub-float/2addr v1, v2

    .line 27
    div-float/2addr v0, v1

    .line 28
    float-to-double v0, v0

    .line 29
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 32
    move-result-wide v0

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 36
    move-result-wide v0

    .line 37
    double-to-float v0, v0

    .line 38
    return v0
.end method

.method d()F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 3
    invoke-static {v0}, Lcom/google/android/material/shape/t$g;->d(Lcom/google/android/material/shape/t$g;)F

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/google/android/material/shape/t$c;->f:F

    .line 9
    sub-float/2addr v0, v1

    .line 10
    iget-object v1, p0, Lcom/google/android/material/shape/t$c;->c:Lcom/google/android/material/shape/t$g;

    .line 12
    invoke-static {v1}, Lcom/google/android/material/shape/t$g;->b(Lcom/google/android/material/shape/t$g;)F

    .line 15
    move-result v1

    .line 16
    iget v2, p0, Lcom/google/android/material/shape/t$c;->e:F

    .line 18
    sub-float/2addr v1, v2

    .line 19
    div-float/2addr v0, v1

    .line 20
    float-to-double v0, v0

    .line 21
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 24
    move-result-wide v0

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 28
    move-result-wide v0

    .line 29
    double-to-float v0, v0

    .line 30
    return v0
.end method

.method e()F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/shape/t$c;->c()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/shape/t$c;->d()F

    .line 8
    move-result v1

    .line 9
    sub-float/2addr v0, v1

    .line 10
    const/high16 v1, 0x43b40000    # 360.0f

    .line 12
    add-float/2addr v0, v1

    .line 13
    rem-float/2addr v0, v1

    .line 14
    const/high16 v2, 0x43340000    # 180.0f

    .line 16
    cmpg-float v2, v0, v2

    .line 18
    if-gtz v2, :cond_0

    .line 20
    return v0

    .line 21
    :cond_0
    sub-float/2addr v0, v1

    .line 22
    return v0
.end method
