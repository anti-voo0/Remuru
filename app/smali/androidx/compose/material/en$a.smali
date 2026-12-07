.class final Landroidx/compose/material/en$a;
.super Ljava/lang/Object;
.source "Tab.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/en;->p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n563#2,2:428\n34#2,6:430\n565#2:436\n563#2,2:438\n34#2,6:440\n565#2:446\n1#3:437\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n*L\n310#1:428,2\n310#1:430,6\n310#1:436\n320#1:438,2\n320#1:440,6\n320#1:446\n*E\n"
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
        "SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n563#2,2:428\n34#2,6:430\n565#2:436\n563#2,2:438\n34#2,6:440\n565#2:446\n1#3:437\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material/TabKt$TabBaselineLayout$2$1\n*L\n310#1:428,2\n310#1:430,6\n310#1:436\n320#1:438,2\n320#1:440,6\n320#1:446\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/en$a;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/en$a;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/en$a;->g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-static {p5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 11
    move-result p5

    .line 12
    invoke-static {p6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 15
    invoke-virtual {p6}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result p6

    .line 19
    move-object v0, p2

    .line 20
    move-object p2, p0

    .line 21
    move-object p0, p7

    .line 22
    move p7, p6

    .line 23
    move p6, p5

    .line 24
    move p5, p4

    .line 25
    move p4, p3

    .line 26
    move-object p3, p1

    .line 27
    move-object p1, v0

    .line 28
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/en;->C(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p2, p0

    .line 33
    move-object p3, p1

    .line 34
    move p5, p4

    .line 35
    move-object p0, p7

    .line 36
    if-eqz p2, :cond_1

    .line 38
    invoke-static {p0, p2, p5}, Landroidx/compose/material/en;->D(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    if-eqz p3, :cond_2

    .line 44
    invoke-static {p0, p3, p5}, Landroidx/compose/material/en;->D(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V

    .line 47
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 17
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
    iget-object v2, v0, Landroidx/compose/material/en$a;->a:Lkotlin/jvm/functions/Function2;

    .line 7
    const-string v3, "Collection contains no element matching the predicate."

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v2, :cond_2

    .line 13
    move-object v2, v1

    .line 14
    check-cast v2, Ljava/util/Collection;

    .line 16
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 19
    move-result v2

    .line 20
    move v6, v5

    .line 21
    :goto_0
    if-ge v6, v2, :cond_1

    .line 23
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v7

    .line 27
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 29
    invoke-static {v7}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 32
    move-result-object v8

    .line 33
    const-string v9, "text"

    .line 35
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result v8

    .line 39
    if-eqz v8, :cond_0

    .line 41
    const/4 v13, 0x0

    .line 42
    const/4 v14, 0x0

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v12, 0x0

    .line 45
    const/16 v15, 0xb

    .line 47
    const/16 v16, 0x0

    .line 49
    move-wide/from16 v9, p3

    .line 51
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 54
    move-result-wide v11

    .line 55
    invoke-interface {v7, v11, v12}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 58
    move-result-object v2

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-static {v3}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 66
    move-result-object v1

    .line 67
    throw v1

    .line 68
    :cond_2
    move-object v2, v4

    .line 69
    :goto_1
    iget-object v6, v0, Landroidx/compose/material/en$a;->b:Lkotlin/jvm/functions/Function2;

    .line 71
    if-eqz v6, :cond_5

    .line 73
    move-object v6, v1

    .line 74
    check-cast v6, Ljava/util/Collection;

    .line 76
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 79
    move-result v6

    .line 80
    move v7, v5

    .line 81
    :goto_2
    if-ge v7, v6, :cond_4

    .line 83
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v8

    .line 87
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 89
    invoke-static {v8}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 92
    move-result-object v9

    .line 93
    const-string v10, "icon"

    .line 95
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_3

    .line 101
    move-wide/from16 v9, p3

    .line 103
    invoke-interface {v8, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 106
    move-result-object v1

    .line 107
    goto :goto_3

    .line 108
    :cond_3
    move-wide/from16 v9, p3

    .line 110
    add-int/lit8 v7, v7, 0x1

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-static {v3}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 116
    move-result-object v1

    .line 117
    throw v1

    .line 118
    :cond_5
    move-object v1, v4

    .line 119
    :goto_3
    if-eqz v2, :cond_6

    .line 121
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 124
    move-result v3

    .line 125
    goto :goto_4

    .line 126
    :cond_6
    move v3, v5

    .line 127
    :goto_4
    if-eqz v1, :cond_7

    .line 129
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 132
    move-result v5

    .line 133
    :cond_7
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 136
    move-result v6

    .line 137
    if-eqz v2, :cond_8

    .line 139
    if-eqz v1, :cond_8

    .line 141
    invoke-static {}, Landroidx/compose/material/en;->A()F

    .line 144
    move-result v3

    .line 145
    :goto_5
    move-object/from16 v5, p1

    .line 147
    goto :goto_6

    .line 148
    :cond_8
    invoke-static {}, Landroidx/compose/material/en;->B()F

    .line 151
    move-result v3

    .line 152
    goto :goto_5

    .line 153
    :goto_6
    invoke-interface {v5, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 156
    move-result v7

    .line 157
    if-eqz v2, :cond_9

    .line 159
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 162
    move-result-object v3

    .line 163
    invoke-interface {v2, v3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 166
    move-result v3

    .line 167
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    move-result-object v3

    .line 171
    move-object v8, v3

    .line 172
    goto :goto_7

    .line 173
    :cond_9
    move-object v8, v4

    .line 174
    :goto_7
    if-eqz v2, :cond_a

    .line 176
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 179
    move-result-object v3

    .line 180
    invoke-interface {v2, v3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 183
    move-result v3

    .line 184
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    move-result-object v4

    .line 188
    :cond_a
    move-object v9, v4

    .line 189
    new-instance v10, Landroidx/compose/material/dn;

    .line 191
    move-object v4, v1

    .line 192
    move-object v3, v2

    .line 193
    move-object v2, v10

    .line 194
    invoke-direct/range {v2 .. v9}, Landroidx/compose/material/dn;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;)V

    .line 197
    const/4 v12, 0x0

    .line 198
    const/4 v9, 0x0

    .line 199
    const/4 v11, 0x4

    .line 200
    move v8, v7

    .line 201
    move v7, v6

    .line 202
    move-object/from16 v6, p1

    .line 204
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 207
    move-result-object v1

    .line 208
    return-object v1
.end method
