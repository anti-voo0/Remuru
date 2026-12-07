.class final Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/g0$b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1"
    f = "TextFieldSelectionState.kt"
    i = {
        0x1
    }
    l = {
        0x722,
        0x727
    }
    m = "invokeSuspend"
    n = {
        "press"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic d:J

.field final synthetic e:Landroidx/compose/foundation/interaction/j;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "J",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    iput-wide p2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->d:J

    .line 5
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->e:Landroidx/compose/foundation/interaction/j;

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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->d:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->e:Landroidx/compose/foundation/interaction/j;

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;JLandroidx/compose/foundation/interaction/j;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->b:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_1

    .line 12
    if-ne v1, v3, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->a:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/compose/foundation/interaction/l$b;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->a:Ljava/lang/Object;

    .line 32
    check-cast v1, Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 34
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 43
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u0()Landroidx/compose/foundation/interaction/l$b;

    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_4

    .line 49
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->e:Landroidx/compose/foundation/interaction/j;

    .line 51
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 53
    new-instance v6, Landroidx/compose/foundation/interaction/l$a;

    .line 55
    invoke-direct {v6, p1}, Landroidx/compose/foundation/interaction/l$a;-><init>(Landroidx/compose/foundation/interaction/l$b;)V

    .line 58
    iput-object v5, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->a:Ljava/lang/Object;

    .line 60
    iput v4, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->b:I

    .line 62
    invoke-interface {v1, v6, p0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_3

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move-object v1, v5

    .line 70
    :goto_0
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->h1(Landroidx/compose/foundation/interaction/l$b;)V

    .line 73
    :cond_4
    new-instance p1, Landroidx/compose/foundation/interaction/l$b;

    .line 75
    iget-wide v4, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->d:J

    .line 77
    invoke-direct {p1, v4, v5, v2}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 80
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->e:Landroidx/compose/foundation/interaction/j;

    .line 82
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->a:Ljava/lang/Object;

    .line 84
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->b:I

    .line 86
    invoke-interface {v1, p1, p0}, Landroidx/compose/foundation/interaction/j;->b(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    move-result-object v1

    .line 90
    if-ne v1, v0, :cond_5

    .line 92
    :goto_1
    return-object v0

    .line 93
    :cond_5
    move-object v0, p1

    .line 94
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 96
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->h1(Landroidx/compose/foundation/interaction/l$b;)V

    .line 99
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/g0$b$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
