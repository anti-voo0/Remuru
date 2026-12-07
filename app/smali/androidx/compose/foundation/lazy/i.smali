.class public interface abstract Landroidx/compose/foundation/lazy/i;
.super Ljava/lang/Object;
.source "LazyItemScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/lazy/v1;
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/i$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008g\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u001d\u0010\u0008\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0008\u0010\u0006JI\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\u0008\u0002\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\u0008\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0010\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/i;",
        "",
        "Landroidx/compose/ui/g0;",
        "",
        "fraction",
        "i",
        "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;",
        "g",
        "f",
        "Landroidx/compose/animation/core/z0;",
        "fadeInSpec",
        "Landroidx/compose/ui/unit/r;",
        "placementSpec",
        "fadeOutSpec",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic b(Landroidx/compose/foundation/lazy/i;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    if-nez p6, :cond_3

    .line 3
    and-int/lit8 p6, p5, 0x1

    .line 5
    const/4 v0, 0x5

    .line 6
    const/high16 v1, 0x43c80000    # 400.0f

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz p6, :cond_0

    .line 12
    invoke-static {v2, v1, v3, v0, v3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 15
    move-result-object p2

    .line 16
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 18
    if-eqz p6, :cond_1

    .line 20
    sget-object p3, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 22
    invoke-static {p3}, Landroidx/compose/animation/core/l5;->d(Landroidx/compose/ui/unit/r$a;)J

    .line 25
    move-result-wide v4

    .line 26
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 29
    move-result-object p3

    .line 30
    const/4 p6, 0x1

    .line 31
    invoke-static {v2, v1, p3, p6, v3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 34
    move-result-object p3

    .line 35
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 37
    if-eqz p5, :cond_2

    .line 39
    invoke-static {v2, v1, v3, v0, v3}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 42
    move-result-object p4

    .line 43
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/i;->a(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;

    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 50
    const-string p1, "Super calls with default arguments not supported in this target, function: animateItem"

    .line 52
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/lazy/i;Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/lazy/i;->f(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: fillParentMaxHeight"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/lazy/i;Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/lazy/i;->g(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: fillParentMaxWidth"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/lazy/i;Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/lazy/i;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: fillParentMaxSize"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static h(Landroidx/compose/foundation/lazy/i;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-object p1
.end method


# virtual methods
.method public a(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;
    .locals 0
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method public abstract f(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract g(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method
