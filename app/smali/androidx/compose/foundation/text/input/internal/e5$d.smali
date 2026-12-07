.class final Landroidx/compose/foundation/text/input/internal/e5$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldCoreModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/e5;->Lc(Landroidx/compose/ui/unit/e;IIJLandroidx/compose/ui/unit/x;)V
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
    c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1"
    f = "TextFieldCoreModifier.kt"
    i = {}
    l = {
        0x1fe,
        0x204
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/e5;

.field final synthetic c:F

.field final synthetic d:Z

.field final synthetic e:Lo0/j;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/e5;FZLo0/j;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/e5;",
            "FZ",
            "Lo0/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/e5$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 3
    iput p2, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->c:F

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->d:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->e:Lo0/j;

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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/e5$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->c:F

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->e:Lo0/j;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/e5$d;-><init>(Landroidx/compose/foundation/text/input/internal/e5;FZLo0/j;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e5$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 34
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/e5;->wc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/m6;

    .line 37
    move-result-object p1

    .line 38
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->c:F

    .line 40
    invoke-static {v1}, Landroidx/compose/foundation/text/input/internal/z4;->c(F)F

    .line 43
    move-result v1

    .line 44
    iput v3, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->a:I

    .line 46
    invoke-static {p1, v1, p0}, Landroidx/compose/foundation/gestures/z3;->e(Landroidx/compose/foundation/gestures/b5;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_3

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    :goto_0
    iget-boolean p1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->d:Z

    .line 55
    if-eqz p1, :cond_4

    .line 57
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->b:Landroidx/compose/foundation/text/input/internal/e5;

    .line 59
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/e5;->zc(Landroidx/compose/foundation/text/input/internal/e5;)Landroidx/compose/foundation/text/input/internal/d7;

    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d7;->c()Landroidx/compose/foundation/relocation/a;

    .line 66
    move-result-object p1

    .line 67
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->e:Lo0/j;

    .line 69
    iput v2, p0, Landroidx/compose/foundation/text/input/internal/e5$d;->a:I

    .line 71
    invoke-interface {p1, v1, p0}, Landroidx/compose/foundation/relocation/a;->b(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v0, :cond_4

    .line 77
    :goto_1
    return-object v0

    .line 78
    :cond_4
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e5$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/e5$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/e5$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
