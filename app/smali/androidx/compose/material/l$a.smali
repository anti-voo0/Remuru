.class final Landroidx/compose/material/l$a;
.super Ljava/lang/Object;
.source "AlertDialog.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/l;->i(Landroidx/compose/foundation/layout/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n117#2,2:451\n34#2,6:453\n119#2:459\n117#2,2:460\n34#2,6:462\n119#2:468\n1#3:469\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n*L\n264#1:451,2\n264#1:453,6\n264#1:459\n268#1:460,2\n268#1:462,6\n268#1:468\n*E\n"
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
        "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n117#2,2:451\n34#2,6:453\n119#2:459\n117#2,2:460\n34#2,6:462\n119#2:468\n1#3:469\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogBaselineLayout$2$1\n*L\n264#1:451,2\n264#1:453,6\n264#1:459\n268#1:460,2\n268#1:462,6\n268#1:468\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/l$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/l$a;->a:Landroidx/compose/material/l$a;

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

.method public static synthetic f(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/l$a;->g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 v5, 0x4

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move v3, p1

    .line 9
    move-object/from16 v0, p4

    .line 11
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 14
    :cond_0
    if-eqz p2, :cond_1

    .line 16
    const/4 v12, 0x4

    .line 17
    const/4 v13, 0x0

    .line 18
    const/4 v9, 0x0

    .line 19
    const/4 v11, 0x0

    .line 20
    move-object/from16 v8, p2

    .line 22
    move/from16 v10, p3

    .line 24
    move-object/from16 v7, p4

    .line 26
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 29
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 20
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
    move-result v3

    .line 12
    const/4 v4, 0x0

    .line 13
    move v5, v4

    .line 14
    :goto_0
    const/4 v6, 0x0

    .line 15
    if-ge v5, v3, :cond_1

    .line 17
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v7

    .line 21
    move-object v8, v7

    .line 22
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 24
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 27
    move-result-object v8

    .line 28
    const-string v9, "title"

    .line 30
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v8

    .line 34
    if-eqz v8, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v7, v6

    .line 41
    :goto_1
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 43
    if-eqz v7, :cond_2

    .line 45
    const/4 v12, 0x0

    .line 46
    const/4 v13, 0x0

    .line 47
    const/4 v10, 0x0

    .line 48
    const/4 v11, 0x0

    .line 49
    const/16 v14, 0xb

    .line 51
    const/4 v15, 0x0

    .line 52
    move-wide/from16 v8, p3

    .line 54
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 57
    move-result-wide v10

    .line 58
    invoke-interface {v7, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 61
    move-result-object v3

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object v3, v6

    .line 64
    :goto_2
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 67
    move-result v2

    .line 68
    move v5, v4

    .line 69
    :goto_3
    if-ge v5, v2, :cond_4

    .line 71
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    move-result-object v7

    .line 75
    move-object v8, v7

    .line 76
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 78
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 81
    move-result-object v8

    .line 82
    const-string v9, "text"

    .line 84
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    move-result v8

    .line 88
    if-eqz v8, :cond_3

    .line 90
    goto :goto_4

    .line 91
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move-object v7, v6

    .line 95
    :goto_4
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 97
    if-eqz v7, :cond_5

    .line 99
    const/16 v16, 0x0

    .line 101
    const/16 v17, 0x0

    .line 103
    const/4 v14, 0x0

    .line 104
    const/4 v15, 0x0

    .line 105
    const/16 v18, 0xb

    .line 107
    const/16 v19, 0x0

    .line 109
    move-wide/from16 v12, p3

    .line 111
    invoke-static/range {v12 .. v19}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 114
    move-result-wide v1

    .line 115
    invoke-interface {v7, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 118
    move-result-object v1

    .line 119
    goto :goto_5

    .line 120
    :cond_5
    move-object v1, v6

    .line 121
    :goto_5
    if-eqz v3, :cond_6

    .line 123
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 126
    move-result v2

    .line 127
    goto :goto_6

    .line 128
    :cond_6
    move v2, v4

    .line 129
    :goto_6
    if-eqz v1, :cond_7

    .line 131
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 134
    move-result v5

    .line 135
    goto :goto_7

    .line 136
    :cond_7
    move v5, v4

    .line 137
    :goto_7
    invoke-static {v2, v5}, Ljava/lang/Math;->max(II)I

    .line 140
    move-result v2

    .line 141
    const/high16 v5, -0x80000000

    .line 143
    if-eqz v3, :cond_9

    .line 145
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 148
    move-result-object v7

    .line 149
    invoke-interface {v3, v7}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 152
    move-result v7

    .line 153
    if-ne v7, v5, :cond_8

    .line 155
    move-object v7, v6

    .line 156
    goto :goto_8

    .line 157
    :cond_8
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    move-result-object v7

    .line 161
    :goto_8
    if-eqz v7, :cond_9

    .line 163
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 166
    move-result v7

    .line 167
    goto :goto_9

    .line 168
    :cond_9
    move v7, v4

    .line 169
    :goto_9
    if-eqz v3, :cond_b

    .line 171
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 174
    move-result-object v8

    .line 175
    invoke-interface {v3, v8}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 178
    move-result v8

    .line 179
    if-ne v8, v5, :cond_a

    .line 181
    move-object v8, v6

    .line 182
    goto :goto_a

    .line 183
    :cond_a
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    move-result-object v8

    .line 187
    :goto_a
    if-eqz v8, :cond_b

    .line 189
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 192
    move-result v8

    .line 193
    goto :goto_b

    .line 194
    :cond_b
    move v8, v4

    .line 195
    :goto_b
    invoke-static {}, Landroidx/compose/material/l;->x()J

    .line 198
    move-result-wide v9

    .line 199
    invoke-interface {v0, v9, v10}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 202
    move-result v9

    .line 203
    sub-int/2addr v9, v7

    .line 204
    if-eqz v1, :cond_d

    .line 206
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 209
    move-result-object v7

    .line 210
    invoke-interface {v1, v7}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 213
    move-result v7

    .line 214
    if-ne v7, v5, :cond_c

    .line 216
    goto :goto_c

    .line 217
    :cond_c
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    move-result-object v6

    .line 221
    :goto_c
    if-eqz v6, :cond_d

    .line 223
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 226
    move-result v5

    .line 227
    goto :goto_d

    .line 228
    :cond_d
    move v5, v4

    .line 229
    :goto_d
    if-nez v3, :cond_e

    .line 231
    invoke-static {}, Landroidx/compose/material/l;->w()J

    .line 234
    move-result-wide v6

    .line 235
    invoke-interface {v0, v6, v7}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 238
    move-result v6

    .line 239
    goto :goto_e

    .line 240
    :cond_e
    invoke-static {}, Landroidx/compose/material/l;->v()J

    .line 243
    move-result-wide v6

    .line 244
    invoke-interface {v0, v6, v7}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 247
    move-result v6

    .line 248
    :goto_e
    if-eqz v3, :cond_f

    .line 250
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 253
    move-result v7

    .line 254
    add-int/2addr v7, v9

    .line 255
    goto :goto_f

    .line 256
    :cond_f
    move v7, v4

    .line 257
    :goto_f
    if-nez v3, :cond_10

    .line 259
    sub-int v10, v6, v5

    .line 261
    goto :goto_11

    .line 262
    :cond_10
    if-nez v8, :cond_11

    .line 264
    sub-int v10, v7, v5

    .line 266
    :goto_10
    add-int/2addr v10, v6

    .line 267
    goto :goto_11

    .line 268
    :cond_11
    add-int v10, v9, v8

    .line 270
    sub-int/2addr v10, v5

    .line 271
    goto :goto_10

    .line 272
    :goto_11
    if-eqz v1, :cond_14

    .line 274
    if-nez v8, :cond_12

    .line 276
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 279
    move-result v4

    .line 280
    add-int/2addr v4, v6

    .line 281
    sub-int/2addr v4, v5

    .line 282
    goto :goto_12

    .line 283
    :cond_12
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 286
    move-result v11

    .line 287
    add-int/2addr v11, v6

    .line 288
    sub-int/2addr v11, v5

    .line 289
    if-eqz v3, :cond_13

    .line 291
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 294
    move-result v4

    .line 295
    :cond_13
    sub-int/2addr v4, v8

    .line 296
    sub-int/2addr v11, v4

    .line 297
    move v4, v11

    .line 298
    :cond_14
    :goto_12
    add-int/2addr v7, v4

    .line 299
    new-instance v4, Landroidx/compose/material/k;

    .line 301
    invoke-direct {v4, v3, v9, v1, v10}, Landroidx/compose/material/k;-><init>(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2;I)V

    .line 304
    const/4 v6, 0x0

    .line 305
    const/4 v3, 0x0

    .line 306
    const/4 v5, 0x4

    .line 307
    move v1, v2

    .line 308
    move v2, v7

    .line 309
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 312
    move-result-object v0

    .line 313
    return-object v0
.end method
