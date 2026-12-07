.class final Landroidx/paging/n4$e$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RemoteMediatorAccessor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/n4$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1"
    f = "RemoteMediatorAccessor.kt"
    i = {}
    l = {
        0x123
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Landroidx/paging/n4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/n4<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method constructor <init>(Landroidx/paging/n4;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/n4<",
            "TKey;TValue;>;",
            "Lkotlin/jvm/internal/Ref$BooleanRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/n4$e$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/n4$e$a;->d:Landroidx/paging/n4;

    .line 3
    iput-object p2, p0, Landroidx/paging/n4$e$a;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method private static final A(Landroidx/paging/h4$b;Landroidx/paging/b;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 6
    check-cast p0, Landroidx/paging/h4$b$b;

    .line 8
    invoke-virtual {p0}, Landroidx/paging/h4$b$b;->a()Z

    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 14
    sget-object p0, Landroidx/paging/b$a;->COMPLETED:Landroidx/paging/b$a;

    .line 16
    invoke-virtual {p1, v0, p0}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 19
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 21
    invoke-virtual {p1, v0, p0}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 24
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 26
    invoke-virtual {p1, v0, p0}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 29
    invoke-virtual {p1}, Landroidx/paging/b;->f()V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object p0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 35
    sget-object v0, Landroidx/paging/b$a;->UNBLOCKED:Landroidx/paging/b$a;

    .line 37
    invoke-virtual {p1, p0, v0}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 40
    sget-object p0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 42
    invoke-virtual {p1, p0, v0}, Landroidx/paging/b;->l(Landroidx/paging/r1;Landroidx/paging/b$a;)V

    .line 45
    :goto_0
    sget-object p0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p1, p0, v0}, Landroidx/paging/b;->m(Landroidx/paging/r1;Landroidx/paging/o1$a;)V

    .line 51
    sget-object p0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 53
    invoke-virtual {p1, p0, v0}, Landroidx/paging/b;->m(Landroidx/paging/r1;Landroidx/paging/o1$a;)V

    .line 56
    invoke-virtual {p1}, Landroidx/paging/b;->i()Lkotlin/Pair;

    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_1

    .line 62
    const/4 p0, 0x1

    .line 63
    return p0

    .line 64
    :cond_1
    const/4 p0, 0x0

    .line 65
    return p0
.end method

.method private static final B(Landroidx/paging/h4$b;Landroidx/paging/b;)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/paging/b;->d(Landroidx/paging/r1;)V

    .line 6
    new-instance v1, Landroidx/paging/o1$a;

    .line 8
    check-cast p0, Landroidx/paging/h4$b$a;

    .line 10
    invoke-virtual {p0}, Landroidx/paging/h4$b$a;->a()Ljava/lang/Throwable;

    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v1, p0}, Landroidx/paging/o1$a;-><init>(Ljava/lang/Throwable;)V

    .line 17
    invoke-virtual {p1, v0, v1}, Landroidx/paging/b;->m(Landroidx/paging/r1;Landroidx/paging/o1$a;)V

    .line 20
    invoke-virtual {p1}, Landroidx/paging/b;->i()Lkotlin/Pair;

    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public static j(Landroidx/paging/b;)Landroidx/paging/y3;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/b;->j()Landroidx/paging/y3;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/paging/h4$b;Landroidx/paging/b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/n4$e$a;->B(Landroidx/paging/h4$b;Landroidx/paging/b;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic n(Landroidx/paging/h4$b;Landroidx/paging/b;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/paging/n4$e$a;->A(Landroidx/paging/h4$b;Landroidx/paging/b;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final z(Landroidx/paging/b;)Landroidx/paging/y3;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/paging/b;->j()Landroidx/paging/y3;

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
    new-instance v0, Landroidx/paging/n4$e$a;

    .line 3
    iget-object v1, p0, Landroidx/paging/n4$e$a;->d:Landroidx/paging/n4;

    .line 5
    iget-object v2, p0, Landroidx/paging/n4$e$a;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    invoke-direct {v0, v1, v2, p1}, Landroidx/paging/n4$e$a;-><init>(Landroidx/paging/n4;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/coroutines/Continuation;)V

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/paging/n4$e$a;->q(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/n4$e$a;->c:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v0, p0, Landroidx/paging/n4$e$a;->b:Ljava/lang/Object;

    .line 12
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 14
    iget-object v1, p0, Landroidx/paging/n4$e$a;->a:Ljava/lang/Object;

    .line 16
    check-cast v1, Landroidx/paging/n4;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/paging/n4$e$a;->d:Landroidx/paging/n4;

    .line 35
    invoke-static {p1}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 38
    move-result-object p1

    .line 39
    new-instance v1, Landroidx/paging/r4;

    .line 41
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 44
    invoke-virtual {p1, v1}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/paging/y3;

    .line 50
    if-eqz p1, :cond_5

    .line 52
    iget-object v1, p0, Landroidx/paging/n4$e$a;->d:Landroidx/paging/n4;

    .line 54
    iget-object v3, p0, Landroidx/paging/n4$e$a;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 56
    invoke-static {v1}, Landroidx/paging/n4;->m(Landroidx/paging/n4;)Landroidx/paging/h4;

    .line 59
    move-result-object v4

    .line 60
    sget-object v5, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 62
    iput-object v1, p0, Landroidx/paging/n4$e$a;->a:Ljava/lang/Object;

    .line 64
    iput-object v3, p0, Landroidx/paging/n4$e$a;->b:Ljava/lang/Object;

    .line 66
    iput v2, p0, Landroidx/paging/n4$e$a;->c:I

    .line 68
    invoke-virtual {v4, v5, p1, p0}, Landroidx/paging/h4;->c(Landroidx/paging/r1;Landroidx/paging/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_2

    .line 74
    return-object v0

    .line 75
    :cond_2
    move-object v0, v3

    .line 76
    :goto_0
    check-cast p1, Landroidx/paging/h4$b;

    .line 78
    instance-of v2, p1, Landroidx/paging/h4$b$b;

    .line 80
    if-eqz v2, :cond_3

    .line 82
    invoke-static {v1}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 85
    move-result-object v1

    .line 86
    new-instance v2, Landroidx/paging/s4;

    .line 88
    invoke-direct {v2, p1}, Landroidx/paging/s4;-><init>(Landroidx/paging/h4$b;)V

    .line 91
    invoke-virtual {v1, v2}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Ljava/lang/Boolean;

    .line 97
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    move-result p1

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    instance-of v2, p1, Landroidx/paging/h4$b$a;

    .line 104
    if-eqz v2, :cond_4

    .line 106
    invoke-static {v1}, Landroidx/paging/n4;->k(Landroidx/paging/n4;)Landroidx/paging/c;

    .line 109
    move-result-object v1

    .line 110
    new-instance v2, Landroidx/paging/t4;

    .line 112
    invoke-direct {v2, p1}, Landroidx/paging/t4;-><init>(Landroidx/paging/h4$b;)V

    .line 115
    invoke-virtual {v1, v2}, Landroidx/paging/c;->b(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Ljava/lang/Boolean;

    .line 121
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    move-result p1

    .line 125
    :goto_1
    iput-boolean p1, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 130
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 133
    throw p1

    .line 134
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    return-object p1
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
    invoke-virtual {p0, p1}, Landroidx/paging/n4$e$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/n4$e$a;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/paging/n4$e$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
