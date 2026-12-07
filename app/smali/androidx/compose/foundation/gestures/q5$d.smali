.class final Landroidx/compose/foundation/gestures/q5$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TrackpadScrollingLogic.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/q5;->k(Lkotlinx/coroutines/r0;)V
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
    c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$startReceivingEvents$1"
    f = "TrackpadScrollingLogic.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x63,
        0x63
    }
    m = "invokeSuspend"
    n = {
        "$this$launch",
        "$this$launch"
    }
    s = {
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/compose/foundation/gestures/q5;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/q5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/q5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/q5$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Landroidx/compose/foundation/gestures/q5$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/gestures/q5$d;-><init>(Landroidx/compose/foundation/gestures/q5;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/q5$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/q5$d;->c:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v3, :cond_1

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 16
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 18
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    move-object p1, v1

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_3

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$d;->b:Ljava/lang/Object;

    .line 35
    check-cast v1, Landroidx/compose/foundation/gestures/g5;

    .line 37
    iget-object v5, p0, Landroidx/compose/foundation/gestures/q5$d;->a:Ljava/lang/Object;

    .line 39
    check-cast v5, Landroidx/compose/foundation/gestures/q5;

    .line 41
    iget-object v6, p0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 43
    check-cast v6, Lkotlinx/coroutines/r0;

    .line 45
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 54
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 56
    :goto_0
    :try_start_2
    invoke-interface {p1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Lkotlinx/coroutines/o2;->D(Lkotlin/coroutines/CoroutineContext;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 66
    iget-object v5, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 68
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 71
    move-result-object v1

    .line 72
    iget-object v6, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 74
    invoke-static {v6}, Landroidx/compose/foundation/gestures/q5;->q(Landroidx/compose/foundation/gestures/q5;)Lkotlinx/coroutines/channels/p;

    .line 77
    move-result-object v6

    .line 78
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 80
    iput-object v5, p0, Landroidx/compose/foundation/gestures/q5$d;->a:Ljava/lang/Object;

    .line 82
    iput-object v1, p0, Landroidx/compose/foundation/gestures/q5$d;->b:Ljava/lang/Object;

    .line 84
    iput v3, p0, Landroidx/compose/foundation/gestures/q5$d;->c:I

    .line 86
    invoke-interface {v6, p0}, Lkotlinx/coroutines/channels/l0;->X(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    move-result-object v6

    .line 90
    if-ne v6, v0, :cond_3

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move-object v7, v6

    .line 94
    move-object v6, p1

    .line 95
    move-object p1, v7

    .line 96
    :goto_1
    check-cast p1, Landroidx/compose/foundation/gestures/q5$a;

    .line 98
    iput-object v6, p0, Landroidx/compose/foundation/gestures/q5$d;->d:Ljava/lang/Object;

    .line 100
    iput-object v4, p0, Landroidx/compose/foundation/gestures/q5$d;->a:Ljava/lang/Object;

    .line 102
    iput-object v4, p0, Landroidx/compose/foundation/gestures/q5$d;->b:Ljava/lang/Object;

    .line 104
    iput v2, p0, Landroidx/compose/foundation/gestures/q5$d;->c:I

    .line 106
    invoke-static {v5, v1, p1, p0}, Landroidx/compose/foundation/gestures/q5;->p(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 110
    if-ne p1, v0, :cond_4

    .line 112
    :goto_2
    return-object v0

    .line 113
    :cond_4
    move-object p1, v6

    .line 114
    goto :goto_0

    .line 115
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 117
    invoke-static {p1, v4}, Landroidx/compose/foundation/gestures/q5;->r(Landroidx/compose/foundation/gestures/q5;Lkotlinx/coroutines/m2;)V

    .line 120
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    return-object p1

    .line 123
    :goto_3
    iget-object v0, p0, Landroidx/compose/foundation/gestures/q5$d;->e:Landroidx/compose/foundation/gestures/q5;

    .line 125
    invoke-static {v0, v4}, Landroidx/compose/foundation/gestures/q5;->r(Landroidx/compose/foundation/gestures/q5;Lkotlinx/coroutines/m2;)V

    .line 128
    throw p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/q5$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/q5$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/q5$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
