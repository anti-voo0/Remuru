.class final Lcoil3/intercept/a$h;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "EngineInterceptor.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/intercept/a;->a(Lcoil3/intercept/c$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcoil3/request/t;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor$intercept$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Lcoil3/request/t;",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Lcoil3/request/t;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "coil3.intercept.EngineInterceptor$intercept$2"
    f = "EngineInterceptor.kt"
    i = {}
    l = {
        0x43
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor$intercept$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lcoil3/intercept/a;

.field final synthetic c:Lcoil3/request/f;

.field final synthetic d:Ljava/lang/Object;

.field final synthetic e:Lcoil3/request/p;

.field final synthetic f:Lcoil3/j;

.field final synthetic g:Lcoil3/memory/e$b;

.field final synthetic h:Lcoil3/intercept/c$a;


# direct methods
.method constructor <init>(Lcoil3/intercept/a;Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lcoil3/memory/e$b;Lcoil3/intercept/c$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/intercept/a;",
            "Lcoil3/request/f;",
            "Ljava/lang/Object;",
            "Lcoil3/request/p;",
            "Lcoil3/j;",
            "Lcoil3/memory/e$b;",
            "Lcoil3/intercept/c$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/intercept/a$h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcoil3/intercept/a$h;->b:Lcoil3/intercept/a;

    .line 3
    iput-object p2, p0, Lcoil3/intercept/a$h;->c:Lcoil3/request/f;

    .line 5
    iput-object p3, p0, Lcoil3/intercept/a$h;->d:Ljava/lang/Object;

    .line 7
    iput-object p4, p0, Lcoil3/intercept/a$h;->e:Lcoil3/request/p;

    .line 9
    iput-object p5, p0, Lcoil3/intercept/a$h;->f:Lcoil3/j;

    .line 11
    iput-object p6, p0, Lcoil3/intercept/a$h;->g:Lcoil3/memory/e$b;

    .line 13
    iput-object p7, p0, Lcoil3/intercept/a$h;->h:Lcoil3/intercept/c$a;

    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcoil3/intercept/a$h;

    .line 3
    iget-object v1, p0, Lcoil3/intercept/a$h;->b:Lcoil3/intercept/a;

    .line 5
    iget-object v2, p0, Lcoil3/intercept/a$h;->c:Lcoil3/request/f;

    .line 7
    iget-object v3, p0, Lcoil3/intercept/a$h;->d:Ljava/lang/Object;

    .line 9
    iget-object v4, p0, Lcoil3/intercept/a$h;->e:Lcoil3/request/p;

    .line 11
    iget-object v5, p0, Lcoil3/intercept/a$h;->f:Lcoil3/j;

    .line 13
    iget-object v6, p0, Lcoil3/intercept/a$h;->g:Lcoil3/memory/e$b;

    .line 15
    iget-object v7, p0, Lcoil3/intercept/a$h;->h:Lcoil3/intercept/c$a;

    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcoil3/intercept/a$h;-><init>(Lcoil3/intercept/a;Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lcoil3/memory/e$b;Lcoil3/intercept/c$a;Lkotlin/coroutines/Continuation;)V

    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcoil3/intercept/a$h;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Lcoil3/intercept/a$h;->a:I

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    move-object v0, p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw v0

    .line 23
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 26
    iget-object v0, p0, Lcoil3/intercept/a$h;->b:Lcoil3/intercept/a;

    .line 28
    iget-object v2, p0, Lcoil3/intercept/a$h;->c:Lcoil3/request/f;

    .line 30
    move-object v3, v2

    .line 31
    iget-object v2, p0, Lcoil3/intercept/a$h;->d:Ljava/lang/Object;

    .line 33
    move-object v4, v3

    .line 34
    iget-object v3, p0, Lcoil3/intercept/a$h;->e:Lcoil3/request/p;

    .line 36
    move-object v7, v4

    .line 37
    iget-object v4, p0, Lcoil3/intercept/a$h;->f:Lcoil3/j;

    .line 39
    iput v1, p0, Lcoil3/intercept/a$h;->a:I

    .line 41
    move-object v5, p0

    .line 42
    move-object v1, v7

    .line 43
    invoke-static/range {v0 .. v5}, Lcoil3/intercept/a;->c(Lcoil3/intercept/a;Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    if-ne v0, v6, :cond_2

    .line 49
    return-object v6

    .line 50
    :cond_2
    :goto_0
    check-cast v0, Lcoil3/intercept/a$b;

    .line 52
    iget-object v1, p0, Lcoil3/intercept/a$h;->b:Lcoil3/intercept/a;

    .line 54
    invoke-static {v1}, Lcoil3/intercept/a;->f(Lcoil3/intercept/a;)Lcoil3/util/f0;

    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v1}, Lcoil3/util/f0;->a()V

    .line 61
    iget-object v1, p0, Lcoil3/intercept/a$h;->b:Lcoil3/intercept/a;

    .line 63
    invoke-static {v1}, Lcoil3/intercept/a;->e(Lcoil3/intercept/a;)Lcoil3/memory/f;

    .line 66
    move-result-object v1

    .line 67
    iget-object v2, p0, Lcoil3/intercept/a$h;->g:Lcoil3/memory/e$b;

    .line 69
    iget-object v3, p0, Lcoil3/intercept/a$h;->c:Lcoil3/request/f;

    .line 71
    invoke-virtual {v1, v2, v3, v0}, Lcoil3/memory/f;->h(Lcoil3/memory/e$b;Lcoil3/request/f;Lcoil3/intercept/a$b;)Z

    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0}, Lcoil3/intercept/a$b;->i()Lcoil3/n;

    .line 78
    move-result-object v7

    .line 79
    iget-object v8, p0, Lcoil3/intercept/a$h;->c:Lcoil3/request/f;

    .line 81
    invoke-virtual {v0}, Lcoil3/intercept/a$b;->g()Lcoil3/decode/h;

    .line 84
    move-result-object v9

    .line 85
    iget-object v2, p0, Lcoil3/intercept/a$h;->g:Lcoil3/memory/e$b;

    .line 87
    if-eqz v1, :cond_3

    .line 89
    :goto_1
    move-object v10, v2

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    const/4 v2, 0x0

    .line 92
    goto :goto_1

    .line 93
    :goto_2
    invoke-virtual {v0}, Lcoil3/intercept/a$b;->h()Ljava/lang/String;

    .line 96
    move-result-object v11

    .line 97
    invoke-virtual {v0}, Lcoil3/intercept/a$b;->j()Z

    .line 100
    move-result v12

    .line 101
    iget-object v0, p0, Lcoil3/intercept/a$h;->h:Lcoil3/intercept/c$a;

    .line 103
    invoke-static {v0}, Lcoil3/util/j0;->p(Lcoil3/intercept/c$a;)Z

    .line 106
    move-result v13

    .line 107
    new-instance v6, Lcoil3/request/t;

    .line 109
    invoke-direct/range {v6 .. v13}, Lcoil3/request/t;-><init>(Lcoil3/n;Lcoil3/request/f;Lcoil3/decode/h;Lcoil3/memory/e$b;Ljava/lang/String;ZZ)V

    .line 112
    return-object v6
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/request/t;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcoil3/intercept/a$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcoil3/intercept/a$h;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lcoil3/intercept/a$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
