.class public final Landroidx/work/impl/utils/d;
.super Ljava/lang/Object;
.source "CancelWorkRunnable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0014\u001a\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/work/impl/c1;",
        "workManagerImpl",
        "",
        "workSpecId",
        "",
        "d",
        "(Landroidx/work/impl/c1;Ljava/lang/String;)V",
        "l",
        "(Landroidx/work/impl/c1;)V",
        "Landroidx/work/impl/WorkDatabase;",
        "workDatabase",
        "k",
        "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V",
        "Ljava/util/UUID;",
        "id",
        "Landroidx/work/j0;",
        "f",
        "(Ljava/util/UUID;Landroidx/work/impl/c1;)Landroidx/work/j0;",
        "tag",
        "j",
        "(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;",
        "name",
        "g",
        "h",
        "(Ljava/lang/String;Landroidx/work/impl/c1;)V",
        "e",
        "(Landroidx/work/impl/c1;)Landroidx/work/j0;",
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
    name = "CancelWorkRunnable"
.end annotation


# direct methods
.method public static synthetic a(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/work/impl/utils/d;->i(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Landroidx/work/impl/c1;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/work/impl/utils/d;->d(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public static final synthetic c(Landroidx/work/impl/c1;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/work/impl/utils/d;->l(Landroidx/work/impl/c1;)V

    .line 4
    return-void
.end method

.method private static final d(Landroidx/work/impl/c1;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "workManagerImpl.workDatabase"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {v0, p1}, Landroidx/work/impl/utils/d;->k(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Landroidx/work/impl/c1;->Q()Landroidx/work/impl/t;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "workManagerImpl.processor"

    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, p1, v1}, Landroidx/work/impl/t;->r(Ljava/lang/String;I)Z

    .line 26
    invoke-virtual {p0}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object p0

    .line 34
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/work/impl/v;

    .line 46
    invoke-interface {v0, p1}, Landroidx/work/impl/v;->b(Ljava/lang/String;)V

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-void
.end method

.method public static final e(Landroidx/work/impl/c1;)Landroidx/work/j0;
    .locals 3
    .param p0    # Landroidx/work/impl/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "workManagerImpl"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v1}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 21
    move-result-object v1

    .line 22
    const-string v2, "workManagerImpl.workTask\u2026ecutor.serialTaskExecutor"

    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    new-instance v2, Landroidx/work/impl/utils/d$a;

    .line 29
    invoke-direct {v2, p0}, Landroidx/work/impl/utils/d$a;-><init>(Landroidx/work/impl/c1;)V

    .line 32
    const-string p0, "CancelAllWork"

    .line 34
    invoke-static {v0, p0, v1, v2}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static final f(Ljava/util/UUID;Landroidx/work/impl/c1;)Landroidx/work/j0;
    .locals 3
    .param p0    # Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "id"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workManagerImpl"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 26
    move-result-object v1

    .line 27
    const-string v2, "workManagerImpl.workTask\u2026ecutor.serialTaskExecutor"

    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    new-instance v2, Landroidx/work/impl/utils/d$b;

    .line 34
    invoke-direct {v2, p1, p0}, Landroidx/work/impl/utils/d$b;-><init>(Landroidx/work/impl/c1;Ljava/util/UUID;)V

    .line 37
    const-string p0, "CancelWorkById"

    .line 39
    invoke-static {v0, p0, v1, v2}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static final g(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workManagerImpl"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 18
    move-result-object v0

    .line 19
    const-string v1, "CancelWorkByName_"

    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 32
    move-result-object v2

    .line 33
    const-string v3, "workManagerImpl.workTask\u2026ecutor.serialTaskExecutor"

    .line 35
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    new-instance v3, Landroidx/work/impl/utils/d$c;

    .line 40
    invoke-direct {v3, p0, p1}, Landroidx/work/impl/utils/d$c;-><init>(Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 43
    invoke-static {v0, v1, v2, v3}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public static final h(Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workManagerImpl"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "workManagerImpl.workDatabase"

    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    new-instance v1, Landroidx/work/impl/utils/b;

    .line 22
    invoke-direct {v1, v0, p0, p1}, Landroidx/work/impl/utils/b;-><init>(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V

    .line 25
    invoke-virtual {v0, v1}, Landroidx/room/u1;->j0(Ljava/lang/Runnable;)V

    .line 28
    return-void
.end method

.method private static final i(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Landroidx/work/impl/c1;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1}, Landroidx/work/impl/model/y;->h(Ljava/lang/String;)Ljava/util/List;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/ArrayList;

    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result p1

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p1, :cond_0

    .line 18
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 26
    invoke-static {p2, v1}, Landroidx/work/impl/utils/d;->d(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public static final j(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;
    .locals 4
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "tag"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "workManagerImpl"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 18
    move-result-object v0

    .line 19
    const-string v1, "CancelWorkByTag_"

    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Landroidx/work/impl/c1;->X()Landroidx/work/impl/utils/taskexecutor/b;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 32
    move-result-object v2

    .line 33
    const-string v3, "workManagerImpl.workTask\u2026ecutor.serialTaskExecutor"

    .line 35
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    new-instance v3, Landroidx/work/impl/utils/d$d;

    .line 40
    invoke-direct {v3, p1, p0}, Landroidx/work/impl/utils/d$d;-><init>(Landroidx/work/impl/c1;Ljava/lang/String;)V

    .line 43
    invoke-static {v0, v1, v2, v3}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method private static final k(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->y0()Landroidx/work/impl/model/y;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/work/impl/WorkDatabase;->s0()Landroidx/work/impl/model/b;

    .line 8
    move-result-object p0

    .line 9
    filled-new-array {p1}, [Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    move-result-object p1

    .line 17
    :goto_0
    move-object v1, p1

    .line 18
    check-cast v1, Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 26
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->Q0(Ljava/util/List;)Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 32
    invoke-interface {v0, v2}, Landroidx/work/impl/model/y;->j(Ljava/lang/String;)Landroidx/work/z0$c;

    .line 35
    move-result-object v3

    .line 36
    sget-object v4, Landroidx/work/z0$c;->SUCCEEDED:Landroidx/work/z0$c;

    .line 38
    if-eq v3, v4, :cond_0

    .line 40
    sget-object v4, Landroidx/work/z0$c;->FAILED:Landroidx/work/z0$c;

    .line 42
    if-eq v3, v4, :cond_0

    .line 44
    invoke-interface {v0, v2}, Landroidx/work/impl/model/y;->k(Ljava/lang/String;)I

    .line 47
    :cond_0
    invoke-interface {p0, v2}, Landroidx/work/impl/model/b;->b(Ljava/lang/String;)Ljava/util/List;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method private static final l(Landroidx/work/impl/c1;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/c1;->o()Landroidx/work/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/work/impl/c1;->U()Landroidx/work/impl/WorkDatabase;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/work/impl/c1;->S()Ljava/util/List;

    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, v1, p0}, Landroidx/work/impl/y;->f(Landroidx/work/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 16
    return-void
.end method
