.class final Landroidx/compose/foundation/text/input/internal/e5$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldCoreModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/e5;-><init>(ZZLandroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/m6;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/text/contextmenu/modifier/u;Landroidx/compose/foundation/text/selection/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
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
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1"
    f = "TextFieldCoreModifier.kt"
    i = {}
    l = {
        0xd1,
        0xd2
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/e5;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/e5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/e5$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/e5$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 5
    invoke-direct {v0, v1, p1}, Landroidx/compose/foundation/text/input/internal/e5$b;-><init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/coroutines/Continuation;)V

    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/e5$b;->j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 34
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/e5;->xc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 37
    move-result-object p1

    .line 38
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->a:I

    .line 40
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->t1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_3

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 49
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/e5;->vc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/selection/b0;

    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_4

    .line 55
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 57
    invoke-static {v1}, Landroidx/compose/foundation/text/input/internal/e5;->xc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->i()Ljava/lang/CharSequence;

    .line 72
    move-result-object v1

    .line 73
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 75
    invoke-static {v4}, Landroidx/compose/foundation/text/input/internal/e5;->xc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/selection/a0;->D0()Landroidx/compose/foundation/text/input/internal/n7;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v4}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 90
    move-result-wide v4

    .line 91
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->a:I

    .line 93
    invoke-interface {p1, v1, v4, v5, p0}, Landroidx/compose/foundation/text/selection/b0;->b(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_4

    .line 99
    :goto_1
    return-object v0

    .line 100
    :cond_4
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$b;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 102
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/e5;->xc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1, v3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->n1(Z)V

    .line 109
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    return-object p1
.end method

.method public final j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/e5$b;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/e5$b;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/input/internal/e5$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
