.class final Landroidx/compose/material3/internal/f0$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnimatedShape.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/f0;->e(Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lkotlinx/coroutines/m2;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Lkotlinx/coroutines/m2;",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.internal.AnimatedShapeState$animateToShape$2"
    f = "AnimatedShape.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/material3/internal/f0;

.field final synthetic d:Landroidx/compose/foundation/shape/e;


# direct methods
.method constructor <init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/internal/f0;",
            "Landroidx/compose/foundation/shape/e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/internal/f0$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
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
    new-instance v0, Landroidx/compose/material3/internal/f0$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/material3/internal/f0$a;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/material3/internal/f0$a;->b:Ljava/lang/Object;

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/f0$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v0, p0, Landroidx/compose/material3/internal/f0$a;->a:I

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/material3/internal/f0$a;->b:Ljava/lang/Object;

    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 15
    new-instance v3, Landroidx/compose/material3/internal/f0$a$a;

    .line 17
    iget-object p1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 19
    iget-object v1, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-direct {v3, p1, v1, v6}, Landroidx/compose/material3/internal/f0$a$a;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 25
    const/4 v4, 0x3

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 32
    new-instance v3, Landroidx/compose/material3/internal/f0$a$b;

    .line 34
    iget-object p1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 36
    iget-object v1, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 38
    invoke-direct {v3, p1, v1, v6}, Landroidx/compose/material3/internal/f0$a$b;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 45
    new-instance v3, Landroidx/compose/material3/internal/f0$a$c;

    .line 47
    iget-object p1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 49
    iget-object v1, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 51
    invoke-direct {v3, p1, v1, v6}, Landroidx/compose/material3/internal/f0$a$c;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 58
    new-instance v3, Landroidx/compose/material3/internal/f0$a$d;

    .line 60
    iget-object p1, p0, Landroidx/compose/material3/internal/f0$a;->c:Landroidx/compose/material3/internal/f0;

    .line 62
    iget-object v1, p0, Landroidx/compose/material3/internal/f0$a;->d:Landroidx/compose/foundation/shape/e;

    .line 64
    invoke-direct {v3, p1, v1, v6}, Landroidx/compose/material3/internal/f0$a$d;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 75
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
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
            "Lkotlinx/coroutines/m2;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/f0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/internal/f0$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/internal/f0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
