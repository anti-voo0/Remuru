.class final Landroidx/paging/n4$d$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RemoteMediatorAccessor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/n4$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1$1"
    f = "RemoteMediatorAccessor.kt"
    i = {
        0x0
    }
    l = {
        0x16f
    }
    m = "invokeSuspend"
    n = {
        "loadType"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Landroidx/paging/n4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/n4<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/n4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/n4<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/n4$d$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method

.method private static final A(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 4
    check-cast p1, Landroidx/paging/h4$b$b;

    .line 6
    invoke-virtual {p1}, Landroidx/paging/h4$b$b;->a()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    sget-object p1, Landroidx/paging/b$a;->COMPLETED:Landroidx/paging/b$a;

    .line 14
    invoke-virtual {p2, p0, p1}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method private static final B(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p2, p0}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 4
    new-instance v0, Landroidx/paging/o1$a;

    .line 6
    check-cast p1, Landroidx/paging/h4$b$a;

    .line 8
    invoke-virtual {p1}, Landroidx/paging/h4$b$a;->a()Ljava/lang/Throwable;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p1}, Landroidx/paging/o1$a;-><init>(Ljava/lang/Throwable;)V

    .line 15
    invoke-virtual {p2, p0, v0}, Landroidx/paging/b;->m(Landroidx/paging/r1;Landroidx/paging/o1$a;)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method public static synthetic j(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/n4$d$a;->B(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(Landroidx/paging/b;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/b;->i()Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/paging/n4$d$a;->A(Landroidx/paging/r1;Landroidx/paging/h4$b;Landroidx/paging/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final z(Landroidx/paging/b;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/b;->i()Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    new-instance v0, Landroidx/paging/n4$d$a;

    .line 3
    iget-object v1, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 5
    invoke-direct {v0, v1, p1}, Landroidx/paging/n4$d$a;-><init>(Landroidx/paging/n4;Lkotlin/coroutines/Continuation;)V

    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/paging/n4$d$a;->q(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/paging/n4$d$a;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/paging/n4$d$a;->a:Ljava/lang/Object;

    .line 12
    check-cast v1, Landroidx/paging/r1;

    .line 14
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    :goto_0
    iget-object p1, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 31
    invoke-static {p1}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Landroidx/paging/o4;

    .line 37
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 40
    invoke-virtual {p1, v1}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lkotlin/Pair;

    .line 46
    if-nez p1, :cond_2

    .line 48
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object p1

    .line 51
    :cond_2
    invoke-virtual {p1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroidx/paging/r1;

    .line 57
    invoke-virtual {p1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroidx/paging/y3;

    .line 63
    iget-object v3, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 65
    invoke-static {v3}, Landroidx/paging/n4;->m(Landroidx/paging/n4;)Landroidx/paging/h4;

    .line 68
    move-result-object v3

    .line 69
    iput-object v1, p0, Landroidx/paging/n4$d$a;->a:Ljava/lang/Object;

    .line 71
    iput v2, p0, Landroidx/paging/n4$d$a;->b:I

    .line 73
    invoke-virtual {v3, v1, p1, p0}, Landroidx/paging/h4;->c(Landroidx/paging/r1;Landroidx/paging/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v0, :cond_3

    .line 79
    return-object v0

    .line 80
    :cond_3
    :goto_1
    check-cast p1, Landroidx/paging/h4$b;

    .line 82
    instance-of v3, p1, Landroidx/paging/h4$b$b;

    .line 84
    if-eqz v3, :cond_4

    .line 86
    iget-object v3, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 88
    invoke-static {v3}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 91
    move-result-object v3

    .line 92
    new-instance v4, Landroidx/paging/p4;

    .line 94
    invoke-direct {v4, v1, p1}, Landroidx/paging/p4;-><init>(Landroidx/paging/r1;Landroidx/paging/h4$b;)V

    .line 97
    invoke-virtual {v3, v4}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    instance-of v3, p1, Landroidx/paging/h4$b$a;

    .line 103
    if-eqz v3, :cond_5

    .line 105
    iget-object v3, p0, Landroidx/paging/n4$d$a;->c:Landroidx/paging/n4;

    .line 107
    invoke-static {v3}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 110
    move-result-object v3

    .line 111
    new-instance v4, Landroidx/paging/q4;

    .line 113
    invoke-direct {v4, v1, p1}, Landroidx/paging/q4;-><init>(Landroidx/paging/r1;Landroidx/paging/h4$b;)V

    .line 116
    invoke-virtual {v3, v4}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 119
    goto :goto_0

    .line 120
    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 122
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 125
    throw p1
.end method

.method public final q(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1}, Landroidx/paging/n4$d$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/n4$d$a;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/paging/n4$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
