.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/l;
.super Ljava/lang/Object;
.source "Operation.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 7 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 8 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 9 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,1510:1\n319#2:1511\n319#2:1530\n319#2:1554\n314#2:1565\n84#2:1581\n530#3,7:1512\n537#3,5:1520\n542#3:1529\n530#3,7:1531\n537#3,5:1539\n542#3:1548\n530#3,7:1555\n537#3,2:1563\n494#3,5:1566\n500#3:1572\n539#3,3:1573\n542#3:1580\n952#4:1519\n952#4:1538\n952#4:1562\n949#4:1571\n955#4:1606\n1395#5,4:1525\n1395#5,4:1544\n1395#5,4:1549\n1395#5,4:1576\n86#6:1553\n702#7,4:1582\n701#7,8:1586\n709#7:1608\n171#8,12:1594\n70#9:1607\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n*L\n1256#1:1511\n1290#1:1530\n1345#1:1554\n1357#1:1565\n1388#1:1581\n1256#1:1512,7\n1256#1:1520,5\n1256#1:1529\n1290#1:1531,7\n1290#1:1539,5\n1290#1:1548\n1345#1:1555,7\n1345#1:1563,2\n1357#1:1566,5\n1357#1:1572\n1345#1:1573,3\n1345#1:1580\n1256#1:1519\n1290#1:1538\n1345#1:1562\n1357#1:1571\n1397#1:1606\n1256#1:1525,4\n1290#1:1544,4\n1296#1:1549,4\n1345#1:1576,4\n1309#1:1553\n1388#1:1582,4\n1388#1:1586,8\n1388#1:1608\n1390#1:1594,12\n1401#1:1607\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0006\u001a3\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u001a3\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u00062\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a#\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0010\u001a\u00060\u000cj\u0002`\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a;\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a<\u0010!\u001a\u00020\u00082\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00002\n\u0010\u001e\u001a\u00060\u0005j\u0002`\u00062\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00080\u001fH\u0082\u0008\u00a2\u0006\u0004\u0008!\u0010\"\u001a1\u0010$\u001a\u00020#*\u00020#2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00002\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002\u00a2\u0006\u0004\u0008$\u0010%\u001a\u001b\u0010&\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008&\u0010\'*\u000c\u0008\u0000\u0010(\"\u00020\u000c2\u00020\u000c\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "slots",
        "Landroidx/compose/runtime/h;",
        "",
        "applier",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "handle",
        "",
        "j",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;J)V",
        "destination",
        "",
        "i",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;JLandroidx/compose/runtime/h;)I",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "group",
        "h",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;I)I",
        "Landroidx/compose/runtime/j1;",
        "composition",
        "Landroidx/compose/runtime/m0;",
        "parentContext",
        "Landroidx/compose/runtime/v4;",
        "reference",
        "k",
        "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)V",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "errorContext",
        "editor",
        "location",
        "Lkotlin/Function0;",
        "block",
        "m",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;JLkotlin/jvm/functions/Function0;)V",
        "",
        "f",
        "(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;",
        "l",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "IntParameter",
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
        "SMAP\nOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 7 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 8 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilder\n+ 9 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,1510:1\n319#2:1511\n319#2:1530\n319#2:1554\n314#2:1565\n84#2:1581\n530#3,7:1512\n537#3,5:1520\n542#3:1529\n530#3,7:1531\n537#3,5:1539\n542#3:1548\n530#3,7:1555\n537#3,2:1563\n494#3,5:1566\n500#3:1572\n539#3,3:1573\n542#3:1580\n952#4:1519\n952#4:1538\n952#4:1562\n949#4:1571\n955#4:1606\n1395#5,4:1525\n1395#5,4:1544\n1395#5,4:1549\n1395#5,4:1576\n86#6:1553\n702#7,4:1582\n701#7,8:1586\n709#7:1608\n171#8,12:1594\n70#9:1607\n*S KotlinDebug\n*F\n+ 1 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/OperationKt\n*L\n1256#1:1511\n1290#1:1530\n1345#1:1554\n1357#1:1565\n1388#1:1581\n1256#1:1512,7\n1256#1:1520,5\n1256#1:1529\n1290#1:1531,7\n1290#1:1539,5\n1290#1:1548\n1345#1:1555,7\n1345#1:1563,2\n1357#1:1566,5\n1357#1:1572\n1345#1:1573,3\n1345#1:1580\n1256#1:1519\n1290#1:1538\n1345#1:1562\n1357#1:1571\n1397#1:1606\n1256#1:1525,4\n1290#1:1544,4\n1296#1:1549,4\n1345#1:1576,4\n1309#1:1553\n1388#1:1582,4\n1388#1:1586,8\n1388#1:1608\n1390#1:1594,12\n1401#1:1607\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)Landroidx/compose/runtime/tooling/a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->g(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)Landroidx/compose/runtime/tooling/a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->f(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/runtime/composer/linkbuffer/w;JLandroidx/compose/runtime/h;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->i(Landroidx/compose/runtime/composer/linkbuffer/w;JLandroidx/compose/runtime/h;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic d(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->k(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)V

    .line 4
    return-void
.end method

.method public static final e(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$b;-><init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)V

    .line 6
    return-object v0
.end method

.method private static final f(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;

    .line 6
    invoke-direct {v0, p3, p4, p2, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/k;-><init>(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V

    .line 9
    invoke-static {p0, v0}, Landroidx/compose/runtime/tooling/e;->f(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Z

    .line 12
    return-object p0
.end method

.method private static final g(JLandroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)Landroidx/compose/runtime/tooling/a;
    .locals 6

    .prologue
    .line 1
    const-wide/16 v0, -0x1

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p2, p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/w;->T(J)V

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    const/4 p1, 0x0

    .line 12
    const/4 v0, 0x3

    .line 13
    invoke-static {p2, p0, p1, v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/z;->d(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;IILjava/lang/Object;)Ljava/util/List;

    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Landroidx/compose/runtime/tooling/d;

    .line 23
    if-eqz p2, :cond_1

    .line 25
    invoke-virtual {p2}, Landroidx/compose/runtime/tooling/d;->g()Ljava/lang/Integer;

    .line 28
    move-result-object p0

    .line 29
    :cond_1
    move-object v3, p0

    .line 30
    invoke-interface {p3, v3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/h;->l(Ljava/lang/Integer;)Ljava/util/List;

    .line 33
    move-result-object p0

    .line 34
    if-eqz v3, :cond_3

    .line 36
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_2

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    move-object v0, p2

    .line 48
    check-cast v0, Landroidx/compose/runtime/tooling/d;

    .line 50
    check-cast p0, Ljava/lang/Iterable;

    .line 52
    const/4 p2, 0x1

    .line 53
    invoke-static {p0, p2}, Lkotlin/collections/CollectionsKt;->g2(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 56
    move-result-object p0

    .line 57
    const/4 v1, 0x0

    .line 58
    const/4 v2, 0x0

    .line 59
    const/4 v4, 0x3

    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-static/range {v0 .. v5}, Landroidx/compose/runtime/tooling/d;->e(Landroidx/compose/runtime/tooling/d;ILandroidx/compose/runtime/tooling/h0;Ljava/lang/Integer;ILjava/lang/Object;)Landroidx/compose/runtime/tooling/d;

    .line 64
    move-result-object p2

    .line 65
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 68
    move-result-object p2

    .line 69
    check-cast p2, Ljava/util/Collection;

    .line 71
    check-cast p0, Ljava/lang/Iterable;

    .line 73
    invoke-static {p2, p0}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 76
    move-result-object p0

    .line 77
    :cond_3
    :goto_0
    new-instance p2, Landroidx/compose/runtime/tooling/a;

    .line 79
    check-cast p1, Ljava/util/Collection;

    .line 81
    check-cast p0, Ljava/lang/Iterable;

    .line 83
    invoke-static {p1, p0}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 86
    move-result-object p0

    .line 87
    invoke-interface {p3}, Landroidx/compose/runtime/composer/gapbuffer/changelist/h;->c()Z

    .line 90
    move-result p1

    .line 91
    invoke-direct {p2, p0, p1}, Landroidx/compose/runtime/tooling/a;-><init>(Ljava/util/List;Z)V

    .line 94
    return-object p2
.end method

.method private static final h(Landroidx/compose/runtime/composer/linkbuffer/w;I)I
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-gez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 16
    move-result-object v2

    .line 17
    move v3, p1

    .line 18
    move v5, v3

    .line 19
    move v4, v0

    .line 20
    :goto_0
    if-lez v3, :cond_5

    .line 22
    invoke-virtual {p0, v3}, Landroidx/compose/runtime/composer/linkbuffer/w;->B(I)Z

    .line 25
    move-result v6

    .line 26
    if-eqz v6, :cond_1

    .line 28
    goto :goto_4

    .line 29
    :cond_1
    invoke-virtual {p0, v3}, Landroidx/compose/runtime/composer/linkbuffer/w;->N(I)I

    .line 32
    move-result v6

    .line 33
    if-gez v6, :cond_2

    .line 35
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->x0()I

    .line 38
    move-result v7

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-virtual {p0, v6}, Landroidx/compose/runtime/composer/linkbuffer/w;->h(I)I

    .line 43
    move-result v7

    .line 44
    :goto_1
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 47
    move-result-object v8

    .line 48
    invoke-virtual {v8}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 51
    move-result-object v8

    .line 52
    :goto_2
    if-ltz v7, :cond_4

    .line 54
    if-ne v7, v5, :cond_3

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    invoke-virtual {p0, v7}, Landroidx/compose/runtime/composer/linkbuffer/w;->K(I)I

    .line 60
    move-result v9

    .line 61
    add-int/2addr v4, v9

    .line 62
    add-int/lit8 v7, v7, 0x1

    .line 64
    aget v7, v8, v7

    .line 66
    goto :goto_2

    .line 67
    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x2

    .line 69
    aget v3, v2, v3

    .line 71
    move v5, v6

    .line 72
    goto :goto_0

    .line 73
    :cond_5
    if-eqz v3, :cond_6

    .line 75
    const/4 v0, 0x1

    .line 76
    :cond_6
    if-nez v0, :cond_7

    .line 78
    const-string p0, "Traversing parent of group not in the slot table: "

    .line 80
    invoke-static {p0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 83
    :cond_7
    :goto_4
    return v4
.end method

.method private static final i(Landroidx/compose/runtime/composer/linkbuffer/w;JLandroidx/compose/runtime/h;)I
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "J",
            "Landroidx/compose/runtime/h<",
            "Ljava/lang/Object;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p3, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->j(Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;J)V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 7
    move-result v0

    .line 8
    long-to-int p1, p1

    .line 9
    new-instance p2, Landroidx/compose/runtime/a3;

    .line 11
    invoke-direct {p2}, Landroidx/compose/runtime/a3;-><init>()V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 25
    move-result-object v1

    .line 26
    move v2, p1

    .line 27
    :goto_0
    const/4 v3, 0x1

    .line 28
    const/4 v4, 0x0

    .line 29
    if-lez v2, :cond_0

    .line 31
    if-eq v2, v0, :cond_2

    .line 33
    invoke-virtual {p2, v2}, Landroidx/compose/runtime/a3;->l(I)V

    .line 36
    add-int/lit8 v2, v2, 0x2

    .line 38
    aget v2, v1, v2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    if-eqz v2, :cond_1

    .line 43
    move v1, v3

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v1, v4

    .line 46
    :goto_1
    if-nez v1, :cond_2

    .line 48
    const-string v1, "Traversing parent of group not in the slot table: "

    .line 50
    invoke-static {v1, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 53
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 56
    move-result v1

    .line 57
    if-ne v1, v0, :cond_3

    .line 59
    move v0, v3

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move v0, v4

    .line 62
    :goto_2
    if-nez v0, :cond_4

    .line 64
    const-string v0, "Unexpected slot table structure when inserting movable content"

    .line 66
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 69
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 72
    move-result v0

    .line 73
    move v1, v4

    .line 74
    move v2, v1

    .line 75
    :goto_3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 78
    move-result v5

    .line 79
    if-eq v5, p1, :cond_7

    .line 81
    iget v5, p2, Landroidx/compose/runtime/a3;->b:I

    .line 83
    if-eqz v5, :cond_6

    .line 85
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->m()I

    .line 88
    move-result v5

    .line 89
    invoke-virtual {p2}, Landroidx/compose/runtime/a3;->f()I

    .line 92
    move-result v6

    .line 93
    if-ne v5, v6, :cond_6

    .line 95
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->A()Z

    .line 98
    move-result v5

    .line 99
    if-eqz v5, :cond_5

    .line 101
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->o()Ljava/lang/Object;

    .line 104
    move-result-object v1

    .line 105
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h;->n(Ljava/lang/Object;)V

    .line 108
    move v2, v3

    .line 109
    move v1, v4

    .line 110
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->Z()V

    .line 113
    invoke-virtual {p2}, Landroidx/compose/runtime/a3;->j()I

    .line 116
    goto :goto_3

    .line 117
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->X()I

    .line 120
    move-result v5

    .line 121
    add-int/2addr v1, v5

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    if-nez v2, :cond_8

    .line 125
    invoke-static {p0, v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->h(Landroidx/compose/runtime/composer/linkbuffer/w;I)I

    .line 128
    move-result v4

    .line 129
    :cond_8
    add-int/2addr v1, v4

    .line 130
    return v1
.end method

.method private static final j(Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "Landroidx/compose/runtime/h<",
            "Ljava/lang/Object;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_4

    .line 7
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 14
    move-result-object v1

    .line 15
    long-to-int p2, p2

    .line 16
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/composer/linkbuffer/w;->N(I)I

    .line 19
    move-result p2

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 27
    move-result-object p3

    .line 28
    move v1, p2

    .line 29
    :goto_0
    if-lez v1, :cond_0

    .line 31
    invoke-virtual {v0, v1}, Landroidx/collection/b2;->G(I)Z

    .line 34
    add-int/lit8 v1, v1, 0x2

    .line 36
    aget v1, p3, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    if-eqz v1, :cond_1

    .line 41
    const/4 p3, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 p3, 0x0

    .line 44
    :goto_1
    if-nez p3, :cond_2

    .line 46
    const-string p3, "Traversing parent of group not in the slot table: "

    .line 48
    invoke-static {p3, p2}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 51
    :cond_2
    :goto_2
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 54
    move-result p2

    .line 55
    if-ltz p2, :cond_4

    .line 57
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->q()I

    .line 60
    move-result p2

    .line 61
    invoke-virtual {v0, p2}, Landroidx/collection/s0;->d(I)Z

    .line 64
    move-result p2

    .line 65
    if-nez p2, :cond_4

    .line 67
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->C()Z

    .line 70
    move-result p2

    .line 71
    if-eqz p2, :cond_3

    .line 73
    invoke-interface {p1}, Landroidx/compose/runtime/h;->o()V

    .line 76
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/w;->g()V

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    return-void
.end method

.method private static final k(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/j1;",
            "Landroidx/compose/runtime/m0;",
            "Landroidx/compose/runtime/v4;",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "Landroidx/compose/runtime/h<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/u;

    .line 11
    const/4 v7, 0x0

    .line 12
    invoke-direct {v1, v0, v7, v7}, Landroidx/compose/runtime/composer/linkbuffer/u;-><init>(Landroidx/compose/runtime/composer/linkbuffer/t;ZZ)V

    .line 15
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/u;->f()V

    .line 18
    invoke-virtual {p2}, Landroidx/compose/runtime/v4;->c()Landroidx/compose/runtime/c4;

    .line 21
    move-result-object v4

    .line 22
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    if-ne v4, v0, :cond_0

    .line 30
    move v3, v7

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/high16 v0, 0x1000000

    .line 34
    move v3, v0

    .line 35
    :goto_0
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const v2, 0x78cc281

    .line 40
    invoke-static/range {v1 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/u;->a(Landroidx/compose/runtime/composer/linkbuffer/u;IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    const/high16 v0, 0x10000000

    .line 45
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/linkbuffer/u;->b(I)V

    .line 48
    invoke-virtual {p2}, Landroidx/compose/runtime/v4;->g()Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/composer/linkbuffer/u;->c(Ljava/lang/Object;)V

    .line 55
    invoke-virtual {p2}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 66
    move-result v0

    .line 67
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 78
    move-result-object v2

    .line 79
    add-int/lit8 v0, v0, 0x3

    .line 81
    aget v0, v2, v0

    .line 83
    int-to-long v2, v7

    .line 84
    const/16 v4, 0x20

    .line 86
    shl-long/2addr v2, v4

    .line 87
    int-to-long v4, v0

    .line 88
    const-wide v6, 0xffffffffL

    .line 93
    and-long/2addr v4, v6

    .line 94
    or-long/2addr v2, v4

    .line 95
    invoke-virtual {v1, p3, v2, v3}, Landroidx/compose/runtime/composer/linkbuffer/u;->A(Landroidx/compose/runtime/composer/linkbuffer/w;J)V

    .line 98
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/u;->j()I

    .line 101
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/u;->d()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 104
    move-result-object p3

    .line 105
    new-instance v0, Landroidx/compose/runtime/u4;

    .line 107
    invoke-direct {v0, p3}, Landroidx/compose/runtime/u4;-><init>(Landroidx/compose/runtime/u7;)V

    .line 110
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/r;->x0()I

    .line 113
    move-result v1

    .line 114
    invoke-virtual {p3, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->J0(I)Z

    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_1

    .line 120
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$a;

    .line 122
    invoke-direct {v1, p0, p2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$a;-><init>(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;)V

    .line 125
    invoke-virtual {p3}, Landroidx/compose/runtime/composer/linkbuffer/r;->x0()I

    .line 128
    move-result p0

    .line 129
    invoke-static {p3, p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/d0;->g(Landroidx/compose/runtime/composer/linkbuffer/r;ILandroidx/compose/runtime/o6;)V

    .line 132
    :cond_1
    invoke-virtual {p1, p2, v0, p4}, Landroidx/compose/runtime/m0;->q(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V

    .line 135
    return-void
.end method

.method private static final l(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l$b;-><init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;)V

    .line 6
    return-object v0
.end method

.method private static final m(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;JLkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p4

    .line 6
    invoke-static {p4, p0, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/changelist/l;->f(Ljava/lang/Throwable;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/linkbuffer/w;J)Ljava/lang/Throwable;

    .line 9
    move-result-object p0

    .line 10
    throw p0
.end method
