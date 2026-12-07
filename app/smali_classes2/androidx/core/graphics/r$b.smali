.class public Landroidx/core/graphics/r$b;
.super Ljava/lang/Object;
.source "PathParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/graphics/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:C

.field private final b:[F


# direct methods
.method constructor <init>(C[F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-char p1, p0, Landroidx/core/graphics/r$b;->a:C

    .line 3
    iput-object p2, p0, Landroidx/core/graphics/r$b;->b:[F

    return-void
.end method

.method constructor <init>(Landroidx/core/graphics/r$b;)V
    .locals 2

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget-char v0, p1, Landroidx/core/graphics/r$b;->a:C

    iput-char v0, p0, Landroidx/core/graphics/r$b;->a:C

    .line 6
    iget-object p1, p1, Landroidx/core/graphics/r$b;->b:[F

    const/4 v0, 0x0

    array-length v1, p1

    invoke-static {p1, v0, v1}, Landroidx/core/graphics/r;->c([FII)[F

    move-result-object p1

    iput-object p1, p0, Landroidx/core/graphics/r$b;->b:[F

    return-void
.end method

.method static synthetic a(Landroidx/core/graphics/r$b;)C
    .locals 0

    .prologue
    .line 1
    iget-char p0, p0, Landroidx/core/graphics/r$b;->a:C

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/core/graphics/r$b;C)C
    .locals 0

    .prologue
    .line 1
    iput-char p1, p0, Landroidx/core/graphics/r$b;->a:C

    .line 3
    return p1
.end method

.method static synthetic c(Landroidx/core/graphics/r$b;)[F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/core/graphics/r$b;->b:[F

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroid/graphics/Path;[FCC[F)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/core/graphics/r$b;->e(Landroid/graphics/Path;[FCC[F)V

    .line 4
    return-void
.end method

.method private static e(Landroid/graphics/Path;[FCC[F)V
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v10, p3

    .line 5
    move-object/from16 v11, p4

    .line 7
    const/4 v12, 0x0

    .line 8
    aget v1, p1, v12

    .line 10
    const/4 v13, 0x1

    .line 11
    aget v2, p1, v13

    .line 13
    const/4 v14, 0x2

    .line 14
    aget v3, p1, v14

    .line 16
    const/4 v15, 0x3

    .line 17
    aget v4, p1, v15

    .line 19
    const/16 v16, 0x4

    .line 21
    aget v5, p1, v16

    .line 23
    const/16 v17, 0x5

    .line 25
    aget v6, p1, v17

    .line 27
    sparse-switch v10, :sswitch_data_0

    .line 30
    :goto_0
    :sswitch_0
    move/from16 v18, v14

    .line 32
    goto :goto_2

    .line 33
    :sswitch_1
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 36
    invoke-virtual {v0, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 39
    move v1, v5

    .line 40
    move v3, v1

    .line 41
    move v2, v6

    .line 42
    move v4, v2

    .line 43
    goto :goto_0

    .line 44
    :sswitch_2
    move/from16 v18, v16

    .line 46
    goto :goto_2

    .line 47
    :sswitch_3
    move/from16 v18, v13

    .line 49
    goto :goto_2

    .line 50
    :sswitch_4
    const/4 v7, 0x6

    .line 51
    :goto_1
    move/from16 v18, v7

    .line 53
    goto :goto_2

    .line 54
    :sswitch_5
    const/4 v7, 0x7

    .line 55
    goto :goto_1

    .line 56
    :goto_2
    move v7, v1

    .line 57
    move v8, v2

    .line 58
    move/from16 v19, v5

    .line 60
    move/from16 v20, v6

    .line 62
    move v9, v12

    .line 63
    move/from16 v1, p2

    .line 65
    :goto_3
    array-length v2, v11

    .line 66
    if-ge v9, v2, :cond_20

    .line 68
    const/16 v2, 0x41

    .line 70
    if-eq v10, v2, :cond_1d

    .line 72
    const/16 v2, 0x43

    .line 74
    if-eq v10, v2, :cond_1c

    .line 76
    const/16 v6, 0x48

    .line 78
    if-eq v10, v6, :cond_1b

    .line 80
    const/16 v6, 0x51

    .line 82
    if-eq v10, v6, :cond_1a

    .line 84
    move/from16 v21, v12

    .line 86
    const/16 v12, 0x56

    .line 88
    if-eq v10, v12, :cond_19

    .line 90
    const/16 v12, 0x61

    .line 92
    if-eq v10, v12, :cond_16

    .line 94
    const/16 v12, 0x63

    .line 96
    if-eq v10, v12, :cond_15

    .line 98
    move/from16 v22, v13

    .line 100
    const/16 v13, 0x68

    .line 102
    if-eq v10, v13, :cond_14

    .line 104
    const/16 v13, 0x71

    .line 106
    if-eq v10, v13, :cond_13

    .line 108
    move/from16 v23, v14

    .line 110
    const/16 v14, 0x76

    .line 112
    if-eq v10, v14, :cond_12

    .line 114
    const/16 v14, 0x4c

    .line 116
    if-eq v10, v14, :cond_11

    .line 118
    const/16 v14, 0x4d

    .line 120
    if-eq v10, v14, :cond_f

    .line 122
    const/16 v14, 0x73

    .line 124
    move/from16 v24, v15

    .line 126
    const/16 v15, 0x53

    .line 128
    const/high16 v25, 0x40000000    # 2.0f

    .line 130
    if-eq v10, v15, :cond_c

    .line 132
    const/16 v5, 0x74

    .line 134
    const/16 v15, 0x54

    .line 136
    if-eq v10, v15, :cond_9

    .line 138
    const/16 v2, 0x6c

    .line 140
    if-eq v10, v2, :cond_8

    .line 142
    const/16 v2, 0x6d

    .line 144
    if-eq v10, v2, :cond_6

    .line 146
    if-eq v10, v14, :cond_3

    .line 148
    if-eq v10, v5, :cond_0

    .line 150
    :goto_4
    move v14, v9

    .line 151
    goto/16 :goto_18

    .line 153
    :cond_0
    if-eq v1, v13, :cond_2

    .line 155
    if-eq v1, v5, :cond_2

    .line 157
    if-eq v1, v6, :cond_2

    .line 159
    if-ne v1, v15, :cond_1

    .line 161
    goto :goto_5

    .line 162
    :cond_1
    const/4 v1, 0x0

    .line 163
    const/4 v5, 0x0

    .line 164
    goto :goto_6

    .line 165
    :cond_2
    :goto_5
    sub-float v5, v7, v3

    .line 167
    sub-float v1, v8, v4

    .line 169
    :goto_6
    aget v2, v11, v9

    .line 171
    add-int/lit8 v3, v9, 0x1

    .line 173
    aget v4, v11, v3

    .line 175
    invoke-virtual {v0, v5, v1, v2, v4}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 178
    add-float/2addr v5, v7

    .line 179
    add-float/2addr v1, v8

    .line 180
    aget v2, v11, v9

    .line 182
    add-float/2addr v7, v2

    .line 183
    aget v2, v11, v3

    .line 185
    add-float/2addr v8, v2

    .line 186
    move v4, v1

    .line 187
    move v3, v5

    .line 188
    goto :goto_4

    .line 189
    :cond_3
    if-eq v1, v12, :cond_5

    .line 191
    if-eq v1, v14, :cond_5

    .line 193
    const/16 v2, 0x43

    .line 195
    if-eq v1, v2, :cond_5

    .line 197
    const/16 v2, 0x53

    .line 199
    if-ne v1, v2, :cond_4

    .line 201
    goto :goto_7

    .line 202
    :cond_4
    const/4 v1, 0x0

    .line 203
    const/4 v2, 0x0

    .line 204
    goto :goto_8

    .line 205
    :cond_5
    :goto_7
    sub-float v5, v7, v3

    .line 207
    sub-float v1, v8, v4

    .line 209
    move v2, v1

    .line 210
    move v1, v5

    .line 211
    :goto_8
    aget v3, v11, v9

    .line 213
    add-int/lit8 v12, v9, 0x1

    .line 215
    aget v4, v11, v12

    .line 217
    add-int/lit8 v13, v9, 0x2

    .line 219
    aget v5, v11, v13

    .line 221
    add-int/lit8 v14, v9, 0x3

    .line 223
    aget v6, v11, v14

    .line 225
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    .line 228
    aget v1, v11, v9

    .line 230
    add-float/2addr v1, v7

    .line 231
    aget v2, v11, v12

    .line 233
    add-float/2addr v2, v8

    .line 234
    aget v3, v11, v13

    .line 236
    add-float/2addr v7, v3

    .line 237
    aget v3, v11, v14

    .line 239
    :goto_9
    add-float/2addr v8, v3

    .line 240
    move v3, v1

    .line 241
    move v4, v2

    .line 242
    goto :goto_4

    .line 243
    :cond_6
    aget v1, v11, v9

    .line 245
    add-float/2addr v7, v1

    .line 246
    add-int/lit8 v2, v9, 0x1

    .line 248
    aget v2, v11, v2

    .line 250
    add-float/2addr v8, v2

    .line 251
    if-lez v9, :cond_7

    .line 253
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 256
    goto :goto_4

    .line 257
    :cond_7
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rMoveTo(FF)V

    .line 260
    move/from16 v19, v7

    .line 262
    :goto_a
    move/from16 v20, v8

    .line 264
    goto :goto_4

    .line 265
    :cond_8
    aget v1, v11, v9

    .line 267
    add-int/lit8 v2, v9, 0x1

    .line 269
    aget v5, v11, v2

    .line 271
    invoke-virtual {v0, v1, v5}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 274
    aget v1, v11, v9

    .line 276
    add-float/2addr v7, v1

    .line 277
    aget v1, v11, v2

    .line 279
    :goto_b
    add-float/2addr v8, v1

    .line 280
    goto/16 :goto_4

    .line 282
    :cond_9
    if-eq v1, v13, :cond_a

    .line 284
    if-eq v1, v5, :cond_a

    .line 286
    if-eq v1, v6, :cond_a

    .line 288
    if-ne v1, v15, :cond_b

    .line 290
    :cond_a
    mul-float v7, v7, v25

    .line 292
    sub-float/2addr v7, v3

    .line 293
    mul-float v8, v8, v25

    .line 295
    sub-float/2addr v8, v4

    .line 296
    :cond_b
    aget v1, v11, v9

    .line 298
    add-int/lit8 v2, v9, 0x1

    .line 300
    aget v3, v11, v2

    .line 302
    invoke-virtual {v0, v7, v8, v1, v3}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 305
    aget v1, v11, v9

    .line 307
    aget v2, v11, v2

    .line 309
    move v3, v7

    .line 310
    move v4, v8

    .line 311
    move v14, v9

    .line 312
    move v7, v1

    .line 313
    :goto_c
    move v8, v2

    .line 314
    goto/16 :goto_18

    .line 316
    :cond_c
    if-eq v1, v12, :cond_e

    .line 318
    if-eq v1, v14, :cond_e

    .line 320
    const/16 v2, 0x43

    .line 322
    if-eq v1, v2, :cond_e

    .line 324
    const/16 v2, 0x53

    .line 326
    if-ne v1, v2, :cond_d

    .line 328
    goto :goto_e

    .line 329
    :cond_d
    :goto_d
    move v1, v7

    .line 330
    move v2, v8

    .line 331
    goto :goto_f

    .line 332
    :cond_e
    :goto_e
    mul-float v7, v7, v25

    .line 334
    sub-float/2addr v7, v3

    .line 335
    mul-float v8, v8, v25

    .line 337
    sub-float/2addr v8, v4

    .line 338
    goto :goto_d

    .line 339
    :goto_f
    aget v3, v11, v9

    .line 341
    add-int/lit8 v7, v9, 0x1

    .line 343
    aget v4, v11, v7

    .line 345
    add-int/lit8 v8, v9, 0x2

    .line 347
    aget v5, v11, v8

    .line 349
    add-int/lit8 v12, v9, 0x3

    .line 351
    aget v6, v11, v12

    .line 353
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 356
    aget v1, v11, v9

    .line 358
    aget v2, v11, v7

    .line 360
    aget v3, v11, v8

    .line 362
    aget v4, v11, v12

    .line 364
    move v7, v3

    .line 365
    move v8, v4

    .line 366
    move v14, v9

    .line 367
    :goto_10
    move v3, v1

    .line 368
    move v4, v2

    .line 369
    goto/16 :goto_18

    .line 371
    :cond_f
    move/from16 v24, v15

    .line 373
    aget v1, v11, v9

    .line 375
    add-int/lit8 v2, v9, 0x1

    .line 377
    aget v2, v11, v2

    .line 379
    if-lez v9, :cond_10

    .line 381
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 384
    :goto_11
    move v7, v1

    .line 385
    move v8, v2

    .line 386
    goto/16 :goto_4

    .line 388
    :cond_10
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 391
    move v7, v1

    .line 392
    move/from16 v19, v7

    .line 394
    move v8, v2

    .line 395
    goto/16 :goto_a

    .line 397
    :cond_11
    move/from16 v24, v15

    .line 399
    aget v1, v11, v9

    .line 401
    add-int/lit8 v2, v9, 0x1

    .line 403
    aget v5, v11, v2

    .line 405
    invoke-virtual {v0, v1, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 408
    aget v1, v11, v9

    .line 410
    aget v2, v11, v2

    .line 412
    goto :goto_11

    .line 413
    :cond_12
    move/from16 v24, v15

    .line 415
    aget v1, v11, v9

    .line 417
    const/4 v2, 0x0

    .line 418
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 421
    aget v1, v11, v9

    .line 423
    goto/16 :goto_b

    .line 425
    :cond_13
    move/from16 v23, v14

    .line 427
    move/from16 v24, v15

    .line 429
    aget v1, v11, v9

    .line 431
    add-int/lit8 v2, v9, 0x1

    .line 433
    aget v3, v11, v2

    .line 435
    add-int/lit8 v4, v9, 0x2

    .line 437
    aget v5, v11, v4

    .line 439
    add-int/lit8 v6, v9, 0x3

    .line 441
    aget v12, v11, v6

    .line 443
    invoke-virtual {v0, v1, v3, v5, v12}, Landroid/graphics/Path;->rQuadTo(FFFF)V

    .line 446
    aget v1, v11, v9

    .line 448
    add-float/2addr v1, v7

    .line 449
    aget v2, v11, v2

    .line 451
    add-float/2addr v2, v8

    .line 452
    aget v3, v11, v4

    .line 454
    add-float/2addr v7, v3

    .line 455
    aget v3, v11, v6

    .line 457
    goto/16 :goto_9

    .line 459
    :cond_14
    move/from16 v23, v14

    .line 461
    move/from16 v24, v15

    .line 463
    aget v1, v11, v9

    .line 465
    const/4 v2, 0x0

    .line 466
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 469
    aget v1, v11, v9

    .line 471
    add-float/2addr v7, v1

    .line 472
    goto/16 :goto_4

    .line 474
    :cond_15
    move/from16 v22, v13

    .line 476
    move/from16 v23, v14

    .line 478
    move/from16 v24, v15

    .line 480
    aget v1, v11, v9

    .line 482
    add-int/lit8 v2, v9, 0x1

    .line 484
    aget v2, v11, v2

    .line 486
    add-int/lit8 v12, v9, 0x2

    .line 488
    aget v3, v11, v12

    .line 490
    add-int/lit8 v13, v9, 0x3

    .line 492
    aget v4, v11, v13

    .line 494
    add-int/lit8 v14, v9, 0x4

    .line 496
    aget v5, v11, v14

    .line 498
    add-int/lit8 v15, v9, 0x5

    .line 500
    aget v6, v11, v15

    .line 502
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->rCubicTo(FFFFFF)V

    .line 505
    aget v0, v11, v12

    .line 507
    add-float/2addr v0, v7

    .line 508
    aget v1, v11, v13

    .line 510
    add-float/2addr v1, v8

    .line 511
    aget v2, v11, v14

    .line 513
    add-float/2addr v7, v2

    .line 514
    aget v2, v11, v15

    .line 516
    add-float/2addr v8, v2

    .line 517
    move v3, v0

    .line 518
    move v4, v1

    .line 519
    goto/16 :goto_4

    .line 521
    :cond_16
    move/from16 v22, v13

    .line 523
    move/from16 v23, v14

    .line 525
    move/from16 v24, v15

    .line 527
    add-int/lit8 v12, v9, 0x5

    .line 529
    aget v0, v11, v12

    .line 531
    add-float v3, v0, v7

    .line 533
    add-int/lit8 v13, v9, 0x6

    .line 535
    aget v0, v11, v13

    .line 537
    add-float v4, v0, v8

    .line 539
    aget v5, v11, v9

    .line 541
    add-int/lit8 v0, v9, 0x1

    .line 543
    aget v6, v11, v0

    .line 545
    add-int/lit8 v0, v9, 0x2

    .line 547
    aget v0, v11, v0

    .line 549
    add-int/lit8 v1, v9, 0x3

    .line 551
    aget v1, v11, v1

    .line 553
    const/4 v2, 0x0

    .line 554
    cmpl-float v1, v1, v2

    .line 556
    if-eqz v1, :cond_17

    .line 558
    move v1, v2

    .line 559
    move v2, v8

    .line 560
    move/from16 v8, v22

    .line 562
    goto :goto_12

    .line 563
    :cond_17
    move v1, v2

    .line 564
    move v2, v8

    .line 565
    move/from16 v8, v21

    .line 567
    :goto_12
    add-int/lit8 v14, v9, 0x4

    .line 569
    aget v14, v11, v14

    .line 571
    cmpl-float v1, v14, v1

    .line 573
    move v14, v9

    .line 574
    if-eqz v1, :cond_18

    .line 576
    move/from16 v9, v22

    .line 578
    :goto_13
    move v1, v7

    .line 579
    move v7, v0

    .line 580
    move-object/from16 v0, p0

    .line 582
    goto :goto_14

    .line 583
    :cond_18
    move/from16 v9, v21

    .line 585
    goto :goto_13

    .line 586
    :goto_14
    invoke-static/range {v0 .. v9}, Landroidx/core/graphics/r$b;->g(Landroid/graphics/Path;FFFFFFFZZ)V

    .line 589
    aget v3, v11, v12

    .line 591
    add-float v7, v1, v3

    .line 593
    aget v1, v11, v13

    .line 595
    add-float v8, v2, v1

    .line 597
    move v3, v7

    .line 598
    move v4, v8

    .line 599
    goto/16 :goto_18

    .line 601
    :cond_19
    move v1, v7

    .line 602
    move/from16 v22, v13

    .line 604
    move/from16 v23, v14

    .line 606
    move/from16 v24, v15

    .line 608
    move v14, v9

    .line 609
    aget v2, v11, v14

    .line 611
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 614
    aget v2, v11, v14

    .line 616
    goto/16 :goto_c

    .line 618
    :cond_1a
    move/from16 v21, v12

    .line 620
    move/from16 v22, v13

    .line 622
    move/from16 v23, v14

    .line 624
    move/from16 v24, v15

    .line 626
    move v14, v9

    .line 627
    aget v1, v11, v14

    .line 629
    add-int/lit8 v9, v14, 0x1

    .line 631
    aget v2, v11, v9

    .line 633
    add-int/lit8 v3, v14, 0x2

    .line 635
    aget v4, v11, v3

    .line 637
    add-int/lit8 v5, v14, 0x3

    .line 639
    aget v6, v11, v5

    .line 641
    invoke-virtual {v0, v1, v2, v4, v6}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 644
    aget v1, v11, v14

    .line 646
    aget v2, v11, v9

    .line 648
    aget v3, v11, v3

    .line 650
    aget v4, v11, v5

    .line 652
    move v7, v3

    .line 653
    move v8, v4

    .line 654
    goto/16 :goto_10

    .line 656
    :cond_1b
    move v2, v8

    .line 657
    move/from16 v21, v12

    .line 659
    move/from16 v22, v13

    .line 661
    move/from16 v23, v14

    .line 663
    move/from16 v24, v15

    .line 665
    move v14, v9

    .line 666
    aget v1, v11, v14

    .line 668
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 671
    aget v1, v11, v14

    .line 673
    move v7, v1

    .line 674
    goto/16 :goto_18

    .line 676
    :cond_1c
    move/from16 v21, v12

    .line 678
    move/from16 v22, v13

    .line 680
    move/from16 v23, v14

    .line 682
    move/from16 v24, v15

    .line 684
    move v14, v9

    .line 685
    aget v1, v11, v14

    .line 687
    add-int/lit8 v9, v14, 0x1

    .line 689
    aget v2, v11, v9

    .line 691
    add-int/lit8 v9, v14, 0x2

    .line 693
    aget v3, v11, v9

    .line 695
    add-int/lit8 v7, v14, 0x3

    .line 697
    aget v4, v11, v7

    .line 699
    add-int/lit8 v8, v14, 0x4

    .line 701
    aget v5, v11, v8

    .line 703
    add-int/lit8 v12, v14, 0x5

    .line 705
    aget v6, v11, v12

    .line 707
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 710
    aget v0, v11, v8

    .line 712
    aget v1, v11, v12

    .line 714
    aget v2, v11, v9

    .line 716
    aget v3, v11, v7

    .line 718
    move v7, v0

    .line 719
    move v8, v1

    .line 720
    move v4, v3

    .line 721
    move v3, v2

    .line 722
    goto :goto_18

    .line 723
    :cond_1d
    move v1, v7

    .line 724
    move v2, v8

    .line 725
    move/from16 v21, v12

    .line 727
    move/from16 v22, v13

    .line 729
    move/from16 v23, v14

    .line 731
    move/from16 v24, v15

    .line 733
    move v14, v9

    .line 734
    add-int/lit8 v12, v14, 0x5

    .line 736
    aget v3, v11, v12

    .line 738
    add-int/lit8 v13, v14, 0x6

    .line 740
    aget v4, v11, v13

    .line 742
    aget v5, v11, v14

    .line 744
    add-int/lit8 v9, v14, 0x1

    .line 746
    aget v6, v11, v9

    .line 748
    add-int/lit8 v9, v14, 0x2

    .line 750
    aget v7, v11, v9

    .line 752
    add-int/lit8 v9, v14, 0x3

    .line 754
    aget v0, v11, v9

    .line 756
    const/4 v8, 0x0

    .line 757
    cmpl-float v0, v0, v8

    .line 759
    if-eqz v0, :cond_1e

    .line 761
    move v0, v8

    .line 762
    move/from16 v8, v22

    .line 764
    goto :goto_15

    .line 765
    :cond_1e
    move v0, v8

    .line 766
    move/from16 v8, v21

    .line 768
    :goto_15
    add-int/lit8 v9, v14, 0x4

    .line 770
    aget v9, v11, v9

    .line 772
    cmpl-float v0, v9, v0

    .line 774
    if-eqz v0, :cond_1f

    .line 776
    move/from16 v9, v22

    .line 778
    :goto_16
    move-object/from16 v0, p0

    .line 780
    goto :goto_17

    .line 781
    :cond_1f
    move/from16 v9, v21

    .line 783
    goto :goto_16

    .line 784
    :goto_17
    invoke-static/range {v0 .. v9}, Landroidx/core/graphics/r$b;->g(Landroid/graphics/Path;FFFFFFFZZ)V

    .line 787
    aget v0, v11, v12

    .line 789
    aget v1, v11, v13

    .line 791
    move v3, v0

    .line 792
    move v7, v3

    .line 793
    move v4, v1

    .line 794
    move v8, v4

    .line 795
    :goto_18
    add-int v9, v14, v18

    .line 797
    move-object/from16 v0, p0

    .line 799
    move v1, v10

    .line 800
    move/from16 v12, v21

    .line 802
    move/from16 v13, v22

    .line 804
    move/from16 v14, v23

    .line 806
    move/from16 v15, v24

    .line 808
    goto/16 :goto_3

    .line 810
    :cond_20
    move v1, v7

    .line 811
    move v2, v8

    .line 812
    move/from16 v21, v12

    .line 814
    move/from16 v22, v13

    .line 816
    move/from16 v23, v14

    .line 818
    move/from16 v24, v15

    .line 820
    aput v1, p1, v21

    .line 822
    aput v2, p1, v22

    .line 824
    aput v3, p1, v23

    .line 826
    aput v4, p1, v24

    .line 828
    aput v19, p1, v16

    .line 830
    aput v20, p1, v17

    .line 832
    return-void

    .line 27
    :sswitch_data_0
    .sparse-switch
        0x41 -> :sswitch_5
        0x43 -> :sswitch_4
        0x48 -> :sswitch_3
        0x4c -> :sswitch_0
        0x4d -> :sswitch_0
        0x51 -> :sswitch_2
        0x53 -> :sswitch_2
        0x54 -> :sswitch_0
        0x56 -> :sswitch_3
        0x5a -> :sswitch_1
        0x61 -> :sswitch_5
        0x63 -> :sswitch_4
        0x68 -> :sswitch_3
        0x6c -> :sswitch_0
        0x6d -> :sswitch_0
        0x71 -> :sswitch_2
        0x73 -> :sswitch_2
        0x74 -> :sswitch_0
        0x76 -> :sswitch_3
        0x7a -> :sswitch_1
    .end sparse-switch
.end method

.method private static f(Landroid/graphics/Path;DDDDDDDDD)V
    .locals 45

    .prologue
    .line 1
    const-wide/high16 v0, 0x4010000000000000L    # 4.0

    .line 3
    mul-double v2, p17, v0

    .line 5
    const-wide v4, 0x400921fb54442d18L    # Math.PI

    .line 10
    div-double/2addr v2, v4

    .line 11
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 14
    move-result-wide v2

    .line 15
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 18
    move-result-wide v2

    .line 19
    double-to-int v2, v2

    .line 20
    invoke-static/range {p13 .. p14}, Ljava/lang/Math;->cos(D)D

    .line 23
    move-result-wide v3

    .line 24
    invoke-static/range {p13 .. p14}, Ljava/lang/Math;->sin(D)D

    .line 27
    move-result-wide v5

    .line 28
    invoke-static/range {p15 .. p16}, Ljava/lang/Math;->cos(D)D

    .line 31
    move-result-wide v7

    .line 32
    invoke-static/range {p15 .. p16}, Ljava/lang/Math;->sin(D)D

    .line 35
    move-result-wide v9

    .line 36
    move-wide/from16 v11, p5

    .line 38
    neg-double v13, v11

    .line 39
    mul-double v15, v13, v3

    .line 41
    mul-double v17, v15, v9

    .line 43
    mul-double v19, p7, v5

    .line 45
    mul-double v21, v19, v7

    .line 47
    sub-double v17, v17, v21

    .line 49
    mul-double/2addr v13, v5

    .line 50
    mul-double/2addr v9, v13

    .line 51
    mul-double v21, p7, v3

    .line 53
    mul-double v7, v7, v21

    .line 55
    add-double/2addr v7, v9

    .line 56
    int-to-double v9, v2

    .line 57
    div-double v9, p17, v9

    .line 59
    const/16 v23, 0x0

    .line 61
    move-wide/from16 v25, v7

    .line 63
    move-wide/from16 v27, v17

    .line 65
    move/from16 v0, v23

    .line 67
    move-wide/from16 v7, p9

    .line 69
    move-wide/from16 v17, p11

    .line 71
    move-wide/from16 v23, p15

    .line 73
    :goto_0
    if-ge v0, v2, :cond_0

    .line 75
    add-double v31, v23, v9

    .line 77
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->sin(D)D

    .line 80
    move-result-wide v33

    .line 81
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->cos(D)D

    .line 84
    move-result-wide v35

    .line 85
    move-wide/from16 p13, p1

    .line 87
    move-wide/from16 p9, v3

    .line 89
    move-wide/from16 p7, v11

    .line 91
    move-wide/from16 p11, v35

    .line 93
    invoke-static/range {p7 .. p14}, Lb0/g;->a(DDDD)D

    .line 96
    move-result-wide v3

    .line 97
    move-wide/from16 v11, p9

    .line 99
    mul-double v37, v19, v33

    .line 101
    sub-double v3, v3, v37

    .line 103
    move-wide/from16 p13, p3

    .line 105
    move-wide/from16 p7, p5

    .line 107
    move-wide/from16 p9, v5

    .line 109
    invoke-static/range {p7 .. p14}, Lb0/g;->a(DDDD)D

    .line 112
    move-result-wide v5

    .line 113
    move-wide/from16 v35, p9

    .line 115
    move-wide/from16 v37, p11

    .line 117
    mul-double v39, v21, v33

    .line 119
    add-double v5, v39, v5

    .line 121
    mul-double v39, v15, v33

    .line 123
    mul-double v41, v19, v37

    .line 125
    sub-double v39, v39, v41

    .line 127
    mul-double v33, v33, v13

    .line 129
    mul-double v37, v37, v21

    .line 131
    add-double v33, v37, v33

    .line 133
    sub-double v23, v31, v23

    .line 135
    const-wide/high16 v37, 0x4000000000000000L    # 2.0

    .line 137
    div-double v37, v23, v37

    .line 139
    invoke-static/range {v37 .. v38}, Ljava/lang/Math;->tan(D)D

    .line 142
    move-result-wide v37

    .line 143
    invoke-static/range {v23 .. v24}, Ljava/lang/Math;->sin(D)D

    .line 146
    move-result-wide v23

    .line 147
    const-wide/high16 v41, 0x4008000000000000L    # 3.0

    .line 149
    move-wide/from16 v43, v37

    .line 151
    move-wide/from16 p7, v37

    .line 153
    move-wide/from16 p9, v41

    .line 155
    move-wide/from16 p11, v43

    .line 157
    const-wide/high16 p13, 0x4010000000000000L    # 4.0

    .line 159
    invoke-static/range {p7 .. p14}, Lb0/g;->a(DDDD)D

    .line 162
    move-result-wide v29

    .line 163
    move-wide/from16 v37, p13

    .line 165
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->sqrt(D)D

    .line 168
    move-result-wide v29

    .line 169
    const-wide/high16 v43, 0x3ff0000000000000L    # 1.0

    .line 171
    sub-double v29, v29, v43

    .line 173
    mul-double v29, v29, v23

    .line 175
    div-double v29, v29, v41

    .line 177
    mul-double v27, v27, v29

    .line 179
    add-double v7, v27, v7

    .line 181
    mul-double v25, v25, v29

    .line 183
    move/from16 v23, v0

    .line 185
    add-double v0, v25, v17

    .line 187
    mul-double v17, v29, v39

    .line 189
    move-wide/from16 p7, v9

    .line 191
    sub-double v9, v3, v17

    .line 193
    mul-double v29, v29, v33

    .line 195
    move-wide/from16 p9, v11

    .line 197
    sub-double v11, v5, v29

    .line 199
    move/from16 v17, v2

    .line 201
    const/4 v2, 0x0

    .line 202
    move-wide/from16 v24, v13

    .line 204
    move-object/from16 v13, p0

    .line 206
    invoke-virtual {v13, v2, v2}, Landroid/graphics/Path;->rLineTo(FF)V

    .line 209
    double-to-float v2, v7

    .line 210
    double-to-float v0, v0

    .line 211
    double-to-float v1, v9

    .line 212
    double-to-float v7, v11

    .line 213
    double-to-float v8, v3

    .line 214
    double-to-float v9, v5

    .line 215
    move/from16 p13, v0

    .line 217
    move/from16 p14, v1

    .line 219
    move/from16 p12, v2

    .line 221
    move/from16 p15, v7

    .line 223
    move/from16 p16, v8

    .line 225
    move/from16 p17, v9

    .line 227
    move-object/from16 p11, v13

    .line 229
    invoke-virtual/range {p11 .. p17}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 232
    add-int/lit8 v0, v23, 0x1

    .line 234
    move-wide/from16 v11, p5

    .line 236
    move-wide/from16 v9, p7

    .line 238
    move-wide v7, v3

    .line 239
    move/from16 v2, v17

    .line 241
    move-wide/from16 v13, v24

    .line 243
    move-wide/from16 v23, v31

    .line 245
    move-wide/from16 v25, v33

    .line 247
    move-wide/from16 v27, v39

    .line 249
    move-wide/from16 v3, p9

    .line 251
    move-wide/from16 v17, v5

    .line 253
    move-wide/from16 v5, v35

    .line 255
    goto/16 :goto_0

    .line 257
    :cond_0
    return-void
.end method

.method private static g(Landroid/graphics/Path;FFFFFFFZZ)V
    .locals 45

    .prologue
    .line 1
    move/from16 v1, p1

    .line 3
    move/from16 v3, p3

    .line 5
    move/from16 v0, p5

    .line 7
    move/from16 v2, p6

    .line 9
    move/from16 v7, p7

    .line 11
    float-to-double v4, v7

    .line 12
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 15
    move-result-wide v19

    .line 16
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->cos(D)D

    .line 19
    move-result-wide v4

    .line 20
    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->sin(D)D

    .line 23
    move-result-wide v8

    .line 24
    float-to-double v10, v1

    .line 25
    mul-double v12, v10, v4

    .line 27
    move/from16 v6, p2

    .line 29
    float-to-double v14, v6

    .line 30
    mul-double v16, v14, v8

    .line 32
    add-double v16, v16, v12

    .line 34
    move-wide/from16 v43, v16

    .line 36
    move-wide/from16 v17, v14

    .line 38
    move-wide/from16 v13, v43

    .line 40
    move-wide v15, v10

    .line 41
    float-to-double v11, v0

    .line 42
    div-double/2addr v13, v11

    .line 43
    neg-float v10, v1

    .line 44
    float-to-double v0, v10

    .line 45
    mul-double/2addr v0, v8

    .line 46
    mul-double v21, v17, v4

    .line 48
    add-double v21, v21, v0

    .line 50
    move-wide v0, v13

    .line 51
    float-to-double v13, v2

    .line 52
    div-double v21, v21, v13

    .line 54
    move-wide/from16 v23, v0

    .line 56
    float-to-double v0, v3

    .line 57
    mul-double/2addr v0, v4

    .line 58
    move/from16 v10, p4

    .line 60
    move-wide/from16 v25, v0

    .line 62
    float-to-double v0, v10

    .line 63
    mul-double v27, v0, v8

    .line 65
    add-double v27, v27, v25

    .line 67
    div-double v27, v27, v11

    .line 69
    move-wide/from16 v25, v0

    .line 71
    neg-float v0, v3

    .line 72
    float-to-double v0, v0

    .line 73
    mul-double/2addr v0, v8

    .line 74
    mul-double v25, v25, v4

    .line 76
    add-double v25, v25, v0

    .line 78
    div-double v25, v25, v13

    .line 80
    sub-double v0, v23, v27

    .line 82
    sub-double v29, v21, v25

    .line 84
    add-double v31, v23, v27

    .line 86
    const-wide/high16 v33, 0x4000000000000000L    # 2.0

    .line 88
    div-double v31, v31, v33

    .line 90
    add-double v35, v21, v25

    .line 92
    div-double v35, v35, v33

    .line 94
    mul-double v33, v0, v0

    .line 96
    mul-double v37, v29, v29

    .line 98
    add-double v37, v37, v33

    .line 100
    const-wide/16 v33, 0x0

    .line 102
    cmpl-double v39, v37, v33

    .line 104
    if-nez v39, :cond_0

    .line 106
    return-void

    .line 107
    :cond_0
    const-wide/high16 v39, 0x3ff0000000000000L    # 1.0

    .line 109
    div-double v39, v39, v37

    .line 111
    const-wide/high16 v41, 0x3fd0000000000000L    # 0.25

    .line 113
    sub-double v39, v39, v41

    .line 115
    cmpg-double v41, v39, v33

    .line 117
    if-gez v41, :cond_1

    .line 119
    invoke-static/range {v37 .. v38}, Ljava/lang/Math;->sqrt(D)D

    .line 122
    move-result-wide v0

    .line 123
    const-wide v4, 0x3ffffff583a53b8eL    # 1.99999

    .line 128
    div-double/2addr v0, v4

    .line 129
    double-to-float v0, v0

    .line 130
    mul-float v5, p5, v0

    .line 132
    mul-float/2addr v0, v2

    .line 133
    move/from16 v1, p1

    .line 135
    move/from16 v8, p8

    .line 137
    move/from16 v9, p9

    .line 139
    move v2, v6

    .line 140
    move v4, v10

    .line 141
    move v6, v0

    .line 142
    move-object/from16 v0, p0

    .line 144
    invoke-static/range {v0 .. v9}, Landroidx/core/graphics/r$b;->g(Landroid/graphics/Path;FFFFFFFZZ)V

    .line 147
    return-void

    .line 148
    :cond_1
    move/from16 v2, p9

    .line 150
    invoke-static/range {v39 .. v40}, Ljava/lang/Math;->sqrt(D)D

    .line 153
    move-result-wide v6

    .line 154
    mul-double/2addr v0, v6

    .line 155
    mul-double v6, v6, v29

    .line 157
    move/from16 v3, p8

    .line 159
    if-ne v3, v2, :cond_2

    .line 161
    sub-double v31, v31, v6

    .line 163
    add-double v35, v35, v0

    .line 165
    goto :goto_0

    .line 166
    :cond_2
    add-double v31, v31, v6

    .line 168
    sub-double v35, v35, v0

    .line 170
    :goto_0
    sub-double v0, v21, v35

    .line 172
    sub-double v6, v23, v31

    .line 174
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 177
    move-result-wide v21

    .line 178
    sub-double v0, v25, v35

    .line 180
    sub-double v6, v27, v31

    .line 182
    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 185
    move-result-wide v0

    .line 186
    sub-double v0, v0, v21

    .line 188
    cmpl-double v3, v0, v33

    .line 190
    if-ltz v3, :cond_3

    .line 192
    const/4 v6, 0x1

    .line 193
    goto :goto_1

    .line 194
    :cond_3
    const/4 v6, 0x0

    .line 195
    :goto_1
    if-eq v2, v6, :cond_4

    .line 197
    const-wide v6, 0x401921fb54442d18L    # 6.283185307179586

    .line 202
    if-lez v3, :cond_5

    .line 204
    sub-double/2addr v0, v6

    .line 205
    :cond_4
    :goto_2
    move-wide/from16 v23, v0

    .line 207
    goto :goto_3

    .line 208
    :cond_5
    add-double/2addr v0, v6

    .line 209
    goto :goto_2

    .line 210
    :goto_3
    mul-double v31, v31, v11

    .line 212
    mul-double v35, v35, v13

    .line 214
    mul-double v0, v31, v4

    .line 216
    mul-double v2, v35, v8

    .line 218
    sub-double/2addr v0, v2

    .line 219
    mul-double v31, v31, v8

    .line 221
    mul-double v35, v35, v4

    .line 223
    add-double v9, v35, v31

    .line 225
    move-object/from16 v6, p0

    .line 227
    move-wide v7, v0

    .line 228
    invoke-static/range {v6 .. v24}, Landroidx/core/graphics/r$b;->f(Landroid/graphics/Path;DDDDDDDDD)V

    .line 231
    return-void
.end method

.method public static k([Landroidx/core/graphics/r$b;Landroid/graphics/Path;)V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/core/graphics/r;->l([Landroidx/core/graphics/r$b;Landroid/graphics/Path;)V

    .line 4
    return-void
.end method


# virtual methods
.method public h()[F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/graphics/r$b;->b:[F

    .line 3
    return-object v0
.end method

.method public i()C
    .locals 1

    .prologue
    .line 1
    iget-char v0, p0, Landroidx/core/graphics/r$b;->a:C

    .line 3
    return v0
.end method

.method public j(Landroidx/core/graphics/r$b;Landroidx/core/graphics/r$b;F)V
    .locals 4

    .prologue
    .line 1
    iget-char v0, p1, Landroidx/core/graphics/r$b;->a:C

    .line 3
    iput-char v0, p0, Landroidx/core/graphics/r$b;->a:C

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    iget-object v1, p1, Landroidx/core/graphics/r$b;->b:[F

    .line 8
    array-length v2, v1

    .line 9
    if-ge v0, v2, :cond_0

    .line 11
    iget-object v2, p0, Landroidx/core/graphics/r$b;->b:[F

    .line 13
    aget v1, v1, v0

    .line 15
    const/high16 v3, 0x3f800000    # 1.0f

    .line 17
    sub-float/2addr v3, p3

    .line 18
    mul-float/2addr v3, v1

    .line 19
    iget-object v1, p2, Landroidx/core/graphics/r$b;->b:[F

    .line 21
    aget v1, v1, v0

    .line 23
    mul-float/2addr v1, p3

    .line 24
    add-float/2addr v1, v3

    .line 25
    aput v1, v2, v0

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method
