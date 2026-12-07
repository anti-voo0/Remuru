.class final Landroidx/compose/material3/d60$b;
.super Ljava/lang/Object;
.source "TimePickerDialog.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/d60;->d(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,336:1\n563#2,2:337\n34#2,6:339\n565#2:345\n563#2,2:346\n34#2,6:348\n565#2:354\n563#2,2:355\n34#2,6:357\n565#2:363\n113#3:364\n113#3:365\n113#3:366\n113#3:367\n113#3:368\n113#3:369\n113#3:370\n113#3:371\n113#3:372\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n*L\n140#1:337,2\n140#1:339,6\n140#1:345\n141#1:346,2\n141#1:348,6\n141#1:354\n142#1:355,2\n142#1:357,6\n142#1:363\n144#1:364\n145#1:365\n146#1:366\n147#1:367\n148#1:368\n149#1:369\n151#1:370\n152#1:371\n207#1:372\n*E\n"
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
        "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,336:1\n563#2,2:337\n34#2,6:339\n565#2:345\n563#2,2:346\n34#2,6:348\n565#2:354\n563#2,2:355\n34#2,6:357\n565#2:363\n113#3:364\n113#3:365\n113#3:366\n113#3:367\n113#3:368\n113#3:369\n113#3:370\n113#3:371\n113#3:372\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogKt$TimePickerCustomLayout$measurePolicy$1$1\n*L\n140#1:337,2\n140#1:339,6\n140#1:345\n141#1:346,2\n141#1:348,6\n141#1:354\n142#1:355,2\n142#1:357,6\n142#1:363\n144#1:364\n145#1:365\n146#1:366\n147#1:367\n148#1:368\n149#1:369\n151#1:370\n152#1:371\n207#1:372\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/d60$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/d60$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/d60$b;->a:Landroidx/compose/material3/d60$b;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic f(ZILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p14}, Landroidx/compose/material3/d60$b;->g(ZILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(ZILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    move/from16 v0, p6

    .line 3
    move/from16 v1, p13

    .line 5
    const/4 v2, 0x2

    .line 6
    if-eqz p0, :cond_1

    .line 8
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 11
    move-result v1

    .line 12
    add-int v1, v1, p1

    .line 14
    add-int v1, v1, p3

    .line 16
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 19
    move-result v3

    .line 20
    add-int/2addr v3, v1

    .line 21
    add-int v3, v3, p5

    .line 23
    sub-int v1, v0, v3

    .line 25
    move/from16 v3, p7

    .line 27
    if-lt v0, v3, :cond_0

    .line 29
    const/16 v0, 0x10

    .line 31
    int-to-float v0, v0

    .line 32
    move-object/from16 v3, p8

    .line 34
    invoke-interface {v3, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 37
    move-result v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    const/4 v8, 0x4

    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    move/from16 v6, p10

    .line 45
    move-object/from16 v4, p9

    .line 47
    move/from16 v5, p10

    .line 49
    move-object/from16 v3, p14

    .line 51
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 54
    div-int/2addr v1, v2

    .line 55
    add-int v13, p1, v1

    .line 57
    const/4 v15, 0x4

    .line 58
    const/16 v16, 0x0

    .line 60
    const/4 v14, 0x0

    .line 61
    move-object/from16 v11, p2

    .line 63
    move/from16 v12, p11

    .line 65
    move-object/from16 v10, p14

    .line 67
    invoke-static/range {v10 .. v16}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 70
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 73
    move-result v2

    .line 74
    add-int/2addr v2, v13

    .line 75
    add-int v2, v2, p3

    .line 77
    sub-int/2addr v2, v0

    .line 78
    add-int v13, v2, v1

    .line 80
    move-object/from16 v11, p4

    .line 82
    invoke-static/range {v10 .. v16}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    const/4 v15, 0x4

    .line 87
    const/16 v16, 0x0

    .line 89
    const/4 v14, 0x0

    .line 90
    move-object/from16 v11, p9

    .line 92
    move/from16 v12, p10

    .line 94
    move/from16 v13, p12

    .line 96
    move-object/from16 v10, p14

    .line 98
    invoke-static/range {v10 .. v16}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 101
    move-object/from16 v11, p2

    .line 103
    invoke-static {v11, v1, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 106
    move-result v0

    .line 107
    invoke-virtual/range {p9 .. p9}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 110
    move-result v3

    .line 111
    add-int v3, v3, p12

    .line 113
    const/4 v4, 0x4

    .line 114
    const/4 v5, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    move-object/from16 p5, p14

    .line 118
    move/from16 p7, v0

    .line 120
    move/from16 p8, v3

    .line 122
    move/from16 p10, v4

    .line 124
    move-object/from16 p11, v5

    .line 126
    move/from16 p9, v6

    .line 128
    move-object/from16 p6, v11

    .line 130
    invoke-static/range {p5 .. p11}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 133
    move-object/from16 v11, p4

    .line 135
    invoke-static {v11, v1, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 138
    move-result v0

    .line 139
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 142
    move-result v1

    .line 143
    add-int/2addr v1, v3

    .line 144
    const/4 v2, 0x4

    .line 145
    const/4 v3, 0x0

    .line 146
    const/4 v4, 0x0

    .line 147
    move/from16 p7, v0

    .line 149
    move/from16 p8, v1

    .line 151
    move/from16 p10, v2

    .line 153
    move-object/from16 p11, v3

    .line 155
    move/from16 p9, v4

    .line 157
    move-object/from16 p6, v11

    .line 159
    invoke-static/range {p5 .. p11}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 162
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    return-object v0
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
    move-object/from16 v0, p1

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
    const/4 v4, 0x0

    .line 13
    :goto_0
    const-string v5, "Collection contains no element matching the predicate."

    .line 15
    if-ge v4, v2, :cond_9

    .line 17
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v6

    .line 21
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 23
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 26
    move-result-object v7

    .line 27
    const-string v8, "title"

    .line 29
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_8

    .line 35
    move-object v2, v1

    .line 36
    check-cast v2, Ljava/util/Collection;

    .line 38
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 41
    move-result v4

    .line 42
    const/4 v7, 0x0

    .line 43
    :goto_1
    if-ge v7, v4, :cond_7

    .line 45
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v8

    .line 49
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 51
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 54
    move-result-object v9

    .line 55
    const-string v10, "timePickerContent"

    .line 57
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v9

    .line 61
    if-eqz v9, :cond_6

    .line 63
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 66
    move-result v2

    .line 67
    const/4 v4, 0x0

    .line 68
    :goto_2
    if-ge v4, v2, :cond_5

    .line 70
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    move-result-object v7

    .line 74
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 76
    invoke-static {v7}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 79
    move-result-object v9

    .line 80
    const-string v10, "actions"

    .line 82
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    move-result v9

    .line 86
    if-eqz v9, :cond_4

    .line 88
    const/16 v1, 0x18

    .line 90
    int-to-float v1, v1

    .line 91
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 94
    move-result v12

    .line 95
    const/16 v2, 0x180

    .line 97
    int-to-float v2, v2

    .line 98
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 101
    move-result v2

    .line 102
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 105
    move-result v11

    .line 106
    const/16 v4, 0x10

    .line 108
    int-to-float v4, v4

    .line 109
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 112
    move-result v4

    .line 113
    const/4 v5, 0x4

    .line 114
    int-to-float v5, v5

    .line 115
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 118
    move-result v5

    .line 119
    const/16 v9, 0x8

    .line 121
    int-to-float v9, v9

    .line 122
    invoke-interface {v0, v9}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 125
    move-result v9

    .line 126
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 129
    move-result v13

    .line 130
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 133
    move-result v1

    .line 134
    const/16 v18, 0x0

    .line 136
    const/16 v19, 0x0

    .line 138
    const/16 v16, 0x0

    .line 140
    const/16 v17, 0x0

    .line 142
    const/16 v20, 0xb

    .line 144
    const/16 v21, 0x0

    .line 146
    move-wide/from16 v14, p3

    .line 148
    move/from16 p2, v4

    .line 150
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 153
    move-result-wide v3

    .line 154
    invoke-interface {v8, v3, v4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 161
    move-result v4

    .line 162
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 165
    move-result v8

    .line 166
    if-le v4, v8, :cond_0

    .line 168
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 171
    move-result v4

    .line 172
    int-to-float v4, v4

    .line 173
    invoke-static {}, Landroidx/compose/material3/t70;->I1()F

    .line 176
    move-result v8

    .line 177
    invoke-interface {v0, v8}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 180
    move-result v8

    .line 181
    invoke-static {v8}, Lkotlin/math/MathKt;->b1(F)F

    .line 184
    move-result v8

    .line 185
    cmpl-float v4, v4, v8

    .line 187
    if-ltz v4, :cond_0

    .line 189
    const/4 v4, 0x1

    .line 190
    move/from16 v22, v4

    .line 192
    move v4, v1

    .line 193
    move/from16 v1, v22

    .line 195
    goto :goto_3

    .line 196
    :cond_0
    move v4, v1

    .line 197
    const/4 v1, 0x0

    .line 198
    :goto_3
    if-eqz v1, :cond_1

    .line 200
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 203
    move-result v8

    .line 204
    :goto_4
    mul-int/lit8 v10, v12, 0x2

    .line 206
    add-int/2addr v10, v8

    .line 207
    goto :goto_5

    .line 208
    :cond_1
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 211
    move-result v8

    .line 212
    goto :goto_4

    .line 213
    :goto_5
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 216
    move-result v17

    .line 217
    const/16 v18, 0x0

    .line 219
    const/16 v19, 0x0

    .line 221
    const/16 v16, 0x0

    .line 223
    const/16 v20, 0x8

    .line 225
    const/16 v21, 0x0

    .line 227
    move-wide/from16 v14, p3

    .line 229
    move v8, v1

    .line 230
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 233
    move-result-wide v0

    .line 234
    invoke-interface {v7, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 237
    move-result-object v0

    .line 238
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 241
    move-result v17

    .line 242
    move-object v7, v0

    .line 243
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 246
    move-result-wide v0

    .line 247
    invoke-interface {v6, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 250
    move-result-object v0

    .line 251
    if-eqz v8, :cond_3

    .line 253
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 256
    move-result v1

    .line 257
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 260
    move-result v4

    .line 261
    add-int/2addr v4, v1

    .line 262
    add-int/2addr v4, v9

    .line 263
    add-int v4, v4, p2

    .line 265
    add-int/2addr v4, v5

    .line 266
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->i(J)Z

    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_2

    .line 272
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 275
    move-result v4

    .line 276
    :cond_2
    :goto_6
    move v14, v10

    .line 277
    move-object v10, v0

    .line 278
    goto :goto_7

    .line 279
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 282
    move-result v1

    .line 283
    add-int/2addr v1, v13

    .line 284
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 287
    move-result v6

    .line 288
    add-int/2addr v6, v1

    .line 289
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 292
    move-result v1

    .line 293
    add-int/2addr v1, v6

    .line 294
    add-int/2addr v4, v1

    .line 295
    goto :goto_6

    .line 296
    :goto_7
    new-instance v0, Landroidx/compose/material3/e60;

    .line 298
    move-object v1, v7

    .line 299
    move v7, v4

    .line 300
    move v4, v5

    .line 301
    move-object v5, v1

    .line 302
    move v1, v8

    .line 303
    move v6, v9

    .line 304
    move-object/from16 v9, p1

    .line 306
    move v8, v2

    .line 307
    move/from16 v2, p2

    .line 309
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/e60;-><init>(ZILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;IIII)V

    .line 312
    move v2, v7

    .line 313
    const/4 v6, 0x0

    .line 314
    const/4 v3, 0x0

    .line 315
    const/4 v5, 0x4

    .line 316
    move-object v4, v0

    .line 317
    move v1, v14

    .line 318
    move-object/from16 v0, p1

    .line 320
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 323
    move-result-object v0

    .line 324
    return-object v0

    .line 325
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 327
    move-object/from16 v0, p1

    .line 329
    goto/16 :goto_2

    .line 331
    :cond_5
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 334
    move-result-object v0

    .line 335
    throw v0

    .line 336
    :cond_6
    add-int/lit8 v7, v7, 0x1

    .line 338
    move-object/from16 v0, p1

    .line 340
    goto/16 :goto_1

    .line 342
    :cond_7
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 345
    move-result-object v0

    .line 346
    throw v0

    .line 347
    :cond_8
    add-int/lit8 v4, v4, 0x1

    .line 349
    move-object/from16 v0, p1

    .line 351
    goto/16 :goto_0

    .line 353
    :cond_9
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 356
    move-result-object v0

    .line 357
    throw v0
.end method
