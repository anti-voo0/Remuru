.class public final Landroidx/compose/ui/node/n1;
.super Ljava/lang/Object;
.source "NodeCoordinator.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n+ 2 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1770:1\n395#2,4:1771\n367#2,6:1775\n377#2,3:1782\n380#2,9:1786\n399#2:1795\n1399#3:1781\n1270#3:1785\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n*L\n1699#1:1771,4\n1699#1:1775,6\n1699#1:1782,3\n1699#1:1786,9\n1699#1:1795\n1699#1:1781\n1699#1:1785\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a-\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\u0008\u00030\n2\n\u0010\u000c\u001a\u0006\u0012\u0002\u0008\u00030\nH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/collection/m2;",
        "Landroidx/compose/ui/layout/a;",
        "a",
        "",
        "",
        "b",
        "",
        "c",
        "(Landroidx/collection/m2;Ljava/util/Map;)Z",
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/ui/node/o1;",
        "type",
        "stopType",
        "Landroidx/compose/ui/g0$d;",
        "d",
        "(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;",
        "ui"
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
        "SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n+ 2 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1770:1\n395#2,4:1771\n367#2,6:1775\n377#2,3:1782\n380#2,9:1786\n399#2:1795\n1399#3:1781\n1270#3:1785\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n*L\n1699#1:1771,4\n1699#1:1775,6\n1699#1:1782,3\n1699#1:1786,9\n1699#1:1795\n1699#1:1781\n1699#1:1785\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/collection/m2;Ljava/util/Map;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/node/n1;->c(Landroidx/collection/m2;Ljava/util/Map;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/node/n1;->d(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/collection/m2;Ljava/util/Map;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/m2<",
            "Landroidx/compose/ui/layout/a;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/compose/ui/layout/a;",
            "Ljava/lang/Integer;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, Landroidx/collection/x2;->e:I

    .line 7
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 10
    move-result v2

    .line 11
    if-eq v1, v2, :cond_1

    .line 13
    return v0

    .line 14
    :cond_1
    iget-object v1, p0, Landroidx/collection/x2;->b:[Ljava/lang/Object;

    .line 16
    iget-object v2, p0, Landroidx/collection/x2;->c:[I

    .line 18
    iget-object p0, p0, Landroidx/collection/x2;->a:[J

    .line 20
    array-length v3, p0

    .line 21
    add-int/lit8 v3, v3, -0x2

    .line 23
    if-ltz v3, :cond_6

    .line 25
    move v4, v0

    .line 26
    :goto_0
    aget-wide v5, p0, v4

    .line 28
    not-long v7, v5

    .line 29
    const/4 v9, 0x7

    .line 30
    shl-long/2addr v7, v9

    .line 31
    and-long/2addr v7, v5

    .line 32
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 37
    and-long/2addr v7, v9

    .line 38
    cmp-long v7, v7, v9

    .line 40
    if-eqz v7, :cond_5

    .line 42
    sub-int v7, v4, v3

    .line 44
    not-int v7, v7

    .line 45
    ushr-int/lit8 v7, v7, 0x1f

    .line 47
    const/16 v8, 0x8

    .line 49
    rsub-int/lit8 v7, v7, 0x8

    .line 51
    move v9, v0

    .line 52
    :goto_1
    if-ge v9, v7, :cond_4

    .line 54
    const-wide/16 v10, 0xff

    .line 56
    and-long/2addr v10, v5

    .line 57
    const-wide/16 v12, 0x80

    .line 59
    cmp-long v10, v10, v12

    .line 61
    if-gez v10, :cond_3

    .line 63
    shl-int/lit8 v10, v4, 0x3

    .line 65
    add-int/2addr v10, v9

    .line 66
    aget-object v11, v1, v10

    .line 68
    aget v10, v2, v10

    .line 70
    check-cast v11, Landroidx/compose/ui/layout/a;

    .line 72
    invoke-interface {p1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    move-result-object v11

    .line 76
    check-cast v11, Ljava/lang/Integer;

    .line 78
    if-nez v11, :cond_2

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 84
    move-result v11

    .line 85
    if-eq v11, v10, :cond_3

    .line 87
    :goto_2
    return v0

    .line 88
    :cond_3
    shr-long/2addr v5, v8

    .line 89
    add-int/lit8 v9, v9, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_4
    if-ne v7, v8, :cond_6

    .line 94
    :cond_5
    if-eq v4, v3, :cond_6

    .line 96
    add-int/lit8 v4, v4, 0x1

    .line 98
    goto :goto_0

    .line 99
    :cond_6
    const/4 p0, 0x1

    .line 100
    return p0
.end method

.method private static final d(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 15
    move-result v0

    .line 16
    and-int/2addr v0, p1

    .line 17
    if-nez v0, :cond_1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    if-eqz p0, :cond_4

    .line 22
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 25
    move-result v0

    .line 26
    and-int v1, v0, p2

    .line 28
    if-eqz v1, :cond_2

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    and-int/2addr v0, p1

    .line 32
    if-eqz v0, :cond_3

    .line 34
    return-object p0

    .line 35
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 38
    move-result-object p0

    .line 39
    goto :goto_0

    .line 40
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method
