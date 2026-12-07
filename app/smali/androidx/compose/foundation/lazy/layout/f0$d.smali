.class final Landroidx/compose/foundation/lazy/layout/f0$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LazyLayoutItemAnimation.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/layout/f0;->n()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1"
    f = "LazyLayoutItemAnimation.kt"
    i = {}
    l = {
        0xcc
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/lazy/layout/f0;

.field final synthetic c:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/ui/graphics/layer/c;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/f0;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/f0$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->c:Landroidx/compose/animation/core/z0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->d:Landroidx/compose/ui/graphics/layer/c;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$d;->n(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/lang/Number;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0, p2}, Landroidx/compose/ui/graphics/layer/c;->V(F)V

    .line 14
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->d(Landroidx/compose/foundation/lazy/layout/f0;)Lkotlin/jvm/functions/Function0;

    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/lazy/layout/f0$d;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->c:Landroidx/compose/animation/core/z0;

    .line 7
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->d:Landroidx/compose/ui/graphics/layer/c;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/compose/foundation/lazy/layout/f0$d;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$d;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    move-object v9, p0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    move-object p1, v0

    .line 18
    move-object v9, p0

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    :try_start_1
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 33
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->f(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 36
    move-result-object v4

    .line 37
    new-instance v5, Ljava/lang/Float;

    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-direct {v5, p1}, Ljava/lang/Float;-><init>(F)V

    .line 43
    iget-object v6, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->c:Landroidx/compose/animation/core/z0;

    .line 45
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->d:Landroidx/compose/ui/graphics/layer/c;

    .line 47
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 49
    new-instance v8, Landroidx/compose/foundation/lazy/layout/h0;

    .line 51
    invoke-direct {v8, p1, v1}, Landroidx/compose/foundation/lazy/layout/h0;-><init>(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;)V

    .line 54
    iput v3, p0, Landroidx/compose/foundation/lazy/layout/f0$d;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v10, 0x4

    .line 58
    const/4 v11, 0x0

    .line 59
    move-object v9, p0

    .line 60
    :try_start_2
    invoke-static/range {v4 .. v11}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_2

    .line 66
    return-object v0

    .line 67
    :cond_2
    :goto_0
    iget-object p1, v9, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 69
    invoke-static {p1, v3}, Landroidx/compose/foundation/lazy/layout/f0;->h(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 72
    iget-object p1, v9, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 74
    invoke-static {p1, v2}, Landroidx/compose/foundation/lazy/layout/f0;->i(Landroidx/compose/foundation/lazy/layout/f0;Z)V

    .line 77
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    return-object p1

    .line 80
    :catchall_1
    move-exception v0

    .line 81
    :goto_1
    move-object p1, v0

    .line 82
    goto :goto_2

    .line 83
    :catchall_2
    move-exception v0

    .line 84
    move-object v9, p0

    .line 85
    goto :goto_1

    .line 86
    :goto_2
    iget-object v0, v9, Landroidx/compose/foundation/lazy/layout/f0$d;->b:Landroidx/compose/foundation/lazy/layout/f0;

    .line 88
    invoke-static {v0, v2}, Landroidx/compose/foundation/lazy/layout/f0;->i(Landroidx/compose/foundation/lazy/layout/f0;Z)V

    .line 91
    throw p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/layout/f0$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
