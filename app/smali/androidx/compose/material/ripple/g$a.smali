.class final Landroidx/compose/material/ripple/g$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CommonRipple.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/ripple/g;->lc(Landroidx/compose/foundation/interaction/l$b;JF)V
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
    c = "androidx.compose.material.ripple.CommonRippleNode$addRipple$2"
    f = "CommonRipple.kt"
    i = {}
    l = {
        0x52
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material/ripple/m;

.field final synthetic c:Landroidx/compose/material/ripple/g;

.field final synthetic d:Landroidx/compose/foundation/interaction/l$b;


# direct methods
.method constructor <init>(Landroidx/compose/material/ripple/m;Landroidx/compose/material/ripple/g;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/ripple/m;",
            "Landroidx/compose/material/ripple/g;",
            "Landroidx/compose/foundation/interaction/l$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/ripple/g$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/ripple/g$a;->b:Landroidx/compose/material/ripple/m;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 5
    iput-object p3, p0, Landroidx/compose/material/ripple/g$a;->d:Landroidx/compose/foundation/interaction/l$b;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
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
    new-instance p1, Landroidx/compose/material/ripple/g$a;

    .line 3
    iget-object v0, p0, Landroidx/compose/material/ripple/g$a;->b:Landroidx/compose/material/ripple/m;

    .line 5
    iget-object v1, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 7
    iget-object v2, p0, Landroidx/compose/material/ripple/g$a;->d:Landroidx/compose/foundation/interaction/l$b;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/compose/material/ripple/g$a;-><init>(Landroidx/compose/material/ripple/m;Landroidx/compose/material/ripple/g;Landroidx/compose/foundation/interaction/l$b;Lkotlin/coroutines/Continuation;)V

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/ripple/g$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material/ripple/g$a;->a:I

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
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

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
    :try_start_1
    iget-object p1, p0, Landroidx/compose/material/ripple/g$a;->b:Landroidx/compose/material/ripple/m;

    .line 29
    iput v2, p0, Landroidx/compose/material/ripple/g$a;->a:I

    .line 31
    invoke-virtual {p1, p0}, Landroidx/compose/material/ripple/m;->f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    if-ne p1, v0, :cond_2

    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 40
    invoke-static {p1}, Landroidx/compose/material/ripple/g;->wc(Landroidx/compose/material/ripple/g;)Landroidx/collection/r2;

    .line 43
    move-result-object p1

    .line 44
    iget-object v0, p0, Landroidx/compose/material/ripple/g$a;->d:Landroidx/compose/foundation/interaction/l$b;

    .line 46
    invoke-virtual {p1, v0}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object p1, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 51
    invoke-static {p1}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 54
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object p1

    .line 57
    :goto_1
    iget-object v0, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 59
    invoke-static {v0}, Landroidx/compose/material/ripple/g;->wc(Landroidx/compose/material/ripple/g;)Landroidx/collection/r2;

    .line 62
    move-result-object v0

    .line 63
    iget-object v1, p0, Landroidx/compose/material/ripple/g$a;->d:Landroidx/compose/foundation/interaction/l$b;

    .line 65
    invoke-virtual {v0, v1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    iget-object v0, p0, Landroidx/compose/material/ripple/g$a;->c:Landroidx/compose/material/ripple/g;

    .line 70
    invoke-static {v0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 73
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/ripple/g$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/ripple/g$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/ripple/g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
