.class final Landroidx/work/impl/k1$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WorkerWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/k1;->q()Lcom/google/common/util/concurrent/t1;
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
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n32#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n*L\n105#1:608\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Z"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.work.impl.WorkerWrapper$launch$1"
    f = "WorkerWrapper.kt"
    i = {}
    l = {
        0x62
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n32#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n*L\n105#1:608\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/work/impl/k1;


# direct methods
.method constructor <init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/k1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/k1$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method

.method public static synthetic j(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/k1$c;->n(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)Ljava/lang/Boolean;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)Ljava/lang/Boolean;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/work/impl/k1$b$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/work/impl/k1$b$b;

    .line 7
    invoke-virtual {p0}, Landroidx/work/impl/k1$b$b;->a()Landroidx/work/c0$a;

    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1, p0}, Landroidx/work/impl/k1;->h(Landroidx/work/impl/k1;Landroidx/work/c0$a;)Z

    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v0, p0, Landroidx/work/impl/k1$b$a;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    check-cast p0, Landroidx/work/impl/k1$b$a;

    .line 22
    invoke-virtual {p0}, Landroidx/work/impl/k1$b$a;->a()Landroidx/work/c0$a;

    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p1, p0}, Landroidx/work/impl/k1;->x(Landroidx/work/c0$a;)Z

    .line 29
    const/4 p0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of v0, p0, Landroidx/work/impl/k1$b$c;

    .line 33
    if-eqz v0, :cond_2

    .line 35
    check-cast p0, Landroidx/work/impl/k1$b$c;

    .line 37
    invoke-virtual {p0}, Landroidx/work/impl/k1$b$c;->a()I

    .line 40
    move-result p0

    .line 41
    invoke-static {p1, p0}, Landroidx/work/impl/k1;->i(Landroidx/work/impl/k1;I)Z

    .line 44
    move-result p0

    .line 45
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 52
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 55
    throw p0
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
    new-instance p1, Landroidx/work/impl/k1$c;

    .line 3
    iget-object v0, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/work/impl/k1$c;-><init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/k1$c;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/work/impl/k1$c;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroidx/work/impl/WorkerStoppedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    :try_start_1
    iget-object p1, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 30
    invoke-static {p1}, Landroidx/work/impl/k1;->g(Landroidx/work/impl/k1;)Lkotlinx/coroutines/a0;

    .line 33
    move-result-object p1

    .line 34
    new-instance v1, Landroidx/work/impl/k1$c$a;

    .line 36
    iget-object v4, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 38
    invoke-direct {v1, v4, v3}, Landroidx/work/impl/k1$c$a;-><init>(Landroidx/work/impl/k1;Lkotlin/coroutines/Continuation;)V

    .line 41
    iput v2, p0, Landroidx/work/impl/k1$c;->a:I

    .line 43
    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_2

    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    check-cast p1, Landroidx/work/impl/k1$b;
    :try_end_1
    .catch Landroidx/work/impl/WorkerStoppedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    goto :goto_2

    .line 53
    :catchall_0
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 56
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    new-instance p1, Landroidx/work/impl/k1$b$a;

    .line 65
    invoke-direct {p1, v3, v2, v3}, Landroidx/work/impl/k1$b$a;-><init>(Landroidx/work/c0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 68
    goto :goto_2

    .line 69
    :catch_1
    new-instance p1, Landroidx/work/impl/k1$b$a;

    .line 71
    invoke-direct {p1, v3, v2, v3}, Landroidx/work/impl/k1$b$a;-><init>(Landroidx/work/c0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 74
    goto :goto_2

    .line 75
    :goto_1
    new-instance v0, Landroidx/work/impl/k1$b$c;

    .line 77
    invoke-virtual {p1}, Landroidx/work/impl/WorkerStoppedException;->a()I

    .line 80
    move-result p1

    .line 81
    invoke-direct {v0, p1}, Landroidx/work/impl/k1$b$c;-><init>(I)V

    .line 84
    move-object p1, v0

    .line 85
    :goto_2
    iget-object v0, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 87
    invoke-static {v0}, Landroidx/work/impl/k1;->e(Landroidx/work/impl/k1;)Landroidx/work/impl/WorkDatabase;

    .line 90
    move-result-object v0

    .line 91
    iget-object v1, p0, Landroidx/work/impl/k1$c;->b:Landroidx/work/impl/k1;

    .line 93
    new-instance v2, Landroidx/work/impl/l1;

    .line 95
    invoke-direct {v2, p1, v1}, Landroidx/work/impl/l1;-><init>(Landroidx/work/impl/k1$b;Landroidx/work/impl/k1;)V

    .line 98
    invoke-virtual {v0, v2}, Landroidx/room/u1;->h0(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 101
    move-result-object p1

    .line 102
    const-string v0, "workDatabase.runInTransa\u2026          }\n            )"

    .line 104
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    return-object p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/k1$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/work/impl/k1$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/work/impl/k1$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
