.class public final Landroidx/work/impl/workers/ConstraintTrackingWorker;
.super Landroidx/work/CoroutineWorker;
.source "ConstraintTrackingWorker.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/workers/ConstraintTrackingWorker$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n29#2:169\n19#2:170\n19#2:171\n19#2:172\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n*L\n65#1:169\n75#1:170\n78#1:171\n87#1:172\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008\t\u0010\nJ(\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0013\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/work/impl/workers/ConstraintTrackingWorker;",
        "Landroidx/work/CoroutineWorker;",
        "Landroid/content/Context;",
        "appContext",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "Landroidx/work/c0$a;",
        "G",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/work/c0;",
        "delegate",
        "Landroidx/work/impl/constraints/i;",
        "workConstraintsTracker",
        "Landroidx/work/impl/model/x;",
        "workSpec",
        "F",
        "(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "w",
        "g",
        "Landroidx/work/WorkerParameters;",
        "a",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n29#2:169\n19#2:170\n19#2:171\n19#2:172\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n*L\n65#1:169\n75#1:170\n78#1:171\n87#1:172\n*E\n"
    }
.end annotation


# instance fields
.field private final g:Landroidx/work/WorkerParameters;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/WorkerParameters;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "appContext"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workerParameters"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 14
    iput-object p2, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->g:Landroidx/work/WorkerParameters;

    .line 16
    return-void
.end method

.method public static final synthetic D(Landroidx/work/impl/workers/ConstraintTrackingWorker;Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->F(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->G(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final F(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/c0;",
            "Landroidx/work/impl/constraints/i;",
            "Landroidx/work/impl/model/x;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c0$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p4, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;

    .line 8
    iget v1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;

    .line 22
    invoke-direct {v0, p0, p4}, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p4, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_2
    invoke-static {p4}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    new-instance p4, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-direct {p4, p1, p2, p3, v2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$d;-><init>(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)V

    .line 57
    iput v3, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$c;->c:I

    .line 59
    invoke-static {p4, v0}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p4

    .line 63
    if-ne p4, v1, :cond_3

    .line 65
    return-object v1

    .line 66
    :cond_3
    :goto_1
    const-string p1, "delegate: ListenableWork\u2026.cancel()\n        }\n    }"

    .line 68
    invoke-static {p4, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    return-object p4
.end method

.method private final G(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c0$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;

    .line 8
    iget v1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object v1, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->b:Ljava/lang/Object;

    .line 38
    check-cast v1, Landroidx/work/c0;

    .line 40
    iget-object v0, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->a:Ljava/lang/Object;

    .line 42
    move-object v2, v0

    .line 43
    check-cast v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 45
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    move-object v8, p0

    .line 49
    goto/16 :goto_1

    .line 51
    :catch_0
    move-exception v0

    .line 52
    move-object p1, v0

    .line 53
    move-object v8, p0

    .line 54
    goto/16 :goto_3

    .line 56
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    invoke-virtual {p0}, Landroidx/work/c0;->f()Landroidx/work/g;

    .line 70
    move-result-object p1

    .line 71
    const-string v2, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    .line 73
    invoke-virtual {p1, v2}, Landroidx/work/g;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_3

    .line 79
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_4

    .line 85
    :cond_3
    move-object v8, p0

    .line 86
    goto/16 :goto_5

    .line 88
    :cond_4
    invoke-virtual {p0}, Landroidx/work/c0;->b()Landroid/content/Context;

    .line 91
    move-result-object v2

    .line 92
    invoke-static {v2}, Landroidx/work/impl/c1;->O(Landroid/content/Context;)Landroidx/work/impl/c1;

    .line 95
    move-result-object v2

    .line 96
    const-string v4, "getInstance(applicationContext)"

    .line 98
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    invoke-virtual {v2}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v4}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {p0}, Landroidx/work/c0;->e()Ljava/util/UUID;

    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 116
    move-result-object v5

    .line 117
    const-string v6, "id.toString()"

    .line 119
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    invoke-interface {v4, v5}, Landroidx/work/impl/model/y;->G(Ljava/lang/String;)Landroidx/work/impl/model/x;

    .line 125
    move-result-object v11

    .line 126
    if-nez v11, :cond_5

    .line 128
    new-instance p1, Landroidx/work/c0$a$a;

    .line 130
    invoke-direct {p1}, Landroidx/work/c0$a$a;-><init>()V

    .line 133
    return-object p1

    .line 134
    :cond_5
    new-instance v10, Landroidx/work/impl/constraints/i;

    .line 136
    invoke-virtual {v2}, Landroidx/work/impl/c1;->T()Landroidx/work/impl/constraints/trackers/n;

    .line 139
    move-result-object v4

    .line 140
    const-string v5, "workManagerImpl.trackers"

    .line 142
    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    invoke-direct {v10, v4}, Landroidx/work/impl/constraints/i;-><init>(Landroidx/work/impl/constraints/trackers/n;)V

    .line 148
    invoke-virtual {v10, v11}, Landroidx/work/impl/constraints/i;->a(Landroidx/work/impl/model/x;)Z

    .line 151
    move-result v4

    .line 152
    if-nez v4, :cond_6

    .line 154
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 157
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    new-instance p1, Landroidx/work/c0$a$b;

    .line 166
    invoke-direct {p1}, Landroidx/work/c0$a$b;-><init>()V

    .line 169
    return-object p1

    .line 170
    :cond_6
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 173
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 176
    move-result-object v4

    .line 177
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    :try_start_1
    invoke-virtual {p0}, Landroidx/work/c0;->n()Landroidx/work/e1;

    .line 183
    move-result-object v4

    .line 184
    invoke-virtual {p0}, Landroidx/work/c0;->b()Landroid/content/Context;

    .line 187
    move-result-object v5

    .line 188
    const-string v6, "applicationContext"

    .line 190
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    iget-object v6, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->g:Landroidx/work/WorkerParameters;

    .line 195
    invoke-virtual {v4, v5, p1, v6}, Landroidx/work/e1;->b(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/c0;

    .line 198
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 199
    iget-object p1, p0, Landroidx/work/impl/workers/ConstraintTrackingWorker;->g:Landroidx/work/WorkerParameters;

    .line 201
    invoke-virtual {p1}, Landroidx/work/WorkerParameters;->k()Landroidx/work/impl/utils/taskexecutor/b;

    .line 204
    move-result-object p1

    .line 205
    invoke-interface {p1}, Landroidx/work/impl/utils/taskexecutor/b;->c()Ljava/util/concurrent/Executor;

    .line 208
    move-result-object p1

    .line 209
    const-string v2, "workerParameters.taskExecutor.mainThreadExecutor"

    .line 211
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    :try_start_2
    invoke-static {p1}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 217
    move-result-object p1

    .line 218
    new-instance v7, Landroidx/work/impl/workers/ConstraintTrackingWorker$f;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3

    .line 220
    const/4 v12, 0x0

    .line 221
    move-object v8, p0

    .line 222
    :try_start_3
    invoke-direct/range {v7 .. v12}, Landroidx/work/impl/workers/ConstraintTrackingWorker$f;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)V

    .line 225
    iput-object v8, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->a:Ljava/lang/Object;

    .line 227
    iput-object v9, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->b:Ljava/lang/Object;

    .line 229
    iput v3, v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$e;->e:I

    .line 231
    invoke-static {p1, v7, v0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 234
    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2

    .line 235
    if-ne p1, v1, :cond_7

    .line 237
    return-object v1

    .line 238
    :cond_7
    move-object v2, v8

    .line 239
    move-object v1, v9

    .line 240
    :goto_1
    :try_start_4
    check-cast p1, Landroidx/work/c0$a;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1

    .line 242
    return-object p1

    .line 243
    :catch_1
    move-exception v0

    .line 244
    move-object p1, v0

    .line 245
    goto :goto_3

    .line 246
    :catch_2
    move-exception v0

    .line 247
    :goto_2
    move-object p1, v0

    .line 248
    move-object v2, v8

    .line 249
    move-object v1, v9

    .line 250
    goto :goto_3

    .line 251
    :catch_3
    move-exception v0

    .line 252
    move-object v8, p0

    .line 253
    goto :goto_2

    .line 254
    :goto_3
    invoke-virtual {v2}, Landroidx/work/c0;->o()Z

    .line 257
    move-result v0

    .line 258
    if-nez v0, :cond_8

    .line 260
    instance-of v0, p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;

    .line 262
    if-eqz v0, :cond_b

    .line 264
    :cond_8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 266
    const/16 v3, 0x1f

    .line 268
    if-ge v0, v3, :cond_9

    .line 270
    const/16 v0, -0x200

    .line 272
    goto :goto_4

    .line 273
    :cond_9
    invoke-virtual {v2}, Landroidx/work/c0;->o()Z

    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_a

    .line 279
    invoke-virtual {v2}, Landroidx/work/c0;->i()I

    .line 282
    move-result v0

    .line 283
    goto :goto_4

    .line 284
    :cond_a
    instance-of v0, p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;

    .line 286
    if-eqz v0, :cond_d

    .line 288
    move-object v0, p1

    .line 289
    check-cast v0, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;

    .line 291
    invoke-virtual {v0}, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;->a()I

    .line 294
    move-result v0

    .line 295
    :goto_4
    invoke-virtual {v1, v0}, Landroidx/work/c0;->v(I)V

    .line 298
    :cond_b
    instance-of v0, p1, Landroidx/work/impl/workers/ConstraintTrackingWorker$a;

    .line 300
    if-eqz v0, :cond_c

    .line 302
    new-instance p1, Landroidx/work/c0$a$b;

    .line 304
    invoke-direct {p1}, Landroidx/work/c0$a$b;-><init>()V

    .line 307
    return-object p1

    .line 308
    :cond_c
    throw p1

    .line 309
    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 311
    const-string v0, "Unreachable"

    .line 313
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 316
    throw p1

    .line 317
    :catchall_0
    move-exception v0

    .line 318
    move-object v8, p0

    .line 319
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 322
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 325
    move-result-object v1

    .line 326
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 329
    invoke-virtual {v2}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 332
    move-result-object v1

    .line 333
    invoke-virtual {v1}, Landroidx/work/c;->r()Landroidx/core/util/e;

    .line 336
    move-result-object v1

    .line 337
    if-eqz v1, :cond_e

    .line 339
    new-instance v2, Landroidx/work/d1;

    .line 341
    iget-object v3, v8, Landroidx/work/impl/workers/ConstraintTrackingWorker;->g:Landroidx/work/WorkerParameters;

    .line 343
    invoke-direct {v2, p1, v3, v0}, Landroidx/work/d1;-><init>(Ljava/lang/String;Landroidx/work/WorkerParameters;Ljava/lang/Throwable;)V

    .line 346
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 349
    move-result-object p1

    .line 350
    invoke-static {v1, v2, p1}, Landroidx/work/impl/utils/x0;->a(Landroidx/core/util/e;Landroidx/work/d1;Ljava/lang/String;)V

    .line 353
    :cond_e
    new-instance p1, Landroidx/work/c0$a$a;

    .line 355
    invoke-direct {p1}, Landroidx/work/c0$a$a;-><init>()V

    .line 358
    return-object p1

    .line 359
    :goto_5
    invoke-static {}, Landroidx/work/impl/workers/a;->b()Ljava/lang/String;

    .line 362
    invoke-static {}, Landroidx/work/d0;->e()Landroidx/work/d0;

    .line 365
    move-result-object p1

    .line 366
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    new-instance p1, Landroidx/work/c0$a$a;

    .line 371
    invoke-direct {p1}, Landroidx/work/c0$a$a;-><init>()V

    .line 374
    return-object p1
.end method


# virtual methods
.method public w(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c0$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/c0;->c()Ljava/util/concurrent/Executor;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "backgroundExecutor"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {v0}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Landroidx/work/impl/workers/ConstraintTrackingWorker$b;

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, v2}, Landroidx/work/impl/workers/ConstraintTrackingWorker$b;-><init>(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lkotlin/coroutines/Continuation;)V

    .line 20
    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
