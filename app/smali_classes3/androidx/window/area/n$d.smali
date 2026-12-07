.class final Landroidx/window/area/n$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WindowAreaControllerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/window/area/n;->f()Lkotlinx/coroutines/flow/i;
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
        "Landroidx/window/area/u;",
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
        "Landroidx/window/area/u;",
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
    c = "androidx.window.area.WindowAreaControllerImpl$windowAreaInfos$1"
    f = "WindowAreaControllerImpl.kt"
    i = {}
    l = {
        0x5c
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/window/area/n;


# direct methods
.method constructor <init>(Landroidx/window/area/n;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/window/area/n;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/window/area/n$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method

.method private static final A(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2}, Landroidx/window/area/n;->t(Landroidx/window/area/n;Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V

    .line 4
    invoke-interface {p1}, Lkotlinx/coroutines/channels/j0;->c()Lkotlinx/coroutines/channels/m0;

    .line 7
    move-result-object p1

    .line 8
    invoke-static {p0}, Landroidx/window/area/n;->n(Landroidx/window/area/n;)Ljava/util/HashMap;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 15
    move-result-object p0

    .line 16
    const-string p2, "<get-values>(...)"

    .line 18
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    check-cast p0, Ljava/lang/Iterable;

    .line 23
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p1, p0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    return-void
.end method

.method private static final B(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/area/n;->p(Landroidx/window/area/n;)Landroidx/window/extensions/area/WindowAreaComponent;

    .line 4
    move-result-object v0

    .line 5
    check-cast p1, Landroidx/window/extensions/core/util/function/Consumer;

    .line 7
    invoke-interface {v0, p1}, Landroidx/window/extensions/area/WindowAreaComponent;->removeRearDisplayStatusListener(Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 10
    invoke-static {p0}, Landroidx/window/area/n;->p(Landroidx/window/area/n;)Landroidx/window/extensions/area/WindowAreaComponent;

    .line 13
    move-result-object p0

    .line 14
    check-cast p2, Landroidx/window/extensions/core/util/function/Consumer;

    .line 16
    invoke-interface {p0, p2}, Landroidx/window/extensions/area/WindowAreaComponent;->removeRearDisplayPresentationStatusListener(Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method public static synthetic j(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/area/n$d;->A(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;Landroidx/window/extensions/area/ExtensionWindowAreaStatus;)V

    .line 4
    return-void
.end method

.method public static synthetic l(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/area/n$d;->z(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;I)V

    .line 4
    return-void
.end method

.method public static synthetic n(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/window/area/n$d;->B(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final z(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p2}, Landroidx/window/area/n;->s(Landroidx/window/area/n;I)V

    .line 4
    invoke-interface {p1}, Lkotlinx/coroutines/channels/j0;->c()Lkotlinx/coroutines/channels/m0;

    .line 7
    move-result-object p1

    .line 8
    invoke-static {p0}, Landroidx/window/area/n;->n(Landroidx/window/area/n;)Ljava/util/HashMap;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 15
    move-result-object p0

    .line 16
    const-string p2, "<get-values>(...)"

    .line 18
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    check-cast p0, Ljava/lang/Iterable;

    .line 23
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p1, p0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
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
    new-instance v0, Landroidx/window/area/n$d;

    .line 3
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/window/area/n$d;-><init>(Landroidx/window/area/n;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/window/area/n$d;->b:Ljava/lang/Object;

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/window/area/n$d;->q(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/window/area/n$d;->a:I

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
    iget-object p1, p0, Landroidx/window/area/n$d;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Lkotlinx/coroutines/channels/j0;

    .line 29
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 31
    new-instance v3, Landroidx/window/area/r;

    .line 33
    invoke-direct {v3, v1, p1}, Landroidx/window/area/r;-><init>(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;)V

    .line 36
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 38
    new-instance v4, Landroidx/window/area/s;

    .line 40
    invoke-direct {v4, v1, p1}, Landroidx/window/area/s;-><init>(Landroidx/window/area/n;Lkotlinx/coroutines/channels/j0;)V

    .line 43
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 45
    invoke-static {v1}, Landroidx/window/area/n;->p(Landroidx/window/area/n;)Landroidx/window/extensions/area/WindowAreaComponent;

    .line 48
    move-result-object v1

    .line 49
    move-object v5, v3

    .line 50
    check-cast v5, Landroidx/window/extensions/core/util/function/Consumer;

    .line 52
    invoke-interface {v1, v5}, Landroidx/window/extensions/area/WindowAreaComponent;->addRearDisplayStatusListener(Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 55
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 57
    invoke-static {v1}, Landroidx/window/area/n;->p(Landroidx/window/area/n;)Landroidx/window/extensions/area/WindowAreaComponent;

    .line 60
    move-result-object v1

    .line 61
    move-object v5, v4

    .line 62
    check-cast v5, Landroidx/window/extensions/core/util/function/Consumer;

    .line 64
    invoke-interface {v1, v5}, Landroidx/window/extensions/area/WindowAreaComponent;->addRearDisplayPresentationStatusListener(Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 67
    iget-object v1, p0, Landroidx/window/area/n$d;->c:Landroidx/window/area/n;

    .line 69
    new-instance v5, Landroidx/window/area/t;

    .line 71
    invoke-direct {v5, v1, v3, v4}, Landroidx/window/area/t;-><init>(Landroidx/window/area/n;Landroidx/window/reflection/Consumer2;Landroidx/window/reflection/Consumer2;)V

    .line 74
    iput v2, p0, Landroidx/window/area/n$d;->a:I

    .line 76
    invoke-static {p1, v5, p0}, Lkotlinx/coroutines/channels/h0;->b(Lkotlinx/coroutines/channels/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_2

    .line 82
    return-object v0

    .line 83
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    return-object p1
.end method

.method public final q(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/j0<",
            "-",
            "Ljava/util/List<",
            "Landroidx/window/area/u;",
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
    invoke-virtual {p0, p1, p2}, Landroidx/window/area/n$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/window/area/n$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/window/area/n$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
