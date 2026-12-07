.class public final Landroidx/compose/material3/ag;
.super Ljava/lang/Object;
.source "ExposedDropdownMenu.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1564\n1#3:1539\n1282#4,6:1540\n1282#4,6:1546\n1282#4,6:1552\n1282#4,6:1558\n1282#4,6:1568\n1282#4,6:1574\n1282#4,6:1580\n1282#4,6:1586\n1282#4,6:1633\n1282#4,6:1639\n1282#4,6:1645\n66#5:1565\n69#5:1566\n72#5:1567\n70#6:1592\n67#6,9:1593\n77#6:1632\n79#7,6:1602\n86#7,3:1617\n89#7,2:1626\n93#7:1631\n347#8,9:1608\n356#8,3:1628\n4206#9,6:1620\n85#10:1651\n117#10,2:1652\n78#11:1654\n111#11,2:1655\n78#11:1657\n111#11,2:1658\n54#12:1660\n85#13:1661\n113#14:1662\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n*L\n144#1:1538\n153#1:1564\n148#1:1540,6\n149#1:1546,6\n150#1:1552,6\n152#1:1558,6\n157#1:1568,6\n160#1:1574,6\n163#1:1580,6\n218#1:1586,6\n233#1:1633,6\n243#1:1639,6\n247#1:1645,6\n154#1:1565\n155#1:1566\n156#1:1567\n217#1:1592\n217#1:1593,9\n217#1:1632\n217#1:1602,6\n217#1:1617,3\n217#1:1626,2\n217#1:1631\n217#1:1608,9\n217#1:1628,3\n217#1:1620,6\n148#1:1651\n148#1:1652,2\n149#1:1654\n149#1:1655,2\n150#1:1657\n150#1:1658,2\n220#1:1660\n220#1:1661\n1536#1:1662\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001aS\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0008\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aa\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00112\u0006\u0010\u0012\u001a\u00020\r2\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a)\u0010#\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$\u001a\u0015\u0010&\u001a\u00020\u001f*\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0004\u0008&\u0010\'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010&\"\u0018\u0010.\u001a\u00020\u0000*\u00020+8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010-\"\u0018\u00100\u001a\u00020\u0000*\u00020+8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010-*8\u0008\u0007\u00109\"\u00020\r2\u00020\rB*\u00081\u0012\u0008\u00082\u0012\u0004\u0008\u0008(3\u0012\u001c\u00084\u0012\u0018\u0008\u000bB\u0014\u00085\u0012\u0008\u00086\u0012\u0004\u0008\u0008(7\u0012\u0006\u00088\u0012\u0002\u0008\u000c\u00a8\u0006=\u00b2\u0006\u0010\u0010:\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010;\u001a\u00020!8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010<\u001a\u00020!8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "",
        "expanded",
        "Lkotlin/Function1;",
        "",
        "onExpandedChange",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/material3/kf;",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "h",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/material3/ef;",
        "that",
        "G",
        "(Ljava/lang/String;Ljava/lang/String;)Z",
        "Lkotlin/Function0;",
        "anchorType",
        "Landroidx/compose/runtime/e5;",
        "alwaysFocusable",
        "",
        "expandedDescription",
        "collapsedDescription",
        "toggleDescription",
        "Landroidx/compose/ui/platform/v4;",
        "keyboardController",
        "C",
        "(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/t;",
        "windowBounds",
        "Lo0/j;",
        "anchorBounds",
        "",
        "verticalMargin",
        "B",
        "(Landroidx/compose/ui/unit/t;Lo0/j;I)I",
        "Landroidx/compose/ui/layout/j0;",
        "F",
        "(Landroidx/compose/ui/layout/j0;)Lo0/j;",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "ExposedDropdownMenuItemHorizontalPadding",
        "Landroidx/compose/ui/input/key/c;",
        "H",
        "(Landroid/view/KeyEvent;)Z",
        "isClick",
        "I",
        "isEnterMinusSpacebar",
        "Lkotlin/Deprecated;",
        "message",
        "Renamed to ExposedDropdownMenuAnchorType",
        "replaceWith",
        "Lkotlin/ReplaceWith;",
        "expression",
        "ExposedDropdownMenuAnchorType",
        "imports",
        "MenuAnchorType",
        "anchorCoordinates",
        "anchorWidth",
        "menuMaxHeight",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1537:1\n75#2:1538\n75#2:1564\n1#3:1539\n1282#4,6:1540\n1282#4,6:1546\n1282#4,6:1552\n1282#4,6:1558\n1282#4,6:1568\n1282#4,6:1574\n1282#4,6:1580\n1282#4,6:1586\n1282#4,6:1633\n1282#4,6:1639\n1282#4,6:1645\n66#5:1565\n69#5:1566\n72#5:1567\n70#6:1592\n67#6,9:1593\n77#6:1632\n79#7,6:1602\n86#7,3:1617\n89#7,2:1626\n93#7:1631\n347#8,9:1608\n356#8,3:1628\n4206#9,6:1620\n85#10:1651\n117#10,2:1652\n78#11:1654\n111#11,2:1655\n78#11:1657\n111#11,2:1658\n54#12:1660\n85#13:1661\n113#14:1662\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuKt\n*L\n144#1:1538\n153#1:1564\n148#1:1540,6\n149#1:1546,6\n150#1:1552,6\n152#1:1558,6\n157#1:1568,6\n160#1:1574,6\n163#1:1580,6\n218#1:1586,6\n233#1:1633,6\n243#1:1639,6\n247#1:1645,6\n154#1:1565\n155#1:1566\n156#1:1567\n217#1:1592\n217#1:1593,9\n217#1:1632\n217#1:1602,6\n217#1:1617,3\n217#1:1626,2\n217#1:1631\n217#1:1608,9\n217#1:1628,3\n217#1:1620,6\n148#1:1651\n148#1:1652,2\n149#1:1654\n149#1:1655,2\n150#1:1657\n150#1:1658,2\n220#1:1660\n220#1:1661\n1536#1:1662\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/ag;->a:F

    .line 6
    return-void
.end method

.method public static final synthetic A(Landroid/view/KeyEvent;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ag;->I(Landroid/view/KeyEvent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final B(Landroidx/compose/ui/unit/t;Lo0/j;I)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->B()I

    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, p2

    .line 10
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->j()I

    .line 13
    move-result v2

    .line 14
    sub-int/2addr v2, p2

    .line 15
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 18
    move-result p2

    .line 19
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->j()I

    .line 22
    move-result v3

    .line 23
    int-to-float v3, v3

    .line 24
    cmpl-float p2, p2, v3

    .line 26
    if-gtz p2, :cond_2

    .line 28
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 31
    move-result p2

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->B()I

    .line 35
    move-result p0

    .line 36
    int-to-float p0, p0

    .line 37
    cmpg-float p0, p2, p0

    .line 39
    if-gez p0, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 45
    move-result p0

    .line 46
    int-to-float p2, v1

    .line 47
    sub-float/2addr p0, p2

    .line 48
    int-to-float p2, v2

    .line 49
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 52
    move-result p1

    .line 53
    sub-float/2addr p2, p1

    .line 54
    invoke-static {p0, p2}, Ljava/lang/Math;->max(FF)F

    .line 57
    move-result p0

    .line 58
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 61
    move-result p0

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    sub-int p0, v2, v1

    .line 65
    :goto_1
    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    .line 68
    move-result p0

    .line 69
    return p0
.end method

.method private static final C(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/String;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/platform/v4;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ag$b;

    .line 3
    invoke-direct {v0, p3, p2}, Landroidx/compose/material3/ag$b;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 6
    invoke-static {p0, p2, v0}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Landroidx/compose/material3/ag$c;

    .line 12
    invoke-direct {v0, p3, p2, p1, p4}, Landroidx/compose/material3/ag$c;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/e5;)V

    .line 15
    invoke-static {p0, v0}, Landroidx/compose/ui/input/key/g;->b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 18
    move-result-object p0

    .line 19
    move-object p4, p5

    .line 20
    move-object p5, p6

    .line 21
    move-object p6, p7

    .line 22
    move-object p7, p2

    .line 23
    move-object p2, p3

    .line 24
    move p3, p1

    .line 25
    new-instance p1, Landroidx/compose/material3/vf;

    .line 27
    invoke-direct/range {p1 .. p8}, Landroidx/compose/material3/vf;-><init>(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/v4;)V

    .line 30
    const/4 p2, 0x1

    .line 31
    const/4 p3, 0x0

    .line 32
    const/4 p4, 0x0

    .line 33
    invoke-static {p0, p4, p1, p2, p3}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method private static final D(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/v4;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material3/ef;->c()Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/semantics/n;->a()I

    .line 24
    move-result v0

    .line 25
    invoke-static {p7, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 28
    if-eqz p1, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object p2, p3

    .line 32
    :goto_0
    invoke-static {p7, p2}, Landroidx/compose/ui/semantics/h0;->b2(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 35
    invoke-static {p7, p4}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    sget-object p1, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/semantics/n;->d()I

    .line 47
    move-result p1

    .line 48
    invoke-static {p7, p1}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 51
    :goto_1
    new-instance p1, Landroidx/compose/material3/pf;

    .line 53
    invoke-direct {p1, p5, p0, p6}, Landroidx/compose/material3/pf;-><init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)V

    .line 56
    const/4 p0, 0x1

    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-static {p7, p2, p1, p0, p2}, Landroidx/compose/ui/semantics/h0;->W0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    return-object p0
.end method

.method private static final E(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    sget-object p0, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/material3/ef;->a()Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    if-eqz p2, :cond_0

    .line 21
    invoke-interface {p2}, Landroidx/compose/ui/platform/v4;->a()V

    .line 24
    :cond_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private static final F(Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 4

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-interface {p0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 13
    move-result-wide v0

    .line 14
    invoke-interface {p0}, Landroidx/compose/ui/layout/j0;->b()J

    .line 17
    move-result-wide v2

    .line 18
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 21
    move-result-wide v2

    .line 22
    invoke-static {v0, v1, v2, v3}, Lo0/k;->c(JJ)Lo0/j;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    :goto_0
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private static final G(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material3/ef;->b()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_2

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/compose/material3/ef;->a()Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/material3/ef;->c()Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/material3/ef;->c()Ljava/lang/String;

    .line 49
    move-result-object p0

    .line 50
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result p0

    .line 54
    return p0

    .line 55
    :cond_1
    const/4 p0, 0x0

    .line 56
    return p0

    .line 57
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 58
    return p0
.end method

.method private static final H(Landroid/view/KeyEvent;)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/key/d;->b()I

    .line 13
    move-result v1

    .line 14
    if-ne v0, v1, :cond_1

    .line 16
    invoke-static {p0}, Landroidx/compose/material3/ag;->I(Landroid/view/KeyEvent;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    invoke-virtual {p0}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 25
    move-result p0

    .line 26
    invoke-static {p0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 29
    move-result-wide v0

    .line 30
    sget-object p0, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w3()J

    .line 38
    move-result-wide v2

    .line 39
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_1

    .line 45
    :cond_0
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_1
    const/4 p0, 0x0

    .line 48
    return p0
.end method

.method private static final I(Landroid/view/KeyEvent;)Z
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object p0, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/key/b;->q0()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E0()J

    .line 26
    move-result-wide v2

    .line 27
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    invoke-static {}, Landroidx/compose/ui/input/key/b;->x2()J

    .line 39
    move-result-wide v2

    .line 40
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_0

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p0, 0x0

    .line 48
    return p0

    .line 49
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 50
    return p0
.end method

.method public static synthetic a(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/ag;->i(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLandroidx/compose/ui/focus/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ag;->l(ZLandroidx/compose/ui/focus/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/ag;->n(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/ag;->j(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/v4;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/ag;->D(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/v4;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ag;->m(Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/ag;->E(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static final h(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/kf;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v9, p1

    .line 5
    move-object/from16 v12, p3

    .line 7
    move/from16 v13, p5

    .line 9
    const v0, 0x5f3457e4

    .line 12
    move-object/from16 v2, p4

    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v2, p6, 0x1

    .line 20
    const/4 v3, 0x2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    or-int/lit8 v2, v13, 0x6

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v2, v13, 0x6

    .line 28
    if-nez v2, :cond_2

    .line 30
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    const/4 v2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move v2, v3

    .line 39
    :goto_0
    or-int/2addr v2, v13

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move v2, v13

    .line 42
    :goto_1
    and-int/lit8 v4, p6, 0x2

    .line 44
    if-eqz v4, :cond_3

    .line 46
    or-int/lit8 v2, v2, 0x30

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    and-int/lit8 v4, v13, 0x30

    .line 51
    if-nez v4, :cond_5

    .line 53
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_4

    .line 59
    const/16 v4, 0x20

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    const/16 v4, 0x10

    .line 64
    :goto_2
    or-int/2addr v2, v4

    .line 65
    :cond_5
    :goto_3
    and-int/lit8 v4, p6, 0x4

    .line 67
    if-eqz v4, :cond_7

    .line 69
    or-int/lit16 v2, v2, 0x180

    .line 71
    :cond_6
    move-object/from16 v6, p2

    .line 73
    goto :goto_5

    .line 74
    :cond_7
    and-int/lit16 v6, v13, 0x180

    .line 76
    if-nez v6, :cond_6

    .line 78
    move-object/from16 v6, p2

    .line 80
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_8

    .line 86
    const/16 v7, 0x100

    .line 88
    goto :goto_4

    .line 89
    :cond_8
    const/16 v7, 0x80

    .line 91
    :goto_4
    or-int/2addr v2, v7

    .line 92
    :goto_5
    and-int/lit8 v7, p6, 0x8

    .line 94
    if-eqz v7, :cond_9

    .line 96
    or-int/lit16 v2, v2, 0xc00

    .line 98
    goto :goto_7

    .line 99
    :cond_9
    and-int/lit16 v7, v13, 0xc00

    .line 101
    if-nez v7, :cond_b

    .line 103
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 106
    move-result v7

    .line 107
    if-eqz v7, :cond_a

    .line 109
    const/16 v7, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v7, 0x400

    .line 114
    :goto_6
    or-int/2addr v2, v7

    .line 115
    :cond_b
    :goto_7
    and-int/lit16 v7, v2, 0x493

    .line 117
    const/16 v16, 0x1

    .line 119
    const/16 v8, 0x492

    .line 121
    const/4 v10, 0x0

    .line 122
    if-eq v7, v8, :cond_c

    .line 124
    move/from16 v7, v16

    .line 126
    goto :goto_8

    .line 127
    :cond_c
    move v7, v10

    .line 128
    :goto_8
    and-int/lit8 v8, v2, 0x1

    .line 130
    invoke-interface {v14, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_29

    .line 136
    if-eqz v4, :cond_d

    .line 138
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 140
    goto :goto_9

    .line 141
    :cond_d
    move-object v4, v6

    .line 142
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 145
    move-result v6

    .line 146
    if-eqz v6, :cond_e

    .line 148
    const/4 v6, -0x1

    .line 149
    const-string v7, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:141)"

    .line 151
    invoke-static {v0, v2, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 154
    :cond_e
    invoke-static {v14, v10}, Landroidx/compose/material3/gg;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/fc0;

    .line 157
    move-result-object v0

    .line 158
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 161
    move-result-object v6

    .line 162
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 165
    move-result-object v6

    .line 166
    check-cast v6, Landroidx/compose/ui/unit/e;

    .line 168
    invoke-static {}, Landroidx/compose/material3/ck;->n()F

    .line 171
    move-result v7

    .line 172
    invoke-interface {v6, v7}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 175
    move-result v19

    .line 176
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 179
    move-result-object v7

    .line 180
    sget-object v23, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 182
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 185
    move-result-object v8

    .line 186
    const/4 v11, 0x0

    .line 187
    if-ne v7, v8, :cond_f

    .line 189
    invoke-static {v11, v11, v3, v11}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 192
    move-result-object v7

    .line 193
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 196
    :cond_f
    move-object/from16 v20, v7

    .line 198
    check-cast v20, Landroidx/compose/runtime/e5;

    .line 200
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 203
    move-result-object v7

    .line 204
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 207
    move-result-object v8

    .line 208
    if-ne v7, v8, :cond_10

    .line 210
    invoke-static {v10}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 213
    move-result-object v7

    .line 214
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 217
    :cond_10
    move-object/from16 v21, v7

    .line 219
    check-cast v21, Landroidx/compose/runtime/c5;

    .line 221
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 224
    move-result-object v7

    .line 225
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 228
    move-result-object v8

    .line 229
    if-ne v7, v8, :cond_11

    .line 231
    invoke-static {v10}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 234
    move-result-object v7

    .line 235
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 238
    :cond_11
    move-object/from16 v22, v7

    .line 240
    check-cast v22, Landroidx/compose/runtime/c5;

    .line 242
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 245
    move-result-object v7

    .line 246
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 249
    move-result-object v8

    .line 250
    if-ne v7, v8, :cond_12

    .line 252
    new-instance v7, Landroidx/compose/ui/focus/k0;

    .line 254
    invoke-direct {v7}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 257
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 260
    :cond_12
    check-cast v7, Landroidx/compose/ui/focus/k0;

    .line 262
    invoke-static {}, Landroidx/compose/ui/platform/o1;->B()Landroidx/compose/runtime/g6;

    .line 265
    move-result-object v8

    .line 266
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 269
    move-result-object v8

    .line 270
    check-cast v8, Landroidx/compose/ui/platform/v4;

    .line 272
    sget v5, Landroidx/compose/material3/qs$b;->M:I

    .line 274
    invoke-static {v5, v14, v10}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 277
    move-result-object v5

    .line 278
    sget v15, Landroidx/compose/material3/qs$b;->L:I

    .line 280
    invoke-static {v15, v14, v10}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 283
    move-result-object v15

    .line 284
    sget v3, Landroidx/compose/material3/qs$b;->N:I

    .line 286
    invoke-static {v3, v14, v10}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 289
    move-result-object v3

    .line 290
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 293
    move-result-object v10

    .line 294
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 297
    move-result-object v11

    .line 298
    if-ne v10, v11, :cond_13

    .line 300
    sget-object v10, Landroidx/compose/material3/ef;->b:Landroidx/compose/material3/ef$a;

    .line 302
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    invoke-static {}, Landroidx/compose/material3/ef;->b()Ljava/lang/String;

    .line 308
    move-result-object v10

    .line 309
    invoke-static {v10}, Landroidx/compose/material3/ef;->d(Ljava/lang/String;)Landroidx/compose/material3/ef;

    .line 312
    move-result-object v10

    .line 313
    const/4 v1, 0x0

    .line 314
    const/4 v11, 0x2

    .line 315
    invoke-static {v10, v1, v11, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 318
    move-result-object v10

    .line 319
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 322
    goto :goto_a

    .line 323
    :cond_13
    const/4 v1, 0x0

    .line 324
    const/4 v11, 0x2

    .line 325
    :goto_a
    check-cast v10, Landroidx/compose/runtime/e5;

    .line 327
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 330
    move-result-object v1

    .line 331
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 334
    move-result-object v11

    .line 335
    if-ne v1, v11, :cond_14

    .line 337
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 339
    move/from16 v17, v2

    .line 341
    const/4 v2, 0x0

    .line 342
    const/4 v11, 0x2

    .line 343
    invoke-static {v1, v2, v11, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 346
    move-result-object v1

    .line 347
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 350
    goto :goto_b

    .line 351
    :cond_14
    move/from16 v17, v2

    .line 353
    const/4 v2, 0x0

    .line 354
    :goto_b
    check-cast v1, Landroidx/compose/runtime/e5;

    .line 356
    and-int/lit8 v11, v17, 0xe

    .line 358
    const/4 v2, 0x4

    .line 359
    if-ne v11, v2, :cond_15

    .line 361
    move/from16 v2, v16

    .line 363
    goto :goto_c

    .line 364
    :cond_15
    const/4 v2, 0x0

    .line 365
    :goto_c
    and-int/lit8 v13, v17, 0x70

    .line 367
    move-object/from16 v24, v1

    .line 369
    const/16 v1, 0x20

    .line 371
    if-ne v13, v1, :cond_16

    .line 373
    move/from16 v25, v16

    .line 375
    goto :goto_d

    .line 376
    :cond_16
    const/16 v25, 0x0

    .line 378
    :goto_d
    or-int v2, v2, v25

    .line 380
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 383
    move-result v25

    .line 384
    or-int v2, v2, v25

    .line 386
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 389
    move-result v6

    .line 390
    or-int/2addr v2, v6

    .line 391
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 394
    move-result-object v6

    .line 395
    if-nez v2, :cond_17

    .line 397
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 400
    move-result-object v2

    .line 401
    if-ne v6, v2, :cond_18

    .line 403
    :cond_17
    move-object v2, v0

    .line 404
    goto :goto_e

    .line 405
    :cond_18
    move/from16 v1, p0

    .line 407
    move-object v15, v4

    .line 408
    move/from16 v27, v11

    .line 410
    move/from16 p2, v13

    .line 412
    move/from16 v24, v17

    .line 414
    move/from16 v12, v19

    .line 416
    move-object/from16 v10, v21

    .line 418
    move-object/from16 v11, v22

    .line 420
    const/16 v26, 0x0

    .line 422
    move-object v13, v0

    .line 423
    goto :goto_f

    .line 424
    :goto_e
    new-instance v0, Landroidx/compose/material3/ag$a;

    .line 426
    move-object/from16 p2, v15

    .line 428
    move-object v15, v4

    .line 429
    move-object v4, v5

    .line 430
    move-object/from16 v5, p2

    .line 432
    move-object v6, v3

    .line 433
    move-object v1, v7

    .line 434
    move-object v7, v8

    .line 435
    move-object v8, v10

    .line 436
    move/from16 v27, v11

    .line 438
    move/from16 p2, v13

    .line 440
    move/from16 v12, v19

    .line 442
    move-object/from16 v10, v21

    .line 444
    move-object/from16 v11, v22

    .line 446
    move-object/from16 v3, v24

    .line 448
    const/16 v26, 0x0

    .line 450
    move-object v13, v2

    .line 451
    move/from16 v24, v17

    .line 453
    move/from16 v2, p0

    .line 455
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/ag$a;-><init>(Landroidx/compose/ui/focus/k0;ZLandroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;)V

    .line 458
    move-object v7, v1

    .line 459
    move v1, v2

    .line 460
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 463
    move-object v6, v0

    .line 464
    :goto_f
    check-cast v6, Landroidx/compose/material3/ag$a;

    .line 466
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 469
    move-result v0

    .line 470
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 473
    move-result v2

    .line 474
    or-int/2addr v0, v2

    .line 475
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 478
    move-result-object v2

    .line 479
    if-nez v0, :cond_1a

    .line 481
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 484
    move-result-object v0

    .line 485
    if-ne v2, v0, :cond_19

    .line 487
    goto :goto_10

    .line 488
    :cond_19
    move-object/from16 v0, v20

    .line 490
    goto :goto_11

    .line 491
    :cond_1a
    :goto_10
    new-instance v17, Landroidx/compose/material3/qf;

    .line 493
    move-object/from16 v21, v10

    .line 495
    move-object/from16 v22, v11

    .line 497
    move/from16 v19, v12

    .line 499
    move-object/from16 v18, v13

    .line 501
    invoke-direct/range {v17 .. v22}, Landroidx/compose/material3/qf;-><init>(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;)V

    .line 504
    move-object/from16 v2, v17

    .line 506
    move-object/from16 v0, v20

    .line 508
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 511
    :goto_11
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 513
    invoke-static {v15, v2}, Landroidx/compose/ui/layout/x1;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 516
    move-result-object v2

    .line 517
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 519
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 522
    move-result-object v3

    .line 523
    const/4 v4, 0x0

    .line 524
    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 527
    move-result-object v3

    .line 528
    invoke-static {v14, v4}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 531
    move-result v5

    .line 532
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 535
    move-result-object v4

    .line 536
    invoke-static {v14, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 539
    move-result-object v2

    .line 540
    sget-object v8, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 542
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 545
    move-result-object v10

    .line 546
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 549
    move-result-object v17

    .line 550
    if-eqz v17, :cond_28

    .line 552
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->A()V

    .line 555
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 558
    move-result v17

    .line 559
    if-eqz v17, :cond_1b

    .line 561
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 564
    goto :goto_12

    .line 565
    :cond_1b
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->v()V

    .line 568
    :goto_12
    invoke-static {v8, v14, v3, v14, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 571
    move-result-object v3

    .line 572
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 575
    move-result v4

    .line 576
    if-nez v4, :cond_1c

    .line 578
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 581
    move-result-object v4

    .line 582
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 585
    move-result-object v10

    .line 586
    invoke-static {v4, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 589
    move-result v4

    .line 590
    if-nez v4, :cond_1d

    .line 592
    :cond_1c
    invoke-static {v5, v14, v5, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 595
    :cond_1d
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 598
    move-result-object v3

    .line 599
    invoke-static {v14, v2, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 602
    shr-int/lit8 v2, v24, 0x6

    .line 604
    and-int/lit8 v2, v2, 0x70

    .line 606
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 609
    move-result-object v2

    .line 610
    move-object/from16 v4, p3

    .line 612
    invoke-interface {v4, v6, v14, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 615
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->y()V

    .line 618
    if-eqz v1, :cond_20

    .line 620
    const v2, 0xc82bd43

    .line 623
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 626
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 629
    move-result v2

    .line 630
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 633
    move-result v3

    .line 634
    or-int/2addr v2, v3

    .line 635
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 638
    move-result-object v3

    .line 639
    if-nez v2, :cond_1e

    .line 641
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 644
    move-result-object v2

    .line 645
    if-ne v3, v2, :cond_1f

    .line 647
    :cond_1e
    new-instance v3, Landroidx/compose/material3/rf;

    .line 649
    invoke-direct {v3, v13, v12, v0, v11}, Landroidx/compose/material3/rf;-><init>(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)V

    .line 652
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 655
    :cond_1f
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 657
    const/4 v0, 0x0

    .line 658
    invoke-static {v3, v14, v0}, Landroidx/compose/material3/gg;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 661
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 664
    :goto_13
    move/from16 v0, v27

    .line 666
    const/4 v2, 0x4

    .line 667
    goto :goto_14

    .line 668
    :cond_20
    const v0, 0xc87d3de

    .line 671
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 674
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 677
    goto :goto_13

    .line 678
    :goto_14
    if-ne v0, v2, :cond_21

    .line 680
    move/from16 v10, v16

    .line 682
    goto :goto_15

    .line 683
    :cond_21
    const/4 v10, 0x0

    .line 684
    :goto_15
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 687
    move-result-object v2

    .line 688
    if-nez v10, :cond_22

    .line 690
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 693
    move-result-object v3

    .line 694
    if-ne v2, v3, :cond_23

    .line 696
    :cond_22
    new-instance v2, Landroidx/compose/material3/sf;

    .line 698
    invoke-direct {v2, v1, v7}, Landroidx/compose/material3/sf;-><init>(ZLandroidx/compose/ui/focus/k0;)V

    .line 701
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 704
    :cond_23
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 706
    const/4 v3, 0x0

    .line 707
    invoke-static {v2, v14, v3}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 710
    move/from16 v3, p2

    .line 712
    const/16 v2, 0x20

    .line 714
    if-ne v3, v2, :cond_24

    .line 716
    goto :goto_16

    .line 717
    :cond_24
    const/16 v16, 0x0

    .line 719
    :goto_16
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 722
    move-result-object v2

    .line 723
    if-nez v16, :cond_25

    .line 725
    invoke-virtual/range {v23 .. v23}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 728
    move-result-object v3

    .line 729
    if-ne v2, v3, :cond_26

    .line 731
    :cond_25
    new-instance v2, Landroidx/compose/material3/tf;

    .line 733
    invoke-direct {v2, v9}, Landroidx/compose/material3/tf;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 736
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 739
    :cond_26
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 741
    const/4 v3, 0x0

    .line 742
    invoke-static {v1, v2, v14, v0, v3}, Landroidx/compose/material3/internal/k0;->c(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V

    .line 745
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 748
    move-result v0

    .line 749
    if-eqz v0, :cond_27

    .line 751
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 754
    :cond_27
    move-object v3, v15

    .line 755
    goto :goto_17

    .line 756
    :cond_28
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 759
    throw v26

    .line 760
    :cond_29
    move-object v4, v12

    .line 761
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 764
    move-object v3, v6

    .line 765
    :goto_17
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 768
    move-result-object v7

    .line 769
    if-eqz v7, :cond_2a

    .line 771
    new-instance v0, Landroidx/compose/material3/uf;

    .line 773
    move/from16 v5, p5

    .line 775
    move/from16 v6, p6

    .line 777
    move-object v2, v9

    .line 778
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/uf;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 781
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 783
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 786
    :cond_2a
    return-void
.end method

.method private static final i(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p2, p5}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    invoke-interface {p5}, Landroidx/compose/ui/layout/j0;->b()J

    .line 7
    move-result-wide v0

    .line 8
    const/16 p5, 0x20

    .line 10
    shr-long/2addr v0, p5

    .line 11
    long-to-int p5, v0

    .line 12
    invoke-interface {p3, p5}, Landroidx/compose/runtime/c5;->o(I)V

    .line 15
    invoke-virtual {p0}, Landroidx/compose/material3/fc0;->a()Landroidx/compose/ui/unit/t;

    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Landroidx/compose/ui/layout/j0;

    .line 25
    invoke-static {p2}, Landroidx/compose/material3/ag;->F(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 28
    move-result-object p2

    .line 29
    invoke-static {p0, p2, p1}, Landroidx/compose/material3/ag;->B(Landroidx/compose/ui/unit/t;Lo0/j;I)I

    .line 32
    move-result p0

    .line 33
    invoke-interface {p4, p0}, Landroidx/compose/runtime/c5;->o(I)V

    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    return-object p0
.end method

.method private static final j(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/fc0;->a()Landroidx/compose/ui/unit/t;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Landroidx/compose/ui/layout/j0;

    .line 11
    invoke-static {p2}, Landroidx/compose/material3/ag;->F(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 14
    move-result-object p2

    .line 15
    invoke-static {p0, p2, p1}, Landroidx/compose/material3/ag;->B(Landroidx/compose/ui/unit/t;Lo0/j;I)I

    .line 18
    move-result p0

    .line 19
    invoke-interface {p3, p0}, Landroidx/compose/runtime/c5;->o(I)V

    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method

.method private static final k(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/layout/j0;",
            ">;)",
            "Landroidx/compose/ui/layout/j0;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 7
    return-object p0
.end method

.method private static final l(ZLandroidx/compose/ui/focus/k0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p1, v1, p0, v0}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 9
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final m(Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 3
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method

.method private static final n(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/ag;->h(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final o(Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/ui/layout/j0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method private static final p(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final q(Landroidx/compose/runtime/c5;I)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 4
    return-void
.end method

.method private static final r(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final s(Landroidx/compose/runtime/c5;I)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 4
    return-void
.end method

.method public static synthetic t()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Renamed to ExposedDropdownMenuAnchorType"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "ExposedDropdownMenuAnchorType"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final u(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final v(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic w(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/ag;->C(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/e5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic x()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ag;->a:F

    .line 3
    return v0
.end method

.method public static final synthetic y(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ag;->G(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic z(Landroid/view/KeyEvent;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/ag;->H(Landroid/view/KeyEvent;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method
