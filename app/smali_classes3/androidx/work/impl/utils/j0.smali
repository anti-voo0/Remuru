.class public final Landroidx/work/impl/utils/j0;
.super Ljava/lang/Object;
.source "PruneWorkRunnable.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/work/impl/WorkDatabase;",
        "Landroidx/work/c;",
        "configuration",
        "Landroidx/work/impl/utils/taskexecutor/b;",
        "executor",
        "Landroidx/work/j0;",
        "a",
        "(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;)Landroidx/work/j0;",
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


# direct methods
.method public static final a(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;)Landroidx/work/j0;
    .locals 1
    .param p0    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/work/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/work/impl/utils/taskexecutor/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "configuration"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "executor"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p2}, Landroidx/work/impl/utils/taskexecutor/b;->d()Landroidx/work/impl/utils/taskexecutor/a;

    .line 23
    move-result-object p2

    .line 24
    const-string v0, "executor.serialTaskExecutor"

    .line 26
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    new-instance v0, Landroidx/work/impl/utils/j0$a;

    .line 31
    invoke-direct {v0, p0}, Landroidx/work/impl/utils/j0$a;-><init>(Landroidx/work/impl/WorkDatabase;)V

    .line 34
    const-string p0, "PruneWork"

    .line 36
    invoke-static {p1, p0, p2, v0}, Landroidx/work/n0;->e(Landroidx/work/w0;Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)Landroidx/work/j0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method
