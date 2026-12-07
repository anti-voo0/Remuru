.class public final Landroidx/compose/foundation/lazy/o0;
.super Ljava/lang/Object;
.source "LazyListMeasure.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,620:1\n97#2,4:621\n97#2,4:625\n97#2,4:636\n51#2,4:669\n97#2,4:673\n109#2,5:677\n109#2,5:682\n54#3:629\n59#3:631\n54#3:650\n59#3:652\n85#4:630\n90#4:632\n85#4:651\n90#4:653\n27#5:633\n27#5:634\n27#5:635\n35#6,5:640\n35#6,5:645\n35#6,5:654\n35#6,5:659\n53#6,5:664\n35#6,5:687\n35#6,5:692\n35#6,5:697\n35#6,5:702\n35#6,5:707\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n80#1:621,4\n81#1:625,4\n289#1:636,4\n546#1:669,4\n553#1:673,4\n564#1:677,5\n572#1:682,5\n107#1:629\n108#1:631\n389#1:650\n391#1:652\n107#1:630\n108#1:632\n389#1:651\n391#1:653\n142#1:633\n271#1:634\n272#1:635\n323#1:640,5\n336#1:645,5\n394#1:654,5\n490#1:659,5\n517#1:664,5\n599#1:687,5\n606#1:692,5\n612#1:697,5\n435#1:702,5\n437#1:707,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0011\u001a\u009a\u0002\u00100\u001a\u00020/2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00002\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0008\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\'\u001a\u00020\u000e2/\u0010.\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)\u00a2\u0006\u0002\u0008,\u0012\u0004\u0012\u00020-0(H\u0000\u00a2\u0006\u0004\u00080\u00101\u001aI\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b2\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u0018022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001bH\u0002\u00a2\u0006\u0004\u00084\u00105\u001a;\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u00106\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00002\u000c\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001bH\u0002\u00a2\u0006\u0004\u00087\u00108\u001a\u0093\u0001\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u0018022\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b2\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008A\u0010B\u00a8\u0006C"
    }
    d2 = {
        "",
        "itemsCount",
        "Landroidx/compose/foundation/lazy/s0;",
        "measuredItemProvider",
        "mainAxisAvailableSize",
        "beforeContentPadding",
        "afterContentPadding",
        "spaceBetweenItems",
        "firstVisibleItemIndex",
        "firstVisibleItemScrollOffset",
        "",
        "scrollToBeConsumed",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "",
        "isVertical",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "reverseLayout",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "Landroidx/compose/foundation/lazy/q0;",
        "itemAnimator",
        "beyondBoundsItemCount",
        "",
        "pinnedItems",
        "hasLookaheadOccurred",
        "isLookingAhead",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "placementScopeInvalidator",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "Landroidx/compose/foundation/lazy/layout/n3;",
        "stickyItemsPlacement",
        "shouldRunItemAnimation",
        "Lkotlin/Function3;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "Landroidx/compose/ui/layout/g1;",
        "layout",
        "Landroidx/compose/foundation/lazy/p0;",
        "i",
        "(ILandroidx/compose/foundation/lazy/s0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;ZLkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/p0;",
        "",
        "visibleItems",
        "g",
        "(Ljava/util/List;Landroidx/compose/foundation/lazy/s0;IILjava/util/List;)Ljava/util/List;",
        "currentFirstItemIndex",
        "h",
        "(ILandroidx/compose/foundation/lazy/s0;ILjava/util/List;)Ljava/util/List;",
        "items",
        "extraItemsBefore",
        "extraItemsAfter",
        "layoutWidth",
        "layoutHeight",
        "finalMainAxisOffset",
        "maxOffset",
        "itemsScrollOffset",
        "e",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;",
        "foundation"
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
        "SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,620:1\n97#2,4:621\n97#2,4:625\n97#2,4:636\n51#2,4:669\n97#2,4:673\n109#2,5:677\n109#2,5:682\n54#3:629\n59#3:631\n54#3:650\n59#3:652\n85#4:630\n90#4:632\n85#4:651\n90#4:653\n27#5:633\n27#5:634\n27#5:635\n35#6,5:640\n35#6,5:645\n35#6,5:654\n35#6,5:659\n53#6,5:664\n35#6,5:687\n35#6,5:692\n35#6,5:697\n35#6,5:702\n35#6,5:707\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n80#1:621,4\n81#1:625,4\n289#1:636,4\n546#1:669,4\n553#1:673,4\n564#1:677,5\n572#1:682,5\n107#1:629\n108#1:631\n389#1:650\n391#1:652\n107#1:630\n108#1:632\n389#1:651\n391#1:653\n142#1:633\n271#1:634\n272#1:635\n323#1:640,5\n336#1:645,5\n394#1:654,5\n490#1:659,5\n517#1:664,5\n599#1:687,5\n606#1:692,5\n612#1:697,5\n435#1:702,5\n437#1:707,5\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/o0;->m(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/lazy/s0;I)Landroidx/compose/foundation/lazy/q0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/o0;->k(Landroidx/compose/foundation/lazy/s0;I)Landroidx/compose/foundation/lazy/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/o0;->l(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;IIIIIZ",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move v1, p4

    .line 2
    move-object/from16 v2, p9

    .line 4
    move/from16 v3, p11

    .line 6
    if-eqz p8, :cond_0

    .line 8
    move v6, v1

    .line 9
    :goto_0
    move/from16 v4, p6

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    move v6, p3

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    invoke-static {v6, v4}, Ljava/lang/Math;->min(II)I

    .line 17
    move-result v4

    .line 18
    const/4 v5, 0x0

    .line 19
    move/from16 v7, p5

    .line 21
    if-ge v7, v4, :cond_1

    .line 23
    const/4 v4, 0x1

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    move v4, v5

    .line 26
    :goto_2
    if-eqz v4, :cond_3

    .line 28
    if-nez p7, :cond_2

    .line 30
    goto :goto_3

    .line 31
    :cond_2
    const-string v7, "non-zero itemsScrollOffset"

    .line 33
    invoke-static {v7}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 36
    :cond_3
    :goto_3
    new-instance v10, Ljava/util/ArrayList;

    .line 38
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 41
    move-result v7

    .line 42
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 45
    move-result v8

    .line 46
    add-int/2addr v8, v7

    .line 47
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 50
    move-result v7

    .line 51
    add-int/2addr v7, v8

    .line 52
    invoke-direct {v10, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    if-eqz v4, :cond_d

    .line 57
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_4

    .line 63
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const-string p1, "no extra items"

    .line 72
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 75
    :goto_4
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 78
    move-result p1

    .line 79
    new-array v7, p1, [I

    .line 81
    :goto_5
    if-ge v5, p1, :cond_5

    .line 83
    invoke-static {v5, v3, p1}, Landroidx/compose/foundation/lazy/o0;->f(IZI)I

    .line 86
    move-result v0

    .line 87
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    .line 93
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->m()I

    .line 96
    move-result v0

    .line 97
    aput v0, v7, v5

    .line 99
    add-int/lit8 v5, v5, 0x1

    .line 101
    goto :goto_5

    .line 102
    :cond_5
    new-array v9, p1, [I

    .line 104
    if-eqz p8, :cond_7

    .line 106
    if-eqz v2, :cond_6

    .line 108
    move-object/from16 v5, p12

    .line 110
    invoke-interface {v2, v5, v6, v7, v9}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 113
    goto :goto_6

    .line 114
    :cond_6
    const-string p0, "null verticalArrangement when isVertical == true"

    .line 116
    invoke-static {p0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 119
    move-result-object p0

    .line 120
    throw p0

    .line 121
    :cond_7
    move-object/from16 v5, p12

    .line 123
    if-eqz p10, :cond_c

    .line 125
    sget-object v8, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 127
    move-object/from16 v4, p10

    .line 129
    invoke-interface/range {v4 .. v9}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 132
    :goto_6
    invoke-static {v9}, Lkotlin/collections/ArraysKt;->De([I)Lkotlin/ranges/IntRange;

    .line 135
    move-result-object v0

    .line 136
    if-nez v3, :cond_8

    .line 138
    goto :goto_7

    .line 139
    :cond_8
    invoke-static {v0}, Lkotlin/ranges/RangesKt;->q1(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;

    .line 142
    move-result-object v0

    .line 143
    :goto_7
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->j()I

    .line 146
    move-result v2

    .line 147
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->l()I

    .line 150
    move-result v4

    .line 151
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->m()I

    .line 154
    move-result v0

    .line 155
    if-lez v0, :cond_9

    .line 157
    if-le v2, v4, :cond_a

    .line 159
    :cond_9
    if-gez v0, :cond_10

    .line 161
    if-gt v4, v2, :cond_10

    .line 163
    :cond_a
    :goto_8
    aget v5, v9, v2

    .line 165
    invoke-static {v2, v3, p1}, Landroidx/compose/foundation/lazy/o0;->f(IZI)I

    .line 168
    move-result v7

    .line 169
    invoke-interface {p0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    move-result-object v7

    .line 173
    check-cast v7, Landroidx/compose/foundation/lazy/q0;

    .line 175
    if-eqz v3, :cond_b

    .line 177
    sub-int v5, v6, v5

    .line 179
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/q0;->m()I

    .line 182
    move-result v8

    .line 183
    sub-int/2addr v5, v8

    .line 184
    :cond_b
    invoke-virtual {v7, v5, p3, p4}, Landroidx/compose/foundation/lazy/q0;->t(III)V

    .line 187
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    if-eq v2, v4, :cond_10

    .line 192
    add-int/2addr v2, v0

    .line 193
    goto :goto_8

    .line 194
    :cond_c
    const-string p0, "null horizontalArrangement when isVertical == false"

    .line 196
    invoke-static {p0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 199
    move-result-object p0

    .line 200
    throw p0

    .line 201
    :cond_d
    move-object v2, p1

    .line 202
    check-cast v2, Ljava/util/Collection;

    .line 204
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 207
    move-result v2

    .line 208
    move/from16 v4, p7

    .line 210
    move v3, v5

    .line 211
    :goto_9
    if-ge v3, v2, :cond_e

    .line 213
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 216
    move-result-object v6

    .line 217
    check-cast v6, Landroidx/compose/foundation/lazy/q0;

    .line 219
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 222
    move-result v7

    .line 223
    sub-int/2addr v4, v7

    .line 224
    invoke-virtual {v6, v4, p3, p4}, Landroidx/compose/foundation/lazy/q0;->t(III)V

    .line 227
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 230
    add-int/lit8 v3, v3, 0x1

    .line 232
    goto :goto_9

    .line 233
    :cond_e
    move-object p1, p0

    .line 234
    check-cast p1, Ljava/util/Collection;

    .line 236
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 239
    move-result p1

    .line 240
    move/from16 v2, p7

    .line 242
    move v3, v5

    .line 243
    :goto_a
    if-ge v3, p1, :cond_f

    .line 245
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 248
    move-result-object v4

    .line 249
    check-cast v4, Landroidx/compose/foundation/lazy/q0;

    .line 251
    invoke-virtual {v4, v2, p3, p4}, Landroidx/compose/foundation/lazy/q0;->t(III)V

    .line 254
    invoke-virtual {v10, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 257
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 260
    move-result v4

    .line 261
    add-int/2addr v2, v4

    .line 262
    add-int/lit8 v3, v3, 0x1

    .line 264
    goto :goto_a

    .line 265
    :cond_f
    move-object p0, p2

    .line 266
    check-cast p0, Ljava/util/Collection;

    .line 268
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 271
    move-result p0

    .line 272
    :goto_b
    if-ge v5, p0, :cond_10

    .line 274
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 277
    move-result-object p1

    .line 278
    check-cast p1, Landroidx/compose/foundation/lazy/q0;

    .line 280
    invoke-virtual {p1, v2, p3, p4}, Landroidx/compose/foundation/lazy/q0;->t(III)V

    .line 283
    invoke-virtual {v10, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 286
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/q0;->n()I

    .line 289
    move-result p1

    .line 290
    add-int/2addr v2, p1

    .line 291
    add-int/lit8 v5, v5, 0x1

    .line 293
    goto :goto_b

    .line 294
    :cond_10
    return-object v10
.end method

.method private static final f(IZI)I
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return p0

    .line 4
    :cond_0
    sub-int/2addr p2, p0

    .line 5
    add-int/lit8 p2, p2, -0x1

    .line 7
    return p2
.end method

.method private static final g(Ljava/util/List;Landroidx/compose/foundation/lazy/s0;IILjava/util/List;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;",
            "Landroidx/compose/foundation/lazy/s0;",
            "II",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 10
    move-result v0

    .line 11
    add-int/2addr v0, p3

    .line 12
    add-int/lit8 p2, p2, -0x1

    .line 14
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 17
    move-result p2

    .line 18
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroidx/compose/foundation/lazy/q0;

    .line 24
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 27
    move-result p0

    .line 28
    add-int/lit8 p0, p0, 0x1

    .line 30
    const/4 p3, 0x0

    .line 31
    if-gt p0, p2, :cond_1

    .line 33
    move v1, p0

    .line 34
    :goto_0
    if-nez p3, :cond_0

    .line 36
    new-instance p0, Ljava/util/ArrayList;

    .line 38
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    move-object p3, p0

    .line 42
    :cond_0
    const/4 v5, 0x0

    .line 43
    const-wide/16 v2, 0x0

    .line 45
    const/4 v4, 0x2

    .line 46
    move-object v0, p1

    .line 47
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p3, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    if-eq v1, p2, :cond_2

    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 58
    move-object p1, v0

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move-object v0, p1

    .line 61
    :cond_2
    if-eqz p3, :cond_3

    .line 63
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Landroidx/compose/foundation/lazy/q0;

    .line 69
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 72
    move-result p0

    .line 73
    if-le p0, p2, :cond_3

    .line 75
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Landroidx/compose/foundation/lazy/q0;

    .line 81
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 84
    move-result p2

    .line 85
    :cond_3
    move-object p0, p4

    .line 86
    check-cast p0, Ljava/util/Collection;

    .line 88
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 91
    move-result p0

    .line 92
    const/4 p1, 0x0

    .line 93
    :goto_1
    if-ge p1, p0, :cond_6

    .line 95
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Ljava/lang/Number;

    .line 101
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 104
    move-result v3

    .line 105
    if-le v3, p2, :cond_5

    .line 107
    if-nez p3, :cond_4

    .line 109
    new-instance p3, Ljava/util/ArrayList;

    .line 111
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 114
    :cond_4
    const/4 v7, 0x0

    .line 115
    const-wide/16 v4, 0x0

    .line 117
    const/4 v6, 0x2

    .line 118
    move-object v2, v0

    .line 119
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    .line 122
    move-result-object v0

    .line 123
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 126
    goto :goto_2

    .line 127
    :cond_5
    move-object v2, v0

    .line 128
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 130
    move-object v0, v2

    .line 131
    goto :goto_1

    .line 132
    :cond_6
    if-nez p3, :cond_7

    .line 134
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 136
    return-object p0

    .line 137
    :cond_7
    return-object p3
.end method

.method private static final h(ILandroidx/compose/foundation/lazy/s0;ILjava/util/List;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/foundation/lazy/s0;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sub-int p2, p0, p2

    .line 4
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 7
    move-result p2

    .line 8
    add-int/lit8 p0, p0, -0x1

    .line 10
    const/4 v0, 0x0

    .line 11
    if-gt p2, p0, :cond_1

    .line 13
    move v2, p0

    .line 14
    :goto_0
    if-nez v0, :cond_0

    .line 16
    new-instance p0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    move-object v0, p0

    .line 22
    :cond_0
    const/4 v6, 0x0

    .line 23
    const-wide/16 v3, 0x0

    .line 25
    const/4 v5, 0x2

    .line 26
    move-object v1, p1

    .line 27
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    .line 30
    move-result-object p0

    .line 31
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    if-eq v2, p2, :cond_2

    .line 36
    add-int/lit8 v2, v2, -0x1

    .line 38
    move-object p1, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v1, p1

    .line 41
    :cond_2
    move-object p0, p3

    .line 42
    check-cast p0, Ljava/util/Collection;

    .line 44
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 47
    move-result p0

    .line 48
    add-int/lit8 p0, p0, -0x1

    .line 50
    if-ltz p0, :cond_6

    .line 52
    :goto_1
    add-int/lit8 p1, p0, -0x1

    .line 54
    invoke-interface {p3, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/Number;

    .line 60
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 63
    move-result v4

    .line 64
    if-ge v4, p2, :cond_4

    .line 66
    if-nez v0, :cond_3

    .line 68
    new-instance v0, Ljava/util/ArrayList;

    .line 70
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 73
    :cond_3
    const/4 v8, 0x0

    .line 74
    const-wide/16 v5, 0x0

    .line 76
    const/4 v7, 0x2

    .line 77
    move-object v3, v1

    .line 78
    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    .line 81
    move-result-object p0

    .line 82
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    :cond_4
    if-gez p1, :cond_5

    .line 87
    goto :goto_2

    .line 88
    :cond_5
    move p0, p1

    .line 89
    goto :goto_1

    .line 90
    :cond_6
    :goto_2
    if-nez v0, :cond_7

    .line 92
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 94
    return-object p0

    .line 95
    :cond_7
    return-object v0
.end method

.method public static final i(ILandroidx/compose/foundation/lazy/s0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;ZLkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/p0;
    .locals 40
    .param p1    # Landroidx/compose/foundation/lazy/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/foundation/lazy/layout/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p18    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p21    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p22    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p23    # Landroidx/compose/ui/graphics/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Landroidx/compose/foundation/lazy/layout/n3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p26    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/foundation/lazy/s0;",
            "IIIIIIFJZ",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZZ",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/f3;",
            "Landroidx/compose/foundation/lazy/layout/n3;",
            "Z",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/t2$a;",
            "Lkotlin/Unit;",
            ">;+",
            "Landroidx/compose/ui/layout/g1;",
            ">;)",
            "Landroidx/compose/foundation/lazy/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    move/from16 v6, p17

    move-object/from16 v7, p18

    if-ltz p3, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    const-string v0, "invalid beforeContentPadding"

    .line 2
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_0
    if-ltz p4, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    const-string v0, "invalid afterContentPadding"

    .line 4
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_1
    const-wide v16, 0xffffffffL

    const/16 v18, 0x20

    if-gtz p0, :cond_4

    .line 5
    invoke-static/range {p9 .. p10}, Landroidx/compose/ui/unit/c;->r(J)I

    move-result v2

    .line 6
    invoke-static/range {p9 .. p10}, Landroidx/compose/ui/unit/c;->q(J)I

    move-result v3

    .line 7
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/s0;->i()Landroidx/compose/foundation/lazy/layout/w0;

    move-result-object v5

    const/4 v1, 0x0

    const/4 v9, 0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object/from16 v6, p1

    move/from16 v7, p11

    move-object/from16 v0, p16

    move/from16 v10, p19

    move/from16 v8, p20

    move-object/from16 v13, p21

    move-object/from16 v14, p23

    move-object/from16 v15, p26

    .line 9
    invoke-virtual/range {v0 .. v14}, Landroidx/compose/foundation/lazy/layout/k0;->m(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V

    if-nez p20, :cond_2

    .line 10
    invoke-virtual/range {p16 .. p16}, Landroidx/compose/foundation/lazy/layout/k0;->i()J

    move-result-wide v0

    .line 11
    sget-object v4, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 12
    invoke-static {v4, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    move-result v4

    if-nez v4, :cond_2

    shr-long v2, v0, v18

    long-to-int v2, v2

    move-wide/from16 v13, p9

    .line 13
    invoke-static {v13, v14, v2}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v2

    and-long v0, v0, v16

    long-to-int v0, v0

    .line 14
    invoke-static {v13, v14, v0}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v3

    .line 15
    :cond_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Landroidx/compose/foundation/lazy/l0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-interface {v15, v0, v1, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v24, v0

    check-cast v24, Landroidx/compose/ui/layout/g1;

    .line 16
    sget-object v31, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    move/from16 v5, p3

    neg-int v0, v5

    add-int v33, p2, p4

    if-eqz p11, :cond_3

    .line 17
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    :goto_2
    move-object/from16 v36, v1

    goto :goto_3

    :cond_3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    goto :goto_2

    .line 18
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/s0;->g()J

    move-result-wide v29

    .line 19
    new-instance v19, Landroidx/compose/foundation/lazy/p0;

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v34, 0x0

    const/16 v39, 0x0

    move/from16 v37, p4

    move/from16 v38, p5

    move/from16 v35, p14

    move-object/from16 v28, p15

    move-object/from16 v27, p21

    move/from16 v32, v0

    invoke-direct/range {v19 .. v39}, Landroidx/compose/foundation/lazy/p0;-><init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v19

    :cond_4
    move/from16 v8, p0

    move/from16 v9, p2

    move/from16 v10, p3

    move-wide/from16 v13, p9

    move-object/from16 v15, p26

    const/4 v11, 0x0

    move/from16 v0, p6

    if-lt v0, v8, :cond_5

    add-int/lit8 v0, v8, -0x1

    move v1, v11

    goto :goto_4

    :cond_5
    move/from16 v1, p7

    .line 20
    :goto_4
    invoke-static/range {p8 .. p8}, Ljava/lang/Math;->round(F)I

    move-result v2

    sub-int/2addr v1, v2

    if-nez v0, :cond_6

    if-gez v1, :cond_6

    add-int/2addr v2, v1

    move v1, v11

    :cond_6
    move v12, v2

    .line 21
    new-instance v2, Lkotlin/collections/ArrayDeque;

    invoke-direct {v2}, Lkotlin/collections/ArrayDeque;-><init>()V

    neg-int v3, v10

    if-gez p5, :cond_7

    move/from16 v4, p5

    goto :goto_5

    :cond_7
    move v4, v11

    :goto_5
    add-int/2addr v4, v3

    add-int/2addr v1, v4

    move v5, v11

    :goto_6
    if-gez v1, :cond_8

    if-lez v0, :cond_8

    add-int/lit8 v0, v0, -0x1

    move/from16 v19, v5

    const/4 v5, 0x0

    move-object/from16 v20, v2

    move/from16 v21, v3

    const-wide/16 v2, 0x0

    move/from16 v22, v4

    const/4 v4, 0x2

    move v14, v1

    move/from16 p6, v12

    move/from16 v15, v19

    move-object/from16 v13, v20

    move/from16 v12, v22

    move v1, v0

    move-object/from16 v0, p1

    .line 22
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    move-result-object v2

    .line 23
    invoke-virtual {v13, v11, v2}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 24
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->l()I

    move-result v0

    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v0

    add-int/2addr v0, v14

    move v2, v1

    move v1, v0

    move v0, v2

    move-object/from16 v15, p26

    move v4, v12

    move-object v2, v13

    move/from16 v3, v21

    move/from16 v12, p6

    move-wide/from16 v13, p9

    goto :goto_6

    :cond_8
    move v14, v1

    move-object v13, v2

    move/from16 v21, v3

    move v15, v5

    move/from16 p6, v12

    move v12, v4

    if-ge v14, v12, :cond_9

    sub-int v4, v12, v14

    sub-int v1, p6, v4

    move v14, v1

    move v4, v12

    goto :goto_7

    :cond_9
    move v4, v14

    move/from16 v14, p6

    :goto_7
    sub-int/2addr v4, v12

    add-int v19, v9, p4

    if-gez v19, :cond_a

    move v1, v11

    goto :goto_8

    :cond_a
    move/from16 v1, v19

    :goto_8
    neg-int v2, v4

    move v5, v0

    move v3, v11

    move/from16 v20, v3

    .line 26
    :goto_9
    invoke-virtual {v13}, Lkotlin/collections/ArrayDeque;->b()I

    move-result v11

    const/16 v23, 0x1

    if-ge v3, v11, :cond_c

    if-lt v2, v1, :cond_b

    .line 27
    invoke-virtual {v13, v3}, Lkotlin/collections/ArrayDeque;->c(I)Ljava/lang/Object;

    .line 28
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    move/from16 v20, v23

    goto :goto_9

    :cond_b
    add-int/lit8 v5, v5, 0x1

    .line 29
    invoke-virtual {v13, v3}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroidx/compose/foundation/lazy/q0;

    invoke-virtual {v11}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v11

    add-int/2addr v11, v2

    add-int/lit8 v3, v3, 0x1

    move v2, v11

    goto :goto_9

    :cond_c
    move v11, v0

    move v0, v15

    move/from16 v24, v20

    move v15, v2

    move/from16 v20, v4

    :goto_a
    if-ge v5, v8, :cond_e

    if-lt v15, v1, :cond_d

    if-lez v15, :cond_d

    .line 30
    invoke-virtual {v13}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_e

    :cond_d
    move v2, v1

    move v1, v5

    goto :goto_b

    :cond_e
    move/from16 p6, v11

    move v11, v0

    move v0, v5

    goto :goto_d

    :goto_b
    const/4 v5, 0x0

    move v4, v2

    const-wide/16 v2, 0x0

    move/from16 v25, v4

    const/4 v4, 0x2

    move/from16 p6, v11

    move v11, v0

    move-object/from16 v0, p1

    .line 31
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    move-result-object v2

    move v0, v1

    .line 32
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v1

    add-int/2addr v15, v1

    if-gt v15, v12, :cond_f

    add-int/lit8 v1, v8, -0x1

    if-eq v0, v1, :cond_f

    add-int/lit8 v5, v0, 0x1

    .line 33
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v1

    sub-int v20, v20, v1

    .line 34
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    move/from16 v24, v23

    goto :goto_c

    .line 35
    :cond_f
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->l()I

    move-result v1

    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    .line 36
    invoke-virtual {v13, v2}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    move/from16 v5, p6

    move v11, v1

    :goto_c
    add-int/lit8 v0, v0, 0x1

    move v1, v5

    move v5, v0

    move v0, v11

    move v11, v1

    move/from16 v1, v25

    goto :goto_a

    :goto_d
    if-ge v15, v9, :cond_12

    sub-int v12, v9, v15

    sub-int v20, v20, v12

    add-int/2addr v15, v12

    move/from16 v1, p6

    move/from16 v2, v20

    :goto_e
    if-ge v2, v10, :cond_10

    if-lez v1, :cond_10

    add-int/lit8 v1, v1, -0x1

    const/4 v5, 0x0

    move/from16 v20, v2

    const-wide/16 v2, 0x0

    const/4 v4, 0x2

    move/from16 p7, v15

    move v15, v0

    move-object/from16 v0, p1

    .line 37
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    move-result-object v2

    const/4 v3, 0x0

    .line 38
    invoke-virtual {v13, v3, v2}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 39
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->l()I

    move-result v4

    invoke-static {v11, v4}, Ljava/lang/Math;->max(II)I

    move-result v11

    .line 40
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v2

    add-int v2, v2, v20

    move v0, v15

    move/from16 v15, p7

    goto :goto_e

    :cond_10
    move/from16 v20, v2

    move/from16 p7, v15

    const/4 v3, 0x0

    move v15, v0

    move-object/from16 v0, p1

    add-int/2addr v12, v14

    if-gez v20, :cond_11

    add-int v12, v12, v20

    add-int v2, p7, v20

    move v5, v2

    move v2, v3

    goto :goto_10

    :cond_11
    move/from16 v5, p7

    :goto_f
    move/from16 v2, v20

    goto :goto_10

    :cond_12
    move v2, v15

    const/4 v3, 0x0

    move v15, v0

    move-object/from16 v0, p1

    move/from16 v1, p6

    move v5, v2

    move v12, v14

    goto :goto_f

    .line 41
    :goto_10
    invoke-static/range {p8 .. p8}, Ljava/lang/Math;->round(F)I

    move-result v4

    .line 42
    invoke-static {v4}, Ljava/lang/Integer;->signum(I)I

    move-result v4

    invoke-static {v12}, Ljava/lang/Integer;->signum(I)I

    move-result v3

    if-ne v4, v3, :cond_13

    .line 43
    invoke-static/range {p8 .. p8}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 44
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v4

    if-lt v3, v4, :cond_13

    int-to-float v3, v12

    move v4, v3

    goto :goto_11

    :cond_13
    move/from16 v4, p8

    :goto_11
    sub-float v3, p8, v4

    const/16 v20, 0x0

    if-eqz p20, :cond_14

    if-le v12, v14, :cond_14

    cmpg-float v25, v3, v20

    if-gtz v25, :cond_14

    sub-int/2addr v12, v14

    int-to-float v12, v12

    add-float v20, v12, v3

    :cond_14
    if-ltz v2, :cond_15

    goto :goto_12

    .line 45
    :cond_15
    const-string v3, "negative currentFirstItemScrollOffset"

    .line 46
    invoke-static {v3}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_12
    neg-int v3, v2

    .line 47
    invoke-virtual {v13}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/compose/foundation/lazy/q0;

    if-gtz v10, :cond_17

    if-gez p5, :cond_16

    goto :goto_14

    :cond_16
    move v14, v2

    move/from16 v25, v3

    move/from16 p6, v4

    :goto_13
    move-object v2, v12

    goto :goto_17

    .line 48
    :cond_17
    :goto_14
    invoke-virtual {v13}, Lkotlin/collections/ArrayDeque;->b()I

    move-result v14

    move/from16 v25, v3

    const/4 v3, 0x0

    :goto_15
    if-ge v3, v14, :cond_19

    .line 49
    invoke-virtual {v13, v3}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Landroidx/compose/foundation/lazy/q0;

    move/from16 p6, v4

    invoke-virtual/range {v26 .. v26}, Landroidx/compose/foundation/lazy/q0;->n()I

    move-result v4

    if-eqz v2, :cond_18

    if-gt v4, v2, :cond_18

    move/from16 p7, v2

    .line 50
    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v2

    if-eq v3, v2, :cond_1a

    sub-int v2, p7, v4

    add-int/lit8 v3, v3, 0x1

    .line 51
    invoke-virtual {v13, v3}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, Landroidx/compose/foundation/lazy/q0;

    move/from16 v4, p6

    goto :goto_15

    :cond_18
    move/from16 p7, v2

    goto :goto_16

    :cond_19
    move/from16 p7, v2

    move/from16 p6, v4

    :cond_1a
    :goto_16
    move/from16 v14, p7

    goto :goto_13

    .line 52
    :goto_17
    invoke-static {v1, v0, v6, v7}, Landroidx/compose/foundation/lazy/o0;->h(ILandroidx/compose/foundation/lazy/s0;ILjava/util/List;)Ljava/util/List;

    move-result-object v1

    .line 53
    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_18
    if-ge v4, v3, :cond_1b

    .line 54
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    .line 55
    check-cast v12, Landroidx/compose/foundation/lazy/q0;

    .line 56
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/q0;->l()I

    move-result v12

    invoke-static {v11, v12}, Ljava/lang/Math;->max(II)I

    move-result v11

    add-int/lit8 v4, v4, 0x1

    goto :goto_18

    .line 57
    :cond_1b
    invoke-static {v13, v0, v8, v6, v7}, Landroidx/compose/foundation/lazy/o0;->g(Ljava/util/List;Landroidx/compose/foundation/lazy/s0;IILjava/util/List;)Ljava/util/List;

    move-result-object v3

    .line 58
    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_19
    if-ge v6, v4, :cond_1c

    .line 59
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 60
    check-cast v7, Landroidx/compose/foundation/lazy/q0;

    .line 61
    invoke-virtual {v7}, Landroidx/compose/foundation/lazy/q0;->l()I

    move-result v7

    invoke-static {v11, v7}, Ljava/lang/Math;->max(II)I

    move-result v11

    add-int/lit8 v6, v6, 0x1

    goto :goto_19

    .line 62
    :cond_1c
    invoke-virtual {v13}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1d

    .line 63
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1d

    .line 64
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1d

    move/from16 v26, v23

    goto :goto_1a

    :cond_1d
    const/16 v26, 0x0

    :goto_1a
    if-eqz p11, :cond_1e

    move v4, v11

    :goto_1b
    move-wide/from16 v6, p9

    goto :goto_1c

    :cond_1e
    move v4, v5

    goto :goto_1b

    .line 65
    :goto_1c
    invoke-static {v6, v7, v4}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v4

    if-eqz p11, :cond_1f

    move v11, v5

    .line 66
    :cond_1f
    invoke-static {v6, v7, v11}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v11

    move/from16 v8, p11

    move-object/from16 v10, p13

    move-object/from16 v12, p15

    move v6, v9

    move-object v0, v13

    move/from16 v7, v25

    const/16 v22, 0x0

    move/from16 v13, p6

    move-object/from16 v9, p12

    move-object/from16 v25, v2

    move-object v2, v3

    move v3, v4

    move v4, v11

    move/from16 v11, p14

    .line 67
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/lazy/o0;->e(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v27, v0

    move v2, v3

    move v3, v4

    .line 68
    sget-boolean v0, Landroidx/compose/foundation/k2;->o:Z

    if-eqz v0, :cond_20

    if-eqz p25, :cond_21

    :cond_20
    move-object v4, v1

    goto :goto_1d

    :cond_21
    move-object/from16 v10, p1

    move/from16 v11, p20

    move-object v4, v1

    move v12, v5

    move/from16 v28, v13

    move v13, v14

    goto :goto_1e

    :goto_1d
    float-to-int v1, v13

    move v12, v5

    .line 69
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/s0;->i()Landroidx/compose/foundation/lazy/layout/w0;

    move-result-object v5

    const/4 v9, 0x1

    move-object/from16 v6, p1

    move/from16 v7, p11

    move-object/from16 v0, p16

    move/from16 v10, p19

    move/from16 v8, p20

    move/from16 v28, v13

    move v11, v14

    move-object/from16 v13, p21

    move-object/from16 v14, p23

    .line 70
    invoke-virtual/range {v0 .. v14}, Landroidx/compose/foundation/lazy/layout/k0;->m(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V

    move-object v10, v6

    move v13, v11

    move v11, v8

    :goto_1e
    if-nez v11, :cond_25

    .line 71
    invoke-virtual/range {p16 .. p16}, Landroidx/compose/foundation/lazy/layout/k0;->i()J

    move-result-wide v0

    .line 72
    sget-object v5, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 73
    invoke-static {v5, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    move-result v5

    if-nez v5, :cond_25

    if-eqz p11, :cond_22

    move v5, v3

    goto :goto_1f

    :cond_22
    move v5, v2

    :goto_1f
    shr-long v6, v0, v18

    long-to-int v6, v6

    .line 74
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    move-result v2

    move-wide/from16 v6, p9

    invoke-static {v6, v7, v2}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v2

    and-long v0, v0, v16

    long-to-int v0, v0

    .line 75
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v6, v7, v0}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v0

    if-eqz p11, :cond_23

    move v1, v0

    goto :goto_20

    :cond_23
    move v1, v2

    :goto_20
    if-eq v1, v5, :cond_24

    .line 76
    move-object v3, v4

    check-cast v3, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    move/from16 v6, v22

    :goto_21
    if-ge v6, v5, :cond_24

    .line 77
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 78
    check-cast v7, Landroidx/compose/foundation/lazy/q0;

    .line 79
    invoke-virtual {v7, v1}, Landroidx/compose/foundation/lazy/q0;->u(I)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_21

    :cond_24
    move v8, v0

    :goto_22
    move v7, v2

    goto :goto_23

    :cond_25
    move v8, v3

    goto :goto_22

    .line 80
    :goto_23
    invoke-virtual/range {v27 .. v27}, Lkotlin/collections/ArrayDeque;->n()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    if-eqz v0, :cond_26

    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v0

    move v1, v0

    goto :goto_24

    :cond_26
    move/from16 v1, v22

    .line 81
    :goto_24
    invoke-virtual/range {v27 .. v27}, Lkotlin/collections/ArrayDeque;->w()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    if-eqz v0, :cond_27

    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v0

    move v2, v0

    :goto_25
    move-object v3, v4

    goto :goto_26

    :cond_27
    move/from16 v2, v22

    goto :goto_25

    .line 82
    :goto_26
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/s0;->h()Landroidx/collection/m0;

    move-result-object v4

    .line 83
    new-instance v9, Landroidx/compose/foundation/lazy/m0;

    invoke-direct {v9, v10}, Landroidx/compose/foundation/lazy/m0;-><init>(Landroidx/compose/foundation/lazy/s0;)V

    move/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v0, p24

    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/lazy/layout/k2;->b(Landroidx/compose/foundation/lazy/layout/n3;IILjava/util/List;Landroidx/collection/m0;IIIILkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v0

    move-object v4, v3

    const/4 v1, 0x0

    if-eqz v26, :cond_29

    .line 84
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/foundation/lazy/q0;

    if-eqz v2, :cond_28

    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_27

    :cond_28
    move-object v2, v1

    goto :goto_27

    .line 85
    :cond_29
    invoke-virtual/range {v27 .. v27}, Lkotlin/collections/ArrayDeque;->n()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/foundation/lazy/q0;

    if-eqz v2, :cond_28

    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :goto_27
    if-eqz v26, :cond_2b

    .line 86
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/compose/foundation/lazy/q0;

    if-eqz v3, :cond_2a

    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_2a
    :goto_28
    move/from16 v3, p0

    goto :goto_29

    .line 87
    :cond_2b
    invoke-virtual/range {v27 .. v27}, Lkotlin/collections/ArrayDeque;->w()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/compose/foundation/lazy/q0;

    if-eqz v3, :cond_2a

    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_28

    :goto_29
    if-lt v15, v3, :cond_2d

    move/from16 v6, p2

    if-le v12, v6, :cond_2c

    goto :goto_2a

    :cond_2c
    move/from16 v23, v22

    .line 88
    :cond_2d
    :goto_2a
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, Landroidx/compose/foundation/lazy/n0;

    move-object/from16 v8, p22

    invoke-direct {v7, v8, v4, v0, v11}, Landroidx/compose/foundation/lazy/n0;-><init>(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;Z)V

    move-object/from16 v15, p26

    invoke-interface {v15, v5, v6, v7}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/layout/g1;

    if-eqz v2, :cond_2e

    .line 89
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v11

    goto :goto_2b

    :cond_2e
    move/from16 v11, v22

    :goto_2b
    if-eqz v1, :cond_2f

    .line 90
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_2c

    :cond_2f
    move/from16 v1, v22

    .line 91
    :goto_2c
    invoke-static {v11, v1, v4, v0}, Landroidx/compose/foundation/lazy/layout/l1;->d(IILjava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object v12

    if-eqz p11, :cond_30

    .line 92
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    :goto_2d
    move-object/from16 v17, v0

    goto :goto_2e

    :cond_30
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    goto :goto_2d

    .line 93
    :goto_2e
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/s0;->g()J

    move-result-wide v10

    .line 94
    new-instance v0, Landroidx/compose/foundation/lazy/p0;

    move/from16 v6, v20

    const/16 v20, 0x0

    move/from16 v18, p4

    move/from16 v16, p14

    move-object/from16 v9, p15

    move-object/from16 v8, p21

    move v15, v3

    move v2, v13

    move/from16 v14, v19

    move/from16 v13, v21

    move/from16 v3, v23

    move/from16 v7, v24

    move-object/from16 v1, v25

    move/from16 v4, v28

    move/from16 v19, p5

    invoke-direct/range {v0 .. v20}, Landroidx/compose/foundation/lazy/p0;-><init>(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method private static final j(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final k(Landroidx/compose/foundation/lazy/s0;I)Landroidx/compose/foundation/lazy/q0;
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    const-wide/16 v2, 0x0

    .line 4
    const/4 v4, 0x2

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/s0;->f(Landroidx/compose/foundation/lazy/s0;IJILjava/lang/Object;)Landroidx/compose/foundation/lazy/q0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final l(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/k0;

    .line 3
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/foundation/lazy/k0;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 6
    invoke-virtual {p4, v0}, Landroidx/compose/ui/layout/t2$a;->Q0(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final m(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v2, v0, :cond_0

    .line 12
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Landroidx/compose/foundation/lazy/q0;

    .line 18
    invoke-virtual {v3, p3, p2}, Landroidx/compose/foundation/lazy/q0;->s(Landroidx/compose/ui/layout/t2$a;Z)V

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object p0, p1

    .line 25
    check-cast p0, Ljava/util/Collection;

    .line 27
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 30
    move-result p0

    .line 31
    :goto_1
    if-ge v1, p0, :cond_1

    .line 33
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    .line 39
    invoke-virtual {v0, p3, p2}, Landroidx/compose/foundation/lazy/q0;->s(Landroidx/compose/ui/layout/t2$a;Z)V

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    return-object p0
.end method
