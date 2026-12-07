.class final Landroidx/compose/foundation/text/input/internal/j6$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldDecoratorModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/j6;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/j6$e$a;
    }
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
    c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$clipboardKeyCommandsHandler$1$1"
    f = "TextFieldDecoratorModifier.kt"
    i = {}
    l = {
        0x188,
        0x189,
        0x18a
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/b5;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/j6;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/b5;Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/b5;",
            "Landroidx/compose/foundation/text/input/internal/j6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/j6$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->b:Landroidx/compose/foundation/text/b5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->c:Landroidx/compose/foundation/text/input/internal/j6;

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
    new-instance p1, Landroidx/compose/foundation/text/input/internal/j6$e;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->b:Landroidx/compose/foundation/text/b5;

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/foundation/text/input/internal/j6$e;-><init>(Landroidx/compose/foundation/text/b5;Landroidx/compose/foundation/text/input/internal/j6;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$e;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->a:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_0

    .line 12
    if-eq v1, v3, :cond_0

    .line 14
    if-ne v1, v2, :cond_1

    .line 16
    :cond_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 31
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->b:Landroidx/compose/foundation/text/b5;

    .line 33
    sget-object v1, Landroidx/compose/foundation/text/input/internal/j6$e$a;->a:[I

    .line 35
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 38
    move-result p1

    .line 39
    aget p1, v1, p1

    .line 41
    if-eq p1, v4, :cond_5

    .line 43
    if-eq p1, v3, :cond_4

    .line 45
    if-eq p1, v2, :cond_3

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 50
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Id()Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 53
    move-result-object p1

    .line 54
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->a:I

    .line 56
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->X0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_6

    .line 62
    goto :goto_0

    .line 63
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 65
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Id()Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 68
    move-result-object p1

    .line 69
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->a:I

    .line 71
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->N(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v0, :cond_6

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->c:Landroidx/compose/foundation/text/input/internal/j6;

    .line 80
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/j6;->Id()Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 83
    move-result-object p1

    .line 84
    iput v4, p0, Landroidx/compose/foundation/text/input/internal/j6$e;->a:I

    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {p1, v1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->I(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    move-result-object p1

    .line 91
    if-ne p1, v0, :cond_6

    .line 93
    :goto_0
    return-object v0

    .line 94
    :cond_6
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/j6$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/j6$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
