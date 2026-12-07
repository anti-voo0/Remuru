.class final Landroidx/paging/i1$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LegacyPagingSource.jvmAndAndroid.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/i1;->j(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Landroidx/paging/w3$b$c<",
        "TKey;TValue;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "Key",
        "Value",
        "Lkotlinx/coroutines/r0;",
        "Landroidx/paging/w3$b$c;",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Landroidx/paging/w3$b$c;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.LegacyPagingSource$load$2"
    f = "LegacyPagingSource.jvmAndAndroid.kt"
    i = {}
    l = {
        0x67
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/paging/i1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/i1<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/paging/d0$f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/d0$f<",
            "TKey;>;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/paging/w3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/w3$a<",
            "TKey;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/i1;Landroidx/paging/d0$f;Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/i1<",
            "TKey;TValue;>;",
            "Landroidx/paging/d0$f<",
            "TKey;>;",
            "Landroidx/paging/w3$a<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/i1$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/i1$e;->b:Landroidx/paging/i1;

    .line 3
    iput-object p2, p0, Landroidx/paging/i1$e;->c:Landroidx/paging/d0$f;

    .line 5
    iput-object p3, p0, Landroidx/paging/i1$e;->d:Landroidx/paging/w3$a;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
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
    new-instance p1, Landroidx/paging/i1$e;

    .line 3
    iget-object v0, p0, Landroidx/paging/i1$e;->b:Landroidx/paging/i1;

    .line 5
    iget-object v1, p0, Landroidx/paging/i1$e;->c:Landroidx/paging/d0$f;

    .line 7
    iget-object v2, p0, Landroidx/paging/i1$e;->d:Landroidx/paging/w3$a;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/paging/i1$e;-><init>(Landroidx/paging/i1;Landroidx/paging/d0$f;Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)V

    .line 12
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/i1$e;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/i1$e;->a:I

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
    iget-object p1, p0, Landroidx/paging/i1$e;->b:Landroidx/paging/i1;

    .line 27
    invoke-virtual {p1}, Landroidx/paging/i1;->o()Landroidx/paging/d0;

    .line 30
    move-result-object p1

    .line 31
    iget-object v1, p0, Landroidx/paging/i1$e;->c:Landroidx/paging/d0$f;

    .line 33
    iput v2, p0, Landroidx/paging/i1$e;->a:I

    .line 35
    invoke-virtual {p1, v1, p0}, Landroidx/paging/d0;->p(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/paging/i1$e;->d:Landroidx/paging/w3$a;

    .line 44
    check-cast p1, Landroidx/paging/d0$a;

    .line 46
    new-instance v1, Landroidx/paging/w3$b$c;

    .line 48
    iget-object v2, p1, Landroidx/paging/d0$a;->a:Ljava/util/List;

    .line 50
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 53
    move-result v3

    .line 54
    const/4 v4, 0x0

    .line 55
    if-eqz v3, :cond_3

    .line 57
    instance-of v3, v0, Landroidx/paging/w3$a$c;

    .line 59
    if-eqz v3, :cond_3

    .line 61
    move-object v3, v4

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-virtual {p1}, Landroidx/paging/d0$a;->d()Ljava/lang/Object;

    .line 66
    move-result-object v3

    .line 67
    :goto_1
    iget-object v5, p1, Landroidx/paging/d0$a;->a:Ljava/util/List;

    .line 69
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 75
    instance-of v0, v0, Landroidx/paging/w3$a$a;

    .line 77
    if-eqz v0, :cond_4

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    invoke-virtual {p1}, Landroidx/paging/d0$a;->c()Ljava/lang/Object;

    .line 83
    move-result-object v4

    .line 84
    :goto_2
    invoke-virtual {p1}, Landroidx/paging/d0$a;->b()I

    .line 87
    move-result v5

    .line 88
    invoke-virtual {p1}, Landroidx/paging/d0$a;->a()I

    .line 91
    move-result v6

    .line 92
    invoke-direct/range {v1 .. v6}, Landroidx/paging/w3$b$c;-><init>(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 95
    return-object v1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w3$b$c<",
            "TKey;TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/paging/i1$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/i1$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/i1$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
