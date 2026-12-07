.class public final Landroidx/compose/foundation/pager/m0;
.super Ljava/lang/Object;
.source "PagerLayoutInfo.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,110:1\n59#2:111\n54#2:113\n90#3:112\n85#3:114\n128#4:115\n*S KotlinDebug\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n*L\n97#1:111\n97#1:113\n97#1:112\n97#1:114\n108#1:115\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/l0;",
        "",
        "pageCount",
        "a",
        "(Landroidx/compose/foundation/pager/l0;I)I",
        "b",
        "(Landroidx/compose/foundation/pager/l0;)I",
        "mainAxisViewportSize",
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
        "SMAP\nPagerLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,110:1\n59#2:111\n54#2:113\n90#3:112\n85#3:114\n128#4:115\n*S KotlinDebug\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n*L\n97#1:111\n97#1:113\n97#1:112\n97#1:114\n108#1:115\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/pager/l0;I)I
    .locals 8
    .param p0    # Landroidx/compose/foundation/pager/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->g()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->c()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    if-nez p1, :cond_0

    .line 12
    return v1

    .line 13
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->U()I

    .line 16
    move-result v0

    .line 17
    int-to-long v2, v0

    .line 18
    int-to-long v4, p1

    .line 19
    mul-long/2addr v2, v4

    .line 20
    const-wide/16 v6, 0x1

    .line 22
    sub-long/2addr v4, v6

    .line 23
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->Y()I

    .line 26
    move-result p0

    .line 27
    int-to-long p0, p0

    .line 28
    mul-long/2addr v4, p0

    .line 29
    add-long/2addr v4, v2

    .line 30
    int-to-long p0, v1

    .line 31
    add-long/2addr v4, p0

    .line 32
    const-wide/32 p0, 0x7fffffff

    .line 35
    cmp-long v0, v4, p0

    .line 37
    if-lez v0, :cond_1

    .line 39
    move-wide v4, p0

    .line 40
    :cond_1
    long-to-int p0, v4

    .line 41
    return p0
.end method

.method public static final b(Landroidx/compose/foundation/pager/l0;)I
    .locals 4
    .param p0    # Landroidx/compose/foundation/pager/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->b()J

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
    invoke-interface {p0}, Landroidx/compose/foundation/pager/l0;->b()J

    .line 24
    move-result-wide v0

    .line 25
    const/16 p0, 0x20

    .line 27
    shr-long/2addr v0, p0

    .line 28
    goto :goto_0
.end method
