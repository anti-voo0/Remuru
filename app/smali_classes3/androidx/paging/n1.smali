.class public final Landroidx/paging/n1;
.super Ljava/lang/Object;
.source "LivePagedList.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001ao\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000c0\u000b\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001ao\u0010\u0011\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000c0\u000b\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u007f\u0010\u0019\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000c0\u000b\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00140\u00132\u0006\u0010\u0005\u001a\u00020\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u007f\u0010\u001b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000c0\u000b\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "",
        "Key",
        "Value",
        "Landroidx/paging/d0$c;",
        "Landroidx/paging/r2$e;",
        "config",
        "initialLoadKey",
        "Landroidx/paging/r2$a;",
        "boundaryCallback",
        "Ljava/util/concurrent/Executor;",
        "fetchExecutor",
        "Landroidx/lifecycle/v0;",
        "Landroidx/paging/r2;",
        "b",
        "(Landroidx/paging/d0$c;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;",
        "",
        "pageSize",
        "a",
        "(Landroidx/paging/d0$c;ILjava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;",
        "Lkotlin/Function0;",
        "Landroidx/paging/w3;",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Lkotlinx/coroutines/m0;",
        "fetchDispatcher",
        "d",
        "(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;",
        "c",
        "(Lkotlin/jvm/functions/Function0;ILjava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;",
        "paging-runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/paging/d0$c;ILjava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;
    .locals 8
    .param p0    # Landroidx/paging/d0$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Key:",
            "Ljava/lang/Object;",
            "Value:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d0$c<",
            "TKey;TValue;>;ITKey;",
            "Landroidx/paging/r2$a<",
            "TValue;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Landroidx/paging/r2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Pager(\n            PagingConfig(pageSize),\n            initialLoadKey,\n            this.asPagingSourceFactory(fetchExecutor.asCoroutineDispatcher())\n        ).liveData"
            imports = {
                "androidx.paging.Pager",
                "androidx.paging.PagingConfig",
                "androidx.paging.liveData",
                "kotlinx.coroutines.asCoroutineDispatcher"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "fetchExecutor"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/paging/m1;

    .line 13
    const/16 v6, 0x1e

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    move v1, p1

    .line 21
    invoke-static/range {v1 .. v7}, Landroidx/paging/y2;->b(IIZIIILjava/lang/Object;)Landroidx/paging/r2$e;

    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p0, p1}, Landroidx/paging/m1;-><init>(Landroidx/paging/d0$c;Landroidx/paging/r2$e;)V

    .line 28
    invoke-virtual {v0, p2}, Landroidx/paging/m1;->h(Ljava/lang/Object;)Landroidx/paging/m1;

    .line 31
    invoke-virtual {v0, p3}, Landroidx/paging/m1;->e(Landroidx/paging/r2$a;)Landroidx/paging/m1;

    .line 34
    invoke-virtual {v0, p4}, Landroidx/paging/m1;->g(Ljava/util/concurrent/Executor;)Landroidx/paging/m1;

    .line 37
    invoke-virtual {v0}, Landroidx/paging/m1;->a()Landroidx/lifecycle/v0;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static final b(Landroidx/paging/d0$c;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;
    .locals 1
    .param p0    # Landroidx/paging/d0$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/r2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Key:",
            "Ljava/lang/Object;",
            "Value:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d0$c<",
            "TKey;TValue;>;",
            "Landroidx/paging/r2$e;",
            "TKey;",
            "Landroidx/paging/r2$a<",
            "TValue;>;",
            "Ljava/util/concurrent/Executor;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Landroidx/paging/r2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Pager(\n            PagingConfig(\n                config.pageSize,\n                config.prefetchDistance,\n                config.enablePlaceholders,\n                config.initialLoadSizeHint,\n                config.maxSize\n            ),\n            initialLoadKey,\n            this.asPagingSourceFactory(fetchExecutor.asCoroutineDispatcher())\n        ).liveData"
            imports = {
                "androidx.paging.Pager",
                "androidx.paging.PagingConfig",
                "androidx.paging.liveData",
                "kotlinx.coroutines.asCoroutineDispatcher"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "config"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "fetchExecutor"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/paging/m1;

    .line 18
    invoke-direct {v0, p0, p1}, Landroidx/paging/m1;-><init>(Landroidx/paging/d0$c;Landroidx/paging/r2$e;)V

    .line 21
    invoke-virtual {v0, p2}, Landroidx/paging/m1;->h(Ljava/lang/Object;)Landroidx/paging/m1;

    .line 24
    invoke-virtual {v0, p3}, Landroidx/paging/m1;->e(Landroidx/paging/r2$a;)Landroidx/paging/m1;

    .line 27
    invoke-virtual {v0, p4}, Landroidx/paging/m1;->g(Ljava/util/concurrent/Executor;)Landroidx/paging/m1;

    .line 30
    invoke-virtual {v0}, Landroidx/paging/m1;->a()Landroidx/lifecycle/v0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final c(Lkotlin/jvm/functions/Function0;ILjava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;
    .locals 9
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Key:",
            "Ljava/lang/Object;",
            "Value:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;>;ITKey;",
            "Landroidx/paging/r2$a<",
            "TValue;>;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m0;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Landroidx/paging/r2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Pager(\n            PagingConfig(pageSize),\n            initialLoadKey,\n            this\n        ).liveData"
            imports = {
                "androidx.paging.Pager",
                "androidx.paging.PagingConfig",
                "androidx.paging.liveData"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "coroutineScope"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "fetchDispatcher"

    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v1, Landroidx/paging/l1;

    .line 18
    new-instance v0, Landroidx/paging/r2$e$a;

    .line 20
    invoke-direct {v0}, Landroidx/paging/r2$e$a;-><init>()V

    .line 23
    invoke-virtual {v0, p1}, Landroidx/paging/r2$e$a;->e(I)Landroidx/paging/r2$e$a;

    .line 26
    invoke-virtual {v0}, Landroidx/paging/r2$e$a;->a()Landroidx/paging/r2$e;

    .line 29
    move-result-object v4

    .line 30
    invoke-static {}, Landroidx/arch/core/executor/c;->i()Ljava/util/concurrent/Executor;

    .line 33
    move-result-object p1

    .line 34
    const-string v0, "getMainThreadExecutor(...)"

    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-static {p1}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 42
    move-result-object v7

    .line 43
    move-object v6, p0

    .line 44
    move-object v3, p2

    .line 45
    move-object v5, p3

    .line 46
    move-object v2, p4

    .line 47
    move-object v8, p5

    .line 48
    invoke-direct/range {v1 .. v8}, Landroidx/paging/l1;-><init>(Lkotlinx/coroutines/r0;Ljava/lang/Object;Landroidx/paging/r2$e;Landroidx/paging/r2$a;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;)V

    .line 51
    return-object v1
.end method

.method public static final d(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;
    .locals 9
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/r2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Key:",
            "Ljava/lang/Object;",
            "Value:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/paging/w3<",
            "TKey;TValue;>;>;",
            "Landroidx/paging/r2$e;",
            "TKey;",
            "Landroidx/paging/r2$a<",
            "TValue;>;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m0;",
            ")",
            "Landroidx/lifecycle/v0<",
            "Landroidx/paging/r2<",
            "TValue;>;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "PagedList is deprecated and has been replaced by PagingData"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Pager(\n            PagingConfig(\n                config.pageSize,\n                config.prefetchDistance,\n                config.enablePlaceholders,\n                config.initialLoadSizeHint,\n                config.maxSize\n            ),\n            initialLoadKey,\n            this\n        ).liveData"
            imports = {
                "androidx.paging.Pager",
                "androidx.paging.PagingConfig",
                "androidx.paging.liveData"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "config"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "coroutineScope"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "fetchDispatcher"

    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v1, Landroidx/paging/l1;

    .line 23
    invoke-static {}, Landroidx/arch/core/executor/c;->i()Ljava/util/concurrent/Executor;

    .line 26
    move-result-object v0

    .line 27
    const-string v2, "getMainThreadExecutor(...)"

    .line 29
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    invoke-static {v0}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 35
    move-result-object v7

    .line 36
    move-object v6, p0

    .line 37
    move-object v4, p1

    .line 38
    move-object v3, p2

    .line 39
    move-object v5, p3

    .line 40
    move-object v2, p4

    .line 41
    move-object v8, p5

    .line 42
    invoke-direct/range {v1 .. v8}, Landroidx/paging/l1;-><init>(Lkotlinx/coroutines/r0;Ljava/lang/Object;Landroidx/paging/r2$e;Landroidx/paging/r2$a;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;)V

    .line 45
    return-object v1
.end method

.method public static synthetic e(Landroidx/paging/d0$c;ILjava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;ILjava/lang/Object;)Landroidx/lifecycle/v0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 9
    if-eqz p6, :cond_1

    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 14
    if-eqz p5, :cond_2

    .line 16
    invoke-static {}, Landroidx/arch/core/executor/c;->g()Ljava/util/concurrent/Executor;

    .line 19
    move-result-object p4

    .line 20
    const-string p5, "getIOThreadExecutor(...)"

    .line 22
    invoke-static {p4, p5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    :cond_2
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/paging/n1;->a(Landroidx/paging/d0$c;ILjava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static synthetic f(Landroidx/paging/d0$c;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;ILjava/lang/Object;)Landroidx/lifecycle/v0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 9
    if-eqz p6, :cond_1

    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 14
    if-eqz p5, :cond_2

    .line 16
    invoke-static {}, Landroidx/arch/core/executor/c;->g()Ljava/util/concurrent/Executor;

    .line 19
    move-result-object p4

    .line 20
    const-string p5, "getIOThreadExecutor(...)"

    .line 22
    invoke-static {p4, p5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    :cond_2
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/paging/n1;->b(Landroidx/paging/d0$c;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function0;ILjava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;ILjava/lang/Object;)Landroidx/lifecycle/v0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p7, p6, 0x8

    .line 14
    if-eqz p7, :cond_2

    .line 16
    sget-object p4, Lkotlinx/coroutines/d2;->a:Lkotlinx/coroutines/d2;

    .line 18
    :cond_2
    and-int/lit8 p6, p6, 0x10

    .line 20
    if-eqz p6, :cond_3

    .line 22
    invoke-static {}, Landroidx/arch/core/executor/c;->g()Ljava/util/concurrent/Executor;

    .line 25
    move-result-object p5

    .line 26
    const-string p6, "getIOThreadExecutor(...)"

    .line 28
    invoke-static {p5, p6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-static {p5}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 34
    move-result-object p5

    .line 35
    :cond_3
    invoke-static/range {p0 .. p5}, Landroidx/paging/n1;->c(Lkotlin/jvm/functions/Function0;ILjava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;ILjava/lang/Object;)Landroidx/lifecycle/v0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p7, :cond_0

    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x4

    .line 9
    if-eqz p7, :cond_1

    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p7, p6, 0x8

    .line 14
    if-eqz p7, :cond_2

    .line 16
    sget-object p4, Lkotlinx/coroutines/d2;->a:Lkotlinx/coroutines/d2;

    .line 18
    :cond_2
    and-int/lit8 p6, p6, 0x10

    .line 20
    if-eqz p6, :cond_3

    .line 22
    invoke-static {}, Landroidx/arch/core/executor/c;->g()Ljava/util/concurrent/Executor;

    .line 25
    move-result-object p5

    .line 26
    const-string p6, "getIOThreadExecutor(...)"

    .line 28
    invoke-static {p5, p6}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-static {p5}, Lkotlinx/coroutines/z1;->c(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;

    .line 34
    move-result-object p5

    .line 35
    :cond_3
    invoke-static/range {p0 .. p5}, Landroidx/paging/n1;->d(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
