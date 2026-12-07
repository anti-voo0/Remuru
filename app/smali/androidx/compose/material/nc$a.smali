.class final Landroidx/compose/material/nc$a;
.super Ljava/lang/Object;
.source "ListItem.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/nc;->g(Ljava/util/List;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n150#2,3:445\n34#2,6:448\n153#2:454\n269#2,3:455\n34#2,6:458\n272#2:464\n70#2,6:465\n70#2,6:471\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n*L\n368#1:445,3\n368#1:448,6\n368#1:454\n371#1:455,3\n371#1:458,6\n371#1:464\n374#1:465,6\n386#1:471,6\n*E\n"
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
        "SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n150#2,3:445\n34#2,6:448\n153#2:454\n269#2,3:455\n34#2,6:458\n272#2:464\n70#2,6:465\n70#2,6:471\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material/ListItemKt$BaselinesOffsetColumn$1$1\n*L\n368#1:445,3\n368#1:448,6\n368#1:454\n371#1:455,3\n371#1:458,6\n371#1:464\n374#1:465,6\n386#1:471,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/unit/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/ui/unit/i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/nc$a;->a:Ljava/util/List;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method public static synthetic f(Ljava/util/List;[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/nc$a;->g(Ljava/util/List;[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/util/List;[ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    move-object v4, v2

    .line 16
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 18
    aget v6, p1, v1

    .line 20
    const/4 v8, 0x4

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v3, p2

    .line 25
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 15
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
    move-object/from16 v0, p2

    .line 3
    const/4 v5, 0x0

    .line 4
    const v6, 0x7fffffff

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v7, 0x3

    .line 10
    const/4 v8, 0x0

    .line 11
    move-wide/from16 v1, p3

    .line 13
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 16
    move-result-wide v10

    .line 17
    new-instance v12, Ljava/util/ArrayList;

    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    move-result v1

    .line 23
    invoke-direct {v12, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Ljava/util/Collection;

    .line 29
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x0

    .line 34
    move v13, v2

    .line 35
    :goto_0
    if-ge v13, v1, :cond_0

    .line 37
    invoke-interface {v0, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    move-result-object v3

    .line 41
    move-object v9, v3

    .line 42
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 44
    const/4 v14, 0x1

    .line 45
    invoke-static/range {v9 .. v14}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 48
    move-result v13

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 57
    move-result v1

    .line 58
    move v3, v2

    .line 59
    :goto_1
    if-ge v3, v1, :cond_1

    .line 61
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 67
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 70
    move-result v0

    .line 71
    invoke-virtual {v4}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 74
    move-result v4

    .line 75
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 78
    move-result v0

    .line 79
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    move-result-object v0

    .line 83
    add-int/lit8 v3, v3, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 89
    move-result v5

    .line 90
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 93
    move-result v0

    .line 94
    new-array v0, v0, [I

    .line 96
    iget-object v1, p0, Landroidx/compose/material/nc$a;->a:Ljava/util/List;

    .line 98
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 101
    move-result v3

    .line 102
    move v4, v2

    .line 103
    move v6, v4

    .line 104
    :goto_2
    if-ge v4, v3, :cond_3

    .line 106
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    move-result-object v7

    .line 110
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 112
    if-lez v4, :cond_2

    .line 114
    add-int/lit8 v8, v4, -0x1

    .line 116
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 119
    move-result-object v9

    .line 120
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 122
    invoke-virtual {v9}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 125
    move-result v9

    .line 126
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 129
    move-result-object v8

    .line 130
    check-cast v8, Landroidx/compose/ui/layout/t2;

    .line 132
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 135
    move-result-object v10

    .line 136
    invoke-interface {v8, v10}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 139
    move-result v8

    .line 140
    sub-int/2addr v9, v8

    .line 141
    goto :goto_3

    .line 142
    :cond_2
    move v9, v2

    .line 143
    :goto_3
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    move-result-object v8

    .line 147
    check-cast v8, Landroidx/compose/ui/unit/i;

    .line 149
    invoke-virtual {v8}, Landroidx/compose/ui/unit/i;->u()F

    .line 152
    move-result v8

    .line 153
    move-object/from16 v10, p1

    .line 155
    invoke-interface {v10, v8}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 158
    move-result v8

    .line 159
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 162
    move-result-object v11

    .line 163
    invoke-interface {v7, v11}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 166
    move-result v11

    .line 167
    sub-int/2addr v8, v11

    .line 168
    sub-int/2addr v8, v9

    .line 169
    invoke-static {v2, v8}, Ljava/lang/Math;->max(II)I

    .line 172
    move-result v8

    .line 173
    add-int v9, v8, v6

    .line 175
    aput v9, v0, v4

    .line 177
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 180
    move-result v7

    .line 181
    add-int/2addr v7, v8

    .line 182
    add-int/2addr v6, v7

    .line 183
    add-int/lit8 v4, v4, 0x1

    .line 185
    goto :goto_2

    .line 186
    :cond_3
    move-object/from16 v10, p1

    .line 188
    new-instance v8, Landroidx/compose/material/mc;

    .line 190
    invoke-direct {v8, v12, v0}, Landroidx/compose/material/mc;-><init>(Ljava/util/List;[I)V

    .line 193
    const/4 v10, 0x0

    .line 194
    const/4 v7, 0x0

    .line 195
    const/4 v9, 0x4

    .line 196
    move-object/from16 v4, p1

    .line 198
    invoke-static/range {v4 .. v10}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 201
    move-result-object v0

    .line 202
    return-object v0
.end method
