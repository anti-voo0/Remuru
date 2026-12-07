.class public final Landroidx/compose/foundation/text/a6;
.super Ljava/lang/Object;
.source "LongPressTextDragObserver.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@\u00a2\u0006\u0004\u0008\u0007\u0010\u0005\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/n0;",
        "Landroidx/compose/foundation/text/r6;",
        "observer",
        "",
        "g",
        "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "m",
        "h",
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


# direct methods
.method public static synthetic a(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/a6;->l(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/text/r6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/r6;->onCancel()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/r6;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/a6;->i(Landroidx/compose/foundation/text/r6;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/foundation/text/r6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/r6;->onStop()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic e(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/a6;->h(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/a6;->m(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final g(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p0    # Landroidx/compose/ui/input/pointer/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/r6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/a6$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Landroidx/compose/foundation/text/a6$a;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p0, p1, :cond_0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Landroidx/compose/foundation/text/w5;

    .line 3
    invoke-direct {v1, p1}, Landroidx/compose/foundation/text/w5;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 6
    new-instance v2, Landroidx/compose/foundation/text/x5;

    .line 8
    invoke-direct {v2, p1}, Landroidx/compose/foundation/text/x5;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 11
    new-instance v3, Landroidx/compose/foundation/text/y5;

    .line 13
    invoke-direct {v3, p1}, Landroidx/compose/foundation/text/y5;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 16
    new-instance v4, Landroidx/compose/foundation/text/z5;

    .line 18
    invoke-direct {v4, p1}, Landroidx/compose/foundation/text/z5;-><init>(Landroidx/compose/foundation/text/r6;)V

    .line 21
    move-object v0, p0

    .line 22
    move-object v5, p2

    .line 23
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/x1;->K(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    if-ne p0, p1, :cond_0

    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final i(Landroidx/compose/foundation/text/r6;Lo0/g;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 4
    move-result-wide v0

    .line 5
    sget-object p1, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/c1$a;->m()Landroidx/compose/foundation/text/selection/c1;

    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p0, v0, v1, p1}, Landroidx/compose/foundation/text/r6;->c(JLandroidx/compose/foundation/text/selection/c1;)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method private static final j(Landroidx/compose/foundation/text/r6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/r6;->onStop()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final k(Landroidx/compose/foundation/text/r6;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/r6;->onCancel()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final l(Landroidx/compose/foundation/text/r6;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Lo0/g;->B()J

    .line 4
    move-result-wide p1

    .line 5
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/text/r6;->b(J)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final m(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/a6$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Landroidx/compose/foundation/text/a6$b;-><init>(Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {p0, v0, p2}, Landroidx/compose/foundation/gestures/z2;->e(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 13
    if-ne p0, p1, :cond_0

    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method
