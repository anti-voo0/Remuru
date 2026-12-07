.class final Landroidx/compose/foundation/gestures/o$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/o;->Rc(Landroidx/compose/foundation/gestures/d1$d;)V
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
    c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x1b6,
        0x1b8
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/gestures/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/foundation/gestures/d1$d;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;",
            "Landroidx/compose/foundation/gestures/d1$d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/o$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o$d;->c:Landroidx/compose/foundation/gestures/d1$d;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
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
    new-instance p1, Landroidx/compose/foundation/gestures/o$d;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d;->c:Landroidx/compose/foundation/gestures/d1$d;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/gestures/o$d;-><init>(Landroidx/compose/foundation/gestures/o;Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)V

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/o$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/o$d;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    iget-object p1, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d;->c:Landroidx/compose/foundation/gestures/d1$d;

    .line 36
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/d1$d;->a()J

    .line 39
    move-result-wide v4

    .line 40
    invoke-static {p1, v4, v5}, Landroidx/compose/foundation/gestures/o;->sd(Landroidx/compose/foundation/gestures/o;J)J

    .line 43
    move-result-wide v4

    .line 44
    invoke-static {p1, v4, v5}, Landroidx/compose/foundation/gestures/o;->ud(Landroidx/compose/foundation/gestures/o;J)F

    .line 47
    move-result p1

    .line 48
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 50
    invoke-static {v1}, Landroidx/compose/foundation/gestures/o;->qd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/f5;

    .line 53
    move-result-object v1

    .line 54
    if-nez v1, :cond_3

    .line 56
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 58
    iput v3, p0, Landroidx/compose/foundation/gestures/o$d;->a:I

    .line 60
    invoke-static {v1, p1, p0}, Landroidx/compose/foundation/gestures/o;->pd(Landroidx/compose/foundation/gestures/o;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_5

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 69
    invoke-static {v1}, Landroidx/compose/foundation/gestures/o;->qd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/f5;

    .line 72
    move-result-object v1

    .line 73
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 76
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 78
    invoke-static {v3, p1}, Landroidx/compose/foundation/gestures/o;->xd(Landroidx/compose/foundation/gestures/o;F)J

    .line 81
    move-result-wide v3

    .line 82
    new-instance p1, Landroidx/compose/foundation/gestures/o$d$a;

    .line 84
    iget-object v5, p0, Landroidx/compose/foundation/gestures/o$d;->b:Landroidx/compose/foundation/gestures/o;

    .line 86
    const/4 v6, 0x0

    .line 87
    invoke-direct {p1, v5, v6}, Landroidx/compose/foundation/gestures/o$d$a;-><init>(Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V

    .line 90
    iput v2, p0, Landroidx/compose/foundation/gestures/o$d;->a:I

    .line 92
    invoke-interface {v1, v3, v4, p1, p0}, Landroidx/compose/foundation/f5;->D(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_4

    .line 98
    :goto_0
    return-object v0

    .line 99
    :cond_4
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/o$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/o$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/o$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
