.class public final Ln0/e;
.super Ljava/lang/Object;
.source "SnapshotObserver.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1941#2:243\n1941#2:265\n33#3:244\n33#3:266\n35#4,5:245\n35#4,5:250\n35#4,5:255\n35#4,5:260\n1#5:267\n*S KotlinDebug\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n147#1:243\n149#1:265\n147#1:244\n149#1:266\n192#1:245,5\n223#1:250,5\n231#1:255,5\n239#1:260,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u00b2\u0001\u0010\u0014\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0007*\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0016\u0008\u0008\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0016\u0008\u0008\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000e2T\u0008\u0004\u0010\u0013\u001aN\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\u000c\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u00a2\u0006\u000c\u0008\u0011\u0012\u0008\u0008\u0012\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00028\u00000\u0010H\u0081\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001aq\u0010\u001a\u001a\u001c\u0012\u0004\u0012\u00020\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00190\u0017*\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u000c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aI\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001aA\u0010\"\u001a\u00020\u000b*\u0008\u0012\u0004\u0012\u00020\u00010\u00162\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u00062\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0019H\u0001\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008%\u0010&\u001a\'\u0010*\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00062\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\'H\u0000\u00a2\u0006\u0004\u0008*\u0010+\"$\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00168\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010,\u0012\u0004\u0008-\u0010.\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/runtime/snapshots/m$a;",
        "Ln0/b;",
        "snapshotObserver",
        "Landroidx/compose/runtime/snapshots/h;",
        "l",
        "(Landroidx/compose/runtime/snapshots/m$a;Ln0/b;)Landroidx/compose/runtime/snapshots/h;",
        "Landroidx/compose/runtime/snapshots/m;",
        "R",
        "parent",
        "Lkotlin/Function1;",
        "",
        "",
        "readObserver",
        "writeObserver",
        "",
        "readonly",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "block",
        "d",
        "(Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/m;",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;",
        "Lkotlin/Pair;",
        "Ln0/a;",
        "",
        "i",
        "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;",
        "a",
        "b",
        "j",
        "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;",
        "result",
        "observerMap",
        "e",
        "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Ljava/util/Map;)V",
        "snapshot",
        "g",
        "(Landroidx/compose/runtime/snapshots/m;)V",
        "Landroidx/collection/j3;",
        "Landroidx/compose/runtime/snapshots/c1;",
        "changes",
        "f",
        "(Landroidx/compose/runtime/snapshots/m;Landroidx/collection/j3;)V",
        "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;",
        "h",
        "()V",
        "observers",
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
        "SMAP\nSnapshotObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1941#2:243\n1941#2:265\n33#3:244\n33#3:266\n35#4,5:245\n35#4,5:250\n35#4,5:255\n35#4,5:260\n1#5:267\n*S KotlinDebug\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n147#1:243\n149#1:265\n147#1:244\n149#1:266\n192#1:245,5\n223#1:250,5\n231#1:255,5\n239#1:260,5\n*E\n"
    }
.end annotation


# static fields
.field private static a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "+",
            "Ln0/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic a(Ln0/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ln0/e;->m(Ln0/b;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Ln0/e;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/m;
    .locals 2
    .param p0    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Landroidx/compose/runtime/snapshots/m;",
            ">(",
            "Landroidx/compose/runtime/snapshots/m;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;-",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;+TR;>;)TR;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0, p0, p3, p1, p2}, Ln0/e;->i(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Ln0/a;

    .line 15
    invoke-virtual {p2}, Ln0/a;->a()Lkotlin/jvm/functions/Function1;

    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p2}, Ln0/a;->b()Lkotlin/jvm/functions/Function1;

    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ljava/util/Map;

    .line 29
    move-object v1, p3

    .line 30
    move-object p3, p1

    .line 31
    move-object p1, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p3, 0x0

    .line 34
    :goto_0
    invoke-interface {p4, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Landroidx/compose/runtime/snapshots/m;

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-static {v0, p0, p1, p3}, Ln0/e;->e(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Ljava/util/Map;)V

    .line 45
    :cond_1
    return-object p1
.end method

.method public static final e(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Ljava/util/Map;)V
    .locals 2
    .param p0    # Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "+",
            "Ln0/b;",
            ">;",
            "Landroidx/compose/runtime/snapshots/m;",
            "Landroidx/compose/runtime/snapshots/m;",
            "Ljava/util/Map<",
            "Ln0/b;",
            "Ln0/a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    :goto_0
    if-ge p2, p1, :cond_1

    .line 8
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ln0/b;

    .line 14
    if-eqz p3, :cond_0

    .line 16
    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ln0/a;

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    add-int/lit8 p2, p2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method public static final f(Landroidx/compose/runtime/snapshots/m;Landroidx/collection/j3;)V
    .locals 2
    .param p0    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/collection/j3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/snapshots/m;",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/snapshots/c1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 3
    if-eqz p0, :cond_2

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    sget-object p1, Lkotlin/collections/EmptySet;->a:Lkotlin/collections/EmptySet;

    .line 17
    :goto_0
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x0

    .line 22
    :goto_1
    if-ge v0, p1, :cond_2

    .line 24
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ln0/b;

    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    :goto_2
    return-void
.end method

.method public static final g(Landroidx/compose/runtime/snapshots/m;)V
    .locals 3
    .param p0    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object p0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 12
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ln0/b;

    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method private static synthetic h()V
    .locals 0
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final i(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;Landroidx/compose/runtime/snapshots/m;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;
    .locals 1
    .param p0    # Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/snapshots/m;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g<",
            "+",
            "Ln0/b;",
            ">;",
            "Landroidx/compose/runtime/snapshots/m;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "Lkotlin/Pair<",
            "Ln0/a;",
            "Ljava/util/Map<",
            "Ln0/b;",
            "Ln0/a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x0

    .line 6
    :goto_0
    if-ge p2, p1, :cond_0

    .line 8
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ln0/b;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    add-int/lit8 p2, p2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ln0/a;

    .line 22
    invoke-direct {p0, p3, p4}, Ln0/a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 25
    new-instance p1, Lkotlin/Pair;

    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p1, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    return-object p1
.end method

.method private static final j(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    new-instance v0, Ln0/c;

    .line 7
    invoke-direct {v0, p0, p1}, Ln0/c;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 10
    return-object v0

    .line 11
    :cond_0
    if-nez p0, :cond_1

    .line 13
    return-object p1

    .line 14
    :cond_1
    return-object p0
.end method

.method private static final k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method public static final l(Landroidx/compose/runtime/snapshots/m$a;Ln0/b;)Landroidx/compose/runtime/snapshots/h;
    .locals 1
    .param p0    # Landroidx/compose/runtime/snapshots/m$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ln0/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    sget-object v0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-static {}, Lg0/o;->b()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 13
    move-result-object v0

    .line 14
    :cond_0
    invoke-interface {v0, p1}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;->add(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 20
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    monitor-exit p0

    .line 23
    new-instance p0, Ln0/d;

    .line 25
    invoke-direct {p0, p1}, Ln0/d;-><init>(Ln0/b;)V

    .line 28
    return-object p0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-exit p0

    .line 31
    throw p1
.end method

.method private static final m(Ln0/b;)V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->O()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    sget-object v1, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-interface {v1, p0}, Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;->remove(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    move-object p0, v2

    .line 19
    :goto_0
    if-eqz p0, :cond_1

    .line 21
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 27
    move-object v2, p0

    .line 28
    :cond_1
    sput-object v2, Ln0/e;->a:Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;

    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit v0

    .line 35
    throw p0
.end method
