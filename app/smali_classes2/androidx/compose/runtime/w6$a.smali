.class public final Landroidx/compose/runtime/w6$a;
.super Ljava/lang/Object;
.source "Recomposer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/w6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1853:1\n1374#2:1854\n1460#2,5:1855\n1869#2,2:1860\n1869#2,2:1872\n1869#2,2:1874\n1617#2,9:1876\n1869#2:1885\n1870#2:1887\n1626#2:1888\n1617#2,9:1889\n1869#2:1898\n1870#2:1900\n1626#2:1901\n1617#2,9:1902\n1869#2:1911\n1870#2:1913\n1626#2:1914\n35#3,5:1862\n35#3,5:1867\n1#4:1886\n1#4:1899\n1#4:1912\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n*L\n1709#1:1854\n1709#1:1855,5\n1717#1:1860,2\n1723#1:1872,2\n1729#1:1874,2\n1745#1:1876,9\n1745#1:1885\n1745#1:1887\n1745#1:1888\n1749#1:1889,9\n1749#1:1898\n1749#1:1900\n1749#1:1901\n1752#1:1902,9\n1752#1:1911\n1752#1:1913\n1752#1:1914\n1720#1:1862,5\n1721#1:1867,5\n1745#1:1886\n1749#1:1899\n1752#1:1912\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0087\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0008\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u0018H\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u0018H\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u0003R\u001d\u0010$\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020!0 0\u001f8F\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#R$\u0010\'\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0008\u0012\u00060\u0004R\u00020\u00050&0%8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R$\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u000b0)j\u0008\u0012\u0004\u0012\u00020\u000b`*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "Landroidx/compose/runtime/w6$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/w6$d;",
        "Landroidx/compose/runtime/w6;",
        "info",
        "",
        "c",
        "(Landroidx/compose/runtime/w6$d;)V",
        "j",
        "",
        "value",
        "l",
        "(Z)V",
        "k",
        "()Ljava/lang/Object;",
        "token",
        "i",
        "(Ljava/lang/Object;)V",
        "",
        "key",
        "h",
        "(I)V",
        "",
        "Landroidx/compose/runtime/z6;",
        "e",
        "()Ljava/util/List;",
        "Landroidx/compose/runtime/a7;",
        "f",
        "d",
        "Lkotlinx/coroutines/flow/x0;",
        "",
        "Landroidx/compose/runtime/b7;",
        "g",
        "()Lkotlinx/coroutines/flow/x0;",
        "runningRecomposers",
        "Lkotlinx/coroutines/flow/i0;",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;",
        "_runningRecomposers",
        "Lkotlinx/coroutines/flow/i0;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "Landroidx/compose/runtime/internal/AtomicReference;",
        "_hotReloadEnabled",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1853:1\n1374#2:1854\n1460#2,5:1855\n1869#2,2:1860\n1869#2,2:1872\n1869#2,2:1874\n1617#2,9:1876\n1869#2:1885\n1870#2:1887\n1626#2:1888\n1617#2,9:1889\n1869#2:1898\n1870#2:1900\n1626#2:1901\n1617#2,9:1902\n1869#2:1911\n1870#2:1913\n1626#2:1914\n35#3,5:1862\n35#3,5:1867\n1#4:1886\n1#4:1899\n1#4:1912\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n*L\n1709#1:1854\n1709#1:1855,5\n1717#1:1860,2\n1723#1:1872,2\n1729#1:1874,2\n1745#1:1876,9\n1745#1:1885\n1745#1:1887\n1745#1:1888\n1749#1:1889,9\n1749#1:1898\n1749#1:1900\n1749#1:1901\n1752#1:1902,9\n1752#1:1911\n1752#1:1913\n1752#1:1914\n1720#1:1862,5\n1721#1:1867,5\n1745#1:1886\n1749#1:1899\n1752#1:1912\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a(Landroidx/compose/runtime/w6$a;Landroidx/compose/runtime/w6$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/runtime/w6$a;->c(Landroidx/compose/runtime/w6$d;)V

    .line 4
    return-void
.end method

.method public static final synthetic b(Landroidx/compose/runtime/w6$a;Landroidx/compose/runtime/w6$d;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/runtime/w6$a;->j(Landroidx/compose/runtime/w6$d;)V

    .line 4
    return-void
.end method

.method private final c(Landroidx/compose/runtime/w6$d;)V
    .locals 3

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 11
    invoke-interface {v0, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->add(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 14
    move-result-object v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, v0, v1}, Lkotlinx/coroutines/flow/i0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    :cond_1
    return-void
.end method

.method private final j(Landroidx/compose/runtime/w6$d;)V
    .locals 3

    .prologue
    .line 1
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 11
    invoke-interface {v0, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;->remove(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;

    .line 14
    move-result-object v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, v0, v1}, Lkotlinx/coroutines/flow/i0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    :cond_1
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Iterable;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/compose/runtime/w6$d;

    .line 32
    iget-object v2, v2, Landroidx/compose/runtime/w6$d;->b:Landroidx/compose/runtime/w6;

    .line 34
    invoke-static {v2}, Landroidx/compose/runtime/w6;->k0(Landroidx/compose/runtime/w6;)Landroidx/compose/runtime/w6$c;

    .line 37
    move-result-object v2

    .line 38
    if-eqz v2, :cond_0

    .line 40
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return-void
.end method

.method public final e()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/z6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Iterable;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/compose/runtime/w6$d;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/runtime/w6$d;->f()Landroidx/compose/runtime/a7;

    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_1

    .line 38
    check-cast v2, Landroidx/compose/runtime/z6;

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v2, 0x0

    .line 42
    :goto_1
    if-eqz v2, :cond_0

    .line 44
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-object v1
.end method

.method public final f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/a7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Iterable;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/compose/runtime/w6$d;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/runtime/w6$d;->f()Landroidx/compose/runtime/a7;

    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_0

    .line 38
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-object v1
.end method

.method public final g()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/b7;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h(I)V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->Z()Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 10
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/compose/runtime/w6$d;

    .line 36
    invoke-virtual {v1}, Landroidx/compose/runtime/w6$d;->f()Landroidx/compose/runtime/a7;

    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_0

    .line 42
    check-cast v2, Landroidx/compose/runtime/w6$c;

    .line 44
    invoke-virtual {v2}, Landroidx/compose/runtime/w6$c;->b()Z

    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/runtime/w6$d;->i()Landroidx/compose/runtime/w6$c;

    .line 54
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/w6$d;->h(I)V

    .line 57
    invoke-virtual {v1}, Landroidx/compose/runtime/w6$d;->j()V

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    return-void
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->Z()Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 10
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v0

    .line 24
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/compose/runtime/w6$d;

    .line 36
    invoke-virtual {v1}, Landroidx/compose/runtime/w6$d;->i()Landroidx/compose/runtime/w6$c;

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.runtime.Recomposer.HotReloadable>"

    .line 42
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    check-cast p1, Ljava/util/List;

    .line 47
    move-object v0, p1

    .line 48
    check-cast v0, Ljava/util/Collection;

    .line 50
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 53
    move-result v1

    .line 54
    const/4 v2, 0x0

    .line 55
    move v3, v2

    .line 56
    :goto_1
    if-ge v3, v1, :cond_1

    .line 58
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Landroidx/compose/runtime/w6$b;

    .line 64
    invoke-virtual {v4}, Landroidx/compose/runtime/w6$b;->c()V

    .line 67
    add-int/lit8 v3, v3, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 73
    move-result v0

    .line 74
    :goto_2
    if-ge v2, v0, :cond_2

    .line 76
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Landroidx/compose/runtime/w6$b;

    .line 82
    invoke-virtual {v1}, Landroidx/compose/runtime/w6$b;->b()V

    .line 85
    add-int/lit8 v2, v2, 0x1

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 91
    move-result-object p1

    .line 92
    invoke-interface {p1}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Ljava/lang/Iterable;

    .line 98
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    move-result-object p1

    .line 102
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_3

    .line 108
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Landroidx/compose/runtime/w6$d;

    .line 114
    invoke-virtual {v0}, Landroidx/compose/runtime/w6$d;->j()V

    .line 117
    goto :goto_3

    .line 118
    :cond_3
    return-void
.end method

.method public final k()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->Z()Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 10
    invoke-static {}, Landroidx/compose/runtime/w6;->a0()Lkotlinx/coroutines/flow/i0;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/compose/runtime/w6$d;

    .line 41
    invoke-virtual {v2}, Landroidx/compose/runtime/w6$d;->k()Ljava/util/List;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-object v1
.end method

.method public final l(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/w6;->Z()Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 12
    return-void
.end method
