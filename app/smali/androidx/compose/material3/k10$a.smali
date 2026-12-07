.class final Landroidx/compose/material3/k10$a;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k10;->g(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JJLandroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n117#2,2:446\n34#2,6:448\n119#2:454\n117#2,2:455\n34#2,6:457\n119#2:463\n563#2,2:464\n34#2,6:466\n565#2:472\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n*L\n337#1:446,2\n337#1:448,6\n337#1:454\n339#1:455,2\n339#1:457,6\n339#1:463\n350#1:464,2\n350#1:466,6\n350#1:472\n*E\n"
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
        "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n117#2,2:446\n34#2,6:448\n119#2:454\n117#2,2:455\n34#2,6:457\n119#2:463\n563#2,2:464\n34#2,6:466\n565#2:472\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material3/SnackbarKt$OneRowSnackbar$2$1\n*L\n337#1:446,2\n337#1:448,6\n337#1:454\n339#1:455,2\n339#1:457,6\n339#1:463\n350#1:464,2\n350#1:466,6\n350#1:472\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k10$a;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/k10$a;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/k10$a;->c:Ljava/lang/String;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/k10$a;->g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    move-object v1, p0

    .line 6
    move v3, p1

    .line 7
    move-object/from16 v0, p8

    .line 9
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 12
    if-eqz p2, :cond_0

    .line 14
    const/4 v12, 0x4

    .line 15
    const/4 v13, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    move-object/from16 v8, p2

    .line 19
    move/from16 v9, p3

    .line 21
    move/from16 v10, p4

    .line 23
    move-object/from16 v7, p8

    .line 25
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 28
    :cond_0
    if-eqz p5, :cond_1

    .line 30
    const/4 v12, 0x4

    .line 31
    const/4 v13, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    move-object/from16 v8, p5

    .line 35
    move/from16 v9, p6

    .line 37
    move/from16 v10, p7

    .line 39
    move-object/from16 v7, p8

    .line 41
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 44
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 21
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
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-wide/from16 v3, p3

    .line 9
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 12
    move-result v5

    .line 13
    invoke-static {}, Landroidx/compose/material3/k10;->o()F

    .line 16
    move-result v6

    .line 17
    invoke-interface {v1, v6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 20
    move-result v6

    .line 21
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 24
    move-result v10

    .line 25
    iget-object v5, v0, Landroidx/compose/material3/k10$a;->a:Ljava/lang/String;

    .line 27
    move-object v6, v2

    .line 28
    check-cast v6, Ljava/util/Collection;

    .line 30
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 33
    move-result v7

    .line 34
    const/4 v8, 0x0

    .line 35
    :goto_0
    const/4 v9, 0x0

    .line 36
    if-ge v8, v7, :cond_1

    .line 38
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v12

    .line 42
    move-object v13, v12

    .line 43
    check-cast v13, Landroidx/compose/ui/layout/e1;

    .line 45
    invoke-static {v13}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 48
    move-result-object v13

    .line 49
    invoke-static {v13, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v13

    .line 53
    if-eqz v13, :cond_0

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    add-int/lit8 v8, v8, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move-object v12, v9

    .line 60
    :goto_1
    check-cast v12, Landroidx/compose/ui/layout/e1;

    .line 62
    if-eqz v12, :cond_2

    .line 64
    invoke-interface {v12, v3, v4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 67
    move-result-object v5

    .line 68
    move-object v12, v5

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    move-object v12, v9

    .line 71
    :goto_2
    iget-object v5, v0, Landroidx/compose/material3/k10$a;->b:Ljava/lang/String;

    .line 73
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 76
    move-result v7

    .line 77
    const/4 v8, 0x0

    .line 78
    :goto_3
    if-ge v8, v7, :cond_4

    .line 80
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    move-result-object v13

    .line 84
    move-object v14, v13

    .line 85
    check-cast v14, Landroidx/compose/ui/layout/e1;

    .line 87
    invoke-static {v14}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 90
    move-result-object v14

    .line 91
    invoke-static {v14, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    move-result v14

    .line 95
    if-eqz v14, :cond_3

    .line 97
    goto :goto_4

    .line 98
    :cond_3
    add-int/lit8 v8, v8, 0x1

    .line 100
    goto :goto_3

    .line 101
    :cond_4
    move-object v13, v9

    .line 102
    :goto_4
    check-cast v13, Landroidx/compose/ui/layout/e1;

    .line 104
    if-eqz v13, :cond_5

    .line 106
    invoke-interface {v13, v3, v4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 109
    move-result-object v9

    .line 110
    :cond_5
    move-object v15, v9

    .line 111
    if-eqz v12, :cond_6

    .line 113
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 116
    move-result v5

    .line 117
    move v13, v5

    .line 118
    goto :goto_5

    .line 119
    :cond_6
    const/4 v13, 0x0

    .line 120
    :goto_5
    if-eqz v12, :cond_7

    .line 122
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 125
    move-result v5

    .line 126
    move v14, v5

    .line 127
    goto :goto_6

    .line 128
    :cond_7
    const/4 v14, 0x0

    .line 129
    :goto_6
    if-eqz v15, :cond_8

    .line 131
    invoke-virtual {v15}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 134
    move-result v5

    .line 135
    move/from16 v16, v5

    .line 137
    goto :goto_7

    .line 138
    :cond_8
    const/16 v16, 0x0

    .line 140
    :goto_7
    if-eqz v15, :cond_9

    .line 142
    invoke-virtual {v15}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 145
    move-result v5

    .line 146
    goto :goto_8

    .line 147
    :cond_9
    const/4 v5, 0x0

    .line 148
    :goto_8
    if-nez v16, :cond_a

    .line 150
    invoke-static {}, Landroidx/compose/material3/k10;->q()F

    .line 153
    move-result v7

    .line 154
    invoke-interface {v1, v7}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 157
    move-result v7

    .line 158
    goto :goto_9

    .line 159
    :cond_a
    const/4 v7, 0x0

    .line 160
    :goto_9
    sub-int v8, v10, v13

    .line 162
    sub-int v8, v8, v16

    .line 164
    sub-int/2addr v8, v7

    .line 165
    invoke-static {v3, v4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 168
    move-result v7

    .line 169
    if-ge v8, v7, :cond_b

    .line 171
    move v8, v7

    .line 172
    :cond_b
    iget-object v7, v0, Landroidx/compose/material3/k10$a;->c:Ljava/lang/String;

    .line 174
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 177
    move-result v6

    .line 178
    const/4 v9, 0x0

    .line 179
    :goto_a
    if-ge v9, v6, :cond_13

    .line 181
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 184
    move-result-object v17

    .line 185
    move-object/from16 v11, v17

    .line 187
    check-cast v11, Landroidx/compose/ui/layout/e1;

    .line 189
    invoke-static {v11}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 192
    move-result-object v0

    .line 193
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_12

    .line 199
    const/4 v6, 0x0

    .line 200
    const/4 v7, 0x0

    .line 201
    const/4 v4, 0x0

    .line 202
    move v0, v5

    .line 203
    move v5, v8

    .line 204
    const/16 v8, 0x9

    .line 206
    const/4 v9, 0x0

    .line 207
    move-wide/from16 v2, p3

    .line 209
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 212
    move-result-wide v2

    .line 213
    invoke-interface {v11, v2, v3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 216
    move-result-object v2

    .line 217
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 220
    move-result-object v3

    .line 221
    invoke-interface {v2, v3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 224
    move-result v3

    .line 225
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 228
    move-result-object v4

    .line 229
    invoke-interface {v2, v4}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 232
    move-result v4

    .line 233
    const/4 v5, 0x1

    .line 234
    const/high16 v6, -0x80000000

    .line 236
    if-eq v3, v6, :cond_c

    .line 238
    if-eq v4, v6, :cond_c

    .line 240
    move v7, v5

    .line 241
    goto :goto_b

    .line 242
    :cond_c
    const/4 v7, 0x0

    .line 243
    :goto_b
    if-eq v3, v4, :cond_e

    .line 245
    if-nez v7, :cond_d

    .line 247
    goto :goto_c

    .line 248
    :cond_d
    const/4 v5, 0x0

    .line 249
    :cond_e
    :goto_c
    sub-int v16, v10, v16

    .line 251
    sub-int v19, v16, v13

    .line 253
    const/4 v4, 0x2

    .line 254
    if-eqz v5, :cond_10

    .line 256
    sget-object v5, Lc0/o2;->a:Lc0/o2;

    .line 258
    invoke-virtual {v5}, Lc0/o2;->n()F

    .line 261
    move-result v5

    .line 262
    invoke-interface {v1, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 265
    move-result v5

    .line 266
    invoke-static {v14, v0}, Ljava/lang/Math;->max(II)I

    .line 269
    move-result v0

    .line 270
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 273
    move-result v0

    .line 274
    invoke-static {v2, v0, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 277
    move-result v5

    .line 278
    if-eqz v12, :cond_f

    .line 280
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 283
    move-result-object v7

    .line 284
    invoke-interface {v12, v7}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 287
    move-result v7

    .line 288
    if-eq v7, v6, :cond_f

    .line 290
    add-int/2addr v3, v5

    .line 291
    sub-int/2addr v3, v7

    .line 292
    goto :goto_d

    .line 293
    :cond_f
    const/4 v3, 0x0

    .line 294
    :goto_d
    move/from16 v20, v3

    .line 296
    move v14, v5

    .line 297
    move v3, v0

    .line 298
    goto :goto_e

    .line 299
    :cond_10
    invoke-static {}, Landroidx/compose/material3/k10;->p()F

    .line 302
    move-result v0

    .line 303
    invoke-interface {v1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 306
    move-result v0

    .line 307
    sub-int v5, v0, v3

    .line 309
    sget-object v0, Lc0/o2;->a:Lc0/o2;

    .line 311
    invoke-virtual {v0}, Lc0/o2;->q()F

    .line 314
    move-result v0

    .line 315
    invoke-interface {v1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 318
    move-result v0

    .line 319
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 322
    move-result v3

    .line 323
    add-int/2addr v3, v5

    .line 324
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 327
    move-result v0

    .line 328
    if-eqz v12, :cond_f

    .line 330
    invoke-static {v12, v0, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 333
    move-result v3

    .line 334
    goto :goto_d

    .line 335
    :goto_e
    if-eqz v15, :cond_11

    .line 337
    invoke-static {v15, v3, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 340
    move-result v11

    .line 341
    move/from16 v17, v11

    .line 343
    goto :goto_f

    .line 344
    :cond_11
    const/16 v17, 0x0

    .line 346
    :goto_f
    new-instance v5, Landroidx/compose/material3/j10;

    .line 348
    move-object v13, v2

    .line 349
    move-object/from16 v18, v12

    .line 351
    move-object v12, v5

    .line 352
    invoke-direct/range {v12 .. v20}, Landroidx/compose/material3/j10;-><init>(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;II)V

    .line 355
    const/4 v7, 0x0

    .line 356
    const/4 v4, 0x0

    .line 357
    const/4 v6, 0x4

    .line 358
    move v2, v10

    .line 359
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 362
    move-result-object v0

    .line 363
    return-object v0

    .line 364
    :cond_12
    move v0, v5

    .line 365
    move v1, v10

    .line 366
    move-object v5, v12

    .line 367
    add-int/lit8 v9, v9, 0x1

    .line 369
    move-wide/from16 v3, p3

    .line 371
    move-object/from16 v1, p1

    .line 373
    move v5, v0

    .line 374
    move-object/from16 v0, p0

    .line 376
    goto/16 :goto_a

    .line 378
    :cond_13
    const-string v0, "Collection contains no element matching the predicate."

    .line 380
    invoke-static {v0}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 383
    move-result-object v0

    .line 384
    throw v0
.end method
