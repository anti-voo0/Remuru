.class final Landroidx/compose/foundation/gestures/y$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/y;->l(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x487
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/gestures/a;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/a;",
            "-",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/y$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/y$b;->c:Lkotlin/jvm/functions/Function3;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static j(Landroidx/compose/foundation/gestures/y;)Landroidx/compose/foundation/gestures/p2;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/gestures/y;)Landroidx/compose/foundation/gestures/p2;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Landroidx/compose/foundation/gestures/y$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y$b;->c:Lkotlin/jvm/functions/Function3;

    .line 7
    invoke-direct {v0, v1, v2, p1}, Landroidx/compose/foundation/gestures/y$b;-><init>(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)V

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/y$b;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/gestures/y$b;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 27
    new-instance v1, Landroidx/compose/foundation/gestures/z;

    .line 29
    invoke-direct {v1, p1}, Landroidx/compose/foundation/gestures/z;-><init>(Landroidx/compose/foundation/gestures/y;)V

    .line 32
    new-instance v3, Landroidx/compose/foundation/gestures/y$b$a;

    .line 34
    iget-object v4, p0, Landroidx/compose/foundation/gestures/y$b;->c:Lkotlin/jvm/functions/Function3;

    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-direct {v3, v4, p1, v5}, Landroidx/compose/foundation/gestures/y$b$a;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/gestures/y;Lkotlin/coroutines/Continuation;)V

    .line 40
    iput v2, p0, Landroidx/compose/foundation/gestures/y$b;->a:I

    .line 42
    invoke-static {v1, v3, p0}, Landroidx/compose/foundation/gestures/k;->w(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_2

    .line 48
    return-object v0

    .line 49
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 51
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 54
    move-result-object p1

    .line 55
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 60
    move-result v0

    .line 61
    invoke-interface {p1, v0}, Landroidx/compose/foundation/gestures/p2;->b(F)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_3

    .line 67
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 69
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0, p1}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 76
    move-result v0

    .line 77
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 79
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 82
    move-result v1

    .line 83
    sub-float/2addr v1, v0

    .line 84
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 87
    move-result v0

    .line 88
    const/high16 v1, 0x3f000000    # 0.5f

    .line 90
    cmpg-float v0, v0, v1

    .line 92
    if-gez v0, :cond_3

    .line 94
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 96
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->u()Lkotlin/jvm/functions/Function1;

    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Ljava/lang/Boolean;

    .line 106
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_3

    .line 112
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 114
    invoke-static {v0, p1}, Landroidx/compose/foundation/gestures/y;->k(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V

    .line 117
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$b;->b:Landroidx/compose/foundation/gestures/y;

    .line 119
    invoke-static {v0, p1}, Landroidx/compose/foundation/gestures/y;->g(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V

    .line 122
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    return-object p1
.end method

.method public final l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/y$b;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/y$b;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/gestures/y$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
