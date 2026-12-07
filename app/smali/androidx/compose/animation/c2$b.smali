.class public final Landroidx/compose/animation/c2$b;
.super Ljava/lang/Object;
.source "Comparisons.kt"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/c2;->f(Landroidx/compose/ui/graphics/drawscope/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1#1,102:1\n1452#2,3:103\n*E\n"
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
        "SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1#1,102:1\n1452#2,3:103\n*E\n"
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


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/a1;

    .line 3
    invoke-interface {p1}, Landroidx/compose/animation/a1;->getZIndex()F

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 10
    const/high16 v2, -0x40800000    # -1.0f

    .line 12
    if-nez v0, :cond_0

    .line 14
    instance-of v0, p1, Landroidx/compose/animation/x1;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    move-object v0, p1

    .line 19
    check-cast v0, Landroidx/compose/animation/x1;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->a()Landroidx/compose/animation/x1;

    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_0

    .line 27
    move p1, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p1}, Landroidx/compose/animation/a1;->getZIndex()F

    .line 32
    move-result p1

    .line 33
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    move-result-object p1

    .line 37
    check-cast p2, Landroidx/compose/animation/a1;

    .line 39
    invoke-interface {p2}, Landroidx/compose/animation/a1;->getZIndex()F

    .line 42
    move-result v0

    .line 43
    cmpg-float v0, v0, v1

    .line 45
    if-nez v0, :cond_1

    .line 47
    instance-of v0, p2, Landroidx/compose/animation/x1;

    .line 49
    if-eqz v0, :cond_1

    .line 51
    move-object v0, p2

    .line 52
    check-cast v0, Landroidx/compose/animation/x1;

    .line 54
    invoke-virtual {v0}, Landroidx/compose/animation/x1;->a()Landroidx/compose/animation/x1;

    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-interface {p2}, Landroidx/compose/animation/a1;->getZIndex()F

    .line 64
    move-result v2

    .line 65
    :goto_1
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 68
    move-result-object p2

    .line 69
    invoke-static {p1, p2}, Lkotlin/comparisons/ComparisonsKt;->l(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 72
    move-result p1

    .line 73
    return p1
.end method
