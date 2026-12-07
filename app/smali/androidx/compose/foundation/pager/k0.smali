.class public final Landroidx/compose/foundation/pager/k0;
.super Ljava/lang/Object;
.source "Pager.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,613:1\n118#2:614\n118#2:615\n118#2:616\n118#2:617\n118#2:618\n118#2:619\n118#2:620\n118#2:621\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n*L\n119#1:614\n122#1:615\n160#1:616\n163#1:617\n249#1:618\n252#1:619\n290#1:620\n293#1:621\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u001a\u00eb\u0001\u0010&\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00102%\u0008\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(!\u0012\u0004\u0012\u00020\"0\u001f\u00a2\u0006\u0002\u0008#\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u00df\u0001\u0010(\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00102%\u0008\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(!\u0012\u0004\u0012\u00020\"0\u001f\u00a2\u0006\u0002\u0008#\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008(\u0010)\u001a\u00eb\u0001\u0010,\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010+\u001a\u00020*2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00102%\u0008\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(!\u0012\u0004\u0012\u00020\"0\u001f\u00a2\u0006\u0002\u0008#\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008,\u0010-\u001a\u00df\u0001\u0010.\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010+\u001a\u00020*2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00102%\u0008\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00132\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b21\u0010%\u001a-\u0012\u0004\u0012\u00020 \u0012\u0013\u0012\u00110\u0008\u00a2\u0006\u000c\u0008\u0014\u0012\u0008\u0008\u0015\u0012\u0004\u0008\u0008(!\u0012\u0004\u0012\u00020\"0\u001f\u00a2\u0006\u0002\u0008#\u00a2\u0006\u0002\u0008$H\u0007\u00a2\u0006\u0004\u0008.\u0010/\u001aS\u00108\u001a\u00020\u0008*\u00020\u001b2\u0006\u00100\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u00101\u001a\u00020\u00082\u0006\u00102\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00082\u0006\u00104\u001a\u00020\u00082\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u00088\u00109\u001a3\u0010=\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00102\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008=\u0010>\u001a\u001e\u0010B\u001a\u00020\"2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020@0?H\u0082\u0008\u00a2\u0006\u0004\u0008B\u0010C\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/o1;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "Landroidx/compose/foundation/pager/q;",
        "pageSize",
        "",
        "beyondViewportPageCount",
        "Landroidx/compose/ui/unit/i;",
        "pageSpacing",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/foundation/gestures/l5;",
        "flingBehavior",
        "",
        "userScrollEnabled",
        "reverseLayout",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "index",
        "",
        "key",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "pageNestedScrollConnection",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "snapPosition",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/pager/a1;",
        "page",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "pageContent",
        "j",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V",
        "k",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "n",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V",
        "o",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V",
        "layoutSize",
        "spaceBetweenPages",
        "beforeContentPadding",
        "afterContentPadding",
        "currentPage",
        "",
        "currentPageOffsetFraction",
        "pageCount",
        "r",
        "(Landroidx/compose/foundation/gestures/snapping/o;IIIIIIFI)I",
        "isVertical",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "t",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;ZLkotlinx/coroutines/r0;Z)Landroidx/compose/ui/g0;",
        "Lkotlin/Function0;",
        "",
        "generateMsg",
        "s",
        "(Lkotlin/jvm/functions/Function0;)V",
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
        "SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,613:1\n118#2:614\n118#2:615\n118#2:616\n118#2:617\n118#2:618\n118#2:619\n118#2:620\n118#2:621\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerKt\n*L\n119#1:614\n122#1:615\n160#1:616\n163#1:617\n249#1:618\n252#1:619\n290#1:620\n293#1:621\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->g()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v4, Landroidx/compose/foundation/pager/k0$b;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/pager/k0$b;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static synthetic a(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p18}, Landroidx/compose/foundation/pager/k0;->m(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->z(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p18}, Landroidx/compose/foundation/pager/k0;->q(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->z(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static e(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->A(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p19}, Landroidx/compose/foundation/pager/k0;->l(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->A(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/pager/k0;->u(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p19}, Landroidx/compose/foundation/pager/k0;->p(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V
    .locals 35
    .param p0    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/pager/q;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/input/nestedscroll/a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x20c0
        key = 0x6eeaae29
        startOffset = 0x1a89
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/pager/q;",
            "IF",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/foundation/gestures/l5;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/ui/input/nestedscroll/a;",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/pager/a1;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v9, p16

    .line 5
    move/from16 v10, p17

    .line 7
    move/from16 v11, p18

    .line 9
    const v12, 0x6eeaae29

    .line 12
    move-object/from16 v0, p15

    .line 14
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v6

    .line 18
    and-int/lit8 v0, v9, 0x6

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v0, v0, 0x30

    .line 40
    :cond_2
    move-object/from16 v8, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v8, v9, 0x30

    .line 45
    if-nez v8, :cond_2

    .line 47
    move-object/from16 v8, p1

    .line 49
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v13

    .line 53
    if-eqz v13, :cond_4

    .line 55
    const/16 v13, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v13, 0x10

    .line 60
    :goto_2
    or-int/2addr v0, v13

    .line 61
    :goto_3
    and-int/lit8 v13, v11, 0x4

    .line 63
    if-eqz v13, :cond_6

    .line 65
    or-int/lit16 v0, v0, 0x180

    .line 67
    :cond_5
    move-object/from16 v2, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v2, v9, 0x180

    .line 72
    if-nez v2, :cond_5

    .line 74
    move-object/from16 v2, p2

    .line 76
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v16

    .line 80
    if-eqz v16, :cond_7

    .line 82
    const/16 v16, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v16, 0x80

    .line 87
    :goto_4
    or-int v0, v0, v16

    .line 89
    :goto_5
    and-int/lit8 v16, v11, 0x8

    .line 91
    const/16 v17, 0x400

    .line 93
    const/16 v18, 0x800

    .line 95
    if-eqz v16, :cond_9

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_8
    move-object/from16 v3, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, v9, 0xc00

    .line 104
    if-nez v3, :cond_8

    .line 106
    move-object/from16 v3, p3

    .line 108
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v20

    .line 112
    if-eqz v20, :cond_a

    .line 114
    move/from16 v20, v18

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    move/from16 v20, v17

    .line 119
    :goto_6
    or-int v0, v0, v20

    .line 121
    :goto_7
    and-int/lit8 v20, v11, 0x10

    .line 123
    const/16 v21, 0x2000

    .line 125
    const/16 v22, 0x4000

    .line 127
    if-eqz v20, :cond_c

    .line 129
    or-int/lit16 v0, v0, 0x6000

    .line 131
    :cond_b
    move/from16 v5, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_c
    and-int/lit16 v5, v9, 0x6000

    .line 136
    if-nez v5, :cond_b

    .line 138
    move/from16 v5, p4

    .line 140
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 143
    move-result v24

    .line 144
    if-eqz v24, :cond_d

    .line 146
    move/from16 v24, v22

    .line 148
    goto :goto_8

    .line 149
    :cond_d
    move/from16 v24, v21

    .line 151
    :goto_8
    or-int v0, v0, v24

    .line 153
    :goto_9
    and-int/lit8 v24, v11, 0x20

    .line 155
    const/high16 v25, 0x30000

    .line 157
    if-eqz v24, :cond_e

    .line 159
    or-int v0, v0, v25

    .line 161
    move/from16 v7, p5

    .line 163
    goto :goto_b

    .line 164
    :cond_e
    and-int v26, v9, v25

    .line 166
    move/from16 v7, p5

    .line 168
    if-nez v26, :cond_10

    .line 170
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 173
    move-result v27

    .line 174
    if-eqz v27, :cond_f

    .line 176
    const/high16 v27, 0x20000

    .line 178
    goto :goto_a

    .line 179
    :cond_f
    const/high16 v27, 0x10000

    .line 181
    :goto_a
    or-int v0, v0, v27

    .line 183
    :cond_10
    :goto_b
    and-int/lit8 v27, v11, 0x40

    .line 185
    const/high16 v28, 0x180000

    .line 187
    if-eqz v27, :cond_11

    .line 189
    or-int v0, v0, v28

    .line 191
    move-object/from16 v14, p6

    .line 193
    goto :goto_d

    .line 194
    :cond_11
    and-int v28, v9, v28

    .line 196
    move-object/from16 v14, p6

    .line 198
    if-nez v28, :cond_13

    .line 200
    invoke-interface {v6, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v29

    .line 204
    if-eqz v29, :cond_12

    .line 206
    const/high16 v29, 0x100000

    .line 208
    goto :goto_c

    .line 209
    :cond_12
    const/high16 v29, 0x80000

    .line 211
    :goto_c
    or-int v0, v0, v29

    .line 213
    :cond_13
    :goto_d
    const/high16 v29, 0xc00000

    .line 215
    and-int v29, v9, v29

    .line 217
    if-nez v29, :cond_16

    .line 219
    and-int/lit16 v15, v11, 0x80

    .line 221
    if-nez v15, :cond_14

    .line 223
    move-object/from16 v15, p7

    .line 225
    invoke-interface {v6, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 228
    move-result v30

    .line 229
    if-eqz v30, :cond_15

    .line 231
    const/high16 v30, 0x800000

    .line 233
    goto :goto_e

    .line 234
    :cond_14
    move-object/from16 v15, p7

    .line 236
    :cond_15
    const/high16 v30, 0x400000

    .line 238
    :goto_e
    or-int v0, v0, v30

    .line 240
    goto :goto_f

    .line 241
    :cond_16
    move-object/from16 v15, p7

    .line 243
    :goto_f
    and-int/lit16 v12, v11, 0x100

    .line 245
    const/high16 v31, 0x6000000

    .line 247
    if-eqz v12, :cond_17

    .line 249
    or-int v0, v0, v31

    .line 251
    move/from16 v2, p8

    .line 253
    goto :goto_11

    .line 254
    :cond_17
    and-int v31, v9, v31

    .line 256
    move/from16 v2, p8

    .line 258
    if-nez v31, :cond_19

    .line 260
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 263
    move-result v31

    .line 264
    if-eqz v31, :cond_18

    .line 266
    const/high16 v31, 0x4000000

    .line 268
    goto :goto_10

    .line 269
    :cond_18
    const/high16 v31, 0x2000000

    .line 271
    :goto_10
    or-int v0, v0, v31

    .line 273
    :cond_19
    :goto_11
    and-int/lit16 v2, v11, 0x200

    .line 275
    const/high16 v31, 0x30000000

    .line 277
    if-eqz v2, :cond_1a

    .line 279
    or-int v0, v0, v31

    .line 281
    move/from16 v32, v0

    .line 283
    move/from16 v31, v2

    .line 285
    move/from16 v2, p9

    .line 287
    goto :goto_14

    .line 288
    :cond_1a
    and-int v31, v9, v31

    .line 290
    if-nez v31, :cond_1c

    .line 292
    move/from16 v31, v2

    .line 294
    move/from16 v2, p9

    .line 296
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 299
    move-result v32

    .line 300
    if-eqz v32, :cond_1b

    .line 302
    const/high16 v32, 0x20000000

    .line 304
    goto :goto_12

    .line 305
    :cond_1b
    const/high16 v32, 0x10000000

    .line 307
    :goto_12
    or-int v0, v0, v32

    .line 309
    :goto_13
    move/from16 v32, v0

    .line 311
    goto :goto_14

    .line 312
    :cond_1c
    move/from16 v31, v2

    .line 314
    move/from16 v2, p9

    .line 316
    goto :goto_13

    .line 317
    :goto_14
    and-int/lit16 v0, v11, 0x400

    .line 319
    if-eqz v0, :cond_1d

    .line 321
    or-int/lit8 v19, v10, 0x6

    .line 323
    move-object/from16 v2, p10

    .line 325
    goto :goto_16

    .line 326
    :cond_1d
    and-int/lit8 v33, v10, 0x6

    .line 328
    move-object/from16 v2, p10

    .line 330
    if-nez v33, :cond_1f

    .line 332
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 335
    move-result v33

    .line 336
    if-eqz v33, :cond_1e

    .line 338
    const/16 v19, 0x4

    .line 340
    goto :goto_15

    .line 341
    :cond_1e
    const/16 v19, 0x2

    .line 343
    :goto_15
    or-int v19, v10, v19

    .line 345
    goto :goto_16

    .line 346
    :cond_1f
    move/from16 v19, v10

    .line 348
    :goto_16
    and-int/lit8 v33, v10, 0x30

    .line 350
    if-nez v33, :cond_22

    .line 352
    move/from16 v33, v0

    .line 354
    and-int/lit16 v0, v11, 0x800

    .line 356
    if-nez v0, :cond_20

    .line 358
    move-object/from16 v0, p11

    .line 360
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 363
    move-result v34

    .line 364
    if-eqz v34, :cond_21

    .line 366
    const/16 v23, 0x20

    .line 368
    goto :goto_17

    .line 369
    :cond_20
    move-object/from16 v0, p11

    .line 371
    :cond_21
    const/16 v23, 0x10

    .line 373
    :goto_17
    or-int v19, v19, v23

    .line 375
    :goto_18
    move/from16 v0, v19

    .line 377
    goto :goto_19

    .line 378
    :cond_22
    move/from16 v33, v0

    .line 380
    move-object/from16 v0, p11

    .line 382
    goto :goto_18

    .line 383
    :goto_19
    and-int/lit16 v2, v11, 0x1000

    .line 385
    if-eqz v2, :cond_24

    .line 387
    or-int/lit16 v0, v0, 0x180

    .line 389
    move/from16 v19, v0

    .line 391
    :cond_23
    move-object/from16 v0, p12

    .line 393
    goto :goto_1b

    .line 394
    :cond_24
    move/from16 v19, v0

    .line 396
    and-int/lit16 v0, v10, 0x180

    .line 398
    if-nez v0, :cond_23

    .line 400
    move-object/from16 v0, p12

    .line 402
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 405
    move-result v23

    .line 406
    if-eqz v23, :cond_25

    .line 408
    const/16 v29, 0x100

    .line 410
    goto :goto_1a

    .line 411
    :cond_25
    const/16 v29, 0x80

    .line 413
    :goto_1a
    or-int v19, v19, v29

    .line 415
    :goto_1b
    and-int/lit16 v0, v10, 0xc00

    .line 417
    if-nez v0, :cond_28

    .line 419
    and-int/lit16 v0, v11, 0x2000

    .line 421
    if-nez v0, :cond_26

    .line 423
    move-object/from16 v0, p13

    .line 425
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 428
    move-result v23

    .line 429
    if-eqz v23, :cond_27

    .line 431
    move/from16 v17, v18

    .line 433
    goto :goto_1c

    .line 434
    :cond_26
    move-object/from16 v0, p13

    .line 436
    :cond_27
    :goto_1c
    or-int v19, v19, v17

    .line 438
    goto :goto_1d

    .line 439
    :cond_28
    move-object/from16 v0, p13

    .line 441
    :goto_1d
    and-int/lit16 v0, v10, 0x6000

    .line 443
    if-nez v0, :cond_2a

    .line 445
    move-object/from16 v0, p14

    .line 447
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 450
    move-result v17

    .line 451
    if-eqz v17, :cond_29

    .line 453
    move/from16 v21, v22

    .line 455
    :cond_29
    or-int v19, v19, v21

    .line 457
    :goto_1e
    move/from16 v17, v2

    .line 459
    move/from16 v2, v19

    .line 461
    goto :goto_1f

    .line 462
    :cond_2a
    move-object/from16 v0, p14

    .line 464
    goto :goto_1e

    .line 465
    :goto_1f
    const v18, 0x12492493

    .line 468
    and-int v0, v32, v18

    .line 470
    const/16 v18, 0x1

    .line 472
    const v1, 0x12492492

    .line 475
    const/4 v3, 0x0

    .line 476
    if-ne v0, v1, :cond_2c

    .line 478
    and-int/lit16 v0, v2, 0x2493

    .line 480
    const/16 v1, 0x2492

    .line 482
    if-eq v0, v1, :cond_2b

    .line 484
    goto :goto_20

    .line 485
    :cond_2b
    move v0, v3

    .line 486
    goto :goto_21

    .line 487
    :cond_2c
    :goto_20
    move/from16 v0, v18

    .line 489
    :goto_21
    and-int/lit8 v1, v32, 0x1

    .line 491
    invoke-interface {v6, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 494
    move-result v0

    .line 495
    if-eqz v0, :cond_41

    .line 497
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u0()V

    .line 500
    and-int/lit8 v0, v9, 0x1

    .line 502
    const v19, -0x1c00001

    .line 505
    if-eqz v0, :cond_31

    .line 507
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->H()Z

    .line 510
    move-result v0

    .line 511
    if-eqz v0, :cond_2d

    .line 513
    goto :goto_22

    .line 514
    :cond_2d
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 517
    and-int/lit16 v0, v11, 0x80

    .line 519
    if-eqz v0, :cond_2e

    .line 521
    and-int v32, v32, v19

    .line 523
    :cond_2e
    and-int/lit16 v0, v11, 0x800

    .line 525
    if-eqz v0, :cond_2f

    .line 527
    and-int/lit8 v2, v2, -0x71

    .line 529
    :cond_2f
    and-int/lit16 v0, v11, 0x2000

    .line 531
    if-eqz v0, :cond_30

    .line 533
    and-int/lit16 v2, v2, -0x1c01

    .line 535
    :cond_30
    move-object/from16 v1, p0

    .line 537
    move-object/from16 v10, p3

    .line 539
    move/from16 v3, p9

    .line 541
    move-object/from16 v12, p10

    .line 543
    move-object/from16 v11, p11

    .line 545
    move v4, v2

    .line 546
    move-object/from16 v17, v6

    .line 548
    move v9, v7

    .line 549
    move-object v0, v8

    .line 550
    move/from16 v13, v32

    .line 552
    move-object/from16 v2, p2

    .line 554
    move/from16 v6, p8

    .line 556
    move-object/from16 v7, p13

    .line 558
    move v8, v5

    .line 559
    move-object v5, v15

    .line 560
    move-object/from16 v15, p12

    .line 562
    goto/16 :goto_2f

    .line 564
    :cond_31
    :goto_22
    if-eqz v4, :cond_32

    .line 566
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 568
    move-object/from16 v21, v0

    .line 570
    goto :goto_23

    .line 571
    :cond_32
    move-object/from16 v21, v8

    .line 573
    :goto_23
    if-eqz v13, :cond_33

    .line 575
    int-to-float v0, v3

    .line 576
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 579
    move-result-object v0

    .line 580
    move-object v13, v0

    .line 581
    goto :goto_24

    .line 582
    :cond_33
    move-object/from16 v13, p2

    .line 584
    :goto_24
    if-eqz v16, :cond_34

    .line 586
    sget-object v0, Landroidx/compose/foundation/pager/q$a;->a:Landroidx/compose/foundation/pager/q$a;

    .line 588
    move-object/from16 v16, v0

    .line 590
    goto :goto_25

    .line 591
    :cond_34
    move-object/from16 v16, p3

    .line 593
    :goto_25
    if-eqz v20, :cond_35

    .line 595
    move/from16 v20, v3

    .line 597
    goto :goto_26

    .line 598
    :cond_35
    move/from16 v20, v5

    .line 600
    :goto_26
    if-eqz v24, :cond_36

    .line 602
    int-to-float v0, v3

    .line 603
    move/from16 v22, v0

    .line 605
    goto :goto_27

    .line 606
    :cond_36
    move/from16 v22, v7

    .line 608
    :goto_27
    if-eqz v27, :cond_37

    .line 610
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 612
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 615
    move-result-object v0

    .line 616
    move-object v14, v0

    .line 617
    :cond_37
    and-int/lit16 v0, v11, 0x80

    .line 619
    if-eqz v0, :cond_38

    .line 621
    sget-object v0, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 623
    and-int/lit8 v1, v32, 0xe

    .line 625
    or-int v7, v1, v25

    .line 627
    const/4 v4, 0x0

    .line 628
    const/4 v5, 0x0

    .line 629
    move v1, v2

    .line 630
    const/4 v2, 0x0

    .line 631
    move v8, v3

    .line 632
    const/4 v3, 0x0

    .line 633
    move v15, v8

    .line 634
    const/16 v8, 0x1e

    .line 636
    move/from16 v23, v17

    .line 638
    move/from16 v17, v1

    .line 640
    move-object/from16 v1, p0

    .line 642
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/foundation/pager/z;->b(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 645
    move-result-object v0

    .line 646
    and-int v32, v32, v19

    .line 648
    move v8, v15

    .line 649
    move-object v15, v0

    .line 650
    goto :goto_28

    .line 651
    :cond_38
    move-object/from16 v1, p0

    .line 653
    move v8, v3

    .line 654
    move/from16 v23, v17

    .line 656
    move/from16 v17, v2

    .line 658
    :goto_28
    if-eqz v12, :cond_39

    .line 660
    goto :goto_29

    .line 661
    :cond_39
    move/from16 v18, p8

    .line 663
    :goto_29
    if-eqz v31, :cond_3a

    .line 665
    move v0, v8

    .line 666
    goto :goto_2a

    .line 667
    :cond_3a
    move/from16 v0, p9

    .line 669
    :goto_2a
    if-eqz v33, :cond_3b

    .line 671
    const/4 v2, 0x0

    .line 672
    goto :goto_2b

    .line 673
    :cond_3b
    move-object/from16 v2, p10

    .line 675
    :goto_2b
    and-int/lit16 v3, v11, 0x800

    .line 677
    if-eqz v3, :cond_3c

    .line 679
    sget-object v3, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 681
    sget-object v4, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 683
    and-int/lit8 v5, v32, 0xe

    .line 685
    or-int/lit16 v5, v5, 0x1b0

    .line 687
    invoke-virtual {v3, v1, v4, v6, v5}, Landroidx/compose/foundation/pager/z;->d(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;

    .line 690
    move-result-object v3

    .line 691
    and-int/lit8 v4, v17, -0x71

    .line 693
    goto :goto_2c

    .line 694
    :cond_3c
    move-object/from16 v3, p11

    .line 696
    move/from16 v4, v17

    .line 698
    :goto_2c
    if-eqz v23, :cond_3d

    .line 700
    sget-object v5, Landroidx/compose/foundation/gestures/snapping/o$c;->a:Landroidx/compose/foundation/gestures/snapping/o$c;

    .line 702
    goto :goto_2d

    .line 703
    :cond_3d
    move-object/from16 v5, p12

    .line 705
    :goto_2d
    and-int/lit16 v7, v11, 0x2000

    .line 707
    if-eqz v7, :cond_3e

    .line 709
    invoke-static {v6, v8}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 712
    move-result-object v7

    .line 713
    and-int/lit16 v4, v4, -0x1c01

    .line 715
    move-object v8, v15

    .line 716
    move-object v15, v5

    .line 717
    move-object v5, v8

    .line 718
    :goto_2e
    move-object v12, v2

    .line 719
    move-object v11, v3

    .line 720
    move-object/from16 v17, v6

    .line 722
    move-object v2, v13

    .line 723
    move-object/from16 v10, v16

    .line 725
    move/from16 v6, v18

    .line 727
    move/from16 v8, v20

    .line 729
    move/from16 v9, v22

    .line 731
    move/from16 v13, v32

    .line 733
    move v3, v0

    .line 734
    move-object/from16 v0, v21

    .line 736
    goto :goto_2f

    .line 737
    :cond_3e
    move-object v7, v15

    .line 738
    move-object v15, v5

    .line 739
    move-object v5, v7

    .line 740
    move-object/from16 v7, p13

    .line 742
    goto :goto_2e

    .line 743
    :goto_2f
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->i0()V

    .line 746
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 749
    move-result v16

    .line 750
    move-object/from16 p1, v0

    .line 752
    if-eqz v16, :cond_3f

    .line 754
    const-string v0, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:132)"

    .line 756
    const v1, 0x6eeaae29

    .line 759
    invoke-static {v1, v13, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 762
    :cond_3f
    move v0, v4

    .line 763
    sget-object v4, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 765
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 767
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->m()Landroidx/compose/ui/e$b;

    .line 770
    move-result-object v1

    .line 771
    shr-int/lit8 v16, v13, 0x3

    .line 773
    move/from16 p2, v0

    .line 775
    and-int/lit8 v0, v16, 0xe

    .line 777
    or-int/lit16 v0, v0, 0x6000

    .line 779
    shl-int/lit8 v16, v13, 0x3

    .line 781
    and-int/lit8 v16, v16, 0x70

    .line 783
    or-int v0, v0, v16

    .line 785
    move/from16 p3, v0

    .line 787
    and-int/lit16 v0, v13, 0x380

    .line 789
    or-int v0, p3, v0

    .line 791
    move/from16 p3, v0

    .line 793
    shr-int/lit8 v0, v13, 0x12

    .line 795
    and-int/lit16 v0, v0, 0x1c00

    .line 797
    or-int v0, p3, v0

    .line 799
    shr-int/lit8 v16, v13, 0x6

    .line 801
    const/high16 v18, 0x70000

    .line 803
    and-int v18, v16, v18

    .line 805
    or-int v0, v0, v18

    .line 807
    const/high16 v18, 0x380000

    .line 809
    and-int v18, v16, v18

    .line 811
    or-int v0, v0, v18

    .line 813
    shl-int/lit8 v18, p2, 0xc

    .line 815
    const/high16 v19, 0x1c00000

    .line 817
    and-int v18, v18, v19

    .line 819
    or-int v0, v0, v18

    .line 821
    shl-int/lit8 v18, v13, 0xc

    .line 823
    const/high16 v19, 0xe000000

    .line 825
    and-int v19, v18, v19

    .line 827
    or-int v0, v0, v19

    .line 829
    const/high16 v19, 0x70000000

    .line 831
    and-int v18, v18, v19

    .line 833
    or-int v18, v0, v18

    .line 835
    shr-int/lit8 v0, v13, 0x9

    .line 837
    and-int/lit8 v0, v0, 0xe

    .line 839
    or-int/lit16 v0, v0, 0xc00

    .line 841
    and-int/lit8 v13, p2, 0x70

    .line 843
    or-int/2addr v0, v13

    .line 844
    shl-int/lit8 v13, p2, 0x6

    .line 846
    move/from16 p3, v0

    .line 848
    and-int/lit16 v0, v13, 0x380

    .line 850
    or-int v0, p3, v0

    .line 852
    const v19, 0xe000

    .line 855
    and-int v16, v16, v19

    .line 857
    or-int v0, v0, v16

    .line 859
    shl-int/lit8 v16, p2, 0x9

    .line 861
    const/high16 v19, 0x70000

    .line 863
    and-int v16, v16, v19

    .line 865
    or-int v0, v0, v16

    .line 867
    const/high16 v16, 0x380000

    .line 869
    and-int v13, v13, v16

    .line 871
    or-int v19, v0, v13

    .line 873
    const/16 v20, 0x0

    .line 875
    move-object/from16 v0, p1

    .line 877
    move-object/from16 v16, p14

    .line 879
    move-object v13, v1

    .line 880
    move-object/from16 v1, p0

    .line 882
    invoke-static/range {v0 .. v20}, Landroidx/compose/foundation/pager/k;->f(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 885
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 888
    move-result v1

    .line 889
    if-eqz v1, :cond_40

    .line 891
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 894
    :cond_40
    move v4, v8

    .line 895
    move-object v8, v5

    .line 896
    move v5, v4

    .line 897
    move v4, v9

    .line 898
    move v9, v6

    .line 899
    move v6, v4

    .line 900
    move-object v4, v14

    .line 901
    move-object v14, v7

    .line 902
    move-object v7, v4

    .line 903
    move-object v4, v12

    .line 904
    move-object v12, v11

    .line 905
    move-object v11, v4

    .line 906
    move-object v4, v10

    .line 907
    move-object v13, v15

    .line 908
    move v10, v3

    .line 909
    move-object v3, v2

    .line 910
    move-object v2, v0

    .line 911
    goto :goto_30

    .line 912
    :cond_41
    move-object/from16 v17, v6

    .line 914
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 917
    move-object/from16 v3, p2

    .line 919
    move-object/from16 v4, p3

    .line 921
    move/from16 v9, p8

    .line 923
    move/from16 v10, p9

    .line 925
    move-object/from16 v11, p10

    .line 927
    move-object/from16 v12, p11

    .line 929
    move-object/from16 v13, p12

    .line 931
    move v6, v7

    .line 932
    move-object v2, v8

    .line 933
    move-object v7, v14

    .line 934
    move-object v8, v15

    .line 935
    move-object/from16 v14, p13

    .line 937
    :goto_30
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 940
    move-result-object v19

    .line 941
    if-eqz v19, :cond_42

    .line 943
    new-instance v0, Landroidx/compose/foundation/pager/j0;

    .line 945
    move-object/from16 v1, p0

    .line 947
    move-object/from16 v15, p14

    .line 949
    move/from16 v16, p16

    .line 951
    move/from16 v17, p17

    .line 953
    move/from16 v18, p18

    .line 955
    invoke-direct/range {v0 .. v18}, Landroidx/compose/foundation/pager/j0;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;III)V

    .line 958
    move-object/from16 v1, v19

    .line 960
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 962
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 965
    :cond_42
    return-void
.end method

.method public static final k(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V
    .locals 34
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x26b9
        key = 0x455eb26f
        startOffset = 0x211e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the non deprecated overload"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v9, p15

    .line 5
    move/from16 v10, p16

    .line 7
    move/from16 v11, p17

    .line 9
    const v12, 0x455eb26f

    .line 12
    move-object/from16 v0, p14

    .line 14
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v15

    .line 18
    and-int/lit8 v0, v9, 0x6

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v0, v0, 0x30

    .line 40
    :cond_2
    move-object/from16 v7, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v7, v9, 0x30

    .line 45
    if-nez v7, :cond_2

    .line 47
    move-object/from16 v7, p1

    .line 49
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v8

    .line 53
    if-eqz v8, :cond_4

    .line 55
    const/16 v8, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v8, 0x10

    .line 60
    :goto_2
    or-int/2addr v0, v8

    .line 61
    :goto_3
    and-int/lit8 v8, v11, 0x4

    .line 63
    if-eqz v8, :cond_6

    .line 65
    or-int/lit16 v0, v0, 0x180

    .line 67
    :cond_5
    move-object/from16 v2, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v2, v9, 0x180

    .line 72
    if-nez v2, :cond_5

    .line 74
    move-object/from16 v2, p2

    .line 76
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v16

    .line 80
    if-eqz v16, :cond_7

    .line 82
    const/16 v16, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v16, 0x80

    .line 87
    :goto_4
    or-int v0, v0, v16

    .line 89
    :goto_5
    and-int/lit8 v16, v11, 0x8

    .line 91
    const/16 v17, 0x400

    .line 93
    const/16 v18, 0x800

    .line 95
    if-eqz v16, :cond_9

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_8
    move-object/from16 v3, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, v9, 0xc00

    .line 104
    if-nez v3, :cond_8

    .line 106
    move-object/from16 v3, p3

    .line 108
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v20

    .line 112
    if-eqz v20, :cond_a

    .line 114
    move/from16 v20, v18

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    move/from16 v20, v17

    .line 119
    :goto_6
    or-int v0, v0, v20

    .line 121
    :goto_7
    and-int/lit8 v20, v11, 0x10

    .line 123
    if-eqz v20, :cond_c

    .line 125
    or-int/lit16 v0, v0, 0x6000

    .line 127
    :cond_b
    move/from16 v5, p4

    .line 129
    goto :goto_9

    .line 130
    :cond_c
    and-int/lit16 v5, v9, 0x6000

    .line 132
    if-nez v5, :cond_b

    .line 134
    move/from16 v5, p4

    .line 136
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 139
    move-result v22

    .line 140
    if-eqz v22, :cond_d

    .line 142
    const/16 v22, 0x4000

    .line 144
    goto :goto_8

    .line 145
    :cond_d
    const/16 v22, 0x2000

    .line 147
    :goto_8
    or-int v0, v0, v22

    .line 149
    :goto_9
    and-int/lit8 v22, v11, 0x20

    .line 151
    const/high16 v23, 0x30000

    .line 153
    if-eqz v22, :cond_e

    .line 155
    or-int v0, v0, v23

    .line 157
    move/from16 v6, p5

    .line 159
    goto :goto_b

    .line 160
    :cond_e
    and-int v24, v9, v23

    .line 162
    move/from16 v6, p5

    .line 164
    if-nez v24, :cond_10

    .line 166
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 169
    move-result v25

    .line 170
    if-eqz v25, :cond_f

    .line 172
    const/high16 v25, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_f
    const/high16 v25, 0x10000

    .line 177
    :goto_a
    or-int v0, v0, v25

    .line 179
    :cond_10
    :goto_b
    and-int/lit8 v25, v11, 0x40

    .line 181
    const/high16 v26, 0x180000

    .line 183
    if-eqz v25, :cond_11

    .line 185
    or-int v0, v0, v26

    .line 187
    move-object/from16 v13, p6

    .line 189
    goto :goto_d

    .line 190
    :cond_11
    and-int v26, v9, v26

    .line 192
    move-object/from16 v13, p6

    .line 194
    if-nez v26, :cond_13

    .line 196
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 199
    move-result v27

    .line 200
    if-eqz v27, :cond_12

    .line 202
    const/high16 v27, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v27, 0x80000

    .line 207
    :goto_c
    or-int v0, v0, v27

    .line 209
    :cond_13
    :goto_d
    const/high16 v27, 0xc00000

    .line 211
    and-int v27, v9, v27

    .line 213
    if-nez v27, :cond_16

    .line 215
    and-int/lit16 v14, v11, 0x80

    .line 217
    if-nez v14, :cond_14

    .line 219
    move-object/from16 v14, p7

    .line 221
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 224
    move-result v28

    .line 225
    if-eqz v28, :cond_15

    .line 227
    const/high16 v28, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_14
    move-object/from16 v14, p7

    .line 232
    :cond_15
    const/high16 v28, 0x400000

    .line 234
    :goto_e
    or-int v0, v0, v28

    .line 236
    goto :goto_f

    .line 237
    :cond_16
    move-object/from16 v14, p7

    .line 239
    :goto_f
    and-int/lit16 v12, v11, 0x100

    .line 241
    const/high16 v29, 0x6000000

    .line 243
    if-eqz v12, :cond_17

    .line 245
    or-int v0, v0, v29

    .line 247
    move/from16 v2, p8

    .line 249
    goto :goto_11

    .line 250
    :cond_17
    and-int v29, v9, v29

    .line 252
    move/from16 v2, p8

    .line 254
    if-nez v29, :cond_19

    .line 256
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 259
    move-result v29

    .line 260
    if-eqz v29, :cond_18

    .line 262
    const/high16 v29, 0x4000000

    .line 264
    goto :goto_10

    .line 265
    :cond_18
    const/high16 v29, 0x2000000

    .line 267
    :goto_10
    or-int v0, v0, v29

    .line 269
    :cond_19
    :goto_11
    and-int/lit16 v2, v11, 0x200

    .line 271
    const/high16 v29, 0x30000000

    .line 273
    if-eqz v2, :cond_1a

    .line 275
    or-int v0, v0, v29

    .line 277
    move/from16 v30, v0

    .line 279
    move/from16 v29, v2

    .line 281
    move/from16 v2, p9

    .line 283
    goto :goto_14

    .line 284
    :cond_1a
    and-int v29, v9, v29

    .line 286
    if-nez v29, :cond_1c

    .line 288
    move/from16 v29, v2

    .line 290
    move/from16 v2, p9

    .line 292
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 295
    move-result v30

    .line 296
    if-eqz v30, :cond_1b

    .line 298
    const/high16 v30, 0x20000000

    .line 300
    goto :goto_12

    .line 301
    :cond_1b
    const/high16 v30, 0x10000000

    .line 303
    :goto_12
    or-int v0, v0, v30

    .line 305
    :goto_13
    move/from16 v30, v0

    .line 307
    goto :goto_14

    .line 308
    :cond_1c
    move/from16 v29, v2

    .line 310
    move/from16 v2, p9

    .line 312
    goto :goto_13

    .line 313
    :goto_14
    and-int/lit16 v0, v11, 0x400

    .line 315
    if-eqz v0, :cond_1d

    .line 317
    or-int/lit8 v19, v10, 0x6

    .line 319
    move-object/from16 v2, p10

    .line 321
    goto :goto_16

    .line 322
    :cond_1d
    and-int/lit8 v31, v10, 0x6

    .line 324
    move-object/from16 v2, p10

    .line 326
    if-nez v31, :cond_1f

    .line 328
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 331
    move-result v31

    .line 332
    if-eqz v31, :cond_1e

    .line 334
    const/16 v19, 0x4

    .line 336
    goto :goto_15

    .line 337
    :cond_1e
    const/16 v19, 0x2

    .line 339
    :goto_15
    or-int v19, v10, v19

    .line 341
    goto :goto_16

    .line 342
    :cond_1f
    move/from16 v19, v10

    .line 344
    :goto_16
    and-int/lit8 v31, v10, 0x30

    .line 346
    if-nez v31, :cond_22

    .line 348
    move/from16 v31, v0

    .line 350
    and-int/lit16 v0, v11, 0x800

    .line 352
    if-nez v0, :cond_20

    .line 354
    move-object/from16 v0, p11

    .line 356
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 359
    move-result v32

    .line 360
    if-eqz v32, :cond_21

    .line 362
    const/16 v21, 0x20

    .line 364
    goto :goto_17

    .line 365
    :cond_20
    move-object/from16 v0, p11

    .line 367
    :cond_21
    const/16 v21, 0x10

    .line 369
    :goto_17
    or-int v19, v19, v21

    .line 371
    :goto_18
    move/from16 v0, v19

    .line 373
    goto :goto_19

    .line 374
    :cond_22
    move/from16 v31, v0

    .line 376
    move-object/from16 v0, p11

    .line 378
    goto :goto_18

    .line 379
    :goto_19
    and-int/lit16 v2, v11, 0x1000

    .line 381
    if-eqz v2, :cond_24

    .line 383
    or-int/lit16 v0, v0, 0x180

    .line 385
    move/from16 v19, v0

    .line 387
    :cond_23
    move-object/from16 v0, p12

    .line 389
    goto :goto_1b

    .line 390
    :cond_24
    move/from16 v19, v0

    .line 392
    and-int/lit16 v0, v10, 0x180

    .line 394
    if-nez v0, :cond_23

    .line 396
    move-object/from16 v0, p12

    .line 398
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 401
    move-result v21

    .line 402
    if-eqz v21, :cond_25

    .line 404
    const/16 v26, 0x100

    .line 406
    goto :goto_1a

    .line 407
    :cond_25
    const/16 v26, 0x80

    .line 409
    :goto_1a
    or-int v19, v19, v26

    .line 411
    :goto_1b
    and-int/lit16 v0, v10, 0xc00

    .line 413
    if-nez v0, :cond_27

    .line 415
    move-object/from16 v0, p13

    .line 417
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 420
    move-result v21

    .line 421
    if-eqz v21, :cond_26

    .line 423
    move/from16 v17, v18

    .line 425
    :cond_26
    or-int v19, v19, v17

    .line 427
    :goto_1c
    move/from16 v17, v2

    .line 429
    move/from16 v2, v19

    .line 431
    goto :goto_1d

    .line 432
    :cond_27
    move-object/from16 v0, p13

    .line 434
    goto :goto_1c

    .line 435
    :goto_1d
    const v18, 0x12492493

    .line 438
    and-int v0, v30, v18

    .line 440
    const/16 v18, 0x1

    .line 442
    const v1, 0x12492492

    .line 445
    const/4 v3, 0x0

    .line 446
    if-ne v0, v1, :cond_29

    .line 448
    and-int/lit16 v0, v2, 0x493

    .line 450
    const/16 v1, 0x492

    .line 452
    if-eq v0, v1, :cond_28

    .line 454
    goto :goto_1e

    .line 455
    :cond_28
    move v0, v3

    .line 456
    goto :goto_1f

    .line 457
    :cond_29
    :goto_1e
    move/from16 v0, v18

    .line 459
    :goto_1f
    and-int/lit8 v1, v30, 0x1

    .line 461
    invoke-interface {v15, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 464
    move-result v0

    .line 465
    if-eqz v0, :cond_3c

    .line 467
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 470
    and-int/lit8 v0, v9, 0x1

    .line 472
    const v19, -0x1c00001

    .line 475
    if-eqz v0, :cond_2d

    .line 477
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 480
    move-result v0

    .line 481
    if-eqz v0, :cond_2a

    .line 483
    goto :goto_20

    .line 484
    :cond_2a
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 487
    and-int/lit16 v0, v11, 0x80

    .line 489
    if-eqz v0, :cond_2b

    .line 491
    and-int v30, v30, v19

    .line 493
    :cond_2b
    and-int/lit16 v0, v11, 0x800

    .line 495
    if-eqz v0, :cond_2c

    .line 497
    and-int/lit8 v2, v2, -0x71

    .line 499
    :cond_2c
    move-object/from16 v1, p0

    .line 501
    move/from16 v8, p8

    .line 503
    move/from16 v9, p9

    .line 505
    move-object/from16 v10, p10

    .line 507
    move-object/from16 v11, p11

    .line 509
    move-object/from16 v12, p12

    .line 511
    move v0, v3

    .line 512
    move v4, v5

    .line 513
    move v5, v6

    .line 514
    move-object/from16 v21, v7

    .line 516
    move-object v7, v14

    .line 517
    move-object v6, v15

    .line 518
    move/from16 v14, v30

    .line 520
    move-object/from16 v3, p3

    .line 522
    move v15, v2

    .line 523
    move-object/from16 v2, p2

    .line 525
    goto/16 :goto_2c

    .line 527
    :cond_2d
    :goto_20
    if-eqz v4, :cond_2e

    .line 529
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 531
    move-object/from16 v21, v0

    .line 533
    goto :goto_21

    .line 534
    :cond_2e
    move-object/from16 v21, v7

    .line 536
    :goto_21
    if-eqz v8, :cond_2f

    .line 538
    int-to-float v0, v3

    .line 539
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 542
    move-result-object v0

    .line 543
    move-object/from16 v24, v0

    .line 545
    goto :goto_22

    .line 546
    :cond_2f
    move-object/from16 v24, p2

    .line 548
    :goto_22
    if-eqz v16, :cond_30

    .line 550
    sget-object v0, Landroidx/compose/foundation/pager/q$a;->a:Landroidx/compose/foundation/pager/q$a;

    .line 552
    move-object/from16 v16, v0

    .line 554
    goto :goto_23

    .line 555
    :cond_30
    move-object/from16 v16, p3

    .line 557
    :goto_23
    if-eqz v20, :cond_31

    .line 559
    move/from16 v20, v3

    .line 561
    goto :goto_24

    .line 562
    :cond_31
    move/from16 v20, v5

    .line 564
    :goto_24
    if-eqz v22, :cond_32

    .line 566
    int-to-float v0, v3

    .line 567
    move/from16 v22, v0

    .line 569
    goto :goto_25

    .line 570
    :cond_32
    move/from16 v22, v6

    .line 572
    :goto_25
    if-eqz v25, :cond_33

    .line 574
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 576
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 579
    move-result-object v0

    .line 580
    move-object v13, v0

    .line 581
    :cond_33
    and-int/lit16 v0, v11, 0x80

    .line 583
    if-eqz v0, :cond_34

    .line 585
    sget-object v0, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 587
    and-int/lit8 v1, v30, 0xe

    .line 589
    or-int v7, v1, v23

    .line 591
    const/4 v4, 0x0

    .line 592
    const/4 v5, 0x0

    .line 593
    move v1, v2

    .line 594
    const/4 v2, 0x0

    .line 595
    move v6, v3

    .line 596
    const/4 v3, 0x0

    .line 597
    const/16 v8, 0x1e

    .line 599
    move v14, v6

    .line 600
    move-object v6, v15

    .line 601
    move v15, v1

    .line 602
    move-object/from16 v1, p0

    .line 604
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/foundation/pager/z;->b(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 607
    move-result-object v0

    .line 608
    and-int v30, v30, v19

    .line 610
    move/from16 v33, v14

    .line 612
    move-object v14, v0

    .line 613
    move/from16 v0, v33

    .line 615
    goto :goto_26

    .line 616
    :cond_34
    move-object/from16 v1, p0

    .line 618
    move v0, v3

    .line 619
    move-object v6, v15

    .line 620
    move v15, v2

    .line 621
    :goto_26
    if-eqz v12, :cond_35

    .line 623
    goto :goto_27

    .line 624
    :cond_35
    move/from16 v18, p8

    .line 626
    :goto_27
    if-eqz v29, :cond_36

    .line 628
    move v2, v0

    .line 629
    goto :goto_28

    .line 630
    :cond_36
    move/from16 v2, p9

    .line 632
    :goto_28
    if-eqz v31, :cond_37

    .line 634
    const/4 v3, 0x0

    .line 635
    goto :goto_29

    .line 636
    :cond_37
    move-object/from16 v3, p10

    .line 638
    :goto_29
    and-int/lit16 v4, v11, 0x800

    .line 640
    if-eqz v4, :cond_38

    .line 642
    sget-object v4, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 644
    sget-object v5, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 646
    and-int/lit8 v7, v30, 0xe

    .line 648
    or-int/lit16 v7, v7, 0x1b0

    .line 650
    invoke-virtual {v4, v1, v5, v6, v7}, Landroidx/compose/foundation/pager/z;->d(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;

    .line 653
    move-result-object v4

    .line 654
    and-int/lit8 v5, v15, -0x71

    .line 656
    move v15, v5

    .line 657
    goto :goto_2a

    .line 658
    :cond_38
    move-object/from16 v4, p11

    .line 660
    :goto_2a
    if-eqz v17, :cond_39

    .line 662
    sget-object v5, Landroidx/compose/foundation/gestures/snapping/o$c;->a:Landroidx/compose/foundation/gestures/snapping/o$c;

    .line 664
    move v9, v2

    .line 665
    move-object v10, v3

    .line 666
    move-object v11, v4

    .line 667
    move-object v12, v5

    .line 668
    :goto_2b
    move-object v7, v14

    .line 669
    move-object/from16 v3, v16

    .line 671
    move/from16 v8, v18

    .line 673
    move/from16 v4, v20

    .line 675
    move/from16 v5, v22

    .line 677
    move-object/from16 v2, v24

    .line 679
    move/from16 v14, v30

    .line 681
    goto :goto_2c

    .line 682
    :cond_39
    move-object/from16 v12, p12

    .line 684
    move v9, v2

    .line 685
    move-object v10, v3

    .line 686
    move-object v11, v4

    .line 687
    goto :goto_2b

    .line 688
    :goto_2c
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->i0()V

    .line 691
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 694
    move-result v16

    .line 695
    if-eqz v16, :cond_3a

    .line 697
    const-string v0, "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:172)"

    .line 699
    const v1, 0x455eb26f

    .line 702
    invoke-static {v1, v14, v15, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 705
    const/4 v0, 0x0

    .line 706
    :cond_3a
    invoke-static {v6, v0}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 709
    move-result-object v0

    .line 710
    const v1, 0x7ffffffe

    .line 713
    and-int v16, v14, v1

    .line 715
    and-int/lit16 v1, v15, 0x3fe

    .line 717
    shl-int/lit8 v14, v15, 0x3

    .line 719
    const v15, 0xe000

    .line 722
    and-int/2addr v14, v15

    .line 723
    or-int v17, v1, v14

    .line 725
    const/16 v18, 0x0

    .line 727
    move-object/from16 v14, p13

    .line 729
    move-object v15, v6

    .line 730
    move-object v6, v13

    .line 731
    move-object/from16 v1, v21

    .line 733
    move-object v13, v0

    .line 734
    move-object/from16 v0, p0

    .line 736
    invoke-static/range {v0 .. v18}, Landroidx/compose/foundation/pager/k0;->j(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 739
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 742
    move-result v0

    .line 743
    if-eqz v0, :cond_3b

    .line 745
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 748
    :cond_3b
    move-object v13, v12

    .line 749
    move-object v12, v11

    .line 750
    move-object v11, v10

    .line 751
    move v10, v9

    .line 752
    move v9, v8

    .line 753
    move-object v8, v7

    .line 754
    move-object v7, v6

    .line 755
    move v6, v5

    .line 756
    move v5, v4

    .line 757
    move-object v4, v3

    .line 758
    move-object v3, v2

    .line 759
    move-object v2, v1

    .line 760
    goto :goto_2d

    .line 761
    :cond_3c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 764
    move-object/from16 v3, p2

    .line 766
    move-object/from16 v4, p3

    .line 768
    move/from16 v9, p8

    .line 770
    move/from16 v10, p9

    .line 772
    move-object/from16 v11, p10

    .line 774
    move-object/from16 v12, p11

    .line 776
    move-object v2, v7

    .line 777
    move-object v7, v13

    .line 778
    move-object v8, v14

    .line 779
    move-object/from16 v13, p12

    .line 781
    :goto_2d
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 784
    move-result-object v18

    .line 785
    if-eqz v18, :cond_3d

    .line 787
    new-instance v0, Landroidx/compose/foundation/pager/i0;

    .line 789
    move-object/from16 v1, p0

    .line 791
    move-object/from16 v14, p13

    .line 793
    move/from16 v15, p15

    .line 795
    move/from16 v16, p16

    .line 797
    move/from16 v17, p17

    .line 799
    invoke-direct/range {v0 .. v17}, Landroidx/compose/foundation/pager/i0;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;III)V

    .line 802
    move-object/from16 v1, v18

    .line 804
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 806
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 809
    :cond_3d
    return-void
.end method

.method private static final l(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    or-int/lit8 v0, p15, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v17

    .line 7
    invoke-static/range {p16 .. p16}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v18

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move/from16 v19, p17

    .line 43
    move-object/from16 v16, p18

    .line 45
    invoke-static/range {v1 .. v19}, Landroidx/compose/foundation/pager/k0;->j(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 48
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object v0
.end method

.method private static final m(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 19

    .prologue
    .line 1
    or-int/lit8 v0, p14, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v16

    .line 7
    invoke-static/range {p15 .. p15}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v17

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move/from16 v18, p16

    .line 41
    move-object/from16 v15, p17

    .line 43
    invoke-static/range {v1 .. v18}, Landroidx/compose/foundation/pager/k0;->k(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method

.method public static final n(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V
    .locals 35
    .param p0    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/pager/q;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/input/nestedscroll/a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3bcf
        key = -0x5ecb3657
        startOffset = 0x3598
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/pager/q;",
            "IF",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/foundation/gestures/l5;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/ui/input/nestedscroll/a;",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "Landroidx/compose/foundation/f5;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/pager/a1;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v9, p16

    .line 5
    move/from16 v10, p17

    .line 7
    move/from16 v11, p18

    .line 9
    const v12, -0x5ecb3657

    .line 12
    move-object/from16 v0, p15

    .line 14
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v6

    .line 18
    and-int/lit8 v0, v9, 0x6

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v0, v0, 0x30

    .line 40
    :cond_2
    move-object/from16 v8, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v8, v9, 0x30

    .line 45
    if-nez v8, :cond_2

    .line 47
    move-object/from16 v8, p1

    .line 49
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v13

    .line 53
    if-eqz v13, :cond_4

    .line 55
    const/16 v13, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v13, 0x10

    .line 60
    :goto_2
    or-int/2addr v0, v13

    .line 61
    :goto_3
    and-int/lit8 v13, v11, 0x4

    .line 63
    if-eqz v13, :cond_6

    .line 65
    or-int/lit16 v0, v0, 0x180

    .line 67
    :cond_5
    move-object/from16 v2, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v2, v9, 0x180

    .line 72
    if-nez v2, :cond_5

    .line 74
    move-object/from16 v2, p2

    .line 76
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v16

    .line 80
    if-eqz v16, :cond_7

    .line 82
    const/16 v16, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v16, 0x80

    .line 87
    :goto_4
    or-int v0, v0, v16

    .line 89
    :goto_5
    and-int/lit8 v16, v11, 0x8

    .line 91
    const/16 v17, 0x400

    .line 93
    const/16 v18, 0x800

    .line 95
    if-eqz v16, :cond_9

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_8
    move-object/from16 v3, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, v9, 0xc00

    .line 104
    if-nez v3, :cond_8

    .line 106
    move-object/from16 v3, p3

    .line 108
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v20

    .line 112
    if-eqz v20, :cond_a

    .line 114
    move/from16 v20, v18

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    move/from16 v20, v17

    .line 119
    :goto_6
    or-int v0, v0, v20

    .line 121
    :goto_7
    and-int/lit8 v20, v11, 0x10

    .line 123
    const/16 v21, 0x2000

    .line 125
    const/16 v22, 0x4000

    .line 127
    if-eqz v20, :cond_c

    .line 129
    or-int/lit16 v0, v0, 0x6000

    .line 131
    :cond_b
    move/from16 v5, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_c
    and-int/lit16 v5, v9, 0x6000

    .line 136
    if-nez v5, :cond_b

    .line 138
    move/from16 v5, p4

    .line 140
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 143
    move-result v24

    .line 144
    if-eqz v24, :cond_d

    .line 146
    move/from16 v24, v22

    .line 148
    goto :goto_8

    .line 149
    :cond_d
    move/from16 v24, v21

    .line 151
    :goto_8
    or-int v0, v0, v24

    .line 153
    :goto_9
    and-int/lit8 v24, v11, 0x20

    .line 155
    const/high16 v25, 0x30000

    .line 157
    if-eqz v24, :cond_e

    .line 159
    or-int v0, v0, v25

    .line 161
    move/from16 v7, p5

    .line 163
    goto :goto_b

    .line 164
    :cond_e
    and-int v26, v9, v25

    .line 166
    move/from16 v7, p5

    .line 168
    if-nez v26, :cond_10

    .line 170
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 173
    move-result v27

    .line 174
    if-eqz v27, :cond_f

    .line 176
    const/high16 v27, 0x20000

    .line 178
    goto :goto_a

    .line 179
    :cond_f
    const/high16 v27, 0x10000

    .line 181
    :goto_a
    or-int v0, v0, v27

    .line 183
    :cond_10
    :goto_b
    and-int/lit8 v27, v11, 0x40

    .line 185
    const/high16 v28, 0x180000

    .line 187
    if-eqz v27, :cond_11

    .line 189
    or-int v0, v0, v28

    .line 191
    move-object/from16 v14, p6

    .line 193
    goto :goto_d

    .line 194
    :cond_11
    and-int v28, v9, v28

    .line 196
    move-object/from16 v14, p6

    .line 198
    if-nez v28, :cond_13

    .line 200
    invoke-interface {v6, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v29

    .line 204
    if-eqz v29, :cond_12

    .line 206
    const/high16 v29, 0x100000

    .line 208
    goto :goto_c

    .line 209
    :cond_12
    const/high16 v29, 0x80000

    .line 211
    :goto_c
    or-int v0, v0, v29

    .line 213
    :cond_13
    :goto_d
    const/high16 v29, 0xc00000

    .line 215
    and-int v29, v9, v29

    .line 217
    if-nez v29, :cond_16

    .line 219
    and-int/lit16 v15, v11, 0x80

    .line 221
    if-nez v15, :cond_14

    .line 223
    move-object/from16 v15, p7

    .line 225
    invoke-interface {v6, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 228
    move-result v30

    .line 229
    if-eqz v30, :cond_15

    .line 231
    const/high16 v30, 0x800000

    .line 233
    goto :goto_e

    .line 234
    :cond_14
    move-object/from16 v15, p7

    .line 236
    :cond_15
    const/high16 v30, 0x400000

    .line 238
    :goto_e
    or-int v0, v0, v30

    .line 240
    goto :goto_f

    .line 241
    :cond_16
    move-object/from16 v15, p7

    .line 243
    :goto_f
    and-int/lit16 v12, v11, 0x100

    .line 245
    const/high16 v31, 0x6000000

    .line 247
    if-eqz v12, :cond_17

    .line 249
    or-int v0, v0, v31

    .line 251
    move/from16 v2, p8

    .line 253
    goto :goto_11

    .line 254
    :cond_17
    and-int v31, v9, v31

    .line 256
    move/from16 v2, p8

    .line 258
    if-nez v31, :cond_19

    .line 260
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 263
    move-result v31

    .line 264
    if-eqz v31, :cond_18

    .line 266
    const/high16 v31, 0x4000000

    .line 268
    goto :goto_10

    .line 269
    :cond_18
    const/high16 v31, 0x2000000

    .line 271
    :goto_10
    or-int v0, v0, v31

    .line 273
    :cond_19
    :goto_11
    and-int/lit16 v2, v11, 0x200

    .line 275
    const/high16 v31, 0x30000000

    .line 277
    if-eqz v2, :cond_1a

    .line 279
    or-int v0, v0, v31

    .line 281
    move/from16 v32, v0

    .line 283
    move/from16 v31, v2

    .line 285
    move/from16 v2, p9

    .line 287
    goto :goto_14

    .line 288
    :cond_1a
    and-int v31, v9, v31

    .line 290
    if-nez v31, :cond_1c

    .line 292
    move/from16 v31, v2

    .line 294
    move/from16 v2, p9

    .line 296
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 299
    move-result v32

    .line 300
    if-eqz v32, :cond_1b

    .line 302
    const/high16 v32, 0x20000000

    .line 304
    goto :goto_12

    .line 305
    :cond_1b
    const/high16 v32, 0x10000000

    .line 307
    :goto_12
    or-int v0, v0, v32

    .line 309
    :goto_13
    move/from16 v32, v0

    .line 311
    goto :goto_14

    .line 312
    :cond_1c
    move/from16 v31, v2

    .line 314
    move/from16 v2, p9

    .line 316
    goto :goto_13

    .line 317
    :goto_14
    and-int/lit16 v0, v11, 0x400

    .line 319
    if-eqz v0, :cond_1d

    .line 321
    or-int/lit8 v19, v10, 0x6

    .line 323
    move-object/from16 v2, p10

    .line 325
    goto :goto_16

    .line 326
    :cond_1d
    and-int/lit8 v33, v10, 0x6

    .line 328
    move-object/from16 v2, p10

    .line 330
    if-nez v33, :cond_1f

    .line 332
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 335
    move-result v33

    .line 336
    if-eqz v33, :cond_1e

    .line 338
    const/16 v19, 0x4

    .line 340
    goto :goto_15

    .line 341
    :cond_1e
    const/16 v19, 0x2

    .line 343
    :goto_15
    or-int v19, v10, v19

    .line 345
    goto :goto_16

    .line 346
    :cond_1f
    move/from16 v19, v10

    .line 348
    :goto_16
    and-int/lit8 v33, v10, 0x30

    .line 350
    if-nez v33, :cond_22

    .line 352
    move/from16 v33, v0

    .line 354
    and-int/lit16 v0, v11, 0x800

    .line 356
    if-nez v0, :cond_20

    .line 358
    move-object/from16 v0, p11

    .line 360
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 363
    move-result v34

    .line 364
    if-eqz v34, :cond_21

    .line 366
    const/16 v23, 0x20

    .line 368
    goto :goto_17

    .line 369
    :cond_20
    move-object/from16 v0, p11

    .line 371
    :cond_21
    const/16 v23, 0x10

    .line 373
    :goto_17
    or-int v19, v19, v23

    .line 375
    :goto_18
    move/from16 v0, v19

    .line 377
    goto :goto_19

    .line 378
    :cond_22
    move/from16 v33, v0

    .line 380
    move-object/from16 v0, p11

    .line 382
    goto :goto_18

    .line 383
    :goto_19
    and-int/lit16 v2, v11, 0x1000

    .line 385
    if-eqz v2, :cond_24

    .line 387
    or-int/lit16 v0, v0, 0x180

    .line 389
    move/from16 v19, v0

    .line 391
    :cond_23
    move-object/from16 v0, p12

    .line 393
    goto :goto_1b

    .line 394
    :cond_24
    move/from16 v19, v0

    .line 396
    and-int/lit16 v0, v10, 0x180

    .line 398
    if-nez v0, :cond_23

    .line 400
    move-object/from16 v0, p12

    .line 402
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 405
    move-result v23

    .line 406
    if-eqz v23, :cond_25

    .line 408
    const/16 v29, 0x100

    .line 410
    goto :goto_1a

    .line 411
    :cond_25
    const/16 v29, 0x80

    .line 413
    :goto_1a
    or-int v19, v19, v29

    .line 415
    :goto_1b
    and-int/lit16 v0, v10, 0xc00

    .line 417
    if-nez v0, :cond_28

    .line 419
    and-int/lit16 v0, v11, 0x2000

    .line 421
    if-nez v0, :cond_26

    .line 423
    move-object/from16 v0, p13

    .line 425
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 428
    move-result v23

    .line 429
    if-eqz v23, :cond_27

    .line 431
    move/from16 v17, v18

    .line 433
    goto :goto_1c

    .line 434
    :cond_26
    move-object/from16 v0, p13

    .line 436
    :cond_27
    :goto_1c
    or-int v19, v19, v17

    .line 438
    goto :goto_1d

    .line 439
    :cond_28
    move-object/from16 v0, p13

    .line 441
    :goto_1d
    and-int/lit16 v0, v10, 0x6000

    .line 443
    if-nez v0, :cond_2a

    .line 445
    move-object/from16 v0, p14

    .line 447
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 450
    move-result v17

    .line 451
    if-eqz v17, :cond_29

    .line 453
    move/from16 v21, v22

    .line 455
    :cond_29
    or-int v19, v19, v21

    .line 457
    :goto_1e
    move/from16 v17, v2

    .line 459
    move/from16 v2, v19

    .line 461
    goto :goto_1f

    .line 462
    :cond_2a
    move-object/from16 v0, p14

    .line 464
    goto :goto_1e

    .line 465
    :goto_1f
    const v18, 0x12492493

    .line 468
    and-int v0, v32, v18

    .line 470
    const/16 v18, 0x1

    .line 472
    const v1, 0x12492492

    .line 475
    const/4 v3, 0x0

    .line 476
    if-ne v0, v1, :cond_2c

    .line 478
    and-int/lit16 v0, v2, 0x2493

    .line 480
    const/16 v1, 0x2492

    .line 482
    if-eq v0, v1, :cond_2b

    .line 484
    goto :goto_20

    .line 485
    :cond_2b
    move v0, v3

    .line 486
    goto :goto_21

    .line 487
    :cond_2c
    :goto_20
    move/from16 v0, v18

    .line 489
    :goto_21
    and-int/lit8 v1, v32, 0x1

    .line 491
    invoke-interface {v6, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 494
    move-result v0

    .line 495
    if-eqz v0, :cond_41

    .line 497
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u0()V

    .line 500
    and-int/lit8 v0, v9, 0x1

    .line 502
    const v19, -0x1c00001

    .line 505
    if-eqz v0, :cond_31

    .line 507
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->H()Z

    .line 510
    move-result v0

    .line 511
    if-eqz v0, :cond_2d

    .line 513
    goto :goto_22

    .line 514
    :cond_2d
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 517
    and-int/lit16 v0, v11, 0x80

    .line 519
    if-eqz v0, :cond_2e

    .line 521
    and-int v32, v32, v19

    .line 523
    :cond_2e
    and-int/lit16 v0, v11, 0x800

    .line 525
    if-eqz v0, :cond_2f

    .line 527
    and-int/lit8 v2, v2, -0x71

    .line 529
    :cond_2f
    and-int/lit16 v0, v11, 0x2000

    .line 531
    if-eqz v0, :cond_30

    .line 533
    and-int/lit16 v2, v2, -0x1c01

    .line 535
    :cond_30
    move-object/from16 v1, p0

    .line 537
    move-object/from16 v10, p3

    .line 539
    move/from16 v3, p9

    .line 541
    move-object/from16 v12, p10

    .line 543
    move-object/from16 v11, p11

    .line 545
    move v4, v2

    .line 546
    move-object/from16 v17, v6

    .line 548
    move v9, v7

    .line 549
    move-object v0, v8

    .line 550
    move-object v13, v14

    .line 551
    move/from16 v14, v32

    .line 553
    move-object/from16 v2, p2

    .line 555
    move/from16 v6, p8

    .line 557
    move-object/from16 v7, p13

    .line 559
    move v8, v5

    .line 560
    move-object v5, v15

    .line 561
    move-object/from16 v15, p12

    .line 563
    goto/16 :goto_2f

    .line 565
    :cond_31
    :goto_22
    if-eqz v4, :cond_32

    .line 567
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 569
    move-object/from16 v21, v0

    .line 571
    goto :goto_23

    .line 572
    :cond_32
    move-object/from16 v21, v8

    .line 574
    :goto_23
    if-eqz v13, :cond_33

    .line 576
    int-to-float v0, v3

    .line 577
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 580
    move-result-object v0

    .line 581
    move-object v13, v0

    .line 582
    goto :goto_24

    .line 583
    :cond_33
    move-object/from16 v13, p2

    .line 585
    :goto_24
    if-eqz v16, :cond_34

    .line 587
    sget-object v0, Landroidx/compose/foundation/pager/q$a;->a:Landroidx/compose/foundation/pager/q$a;

    .line 589
    move-object/from16 v16, v0

    .line 591
    goto :goto_25

    .line 592
    :cond_34
    move-object/from16 v16, p3

    .line 594
    :goto_25
    if-eqz v20, :cond_35

    .line 596
    move/from16 v20, v3

    .line 598
    goto :goto_26

    .line 599
    :cond_35
    move/from16 v20, v5

    .line 601
    :goto_26
    if-eqz v24, :cond_36

    .line 603
    int-to-float v0, v3

    .line 604
    move/from16 v22, v0

    .line 606
    goto :goto_27

    .line 607
    :cond_36
    move/from16 v22, v7

    .line 609
    :goto_27
    if-eqz v27, :cond_37

    .line 611
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 613
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->m()Landroidx/compose/ui/e$b;

    .line 616
    move-result-object v0

    .line 617
    move-object v14, v0

    .line 618
    :cond_37
    and-int/lit16 v0, v11, 0x80

    .line 620
    if-eqz v0, :cond_38

    .line 622
    sget-object v0, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 624
    and-int/lit8 v1, v32, 0xe

    .line 626
    or-int v7, v1, v25

    .line 628
    const/4 v4, 0x0

    .line 629
    const/4 v5, 0x0

    .line 630
    move v1, v2

    .line 631
    const/4 v2, 0x0

    .line 632
    move v8, v3

    .line 633
    const/4 v3, 0x0

    .line 634
    move v15, v8

    .line 635
    const/16 v8, 0x1e

    .line 637
    move/from16 v23, v17

    .line 639
    move/from16 v17, v1

    .line 641
    move-object/from16 v1, p0

    .line 643
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/foundation/pager/z;->b(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 646
    move-result-object v0

    .line 647
    and-int v32, v32, v19

    .line 649
    move v8, v15

    .line 650
    move-object v15, v0

    .line 651
    goto :goto_28

    .line 652
    :cond_38
    move-object/from16 v1, p0

    .line 654
    move v8, v3

    .line 655
    move/from16 v23, v17

    .line 657
    move/from16 v17, v2

    .line 659
    :goto_28
    if-eqz v12, :cond_39

    .line 661
    goto :goto_29

    .line 662
    :cond_39
    move/from16 v18, p8

    .line 664
    :goto_29
    if-eqz v31, :cond_3a

    .line 666
    move v0, v8

    .line 667
    goto :goto_2a

    .line 668
    :cond_3a
    move/from16 v0, p9

    .line 670
    :goto_2a
    if-eqz v33, :cond_3b

    .line 672
    const/4 v2, 0x0

    .line 673
    goto :goto_2b

    .line 674
    :cond_3b
    move-object/from16 v2, p10

    .line 676
    :goto_2b
    and-int/lit16 v3, v11, 0x800

    .line 678
    if-eqz v3, :cond_3c

    .line 680
    sget-object v3, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 682
    sget-object v4, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 684
    and-int/lit8 v5, v32, 0xe

    .line 686
    or-int/lit16 v5, v5, 0x1b0

    .line 688
    invoke-virtual {v3, v1, v4, v6, v5}, Landroidx/compose/foundation/pager/z;->d(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;

    .line 691
    move-result-object v3

    .line 692
    and-int/lit8 v4, v17, -0x71

    .line 694
    goto :goto_2c

    .line 695
    :cond_3c
    move-object/from16 v3, p11

    .line 697
    move/from16 v4, v17

    .line 699
    :goto_2c
    if-eqz v23, :cond_3d

    .line 701
    sget-object v5, Landroidx/compose/foundation/gestures/snapping/o$c;->a:Landroidx/compose/foundation/gestures/snapping/o$c;

    .line 703
    goto :goto_2d

    .line 704
    :cond_3d
    move-object/from16 v5, p12

    .line 706
    :goto_2d
    and-int/lit16 v7, v11, 0x2000

    .line 708
    if-eqz v7, :cond_3e

    .line 710
    invoke-static {v6, v8}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 713
    move-result-object v7

    .line 714
    and-int/lit16 v4, v4, -0x1c01

    .line 716
    move-object v8, v15

    .line 717
    move-object v15, v5

    .line 718
    move-object v5, v8

    .line 719
    :goto_2e
    move-object v12, v2

    .line 720
    move-object v11, v3

    .line 721
    move-object/from16 v17, v6

    .line 723
    move-object v2, v13

    .line 724
    move-object v13, v14

    .line 725
    move-object/from16 v10, v16

    .line 727
    move/from16 v6, v18

    .line 729
    move/from16 v8, v20

    .line 731
    move/from16 v9, v22

    .line 733
    move/from16 v14, v32

    .line 735
    move v3, v0

    .line 736
    move-object/from16 v0, v21

    .line 738
    goto :goto_2f

    .line 739
    :cond_3e
    move-object v7, v15

    .line 740
    move-object v15, v5

    .line 741
    move-object v5, v7

    .line 742
    move-object/from16 v7, p13

    .line 744
    goto :goto_2e

    .line 745
    :goto_2f
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->i0()V

    .line 748
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 751
    move-result v16

    .line 752
    move-object/from16 p1, v0

    .line 754
    if-eqz v16, :cond_3f

    .line 756
    const-string v0, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:262)"

    .line 758
    const v1, -0x5ecb3657

    .line 761
    invoke-static {v1, v14, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 764
    :cond_3f
    move v0, v4

    .line 765
    sget-object v4, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 767
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 769
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 772
    move-result-object v1

    .line 773
    shr-int/lit8 v16, v14, 0x3

    .line 775
    move/from16 p2, v0

    .line 777
    and-int/lit8 v0, v16, 0xe

    .line 779
    or-int/lit16 v0, v0, 0x6000

    .line 781
    shl-int/lit8 v16, v14, 0x3

    .line 783
    and-int/lit8 v16, v16, 0x70

    .line 785
    or-int v0, v0, v16

    .line 787
    move/from16 p3, v0

    .line 789
    and-int/lit16 v0, v14, 0x380

    .line 791
    or-int v0, p3, v0

    .line 793
    move/from16 p3, v0

    .line 795
    shr-int/lit8 v0, v14, 0x12

    .line 797
    and-int/lit16 v0, v0, 0x1c00

    .line 799
    or-int v0, p3, v0

    .line 801
    shr-int/lit8 v16, v14, 0x6

    .line 803
    const/high16 v18, 0x70000

    .line 805
    and-int v18, v16, v18

    .line 807
    or-int v0, v0, v18

    .line 809
    const/high16 v18, 0x380000

    .line 811
    and-int v16, v16, v18

    .line 813
    or-int v0, v0, v16

    .line 815
    shl-int/lit8 v16, p2, 0xc

    .line 817
    const/high16 v18, 0x1c00000

    .line 819
    and-int v16, v16, v18

    .line 821
    or-int v0, v0, v16

    .line 823
    shl-int/lit8 v16, v14, 0xc

    .line 825
    const/high16 v18, 0xe000000

    .line 827
    and-int v18, v16, v18

    .line 829
    or-int v0, v0, v18

    .line 831
    const/high16 v18, 0x70000000

    .line 833
    and-int v16, v16, v18

    .line 835
    or-int v18, v0, v16

    .line 837
    shr-int/lit8 v0, v14, 0x9

    .line 839
    and-int/lit8 v14, v0, 0xe

    .line 841
    or-int/lit16 v14, v14, 0x6000

    .line 843
    and-int/lit8 v16, p2, 0x70

    .line 845
    or-int v14, v14, v16

    .line 847
    move-object/from16 p3, v1

    .line 849
    shl-int/lit8 v1, p2, 0x6

    .line 851
    move-object/from16 p4, v2

    .line 853
    and-int/lit16 v2, v1, 0x380

    .line 855
    or-int/2addr v2, v14

    .line 856
    and-int/lit16 v0, v0, 0x1c00

    .line 858
    or-int/2addr v0, v2

    .line 859
    shl-int/lit8 v2, p2, 0x9

    .line 861
    const/high16 v14, 0x70000

    .line 863
    and-int/2addr v2, v14

    .line 864
    or-int/2addr v0, v2

    .line 865
    const/high16 v2, 0x380000

    .line 867
    and-int/2addr v1, v2

    .line 868
    or-int v19, v0, v1

    .line 870
    const/16 v20, 0x0

    .line 872
    move-object/from16 v1, p0

    .line 874
    move-object/from16 v0, p1

    .line 876
    move-object/from16 v14, p3

    .line 878
    move-object/from16 v2, p4

    .line 880
    move-object/from16 v16, p14

    .line 882
    invoke-static/range {v0 .. v20}, Landroidx/compose/foundation/pager/k;->f(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 885
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 888
    move-result v1

    .line 889
    if-eqz v1, :cond_40

    .line 891
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 894
    :cond_40
    move v4, v8

    .line 895
    move-object v8, v5

    .line 896
    move v5, v4

    .line 897
    move v4, v9

    .line 898
    move v9, v6

    .line 899
    move v6, v4

    .line 900
    move-object v4, v12

    .line 901
    move-object v12, v11

    .line 902
    move-object v11, v4

    .line 903
    move-object v14, v7

    .line 904
    move-object v4, v10

    .line 905
    move-object v7, v13

    .line 906
    move-object v13, v15

    .line 907
    move v10, v3

    .line 908
    move-object v3, v2

    .line 909
    move-object v2, v0

    .line 910
    goto :goto_30

    .line 911
    :cond_41
    move-object/from16 v17, v6

    .line 913
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 916
    move-object/from16 v3, p2

    .line 918
    move-object/from16 v4, p3

    .line 920
    move/from16 v9, p8

    .line 922
    move/from16 v10, p9

    .line 924
    move-object/from16 v11, p10

    .line 926
    move-object/from16 v12, p11

    .line 928
    move-object/from16 v13, p12

    .line 930
    move v6, v7

    .line 931
    move-object v2, v8

    .line 932
    move-object v7, v14

    .line 933
    move-object v8, v15

    .line 934
    move-object/from16 v14, p13

    .line 936
    :goto_30
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 939
    move-result-object v19

    .line 940
    if-eqz v19, :cond_42

    .line 942
    new-instance v0, Landroidx/compose/foundation/pager/h0;

    .line 944
    move-object/from16 v1, p0

    .line 946
    move-object/from16 v15, p14

    .line 948
    move/from16 v16, p16

    .line 950
    move/from16 v17, p17

    .line 952
    move/from16 v18, p18

    .line 954
    invoke-direct/range {v0 .. v18}, Landroidx/compose/foundation/pager/h0;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;III)V

    .line 957
    move-object/from16 v1, v19

    .line 959
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 961
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 964
    :cond_42
    return-void
.end method

.method public static final o(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V
    .locals 34
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x41cc
        key = -0x57e3d911
        startOffset = 0x3c2d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use the non deprecated overload"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v9, p15

    .line 5
    move/from16 v10, p16

    .line 7
    move/from16 v11, p17

    .line 9
    const v12, -0x57e3d911

    .line 12
    move-object/from16 v0, p14

    .line 14
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v15

    .line 18
    and-int/lit8 v0, v9, 0x6

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v9

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v11, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v0, v0, 0x30

    .line 40
    :cond_2
    move-object/from16 v7, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v7, v9, 0x30

    .line 45
    if-nez v7, :cond_2

    .line 47
    move-object/from16 v7, p1

    .line 49
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v8

    .line 53
    if-eqz v8, :cond_4

    .line 55
    const/16 v8, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v8, 0x10

    .line 60
    :goto_2
    or-int/2addr v0, v8

    .line 61
    :goto_3
    and-int/lit8 v8, v11, 0x4

    .line 63
    if-eqz v8, :cond_6

    .line 65
    or-int/lit16 v0, v0, 0x180

    .line 67
    :cond_5
    move-object/from16 v2, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v2, v9, 0x180

    .line 72
    if-nez v2, :cond_5

    .line 74
    move-object/from16 v2, p2

    .line 76
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v16

    .line 80
    if-eqz v16, :cond_7

    .line 82
    const/16 v16, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v16, 0x80

    .line 87
    :goto_4
    or-int v0, v0, v16

    .line 89
    :goto_5
    and-int/lit8 v16, v11, 0x8

    .line 91
    const/16 v17, 0x400

    .line 93
    const/16 v18, 0x800

    .line 95
    if-eqz v16, :cond_9

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_8
    move-object/from16 v3, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_9
    and-int/lit16 v3, v9, 0xc00

    .line 104
    if-nez v3, :cond_8

    .line 106
    move-object/from16 v3, p3

    .line 108
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v20

    .line 112
    if-eqz v20, :cond_a

    .line 114
    move/from16 v20, v18

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    move/from16 v20, v17

    .line 119
    :goto_6
    or-int v0, v0, v20

    .line 121
    :goto_7
    and-int/lit8 v20, v11, 0x10

    .line 123
    if-eqz v20, :cond_c

    .line 125
    or-int/lit16 v0, v0, 0x6000

    .line 127
    :cond_b
    move/from16 v5, p4

    .line 129
    goto :goto_9

    .line 130
    :cond_c
    and-int/lit16 v5, v9, 0x6000

    .line 132
    if-nez v5, :cond_b

    .line 134
    move/from16 v5, p4

    .line 136
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 139
    move-result v22

    .line 140
    if-eqz v22, :cond_d

    .line 142
    const/16 v22, 0x4000

    .line 144
    goto :goto_8

    .line 145
    :cond_d
    const/16 v22, 0x2000

    .line 147
    :goto_8
    or-int v0, v0, v22

    .line 149
    :goto_9
    and-int/lit8 v22, v11, 0x20

    .line 151
    const/high16 v23, 0x30000

    .line 153
    if-eqz v22, :cond_e

    .line 155
    or-int v0, v0, v23

    .line 157
    move/from16 v6, p5

    .line 159
    goto :goto_b

    .line 160
    :cond_e
    and-int v24, v9, v23

    .line 162
    move/from16 v6, p5

    .line 164
    if-nez v24, :cond_10

    .line 166
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 169
    move-result v25

    .line 170
    if-eqz v25, :cond_f

    .line 172
    const/high16 v25, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_f
    const/high16 v25, 0x10000

    .line 177
    :goto_a
    or-int v0, v0, v25

    .line 179
    :cond_10
    :goto_b
    and-int/lit8 v25, v11, 0x40

    .line 181
    const/high16 v26, 0x180000

    .line 183
    if-eqz v25, :cond_11

    .line 185
    or-int v0, v0, v26

    .line 187
    move-object/from16 v13, p6

    .line 189
    goto :goto_d

    .line 190
    :cond_11
    and-int v26, v9, v26

    .line 192
    move-object/from16 v13, p6

    .line 194
    if-nez v26, :cond_13

    .line 196
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 199
    move-result v27

    .line 200
    if-eqz v27, :cond_12

    .line 202
    const/high16 v27, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_12
    const/high16 v27, 0x80000

    .line 207
    :goto_c
    or-int v0, v0, v27

    .line 209
    :cond_13
    :goto_d
    const/high16 v27, 0xc00000

    .line 211
    and-int v27, v9, v27

    .line 213
    if-nez v27, :cond_16

    .line 215
    and-int/lit16 v14, v11, 0x80

    .line 217
    if-nez v14, :cond_14

    .line 219
    move-object/from16 v14, p7

    .line 221
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 224
    move-result v28

    .line 225
    if-eqz v28, :cond_15

    .line 227
    const/high16 v28, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_14
    move-object/from16 v14, p7

    .line 232
    :cond_15
    const/high16 v28, 0x400000

    .line 234
    :goto_e
    or-int v0, v0, v28

    .line 236
    goto :goto_f

    .line 237
    :cond_16
    move-object/from16 v14, p7

    .line 239
    :goto_f
    and-int/lit16 v12, v11, 0x100

    .line 241
    const/high16 v29, 0x6000000

    .line 243
    if-eqz v12, :cond_17

    .line 245
    or-int v0, v0, v29

    .line 247
    move/from16 v2, p8

    .line 249
    goto :goto_11

    .line 250
    :cond_17
    and-int v29, v9, v29

    .line 252
    move/from16 v2, p8

    .line 254
    if-nez v29, :cond_19

    .line 256
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 259
    move-result v29

    .line 260
    if-eqz v29, :cond_18

    .line 262
    const/high16 v29, 0x4000000

    .line 264
    goto :goto_10

    .line 265
    :cond_18
    const/high16 v29, 0x2000000

    .line 267
    :goto_10
    or-int v0, v0, v29

    .line 269
    :cond_19
    :goto_11
    and-int/lit16 v2, v11, 0x200

    .line 271
    const/high16 v29, 0x30000000

    .line 273
    if-eqz v2, :cond_1a

    .line 275
    or-int v0, v0, v29

    .line 277
    move/from16 v30, v0

    .line 279
    move/from16 v29, v2

    .line 281
    move/from16 v2, p9

    .line 283
    goto :goto_14

    .line 284
    :cond_1a
    and-int v29, v9, v29

    .line 286
    if-nez v29, :cond_1c

    .line 288
    move/from16 v29, v2

    .line 290
    move/from16 v2, p9

    .line 292
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 295
    move-result v30

    .line 296
    if-eqz v30, :cond_1b

    .line 298
    const/high16 v30, 0x20000000

    .line 300
    goto :goto_12

    .line 301
    :cond_1b
    const/high16 v30, 0x10000000

    .line 303
    :goto_12
    or-int v0, v0, v30

    .line 305
    :goto_13
    move/from16 v30, v0

    .line 307
    goto :goto_14

    .line 308
    :cond_1c
    move/from16 v29, v2

    .line 310
    move/from16 v2, p9

    .line 312
    goto :goto_13

    .line 313
    :goto_14
    and-int/lit16 v0, v11, 0x400

    .line 315
    if-eqz v0, :cond_1d

    .line 317
    or-int/lit8 v19, v10, 0x6

    .line 319
    move-object/from16 v2, p10

    .line 321
    goto :goto_16

    .line 322
    :cond_1d
    and-int/lit8 v31, v10, 0x6

    .line 324
    move-object/from16 v2, p10

    .line 326
    if-nez v31, :cond_1f

    .line 328
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 331
    move-result v31

    .line 332
    if-eqz v31, :cond_1e

    .line 334
    const/16 v19, 0x4

    .line 336
    goto :goto_15

    .line 337
    :cond_1e
    const/16 v19, 0x2

    .line 339
    :goto_15
    or-int v19, v10, v19

    .line 341
    goto :goto_16

    .line 342
    :cond_1f
    move/from16 v19, v10

    .line 344
    :goto_16
    and-int/lit8 v31, v10, 0x30

    .line 346
    if-nez v31, :cond_22

    .line 348
    move/from16 v31, v0

    .line 350
    and-int/lit16 v0, v11, 0x800

    .line 352
    if-nez v0, :cond_20

    .line 354
    move-object/from16 v0, p11

    .line 356
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 359
    move-result v32

    .line 360
    if-eqz v32, :cond_21

    .line 362
    const/16 v21, 0x20

    .line 364
    goto :goto_17

    .line 365
    :cond_20
    move-object/from16 v0, p11

    .line 367
    :cond_21
    const/16 v21, 0x10

    .line 369
    :goto_17
    or-int v19, v19, v21

    .line 371
    :goto_18
    move/from16 v0, v19

    .line 373
    goto :goto_19

    .line 374
    :cond_22
    move/from16 v31, v0

    .line 376
    move-object/from16 v0, p11

    .line 378
    goto :goto_18

    .line 379
    :goto_19
    and-int/lit16 v2, v11, 0x1000

    .line 381
    if-eqz v2, :cond_24

    .line 383
    or-int/lit16 v0, v0, 0x180

    .line 385
    move/from16 v19, v0

    .line 387
    :cond_23
    move-object/from16 v0, p12

    .line 389
    goto :goto_1b

    .line 390
    :cond_24
    move/from16 v19, v0

    .line 392
    and-int/lit16 v0, v10, 0x180

    .line 394
    if-nez v0, :cond_23

    .line 396
    move-object/from16 v0, p12

    .line 398
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 401
    move-result v21

    .line 402
    if-eqz v21, :cond_25

    .line 404
    const/16 v26, 0x100

    .line 406
    goto :goto_1a

    .line 407
    :cond_25
    const/16 v26, 0x80

    .line 409
    :goto_1a
    or-int v19, v19, v26

    .line 411
    :goto_1b
    and-int/lit16 v0, v10, 0xc00

    .line 413
    if-nez v0, :cond_27

    .line 415
    move-object/from16 v0, p13

    .line 417
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 420
    move-result v21

    .line 421
    if-eqz v21, :cond_26

    .line 423
    move/from16 v17, v18

    .line 425
    :cond_26
    or-int v19, v19, v17

    .line 427
    :goto_1c
    move/from16 v17, v2

    .line 429
    move/from16 v2, v19

    .line 431
    goto :goto_1d

    .line 432
    :cond_27
    move-object/from16 v0, p13

    .line 434
    goto :goto_1c

    .line 435
    :goto_1d
    const v18, 0x12492493

    .line 438
    and-int v0, v30, v18

    .line 440
    const/16 v18, 0x1

    .line 442
    const v1, 0x12492492

    .line 445
    const/4 v3, 0x0

    .line 446
    if-ne v0, v1, :cond_29

    .line 448
    and-int/lit16 v0, v2, 0x493

    .line 450
    const/16 v1, 0x492

    .line 452
    if-eq v0, v1, :cond_28

    .line 454
    goto :goto_1e

    .line 455
    :cond_28
    move v0, v3

    .line 456
    goto :goto_1f

    .line 457
    :cond_29
    :goto_1e
    move/from16 v0, v18

    .line 459
    :goto_1f
    and-int/lit8 v1, v30, 0x1

    .line 461
    invoke-interface {v15, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 464
    move-result v0

    .line 465
    if-eqz v0, :cond_3c

    .line 467
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 470
    and-int/lit8 v0, v9, 0x1

    .line 472
    const v19, -0x1c00001

    .line 475
    if-eqz v0, :cond_2d

    .line 477
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 480
    move-result v0

    .line 481
    if-eqz v0, :cond_2a

    .line 483
    goto :goto_20

    .line 484
    :cond_2a
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 487
    and-int/lit16 v0, v11, 0x80

    .line 489
    if-eqz v0, :cond_2b

    .line 491
    and-int v30, v30, v19

    .line 493
    :cond_2b
    and-int/lit16 v0, v11, 0x800

    .line 495
    if-eqz v0, :cond_2c

    .line 497
    and-int/lit8 v2, v2, -0x71

    .line 499
    :cond_2c
    move-object/from16 v1, p0

    .line 501
    move/from16 v8, p8

    .line 503
    move/from16 v9, p9

    .line 505
    move-object/from16 v10, p10

    .line 507
    move-object/from16 v11, p11

    .line 509
    move-object/from16 v12, p12

    .line 511
    move v0, v3

    .line 512
    move v4, v5

    .line 513
    move v5, v6

    .line 514
    move-object/from16 v21, v7

    .line 516
    move-object v7, v14

    .line 517
    move-object v6, v15

    .line 518
    move/from16 v14, v30

    .line 520
    move-object/from16 v3, p3

    .line 522
    move v15, v2

    .line 523
    move-object/from16 v2, p2

    .line 525
    goto/16 :goto_2c

    .line 527
    :cond_2d
    :goto_20
    if-eqz v4, :cond_2e

    .line 529
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 531
    move-object/from16 v21, v0

    .line 533
    goto :goto_21

    .line 534
    :cond_2e
    move-object/from16 v21, v7

    .line 536
    :goto_21
    if-eqz v8, :cond_2f

    .line 538
    int-to-float v0, v3

    .line 539
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 542
    move-result-object v0

    .line 543
    move-object/from16 v24, v0

    .line 545
    goto :goto_22

    .line 546
    :cond_2f
    move-object/from16 v24, p2

    .line 548
    :goto_22
    if-eqz v16, :cond_30

    .line 550
    sget-object v0, Landroidx/compose/foundation/pager/q$a;->a:Landroidx/compose/foundation/pager/q$a;

    .line 552
    move-object/from16 v16, v0

    .line 554
    goto :goto_23

    .line 555
    :cond_30
    move-object/from16 v16, p3

    .line 557
    :goto_23
    if-eqz v20, :cond_31

    .line 559
    move/from16 v20, v3

    .line 561
    goto :goto_24

    .line 562
    :cond_31
    move/from16 v20, v5

    .line 564
    :goto_24
    if-eqz v22, :cond_32

    .line 566
    int-to-float v0, v3

    .line 567
    move/from16 v22, v0

    .line 569
    goto :goto_25

    .line 570
    :cond_32
    move/from16 v22, v6

    .line 572
    :goto_25
    if-eqz v25, :cond_33

    .line 574
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 576
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->m()Landroidx/compose/ui/e$b;

    .line 579
    move-result-object v0

    .line 580
    move-object v13, v0

    .line 581
    :cond_33
    and-int/lit16 v0, v11, 0x80

    .line 583
    if-eqz v0, :cond_34

    .line 585
    sget-object v0, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 587
    and-int/lit8 v1, v30, 0xe

    .line 589
    or-int v7, v1, v23

    .line 591
    const/4 v4, 0x0

    .line 592
    const/4 v5, 0x0

    .line 593
    move v1, v2

    .line 594
    const/4 v2, 0x0

    .line 595
    move v6, v3

    .line 596
    const/4 v3, 0x0

    .line 597
    const/16 v8, 0x1e

    .line 599
    move v14, v6

    .line 600
    move-object v6, v15

    .line 601
    move v15, v1

    .line 602
    move-object/from16 v1, p0

    .line 604
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/foundation/pager/z;->b(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 607
    move-result-object v0

    .line 608
    and-int v30, v30, v19

    .line 610
    move/from16 v33, v14

    .line 612
    move-object v14, v0

    .line 613
    move/from16 v0, v33

    .line 615
    goto :goto_26

    .line 616
    :cond_34
    move-object/from16 v1, p0

    .line 618
    move v0, v3

    .line 619
    move-object v6, v15

    .line 620
    move v15, v2

    .line 621
    :goto_26
    if-eqz v12, :cond_35

    .line 623
    goto :goto_27

    .line 624
    :cond_35
    move/from16 v18, p8

    .line 626
    :goto_27
    if-eqz v29, :cond_36

    .line 628
    move v2, v0

    .line 629
    goto :goto_28

    .line 630
    :cond_36
    move/from16 v2, p9

    .line 632
    :goto_28
    if-eqz v31, :cond_37

    .line 634
    const/4 v3, 0x0

    .line 635
    goto :goto_29

    .line 636
    :cond_37
    move-object/from16 v3, p10

    .line 638
    :goto_29
    and-int/lit16 v4, v11, 0x800

    .line 640
    if-eqz v4, :cond_38

    .line 642
    sget-object v4, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 644
    sget-object v5, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 646
    and-int/lit8 v7, v30, 0xe

    .line 648
    or-int/lit16 v7, v7, 0x1b0

    .line 650
    invoke-virtual {v4, v1, v5, v6, v7}, Landroidx/compose/foundation/pager/z;->d(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;

    .line 653
    move-result-object v4

    .line 654
    and-int/lit8 v5, v15, -0x71

    .line 656
    move v15, v5

    .line 657
    goto :goto_2a

    .line 658
    :cond_38
    move-object/from16 v4, p11

    .line 660
    :goto_2a
    if-eqz v17, :cond_39

    .line 662
    sget-object v5, Landroidx/compose/foundation/gestures/snapping/o$c;->a:Landroidx/compose/foundation/gestures/snapping/o$c;

    .line 664
    move v9, v2

    .line 665
    move-object v10, v3

    .line 666
    move-object v11, v4

    .line 667
    move-object v12, v5

    .line 668
    :goto_2b
    move-object v7, v14

    .line 669
    move-object/from16 v3, v16

    .line 671
    move/from16 v8, v18

    .line 673
    move/from16 v4, v20

    .line 675
    move/from16 v5, v22

    .line 677
    move-object/from16 v2, v24

    .line 679
    move/from16 v14, v30

    .line 681
    goto :goto_2c

    .line 682
    :cond_39
    move-object/from16 v12, p12

    .line 684
    move v9, v2

    .line 685
    move-object v10, v3

    .line 686
    move-object v11, v4

    .line 687
    goto :goto_2b

    .line 688
    :goto_2c
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->i0()V

    .line 691
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 694
    move-result v16

    .line 695
    if-eqz v16, :cond_3a

    .line 697
    const-string v0, "androidx.compose.foundation.pager.VerticalPager (Pager.kt:302)"

    .line 699
    const v1, -0x57e3d911

    .line 702
    invoke-static {v1, v14, v15, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 705
    const/4 v0, 0x0

    .line 706
    :cond_3a
    invoke-static {v6, v0}, Landroidx/compose/foundation/i5;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;

    .line 709
    move-result-object v0

    .line 710
    const v1, 0x7ffffffe

    .line 713
    and-int v16, v14, v1

    .line 715
    and-int/lit16 v1, v15, 0x3fe

    .line 717
    shl-int/lit8 v14, v15, 0x3

    .line 719
    const v15, 0xe000

    .line 722
    and-int/2addr v14, v15

    .line 723
    or-int v17, v1, v14

    .line 725
    const/16 v18, 0x0

    .line 727
    move-object/from16 v14, p13

    .line 729
    move-object v15, v6

    .line 730
    move-object v6, v13

    .line 731
    move-object/from16 v1, v21

    .line 733
    move-object v13, v0

    .line 734
    move-object/from16 v0, p0

    .line 736
    invoke-static/range {v0 .. v18}, Landroidx/compose/foundation/pager/k0;->n(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 739
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 742
    move-result v0

    .line 743
    if-eqz v0, :cond_3b

    .line 745
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 748
    :cond_3b
    move-object v13, v12

    .line 749
    move-object v12, v11

    .line 750
    move-object v11, v10

    .line 751
    move v10, v9

    .line 752
    move v9, v8

    .line 753
    move-object v8, v7

    .line 754
    move-object v7, v6

    .line 755
    move v6, v5

    .line 756
    move v5, v4

    .line 757
    move-object v4, v3

    .line 758
    move-object v3, v2

    .line 759
    move-object v2, v1

    .line 760
    goto :goto_2d

    .line 761
    :cond_3c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 764
    move-object/from16 v3, p2

    .line 766
    move-object/from16 v4, p3

    .line 768
    move/from16 v9, p8

    .line 770
    move/from16 v10, p9

    .line 772
    move-object/from16 v11, p10

    .line 774
    move-object/from16 v12, p11

    .line 776
    move-object v2, v7

    .line 777
    move-object v7, v13

    .line 778
    move-object v8, v14

    .line 779
    move-object/from16 v13, p12

    .line 781
    :goto_2d
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 784
    move-result-object v18

    .line 785
    if-eqz v18, :cond_3d

    .line 787
    new-instance v0, Landroidx/compose/foundation/pager/c0;

    .line 789
    move-object/from16 v1, p0

    .line 791
    move-object/from16 v14, p13

    .line 793
    move/from16 v15, p15

    .line 795
    move/from16 v16, p16

    .line 797
    move/from16 v17, p17

    .line 799
    invoke-direct/range {v0 .. v17}, Landroidx/compose/foundation/pager/c0;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;III)V

    .line 802
    move-object/from16 v1, v18

    .line 804
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 806
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 809
    :cond_3d
    return-void
.end method

.method private static final p(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 20

    .prologue
    .line 1
    or-int/lit8 v0, p15, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v17

    .line 7
    invoke-static/range {p16 .. p16}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v18

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move/from16 v19, p17

    .line 43
    move-object/from16 v16, p18

    .line 45
    invoke-static/range {v1 .. v19}, Landroidx/compose/foundation/pager/k0;->n(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 48
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object v0
.end method

.method private static final q(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 19

    .prologue
    .line 1
    or-int/lit8 v0, p14, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v16

    .line 7
    invoke-static/range {p15 .. p15}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v17

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move/from16 v18, p16

    .line 41
    move-object/from16 v15, p17

    .line 43
    invoke-static/range {v1 .. v18}, Landroidx/compose/foundation/pager/k0;->o(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method

.method public static final r(Landroidx/compose/foundation/gestures/snapping/o;IIIIIIFI)I
    .locals 7
    .param p0    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    move v1, p1

    .line 3
    move v2, p2

    .line 4
    move v3, p4

    .line 5
    move v4, p5

    .line 6
    move v5, p6

    .line 7
    move v6, p8

    .line 8
    invoke-interface/range {v0 .. v6}, Landroidx/compose/foundation/gestures/snapping/o;->a(IIIIII)I

    .line 11
    move-result p0

    .line 12
    int-to-float p0, p0

    .line 13
    add-int p2, v2, p3

    .line 15
    int-to-float p1, p2

    .line 16
    mul-float/2addr p7, p1

    .line 17
    sub-float/2addr p0, p7

    .line 18
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method private static final s(Lkotlin/jvm/functions/Function0;)V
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

.method public static final t(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;ZLkotlinx/coroutines/r0;Z)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p4, :cond_0

    .line 3
    sget-object p4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 5
    new-instance v0, Landroidx/compose/foundation/pager/b0;

    .line 7
    invoke-direct {v0, p2, p1, p3}, Landroidx/compose/foundation/pager/b0;-><init>(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V

    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 p2, 0x0

    .line 12
    const/4 p3, 0x1

    .line 13
    invoke-static {p4, p2, v0, p3, p1}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 16
    move-result-object p1

    .line 17
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 24
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static final u(ZLandroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_0

    .line 5
    new-instance p0, Landroidx/compose/foundation/pager/d0;

    .line 7
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/pager/d0;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V

    .line 10
    invoke-static {p3, v1, p0, v0, v1}, Landroidx/compose/ui/semantics/h0;->k1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 13
    new-instance p0, Landroidx/compose/foundation/pager/e0;

    .line 15
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/pager/e0;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V

    .line 18
    invoke-static {p3, v1, p0, v0, v1}, Landroidx/compose/ui/semantics/h0;->e1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Landroidx/compose/foundation/pager/f0;

    .line 24
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/pager/f0;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V

    .line 27
    invoke-static {p3, v1, p0, v0, v1}, Landroidx/compose/ui/semantics/h0;->g1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 30
    new-instance p0, Landroidx/compose/foundation/pager/g0;

    .line 32
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/pager/g0;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)V

    .line 35
    invoke-static {p3, v1, p0, v0, v1}, Landroidx/compose/ui/semantics/h0;->i1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 38
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    return-object p0
.end method

.method private static final v(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->z(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final w(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->A(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final x(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->z(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final y(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k0;->A(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final z(Landroidx/compose/foundation/pager/o1;Lkotlinx/coroutines/r0;)Z
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->l()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v4, Landroidx/compose/foundation/pager/k0$a;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/pager/k0$a;-><init>(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method
