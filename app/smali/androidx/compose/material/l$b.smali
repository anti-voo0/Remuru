.class final Landroidx/compose/material/l$b;
.super Ljava/lang/Object;
.source "AlertDialog.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/l;->r(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,450:1\n34#2,6:451\n70#2,4:457\n70#2,6:461\n75#2:467\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n389#1:451,6\n420#1:457,4\n433#1:461,6\n420#1:467\n*E\n"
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
        "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,450:1\n34#2,6:451\n70#2,4:457\n70#2,6:461\n75#2:467\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n389#1:451,6\n420#1:457,4\n433#1:461,6\n420#1:467\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:F

.field final synthetic b:F


# direct methods
.method constructor <init>(FF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/l$b;->a:F

    .line 3
    iput p2, p0, Landroidx/compose/material/l$b;->b:F

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic f(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/l$b;->h(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FJLandroidx/compose/ui/layout/t2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            "Landroidx/compose/ui/layout/h1;",
            "FJ",
            "Landroidx/compose/ui/layout/t2;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 7
    iget p0, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 9
    invoke-interface {p2, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result p1

    .line 13
    add-int/2addr p1, p0

    .line 14
    invoke-virtual {p6}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 17
    move-result p0

    .line 18
    add-int/2addr p0, p1

    .line 19
    invoke-static {p4, p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 22
    move-result p1

    .line 23
    if-gt p0, p1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method private static final h(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Ljava/util/Collection;

    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v1, :cond_3

    .line 14
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Ljava/util/List;

    .line 20
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 23
    move-result v5

    .line 24
    new-array v6, v5, [I

    .line 26
    move v7, v2

    .line 27
    :goto_1
    if-ge v7, v5, :cond_1

    .line 29
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v8

    .line 33
    check-cast v8, Landroidx/compose/ui/layout/t2;

    .line 35
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 38
    move-result v8

    .line 39
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 42
    move-result v9

    .line 43
    if-ge v7, v9, :cond_0

    .line 45
    invoke-interface/range {p1 .. p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 48
    move-result v9

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    move v9, v2

    .line 51
    :goto_2
    add-int/2addr v8, v9

    .line 52
    aput v8, v6, v7

    .line 54
    add-int/lit8 v7, v7, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    sget-object v7, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 59
    invoke-virtual {v7}, Landroidx/compose/foundation/layout/t;->k()Landroidx/compose/foundation/layout/t$n;

    .line 62
    move-result-object v7

    .line 63
    new-array v5, v5, [I

    .line 65
    move-object/from16 v8, p1

    .line 67
    move/from16 v9, p3

    .line 69
    invoke-interface {v7, v8, v9, v6, v5}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 72
    move-object v6, v4

    .line 73
    check-cast v6, Ljava/util/Collection;

    .line 75
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 78
    move-result v6

    .line 79
    move v7, v2

    .line 80
    :goto_3
    if-ge v7, v6, :cond_2

    .line 82
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v10

    .line 86
    move-object v12, v10

    .line 87
    check-cast v12, Landroidx/compose/ui/layout/t2;

    .line 89
    aget v13, v5, v7

    .line 91
    move-object/from16 v10, p4

    .line 93
    invoke-interface {v10, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    move-result-object v11

    .line 97
    check-cast v11, Ljava/lang/Number;

    .line 99
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 102
    move-result v14

    .line 103
    const/16 v17, 0x0

    .line 105
    const/4 v15, 0x0

    .line 106
    const/16 v16, 0x4

    .line 108
    move-object/from16 v11, p5

    .line 110
    invoke-static/range {v11 .. v17}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 113
    add-int/lit8 v7, v7, 0x1

    .line 115
    goto :goto_3

    .line 116
    :cond_2
    move-object/from16 v10, p4

    .line 118
    add-int/lit8 v3, v3, 0x1

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    return-object v0
.end method

.method private static final i(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;>;",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            "Landroidx/compose/ui/layout/h1;",
            "F",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            "Lkotlin/jvm/internal/Ref$IntRef;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    iget v0, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 12
    invoke-interface {p2, p3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 15
    move-result p2

    .line 16
    add-int/2addr p2, v0

    .line 17
    iput p2, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 19
    :cond_0
    move-object p2, p4

    .line 20
    check-cast p2, Ljava/lang/Iterable;

    .line 22
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 25
    move-result-object p2

    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-interface {p0, p3, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 30
    check-cast p5, Ljava/util/Collection;

    .line 32
    iget p0, p6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 34
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p0

    .line 38
    invoke-interface {p5, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    check-cast p7, Ljava/util/Collection;

    .line 43
    iget p0, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p7, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 52
    iget p0, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 54
    iget p2, p6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 56
    add-int/2addr p0, p2

    .line 57
    iput p0, p1, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 59
    iget p0, p8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 61
    iget p1, p9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 63
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 66
    move-result p0

    .line 67
    iput p0, p8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 69
    invoke-interface {p4}, Ljava/util/List;->clear()V

    .line 72
    iput p3, p9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 74
    iput p3, p6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 76
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 28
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
    new-instance v2, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    new-instance v6, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 15
    new-instance v8, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 20
    new-instance v9, Lkotlin/jvm/internal/Ref$IntRef;

    .line 22
    invoke-direct {v9}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 25
    new-instance v3, Lkotlin/jvm/internal/Ref$IntRef;

    .line 27
    invoke-direct {v3}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 30
    new-instance v5, Ljava/util/ArrayList;

    .line 32
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 35
    new-instance v11, Lkotlin/jvm/internal/Ref$IntRef;

    .line 37
    invoke-direct {v11}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 40
    new-instance v7, Lkotlin/jvm/internal/Ref$IntRef;

    .line 42
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 45
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 48
    move-result v13

    .line 49
    const/4 v14, 0x0

    .line 50
    const/4 v15, 0x0

    .line 51
    const/4 v12, 0x0

    .line 52
    const/16 v16, 0xd

    .line 54
    const/16 v17, 0x0

    .line 56
    invoke-static/range {v12 .. v17}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    .line 59
    move-result-wide v12

    .line 60
    iget v4, v0, Landroidx/compose/material/l$b;->a:F

    .line 62
    move-object v10, v5

    .line 63
    iget v5, v0, Landroidx/compose/material/l$b;->b:F

    .line 65
    move-object v14, v1

    .line 66
    check-cast v14, Ljava/util/Collection;

    .line 68
    invoke-interface {v14}, Ljava/util/Collection;->size()I

    .line 71
    move-result v14

    .line 72
    :goto_0
    if-ge v15, v14, :cond_2

    .line 74
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v16

    .line 78
    move-object/from16 v1, v16

    .line 80
    check-cast v1, Landroidx/compose/ui/layout/e1;

    .line 82
    invoke-interface {v1, v12, v13}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 85
    move-result-object v16

    .line 86
    move-wide/from16 v17, v12

    .line 88
    move v1, v14

    .line 89
    move/from16 v19, v15

    .line 91
    move-object/from16 v12, p1

    .line 93
    move-wide/from16 v14, p3

    .line 95
    move v13, v4

    .line 96
    invoke-static/range {v10 .. v16}, Landroidx/compose/material/l$b;->g(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FJLandroidx/compose/ui/layout/t2;)Z

    .line 99
    move-result v4

    .line 100
    move-object/from16 v12, v16

    .line 102
    if-nez v4, :cond_0

    .line 104
    move-object v4, v7

    .line 105
    move-object v7, v6

    .line 106
    move-object v6, v10

    .line 107
    move-object v10, v9

    .line 108
    move-object v9, v8

    .line 109
    move-object v8, v4

    .line 110
    move-object/from16 v4, p1

    .line 112
    invoke-static/range {v2 .. v11}, Landroidx/compose/material/l$b;->i(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 115
    move-object/from16 v27, v10

    .line 117
    move-object v10, v6

    .line 118
    move-object v6, v7

    .line 119
    move-object v7, v8

    .line 120
    move-object v8, v9

    .line 121
    move-object/from16 v9, v27

    .line 123
    :cond_0
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 126
    move-result v4

    .line 127
    if-nez v4, :cond_1

    .line 129
    iget v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 131
    move-object/from16 v14, p1

    .line 133
    invoke-interface {v14, v13}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 136
    move-result v15

    .line 137
    add-int/2addr v15, v4

    .line 138
    iput v15, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 140
    goto :goto_1

    .line 141
    :cond_1
    move-object/from16 v14, p1

    .line 143
    :goto_1
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    iget v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 148
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 151
    move-result v15

    .line 152
    add-int/2addr v15, v4

    .line 153
    iput v15, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 155
    iget v4, v7, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 157
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 160
    move-result v12

    .line 161
    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    .line 164
    move-result v4

    .line 165
    iput v4, v7, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 167
    add-int/lit8 v15, v19, 0x1

    .line 169
    move v14, v1

    .line 170
    move v4, v13

    .line 171
    move-wide/from16 v12, v17

    .line 173
    move-object/from16 v1, p2

    .line 175
    goto :goto_0

    .line 176
    :cond_2
    move-object/from16 v14, p1

    .line 178
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 181
    move-result v1

    .line 182
    if-nez v1, :cond_3

    .line 184
    iget v4, v0, Landroidx/compose/material/l$b;->b:F

    .line 186
    move-object v1, v2

    .line 187
    move-object v2, v3

    .line 188
    move-object v5, v10

    .line 189
    move-object v10, v11

    .line 190
    move-object v3, v14

    .line 191
    invoke-static/range {v1 .. v10}, Landroidx/compose/material/l$b;->i(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 194
    move-object v3, v2

    .line 195
    move-object v2, v1

    .line 196
    :cond_3
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 199
    move-result v1

    .line 200
    const v4, 0x7fffffff

    .line 203
    if-eq v1, v4, :cond_4

    .line 205
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 208
    move-result v1

    .line 209
    :goto_2
    move v5, v1

    .line 210
    goto :goto_3

    .line 211
    :cond_4
    iget v1, v9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 213
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 216
    move-result v4

    .line 217
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 220
    move-result v1

    .line 221
    goto :goto_2

    .line 222
    :goto_3
    iget v1, v3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 224
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 227
    move-result v3

    .line 228
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 231
    move-result v22

    .line 232
    iget v4, v0, Landroidx/compose/material/l$b;->a:F

    .line 234
    new-instance v1, Landroidx/compose/material/m;

    .line 236
    move-object/from16 v3, p1

    .line 238
    move-object v6, v8

    .line 239
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material/m;-><init>(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;)V

    .line 242
    const/16 v26, 0x0

    .line 244
    const/16 v23, 0x0

    .line 246
    const/16 v25, 0x4

    .line 248
    move-object/from16 v20, p1

    .line 250
    move-object/from16 v24, v1

    .line 252
    move/from16 v21, v5

    .line 254
    invoke-static/range {v20 .. v26}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 257
    move-result-object v1

    .line 258
    return-object v1
.end method
