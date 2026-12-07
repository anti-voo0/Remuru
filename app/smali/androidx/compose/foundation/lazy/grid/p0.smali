.class public final Landroidx/compose/foundation/lazy/grid/p0;
.super Ljava/lang/Object;
.source "LazyGridLayoutInfo.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,162:1\n59#2:163\n54#2:165\n59#2:167\n54#2:169\n90#3:164\n85#3:166\n90#3:168\n85#3:170\n*S KotlinDebug\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n*L\n120#1:163\n122#1:165\n138#1:167\n138#1:169\n120#1:164\n122#1:166\n138#1:168\n138#1:170\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0003\"\u0018\u0010\u0008\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0007\u0010\u0003\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "",
        "d",
        "(Landroidx/compose/foundation/lazy/grid/o0;)I",
        "a",
        "c",
        "singleAxisViewportSize",
        "b",
        "firstVisibleItemLineIndex",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyGridLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,162:1\n59#2:163\n54#2:165\n59#2:167\n54#2:169\n90#3:164\n85#3:166\n90#3:168\n85#3:170\n*S KotlinDebug\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n*L\n120#1:163\n122#1:165\n138#1:167\n138#1:169\n120#1:164\n122#1:166\n138#1:168\n138#1:170\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/lazy/grid/o0;)I
    .locals 4
    .param p0    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->c()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 20
    move-result v0

    .line 21
    int-to-float v0, v0

    .line 22
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->k()I

    .line 25
    move-result v2

    .line 26
    int-to-float v2, v2

    .line 27
    div-float/2addr v0, v2

    .line 28
    float-to-double v2, v0

    .line 29
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 32
    move-result-wide v2

    .line 33
    double-to-float v0, v2

    .line 34
    float-to-int v0, v0

    .line 35
    invoke-static {p0}, Landroidx/compose/foundation/lazy/grid/p0;->d(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 38
    move-result v2

    .line 39
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->h()I

    .line 42
    move-result v3

    .line 43
    sub-int/2addr v2, v3

    .line 44
    mul-int/2addr v2, v0

    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 47
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->h()I

    .line 50
    move-result p0

    .line 51
    mul-int/2addr p0, v0

    .line 52
    add-int/2addr p0, v2

    .line 53
    add-int/2addr p0, v1

    .line 54
    return p0
.end method

.method public static final b(Landroidx/compose/foundation/lazy/grid/o0;)I
    .locals 2
    .param p0    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 16
    move-result-object p0

    .line 17
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 19
    if-ne p0, v1, :cond_1

    .line 21
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Landroidx/compose/foundation/lazy/grid/x;

    .line 27
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->l()I

    .line 30
    move-result p0

    .line 31
    return p0

    .line 32
    :cond_1
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Landroidx/compose/foundation/lazy/grid/x;

    .line 38
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->i()I

    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method public static final c(Landroidx/compose/foundation/lazy/grid/o0;)I
    .locals 4
    .param p0    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->b()J

    .line 12
    move-result-wide v0

    .line 13
    const-wide v2, 0xffffffffL

    .line 18
    and-long/2addr v0, v2

    .line 19
    :goto_0
    long-to-int p0, v0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->b()J

    .line 24
    move-result-wide v0

    .line 25
    const/16 p0, 0x20

    .line 27
    shr-long/2addr v0, p0

    .line 28
    goto :goto_0
.end method

.method public static final d(Landroidx/compose/foundation/lazy/grid/o0;)I
    .locals 12
    .param p0    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 23
    return v2

    .line 24
    :cond_1
    move v3, v2

    .line 25
    move v4, v3

    .line 26
    move v5, v4

    .line 27
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    move-result v6

    .line 31
    if-ge v3, v6, :cond_5

    .line 33
    invoke-static {v0, p0, v3}, Landroidx/compose/foundation/lazy/grid/p0;->e(ZLandroidx/compose/foundation/lazy/grid/o0;I)I

    .line 36
    move-result v6

    .line 37
    const/4 v7, -0x1

    .line 38
    if-ne v6, v7, :cond_2

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move v7, v2

    .line 44
    :goto_2
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 47
    move-result v8

    .line 48
    if-ge v3, v8, :cond_4

    .line 50
    invoke-static {v0, p0, v3}, Landroidx/compose/foundation/lazy/grid/p0;->e(ZLandroidx/compose/foundation/lazy/grid/o0;I)I

    .line 53
    move-result v8

    .line 54
    if-ne v8, v6, :cond_4

    .line 56
    if-eqz v0, :cond_3

    .line 58
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v8

    .line 62
    check-cast v8, Landroidx/compose/foundation/lazy/grid/x;

    .line 64
    invoke-interface {v8}, Landroidx/compose/foundation/lazy/grid/x;->b()J

    .line 67
    move-result-wide v8

    .line 68
    const-wide v10, 0xffffffffL

    .line 73
    and-long/2addr v8, v10

    .line 74
    :goto_3
    long-to-int v8, v8

    .line 75
    goto :goto_4

    .line 76
    :cond_3
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v8

    .line 80
    check-cast v8, Landroidx/compose/foundation/lazy/grid/x;

    .line 82
    invoke-interface {v8}, Landroidx/compose/foundation/lazy/grid/x;->b()J

    .line 85
    move-result-wide v8

    .line 86
    const/16 v10, 0x20

    .line 88
    shr-long/2addr v8, v10

    .line 89
    goto :goto_3

    .line 90
    :goto_4
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 93
    move-result v7

    .line 94
    add-int/lit8 v3, v3, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    add-int/2addr v4, v7

    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 100
    goto :goto_1

    .line 101
    :cond_5
    div-int/2addr v4, v5

    .line 102
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/o0;->h()I

    .line 105
    move-result p0

    .line 106
    add-int/2addr p0, v4

    .line 107
    return p0
.end method

.method private static final e(ZLandroidx/compose/foundation/lazy/grid/o0;I)I
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/compose/foundation/lazy/grid/x;

    .line 13
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->l()I

    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Landroidx/compose/foundation/lazy/grid/x;

    .line 28
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->i()I

    .line 31
    move-result p0

    .line 32
    return p0
.end method
