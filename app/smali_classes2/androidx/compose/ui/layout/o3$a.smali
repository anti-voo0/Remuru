.class public final Landroidx/compose/ui/layout/o3$a;
.super Ljava/lang/Object;
.source "SubcomposeLayout.kt"

# interfaces
.implements Ljava/util/Collection;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/layout/o3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Collection<",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedScatterSet\n+ 4 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1577:1\n1869#2,2:1578\n938#3,2:1580\n941#3,4:1596\n945#3:1606\n1009#3,3:1607\n1013#3,4:1624\n1017#3:1634\n269#4,7:1582\n280#4,3:1590\n283#4,2:1594\n286#4,6:1600\n269#4,7:1610\n280#4,3:1618\n283#4,2:1622\n286#4,6:1628\n301#4,7:1635\n308#4,4:1643\n301#4,7:1647\n308#4,4:1655\n1399#5:1589\n1270#5:1593\n1399#5:1617\n1270#5:1621\n1123#6:1642\n1123#6:1654\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n*L\n410#1:1578,2\n445#1:1580,2\n445#1:1596,4\n445#1:1606\n461#1:1607,3\n461#1:1624,4\n461#1:1634\n445#1:1582,7\n445#1:1590,3\n445#1:1594,2\n445#1:1600,6\n461#1:1610,7\n461#1:1618,3\n461#1:1622,2\n461#1:1628,6\n482#1:1635,7\n482#1:1643,4\n493#1:1647,7\n493#1:1655,4\n445#1:1589\n445#1:1593\n461#1:1617\n461#1:1621\n482#1:1642\n493#1:1654\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010)\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0010\u0008\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001b\u0008\u0000\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\u000e\u001a\u00020\u00072\u0008\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00072\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u000cJ#\u0010\u001a\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00070\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u000cJ#\u0010\u001d\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00070\u0018\u00a2\u0006\u0004\u0008\u001d\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J#\u0010&\u001a\u00020\u001e2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u001e0\u0018\u00a2\u0006\u0004\u0008&\u0010\'J&\u0010(\u001a\u00020\u001e2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u001e0\u0018H\u0086\u0008\u00a2\u0006\u0004\u0008(\u0010\'R(\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u0012\u0004\u0008-\u0010 \u001a\u0004\u0008+\u0010,R\u0014\u00100\u001a\u00020!8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/\u00a8\u00061"
    }
    d2 = {
        "Landroidx/compose/ui/layout/o3$a;",
        "",
        "",
        "Landroidx/collection/p2;",
        "set",
        "<init>",
        "(Landroidx/collection/p2;)V",
        "",
        "isEmpty",
        "()Z",
        "elements",
        "containsAll",
        "(Ljava/util/Collection;)Z",
        "element",
        "contains",
        "(Ljava/lang/Object;)Z",
        "slotId",
        "b",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "remove",
        "slotIds",
        "removeAll",
        "Lkotlin/Function1;",
        "predicate",
        "m",
        "(Lkotlin/jvm/functions/Function1;)Z",
        "retainAll",
        "n",
        "",
        "clear",
        "()V",
        "",
        "maxSlotsToRetainForReuse",
        "o",
        "(I)V",
        "block",
        "e",
        "(Lkotlin/jvm/functions/Function1;)V",
        "c",
        "a",
        "Landroidx/collection/p2;",
        "i",
        "()Landroidx/collection/p2;",
        "j",
        "l",
        "()I",
        "size",
        "ui"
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
        "SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedScatterSet\n+ 4 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1577:1\n1869#2,2:1578\n938#3,2:1580\n941#3,4:1596\n945#3:1606\n1009#3,3:1607\n1013#3,4:1624\n1017#3:1634\n269#4,7:1582\n280#4,3:1590\n283#4,2:1594\n286#4,6:1600\n269#4,7:1610\n280#4,3:1618\n283#4,2:1622\n286#4,6:1628\n301#4,7:1635\n308#4,4:1643\n301#4,7:1647\n308#4,4:1655\n1399#5:1589\n1270#5:1593\n1399#5:1617\n1270#5:1621\n1123#6:1642\n1123#6:1654\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n*L\n410#1:1578,2\n445#1:1580,2\n445#1:1596,4\n445#1:1606\n461#1:1607,3\n461#1:1624,4\n461#1:1634\n445#1:1582,7\n445#1:1590,3\n445#1:1594,2\n445#1:1600,6\n461#1:1610,7\n461#1:1618,3\n461#1:1622,2\n461#1:1628,6\n482#1:1635,7\n482#1:1643,4\n493#1:1647,7\n493#1:1655,4\n445#1:1589\n445#1:1593\n461#1:1617\n461#1:1621\n482#1:1642\n493#1:1654\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroidx/collection/p2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/p2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/compose/ui/layout/o3$a;-><init>(Landroidx/collection/p2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/collection/p2;)V
    .locals 0
    .param p1    # Landroidx/collection/p2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/p2<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/collection/p2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 4
    invoke-static {}, Landroidx/collection/e3;->b()Landroidx/collection/p2;

    move-result-object p1

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/o3$a;-><init>(Landroidx/collection/p2;)V

    return-void
.end method

.method public static synthetic j()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public add(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->M(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->M(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final c(Lkotlin/jvm/functions/Function1;)V
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    iget-object v1, v0, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 5
    iget-object v2, v0, Landroidx/collection/d3;->c:[J

    .line 7
    iget v0, v0, Landroidx/collection/d3;->e:I

    .line 9
    :goto_0
    const v3, 0x7fffffff

    .line 12
    if-eq v0, v3, :cond_0

    .line 14
    aget-wide v3, v2, v0

    .line 16
    const/16 v5, 0x1f

    .line 18
    shr-long/2addr v3, v5

    .line 19
    const-wide/32 v5, 0x7fffffff

    .line 22
    and-long/2addr v3, v5

    .line 23
    long-to-int v3, v3

    .line 24
    aget-object v0, v1, v0

    .line 26
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move v0, v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public final clear()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/p2;->V()V

    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/d3;->e(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public containsAll(Ljava/util/Collection;)Z
    .locals 2
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 19
    invoke-virtual {v1, v0}, Landroidx/collection/d3;->e(Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public final e(Lkotlin/jvm/functions/Function1;)V
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    iget-object v1, v0, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 5
    iget-object v2, v0, Landroidx/collection/d3;->c:[J

    .line 7
    iget v0, v0, Landroidx/collection/d3;->e:I

    .line 9
    :goto_0
    const v3, 0x7fffffff

    .line 12
    if-eq v0, v3, :cond_0

    .line 14
    aget-wide v3, v2, v0

    .line 16
    const/16 v5, 0x1f

    .line 18
    shr-long/2addr v3, v5

    .line 19
    const-wide/32 v5, 0x7fffffff

    .line 22
    and-long/2addr v3, v5

    .line 23
    long-to-int v3, v3

    .line 24
    aget-object v0, v1, v0

    .line 26
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move v0, v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public final i()Landroidx/collection/p2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/p2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    return-object v0
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/d3;->v()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/p2;->U()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    iget v0, v0, Landroidx/collection/d3;->g:I

    .line 5
    return v0
.end method

.method public final m(Lkotlin/jvm/functions/Function1;)Z
    .locals 17
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 5
    iget v2, v1, Landroidx/collection/d3;->g:I

    .line 7
    iget-object v3, v1, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 9
    iget-object v4, v1, Landroidx/collection/d3;->a:[J

    .line 11
    array-length v5, v4

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 14
    const/4 v6, 0x0

    .line 15
    if-ltz v5, :cond_4

    .line 17
    move v7, v6

    .line 18
    :goto_0
    aget-wide v8, v4, v7

    .line 20
    not-long v10, v8

    .line 21
    const/4 v12, 0x7

    .line 22
    shl-long/2addr v10, v12

    .line 23
    and-long/2addr v10, v8

    .line 24
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 29
    and-long/2addr v10, v12

    .line 30
    cmp-long v10, v10, v12

    .line 32
    if-eqz v10, :cond_3

    .line 34
    sub-int v10, v7, v5

    .line 36
    not-int v10, v10

    .line 37
    ushr-int/lit8 v10, v10, 0x1f

    .line 39
    const/16 v11, 0x8

    .line 41
    rsub-int/lit8 v10, v10, 0x8

    .line 43
    move v12, v6

    .line 44
    :goto_1
    if-ge v12, v10, :cond_2

    .line 46
    const-wide/16 v13, 0xff

    .line 48
    and-long/2addr v13, v8

    .line 49
    const-wide/16 v15, 0x80

    .line 51
    cmp-long v13, v13, v15

    .line 53
    if-gez v13, :cond_0

    .line 55
    shl-int/lit8 v13, v7, 0x3

    .line 57
    add-int/2addr v13, v12

    .line 58
    aget-object v14, v3, v13

    .line 60
    move-object/from16 v15, p1

    .line 62
    invoke-interface {v15, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object v14

    .line 66
    check-cast v14, Ljava/lang/Boolean;

    .line 68
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    move-result v14

    .line 72
    if-eqz v14, :cond_1

    .line 74
    invoke-virtual {v1, v13}, Landroidx/collection/p2;->A0(I)V

    .line 77
    goto :goto_2

    .line 78
    :cond_0
    move-object/from16 v15, p1

    .line 80
    :cond_1
    :goto_2
    shr-long/2addr v8, v11

    .line 81
    add-int/lit8 v12, v12, 0x1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object/from16 v15, p1

    .line 86
    if-ne v10, v11, :cond_4

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    move-object/from16 v15, p1

    .line 91
    :goto_3
    if-eq v7, v5, :cond_4

    .line 93
    add-int/lit8 v7, v7, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_4
    iget-object v1, v0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 98
    iget v1, v1, Landroidx/collection/d3;->g:I

    .line 100
    if-eq v2, v1, :cond_5

    .line 102
    const/4 v1, 0x1

    .line 103
    return v1

    .line 104
    :cond_5
    return v6
.end method

.method public final n(Lkotlin/jvm/functions/Function1;)Z
    .locals 17
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 5
    iget-object v2, v1, Landroidx/collection/d3;->b:[Ljava/lang/Object;

    .line 7
    iget v3, v1, Landroidx/collection/d3;->g:I

    .line 9
    iget-object v4, v1, Landroidx/collection/d3;->a:[J

    .line 11
    array-length v5, v4

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 14
    const/4 v6, 0x0

    .line 15
    if-ltz v5, :cond_4

    .line 17
    move v7, v6

    .line 18
    :goto_0
    aget-wide v8, v4, v7

    .line 20
    not-long v10, v8

    .line 21
    const/4 v12, 0x7

    .line 22
    shl-long/2addr v10, v12

    .line 23
    and-long/2addr v10, v8

    .line 24
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 29
    and-long/2addr v10, v12

    .line 30
    cmp-long v10, v10, v12

    .line 32
    if-eqz v10, :cond_3

    .line 34
    sub-int v10, v7, v5

    .line 36
    not-int v10, v10

    .line 37
    ushr-int/lit8 v10, v10, 0x1f

    .line 39
    const/16 v11, 0x8

    .line 41
    rsub-int/lit8 v10, v10, 0x8

    .line 43
    move v12, v6

    .line 44
    :goto_1
    if-ge v12, v10, :cond_2

    .line 46
    const-wide/16 v13, 0xff

    .line 48
    and-long/2addr v13, v8

    .line 49
    const-wide/16 v15, 0x80

    .line 51
    cmp-long v13, v13, v15

    .line 53
    if-gez v13, :cond_0

    .line 55
    shl-int/lit8 v13, v7, 0x3

    .line 57
    add-int/2addr v13, v12

    .line 58
    aget-object v14, v2, v13

    .line 60
    move-object/from16 v15, p1

    .line 62
    invoke-interface {v15, v14}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object v14

    .line 66
    check-cast v14, Ljava/lang/Boolean;

    .line 68
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    move-result v14

    .line 72
    if-nez v14, :cond_1

    .line 74
    invoke-virtual {v1, v13}, Landroidx/collection/p2;->A0(I)V

    .line 77
    goto :goto_2

    .line 78
    :cond_0
    move-object/from16 v15, p1

    .line 80
    :cond_1
    :goto_2
    shr-long/2addr v8, v11

    .line 81
    add-int/lit8 v12, v12, 0x1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object/from16 v15, p1

    .line 86
    if-ne v10, v11, :cond_4

    .line 88
    goto :goto_3

    .line 89
    :cond_3
    move-object/from16 v15, p1

    .line 91
    :goto_3
    if-eq v7, v5, :cond_4

    .line 93
    add-int/lit8 v7, v7, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_4
    iget v1, v1, Landroidx/collection/d3;->g:I

    .line 98
    if-eq v3, v1, :cond_5

    .line 100
    const/4 v1, 0x1

    .line 101
    return v1

    .line 102
    :cond_5
    return v6
.end method

.method public final o(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->J0(I)V

    .line 6
    return-void
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->t0(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->t0(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public removeIf(Ljava/util/function/Predicate;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Predicate<",
            "-",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/p2;->G0(Ljava/util/Collection;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final size()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/o3$a;->a:Landroidx/collection/p2;

    .line 3
    iget v0, v0, Landroidx/collection/d3;->g:I

    .line 5
    return v0
.end method

.method public toArray()[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/jvm/internal/CollectionToArray;->a(Ljava/util/Collection;)[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public toArray([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p0, p1}, Lkotlin/jvm/internal/CollectionToArray;->b(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
