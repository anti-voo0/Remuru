.class public final Landroidx/compose/foundation/lazy/layout/k0;
.super Ljava/lang/Object;
.source "LazyLayoutItemAnimator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/k0$a;,
        Landroidx/compose/foundation/lazy/layout/k0$b;,
        Landroidx/compose/foundation/lazy/layout/k0$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,580:1\n103#2:581\n35#2,5:582\n104#2:587\n35#2,3:616\n39#2:626\n35#2,5:629\n35#2,5:636\n35#2,5:672\n35#2,5:679\n35#2,3:717\n39#2:726\n32#3:588\n32#3:590\n80#4:589\n80#4:591\n85#4:721\n90#4:723\n80#4:725\n365#5,3:592\n329#5,6:595\n339#5,3:602\n342#5,9:606\n368#5:615\n372#5,3:686\n329#5,6:689\n339#5,3:696\n342#5,2:700\n345#5,6:704\n375#5:710\n1399#6:601\n1270#6:605\n1399#6:651\n1270#6:655\n1399#6:695\n1270#6:699\n1#7:619\n13472#8,2:620\n13472#8,2:622\n13472#8,2:624\n13537#8,3:658\n12637#8,2:661\n13472#8,2:684\n13472#8,2:702\n13537#8,3:711\n13537#8,3:714\n1021#9,2:627\n1011#9,2:634\n1021#9,2:670\n1011#9,2:677\n231#10,3:641\n200#10,7:644\n211#10,3:652\n214#10,2:656\n217#10,6:663\n234#10:669\n54#11:720\n59#11:722\n30#12:724\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n89#1:581\n89#1:582,5\n89#1:587\n113#1:616,3\n113#1:626\n189#1:629,5\n199#1:636,5\n289#1:672,5\n314#1:679,5\n426#1:717,3\n426#1:726\n102#1:588\n104#1:590\n102#1:589\n104#1:591\n431#1:721\n432#1:723\n430#1:725\n111#1:592,3\n111#1:595,6\n111#1:602,3\n111#1:606,9\n111#1:615\n361#1:686,3\n361#1:689,6\n361#1:696,3\n361#1:700,2\n361#1:704,6\n361#1:710\n111#1:601\n111#1:605\n210#1:651\n210#1:655\n361#1:695\n361#1:699\n145#1:620,2\n157#1:622,2\n166#1:624,2\n226#1:658,3\n264#1:661,2\n346#1:684,2\n362#1:702,2\n383#1:711,3\n394#1:714,3\n188#1:627,2\n198#1:634,2\n288#1:670,2\n313#1:677,2\n210#1:641,3\n210#1:644,7\n210#1:652,3\n210#1:656,2\n210#1:663,6\n210#1:669\n431#1:720\n432#1:722\n430#1:724\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003947B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0005J3\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0012\u0008\u0002\u0010\u000f\u001a\u000c0\u000eR\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u000c*\u00020\u00162\u0006\u0010\u000b\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0089\u0001\u0010,\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020\u000c2\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000c2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u000c2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008,\u0010-J\r\u0010.\u001a\u00020\u0007\u00a2\u0006\u0004\u0008.\u0010\u0005J\u001f\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u000c\u00a2\u0006\u0004\u00081\u00102R*\u00106\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\u000c0\u000eR\u0008\u0012\u0004\u0012\u00028\u00000\u0000038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0016\u0010;\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R\u001a\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00030<8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u0010@R\u001a\u0010C\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010@R\u001a\u0010E\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010@R\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010@R\u001a\u0010I\u001a\u0008\u0012\u0004\u0012\u0002000\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010@R\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010LR\u0017\u0010Q\u001a\u00020N8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010O\u001a\u0004\u0008K\u0010PR\u0018\u0010S\u001a\u00020\u0012*\u00028\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010RR\u0018\u0010\r\u001a\u00020\u000c*\u00020\u00018BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008F\u0010TR\u0018\u0010U\u001a\u00020\u000c*\u00020\u00018BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010TR\u0011\u0010X\u001a\u00020V8F\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010W\u00a8\u0006Y"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/k0;",
        "Landroidx/compose/foundation/lazy/layout/j1;",
        "T",
        "",
        "<init>",
        "()V",
        "key",
        "",
        "o",
        "(Ljava/lang/Object;)V",
        "n",
        "item",
        "",
        "mainAxisOffset",
        "Landroidx/compose/foundation/lazy/layout/k0$c;",
        "itemInfo",
        "k",
        "(Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;)V",
        "",
        "isMovingAway",
        "q",
        "(Landroidx/compose/foundation/lazy/layout/j1;Z)V",
        "",
        "s",
        "([ILandroidx/compose/foundation/lazy/layout/j1;)I",
        "consumedScroll",
        "layoutWidth",
        "layoutHeight",
        "",
        "positionedItems",
        "Landroidx/compose/foundation/lazy/layout/w0;",
        "keyIndexMap",
        "Landroidx/compose/foundation/lazy/layout/m1;",
        "itemProvider",
        "isVertical",
        "isLookingAhead",
        "laneCount",
        "hasLookaheadOccurred",
        "layoutMinOffset",
        "layoutMaxOffset",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "m",
        "(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V",
        "p",
        "placeableIndex",
        "Landroidx/compose/foundation/lazy/layout/f0;",
        "e",
        "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;",
        "Landroidx/collection/r2;",
        "a",
        "Landroidx/collection/r2;",
        "keyToItemInfoMap",
        "b",
        "Landroidx/compose/foundation/lazy/layout/w0;",
        "c",
        "I",
        "firstVisibleIndex",
        "Landroidx/collection/s2;",
        "d",
        "Landroidx/collection/s2;",
        "movingAwayKeys",
        "Ljava/util/List;",
        "movingInFromStartBound",
        "f",
        "movingInFromEndBound",
        "g",
        "movingAwayToStartBound",
        "h",
        "movingAwayToEndBound",
        "i",
        "disappearingItems",
        "Landroidx/compose/ui/node/t;",
        "j",
        "Landroidx/compose/ui/node/t;",
        "displayingNode",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/g0;",
        "()Landroidx/compose/ui/g0;",
        "modifier",
        "(Landroidx/compose/foundation/lazy/layout/j1;)Z",
        "hasAnimations",
        "(Landroidx/compose/foundation/lazy/layout/j1;)I",
        "crossAxisOffset",
        "Landroidx/compose/ui/unit/v;",
        "()J",
        "minSizeToFitDisappearingItems",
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
        "SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,580:1\n103#2:581\n35#2,5:582\n104#2:587\n35#2,3:616\n39#2:626\n35#2,5:629\n35#2,5:636\n35#2,5:672\n35#2,5:679\n35#2,3:717\n39#2:726\n32#3:588\n32#3:590\n80#4:589\n80#4:591\n85#4:721\n90#4:723\n80#4:725\n365#5,3:592\n329#5,6:595\n339#5,3:602\n342#5,9:606\n368#5:615\n372#5,3:686\n329#5,6:689\n339#5,3:696\n342#5,2:700\n345#5,6:704\n375#5:710\n1399#6:601\n1270#6:605\n1399#6:651\n1270#6:655\n1399#6:695\n1270#6:699\n1#7:619\n13472#8,2:620\n13472#8,2:622\n13472#8,2:624\n13537#8,3:658\n12637#8,2:661\n13472#8,2:684\n13472#8,2:702\n13537#8,3:711\n13537#8,3:714\n1021#9,2:627\n1011#9,2:634\n1021#9,2:670\n1011#9,2:677\n231#10,3:641\n200#10,7:644\n211#10,3:652\n214#10,2:656\n217#10,6:663\n234#10:669\n54#11:720\n59#11:722\n30#12:724\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n89#1:581\n89#1:582,5\n89#1:587\n113#1:616,3\n113#1:626\n189#1:629,5\n199#1:636,5\n289#1:672,5\n314#1:679,5\n426#1:717,3\n426#1:726\n102#1:588\n104#1:590\n102#1:589\n104#1:591\n431#1:721\n432#1:723\n430#1:725\n111#1:592,3\n111#1:595,6\n111#1:602,3\n111#1:606,9\n111#1:615\n361#1:686,3\n361#1:689,6\n361#1:696,3\n361#1:700,2\n361#1:704,6\n361#1:710\n111#1:601\n111#1:605\n210#1:651\n210#1:655\n361#1:695\n361#1:699\n145#1:620,2\n157#1:622,2\n166#1:624,2\n226#1:658,3\n264#1:661,2\n346#1:684,2\n362#1:702,2\n383#1:711,3\n394#1:714,3\n188#1:627,2\n198#1:634,2\n288#1:670,2\n313#1:677,2\n210#1:641,3\n210#1:644,7\n210#1:652,3\n210#1:656,2\n210#1:663,6\n210#1:669\n431#1:720\n432#1:722\n430#1:724\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "TT;>.c;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/foundation/lazy/layout/w0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:I

.field private final d:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/layout/f0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/node/t;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Landroidx/compose/ui/g0;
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
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 10
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->d:Landroidx/collection/s2;

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    .line 37
    new-instance v0, Ljava/util/ArrayList;

    .line 39
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 42
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    .line 44
    new-instance v0, Ljava/util/ArrayList;

    .line 46
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 49
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    .line 51
    new-instance v0, Landroidx/compose/foundation/lazy/layout/k0$a;

    .line 53
    invoke-direct {v0, p0}, Landroidx/compose/foundation/lazy/layout/k0$a;-><init>(Landroidx/compose/foundation/lazy/layout/k0;)V

    .line 56
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->k:Landroidx/compose/ui/g0;

    .line 58
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/foundation/lazy/layout/j1;)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/lazy/layout/k0;->f(Landroidx/compose/foundation/lazy/layout/j1;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/foundation/lazy/layout/k0;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/lazy/layout/k0;)Landroidx/compose/ui/node/t;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/k0;->j:Landroidx/compose/ui/node/t;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/ui/node/t;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/k0;->j:Landroidx/compose/ui/node/t;

    .line 3
    return-void
.end method

.method private final f(Landroidx/compose/foundation/lazy/layout/j1;)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    .line 5
    move-result-wide v0

    .line 6
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->h()Z

    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 12
    const-wide v2, 0xffffffffL

    .line 17
    and-long/2addr v0, v2

    .line 18
    :goto_0
    long-to-int p1, v0

    .line 19
    return p1

    .line 20
    :cond_0
    const/16 p1, 0x20

    .line 22
    shr-long/2addr v0, p1

    .line 23
    goto :goto_0
.end method

.method private final g(Landroidx/compose/foundation/lazy/layout/j1;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->a()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-interface {p1, v2}, Landroidx/compose/foundation/lazy/layout/j1;->o(I)Ljava/lang/Object;

    .line 12
    move-result-object v3

    .line 13
    invoke-static {v3}, Landroidx/compose/foundation/lazy/layout/m0;->b(Ljava/lang/Object;)Landroidx/compose/foundation/lazy/layout/t;

    .line 16
    move-result-object v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v1
.end method

.method private final h(Landroidx/compose/foundation/lazy/layout/j1;)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    .line 5
    move-result-wide v0

    .line 6
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->h()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    const-wide v2, 0xffffffffL

    .line 17
    and-long/2addr v0, v2

    .line 18
    :goto_0
    long-to-int p1, v0

    .line 19
    return p1

    .line 20
    :cond_0
    const/16 p1, 0x20

    .line 22
    shr-long/2addr v0, p1

    .line 23
    goto :goto_0
.end method

.method private final k(Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Landroidx/compose/foundation/lazy/layout/k0<",
            "TT;>.c;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    .line 5
    move-result-wide v1

    .line 6
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->h()Z

    .line 9
    move-result v3

    .line 10
    if-eqz v3, :cond_0

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v5, 0x1

    .line 15
    move v4, p2

    .line 16
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/unit/r;->h(JIIILjava/lang/Object;)J

    .line 19
    move-result-wide v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, p2

    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x2

    .line 25
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/unit/r;->h(JIIILjava/lang/Object;)J

    .line 28
    move-result-wide v3

    .line 29
    :goto_0
    invoke-virtual {p3}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    .line 32
    move-result-object p2

    .line 33
    array-length p3, p2

    .line 34
    move v5, v0

    .line 35
    :goto_1
    if-ge v0, p3, :cond_2

    .line 37
    aget-object v6, p2, v0

    .line 39
    add-int/lit8 v7, v5, 0x1

    .line 41
    if-eqz v6, :cond_1

    .line 43
    invoke-interface {p1, v5}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    .line 46
    move-result-wide v8

    .line 47
    invoke-static {v8, v9, v1, v2}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 50
    move-result-wide v8

    .line 51
    invoke-static {v3, v4, v8, v9}, Landroidx/compose/ui/unit/r;->s(JJ)J

    .line 54
    move-result-wide v8

    .line 55
    invoke-virtual {v6, v8, v9}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    .line 58
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 60
    move v5, v7

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    return-void
.end method

.method static synthetic l(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p3, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 7
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p3, p4}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p3

    .line 15
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    check-cast p3, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 20
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/k0;->k(Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;)V

    .line 23
    return-void
.end method

.method private final n()V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/h3;->y()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_5

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 11
    iget-object v1, v0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 13
    iget-object v0, v0, Landroidx/collection/h3;->a:[J

    .line 15
    array-length v2, v0

    .line 16
    add-int/lit8 v2, v2, -0x2

    .line 18
    if-ltz v2, :cond_4

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_0
    aget-wide v5, v0, v4

    .line 24
    not-long v7, v5

    .line 25
    const/4 v9, 0x7

    .line 26
    shl-long/2addr v7, v9

    .line 27
    and-long/2addr v7, v5

    .line 28
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    and-long/2addr v7, v9

    .line 34
    cmp-long v7, v7, v9

    .line 36
    if-eqz v7, :cond_3

    .line 38
    sub-int v7, v4, v2

    .line 40
    not-int v7, v7

    .line 41
    ushr-int/lit8 v7, v7, 0x1f

    .line 43
    const/16 v8, 0x8

    .line 45
    rsub-int/lit8 v7, v7, 0x8

    .line 47
    move v9, v3

    .line 48
    :goto_1
    if-ge v9, v7, :cond_2

    .line 50
    const-wide/16 v10, 0xff

    .line 52
    and-long/2addr v10, v5

    .line 53
    const-wide/16 v12, 0x80

    .line 55
    cmp-long v10, v10, v12

    .line 57
    if-gez v10, :cond_1

    .line 59
    shl-int/lit8 v10, v4, 0x3

    .line 61
    add-int/2addr v10, v9

    .line 62
    aget-object v10, v1, v10

    .line 64
    check-cast v10, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 66
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    .line 69
    move-result-object v10

    .line 70
    array-length v11, v10

    .line 71
    move v12, v3

    .line 72
    :goto_2
    if-ge v12, v11, :cond_1

    .line 74
    aget-object v13, v10, v12

    .line 76
    if-eqz v13, :cond_0

    .line 78
    invoke-virtual {v13}, Landroidx/compose/foundation/lazy/layout/f0;->D()V

    .line 81
    :cond_0
    add-int/lit8 v12, v12, 0x1

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    shr-long/2addr v5, v8

    .line 85
    add-int/lit8 v9, v9, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    if-ne v7, v8, :cond_4

    .line 90
    :cond_3
    if-eq v4, v2, :cond_4

    .line 92
    add-int/lit8 v4, v4, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 97
    invoke-virtual {v0}, Landroidx/collection/r2;->K()V

    .line 100
    :cond_5
    return-void
.end method

.method private final o(Ljava/lang/Object;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 9
    if-eqz p1, :cond_1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 17
    array-length v0, p1

    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    if-ge v1, v0, :cond_1

    .line 21
    aget-object v2, p1, v1

    .line 23
    if-eqz v2, :cond_0

    .line 25
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->D()V

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return-void
.end method

.method private final q(Landroidx/compose/foundation/lazy/layout/j1;Z)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    check-cast v0, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    .line 19
    move-result-object v0

    .line 20
    array-length v1, v0

    .line 21
    const/4 v2, 0x0

    .line 22
    move v3, v2

    .line 23
    :goto_0
    if-ge v2, v1, :cond_2

    .line 25
    aget-object v4, v0, v2

    .line 27
    add-int/lit8 v5, v3, 0x1

    .line 29
    if-eqz v4, :cond_1

    .line 31
    invoke-interface {p1, v3}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    .line 34
    move-result-wide v6

    .line 35
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 38
    move-result-wide v8

    .line 39
    sget-object v3, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/f0;->c()J

    .line 47
    move-result-wide v10

    .line 48
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_0

    .line 54
    invoke-static {v8, v9, v6, v7}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_0

    .line 60
    invoke-static {v6, v7, v8, v9}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 63
    move-result-wide v8

    .line 64
    invoke-virtual {v4, v8, v9, p2}, Landroidx/compose/foundation/lazy/layout/f0;->o(JZ)V

    .line 67
    :cond_0
    invoke-virtual {v4, v6, v7}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    .line 70
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 72
    move v3, v5

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-void
.end method

.method static synthetic r(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/foundation/lazy/layout/j1;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    .line 9
    return-void
.end method

.method private final s([ILandroidx/compose/foundation/lazy/layout/j1;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([ITT;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/layout/j1;->e()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/layout/j1;->d()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v0, v1, :cond_0

    .line 13
    aget v3, p1, v0

    .line 15
    invoke-interface {p2}, Landroidx/compose/foundation/lazy/layout/j1;->n()I

    .line 18
    move-result v4

    .line 19
    add-int/2addr v4, v3

    .line 20
    aput v4, p1, v0

    .line 22
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v2

    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return v2
.end method


# virtual methods
.method public final e(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    aget-object p1, p1, p2

    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final i()J
    .locals 13

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 9
    move-result-wide v0

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    .line 12
    move-object v3, v2

    .line 13
    check-cast v3, Ljava/util/Collection;

    .line 15
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_0
    if-ge v4, v3, :cond_1

    .line 22
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v5

    .line 26
    check-cast v5, Landroidx/compose/foundation/lazy/layout/f0;

    .line 28
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/f0;->t()Landroidx/compose/ui/graphics/layer/c;

    .line 31
    move-result-object v6

    .line 32
    if-eqz v6, :cond_0

    .line 34
    const/16 v7, 0x20

    .line 36
    shr-long v8, v0, v7

    .line 38
    long-to-int v8, v8

    .line 39
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 42
    move-result-wide v9

    .line 43
    shr-long/2addr v9, v7

    .line 44
    long-to-int v9, v9

    .line 45
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/layer/c;->F()J

    .line 48
    move-result-wide v10

    .line 49
    shr-long/2addr v10, v7

    .line 50
    long-to-int v10, v10

    .line 51
    add-int/2addr v9, v10

    .line 52
    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    .line 55
    move-result v8

    .line 56
    const-wide v9, 0xffffffffL

    .line 61
    and-long/2addr v0, v9

    .line 62
    long-to-int v0, v0

    .line 63
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    .line 66
    move-result-wide v11

    .line 67
    and-long/2addr v11, v9

    .line 68
    long-to-int v1, v11

    .line 69
    invoke-virtual {v6}, Landroidx/compose/ui/graphics/layer/c;->F()J

    .line 72
    move-result-wide v5

    .line 73
    and-long/2addr v5, v9

    .line 74
    long-to-int v5, v5

    .line 75
    add-int/2addr v1, v5

    .line 76
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 79
    move-result v0

    .line 80
    int-to-long v5, v8

    .line 81
    shl-long/2addr v5, v7

    .line 82
    int-to-long v0, v0

    .line 83
    and-long/2addr v0, v9

    .line 84
    or-long/2addr v0, v5

    .line 85
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    return-wide v0
.end method

.method public final j()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->k:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public final m(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V
    .locals 42
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/lazy/layout/w0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/lazy/layout/m1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/ui/graphics/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Ljava/util/List<",
            "TT;>;",
            "Landroidx/compose/foundation/lazy/layout/w0;",
            "Landroidx/compose/foundation/lazy/layout/m1<",
            "TT;>;ZZIZII",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/graphics/f3;",
            ")V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move/from16 v10, p9

    .line 1
    iget-object v11, v0, Landroidx/compose/foundation/lazy/layout/k0;->b:Landroidx/compose/foundation/lazy/layout/w0;

    .line 2
    iput-object v9, v0, Landroidx/compose/foundation/lazy/layout/k0;->b:Landroidx/compose/foundation/lazy/layout/w0;

    .line 3
    move-object v2, v8

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v12, 0x0

    move v3, v12

    :goto_0
    if-ge v3, v2, :cond_1

    .line 4
    invoke-interface {v8, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 5
    check-cast v4, Landroidx/compose/foundation/lazy/layout/j1;

    .line 6
    invoke-direct {v0, v4}, Landroidx/compose/foundation/lazy/layout/k0;->g(Landroidx/compose/foundation/lazy/layout/j1;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 7
    :cond_1
    iget-object v2, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    invoke-virtual {v2}, Landroidx/collection/h3;->x()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 8
    invoke-direct {v0}, Landroidx/compose/foundation/lazy/layout/k0;->n()V

    return-void

    .line 9
    :cond_2
    :goto_1
    iget v2, v0, Landroidx/compose/foundation/lazy/layout/k0;->c:I

    .line 10
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/compose/foundation/lazy/layout/j1;

    if-eqz v3, :cond_3

    invoke-interface {v3}, Landroidx/compose/foundation/lazy/layout/j1;->getIndex()I

    move-result v3

    goto :goto_2

    :cond_3
    move v3, v12

    :goto_2
    iput v3, v0, Landroidx/compose/foundation/lazy/layout/k0;->c:I

    const/16 v5, 0x20

    if-eqz p7, :cond_4

    int-to-long v13, v12

    shl-long/2addr v13, v5

    const-wide v15, 0xffffffffL

    int-to-long v3, v1

    and-long/2addr v3, v15

    or-long/2addr v3, v13

    goto :goto_3

    :cond_4
    const-wide v15, 0xffffffffL

    int-to-long v3, v1

    shl-long/2addr v3, v5

    int-to-long v13, v12

    and-long/2addr v13, v15

    or-long/2addr v3, v13

    :goto_3
    if-nez p8, :cond_6

    if-nez p10, :cond_5

    goto :goto_4

    :cond_5
    move v14, v12

    goto :goto_5

    :cond_6
    :goto_4
    const/4 v14, 0x1

    .line 11
    :goto_5
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    move/from16 v17, v5

    .line 12
    iget-object v5, v1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 13
    iget-object v1, v1, Landroidx/collection/h3;->a:[J

    move-wide/from16 v18, v15

    .line 14
    array-length v15, v1

    add-int/lit8 v15, v15, -0x2

    const-wide/16 v20, 0x80

    const-wide/16 v22, 0xff

    const/16 v16, 0x7

    const-wide v24, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    move-object/from16 p1, v5

    if-ltz v15, :cond_a

    move/from16 p10, v12

    .line 15
    :goto_6
    aget-wide v12, v1, p10

    const/16 v26, 0x8

    not-long v5, v12

    shl-long v5, v5, v16

    and-long/2addr v5, v12

    and-long v5, v5, v24

    cmp-long v5, v5, v24

    if-eqz v5, :cond_9

    sub-int v5, p10, v15

    not-int v5, v5

    ushr-int/lit8 v5, v5, 0x1f

    rsub-int/lit8 v5, v5, 0x8

    const/4 v6, 0x0

    :goto_7
    if-ge v6, v5, :cond_8

    and-long v27, v12, v22

    cmp-long v27, v27, v20

    if-gez v27, :cond_7

    shl-int/lit8 v27, p10, 0x3

    add-int v27, v27, v6

    move-object/from16 v28, v1

    .line 16
    aget-object v1, p1, v27

    move/from16 v27, v6

    .line 17
    iget-object v6, v0, Landroidx/compose/foundation/lazy/layout/k0;->d:Landroidx/collection/s2;

    invoke-virtual {v6, v1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_7
    move-object/from16 v28, v1

    move/from16 v27, v6

    :goto_8
    shr-long v12, v12, v26

    add-int/lit8 v6, v27, 0x1

    move-object/from16 v1, v28

    goto :goto_7

    :cond_8
    move-object/from16 v28, v1

    move/from16 v1, v26

    if-ne v5, v1, :cond_b

    :goto_9
    move/from16 v12, p10

    goto :goto_a

    :cond_9
    move-object/from16 v28, v1

    move/from16 v1, v26

    goto :goto_9

    :goto_a
    if-eq v12, v15, :cond_b

    add-int/lit8 v5, v12, 0x1

    move/from16 p10, v5

    move-object/from16 v1, v28

    goto :goto_6

    :cond_a
    const/16 v1, 0x8

    .line 18
    :cond_b
    move-object v5, v8

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_b
    const/4 v12, -0x1

    if-ge v6, v5, :cond_1c

    .line 19
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 20
    check-cast v13, Landroidx/compose/foundation/lazy/layout/j1;

    .line 21
    iget-object v15, v0, Landroidx/compose/foundation/lazy/layout/k0;->d:Landroidx/collection/s2;

    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v15, v1}, Landroidx/collection/s2;->g0(Ljava/lang/Object;)Z

    .line 22
    invoke-direct {v0, v13}, Landroidx/compose/foundation/lazy/layout/k0;->g(Landroidx/compose/foundation/lazy/layout/j1;)Z

    move-result v1

    if-eqz v1, :cond_1b

    .line 23
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v15

    invoke-virtual {v1, v15}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v26, v1

    check-cast v26, Landroidx/compose/foundation/lazy/layout/k0$c;

    if-eqz v11, :cond_c

    .line 24
    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v11, v1}, Landroidx/compose/foundation/lazy/layout/w0;->h0(Ljava/lang/Object;)I

    move-result v1

    goto :goto_c

    :cond_c
    move v1, v12

    :goto_c
    if-ne v1, v12, :cond_d

    if-eqz v11, :cond_d

    const/4 v15, 0x1

    goto :goto_d

    :cond_d
    const/4 v15, 0x0

    :goto_d
    if-nez v26, :cond_13

    .line 25
    new-instance v12, Landroidx/compose/foundation/lazy/layout/k0$c;

    invoke-direct {v12, v0}, Landroidx/compose/foundation/lazy/layout/k0$c;-><init>(Landroidx/compose/foundation/lazy/layout/k0;)V

    const/16 v34, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x20

    move/from16 v30, p11

    move/from16 v31, p12

    move-object/from16 v28, p13

    move-object/from16 v29, p14

    move-object/from16 v26, v12

    move-object/from16 v27, v13

    .line 26
    invoke-static/range {v26 .. v34}, Landroidx/compose/foundation/lazy/layout/k0$c;->o(Landroidx/compose/foundation/lazy/layout/k0$c;Landroidx/compose/foundation/lazy/layout/j1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;IIIILjava/lang/Object;)V

    move/from16 v35, v5

    .line 27
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    move/from16 v36, v6

    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6, v12}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getIndex()I

    move-result v5

    if-eq v5, v1, :cond_f

    const/4 v5, -0x1

    if-eq v1, v5, :cond_f

    if-ge v1, v2, :cond_e

    .line 29
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_e

    .line 30
    :cond_e
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_e
    move/from16 v27, v2

    goto/16 :goto_16

    :cond_f
    const/4 v1, 0x0

    .line 31
    invoke-interface {v13, v1}, Landroidx/compose/foundation/lazy/layout/j1;->p(I)J

    move-result-wide v5

    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->h()Z

    move-result v1

    if-eqz v1, :cond_10

    and-long v5, v5, v18

    :goto_f
    long-to-int v1, v5

    goto :goto_10

    :cond_10
    shr-long v5, v5, v17

    goto :goto_f

    .line 32
    :goto_10
    invoke-direct {v0, v13, v1, v12}, Landroidx/compose/foundation/lazy/layout/k0;->k(Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;)V

    if-eqz v15, :cond_12

    .line 33
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v1

    .line 34
    array-length v5, v1

    const/4 v6, 0x0

    :goto_11
    if-ge v6, v5, :cond_12

    aget-object v12, v1, v6

    if-eqz v12, :cond_11

    .line 35
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/layout/f0;->m()V

    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_11
    add-int/lit8 v6, v6, 0x1

    goto :goto_11

    .line 36
    :cond_12
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_e

    :cond_13
    move/from16 v35, v5

    move/from16 v36, v6

    if-eqz v14, :cond_1a

    const/16 v34, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x20

    move/from16 v30, p11

    move/from16 v31, p12

    move-object/from16 v28, p13

    move-object/from16 v29, p14

    move-object/from16 v27, v13

    .line 37
    invoke-static/range {v26 .. v34}, Landroidx/compose/foundation/lazy/layout/k0$c;->o(Landroidx/compose/foundation/lazy/layout/k0$c;Landroidx/compose/foundation/lazy/layout/j1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;IIIILjava/lang/Object;)V

    .line 38
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v1

    .line 39
    array-length v5, v1

    const/4 v6, 0x0

    :goto_12
    if-ge v6, v5, :cond_16

    aget-object v12, v1, v6

    move-object/from16 p10, v1

    move/from16 v27, v2

    if-eqz v12, :cond_14

    .line 40
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    move-result-wide v1

    sget-object v28, Landroidx/compose/foundation/lazy/layout/f0;->s:Landroidx/compose/foundation/lazy/layout/f0$a;

    invoke-virtual/range {v28 .. v28}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v28, v5

    move/from16 v29, v6

    .line 41
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/f0;->c()J

    move-result-wide v5

    .line 42
    invoke-static {v1, v2, v5, v6}, Landroidx/compose/ui/unit/r;->k(JJ)Z

    move-result v1

    if-nez v1, :cond_15

    .line 43
    invoke-virtual {v12}, Landroidx/compose/foundation/lazy/layout/f0;->x()J

    move-result-wide v1

    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/unit/r;->s(JJ)J

    move-result-wide v1

    invoke-virtual {v12, v1, v2}, Landroidx/compose/foundation/lazy/layout/f0;->O(J)V

    goto :goto_13

    :cond_14
    move/from16 v28, v5

    move/from16 v29, v6

    :cond_15
    :goto_13
    add-int/lit8 v6, v29, 0x1

    move-object/from16 v1, p10

    move/from16 v2, v27

    move/from16 v5, v28

    goto :goto_12

    :cond_16
    move/from16 v27, v2

    if-eqz v15, :cond_19

    .line 44
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v1

    .line 45
    array-length v2, v1

    const/4 v5, 0x0

    :goto_14
    if-ge v5, v2, :cond_19

    aget-object v6, v1, v5

    if-eqz v6, :cond_18

    .line 46
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    move-result v12

    if-eqz v12, :cond_17

    .line 47
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    invoke-interface {v12, v6}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 48
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/k0;->j:Landroidx/compose/ui/node/t;

    if-eqz v12, :cond_17

    invoke-static {v12}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    :cond_17
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/layout/f0;->m()V

    :cond_18
    add-int/lit8 v5, v5, 0x1

    goto :goto_14

    :cond_19
    const/4 v1, 0x0

    .line 50
    invoke-direct {v0, v13, v1}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    goto :goto_15

    :cond_1a
    move/from16 v27, v2

    .line 51
    :goto_15
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_16

    :cond_1b
    move/from16 v27, v2

    move/from16 v35, v5

    move/from16 v36, v6

    .line 52
    invoke-interface {v13}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/compose/foundation/lazy/layout/k0;->o(Ljava/lang/Object;)V

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    :goto_16
    add-int/lit8 v6, v36, 0x1

    move/from16 v2, v27

    move/from16 v5, v35

    const/16 v1, 0x8

    goto/16 :goto_b

    .line 53
    :cond_1c
    new-array v6, v10, [I

    if-eqz v14, :cond_22

    if-eqz v11, :cond_22

    .line 54
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1f

    .line 55
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    .line 56
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_1d

    new-instance v2, Landroidx/compose/foundation/lazy/layout/k0$f;

    invoke-direct {v2, v11}, Landroidx/compose/foundation/lazy/layout/k0$f;-><init>(Landroidx/compose/foundation/lazy/layout/w0;)V

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 57
    :cond_1d
    iget-object v12, v0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    .line 58
    move-object v1, v12

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v13

    const/4 v15, 0x0

    :goto_17
    if-ge v15, v13, :cond_1e

    .line 59
    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 60
    check-cast v1, Landroidx/compose/foundation/lazy/layout/j1;

    .line 61
    invoke-direct {v0, v6, v1}, Landroidx/compose/foundation/lazy/layout/k0;->s([ILandroidx/compose/foundation/lazy/layout/j1;)I

    move-result v2

    sub-int v2, p11, v2

    const/4 v5, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x4

    move-object/from16 v28, v6

    const/16 v6, 0x8

    .line 62
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/k0;->l(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;ILjava/lang/Object;)V

    const/4 v2, 0x0

    .line 63
    invoke-direct {v0, v1, v2}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v6, v28

    goto :goto_17

    :cond_1e
    move-object/from16 v28, v6

    const/16 v6, 0x8

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x6

    const/16 v33, 0x0

    .line 64
    invoke-static/range {v28 .. v33}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    move-object/from16 v12, v28

    goto :goto_18

    :cond_1f
    move-object v12, v6

    const/16 v6, 0x8

    .line 65
    :goto_18
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_23

    .line 66
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    .line 67
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_20

    new-instance v2, Landroidx/compose/foundation/lazy/layout/k0$d;

    invoke-direct {v2, v11}, Landroidx/compose/foundation/lazy/layout/k0$d;-><init>(Landroidx/compose/foundation/lazy/layout/w0;)V

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 68
    :cond_20
    iget-object v13, v0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    .line 69
    move-object v1, v13

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v15

    const/4 v1, 0x0

    :goto_19
    if-ge v1, v15, :cond_21

    .line 70
    invoke-interface {v13, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    .line 71
    check-cast v2, Landroidx/compose/foundation/lazy/layout/j1;

    .line 72
    invoke-direct {v0, v12, v2}, Landroidx/compose/foundation/lazy/layout/k0;->s([ILandroidx/compose/foundation/lazy/layout/j1;)I

    move-result v3

    add-int v3, p12, v3

    .line 73
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/layout/j1;->n()I

    move-result v4

    sub-int/2addr v3, v4

    const/4 v5, 0x0

    move v4, v1

    move-object v1, v2

    move v2, v3

    const/4 v3, 0x0

    move/from16 v17, v4

    const/4 v4, 0x4

    .line 74
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/k0;->l(Landroidx/compose/foundation/lazy/layout/k0;Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;ILjava/lang/Object;)V

    const/4 v2, 0x0

    .line 75
    invoke-direct {v0, v1, v2}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    add-int/lit8 v1, v17, 0x1

    goto :goto_19

    :cond_21
    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x6

    const/16 v33, 0x0

    move-object/from16 v28, v12

    .line 76
    invoke-static/range {v28 .. v33}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    goto :goto_1a

    :cond_22
    move-object v12, v6

    const/16 v6, 0x8

    .line 77
    :cond_23
    :goto_1a
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->d:Landroidx/collection/s2;

    .line 78
    iget-object v2, v1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 79
    iget-object v1, v1, Landroidx/collection/j3;->a:[J

    .line 80
    array-length v3, v1

    add-int/lit8 v3, v3, -0x2

    if-ltz v3, :cond_37

    const/4 v4, 0x0

    :goto_1b
    move/from16 v26, v6

    .line 81
    aget-wide v6, v1, v4

    move-object v13, v1

    move-object v5, v2

    not-long v1, v6

    shl-long v1, v1, v16

    and-long/2addr v1, v6

    and-long v1, v1, v24

    cmp-long v1, v1, v24

    if-eqz v1, :cond_36

    sub-int v1, v4, v3

    not-int v1, v1

    ushr-int/lit8 v1, v1, 0x1f

    rsub-int/lit8 v1, v1, 0x8

    const/4 v2, 0x0

    :goto_1c
    if-ge v2, v1, :cond_35

    and-long v17, v6, v22

    cmp-long v15, v17, v20

    if-gez v15, :cond_34

    shl-int/lit8 v15, v4, 0x3

    add-int/2addr v15, v2

    .line 82
    aget-object v15, v5, v15

    move/from16 v17, v2

    .line 83
    iget-object v2, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    invoke-virtual {v2, v15}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/foundation/lazy/layout/k0$c;

    if-nez v2, :cond_24

    goto/16 :goto_22

    :cond_24
    move-object/from16 p1, v5

    .line 84
    invoke-interface {v9, v15}, Landroidx/compose/foundation/lazy/layout/w0;->h0(Ljava/lang/Object;)I

    move-result v5

    move-wide/from16 v18, v6

    .line 85
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0$c;->h()I

    move-result v6

    invoke-static {v10, v6}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/compose/foundation/lazy/layout/k0$c;->m(I)V

    .line 86
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0$c;->h()I

    move-result v6

    sub-int v6, v10, v6

    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0$c;->e()I

    move-result v7

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/compose/foundation/lazy/layout/k0$c;->l(I)V

    const/4 v6, -0x1

    if-ne v5, v6, :cond_2e

    .line 87
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v5

    .line 88
    array-length v7, v5

    const/4 v6, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    :goto_1d
    if-ge v6, v7, :cond_2c

    move-object/from16 v35, v2

    aget-object v2, v5, v6

    add-int/lit8 v29, v28, 0x1

    if-eqz v2, :cond_2a

    .line 89
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    move-result v30

    if-eqz v30, :cond_25

    .line 90
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v30, v5

    const/16 v27, 0x1

    goto :goto_1f

    .line 91
    :cond_25
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->z()Z

    move-result v30

    const/16 v31, 0x0

    if-eqz v30, :cond_26

    .line 92
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->D()V

    .line 93
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v30

    aput-object v31, v30, v28

    move-object/from16 v30, v5

    .line 94
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 95
    iget-object v2, v0, Landroidx/compose/foundation/lazy/layout/k0;->j:Landroidx/compose/ui/node/t;

    if-eqz v2, :cond_2b

    invoke-static {v2}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_1f

    :cond_26
    move-object/from16 v30, v5

    .line 96
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->t()Landroidx/compose/ui/graphics/layer/c;

    move-result-object v5

    if-eqz v5, :cond_27

    .line 97
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->n()V

    .line 98
    :cond_27
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->A()Z

    move-result v5

    if-eqz v5, :cond_29

    .line 99
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->i:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    iget-object v2, v0, Landroidx/compose/foundation/lazy/layout/k0;->j:Landroidx/compose/ui/node/t;

    if-eqz v2, :cond_28

    invoke-static {v2}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_28
    const/16 v27, 0x1

    goto :goto_1e

    .line 101
    :cond_29
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/f0;->D()V

    .line 102
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v2

    aput-object v31, v2, v28

    :goto_1e
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_1f

    :cond_2a
    move-object/from16 v30, v5

    :cond_2b
    :goto_1f
    add-int/lit8 v6, v6, 0x1

    move/from16 v28, v29

    move-object/from16 v5, v30

    move-object/from16 v2, v35

    goto :goto_1d

    :cond_2c
    if-nez v27, :cond_2d

    .line 103
    invoke-direct {v0, v15}, Landroidx/compose/foundation/lazy/layout/k0;->o(Ljava/lang/Object;)V

    :cond_2d
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto/16 :goto_23

    :cond_2e
    move-object/from16 v35, v2

    .line 104
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->c()Landroidx/compose/ui/unit/c;

    move-result-object v2

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroidx/compose/ui/unit/c;->x()J

    move-result-wide v31

    .line 105
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->e()I

    move-result v29

    .line 106
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->h()I

    move-result v30

    move-object/from16 v27, p6

    move/from16 v28, v5

    .line 107
    invoke-virtual/range {v27 .. v32}, Landroidx/compose/foundation/lazy/layout/m1;->a(IIIJ)Landroidx/compose/foundation/lazy/layout/j1;

    move-result-object v2

    move/from16 v6, v28

    const/4 v5, 0x1

    .line 108
    invoke-interface {v2, v5}, Landroidx/compose/foundation/lazy/layout/j1;->f(Z)V

    .line 109
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->b()[Landroidx/compose/foundation/lazy/layout/f0;

    move-result-object v7

    .line 110
    array-length v5, v7

    move-object/from16 v36, v2

    const/4 v2, 0x0

    :goto_20
    if-ge v2, v5, :cond_31

    aget-object v27, v7, v2

    move/from16 v28, v2

    if-eqz v27, :cond_2f

    .line 111
    invoke-virtual/range {v27 .. v27}, Landroidx/compose/foundation/lazy/layout/f0;->B()Z

    move-result v2

    move/from16 v27, v5

    const/4 v5, 0x1

    if-ne v2, v5, :cond_30

    goto :goto_21

    :cond_2f
    move/from16 v27, v5

    :cond_30
    add-int/lit8 v2, v28, 0x1

    move/from16 v5, v27

    goto :goto_20

    :cond_31
    if-eqz v11, :cond_32

    .line 112
    invoke-interface {v11, v15}, Landroidx/compose/foundation/lazy/layout/w0;->h0(Ljava/lang/Object;)I

    move-result v2

    if-ne v6, v2, :cond_32

    .line 113
    invoke-direct {v0, v15}, Landroidx/compose/foundation/lazy/layout/k0;->o(Ljava/lang/Object;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_23

    .line 114
    :cond_32
    :goto_21
    invoke-virtual/range {v35 .. v35}, Landroidx/compose/foundation/lazy/layout/k0$c;->d()I

    move-result v41

    move/from16 v39, p11

    move/from16 v40, p12

    move-object/from16 v37, p13

    move-object/from16 v38, p14

    .line 115
    invoke-virtual/range {v35 .. v41}, Landroidx/compose/foundation/lazy/layout/k0$c;->n(Landroidx/compose/foundation/lazy/layout/j1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;III)V

    move-object/from16 v2, v36

    .line 116
    iget v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->c:I

    if-ge v6, v5, :cond_33

    .line 117
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_23

    .line 118
    :cond_33
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_23

    :cond_34
    move/from16 v17, v2

    :goto_22
    move-object/from16 p1, v5

    move-wide/from16 v18, v6

    :goto_23
    shr-long v6, v18, v26

    add-int/lit8 v2, v17, 0x1

    move-object/from16 v5, p1

    goto/16 :goto_1c

    :cond_35
    move-object/from16 p1, v5

    move/from16 v6, v26

    if-ne v1, v6, :cond_37

    goto :goto_24

    :cond_36
    move-object/from16 p1, v5

    move/from16 v6, v26

    :goto_24
    if-eq v4, v3, :cond_37

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v2, p1

    move-object v1, v13

    goto/16 :goto_1b

    .line 119
    :cond_37
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3c

    .line 120
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    .line 121
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_38

    new-instance v2, Landroidx/compose/foundation/lazy/layout/k0$g;

    invoke-direct {v2, v9}, Landroidx/compose/foundation/lazy/layout/k0$g;-><init>(Landroidx/compose/foundation/lazy/layout/w0;)V

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 122
    :cond_38
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    .line 123
    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_25
    if-ge v3, v2, :cond_3b

    .line 124
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 125
    check-cast v4, Landroidx/compose/foundation/lazy/layout/j1;

    .line 126
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    invoke-interface {v4}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    check-cast v5, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 127
    invoke-direct {v0, v12, v4}, Landroidx/compose/foundation/lazy/layout/k0;->s([ILandroidx/compose/foundation/lazy/layout/j1;)I

    move-result v6

    if-eqz p8, :cond_39

    .line 128
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/foundation/lazy/layout/j1;

    invoke-direct {v0, v7}, Landroidx/compose/foundation/lazy/layout/k0;->h(Landroidx/compose/foundation/lazy/layout/j1;)I

    move-result v7

    goto :goto_26

    .line 129
    :cond_39
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/k0$c;->g()I

    move-result v7

    :goto_26
    sub-int/2addr v7, v6

    .line 130
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/k0$c;->d()I

    move-result v5

    move/from16 v6, p2

    move/from16 v10, p3

    .line 131
    invoke-interface {v4, v7, v5, v6, v10}, Landroidx/compose/foundation/lazy/layout/j1;->k(IIII)V

    if-eqz v14, :cond_3a

    const/4 v5, 0x1

    .line 132
    invoke-direct {v0, v4, v5}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    :cond_3a
    add-int/lit8 v3, v3, 0x1

    goto :goto_25

    :cond_3b
    move/from16 v6, p2

    move/from16 v10, p3

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    const/4 v5, 0x0

    move/from16 p10, v1

    move/from16 p11, v2

    move/from16 p9, v3

    move/from16 p12, v4

    move-object/from16 p13, v5

    move-object/from16 p8, v12

    .line 133
    invoke-static/range {p8 .. p13}, Lkotlin/collections/ArraysKt;->T1([IIIIILjava/lang/Object;)V

    goto :goto_27

    :cond_3c
    move/from16 v6, p2

    move/from16 v10, p3

    .line 134
    :goto_27
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3f

    .line 135
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    .line 136
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_3d

    new-instance v2, Landroidx/compose/foundation/lazy/layout/k0$e;

    invoke-direct {v2, v9}, Landroidx/compose/foundation/lazy/layout/k0$e;-><init>(Landroidx/compose/foundation/lazy/layout/w0;)V

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->r0(Ljava/util/List;Ljava/util/Comparator;)V

    .line 137
    :cond_3d
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    .line 138
    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_28
    if-ge v3, v2, :cond_3f

    .line 139
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 140
    check-cast v4, Landroidx/compose/foundation/lazy/layout/j1;

    .line 141
    iget-object v5, v0, Landroidx/compose/foundation/lazy/layout/k0;->a:Landroidx/collection/r2;

    invoke-interface {v4}, Landroidx/compose/foundation/lazy/layout/j1;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    check-cast v5, Landroidx/compose/foundation/lazy/layout/k0$c;

    .line 142
    invoke-direct {v0, v12, v4}, Landroidx/compose/foundation/lazy/layout/k0;->s([ILandroidx/compose/foundation/lazy/layout/j1;)I

    move-result v7

    .line 143
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/k0$c;->f()I

    move-result v9

    invoke-interface {v4}, Landroidx/compose/foundation/lazy/layout/j1;->n()I

    move-result v11

    sub-int/2addr v9, v11

    add-int/2addr v9, v7

    .line 144
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/layout/k0$c;->d()I

    move-result v5

    .line 145
    invoke-interface {v4, v9, v5, v6, v10}, Landroidx/compose/foundation/lazy/layout/j1;->k(IIII)V

    const/4 v5, 0x1

    if-eqz v14, :cond_3e

    .line 146
    invoke-direct {v0, v4, v5}, Landroidx/compose/foundation/lazy/layout/k0;->q(Landroidx/compose/foundation/lazy/layout/j1;Z)V

    :cond_3e
    add-int/lit8 v3, v3, 0x1

    goto :goto_28

    .line 147
    :cond_3f
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->t1(Ljava/util/List;)V

    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    check-cast v1, Ljava/util/Collection;

    const/4 v2, 0x0

    invoke-interface {v8, v2, v1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    .line 148
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v8, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 149
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->e:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 150
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 151
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->g:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 152
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->h:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 153
    iget-object v1, v0, Landroidx/compose/foundation/lazy/layout/k0;->d:Landroidx/collection/s2;

    invoke-virtual {v1}, Landroidx/collection/s2;->L()V

    return-void
.end method

.method public final p()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/k0;->n()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->b:Landroidx/compose/foundation/lazy/layout/w0;

    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Landroidx/compose/foundation/lazy/layout/k0;->c:I

    .line 10
    return-void
.end method
