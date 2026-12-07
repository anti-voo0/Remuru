.class public final Landroidx/compose/material/pullrefresh/m;
.super Ljava/lang/Object;
.source "PullRefreshIndicatorTransform.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullRefreshIndicatorTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,65:1\n202#2,8:66\n249#2,14:74\n61#3:88\n70#4:89\n22#5:90\n65#6,10:91\n*S KotlinDebug\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n*L\n45#1:66,8\n45#1:74,14\n55#1:88\n55#1:89\n55#1:90\n60#1:91,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/material/pullrefresh/r;",
        "state",
        "",
        "scale",
        "c",
        "(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;Z)Landroidx/compose/ui/g0;",
        "material"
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
        "SMAP\nPullRefreshIndicatorTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,65:1\n202#2,8:66\n249#2,14:74\n61#3:88\n70#4:89\n22#5:90\n65#6,10:91\n*S KotlinDebug\n*F\n+ 1 PullRefreshIndicatorTransform.kt\nandroidx/compose/material/pullrefresh/PullRefreshIndicatorTransformKt\n*L\n45#1:66,8\n45#1:74,14\n55#1:88\n55#1:89\n55#1:90\n60#1:91,10\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/material/pullrefresh/r;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/pullrefresh/m;->f(Landroidx/compose/material/pullrefresh/r;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/pullrefresh/m;->e(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;Z)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material/pullrefresh/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/pullrefresh/k;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/draw/q;->d(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Landroidx/compose/material/pullrefresh/l;

    .line 12
    invoke-direct {v0, p1, p2}, Landroidx/compose/material/pullrefresh/l;-><init>(Landroidx/compose/material/pullrefresh/r;Z)V

    .line 15
    invoke-static {p0, v0}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;ZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/material/pullrefresh/m;->c(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;Z)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final e(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 9
    move-result v6

    .line 10
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 13
    move-result-object v7

    .line 14
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 17
    move-result-wide v8

    .line 18
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 25
    :try_start_0
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 28
    move-result-object v1

    .line 29
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 32
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 35
    const v2, -0x800001

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 42
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object p0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p0, v0

    .line 53
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 56
    throw p0
.end method

.method private static final f(Landroidx/compose/material/pullrefresh/r;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/pullrefresh/r;->j()F

    .line 4
    move-result v0

    .line 5
    invoke-interface {p2}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 8
    move-result-wide v1

    .line 9
    const-wide v3, 0xffffffffL

    .line 14
    and-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v1

    .line 20
    sub-float/2addr v0, v1

    .line 21
    invoke-interface {p2, v0}, Landroidx/compose/ui/graphics/j3;->n(F)V

    .line 24
    if-eqz p1, :cond_2

    .line 26
    invoke-virtual {p0}, Landroidx/compose/material/pullrefresh/r;->l()Z

    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_2

    .line 32
    invoke-static {}, Landroidx/compose/animation/core/v0;->f()Landroidx/compose/animation/core/l0;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0}, Landroidx/compose/material/pullrefresh/r;->j()F

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p0}, Landroidx/compose/material/pullrefresh/r;->m()F

    .line 43
    move-result p0

    .line 44
    div-float/2addr v0, p0

    .line 45
    invoke-interface {p1, v0}, Landroidx/compose/animation/core/l0;->a(F)F

    .line 48
    move-result p0

    .line 49
    const/4 p1, 0x0

    .line 50
    cmpg-float v0, p0, p1

    .line 52
    if-gez v0, :cond_0

    .line 54
    move p0, p1

    .line 55
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 57
    cmpl-float v0, p0, p1

    .line 59
    if-lez v0, :cond_1

    .line 61
    move p0, p1

    .line 62
    :cond_1
    invoke-interface {p2, p0}, Landroidx/compose/ui/graphics/j3;->A(F)V

    .line 65
    invoke-interface {p2, p0}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 68
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p0
.end method
