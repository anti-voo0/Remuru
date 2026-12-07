.class final Landroidx/compose/foundation/g2$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Clickable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/g2;->zd(Landroidx/compose/ui/input/pointer/f0;)V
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
    c = "androidx.compose.foundation.CombinedClickableNode$handleDownEvent$1"
    f = "Clickable.kt"
    i = {}
    l = {
        0x4f9
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/g2;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/g2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/g2$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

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
    new-instance p1, Landroidx/compose/foundation/g2$c;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/compose/foundation/g2$c;-><init>(Landroidx/compose/foundation/g2;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/g2$c;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/g2$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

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
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 27
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {p1, v1}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/compose/ui/platform/l5;

    .line 37
    invoke-interface {p1}, Landroidx/compose/ui/platform/l5;->j()J

    .line 40
    move-result-wide v3

    .line 41
    iput v2, p0, Landroidx/compose/foundation/g2$c;->a:I

    .line 43
    invoke-static {v3, v4, p0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_2

    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 52
    invoke-static {p1}, Landroidx/compose/foundation/g2;->ld(Landroidx/compose/foundation/g2;)Lkotlin/jvm/functions/Function0;

    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_3

    .line 58
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 61
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 63
    invoke-virtual {p1}, Landroidx/compose/foundation/g2;->xd()Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 69
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 71
    invoke-static {}, Landroidx/compose/ui/platform/o1;->s()Landroidx/compose/runtime/g6;

    .line 74
    move-result-object v0

    .line 75
    invoke-static {p1, v0}, Landroidx/compose/ui/node/i;->a(Landroidx/compose/ui/node/h;Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lq0/a;

    .line 81
    sget-object v0, Lq0/b;->b:Lq0/b$a;

    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    sget-object v0, Lq0/d;->a:Lq0/d;

    .line 88
    invoke-virtual {v0}, Lq0/d;->f()I

    .line 91
    move-result v0

    .line 92
    invoke-interface {p1, v0}, Lq0/a;->a(I)V

    .line 95
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 97
    invoke-static {p1, v2}, Landroidx/compose/foundation/g2;->rd(Landroidx/compose/foundation/g2;Z)V

    .line 100
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 102
    invoke-static {p1}, Landroidx/compose/foundation/g2;->md(Landroidx/compose/foundation/g2;)Lkotlinx/coroutines/m2;

    .line 105
    move-result-object p1

    .line 106
    const/4 v0, 0x0

    .line 107
    if-eqz p1, :cond_5

    .line 109
    invoke-static {p1, v0, v2, v0}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 112
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 114
    invoke-static {p1, v0}, Landroidx/compose/foundation/g2;->sd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V

    .line 117
    iget-object p1, p0, Landroidx/compose/foundation/g2$c;->b:Landroidx/compose/foundation/g2;

    .line 119
    invoke-static {p1, v0}, Landroidx/compose/foundation/g2;->qd(Landroidx/compose/foundation/g2;Lkotlinx/coroutines/m2;)V

    .line 122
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/g2$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/g2$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/g2$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
