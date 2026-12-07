.class final Landroidx/compose/foundation/d$m;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Clickable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/d;->Vc(JZ)V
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
    c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteractionStart$3$1"
    f = "Clickable.kt"
    i = {}
    l = {
        0x840,
        0x841
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/interaction/j;

.field final synthetic c:Landroidx/compose/foundation/interaction/l$b;

.field final synthetic d:Z

.field final synthetic e:Landroidx/compose/foundation/d;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;ZLandroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/interaction/l$b;",
            "Z",
            "Landroidx/compose/foundation/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/d$m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/d$m;->b:Landroidx/compose/foundation/interaction/j;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/d$m;->c:Landroidx/compose/foundation/interaction/l$b;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/d$m;->d:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/d$m;->e:Landroidx/compose/foundation/d;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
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
    new-instance v0, Landroidx/compose/foundation/d$m;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/d$m;->b:Landroidx/compose/foundation/interaction/j;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/d$m;->c:Landroidx/compose/foundation/interaction/l$b;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/d$m;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/d$m;->e:Landroidx/compose/foundation/d;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/d$m;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/l$b;ZLandroidx/compose/foundation/d;Lkotlin/coroutines/Continuation;)V

    .line 15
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/d$m;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/d$m;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    invoke-static {}, Landroidx/compose/foundation/c2;->a()J

    .line 35
    move-result-wide v4

    .line 36
    iput v3, p0, Landroidx/compose/foundation/d$m;->a:I

    .line 38
    invoke-static {v4, v5, p0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_3

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/d$m;->b:Landroidx/compose/foundation/interaction/j;

    .line 47
    iget-object v1, p0, Landroidx/compose/foundation/d$m;->c:Landroidx/compose/foundation/interaction/l$b;

    .line 49
    iput v2, p0, Landroidx/compose/foundation/d$m;->a:I

    .line 51
    invoke-interface {p1, v1, p0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_4

    .line 57
    :goto_1
    return-object v0

    .line 58
    :cond_4
    :goto_2
    iget-boolean p1, p0, Landroidx/compose/foundation/d$m;->d:Z

    .line 60
    if-eqz p1, :cond_5

    .line 62
    iget-object p1, p0, Landroidx/compose/foundation/d$m;->e:Landroidx/compose/foundation/d;

    .line 64
    iget-object v0, p0, Landroidx/compose/foundation/d$m;->c:Landroidx/compose/foundation/interaction/l$b;

    .line 66
    invoke-static {p1, v0}, Landroidx/compose/foundation/d;->Bc(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;)V

    .line 69
    goto :goto_3

    .line 70
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/d$m;->e:Landroidx/compose/foundation/d;

    .line 72
    iget-object v0, p0, Landroidx/compose/foundation/d$m;->c:Landroidx/compose/foundation/interaction/l$b;

    .line 74
    invoke-static {p1, v0}, Landroidx/compose/foundation/d;->Cc(Landroidx/compose/foundation/d;Landroidx/compose/foundation/interaction/l$b;)V

    .line 77
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/d$m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/d$m;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/d$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
