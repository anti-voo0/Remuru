.class final Landroidx/paging/c2$g;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "PageFetcher.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/c2;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/paging/b5<",
        "Landroidx/paging/d3<",
        "TValue;>;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,397:1\n1#2:398\n91#3:399\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n222#1:399\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "Value",
        "Landroidx/paging/b5;",
        "Landroidx/paging/d3;",
        "",
        "<anonymous>",
        "(Landroidx/paging/b5;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.PageFetcher$flow$1"
    f = "PageFetcher.kt"
    i = {}
    l = {
        0xea
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,397:1\n1#2:398\n91#3:399\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n222#1:399\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/paging/h4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/h4<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/paging/c2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/c2<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/h4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/h4<",
            "TKey;TValue;>;",
            "Landroidx/paging/c2<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/c2$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/c2$g;->c:Landroidx/paging/h4;

    .line 3
    iput-object p2, p0, Landroidx/paging/c2$g;->d:Landroidx/paging/c2;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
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
    new-instance v0, Landroidx/paging/c2$g;

    .line 3
    iget-object v1, p0, Landroidx/paging/c2$g;->c:Landroidx/paging/h4;

    .line 5
    iget-object v2, p0, Landroidx/paging/c2$g;->d:Landroidx/paging/c2;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/paging/c2$g;-><init>(Landroidx/paging/h4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/paging/c2$g;->b:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/b5;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/paging/c2$g;->j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/c2$g;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_1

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
    iget-object p1, p0, Landroidx/paging/c2$g;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/paging/b5;

    .line 29
    iget-object v1, p0, Landroidx/paging/c2$g;->c:Landroidx/paging/h4;

    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-static {p1, v1}, Landroidx/paging/v4;->a(Lkotlinx/coroutines/r0;Landroidx/paging/h4;)Landroidx/paging/u4;

    .line 37
    move-result-object v1

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object v1, v3

    .line 40
    :goto_0
    iget-object v4, p0, Landroidx/paging/c2$g;->d:Landroidx/paging/c2;

    .line 42
    invoke-static {v4}, Landroidx/paging/c2;->d(Landroidx/paging/c2;)Landroidx/paging/w;

    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v4}, Landroidx/paging/w;->a()Lkotlinx/coroutines/flow/i;

    .line 49
    move-result-object v4

    .line 50
    new-instance v5, Landroidx/paging/c2$g$a;

    .line 52
    invoke-direct {v5, v1, v3}, Landroidx/paging/c2$g$a;-><init>(Landroidx/paging/u4;Lkotlin/coroutines/Continuation;)V

    .line 55
    new-instance v6, Lkotlinx/coroutines/flow/w$e;

    .line 57
    invoke-direct {v6, v5, v4}, Lkotlinx/coroutines/flow/w$e;-><init>(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/flow/i;)V

    .line 60
    new-instance v4, Landroidx/paging/c2$g$b;

    .line 62
    iget-object v5, p0, Landroidx/paging/c2$g;->d:Landroidx/paging/c2;

    .line 64
    invoke-direct {v4, v1, v5, v3}, Landroidx/paging/c2$g$b;-><init>(Landroidx/paging/u4;Landroidx/paging/c2;Lkotlin/coroutines/Continuation;)V

    .line 67
    invoke-static {v6, v3, v4}, Landroidx/paging/n0;->g(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;

    .line 70
    move-result-object v4

    .line 71
    new-instance v5, Lkotlinx/coroutines/flow/e0$g;

    .line 73
    invoke-direct {v5, v4}, Lkotlinx/coroutines/flow/e0$g;-><init>(Lkotlinx/coroutines/flow/i;)V

    .line 76
    invoke-static {v5}, Lkotlinx/coroutines/flow/k;->g0(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;

    .line 79
    move-result-object v4

    .line 80
    iget-object v5, p0, Landroidx/paging/c2$g;->d:Landroidx/paging/c2;

    .line 82
    new-instance v6, Landroidx/paging/c2$g$e;

    .line 84
    invoke-direct {v6, v3, v5, v1}, Landroidx/paging/c2$g$e;-><init>(Lkotlin/coroutines/Continuation;Landroidx/paging/c2;Landroidx/paging/u4;)V

    .line 87
    invoke-static {v4, v6}, Landroidx/paging/n0;->h(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;

    .line 90
    move-result-object v1

    .line 91
    new-instance v3, Landroidx/paging/c2$g$d;

    .line 93
    invoke-direct {v3, p1}, Landroidx/paging/c2$g$d;-><init>(Landroidx/paging/b5;)V

    .line 96
    iput v2, p0, Landroidx/paging/c2$g;->a:I

    .line 98
    invoke-interface {v1, v3, p0}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    move-result-object p1

    .line 102
    if-ne p1, v0, :cond_3

    .line 104
    return-object v0

    .line 105
    :cond_3
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    return-object p1
.end method

.method public final j(Landroidx/paging/b5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b5<",
            "Landroidx/paging/d3<",
            "TValue;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/paging/c2$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/c2$g;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/c2$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
