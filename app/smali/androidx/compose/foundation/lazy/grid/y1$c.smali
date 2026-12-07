.class final Landroidx/compose/foundation/lazy/grid/y1$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LazyGridState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/grid/y1;->A(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2"
    f = "LazyGridState.kt"
    i = {}
    l = {
        0x267
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/lazy/grid/y1;

.field final synthetic d:I

.field final synthetic e:I


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/grid/y1;",
            "II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/lazy/grid/y1$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->c:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->d:I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->e:I

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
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
    new-instance v0, Landroidx/compose/foundation/lazy/grid/y1$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->c:Landroidx/compose/foundation/lazy/grid/y1;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->d:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->e:I

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/lazy/grid/y1$c;-><init>(Landroidx/compose/foundation/lazy/grid/y1;IILkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/lazy/grid/y1$c;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1$c;->j(Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/d4;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->c:Landroidx/compose/foundation/lazy/grid/y1;

    .line 31
    new-instance v3, Landroidx/compose/foundation/lazy/grid/k1$a;

    .line 33
    invoke-direct {v3, p1, v1}, Landroidx/compose/foundation/lazy/grid/k1$a;-><init>(Landroidx/compose/foundation/gestures/d4;Landroidx/compose/foundation/lazy/grid/y1;)V

    .line 36
    iget v4, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->d:I

    .line 38
    iget v5, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->e:I

    .line 40
    invoke-static {v1}, Landroidx/compose/foundation/lazy/grid/y1;->x(Landroidx/compose/foundation/lazy/grid/y1;)I

    .line 43
    move-result v6

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->c:Landroidx/compose/foundation/lazy/grid/y1;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/grid/y1;->I()Landroidx/compose/ui/unit/e;

    .line 49
    move-result-object v7

    .line 50
    iput v2, p0, Landroidx/compose/foundation/lazy/grid/y1$c;->a:I

    .line 52
    move-object v8, p0

    .line 53
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/lazy/layout/a2;->c(Landroidx/compose/foundation/lazy/layout/x1;IIILandroidx/compose/ui/unit/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 59
    return-object v0

    .line 60
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    return-object p1
.end method

.method public final j(Landroidx/compose/foundation/gestures/d4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/y1$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/grid/y1$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/grid/y1$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
