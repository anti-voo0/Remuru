.class final Landroidx/work/impl/workers/ConstraintTrackingWorker$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ConstraintTrackingWorker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/workers/ConstraintTrackingWorker;->F(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n22#2:169\n22#2:170\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n*L\n137#1:169\n144#1:170\n*E\n"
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
    c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2"
    f = "ConstraintTrackingWorker.kt"
    i = {
        0x0,
        0x0,
        0x0
    }
    l = {
        0x86
    }
    m = "invokeSuspend"
    n = {
        "atomicReason",
        "future",
        "constraintTrackingJob"
    }
    s = {
        "L$0",
        "L$1",
        "L$2"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n22#2:169\n22#2:170\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n*L\n137#1:169\n144#1:170\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/work/c0;

.field final synthetic f:Landroidx/work/impl/constraints/i;

.field final synthetic g:Landroidx/work/impl/model/x;


# direct methods
.method constructor <init>(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/c0;",
            "Landroidx/work/impl/constraints/i;",
            "Landroidx/work/impl/model/x;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/impl/workers/ConstraintTrackingWorker$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->e:Landroidx/work/c0;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->f:Landroidx/work/impl/constraints/i;

    .line 5
    iput-object p3, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->g:Landroidx/work/impl/model/x;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->e:Landroidx/work/c0;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->f:Landroidx/work/impl/constraints/i;

    .line 7
    iget-object v3, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->g:Landroidx/work/impl/model/x;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;-><init>(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->d:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->c:I

    .line 5
    const/16 v2, -0x100

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 11
    if-ne v1, v4, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->b:Ljava/lang/Object;

    .line 15
    move-object v1, v0

    .line 16
    check-cast v1, Lkotlinx/coroutines/m2;

    .line 18
    iget-object v0, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->a:Ljava/lang/Object;

    .line 20
    move-object v5, v0

    .line 21
    check-cast v5, Lcom/google/common/util/concurrent/t1;

    .line 23
    iget-object v0, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->d:Ljava/lang/Object;

    .line 25
    move-object v6, v0

    .line 26
    check-cast v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 28
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception v0

    .line 36
    :goto_0
    move-object p1, v0

    .line 37
    goto/16 :goto_3

    .line 39
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    throw p1

    .line 47
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    iget-object p1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->d:Ljava/lang/Object;

    .line 52
    move-object v5, p1

    .line 53
    check-cast v5, Lkotlinx/coroutines/r0;

    .line 55
    new-instance v9, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 57
    invoke-direct {v9, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 60
    iget-object p1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->e:Landroidx/work/c0;

    .line 62
    invoke-virtual {p1}, Landroidx/work/c0;->u()Lcom/google/common/util/concurrent/t1;

    .line 65
    move-result-object v10

    .line 66
    new-instance v6, Landroidx/work/impl/workers/ConstraintTrackingWorker$d$a;

    .line 68
    iget-object v7, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->f:Landroidx/work/impl/constraints/i;

    .line 70
    iget-object v8, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->g:Landroidx/work/impl/model/x;

    .line 72
    const/4 v11, 0x0

    .line 73
    invoke-direct/range {v6 .. v11}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d$a;-><init>(Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/google/common/util/concurrent/t1;Lkotlin/coroutines/Continuation;)V

    .line 76
    move-object v1, v9

    .line 77
    move-object p1, v10

    .line 78
    const/4 v7, 0x0

    .line 79
    move-object v8, v6

    .line 80
    move-object v6, v7

    .line 81
    const/4 v9, 0x3

    .line 82
    const/4 v10, 0x0

    .line 83
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 86
    move-result-object v5

    .line 87
    :try_start_1
    iput-object v1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->d:Ljava/lang/Object;

    .line 89
    iput-object p1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->a:Ljava/lang/Object;

    .line 91
    iput-object v5, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->b:Ljava/lang/Object;

    .line 93
    iput v4, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->c:I

    .line 95
    invoke-static {p1, p0}, Landroidx/concurrent/futures/f;->b(Lcom/google/common/util/concurrent/t1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    move-result-object v6
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 99
    if-ne v6, v0, :cond_2

    .line 101
    return-object v0

    .line 102
    :cond_2
    move-object v12, v5

    .line 103
    move-object v5, p1

    .line 104
    move-object p1, v6

    .line 105
    move-object v6, v1

    .line 106
    move-object v1, v12

    .line 107
    :goto_1
    :try_start_2
    check-cast p1, Landroidx/work/c0$a;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    invoke-static {v1, v3, v4, v3}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 112
    return-object p1

    .line 113
    :catchall_1
    move-exception v0

    .line 114
    move-object p1, v0

    .line 115
    move-object v1, v5

    .line 116
    goto :goto_2

    .line 117
    :catch_1
    move-exception v0

    .line 118
    move-object v6, v1

    .line 119
    move-object v1, v5

    .line 120
    move-object v5, p1

    .line 121
    goto :goto_0

    .line 122
    :goto_2
    :try_start_3
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 125
    iget-object v0, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->e:Landroidx/work/c0;

    .line 127
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 138
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    throw p1

    .line 142
    :catchall_2
    move-exception v0

    .line 143
    move-object p1, v0

    .line 144
    goto :goto_5

    .line 145
    :goto_3
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 148
    iget-object v0, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->e:Landroidx/work/c0;

    .line 150
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 153
    move-result-object v7

    .line 154
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 161
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 167
    move-result v0

    .line 168
    if-eq v0, v2, :cond_3

    .line 170
    move v0, v4

    .line 171
    goto :goto_4

    .line 172
    :cond_3
    const/4 v0, 0x0

    .line 173
    :goto_4
    invoke-interface {v5}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 176
    move-result v2

    .line 177
    if-eqz v2, :cond_4

    .line 179
    if-eqz v0, :cond_4

    .line 181
    new-instance p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;

    .line 183
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 186
    move-result v0

    .line 187
    invoke-direct {p1, v0}, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;-><init>(I)V

    .line 190
    throw p1

    .line 191
    :cond_4
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 192
    :goto_5
    invoke-static {v1, v3, v4, v3}, Lkotlinx/coroutines/m2$a;->b(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 195
    throw p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
