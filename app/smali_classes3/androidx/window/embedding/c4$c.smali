.class final Landroidx/window/embedding/c4$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SplitController.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/window/embedding/c4;->g(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/channels/j0<",
        "-",
        "Ljava/util/List<",
        "+",
        "Landroidx/window/embedding/f4;",
        ">;>;",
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
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lkotlinx/coroutines/channels/j0;",
        "",
        "Landroidx/window/embedding/f4;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/channels/j0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.window.embedding.SplitController$splitInfoList$1"
    f = "SplitController.kt"
    i = {}
    l = {
        0x3d
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/window/embedding/c4;

.field final synthetic d:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroidx/window/embedding/c4;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/window/embedding/c4;",
            "Landroid/app/Activity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/window/embedding/c4$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/embedding/c4$c;->c:Landroidx/window/embedding/c4;

    .line 3
    iput-object p2, p0, Landroidx/window/embedding/c4$c;->d:Landroid/app/Activity;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/window/embedding/c4;Landroidx/core/util/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/window/embedding/c4$c;->z(Landroidx/window/embedding/c4;Landroidx/core/util/e;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(Lkotlinx/coroutines/channels/j0;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method private static final q(Lkotlinx/coroutines/channels/j0;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    return-void
.end method

.method private static final z(Landroidx/window/embedding/c4;Landroidx/core/util/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/embedding/c4;->a(Landroidx/window/embedding/c4;)Landroidx/window/embedding/j0;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Landroidx/window/embedding/j0;->v(Landroidx/core/util/e;)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Landroidx/window/embedding/c4$c;

    .line 3
    iget-object v1, p0, Landroidx/window/embedding/c4$c;->c:Landroidx/window/embedding/c4;

    .line 5
    iget-object v2, p0, Landroidx/window/embedding/c4$c;->d:Landroid/app/Activity;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/window/embedding/c4$c;-><init>(Landroidx/window/embedding/c4;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/window/embedding/c4$c;->b:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/window/embedding/c4$c;->n(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/window/embedding/c4$c;->a:I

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
    iget-object p1, p0, Landroidx/window/embedding/c4$c;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 29
    new-instance v1, Landroidx/window/embedding/d4;

    .line 31
    invoke-direct {v1, p1}, Landroidx/window/embedding/d4;-><init>(Lkotlinx/coroutines/channels/j0;)V

    .line 34
    iget-object v3, p0, Landroidx/window/embedding/c4$c;->c:Landroidx/window/embedding/c4;

    .line 36
    invoke-static {v3}, Landroidx/window/embedding/c4;->a(Landroidx/window/embedding/c4;)Landroidx/window/embedding/j0;

    .line 39
    move-result-object v3

    .line 40
    iget-object v4, p0, Landroidx/window/embedding/c4$c;->d:Landroid/app/Activity;

    .line 42
    new-instance v5, Landroidx/media3/exoplayer/dash/offline/b;

    .line 44
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 47
    invoke-interface {v3, v4, v5, v1}, Landroidx/window/embedding/j0;->A(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/e;)V

    .line 50
    iget-object v3, p0, Landroidx/window/embedding/c4$c;->c:Landroidx/window/embedding/c4;

    .line 52
    new-instance v4, Landroidx/window/embedding/e4;

    .line 54
    invoke-direct {v4, v3, v1}, Landroidx/window/embedding/e4;-><init>(Landroidx/window/embedding/c4;Landroidx/core/util/e;)V

    .line 57
    iput v2, p0, Landroidx/window/embedding/c4$c;->a:I

    .line 59
    invoke-static {p1, v4, p0}, Lkotlinx/coroutines/channels/h0;->b(Lkotlinx/coroutines/channels/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_2

    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    return-object p1
.end method

.method public final n(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/j0<",
            "-",
            "Ljava/util/List<",
            "Landroidx/window/embedding/f4;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/window/embedding/c4$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/window/embedding/c4$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/window/embedding/c4$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
