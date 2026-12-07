.class final synthetic Landroidx/paging/r3;
.super Ljava/lang/Object;
.source "PagingDataTransforms.jvm.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagingDataTransforms.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n+ 2 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,179:1\n33#2,2:180\n35#2,3:187\n33#2,2:190\n35#2,3:197\n33#2,2:200\n35#2,3:207\n49#3:182\n51#3:186\n49#3:192\n51#3:196\n49#3:202\n51#3:206\n46#4:183\n51#4:185\n46#4:193\n51#4:195\n46#4:203\n51#4:205\n105#5:184\n105#5:194\n105#5:204\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n37#1:180,2\n37#1:187,3\n51#1:190,2\n51#1:197,3\n65#1:200,2\n65#1:207,3\n37#1:182\n37#1:186\n51#1:192\n51#1:196\n65#1:202\n65#1:206\n37#1:183\n37#1:185\n51#1:193\n51#1:195\n65#1:203\n65#1:205\n37#1:184\n51#1:194\n65#1:204\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aO\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001aU\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\n0\u0006H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\t\u001aE\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000c0\u0006H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\t\u001ae\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\"\u0008\u0008\u0000\u0010\u0002*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0001*\u00028\u0000*\u0008\u0012\u0004\u0012\u00028\u00010\u00032\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u001e\u0010\u0012\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "",
        "T",
        "R",
        "Landroidx/paging/d3;",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Lkotlin/Function1;",
        "transform",
        "f",
        "(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Landroidx/paging/d3;",
        "",
        "b",
        "",
        "predicate",
        "a",
        "Landroidx/paging/g5;",
        "terminalSeparatorType",
        "Lkotlin/Function2;",
        "generator",
        "c",
        "(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;",
        "paging-common"
    }
    k = 0x5
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
    xs = "androidx/paging/PagingDataTransforms"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPagingDataTransforms.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n+ 2 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,179:1\n33#2,2:180\n35#2,3:187\n33#2,2:190\n35#2,3:197\n33#2,2:200\n35#2,3:207\n49#3:182\n51#3:186\n49#3:192\n51#3:196\n49#3:202\n51#3:206\n46#4:183\n51#4:185\n46#4:193\n51#4:195\n46#4:203\n51#4:205\n105#5:184\n105#5:194\n105#5:204\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.jvm.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransforms_jvmKt\n*L\n37#1:180,2\n37#1:187,3\n51#1:190,2\n51#1:197,3\n65#1:200,2\n65#1:207,3\n37#1:182\n37#1:186\n51#1:192\n51#1:196\n65#1:202\n65#1:206\n37#1:183\n37#1:185\n51#1:193\n51#1:195\n65#1:203\n65#1:205\n37#1:184\n51#1:194\n65#1:204\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Landroidx/paging/d3;
    .locals 8
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/paging/d3<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "filter"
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
    const-string v0, "predicate"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v1, Landroidx/paging/d3;

    .line 18
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 21
    move-result-object v0

    .line 22
    new-instance v2, Landroidx/paging/r3$a;

    .line 24
    invoke-direct {v2, v0, p1, p2}, Landroidx/paging/r3$a;-><init>(Lkotlinx/coroutines/flow/i;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)V

    .line 27
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 34
    move-result-object v4

    .line 35
    const/16 v6, 0x8

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    return-object v1
.end method

.method public static final b(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Landroidx/paging/d3;
    .locals 8
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TR;>;>;)",
            "Landroidx/paging/d3<",
            "TR;>;"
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
    const-string v0, "transform"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v1, Landroidx/paging/d3;

    .line 18
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 21
    move-result-object v0

    .line 22
    new-instance v2, Landroidx/paging/r3$c;

    .line 24
    invoke-direct {v2, v0, p1, p2}, Landroidx/paging/r3$c;-><init>(Lkotlinx/coroutines/flow/i;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)V

    .line 27
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 34
    move-result-object v4

    .line 35
    const/16 v6, 0x8

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    return-object v1
.end method

.method public static final c(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 2
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T::TR;>(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Landroidx/paging/g5;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TT;+TR;>;)",
            "Landroidx/paging/d3<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "terminalSeparatorType"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "executor"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "generator"

    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v0, Landroidx/paging/r3$e;

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, p2, p3, v1}, Landroidx/paging/r3$e;-><init>(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 27
    invoke-static {p0, p1, v0}, Landroidx/paging/q3;->i(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static final d(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 7
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T::TR;>(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TT;+TR;>;)",
            "Landroidx/paging/d3<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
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
    const-string v0, "generator"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v5, 0x1

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v1, p0

    .line 20
    move-object v3, p1

    .line 21
    move-object v4, p2

    .line 22
    invoke-static/range {v1 .. v6}, Landroidx/paging/r3;->e(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/paging/d3;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static e(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/paging/d3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Landroidx/paging/g5;->FULLY_COMPLETE:Landroidx/paging/g5;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/paging/r3;->c(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final f(Landroidx/paging/d3;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)Landroidx/paging/d3;
    .locals 8
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/j;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Ljava/util/concurrent/Executor;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;+TR;>;)",
            "Landroidx/paging/d3<",
            "TR;>;"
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
    const-string v0, "transform"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v1, Landroidx/paging/d3;

    .line 18
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 21
    move-result-object v0

    .line 22
    new-instance v2, Landroidx/paging/r3$f;

    .line 24
    invoke-direct {v2, v0, p1, p2}, Landroidx/paging/r3$f;-><init>(Lkotlinx/coroutines/flow/i;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)V

    .line 27
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 34
    move-result-object v4

    .line 35
    const/16 v6, 0x8

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 42
    return-object v1
.end method
