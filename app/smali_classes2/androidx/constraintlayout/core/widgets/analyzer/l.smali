.class public Landroidx/constraintlayout/core/widgets/analyzer/l;
.super Landroidx/constraintlayout/core/widgets/analyzer/p;
.source "HorizontalWidgetRun.java"


# static fields
.field private static k:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 4
    sput-object v0, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 6
    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/p;-><init>(Landroidx/constraintlayout/core/widgets/e;)V

    .line 4
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 6
    sget-object v0, Landroidx/constraintlayout/core/widgets/analyzer/f$a;->LEFT:Landroidx/constraintlayout/core/widgets/analyzer/f$a;

    .line 8
    iput-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->e:Landroidx/constraintlayout/core/widgets/analyzer/f$a;

    .line 10
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 12
    sget-object v0, Landroidx/constraintlayout/core/widgets/analyzer/f$a;->RIGHT:Landroidx/constraintlayout/core/widgets/analyzer/f$a;

    .line 14
    iput-object v0, p1, Landroidx/constraintlayout/core/widgets/analyzer/f;->e:Landroidx/constraintlayout/core/widgets/analyzer/f$a;

    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->f:I

    .line 19
    return-void
.end method

.method private u([IIIIIFI)V
    .locals 2

    .prologue
    .line 1
    sub-int/2addr p3, p2

    .line 2
    sub-int/2addr p5, p4

    .line 3
    const/4 p2, -0x1

    .line 4
    const/4 p4, 0x0

    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p7, p2, :cond_2

    .line 10
    if-eqz p7, :cond_1

    .line 12
    if-eq p7, v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    int-to-float p2, p3

    .line 16
    mul-float/2addr p2, p6

    .line 17
    add-float/2addr p2, v0

    .line 18
    float-to-int p2, p2

    .line 19
    aput p3, p1, p4

    .line 21
    aput p2, p1, v1

    .line 23
    return-void

    .line 24
    :cond_1
    int-to-float p2, p5

    .line 25
    mul-float/2addr p2, p6

    .line 26
    add-float/2addr p2, v0

    .line 27
    float-to-int p2, p2

    .line 28
    aput p2, p1, p4

    .line 30
    aput p5, p1, v1

    .line 32
    return-void

    .line 33
    :cond_2
    int-to-float p2, p5

    .line 34
    mul-float/2addr p2, p6

    .line 35
    add-float/2addr p2, v0

    .line 36
    float-to-int p2, p2

    .line 37
    int-to-float p7, p3

    .line 38
    div-float/2addr p7, p6

    .line 39
    add-float/2addr p7, v0

    .line 40
    float-to-int p6, p7

    .line 41
    if-gt p2, p3, :cond_3

    .line 43
    aput p2, p1, p4

    .line 45
    aput p5, p1, v1

    .line 47
    return-void

    .line 48
    :cond_3
    if-gt p6, p5, :cond_4

    .line 50
    aput p3, p1, p4

    .line 52
    aput p6, p1, v1

    .line 54
    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/core/widgets/analyzer/d;)V
    .locals 13

    .prologue
    .line 1
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/l$a;->a:[I

    .line 3
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->j:Landroidx/constraintlayout/core/widgets/analyzer/p$b;

    .line 5
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v2

    .line 9
    aget v1, v1, v2

    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x3

    .line 13
    const/4 v8, 0x1

    .line 14
    const/4 v9, 0x0

    .line 15
    if-eq v1, v8, :cond_1

    .line 17
    if-eq v1, v2, :cond_1

    .line 19
    if-eq v1, v3, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 26
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 28
    invoke-virtual {p0, p1, v2, v1, v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->q(Landroidx/constraintlayout/core/widgets/analyzer/d;Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/widgets/d;I)V

    .line 31
    return-void

    .line 32
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 34
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 36
    const/high16 v10, 0x3f000000    # 0.5f

    .line 38
    if-nez v1, :cond_1e

    .line 40
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 42
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 44
    if-ne v1, v4, :cond_1e

    .line 46
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 48
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 50
    if-eq v4, v2, :cond_1d

    .line 52
    if-eq v4, v3, :cond_2

    .line 54
    goto/16 :goto_8

    .line 56
    :cond_2
    iget v2, v1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 58
    const/4 v4, -0x1

    .line 59
    if-eqz v2, :cond_7

    .line 61
    if-ne v2, v3, :cond_3

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->B()I

    .line 67
    move-result v1

    .line 68
    if-eq v1, v4, :cond_6

    .line 70
    if-eqz v1, :cond_5

    .line 72
    if-eq v1, v8, :cond_4

    .line 74
    move v1, v9

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 78
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 80
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 82
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 84
    int-to-float v2, v2

    .line 85
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 88
    move-result v1

    .line 89
    :goto_1
    mul-float/2addr v1, v2

    .line 90
    add-float/2addr v1, v10

    .line 91
    float-to-int v1, v1

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 95
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 97
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 99
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 101
    int-to-float v2, v2

    .line 102
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 105
    move-result v1

    .line 106
    div-float/2addr v2, v1

    .line 107
    add-float/2addr v2, v10

    .line 108
    float-to-int v1, v2

    .line 109
    goto :goto_2

    .line 110
    :cond_6
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 112
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 114
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 116
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 118
    int-to-float v2, v2

    .line 119
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 122
    move-result v1

    .line 123
    goto :goto_1

    .line 124
    :goto_2
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 126
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 129
    goto/16 :goto_8

    .line 131
    :cond_7
    :goto_3
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 133
    iget-object v11, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 135
    iget-object v12, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 137
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 139
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 141
    if-eqz v2, :cond_8

    .line 143
    move v2, v8

    .line 144
    goto :goto_4

    .line 145
    :cond_8
    move v2, v9

    .line 146
    :goto_4
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 148
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 150
    if-eqz v3, :cond_9

    .line 152
    move v3, v8

    .line 153
    goto :goto_5

    .line 154
    :cond_9
    move v3, v9

    .line 155
    :goto_5
    iget-object v5, v1, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 157
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 159
    if-eqz v5, :cond_a

    .line 161
    move v5, v8

    .line 162
    goto :goto_6

    .line 163
    :cond_a
    move v5, v9

    .line 164
    :goto_6
    iget-object v6, v1, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 166
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 168
    if-eqz v6, :cond_b

    .line 170
    move v6, v8

    .line 171
    goto :goto_7

    .line 172
    :cond_b
    move v6, v9

    .line 173
    :goto_7
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->B()I

    .line 176
    move-result v7

    .line 177
    if-eqz v2, :cond_11

    .line 179
    if-eqz v3, :cond_11

    .line 181
    if-eqz v5, :cond_11

    .line 183
    if-eqz v6, :cond_11

    .line 185
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 187
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 190
    move-result v6

    .line 191
    iget-boolean v1, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 193
    if-eqz v1, :cond_d

    .line 195
    iget-boolean v1, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 197
    if-eqz v1, :cond_d

    .line 199
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 201
    iget-boolean v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 203
    if-eqz v2, :cond_26

    .line 205
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 207
    iget-boolean v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 209
    if-nez v2, :cond_c

    .line 211
    goto/16 :goto_9

    .line 213
    :cond_c
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 215
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 218
    move-result-object v1

    .line 219
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 221
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 223
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 225
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 227
    add-int/2addr v2, v1

    .line 228
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 230
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 232
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    move-result-object v1

    .line 236
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 238
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 240
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 242
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 244
    sub-int v3, v1, v3

    .line 246
    iget v1, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 248
    iget v4, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 250
    add-int/2addr v4, v1

    .line 251
    iget v1, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 253
    iget v5, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 255
    sub-int v5, v1, v5

    .line 257
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 259
    move-object v0, p0

    .line 260
    invoke-direct/range {v0 .. v7}, Landroidx/constraintlayout/core/widgets/analyzer/l;->u([IIIIIFI)V

    .line 263
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 265
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 267
    aget v2, v2, v9

    .line 269
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 272
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 274
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 276
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 278
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 280
    aget v2, v2, v8

    .line 282
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 285
    return-void

    .line 286
    :cond_d
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 288
    iget-boolean v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 290
    if-eqz v2, :cond_f

    .line 292
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 294
    iget-boolean v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 296
    if-eqz v3, :cond_f

    .line 298
    iget-boolean v3, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 300
    if-eqz v3, :cond_26

    .line 302
    iget-boolean v3, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 304
    if-nez v3, :cond_e

    .line 306
    goto/16 :goto_9

    .line 308
    :cond_e
    iget v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 310
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 312
    add-int/2addr v3, v1

    .line 313
    iget v1, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 315
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 317
    sub-int/2addr v1, v2

    .line 318
    iget-object v2, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 320
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 323
    move-result-object v2

    .line 324
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 326
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 328
    iget v4, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 330
    add-int/2addr v4, v2

    .line 331
    iget-object v2, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 333
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 339
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 341
    iget v5, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 343
    sub-int v5, v2, v5

    .line 345
    move v2, v3

    .line 346
    move v3, v1

    .line 347
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 349
    move-object v0, p0

    .line 350
    invoke-direct/range {v0 .. v7}, Landroidx/constraintlayout/core/widgets/analyzer/l;->u([IIIIIFI)V

    .line 353
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 355
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 357
    aget v2, v2, v9

    .line 359
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 362
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 364
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 366
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 368
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 370
    aget v2, v2, v8

    .line 372
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 375
    :cond_f
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 377
    iget-boolean v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 379
    if-eqz v2, :cond_26

    .line 381
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 383
    iget-boolean v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 385
    if-eqz v2, :cond_26

    .line 387
    iget-boolean v2, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 389
    if-eqz v2, :cond_26

    .line 391
    iget-boolean v2, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 393
    if-nez v2, :cond_10

    .line 395
    goto/16 :goto_9

    .line 397
    :cond_10
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 399
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 402
    move-result-object v1

    .line 403
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 405
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 407
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 409
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 411
    add-int/2addr v2, v1

    .line 412
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 414
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 416
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 419
    move-result-object v1

    .line 420
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 422
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 424
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 426
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 428
    sub-int v3, v1, v3

    .line 430
    iget-object v1, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 432
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 435
    move-result-object v1

    .line 436
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 438
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 440
    iget v4, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 442
    add-int/2addr v4, v1

    .line 443
    iget-object v1, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 445
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 448
    move-result-object v1

    .line 449
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 451
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 453
    iget v5, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 455
    sub-int v5, v1, v5

    .line 457
    sget-object v1, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 459
    move-object v0, p0

    .line 460
    invoke-direct/range {v0 .. v7}, Landroidx/constraintlayout/core/widgets/analyzer/l;->u([IIIIIFI)V

    .line 463
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 465
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 467
    aget v2, v2, v9

    .line 469
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 472
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 474
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 476
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 478
    sget-object v2, Landroidx/constraintlayout/core/widgets/analyzer/l;->k:[I

    .line 480
    aget v2, v2, v8

    .line 482
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 485
    goto/16 :goto_8

    .line 487
    :cond_11
    if-eqz v2, :cond_17

    .line 489
    if-eqz v5, :cond_17

    .line 491
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 493
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 495
    if-eqz v1, :cond_26

    .line 497
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 499
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 501
    if-nez v1, :cond_12

    .line 503
    goto/16 :goto_9

    .line 505
    :cond_12
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 507
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 510
    move-result v1

    .line 511
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 513
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 515
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 518
    move-result-object v2

    .line 519
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 521
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 523
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 525
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 527
    add-int/2addr v2, v3

    .line 528
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 530
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 532
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 535
    move-result-object v3

    .line 536
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 538
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 540
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 542
    iget v5, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 544
    sub-int/2addr v3, v5

    .line 545
    if-eq v7, v4, :cond_15

    .line 547
    if-eqz v7, :cond_15

    .line 549
    if-eq v7, v8, :cond_13

    .line 551
    goto/16 :goto_8

    .line 553
    :cond_13
    sub-int/2addr v3, v2

    .line 554
    invoke-virtual {p0, v3, v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 557
    move-result v2

    .line 558
    int-to-float v3, v2

    .line 559
    div-float/2addr v3, v1

    .line 560
    add-float/2addr v3, v10

    .line 561
    float-to-int v3, v3

    .line 562
    invoke-virtual {p0, v3, v8}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 565
    move-result v4

    .line 566
    if-eq v3, v4, :cond_14

    .line 568
    int-to-float v2, v4

    .line 569
    mul-float/2addr v2, v1

    .line 570
    add-float/2addr v2, v10

    .line 571
    float-to-int v2, v2

    .line 572
    :cond_14
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 574
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 577
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 579
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 581
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 583
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 586
    goto/16 :goto_8

    .line 588
    :cond_15
    sub-int/2addr v3, v2

    .line 589
    invoke-virtual {p0, v3, v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 592
    move-result v2

    .line 593
    int-to-float v3, v2

    .line 594
    mul-float/2addr v3, v1

    .line 595
    add-float/2addr v3, v10

    .line 596
    float-to-int v3, v3

    .line 597
    invoke-virtual {p0, v3, v8}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 600
    move-result v4

    .line 601
    if-eq v3, v4, :cond_16

    .line 603
    int-to-float v2, v4

    .line 604
    div-float/2addr v2, v1

    .line 605
    add-float/2addr v2, v10

    .line 606
    float-to-int v2, v2

    .line 607
    :cond_16
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 609
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 612
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 614
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 616
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 618
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 621
    goto/16 :goto_8

    .line 623
    :cond_17
    if-eqz v3, :cond_1e

    .line 625
    if-eqz v6, :cond_1e

    .line 627
    iget-boolean v1, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 629
    if-eqz v1, :cond_26

    .line 631
    iget-boolean v1, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 633
    if-nez v1, :cond_18

    .line 635
    goto/16 :goto_9

    .line 637
    :cond_18
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 639
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 642
    move-result v1

    .line 643
    iget-object v2, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 645
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 648
    move-result-object v2

    .line 649
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 651
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 653
    iget v3, v11, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 655
    add-int/2addr v2, v3

    .line 656
    iget-object v3, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 658
    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 661
    move-result-object v3

    .line 662
    check-cast v3, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 664
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 666
    iget v5, v12, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 668
    sub-int/2addr v3, v5

    .line 669
    if-eq v7, v4, :cond_1b

    .line 671
    if-eqz v7, :cond_19

    .line 673
    if-eq v7, v8, :cond_1b

    .line 675
    goto :goto_8

    .line 676
    :cond_19
    sub-int/2addr v3, v2

    .line 677
    invoke-virtual {p0, v3, v8}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 680
    move-result v2

    .line 681
    int-to-float v3, v2

    .line 682
    mul-float/2addr v3, v1

    .line 683
    add-float/2addr v3, v10

    .line 684
    float-to-int v3, v3

    .line 685
    invoke-virtual {p0, v3, v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 688
    move-result v4

    .line 689
    if-eq v3, v4, :cond_1a

    .line 691
    int-to-float v2, v4

    .line 692
    div-float/2addr v2, v1

    .line 693
    add-float/2addr v2, v10

    .line 694
    float-to-int v2, v2

    .line 695
    :cond_1a
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 697
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 700
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 702
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 704
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 706
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 709
    goto :goto_8

    .line 710
    :cond_1b
    sub-int/2addr v3, v2

    .line 711
    invoke-virtual {p0, v3, v8}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 714
    move-result v2

    .line 715
    int-to-float v3, v2

    .line 716
    div-float/2addr v3, v1

    .line 717
    add-float/2addr v3, v10

    .line 718
    float-to-int v3, v3

    .line 719
    invoke-virtual {p0, v3, v9}, Landroidx/constraintlayout/core/widgets/analyzer/p;->g(II)I

    .line 722
    move-result v4

    .line 723
    if-eq v3, v4, :cond_1c

    .line 725
    int-to-float v2, v4

    .line 726
    mul-float/2addr v2, v1

    .line 727
    add-float/2addr v2, v10

    .line 728
    float-to-int v2, v2

    .line 729
    :cond_1c
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 731
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 734
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 736
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 738
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 740
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 743
    goto :goto_8

    .line 744
    :cond_1d
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 747
    move-result-object v1

    .line 748
    if-eqz v1, :cond_1e

    .line 750
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 752
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 754
    iget-boolean v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 756
    if-eqz v2, :cond_1e

    .line 758
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 760
    iget v2, v2, Landroidx/constraintlayout/core/widgets/e;->B:F

    .line 762
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 764
    int-to-float v1, v1

    .line 765
    mul-float/2addr v1, v2

    .line 766
    add-float/2addr v1, v10

    .line 767
    float-to-int v1, v1

    .line 768
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 770
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 773
    :cond_1e
    :goto_8
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 775
    iget-boolean v2, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 777
    if-eqz v2, :cond_26

    .line 779
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 781
    iget-boolean v3, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->c:Z

    .line 783
    if-nez v3, :cond_1f

    .line 785
    goto/16 :goto_9

    .line 787
    :cond_1f
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 789
    if-eqz v1, :cond_20

    .line 791
    iget-boolean v1, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 793
    if-eqz v1, :cond_20

    .line 795
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 797
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 799
    if-eqz v1, :cond_20

    .line 801
    goto/16 :goto_9

    .line 803
    :cond_20
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 805
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 807
    if-nez v1, :cond_21

    .line 809
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 811
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 813
    if-ne v1, v2, :cond_21

    .line 815
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 817
    iget v2, v1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 819
    if-nez v2, :cond_21

    .line 821
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 824
    move-result v1

    .line 825
    if-nez v1, :cond_21

    .line 827
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 829
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 831
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 834
    move-result-object v1

    .line 835
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 837
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 839
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 841
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 844
    move-result-object v2

    .line 845
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 847
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 849
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 851
    iget v4, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 853
    add-int/2addr v1, v4

    .line 854
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 856
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 858
    iget v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 860
    add-int/2addr v2, v4

    .line 861
    sub-int v4, v2, v1

    .line 863
    invoke-virtual {v3, v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 866
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 868
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 871
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 873
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 876
    return-void

    .line 877
    :cond_21
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 879
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 881
    if-nez v1, :cond_23

    .line 883
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 885
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 887
    if-ne v1, v2, :cond_23

    .line 889
    iget v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->a:I

    .line 891
    if-ne v1, v8, :cond_23

    .line 893
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 895
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 897
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 900
    move-result v1

    .line 901
    if-lez v1, :cond_23

    .line 903
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 905
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 907
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 910
    move-result v1

    .line 911
    if-lez v1, :cond_23

    .line 913
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 915
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 917
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 920
    move-result-object v1

    .line 921
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 923
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 925
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 927
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 930
    move-result-object v2

    .line 931
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 933
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 935
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 937
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 939
    add-int/2addr v1, v3

    .line 940
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 942
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 944
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 946
    add-int/2addr v2, v3

    .line 947
    sub-int/2addr v2, v1

    .line 948
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 950
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/g;->m:I

    .line 952
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 955
    move-result v1

    .line 956
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 958
    iget v3, v2, Landroidx/constraintlayout/core/widgets/e;->A:I

    .line 960
    iget v2, v2, Landroidx/constraintlayout/core/widgets/e;->z:I

    .line 962
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 965
    move-result v1

    .line 966
    if-lez v3, :cond_22

    .line 968
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 971
    move-result v1

    .line 972
    :cond_22
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 974
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 977
    :cond_23
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 979
    iget-boolean v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 981
    if-nez v1, :cond_24

    .line 983
    goto :goto_9

    .line 984
    :cond_24
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 986
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 988
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 991
    move-result-object v1

    .line 992
    check-cast v1, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 994
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 996
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 998
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1001
    move-result-object v2

    .line 1002
    check-cast v2, Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1004
    iget v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1006
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1008
    iget v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 1010
    add-int/2addr v3, v4

    .line 1011
    iget v4, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1013
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1015
    iget v5, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 1017
    add-int/2addr v4, v5

    .line 1018
    iget-object v5, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 1020
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/e;->E()F

    .line 1023
    move-result v5

    .line 1024
    if-ne v1, v2, :cond_25

    .line 1026
    iget v3, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1028
    iget v4, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1030
    move v5, v10

    .line 1031
    :cond_25
    sub-int/2addr v4, v3

    .line 1032
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 1034
    iget v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1036
    sub-int/2addr v4, v1

    .line 1037
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1039
    int-to-float v2, v3

    .line 1040
    add-float/2addr v2, v10

    .line 1041
    int-to-float v3, v4

    .line 1042
    mul-float/2addr v3, v5

    .line 1043
    add-float/2addr v3, v2

    .line 1044
    float-to-int v2, v3

    .line 1045
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 1048
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1050
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 1052
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1054
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 1056
    iget v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 1058
    add-int/2addr v2, v3

    .line 1059
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/f;->e(I)V

    .line 1062
    :cond_26
    :goto_9
    return-void
.end method

.method d()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 9
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 12
    move-result v0

    .line 13
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 18
    iget-boolean v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 20
    if-nez v0, :cond_3

    .line 22
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 30
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 32
    if-eq v0, v1, :cond_5

    .line 34
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 36
    if-ne v0, v1, :cond_2

    .line 38
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 40
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 46
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 49
    move-result-object v2

    .line 50
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 52
    if-eq v2, v3, :cond_1

    .line 54
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 57
    move-result-object v2

    .line 58
    if-ne v2, v1, :cond_2

    .line 60
    :cond_1
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 63
    move-result v1

    .line 64
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 66
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 68
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 71
    move-result v2

    .line 72
    sub-int/2addr v1, v2

    .line 73
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 75
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 77
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 80
    move-result v2

    .line 81
    sub-int/2addr v1, v2

    .line 82
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 84
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 86
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 88
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 90
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 92
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 95
    move-result v4

    .line 96
    invoke-virtual {p0, v2, v3, v4}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 99
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 101
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 103
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 105
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 107
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 109
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 112
    move-result v3

    .line 113
    neg-int v3, v3

    .line 114
    invoke-virtual {p0, v2, v0, v3}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 117
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 119
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 122
    return-void

    .line 123
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 125
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 127
    if-ne v0, v1, :cond_5

    .line 129
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 131
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 133
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 136
    move-result v1

    .line 137
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/g;->e(I)V

    .line 140
    goto :goto_0

    .line 141
    :cond_3
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 143
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 145
    if-ne v0, v1, :cond_5

    .line 147
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 149
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_5

    .line 155
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 158
    move-result-object v2

    .line 159
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 161
    if-eq v2, v3, :cond_4

    .line 163
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 166
    move-result-object v2

    .line 167
    if-ne v2, v1, :cond_5

    .line 169
    :cond_4
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 171
    iget-object v2, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 173
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 175
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 177
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 179
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 182
    move-result v3

    .line 183
    invoke-virtual {p0, v1, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 186
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 188
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 190
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 192
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 194
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 196
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 199
    move-result v2

    .line 200
    neg-int v2, v2

    .line 201
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 204
    return-void

    .line 205
    :cond_5
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 207
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 209
    const/4 v2, 0x0

    .line 210
    const/4 v3, 0x1

    .line 211
    if-eqz v1, :cond_c

    .line 213
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 215
    iget-boolean v4, v1, Landroidx/constraintlayout/core/widgets/e;->a:Z

    .line 217
    if-eqz v4, :cond_c

    .line 219
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 221
    aget-object v4, v0, v2

    .line 223
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 225
    if-eqz v5, :cond_9

    .line 227
    aget-object v6, v0, v3

    .line 229
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 231
    if-eqz v6, :cond_9

    .line 233
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_6

    .line 239
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 241
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 243
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 245
    aget-object v1, v1, v2

    .line 247
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 250
    move-result v1

    .line 251
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 253
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 255
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 257
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 259
    aget-object v1, v1, v3

    .line 261
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 264
    move-result v1

    .line 265
    neg-int v1, v1

    .line 266
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 268
    return-void

    .line 269
    :cond_6
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 271
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 273
    aget-object v0, v0, v2

    .line 275
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 278
    move-result-object v0

    .line 279
    if-eqz v0, :cond_7

    .line 281
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 283
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 285
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 287
    aget-object v2, v4, v2

    .line 289
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 292
    move-result v2

    .line 293
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 296
    :cond_7
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 298
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 300
    aget-object v0, v0, v3

    .line 302
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 305
    move-result-object v0

    .line 306
    if-eqz v0, :cond_8

    .line 308
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 310
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 312
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 314
    aget-object v2, v2, v3

    .line 316
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 319
    move-result v2

    .line 320
    neg-int v2, v2

    .line 321
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 324
    :cond_8
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 326
    iput-boolean v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->b:Z

    .line 328
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 330
    iput-boolean v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->b:Z

    .line 332
    return-void

    .line 333
    :cond_9
    if-eqz v5, :cond_a

    .line 335
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 338
    move-result-object v0

    .line 339
    if-eqz v0, :cond_1a

    .line 341
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 343
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 345
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 347
    aget-object v2, v3, v2

    .line 349
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 352
    move-result v2

    .line 353
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 356
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 358
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 360
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 362
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 364
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 367
    return-void

    .line 368
    :cond_a
    aget-object v0, v0, v3

    .line 370
    iget-object v2, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 372
    if-eqz v2, :cond_b

    .line 374
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 377
    move-result-object v0

    .line 378
    if-eqz v0, :cond_1a

    .line 380
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 382
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 384
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 386
    aget-object v2, v2, v3

    .line 388
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 391
    move-result v2

    .line 392
    neg-int v2, v2

    .line 393
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 396
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 398
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 400
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 402
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 404
    neg-int v2, v2

    .line 405
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 408
    return-void

    .line 409
    :cond_b
    instance-of v0, v1, Landroidx/constraintlayout/core/widgets/i;

    .line 411
    if-nez v0, :cond_1a

    .line 413
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 416
    move-result-object v0

    .line 417
    if-eqz v0, :cond_1a

    .line 419
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 421
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->CENTER:Landroidx/constraintlayout/core/widgets/d$a;

    .line 423
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 426
    move-result-object v0

    .line 427
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 429
    if-nez v0, :cond_1a

    .line 431
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 433
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 436
    move-result-object v0

    .line 437
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 439
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 441
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 443
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 445
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 448
    move-result v2

    .line 449
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 452
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 454
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 456
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 458
    iget v2, v2, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 460
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 463
    return-void

    .line 464
    :cond_c
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 466
    sget-object v4, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 468
    if-ne v1, v4, :cond_13

    .line 470
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 472
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 474
    const/4 v5, 0x2

    .line 475
    if-eq v4, v5, :cond_11

    .line 477
    const/4 v5, 0x3

    .line 478
    if-eq v4, v5, :cond_d

    .line 480
    goto/16 :goto_1

    .line 482
    :cond_d
    iget v4, v1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 484
    if-ne v4, v5, :cond_10

    .line 486
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 488
    iput-object p0, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 490
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 492
    iput-object p0, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 494
    iget-object v4, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 496
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 498
    iput-object p0, v5, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 500
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 502
    iput-object p0, v4, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 504
    iput-object p0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 506
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D0()Z

    .line 509
    move-result v0

    .line 510
    if-eqz v0, :cond_e

    .line 512
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 514
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 516
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 518
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 520
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 522
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 527
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 529
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 531
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 533
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 535
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 538
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 540
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 542
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 544
    iput-object p0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->a:Landroidx/constraintlayout/core/widgets/analyzer/d;

    .line 546
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 548
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 550
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 552
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 555
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 557
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 559
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 561
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 563
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 565
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 568
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 570
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 572
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 574
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 576
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 578
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 581
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 583
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 585
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 587
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 589
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 591
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 594
    goto/16 :goto_1

    .line 596
    :cond_e
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 598
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 601
    move-result v0

    .line 602
    if-eqz v0, :cond_f

    .line 604
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 606
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 608
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 610
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 612
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 614
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 617
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 619
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 621
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 623
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 625
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 627
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 630
    goto/16 :goto_1

    .line 632
    :cond_f
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 634
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 636
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 638
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 640
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 642
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 645
    goto/16 :goto_1

    .line 647
    :cond_10
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 649
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 651
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 653
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 656
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 658
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 660
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 663
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 665
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 667
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 669
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 671
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 673
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 676
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 678
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 680
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 682
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 684
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 686
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 689
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 691
    iput-boolean v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->b:Z

    .line 693
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 695
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 697
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 700
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 702
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 704
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 706
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 709
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 711
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 713
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 715
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 718
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 720
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 722
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 724
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 727
    goto :goto_1

    .line 728
    :cond_11
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 731
    move-result-object v0

    .line 732
    if-nez v0, :cond_12

    .line 734
    goto :goto_1

    .line 735
    :cond_12
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->f:Landroidx/constraintlayout/core/widgets/analyzer/n;

    .line 737
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 739
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 741
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->l:Ljava/util/List;

    .line 743
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 746
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 748
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 750
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 753
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 755
    iput-boolean v3, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->b:Z

    .line 757
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 759
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 761
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 764
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 766
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->k:Ljava/util/List;

    .line 768
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 770
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 773
    :cond_13
    :goto_1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 775
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 777
    aget-object v4, v1, v2

    .line 779
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 781
    if-eqz v5, :cond_17

    .line 783
    aget-object v6, v1, v3

    .line 785
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 787
    if-eqz v6, :cond_17

    .line 789
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->B0()Z

    .line 792
    move-result v0

    .line 793
    if-eqz v0, :cond_14

    .line 795
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 797
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 799
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 801
    aget-object v1, v1, v2

    .line 803
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 806
    move-result v1

    .line 807
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 809
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 811
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 813
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 815
    aget-object v1, v1, v3

    .line 817
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 820
    move-result v1

    .line 821
    neg-int v1, v1

    .line 822
    iput v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->f:I

    .line 824
    return-void

    .line 825
    :cond_14
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 827
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 829
    aget-object v0, v0, v2

    .line 831
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 834
    move-result-object v0

    .line 835
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 837
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 839
    aget-object v1, v1, v3

    .line 841
    invoke-virtual {p0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 844
    move-result-object v1

    .line 845
    if-eqz v0, :cond_15

    .line 847
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->b(Landroidx/constraintlayout/core/widgets/analyzer/d;)V

    .line 850
    :cond_15
    if-eqz v1, :cond_16

    .line 852
    invoke-virtual {v1, p0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->b(Landroidx/constraintlayout/core/widgets/analyzer/d;)V

    .line 855
    :cond_16
    sget-object v0, Landroidx/constraintlayout/core/widgets/analyzer/p$b;->CENTER:Landroidx/constraintlayout/core/widgets/analyzer/p$b;

    .line 857
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->j:Landroidx/constraintlayout/core/widgets/analyzer/p$b;

    .line 859
    return-void

    .line 860
    :cond_17
    if-eqz v5, :cond_18

    .line 862
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 865
    move-result-object v0

    .line 866
    if-eqz v0, :cond_1a

    .line 868
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 870
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 872
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 874
    aget-object v2, v4, v2

    .line 876
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 879
    move-result v2

    .line 880
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 883
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 885
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 887
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 889
    invoke-virtual {p0, v0, v1, v3, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->c(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;ILandroidx/constraintlayout/core/widgets/analyzer/g;)V

    .line 892
    return-void

    .line 893
    :cond_18
    aget-object v1, v1, v3

    .line 895
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 897
    if-eqz v2, :cond_19

    .line 899
    invoke-virtual {p0, v1}, Landroidx/constraintlayout/core/widgets/analyzer/p;->h(Landroidx/constraintlayout/core/widgets/d;)Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 902
    move-result-object v0

    .line 903
    if-eqz v0, :cond_1a

    .line 905
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 907
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 909
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 911
    aget-object v2, v2, v3

    .line 913
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 916
    move-result v2

    .line 917
    neg-int v2, v2

    .line 918
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 921
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 923
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 925
    const/4 v2, -0x1

    .line 926
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 928
    invoke-virtual {p0, v0, v1, v2, v3}, Landroidx/constraintlayout/core/widgets/analyzer/p;->c(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;ILandroidx/constraintlayout/core/widgets/analyzer/g;)V

    .line 931
    return-void

    .line 932
    :cond_19
    instance-of v1, v0, Landroidx/constraintlayout/core/widgets/i;

    .line 934
    if-nez v1, :cond_1a

    .line 936
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 939
    move-result-object v0

    .line 940
    if-eqz v0, :cond_1a

    .line 942
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 944
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 947
    move-result-object v0

    .line 948
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->e:Landroidx/constraintlayout/core/widgets/analyzer/l;

    .line 950
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 952
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 954
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 956
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->o0()I

    .line 959
    move-result v2

    .line 960
    invoke-virtual {p0, v1, v0, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->b(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;I)V

    .line 963
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 965
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 967
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 969
    invoke-virtual {p0, v0, v1, v3, v2}, Landroidx/constraintlayout/core/widgets/analyzer/p;->c(Landroidx/constraintlayout/core/widgets/analyzer/f;Landroidx/constraintlayout/core/widgets/analyzer/f;ILandroidx/constraintlayout/core/widgets/analyzer/g;)V

    .line 972
    :cond_1a
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 3
    iget-boolean v1, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 9
    iget v0, v0, Landroidx/constraintlayout/core/widgets/analyzer/f;->g:I

    .line 11
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->g2(I)V

    .line 14
    :cond_0
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->c:Landroidx/constraintlayout/core/widgets/analyzer/m;

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 6
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->c()V

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->c()V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 16
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/f;->c()V

    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 22
    return-void
.end method

.method n()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->g:Z

    .line 4
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 6
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->c()V

    .line 9
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->h:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 11
    iput-boolean v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 13
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 15
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/analyzer/f;->c()V

    .line 18
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->i:Landroidx/constraintlayout/core/widgets/analyzer/f;

    .line 20
    iput-boolean v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 22
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->e:Landroidx/constraintlayout/core/widgets/analyzer/g;

    .line 24
    iput-boolean v0, v1, Landroidx/constraintlayout/core/widgets/analyzer/f;->j:Z

    .line 26
    return-void
.end method

.method p()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->d:Landroidx/constraintlayout/core/widgets/e$b;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_1

    .line 8
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 10
    iget v0, v0, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 12
    if-nez v0, :cond_0

    .line 14
    return v2

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_1
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "HorizontalRun "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/analyzer/p;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 10
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method
