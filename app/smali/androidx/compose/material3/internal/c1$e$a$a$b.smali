.class final Landroidx/compose/material3/internal/c1$e$a$a$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "BasicTooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/internal/c1$e$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3"
    f = "BasicTooltip.kt"
    i = {}
    l = {
        0xe0,
        0xe3,
        0xe3
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lkotlinx/coroutines/flow/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/i0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/material3/o90;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/flow/i0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/i0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/material3/o90;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/internal/c1$e$a$a$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->c:Lkotlinx/coroutines/flow/i0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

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
    new-instance p1, Landroidx/compose/material3/internal/c1$e$a$a$b;

    .line 3
    iget-object v0, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->c:Lkotlinx/coroutines/flow/i0;

    .line 5
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/material3/internal/c1$e$a$a$b;-><init>(Lkotlinx/coroutines/flow/i0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 11
    if-eq v1, v5, :cond_2

    .line 13
    if-eq v1, v4, :cond_1

    .line 15
    if-eq v1, v3, :cond_0

    .line 17
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->a:Ljava/lang/Object;

    .line 27
    check-cast v0, Ljava/lang/Throwable;

    .line 29
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    goto :goto_4

    .line 33
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    :try_start_1
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->c:Lkotlinx/coroutines/flow/i0;

    .line 48
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 50
    invoke-interface {p1, v1}, Lkotlinx/coroutines/flow/h0;->e(Ljava/lang/Object;)Z

    .line 53
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 55
    sget-object v1, Landroidx/compose/foundation/z4;->PreventUserInput:Landroidx/compose/foundation/z4;

    .line 57
    iput v5, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->b:I

    .line 59
    invoke-interface {p1, v1, p0}, Landroidx/compose/material3/o90;->c(Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    if-ne p1, v0, :cond_4

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 68
    invoke-interface {p1}, Landroidx/compose/material3/o90;->isVisible()Z

    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_5

    .line 74
    iget-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->c:Lkotlinx/coroutines/flow/i0;

    .line 76
    new-instance v1, Landroidx/compose/material3/internal/c1$e$a$a$b$a;

    .line 78
    iget-object v3, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 80
    invoke-direct {v1, v3, v2}, Landroidx/compose/material3/internal/c1$e$a$a$b$a;-><init>(Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 83
    iput v4, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->b:I

    .line 85
    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/flow/k;->A(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_5

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    return-object p1

    .line 95
    :goto_2
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 97
    invoke-interface {v1}, Landroidx/compose/material3/o90;->isVisible()Z

    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_7

    .line 103
    iget-object v1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->c:Lkotlinx/coroutines/flow/i0;

    .line 105
    new-instance v4, Landroidx/compose/material3/internal/c1$e$a$a$b$a;

    .line 107
    iget-object v5, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->d:Landroidx/compose/material3/o90;

    .line 109
    invoke-direct {v4, v5, v2}, Landroidx/compose/material3/internal/c1$e$a$a$b$a;-><init>(Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 112
    iput-object p1, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->a:Ljava/lang/Object;

    .line 114
    iput v3, p0, Landroidx/compose/material3/internal/c1$e$a$a$b;->b:I

    .line 116
    invoke-static {v1, v4, p0}, Lkotlinx/coroutines/flow/k;->A(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    move-result-object v1

    .line 120
    if-ne v1, v0, :cond_6

    .line 122
    :goto_3
    return-object v0

    .line 123
    :cond_6
    move-object v0, p1

    .line 124
    :goto_4
    move-object p1, v0

    .line 125
    :cond_7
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/internal/c1$e$a$a$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/internal/c1$e$a$a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
