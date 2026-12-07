.class final Landroidx/compose/material3/si$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextField.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/si;->Hc()V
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
    c = "androidx.compose.material3.IndicatorLineNode$invalidateIndicator$1"
    f = "TextField.kt"
    i = {}
    l = {
        0x63f
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material3/si;


# direct methods
.method constructor <init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/si;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/si$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Landroidx/compose/material3/si$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/compose/material3/si$a;-><init>(Landroidx/compose/material3/si;Lkotlin/coroutines/Continuation;)V

    .line 8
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/si$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/si$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_2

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
    iget-object p1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 27
    invoke-static {p1}, Landroidx/compose/material3/si;->tc(Landroidx/compose/material3/si;)Landroidx/compose/animation/core/c;

    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_4

    .line 33
    iget-object p1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 35
    invoke-static {p1}, Landroidx/compose/material3/si;->uc(Landroidx/compose/material3/si;)Landroidx/compose/material3/j40;

    .line 38
    move-result-object p1

    .line 39
    iget-object v1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 41
    invoke-static {v1}, Landroidx/compose/material3/si;->vc(Landroidx/compose/material3/si;)Z

    .line 44
    move-result v1

    .line 45
    iget-object v4, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 47
    invoke-static {v4}, Landroidx/compose/material3/si;->Bc(Landroidx/compose/material3/si;)Z

    .line 50
    move-result v4

    .line 51
    iget-object v5, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 53
    invoke-static {v5}, Landroidx/compose/material3/si;->wc(Landroidx/compose/material3/si;)Z

    .line 56
    move-result v5

    .line 57
    invoke-virtual {p1, v1, v4, v5}, Landroidx/compose/material3/j40;->X(ZZZ)J

    .line 60
    move-result-wide v4

    .line 61
    invoke-static {v4, v5}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 64
    move-result-object v4

    .line 65
    iget-object p1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 67
    invoke-static {p1}, Landroidx/compose/material3/si;->vc(Landroidx/compose/material3/si;)Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 73
    iget-object p1, p0, Landroidx/compose/material3/si$a;->b:Landroidx/compose/material3/si;

    .line 75
    sget-object v1, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 77
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    invoke-static {}, Landroidx/compose/material3/wj;->n()Landroidx/compose/runtime/g6;

    .line 83
    move-result-object v1

    .line 84
    invoke-static {p1, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Landroidx/compose/material3/im;

    .line 90
    sget-object v1, Lc0/h1;->FastEffects:Lc0/h1;

    .line 92
    invoke-static {p1, v1}, Landroidx/compose/material3/jm;->a(Landroidx/compose/material3/im;Lc0/h1;)Landroidx/compose/animation/core/z0;

    .line 95
    move-result-object p1

    .line 96
    :goto_0
    move-object v5, p1

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    const/4 p1, 0x0

    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-static {p1, v2, v1}, Landroidx/compose/animation/core/o;->p(IILjava/lang/Object;)Landroidx/compose/animation/core/m2;

    .line 103
    move-result-object p1

    .line 104
    goto :goto_0

    .line 105
    :goto_1
    iput v2, p0, Landroidx/compose/material3/si$a;->a:I

    .line 107
    const/16 v9, 0xc

    .line 109
    const/4 v10, 0x0

    .line 110
    const/4 v6, 0x0

    .line 111
    const/4 v7, 0x0

    .line 112
    move-object v8, p0

    .line 113
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_3

    .line 119
    return-object v0

    .line 120
    :cond_3
    :goto_2
    check-cast p1, Landroidx/compose/animation/core/l;

    .line 122
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/si$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/si$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/si$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
