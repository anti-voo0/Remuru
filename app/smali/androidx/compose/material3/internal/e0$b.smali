.class final Landroidx/compose/material3/internal/e0$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnimatedShape.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/e0;->b(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$3$1"
    f = "AnimatedShape.kt"
    i = {
        0x0
    }
    l = {
        0x8c
    }
    m = "invokeSuspend"
    n = {
        "$this$LaunchedEffect"
    }
    s = {
        "L$0"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/shape/n;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/material3/internal/f0;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/material3/internal/f0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/shape/n;",
            ">;",
            "Landroidx/compose/material3/internal/f0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/internal/e0$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/e0$b;->d:Lkotlinx/coroutines/channels/p;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/e0$b;->e:Landroidx/compose/material3/internal/f0;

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
    new-instance v0, Landroidx/compose/material3/internal/e0$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/e0$b;->d:Lkotlinx/coroutines/channels/p;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/e0$b;->e:Landroidx/compose/material3/internal/f0;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/material3/internal/e0$b;-><init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/material3/internal/f0;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/material3/internal/e0$b;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/e0$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/material3/internal/e0$b;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/compose/material3/internal/e0$b;->a:Ljava/lang/Object;

    .line 12
    check-cast v1, Lkotlinx/coroutines/channels/r;

    .line 14
    iget-object v3, p0, Landroidx/compose/material3/internal/e0$b;->c:Ljava/lang/Object;

    .line 16
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/compose/material3/internal/e0$b;->c:Ljava/lang/Object;

    .line 35
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 37
    iget-object v1, p0, Landroidx/compose/material3/internal/e0$b;->d:Lkotlinx/coroutines/channels/p;

    .line 39
    invoke-interface {v1}, Lkotlinx/coroutines/channels/l0;->iterator()Lkotlinx/coroutines/channels/r;

    .line 42
    move-result-object v1

    .line 43
    move-object v3, p1

    .line 44
    :goto_0
    iput-object v3, p0, Landroidx/compose/material3/internal/e0$b;->c:Ljava/lang/Object;

    .line 46
    iput-object v1, p0, Landroidx/compose/material3/internal/e0$b;->a:Ljava/lang/Object;

    .line 48
    iput v2, p0, Landroidx/compose/material3/internal/e0$b;->b:I

    .line 50
    invoke-interface {v1, p0}, Lkotlinx/coroutines/channels/r;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 59
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 65
    invoke-interface {v1}, Lkotlinx/coroutines/channels/r;->next()Ljava/lang/Object;

    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Landroidx/compose/foundation/shape/n;

    .line 71
    iget-object v4, p0, Landroidx/compose/material3/internal/e0$b;->d:Lkotlinx/coroutines/channels/p;

    .line 73
    invoke-interface {v4}, Lkotlinx/coroutines/channels/l0;->B()Ljava/lang/Object;

    .line 76
    move-result-object v4

    .line 77
    invoke-static {v4}, Lkotlinx/coroutines/channels/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    move-result-object v4

    .line 81
    check-cast v4, Landroidx/compose/foundation/shape/n;

    .line 83
    if-nez v4, :cond_3

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    move-object p1, v4

    .line 87
    :goto_2
    new-instance v6, Landroidx/compose/material3/internal/e0$b$a;

    .line 89
    iget-object v4, p0, Landroidx/compose/material3/internal/e0$b;->e:Landroidx/compose/material3/internal/f0;

    .line 91
    const/4 v5, 0x0

    .line 92
    invoke-direct {v6, v4, p1, v5}, Landroidx/compose/material3/internal/e0$b$a;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/n;Lkotlin/coroutines/Continuation;)V

    .line 95
    const/4 v7, 0x3

    .line 96
    const/4 v8, 0x0

    .line 97
    const/4 v4, 0x0

    .line 98
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/e0$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/internal/e0$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/internal/e0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
