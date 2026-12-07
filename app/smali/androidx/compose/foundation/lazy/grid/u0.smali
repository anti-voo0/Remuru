.class public final Landroidx/compose/foundation/lazy/grid/u0;
.super Ljava/lang/Object;
.source "LazyGridMeasure.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,640:1\n472#1,3:660\n475#1,16:666\n492#1:683\n472#1,3:684\n475#1:690\n476#1,15:699\n492#1:715\n97#2,4:641\n97#2,4:645\n97#2,4:656\n51#2,4:739\n97#2,4:751\n109#2,5:755\n109#2,5:760\n54#3:649\n59#3:651\n54#3:716\n59#3:718\n85#4:650\n90#4:652\n85#4:717\n90#4:719\n27#5:653\n27#5:654\n27#5:655\n35#6,3:663\n39#6:682\n35#6,3:687\n103#6:691\n35#6,3:692\n39#6:697\n104#6:698\n39#6:714\n35#6,5:720\n35#6,5:725\n103#6:731\n35#6,3:732\n39#6:737\n104#6:738\n134#6,2:743\n35#6,5:745\n136#6:750\n53#6,5:765\n35#6,5:770\n35#6,5:775\n35#6,5:780\n35#6,5:785\n12637#7,2:695\n12637#7,2:735\n1#8:730\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n*L\n292#1:660,3\n292#1:666,16\n292#1:683\n310#1:684,3\n310#1:690\n310#1:699,15\n310#1:715\n83#1:641,4\n84#1:645,4\n285#1:656,4\n567#1:739,4\n573#1:751,4\n580#1:755,5\n585#1:760,5\n108#1:649\n109#1:651\n395#1:716\n397#1:718\n108#1:650\n109#1:652\n395#1:717\n397#1:719\n139#1:653\n267#1:654\n268#1:655\n292#1:663,3\n292#1:682\n310#1:687,3\n317#1:691\n317#1:692,3\n317#1:697\n317#1:698\n310#1:714\n400#1:720,5\n474#1:725,5\n535#1:731\n535#1:732,3\n535#1:737\n535#1:738\n570#1:743,2\n570#1:745,5\n570#1:750\n613#1:765,5\n620#1:770,5\n625#1:775,5\n440#1:780,5\n441#1:785,5\n318#1:695,2\n535#1:735,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b6\u0001\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010!\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0004\u001a\u00fc\u0002\u0010:\u001a\u0002092\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0008\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020\'23\u0010.\u001a/\u0012\u0013\u0012\u00110\u0000\u00a2\u0006\u000c\u0008*\u0012\u0008\u0008+\u0012\u0004\u0008\u0008(,\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0-0\u001d0)2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0000\u00a2\u0006\u000c\u0008*\u0012\u0008\u0008+\u0012\u0004\u0008\u0008(/\u0012\u0004\u0012\u00020\u00000)2\u0008\u00102\u001a\u0004\u0018\u0001012/\u00108\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050)\u00a2\u0006\u0002\u00086\u0012\u0004\u0012\u00020703H\u0000\u00a2\u0006\u0004\u0008:\u0010;\u001aH\u0010=\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001d2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100)H\u0082\u0008\u00a2\u0006\u0004\u0008=\u0010>\u001aM\u0010C\u001a\u0008\u0012\u0004\u0012\u00020@0\u001d2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00102\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020@0\u001d2\u0008\u0010B\u001a\u0004\u0018\u00010!H\u0002\u00a2\u0006\u0004\u0008C\u0010D\u001a\u0093\u0001\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u001a0M2\u000c\u0010E\u001a\u0008\u0012\u0004\u0012\u00020@0\u001d2\u000c\u0010F\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001d2\u000c\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008N\u0010O\u001a-\u0010S\u001a\u000205\"\u0004\u0008\u0000\u0010P*\u0008\u0012\u0004\u0012\u00028\u00000M2\u000c\u0010R\u001a\u0008\u0012\u0004\u0012\u00028\u00000QH\u0002\u00a2\u0006\u0004\u0008S\u0010T\u00a8\u0006U"
    }
    d2 = {
        "",
        "itemsCount",
        "Landroidx/compose/foundation/lazy/grid/a1;",
        "measuredLineProvider",
        "Landroidx/compose/foundation/lazy/grid/y0;",
        "measuredItemProvider",
        "mainAxisAvailableSize",
        "beforeContentPadding",
        "afterContentPadding",
        "spaceBetweenLines",
        "firstVisibleLineIndex",
        "firstVisibleLineScrollOffset",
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
        "Landroidx/compose/foundation/lazy/grid/w0;",
        "itemAnimator",
        "slotsPerLine",
        "",
        "pinnedItems",
        "isInLookaheadScope",
        "isLookingAhead",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "approachLayoutInfo",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "placementScopeInvalidator",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "line",
        "Lkotlin/Pair;",
        "prefetchInfoRetriever",
        "itemIndex",
        "lineIndexProvider",
        "Landroidx/compose/foundation/lazy/layout/n3;",
        "stickyItemsScrollBehavior",
        "Lkotlin/Function3;",
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "Landroidx/compose/ui/layout/g1;",
        "layout",
        "Landroidx/compose/foundation/lazy/grid/v0;",
        "j",
        "(ILandroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/grid/o0;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/lazy/layout/n3;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/v0;",
        "filter",
        "f",
        "(Ljava/util/List;Landroidx/compose/foundation/lazy/grid/y0;Landroidx/compose/foundation/lazy/grid/a1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
        "lastVisibleItemIndex",
        "Landroidx/compose/foundation/lazy/grid/z0;",
        "visibleLines",
        "lastApproachLayoutInfo",
        "i",
        "(IILandroidx/compose/foundation/lazy/grid/a1;ZLjava/util/List;Landroidx/compose/foundation/lazy/grid/o0;)Ljava/util/List;",
        "lines",
        "itemsBefore",
        "itemsAfter",
        "layoutWidth",
        "layoutHeight",
        "finalMainAxisOffset",
        "maxOffset",
        "firstLineScrollOffset",
        "",
        "g",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;",
        "T",
        "",
        "arr",
        "e",
        "(Ljava/util/List;[Ljava/lang/Object;)V",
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
        "SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,640:1\n472#1,3:660\n475#1,16:666\n492#1:683\n472#1,3:684\n475#1:690\n476#1,15:699\n492#1:715\n97#2,4:641\n97#2,4:645\n97#2,4:656\n51#2,4:739\n97#2,4:751\n109#2,5:755\n109#2,5:760\n54#3:649\n59#3:651\n54#3:716\n59#3:718\n85#4:650\n90#4:652\n85#4:717\n90#4:719\n27#5:653\n27#5:654\n27#5:655\n35#6,3:663\n39#6:682\n35#6,3:687\n103#6:691\n35#6,3:692\n39#6:697\n104#6:698\n39#6:714\n35#6,5:720\n35#6,5:725\n103#6:731\n35#6,3:732\n39#6:737\n104#6:738\n134#6,2:743\n35#6,5:745\n136#6:750\n53#6,5:765\n35#6,5:770\n35#6,5:775\n35#6,5:780\n35#6,5:785\n12637#7,2:695\n12637#7,2:735\n1#8:730\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n*L\n292#1:660,3\n292#1:666,16\n292#1:683\n310#1:684,3\n310#1:690\n310#1:699,15\n310#1:715\n83#1:641,4\n84#1:645,4\n285#1:656,4\n567#1:739,4\n573#1:751,4\n580#1:755,5\n585#1:760,5\n108#1:649\n109#1:651\n395#1:716\n397#1:718\n108#1:650\n109#1:652\n395#1:717\n397#1:719\n139#1:653\n267#1:654\n268#1:655\n292#1:663,3\n292#1:682\n310#1:687,3\n317#1:691\n317#1:692,3\n317#1:697\n317#1:698\n310#1:714\n400#1:720,5\n474#1:725,5\n535#1:731\n535#1:732,3\n535#1:737\n535#1:738\n570#1:743,2\n570#1:745,5\n570#1:750\n613#1:765,5\n620#1:770,5\n625#1:775,5\n440#1:780,5\n441#1:785,5\n318#1:695,2\n535#1:735,2\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/lazy/grid/u0;->m(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/u0;->n(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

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

.method public static synthetic d(Landroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;I)Landroidx/compose/foundation/lazy/grid/w0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/grid/u0;->l(Landroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;I)Landroidx/compose/foundation/lazy/grid/w0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Ljava/util/List;[Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;[TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p1, v1

    .line 7
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    add-int/lit8 v1, v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method private static final f(Ljava/util/List;Landroidx/compose/foundation/lazy/grid/y0;Landroidx/compose/foundation/lazy/grid/a1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/foundation/lazy/grid/y0;",
            "Landroidx/compose/foundation/lazy/grid/a1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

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
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    if-ge v3, v0, :cond_2

    .line 13
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v4

    .line 17
    check-cast v4, Ljava/lang/Number;

    .line 19
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 22
    move-result v6

    .line 23
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v4

    .line 27
    invoke-interface {p3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Ljava/lang/Boolean;

    .line 33
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 39
    invoke-virtual {p2, v6}, Landroidx/compose/foundation/lazy/grid/a1;->f(I)I

    .line 42
    move-result v8

    .line 43
    invoke-virtual {p2, v2, v8}, Landroidx/compose/foundation/lazy/grid/a1;->a(II)J

    .line 46
    move-result-wide v9

    .line 47
    const/4 v7, 0x0

    .line 48
    move-object v5, p1

    .line 49
    invoke-virtual/range {v5 .. v10}, Landroidx/compose/foundation/lazy/grid/y0;->d(IIIJ)Landroidx/compose/foundation/lazy/grid/w0;

    .line 52
    move-result-object p1

    .line 53
    if-nez v1, :cond_0

    .line 55
    new-instance v1, Ljava/util/ArrayList;

    .line 57
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    :cond_0
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move-object v5, p1

    .line 65
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    if-nez v1, :cond_3

    .line 71
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 73
    return-object p0

    .line 74
    :cond_3
    return-object v1
.end method

.method private static final g(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/z0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;IIIIIZ",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p2

    .line 3
    move/from16 v2, p3

    .line 5
    move/from16 v3, p4

    .line 7
    move-object/from16 v4, p9

    .line 9
    move/from16 v5, p11

    .line 11
    if-eqz p8, :cond_0

    .line 13
    move v8, v3

    .line 14
    :goto_0
    move/from16 v6, p6

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    move v8, v2

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-static {v8, v6}, Ljava/lang/Math;->min(II)I

    .line 22
    move-result v6

    .line 23
    const/4 v7, 0x0

    .line 24
    move/from16 v9, p5

    .line 26
    if-ge v9, v6, :cond_1

    .line 28
    const/4 v6, 0x1

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    move v6, v7

    .line 31
    :goto_2
    if-eqz v6, :cond_3

    .line 33
    if-nez p7, :cond_2

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    const-string v9, "non-zero firstLineScrollOffset"

    .line 38
    invoke-static {v9}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 41
    :cond_3
    :goto_3
    move-object v9, p0

    .line 42
    check-cast v9, Ljava/util/Collection;

    .line 44
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 47
    move-result v10

    .line 48
    move v11, v7

    .line 49
    move v12, v11

    .line 50
    :goto_4
    if-ge v11, v10, :cond_4

    .line 52
    invoke-interface {p0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v13

    .line 56
    check-cast v13, Landroidx/compose/foundation/lazy/grid/z0;

    .line 58
    invoke-virtual {v13}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    .line 61
    move-result-object v13

    .line 62
    array-length v13, v13

    .line 63
    add-int/2addr v12, v13

    .line 64
    add-int/lit8 v11, v11, 0x1

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    new-instance v13, Ljava/util/ArrayList;

    .line 69
    invoke-direct {v13, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    if-eqz v6, :cond_e

    .line 74
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_5

    .line 80
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_5

    .line 86
    goto :goto_5

    .line 87
    :cond_5
    const-string v0, "no items"

    .line 89
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 92
    :goto_5
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 95
    move-result v0

    .line 96
    new-array v9, v0, [I

    .line 98
    :goto_6
    if-ge v7, v0, :cond_6

    .line 100
    invoke-static {v7, v5, v0}, Landroidx/compose/foundation/lazy/grid/u0;->h(IZI)I

    .line 103
    move-result v1

    .line 104
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Landroidx/compose/foundation/lazy/grid/z0;

    .line 110
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->c()I

    .line 113
    move-result v1

    .line 114
    aput v1, v9, v7

    .line 116
    add-int/lit8 v7, v7, 0x1

    .line 118
    goto :goto_6

    .line 119
    :cond_6
    new-array v11, v0, [I

    .line 121
    if-eqz p8, :cond_8

    .line 123
    if-eqz v4, :cond_7

    .line 125
    move-object/from16 v7, p12

    .line 127
    invoke-interface {v4, v7, v8, v9, v11}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 130
    goto :goto_7

    .line 131
    :cond_7
    const-string p0, "null verticalArrangement"

    .line 133
    invoke-static {p0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 136
    move-result-object p0

    .line 137
    throw p0

    .line 138
    :cond_8
    move-object/from16 v7, p12

    .line 140
    if-eqz p10, :cond_d

    .line 142
    sget-object v10, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 144
    move-object/from16 v6, p10

    .line 146
    invoke-interface/range {v6 .. v11}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 149
    :goto_7
    invoke-static {v11}, Lkotlin/collections/ArraysKt;->De([I)Lkotlin/ranges/IntRange;

    .line 152
    move-result-object v1

    .line 153
    if-eqz v5, :cond_9

    .line 155
    invoke-static {v1}, Lkotlin/ranges/RangesKt;->q1(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;

    .line 158
    move-result-object v1

    .line 159
    :cond_9
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->j()I

    .line 162
    move-result v4

    .line 163
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->l()I

    .line 166
    move-result v6

    .line 167
    invoke-virtual {v1}, Lkotlin/ranges/IntProgression;->m()I

    .line 170
    move-result v1

    .line 171
    if-lez v1, :cond_a

    .line 173
    if-le v4, v6, :cond_b

    .line 175
    :cond_a
    if-gez v1, :cond_12

    .line 177
    if-gt v6, v4, :cond_12

    .line 179
    :cond_b
    :goto_8
    aget v7, v11, v4

    .line 181
    invoke-static {v4, v5, v0}, Landroidx/compose/foundation/lazy/grid/u0;->h(IZI)I

    .line 184
    move-result v9

    .line 185
    invoke-interface {p0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    move-result-object v9

    .line 189
    check-cast v9, Landroidx/compose/foundation/lazy/grid/z0;

    .line 191
    if-eqz v5, :cond_c

    .line 193
    sub-int v7, v8, v7

    .line 195
    invoke-virtual {v9}, Landroidx/compose/foundation/lazy/grid/z0;->c()I

    .line 198
    move-result v10

    .line 199
    sub-int/2addr v7, v10

    .line 200
    :cond_c
    invoke-virtual {v9, v7, v2, v3}, Landroidx/compose/foundation/lazy/grid/z0;->f(III)[Landroidx/compose/foundation/lazy/grid/w0;

    .line 203
    move-result-object v7

    .line 204
    invoke-static {v13, v7}, Landroidx/compose/foundation/lazy/grid/u0;->e(Ljava/util/List;[Ljava/lang/Object;)V

    .line 207
    if-eq v4, v6, :cond_12

    .line 209
    add-int/2addr v4, v1

    .line 210
    goto :goto_8

    .line 211
    :cond_d
    const-string p0, "null horizontalArrangement"

    .line 213
    invoke-static {p0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 216
    move-result-object p0

    .line 217
    throw p0

    .line 218
    :cond_e
    move-object v4, p1

    .line 219
    check-cast v4, Ljava/util/Collection;

    .line 221
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 224
    move-result v4

    .line 225
    add-int/lit8 v4, v4, -0x1

    .line 227
    if-ltz v4, :cond_10

    .line 229
    move/from16 v5, p7

    .line 231
    :goto_9
    add-int/lit8 v6, v4, -0x1

    .line 233
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 236
    move-result-object v4

    .line 237
    check-cast v4, Landroidx/compose/foundation/lazy/grid/w0;

    .line 239
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/grid/w0;->n()I

    .line 242
    move-result v8

    .line 243
    sub-int/2addr v5, v8

    .line 244
    invoke-virtual {v4, v5, v7, v2, v3}, Landroidx/compose/foundation/lazy/grid/w0;->k(IIII)V

    .line 247
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    if-gez v6, :cond_f

    .line 252
    goto :goto_a

    .line 253
    :cond_f
    move v4, v6

    .line 254
    goto :goto_9

    .line 255
    :cond_10
    :goto_a
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 258
    move-result v0

    .line 259
    move/from16 v4, p7

    .line 261
    move v5, v7

    .line 262
    :goto_b
    if-ge v5, v0, :cond_11

    .line 264
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 267
    move-result-object v6

    .line 268
    check-cast v6, Landroidx/compose/foundation/lazy/grid/z0;

    .line 270
    invoke-virtual {v6, v4, v2, v3}, Landroidx/compose/foundation/lazy/grid/z0;->f(III)[Landroidx/compose/foundation/lazy/grid/w0;

    .line 273
    move-result-object v8

    .line 274
    invoke-static {v13, v8}, Landroidx/compose/foundation/lazy/grid/u0;->e(Ljava/util/List;[Ljava/lang/Object;)V

    .line 277
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    .line 280
    move-result v6

    .line 281
    add-int/2addr v4, v6

    .line 282
    add-int/lit8 v5, v5, 0x1

    .line 284
    goto :goto_b

    .line 285
    :cond_11
    move-object p0, v1

    .line 286
    check-cast p0, Ljava/util/Collection;

    .line 288
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 291
    move-result p0

    .line 292
    move v0, v7

    .line 293
    :goto_c
    if-ge v0, p0, :cond_12

    .line 295
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    move-result-object v5

    .line 299
    check-cast v5, Landroidx/compose/foundation/lazy/grid/w0;

    .line 301
    invoke-virtual {v5, v4, v7, v2, v3}, Landroidx/compose/foundation/lazy/grid/w0;->k(IIII)V

    .line 304
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/grid/w0;->n()I

    .line 310
    move-result v5

    .line 311
    add-int/2addr v4, v5

    .line 312
    add-int/lit8 v0, v0, 0x1

    .line 314
    goto :goto_c

    .line 315
    :cond_12
    return-object v13
.end method

.method private static final h(IZI)I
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

.method private static final i(IILandroidx/compose/foundation/lazy/grid/a1;ZLjava/util/List;Landroidx/compose/foundation/lazy/grid/o0;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Landroidx/compose/foundation/lazy/grid/a1;",
            "Z",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/z0;",
            ">;",
            "Landroidx/compose/foundation/lazy/grid/o0;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/grid/z0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_8

    .line 4
    if-eqz p5, :cond_8

    .line 6
    invoke-interface {p5}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 9
    move-result-object p3

    .line 10
    check-cast p3, Ljava/util/Collection;

    .line 12
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    move-result p3

    .line 16
    if-nez p3, :cond_8

    .line 18
    invoke-interface {p5}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 21
    move-result-object p3

    .line 22
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 25
    move-result v1

    .line 26
    add-int/lit8 v1, v1, -0x1

    .line 28
    :goto_0
    const/4 v2, -0x1

    .line 29
    if-ge v2, v1, :cond_2

    .line 31
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroidx/compose/foundation/lazy/grid/x;

    .line 37
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 40
    move-result v2

    .line 41
    if-le v2, p0, :cond_1

    .line 43
    if-eqz v1, :cond_0

    .line 45
    add-int/lit8 v2, v1, -0x1

    .line 47
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Landroidx/compose/foundation/lazy/grid/x;

    .line 53
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 56
    move-result v2

    .line 57
    if-gt v2, p0, :cond_1

    .line 59
    :cond_0
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Landroidx/compose/foundation/lazy/grid/x;

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move-object p0, v0

    .line 70
    :goto_1
    invoke-interface {p5}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 73
    move-result-object p3

    .line 74
    invoke-static {p3}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 77
    move-result-object p3

    .line 78
    check-cast p3, Landroidx/compose/foundation/lazy/grid/x;

    .line 80
    invoke-static {p4}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 83
    move-result-object p4

    .line 84
    check-cast p4, Landroidx/compose/foundation/lazy/grid/z0;

    .line 86
    const/4 p5, 0x0

    .line 87
    if-eqz p4, :cond_3

    .line 89
    invoke-virtual {p4}, Landroidx/compose/foundation/lazy/grid/z0;->a()I

    .line 92
    move-result p4

    .line 93
    add-int/lit8 p4, p4, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_3
    move p4, p5

    .line 97
    :goto_2
    if-eqz p0, :cond_8

    .line 99
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 102
    move-result p0

    .line 103
    invoke-interface {p3}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 106
    move-result p3

    .line 107
    add-int/lit8 p1, p1, -0x1

    .line 109
    invoke-static {p3, p1}, Ljava/lang/Math;->min(II)I

    .line 112
    move-result p1

    .line 113
    if-gt p0, p1, :cond_8

    .line 115
    :goto_3
    if-eqz v0, :cond_6

    .line 117
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 120
    move-result p3

    .line 121
    move v1, p5

    .line 122
    :goto_4
    if-ge v1, p3, :cond_6

    .line 124
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 127
    move-result-object v2

    .line 128
    check-cast v2, Landroidx/compose/foundation/lazy/grid/z0;

    .line 130
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    .line 133
    move-result-object v2

    .line 134
    array-length v3, v2

    .line 135
    move v4, p5

    .line 136
    :goto_5
    if-ge v4, v3, :cond_5

    .line 138
    aget-object v5, v2, v4

    .line 140
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    .line 143
    move-result v5

    .line 144
    if-ne v5, p0, :cond_4

    .line 146
    goto :goto_6

    .line 147
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 149
    goto :goto_5

    .line 150
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 152
    goto :goto_4

    .line 153
    :cond_6
    if-nez v0, :cond_7

    .line 155
    new-instance v0, Ljava/util/ArrayList;

    .line 157
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 160
    :cond_7
    invoke-virtual {p2, p4}, Landroidx/compose/foundation/lazy/grid/a1;->c(I)Landroidx/compose/foundation/lazy/grid/z0;

    .line 163
    move-result-object p3

    .line 164
    add-int/lit8 p4, p4, 0x1

    .line 166
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 169
    :goto_6
    if-eq p0, p1, :cond_8

    .line 171
    add-int/lit8 p0, p0, 0x1

    .line 173
    goto :goto_3

    .line 174
    :cond_8
    if-nez v0, :cond_9

    .line 176
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 178
    return-object p0

    .line 179
    :cond_9
    return-object v0
.end method

.method public static final j(ILandroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/grid/o0;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/lazy/layout/n3;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/v0;
    .locals 55
    .param p1    # Landroidx/compose/foundation/lazy/grid/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/grid/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/foundation/lazy/layout/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p19    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p22    # Landroidx/compose/foundation/lazy/grid/o0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p23    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p25    # Landroidx/compose/ui/graphics/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p26    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p27    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p28    # Landroidx/compose/foundation/lazy/layout/n3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p29    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/foundation/lazy/grid/a1;",
            "Landroidx/compose/foundation/lazy/grid/y0;",
            "IIIIIIFJZ",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "Landroidx/compose/foundation/lazy/grid/w0;",
            ">;I",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;ZZ",
            "Landroidx/compose/foundation/lazy/grid/o0;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/f3;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/compose/ui/unit/c;",
            ">;>;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/foundation/lazy/layout/n3;",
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
            "Landroidx/compose/foundation/lazy/grid/v0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v6, p3

    move/from16 v13, p4

    move-wide/from16 v14, p10

    move-object/from16 v7, p19

    move-object/from16 v8, p29

    if-ltz v13, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    const-string v0, "negative beforeContentPadding"

    .line 2
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_0
    if-ltz p5, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    const-string v0, "negative afterContentPadding"

    .line 4
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_1
    const-wide v31, 0xffffffffL

    const/16 v33, 0x20

    if-gtz v1, :cond_4

    .line 5
    invoke-static {v14, v15}, Landroidx/compose/ui/unit/c;->r(J)I

    move-result v18

    .line 6
    invoke-static {v14, v15}, Landroidx/compose/ui/unit/c;->q(J)I

    move-result v19

    .line 7
    new-instance v20, Ljava/util/ArrayList;

    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/grid/y0;->g()Landroidx/compose/foundation/lazy/layout/w0;

    move-result-object v21

    const/16 v28, 0x0

    const/16 v17, 0x0

    const/16 v27, 0x0

    move-object/from16 v22, p2

    move/from16 v23, p12

    move-object/from16 v16, p17

    move/from16 v25, p18

    move/from16 v26, p20

    move/from16 v24, p21

    move-object/from16 v29, p23

    move-object/from16 v30, p25

    .line 9
    invoke-virtual/range {v16 .. v30}, Landroidx/compose/foundation/lazy/layout/k0;->m(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V

    if-nez p21, :cond_2

    .line 10
    invoke-virtual/range {p17 .. p17}, Landroidx/compose/foundation/lazy/layout/k0;->i()J

    move-result-wide v0

    .line 11
    sget-object v2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    move-result v2

    if-nez v2, :cond_2

    shr-long v2, v0, v33

    long-to-int v2, v2

    .line 13
    invoke-static {v14, v15, v2}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v18

    and-long v0, v0, v31

    long-to-int v0, v0

    .line 14
    invoke-static {v14, v15, v0}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v19

    .line 15
    :cond_2
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Landroidx/compose/foundation/lazy/grid/r0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-interface {v8, v0, v1, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v39, v0

    check-cast v39, Landroidx/compose/ui/layout/g1;

    .line 16
    sget-object v47, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    neg-int v0, v13

    add-int v49, v6, p5

    if-eqz p12, :cond_3

    .line 17
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    :goto_2
    move-object/from16 v52, v1

    goto :goto_3

    :cond_3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    goto :goto_2

    .line 18
    :goto_3
    new-instance v34, Landroidx/compose/foundation/lazy/grid/v0;

    const/16 v38, 0x0

    const/16 v40, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v41, 0x0

    const/16 v50, 0x0

    move/from16 v53, p5

    move/from16 v54, p6

    move/from16 v51, p15

    move-object/from16 v43, p16

    move/from16 v44, p18

    move-object/from16 v42, p23

    move-object/from16 v45, p26

    move-object/from16 v46, p27

    move/from16 v48, v0

    invoke-direct/range {v34 .. v54}, Landroidx/compose/foundation/lazy/grid/v0;-><init>(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    return-object v34

    .line 19
    :cond_4
    invoke-static/range {p9 .. p9}, Ljava/lang/Math;->round(F)I

    move-result v0

    sub-int v3, p8, v0

    const/4 v9, 0x0

    if-nez p7, :cond_5

    if-gez v3, :cond_5

    add-int/2addr v0, v3

    move v3, v9

    .line 20
    :cond_5
    new-instance v4, Lkotlin/collections/ArrayDeque;

    invoke-direct {v4}, Lkotlin/collections/ArrayDeque;-><init>()V

    neg-int v10, v13

    if-gez p6, :cond_6

    move/from16 v5, p6

    goto :goto_4

    :cond_6
    move v5, v9

    :goto_4
    add-int/2addr v5, v10

    add-int/2addr v3, v5

    move v11, v3

    move/from16 v3, p7

    :goto_5
    if-gez v11, :cond_7

    if-lez v3, :cond_7

    add-int/lit8 v3, v3, -0x1

    .line 21
    invoke-virtual {v2, v3}, Landroidx/compose/foundation/lazy/grid/a1;->c(I)Landroidx/compose/foundation/lazy/grid/z0;

    move-result-object v12

    .line 22
    invoke-virtual {v4, v9, v12}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 23
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v12

    add-int/2addr v11, v12

    goto :goto_5

    :cond_7
    if-ge v11, v5, :cond_8

    sub-int v11, v5, v11

    sub-int/2addr v0, v11

    move v11, v5

    :cond_8
    sub-int/2addr v11, v5

    add-int v34, v6, p5

    if-gez v34, :cond_9

    move v12, v9

    goto :goto_6

    :cond_9
    move/from16 v12, v34

    :goto_6
    neg-int v9, v11

    move/from16 p7, v3

    move/from16 v17, p7

    move v3, v9

    const/4 v9, 0x0

    const/16 v16, 0x0

    .line 24
    :goto_7
    invoke-virtual {v4}, Lkotlin/collections/ArrayDeque;->b()I

    move-result v8

    const/16 v35, 0x1

    if-ge v9, v8, :cond_b

    if-lt v3, v12, :cond_a

    .line 25
    invoke-virtual {v4, v9}, Lkotlin/collections/ArrayDeque;->c(I)Ljava/lang/Object;

    .line 26
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    move/from16 v16, v35

    goto :goto_7

    :cond_a
    add-int/lit8 v17, v17, 0x1

    .line 27
    invoke-virtual {v4, v9}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/foundation/lazy/grid/z0;

    invoke-virtual {v8}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v8

    add-int/2addr v8, v3

    add-int/lit8 v9, v9, 0x1

    move v3, v8

    goto :goto_7

    :cond_b
    move/from16 v8, p7

    move/from16 v36, v16

    move/from16 v9, v17

    :goto_8
    if-ge v9, v1, :cond_10

    if-lt v3, v12, :cond_c

    if-lez v3, :cond_c

    .line 28
    invoke-virtual {v4}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    move-result v16

    if-eqz v16, :cond_10

    .line 29
    :cond_c
    invoke-virtual {v2, v9}, Landroidx/compose/foundation/lazy/grid/a1;->c(I)Landroidx/compose/foundation/lazy/grid/z0;

    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->e()Z

    move-result v16

    if-eqz v16, :cond_d

    goto :goto_a

    .line 31
    :cond_d
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v16

    add-int v3, v16, v3

    if-gt v3, v5, :cond_e

    .line 32
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lkotlin/collections/ArraysKt;->Sh([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Landroidx/compose/foundation/lazy/grid/w0;

    move/from16 p7, v3

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    move-result v3

    move/from16 v16, v5

    add-int/lit8 v5, p0, -0x1

    if-eq v3, v5, :cond_f

    add-int/lit8 v3, v9, 0x1

    .line 33
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v1

    sub-int/2addr v11, v1

    .line 34
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    move v8, v3

    move/from16 v36, v35

    goto :goto_9

    :cond_e
    move/from16 p7, v3

    move/from16 v16, v5

    .line 35
    :cond_f
    invoke-virtual {v4, v1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    :goto_9
    add-int/lit8 v9, v9, 0x1

    move/from16 v1, p0

    move/from16 v3, p7

    move/from16 v5, v16

    goto :goto_8

    :cond_10
    :goto_a
    if-ge v3, v6, :cond_13

    sub-int v1, v6, v3

    sub-int/2addr v11, v1

    add-int/2addr v3, v1

    :goto_b
    if-ge v11, v13, :cond_11

    if-lez v8, :cond_11

    add-int/lit8 v8, v8, -0x1

    .line 36
    invoke-virtual {v2, v8}, Landroidx/compose/foundation/lazy/grid/a1;->c(I)Landroidx/compose/foundation/lazy/grid/z0;

    move-result-object v5

    const/4 v9, 0x0

    .line 37
    invoke-virtual {v4, v9, v5}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 38
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v5

    add-int/2addr v11, v5

    goto :goto_b

    :cond_11
    add-int/2addr v1, v0

    if-gez v11, :cond_12

    add-int/2addr v1, v11

    add-int/2addr v3, v11

    move v8, v3

    const/4 v11, 0x0

    goto :goto_d

    :cond_12
    :goto_c
    move v8, v3

    goto :goto_d

    :cond_13
    move v1, v0

    goto :goto_c

    .line 39
    :goto_d
    invoke-static/range {p9 .. p9}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->signum(I)I

    move-result v3

    invoke-static {v1}, Ljava/lang/Integer;->signum(I)I

    move-result v5

    if-ne v3, v5, :cond_14

    .line 41
    invoke-static/range {p9 .. p9}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 42
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v5

    if-lt v3, v5, :cond_14

    int-to-float v3, v1

    move v9, v3

    goto :goto_e

    :cond_14
    move/from16 v9, p9

    :goto_e
    sub-float v3, p9, v9

    const/4 v5, 0x0

    if-eqz p21, :cond_15

    if-le v1, v0, :cond_15

    cmpg-float v12, v3, v5

    if-gtz v12, :cond_15

    sub-int/2addr v1, v0

    int-to-float v0, v1

    add-float v5, v0, v3

    :cond_15
    move/from16 v37, v5

    if-ltz v11, :cond_16

    goto :goto_f

    .line 43
    :cond_16
    const-string v0, "negative initial offset"

    .line 44
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :goto_f
    neg-int v12, v11

    .line 45
    invoke-virtual {v4}, Lkotlin/collections/ArrayDeque;->n()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v22, v0

    check-cast v22, Landroidx/compose/foundation/lazy/grid/z0;

    if-eqz v22, :cond_17

    .line 46
    invoke-virtual/range {v22 .. v22}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v0

    if-eqz v0, :cond_17

    invoke-static {v0}, Lkotlin/collections/ArraysKt;->Fc([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/foundation/lazy/grid/w0;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    move-result v0

    goto :goto_10

    :cond_17
    const/4 v0, 0x0

    .line 47
    :goto_10
    invoke-virtual {v4}, Lkotlin/collections/ArrayDeque;->w()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/foundation/lazy/grid/z0;

    if-eqz v1, :cond_18

    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v1

    if-eqz v1, :cond_18

    invoke-static {v1}, Lkotlin/collections/ArraysKt;->vi([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/foundation/lazy/grid/w0;

    if-eqz v1, :cond_18

    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    move-result v1

    goto :goto_11

    :cond_18
    const/4 v1, 0x0

    .line 48
    :goto_11
    move-object/from16 v23, v7

    check-cast v23, Ljava/util/Collection;

    invoke-interface/range {v23 .. v23}, Ljava/util/Collection;->size()I

    move-result v3

    const/16 v24, 0x0

    move-object/from16 v25, v24

    const/4 v5, 0x0

    :goto_12
    if-ge v5, v3, :cond_1b

    .line 49
    invoke-interface {v7, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 50
    check-cast v16, Ljava/lang/Number;

    move/from16 p7, v1

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v1

    if-ltz v1, :cond_1a

    if-ge v1, v0, :cond_1a

    move/from16 v26, v0

    .line 51
    invoke-virtual {v2, v1}, Landroidx/compose/foundation/lazy/grid/a1;->f(I)I

    move-result v0

    move/from16 v17, v1

    const/4 v1, 0x0

    .line 52
    invoke-virtual {v2, v1, v0}, Landroidx/compose/foundation/lazy/grid/a1;->a(II)J

    move-result-wide v20

    const/16 v18, 0x0

    move-object/from16 v16, p2

    move/from16 v19, v0

    .line 53
    invoke-virtual/range {v16 .. v21}, Landroidx/compose/foundation/lazy/grid/y0;->d(IIIJ)Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v0

    if-nez v25, :cond_19

    .line 54
    new-instance v25, Ljava/util/ArrayList;

    invoke-direct/range {v25 .. v25}, Ljava/util/ArrayList;-><init>()V

    :cond_19
    move-object/from16 v1, v25

    .line 55
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v25, v1

    goto :goto_13

    :cond_1a
    move/from16 v26, v0

    :goto_13
    add-int/lit8 v5, v5, 0x1

    move/from16 v1, p7

    move/from16 v0, v26

    goto :goto_12

    :cond_1b
    move/from16 v26, v0

    move/from16 p7, v1

    if-nez v25, :cond_1c

    .line 56
    sget-object v25, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_1c
    move/from16 v1, p0

    move/from16 v0, p7

    move/from16 v3, p21

    move-object/from16 v5, p22

    move/from16 v38, v26

    .line 57
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/grid/u0;->i(IILandroidx/compose/foundation/lazy/grid/a1;ZLjava/util/List;Landroidx/compose/foundation/lazy/grid/o0;)Ljava/util/List;

    move-result-object v5

    move/from16 v39, v0

    move v0, v1

    move-object v1, v2

    .line 58
    invoke-interface/range {v23 .. v23}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_14
    if-ge v3, v2, :cond_22

    .line 59
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 60
    check-cast v16, Ljava/lang/Number;

    move/from16 p7, v2

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v2

    move/from16 v16, v3

    add-int/lit8 v3, v39, 0x1

    if-gt v3, v2, :cond_21

    if-ge v2, v0, :cond_21

    if-eqz p21, :cond_1f

    .line 61
    move-object v3, v5

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v0, 0x0

    :goto_15
    if-ge v0, v3, :cond_1f

    .line 62
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    .line 63
    check-cast v17, Landroidx/compose/foundation/lazy/grid/z0;

    move/from16 v18, v0

    .line 64
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/foundation/lazy/grid/z0;->b()[Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v0

    move/from16 p9, v3

    .line 65
    array-length v3, v0

    move-object/from16 p22, v0

    const/4 v0, 0x0

    :goto_16
    if-ge v0, v3, :cond_1e

    aget-object v17, p22, v0

    move/from16 v19, v0

    .line 66
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/foundation/lazy/grid/w0;->getIndex()I

    move-result v0

    if-ne v0, v2, :cond_1d

    goto :goto_17

    :cond_1d
    add-int/lit8 v0, v19, 0x1

    goto :goto_16

    :cond_1e
    add-int/lit8 v0, v18, 0x1

    move/from16 v3, p9

    goto :goto_15

    .line 67
    :cond_1f
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/lazy/grid/a1;->f(I)I

    move-result v3

    move-object/from16 v17, v4

    move-object/from16 v18, v5

    const/4 v0, 0x0

    .line 68
    invoke-virtual {v1, v0, v3}, Landroidx/compose/foundation/lazy/grid/a1;->a(II)J

    move-result-wide v4

    move v1, v2

    const/4 v2, 0x0

    move/from16 v19, p7

    move/from16 v20, v16

    move/from16 v16, v0

    move-object/from16 v0, p2

    .line 69
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/lazy/grid/y0;->d(IIIJ)Landroidx/compose/foundation/lazy/grid/w0;

    move-result-object v1

    if-nez v24, :cond_20

    .line 70
    new-instance v24, Ljava/util/ArrayList;

    invoke-direct/range {v24 .. v24}, Ljava/util/ArrayList;-><init>()V

    :cond_20
    move-object/from16 v0, v24

    .line 71
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v24, v0

    goto :goto_18

    :cond_21
    :goto_17
    move/from16 v19, p7

    move-object/from16 v17, v4

    move-object/from16 v18, v5

    move/from16 v20, v16

    const/16 v16, 0x0

    :goto_18
    add-int/lit8 v3, v20, 0x1

    move/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v13, p4

    move-object/from16 v4, v17

    move-object/from16 v5, v18

    move/from16 v2, v19

    goto/16 :goto_14

    :cond_22
    move-object/from16 v17, v4

    move-object/from16 v18, v5

    const/16 v16, 0x0

    if-nez v24, :cond_23

    .line 72
    sget-object v24, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_23
    move-object/from16 v2, v24

    if-gtz p4, :cond_26

    if-gez p6, :cond_24

    goto :goto_19

    :cond_24
    move-object/from16 v4, v17

    :cond_25
    move/from16 v27, v11

    move-object/from16 v40, v22

    goto :goto_1b

    .line 73
    :cond_26
    :goto_19
    invoke-virtual/range {v17 .. v17}, Lkotlin/collections/ArrayDeque;->b()I

    move-result v0

    move/from16 v1, v16

    :goto_1a
    move-object/from16 v4, v17

    if-ge v1, v0, :cond_25

    .line 74
    invoke-virtual {v4, v1}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/compose/foundation/lazy/grid/z0;

    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/grid/z0;->d()I

    move-result v3

    if-eqz v11, :cond_25

    if-gt v3, v11, :cond_25

    .line 75
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v5

    if-eq v1, v5, :cond_25

    sub-int/2addr v11, v3

    add-int/lit8 v1, v1, 0x1

    .line 76
    invoke-virtual {v4, v1}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v22, v3

    check-cast v22, Landroidx/compose/foundation/lazy/grid/z0;

    move-object/from16 v17, v4

    goto :goto_1a

    :goto_1b
    if-eqz p12, :cond_27

    .line 77
    invoke-static {v14, v15}, Landroidx/compose/ui/unit/c;->p(J)I

    move-result v0

    :goto_1c
    move v3, v0

    goto :goto_1d

    .line 78
    :cond_27
    invoke-static {v14, v15, v8}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v0

    goto :goto_1c

    :goto_1d
    if-eqz p12, :cond_28

    .line 79
    invoke-static {v14, v15, v8}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v0

    :goto_1e
    move/from16 v19, v0

    goto :goto_1f

    .line 80
    :cond_28
    invoke-static {v14, v15}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v0

    goto :goto_1e

    .line 81
    :goto_1f
    invoke-interface/range {v18 .. v18}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_29

    :goto_20
    move/from16 v11, p15

    move-object v0, v4

    move v5, v8

    move v13, v9

    move/from16 v42, v10

    move v7, v12

    move/from16 v41, v16

    move/from16 v4, v19

    move-object/from16 v1, v25

    move/from16 v8, p12

    move-object/from16 v9, p13

    move-object/from16 v10, p14

    move-object/from16 v12, p16

    goto :goto_21

    .line 82
    :cond_29
    move-object/from16 v5, v18

    check-cast v5, Ljava/lang/Iterable;

    invoke-static {v4, v5}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    goto :goto_20

    .line 83
    :goto_21
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/lazy/grid/u0;->g(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;

    move-result-object v20

    move/from16 v18, v3

    move/from16 v19, v4

    move v10, v6

    float-to-int v0, v13

    .line 84
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/grid/y0;->g()Landroidx/compose/foundation/lazy/layout/w0;

    move-result-object v21

    move-object/from16 v22, p2

    move/from16 v23, p12

    move-object/from16 v16, p17

    move/from16 v25, p18

    move/from16 v26, p20

    move/from16 v24, p21

    move-object/from16 v29, p23

    move-object/from16 v30, p25

    move/from16 v17, v0

    move/from16 v28, v5

    .line 85
    invoke-virtual/range {v16 .. v30}, Landroidx/compose/foundation/lazy/layout/k0;->m(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V

    move/from16 v11, v24

    move/from16 v12, v28

    if-nez v11, :cond_2d

    .line 86
    invoke-virtual/range {p17 .. p17}, Landroidx/compose/foundation/lazy/layout/k0;->i()J

    move-result-wide v0

    .line 87
    sget-object v2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 88
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    move-result v2

    if-nez v2, :cond_2d

    if-eqz p12, :cond_2a

    move v2, v4

    goto :goto_22

    :cond_2a
    move v2, v3

    :goto_22
    shr-long v5, v0, v33

    long-to-int v5, v5

    .line 89
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-static {v14, v15, v3}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v3

    and-long v0, v0, v31

    long-to-int v0, v0

    .line 90
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v14, v15, v0}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v19

    if-eqz p12, :cond_2b

    move/from16 v0, v19

    goto :goto_23

    :cond_2b
    move v0, v3

    :goto_23
    if-eq v0, v2, :cond_2c

    .line 91
    move-object/from16 v1, v20

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    move/from16 v9, v41

    :goto_24
    if-ge v9, v2, :cond_2c

    .line 92
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 93
    check-cast v4, Landroidx/compose/foundation/lazy/grid/w0;

    .line 94
    invoke-virtual {v4, v0}, Landroidx/compose/foundation/lazy/grid/w0;->x(I)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_24

    :cond_2c
    move/from16 v8, v19

    :goto_25
    move v7, v3

    goto :goto_26

    :cond_2d
    move v8, v4

    goto :goto_25

    .line 95
    :goto_26
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/foundation/lazy/grid/y0;->f()Landroidx/collection/m0;

    move-result-object v4

    .line 96
    new-instance v9, Landroidx/compose/foundation/lazy/grid/s0;

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    invoke-direct {v9, v2, v0}, Landroidx/compose/foundation/lazy/grid/s0;-><init>(Landroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;)V

    move/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v0, p28

    move-object/from16 v3, v20

    move/from16 v1, v38

    move/from16 v2, v39

    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/lazy/layout/k2;->b(Landroidx/compose/foundation/lazy/layout/n3;IILjava/util/List;Landroidx/collection/m0;IIIILkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v0

    add-int/lit8 v4, p0, -0x1

    if-ne v2, v4, :cond_2f

    if-le v12, v10, :cond_2e

    goto :goto_27

    :cond_2e
    move/from16 v9, v41

    goto :goto_28

    :cond_2f
    :goto_27
    move/from16 v9, v35

    .line 97
    :goto_28
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v6, Landroidx/compose/foundation/lazy/grid/t0;

    move-object/from16 v7, p24

    invoke-direct {v6, v7, v3, v0, v11}, Landroidx/compose/foundation/lazy/grid/t0;-><init>(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;Z)V

    move-object/from16 v8, p29

    invoke-interface {v8, v4, v5, v6}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Landroidx/compose/ui/layout/g1;

    .line 98
    invoke-static {v1, v2, v3, v0}, Landroidx/compose/foundation/lazy/layout/l1;->d(IILjava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    if-eqz p12, :cond_30

    .line 99
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    :goto_29
    move-object/from16 v18, v1

    move v4, v13

    move-object v13, v0

    goto :goto_2a

    :cond_30
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    goto :goto_29

    .line 100
    :goto_2a
    new-instance v0, Landroidx/compose/foundation/lazy/grid/v0;

    move/from16 v16, p0

    move/from16 v19, p5

    move/from16 v20, p6

    move/from16 v17, p15

    move/from16 v10, p18

    move-object/from16 v8, p23

    move-object/from16 v11, p26

    move-object/from16 v12, p27

    move v3, v9

    move/from16 v2, v27

    move/from16 v15, v34

    move/from16 v7, v36

    move/from16 v6, v37

    move-object/from16 v1, v40

    move/from16 v14, v42

    move-object/from16 v9, p16

    invoke-direct/range {v0 .. v20}, Landroidx/compose/foundation/lazy/grid/v0;-><init>(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V

    return-object v0
.end method

.method private static final k(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final l(Landroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;I)Landroidx/compose/foundation/lazy/grid/w0;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/lazy/grid/a1;->f(I)I

    .line 4
    move-result v3

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0, v3}, Landroidx/compose/foundation/lazy/grid/a1;->a(II)J

    .line 9
    move-result-wide v4

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    move v1, p2

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/foundation/lazy/grid/y0;->d(IIIJ)Landroidx/compose/foundation/lazy/grid/w0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static final m(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/grid/q0;

    .line 3
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/q0;-><init>(Ljava/util/List;Ljava/util/List;Z)V

    .line 6
    invoke-virtual {p4, v0}, Landroidx/compose/ui/layout/t2$a;->Q0(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final n(Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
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
    check-cast v3, Landroidx/compose/foundation/lazy/grid/w0;

    .line 18
    invoke-virtual {v3, p3, p2}, Landroidx/compose/foundation/lazy/grid/w0;->v(Landroidx/compose/ui/layout/t2$a;Z)V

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
    check-cast v0, Landroidx/compose/foundation/lazy/grid/w0;

    .line 39
    invoke-virtual {v0, p3, p2}, Landroidx/compose/foundation/lazy/grid/w0;->v(Landroidx/compose/ui/layout/t2$a;Z)V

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
