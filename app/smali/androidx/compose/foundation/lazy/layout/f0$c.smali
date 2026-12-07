.class final Landroidx/compose/foundation/lazy/layout/f0$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LazyLayoutItemAnimation.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/layout/f0;->m()V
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
    c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2"
    f = "LazyLayoutItemAnimation.kt"
    i = {}
    l = {
        0xb7,
        0xb9
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Z

.field final synthetic c:Landroidx/compose/foundation/lazy/layout/f0;

.field final synthetic d:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/ui/graphics/layer/c;


# direct methods
.method constructor <init>(ZLandroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/foundation/lazy/layout/f0;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/ui/graphics/layer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/f0$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->b:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->d:Landroidx/compose/animation/core/z0;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->e:Landroidx/compose/ui/graphics/layer/c;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$c;->n(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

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
    .locals 6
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
    new-instance v0, Landroidx/compose/foundation/lazy/layout/f0$c;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->d:Landroidx/compose/animation/core/z0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->e:Landroidx/compose/ui/graphics/layer/c;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/f0$c;-><init>(ZLandroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/graphics/layer/c;Lkotlin/coroutines/Continuation;)V

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$c;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_1

    .line 12
    if-ne v1, v3, :cond_0

    .line 14
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    move-object v9, p0

    .line 18
    goto :goto_2

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    move-object p1, v0

    .line 21
    move-object v9, p0

    .line 22
    goto :goto_4

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p1

    .line 31
    :cond_1
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    :try_start_2
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->b:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 40
    if-eqz p1, :cond_3

    .line 42
    :try_start_3
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 44
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->f(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 47
    move-result-object p1

    .line 48
    new-instance v1, Ljava/lang/Float;

    .line 50
    const/4 v5, 0x0

    .line 51
    invoke-direct {v1, v5}, Ljava/lang/Float;-><init>(F)V

    .line 54
    iput v4, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->a:I

    .line 56
    invoke-virtual {p1, v1, p0}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    if-ne p1, v0, :cond_3

    .line 62
    move-object v9, p0

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    :goto_0
    :try_start_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 66
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->f(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 69
    move-result-object v4

    .line 70
    new-instance v5, Ljava/lang/Float;

    .line 72
    const/high16 p1, 0x3f800000    # 1.0f

    .line 74
    invoke-direct {v5, p1}, Ljava/lang/Float;-><init>(F)V

    .line 77
    iget-object v6, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->d:Landroidx/compose/animation/core/z0;

    .line 79
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->e:Landroidx/compose/ui/graphics/layer/c;

    .line 81
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 83
    new-instance v8, Landroidx/compose/foundation/lazy/layout/g0;

    .line 85
    invoke-direct {v8, p1, v1}, Landroidx/compose/foundation/lazy/layout/g0;-><init>(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/foundation/lazy/layout/f0;)V

    .line 88
    iput v3, p0, Landroidx/compose/foundation/lazy/layout/f0$c;->a:I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 90
    const/4 v7, 0x0

    .line 91
    const/4 v10, 0x4

    .line 92
    const/4 v11, 0x0

    .line 93
    move-object v9, p0

    .line 94
    :try_start_5
    invoke-static/range {v4 .. v11}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_4

    .line 100
    :goto_1
    return-object v0

    .line 101
    :cond_4
    :goto_2
    check-cast p1, Landroidx/compose/animation/core/l;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 103
    iget-object p1, v9, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 105
    invoke-static {p1, v2}, Landroidx/compose/foundation/lazy/layout/f0;->g(Landroidx/compose/foundation/lazy/layout/f0;Z)V

    .line 108
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    return-object p1

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    :goto_3
    move-object p1, v0

    .line 113
    goto :goto_4

    .line 114
    :catchall_2
    move-exception v0

    .line 115
    move-object v9, p0

    .line 116
    goto :goto_3

    .line 117
    :goto_4
    iget-object v0, v9, Landroidx/compose/foundation/lazy/layout/f0$c;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 119
    invoke-static {v0, v2}, Landroidx/compose/foundation/lazy/layout/f0;->g(Landroidx/compose/foundation/lazy/layout/f0;Z)V

    .line 122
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/layout/f0$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
