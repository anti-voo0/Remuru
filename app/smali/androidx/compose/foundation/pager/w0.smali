.class public final Landroidx/compose/foundation/pager/w0;
.super Ljava/lang/Object;
.source "PagerMeasure.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,724:1\n720#1,4:733\n720#1,4:737\n720#1,4:741\n720#1,4:745\n720#1,4:749\n720#1,4:753\n720#1,4:795\n97#2,4:725\n97#2,4:729\n97#2,4:757\n51#2,4:822\n97#2,4:826\n35#3,5:761\n35#3,5:766\n231#3,2:771\n35#3,5:773\n233#3:778\n231#3,2:779\n35#3,5:781\n233#3:786\n231#3,2:787\n35#3,5:789\n233#3:794\n35#3,5:799\n35#3,5:804\n169#3,12:809\n35#3,5:830\n35#3,5:835\n35#3,5:840\n35#3,5:845\n1#4:821\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n*L\n76#1:733,4\n145#1:737,4\n166#1:741,4\n188#1:745,4\n227#1:749,4\n252#1:753,4\n467#1:795,4\n70#1:725,4\n71#1:729,4\n310#1:757,4\n648#1:822,4\n656#1:826,4\n358#1:761,5\n384#1:766,5\n421#1:771,2\n421#1:773,5\n421#1:778\n428#1:779,2\n428#1:781,5\n428#1:786\n432#1:787,2\n432#1:789,5\n432#1:794\n529#1:799,5\n554#1:804,5\n573#1:809,12\n694#1:830,5\n701#1:835,5\n707#1:840,5\n485#1:845,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u001a\u008a\u0002\u0010.\u001a\u00020-*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0008\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2/\u0010)\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$\u00a2\u0006\u0002\u0008\'\u0012\u0004\u0012\u00020(0#2\u0012\u0010,\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0\u00190*H\u0000\u00a2\u0006\u0004\u0008.\u0010/\u001aO\u00104\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002020$H\u0002\u00a2\u0006\u0004\u00084\u00105\u001aG\u00107\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u0006\u00106\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002020$H\u0002\u00a2\u0006\u0004\u00087\u00108\u001aO\u0010<\u001a\u0004\u0018\u0001022\u0006\u00109\u001a\u00020\u00012\u000c\u0010:\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008<\u0010=\u001a{\u0010B\u001a\u000202*\u00020\u00002\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00012\u0012\u0010,\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020+0\u00190*H\u0002\u00a2\u0006\u0004\u0008B\u0010C\u001a\u0093\u0001\u0010M\u001a\u0008\u0012\u0004\u0012\u0002020L*\u00020\u00002\u000c\u0010D\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u000c\u0010E\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u000c\u0010F\u001a\u0008\u0012\u0004\u0012\u0002020\u00192\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00012\u0006\u0010K\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0008\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008M\u0010N\u001a\u001e\u0010R\u001a\u00020&2\u000c\u0010Q\u001a\u0008\u0012\u0004\u0012\u00020P0OH\u0082\u0008\u00a2\u0006\u0004\u0008R\u0010S\"\u0014\u0010W\u001a\u00020T8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008U\u0010V\"\u0014\u0010Y\u001a\u00020T8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008X\u0010V\u00a8\u0006Z"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/g1;",
        "",
        "pageCount",
        "Landroidx/compose/foundation/pager/q0;",
        "pagerItemProvider",
        "mainAxisAvailableSize",
        "beforeContentPadding",
        "afterContentPadding",
        "spaceBetweenPages",
        "currentPage",
        "currentPageOffset",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "",
        "reverseLayout",
        "Landroidx/compose/ui/unit/r;",
        "visualPageOffset",
        "pageAvailableSize",
        "beyondViewportPageCount",
        "",
        "pinnedPages",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "snapPosition",
        "Landroidx/compose/foundation/lazy/layout/a3;",
        "placementScopeInvalidator",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Lkotlin/Function3;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "Landroidx/compose/ui/layout/g1;",
        "layout",
        "Landroidx/collection/a2;",
        "Landroidx/compose/ui/layout/t2;",
        "placeablesCache",
        "Landroidx/compose/foundation/pager/z0;",
        "m",
        "(Landroidx/compose/foundation/lazy/layout/g1;ILandroidx/compose/foundation/pager/q0;IIIIIIJLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$b;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/e5;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function3;Landroidx/collection/a2;)Landroidx/compose/foundation/pager/z0;",
        "currentLastPage",
        "pagesCount",
        "Landroidx/compose/foundation/pager/n;",
        "getAndMeasure",
        "i",
        "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
        "currentFirstPage",
        "j",
        "(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;",
        "viewportSize",
        "visiblePagesInfo",
        "itemSize",
        "f",
        "(ILjava/util/List;IIILandroidx/compose/foundation/gestures/snapping/o;I)Landroidx/compose/foundation/pager/n;",
        "index",
        "childConstraints",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "l",
        "(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;",
        "pages",
        "extraPagesBefore",
        "extraPagesAfter",
        "layoutWidth",
        "layoutHeight",
        "finalMainAxisOffset",
        "maxOffset",
        "pagesScrollOffset",
        "",
        "g",
        "(Landroidx/compose/foundation/lazy/layout/g1;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/unit/e;II)Ljava/util/List;",
        "Lkotlin/Function0;",
        "",
        "generateMsg",
        "k",
        "(Lkotlin/jvm/functions/Function0;)V",
        "",
        "a",
        "F",
        "MinPageOffset",
        "b",
        "MaxPageOffset",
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
        "SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,724:1\n720#1,4:733\n720#1,4:737\n720#1,4:741\n720#1,4:745\n720#1,4:749\n720#1,4:753\n720#1,4:795\n97#2,4:725\n97#2,4:729\n97#2,4:757\n51#2,4:822\n97#2,4:826\n35#3,5:761\n35#3,5:766\n231#3,2:771\n35#3,5:773\n233#3:778\n231#3,2:779\n35#3,5:781\n233#3:786\n231#3,2:787\n35#3,5:789\n233#3:794\n35#3,5:799\n35#3,5:804\n169#3,12:809\n35#3,5:830\n35#3,5:835\n35#3,5:840\n35#3,5:845\n1#4:821\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n*L\n76#1:733,4\n145#1:737,4\n166#1:741,4\n188#1:745,4\n227#1:749,4\n252#1:753,4\n467#1:795,4\n70#1:725,4\n71#1:729,4\n310#1:757,4\n648#1:822,4\n656#1:826,4\n358#1:761,5\n384#1:766,5\n421#1:771,2\n421#1:773,5\n421#1:778\n428#1:779,2\n428#1:781,5\n428#1:786\n432#1:787,2\n432#1:789,5\n432#1:794\n529#1:799,5\n554#1:804,5\n573#1:809,12\n694#1:830,5\n701#1:835,5\n707#1:840,5\n485#1:845,5\n*E\n"
    }
.end annotation


# static fields
.field public static final a:F = -0.5f

.field public static final b:F = 0.5f


# direct methods
.method public static a(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/foundation/pager/w0;->n(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/runtime/e5;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/pager/w0;->p(Landroidx/compose/runtime/e5;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/foundation/pager/w0;->o(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/w0;->q(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(ILjava/util/List;IIILandroidx/compose/foundation/gestures/snapping/o;I)Landroidx/compose/foundation/pager/n;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;III",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "I)",
            "Landroidx/compose/foundation/pager/n;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Landroidx/compose/foundation/pager/n;

    .line 17
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/n;->b()I

    .line 20
    move-result v6

    .line 21
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 24
    move-result v7

    .line 25
    move v2, p0

    .line 26
    move v3, p2

    .line 27
    move/from16 v4, p3

    .line 29
    move/from16 v5, p4

    .line 31
    move-object/from16 v8, p5

    .line 33
    move/from16 v9, p6

    .line 35
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/gestures/snapping/p;->a(IIIIIILandroidx/compose/foundation/gestures/snapping/o;I)F

    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 42
    move-result v1

    .line 43
    neg-float v1, v1

    .line 44
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 47
    move-result v9

    .line 48
    const/4 v2, 0x1

    .line 49
    if-gt v2, v9, :cond_2

    .line 51
    move v10, v2

    .line 52
    :goto_0
    invoke-interface {p1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v11

    .line 56
    move-object v2, v11

    .line 57
    check-cast v2, Landroidx/compose/foundation/pager/n;

    .line 59
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/n;->b()I

    .line 62
    move-result v12

    .line 63
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/n;->getIndex()I

    .line 66
    move-result v7

    .line 67
    move v3, p0

    .line 68
    move v5, p2

    .line 69
    move/from16 v6, p3

    .line 71
    move/from16 v4, p4

    .line 73
    move-object/from16 v2, p5

    .line 75
    move/from16 v8, p6

    .line 77
    invoke-interface/range {v2 .. v8}, Landroidx/compose/foundation/gestures/snapping/o;->a(IIIIII)I

    .line 80
    move-result v7

    .line 81
    int-to-float v2, v7

    .line 82
    int-to-float v3, v12

    .line 83
    sub-float/2addr v3, v2

    .line 84
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 87
    move-result v2

    .line 88
    neg-float v2, v2

    .line 89
    invoke-static {v1, v2}, Ljava/lang/Float;->compare(FF)I

    .line 92
    move-result v3

    .line 93
    if-gez v3, :cond_1

    .line 95
    move v1, v2

    .line 96
    move-object v0, v11

    .line 97
    :cond_1
    if-eq v10, v9, :cond_2

    .line 99
    add-int/lit8 v10, v10, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    move-object p0, v0

    .line 103
    :goto_1
    check-cast p0, Landroidx/compose/foundation/pager/n;

    .line 105
    return-object p0
.end method

.method private static final g(Landroidx/compose/foundation/lazy/layout/g1;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/unit/e;II)Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/g1;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;IIIII",
            "Landroidx/compose/foundation/gestures/u3;",
            "Z",
            "Landroidx/compose/ui/unit/e;",
            "II)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    move/from16 v3, p4

    .line 9
    move/from16 v4, p5

    .line 11
    move/from16 v5, p8

    .line 13
    move-object/from16 v6, p9

    .line 15
    move/from16 v7, p10

    .line 17
    move/from16 v8, p12

    .line 19
    add-int v9, p13, v8

    .line 21
    sget-object v10, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 23
    if-ne v6, v10, :cond_0

    .line 25
    move v12, v4

    .line 26
    :goto_0
    move/from16 v10, p7

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    move v12, v3

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-static {v12, v10}, Ljava/lang/Math;->min(II)I

    .line 34
    move-result v10

    .line 35
    const/4 v11, 0x0

    .line 36
    const/4 v13, 0x1

    .line 37
    move/from16 v14, p6

    .line 39
    if-ge v14, v10, :cond_1

    .line 41
    move v10, v13

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    move v10, v11

    .line 44
    :goto_2
    if-eqz v10, :cond_3

    .line 46
    if-nez v5, :cond_2

    .line 48
    move v14, v13

    .line 49
    goto :goto_3

    .line 50
    :cond_2
    move v14, v11

    .line 51
    :goto_3
    if-nez v14, :cond_3

    .line 53
    new-instance v14, Ljava/lang/StringBuilder;

    .line 55
    const-string v15, "non-zero pagesScrollOffset="

    .line 57
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object v14

    .line 67
    invoke-static {v14}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 70
    :cond_3
    new-instance v14, Ljava/util/ArrayList;

    .line 72
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    move-result v15

    .line 76
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 79
    move-result v16

    .line 80
    add-int v16, v16, v15

    .line 82
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 85
    move-result v15

    .line 86
    add-int v15, v15, v16

    .line 88
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 91
    if-eqz v10, :cond_c

    .line 93
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_4

    .line 99
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_4

    .line 105
    goto :goto_4

    .line 106
    :cond_4
    move v13, v11

    .line 107
    :goto_4
    if-nez v13, :cond_5

    .line 109
    const-string v1, "No extra pages"

    .line 111
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 114
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 117
    move-result v1

    .line 118
    new-array v13, v1, [I

    .line 120
    :goto_5
    if-ge v11, v1, :cond_6

    .line 122
    aput p13, v13, v11

    .line 124
    add-int/lit8 v11, v11, 0x1

    .line 126
    goto :goto_5

    .line 127
    :cond_6
    new-array v15, v1, [I

    .line 129
    sget-object v2, Landroidx/compose/foundation/layout/t$a;->a:Landroidx/compose/foundation/layout/t$a;

    .line 131
    move-object/from16 v5, p0

    .line 133
    invoke-interface {v5, v8}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 136
    move-result v5

    .line 137
    invoke-virtual {v2, v5}, Landroidx/compose/foundation/layout/t$a;->r(F)Landroidx/compose/foundation/layout/t$f;

    .line 140
    move-result-object v2

    .line 141
    sget-object v5, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 143
    if-ne v6, v5, :cond_7

    .line 145
    check-cast v2, Landroidx/compose/foundation/layout/t$j;

    .line 147
    move-object/from16 v11, p11

    .line 149
    invoke-virtual {v2, v11, v12, v13, v15}, Landroidx/compose/foundation/layout/t$j;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 152
    move-object v6, v14

    .line 153
    goto :goto_6

    .line 154
    :cond_7
    move-object/from16 v11, p11

    .line 156
    move-object v5, v14

    .line 157
    sget-object v14, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 159
    move-object v10, v2

    .line 160
    check-cast v10, Landroidx/compose/foundation/layout/t$j;

    .line 162
    move-object v6, v5

    .line 163
    invoke-virtual/range {v10 .. v15}, Landroidx/compose/foundation/layout/t$j;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 166
    :goto_6
    invoke-static {v15}, Lkotlin/collections/ArraysKt;->De([I)Lkotlin/ranges/IntRange;

    .line 169
    move-result-object v2

    .line 170
    if-nez v7, :cond_8

    .line 172
    goto :goto_7

    .line 173
    :cond_8
    invoke-static {v2}, Lkotlin/ranges/RangesKt;->q1(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;

    .line 176
    move-result-object v2

    .line 177
    :goto_7
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->j()I

    .line 180
    move-result v5

    .line 181
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->l()I

    .line 184
    move-result v8

    .line 185
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->m()I

    .line 188
    move-result v2

    .line 189
    if-lez v2, :cond_9

    .line 191
    if-le v5, v8, :cond_a

    .line 193
    :cond_9
    if-gez v2, :cond_f

    .line 195
    if-gt v8, v5, :cond_f

    .line 197
    :cond_a
    :goto_8
    aget v9, v15, v5

    .line 199
    invoke-static {v5, v7, v1}, Landroidx/compose/foundation/pager/w0;->h(IZI)I

    .line 202
    move-result v10

    .line 203
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 206
    move-result-object v10

    .line 207
    check-cast v10, Landroidx/compose/foundation/pager/n;

    .line 209
    if-eqz v7, :cond_b

    .line 211
    sub-int v9, v12, v9

    .line 213
    invoke-virtual {v10}, Landroidx/compose/foundation/pager/n;->g()I

    .line 216
    move-result v11

    .line 217
    sub-int/2addr v9, v11

    .line 218
    :cond_b
    invoke-virtual {v10, v9, v3, v4}, Landroidx/compose/foundation/pager/n;->i(III)V

    .line 221
    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    if-eq v5, v8, :cond_f

    .line 226
    add-int/2addr v5, v2

    .line 227
    goto :goto_8

    .line 228
    :cond_c
    move-object v6, v14

    .line 229
    move-object v7, v1

    .line 230
    check-cast v7, Ljava/util/Collection;

    .line 232
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 235
    move-result v7

    .line 236
    move v10, v5

    .line 237
    move v8, v11

    .line 238
    :goto_9
    if-ge v8, v7, :cond_d

    .line 240
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 243
    move-result-object v12

    .line 244
    check-cast v12, Landroidx/compose/foundation/pager/n;

    .line 246
    sub-int/2addr v10, v9

    .line 247
    invoke-virtual {v12, v10, v3, v4}, Landroidx/compose/foundation/pager/n;->i(III)V

    .line 250
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    add-int/lit8 v8, v8, 0x1

    .line 255
    goto :goto_9

    .line 256
    :cond_d
    move-object v1, v0

    .line 257
    check-cast v1, Ljava/util/Collection;

    .line 259
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 262
    move-result v1

    .line 263
    move v7, v11

    .line 264
    :goto_a
    if-ge v7, v1, :cond_e

    .line 266
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    move-result-object v8

    .line 270
    check-cast v8, Landroidx/compose/foundation/pager/n;

    .line 272
    invoke-virtual {v8, v5, v3, v4}, Landroidx/compose/foundation/pager/n;->i(III)V

    .line 275
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 278
    add-int/2addr v5, v9

    .line 279
    add-int/lit8 v7, v7, 0x1

    .line 281
    goto :goto_a

    .line 282
    :cond_e
    move-object v0, v2

    .line 283
    check-cast v0, Ljava/util/Collection;

    .line 285
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 288
    move-result v0

    .line 289
    :goto_b
    if-ge v11, v0, :cond_f

    .line 291
    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 294
    move-result-object v1

    .line 295
    check-cast v1, Landroidx/compose/foundation/pager/n;

    .line 297
    invoke-virtual {v1, v5, v3, v4}, Landroidx/compose/foundation/pager/n;->i(III)V

    .line 300
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    add-int/2addr v5, v9

    .line 304
    add-int/lit8 v11, v11, 0x1

    .line 306
    goto :goto_b

    .line 307
    :cond_f
    return-object v6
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

.method private static final i(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Landroidx/compose/foundation/pager/n;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sub-int v0, p1, p0

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 8
    move-result p2

    .line 9
    add-int/2addr p2, p0

    .line 10
    add-int/lit8 p0, p0, 0x1

    .line 12
    const/4 v0, 0x0

    .line 13
    if-gt p0, p2, :cond_1

    .line 15
    :goto_0
    if-nez v0, :cond_0

    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    move-result-object v1

    .line 26
    invoke-interface {p4, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    if-eq p0, p2, :cond_1

    .line 35
    add-int/lit8 p0, p0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move-object p0, p3

    .line 39
    check-cast p0, Ljava/util/Collection;

    .line 41
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 44
    move-result p0

    .line 45
    const/4 v1, 0x0

    .line 46
    :goto_1
    if-ge v1, p0, :cond_4

    .line 48
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/lang/Number;

    .line 54
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 57
    move-result v2

    .line 58
    add-int/lit8 v3, p2, 0x1

    .line 60
    if-gt v3, v2, :cond_3

    .line 62
    if-ge v2, p1, :cond_3

    .line 64
    if-nez v0, :cond_2

    .line 66
    new-instance v0, Ljava/util/ArrayList;

    .line 68
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 71
    :cond_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    move-result-object v2

    .line 75
    invoke-interface {p4, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_4
    if-nez v0, :cond_5

    .line 87
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 89
    return-object p0

    .line 90
    :cond_5
    return-object v0
.end method

.method private static final j(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Landroidx/compose/foundation/pager/n;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/pager/n;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sub-int p1, p0, p1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 7
    move-result p1

    .line 8
    add-int/lit8 p0, p0, -0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-gt p1, p0, :cond_1

    .line 13
    :goto_0
    if-nez v1, :cond_0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v2

    .line 24
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    if-eq p0, p1, :cond_1

    .line 33
    add-int/lit8 p0, p0, -0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move-object p0, p2

    .line 37
    check-cast p0, Ljava/util/Collection;

    .line 39
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 42
    move-result p0

    .line 43
    :goto_1
    if-ge v0, p0, :cond_4

    .line 45
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/Number;

    .line 51
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 54
    move-result v2

    .line 55
    if-ge v2, p1, :cond_3

    .line 57
    if-nez v1, :cond_2

    .line 59
    new-instance v1, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 64
    :cond_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    move-result-object v2

    .line 68
    invoke-interface {p3, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 75
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    if-nez v1, :cond_5

    .line 80
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 82
    return-object p0

    .line 83
    :cond_5
    return-object v1
.end method

.method private static final k(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/g1;",
            "IJ",
            "Landroidx/compose/foundation/pager/q0;",
            "J",
            "Landroidx/compose/foundation/gestures/u3;",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/ui/unit/x;",
            "ZI",
            "Landroidx/collection/a2<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;>;)",
            "Landroidx/compose/foundation/pager/n;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    move-object/from16 v1, p13

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/pager/q0;->g0(I)Ljava/lang/Object;

    .line 8
    move-result-object v6

    .line 9
    invoke-virtual {v1, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/List;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    move-object v3, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-interface/range {p0 .. p1}, Landroidx/compose/foundation/lazy/layout/g1;->Na(I)Ljava/util/List;

    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 26
    move-result v0

    .line 27
    new-instance v10, Ljava/util/ArrayList;

    .line 29
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    const/4 v2, 0x0

    .line 33
    move v11, v2

    .line 34
    :goto_0
    if-ge v11, v0, :cond_1

    .line 36
    invoke-interface {p0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    move-object v7, v2

    .line 41
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 43
    const/4 v12, 0x1

    .line 44
    move-wide v8, p2

    .line 45
    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 48
    move-result v11

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {v1, p1, v10}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 53
    move-object v3, v10

    .line 54
    :goto_1
    new-instance v0, Landroidx/compose/foundation/pager/n;

    .line 56
    const/4 v12, 0x0

    .line 57
    move v1, p1

    .line 58
    move-wide/from16 v4, p5

    .line 60
    move-object/from16 v7, p7

    .line 62
    move-object/from16 v8, p8

    .line 64
    move-object/from16 v9, p9

    .line 66
    move-object/from16 v10, p10

    .line 68
    move/from16 v11, p11

    .line 70
    move/from16 v2, p12

    .line 72
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/pager/n;-><init>(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 75
    return-object v0
.end method

.method public static final m(Landroidx/compose/foundation/lazy/layout/g1;ILandroidx/compose/foundation/pager/q0;IIIIIIJLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$b;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/e5;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function3;Landroidx/collection/a2;)Landroidx/compose/foundation/pager/z0;
    .locals 34
    .param p0    # Landroidx/compose/foundation/lazy/layout/g1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/pager/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p19    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p20    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p21    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p22    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p23    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p25    # Landroidx/collection/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/g1;",
            "I",
            "Landroidx/compose/foundation/pager/q0;",
            "IIIIIIJ",
            "Landroidx/compose/foundation/gestures/u3;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/ui/e$b;",
            "ZJII",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "Landroidx/compose/runtime/e5<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/unit/e;",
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
            ">;",
            "Landroidx/collection/a2<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/t2;",
            ">;>;)",
            "Landroidx/compose/foundation/pager/z0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    move/from16 v6, p1

    move/from16 v14, p3

    move/from16 v2, p4

    move-object/from16 v5, p11

    move-object/from16 v3, p19

    move-object/from16 v4, p24

    const/16 v29, 0x1

    const/4 v7, 0x0

    if-ltz v2, :cond_0

    move/from16 v8, v29

    goto :goto_0

    :cond_0
    move v8, v7

    :goto_0
    if-nez v8, :cond_1

    .line 1
    const-string v8, "negative beforeContentPadding"

    .line 2
    invoke-static {v8}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_1
    if-ltz p5, :cond_2

    move/from16 v8, v29

    goto :goto_1

    :cond_2
    move v8, v7

    :goto_1
    if-nez v8, :cond_3

    .line 3
    const-string v8, "negative afterContentPadding"

    .line 4
    invoke-static {v8}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_3
    add-int v8, p17, p6

    if-gez v8, :cond_4

    move v8, v7

    :cond_4
    move/from16 v9, p18

    if-le v9, v6, :cond_5

    move v9, v6

    .line 5
    :cond_5
    sget-object v10, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    if-ne v5, v10, :cond_6

    .line 6
    invoke-static/range {p9 .. p10}, Landroidx/compose/ui/unit/c;->p(J)I

    move-result v11

    move/from16 v16, v11

    goto :goto_2

    :cond_6
    move/from16 v16, p17

    :goto_2
    if-eq v5, v10, :cond_7

    .line 7
    invoke-static/range {p9 .. p10}, Landroidx/compose/ui/unit/c;->o(J)I

    move-result v10

    move/from16 v18, v10

    goto :goto_3

    :cond_7
    move/from16 v18, p17

    :goto_3
    const/16 v19, 0x5

    const/16 v20, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    .line 8
    invoke-static/range {v15 .. v20}, Landroidx/compose/ui/unit/d;->b(IIIIILjava/lang/Object;)J

    move-result-wide v17

    if-gtz v6, :cond_8

    move-wide/from16 v10, p9

    .line 9
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    neg-int v6, v2

    add-int v7, v14, p5

    .line 10
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/c;->r(J)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v10, v11}, Landroidx/compose/ui/unit/c;->q(J)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v3, Landroidx/compose/foundation/pager/r0;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-interface {v4, v0, v2, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, Landroidx/compose/ui/layout/g1;

    .line 11
    new-instance v0, Landroidx/compose/foundation/pager/z0;

    const/high16 v24, 0x60000

    const/16 v25, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    move-wide/from16 v22, v17

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v4, p5

    move/from16 v3, p6

    move/from16 v2, p17

    move-object/from16 v15, p20

    move-object/from16 v20, p22

    move-object/from16 v21, p23

    invoke-direct/range {v0 .. v25}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0

    :cond_8
    move-wide/from16 v10, p9

    move v0, v9

    move/from16 v1, p7

    move/from16 v5, p8

    :goto_4
    if-lez v1, :cond_9

    if-lez v5, :cond_9

    add-int/lit8 v1, v1, -0x1

    sub-int/2addr v5, v8

    goto :goto_4

    :cond_9
    mul-int/lit8 v5, v5, -0x1

    if-lt v1, v6, :cond_a

    add-int/lit8 v1, v6, -0x1

    move v5, v7

    .line 12
    :cond_a
    new-instance v9, Lkotlin/collections/ArrayDeque;

    invoke-direct {v9}, Lkotlin/collections/ArrayDeque;-><init>()V

    neg-int v12, v2

    if-gez p6, :cond_b

    move/from16 v13, p6

    goto :goto_5

    :cond_b
    move v13, v7

    :goto_5
    add-int/2addr v13, v12

    add-int/2addr v5, v13

    move v15, v7

    :goto_6
    if-gez v5, :cond_c

    if-lez v1, :cond_c

    add-int/lit8 v16, v1, -0x1

    .line 13
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    move-result-object v25

    move-object/from16 v19, p2

    move-object/from16 v22, p11

    move-object/from16 v24, p12

    move-object/from16 v23, p13

    move/from16 v26, p14

    move-wide/from16 v20, p15

    move/from16 v27, p17

    move-object/from16 v28, p25

    move v1, v15

    move-object/from16 v15, p0

    .line 14
    invoke-static/range {v15 .. v28}, Landroidx/compose/foundation/pager/w0;->l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;

    move-result-object v4

    .line 15
    invoke-virtual {v9, v7, v4}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 16
    invoke-virtual {v4}, Landroidx/compose/foundation/pager/n;->d()I

    move-result v4

    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    move-result v15

    add-int/2addr v5, v8

    move-object/from16 v4, p24

    move/from16 v1, v16

    goto :goto_6

    :cond_c
    if-ge v5, v13, :cond_d

    move v5, v13

    :cond_d
    sub-int/2addr v5, v13

    add-int v30, v14, p5

    if-gez v30, :cond_e

    move v4, v7

    goto :goto_7

    :cond_e
    move/from16 v4, v30

    :goto_7
    neg-int v7, v5

    move/from16 p7, v1

    move/from16 v16, p7

    move/from16 p8, v5

    const/4 v1, 0x0

    const/16 v19, 0x0

    .line 17
    :goto_8
    invoke-virtual {v9}, Lkotlin/collections/ArrayDeque;->b()I

    move-result v5

    if-ge v1, v5, :cond_10

    if-lt v7, v4, :cond_f

    .line 18
    invoke-virtual {v9, v1}, Lkotlin/collections/ArrayDeque;->c(I)Ljava/lang/Object;

    .line 19
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    move/from16 v19, v29

    goto :goto_8

    :cond_f
    add-int/lit8 v16, v16, 0x1

    add-int/2addr v7, v8

    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    :cond_10
    move/from16 v5, p8

    move/from16 v1, v16

    move/from16 v32, v19

    :goto_9
    if-ge v1, v6, :cond_11

    if-lt v7, v4, :cond_12

    if-lez v7, :cond_12

    .line 20
    invoke-virtual {v9}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    move-result v16

    if-eqz v16, :cond_11

    goto :goto_a

    :cond_11
    move/from16 p18, v15

    move v15, v1

    move/from16 v1, p18

    move/from16 p18, v5

    goto :goto_d

    .line 21
    :cond_12
    :goto_a
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    move-result-object v25

    move-object/from16 v19, p2

    move-object/from16 v22, p11

    move-object/from16 v24, p12

    move-object/from16 v23, p13

    move/from16 v26, p14

    move-wide/from16 v20, p15

    move/from16 v27, p17

    move-object/from16 v28, p25

    move/from16 v16, v1

    move/from16 p8, v4

    move v1, v15

    move-object/from16 v15, p0

    .line 22
    invoke-static/range {v15 .. v28}, Landroidx/compose/foundation/pager/w0;->l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;

    move-result-object v4

    move/from16 v15, v16

    move/from16 p18, v5

    add-int/lit8 v5, v6, -0x1

    if-ne v15, v5, :cond_13

    move/from16 v16, p17

    goto :goto_b

    :cond_13
    move/from16 v16, v8

    :goto_b
    add-int v7, v7, v16

    if-gt v7, v13, :cond_14

    if-eq v15, v5, :cond_14

    add-int/lit8 v4, v15, 0x1

    sub-int v5, p18, v8

    .line 23
    sget-object v16, Lkotlin/Unit;->a:Lkotlin/Unit;

    move/from16 v32, v29

    goto :goto_c

    .line 24
    :cond_14
    invoke-virtual {v4}, Landroidx/compose/foundation/pager/n;->d()I

    move-result v5

    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    move-result v1

    .line 25
    invoke-virtual {v9, v4}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    move/from16 v4, p7

    move/from16 v5, p18

    :goto_c
    add-int/lit8 v15, v15, 0x1

    move/from16 p7, v15

    move v15, v1

    move/from16 v1, p7

    move/from16 p7, v4

    move/from16 v4, p8

    goto :goto_9

    :goto_d
    if-ge v7, v14, :cond_16

    sub-int v4, v14, v7

    sub-int v5, p18, v4

    add-int/2addr v7, v4

    move v4, v1

    move/from16 v1, p7

    :goto_e
    if-ge v5, v2, :cond_15

    if-lez v1, :cond_15

    add-int/lit8 v16, v1, -0x1

    .line 26
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    move-result-object v25

    move-object/from16 v19, p2

    move-object/from16 v22, p11

    move-object/from16 v24, p12

    move-object/from16 v23, p13

    move/from16 v26, p14

    move-wide/from16 v20, p15

    move/from16 v27, p17

    move-object/from16 v28, p25

    move v13, v15

    move-object/from16 v15, p0

    .line 27
    invoke-static/range {v15 .. v28}, Landroidx/compose/foundation/pager/w0;->l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;

    move-result-object v1

    const/4 v15, 0x0

    .line 28
    invoke-virtual {v9, v15, v1}, Lkotlin/collections/ArrayDeque;->add(ILjava/lang/Object;)V

    .line 29
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/n;->d()I

    move-result v1

    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    move-result v4

    add-int/2addr v5, v8

    move v15, v13

    move/from16 v1, v16

    goto :goto_e

    :cond_15
    move v13, v15

    const/4 v15, 0x0

    if-gez v5, :cond_17

    add-int/2addr v7, v5

    move v5, v15

    goto :goto_f

    :cond_16
    move v13, v15

    const/4 v15, 0x0

    move/from16 v5, p18

    move v4, v1

    move/from16 v1, p7

    :cond_17
    :goto_f
    if-ltz v5, :cond_18

    move/from16 v16, v29

    goto :goto_10

    :cond_18
    move/from16 v16, v15

    :goto_10
    if-nez v16, :cond_19

    .line 30
    const-string v16, "invalid currentFirstPageScrollOffset"

    .line 31
    invoke-static/range {v16 .. v16}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    :cond_19
    neg-int v2, v5

    .line 32
    invoke-virtual {v9}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Landroidx/compose/foundation/pager/n;

    if-gtz p4, :cond_1d

    if-gez p6, :cond_1a

    goto :goto_11

    :cond_1a
    move/from16 v28, v2

    :cond_1b
    move/from16 p7, v4

    :cond_1c
    move/from16 v33, v5

    move-object/from16 v2, v16

    goto :goto_13

    .line 33
    :cond_1d
    :goto_11
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v15

    move/from16 v28, v2

    const/4 v2, 0x0

    :goto_12
    if-ge v2, v15, :cond_1b

    if-eqz v5, :cond_1b

    if-gt v8, v5, :cond_1b

    move/from16 p7, v4

    .line 34
    invoke-static {v9}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    move-result v4

    if-eq v2, v4, :cond_1c

    sub-int/2addr v5, v8

    add-int/lit8 v2, v2, 0x1

    .line 35
    invoke-virtual {v9, v2}, Lkotlin/collections/ArrayDeque;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v16, v4

    check-cast v16, Landroidx/compose/foundation/pager/n;

    move/from16 v4, p7

    goto :goto_12

    .line 36
    :goto_13
    new-instance v15, Landroidx/compose/foundation/pager/s0;

    move-object/from16 v16, p0

    move-object/from16 v19, p2

    move-object/from16 v22, p11

    move-object/from16 v24, p12

    move-object/from16 v23, p13

    move/from16 v25, p14

    move-wide/from16 v20, p15

    move/from16 v26, p17

    move-object/from16 v27, p25

    const/16 v31, 0x0

    invoke-direct/range {v15 .. v27}, Landroidx/compose/foundation/pager/s0;-><init>(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;)V

    invoke-static {v1, v0, v3, v15}, Landroidx/compose/foundation/pager/w0;->j(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v1

    .line 37
    move-object v4, v1

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    move/from16 v5, p7

    move/from16 v15, v31

    :goto_14
    if-ge v15, v4, :cond_1e

    .line 38
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 39
    check-cast v16, Landroidx/compose/foundation/pager/n;

    move-object/from16 p7, v1

    .line 40
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/pager/n;->d()I

    move-result v1

    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    move-result v5

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v1, p7

    goto :goto_14

    :cond_1e
    move-object/from16 p7, v1

    .line 41
    invoke-virtual {v9}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/foundation/pager/n;

    invoke-virtual {v1}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v1

    .line 42
    new-instance v15, Landroidx/compose/foundation/pager/t0;

    move-object/from16 v16, p0

    move-object/from16 v19, p2

    move-object/from16 v22, p11

    move-object/from16 v24, p12

    move-object/from16 v23, p13

    move/from16 v25, p14

    move-wide/from16 v20, p15

    move/from16 v26, p17

    move-object/from16 v27, p25

    invoke-direct/range {v15 .. v27}, Landroidx/compose/foundation/pager/t0;-><init>(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;)V

    move-object/from16 v4, v22

    move-wide/from16 v22, v17

    invoke-static {v1, v6, v0, v3, v15}, Landroidx/compose/foundation/pager/w0;->i(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    move-result-object v1

    .line 43
    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v15, v31

    :goto_15
    if-ge v15, v3, :cond_1f

    .line 44
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    .line 45
    check-cast v16, Landroidx/compose/foundation/pager/n;

    move/from16 v21, v0

    .line 46
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/pager/n;->d()I

    move-result v0

    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    move-result v5

    add-int/lit8 v15, v15, 0x1

    move/from16 v0, v21

    goto :goto_15

    :cond_1f
    move/from16 v21, v0

    .line 47
    invoke-virtual {v9}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    .line 48
    invoke-interface/range {p7 .. p7}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_20

    .line 49
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_20

    move/from16 v0, v29

    goto :goto_16

    :cond_20
    move/from16 v0, v31

    .line 50
    :goto_16
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    if-ne v4, v3, :cond_21

    move v15, v5

    goto :goto_17

    :cond_21
    move v15, v7

    .line 51
    :goto_17
    invoke-static {v10, v11, v15}, Landroidx/compose/ui/unit/d;->i(JI)I

    move-result v15

    if-ne v4, v3, :cond_22

    move v5, v7

    .line 52
    :cond_22
    invoke-static {v10, v11, v5}, Landroidx/compose/ui/unit/d;->h(JI)I

    move-result v3

    move-object/from16 v18, p0

    move/from16 v19, p6

    move/from16 v17, p14

    move/from16 v20, p17

    move-object v10, v1

    move-object/from16 v16, v4

    move v1, v8

    move-object v8, v9

    move/from16 v24, v12

    move v11, v15

    move/from16 v15, v28

    move-object/from16 v9, p7

    move v12, v3

    move v3, v13

    move v13, v7

    move-object/from16 v7, p0

    .line 53
    invoke-static/range {v7 .. v20}, Landroidx/compose/foundation/pager/w0;->g(Landroidx/compose/foundation/lazy/layout/g1;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/unit/e;II)Ljava/util/List;

    move-result-object v7

    if-eqz v0, :cond_23

    move/from16 p2, v1

    move-object v1, v7

    :goto_18
    move-object/from16 v17, v2

    move/from16 p7, v3

    goto :goto_1a

    .line 54
    :cond_23
    new-instance v0, Ljava/util/ArrayList;

    move-object v4, v7

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 55
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v5

    move/from16 v15, v31

    :goto_19
    if-ge v15, v5, :cond_25

    move/from16 p2, v1

    .line 56
    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    .line 57
    move-object/from16 v16, v1

    check-cast v16, Landroidx/compose/foundation/pager/n;

    move-object/from16 v17, v2

    .line 58
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v2

    invoke-virtual {v8}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Landroidx/compose/foundation/pager/n;

    move/from16 p7, v3

    invoke-virtual/range {v18 .. v18}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v3

    if-lt v2, v3, :cond_24

    .line 59
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v2

    invoke-virtual {v8}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/compose/foundation/pager/n;

    invoke-virtual {v3}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v3

    if-gt v2, v3, :cond_24

    .line 60
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_24
    add-int/lit8 v15, v15, 0x1

    move/from16 v1, p2

    move/from16 v3, p7

    move-object/from16 v2, v17

    goto :goto_19

    :cond_25
    move/from16 p2, v1

    move-object v1, v0

    goto :goto_18

    .line 61
    :goto_1a
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_27

    .line 62
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_26
    move-object/from16 v18, v0

    goto :goto_1c

    .line 63
    :cond_27
    new-instance v0, Ljava/util/ArrayList;

    move-object v2, v7

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 64
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v4, v31

    :goto_1b
    if-ge v4, v3, :cond_26

    .line 65
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 66
    move-object v9, v5

    check-cast v9, Landroidx/compose/foundation/pager/n;

    .line 67
    invoke-virtual {v9}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v9

    invoke-virtual {v8}, Lkotlin/collections/ArrayDeque;->first()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroidx/compose/foundation/pager/n;

    invoke-virtual {v15}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v15

    if-ge v9, v15, :cond_28

    .line 68
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_28
    add-int/lit8 v4, v4, 0x1

    goto :goto_1b

    .line 69
    :goto_1c
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2a

    .line 70
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_29
    move-object/from16 v19, v0

    goto :goto_1e

    .line 71
    :cond_2a
    new-instance v0, Ljava/util/ArrayList;

    move-object v2, v7

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 72
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v3

    move/from16 v4, v31

    :goto_1d
    if-ge v4, v3, :cond_29

    .line 73
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 74
    move-object v9, v5

    check-cast v9, Landroidx/compose/foundation/pager/n;

    .line 75
    invoke-virtual {v9}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v9

    invoke-virtual {v8}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/compose/foundation/pager/n;

    invoke-virtual {v10}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v10

    if-le v9, v10, :cond_2b

    .line 76
    invoke-interface {v0, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2b
    add-int/lit8 v4, v4, 0x1

    goto :goto_1d

    :goto_1e
    add-int v0, v14, p4

    add-int v0, v0, p5

    move/from16 v9, p2

    move/from16 v2, p4

    move/from16 v3, p5

    move/from16 v15, p7

    move/from16 v4, p17

    move-object/from16 v5, p20

    move-object/from16 v8, p24

    move/from16 v16, v11

    move-object/from16 v10, v17

    .line 77
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/pager/w0;->f(ILjava/util/List;IIILandroidx/compose/foundation/gestures/snapping/o;I)Landroidx/compose/foundation/pager/n;

    move-result-object v11

    move-object/from16 v17, v1

    if-eqz v11, :cond_2c

    .line 78
    invoke-virtual {v11}, Landroidx/compose/foundation/pager/n;->getIndex()I

    move-result v1

    move v5, v1

    :goto_1f
    move/from16 v6, p1

    move/from16 v3, p4

    move/from16 v4, p5

    move/from16 v2, p17

    move v1, v0

    move-object/from16 v0, p20

    goto :goto_20

    :cond_2c
    move/from16 v5, v31

    goto :goto_1f

    .line 79
    :goto_20
    invoke-interface/range {v0 .. v6}, Landroidx/compose/foundation/gestures/snapping/o;->a(IIIIII)I

    move-result v1

    if-eqz v11, :cond_2d

    .line 80
    invoke-virtual {v11}, Landroidx/compose/foundation/pager/n;->b()I

    move-result v0

    goto :goto_21

    :cond_2d
    move/from16 v0, v31

    :goto_21
    if-nez v9, :cond_2e

    const/4 v0, 0x0

    goto :goto_22

    :cond_2e
    sub-int/2addr v1, v0

    int-to-float v0, v1

    int-to-float v1, v9

    div-float/2addr v0, v1

    const/high16 v1, -0x41000000    # -0.5f

    const/high16 v2, 0x3f000000    # 0.5f

    .line 81
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    move-result v0

    .line 82
    :goto_22
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v3, Landroidx/compose/foundation/pager/u0;

    move-object/from16 v4, p21

    invoke-direct {v3, v4, v7}, Landroidx/compose/foundation/pager/u0;-><init>(Landroidx/compose/runtime/e5;Ljava/util/List;)V

    invoke-interface {v8, v1, v2, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v16, v1

    check-cast v16, Landroidx/compose/ui/layout/g1;

    if-lt v15, v6, :cond_30

    if-le v13, v14, :cond_2f

    goto :goto_24

    :cond_2f
    move/from16 v14, v31

    :goto_23
    move v12, v0

    goto :goto_25

    :cond_30
    :goto_24
    move/from16 v14, v29

    goto :goto_23

    .line 83
    :goto_25
    new-instance v0, Landroidx/compose/foundation/pager/z0;

    move/from16 v6, v24

    const/16 v24, 0x0

    move/from16 v4, p5

    move/from16 v3, p6

    move-object/from16 v5, p11

    move/from16 v8, p14

    move/from16 v2, p17

    move-object/from16 v15, p20

    move-object/from16 v20, p22

    move-object/from16 v1, v17

    move/from16 v9, v21

    move/from16 v7, v30

    move/from16 v17, v32

    move/from16 v13, v33

    move-object/from16 v21, p23

    invoke-direct/range {v0 .. v24}, Landroidx/compose/foundation/pager/z0;-><init>(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method private static final n(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;
    .locals 14

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v10

    .line 5
    move-object v0, p0

    .line 6
    move-wide v2, p1

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-wide/from16 v5, p4

    .line 11
    move-object/from16 v7, p6

    .line 13
    move-object/from16 v8, p7

    .line 15
    move-object/from16 v9, p8

    .line 17
    move/from16 v11, p9

    .line 19
    move/from16 v12, p10

    .line 21
    move-object/from16 v13, p11

    .line 23
    move/from16 v1, p12

    .line 25
    invoke-static/range {v0 .. v13}, Landroidx/compose/foundation/pager/w0;->l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static final o(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;
    .locals 14

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 4
    move-result-object v10

    .line 5
    move-object v0, p0

    .line 6
    move-wide v2, p1

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-wide/from16 v5, p4

    .line 11
    move-object/from16 v7, p6

    .line 13
    move-object/from16 v8, p7

    .line 15
    move-object/from16 v9, p8

    .line 17
    move/from16 v11, p9

    .line 19
    move/from16 v12, p10

    .line 21
    move-object/from16 v13, p11

    .line 23
    move/from16 v1, p12

    .line 25
    invoke-static/range {v0 .. v13}, Landroidx/compose/foundation/pager/w0;->l(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static final p(Landroidx/compose/runtime/e5;Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/v0;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/pager/v0;-><init>(Ljava/util/List;)V

    .line 6
    invoke-virtual {p2, v0}, Landroidx/compose/ui/layout/t2$a;->Q0(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final q(Ljava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 3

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
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroidx/compose/foundation/pager/n;

    .line 17
    invoke-virtual {v2, p1}, Landroidx/compose/foundation/pager/n;->h(Landroidx/compose/ui/layout/t2$a;)V

    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final r(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method
