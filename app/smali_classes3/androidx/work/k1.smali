.class public final Landroidx/work/k1;
.super Ljava/lang/Object;
.source "WorkerParameters.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWorkerParameters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n+ 2 Data_.kt\nandroidx/work/Data\n*L\n1#1,100:1\n229#2:101\n229#2:102\n229#2:103\n*S KotlinDebug\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n*L\n96#1:101\n97#1:102\n98#1:103\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a(\u0010\u0008\u001a\u00020\u0000\"\n\u0008\u0000\u0010\u0005\u0018\u0001*\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a!\u0010\u000c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\'\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0001*\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/work/WorkerParameters;",
        "",
        "c",
        "(Landroidx/work/WorkerParameters;)Z",
        "Landroidx/work/c0;",
        "T",
        "Landroid/content/ComponentName;",
        "componentName",
        "d",
        "(Landroidx/work/WorkerParameters;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;",
        "",
        "workerClassName",
        "e",
        "(Landroidx/work/WorkerParameters;Ljava/lang/String;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;",
        "delegatedWorkerName",
        "Landroidx/work/g;",
        "inputData",
        "a",
        "(Ljava/lang/String;Landroid/content/ComponentName;Landroidx/work/g;)Landroidx/work/g;",
        "b",
        "(Landroidx/work/g;)Z",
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

.annotation build Lkotlin/jvm/JvmName;
    name = "WorkerParametersExtensions"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nWorkerParameters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n+ 2 Data_.kt\nandroidx/work/Data\n*L\n1#1,100:1\n229#2:101\n229#2:102\n229#2:103\n*S KotlinDebug\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n*L\n96#1:101\n97#1:102\n98#1:103\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Ljava/lang/String;Landroid/content/ComponentName;Landroidx/work/g;)Landroidx/work/g;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/ComponentName;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "delegatedWorkerName"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "componentName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "inputData"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/g$a;

    .line 18
    invoke-direct {v0}, Landroidx/work/g$a;-><init>()V

    .line 21
    invoke-virtual {v0, p2}, Landroidx/work/g$a;->c(Landroidx/work/g;)Landroidx/work/g$a;

    .line 24
    const-string p2, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"

    .line 26
    invoke-virtual {p1}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, p2, v1}, Landroidx/work/g$a;->r(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/g$a;

    .line 33
    const-string p2, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"

    .line 35
    invoke-virtual {p1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, p2, p1}, Landroidx/work/g$a;->r(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/g$a;

    .line 42
    const-string p1, "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"

    .line 44
    invoke-virtual {v0, p1, p0}, Landroidx/work/g$a;->r(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/g$a;

    .line 47
    invoke-virtual {v0}, Landroidx/work/g$a;->a()Landroidx/work/g;

    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public static final b(Landroidx/work/g;)Z
    .locals 2
    .param p0    # Landroidx/work/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"

    .line 8
    const-class v1, Ljava/lang/String;

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/work/g;->u(Ljava/lang/String;Ljava/lang/Class;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    const-string v0, "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"

    .line 18
    invoke-virtual {p0, v0, v1}, Landroidx/work/g;->u(Ljava/lang/String;Ljava/lang/Class;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    const-string v0, "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"

    .line 26
    invoke-virtual {p0, v0, v1}, Landroidx/work/g;->u(Ljava/lang/String;Ljava/lang/Class;)Z

    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public static final c(Landroidx/work/WorkerParameters;)Z
    .locals 1
    .param p0    # Landroidx/work/WorkerParameters;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/work/WorkerParameters;->e()Landroidx/work/g;

    .line 9
    move-result-object p0

    .line 10
    const-string v0, "inputData"

    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-static {p0}, Landroidx/work/k1;->b(Landroidx/work/g;)Z

    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final d(Landroidx/work/WorkerParameters;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/work/c0;",
            ">(",
            "Landroidx/work/WorkerParameters;",
            "Landroid/content/ComponentName;",
            ")",
            "Landroidx/work/WorkerParameters;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p0, "componentName"

    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method

.method public static final e(Landroidx/work/WorkerParameters;Ljava/lang/String;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;
    .locals 16
    .param p0    # Landroidx/work/WorkerParameters;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/content/ComponentName;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    const-string v2, "<this>"

    .line 7
    move-object/from16 v3, p0

    .line 9
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v2, "workerClassName"

    .line 14
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v2, "componentName"

    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance v3, Landroidx/work/WorkerParameters;

    .line 24
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->d()Ljava/util/UUID;

    .line 27
    move-result-object v4

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->e()Landroidx/work/g;

    .line 31
    move-result-object v2

    .line 32
    const-string v5, "inputData"

    .line 34
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-static {v0, v1, v2}, Landroidx/work/k1;->a(Ljava/lang/String;Landroid/content/ComponentName;Landroidx/work/g;)Landroidx/work/g;

    .line 40
    move-result-object v5

    .line 41
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->j()Ljava/util/Set;

    .line 44
    move-result-object v0

    .line 45
    move-object v6, v0

    .line 46
    check-cast v6, Ljava/util/Collection;

    .line 48
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->i()Landroidx/work/WorkerParameters$a;

    .line 51
    move-result-object v7

    .line 52
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->h()I

    .line 55
    move-result v8

    .line 56
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->c()I

    .line 59
    move-result v9

    .line 60
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->a()Ljava/util/concurrent/Executor;

    .line 63
    move-result-object v10

    .line 64
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->n()Lkotlin/coroutines/CoroutineContext;

    .line 67
    move-result-object v11

    .line 68
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->k()Landroidx/work/impl/utils/taskexecutor/b;

    .line 71
    move-result-object v12

    .line 72
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->o()Landroidx/work/e1;

    .line 75
    move-result-object v13

    .line 76
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->g()Landroidx/work/r0;

    .line 79
    move-result-object v14

    .line 80
    invoke-virtual/range {p0 .. p0}, Landroidx/work/WorkerParameters;->b()Landroidx/work/r;

    .line 83
    move-result-object v15

    .line 84
    invoke-direct/range {v3 .. v15}, Landroidx/work/WorkerParameters;-><init>(Ljava/util/UUID;Landroidx/work/g;Ljava/util/Collection;Landroidx/work/WorkerParameters$a;IILjava/util/concurrent/Executor;Lkotlin/coroutines/CoroutineContext;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/e1;Landroidx/work/r0;Landroidx/work/r;)V

    .line 87
    return-object v3
.end method
