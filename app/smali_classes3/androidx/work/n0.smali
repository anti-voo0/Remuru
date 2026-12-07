.class public final Landroidx/work/n0;
.super Ljava/lang/Object;
.source "Operation.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n+ 2 Tracer.kt\nandroidx/work/TracerKt\n*L\n1#1,71:1\n53#2,9:72\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n*L\n48#1:72,9\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086H\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a5\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/work/j0;",
        "Landroidx/work/j0$b$c;",
        "c",
        "(Landroidx/work/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/work/w0;",
        "tracer",
        "",
        "label",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Lkotlin/Function0;",
        "",
        "block",
        "e",
        "(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;",
        "work-runtime_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n+ 2 Tracer.kt\nandroidx/work/TracerKt\n*L\n1#1,71:1\n53#2,9:72\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/work/OperationKt\n*L\n48#1:72,9\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/work/n0;->f(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/work/n0;->g(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V

    .line 4
    return-void
.end method

.method public static final c(Landroidx/work/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .param p0    # Landroidx/work/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/j0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/j0$b$c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/work/n0$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/work/n0$a;

    .line 8
    iget v1, v0, Landroidx/work/n0$a;->b:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/work/n0$a;->b:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/work/n0$a;

    .line 22
    invoke-direct {v0, p1}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/work/n0$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/work/n0$a;->b:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    invoke-interface {p0}, Landroidx/work/j0;->a()Lcom/google/common/util/concurrent/t1;

    .line 54
    move-result-object p0

    .line 55
    const-string p1, "result"

    .line 57
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    iput v3, v0, Landroidx/work/n0$a;->b:I

    .line 62
    invoke-static {p0, v0}, Landroidx/concurrent/futures/f;->b(Lcom/google/common/util/concurrent/t1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v1, :cond_3

    .line 68
    return-object v1

    .line 69
    :cond_3
    :goto_1
    const-string p0, "result.await()"

    .line 71
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    return-object p1
.end method

.method private static final d(Landroidx/work/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/j0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/j0$b$c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/work/j0;->a()Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "result"

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p0, p1}, Landroidx/concurrent/futures/f;->b(Lcom/google/common/util/concurrent/t1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    move-result-object p0

    .line 14
    const-string p1, "result.await()"

    .line 16
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    return-object p0
.end method

.method public static final e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;
    .locals 7
    .param p0    # Landroidx/work/w0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/w0;",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/work/j0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tracer"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "label"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "executor"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "block"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v6, Landroidx/lifecycle/b1;

    .line 23
    sget-object v0, Landroidx/work/j0;->b:Landroidx/work/j0$b$b;

    .line 25
    invoke-direct {v6, v0}, Landroidx/lifecycle/v0;-><init>(Ljava/lang/Object;)V

    .line 28
    new-instance v1, Landroidx/work/l0;

    .line 30
    move-object v3, p0

    .line 31
    move-object v4, p1

    .line 32
    move-object v2, p2

    .line 33
    move-object v5, p3

    .line 34
    invoke-direct/range {v1 .. v6}, Landroidx/work/l0;-><init>(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;)V

    .line 37
    invoke-static {v1}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 40
    move-result-object p0

    .line 41
    new-instance p1, Landroidx/work/k0;

    .line 43
    invoke-direct {p1, v6, p0}, Landroidx/work/k0;-><init>(Landroidx/lifecycle/v0;Lcom/google/common/util/concurrent/t1;)V

    .line 46
    return-object p1
.end method

.method private static final f(Ljava/util/concurrent/Executor;Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const-string v0, "completer"

    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Landroidx/work/m0;

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    invoke-direct/range {v1 .. v6}, Landroidx/work/m0;-><init>(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V

    .line 16
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method private static final g(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/b1;Landroidx/concurrent/futures/d$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/work/w0;->isEnabled()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    invoke-interface {p0, p1}, Landroidx/work/w0;->a(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    :goto_0
    :try_start_1
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 16
    sget-object p1, Landroidx/work/j0;->a:Landroidx/work/j0$b$c;

    .line 18
    invoke-virtual {p3, p1}, Landroidx/lifecycle/b1;->o(Ljava/lang/Object;)V

    .line 21
    invoke-virtual {p4, p1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 24
    goto :goto_1

    .line 25
    :catchall_1
    move-exception p1

    .line 26
    :try_start_2
    new-instance p2, Landroidx/work/j0$b$a;

    .line 28
    invoke-direct {p2, p1}, Landroidx/work/j0$b$a;-><init>(Ljava/lang/Throwable;)V

    .line 31
    invoke-virtual {p3, p2}, Landroidx/lifecycle/b1;->o(Ljava/lang/Object;)V

    .line 34
    invoke-virtual {p4, p1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z

    .line 37
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    invoke-interface {p0}, Landroidx/work/w0;->d()V

    .line 44
    :cond_1
    return-void

    .line 45
    :goto_2
    if-eqz v0, :cond_2

    .line 47
    invoke-interface {p0}, Landroidx/work/w0;->d()V

    .line 50
    :cond_2
    throw p1
.end method
