.class final Landroidx/compose/material3/q4;
.super Ljava/lang/Object;
.source "ShortNavigationBar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/CenteredContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n150#2,3:542\n34#2,6:545\n153#2:551\n34#2,6:552\n150#2,3:558\n34#2,6:561\n153#2:567\n34#2,6:568\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/CenteredContentMeasurePolicy\n*L\n455#1:542,3\n455#1:545,6\n455#1:551\n464#1:552,6\n471#1:558,3\n471#1:561,6\n471#1:567\n493#1:568,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/material3/q4;",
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
        "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/CenteredContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n150#2,3:542\n34#2,6:545\n153#2:551\n34#2,6:552\n150#2,3:558\n34#2,6:561\n153#2:567\n34#2,6:568\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/CenteredContentMeasurePolicy\n*L\n455#1:542,3\n455#1:545,6\n455#1:551\n464#1:552,6\n471#1:558,3\n471#1:561,6\n471#1:567\n493#1:568,6\n*E\n"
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

.method public static synthetic f(Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/q4;->i(Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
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

.method private static final i(Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    iget p0, p0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 3
    move-object v0, p1

    .line 4
    check-cast v0, Ljava/util/Collection;

    .line 6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v4, p0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    move-object v3, p0

    .line 19
    check-cast v3, Landroidx/compose/ui/layout/t2;

    .line 21
    const/4 v7, 0x4

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v2, p2

    .line 26
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 29
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 32
    move-result p0

    .line 33
    add-int/2addr v4, p0

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 18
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
    new-instance v4, Landroidx/compose/material3/o4;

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
    new-instance v6, Lkotlin/jvm/internal/Ref$IntRef;

    .line 38
    invoke-direct {v6}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 41
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 44
    move-result v7

    .line 45
    const/4 v8, 0x0

    .line 46
    if-nez v7, :cond_1

    .line 48
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 53
    move-result v7

    .line 54
    invoke-direct {v1, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    move-object v7, v0

    .line 58
    check-cast v7, Ljava/util/Collection;

    .line 60
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 63
    move-result v7

    .line 64
    :goto_0
    if-ge v8, v7, :cond_8

    .line 66
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object v9

    .line 70
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 72
    sget-object v10, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 74
    invoke-virtual {v10, v2}, Landroidx/compose/ui/unit/c$a;->d(I)J

    .line 77
    move-result-wide v10

    .line 78
    invoke-static {v4, v5, v10, v11}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 81
    move-result-wide v10

    .line 82
    invoke-interface {v9, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 85
    move-result-object v9

    .line 86
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    add-int/lit8 v8, v8, 0x1

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    div-int v7, v3, v1

    .line 94
    invoke-static {v1, v3}, Landroidx/compose/material3/cy;->i(II)I

    .line 97
    move-result v9

    .line 98
    iput v9, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 100
    mul-int/lit8 v9, v9, 0x2

    .line 102
    sub-int v9, v3, v9

    .line 104
    div-int/2addr v9, v1

    .line 105
    move-object v1, v0

    .line 106
    check-cast v1, Ljava/util/Collection;

    .line 108
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 111
    move-result v10

    .line 112
    move v11, v8

    .line 113
    :goto_1
    if-ge v11, v10, :cond_4

    .line 115
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    move-result-object v12

    .line 119
    check-cast v12, Landroidx/compose/ui/layout/e1;

    .line 121
    invoke-interface {v12, v9}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 124
    move-result v12

    .line 125
    if-ge v2, v12, :cond_3

    .line 127
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 130
    move-result v2

    .line 131
    if-le v12, v2, :cond_2

    .line 133
    move v12, v2

    .line 134
    :cond_2
    move v2, v12

    .line 135
    :cond_3
    add-int/lit8 v11, v11, 0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_4
    new-instance v15, Ljava/util/ArrayList;

    .line 140
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 143
    move-result v10

    .line 144
    invoke-direct {v15, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 147
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 150
    move-result v1

    .line 151
    :goto_2
    if-ge v8, v1, :cond_7

    .line 153
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    move-result-object v10

    .line 157
    move-object v12, v10

    .line 158
    check-cast v12, Landroidx/compose/ui/layout/e1;

    .line 160
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 163
    move-result v10

    .line 164
    invoke-interface {v12, v10}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 167
    move-result v10

    .line 168
    if-ge v9, v10, :cond_6

    .line 170
    if-le v10, v7, :cond_5

    .line 172
    move v10, v7

    .line 173
    :cond_5
    iget v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 175
    sub-int v13, v10, v9

    .line 177
    div-int/lit8 v13, v13, 0x2

    .line 179
    sub-int/2addr v11, v13

    .line 180
    iput v11, v6, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 182
    goto :goto_3

    .line 183
    :cond_6
    move v10, v9

    .line 184
    :goto_3
    sget-object v11, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 186
    invoke-virtual {v11, v10, v2}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 189
    move-result-wide v10

    .line 190
    invoke-static {v4, v5, v10, v11}, Landroidx/compose/ui/unit/d;->g(JJ)J

    .line 193
    move-result-wide v13

    .line 194
    const/16 v17, 0x1

    .line 196
    move/from16 v16, v8

    .line 198
    invoke-static/range {v12 .. v17}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 201
    move-result v8

    .line 202
    goto :goto_2

    .line 203
    :cond_7
    move-object v1, v15

    .line 204
    :cond_8
    new-instance v4, Landroidx/compose/material3/p4;

    .line 206
    invoke-direct {v4, v6, v1}, Landroidx/compose/material3/p4;-><init>(Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;)V

    .line 209
    const/4 v6, 0x0

    .line 210
    move v1, v3

    .line 211
    const/4 v3, 0x0

    .line 212
    const/4 v5, 0x4

    .line 213
    move-object/from16 v0, p1

    .line 215
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 218
    move-result-object v0

    .line 219
    return-object v0
.end method
