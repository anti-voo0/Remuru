.class final Landroidx/compose/foundation/gestures/n0$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ContentInViewNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/n0;->yc(J)V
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
    c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2"
    f = "ContentInViewNode.kt"
    i = {}
    l = {
        0xd4
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/n0;

.field final synthetic d:Landroidx/compose/foundation/gestures/m6;

.field final synthetic e:Landroidx/compose/foundation/gestures/k0;

.field final synthetic f:J


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/n0;",
            "Landroidx/compose/foundation/gestures/m6;",
            "Landroidx/compose/foundation/gestures/k0;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/n0$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/n0$c;->d:Landroidx/compose/foundation/gestures/m6;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/n0$c;->e:Landroidx/compose/foundation/gestures/k0;

    .line 7
    iput-wide p4, p0, Landroidx/compose/foundation/gestures/n0$c;->f:J

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Landroidx/compose/foundation/gestures/n0$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/n0$c;->d:Landroidx/compose/foundation/gestures/m6;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/n0$c;->e:Landroidx/compose/foundation/gestures/k0;

    .line 9
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/n0$c;->f:J

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/gestures/n0$c;-><init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;JLkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/n0$c;->b:Ljava/lang/Object;

    .line 17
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0$c;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/n0$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    move-object p1, v0

    .line 18
    goto :goto_2

    .line 19
    :catch_0
    move-exception v0

    .line 20
    move-object p1, v0

    .line 21
    move-object v4, p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p1

    .line 31
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 34
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->b:Ljava/lang/Object;

    .line 36
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 38
    invoke-interface {p1}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Lkotlinx/coroutines/o2;->A(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m2;

    .line 45
    move-result-object v11

    .line 46
    :try_start_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 48
    invoke-static {p1, v2}, Landroidx/compose/foundation/gestures/n0;->nc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 51
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 53
    invoke-static {p1}, Landroidx/compose/foundation/gestures/n0;->kc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/g5;

    .line 56
    move-result-object p1

    .line 57
    sget-object v1, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 59
    new-instance v5, Landroidx/compose/foundation/gestures/n0$c$a;

    .line 61
    iget-object v6, p0, Landroidx/compose/foundation/gestures/n0$c;->d:Landroidx/compose/foundation/gestures/m6;

    .line 63
    iget-object v7, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 65
    iget-object v8, p0, Landroidx/compose/foundation/gestures/n0$c;->e:Landroidx/compose/foundation/gestures/k0;

    .line 67
    iget-wide v9, p0, Landroidx/compose/foundation/gestures/n0$c;->f:J

    .line 69
    const/4 v12, 0x0

    .line 70
    invoke-direct/range {v5 .. v12}, Landroidx/compose/foundation/gestures/n0$c$a;-><init>(Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;JLkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)V

    .line 73
    iput v2, p0, Landroidx/compose/foundation/gestures/n0$c;->a:I

    .line 75
    invoke-virtual {p1, v1, v5, p0}, Landroidx/compose/foundation/gestures/g5;->B(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_2

    .line 81
    return-object v0

    .line 82
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 84
    invoke-static {p1}, Landroidx/compose/foundation/gestures/n0;->hc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/j0;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/j0;->i()V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 93
    invoke-static {p1, v3}, Landroidx/compose/foundation/gestures/n0;->nc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 96
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 98
    invoke-static {p1}, Landroidx/compose/foundation/gestures/n0;->hc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/j0;

    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1, v4}, Landroidx/compose/foundation/gestures/j0;->c(Ljava/lang/Throwable;)V

    .line 105
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 107
    invoke-static {p1, v3}, Landroidx/compose/foundation/gestures/n0;->oc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 110
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    return-object p1

    .line 113
    :goto_1
    :try_start_2
    throw v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    :goto_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 116
    invoke-static {v0, v3}, Landroidx/compose/foundation/gestures/n0;->nc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 119
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 121
    invoke-static {v0}, Landroidx/compose/foundation/gestures/n0;->hc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/j0;

    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/gestures/j0;->c(Ljava/lang/Throwable;)V

    .line 128
    iget-object v0, p0, Landroidx/compose/foundation/gestures/n0$c;->c:Landroidx/compose/foundation/gestures/n0;

    .line 130
    invoke-static {v0, v3}, Landroidx/compose/foundation/gestures/n0;->oc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 133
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/n0$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/n0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
