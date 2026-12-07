.class public Landroidx/constraintlayout/core/state/helpers/i;
.super Landroidx/constraintlayout/core/state/helpers/d;
.source "HorizontalChainReference.java"


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/state/k;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/state/helpers/d;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 6
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    iget-object v5, p0, Landroidx/constraintlayout/core/state/f;->m0:Landroidx/constraintlayout/core/state/k;

    .line 19
    invoke-virtual {v5, v4}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/a;->x()Landroidx/constraintlayout/core/state/a;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 32
    move-result v1

    .line 33
    const/4 v3, 0x0

    .line 34
    move v5, v2

    .line 35
    move-object v4, v3

    .line 36
    :goto_1
    if-ge v5, v1, :cond_8

    .line 38
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v6

    .line 42
    add-int/lit8 v5, v5, 0x1

    .line 44
    iget-object v7, p0, Landroidx/constraintlayout/core/state/f;->m0:Landroidx/constraintlayout/core/state/k;

    .line 46
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 49
    move-result-object v7

    .line 50
    if-nez v4, :cond_5

    .line 52
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 54
    if-eqz v4, :cond_1

    .line 56
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 59
    move-result-object v4

    .line 60
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 62
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 65
    move-result-object v4

    .line 66
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 68
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 74
    if-eqz v4, :cond_2

    .line 76
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->C0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 79
    move-result-object v4

    .line 80
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 82
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 85
    move-result-object v4

    .line 86
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 88
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 94
    if-eqz v4, :cond_3

    .line 96
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 99
    move-result-object v4

    .line 100
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 102
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 105
    move-result-object v4

    .line 106
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 108
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 111
    goto :goto_2

    .line 112
    :cond_3
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 114
    if-eqz v4, :cond_4

    .line 116
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->C0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 119
    move-result-object v4

    .line 120
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 122
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 125
    move-result-object v4

    .line 126
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 128
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 131
    goto :goto_2

    .line 132
    :cond_4
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    move-result-object v4

    .line 140
    sget-object v8, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 142
    invoke-virtual {v7, v8}, Landroidx/constraintlayout/core/state/a;->D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 145
    move-result-object v8

    .line 146
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/state/helpers/d;->b1(Ljava/lang/String;)F

    .line 149
    move-result v9

    .line 150
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 153
    move-result-object v9

    .line 154
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 157
    move-result-object v8

    .line 158
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/state/helpers/d;->a1(Ljava/lang/String;)F

    .line 161
    move-result v4

    .line 162
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v8, v4}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 169
    :goto_2
    move-object v4, v7

    .line 170
    :cond_5
    if-eqz v3, :cond_6

    .line 172
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 175
    move-result-object v8

    .line 176
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 179
    move-result-object v8

    .line 180
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 183
    move-result-object v9

    .line 184
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 187
    move-result-object v9

    .line 188
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 191
    move-result-object v10

    .line 192
    invoke-virtual {v3, v10}, Landroidx/constraintlayout/core/state/a;->D(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 195
    move-result-object v10

    .line 196
    invoke-virtual {p0, v8}, Landroidx/constraintlayout/core/state/helpers/d;->Z0(Ljava/lang/String;)F

    .line 199
    move-result v11

    .line 200
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 203
    move-result-object v11

    .line 204
    invoke-virtual {v10, v11}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 207
    move-result-object v10

    .line 208
    invoke-virtual {p0, v8}, Landroidx/constraintlayout/core/state/helpers/d;->Y0(Ljava/lang/String;)F

    .line 211
    move-result v8

    .line 212
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 215
    move-result-object v8

    .line 216
    invoke-virtual {v10, v8}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 219
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 222
    move-result-object v3

    .line 223
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/core/state/a;->C0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {p0, v9}, Landroidx/constraintlayout/core/state/helpers/d;->b1(Ljava/lang/String;)F

    .line 230
    move-result v8

    .line 231
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 234
    move-result-object v8

    .line 235
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {p0, v9}, Landroidx/constraintlayout/core/state/helpers/d;->a1(Ljava/lang/String;)F

    .line 242
    move-result v8

    .line 243
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 246
    move-result-object v8

    .line 247
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 250
    :cond_6
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {p0, v3}, Landroidx/constraintlayout/core/state/helpers/d;->d1(Ljava/lang/String;)F

    .line 257
    move-result v3

    .line 258
    const/high16 v6, -0x40800000    # -1.0f

    .line 260
    cmpl-float v6, v3, v6

    .line 262
    if-eqz v6, :cond_7

    .line 264
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/core/state/a;->v0(F)V

    .line 267
    :cond_7
    move-object v3, v7

    .line 268
    goto/16 :goto_1

    .line 270
    :cond_8
    if-eqz v3, :cond_d

    .line 272
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 274
    if-eqz v0, :cond_9

    .line 276
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->D(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 279
    move-result-object v0

    .line 280
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 282
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 285
    move-result-object v0

    .line 286
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 288
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 291
    goto :goto_3

    .line 292
    :cond_9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 294
    if-eqz v0, :cond_a

    .line 296
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 299
    move-result-object v0

    .line 300
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 302
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 305
    move-result-object v0

    .line 306
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 308
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 311
    goto :goto_3

    .line 312
    :cond_a
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 314
    if-eqz v0, :cond_b

    .line 316
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->D(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 319
    move-result-object v0

    .line 320
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 322
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 325
    move-result-object v0

    .line 326
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 328
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 331
    goto :goto_3

    .line 332
    :cond_b
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 334
    if-eqz v0, :cond_c

    .line 336
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 339
    move-result-object v0

    .line 340
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 342
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 345
    move-result-object v0

    .line 346
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 348
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 351
    goto :goto_3

    .line 352
    :cond_c
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 359
    move-result-object v0

    .line 360
    sget-object v1, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 362
    invoke-virtual {v3, v1}, Landroidx/constraintlayout/core/state/a;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 365
    move-result-object v1

    .line 366
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/helpers/d;->Z0(Ljava/lang/String;)F

    .line 369
    move-result v3

    .line 370
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 373
    move-result-object v3

    .line 374
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 377
    move-result-object v1

    .line 378
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/helpers/d;->Y0(Ljava/lang/String;)F

    .line 381
    move-result v0

    .line 382
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 385
    move-result-object v0

    .line 386
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 389
    :cond_d
    :goto_3
    if-nez v4, :cond_e

    .line 391
    goto :goto_4

    .line 392
    :cond_e
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/d;->q0:F

    .line 394
    const/high16 v1, 0x3f000000    # 0.5f

    .line 396
    cmpl-float v1, v0, v1

    .line 398
    if-eqz v1, :cond_f

    .line 400
    invoke-virtual {v4, v0}, Landroidx/constraintlayout/core/state/a;->a0(F)Landroidx/constraintlayout/core/state/a;

    .line 403
    :cond_f
    sget-object v0, Landroidx/constraintlayout/core/state/helpers/i$a;->a:[I

    .line 405
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/d;->w0:Landroidx/constraintlayout/core/state/k$a;

    .line 407
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 410
    move-result v1

    .line 411
    aget v0, v0, v1

    .line 413
    const/4 v1, 0x1

    .line 414
    if-eq v0, v1, :cond_12

    .line 416
    const/4 v2, 0x2

    .line 417
    if-eq v0, v2, :cond_11

    .line 419
    const/4 v1, 0x3

    .line 420
    if-eq v0, v1, :cond_10

    .line 422
    :goto_4
    return-void

    .line 423
    :cond_10
    invoke-virtual {v4, v2}, Landroidx/constraintlayout/core/state/a;->u0(I)V

    .line 426
    return-void

    .line 427
    :cond_11
    invoke-virtual {v4, v1}, Landroidx/constraintlayout/core/state/a;->u0(I)V

    .line 430
    return-void

    .line 431
    :cond_12
    invoke-virtual {v4, v2}, Landroidx/constraintlayout/core/state/a;->u0(I)V

    .line 434
    return-void
.end method
