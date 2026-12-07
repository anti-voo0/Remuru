.class final Landroidx/compose/material3/i$b;
.super Ljava/lang/Object;
.source "AlertDialog.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i;->k(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n34#2,6:514\n70#2,4:520\n70#2,6:524\n75#2:530\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n417#1:514,6\n444#1:520,4\n460#1:524,6\n444#1:530\n*E\n"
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
        "SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,513:1\n34#2,6:514\n70#2,4:520\n70#2,6:524\n75#2:530\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\nandroidx/compose/material3/AlertDialogKt$AlertDialogFlowRow$1$1\n*L\n417#1:514,6\n444#1:520,4\n460#1:524,6\n444#1:530\n*E\n"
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
    iput p1, p0, Landroidx/compose/material3/i$b;->a:F

    .line 3
    iput p2, p0, Landroidx/compose/material3/i$b;->b:F

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic f(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/i$b;->h(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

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
    .locals 19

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
    new-array v9, v5, [I

    .line 26
    move v6, v2

    .line 27
    :goto_1
    if-ge v6, v5, :cond_1

    .line 29
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v7

    .line 33
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 35
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 38
    move-result v7

    .line 39
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 42
    move-result v8

    .line 43
    if-ge v6, v8, :cond_0

    .line 45
    invoke-interface/range {p1 .. p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 48
    move-result v8

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    move v8, v2

    .line 51
    :goto_2
    add-int/2addr v7, v8

    .line 52
    aput v7, v9, v6

    .line 54
    add-int/lit8 v6, v6, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    sget-object v6, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 59
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/t;->o()Landroidx/compose/foundation/layout/t$e;

    .line 62
    move-result-object v6

    .line 63
    new-array v11, v5, [I

    .line 65
    invoke-interface/range {p1 .. p1}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 68
    move-result-object v10

    .line 69
    move-object/from16 v7, p1

    .line 71
    move/from16 v8, p3

    .line 73
    invoke-interface/range {v6 .. v11}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 76
    move-object v5, v4

    .line 77
    check-cast v5, Ljava/util/Collection;

    .line 79
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 82
    move-result v5

    .line 83
    move v6, v2

    .line 84
    :goto_3
    if-ge v6, v5, :cond_2

    .line 86
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    move-result-object v7

    .line 90
    move-object v13, v7

    .line 91
    check-cast v13, Landroidx/compose/ui/layout/t2;

    .line 93
    aget v14, v11, v6

    .line 95
    move-object/from16 v7, p4

    .line 97
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    move-result-object v8

    .line 101
    check-cast v8, Ljava/lang/Number;

    .line 103
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 106
    move-result v15

    .line 107
    const/16 v18, 0x0

    .line 109
    const/16 v16, 0x0

    .line 111
    const/16 v17, 0x4

    .line 113
    move-object/from16 v12, p5

    .line 115
    invoke-static/range {v12 .. v18}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 118
    add-int/lit8 v6, v6, 0x1

    .line 120
    goto :goto_3

    .line 121
    :cond_2
    move-object/from16 v7, p4

    .line 123
    add-int/lit8 v3, v3, 0x1

    .line 125
    goto :goto_0

    .line 126
    :cond_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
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
    .locals 26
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
    iget v13, v0, Landroidx/compose/material3/i$b;->a:F

    .line 47
    move-object v10, v5

    .line 48
    iget v5, v0, Landroidx/compose/material3/i$b;->b:F

    .line 50
    move-object v4, v1

    .line 51
    check-cast v4, Ljava/util/Collection;

    .line 53
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 56
    move-result v4

    .line 57
    const/4 v12, 0x0

    .line 58
    :goto_0
    if-ge v12, v4, :cond_2

    .line 60
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v14

    .line 64
    check-cast v14, Landroidx/compose/ui/layout/e1;

    .line 66
    move-object/from16 v17, v2

    .line 68
    move-wide/from16 v1, p3

    .line 70
    invoke-interface {v14, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 73
    move-result-object v16

    .line 74
    move-wide v14, v1

    .line 75
    move v1, v12

    .line 76
    move-object/from16 v12, p1

    .line 78
    invoke-static/range {v10 .. v16}, Landroidx/compose/material3/i$b;->g(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FJLandroidx/compose/ui/layout/t2;)Z

    .line 81
    move-result v2

    .line 82
    move-object/from16 v12, v16

    .line 84
    if-nez v2, :cond_0

    .line 86
    move-object v2, v7

    .line 87
    move-object v7, v6

    .line 88
    move-object v6, v10

    .line 89
    move-object v10, v9

    .line 90
    move-object v9, v8

    .line 91
    move-object v8, v2

    .line 92
    move v14, v4

    .line 93
    move-object/from16 v2, v17

    .line 95
    move-object/from16 v4, p1

    .line 97
    invoke-static/range {v2 .. v11}, Landroidx/compose/material3/i$b;->i(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 100
    move-object/from16 v25, v10

    .line 102
    move-object v10, v6

    .line 103
    move-object v6, v7

    .line 104
    move-object v7, v8

    .line 105
    move-object v8, v9

    .line 106
    move-object/from16 v9, v25

    .line 108
    goto :goto_1

    .line 109
    :cond_0
    move v14, v4

    .line 110
    move-object/from16 v2, v17

    .line 112
    :goto_1
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 115
    move-result v4

    .line 116
    if-nez v4, :cond_1

    .line 118
    iget v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 120
    move-object/from16 v15, p1

    .line 122
    invoke-interface {v15, v13}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 125
    move-result v16

    .line 126
    add-int v4, v16, v4

    .line 128
    iput v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 130
    goto :goto_2

    .line 131
    :cond_1
    move-object/from16 v15, p1

    .line 133
    :goto_2
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    iget v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 138
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 141
    move-result v16

    .line 142
    add-int v4, v16, v4

    .line 144
    iput v4, v11, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 146
    iget v4, v7, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 148
    invoke-virtual {v12}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 151
    move-result v12

    .line 152
    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    .line 155
    move-result v4

    .line 156
    iput v4, v7, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 158
    add-int/lit8 v12, v1, 0x1

    .line 160
    move-object/from16 v1, p2

    .line 162
    move v4, v14

    .line 163
    goto :goto_0

    .line 164
    :cond_2
    move-object/from16 v15, p1

    .line 166
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_3

    .line 172
    iget v4, v0, Landroidx/compose/material3/i$b;->b:F

    .line 174
    move-object v1, v2

    .line 175
    move-object v2, v3

    .line 176
    move-object v5, v10

    .line 177
    move-object v10, v11

    .line 178
    move-object v3, v15

    .line 179
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/i$b;->i(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/h1;FLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 182
    move-object v3, v2

    .line 183
    move-object v2, v1

    .line 184
    :cond_3
    iget v1, v9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 186
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 189
    move-result v4

    .line 190
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 193
    move-result v19

    .line 194
    iget v1, v3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 196
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 199
    move-result v3

    .line 200
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 203
    move-result v20

    .line 204
    iget v4, v0, Landroidx/compose/material3/i$b;->a:F

    .line 206
    new-instance v1, Landroidx/compose/material3/j;

    .line 208
    move-object/from16 v3, p1

    .line 210
    move-object v6, v8

    .line 211
    move/from16 v5, v19

    .line 213
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material3/j;-><init>(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;)V

    .line 216
    const/16 v24, 0x0

    .line 218
    const/16 v21, 0x0

    .line 220
    const/16 v23, 0x4

    .line 222
    move-object/from16 v18, p1

    .line 224
    move-object/from16 v22, v1

    .line 226
    invoke-static/range {v18 .. v24}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 229
    move-result-object v1

    .line 230
    return-object v1
.end method
