.class final Landroidx/paging/e2$m;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PageFetcherSnapshot.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/e2;->K(Lkotlinx/coroutines/r0;)V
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,687:1\n33#2,10:688\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n*L\n239#1:688,10\n*E\n"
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
    c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1"
    f = "PageFetcherSnapshot.kt"
    i = {}
    l = {
        0xe9
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPageFetcherSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,687:1\n33#2,10:688\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshot.kt\nandroidx/paging/PageFetcherSnapshot$startConsumingHints$1\n*L\n239#1:688,10\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/paging/e2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e2<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/e2<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/e2$m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Landroidx/paging/e2$m;

    .line 3
    iget-object v0, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/paging/e2$m;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 8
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/e2$m;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 4
    iget v2, p0, Landroidx/paging/e2$m;->a:I

    .line 6
    if-eqz v2, :cond_1

    .line 8
    if-ne v2, v0, :cond_0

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
    iget-object p1, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 27
    invoke-static {p1}, Landroidx/paging/e2;->h(Landroidx/paging/e2;)Landroidx/paging/r0;

    .line 30
    move-result-object p1

    .line 31
    sget-object v2, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 33
    invoke-virtual {p1, v2}, Landroidx/paging/r0;->f(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;

    .line 36
    move-result-object p1

    .line 37
    iget-object v2, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 39
    invoke-static {v2}, Landroidx/paging/e2;->h(Landroidx/paging/e2;)Landroidx/paging/r0;

    .line 42
    move-result-object v2

    .line 43
    sget-object v3, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 45
    invoke-virtual {v2, v3}, Landroidx/paging/r0;->f(Landroidx/paging/r1;)Lkotlinx/coroutines/flow/i;

    .line 48
    move-result-object v2

    .line 49
    const/4 v3, 0x2

    .line 50
    new-array v3, v3, [Lkotlinx/coroutines/flow/i;

    .line 52
    const/4 v4, 0x0

    .line 53
    aput-object p1, v3, v4

    .line 55
    aput-object v2, v3, v0

    .line 57
    invoke-static {v3}, Lkotlinx/coroutines/flow/k;->a1([Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;

    .line 60
    move-result-object p1

    .line 61
    new-instance v2, Landroidx/paging/e2$m$a;

    .line 63
    iget-object v3, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 65
    const/4 v4, 0x0

    .line 66
    invoke-direct {v2, v3, v4}, Landroidx/paging/e2$m$a;-><init>(Landroidx/paging/e2;Lkotlin/coroutines/Continuation;)V

    .line 69
    iput v0, p0, Landroidx/paging/e2$m;->a:I

    .line 71
    invoke-static {p1, v2, p0}, Lkotlinx/coroutines/flow/k;->x0(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v1, :cond_2

    .line 77
    return-object v1

    .line 78
    :cond_2
    :goto_0
    check-cast p1, Landroidx/paging/k5;

    .line 80
    if-eqz p1, :cond_4

    .line 82
    iget-object v0, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 84
    sget-object v1, Landroidx/paging/t3;->a:Landroidx/paging/t3;

    .line 86
    const/4 v2, 0x3

    .line 87
    invoke-virtual {v1, v2}, Landroidx/paging/t3;->a(I)Z

    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_3

    .line 93
    new-instance v1, Ljava/lang/StringBuilder;

    .line 95
    const-string v2, "Jump triggered on PagingSource "

    .line 97
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    invoke-virtual {v0}, Landroidx/paging/e2;->A()Landroidx/paging/w3;

    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    const-string v0, " by "

    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    move-result-object p1

    .line 119
    const-string v0, "message"

    .line 121
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    :cond_3
    iget-object p1, p0, Landroidx/paging/e2$m;->b:Landroidx/paging/e2;

    .line 126
    invoke-static {p1}, Landroidx/paging/e2;->i(Landroidx/paging/e2;)Lkotlin/jvm/functions/Function0;

    .line 129
    move-result-object p1

    .line 130
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 133
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/e2$m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/e2$m;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/e2$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
