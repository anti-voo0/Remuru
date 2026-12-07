.class final Landroidx/compose/material3/carousel/j0$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CarouselState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/carousel/j0;->v(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/d4;",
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
        "Landroidx/compose/foundation/gestures/d4;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/d4;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.carousel.CarouselState$animateScrollToItem$2$1"
    f = "CarouselState.kt"
    i = {}
    l = {
        0x6f
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/material3/carousel/f0;

.field final synthetic d:I

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/carousel/f0;ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/f0;",
            "I",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/carousel/j0$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/carousel/j0$b;->c:Landroidx/compose/material3/carousel/f0;

    .line 3
    iput p2, p0, Landroidx/compose/material3/carousel/j0$b;->d:I

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/carousel/j0$b;->e:Landroidx/compose/animation/core/n;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static j(Landroidx/compose/material3/carousel/f0;Landroidx/compose/foundation/gestures/d4;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/pager/o1;->Z0(Landroidx/compose/foundation/gestures/d4;I)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final n(Landroidx/compose/material3/carousel/f0;Landroidx/compose/foundation/gestures/d4;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/pager/o1;->Z0(Landroidx/compose/foundation/gestures/d4;I)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/compose/material3/carousel/j0$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/j0$b;->c:Landroidx/compose/material3/carousel/f0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/j0$b;->d:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/carousel/j0$b;->e:Landroidx/compose/animation/core/n;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/material3/carousel/j0$b;-><init>(Landroidx/compose/material3/carousel/f0;ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/material3/carousel/j0$b;->b:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/d4;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/carousel/j0$b;->l(Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/carousel/j0$b;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/material3/carousel/j0$b;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/d4;

    .line 29
    iget-object v1, p0, Landroidx/compose/material3/carousel/j0$b;->c:Landroidx/compose/material3/carousel/f0;

    .line 31
    invoke-static {v1, p1}, Landroidx/compose/foundation/pager/e1;->a(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/d4;)Landroidx/compose/foundation/lazy/layout/x1;

    .line 34
    move-result-object v3

    .line 35
    iget-object v4, p0, Landroidx/compose/material3/carousel/j0$b;->c:Landroidx/compose/material3/carousel/f0;

    .line 37
    iget v5, p0, Landroidx/compose/material3/carousel/j0$b;->d:I

    .line 39
    iget-object v7, p0, Landroidx/compose/material3/carousel/j0$b;->e:Landroidx/compose/animation/core/n;

    .line 41
    new-instance v8, Landroidx/compose/material3/carousel/k0;

    .line 43
    invoke-direct {v8, v4}, Landroidx/compose/material3/carousel/k0;-><init>(Landroidx/compose/material3/carousel/f0;)V

    .line 46
    iput v2, p0, Landroidx/compose/material3/carousel/j0$b;->a:I

    .line 48
    const/4 v6, 0x0

    .line 49
    move-object v9, p0

    .line 50
    invoke-static/range {v3 .. v9}, Landroidx/compose/material3/carousel/n0;->c(Landroidx/compose/foundation/lazy/layout/x1;Landroidx/compose/foundation/pager/o1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    return-object p1
.end method

.method public final l(Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/d4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/carousel/j0$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/carousel/j0$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/carousel/j0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
