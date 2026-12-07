.class public Landroidx/constraintlayout/core/widgets/b;
.super Ljava/lang/Object;
.source "Chain.java"


# static fields
.field private static final a:Z

.field public static final b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;IILandroidx/constraintlayout/core/widgets/c;)V
    .locals 37

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v9, p2

    .line 7
    move-object/from16 v2, p4

    .line 9
    iget-object v10, v2, Landroidx/constraintlayout/core/widgets/c;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 11
    iget-object v11, v2, Landroidx/constraintlayout/core/widgets/c;->c:Landroidx/constraintlayout/core/widgets/e;

    .line 13
    iget-object v12, v2, Landroidx/constraintlayout/core/widgets/c;->b:Landroidx/constraintlayout/core/widgets/e;

    .line 15
    iget-object v13, v2, Landroidx/constraintlayout/core/widgets/c;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 17
    iget-object v3, v2, Landroidx/constraintlayout/core/widgets/c;->e:Landroidx/constraintlayout/core/widgets/e;

    .line 19
    iget v4, v2, Landroidx/constraintlayout/core/widgets/c;->k:F

    .line 21
    iget-object v5, v0, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 23
    aget-object v5, v5, v9

    .line 25
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 27
    const/4 v14, 0x1

    .line 28
    if-ne v5, v6, :cond_0

    .line 30
    move v5, v14

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v5, 0x0

    .line 33
    :goto_0
    const/4 v6, 0x2

    .line 34
    if-nez v9, :cond_4

    .line 36
    iget v8, v3, Landroidx/constraintlayout/core/widgets/e;->J0:I

    .line 38
    if-nez v8, :cond_1

    .line 40
    move v15, v14

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v15, 0x0

    .line 43
    :goto_1
    if-ne v8, v14, :cond_2

    .line 45
    move/from16 v16, v14

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v16, 0x0

    .line 50
    :goto_2
    if-ne v8, v6, :cond_3

    .line 52
    :goto_3
    move v6, v14

    .line 53
    goto :goto_4

    .line 54
    :cond_3
    const/4 v6, 0x0

    .line 55
    :goto_4
    move-object v14, v10

    .line 56
    const/4 v8, 0x0

    .line 57
    goto :goto_7

    .line 58
    :cond_4
    iget v8, v3, Landroidx/constraintlayout/core/widgets/e;->K0:I

    .line 60
    if-nez v8, :cond_5

    .line 62
    move v15, v14

    .line 63
    goto :goto_5

    .line 64
    :cond_5
    const/4 v15, 0x0

    .line 65
    :goto_5
    if-ne v8, v14, :cond_6

    .line 67
    move/from16 v16, v14

    .line 69
    goto :goto_6

    .line 70
    :cond_6
    const/16 v16, 0x0

    .line 72
    :goto_6
    if-ne v8, v6, :cond_3

    .line 74
    goto :goto_3

    .line 75
    :goto_7
    move/from16 v19, v4

    .line 77
    const/16 v22, 0x0

    .line 79
    if-nez v8, :cond_14

    .line 81
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 83
    aget-object v4, v4, p3

    .line 85
    if-eqz v6, :cond_7

    .line 87
    const/16 v20, 0x1

    .line 89
    goto :goto_8

    .line 90
    :cond_7
    const/16 v20, 0x4

    .line 92
    :goto_8
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 95
    move-result v23

    .line 96
    iget-object v7, v14, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 98
    aget-object v7, v7, v9

    .line 100
    move/from16 v24, v5

    .line 102
    sget-object v5, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 104
    if-ne v7, v5, :cond_8

    .line 106
    iget-object v7, v14, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 108
    aget v7, v7, v9

    .line 110
    if-nez v7, :cond_8

    .line 112
    const/4 v7, 0x1

    .line 113
    :goto_9
    move/from16 v25, v6

    .line 115
    goto :goto_a

    .line 116
    :cond_8
    const/4 v7, 0x0

    .line 117
    goto :goto_9

    .line 118
    :goto_a
    iget-object v6, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 120
    if-eqz v6, :cond_9

    .line 122
    if-eq v14, v10, :cond_9

    .line 124
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 127
    move-result v6

    .line 128
    add-int v23, v6, v23

    .line 130
    :cond_9
    move/from16 v6, v23

    .line 132
    if-eqz v25, :cond_a

    .line 134
    if-eq v14, v10, :cond_a

    .line 136
    if-eq v14, v12, :cond_a

    .line 138
    const/16 v20, 0x8

    .line 140
    :cond_a
    move/from16 v23, v7

    .line 142
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 144
    if-eqz v7, :cond_e

    .line 146
    if-ne v14, v12, :cond_b

    .line 148
    move/from16 v26, v8

    .line 150
    iget-object v8, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 152
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 154
    move/from16 v27, v15

    .line 156
    const/4 v15, 0x6

    .line 157
    invoke-virtual {v1, v8, v7, v6, v15}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 160
    goto :goto_b

    .line 161
    :cond_b
    move/from16 v26, v8

    .line 163
    move/from16 v27, v15

    .line 165
    iget-object v8, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 167
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 169
    const/16 v15, 0x8

    .line 171
    invoke-virtual {v1, v8, v7, v6, v15}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 174
    :goto_b
    if-eqz v23, :cond_c

    .line 176
    if-nez v25, :cond_c

    .line 178
    const/16 v20, 0x5

    .line 180
    :cond_c
    if-ne v14, v12, :cond_d

    .line 182
    if-eqz v25, :cond_d

    .line 184
    invoke-virtual {v14, v9}, Landroidx/constraintlayout/core/widgets/e;->A0(I)Z

    .line 187
    move-result v7

    .line 188
    if-eqz v7, :cond_d

    .line 190
    const/4 v7, 0x5

    .line 191
    goto :goto_c

    .line 192
    :cond_d
    move/from16 v7, v20

    .line 194
    :goto_c
    iget-object v8, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 196
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 198
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 200
    invoke-virtual {v1, v8, v4, v6, v7}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 203
    goto :goto_d

    .line 204
    :cond_e
    move/from16 v26, v8

    .line 206
    move/from16 v27, v15

    .line 208
    :goto_d
    if-eqz v24, :cond_10

    .line 210
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 213
    move-result v4

    .line 214
    const/16 v15, 0x8

    .line 216
    if-eq v4, v15, :cond_f

    .line 218
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 220
    aget-object v4, v4, v9

    .line 222
    if-ne v4, v5, :cond_f

    .line 224
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 226
    add-int/lit8 v5, p3, 0x1

    .line 228
    aget-object v5, v4, v5

    .line 230
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 232
    aget-object v4, v4, p3

    .line 234
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 236
    const/4 v6, 0x0

    .line 237
    const/4 v7, 0x5

    .line 238
    invoke-virtual {v1, v5, v4, v6, v7}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 241
    goto :goto_e

    .line 242
    :cond_f
    const/4 v6, 0x0

    .line 243
    :goto_e
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 245
    aget-object v4, v4, p3

    .line 247
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 249
    iget-object v5, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 251
    aget-object v5, v5, p3

    .line 253
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 255
    const/16 v15, 0x8

    .line 257
    invoke-virtual {v1, v4, v5, v6, v15}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 260
    :cond_10
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 262
    add-int/lit8 v5, p3, 0x1

    .line 264
    aget-object v4, v4, v5

    .line 266
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 268
    if-eqz v4, :cond_12

    .line 270
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 272
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 274
    aget-object v5, v5, p3

    .line 276
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 278
    if-eqz v5, :cond_12

    .line 280
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 282
    if-eq v5, v14, :cond_11

    .line 284
    goto :goto_f

    .line 285
    :cond_11
    move-object/from16 v22, v4

    .line 287
    :cond_12
    :goto_f
    if-eqz v22, :cond_13

    .line 289
    move-object/from16 v14, v22

    .line 291
    move/from16 v8, v26

    .line 293
    goto :goto_10

    .line 294
    :cond_13
    const/4 v8, 0x1

    .line 295
    :goto_10
    move/from16 v4, v19

    .line 297
    move/from16 v5, v24

    .line 299
    move/from16 v6, v25

    .line 301
    move/from16 v15, v27

    .line 303
    goto/16 :goto_7

    .line 305
    :cond_14
    move/from16 v24, v5

    .line 307
    move/from16 v25, v6

    .line 309
    move/from16 v27, v15

    .line 311
    if-eqz v13, :cond_17

    .line 313
    iget-object v4, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 315
    add-int/lit8 v5, p3, 0x1

    .line 317
    aget-object v4, v4, v5

    .line 319
    iget-object v4, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 321
    if-eqz v4, :cond_17

    .line 323
    iget-object v4, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 325
    aget-object v4, v4, v5

    .line 327
    iget-object v6, v13, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 329
    aget-object v6, v6, v9

    .line 331
    sget-object v7, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 333
    if-ne v6, v7, :cond_15

    .line 335
    iget-object v6, v13, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 337
    aget v6, v6, v9

    .line 339
    if-nez v6, :cond_15

    .line 341
    if-nez v25, :cond_15

    .line 343
    iget-object v6, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 345
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 347
    if-ne v7, v0, :cond_15

    .line 349
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 351
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 353
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 356
    move-result v8

    .line 357
    neg-int v8, v8

    .line 358
    const/4 v15, 0x5

    .line 359
    invoke-virtual {v1, v7, v6, v8, v15}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 362
    goto :goto_11

    .line 363
    :cond_15
    const/4 v15, 0x5

    .line 364
    if-eqz v25, :cond_16

    .line 366
    iget-object v6, v4, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 368
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 370
    if-ne v7, v0, :cond_16

    .line 372
    iget-object v7, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 374
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 376
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 379
    move-result v8

    .line 380
    neg-int v8, v8

    .line 381
    const/4 v14, 0x4

    .line 382
    invoke-virtual {v1, v7, v6, v8, v14}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 385
    :cond_16
    :goto_11
    iget-object v6, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 387
    iget-object v7, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 389
    aget-object v5, v7, v5

    .line 391
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 393
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 395
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 398
    move-result v4

    .line 399
    neg-int v4, v4

    .line 400
    const/4 v7, 0x6

    .line 401
    invoke-virtual {v1, v6, v5, v4, v7}, Landroidx/constraintlayout/core/e;->j(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 404
    goto :goto_12

    .line 405
    :cond_17
    const/4 v15, 0x5

    .line 406
    :goto_12
    if-eqz v24, :cond_18

    .line 408
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 410
    add-int/lit8 v4, p3, 0x1

    .line 412
    aget-object v0, v0, v4

    .line 414
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 416
    iget-object v5, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 418
    aget-object v4, v5, v4

    .line 420
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 422
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 425
    move-result v4

    .line 426
    const/16 v6, 0x8

    .line 428
    invoke-virtual {v1, v0, v5, v4, v6}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 431
    :cond_18
    iget-object v0, v2, Landroidx/constraintlayout/core/widgets/c;->h:Ljava/util/ArrayList;

    .line 433
    if-eqz v0, :cond_1e

    .line 435
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 438
    move-result v4

    .line 439
    const/4 v5, 0x1

    .line 440
    if-le v4, v5, :cond_1e

    .line 442
    iget-boolean v5, v2, Landroidx/constraintlayout/core/widgets/c;->r:Z

    .line 444
    if-eqz v5, :cond_19

    .line 446
    iget-boolean v5, v2, Landroidx/constraintlayout/core/widgets/c;->t:Z

    .line 448
    if-nez v5, :cond_19

    .line 450
    iget v5, v2, Landroidx/constraintlayout/core/widgets/c;->j:I

    .line 452
    int-to-float v5, v5

    .line 453
    move/from16 v30, v5

    .line 455
    goto :goto_13

    .line 456
    :cond_19
    move/from16 v30, v19

    .line 458
    :goto_13
    const/4 v5, 0x0

    .line 459
    move/from16 v29, v5

    .line 461
    move-object/from16 v7, v22

    .line 463
    const/4 v6, 0x0

    .line 464
    :goto_14
    if-ge v6, v4, :cond_1e

    .line 466
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 469
    move-result-object v8

    .line 470
    check-cast v8, Landroidx/constraintlayout/core/widgets/e;

    .line 472
    iget-object v14, v8, Landroidx/constraintlayout/core/widgets/e;->N0:[F

    .line 474
    aget v14, v14, v9

    .line 476
    cmpg-float v19, v14, v5

    .line 478
    if-gez v19, :cond_1b

    .line 480
    iget-boolean v14, v2, Landroidx/constraintlayout/core/widgets/c;->t:Z

    .line 482
    if-eqz v14, :cond_1a

    .line 484
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 486
    add-int/lit8 v14, p3, 0x1

    .line 488
    aget-object v14, v8, v14

    .line 490
    iget-object v14, v14, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 492
    aget-object v8, v8, p3

    .line 494
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 496
    move/from16 p0, v5

    .line 498
    const/4 v5, 0x0

    .line 499
    const/4 v15, 0x4

    .line 500
    invoke-virtual {v1, v14, v8, v5, v15}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 503
    move v14, v5

    .line 504
    goto :goto_17

    .line 505
    :cond_1a
    move/from16 p0, v5

    .line 507
    const/4 v15, 0x4

    .line 508
    const/high16 v14, 0x3f800000    # 1.0f

    .line 510
    :goto_15
    move/from16 v31, v14

    .line 512
    goto :goto_16

    .line 513
    :cond_1b
    move/from16 p0, v5

    .line 515
    const/4 v15, 0x4

    .line 516
    goto :goto_15

    .line 517
    :goto_16
    cmpl-float v5, v31, p0

    .line 519
    if-nez v5, :cond_1c

    .line 521
    iget-object v5, v8, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 523
    add-int/lit8 v8, p3, 0x1

    .line 525
    aget-object v8, v5, v8

    .line 527
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 529
    aget-object v5, v5, p3

    .line 531
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 533
    const/4 v14, 0x0

    .line 534
    const/16 v15, 0x8

    .line 536
    invoke-virtual {v1, v8, v5, v14, v15}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 539
    :goto_17
    move-object/from16 v19, v0

    .line 541
    goto :goto_19

    .line 542
    :cond_1c
    const/4 v14, 0x0

    .line 543
    if-eqz v7, :cond_1d

    .line 545
    iget-object v5, v7, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 547
    aget-object v7, v5, p3

    .line 549
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 551
    add-int/lit8 v15, p3, 0x1

    .line 553
    aget-object v5, v5, v15

    .line 555
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 557
    iget-object v14, v8, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 559
    move-object/from16 v19, v0

    .line 561
    aget-object v0, v14, p3

    .line 563
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 565
    aget-object v14, v14, v15

    .line 567
    iget-object v14, v14, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 569
    invoke-virtual {v1}, Landroidx/constraintlayout/core/e;->t()Landroidx/constraintlayout/core/b;

    .line 572
    move-result-object v28

    .line 573
    move-object/from16 v34, v0

    .line 575
    move-object/from16 v33, v5

    .line 577
    move-object/from16 v32, v7

    .line 579
    move-object/from16 v35, v14

    .line 581
    invoke-virtual/range {v28 .. v35}, Landroidx/constraintlayout/core/b;->p(FFFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;)Landroidx/constraintlayout/core/b;

    .line 584
    move-object/from16 v0, v28

    .line 586
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/e;->d(Landroidx/constraintlayout/core/b;)V

    .line 589
    goto :goto_18

    .line 590
    :cond_1d
    move-object/from16 v19, v0

    .line 592
    :goto_18
    move-object v7, v8

    .line 593
    move/from16 v29, v31

    .line 595
    :goto_19
    add-int/lit8 v6, v6, 0x1

    .line 597
    move/from16 v5, p0

    .line 599
    move-object/from16 v0, v19

    .line 601
    const/4 v15, 0x5

    .line 602
    goto/16 :goto_14

    .line 604
    :cond_1e
    if-eqz v12, :cond_25

    .line 606
    if-eq v12, v13, :cond_1f

    .line 608
    if-eqz v25, :cond_25

    .line 610
    :cond_1f
    iget-object v0, v10, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 612
    aget-object v0, v0, p3

    .line 614
    iget-object v2, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 616
    add-int/lit8 v4, p3, 0x1

    .line 618
    aget-object v2, v2, v4

    .line 620
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 622
    if-eqz v0, :cond_20

    .line 624
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 626
    goto :goto_1a

    .line 627
    :cond_20
    move-object/from16 v0, v22

    .line 629
    :goto_1a
    iget-object v5, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 631
    if-eqz v5, :cond_21

    .line 633
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 635
    goto :goto_1b

    .line 636
    :cond_21
    move-object/from16 v5, v22

    .line 638
    :goto_1b
    iget-object v6, v12, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 640
    aget-object v6, v6, p3

    .line 642
    if-eqz v13, :cond_22

    .line 644
    iget-object v2, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 646
    aget-object v2, v2, v4

    .line 648
    :cond_22
    if-eqz v0, :cond_24

    .line 650
    if-eqz v5, :cond_24

    .line 652
    if-nez v9, :cond_23

    .line 654
    iget v3, v3, Landroidx/constraintlayout/core/widgets/e;->q0:F

    .line 656
    :goto_1c
    move v4, v3

    .line 657
    goto :goto_1d

    .line 658
    :cond_23
    iget v3, v3, Landroidx/constraintlayout/core/widgets/e;->r0:F

    .line 660
    goto :goto_1c

    .line 661
    :goto_1d
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 664
    move-result v3

    .line 665
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 668
    move-result v7

    .line 669
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 671
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 673
    const/4 v8, 0x7

    .line 674
    move-object/from16 v36, v2

    .line 676
    move-object v2, v0

    .line 677
    move-object v0, v1

    .line 678
    move-object v1, v6

    .line 679
    move-object/from16 v6, v36

    .line 681
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/e;->c(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;IFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 684
    :cond_24
    move-object/from16 v0, p1

    .line 686
    goto/16 :goto_32

    .line 688
    :cond_25
    if-eqz v27, :cond_37

    .line 690
    if-eqz v12, :cond_37

    .line 692
    iget v0, v2, Landroidx/constraintlayout/core/widgets/c;->j:I

    .line 694
    if-lez v0, :cond_26

    .line 696
    iget v1, v2, Landroidx/constraintlayout/core/widgets/c;->i:I

    .line 698
    if-ne v1, v0, :cond_26

    .line 700
    const/16 v18, 0x1

    .line 702
    goto :goto_1e

    .line 703
    :cond_26
    const/16 v18, 0x0

    .line 705
    :goto_1e
    move-object v14, v12

    .line 706
    move-object v15, v14

    .line 707
    :goto_1f
    if-eqz v14, :cond_24

    .line 709
    iget-object v0, v14, Landroidx/constraintlayout/core/widgets/e;->P0:[Landroidx/constraintlayout/core/widgets/e;

    .line 711
    aget-object v0, v0, v9

    .line 713
    :goto_20
    if-eqz v0, :cond_27

    .line 715
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 718
    move-result v1

    .line 719
    const/16 v6, 0x8

    .line 721
    if-ne v1, v6, :cond_28

    .line 723
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->P0:[Landroidx/constraintlayout/core/widgets/e;

    .line 725
    aget-object v0, v0, v9

    .line 727
    goto :goto_20

    .line 728
    :cond_27
    const/16 v6, 0x8

    .line 730
    :cond_28
    if-nez v0, :cond_2a

    .line 732
    if-ne v14, v13, :cond_29

    .line 734
    goto :goto_22

    .line 735
    :cond_29
    move-object/from16 v19, v0

    .line 737
    move v9, v6

    .line 738
    :goto_21
    const/16 v21, 0x5

    .line 740
    goto/16 :goto_28

    .line 742
    :cond_2a
    :goto_22
    iget-object v1, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 744
    aget-object v1, v1, p3

    .line 746
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 748
    iget-object v3, v1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 750
    if-eqz v3, :cond_2b

    .line 752
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 754
    goto :goto_23

    .line 755
    :cond_2b
    move-object/from16 v3, v22

    .line 757
    :goto_23
    if-eq v15, v14, :cond_2c

    .line 759
    iget-object v3, v15, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 761
    add-int/lit8 v4, p3, 0x1

    .line 763
    aget-object v3, v3, v4

    .line 765
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 767
    goto :goto_24

    .line 768
    :cond_2c
    if-ne v14, v12, :cond_2e

    .line 770
    iget-object v3, v10, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 772
    aget-object v3, v3, p3

    .line 774
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 776
    if-eqz v3, :cond_2d

    .line 778
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 780
    goto :goto_24

    .line 781
    :cond_2d
    move-object/from16 v3, v22

    .line 783
    :cond_2e
    :goto_24
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 786
    move-result v1

    .line 787
    iget-object v4, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 789
    add-int/lit8 v5, p3, 0x1

    .line 791
    aget-object v4, v4, v5

    .line 793
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 796
    move-result v4

    .line 797
    if-eqz v0, :cond_2f

    .line 799
    iget-object v7, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 801
    aget-object v7, v7, p3

    .line 803
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 805
    goto :goto_25

    .line 806
    :cond_2f
    iget-object v7, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 808
    aget-object v7, v7, v5

    .line 810
    iget-object v7, v7, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 812
    if-eqz v7, :cond_30

    .line 814
    iget-object v8, v7, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 816
    goto :goto_25

    .line 817
    :cond_30
    move-object/from16 v8, v22

    .line 819
    :goto_25
    iget-object v6, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 821
    aget-object v6, v6, v5

    .line 823
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 825
    if-eqz v7, :cond_31

    .line 827
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 830
    move-result v7

    .line 831
    add-int/2addr v4, v7

    .line 832
    :cond_31
    iget-object v7, v15, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 834
    aget-object v7, v7, v5

    .line 836
    invoke-virtual {v7}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 839
    move-result v7

    .line 840
    add-int/2addr v7, v1

    .line 841
    if-eqz v2, :cond_35

    .line 843
    if-eqz v3, :cond_35

    .line 845
    if-eqz v8, :cond_35

    .line 847
    if-eqz v6, :cond_35

    .line 849
    if-ne v14, v12, :cond_32

    .line 851
    iget-object v1, v12, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 853
    aget-object v1, v1, p3

    .line 855
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 858
    move-result v7

    .line 859
    :cond_32
    if-ne v14, v13, :cond_33

    .line 861
    iget-object v1, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 863
    aget-object v1, v1, v5

    .line 865
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 868
    move-result v4

    .line 869
    :cond_33
    move-object v5, v8

    .line 870
    if-eqz v18, :cond_34

    .line 872
    const/16 v8, 0x8

    .line 874
    :goto_26
    move-object v1, v2

    .line 875
    move-object v2, v3

    .line 876
    move v3, v7

    .line 877
    move v7, v4

    .line 878
    goto :goto_27

    .line 879
    :cond_34
    const/4 v8, 0x5

    .line 880
    goto :goto_26

    .line 881
    :goto_27
    const/high16 v4, 0x3f000000    # 0.5f

    .line 883
    move-object/from16 v19, v0

    .line 885
    const/16 v9, 0x8

    .line 887
    const/16 v21, 0x5

    .line 889
    move-object/from16 v0, p1

    .line 891
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/e;->c(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;IFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 894
    goto :goto_28

    .line 895
    :cond_35
    move-object/from16 v19, v0

    .line 897
    const/16 v9, 0x8

    .line 899
    goto/16 :goto_21

    .line 901
    :goto_28
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 904
    move-result v0

    .line 905
    if-eq v0, v9, :cond_36

    .line 907
    move-object v15, v14

    .line 908
    :cond_36
    move/from16 v9, p2

    .line 910
    move-object/from16 v14, v19

    .line 912
    goto/16 :goto_1f

    .line 914
    :cond_37
    const/16 v9, 0x8

    .line 916
    if-eqz v16, :cond_24

    .line 918
    if-eqz v12, :cond_24

    .line 920
    iget v0, v2, Landroidx/constraintlayout/core/widgets/c;->j:I

    .line 922
    if-lez v0, :cond_38

    .line 924
    iget v1, v2, Landroidx/constraintlayout/core/widgets/c;->i:I

    .line 926
    if-ne v1, v0, :cond_38

    .line 928
    const/16 v18, 0x1

    .line 930
    goto :goto_29

    .line 931
    :cond_38
    const/16 v18, 0x0

    .line 933
    :goto_29
    move-object v14, v12

    .line 934
    move-object v15, v14

    .line 935
    :goto_2a
    if-eqz v14, :cond_43

    .line 937
    iget-object v0, v14, Landroidx/constraintlayout/core/widgets/e;->P0:[Landroidx/constraintlayout/core/widgets/e;

    .line 939
    aget-object v0, v0, p2

    .line 941
    :goto_2b
    if-eqz v0, :cond_39

    .line 943
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 946
    move-result v1

    .line 947
    if-ne v1, v9, :cond_39

    .line 949
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->P0:[Landroidx/constraintlayout/core/widgets/e;

    .line 951
    aget-object v0, v0, p2

    .line 953
    goto :goto_2b

    .line 954
    :cond_39
    if-eq v14, v12, :cond_41

    .line 956
    if-eq v14, v13, :cond_41

    .line 958
    if-eqz v0, :cond_41

    .line 960
    if-ne v0, v13, :cond_3a

    .line 962
    move-object/from16 v0, v22

    .line 964
    :cond_3a
    iget-object v1, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 966
    aget-object v1, v1, p3

    .line 968
    move-object v2, v1

    .line 969
    iget-object v1, v2, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 971
    iget-object v3, v15, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 973
    add-int/lit8 v4, p3, 0x1

    .line 975
    aget-object v3, v3, v4

    .line 977
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 979
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 982
    move-result v2

    .line 983
    iget-object v5, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 985
    aget-object v5, v5, v4

    .line 987
    invoke-virtual {v5}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 990
    move-result v5

    .line 991
    if-eqz v0, :cond_3c

    .line 993
    iget-object v6, v0, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 995
    aget-object v6, v6, p3

    .line 997
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 999
    iget-object v8, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1001
    if-eqz v8, :cond_3b

    .line 1003
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1005
    goto :goto_2d

    .line 1006
    :cond_3b
    move-object/from16 v8, v22

    .line 1008
    goto :goto_2d

    .line 1009
    :cond_3c
    iget-object v6, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1011
    aget-object v6, v6, p3

    .line 1013
    if-eqz v6, :cond_3d

    .line 1015
    iget-object v7, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1017
    goto :goto_2c

    .line 1018
    :cond_3d
    move-object/from16 v7, v22

    .line 1020
    :goto_2c
    iget-object v8, v14, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1022
    aget-object v8, v8, v4

    .line 1024
    iget-object v8, v8, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1026
    :goto_2d
    if-eqz v6, :cond_3e

    .line 1028
    invoke-virtual {v6}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1031
    move-result v6

    .line 1032
    add-int/2addr v5, v6

    .line 1033
    :cond_3e
    iget-object v6, v15, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1035
    aget-object v4, v6, v4

    .line 1037
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1040
    move-result v4

    .line 1041
    add-int/2addr v4, v2

    .line 1042
    move-object v6, v8

    .line 1043
    if-eqz v18, :cond_3f

    .line 1045
    move v8, v9

    .line 1046
    goto :goto_2e

    .line 1047
    :cond_3f
    const/4 v8, 0x4

    .line 1048
    :goto_2e
    if-eqz v1, :cond_40

    .line 1050
    if-eqz v3, :cond_40

    .line 1052
    if-eqz v7, :cond_40

    .line 1054
    if-eqz v6, :cond_40

    .line 1056
    move-object v2, v3

    .line 1057
    move v3, v4

    .line 1058
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1060
    move-object/from16 v19, v7

    .line 1062
    move v7, v5

    .line 1063
    move-object/from16 v5, v19

    .line 1065
    move-object/from16 v19, v0

    .line 1067
    const/16 v20, 0x4

    .line 1069
    move-object/from16 v0, p1

    .line 1071
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/e;->c(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;IFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 1074
    move-object v1, v0

    .line 1075
    goto :goto_2f

    .line 1076
    :cond_40
    move-object/from16 v1, p1

    .line 1078
    move-object/from16 v19, v0

    .line 1080
    const/16 v20, 0x4

    .line 1082
    :goto_2f
    move-object/from16 v0, v19

    .line 1084
    goto :goto_30

    .line 1085
    :cond_41
    move-object/from16 v1, p1

    .line 1087
    const/16 v20, 0x4

    .line 1089
    :goto_30
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 1092
    move-result v2

    .line 1093
    if-eq v2, v9, :cond_42

    .line 1095
    move-object v15, v14

    .line 1096
    :cond_42
    move-object v14, v0

    .line 1097
    goto/16 :goto_2a

    .line 1099
    :cond_43
    move-object/from16 v1, p1

    .line 1101
    iget-object v0, v12, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1103
    aget-object v0, v0, p3

    .line 1105
    iget-object v2, v10, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1107
    aget-object v2, v2, p3

    .line 1109
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1111
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1113
    add-int/lit8 v4, p3, 0x1

    .line 1115
    aget-object v9, v3, v4

    .line 1117
    iget-object v3, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1119
    aget-object v3, v3, v4

    .line 1121
    iget-object v10, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1123
    const/4 v8, 0x5

    .line 1124
    if-eqz v2, :cond_44

    .line 1126
    if-eq v12, v13, :cond_45

    .line 1128
    iget-object v3, v0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1130
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1132
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1135
    move-result v0

    .line 1136
    invoke-virtual {v1, v3, v2, v0, v8}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 1139
    :cond_44
    move-object v0, v1

    .line 1140
    goto :goto_31

    .line 1141
    :cond_45
    if-eqz v10, :cond_44

    .line 1143
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1145
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1147
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1150
    move-result v3

    .line 1151
    iget-object v5, v9, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1153
    iget-object v6, v10, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1155
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1158
    move-result v7

    .line 1159
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1161
    move-object/from16 v0, p1

    .line 1163
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/e;->c(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;IFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 1166
    :goto_31
    if-eqz v10, :cond_46

    .line 1168
    if-eq v12, v13, :cond_46

    .line 1170
    iget-object v1, v9, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1172
    iget-object v2, v10, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1174
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1177
    move-result v3

    .line 1178
    neg-int v3, v3

    .line 1179
    invoke-virtual {v0, v1, v2, v3, v8}, Landroidx/constraintlayout/core/e;->e(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)Landroidx/constraintlayout/core/b;

    .line 1182
    :cond_46
    :goto_32
    if-nez v27, :cond_47

    .line 1184
    if-eqz v16, :cond_4e

    .line 1186
    :cond_47
    if-eqz v12, :cond_4e

    .line 1188
    if-eq v12, v13, :cond_4e

    .line 1190
    iget-object v1, v12, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1192
    aget-object v2, v1, p3

    .line 1194
    if-nez v13, :cond_48

    .line 1196
    move-object v13, v12

    .line 1197
    :cond_48
    iget-object v3, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1199
    const/16 v17, 0x1

    .line 1201
    add-int/lit8 v4, p3, 0x1

    .line 1203
    aget-object v3, v3, v4

    .line 1205
    iget-object v5, v2, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1207
    if-eqz v5, :cond_49

    .line 1209
    iget-object v5, v5, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1211
    goto :goto_33

    .line 1212
    :cond_49
    move-object/from16 v5, v22

    .line 1214
    :goto_33
    iget-object v6, v3, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1216
    if-eqz v6, :cond_4a

    .line 1218
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1220
    goto :goto_34

    .line 1221
    :cond_4a
    move-object/from16 v6, v22

    .line 1223
    :goto_34
    if-eq v11, v13, :cond_4c

    .line 1225
    iget-object v6, v11, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1227
    aget-object v6, v6, v4

    .line 1229
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 1231
    if-eqz v6, :cond_4b

    .line 1233
    iget-object v6, v6, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1235
    move-object/from16 v22, v6

    .line 1237
    :cond_4b
    move-object/from16 v6, v22

    .line 1239
    :cond_4c
    if-ne v12, v13, :cond_4d

    .line 1241
    aget-object v3, v1, v4

    .line 1243
    :cond_4d
    if-eqz v5, :cond_4e

    .line 1245
    if-eqz v6, :cond_4e

    .line 1247
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1250
    move-result v1

    .line 1251
    iget-object v7, v13, Landroidx/constraintlayout/core/widgets/e;->Y:[Landroidx/constraintlayout/core/widgets/d;

    .line 1253
    aget-object v4, v7, v4

    .line 1255
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/d;->g()I

    .line 1258
    move-result v7

    .line 1259
    iget-object v2, v2, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1261
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 1263
    const/4 v8, 0x5

    .line 1264
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1266
    move-object/from16 v36, v3

    .line 1268
    move v3, v1

    .line 1269
    move-object v1, v2

    .line 1270
    move-object v2, v5

    .line 1271
    move-object v5, v6

    .line 1272
    move-object/from16 v6, v36

    .line 1274
    invoke-virtual/range {v0 .. v8}, Landroidx/constraintlayout/core/e;->c(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;IFLandroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 1277
    :cond_4e
    return-void
.end method

.method public static b(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Ljava/util/ArrayList;I)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/f;",
            "Landroidx/constraintlayout/core/e;",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p3, :cond_0

    .line 4
    iget v1, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 6
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 8
    move v3, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 12
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 14
    const/4 v3, 0x2

    .line 15
    :goto_0
    if-ge v0, v1, :cond_3

    .line 17
    aget-object v4, v2, v0

    .line 19
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/c;->a()V

    .line 22
    if-eqz p2, :cond_1

    .line 24
    iget-object v5, v4, Landroidx/constraintlayout/core/widgets/c;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 26
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_2

    .line 32
    :cond_1
    invoke-static {p0, p1, p3, v3, v4}, Landroidx/constraintlayout/core/widgets/b;->a(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;IILandroidx/constraintlayout/core/widgets/c;)V

    .line 35
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    return-void
.end method
