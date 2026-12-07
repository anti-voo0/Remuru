.class final Landroidx/compose/material3/xe;
.super Ljava/lang/Object;
.source "ShortNavigationBar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n150#2,3:542\n34#2,6:545\n153#2:551\n34#2,6:552\n150#2,3:558\n34#2,6:561\n153#2:567\n34#2,6:568\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n*L\n402#1:542,3\n402#1:545,6\n402#1:551\n407#1:552,6\n416#1:558,3\n416#1:561,6\n416#1:567\n428#1:568,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/material3/xe;",
        "Landroidx/compose/ui/layout/f1;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n150#2,3:542\n34#2,6:545\n153#2:551\n34#2,6:552\n150#2,3:558\n34#2,6:561\n153#2:567\n34#2,6:568\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n*L\n402#1:542,3\n402#1:545,6\n402#1:551\n407#1:552,6\n416#1:558,3\n416#1:561,6\n416#1:567\n428#1:568,6\n*E\n"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static f(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic g(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/xe;->i(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final i(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 9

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
    move v4, v1

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    move-object v3, v2

    .line 17
    check-cast v3, Landroidx/compose/ui/layout/t2;

    .line 19
    const/4 v7, 0x4

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v2, p1

    .line 24
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 27
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 30
    move-result p1

    .line 31
    add-int/2addr v4, p1

    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 34
    move-object p1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 17
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 6
    move-result v3

    .line 7
    move-wide/from16 v4, p3

    .line 9
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 12
    move-result v2

    .line 13
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    move-result v1

    .line 17
    const/4 v6, 0x1

    .line 18
    if-ge v1, v6, :cond_0

    .line 20
    new-instance v4, Landroidx/compose/material3/ve;

    .line 22
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 25
    const/4 v6, 0x0

    .line 26
    move v1, v3

    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v5, 0x4

    .line 29
    move-object/from16 v0, p1

    .line 31
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    :cond_0
    move/from16 v16, v3

    .line 38
    move v3, v1

    .line 39
    move/from16 v1, v16

    .line 41
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 44
    move-result v6

    .line 45
    const/4 v7, 0x0

    .line 46
    if-nez v6, :cond_1

    .line 48
    new-instance v3, Ljava/util/ArrayList;

    .line 50
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 53
    move-result v6

    .line 54
    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    move-object v6, v0

    .line 58
    check-cast v6, Ljava/util/Collection;

    .line 60
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 63
    move-result v6

    .line 64
    :goto_0
    if-ge v7, v6, :cond_6

    .line 66
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v8

    .line 70
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 72
    sget-object v9, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 74
    invoke-virtual {v9, v2}, Landroidx/compose/ui/unit/c$a;->d(I)J

    .line 77
    move-result-wide v9

    .line 78
    invoke-static {v4, v5, v9, v10}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 81
    move-result-wide v9

    .line 82
    invoke-interface {v8, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    add-int/lit8 v7, v7, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    div-int v3, v1, v3

    .line 94
    move-object v6, v0

    .line 95
    check-cast v6, Ljava/util/Collection;

    .line 97
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 100
    move-result v8

    .line 101
    move v9, v7

    .line 102
    :goto_1
    if-ge v9, v8, :cond_4

    .line 104
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    move-result-object v10

    .line 108
    check-cast v10, Landroidx/compose/ui/layout/e1;

    .line 110
    invoke-interface {v10, v3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 113
    move-result v10

    .line 114
    if-ge v2, v10, :cond_3

    .line 116
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 119
    move-result v2

    .line 120
    if-le v10, v2, :cond_2

    .line 122
    move v10, v2

    .line 123
    :cond_2
    move v2, v10

    .line 124
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_4
    new-instance v13, Ljava/util/ArrayList;

    .line 129
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 132
    move-result v8

    .line 133
    invoke-direct {v13, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 136
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 139
    move-result v6

    .line 140
    move v14, v7

    .line 141
    :goto_2
    if-ge v14, v6, :cond_5

    .line 143
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    move-result-object v7

    .line 147
    move-object v10, v7

    .line 148
    check-cast v10, Landroidx/compose/ui/layout/e1;

    .line 150
    sget-object v7, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 152
    invoke-virtual {v7, v3, v2}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 155
    move-result-wide v7

    .line 156
    invoke-static {v4, v5, v7, v8}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 159
    move-result-wide v11

    .line 160
    const/4 v15, 0x1

    .line 161
    invoke-static/range {v10 .. v15}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 164
    move-result v14

    .line 165
    goto :goto_2

    .line 166
    :cond_5
    move-object v3, v13

    .line 167
    :cond_6
    new-instance v4, Landroidx/compose/material3/we;

    .line 169
    invoke-direct {v4, v3}, Landroidx/compose/material3/we;-><init>(Ljava/util/List;)V

    .line 172
    const/4 v6, 0x0

    .line 173
    const/4 v3, 0x0

    .line 174
    const/4 v5, 0x4

    .line 175
    move-object/from16 v0, p1

    .line 177
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 180
    move-result-object v0

    .line 181
    return-object v0
.end method
