.class final Landroidx/work/impl/constraints/d$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WorkConstraintsTracker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/constraints/d;->a(Landroidx/work/e;)Lkotlinx/coroutines/flow/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/channels/j0<",
        "-",
        "Landroidx/work/impl/constraints/b;",
        ">;",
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
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lkotlinx/coroutines/channels/j0;",
        "Landroidx/work/impl/constraints/b;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/channels/j0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1"
    f = "WorkConstraintsTracker.kt"
    i = {}
    l = {
        0xb2
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/work/e;

.field final synthetic d:Landroidx/work/impl/constraints/d;


# direct methods
.method constructor <init>(Landroidx/work/e;Landroidx/work/impl/constraints/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/e;",
            "Landroidx/work/impl/constraints/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/constraints/d$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/constraints/d$a;->c:Landroidx/work/e;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/constraints/d$a;->d:Landroidx/work/impl/constraints/d;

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
    new-instance v0, Landroidx/work/impl/constraints/d$a;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/constraints/d$a;->c:Landroidx/work/e;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/constraints/d$a;->d:Landroidx/work/impl/constraints/d;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/work/impl/constraints/d$a;-><init>(Landroidx/work/e;Landroidx/work/impl/constraints/d;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/work/impl/constraints/d$a;->b:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/constraints/d$a;->j(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/work/impl/constraints/d$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_1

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
    iget-object p1, p0, Landroidx/work/impl/constraints/d$a;->b:Ljava/lang/Object;

    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, Lkotlinx/coroutines/channels/j0;

    .line 30
    iget-object p1, p0, Landroidx/work/impl/constraints/d$a;->c:Landroidx/work/e;

    .line 32
    invoke-virtual {p1}, Landroidx/work/e;->d()Landroid/net/NetworkRequest;

    .line 35
    move-result-object p1

    .line 36
    const/4 v1, 0x0

    .line 37
    if-nez p1, :cond_2

    .line 39
    invoke-interface {v3}, Lkotlinx/coroutines/channels/j0;->c()Lkotlinx/coroutines/channels/m0;

    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1, v1, v2, v1}, Lkotlinx/coroutines/channels/m0$a;->a(Lkotlinx/coroutines/channels/m0;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    .line 46
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p1

    .line 49
    :cond_2
    new-instance v6, Landroidx/work/impl/constraints/d$a$c;

    .line 51
    iget-object v4, p0, Landroidx/work/impl/constraints/d$a;->d:Landroidx/work/impl/constraints/d;

    .line 53
    invoke-direct {v6, v4, v3, v1}, Landroidx/work/impl/constraints/d$a$c;-><init>(Landroidx/work/impl/constraints/d;Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)V

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v7, 0x3

    .line 59
    const/4 v8, 0x0

    .line 60
    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 63
    move-result-object v1

    .line 64
    new-instance v4, Landroidx/work/impl/constraints/d$a$b;

    .line 66
    invoke-direct {v4, v1, v3}, Landroidx/work/impl/constraints/d$a$b;-><init>(Lkotlinx/coroutines/m2;Lkotlinx/coroutines/channels/j0;)V

    .line 69
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 71
    const/16 v5, 0x1e

    .line 73
    if-lt v1, v5, :cond_3

    .line 75
    sget-object v1, Landroidx/work/impl/constraints/h;->a:Landroidx/work/impl/constraints/h;

    .line 77
    iget-object v5, p0, Landroidx/work/impl/constraints/d$a;->d:Landroidx/work/impl/constraints/d;

    .line 79
    invoke-static {v5}, Landroidx/work/impl/constraints/d;->d(Landroidx/work/impl/constraints/d;)Landroid/net/ConnectivityManager;

    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v1, v5, p1, v4}, Landroidx/work/impl/constraints/h;->c(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;

    .line 86
    move-result-object p1

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    sget-object v1, Landroidx/work/impl/constraints/c;->b:Landroidx/work/impl/constraints/c$a;

    .line 90
    iget-object v5, p0, Landroidx/work/impl/constraints/d$a;->d:Landroidx/work/impl/constraints/d;

    .line 92
    invoke-static {v5}, Landroidx/work/impl/constraints/d;->d(Landroidx/work/impl/constraints/d;)Landroid/net/ConnectivityManager;

    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v1, v5, p1, v4}, Landroidx/work/impl/constraints/c$a;->a(Landroid/net/ConnectivityManager;Landroid/net/NetworkRequest;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;

    .line 99
    move-result-object p1

    .line 100
    :goto_0
    new-instance v1, Landroidx/work/impl/constraints/d$a$a;

    .line 102
    invoke-direct {v1, p1}, Landroidx/work/impl/constraints/d$a$a;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 105
    iput v2, p0, Landroidx/work/impl/constraints/d$a;->a:I

    .line 107
    invoke-static {v3, v1, p0}, Lkotlinx/coroutines/channels/h0;->b(Lkotlinx/coroutines/channels/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v0, :cond_4

    .line 113
    return-object v0

    .line 114
    :cond_4
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/j0<",
            "-",
            "Landroidx/work/impl/constraints/b;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/constraints/d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/work/impl/constraints/d$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/work/impl/constraints/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
