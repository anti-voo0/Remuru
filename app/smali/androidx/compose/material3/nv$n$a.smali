.class final Landroidx/compose/material3/nv$n$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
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
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1"
    f = "SearchBar.kt"
    i = {}
    l = {
        0x23d
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/runtime/b5;

.field final synthetic c:Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/activity/m;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Lkotlinx/coroutines/r0;

.field final synthetic g:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/runtime/b5;Lkotlinx/coroutines/flow/i;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/b5;",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/activity/m;",
            ">;",
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/nv$n$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/nv$n$a;->b:Landroidx/compose/runtime/b5;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/nv$n$a;->c:Lkotlinx/coroutines/flow/i;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/nv$n$a;->d:Landroidx/compose/animation/core/c;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/nv$n$a;->e:Lkotlin/jvm/functions/Function1;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/nv$n$a;->f:Lkotlinx/coroutines/r0;

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/nv$n$a;->g:Landroidx/compose/runtime/e5;

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/nv$n$a;->h:Landroidx/compose/runtime/e5;

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/nv$n$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/nv$n$a;->b:Landroidx/compose/runtime/b5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/nv$n$a;->c:Lkotlinx/coroutines/flow/i;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/nv$n$a;->d:Landroidx/compose/animation/core/c;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/nv$n$a;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/nv$n$a;->f:Lkotlinx/coroutines/r0;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/nv$n$a;->g:Landroidx/compose/runtime/e5;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/nv$n$a;->h:Landroidx/compose/runtime/e5;

    .line 17
    move-object v8, p1

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/nv$n$a;-><init>(Landroidx/compose/runtime/b5;Lkotlinx/coroutines/flow/i;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 21
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/material3/nv$n$a;->j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/nv$n$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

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
    :try_start_1
    iget-object p1, p0, Landroidx/compose/material3/nv$n$a;->b:Landroidx/compose/runtime/b5;

    .line 27
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 29
    invoke-interface {p1, v1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 32
    iget-object p1, p0, Landroidx/compose/material3/nv$n$a;->c:Lkotlinx/coroutines/flow/i;

    .line 34
    new-instance v1, Landroidx/compose/material3/nv$n$a$a;

    .line 36
    iget-object v3, p0, Landroidx/compose/material3/nv$n$a;->g:Landroidx/compose/runtime/e5;

    .line 38
    iget-object v4, p0, Landroidx/compose/material3/nv$n$a;->h:Landroidx/compose/runtime/e5;

    .line 40
    iget-object v5, p0, Landroidx/compose/material3/nv$n$a;->d:Landroidx/compose/animation/core/c;

    .line 42
    invoke-direct {v1, v3, v4, v5}, Landroidx/compose/material3/nv$n$a$a;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/c;)V

    .line 45
    iput v2, p0, Landroidx/compose/material3/nv$n$a;->a:I

    .line 47
    invoke-interface {p1, v1, p0}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_2

    .line 53
    return-object v0

    .line 54
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/nv$n$a;->b:Landroidx/compose/runtime/b5;

    .line 56
    iget-object v0, p0, Landroidx/compose/material3/nv$n$a;->d:Landroidx/compose/animation/core/c;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Number;

    .line 64
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 67
    move-result v0

    .line 68
    invoke-interface {p1, v0}, Landroidx/compose/runtime/b5;->A(F)V

    .line 71
    iget-object p1, p0, Landroidx/compose/material3/nv$n$a;->e:Lkotlin/jvm/functions/Function1;

    .line 73
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 75
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 78
    goto :goto_1

    .line 79
    :catch_0
    iget-object v1, p0, Landroidx/compose/material3/nv$n$a;->f:Lkotlinx/coroutines/r0;

    .line 81
    new-instance v2, Landroidx/compose/material3/nv$n$a$b;

    .line 83
    iget-object v3, p0, Landroidx/compose/material3/nv$n$a;->d:Landroidx/compose/animation/core/c;

    .line 85
    iget-object v4, p0, Landroidx/compose/material3/nv$n$a;->b:Landroidx/compose/runtime/b5;

    .line 87
    iget-object v5, p0, Landroidx/compose/material3/nv$n$a;->g:Landroidx/compose/runtime/e5;

    .line 89
    iget-object v6, p0, Landroidx/compose/material3/nv$n$a;->h:Landroidx/compose/runtime/e5;

    .line 91
    const/4 v7, 0x0

    .line 92
    invoke-direct/range {v2 .. v7}, Landroidx/compose/material3/nv$n$a$b;-><init>(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 95
    const/4 p1, 0x0

    .line 96
    const/4 v3, 0x0

    .line 97
    const/4 v5, 0x3

    .line 98
    const/4 v6, 0x0

    .line 99
    move-object v4, v2

    .line 100
    move-object v2, p1

    .line 101
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 104
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    return-object p1
.end method

.method public final j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/nv$n$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/nv$n$a;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/material3/nv$n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
