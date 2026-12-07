.class final Landroidx/compose/material3/nv$e$b;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/m1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv$e;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n150#2,3:2759\n34#2,6:2762\n153#2:2768\n320#2,8:2769\n320#2,8:2777\n150#2,3:2785\n34#2,6:2788\n153#2:2794\n320#2,8:2795\n320#2,8:2803\n34#2,6:2811\n34#2,6:2817\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n*L\n2365#1:2759,3\n2365#1:2762,6\n2365#1:2768\n2366#1:2769,8\n2367#1:2777,8\n2373#1:2785,3\n2373#1:2788,6\n2373#1:2794\n2375#1:2795,8\n2376#1:2803,8\n2379#1:2811,6\n2380#1:2817,6\n*E\n"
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
        "SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n150#2,3:2759\n34#2,6:2762\n153#2:2768\n320#2,8:2769\n320#2,8:2777\n150#2,3:2785\n34#2,6:2788\n153#2:2794\n320#2,8:2795\n320#2,8:2803\n34#2,6:2811\n34#2,6:2817\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n*L\n2365#1:2759,3\n2365#1:2762,6\n2365#1:2768\n2366#1:2769,8\n2367#1:2777,8\n2373#1:2785,3\n2373#1:2788,6\n2373#1:2794\n2375#1:2795,8\n2376#1:2803,8\n2379#1:2811,6\n2380#1:2817,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/xv;

.field final synthetic b:F

.field final synthetic c:F


# direct methods
.method constructor <init>(Landroidx/compose/material3/xv;FF)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/nv$e$b;->a:Landroidx/compose/material3/xv;

    .line 3
    iput p2, p0, Landroidx/compose/material3/nv$e$b;->b:F

    .line 5
    iput p3, p0, Landroidx/compose/material3/nv$e$b;->c:F

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static synthetic f(Ljava/util/List;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/nv$e$b;->g(Ljava/util/List;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/util/List;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object v2, v0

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
    if-ge v4, v2, :cond_0

    .line 16
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v5

    .line 20
    move-object v7, v5

    .line 21
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 23
    const/4 v11, 0x4

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v10, 0x0

    .line 28
    move-object/from16 v6, p3

    .line 30
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 33
    add-int/lit8 v4, v4, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    check-cast v0, Ljava/util/Collection;

    .line 39
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 42
    move-result v0

    .line 43
    :goto_1
    if-ge v3, v0, :cond_1

    .line 45
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    move-object v14, v2

    .line 50
    check-cast v14, Landroidx/compose/ui/layout/t2;

    .line 52
    const/16 v18, 0x4

    .line 54
    const/16 v19, 0x0

    .line 56
    const/4 v15, 0x0

    .line 57
    const/16 v17, 0x0

    .line 59
    move/from16 v16, p2

    .line 61
    move-object/from16 v13, p3

    .line 63
    invoke-static/range {v13 .. v19}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 66
    add-int/lit8 v3, v3, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object v0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;>;J)",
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
    const/4 v3, 0x0

    .line 8
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v4

    .line 12
    check-cast v4, Ljava/util/List;

    .line 14
    const/4 v5, 0x1

    .line 15
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljava/util/List;

    .line 21
    iget-object v6, v0, Landroidx/compose/material3/nv$e$b;->a:Landroidx/compose/material3/xv;

    .line 23
    invoke-static {v6}, Landroidx/compose/material3/nv;->C0(Landroidx/compose/material3/xv;)Landroidx/compose/ui/unit/t;

    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v6}, Landroidx/compose/ui/unit/t;->r()I

    .line 30
    move-result v6

    .line 31
    iget v7, v0, Landroidx/compose/material3/nv$e$b;->b:F

    .line 33
    invoke-interface {v1, v7}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 36
    move-result v7

    .line 37
    iget-object v8, v0, Landroidx/compose/material3/nv$e$b;->a:Landroidx/compose/material3/xv;

    .line 39
    invoke-virtual {v8}, Landroidx/compose/material3/xv;->g()F

    .line 42
    move-result v8

    .line 43
    invoke-static {v6, v7, v8}, Landroidx/compose/ui/util/f;->s(IIF)I

    .line 46
    move-result v12

    .line 47
    iget v6, v0, Landroidx/compose/material3/nv$e$b;->c:F

    .line 49
    invoke-interface {v1, v6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 52
    move-result v6

    .line 53
    if-le v6, v12, :cond_0

    .line 55
    move v11, v12

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move v11, v6

    .line 58
    :goto_0
    const/4 v9, 0x0

    .line 59
    const/4 v10, 0x0

    .line 60
    const/4 v13, 0x3

    .line 61
    const/4 v14, 0x0

    .line 62
    invoke-static/range {v9 .. v14}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 65
    move-result-wide v6

    .line 66
    move-wide/from16 v8, p3

    .line 68
    invoke-static {v8, v9, v6, v7}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 71
    move-result-wide v8

    .line 72
    const/4 v12, 0x0

    .line 73
    const/4 v13, 0x0

    .line 74
    const/4 v11, 0x0

    .line 75
    const/16 v14, 0xa

    .line 77
    const/4 v15, 0x0

    .line 78
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 81
    move-result-wide v16

    .line 82
    new-instance v6, Ljava/util/ArrayList;

    .line 84
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 87
    move-result v7

    .line 88
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 91
    move-object v7, v4

    .line 92
    check-cast v7, Ljava/util/Collection;

    .line 94
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 97
    move-result v7

    .line 98
    move v10, v3

    .line 99
    :goto_1
    if-ge v10, v7, :cond_1

    .line 101
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 104
    move-result-object v11

    .line 105
    check-cast v11, Landroidx/compose/ui/layout/e1;

    .line 107
    const/16 v21, 0x1

    .line 109
    move-object/from16 v19, v6

    .line 111
    move/from16 v20, v10

    .line 113
    move-wide/from16 v17, v16

    .line 115
    move-object/from16 v16, v11

    .line 117
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 120
    move-result v10

    .line 121
    move-wide/from16 v16, v17

    .line 123
    goto :goto_1

    .line 124
    :cond_1
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 127
    move-result v4

    .line 128
    const/4 v7, 0x0

    .line 129
    if-eqz v4, :cond_2

    .line 131
    move-object v4, v7

    .line 132
    goto :goto_3

    .line 133
    :cond_2
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 139
    invoke-virtual {v4}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 142
    move-result v4

    .line 143
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    move-result-object v4

    .line 147
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 150
    move-result v10

    .line 151
    if-gt v5, v10, :cond_4

    .line 153
    move v11, v5

    .line 154
    :goto_2
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 157
    move-result-object v12

    .line 158
    check-cast v12, Landroidx/compose/ui/layout/t2;

    .line 160
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 163
    move-result v12

    .line 164
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 167
    move-result-object v12

    .line 168
    invoke-virtual {v12, v4}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 171
    move-result v13

    .line 172
    if-lez v13, :cond_3

    .line 174
    move-object v4, v12

    .line 175
    :cond_3
    if-eq v11, v10, :cond_4

    .line 177
    add-int/lit8 v11, v11, 0x1

    .line 179
    goto :goto_2

    .line 180
    :cond_4
    :goto_3
    if-eqz v4, :cond_5

    .line 182
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 185
    move-result v4

    .line 186
    goto :goto_4

    .line 187
    :cond_5
    move v4, v3

    .line 188
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 191
    move-result v10

    .line 192
    if-eqz v10, :cond_6

    .line 194
    move-object v10, v7

    .line 195
    goto :goto_6

    .line 196
    :cond_6
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 199
    move-result-object v10

    .line 200
    check-cast v10, Landroidx/compose/ui/layout/t2;

    .line 202
    invoke-virtual {v10}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 205
    move-result v10

    .line 206
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    move-result-object v10

    .line 210
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 213
    move-result v11

    .line 214
    if-gt v5, v11, :cond_8

    .line 216
    move v12, v5

    .line 217
    :goto_5
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    move-result-object v13

    .line 221
    check-cast v13, Landroidx/compose/ui/layout/t2;

    .line 223
    invoke-virtual {v13}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 226
    move-result v13

    .line 227
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    move-result-object v13

    .line 231
    invoke-virtual {v13, v10}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 234
    move-result v14

    .line 235
    if-lez v14, :cond_7

    .line 237
    move-object v10, v13

    .line 238
    :cond_7
    if-eq v12, v11, :cond_8

    .line 240
    add-int/lit8 v12, v12, 0x1

    .line 242
    goto :goto_5

    .line 243
    :cond_8
    :goto_6
    if-eqz v10, :cond_9

    .line 245
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 248
    move-result v10

    .line 249
    goto :goto_7

    .line 250
    :cond_9
    move v10, v3

    .line 251
    :goto_7
    neg-int v11, v10

    .line 252
    const/16 v21, 0x0

    .line 254
    const/16 v18, 0x0

    .line 256
    const/16 v20, 0x1

    .line 258
    move/from16 v19, v11

    .line 260
    invoke-static/range {v16 .. v21}, Landroidx/compose/ui/unit/d;->r(JIIILjava/lang/Object;)J

    .line 263
    move-result-wide v18

    .line 264
    const/16 v22, 0x0

    .line 266
    const/16 v23, 0x0

    .line 268
    const/16 v20, 0x0

    .line 270
    const/16 v24, 0xd

    .line 272
    const/16 v25, 0x0

    .line 274
    move/from16 v21, v4

    .line 276
    invoke-static/range {v18 .. v25}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 279
    move-result-wide v12

    .line 280
    new-instance v14, Ljava/util/ArrayList;

    .line 282
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 285
    move-result v11

    .line 286
    invoke-direct {v14, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 289
    move-object v11, v2

    .line 290
    check-cast v11, Ljava/util/Collection;

    .line 292
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 295
    move-result v11

    .line 296
    move v15, v3

    .line 297
    :goto_8
    if-ge v15, v11, :cond_a

    .line 299
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 302
    move-result-object v16

    .line 303
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 305
    move/from16 v17, v11

    .line 307
    move-object/from16 v11, v16

    .line 309
    const/16 v16, 0x1

    .line 311
    invoke-static/range {v11 .. v16}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 314
    move-result v15

    .line 315
    move/from16 v11, v17

    .line 317
    goto :goto_8

    .line 318
    :cond_a
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_b

    .line 324
    move-object v2, v7

    .line 325
    goto :goto_a

    .line 326
    :cond_b
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 329
    move-result-object v2

    .line 330
    check-cast v2, Landroidx/compose/ui/layout/t2;

    .line 332
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 335
    move-result v2

    .line 336
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 339
    move-result-object v2

    .line 340
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 343
    move-result v11

    .line 344
    if-gt v5, v11, :cond_d

    .line 346
    move v12, v5

    .line 347
    :goto_9
    invoke-virtual {v14, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 350
    move-result-object v13

    .line 351
    check-cast v13, Landroidx/compose/ui/layout/t2;

    .line 353
    invoke-virtual {v13}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 356
    move-result v13

    .line 357
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 360
    move-result-object v13

    .line 361
    invoke-virtual {v13, v2}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 364
    move-result v15

    .line 365
    if-lez v15, :cond_c

    .line 367
    move-object v2, v13

    .line 368
    :cond_c
    if-eq v12, v11, :cond_d

    .line 370
    add-int/lit8 v12, v12, 0x1

    .line 372
    goto :goto_9

    .line 373
    :cond_d
    :goto_a
    if-eqz v2, :cond_e

    .line 375
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 378
    move-result v2

    .line 379
    goto :goto_b

    .line 380
    :cond_e
    move v2, v3

    .line 381
    :goto_b
    add-int/2addr v2, v10

    .line 382
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 385
    move-result v11

    .line 386
    if-eqz v11, :cond_f

    .line 388
    goto :goto_d

    .line 389
    :cond_f
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 392
    move-result-object v7

    .line 393
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 395
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 398
    move-result v7

    .line 399
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 402
    move-result-object v7

    .line 403
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 406
    move-result v11

    .line 407
    if-gt v5, v11, :cond_11

    .line 409
    :goto_c
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 412
    move-result-object v12

    .line 413
    check-cast v12, Landroidx/compose/ui/layout/t2;

    .line 415
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 418
    move-result v12

    .line 419
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 422
    move-result-object v12

    .line 423
    invoke-virtual {v12, v7}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    .line 426
    move-result v13

    .line 427
    if-lez v13, :cond_10

    .line 429
    move-object v7, v12

    .line 430
    :cond_10
    if-eq v5, v11, :cond_11

    .line 432
    add-int/lit8 v5, v5, 0x1

    .line 434
    goto :goto_c

    .line 435
    :cond_11
    :goto_d
    if-eqz v7, :cond_12

    .line 437
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 440
    move-result v3

    .line 441
    :cond_12
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 444
    move-result v3

    .line 445
    invoke-static {v8, v9, v3}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 448
    move-result v3

    .line 449
    invoke-static {v8, v9, v2}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 452
    move-result v2

    .line 453
    new-instance v5, Landroidx/compose/material3/ov;

    .line 455
    invoke-direct {v5, v6, v14, v10}, Landroidx/compose/material3/ov;-><init>(Ljava/util/List;Ljava/util/List;I)V

    .line 458
    const/4 v7, 0x0

    .line 459
    const/4 v4, 0x0

    .line 460
    const/4 v6, 0x4

    .line 461
    move/from16 v26, v3

    .line 463
    move v3, v2

    .line 464
    move/from16 v2, v26

    .line 466
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 469
    move-result-object v1

    .line 470
    return-object v1
.end method
