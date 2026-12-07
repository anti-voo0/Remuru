.class final Landroidx/compose/animation/k2$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnimationModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/k2;->gc(J)J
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
    c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1"
    f = "AnimationModifier.kt"
    i = {}
    l = {
        0xf2
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/animation/k2$a;

.field final synthetic c:J

.field final synthetic d:Landroidx/compose/animation/k2;


# direct methods
.method constructor <init>(Landroidx/compose/animation/k2$a;JLandroidx/compose/animation/k2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/k2$a;",
            "J",
            "Landroidx/compose/animation/k2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/animation/k2$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/k2$b;->b:Landroidx/compose/animation/k2$a;

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/k2$b;->c:J

    .line 5
    iput-object p4, p0, Landroidx/compose/animation/k2$b;->d:Landroidx/compose/animation/k2;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/animation/k2$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/k2$b;->b:Landroidx/compose/animation/k2$a;

    .line 5
    iget-wide v2, p0, Landroidx/compose/animation/k2$b;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/animation/k2$b;->d:Landroidx/compose/animation/k2;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/k2$b;-><init>(Landroidx/compose/animation/k2$a;JLandroidx/compose/animation/k2;Lkotlin/coroutines/Continuation;)V

    .line 13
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/k2$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/animation/k2$b;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    move-object v8, p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1

    .line 23
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 26
    iget-object p1, p0, Landroidx/compose/animation/k2$b;->b:Landroidx/compose/animation/k2$a;

    .line 28
    invoke-virtual {p1}, Landroidx/compose/animation/k2$a;->e()Landroidx/compose/animation/core/c;

    .line 31
    move-result-object v3

    .line 32
    iget-wide v4, p0, Landroidx/compose/animation/k2$b;->c:J

    .line 34
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 37
    move-result-object v4

    .line 38
    iget-object p1, p0, Landroidx/compose/animation/k2$b;->d:Landroidx/compose/animation/k2;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/animation/k2;->jc()Landroidx/compose/animation/core/n;

    .line 43
    move-result-object v5

    .line 44
    iput v2, p0, Landroidx/compose/animation/k2$b;->a:I

    .line 46
    const/16 v9, 0xc

    .line 48
    const/4 v10, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v7, 0x0

    .line 51
    move-object v8, p0

    .line 52
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_2

    .line 58
    return-object v0

    .line 59
    :cond_2
    :goto_0
    check-cast p1, Landroidx/compose/animation/core/l;

    .line 61
    invoke-virtual {p1}, Landroidx/compose/animation/core/l;->a()Landroidx/compose/animation/core/i;

    .line 64
    move-result-object v0

    .line 65
    sget-object v1, Landroidx/compose/animation/core/i;->Finished:Landroidx/compose/animation/core/i;

    .line 67
    if-ne v0, v1, :cond_3

    .line 69
    iget-object v0, v8, Landroidx/compose/animation/k2$b;->d:Landroidx/compose/animation/k2;

    .line 71
    invoke-virtual {v0}, Landroidx/compose/animation/k2;->kc()Lkotlin/jvm/functions/Function2;

    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_3

    .line 77
    iget-object v1, v8, Landroidx/compose/animation/k2$b;->b:Landroidx/compose/animation/k2$a;

    .line 79
    invoke-virtual {v1}, Landroidx/compose/animation/k2$a;->f()J

    .line 82
    move-result-wide v1

    .line 83
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p1}, Landroidx/compose/animation/core/l;->b()Landroidx/compose/animation/core/p;

    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 94
    move-result-object p1

    .line 95
    invoke-interface {v0, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/k2$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/animation/k2$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/animation/k2$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
