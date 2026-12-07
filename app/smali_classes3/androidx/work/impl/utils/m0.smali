.class public final Landroidx/work/impl/utils/m0;
.super Ljava/lang/Object;
.source "StatusRunnable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a5\u0010\u0008\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a+\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a/\u0010\u000f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0010\u001a/\u0010\u0015\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a;\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\u0008\u0000\u0010\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/work/impl/WorkDatabase;",
        "Landroidx/work/impl/utils/taskexecutor/b;",
        "executor",
        "",
        "",
        "ids",
        "Lcom/google/common/util/concurrent/t1;",
        "Landroidx/work/z0;",
        "a",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/List;)Lcom/google/common/util/concurrent/t1;",
        "Ljava/util/UUID;",
        "id",
        "c",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/UUID;)Lcom/google/common/util/concurrent/t1;",
        "tag",
        "b",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/t1;",
        "name",
        "d",
        "Landroidx/work/b1;",
        "querySpec",
        "e",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/b1;)Lcom/google/common/util/concurrent/t1;",
        "T",
        "Lkotlin/Function1;",
        "block",
        "f",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;",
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
    name = "StatusRunnable"
.end annotation


# direct methods
.method public static final a(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/List;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "ids"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/impl/utils/m0$a;

    .line 18
    invoke-direct {v0, p2}, Landroidx/work/impl/utils/m0$a;-><init>(Ljava/util/List;)V

    .line 21
    invoke-static {p0, p1, v0}, Landroidx/work/impl/utils/m0;->f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final b(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "tag"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/impl/utils/m0$b;

    .line 18
    invoke-direct {v0, p2}, Landroidx/work/impl/utils/m0$b;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-static {p0, p1, v0}, Landroidx/work/impl/utils/m0;->f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final c(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/UUID;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Ljava/util/UUID;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroidx/work/z0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "id"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/impl/utils/m0$c;

    .line 18
    invoke-direct {v0, p2}, Landroidx/work/impl/utils/m0$c;-><init>(Ljava/util/UUID;)V

    .line 21
    invoke-static {p0, p1, v0}, Landroidx/work/impl/utils/m0;->f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final d(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "name"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/impl/utils/m0$d;

    .line 18
    invoke-direct {v0, p2}, Landroidx/work/impl/utils/m0$d;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-static {p0, p1, v0}, Landroidx/work/impl/utils/m0;->f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final e(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/b1;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Landroidx/work/b1;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "Landroidx/work/z0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "executor"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "querySpec"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/work/impl/utils/m0$e;

    .line 18
    invoke-direct {v0, p2}, Landroidx/work/impl/utils/m0$e;-><init>(Landroidx/work/b1;)V

    .line 21
    invoke-static {p0, p1, v0}, Landroidx/work/impl/utils/m0;->f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method private static final f(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/work/impl/WorkDatabase;",
            "Landroidx/work/impl/utils/taskexecutor/b;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/work/impl/WorkDatabase;",
            "+TT;>;)",
            "Lcom/google/common/util/concurrent/t1<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "executor.serialTaskExecutor"

    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v0, Landroidx/work/impl/utils/m0$f;

    .line 12
    invoke-direct {v0, p2, p0}, Landroidx/work/impl/utils/m0$f;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/work/impl/WorkDatabase;)V

    .line 15
    const-string p0, "loadStatusFuture"

    .line 17
    invoke-static {p1, p0, v0}, Landroidx/work/a0;->f(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/google/common/util/concurrent/t1;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
