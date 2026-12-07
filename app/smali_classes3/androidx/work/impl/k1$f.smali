.class final Landroidx/work/impl/k1$f;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "WorkerWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/k1;->v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Landroidx/work/c0$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n19#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n*L\n307#1:608\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "Landroidx/work/c0$a;",
        "kotlin.jvm.PlatformType",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.work.impl.WorkerWrapper$runWorker$result$1"
    f = "WorkerWrapper.kt"
    i = {}
    l = {
        0x12c,
        0x137
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n19#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n*L\n307#1:608\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/work/impl/k1;

.field final synthetic c:Landroidx/work/c0;

.field final synthetic d:Landroidx/work/r;


# direct methods
.method constructor <init>(Landroidx/work/impl/k1;Landroidx/work/c0;Landroidx/work/r;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/k1;",
            "Landroidx/work/c0;",
            "Landroidx/work/r;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/k1$f;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/k1$f;->c:Landroidx/work/c0;

    .line 5
    iput-object p3, p0, Landroidx/work/impl/k1$f;->d:Landroidx/work/r;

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
    new-instance p1, Landroidx/work/impl/k1$f;

    .line 3
    iget-object v0, p0, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 5
    iget-object v1, p0, Landroidx/work/impl/k1$f;->c:Landroidx/work/c0;

    .line 7
    iget-object v2, p0, Landroidx/work/impl/k1$f;->d:Landroidx/work/r;

    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Landroidx/work/impl/k1$f;-><init>(Landroidx/work/impl/k1;Landroidx/work/c0;Landroidx/work/r;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/k1$f;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/work/impl/k1$f;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    return-object p1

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
    move-object v9, p0

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 35
    invoke-static {p1}, Landroidx/work/impl/k1;->c(Landroidx/work/impl/k1;)Landroid/content/Context;

    .line 38
    move-result-object v4

    .line 39
    iget-object p1, p0, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 41
    invoke-virtual {p1}, Landroidx/work/impl/k1;->m()Landroidx/work/impl/model/x;

    .line 44
    move-result-object v5

    .line 45
    iget-object v6, p0, Landroidx/work/impl/k1$f;->c:Landroidx/work/c0;

    .line 47
    iget-object v7, p0, Landroidx/work/impl/k1$f;->d:Landroidx/work/r;

    .line 49
    iget-object p1, p0, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 51
    invoke-static {p1}, Landroidx/work/impl/k1;->f(Landroidx/work/impl/k1;)Landroidx/work/impl/utils/taskexecutor/b;

    .line 54
    move-result-object v8

    .line 55
    iput v3, p0, Landroidx/work/impl/k1$f;->a:I

    .line 57
    move-object v9, p0

    .line 58
    invoke-static/range {v4 .. v9}, Landroidx/work/impl/utils/r0;->b(Landroid/content/Context;Landroidx/work/impl/model/x;Landroidx/work/c0;Landroidx/work/r;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_3

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    invoke-static {}, Landroidx/work/impl/m1;->a()Ljava/lang/String;

    .line 68
    iget-object p1, v9, Landroidx/work/impl/k1$f;->b:Landroidx/work/impl/k1;

    .line 70
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1}, Landroidx/work/impl/k1;->m()Landroidx/work/impl/model/x;

    .line 77
    move-result-object p1

    .line 78
    iget-object p1, p1, Landroidx/work/impl/model/x;->c:Ljava/lang/String;

    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    iget-object p1, v9, Landroidx/work/impl/k1$f;->c:Landroidx/work/c0;

    .line 85
    invoke-virtual {p1}, Landroidx/work/c0;->u()Lcom/google/common/util/concurrent/t1;

    .line 88
    move-result-object p1

    .line 89
    iget-object v1, v9, Landroidx/work/impl/k1$f;->c:Landroidx/work/c0;

    .line 91
    iput v2, v9, Landroidx/work/impl/k1$f;->a:I

    .line 93
    invoke-static {p1, v1, p0}, Landroidx/work/impl/m1;->d(Lcom/google/common/util/concurrent/t1;Landroidx/work/c0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v0, :cond_4

    .line 99
    :goto_1
    return-object v0

    .line 100
    :cond_4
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
            "Landroidx/work/c0$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/k1$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/work/impl/k1$f;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/work/impl/k1$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
