.class final Landroidx/compose/foundation/text/input/internal/selection/a0$o;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/a0;->b1(Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lkotlinx/coroutines/m2;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Lkotlinx/coroutines/m2;",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2"
    f = "TextFieldSelectionState.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic d:Landroidx/compose/ui/input/pointer/n0;

.field final synthetic e:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/input/internal/selection/a0$o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->e:Z

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static j(Landroidx/compose/foundation/text/input/internal/selection/a0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/text/input/internal/selection/a0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->H()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->e:Z

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$o;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->b:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->a:I

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->b:Ljava/lang/Object;

    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 15
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 17
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/a0$o$a;

    .line 19
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-direct {v3, p1, v1, v6}, Landroidx/compose/foundation/text/input/internal/selection/a0$o$a;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)V

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 33
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b;

    .line 35
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 37
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 39
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->e:Z

    .line 41
    invoke-direct {v3, p1, v1, v4, v6}, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLkotlin/coroutines/Continuation;)V

    .line 44
    const/4 v4, 0x1

    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 49
    move-result-object p1

    .line 50
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 52
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/c0;

    .line 54
    invoke-direct {v3, v1}, Landroidx/compose/foundation/text/input/internal/selection/c0;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 57
    invoke-interface {p1, v3}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 60
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/a0$o$c;

    .line 62
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 64
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->d:Landroidx/compose/ui/input/pointer/n0;

    .line 66
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->e:Z

    .line 68
    invoke-direct {v3, p1, v1, v4, v6}, Landroidx/compose/foundation/text/input/internal/selection/a0$o$c;-><init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;ZLkotlin/coroutines/Continuation;)V

    .line 71
    const/4 v4, 0x1

    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 76
    move-result-object p1

    .line 77
    return-object p1

    .line 78
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 82
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    throw p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlinx/coroutines/m2;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/input/internal/selection/a0$o;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0$o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
