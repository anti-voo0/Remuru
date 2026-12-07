.class final Lcom/google/android/material/progressindicator/n;
.super Lcom/google/android/material/progressindicator/k;
.source "LinearDrawingDelegate.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/material/progressindicator/k<",
        "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
        ">;"
    }
.end annotation


# instance fields
.field private g:F

.field private h:F

.field private i:F

.field private j:F

.field private k:F

.field private l:F

.field private m:I

.field private n:Z

.field private o:F
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation
.end field

.field p:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;)V
    .locals 2
    .param p1    # Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/progressindicator/k;-><init>(Lcom/google/android/material/progressindicator/c;)V

    .line 4
    const/high16 p1, 0x43960000    # 300.0f

    .line 6
    iput p1, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 8
    new-instance p1, Landroid/util/Pair;

    .line 10
    new-instance v0, Lcom/google/android/material/progressindicator/k$b;

    .line 12
    invoke-direct {v0, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 15
    new-instance v1, Lcom/google/android/material/progressindicator/k$b;

    .line 17
    invoke-direct {v1, p0}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;)V

    .line 20
    invoke-direct {p1, v0, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    iput-object p1, p0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 25
    return-void
.end method

.method private j(Landroid/graphics/PathMeasure;Landroid/graphics/Path;Landroid/util/Pair;FFFF)V
    .locals 7
    .param p1    # Landroid/graphics/PathMeasure;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Path;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/util/Pair;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/PathMeasure;",
            "Landroid/graphics/Path;",
            "Landroid/util/Pair<",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;>;FFFF)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 7
    check-cast v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 9
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->j:I

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 14
    check-cast v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 16
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->k:I

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 20
    if-ne p1, v1, :cond_1

    .line 22
    iget v1, p0, Lcom/google/android/material/progressindicator/n;->m:I

    .line 24
    if-eq v0, v1, :cond_1

    .line 26
    iput v0, p0, Lcom/google/android/material/progressindicator/n;->m:I

    .line 28
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/n;->g()V

    .line 31
    :cond_1
    invoke-virtual {p2}, Landroid/graphics/Path;->rewind()V

    .line 34
    iget v0, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 36
    neg-float v0, v0

    .line 37
    const/high16 v1, 0x40000000    # 2.0f

    .line 39
    div-float/2addr v0, v1

    .line 40
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 42
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 44
    iget-boolean v2, p0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 46
    invoke-virtual {v1, v2}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 49
    move-result v1

    .line 50
    const/high16 v2, 0x3f800000    # 1.0f

    .line 52
    if-eqz v1, :cond_2

    .line 54
    iget v3, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 56
    iget v4, p0, Lcom/google/android/material/progressindicator/n;->l:F

    .line 58
    div-float/2addr v3, v4

    .line 59
    div-float v5, p7, v3

    .line 61
    add-float v6, v3, v2

    .line 63
    div-float/2addr v3, v6

    .line 64
    add-float/2addr p4, v5

    .line 65
    mul-float/2addr p4, v3

    .line 66
    add-float/2addr p5, v5

    .line 67
    mul-float/2addr p5, v3

    .line 68
    mul-float/2addr p7, v4

    .line 69
    sub-float/2addr v0, p7

    .line 70
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 73
    move-result p7

    .line 74
    mul-float/2addr p7, p4

    .line 75
    invoke-virtual {p1}, Landroid/graphics/PathMeasure;->getLength()F

    .line 78
    move-result p4

    .line 79
    mul-float/2addr p4, p5

    .line 80
    const/4 p5, 0x1

    .line 81
    invoke-virtual {p1, p7, p4, p2, p5}, Landroid/graphics/PathMeasure;->getSegment(FFLandroid/graphics/Path;Z)Z

    .line 84
    iget-object p5, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 86
    check-cast p5, Lcom/google/android/material/progressindicator/k$b;

    .line 88
    invoke-virtual {p5}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 91
    iget-object v3, p5, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 93
    iget-object v4, p5, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 95
    invoke-virtual {p1, p7, v3, v4}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 98
    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 100
    check-cast p3, Lcom/google/android/material/progressindicator/k$b;

    .line 102
    invoke-virtual {p3}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 105
    iget-object p7, p3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 107
    iget-object v3, p3, Lcom/google/android/material/progressindicator/k$b;->b:[F

    .line 109
    invoke-virtual {p1, p4, p7, v3}, Landroid/graphics/PathMeasure;->getPosTan(F[F[F)Z

    .line 112
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 114
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 117
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 119
    const/4 p4, 0x0

    .line 120
    invoke-virtual {p1, v0, p4}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 123
    invoke-virtual {p5, v0, p4}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    .line 126
    invoke-virtual {p3, v0, p4}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    .line 129
    if-eqz v1, :cond_3

    .line 131
    iget p1, p0, Lcom/google/android/material/progressindicator/n;->k:F

    .line 133
    mul-float/2addr p1, p6

    .line 134
    iget-object p4, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 136
    invoke-virtual {p4, v2, p1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 139
    invoke-virtual {p5, v2, p1}, Lcom/google/android/material/progressindicator/k$b;->f(FF)V

    .line 142
    invoke-virtual {p3, v2, p1}, Lcom/google/android/material/progressindicator/k$b;->f(FF)V

    .line 145
    :cond_3
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 147
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 150
    return-void
.end method

.method private k(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V
    .locals 17
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p2

    .line 5
    const/4 v8, 0x0

    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    move/from16 v3, p3

    .line 10
    invoke-static {v3, v8, v1}, Lo1/a;->d(FFF)F

    .line 13
    move-result v3

    .line 14
    move/from16 v4, p4

    .line 16
    invoke-static {v4, v8, v1}, Lo1/a;->d(FFF)F

    .line 19
    move-result v4

    .line 20
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->o:F

    .line 22
    sub-float v5, v1, v5

    .line 24
    invoke-static {v5, v1, v3}, Lp5/a;->g(FFF)F

    .line 27
    move-result v3

    .line 28
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->o:F

    .line 30
    sub-float v5, v1, v5

    .line 32
    invoke-static {v5, v1, v4}, Lp5/a;->g(FFF)F

    .line 35
    move-result v4

    .line 36
    move/from16 v5, p6

    .line 38
    int-to-float v5, v5

    .line 39
    const v6, 0x3c23d70a    # 0.01f

    .line 42
    invoke-static {v3, v8, v6}, Lo1/a;->d(FFF)F

    .line 45
    move-result v7

    .line 46
    mul-float/2addr v7, v5

    .line 47
    div-float/2addr v7, v6

    .line 48
    float-to-int v5, v7

    .line 49
    move/from16 v7, p7

    .line 51
    int-to-float v7, v7

    .line 52
    const v9, 0x3f7d70a4    # 0.99f

    .line 55
    invoke-static {v4, v9, v1}, Lo1/a;->d(FFF)F

    .line 58
    move-result v9

    .line 59
    sub-float/2addr v1, v9

    .line 60
    mul-float/2addr v1, v7

    .line 61
    div-float/2addr v1, v6

    .line 62
    float-to-int v1, v1

    .line 63
    iget v6, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 65
    mul-float/2addr v3, v6

    .line 66
    int-to-float v5, v5

    .line 67
    add-float/2addr v3, v5

    .line 68
    float-to-int v3, v3

    .line 69
    mul-float/2addr v4, v6

    .line 70
    int-to-float v1, v1

    .line 71
    sub-float/2addr v4, v1

    .line 72
    float-to-int v1, v4

    .line 73
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->i:F

    .line 75
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->j:F

    .line 77
    cmpl-float v6, v4, v5

    .line 79
    if-eqz v6, :cond_0

    .line 81
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 84
    move-result v4

    .line 85
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 87
    div-float/2addr v4, v5

    .line 88
    iget v6, v0, Lcom/google/android/material/progressindicator/n;->i:F

    .line 90
    iget v7, v0, Lcom/google/android/material/progressindicator/n;->j:F

    .line 92
    int-to-float v9, v3

    .line 93
    div-float/2addr v9, v5

    .line 94
    invoke-static {v9, v8, v4}, Lo1/a;->d(FFF)F

    .line 97
    move-result v5

    .line 98
    div-float/2addr v5, v4

    .line 99
    invoke-static {v6, v7, v5}, Lp5/a;->g(FFF)F

    .line 102
    move-result v5

    .line 103
    iget v6, v0, Lcom/google/android/material/progressindicator/n;->i:F

    .line 105
    iget v7, v0, Lcom/google/android/material/progressindicator/n;->j:F

    .line 107
    iget v9, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 109
    int-to-float v10, v1

    .line 110
    sub-float v10, v9, v10

    .line 112
    div-float/2addr v10, v9

    .line 113
    invoke-static {v10, v8, v4}, Lo1/a;->d(FFF)F

    .line 116
    move-result v9

    .line 117
    div-float/2addr v9, v4

    .line 118
    invoke-static {v6, v7, v9}, Lp5/a;->g(FFF)F

    .line 121
    move-result v4

    .line 122
    move v10, v4

    .line 123
    move v6, v5

    .line 124
    goto :goto_0

    .line 125
    :cond_0
    move v6, v4

    .line 126
    move v10, v6

    .line 127
    :goto_0
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 129
    neg-float v4, v4

    .line 130
    const/high16 v5, 0x40000000    # 2.0f

    .line 132
    div-float/2addr v4, v5

    .line 133
    iget-object v7, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 135
    check-cast v7, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 137
    iget-boolean v9, v0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 139
    invoke-virtual {v7, v9}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 142
    move-result v7

    .line 143
    const/4 v9, 0x0

    .line 144
    const/4 v11, 0x1

    .line 145
    if-eqz v7, :cond_1

    .line 147
    if-eqz p10, :cond_1

    .line 149
    cmpl-float v7, p8, v8

    .line 151
    if-lez v7, :cond_1

    .line 153
    move v7, v11

    .line 154
    goto :goto_1

    .line 155
    :cond_1
    move v7, v9

    .line 156
    :goto_1
    if-gt v3, v1, :cond_7

    .line 158
    int-to-float v12, v3

    .line 159
    add-float/2addr v12, v6

    .line 160
    int-to-float v1, v1

    .line 161
    sub-float v13, v1, v10

    .line 163
    move v1, v4

    .line 164
    mul-float v4, v6, v5

    .line 166
    mul-float/2addr v5, v10

    .line 167
    move/from16 v14, p5

    .line 169
    invoke-virtual {v2, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 172
    invoke-virtual {v2, v11}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 175
    iget v14, v0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 177
    invoke-virtual {v2, v14}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 180
    iget-object v14, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 182
    iget-object v14, v14, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 184
    check-cast v14, Lcom/google/android/material/progressindicator/k$b;

    .line 186
    invoke-virtual {v14}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 189
    iget-object v14, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 191
    iget-object v14, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 193
    check-cast v14, Lcom/google/android/material/progressindicator/k$b;

    .line 195
    invoke-virtual {v14}, Lcom/google/android/material/progressindicator/k$b;->d()V

    .line 198
    iget-object v14, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 200
    iget-object v14, v14, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 202
    check-cast v14, Lcom/google/android/material/progressindicator/k$b;

    .line 204
    add-float v15, v12, v1

    .line 206
    invoke-virtual {v14, v15, v8}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    .line 209
    iget-object v14, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 211
    iget-object v14, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 213
    check-cast v14, Lcom/google/android/material/progressindicator/k$b;

    .line 215
    add-float/2addr v1, v13

    .line 216
    invoke-virtual {v14, v1, v8}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    .line 219
    if-nez v3, :cond_2

    .line 221
    add-float v1, v13, v10

    .line 223
    add-float v3, v12, v6

    .line 225
    cmpg-float v1, v1, v3

    .line 227
    if-gez v1, :cond_2

    .line 229
    iget-object v1, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 231
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 233
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 235
    move v8, v5

    .line 236
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 238
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 240
    move-object v7, v1

    .line 241
    check-cast v7, Lcom/google/android/material/progressindicator/k$b;

    .line 243
    const/4 v11, 0x1

    .line 244
    move v9, v5

    .line 245
    move-object/from16 v1, p1

    .line 247
    invoke-direct/range {v0 .. v11}, Lcom/google/android/material/progressindicator/n;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFFLcom/google/android/material/progressindicator/k$b;FFFZ)V

    .line 250
    return-void

    .line 251
    :cond_2
    move v1, v5

    .line 252
    sub-float v2, v12, v6

    .line 254
    sub-float v3, v13, v10

    .line 256
    cmpl-float v2, v2, v3

    .line 258
    if-lez v2, :cond_3

    .line 260
    iget-object v2, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 262
    iget-object v3, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 264
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 266
    iget v5, v0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 268
    iget-object v2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 270
    move-object v7, v2

    .line 271
    check-cast v7, Lcom/google/android/material/progressindicator/k$b;

    .line 273
    const/4 v11, 0x0

    .line 274
    move v9, v5

    .line 275
    move v2, v10

    .line 276
    move v10, v6

    .line 277
    move v6, v2

    .line 278
    move-object/from16 v2, p2

    .line 280
    move v8, v4

    .line 281
    move v4, v1

    .line 282
    move-object/from16 v1, p1

    .line 284
    invoke-direct/range {v0 .. v11}, Lcom/google/android/material/progressindicator/n;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFFLcom/google/android/material/progressindicator/k$b;FFFZ)V

    .line 287
    return-void

    .line 288
    :cond_3
    move-object/from16 v2, p2

    .line 290
    move/from16 v16, v1

    .line 292
    move v15, v4

    .line 293
    move v14, v10

    .line 294
    move v10, v6

    .line 295
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 297
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 300
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 302
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 304
    invoke-virtual {v1}, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->g()Z

    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_4

    .line 310
    sget-object v1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 312
    goto :goto_2

    .line 313
    :cond_4
    sget-object v1, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    .line 315
    :goto_2
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 318
    if-nez v7, :cond_5

    .line 320
    iget-object v1, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 322
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 324
    check-cast v3, Lcom/google/android/material/progressindicator/k$b;

    .line 326
    iget-object v3, v3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 328
    aget v4, v3, v9

    .line 330
    aget v3, v3, v11

    .line 332
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 334
    check-cast v1, Lcom/google/android/material/progressindicator/k$b;

    .line 336
    iget-object v1, v1, Lcom/google/android/material/progressindicator/k$b;->a:[F

    .line 338
    aget v5, v1, v9

    .line 340
    aget v1, v1, v11

    .line 342
    move-object/from16 p3, p1

    .line 344
    move/from16 p7, v1

    .line 346
    move-object/from16 p8, v2

    .line 348
    move/from16 p5, v3

    .line 350
    move/from16 p4, v4

    .line 352
    move/from16 p6, v5

    .line 354
    invoke-virtual/range {p3 .. p8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 357
    move-object/from16 v9, p8

    .line 359
    move-object/from16 v2, p1

    .line 361
    goto :goto_3

    .line 362
    :cond_5
    move-object v9, v2

    .line 363
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 365
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->c:Landroid/graphics/Path;

    .line 367
    iget-object v3, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 369
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 371
    move v5, v4

    .line 372
    div-float v4, v12, v5

    .line 374
    div-float v5, v13, v5

    .line 376
    move/from16 v6, p8

    .line 378
    move/from16 v7, p9

    .line 380
    invoke-direct/range {v0 .. v7}, Lcom/google/android/material/progressindicator/n;->j(Landroid/graphics/PathMeasure;Landroid/graphics/Path;Landroid/util/Pair;FFFF)V

    .line 383
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->c:Landroid/graphics/Path;

    .line 385
    move-object/from16 v2, p1

    .line 387
    invoke-virtual {v2, v1, v9}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 390
    :goto_3
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 392
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 394
    invoke-virtual {v1}, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->g()Z

    .line 397
    move-result v1

    .line 398
    if-nez v1, :cond_7

    .line 400
    cmpl-float v1, v12, v8

    .line 402
    if-lez v1, :cond_6

    .line 404
    cmpl-float v1, v10, v8

    .line 406
    if-lez v1, :cond_6

    .line 408
    iget-object v1, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 410
    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 412
    check-cast v1, Lcom/google/android/material/progressindicator/k$b;

    .line 414
    iget v3, v0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 416
    move-object/from16 p3, v0

    .line 418
    move-object/from16 p6, v1

    .line 420
    move-object/from16 p4, v2

    .line 422
    move/from16 p8, v3

    .line 424
    move-object/from16 p5, v9

    .line 426
    move/from16 p9, v10

    .line 428
    move/from16 p7, v15

    .line 430
    invoke-direct/range {p3 .. p9}, Lcom/google/android/material/progressindicator/n;->l(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V

    .line 433
    :cond_6
    iget v1, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 435
    cmpg-float v1, v13, v1

    .line 437
    if-gez v1, :cond_7

    .line 439
    cmpl-float v1, v14, v8

    .line 441
    if-lez v1, :cond_7

    .line 443
    iget-object v1, v0, Lcom/google/android/material/progressindicator/n;->p:Landroid/util/Pair;

    .line 445
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 447
    check-cast v1, Lcom/google/android/material/progressindicator/k$b;

    .line 449
    iget v2, v0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 451
    move-object/from16 p4, p1

    .line 453
    move-object/from16 p5, p2

    .line 455
    move-object/from16 p3, v0

    .line 457
    move-object/from16 p6, v1

    .line 459
    move/from16 p8, v2

    .line 461
    move/from16 p9, v14

    .line 463
    move/from16 p7, v16

    .line 465
    invoke-direct/range {p3 .. p9}, Lcom/google/android/material/progressindicator/n;->l(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V

    .line 468
    :cond_7
    return-void
.end method

.method private l(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V
    .locals 12
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;FFF)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v10, 0x0

    .line 2
    const/4 v11, 0x0

    .line 3
    const/4 v7, 0x0

    .line 4
    const/4 v8, 0x0

    .line 5
    const/4 v9, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move/from16 v4, p4

    .line 12
    move/from16 v5, p5

    .line 14
    move/from16 v6, p6

    .line 16
    invoke-direct/range {v0 .. v11}, Lcom/google/android/material/progressindicator/n;->m(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFFLcom/google/android/material/progressindicator/k$b;FFFZ)V

    .line 19
    return-void
.end method

.method private m(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFFLcom/google/android/material/progressindicator/k$b;FFFZ)V
    .locals 17
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Lcom/google/android/material/progressindicator/k$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;FFF",
            "Lcom/google/android/material/progressindicator/k<",
            "Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;",
            ">.b;FFFZ)V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p6

    move-object/from16 v6, p7

    .line 1
    iget v7, v0, Lcom/google/android/material/progressindicator/n;->h:F

    move/from16 v8, p5

    invoke-static {v8, v7}, Ljava/lang/Math;->min(FF)F

    move-result v7

    .line 2
    new-instance v8, Landroid/graphics/RectF;

    neg-float v9, v4

    const/high16 v10, 0x40000000    # 2.0f

    div-float/2addr v9, v10

    neg-float v11, v7

    div-float/2addr v11, v10

    div-float/2addr v4, v10

    div-float/2addr v7, v10

    invoke-direct {v8, v9, v11, v4, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 3
    sget-object v12, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v12}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 4
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    const/4 v13, 0x0

    if-eqz v6, :cond_3

    .line 5
    iget v14, v0, Lcom/google/android/material/progressindicator/n;->h:F

    move/from16 v15, p9

    invoke-static {v15, v14}, Ljava/lang/Math;->min(FF)F

    move-result v14

    div-float v15, p8, v10

    mul-float v16, p10, v14

    move/from16 p5, v10

    .line 6
    iget v10, v0, Lcom/google/android/material/progressindicator/n;->h:F

    div-float v10, v16, v10

    invoke-static {v15, v10}, Ljava/lang/Math;->min(FF)F

    move-result v10

    .line 7
    new-instance v15, Landroid/graphics/RectF;

    invoke-direct {v15}, Landroid/graphics/RectF;-><init>()V

    const/16 p4, 0x1

    const/4 v12, 0x0

    if-eqz p11, :cond_1

    .line 8
    iget-object v9, v6, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v9, v9, v13

    sub-float/2addr v9, v10

    move/from16 v16, v13

    iget-object v13, v3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v13, v13, v16

    sub-float/2addr v13, v5

    sub-float/2addr v9, v13

    cmpl-float v13, v9, v12

    if-lez v13, :cond_0

    neg-float v13, v9

    div-float v13, v13, p5

    .line 9
    invoke-virtual {v6, v13, v12}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    add-float v9, p8, v9

    goto :goto_0

    :cond_0
    move/from16 v9, p8

    .line 10
    :goto_0
    invoke-virtual {v15, v12, v11, v4, v7}, Landroid/graphics/RectF;->set(FFFF)V

    goto :goto_2

    :cond_1
    move/from16 v16, v13

    .line 11
    iget-object v4, v6, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v4, v4, v16

    add-float/2addr v4, v10

    iget-object v13, v3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v13, v13, v16

    add-float/2addr v13, v5

    sub-float/2addr v4, v13

    cmpg-float v13, v4, v12

    if-gez v13, :cond_2

    neg-float v13, v4

    div-float v13, v13, p5

    .line 12
    invoke-virtual {v6, v13, v12}, Lcom/google/android/material/progressindicator/k$b;->g(FF)V

    sub-float v4, p8, v4

    goto :goto_1

    :cond_2
    move/from16 v4, p8

    .line 13
    :goto_1
    invoke-virtual {v15, v9, v11, v12, v7}, Landroid/graphics/RectF;->set(FFFF)V

    move v9, v4

    .line 14
    :goto_2
    new-instance v4, Landroid/graphics/RectF;

    neg-float v7, v9

    div-float v7, v7, p5

    neg-float v11, v14

    div-float v11, v11, p5

    div-float v9, v9, p5

    div-float v14, v14, p5

    invoke-direct {v4, v7, v11, v9, v14}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 15
    iget-object v7, v6, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v9, v7, v16

    aget v7, v7, p4

    invoke-virtual {v1, v9, v7}, Landroid/graphics/Canvas;->translate(FF)V

    .line 16
    iget-object v7, v6, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-virtual {v0, v7}, Lcom/google/android/material/progressindicator/k;->i([F)F

    move-result v7

    invoke-virtual {v1, v7}, Landroid/graphics/Canvas;->rotate(F)V

    .line 17
    new-instance v7, Landroid/graphics/Path;

    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 18
    sget-object v9, Landroid/graphics/Path$Direction;->CCW:Landroid/graphics/Path$Direction;

    invoke-virtual {v7, v4, v10, v10, v9}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    .line 19
    invoke-virtual {v1, v7}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 20
    iget-object v4, v6, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-virtual {v0, v4}, Lcom/google/android/material/progressindicator/k;->i([F)F

    move-result v4

    neg-float v4, v4

    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 21
    iget-object v4, v6, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v6, v4, v16

    neg-float v6, v6

    aget v4, v4, p4

    neg-float v4, v4

    invoke-virtual {v1, v6, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 22
    iget-object v4, v3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v6, v4, v16

    aget v4, v4, p4

    invoke-virtual {v1, v6, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 23
    iget-object v3, v3, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-virtual {v0, v3}, Lcom/google/android/material/progressindicator/k;->i([F)F

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Canvas;->rotate(F)V

    .line 24
    invoke-virtual {v1, v15, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 25
    invoke-virtual {v1, v8, v5, v5, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_3

    :cond_3
    move/from16 v16, v13

    const/16 p4, 0x1

    .line 26
    iget-object v4, v3, Lcom/google/android/material/progressindicator/k$b;->a:[F

    aget v6, v4, v16

    aget v4, v4, p4

    invoke-virtual {v1, v6, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 27
    iget-object v3, v3, Lcom/google/android/material/progressindicator/k$b;->b:[F

    invoke-virtual {v0, v3}, Lcom/google/android/material/progressindicator/k;->i([F)F

    move-result v3

    invoke-virtual {v1, v3}, Landroid/graphics/Canvas;->rotate(F)V

    .line 28
    invoke-virtual {v1, v8, v5, v5, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 29
    :goto_3
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method


# virtual methods
.method a(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V
    .locals 7
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 3
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    cmpl-float v0, v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 15
    move-result v0

    .line 16
    int-to-float v0, v0

    .line 17
    iput v0, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 19
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/n;->g()V

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/progressindicator/n;->e()I

    .line 25
    move-result v0

    .line 26
    int-to-float v0, v0

    .line 27
    iget v1, p2, Landroid/graphics/Rect;->left:I

    .line 29
    int-to-float v1, v1

    .line 30
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 33
    move-result v2

    .line 34
    int-to-float v2, v2

    .line 35
    const/high16 v3, 0x40000000    # 2.0f

    .line 37
    div-float/2addr v2, v3

    .line 38
    add-float/2addr v2, v1

    .line 39
    iget v1, p2, Landroid/graphics/Rect;->top:I

    .line 41
    int-to-float v1, v1

    .line 42
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 45
    move-result v4

    .line 46
    int-to-float v4, v4

    .line 47
    div-float/2addr v4, v3

    .line 48
    add-float/2addr v4, v1

    .line 49
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 52
    move-result p2

    .line 53
    int-to-float p2, p2

    .line 54
    sub-float/2addr p2, v0

    .line 55
    div-float/2addr p2, v3

    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-static {v1, p2}, Ljava/lang/Math;->max(FF)F

    .line 60
    move-result p2

    .line 61
    add-float/2addr p2, v4

    .line 62
    invoke-virtual {p1, v2, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 65
    iget-object p2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 67
    check-cast p2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 69
    iget-boolean p2, p2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->s:Z

    .line 71
    const/high16 v2, -0x40800000    # -1.0f

    .line 73
    const/high16 v4, 0x3f800000    # 1.0f

    .line 75
    if-eqz p2, :cond_1

    .line 77
    invoke-virtual {p1, v2, v4}, Landroid/graphics/Canvas;->scale(FF)V

    .line 80
    :cond_1
    iget p2, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 82
    div-float/2addr p2, v3

    .line 83
    div-float/2addr v0, v3

    .line 84
    neg-float v5, p2

    .line 85
    neg-float v6, v0

    .line 86
    invoke-virtual {p1, v5, v6, p2, v0}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 89
    iget-object p2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 91
    check-cast p2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 93
    iget v0, p2, Lcom/google/android/material/progressindicator/c;->a:I

    .line 95
    int-to-float v5, v0

    .line 96
    mul-float/2addr v5, p3

    .line 97
    iput v5, p0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 99
    const/4 v5, 0x2

    .line 100
    div-int/2addr v0, v5

    .line 101
    invoke-virtual {p2}, Lcom/google/android/material/progressindicator/c;->a()I

    .line 104
    move-result p2

    .line 105
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 108
    move-result p2

    .line 109
    int-to-float p2, p2

    .line 110
    mul-float/2addr p2, p3

    .line 111
    iput p2, p0, Lcom/google/android/material/progressindicator/n;->i:F

    .line 113
    iget-object p2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 115
    check-cast p2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 117
    iget v0, p2, Lcom/google/android/material/progressindicator/c;->l:I

    .line 119
    int-to-float v0, v0

    .line 120
    mul-float/2addr v0, p3

    .line 121
    iput v0, p0, Lcom/google/android/material/progressindicator/n;->k:F

    .line 123
    iget v0, p2, Lcom/google/android/material/progressindicator/c;->a:I

    .line 125
    int-to-float v0, v0

    .line 126
    div-float/2addr v0, v3

    .line 127
    invoke-virtual {p2}, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->j()I

    .line 130
    move-result p2

    .line 131
    int-to-float p2, p2

    .line 132
    invoke-static {v0, p2}, Ljava/lang/Math;->min(FF)F

    .line 135
    move-result p2

    .line 136
    mul-float/2addr p2, p3

    .line 137
    iput p2, p0, Lcom/google/android/material/progressindicator/n;->j:F

    .line 139
    const/4 p2, 0x3

    .line 140
    if-nez p4, :cond_2

    .line 142
    if-eqz p5, :cond_7

    .line 144
    :cond_2
    if-eqz p4, :cond_3

    .line 146
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 148
    check-cast v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 150
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->g:I

    .line 152
    if-eq v0, v5, :cond_4

    .line 154
    :cond_3
    if-eqz p5, :cond_5

    .line 156
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 158
    check-cast v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 160
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->h:I

    .line 162
    const/4 v5, 0x1

    .line 163
    if-ne v0, v5, :cond_5

    .line 165
    :cond_4
    invoke-virtual {p1, v4, v2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 168
    :cond_5
    if-nez p4, :cond_6

    .line 170
    if-eqz p5, :cond_7

    .line 172
    iget-object p4, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 174
    check-cast p4, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 176
    iget p4, p4, Lcom/google/android/material/progressindicator/c;->h:I

    .line 178
    if-eq p4, p2, :cond_7

    .line 180
    :cond_6
    iget-object p4, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 182
    check-cast p4, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 184
    iget p4, p4, Lcom/google/android/material/progressindicator/c;->a:I

    .line 186
    int-to-float p4, p4

    .line 187
    sub-float v0, v4, p3

    .line 189
    mul-float/2addr v0, p4

    .line 190
    div-float/2addr v0, v3

    .line 191
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 194
    :cond_7
    if-eqz p5, :cond_8

    .line 196
    iget-object p1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 198
    check-cast p1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 200
    iget p1, p1, Lcom/google/android/material/progressindicator/c;->h:I

    .line 202
    if-ne p1, p2, :cond_8

    .line 204
    iput p3, p0, Lcom/google/android/material/progressindicator/n;->o:F

    .line 206
    return-void

    .line 207
    :cond_8
    iput v4, p0, Lcom/google/android/material/progressindicator/n;->o:F

    .line 209
    return-void
.end method

.method b(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p3, p4}, Lcom/google/android/material/color/u;->a(II)I

    .line 5
    move-result p3

    .line 6
    const/4 p4, 0x0

    .line 7
    iput-boolean p4, p0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 9
    iget-object v1, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 11
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 13
    invoke-virtual {v1}, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->i()I

    .line 16
    move-result v1

    .line 17
    if-lez v1, :cond_1

    .line 19
    if-eqz p3, :cond_1

    .line 21
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 23
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 26
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 29
    iget-object p3, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 31
    move-object v2, p3

    .line 32
    check-cast v2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 34
    iget-object v2, v2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->u:Ljava/lang/Integer;

    .line 36
    const/high16 v3, 0x40000000    # 2.0f

    .line 38
    if-eqz v2, :cond_0

    .line 40
    check-cast p3, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 42
    iget-object p3, p3, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->u:Ljava/lang/Integer;

    .line 44
    invoke-virtual {p3}, Ljava/lang/Integer;->floatValue()F

    .line 47
    move-result p3

    .line 48
    iget-object v2, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 50
    check-cast v2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 52
    iget v2, v2, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;->t:I

    .line 54
    int-to-float v2, v2

    .line 55
    div-float/2addr v2, v3

    .line 56
    add-float/2addr v2, p3

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    iget p3, p0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 60
    div-float v2, p3, v3

    .line 62
    :goto_0
    new-instance v7, Lcom/google/android/material/progressindicator/k$b;

    .line 64
    iget p3, p0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 66
    div-float/2addr p3, v3

    .line 67
    sub-float/2addr p3, v2

    .line 68
    const/4 v2, 0x0

    .line 69
    new-array v3, v0, [F

    .line 71
    aput p3, v3, p4

    .line 73
    const/4 p3, 0x1

    .line 74
    aput v2, v3, p3

    .line 76
    new-array p3, v0, [F

    .line 78
    fill-array-data p3, :array_0

    .line 81
    invoke-direct {v7, p0, v3, p3}, Lcom/google/android/material/progressindicator/k$b;-><init>(Lcom/google/android/material/progressindicator/k;[F[F)V

    .line 84
    int-to-float v8, v1

    .line 85
    iget p3, p0, Lcom/google/android/material/progressindicator/n;->i:F

    .line 87
    mul-float/2addr p3, v8

    .line 88
    iget p4, p0, Lcom/google/android/material/progressindicator/n;->h:F

    .line 90
    div-float v10, p3, p4

    .line 92
    move v9, v8

    .line 93
    move-object v4, p0

    .line 94
    move-object v5, p1

    .line 95
    move-object v6, p2

    .line 96
    invoke-direct/range {v4 .. v10}, Lcom/google/android/material/progressindicator/n;->l(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$b;FFF)V

    .line 99
    :cond_1
    return-void

    .line 78
    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method c(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/google/android/material/progressindicator/k$a;I)V
    .locals 13
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/progressindicator/k$a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    iget v1, v0, Lcom/google/android/material/progressindicator/k$a;->c:I

    .line 5
    move/from16 v2, p4

    .line 7
    invoke-static {v1, v2}, Lcom/google/android/material/color/u;->a(II)I

    .line 10
    move-result v7

    .line 11
    iget-boolean v1, v0, Lcom/google/android/material/progressindicator/k$a;->h:Z

    .line 13
    iput-boolean v1, p0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 15
    iget v5, v0, Lcom/google/android/material/progressindicator/k$a;->a:F

    .line 17
    iget v6, v0, Lcom/google/android/material/progressindicator/k$a;->b:F

    .line 19
    iget v8, v0, Lcom/google/android/material/progressindicator/k$a;->d:I

    .line 21
    iget v10, v0, Lcom/google/android/material/progressindicator/k$a;->e:F

    .line 23
    iget v11, v0, Lcom/google/android/material/progressindicator/k$a;->f:F

    .line 25
    const/4 v12, 0x1

    .line 26
    move v9, v8

    .line 27
    move-object v2, p0

    .line 28
    move-object v3, p1

    .line 29
    move-object v4, p2

    .line 30
    invoke-direct/range {v2 .. v12}, Lcom/google/android/material/progressindicator/n;->k(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 33
    return-void
.end method

.method d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V
    .locals 11
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static/range {p5 .. p6}, Lcom/google/android/material/color/u;->a(II)I

    .line 4
    move-result v5

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 8
    const/4 v9, 0x0

    .line 9
    const/4 v10, 0x0

    .line 10
    const/4 v8, 0x0

    .line 11
    move/from16 v7, p7

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move v3, p3

    .line 17
    move v4, p4

    .line 18
    move/from16 v6, p7

    .line 20
    invoke-direct/range {v0 .. v10}, Lcom/google/android/material/progressindicator/n;->k(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIIIFFZ)V

    .line 23
    return-void
.end method

.method e()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 6
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->a:I

    .line 8
    check-cast v0, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 10
    iget v0, v0, Lcom/google/android/material/progressindicator/c;->l:I

    .line 12
    mul-int/lit8 v0, v0, 0x2

    .line 14
    add-int/2addr v0, v1

    .line 15
    return v0
.end method

.method f()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method g()V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 5
    invoke-virtual {v1}, Landroid/graphics/Path;->rewind()V

    .line 8
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 10
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 12
    iget-boolean v2, v0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 14
    invoke-virtual {v1, v2}, Lcom/google/android/material/progressindicator/c;->b(Z)Z

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v1, :cond_2

    .line 22
    iget-boolean v1, v0, Lcom/google/android/material/progressindicator/n;->n:Z

    .line 24
    if-eqz v1, :cond_0

    .line 26
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 28
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 30
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->j:I

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->a:Lcom/google/android/material/progressindicator/c;

    .line 35
    check-cast v1, Lcom/google/android/material/progressindicator/LinearProgressIndicatorSpec;

    .line 37
    iget v1, v1, Lcom/google/android/material/progressindicator/c;->k:I

    .line 39
    :goto_0
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 41
    int-to-float v1, v1

    .line 42
    div-float v1, v4, v1

    .line 44
    float-to-int v1, v1

    .line 45
    int-to-float v5, v1

    .line 46
    div-float/2addr v4, v5

    .line 47
    iput v4, v0, Lcom/google/android/material/progressindicator/n;->l:F

    .line 49
    move v4, v3

    .line 50
    :goto_1
    if-gt v4, v1, :cond_1

    .line 52
    iget-object v5, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 54
    mul-int/lit8 v12, v4, 0x2

    .line 56
    int-to-float v6, v12

    .line 57
    const v13, 0x3ef5c28f    # 0.48f

    .line 60
    add-float/2addr v6, v13

    .line 61
    add-int/lit8 v7, v12, 0x1

    .line 63
    int-to-float v10, v7

    .line 64
    sub-float v8, v10, v13

    .line 66
    const/high16 v11, 0x3f800000    # 1.0f

    .line 68
    const/4 v7, 0x0

    .line 69
    const/high16 v9, 0x3f800000    # 1.0f

    .line 71
    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 74
    iget-object v14, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 76
    add-float v15, v10, v13

    .line 78
    add-int/lit8 v12, v12, 0x2

    .line 80
    int-to-float v5, v12

    .line 81
    sub-float v17, v5, v13

    .line 83
    const/16 v20, 0x0

    .line 85
    const/high16 v16, 0x3f800000    # 1.0f

    .line 87
    const/16 v18, 0x0

    .line 89
    move/from16 v19, v5

    .line 91
    invoke-virtual/range {v14 .. v20}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 94
    add-int/lit8 v4, v4, 0x1

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 99
    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 102
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 104
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->l:F

    .line 106
    const/high16 v5, 0x40000000    # 2.0f

    .line 108
    div-float/2addr v4, v5

    .line 109
    const/high16 v5, -0x40000000    # -2.0f

    .line 111
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 114
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 116
    const/high16 v4, 0x3f800000    # 1.0f

    .line 118
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 121
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 123
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->e:Landroid/graphics/Matrix;

    .line 125
    invoke-virtual {v1, v2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 128
    goto :goto_2

    .line 129
    :cond_2
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 131
    iget v4, v0, Lcom/google/android/material/progressindicator/n;->g:F

    .line 133
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 136
    :goto_2
    iget-object v1, v0, Lcom/google/android/material/progressindicator/k;->d:Landroid/graphics/PathMeasure;

    .line 138
    iget-object v2, v0, Lcom/google/android/material/progressindicator/k;->b:Landroid/graphics/Path;

    .line 140
    invoke-virtual {v1, v2, v3}, Landroid/graphics/PathMeasure;->setPath(Landroid/graphics/Path;Z)V

    .line 143
    return-void
.end method
