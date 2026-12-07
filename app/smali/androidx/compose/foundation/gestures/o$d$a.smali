.class final Landroidx/compose/foundation/gestures/o$d$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/o$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/unit/d0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/compose/ui/unit/d0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/unit/d0;",
        "availableVelocity",
        "<anonymous>",
        "(Landroidx/compose/ui/unit/d0;)Landroidx/compose/ui/unit/d0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1"
    f = "AnchoredDraggable.kt"
    i = {
        0x0
    }
    l = {
        0x1ba
    }
    m = "invokeSuspend"
    n = {
        "availableVelocity"
    }
    s = {
        "J$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:I

.field synthetic b:J

.field final synthetic c:Landroidx/compose/foundation/gestures/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/o<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/o$d$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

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
    new-instance v0, Landroidx/compose/foundation/gestures/o$d$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/gestures/o$d$a;-><init>(Landroidx/compose/foundation/gestures/o;Lkotlin/coroutines/Continuation;)V

    .line 8
    check-cast p1, Landroidx/compose/ui/unit/d0;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/unit/d0;->v()J

    .line 13
    move-result-wide p1

    .line 14
    iput-wide p1, v0, Landroidx/compose/foundation/gestures/o$d$a;->b:J

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/unit/d0;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/unit/d0;->v()J

    .line 6
    move-result-wide v0

    .line 7
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 9
    invoke-virtual {p0, v0, v1, p2}, Landroidx/compose/foundation/gestures/o$d$a;->j(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/o$d$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-wide v0, p0, Landroidx/compose/foundation/gestures/o$d$a;->b:J

    .line 12
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    iget-wide v3, p0, Landroidx/compose/foundation/gestures/o$d$a;->b:J

    .line 29
    iget-object p1, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 31
    invoke-static {p1, v3, v4}, Landroidx/compose/foundation/gestures/o;->ud(Landroidx/compose/foundation/gestures/o;J)F

    .line 34
    move-result v1

    .line 35
    iput-wide v3, p0, Landroidx/compose/foundation/gestures/o$d$a;->b:J

    .line 37
    iput v2, p0, Landroidx/compose/foundation/gestures/o$d$a;->a:I

    .line 39
    invoke-static {p1, v1, p0}, Landroidx/compose/foundation/gestures/o;->pd(Landroidx/compose/foundation/gestures/o;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 45
    return-object v0

    .line 46
    :cond_2
    move-wide v0, v3

    .line 47
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 49
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 52
    move-result p1

    .line 53
    iget-object v2, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 55
    invoke-static {v2}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 62
    move-result v2

    .line 63
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 65
    invoke-static {v3}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v3}, Landroidx/compose/foundation/gestures/p2;->h()F

    .line 76
    move-result v3

    .line 77
    iget-object v4, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 79
    invoke-static {v4}, Landroidx/compose/foundation/gestures/o;->rd(Landroidx/compose/foundation/gestures/o;)Landroidx/compose/foundation/gestures/y;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 86
    move-result-object v4

    .line 87
    invoke-interface {v4}, Landroidx/compose/foundation/gestures/p2;->f()F

    .line 90
    move-result v4

    .line 91
    cmpl-float v4, v2, v4

    .line 93
    if-gez v4, :cond_3

    .line 95
    cmpg-float v2, v2, v3

    .line 97
    if-gtz v2, :cond_4

    .line 99
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o$d$a;->c:Landroidx/compose/foundation/gestures/o;

    .line 101
    invoke-static {v0, p1}, Landroidx/compose/foundation/gestures/o;->xd(Landroidx/compose/foundation/gestures/o;F)J

    .line 104
    move-result-wide v0

    .line 105
    :cond_4
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method public final j(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p3}, Landroidx/compose/foundation/gestures/o$d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroidx/compose/foundation/gestures/o$d$a;

    .line 11
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/o$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
