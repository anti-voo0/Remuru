.class public final Landroidx/compose/material3/carousel/b1;
.super Ljava/lang/Object;
.source "Strategy.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,653:1\n230#2,3:654\n34#2,6:657\n233#2:663\n286#2,3:664\n70#2,6:667\n289#2:673\n34#2,6:680\n34#2,6:686\n1557#3:674\n1628#3,3:675\n1863#3,2:678\n*S KotlinDebug\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n*L\n510#1:654,3\n510#1:657,6\n510#1:663\n528#1:664,3\n528#1:667,6\n528#1:673\n521#1:680,6\n549#1:686,6\n589#1:674\n589#1:675,3\n617#1:678,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\n\u001a%\u0010\u0005\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0008\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0006\u001a5\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a5\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0008\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000e\u001a?\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a-\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00032\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"\u001a\'\u0010\'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\'\u0010(\u001a/\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00120)*\u0008\u0012\u0004\u0012\u00020\u00120)2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008*\u0010+\u001a7\u00101\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u00081\u00102\u00a8\u00063"
    }
    d2 = {
        "",
        "Landroidx/compose/material3/carousel/p0;",
        "startKeylineSteps",
        "",
        "beforeContentPadding",
        "p",
        "(Ljava/util/List;F)F",
        "endKeylineSteps",
        "afterContentPadding",
        "m",
        "defaultKeylines",
        "carouselMainAxisSize",
        "itemSpacing",
        "o",
        "(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;",
        "l",
        "from",
        "contentPadding",
        "Landroidx/compose/material3/carousel/o0;",
        "pivot",
        "",
        "pivotIndex",
        "j",
        "(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;",
        "srcIndex",
        "dstIndex",
        "t",
        "(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;",
        "totalShiftDistance",
        "steps",
        "",
        "isShiftingLeft",
        "Landroidx/collection/w;",
        "q",
        "(FLjava/util/List;Z)Landroidx/collection/w;",
        "stepsCount",
        "shiftPoint",
        "interpolation",
        "Landroidx/compose/material3/carousel/x0;",
        "n",
        "(ILandroidx/collection/w;F)Landroidx/compose/material3/carousel/x0;",
        "",
        "s",
        "(Ljava/util/List;II)Ljava/util/List;",
        "outputMin",
        "outputMax",
        "inputMin",
        "inputMax",
        "value",
        "r",
        "(FFFFF)F",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,653:1\n230#2,3:654\n34#2,6:657\n233#2:663\n286#2,3:664\n70#2,6:667\n289#2:673\n34#2,6:680\n34#2,6:686\n1557#3:674\n1628#3,3:675\n1863#3,2:678\n*S KotlinDebug\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n*L\n510#1:654,3\n510#1:657,6\n510#1:663\n528#1:664,3\n528#1:667,6\n528#1:673\n521#1:680,6\n549#1:686,6\n589#1:674\n589#1:675,3\n617#1:678,2\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/material3/carousel/p0;IILandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/carousel/b1;->u(Landroidx/compose/material3/carousel/p0;IILandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/carousel/p0;FLandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/carousel/b1;->k(Landroidx/compose/material3/carousel/p0;FLandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/carousel/b1;->l(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Ljava/util/List;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/carousel/b1;->m(Ljava/util/List;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e(ILandroidx/collection/w;F)Landroidx/compose/material3/carousel/x0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/carousel/b1;->n(ILandroidx/collection/w;F)Landroidx/compose/material3/carousel/x0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/carousel/b1;->o(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Ljava/util/List;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/carousel/b1;->p(Ljava/util/List;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic h(FLjava/util/List;Z)Landroidx/collection/w;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/carousel/b1;->q(FLjava/util/List;Z)Landroidx/collection/w;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(FFFFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/carousel/b1;->r(FFFFF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final j(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    move v4, v3

    .line 18
    :goto_0
    if-ge v4, v2, :cond_1

    .line 20
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v5

    .line 24
    move-object v6, v5

    .line 25
    check-cast v6, Landroidx/compose/material3/carousel/o0;

    .line 27
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/o0;->n()Z

    .line 30
    move-result v6

    .line 31
    if-nez v6, :cond_0

    .line 33
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 36
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 42
    move-result v1

    .line 43
    int-to-float v1, v1

    .line 44
    div-float v1, p3, v1

    .line 46
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/material3/carousel/o0;->k()F

    .line 49
    move-result v2

    .line 50
    const/high16 v4, 0x40000000    # 2.0f

    .line 52
    div-float v4, v1, v4

    .line 54
    sub-float/2addr v2, v4

    .line 55
    add-float v2, v2, p3

    .line 57
    new-instance v4, Landroidx/compose/material3/carousel/a1;

    .line 59
    invoke-direct {v4, v0, v1}, Landroidx/compose/material3/carousel/a1;-><init>(Landroidx/compose/material3/carousel/p0;F)V

    .line 62
    move/from16 v1, p1

    .line 64
    move/from16 v5, p2

    .line 66
    move/from16 v6, p5

    .line 68
    invoke-static {v1, v5, v6, v2, v4}, Landroidx/compose/material3/carousel/q0;->b(FFIFLkotlin/jvm/functions/Function1;)Landroidx/compose/material3/carousel/p0;

    .line 71
    move-result-object v1

    .line 72
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 77
    move-result v4

    .line 78
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 81
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 84
    move-result v4

    .line 85
    :goto_1
    if-ge v3, v4, :cond_2

    .line 87
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v5

    .line 91
    move-object v6, v5

    .line 92
    check-cast v6, Landroidx/compose/material3/carousel/o0;

    .line 94
    invoke-virtual {v0, v3}, Landroidx/compose/material3/carousel/p0;->n(I)Landroidx/compose/material3/carousel/o0;

    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 101
    move-result v9

    .line 102
    const/16 v14, 0x7b

    .line 104
    const/4 v15, 0x0

    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const/4 v10, 0x0

    .line 108
    const/4 v11, 0x0

    .line 109
    const/4 v12, 0x0

    .line 110
    const/4 v13, 0x0

    .line 111
    invoke-static/range {v6 .. v15}, Landroidx/compose/material3/carousel/o0;->i(Landroidx/compose/material3/carousel/o0;FFFZZZFILjava/lang/Object;)Landroidx/compose/material3/carousel/o0;

    .line 114
    move-result-object v5

    .line 115
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 118
    add-int/lit8 v3, v3, 0x1

    .line 120
    goto :goto_1

    .line 121
    :cond_2
    new-instance v0, Landroidx/compose/material3/carousel/p0;

    .line 123
    invoke-direct {v0, v2}, Landroidx/compose/material3/carousel/p0;-><init>(Ljava/util/List;)V

    .line 126
    return-object v0
.end method

.method private static final k(Landroidx/compose/material3/carousel/p0;FLandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;
    .locals 5

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroidx/compose/material3/carousel/o0;

    .line 14
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 17
    move-result v3

    .line 18
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 21
    move-result v4

    .line 22
    sub-float/2addr v3, v4

    .line 23
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/o0;->n()Z

    .line 26
    move-result v2

    .line 27
    invoke-interface {p2, v3, v2}, Landroidx/compose/material3/carousel/r0;->a(FZ)V

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method

.method private static final l(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/p0;",
            "FFF)",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/p0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-virtual {p0, p1}, Landroidx/compose/material3/carousel/p0;->S(F)Z

    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_2

    .line 25
    cmpg-float v1, p3, v2

    .line 27
    if-nez v1, :cond_1

    .line 29
    return-object v0

    .line 30
    :cond_1
    neg-float v5, p3

    .line 31
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->B()Landroidx/compose/material3/carousel/o0;

    .line 34
    move-result-object v6

    .line 35
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->E()I

    .line 38
    move-result v7

    .line 39
    move-object v2, p0

    .line 40
    move v3, p1

    .line 41
    move v4, p2

    .line 42
    invoke-static/range {v2 .. v7}, Landroidx/compose/material3/carousel/b1;->j(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;

    .line 45
    move-result-object p0

    .line 46
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    return-object v0

    .line 50
    :cond_2
    move v3, p1

    .line 51
    move v4, p2

    .line 52
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->E()I

    .line 55
    move-result p1

    .line 56
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->G()I

    .line 59
    move-result p2

    .line 60
    sub-int p1, p2, p1

    .line 62
    const/4 v1, 0x0

    .line 63
    if-gtz p1, :cond_3

    .line 65
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->B()Landroidx/compose/material3/carousel/o0;

    .line 68
    move-result-object v5

    .line 69
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/o0;->j()F

    .line 72
    move-result v5

    .line 73
    cmpl-float v5, v5, v2

    .line 75
    if-lez v5, :cond_3

    .line 77
    invoke-static {p0, v1, v1, v3, v4}, Landroidx/compose/material3/carousel/b1;->t(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;

    .line 80
    move-result-object p0

    .line 81
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    return-object v0

    .line 85
    :cond_3
    move v5, v1

    .line 86
    :goto_0
    if-ge v5, p1, :cond_5

    .line 88
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 91
    move-result-object v6

    .line 92
    check-cast v6, Landroidx/compose/material3/carousel/p0;

    .line 94
    sub-int v7, p2, v5

    .line 96
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 99
    move-result v8

    .line 100
    if-ge v7, v8, :cond_4

    .line 102
    add-int/lit8 v7, v7, 0x1

    .line 104
    invoke-virtual {p0, v7}, Landroidx/compose/material3/carousel/p0;->n(I)Landroidx/compose/material3/carousel/o0;

    .line 107
    move-result-object v7

    .line 108
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 111
    move-result v7

    .line 112
    invoke-virtual {v6, v7}, Landroidx/compose/material3/carousel/p0;->U(F)I

    .line 115
    move-result v7

    .line 116
    add-int/lit8 v7, v7, 0x1

    .line 118
    goto :goto_1

    .line 119
    :cond_4
    move v7, v1

    .line 120
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->G()I

    .line 123
    move-result v8

    .line 124
    invoke-static {v6, v8, v7, v3, v4}, Landroidx/compose/material3/carousel/b1;->t(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;

    .line 127
    move-result-object v6

    .line 128
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    add-int/lit8 v5, v5, 0x1

    .line 133
    goto :goto_0

    .line 134
    :cond_5
    cmpg-float p0, p3, v2

    .line 136
    if-nez p0, :cond_6

    .line 138
    return-object v0

    .line 139
    :cond_6
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 142
    move-result p0

    .line 143
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Landroidx/compose/material3/carousel/p0;

    .line 149
    neg-float v6, p3

    .line 150
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 153
    move-result-object p2

    .line 154
    check-cast p2, Landroidx/compose/material3/carousel/p0;

    .line 156
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/p0;->B()Landroidx/compose/material3/carousel/o0;

    .line 159
    move-result-object v7

    .line 160
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 163
    move-result-object p2

    .line 164
    check-cast p2, Landroidx/compose/material3/carousel/p0;

    .line 166
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/p0;->E()I

    .line 169
    move-result v8

    .line 170
    move v5, v4

    .line 171
    move v4, v3

    .line 172
    move-object v3, p1

    .line 173
    invoke-static/range {v3 .. v8}, Landroidx/compose/material3/carousel/b1;->j(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;

    .line 176
    move-result-object p1

    .line 177
    invoke-interface {v0, p0, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 180
    return-object v0
.end method

.method private static final m(Ljava/util/List;F)F
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/p0;",
            ">;F)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 15
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/compose/material3/carousel/o0;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 24
    move-result v0

    .line 25
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/util/List;

    .line 31
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Landroidx/compose/material3/carousel/o0;

    .line 37
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 40
    move-result p0

    .line 41
    sub-float/2addr v0, p0

    .line 42
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 45
    move-result p0

    .line 46
    return p0
.end method

.method private static final n(ILandroidx/collection/w;F)Landroidx/compose/material3/carousel/x0;
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroidx/collection/w;->w(I)F

    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-static {v2, p0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object p0

    .line 15
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v2, :cond_1

    .line 22
    move-object v2, p0

    .line 23
    check-cast v2, Lkotlin/collections/IntIterator;

    .line 25
    invoke-virtual {v2}, Lkotlin/collections/IntIterator;->b()I

    .line 28
    move-result v2

    .line 29
    invoke-virtual {p1, v2}, Landroidx/collection/w;->w(I)F

    .line 32
    move-result v4

    .line 33
    cmpg-float v5, p2, v4

    .line 35
    if-gtz v5, :cond_0

    .line 37
    new-instance p0, Landroidx/compose/material3/carousel/x0;

    .line 39
    add-int/lit8 p1, v2, -0x1

    .line 41
    const/high16 v0, 0x3f800000    # 1.0f

    .line 43
    invoke-static {v3, v0, v1, v4, p2}, Landroidx/compose/material3/carousel/b1;->r(FFFFF)F

    .line 46
    move-result p2

    .line 47
    invoke-direct {p0, p1, v2, p2}, Landroidx/compose/material3/carousel/x0;-><init>(IIF)V

    .line 50
    return-object p0

    .line 51
    :cond_0
    move v1, v4

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance p0, Landroidx/compose/material3/carousel/x0;

    .line 55
    invoke-direct {p0, v0, v0, v3}, Landroidx/compose/material3/carousel/x0;-><init>(IIF)V

    .line 58
    return-object p0
.end method

.method private static final o(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/p0;",
            "FFF)",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/p0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->Q()Z

    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v1, :cond_2

    .line 25
    cmpg-float v1, p3, v2

    .line 27
    if-nez v1, :cond_1

    .line 29
    return-object v0

    .line 30
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->q()I

    .line 37
    move-result v7

    .line 38
    move-object v2, p0

    .line 39
    move v3, p1

    .line 40
    move v4, p2

    .line 41
    move v5, p3

    .line 42
    invoke-static/range {v2 .. v7}, Landroidx/compose/material3/carousel/b1;->j(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;

    .line 45
    move-result-object p0

    .line 46
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 49
    return-object v0

    .line 50
    :cond_2
    move v3, p1

    .line 51
    move v4, p2

    .line 52
    move v5, p3

    .line 53
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->t()I

    .line 56
    move-result p1

    .line 57
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->q()I

    .line 60
    move-result p2

    .line 61
    sub-int/2addr p2, p1

    .line 62
    const/4 p3, 0x0

    .line 63
    if-gtz p2, :cond_3

    .line 65
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/o0;->j()F

    .line 72
    move-result v1

    .line 73
    cmpl-float v1, v1, v2

    .line 75
    if-lez v1, :cond_3

    .line 77
    invoke-static {p0, p3, p3, v3, v4}, Landroidx/compose/material3/carousel/b1;->t(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;

    .line 80
    move-result-object p0

    .line 81
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    return-object v0

    .line 85
    :cond_3
    :goto_0
    if-ge p3, p2, :cond_5

    .line 87
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Landroidx/compose/material3/carousel/p0;

    .line 93
    add-int v6, p1, p3

    .line 95
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 98
    move-result v7

    .line 99
    if-lez v6, :cond_4

    .line 101
    add-int/lit8 v6, v6, -0x1

    .line 103
    invoke-virtual {p0, v6}, Landroidx/compose/material3/carousel/p0;->n(I)Landroidx/compose/material3/carousel/o0;

    .line 106
    move-result-object v6

    .line 107
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 110
    move-result v6

    .line 111
    invoke-virtual {v1, v6}, Landroidx/compose/material3/carousel/p0;->m(F)I

    .line 114
    move-result v6

    .line 115
    add-int/lit8 v7, v6, -0x1

    .line 117
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->t()I

    .line 120
    move-result v6

    .line 121
    invoke-static {v1, v6, v7, v3, v4}, Landroidx/compose/material3/carousel/b1;->t(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;

    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    add-int/lit8 p3, p3, 0x1

    .line 130
    goto :goto_0

    .line 131
    :cond_5
    cmpg-float p0, v5, v2

    .line 133
    if-nez p0, :cond_6

    .line 135
    return-object v0

    .line 136
    :cond_6
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 139
    move-result p0

    .line 140
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Landroidx/compose/material3/carousel/p0;

    .line 146
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Landroidx/compose/material3/carousel/p0;

    .line 152
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 155
    move-result-object v7

    .line 156
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 159
    move-result-object p2

    .line 160
    check-cast p2, Landroidx/compose/material3/carousel/p0;

    .line 162
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/p0;->q()I

    .line 165
    move-result v8

    .line 166
    move v6, v5

    .line 167
    move v5, v4

    .line 168
    move v4, v3

    .line 169
    move-object v3, p1

    .line 170
    invoke-static/range {v3 .. v8}, Landroidx/compose/material3/carousel/b1;->j(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;

    .line 173
    move-result-object p1

    .line 174
    invoke-interface {v0, p0, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 177
    return-object v0
.end method

.method private static final p(Ljava/util/List;F)F
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/p0;",
            ">;F)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 15
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/compose/material3/carousel/o0;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 24
    move-result v0

    .line 25
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Ljava/util/List;

    .line 31
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Landroidx/compose/material3/carousel/o0;

    .line 37
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 40
    move-result p0

    .line 41
    sub-float/2addr v0, p0

    .line 42
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 45
    move-result p0

    .line 46
    return p0
.end method

.method private static final q(FLjava/util/List;Z)Landroidx/collection/w;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/p0;",
            ">;Z)",
            "Landroidx/collection/w;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Landroidx/collection/x;->j(F)Landroidx/collection/s1;

    .line 5
    move-result-object v1

    .line 6
    cmpg-float v0, p0, v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return-object v1

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    goto/16 :goto_3

    .line 19
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-static {v2, v0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 27
    move-result-object v0

    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 30
    const/16 v3, 0xa

    .line 32
    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 35
    move-result v3

    .line 36
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_4

    .line 49
    move-object v3, v0

    .line 50
    check-cast v3, Lkotlin/collections/IntIterator;

    .line 52
    invoke-virtual {v3}, Lkotlin/collections/IntIterator;->b()I

    .line 55
    move-result v3

    .line 56
    add-int/lit8 v4, v3, -0x1

    .line 58
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v5

    .line 62
    check-cast v5, Landroidx/compose/material3/carousel/p0;

    .line 64
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Landroidx/compose/material3/carousel/p0;

    .line 70
    if-eqz p2, :cond_2

    .line 72
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Landroidx/compose/material3/carousel/o0;

    .line 78
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 81
    move-result v6

    .line 82
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Landroidx/compose/material3/carousel/o0;

    .line 88
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 91
    move-result v5

    .line 92
    sub-float/2addr v6, v5

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 97
    move-result-object v5

    .line 98
    check-cast v5, Landroidx/compose/material3/carousel/o0;

    .line 100
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 103
    move-result v5

    .line 104
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 107
    move-result-object v6

    .line 108
    check-cast v6, Landroidx/compose/material3/carousel/o0;

    .line 110
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 113
    move-result v6

    .line 114
    sub-float v6, v5, v6

    .line 116
    :goto_1
    div-float/2addr v6, p0

    .line 117
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 120
    move-result v5

    .line 121
    if-ne v3, v5, :cond_3

    .line 123
    const/high16 v3, 0x3f800000    # 1.0f

    .line 125
    goto :goto_2

    .line 126
    :cond_3
    invoke-virtual {v1, v4}, Landroidx/collection/w;->w(I)F

    .line 129
    move-result v3

    .line 130
    add-float/2addr v3, v6

    .line 131
    :goto_2
    invoke-virtual {v1, v3}, Landroidx/collection/s1;->b0(F)Z

    .line 134
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 136
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 139
    goto :goto_0

    .line 140
    :cond_4
    :goto_3
    return-object v1
.end method

.method private static final r(FFFFF)F
    .locals 1

    .prologue
    .line 1
    cmpg-float v0, p4, p2

    .line 3
    if-gtz v0, :cond_0

    .line 5
    return p0

    .line 6
    :cond_0
    cmpl-float v0, p4, p3

    .line 8
    if-ltz v0, :cond_1

    .line 10
    return p1

    .line 11
    :cond_1
    sub-float/2addr p4, p2

    .line 12
    sub-float/2addr p3, p2

    .line 13
    div-float/2addr p4, p3

    .line 14
    invoke-static {p0, p1, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method private static final s(Ljava/util/List;II)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/o0;",
            ">;II)",
            "Ljava/util/List<",
            "Landroidx/compose/material3/carousel/o0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/material3/carousel/o0;

    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 10
    invoke-interface {p0, p2, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 13
    return-object p0
.end method

.method private static final t(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;
    .locals 3

    .prologue
    .line 1
    if-le p1, p2, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, -0x1

    .line 6
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/compose/material3/carousel/p0;->n(I)Landroidx/compose/material3/carousel/o0;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0, p1}, Landroidx/compose/material3/carousel/p0;->n(I)Landroidx/compose/material3/carousel/o0;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/o0;->j()F

    .line 21
    move-result v2

    .line 22
    sub-float/2addr v1, v2

    .line 23
    add-float/2addr v1, p4

    .line 24
    int-to-float v2, v0

    .line 25
    mul-float/2addr v1, v2

    .line 26
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->J()I

    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v0

    .line 31
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/p0;->I()Landroidx/compose/material3/carousel/o0;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->k()F

    .line 38
    move-result v0

    .line 39
    add-float/2addr v0, v1

    .line 40
    new-instance v1, Landroidx/compose/material3/carousel/z0;

    .line 42
    invoke-direct {v1, p0, p1, p2}, Landroidx/compose/material3/carousel/z0;-><init>(Landroidx/compose/material3/carousel/p0;II)V

    .line 45
    invoke-static {p3, p4, v2, v0, v1}, Landroidx/compose/material3/carousel/q0;->b(FFIFLkotlin/jvm/functions/Function1;)Landroidx/compose/material3/carousel/p0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method private static final u(Landroidx/compose/material3/carousel/p0;IILandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->d6(Ljava/util/Collection;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/carousel/b1;->s(Ljava/util/List;II)Ljava/util/List;

    .line 8
    move-object p1, p0

    .line 9
    check-cast p1, Ljava/util/Collection;

    .line 11
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x0

    .line 16
    :goto_0
    if-ge p2, p1, :cond_0

    .line 18
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroidx/compose/material3/carousel/o0;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->n()Z

    .line 31
    move-result v0

    .line 32
    invoke-interface {p3, v1, v0}, Landroidx/compose/material3/carousel/r0;->a(FZ)V

    .line 35
    add-int/lit8 p2, p2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
.end method
