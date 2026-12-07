.class public final Landroidx/compose/foundation/gestures/snapping/f;
.super Ljava/lang/Object;
.source "LazyListSnapLayoutInfoProvider.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,146:1\n1047#2,6:147\n59#3:153\n54#3:155\n90#4:154\n85#4:156\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n*L\n119#1:147,6\n124#1:153\n124#1:155\n124#1:154\n124#1:156\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a!\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\u0006\u0010\u000c\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00108@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/o1;",
        "lazyListState",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "snapPosition",
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "a",
        "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;",
        "Landroidx/compose/foundation/gestures/y2;",
        "e",
        "(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;",
        "Landroidx/compose/ui/unit/e;",
        "",
        "velocity",
        "Landroidx/compose/foundation/gestures/snapping/d;",
        "c",
        "(Landroidx/compose/ui/unit/e;F)I",
        "Landroidx/compose/foundation/lazy/i0;",
        "",
        "d",
        "(Landroidx/compose/foundation/lazy/i0;)I",
        "singleAxisViewportSize",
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
        "SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,146:1\n1047#2,6:147\n59#3:153\n54#3:155\n90#4:154\n85#4:156\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt\n*L\n119#1:147,6\n124#1:153\n124#1:155\n124#1:154\n124#1:156\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;
    .locals 1
    .param p0    # Landroidx/compose/foundation/lazy/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/snapping/f$a;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/gestures/snapping/f$a;-><init>(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)V

    .line 6
    return-object v0
.end method

.method public static b(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;ILjava/lang/Object;)Landroidx/compose/foundation/gestures/snapping/n;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/gestures/snapping/o$a;->a:Landroidx/compose/foundation/gestures/snapping/o$a;

    .line 7
    :cond_0
    new-instance p2, Landroidx/compose/foundation/gestures/snapping/f$a;

    .line 9
    invoke-direct {p2, p0, p1}, Landroidx/compose/foundation/gestures/snapping/f$a;-><init>(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)V

    .line 12
    return-object p2
.end method

.method public static final c(Landroidx/compose/ui/unit/e;F)I
    .locals 2
    .param p0    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/m;->r()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p0, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 12
    move-result p0

    .line 13
    cmpg-float p0, v0, p0

    .line 15
    if-gez p0, :cond_0

    .line 17
    sget-object p0, Landroidx/compose/foundation/gestures/snapping/d;->b:Landroidx/compose/foundation/gestures/snapping/d$a;

    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->a()I

    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    cmpl-float p0, p1, p0

    .line 30
    if-lez p0, :cond_1

    .line 32
    sget-object p0, Landroidx/compose/foundation/gestures/snapping/d;->b:Landroidx/compose/foundation/gestures/snapping/d$a;

    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->b()I

    .line 40
    move-result p0

    .line 41
    return p0

    .line 42
    :cond_1
    sget-object p0, Landroidx/compose/foundation/gestures/snapping/d;->b:Landroidx/compose/foundation/gestures/snapping/d$a;

    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    invoke-static {}, Landroidx/compose/foundation/gestures/snapping/d;->c()I

    .line 50
    move-result p0

    .line 51
    return p0
.end method

.method public static final d(Landroidx/compose/foundation/lazy/i0;)I
    .locals 4
    .param p0    # Landroidx/compose/foundation/lazy/i0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/i0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/i0;->b()J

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
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/i0;->b()J

    .line 24
    move-result-wide v0

    .line 25
    const/16 p0, 0x20

    .line 27
    shr-long/2addr v0, p0

    .line 28
    goto :goto_0
.end method

.method public static final e(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/y2;
    .locals 2
    .param p0    # Landroidx/compose/foundation/lazy/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x136e
        key = -0x142ef36a
        startOffset = 0x123d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/foundation/gestures/snapping/o$a;->a:Landroidx/compose/foundation/gestures/snapping/o$a;

    .line 7
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result p4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    const-string p4, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyListSnapLayoutInfoProvider.kt:116)"

    .line 15
    const v0, -0x142ef36a

    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_1
    and-int/lit8 p4, p3, 0xe

    .line 24
    xor-int/lit8 p4, p4, 0x6

    .line 26
    const/4 v0, 0x0

    .line 27
    const/4 v1, 0x4

    .line 28
    if-le p4, v1, :cond_2

    .line 30
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 33
    move-result p4

    .line 34
    if-nez p4, :cond_3

    .line 36
    :cond_2
    and-int/lit8 p3, p3, 0x6

    .line 38
    if-ne p3, v1, :cond_4

    .line 40
    :cond_3
    const/4 p3, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_4
    move p3, v0

    .line 43
    :goto_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 46
    move-result-object p4

    .line 47
    if-nez p3, :cond_5

    .line 49
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 51
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 54
    move-result-object p3

    .line 55
    if-ne p4, p3, :cond_6

    .line 57
    :cond_5
    new-instance p4, Landroidx/compose/foundation/gestures/snapping/f$a;

    .line 59
    invoke-direct {p4, p0, p1}, Landroidx/compose/foundation/gestures/snapping/f$a;-><init>(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)V

    .line 62
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 65
    :cond_6
    check-cast p4, Landroidx/compose/foundation/gestures/snapping/n;

    .line 67
    invoke-static {p4, p2, v0}, Landroidx/compose/foundation/gestures/snapping/m;->s(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;

    .line 70
    move-result-object p0

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_7

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 80
    :cond_7
    return-object p0
.end method
