.class final Landroidx/compose/material3/y30$k$b;
.super Ljava/lang/Object;
.source "TabRow.kt"

# interfaces
.implements Landroidx/compose/ui/layout/m1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/y30$k;->d(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n269#2,3:1428\n34#2,6:1431\n272#2:1437\n150#2,3:1442\n34#2,6:1445\n153#2:1451\n150#2,3:1452\n34#2,6:1455\n153#2:1461\n150#2,3:1462\n34#2,6:1465\n153#2:1471\n70#2,6:1472\n34#2,6:1478\n34#2,6:1484\n68#3:1438\n52#3:1439\n68#3:1441\n113#4:1440\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n*L\n450#1:1428,3\n450#1:1431,6\n450#1:1437\n468#1:1442,3\n468#1:1445,6\n468#1:1451\n480#1:1452,3\n480#1:1455,6\n480#1:1461\n483#1:1462,3\n483#1:1465,6\n483#1:1471\n495#1:1472,6\n499#1:1478,6\n503#1:1484,6\n459#1:1438\n459#1:1439\n463#1:1441\n461#1:1440\n*E\n"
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
        "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1427:1\n269#2,3:1428\n34#2,6:1431\n272#2:1437\n150#2,3:1442\n34#2,6:1445\n153#2:1451\n150#2,3:1452\n34#2,6:1455\n153#2:1461\n150#2,3:1462\n34#2,6:1465\n153#2:1471\n70#2,6:1472\n34#2,6:1478\n34#2,6:1484\n68#3:1438\n52#3:1439\n68#3:1441\n113#4:1440\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowKt$TabRowImpl$1$2$1\n*L\n450#1:1428,3\n450#1:1431,6\n450#1:1437\n468#1:1442,3\n468#1:1445,6\n468#1:1451\n480#1:1452,3\n480#1:1455,6\n480#1:1461\n483#1:1462,3\n483#1:1465,6\n483#1:1471\n495#1:1472,6\n499#1:1478,6\n503#1:1484,6\n459#1:1438\n459#1:1439\n463#1:1441\n461#1:1440\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/y30$k$c;


# direct methods
.method constructor <init>(Landroidx/compose/material3/y30$k$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/y30$k$b;->a:Landroidx/compose/material3/y30$k$c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic f(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/y30$k$b;->g(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Ljava/util/Collection;

    .line 10
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    move v5, v4

    .line 16
    :goto_0
    if-ge v5, v3, :cond_0

    .line 18
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    move-object v8, v6

    .line 23
    check-cast v8, Landroidx/compose/ui/layout/t2;

    .line 25
    move-object/from16 v6, p3

    .line 27
    iget v7, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 29
    mul-int v9, v5, v7

    .line 31
    const/4 v12, 0x4

    .line 32
    const/4 v13, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    move-object/from16 v7, p5

    .line 37
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 40
    add-int/lit8 v5, v5, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v1

    .line 44
    check-cast v0, Ljava/util/Collection;

    .line 46
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 49
    move-result v0

    .line 50
    move v3, v4

    .line 51
    :goto_1
    if-ge v3, v0, :cond_1

    .line 53
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v5

    .line 57
    move-object v15, v5

    .line 58
    check-cast v15, Landroidx/compose/ui/layout/t2;

    .line 60
    invoke-virtual {v15}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 63
    move-result v5

    .line 64
    sub-int v17, p4, v5

    .line 66
    const/16 v19, 0x4

    .line 68
    const/16 v20, 0x0

    .line 70
    const/16 v16, 0x0

    .line 72
    const/16 v18, 0x0

    .line 74
    move-object/from16 v14, p5

    .line 76
    invoke-static/range {v14 .. v20}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 79
    add-int/lit8 v3, v3, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move-object v0, v2

    .line 83
    check-cast v0, Ljava/util/Collection;

    .line 85
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 88
    move-result v0

    .line 89
    :goto_2
    if-ge v4, v0, :cond_2

    .line 91
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    move-result-object v1

    .line 95
    move-object v15, v1

    .line 96
    check-cast v15, Landroidx/compose/ui/layout/t2;

    .line 98
    invoke-virtual {v15}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 101
    move-result v1

    .line 102
    sub-int v17, p4, v1

    .line 104
    const/16 v19, 0x4

    .line 106
    const/16 v20, 0x0

    .line 108
    const/16 v16, 0x0

    .line 110
    const/16 v18, 0x0

    .line 112
    move-object/from16 v14, p5

    .line 114
    invoke-static/range {v14 .. v20}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 117
    add-int/lit8 v4, v4, 0x1

    .line 119
    goto :goto_2

    .line 120
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    return-object v0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 30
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
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    move-result-object v3

    .line 10
    check-cast v3, Ljava/util/List;

    .line 12
    const/4 v4, 0x1

    .line 13
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Ljava/util/List;

    .line 19
    const/4 v5, 0x2

    .line 20
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/List;

    .line 26
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 29
    move-result v6

    .line 30
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 33
    move-result v7

    .line 34
    new-instance v12, Lkotlin/jvm/internal/Ref$IntRef;

    .line 36
    invoke-direct {v12}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 39
    if-lez v7, :cond_0

    .line 41
    div-int v8, v6, v7

    .line 43
    iput v8, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 45
    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object v8

    .line 49
    move-object v9, v3

    .line 50
    check-cast v9, Ljava/util/Collection;

    .line 52
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 55
    move-result v10

    .line 56
    move v11, v2

    .line 57
    :goto_0
    if-ge v11, v10, :cond_1

    .line 59
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object v13

    .line 63
    check-cast v13, Landroidx/compose/ui/layout/e1;

    .line 65
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 68
    move-result v8

    .line 69
    iget v14, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 71
    invoke-interface {v13, v14}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 74
    move-result v13

    .line 75
    invoke-static {v13, v8}, Ljava/lang/Math;->max(II)I

    .line 78
    move-result v8

    .line 79
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v8

    .line 83
    add-int/lit8 v11, v11, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 89
    move-result v13

    .line 90
    move-object/from16 v8, p0

    .line 92
    iget-object v10, v8, Landroidx/compose/material3/y30$k$b;->a:Landroidx/compose/material3/y30$k$c;

    .line 94
    new-instance v11, Ljava/util/ArrayList;

    .line 96
    invoke-direct {v11, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 99
    move v14, v2

    .line 100
    :goto_1
    if-ge v14, v7, :cond_2

    .line 102
    invoke-interface {v3, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    move-result-object v15

    .line 106
    check-cast v15, Landroidx/compose/ui/layout/e1;

    .line 108
    invoke-interface {v15, v13}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 111
    move-result v15

    .line 112
    iget v2, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 114
    invoke-static {v15, v2}, Ljava/lang/Math;->min(II)I

    .line 117
    move-result v2

    .line 118
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 121
    move-result v2

    .line 122
    invoke-static {}, Landroidx/compose/material3/d30;->x()F

    .line 125
    move-result v15

    .line 126
    move/from16 p2, v2

    .line 128
    int-to-float v2, v5

    .line 129
    mul-float/2addr v15, v2

    .line 130
    sub-float v2, p2, v15

    .line 132
    invoke-static {v2}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 135
    move-result-object v2

    .line 136
    const/16 v15, 0x18

    .line 138
    int-to-float v15, v15

    .line 139
    invoke-static {v15}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 142
    move-result-object v15

    .line 143
    invoke-static {v2, v15}, Lkotlin/comparisons/ComparisonsKt;->X(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 146
    move-result-object v2

    .line 147
    check-cast v2, Landroidx/compose/ui/unit/i;

    .line 149
    invoke-virtual {v2}, Landroidx/compose/ui/unit/i;->u()F

    .line 152
    move-result v2

    .line 153
    new-instance v15, Landroidx/compose/material3/f30;

    .line 155
    iget v5, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 157
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 160
    move-result v5

    .line 161
    move/from16 p2, v5

    .line 163
    int-to-float v5, v14

    .line 164
    mul-float v5, v5, p2

    .line 166
    move/from16 p2, v6

    .line 168
    iget v6, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 170
    invoke-interface {v0, v6}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 173
    move-result v6

    .line 174
    const/4 v0, 0x0

    .line 175
    invoke-direct {v15, v5, v6, v2, v0}, Landroidx/compose/material3/f30;-><init>(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 178
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    add-int/lit8 v14, v14, 0x1

    .line 183
    move-object/from16 v0, p1

    .line 185
    move/from16 v6, p2

    .line 187
    const/4 v2, 0x0

    .line 188
    const/4 v5, 0x2

    .line 189
    goto :goto_1

    .line 190
    :cond_2
    move/from16 p2, v6

    .line 192
    invoke-virtual {v10, v11}, Landroidx/compose/material3/y30$k$c;->c(Ljava/util/List;)V

    .line 195
    new-instance v0, Ljava/util/ArrayList;

    .line 197
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 200
    move-result v2

    .line 201
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 204
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 207
    move-result v2

    .line 208
    const/4 v5, 0x0

    .line 209
    :goto_2
    if-ge v5, v2, :cond_3

    .line 211
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 214
    move-result-object v6

    .line 215
    move-object/from16 v19, v6

    .line 217
    check-cast v19, Landroidx/compose/ui/layout/e1;

    .line 219
    iget v15, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 221
    move/from16 v16, v15

    .line 223
    move/from16 v18, v13

    .line 225
    move/from16 v17, v13

    .line 227
    move-wide/from16 v13, p3

    .line 229
    invoke-static/range {v13 .. v18}, Landroidx/compose/ui/unit/c;->c(JIIII)J

    .line 232
    move-result-wide v20

    .line 233
    move/from16 v13, v17

    .line 235
    const/16 v24, 0x1

    .line 237
    move-object/from16 v22, v0

    .line 239
    move/from16 v23, v5

    .line 241
    invoke-static/range {v19 .. v24}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 244
    move-result v5

    .line 245
    goto :goto_2

    .line 246
    :cond_3
    move-object v9, v0

    .line 247
    new-instance v10, Ljava/util/ArrayList;

    .line 249
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 252
    move-result v0

    .line 253
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 256
    move-object v0, v4

    .line 257
    check-cast v0, Ljava/util/Collection;

    .line 259
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 262
    move-result v0

    .line 263
    const/4 v2, 0x0

    .line 264
    :goto_3
    if-ge v2, v0, :cond_4

    .line 266
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    move-result-object v3

    .line 270
    move-object/from16 v19, v3

    .line 272
    check-cast v19, Landroidx/compose/ui/layout/e1;

    .line 274
    const/16 v26, 0x0

    .line 276
    const/16 v27, 0x0

    .line 278
    const/16 v24, 0x0

    .line 280
    const/16 v25, 0x0

    .line 282
    const/16 v28, 0xb

    .line 284
    const/16 v29, 0x0

    .line 286
    move-wide/from16 v22, p3

    .line 288
    invoke-static/range {v22 .. v29}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 291
    move-result-wide v20

    .line 292
    const/16 v24, 0x1

    .line 294
    move/from16 v23, v2

    .line 296
    move-object/from16 v22, v10

    .line 298
    invoke-static/range {v19 .. v24}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 301
    move-result v2

    .line 302
    goto :goto_3

    .line 303
    :cond_4
    move-object/from16 v22, v10

    .line 305
    new-instance v11, Ljava/util/ArrayList;

    .line 307
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 310
    move-result v0

    .line 311
    invoke-direct {v11, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 314
    move-object v0, v1

    .line 315
    check-cast v0, Ljava/util/Collection;

    .line 317
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 320
    move-result v0

    .line 321
    const/4 v2, 0x0

    .line 322
    :goto_4
    if-ge v2, v0, :cond_5

    .line 324
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    move-result-object v3

    .line 328
    move-object/from16 v23, v3

    .line 330
    check-cast v23, Landroidx/compose/ui/layout/e1;

    .line 332
    iget v15, v12, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 334
    const/16 v17, 0x0

    .line 336
    move/from16 v16, v15

    .line 338
    move/from16 v18, v13

    .line 340
    move-wide/from16 v13, p3

    .line 342
    invoke-static/range {v13 .. v18}, Landroidx/compose/ui/unit/c;->c(JIIII)J

    .line 345
    move-result-wide v24

    .line 346
    move/from16 v13, v18

    .line 348
    const/16 v28, 0x1

    .line 350
    move/from16 v27, v2

    .line 352
    move-object/from16 v26, v11

    .line 354
    invoke-static/range {v23 .. v28}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 357
    move-result v2

    .line 358
    goto :goto_4

    .line 359
    :cond_5
    move-object/from16 v26, v11

    .line 361
    new-instance v4, Landroidx/compose/material3/d40;

    .line 363
    move-object v8, v4

    .line 364
    move-object/from16 v10, v22

    .line 366
    invoke-direct/range {v8 .. v13}, Landroidx/compose/material3/d40;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;I)V

    .line 369
    const/4 v6, 0x0

    .line 370
    const/4 v3, 0x0

    .line 371
    const/4 v5, 0x4

    .line 372
    move-object/from16 v0, p1

    .line 374
    move/from16 v1, p2

    .line 376
    move v2, v13

    .line 377
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 380
    move-result-object v0

    .line 381
    return-object v0
.end method
