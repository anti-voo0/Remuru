.class final Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/g0$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1"
    f = "TextFieldSelectionState.kt"
    i = {}
    l = {
        0x72a,
        0x732
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/v3;

.field final synthetic d:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic e:J

.field final synthetic f:Landroidx/compose/foundation/interaction/j;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/v3;Landroidx/compose/foundation/text/input/internal/selection/a0;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/v3;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "J",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->c:Landroidx/compose/foundation/gestures/v3;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->e:J

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->f:Landroidx/compose/foundation/interaction/j;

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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->c:Landroidx/compose/foundation/gestures/v3;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->e:J

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->f:Landroidx/compose/foundation/interaction/j;

    .line 11
    move-object v6, p2

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;-><init>(Landroidx/compose/foundation/gestures/v3;Landroidx/compose/foundation/text/input/internal/selection/a0;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->a:I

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
    goto :goto_3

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->b:Ljava/lang/Object;

    .line 34
    move-object v4, p1

    .line 35
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 37
    new-instance v5, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;

    .line 39
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 41
    iget-wide v7, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->e:J

    .line 43
    iget-object v9, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->f:Landroidx/compose/foundation/interaction/j;

    .line 45
    const/4 v10, 0x0

    .line 46
    invoke-direct/range {v5 .. v10}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V

    .line 49
    const/4 p1, 0x0

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v8, 0x3

    .line 52
    const/4 v9, 0x0

    .line 53
    move-object v7, v5

    .line 54
    move-object v5, p1

    .line 55
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 58
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->c:Landroidx/compose/foundation/gestures/v3;

    .line 60
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->a:I

    .line 62
    invoke-interface {p1, p0}, Landroidx/compose/foundation/gestures/v3;->l8(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_3

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 71
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    move-result p1

    .line 75
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 77
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u0()Landroidx/compose/foundation/interaction/l$b;

    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_5

    .line 83
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->f:Landroidx/compose/foundation/interaction/j;

    .line 85
    if-eqz p1, :cond_4

    .line 87
    new-instance p1, Landroidx/compose/foundation/interaction/l$c;

    .line 89
    invoke-direct {p1, v1}, Landroidx/compose/foundation/interaction/l$c;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    new-instance p1, Landroidx/compose/foundation/interaction/l$a;

    .line 95
    invoke-direct {p1, v1}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 98
    :goto_1
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->a:I

    .line 100
    invoke-interface {v3, p1, p0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    move-result-object p1

    .line 104
    if-ne p1, v0, :cond_5

    .line 106
    :goto_2
    return-object v0

    .line 107
    :cond_5
    :goto_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 109
    const/4 v0, 0x0

    .line 110
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->h1(Landroidx/compose/foundation/interaction/l$b;)V

    .line 113
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
