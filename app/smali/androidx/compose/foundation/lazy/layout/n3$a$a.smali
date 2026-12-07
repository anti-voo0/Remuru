.class public final Landroidx/compose/foundation/lazy/layout/n3$a$a;
.super Ljava/lang/Object;
.source "LazyLayoutStickyItems.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/n3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/n3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutStickyItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,218:1\n118#2:219\n35#2,5:220\n119#2:225\n155#3,4:226\n155#3,4:230\n155#3,4:235\n363#4:234\n74#4:239\n*S KotlinDebug\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n*L\n89#1:219\n89#1:220,5\n89#1:225\n92#1:226,4\n108#1:230,4\n127#1:235,4\n121#1:234\n133#1:239\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001JU\u0010\r\u001a\u00020\u00052\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "androidx/compose/foundation/lazy/layout/n3$a$a",
        "Landroidx/compose/foundation/lazy/layout/n3;",
        "",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        "visibleStickyItems",
        "",
        "itemIndex",
        "itemSize",
        "itemOffset",
        "beforeContentPadding",
        "afterContentPadding",
        "layoutWidth",
        "layoutHeight",
        "a",
        "(Ljava/util/List;IIIIIII)I",
        "firstVisibleItemIndex",
        "lastVisibleItemIndex",
        "Landroidx/collection/m0;",
        "stickyItems",
        "b",
        "(IILandroidx/collection/m0;)Landroidx/collection/m0;",
        "foundation"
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
        "SMAP\nLazyLayoutStickyItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,218:1\n118#2:219\n35#2,5:220\n119#2:225\n155#3,4:226\n155#3,4:230\n155#3,4:235\n363#4:234\n74#4:239\n*S KotlinDebug\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/StickyItemsPlacement$Companion$StickToTopPlacement$1\n*L\n89#1:219\n89#1:220,5\n89#1:225\n92#1:226,4\n108#1:230,4\n127#1:235,4\n121#1:234\n133#1:239\n*E\n"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;IIIIIII)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/foundation/lazy/layout/j1;",
            ">;IIIIIII)I"
        }
    .end annotation

    .prologue
    .line 1
    move-object p6, p1

    .line 2
    check-cast p6, Ljava/util/Collection;

    .line 4
    invoke-interface {p6}, Ljava/util/Collection;->size()I

    .line 7
    move-result p6

    .line 8
    const/4 p7, 0x0

    .line 9
    :goto_0
    if-ge p7, p6, :cond_1

    .line 11
    invoke-interface {p1, p7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object p8

    .line 15
    move-object v0, p8

    .line 16
    check-cast v0, Landroidx/compose/foundation/lazy/layout/j1;

    .line 18
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/j1;->getIndex()I

    .line 21
    move-result v0

    .line 22
    if-eq v0, p2, :cond_0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 p7, p7, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p8, 0x0

    .line 29
    :goto_1
    check-cast p8, Landroidx/compose/foundation/lazy/layout/j1;

    .line 31
    const/high16 p1, -0x80000000

    .line 33
    if-eqz p8, :cond_2

    .line 35
    invoke-static {p8}, Landroidx/compose/foundation/lazy/layout/k2;->a(Landroidx/compose/foundation/lazy/layout/j1;)I

    .line 38
    move-result p2

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move p2, p1

    .line 41
    :goto_2
    if-ne p4, p1, :cond_3

    .line 43
    neg-int p4, p5

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    neg-int p5, p5

    .line 46
    invoke-static {p5, p4}, Ljava/lang/Math;->max(II)I

    .line 49
    move-result p4

    .line 50
    :goto_3
    if-eq p2, p1, :cond_4

    .line 52
    sub-int/2addr p2, p3

    .line 53
    invoke-static {p4, p2}, Ljava/lang/Math;->min(II)I

    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_4
    return p4
.end method

.method public b(IILandroidx/collection/m0;)Landroidx/collection/m0;
    .locals 4

    .prologue
    .line 1
    sub-int/2addr p2, p1

    .line 2
    if-ltz p2, :cond_3

    .line 4
    iget p2, p3, Landroidx/collection/m0;->b:I

    .line 6
    if-nez p2, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-static {v0, p2}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->j()I

    .line 17
    move-result v0

    .line 18
    invoke-virtual {p2}, Lkotlin/ranges/IntProgression;->l()I

    .line 21
    move-result p2

    .line 22
    const/4 v1, -0x1

    .line 23
    move v2, v1

    .line 24
    if-gt v0, p2, :cond_1

    .line 26
    :goto_0
    invoke-virtual {p3, v0}, Landroidx/collection/m0;->w(I)I

    .line 29
    move-result v3

    .line 30
    if-gt v3, p1, :cond_1

    .line 32
    invoke-virtual {p3, v0}, Landroidx/collection/m0;->w(I)I

    .line 35
    move-result v2

    .line 36
    if-eq v0, p2, :cond_1

    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    if-ne v2, v1, :cond_2

    .line 43
    invoke-static {}, Landroidx/collection/n0;->c()Landroidx/collection/m0;

    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_2
    invoke-static {v2}, Landroidx/collection/n0;->e(I)Landroidx/collection/m0;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    :goto_1
    invoke-static {}, Landroidx/collection/n0;->c()Landroidx/collection/m0;

    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method
