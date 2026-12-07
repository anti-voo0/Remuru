.class final Landroidx/compose/material3/i00$r;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i00;->R(Landroidx/compose/ui/g0;Landroidx/compose/material3/s00;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n563#2,2:3224\n34#2,6:3226\n565#2:3232\n563#2,2:3233\n34#2,6:3235\n565#2:3241\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n*L\n809#1:3224,2\n809#1:3226,6\n809#1:3232\n811#1:3233,2\n811#1:3235,6\n811#1:3241\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n563#2,2:3224\n34#2,6:3226\n565#2:3232\n563#2,2:3233\n34#2,6:3235\n565#2:3241\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n*L\n809#1:3224,2\n809#1:3226,6\n809#1:3232\n811#1:3233,2\n811#1:3235,6\n811#1:3241\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/s00;


# direct methods
.method constructor <init>(Landroidx/compose/material3/s00;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/i00$r;->g(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v0, p6

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    move-object p0, v0

    .line 12
    iget p1, p5, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 14
    const/4 p5, 0x4

    .line 15
    const/4 p6, 0x0

    .line 16
    move p2, p4

    .line 17
    const/4 p4, 0x0

    .line 18
    move-object v7, p3

    .line 19
    move p3, p1

    .line 20
    move-object p1, v7

    .line 21
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object v2, v1

    .line 6
    check-cast v2, Ljava/util/Collection;

    .line 8
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const-string v5, "Collection contains no element matching the predicate."

    .line 16
    if-ge v4, v2, :cond_b

    .line 18
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 24
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 27
    move-result-object v7

    .line 28
    sget-object v8, Landroidx/compose/material3/ky;->THUMB:Landroidx/compose/material3/ky;

    .line 30
    if-ne v7, v8, :cond_a

    .line 32
    move-wide/from16 v9, p3

    .line 34
    invoke-interface {v6, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 37
    move-result-object v2

    .line 38
    move-object v4, v1

    .line 39
    check-cast v4, Ljava/util/Collection;

    .line 41
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 44
    move-result v4

    .line 45
    move v6, v3

    .line 46
    :goto_1
    if-ge v6, v4, :cond_9

    .line 48
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v7

    .line 52
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 54
    invoke-static {v7}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 57
    move-result-object v8

    .line 58
    sget-object v11, Landroidx/compose/material3/ky;->TRACK:Landroidx/compose/material3/ky;

    .line 60
    if-ne v8, v11, :cond_8

    .line 62
    iget-object v1, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 64
    invoke-virtual {v1}, Landroidx/compose/material3/s00;->n()Landroidx/compose/foundation/gestures/u3;

    .line 67
    move-result-object v1

    .line 68
    sget-object v4, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 70
    if-ne v1, v4, :cond_0

    .line 72
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 75
    move-result v1

    .line 76
    neg-int v12, v1

    .line 77
    const/4 v14, 0x0

    .line 78
    const/4 v11, 0x0

    .line 79
    const/4 v13, 0x1

    .line 80
    invoke-static/range {v9 .. v14}, Landroidx/compose/ui/unit/d;->r(JIIILjava/lang/Object;)J

    .line 83
    move-result-wide v15

    .line 84
    const/16 v19, 0x0

    .line 86
    const/16 v20, 0x0

    .line 88
    const/16 v17, 0x0

    .line 90
    const/16 v18, 0x0

    .line 92
    const/16 v21, 0xe

    .line 94
    const/16 v22, 0x0

    .line 96
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 99
    move-result-wide v5

    .line 100
    invoke-interface {v7, v5, v6}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 103
    move-result-object v1

    .line 104
    :goto_2
    move-object v8, v1

    .line 105
    goto :goto_3

    .line 106
    :cond_0
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 109
    move-result v1

    .line 110
    neg-int v11, v1

    .line 111
    const/4 v14, 0x0

    .line 112
    const/4 v12, 0x0

    .line 113
    const/4 v13, 0x2

    .line 114
    move-wide/from16 v9, p3

    .line 116
    invoke-static/range {v9 .. v14}, Landroidx/compose/ui/unit/d;->r(JIIILjava/lang/Object;)J

    .line 119
    move-result-wide v15

    .line 120
    const/16 v19, 0x0

    .line 122
    const/16 v20, 0x0

    .line 124
    const/16 v17, 0x0

    .line 126
    const/16 v18, 0x0

    .line 128
    const/16 v21, 0xb

    .line 130
    const/16 v22, 0x0

    .line 132
    invoke-static/range {v15 .. v22}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 135
    move-result-wide v5

    .line 136
    invoke-interface {v7, v5, v6}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 139
    move-result-object v1

    .line 140
    goto :goto_2

    .line 141
    :goto_3
    new-instance v13, Lkotlin/jvm/internal/Ref$IntRef;

    .line 143
    invoke-direct {v13}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 146
    iget-object v1, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 148
    invoke-virtual {v1}, Landroidx/compose/material3/s00;->j()F

    .line 151
    move-result v1

    .line 152
    iget-object v5, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 154
    invoke-virtual {v5}, Landroidx/compose/material3/s00;->u()[F

    .line 157
    move-result-object v5

    .line 158
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->zc([F)Ljava/lang/Float;

    .line 161
    move-result-object v5

    .line 162
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->b(FLjava/lang/Float;)Z

    .line 165
    move-result v5

    .line 166
    if-nez v5, :cond_2

    .line 168
    iget-object v5, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 170
    invoke-virtual {v5}, Landroidx/compose/material3/s00;->u()[F

    .line 173
    move-result-object v5

    .line 174
    invoke-static {v5}, Lkotlin/collections/ArraysKt;->pi([F)Ljava/lang/Float;

    .line 177
    move-result-object v5

    .line 178
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->b(FLjava/lang/Float;)Z

    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_1

    .line 184
    goto :goto_4

    .line 185
    :cond_1
    move v5, v3

    .line 186
    goto :goto_5

    .line 187
    :cond_2
    :goto_4
    const/4 v5, 0x1

    .line 188
    :goto_5
    invoke-static {}, Landroidx/compose/material3/i00;->m0()Landroidx/compose/ui/layout/t3;

    .line 191
    move-result-object v6

    .line 192
    invoke-interface {v8, v6}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 195
    move-result v6

    .line 196
    const/high16 v7, -0x80000000

    .line 198
    if-eq v6, v7, :cond_3

    .line 200
    move v3, v6

    .line 201
    :cond_3
    iget-object v6, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 203
    invoke-virtual {v6}, Landroidx/compose/material3/s00;->n()Landroidx/compose/foundation/gestures/u3;

    .line 206
    move-result-object v6

    .line 207
    const/4 v7, 0x2

    .line 208
    if-ne v6, v4, :cond_6

    .line 210
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 213
    move-result v4

    .line 214
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 217
    move-result v6

    .line 218
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 221
    move-result v4

    .line 222
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 225
    move-result v6

    .line 226
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 229
    move-result v9

    .line 230
    add-int/2addr v9, v6

    .line 231
    invoke-static {v8, v4, v7}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 234
    move-result v6

    .line 235
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 238
    move-result v10

    .line 239
    div-int/2addr v10, v7

    .line 240
    invoke-static {v2, v4, v7}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 243
    move-result v7

    .line 244
    iget-object v11, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 246
    invoke-virtual {v11}, Landroidx/compose/material3/s00;->r()I

    .line 249
    move-result v11

    .line 250
    if-lez v11, :cond_4

    .line 252
    if-nez v5, :cond_4

    .line 254
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 257
    move-result v5

    .line 258
    mul-int/lit8 v11, v3, 0x2

    .line 260
    sub-int/2addr v5, v11

    .line 261
    int-to-float v5, v5

    .line 262
    mul-float/2addr v5, v1

    .line 263
    invoke-static {v5}, Lkotlin/math/MathKt;->L0(F)I

    .line 266
    move-result v1

    .line 267
    add-int/2addr v1, v3

    .line 268
    goto :goto_6

    .line 269
    :cond_4
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 272
    move-result v3

    .line 273
    int-to-float v3, v3

    .line 274
    mul-float/2addr v3, v1

    .line 275
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 278
    move-result v1

    .line 279
    :goto_6
    iput v1, v13, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 281
    iget-object v1, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 283
    invoke-virtual {v1}, Landroidx/compose/material3/s00;->q()Z

    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_5

    .line 289
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 292
    move-result v1

    .line 293
    iget v3, v13, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 295
    sub-int/2addr v1, v3

    .line 296
    iput v1, v13, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 298
    :cond_5
    move v12, v7

    .line 299
    :goto_7
    move v15, v4

    .line 300
    move v1, v9

    .line 301
    move v9, v6

    .line 302
    goto :goto_9

    .line 303
    :cond_6
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 306
    move-result v4

    .line 307
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 310
    move-result v6

    .line 311
    add-int/2addr v4, v6

    .line 312
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 315
    move-result v6

    .line 316
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 319
    move-result v9

    .line 320
    invoke-static {v6, v9}, Ljava/lang/Math;->max(II)I

    .line 323
    move-result v9

    .line 324
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 327
    move-result v6

    .line 328
    div-int/2addr v6, v7

    .line 329
    invoke-static {v8, v9, v7}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 332
    move-result v10

    .line 333
    iget-object v11, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 335
    invoke-virtual {v11}, Landroidx/compose/material3/s00;->r()I

    .line 338
    move-result v11

    .line 339
    if-lez v11, :cond_7

    .line 341
    if-nez v5, :cond_7

    .line 343
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 346
    move-result v5

    .line 347
    mul-int/lit8 v11, v3, 0x2

    .line 349
    sub-int/2addr v5, v11

    .line 350
    int-to-float v5, v5

    .line 351
    mul-float/2addr v5, v1

    .line 352
    invoke-static {v5}, Lkotlin/math/MathKt;->L0(F)I

    .line 355
    move-result v1

    .line 356
    add-int/2addr v1, v3

    .line 357
    goto :goto_8

    .line 358
    :cond_7
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 361
    move-result v3

    .line 362
    int-to-float v3, v3

    .line 363
    mul-float/2addr v3, v1

    .line 364
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 367
    move-result v1

    .line 368
    :goto_8
    invoke-static {v2, v9, v7}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 371
    move-result v3

    .line 372
    iput v3, v13, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 374
    move v12, v1

    .line 375
    goto :goto_7

    .line 376
    :goto_9
    iget-object v3, v0, Landroidx/compose/material3/i00$r;->a:Landroidx/compose/material3/s00;

    .line 378
    invoke-virtual {v3, v15, v1}, Landroidx/compose/material3/s00;->V(II)V

    .line 381
    new-instance v18, Landroidx/compose/material3/k00;

    .line 383
    move-object v11, v2

    .line 384
    move-object/from16 v7, v18

    .line 386
    invoke-direct/range {v7 .. v13}, Landroidx/compose/material3/k00;-><init>(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;)V

    .line 389
    const/16 v20, 0x0

    .line 391
    const/16 v17, 0x0

    .line 393
    const/16 v19, 0x4

    .line 395
    move-object/from16 v14, p1

    .line 397
    move/from16 v16, v1

    .line 399
    invoke-static/range {v14 .. v20}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 402
    move-result-object v1

    .line 403
    return-object v1

    .line 404
    :cond_8
    move-object v11, v2

    .line 405
    add-int/lit8 v6, v6, 0x1

    .line 407
    move-wide/from16 v9, p3

    .line 409
    goto/16 :goto_1

    .line 411
    :cond_9
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 414
    move-result-object v1

    .line 415
    throw v1

    .line 416
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 418
    goto/16 :goto_0

    .line 420
    :cond_b
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 423
    move-result-object v1

    .line 424
    throw v1
.end method
