.class final synthetic Landroidx/paging/q3;
.super Ljava/lang/Object;
.source "PagingDataTransforms.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagingDataTransforms.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,156:1\n33#1,2:162\n35#1,3:169\n33#1,2:172\n35#1,3:179\n33#1,2:182\n35#1,3:189\n49#2:157\n51#2:161\n49#2:164\n51#2:168\n49#2:174\n51#2:178\n49#2:184\n51#2:188\n46#3:158\n51#3:160\n46#3:165\n51#3:167\n46#3:175\n51#3:177\n46#3:185\n51#3:187\n105#4:159\n105#4:166\n105#4:176\n105#4:186\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n46#1:162,2\n46#1:169,3\n58#1:172,2\n58#1:179,3\n64#1:182,2\n64#1:189,3\n34#1:157\n34#1:161\n46#1:164\n46#1:168\n58#1:174\n58#1:178\n64#1:184\n64#1:188\n34#1:158\n34#1:160\n46#1:165\n46#1:167\n58#1:175\n58#1:177\n64#1:185\n64#1:187\n34#1:159\n46#1:166\n58#1:176\n64#1:186\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001ai\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u000320\u0008\u0004\u0010\u0007\u001a*\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001aW\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\"\u0010\u0007\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007\u00a2\u0006\u0004\u0008\n\u0010\t\u001a]\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032(\u0010\u0007\u001a$\u0008\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00010\u000b0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\t\u001aM\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\"\u0010\u000e\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\t\u001am\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00028\u0001\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102.\u0010\u0013\u001a*\u0008\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0012H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a;\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0000H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a;\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0000H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u0018\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u001a"
    }
    d2 = {
        "",
        "T",
        "R",
        "Landroidx/paging/d3;",
        "Lkotlin/Function2;",
        "Landroidx/paging/b2;",
        "Lkotlin/coroutines/Continuation;",
        "transform",
        "l",
        "(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;",
        "k",
        "",
        "b",
        "",
        "predicate",
        "a",
        "Landroidx/paging/g5;",
        "terminalSeparatorType",
        "Lkotlin/Function3;",
        "generator",
        "i",
        "(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;",
        "item",
        "f",
        "(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;",
        "c",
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
        "SMAP\nPagingDataTransforms.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,156:1\n33#1,2:162\n35#1,3:169\n33#1,2:172\n35#1,3:179\n33#1,2:182\n35#1,3:189\n49#2:157\n51#2:161\n49#2:164\n51#2:168\n49#2:174\n51#2:178\n49#2:184\n51#2:188\n46#3:158\n51#3:160\n46#3:165\n51#3:167\n46#3:175\n51#3:177\n46#3:185\n51#3:187\n105#4:159\n105#4:166\n105#4:176\n105#4:186\n*S KotlinDebug\n*F\n+ 1 PagingDataTransforms.kt\nandroidx/paging/PagingDataTransforms__PagingDataTransformsKt\n*L\n46#1:162,2\n46#1:169,3\n58#1:172,2\n58#1:179,3\n64#1:182,2\n64#1:189,3\n34#1:157\n34#1:161\n46#1:164\n46#1:168\n58#1:174\n58#1:178\n64#1:184\n64#1:188\n34#1:158\n34#1:160\n46#1:165\n46#1:167\n58#1:175\n58#1:177\n64#1:185\n64#1:187\n34#1:159\n46#1:166\n58#1:176\n64#1:186\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 8
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "predicate"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroidx/paging/d3;

    .line 13
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Landroidx/paging/q3$a;

    .line 19
    invoke-direct {v2, v0, p1}, Landroidx/paging/q3$a;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 22
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v6, 0x8

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    return-object v1
.end method

.method public static final synthetic b(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 8
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "transform"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroidx/paging/d3;

    .line 13
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Landroidx/paging/q3$b;

    .line 19
    invoke-direct {v2, v0, p1}, Landroidx/paging/q3$b;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 22
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v6, 0x8

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    return-object v1
.end method

.method public static final c(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;
    .locals 2
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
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
            "Landroidx/paging/g5;",
            "TT;)",
            "Landroidx/paging/d3<",
            "TT;>;"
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
    const-string v0, "item"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/paging/q3$c;

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p2, v1}, Landroidx/paging/q3$c;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 22
    invoke-static {p0, p1, v0}, Landroidx/paging/q3;->i(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final d(Landroidx/paging/d3;Ljava/lang/Object;)Landroidx/paging/d3;
    .locals 2
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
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
            "TT;>;TT;)",
            "Landroidx/paging/d3<",
            "TT;>;"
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
    const-string v0, "item"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {p0, v0, p1, v1, v0}, Landroidx/paging/q3;->e(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;ILjava/lang/Object;)Landroidx/paging/d3;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static e(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;ILjava/lang/Object;)Landroidx/paging/d3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/paging/g5;->FULLY_COMPLETE:Landroidx/paging/g5;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/paging/q3;->c(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final f(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;
    .locals 2
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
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
            "Landroidx/paging/g5;",
            "TT;)",
            "Landroidx/paging/d3<",
            "TT;>;"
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
    const-string v0, "item"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/paging/q3$d;

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p2, v1}, Landroidx/paging/q3$d;-><init>(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V

    .line 22
    invoke-static {p0, p1, v0}, Landroidx/paging/q3;->i(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final g(Landroidx/paging/d3;Ljava/lang/Object;)Landroidx/paging/d3;
    .locals 2
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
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
            "TT;>;TT;)",
            "Landroidx/paging/d3<",
            "TT;>;"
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
    const-string v0, "item"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {p0, v0, p1, v1, v0}, Landroidx/paging/q3;->h(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;ILjava/lang/Object;)Landroidx/paging/d3;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static h(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;ILjava/lang/Object;)Landroidx/paging/d3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/paging/g5;->FULLY_COMPLETE:Landroidx/paging/g5;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/paging/q3;->f(Landroidx/paging/d3;Landroidx/paging/g5;Ljava/lang/Object;)Landroidx/paging/d3;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final synthetic i(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;
    .locals 8
    .annotation build Landroidx/annotation/j;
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
    const-string v0, "generator"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v1, Landroidx/paging/d3;

    .line 18
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0, p1, p2}, Landroidx/paging/z4;->c(Lkotlinx/coroutines/flow/i;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 33
    move-result-object v4

    .line 34
    const/16 v6, 0x8

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    return-object v1
.end method

.method public static synthetic j(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/paging/d3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p1, Landroidx/paging/g5;->FULLY_COMPLETE:Landroidx/paging/g5;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/paging/q3;->i(Landroidx/paging/d3;Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)Landroidx/paging/d3;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final synthetic k(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 8
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "transform"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroidx/paging/d3;

    .line 13
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Landroidx/paging/q3$e;

    .line 19
    invoke-direct {v2, v0, p1}, Landroidx/paging/q3$e;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 22
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v6, 0x8

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    return-object v1
.end method

.method public static final l(Landroidx/paging/d3;Lkotlin/jvm/functions/Function2;)Landroidx/paging/d3;
    .locals 8
    .param p0    # Landroidx/paging/d3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/d3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/paging/b2<",
            "TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/b2<",
            "TR;>;>;+",
            "Ljava/lang/Object;",
            ">;)",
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
    const-string v0, "transform"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Landroidx/paging/d3;

    .line 13
    invoke-virtual {p0}, Landroidx/paging/d3;->n()Lkotlinx/coroutines/flow/i;

    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Landroidx/paging/q3$f;

    .line 19
    invoke-direct {v2, v0, p1}, Landroidx/paging/q3$f;-><init>(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)V

    .line 22
    invoke-virtual {p0}, Landroidx/paging/d3;->p()Landroidx/paging/i5;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Landroidx/paging/d3;->o()Landroidx/paging/t0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v6, 0x8

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/paging/d3;-><init>(Lkotlinx/coroutines/flow/i;Landroidx/paging/i5;Landroidx/paging/t0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    return-object v1
.end method
