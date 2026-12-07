.class public final Landroidx/compose/foundation/layout/a9;
.super Ljava/lang/Object;
.source "RowColumnMeasurePolicy.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n27#2:281\n27#2:285\n27#2:286\n27#2:291\n105#3:282\n105#3:283\n123#3:284\n101#3,10:292\n105#3:302\n47#4,4:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:291\n135#1:282\n144#1:283\n165#1:284\n220#1:292,10\n252#1:302\n187#1:287,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000c2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/z8;",
        "",
        "mainAxisMin",
        "crossAxisMin",
        "mainAxisMax",
        "crossAxisMax",
        "arrangementSpacingInt",
        "Landroidx/compose/ui/layout/h1;",
        "measureScope",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "",
        "Landroidx/compose/ui/layout/t2;",
        "placeables",
        "startIndex",
        "endIndex",
        "",
        "crossAxisOffset",
        "currentLineIndex",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[II)Landroidx/compose/ui/layout/g1;",
        "foundation-layout"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n27#2:281\n27#2:285\n27#2:286\n27#2:291\n105#3:282\n105#3:283\n123#3:284\n101#3,10:292\n105#3:302\n47#4,4:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:291\n135#1:282\n144#1:283\n165#1:284\n220#1:292,10\n252#1:302\n187#1:287,4\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[II)Landroidx/compose/ui/layout/g1;
    .locals 29
    .param p0    # Landroidx/compose/foundation/layout/z8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # [Landroidx/compose/ui/layout/t2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # [I
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/z8;",
            "IIIII",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;[",
            "Landroidx/compose/ui/layout/t2;",
            "II[II)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p3

    .line 3
    move/from16 v9, p4

    .line 5
    move/from16 v10, p5

    .line 7
    move-object/from16 v11, p7

    .line 9
    move/from16 v12, p10

    .line 11
    int-to-long v13, v10

    .line 12
    sub-int v15, v12, p9

    .line 14
    new-array v0, v15, [I

    .line 16
    const/16 v16, 0x0

    .line 18
    move/from16 v2, p9

    .line 20
    move/from16 v19, v16

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/16 v17, 0x0

    .line 27
    const/16 v18, 0x0

    .line 29
    :goto_0
    const/4 v5, 0x1

    .line 30
    const v7, 0x7fffffff

    .line 33
    if-ge v2, v12, :cond_b

    .line 35
    invoke-interface {v11, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v21

    .line 39
    move-object/from16 v1, v21

    .line 41
    check-cast v1, Landroidx/compose/ui/layout/e1;

    .line 43
    invoke-static {v1}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 46
    move-result-object v21

    .line 47
    invoke-static/range {v21 .. v21}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 50
    move-result v23

    .line 51
    if-nez v6, :cond_1

    .line 53
    invoke-static/range {v21 .. v21}, Landroidx/compose/foundation/layout/y8;->h(Landroidx/compose/foundation/layout/b9;)Z

    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_0

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const/16 v24, 0x0

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    :goto_1
    move/from16 v24, v5

    .line 65
    :goto_2
    cmpl-float v5, v23, v16

    .line 67
    if-lez v5, :cond_2

    .line 69
    add-float v19, v19, v23

    .line 71
    add-int/lit8 v17, v17, 0x1

    .line 73
    move-object/from16 v23, v0

    .line 75
    move/from16 v25, v2

    .line 77
    move-wide/from16 v26, v13

    .line 79
    move-object/from16 v0, p0

    .line 81
    goto/16 :goto_9

    .line 83
    :cond_2
    if-ne v9, v7, :cond_4

    .line 85
    :cond_3
    const/16 v20, 0x0

    .line 87
    goto :goto_3

    .line 88
    :cond_4
    if-eqz v21, :cond_3

    .line 90
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/foundation/layout/b9;->i()Landroidx/compose/foundation/layout/e4;

    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_3

    .line 96
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/e4;->d()F

    .line 99
    move-result v3

    .line 100
    int-to-float v5, v9

    .line 101
    mul-float/2addr v3, v5

    .line 102
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 105
    move-result v3

    .line 106
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    move-result-object v3

    .line 110
    move-object/from16 v20, v3

    .line 112
    :goto_3
    sub-int v21, v8, v18

    .line 114
    aget-object v3, p8, v2

    .line 116
    if-nez v3, :cond_9

    .line 118
    if-eqz v20, :cond_5

    .line 120
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->intValue()I

    .line 123
    move-result v3

    .line 124
    goto :goto_4

    .line 125
    :cond_5
    const/4 v3, 0x0

    .line 126
    :goto_4
    if-ne v8, v7, :cond_6

    .line 128
    goto :goto_5

    .line 129
    :cond_6
    if-gez v21, :cond_7

    .line 131
    const/4 v7, 0x0

    .line 132
    goto :goto_5

    .line 133
    :cond_7
    move/from16 v7, v21

    .line 135
    :goto_5
    if-eqz v20, :cond_8

    .line 137
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->intValue()I

    .line 140
    move-result v5

    .line 141
    :goto_6
    move-object v6, v1

    .line 142
    goto :goto_7

    .line 143
    :cond_8
    move v5, v9

    .line 144
    goto :goto_6

    .line 145
    :goto_7
    const/4 v1, 0x0

    .line 146
    move/from16 v20, v4

    .line 148
    move v4, v5

    .line 149
    const/4 v5, 0x0

    .line 150
    move-object/from16 v23, v6

    .line 152
    const/16 v6, 0x10

    .line 154
    move/from16 v25, v2

    .line 156
    move v2, v3

    .line 157
    move v3, v7

    .line 158
    const/4 v7, 0x0

    .line 159
    move-wide/from16 v26, v13

    .line 161
    move/from16 v14, v20

    .line 163
    move-object/from16 v13, v23

    .line 165
    move-object/from16 v23, v0

    .line 167
    move-object/from16 v0, p0

    .line 169
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/z8;->t(Landroidx/compose/foundation/layout/z8;IIIIZILjava/lang/Object;)J

    .line 172
    move-result-wide v1

    .line 173
    invoke-interface {v13, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 176
    move-result-object v3

    .line 177
    goto :goto_8

    .line 178
    :cond_9
    move-object/from16 v23, v0

    .line 180
    move/from16 v25, v2

    .line 182
    move-wide/from16 v26, v13

    .line 184
    move-object/from16 v0, p0

    .line 186
    move v14, v4

    .line 187
    :goto_8
    invoke-interface {v0, v3}, Landroidx/compose/foundation/layout/z8;->k(Landroidx/compose/ui/layout/t2;)I

    .line 190
    move-result v1

    .line 191
    invoke-interface {v0, v3}, Landroidx/compose/foundation/layout/z8;->h(Landroidx/compose/ui/layout/t2;)I

    .line 194
    move-result v2

    .line 195
    sub-int v4, v25, p9

    .line 197
    aput v1, v23, v4

    .line 199
    sub-int v4, v21, v1

    .line 201
    if-gez v4, :cond_a

    .line 203
    const/4 v4, 0x0

    .line 204
    :cond_a
    invoke-static {v10, v4}, Ljava/lang/Math;->min(II)I

    .line 207
    move-result v4

    .line 208
    add-int/2addr v1, v4

    .line 209
    add-int v1, v1, v18

    .line 211
    invoke-static {v14, v2}, Ljava/lang/Math;->max(II)I

    .line 214
    move-result v2

    .line 215
    aput-object v3, p8, v25

    .line 217
    move/from16 v18, v1

    .line 219
    move v3, v4

    .line 220
    move v4, v2

    .line 221
    :goto_9
    add-int/lit8 v2, v25, 0x1

    .line 223
    move-object/from16 v0, v23

    .line 225
    move/from16 v6, v24

    .line 227
    move-wide/from16 v13, v26

    .line 229
    goto/16 :goto_0

    .line 231
    :cond_b
    move-object/from16 v23, v0

    .line 233
    move-wide/from16 v26, v13

    .line 235
    move-object/from16 v0, p0

    .line 237
    move v14, v4

    .line 238
    if-nez v17, :cond_d

    .line 240
    sub-int v18, v18, v3

    .line 242
    const/4 v1, 0x0

    .line 243
    const/16 v22, 0x0

    .line 245
    :cond_c
    :goto_a
    move v4, v14

    .line 246
    goto/16 :goto_15

    .line 248
    :cond_d
    if-eq v8, v7, :cond_e

    .line 250
    move v1, v8

    .line 251
    goto :goto_b

    .line 252
    :cond_e
    move/from16 v1, p1

    .line 254
    :goto_b
    add-int/lit8 v2, v17, -0x1

    .line 256
    int-to-long v2, v2

    .line 257
    mul-long v24, v26, v2

    .line 259
    sub-int v1, v1, v18

    .line 261
    int-to-long v1, v1

    .line 262
    sub-long v1, v1, v24

    .line 264
    const-wide/16 v3, 0x0

    .line 266
    cmp-long v5, v1, v3

    .line 268
    if-gez v5, :cond_f

    .line 270
    move-wide v1, v3

    .line 271
    :cond_f
    long-to-float v3, v1

    .line 272
    div-float v10, v3, v19

    .line 274
    move/from16 v3, p9

    .line 276
    :goto_c
    if-ge v3, v12, :cond_10

    .line 278
    invoke-interface {v11, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 281
    move-result-object v4

    .line 282
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 284
    invoke-static {v4}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 287
    move-result-object v4

    .line 288
    invoke-static {v4}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 291
    move-result v4

    .line 292
    mul-float/2addr v4, v10

    .line 293
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 296
    move-result v4

    .line 297
    int-to-long v4, v4

    .line 298
    sub-long/2addr v1, v4

    .line 299
    add-int/lit8 v3, v3, 0x1

    .line 301
    goto :goto_c

    .line 302
    :cond_10
    move/from16 v3, p9

    .line 304
    const/4 v13, 0x0

    .line 305
    :goto_d
    if-ge v3, v12, :cond_19

    .line 307
    aget-object v4, p8, v3

    .line 309
    if-nez v4, :cond_18

    .line 311
    invoke-interface {v11, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 314
    move-result-object v4

    .line 315
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 317
    invoke-static {v4}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 320
    move-result-object v5

    .line 321
    invoke-static {v5}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 324
    move-result v17

    .line 325
    if-ne v9, v7, :cond_12

    .line 327
    :cond_11
    const/4 v7, 0x0

    .line 328
    goto :goto_e

    .line 329
    :cond_12
    if-eqz v5, :cond_11

    .line 331
    invoke-virtual {v5}, Landroidx/compose/foundation/layout/b9;->i()Landroidx/compose/foundation/layout/e4;

    .line 334
    move-result-object v19

    .line 335
    if-eqz v19, :cond_11

    .line 337
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/layout/e4;->d()F

    .line 340
    move-result v19

    .line 341
    int-to-float v7, v9

    .line 342
    mul-float v19, v19, v7

    .line 344
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->round(F)I

    .line 347
    move-result v7

    .line 348
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 351
    move-result-object v7

    .line 352
    :goto_e
    cmpl-float v19, v17, v16

    .line 354
    if-lez v19, :cond_13

    .line 356
    goto :goto_f

    .line 357
    :cond_13
    const-string v19, "All weights <= 0 should have placeables"

    .line 359
    invoke-static/range {v19 .. v19}, Lw/a;->g(Ljava/lang/String;)V

    .line 362
    :goto_f
    invoke-static {v1, v2}, Ljava/lang/Long;->signum(J)I

    .line 365
    move-result v0

    .line 366
    move-wide/from16 v26, v1

    .line 368
    int-to-long v1, v0

    .line 369
    sub-long v26, v26, v1

    .line 371
    mul-float v17, v17, v10

    .line 373
    invoke-static/range {v17 .. v17}, Ljava/lang/Math;->round(F)I

    .line 376
    move-result v1

    .line 377
    add-int/2addr v1, v0

    .line 378
    const/4 v0, 0x0

    .line 379
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 382
    move-result v1

    .line 383
    invoke-static {v5}, Landroidx/compose/foundation/layout/y8;->b(Landroidx/compose/foundation/layout/b9;)Z

    .line 386
    move-result v2

    .line 387
    if-eqz v2, :cond_14

    .line 389
    const v2, 0x7fffffff

    .line 392
    if-eq v1, v2, :cond_15

    .line 394
    move v5, v3

    .line 395
    move v3, v1

    .line 396
    goto :goto_10

    .line 397
    :cond_14
    const v2, 0x7fffffff

    .line 400
    :cond_15
    move v5, v3

    .line 401
    move v3, v1

    .line 402
    move v1, v0

    .line 403
    :goto_10
    if-eqz v7, :cond_16

    .line 405
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 408
    move-result v17

    .line 409
    move/from16 v21, v2

    .line 411
    move/from16 v2, v17

    .line 413
    goto :goto_11

    .line 414
    :cond_16
    move/from16 v21, v2

    .line 416
    move v2, v0

    .line 417
    :goto_11
    if-eqz v7, :cond_17

    .line 419
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 422
    move-result v7

    .line 423
    :goto_12
    move/from16 v17, v5

    .line 425
    goto :goto_13

    .line 426
    :cond_17
    move v7, v9

    .line 427
    goto :goto_12

    .line 428
    :goto_13
    const/4 v5, 0x1

    .line 429
    move/from16 v22, v7

    .line 431
    move-object v7, v4

    .line 432
    move/from16 v4, v22

    .line 434
    move/from16 v22, v0

    .line 436
    move-object/from16 v0, p0

    .line 438
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/layout/z8;->f(IIIIZ)J

    .line 441
    move-result-wide v1

    .line 442
    invoke-interface {v7, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 445
    move-result-object v1

    .line 446
    invoke-interface {v0, v1}, Landroidx/compose/foundation/layout/z8;->k(Landroidx/compose/ui/layout/t2;)I

    .line 449
    move-result v2

    .line 450
    invoke-interface {v0, v1}, Landroidx/compose/foundation/layout/z8;->h(Landroidx/compose/ui/layout/t2;)I

    .line 453
    move-result v3

    .line 454
    sub-int v4, v17, p9

    .line 456
    aput v2, v23, v4

    .line 458
    add-int/2addr v13, v2

    .line 459
    invoke-static {v14, v3}, Ljava/lang/Math;->max(II)I

    .line 462
    move-result v2

    .line 463
    aput-object v1, p8, v17

    .line 465
    move v14, v2

    .line 466
    move-wide/from16 v1, v26

    .line 468
    goto :goto_14

    .line 469
    :cond_18
    move-wide/from16 v26, v1

    .line 471
    move/from16 v17, v3

    .line 473
    move/from16 v21, v7

    .line 475
    const/16 v22, 0x0

    .line 477
    :goto_14
    add-int/lit8 v3, v17, 0x1

    .line 479
    move/from16 v7, v21

    .line 481
    goto/16 :goto_d

    .line 483
    :cond_19
    const/16 v22, 0x0

    .line 485
    int-to-long v1, v13

    .line 486
    add-long v1, v1, v24

    .line 488
    long-to-int v1, v1

    .line 489
    sub-int v2, v8, v18

    .line 491
    if-gez v1, :cond_1a

    .line 493
    move/from16 v1, v22

    .line 495
    :cond_1a
    if-le v1, v2, :cond_c

    .line 497
    move v1, v2

    .line 498
    goto/16 :goto_a

    .line 500
    :goto_15
    if-eqz v6, :cond_20

    .line 502
    move/from16 v5, p9

    .line 504
    move/from16 v2, v22

    .line 506
    move v3, v2

    .line 507
    :goto_16
    if-ge v5, v12, :cond_1f

    .line 509
    aget-object v6, p8, v5

    .line 511
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 514
    invoke-static {v6}, Landroidx/compose/foundation/layout/y8;->d(Landroidx/compose/ui/layout/t2;)Landroidx/compose/foundation/layout/b9;

    .line 517
    move-result-object v7

    .line 518
    invoke-static {v7}, Landroidx/compose/foundation/layout/y8;->a(Landroidx/compose/foundation/layout/b9;)Landroidx/compose/foundation/layout/a2;

    .line 521
    move-result-object v7

    .line 522
    if-eqz v7, :cond_1b

    .line 524
    invoke-virtual {v7, v6}, Landroidx/compose/foundation/layout/a2;->b(Landroidx/compose/ui/layout/t2;)Ljava/lang/Integer;

    .line 527
    move-result-object v7

    .line 528
    goto :goto_17

    .line 529
    :cond_1b
    const/4 v7, 0x0

    .line 530
    :goto_17
    if-eqz v7, :cond_1e

    .line 532
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 535
    move-result v8

    .line 536
    invoke-interface {v0, v6}, Landroidx/compose/foundation/layout/z8;->h(Landroidx/compose/ui/layout/t2;)I

    .line 539
    move-result v6

    .line 540
    const/high16 v9, -0x80000000

    .line 542
    if-eq v8, v9, :cond_1c

    .line 544
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 547
    move-result v7

    .line 548
    goto :goto_18

    .line 549
    :cond_1c
    move/from16 v7, v22

    .line 551
    :goto_18
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    .line 554
    move-result v2

    .line 555
    if-eq v8, v9, :cond_1d

    .line 557
    goto :goto_19

    .line 558
    :cond_1d
    move v8, v6

    .line 559
    :goto_19
    sub-int/2addr v6, v8

    .line 560
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 563
    move-result v3

    .line 564
    :cond_1e
    add-int/lit8 v5, v5, 0x1

    .line 566
    goto :goto_16

    .line 567
    :cond_1f
    move/from16 v28, v3

    .line 569
    move v3, v2

    .line 570
    move/from16 v2, v28

    .line 572
    goto :goto_1a

    .line 573
    :cond_20
    move/from16 v2, v22

    .line 575
    move v3, v2

    .line 576
    :goto_1a
    add-int v1, v18, v1

    .line 578
    if-gez v1, :cond_21

    .line 580
    move/from16 v1, v22

    .line 582
    :cond_21
    move/from16 v5, p1

    .line 584
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 587
    move-result v5

    .line 588
    add-int/2addr v2, v3

    .line 589
    move/from16 v1, p2

    .line 591
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 594
    move-result v1

    .line 595
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 598
    move-result v6

    .line 599
    new-array v4, v15, [I

    .line 601
    move-object/from16 v2, p6

    .line 603
    move-object/from16 v1, v23

    .line 605
    invoke-interface {v0, v5, v1, v4, v2}, Landroidx/compose/foundation/layout/z8;->g(I[I[ILandroidx/compose/ui/layout/h1;)V

    .line 608
    move-object/from16 v1, p8

    .line 610
    move/from16 v9, p9

    .line 612
    move-object/from16 v7, p11

    .line 614
    move/from16 v8, p12

    .line 616
    move v10, v12

    .line 617
    invoke-interface/range {v0 .. v10}, Landroidx/compose/foundation/layout/z8;->j([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;

    .line 620
    move-result-object v0

    .line 621
    return-object v0
.end method

.method public static synthetic b(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[IIILjava/lang/Object;)Landroidx/compose/ui/layout/g1;
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    and-int/lit16 v1, v0, 0x400

    .line 5
    if-eqz v1, :cond_0

    .line 7
    const/4 v1, 0x0

    .line 8
    move-object v13, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object/from16 v13, p11

    .line 12
    :goto_0
    and-int/lit16 v0, v0, 0x800

    .line 14
    if-eqz v0, :cond_1

    .line 16
    const/4 v0, 0x0

    .line 17
    move v14, v0

    .line 18
    :goto_1
    move-object v2, p0

    .line 19
    move/from16 v3, p1

    .line 21
    move/from16 v4, p2

    .line 23
    move/from16 v5, p3

    .line 25
    move/from16 v6, p4

    .line 27
    move/from16 v7, p5

    .line 29
    move-object/from16 v8, p6

    .line 31
    move-object/from16 v9, p7

    .line 33
    move-object/from16 v10, p8

    .line 35
    move/from16 v11, p9

    .line 37
    move/from16 v12, p10

    .line 39
    goto :goto_2

    .line 40
    :cond_1
    move/from16 v14, p12

    .line 42
    goto :goto_1

    .line 43
    :goto_2
    invoke-static/range {v2 .. v14}, Landroidx/compose/foundation/layout/a9;->a(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[II)Landroidx/compose/ui/layout/g1;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method
