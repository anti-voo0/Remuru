.class public final Landroidx/compose/runtime/y2;
.super Ljava/lang/Object;
.source "HotReloader.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHotReloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1617#2,9:146\n1869#2:155\n1870#2:157\n1626#2:158\n1563#2:159\n1634#2,3:160\n1#3:156\n*S KotlinDebug\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n*L\n123#1:146,9\n123#1:155\n123#1:157\n123#1:158\n139#1:159\n139#1:160,3\n123#1:156\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0003\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a\u000f\u0010\t\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a%\u0010\u0010\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0008\u0012\u00060\rj\u0002`\u000e\u0012\u0004\u0012\u00020\u000f0\u000c0\u000bH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u000c0\u000bH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0011\u001a\u000f\u0010\u0014\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\n\u00a8\u0006\u0015"
    }
    d2 = {
        "",
        "context",
        "",
        "f",
        "(Ljava/lang/Object;)V",
        "",
        "key",
        "e",
        "(I)V",
        "c",
        "()V",
        "",
        "Lkotlin/Pair;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "",
        "b",
        "()Ljava/util/List;",
        "",
        "d",
        "a",
        "runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nHotReloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1617#2,9:146\n1869#2:155\n1870#2:157\n1626#2:158\n1563#2:159\n1634#2,3:160\n1#3:156\n*S KotlinDebug\n*F\n+ 1 HotReloader.kt\nandroidx/compose/runtime/HotReloaderKt\n*L\n123#1:146,9\n123#1:155\n123#1:157\n123#1:158\n139#1:159\n139#1:160,3\n123#1:156\n*E\n"
    }
.end annotation


# direct methods
.method public static final a()V
    .locals 1
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x2;->a:Landroidx/compose/runtime/x2$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/x2$a;->a()V

    .line 6
    return-void
.end method

.method public static final b()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Exception;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "currentCompositionErrors only reports errors that extend from Exception. This method is unsupported outside of Compose runtime tests. Internally, getCurrentCompositionErrors should be used instead."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/y2;->d()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_3

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lkotlin/Pair;

    .line 26
    invoke-virtual {v2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/lang/Throwable;

    .line 32
    invoke-virtual {v2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Boolean;

    .line 38
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    instance-of v4, v3, Ljava/lang/Exception;

    .line 43
    const/4 v5, 0x0

    .line 44
    if-eqz v4, :cond_1

    .line 46
    check-cast v3, Ljava/lang/Exception;

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v3, v5

    .line 50
    :goto_1
    if-nez v3, :cond_2

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    new-instance v5, Lkotlin/Pair;

    .line 55
    invoke-direct {v5, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    :goto_2
    if-eqz v5, :cond_0

    .line 60
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    return-object v1
.end method

.method public static final c()V
    .locals 2
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/w6$a;->l(Z)V

    .line 7
    return-void
.end method

.method public static final d()Ljava/util/List;
    .locals 7
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Throwable;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x2;->a:Landroidx/compose/runtime/x2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/w6$a;->f()Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    const/16 v2, 0xa

    .line 16
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 19
    move-result v2

    .line 20
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    check-cast v0, Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_0
    if-ge v3, v2, :cond_0

    .line 32
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v4

    .line 36
    add-int/lit8 v3, v3, 0x1

    .line 38
    check-cast v4, Landroidx/compose/runtime/a7;

    .line 40
    invoke-interface {v4}, Landroidx/compose/runtime/a7;->getCause()Ljava/lang/Throwable;

    .line 43
    move-result-object v5

    .line 44
    invoke-interface {v4}, Landroidx/compose/runtime/a7;->b()Z

    .line 47
    move-result v4

    .line 48
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    move-result-object v4

    .line 52
    new-instance v6, Lkotlin/Pair;

    .line 54
    invoke-direct {v6, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    return-object v1
.end method

.method public static final e(I)V
    .locals 1
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x2;->a:Landroidx/compose/runtime/x2$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/x2$a;->d(I)V

    .line 6
    return-void
.end method

.method public static final f(Ljava/lang/Object;)V
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/x2;->a:Landroidx/compose/runtime/x2$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/x2$a;->g(Ljava/lang/Object;)V

    .line 6
    return-void
.end method
