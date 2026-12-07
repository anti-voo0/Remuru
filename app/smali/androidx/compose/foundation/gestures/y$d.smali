.class final Landroidx/compose/foundation/gestures/y$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "AnchoredDraggable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/y;->m(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4"
    f = "AnchoredDraggable.kt"
    i = {}
    l = {
        0x4b6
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

.field final synthetic c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final synthetic d:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "Landroidx/compose/foundation/gestures/a;",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;TT;",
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
.method constructor <init>(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/y<",
            "TT;>;TT;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/gestures/a;",
            "-",
            "Landroidx/compose/foundation/gestures/p2<",
            "TT;>;-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/y$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/y$d;->d:Lkotlin/jvm/functions/Function4;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/gestures/y;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/y$d;->n(Landroidx/compose/foundation/gestures/y;)Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/gestures/y;)Lkotlin/Pair;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/y;->H()Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    new-instance v1, Lkotlin/Pair;

    .line 11
    invoke-direct {v1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    return-object v1
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/compose/foundation/gestures/y$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/y$d;->d:Lkotlin/jvm/functions/Function4;

    .line 9
    invoke-direct {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/y$d;-><init>(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)V

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/y$d;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/gestures/y$d;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 29
    invoke-static {p1, v1}, Landroidx/compose/foundation/gestures/y;->h(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V

    .line 32
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 34
    new-instance v1, Landroidx/compose/foundation/gestures/a0;

    .line 36
    invoke-direct {v1, p1}, Landroidx/compose/foundation/gestures/a0;-><init>(Landroidx/compose/foundation/gestures/y;)V

    .line 39
    new-instance v3, Landroidx/compose/foundation/gestures/y$d$a;

    .line 41
    iget-object v4, p0, Landroidx/compose/foundation/gestures/y$d;->d:Lkotlin/jvm/functions/Function4;

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-direct {v3, v4, p1, v5}, Landroidx/compose/foundation/gestures/y$d$a;-><init>(Lkotlin/jvm/functions/Function4;Landroidx/compose/foundation/gestures/y;Lkotlin/coroutines/Continuation;)V

    .line 47
    iput v2, p0, Landroidx/compose/foundation/gestures/y$d;->a:I

    .line 49
    invoke-static {v1, v3, p0}, Landroidx/compose/foundation/gestures/k;->w(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_2

    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 58
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->u()Lkotlin/jvm/functions/Function1;

    .line 61
    move-result-object p1

    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 64
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Ljava/lang/Boolean;

    .line 70
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_3

    .line 76
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 78
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/y;->t()Landroidx/compose/foundation/gestures/p2;

    .line 81
    move-result-object p1

    .line 82
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 84
    invoke-interface {p1, v0}, Landroidx/compose/foundation/gestures/p2;->c(Ljava/lang/Object;)F

    .line 87
    move-result p1

    .line 88
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 90
    invoke-static {v0}, Landroidx/compose/foundation/gestures/y;->f(Landroidx/compose/foundation/gestures/y;)Landroidx/compose/foundation/gestures/y$e;

    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 96
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/y;->z()F

    .line 99
    move-result v1

    .line 100
    invoke-virtual {v0, p1, v1}, Landroidx/compose/foundation/gestures/y$e;->a(FF)V

    .line 103
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 105
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 107
    invoke-static {p1, v0}, Landroidx/compose/foundation/gestures/y;->k(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V

    .line 110
    iget-object p1, p0, Landroidx/compose/foundation/gestures/y$d;->b:Landroidx/compose/foundation/gestures/y;

    .line 112
    iget-object v0, p0, Landroidx/compose/foundation/gestures/y$d;->c:Ljava/lang/Object;

    .line 114
    invoke-static {p1, v0}, Landroidx/compose/foundation/gestures/y;->g(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;)V

    .line 117
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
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
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/y$d;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/y$d;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/gestures/y$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
