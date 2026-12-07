.class final Landroidx/compose/material/uk$a;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/uk;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n563#2,2:382\n34#2,6:384\n565#2:390\n563#2,2:391\n34#2,6:393\n565#2:399\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n*L\n322#1:382,2\n322#1:384,6\n322#1:390\n328#1:391,2\n328#1:393,6\n328#1:399\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n563#2,2:382\n34#2,6:384\n565#2:390\n563#2,2:391\n34#2,6:393\n565#2:399\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$OneRowSnackbar$2$1\n*L\n322#1:382,2\n322#1:384,6\n322#1:390\n328#1:391,2\n328#1:393,6\n328#1:399\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/uk$a;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/uk$a;->b:Ljava/lang/String;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/uk$a;->g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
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
    move-object/from16 v0, p5

    .line 9
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 12
    const/4 v12, 0x4

    .line 13
    const/4 v13, 0x0

    .line 14
    const/4 v11, 0x0

    .line 15
    move-object/from16 v8, p2

    .line 17
    move/from16 v9, p3

    .line 19
    move/from16 v10, p4

    .line 21
    move-object/from16 v7, p5

    .line 23
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 18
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
    iget-object v3, v0, Landroidx/compose/material/uk$a;->a:Ljava/lang/String;

    .line 9
    move-object v4, v2

    .line 10
    check-cast v4, Ljava/util/Collection;

    .line 12
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 15
    move-result v4

    .line 16
    const/4 v5, 0x0

    .line 17
    move v6, v5

    .line 18
    :goto_0
    const-string v7, "Collection contains no element matching the predicate."

    .line 20
    if-ge v6, v4, :cond_9

    .line 22
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v8

    .line 26
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 28
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 31
    move-result-object v9

    .line 32
    invoke-static {v9, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v9

    .line 36
    if-eqz v9, :cond_8

    .line 38
    move-wide/from16 v10, p3

    .line 40
    invoke-interface {v8, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 47
    move-result v4

    .line 48
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 51
    move-result v6

    .line 52
    sub-int/2addr v4, v6

    .line 53
    invoke-static {}, Landroidx/compose/material/uk;->G()F

    .line 56
    move-result v6

    .line 57
    invoke-interface {v1, v6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 60
    move-result v6

    .line 61
    sub-int/2addr v4, v6

    .line 62
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 65
    move-result v6

    .line 66
    if-ge v4, v6, :cond_0

    .line 68
    move v13, v6

    .line 69
    goto :goto_1

    .line 70
    :cond_0
    move v13, v4

    .line 71
    :goto_1
    iget-object v4, v0, Landroidx/compose/material/uk$a;->b:Ljava/lang/String;

    .line 73
    move-object v6, v2

    .line 74
    check-cast v6, Ljava/util/Collection;

    .line 76
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 79
    move-result v6

    .line 80
    move v8, v5

    .line 81
    :goto_2
    if-ge v8, v6, :cond_7

    .line 83
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v9

    .line 87
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 89
    invoke-static {v9}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 92
    move-result-object v12

    .line 93
    invoke-static {v12, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    move-result v12

    .line 97
    if-eqz v12, :cond_6

    .line 99
    const/4 v14, 0x0

    .line 100
    const/4 v15, 0x0

    .line 101
    const/4 v12, 0x0

    .line 102
    const/16 v16, 0x9

    .line 104
    const/16 v17, 0x0

    .line 106
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 109
    move-result-wide v6

    .line 110
    invoke-interface {v9, v6, v7}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 113
    move-result-object v10

    .line 114
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 117
    move-result-object v2

    .line 118
    invoke-interface {v10, v2}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 121
    move-result v2

    .line 122
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 125
    move-result-object v4

    .line 126
    invoke-interface {v10, v4}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 129
    move-result v4

    .line 130
    const/4 v6, 0x1

    .line 131
    const/high16 v7, -0x80000000

    .line 133
    if-eq v2, v7, :cond_1

    .line 135
    if-eq v4, v7, :cond_1

    .line 137
    move v8, v6

    .line 138
    goto :goto_3

    .line 139
    :cond_1
    move v8, v5

    .line 140
    :goto_3
    if-eq v2, v4, :cond_3

    .line 142
    if-nez v8, :cond_2

    .line 144
    goto :goto_4

    .line 145
    :cond_2
    move v6, v5

    .line 146
    :cond_3
    :goto_4
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 149
    move-result v4

    .line 150
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 153
    move-result v8

    .line 154
    sub-int v13, v4, v8

    .line 156
    const/4 v4, 0x2

    .line 157
    if-eqz v6, :cond_5

    .line 159
    invoke-static {}, Landroidx/compose/material/uk;->E()F

    .line 162
    move-result v6

    .line 163
    invoke-interface {v1, v6}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 166
    move-result v6

    .line 167
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 170
    move-result v8

    .line 171
    invoke-static {v6, v8}, Ljava/lang/Math;->max(II)I

    .line 174
    move-result v6

    .line 175
    invoke-static {v10, v6, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 178
    move-result v4

    .line 179
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 182
    move-result-object v8

    .line 183
    invoke-interface {v3, v8}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 186
    move-result v8

    .line 187
    if-eq v8, v7, :cond_4

    .line 189
    add-int/2addr v2, v4

    .line 190
    sub-int v5, v2, v8

    .line 192
    :cond_4
    move v11, v4

    .line 193
    :goto_5
    move v14, v5

    .line 194
    goto :goto_6

    .line 195
    :cond_5
    invoke-static {}, Landroidx/compose/material/uk;->D()F

    .line 198
    move-result v5

    .line 199
    invoke-interface {v1, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 202
    move-result v5

    .line 203
    sub-int v2, v5, v2

    .line 205
    invoke-static {}, Landroidx/compose/material/uk;->F()F

    .line 208
    move-result v5

    .line 209
    invoke-interface {v1, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 212
    move-result v5

    .line 213
    invoke-virtual {v10}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 216
    move-result v6

    .line 217
    add-int/2addr v6, v2

    .line 218
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 221
    move-result v6

    .line 222
    invoke-static {v3, v6, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 225
    move-result v5

    .line 226
    move v11, v2

    .line 227
    goto :goto_5

    .line 228
    :goto_6
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 231
    move-result v2

    .line 232
    new-instance v5, Landroidx/compose/material/tk;

    .line 234
    move-object v12, v3

    .line 235
    move-object v9, v5

    .line 236
    invoke-direct/range {v9 .. v14}, Landroidx/compose/material/tk;-><init>(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;II)V

    .line 239
    const/4 v7, 0x0

    .line 240
    const/4 v4, 0x0

    .line 241
    move v3, v6

    .line 242
    const/4 v6, 0x4

    .line 243
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 246
    move-result-object v1

    .line 247
    return-object v1

    .line 248
    :cond_6
    move-object v12, v3

    .line 249
    add-int/lit8 v8, v8, 0x1

    .line 251
    move-object/from16 v1, p1

    .line 253
    move-wide/from16 v10, p3

    .line 255
    goto/16 :goto_2

    .line 257
    :cond_7
    invoke-static {v7}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 260
    move-result-object v1

    .line 261
    throw v1

    .line 262
    :cond_8
    add-int/lit8 v6, v6, 0x1

    .line 264
    move-object/from16 v1, p1

    .line 266
    goto/16 :goto_0

    .line 268
    :cond_9
    invoke-static {v7}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 271
    move-result-object v1

    .line 272
    throw v1
.end method
