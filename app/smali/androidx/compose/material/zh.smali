.class public final Landroidx/compose/material/zh;
.super Ljava/lang/Object;
.source "Scaffold.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,583:1\n1047#2,6:584\n1047#2,6:590\n1047#2,6:596\n1047#2,6:603\n1047#2,6:609\n1047#2,6:615\n113#3:602\n113#3:756\n113#3:767\n34#4,6:621\n34#4,6:627\n34#4,6:633\n34#4,6:639\n34#4,6:645\n150#4,3:651\n34#4,6:654\n153#4:660\n168#4,13:661\n150#4,3:674\n34#4,6:677\n153#4:683\n168#4,13:684\n150#4,3:697\n34#4,6:700\n153#4:706\n168#4,13:707\n168#4,13:720\n150#4,3:733\n34#4,6:736\n153#4:742\n168#4,13:743\n150#4,3:757\n34#4,6:760\n153#4:766\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n*L\n73#1:584,6\n74#1:590,6\n199#1:596,6\n385#1:603,6\n401#1:609,6\n204#1:615,6\n326#1:602\n521#1:756\n574#1:767\n542#1:621,6\n543#1:627,6\n544#1:633,6\n546#1:639,6\n548#1:645,6\n408#1:651,3\n408#1:654,6\n408#1:660\n412#1:661,13\n415#1:674,3\n415#1:677,6\n415#1:683\n425#1:684,13\n428#1:697,3\n428#1:700,6\n428#1:706\n439#1:707,13\n440#1:720,13\n482#1:733,3\n482#1:736,6\n482#1:742\n484#1:743,13\n537#1:757,3\n537#1:760,6\n537#1:766\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u001a#\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u00a4\u0002\u0010(\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00042\u0013\u0008\u0002\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0013\u0008\u0002\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0019\u0008\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e2\u0013\u0008\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162 \u0008\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u00192\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010!\u001a\u00020 2\u0008\u0008\u0002\u0010\"\u001a\u00020 2\u0008\u0008\u0002\u0010#\u001a\u00020 2\u0008\u0008\u0002\u0010$\u001a\u00020 2\u0008\u0008\u0002\u0010%\u001a\u00020 2\u0017\u0010\'\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008(\u0010)\u001a\u009c\u0002\u0010*\u001a\u00020\r2\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00042\u0013\u0008\u0002\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0013\u0008\u0002\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0019\u0008\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e2\u0013\u0008\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162 \u0008\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u00192\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00162\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u001e2\u0008\u0008\u0002\u0010!\u001a\u00020 2\u0008\u0008\u0002\u0010\"\u001a\u00020 2\u0008\u0008\u0002\u0010#\u001a\u00020 2\u0008\u0008\u0002\u0010$\u001a\u00020 2\u0008\u0008\u0002\u0010%\u001a\u00020 2\u0017\u0010\'\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008*\u0010+\u001a\u00a5\u0001\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00142\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008.2\u001c\u0010\'\u001a\u0018\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008.2\u0016\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008.2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008.2\u0006\u0010\u0008\u001a\u00020\u00072\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\u000c\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008.H\u0003\u00a2\u0006\u0004\u00081\u00102\"\"\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0014\u0010<\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;\u00a8\u0006="
    }
    d2 = {
        "Landroidx/compose/material/w9;",
        "drawerState",
        "Landroidx/compose/material/gk;",
        "snackbarHostState",
        "Landroidx/compose/material/bi;",
        "E",
        "(Landroidx/compose/material/w9;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/bi;",
        "Landroidx/compose/foundation/layout/qa;",
        "contentWindowInsets",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "scaffoldState",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "topBar",
        "bottomBar",
        "Lkotlin/Function1;",
        "snackbarHost",
        "floatingActionButton",
        "Landroidx/compose/material/eb;",
        "floatingActionButtonPosition",
        "",
        "isFloatingActionButtonDocked",
        "Landroidx/compose/foundation/layout/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "drawerContent",
        "drawerGesturesEnabled",
        "Landroidx/compose/ui/graphics/j5;",
        "drawerShape",
        "Landroidx/compose/ui/unit/i;",
        "drawerElevation",
        "Landroidx/compose/ui/graphics/h2;",
        "drawerBackgroundColor",
        "drawerContentColor",
        "drawerScrimColor",
        "backgroundColor",
        "contentColor",
        "Landroidx/compose/foundation/layout/g8;",
        "content",
        "p",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "o",
        "(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "isFabDocked",
        "fabPosition",
        "Landroidx/compose/ui/n0;",
        "snackbar",
        "fab",
        "q",
        "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material/db;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "D",
        "()Landroidx/compose/runtime/g6;",
        "LocalFabPlacement",
        "b",
        "F",
        "FabSpacing",
        "material"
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
        "SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,583:1\n1047#2,6:584\n1047#2,6:590\n1047#2,6:596\n1047#2,6:603\n1047#2,6:609\n1047#2,6:615\n113#3:602\n113#3:756\n113#3:767\n34#4,6:621\n34#4,6:627\n34#4,6:633\n34#4,6:639\n34#4,6:645\n150#4,3:651\n34#4,6:654\n153#4:660\n168#4,13:661\n150#4,3:674\n34#4,6:677\n153#4:683\n168#4,13:684\n150#4,3:697\n34#4,6:700\n153#4:706\n168#4,13:707\n168#4,13:720\n150#4,3:733\n34#4,6:736\n153#4:742\n168#4,13:743\n150#4,3:757\n34#4,6:760\n153#4:766\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nandroidx/compose/material/ScaffoldKt\n*L\n73#1:584,6\n74#1:590,6\n199#1:596,6\n385#1:603,6\n401#1:609,6\n204#1:615,6\n326#1:602\n521#1:756\n574#1:767\n542#1:621,6\n543#1:627,6\n544#1:633,6\n546#1:639,6\n548#1:645,6\n408#1:651,3\n408#1:654,6\n408#1:660\n412#1:661,13\n415#1:674,3\n415#1:677,6\n415#1:683\n425#1:684,13\n428#1:697,3\n428#1:700,6\n428#1:706\n439#1:707,13\n440#1:720,13\n482#1:733,3\n482#1:736,6\n482#1:742\n484#1:743,13\n537#1:757,3\n537#1:760,6\n537#1:766\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/db;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/mh;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Landroidx/compose/material/zh;->a:Landroidx/compose/runtime/g6;

    .line 14
    const/16 v0, 0x10

    .line 16
    int-to-float v0, v0

    .line 17
    sput v0, Landroidx/compose/material/zh;->b:F

    .line 19
    return-void
.end method

.method private static final A(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2947
        key = 0x20811187
        startOffset = 0x2916
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 12
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:217)"

    .line 27
    const v3, 0x20811187

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/material/bi;->b()Landroidx/compose/material/gk;

    .line 36
    move-result-object p1

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object p3

    .line 41
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_3

    .line 50
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 57
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    return-object p0
.end method

.method private static final B(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2bd5
        key = -0x708fbccc
        startOffset = 0x2bc2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:235)"

    .line 26
    const v2, -0x708fbccc

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 34
    const/16 v0, 0x36

    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p0, p2, p1, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_3

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 56
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object p0
.end method

.method private static final C(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 29

    .prologue
    .line 1
    or-int/lit8 v0, p24, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v26

    .line 7
    invoke-static/range {p25 .. p25}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v27

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move/from16 v13, p12

    .line 37
    move-wide/from16 v14, p13

    .line 39
    move-wide/from16 v16, p15

    .line 41
    move-wide/from16 v18, p17

    .line 43
    move-wide/from16 v20, p19

    .line 45
    move-wide/from16 v22, p21

    .line 47
    move-object/from16 v24, p23

    .line 49
    move/from16 v28, p26

    .line 51
    move-object/from16 v25, p27

    .line 53
    invoke-static/range {v1 .. v28}, Landroidx/compose/material/zh;->p(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 56
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object v0
.end method

.method public static final D()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/db;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/zh;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final E(Landroidx/compose/material/w9;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/bi;
    .locals 3
    .param p0    # Landroidx/compose/material/w9;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material/gk;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xbff
        key = 0x5d8ed5c5
        startOffset = 0xb02
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object p0, Landroidx/compose/material/x9;->Closed:Landroidx/compose/material/x9;

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v2, 0x6

    .line 10
    invoke-static {p0, v0, p2, v2, v1}, Landroidx/compose/material/o9;->u0(Landroidx/compose/material/x9;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/w9;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    and-int/2addr p4, v1

    .line 15
    if-eqz p4, :cond_2

    .line 17
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 23
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 26
    move-result-object p4

    .line 27
    if-ne p1, p4, :cond_1

    .line 29
    new-instance p1, Landroidx/compose/material/gk;

    .line 31
    invoke-direct {p1}, Landroidx/compose/material/gk;-><init>()V

    .line 34
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 37
    :cond_1
    check-cast p1, Landroidx/compose/material/gk;

    .line 39
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 42
    move-result p4

    .line 43
    if-eqz p4, :cond_3

    .line 45
    const-string p4, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:73)"

    .line 47
    const v0, 0x5d8ed5c5

    .line 50
    const/4 v1, -0x1

    .line 51
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 54
    :cond_3
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 57
    move-result-object p3

    .line 58
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 60
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 63
    move-result-object p4

    .line 64
    if-ne p3, p4, :cond_4

    .line 66
    new-instance p3, Landroidx/compose/material/bi;

    .line 68
    invoke-direct {p3, p0, p1}, Landroidx/compose/material/bi;-><init>(Landroidx/compose/material/w9;Landroidx/compose/material/gk;)V

    .line 71
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 74
    :cond_4
    check-cast p3, Landroidx/compose/material/bi;

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result p0

    .line 80
    if-eqz p0, :cond_5

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_5
    return-object p3
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/zh;->B(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material/zh;->x(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/zh;->y(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/zh;->A(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIILjava/lang/Integer;Landroidx/compose/material/db;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material/zh;->t(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIILjava/lang/Integer;Landroidx/compose/material/db;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f()Landroidx/compose/material/db;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static synthetic g(Landroidx/compose/material/db;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/zh;->u(Landroidx/compose/material/db;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/zh;->v(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/foundation/layout/qa;Landroidx/compose/material/zh$a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/zh;->r(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/foundation/layout/qa;Landroidx/compose/material/zh$a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p27}, Landroidx/compose/material/zh;->w(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/zh$a;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/zh;->s(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/zh$a;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/zh;->z(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p28}, Landroidx/compose/material/zh;->C(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n()Landroidx/compose/material/db;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static final o(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 43
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material/bi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p22    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p23    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4112
        key = 0x43afe2ad
        startOffset = 0x3b16
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material/bi;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material/gk;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;IZ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/ui/graphics/j5;",
            "FJJJJJ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/g8;",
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
    move/from16 v0, p24

    .line 3
    move/from16 v1, p25

    .line 5
    move/from16 v2, p26

    .line 7
    const v3, 0x43afe2ad

    .line 10
    move-object/from16 v4, p23

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v2, 0x1

    .line 18
    if-eqz v5, :cond_0

    .line 20
    or-int/lit8 v8, v0, 0x6

    .line 22
    move v9, v8

    .line 23
    move-object/from16 v8, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v8, v0, 0x6

    .line 28
    if-nez v8, :cond_2

    .line 30
    move-object/from16 v8, p0

    .line 32
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v9

    .line 36
    if-eqz v9, :cond_1

    .line 38
    const/4 v9, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v9, 0x2

    .line 41
    :goto_0
    or-int/2addr v9, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v8, p0

    .line 45
    move v9, v0

    .line 46
    :goto_1
    and-int/lit8 v10, v0, 0x30

    .line 48
    if-nez v10, :cond_5

    .line 50
    and-int/lit8 v10, v2, 0x2

    .line 52
    if-nez v10, :cond_3

    .line 54
    move-object/from16 v10, p1

    .line 56
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v13

    .line 60
    if-eqz v13, :cond_4

    .line 62
    const/16 v13, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    move-object/from16 v10, p1

    .line 67
    :cond_4
    const/16 v13, 0x10

    .line 69
    :goto_2
    or-int/2addr v9, v13

    .line 70
    goto :goto_3

    .line 71
    :cond_5
    move-object/from16 v10, p1

    .line 73
    :goto_3
    and-int/lit8 v13, v2, 0x4

    .line 75
    if-eqz v13, :cond_7

    .line 77
    or-int/lit16 v9, v9, 0x180

    .line 79
    :cond_6
    move-object/from16 v6, p2

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    and-int/lit16 v6, v0, 0x180

    .line 84
    if-nez v6, :cond_6

    .line 86
    move-object/from16 v6, p2

    .line 88
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v16

    .line 92
    if-eqz v16, :cond_8

    .line 94
    const/16 v16, 0x100

    .line 96
    goto :goto_4

    .line 97
    :cond_8
    const/16 v16, 0x80

    .line 99
    :goto_4
    or-int v9, v9, v16

    .line 101
    :goto_5
    and-int/lit8 v16, v2, 0x8

    .line 103
    const/16 v17, 0x800

    .line 105
    const/16 v18, 0x400

    .line 107
    if-eqz v16, :cond_a

    .line 109
    or-int/lit16 v9, v9, 0xc00

    .line 111
    :cond_9
    move-object/from16 v7, p3

    .line 113
    goto :goto_7

    .line 114
    :cond_a
    and-int/lit16 v7, v0, 0xc00

    .line 116
    if-nez v7, :cond_9

    .line 118
    move-object/from16 v7, p3

    .line 120
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 123
    move-result v20

    .line 124
    if-eqz v20, :cond_b

    .line 126
    move/from16 v20, v17

    .line 128
    goto :goto_6

    .line 129
    :cond_b
    move/from16 v20, v18

    .line 131
    :goto_6
    or-int v9, v9, v20

    .line 133
    :goto_7
    and-int/lit8 v20, v2, 0x10

    .line 135
    const/16 v21, 0x4000

    .line 137
    const/16 v22, 0x2000

    .line 139
    if-eqz v20, :cond_d

    .line 141
    or-int/lit16 v9, v9, 0x6000

    .line 143
    :cond_c
    move-object/from16 v11, p4

    .line 145
    goto :goto_9

    .line 146
    :cond_d
    and-int/lit16 v11, v0, 0x6000

    .line 148
    if-nez v11, :cond_c

    .line 150
    move-object/from16 v11, p4

    .line 152
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 155
    move-result v24

    .line 156
    if-eqz v24, :cond_e

    .line 158
    move/from16 v24, v21

    .line 160
    goto :goto_8

    .line 161
    :cond_e
    move/from16 v24, v22

    .line 163
    :goto_8
    or-int v9, v9, v24

    .line 165
    :goto_9
    and-int/lit8 v24, v2, 0x20

    .line 167
    const/high16 v25, 0x30000

    .line 169
    const/high16 v26, 0x10000

    .line 171
    if-eqz v24, :cond_f

    .line 173
    or-int v9, v9, v25

    .line 175
    move-object/from16 v12, p5

    .line 177
    goto :goto_b

    .line 178
    :cond_f
    and-int v27, v0, v25

    .line 180
    move-object/from16 v12, p5

    .line 182
    if-nez v27, :cond_11

    .line 184
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 187
    move-result v28

    .line 188
    if-eqz v28, :cond_10

    .line 190
    const/high16 v28, 0x20000

    .line 192
    goto :goto_a

    .line 193
    :cond_10
    move/from16 v28, v26

    .line 195
    :goto_a
    or-int v9, v9, v28

    .line 197
    :cond_11
    :goto_b
    and-int/lit8 v28, v2, 0x40

    .line 199
    const/high16 v29, 0x180000

    .line 201
    if-eqz v28, :cond_12

    .line 203
    or-int v9, v9, v29

    .line 205
    move/from16 v14, p6

    .line 207
    goto :goto_d

    .line 208
    :cond_12
    and-int v30, v0, v29

    .line 210
    move/from16 v14, p6

    .line 212
    if-nez v30, :cond_14

    .line 214
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 217
    move-result v31

    .line 218
    if-eqz v31, :cond_13

    .line 220
    const/high16 v31, 0x100000

    .line 222
    goto :goto_c

    .line 223
    :cond_13
    const/high16 v31, 0x80000

    .line 225
    :goto_c
    or-int v9, v9, v31

    .line 227
    :cond_14
    :goto_d
    and-int/lit16 v15, v2, 0x80

    .line 229
    const/high16 v32, 0xc00000

    .line 231
    if-eqz v15, :cond_15

    .line 233
    or-int v9, v9, v32

    .line 235
    move/from16 v3, p7

    .line 237
    goto :goto_f

    .line 238
    :cond_15
    and-int v33, v0, v32

    .line 240
    move/from16 v3, p7

    .line 242
    if-nez v33, :cond_17

    .line 244
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 247
    move-result v34

    .line 248
    if-eqz v34, :cond_16

    .line 250
    const/high16 v34, 0x800000

    .line 252
    goto :goto_e

    .line 253
    :cond_16
    const/high16 v34, 0x400000

    .line 255
    :goto_e
    or-int v9, v9, v34

    .line 257
    :cond_17
    :goto_f
    and-int/lit16 v0, v2, 0x100

    .line 259
    const/high16 v34, 0x6000000

    .line 261
    if-eqz v0, :cond_19

    .line 263
    or-int v9, v9, v34

    .line 265
    :cond_18
    move/from16 v34, v0

    .line 267
    move-object/from16 v0, p8

    .line 269
    goto :goto_11

    .line 270
    :cond_19
    and-int v34, p24, v34

    .line 272
    if-nez v34, :cond_18

    .line 274
    move/from16 v34, v0

    .line 276
    move-object/from16 v0, p8

    .line 278
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 281
    move-result v35

    .line 282
    if-eqz v35, :cond_1a

    .line 284
    const/high16 v35, 0x4000000

    .line 286
    goto :goto_10

    .line 287
    :cond_1a
    const/high16 v35, 0x2000000

    .line 289
    :goto_10
    or-int v9, v9, v35

    .line 291
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 293
    const/high16 v35, 0x30000000

    .line 295
    if-eqz v0, :cond_1c

    .line 297
    or-int v9, v9, v35

    .line 299
    :cond_1b
    move/from16 v35, v0

    .line 301
    move/from16 v0, p9

    .line 303
    goto :goto_13

    .line 304
    :cond_1c
    and-int v35, p24, v35

    .line 306
    if-nez v35, :cond_1b

    .line 308
    move/from16 v35, v0

    .line 310
    move/from16 v0, p9

    .line 312
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 315
    move-result v36

    .line 316
    if-eqz v36, :cond_1d

    .line 318
    const/high16 v36, 0x20000000

    .line 320
    goto :goto_12

    .line 321
    :cond_1d
    const/high16 v36, 0x10000000

    .line 323
    :goto_12
    or-int v9, v9, v36

    .line 325
    :goto_13
    and-int/lit8 v36, v1, 0x6

    .line 327
    if-nez v36, :cond_20

    .line 329
    and-int/lit16 v0, v2, 0x400

    .line 331
    if-nez v0, :cond_1e

    .line 333
    move-object/from16 v0, p10

    .line 335
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 338
    move-result v36

    .line 339
    if-eqz v36, :cond_1f

    .line 341
    const/16 v19, 0x4

    .line 343
    goto :goto_14

    .line 344
    :cond_1e
    move-object/from16 v0, p10

    .line 346
    :cond_1f
    const/16 v19, 0x2

    .line 348
    :goto_14
    or-int v19, v1, v19

    .line 350
    goto :goto_15

    .line 351
    :cond_20
    move-object/from16 v0, p10

    .line 353
    move/from16 v19, v1

    .line 355
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 357
    if-eqz v0, :cond_22

    .line 359
    or-int/lit8 v19, v19, 0x30

    .line 361
    :cond_21
    move/from16 v36, v0

    .line 363
    move/from16 v0, p11

    .line 365
    goto :goto_17

    .line 366
    :cond_22
    and-int/lit8 v36, v1, 0x30

    .line 368
    if-nez v36, :cond_21

    .line 370
    move/from16 v36, v0

    .line 372
    move/from16 v0, p11

    .line 374
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 377
    move-result v37

    .line 378
    if-eqz v37, :cond_23

    .line 380
    const/16 v23, 0x20

    .line 382
    goto :goto_16

    .line 383
    :cond_23
    const/16 v23, 0x10

    .line 385
    :goto_16
    or-int v19, v19, v23

    .line 387
    :goto_17
    and-int/lit16 v0, v1, 0x180

    .line 389
    if-nez v0, :cond_25

    .line 391
    and-int/lit16 v0, v2, 0x1000

    .line 393
    move/from16 p23, v5

    .line 395
    move-wide/from16 v5, p12

    .line 397
    if-nez v0, :cond_24

    .line 399
    invoke-interface {v4, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 402
    move-result v0

    .line 403
    if-eqz v0, :cond_24

    .line 405
    const/16 v30, 0x100

    .line 407
    goto :goto_18

    .line 408
    :cond_24
    const/16 v30, 0x80

    .line 410
    :goto_18
    or-int v19, v19, v30

    .line 412
    goto :goto_19

    .line 413
    :cond_25
    move/from16 p23, v5

    .line 415
    move-wide/from16 v5, p12

    .line 417
    :goto_19
    and-int/lit16 v0, v1, 0xc00

    .line 419
    if-nez v0, :cond_27

    .line 421
    and-int/lit16 v0, v2, 0x2000

    .line 423
    move-wide/from16 v5, p14

    .line 425
    if-nez v0, :cond_26

    .line 427
    invoke-interface {v4, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_26

    .line 433
    goto :goto_1a

    .line 434
    :cond_26
    move/from16 v17, v18

    .line 436
    :goto_1a
    or-int v19, v19, v17

    .line 438
    goto :goto_1b

    .line 439
    :cond_27
    move-wide/from16 v5, p14

    .line 441
    :goto_1b
    and-int/lit16 v0, v1, 0x6000

    .line 443
    if-nez v0, :cond_2a

    .line 445
    and-int/lit16 v0, v2, 0x4000

    .line 447
    if-nez v0, :cond_28

    .line 449
    move-wide/from16 v0, p16

    .line 451
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 454
    move-result v17

    .line 455
    if-eqz v17, :cond_29

    .line 457
    goto :goto_1c

    .line 458
    :cond_28
    move-wide/from16 v0, p16

    .line 460
    :cond_29
    move/from16 v21, v22

    .line 462
    :goto_1c
    or-int v19, v19, v21

    .line 464
    goto :goto_1d

    .line 465
    :cond_2a
    move-wide/from16 v0, p16

    .line 467
    :goto_1d
    and-int v17, p25, v25

    .line 469
    const v18, 0x8000

    .line 472
    if-nez v17, :cond_2c

    .line 474
    and-int v17, v2, v18

    .line 476
    move-wide/from16 v0, p18

    .line 478
    if-nez v17, :cond_2b

    .line 480
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 483
    move-result v17

    .line 484
    if-eqz v17, :cond_2b

    .line 486
    const/high16 v17, 0x20000

    .line 488
    goto :goto_1e

    .line 489
    :cond_2b
    move/from16 v17, v26

    .line 491
    :goto_1e
    or-int v19, v19, v17

    .line 493
    goto :goto_1f

    .line 494
    :cond_2c
    move-wide/from16 v0, p18

    .line 496
    :goto_1f
    and-int v17, p25, v29

    .line 498
    if-nez v17, :cond_2e

    .line 500
    and-int v17, v2, v26

    .line 502
    move-wide/from16 v0, p20

    .line 504
    if-nez v17, :cond_2d

    .line 506
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 509
    move-result v17

    .line 510
    if-eqz v17, :cond_2d

    .line 512
    const/high16 v17, 0x100000

    .line 514
    goto :goto_20

    .line 515
    :cond_2d
    const/high16 v17, 0x80000

    .line 517
    :goto_20
    or-int v19, v19, v17

    .line 519
    goto :goto_21

    .line 520
    :cond_2e
    move-wide/from16 v0, p20

    .line 522
    :goto_21
    and-int v17, p25, v32

    .line 524
    move-object/from16 v0, p22

    .line 526
    if-nez v17, :cond_30

    .line 528
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 531
    move-result v1

    .line 532
    if-eqz v1, :cond_2f

    .line 534
    const/high16 v1, 0x800000

    .line 536
    goto :goto_22

    .line 537
    :cond_2f
    const/high16 v1, 0x400000

    .line 539
    :goto_22
    or-int v19, v19, v1

    .line 541
    :cond_30
    const v1, 0x12492493

    .line 544
    and-int/2addr v1, v9

    .line 545
    const/16 v17, 0x1

    .line 547
    const v0, 0x12492492

    .line 550
    const/4 v3, 0x0

    .line 551
    if-ne v1, v0, :cond_32

    .line 553
    const v0, 0x492493

    .line 556
    and-int v0, v19, v0

    .line 558
    const v1, 0x492492

    .line 561
    if-eq v0, v1, :cond_31

    .line 563
    goto :goto_23

    .line 564
    :cond_31
    move v0, v3

    .line 565
    goto :goto_24

    .line 566
    :cond_32
    :goto_23
    move/from16 v0, v17

    .line 568
    :goto_24
    and-int/lit8 v1, v9, 0x1

    .line 570
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 573
    move-result v0

    .line 574
    if-eqz v0, :cond_4f

    .line 576
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 579
    and-int/lit8 v0, p24, 0x1

    .line 581
    const/4 v1, 0x3

    .line 582
    if-eqz v0, :cond_3b

    .line 584
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 587
    move-result v0

    .line 588
    if-eqz v0, :cond_33

    .line 590
    goto :goto_25

    .line 591
    :cond_33
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 594
    and-int/lit8 v0, v2, 0x2

    .line 596
    if-eqz v0, :cond_34

    .line 598
    and-int/lit8 v9, v9, -0x71

    .line 600
    :cond_34
    and-int/lit16 v0, v2, 0x400

    .line 602
    if-eqz v0, :cond_35

    .line 604
    and-int/lit8 v19, v19, -0xf

    .line 606
    :cond_35
    move/from16 v0, v19

    .line 608
    and-int/lit16 v13, v2, 0x1000

    .line 610
    if-eqz v13, :cond_36

    .line 612
    and-int/lit16 v0, v0, -0x381

    .line 614
    :cond_36
    and-int/lit16 v13, v2, 0x2000

    .line 616
    if-eqz v13, :cond_37

    .line 618
    and-int/lit16 v0, v0, -0x1c01

    .line 620
    :cond_37
    and-int/lit16 v13, v2, 0x4000

    .line 622
    if-eqz v13, :cond_38

    .line 624
    const v13, -0xe001

    .line 627
    and-int/2addr v0, v13

    .line 628
    :cond_38
    and-int v13, v2, v18

    .line 630
    if-eqz v13, :cond_39

    .line 632
    const v13, -0x70001

    .line 635
    and-int/2addr v0, v13

    .line 636
    :cond_39
    and-int v13, v2, v26

    .line 638
    if-eqz v13, :cond_3a

    .line 640
    const v13, -0x380001

    .line 643
    and-int/2addr v0, v13

    .line 644
    :cond_3a
    move-object/from16 v13, p8

    .line 646
    move-object/from16 v15, p10

    .line 648
    move/from16 v16, p11

    .line 650
    move-wide/from16 v17, p12

    .line 652
    move-wide/from16 v21, p16

    .line 654
    move-wide/from16 v23, p18

    .line 656
    move-wide/from16 v25, p20

    .line 658
    move/from16 p23, v1

    .line 660
    move v2, v3

    .line 661
    move-wide/from16 v19, v5

    .line 663
    move-object v5, v8

    .line 664
    move v1, v9

    .line 665
    move-object v6, v10

    .line 666
    move-object v9, v11

    .line 667
    move-object v10, v12

    .line 668
    move v11, v14

    .line 669
    move/from16 v12, p7

    .line 671
    move/from16 v14, p9

    .line 673
    move-object v8, v7

    .line 674
    move-object/from16 v7, p2

    .line 676
    goto/16 :goto_31

    .line 678
    :cond_3b
    :goto_25
    if-eqz p23, :cond_3c

    .line 680
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 682
    move-object v8, v0

    .line 683
    :cond_3c
    and-int/lit8 v0, v2, 0x2

    .line 685
    move/from16 p0, v0

    .line 687
    const/4 v0, 0x0

    .line 688
    if-eqz p0, :cond_3d

    .line 690
    invoke-static {v0, v0, v4, v3, v1}, Landroidx/compose/material/zh;->E(Landroidx/compose/material/w9;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/bi;

    .line 693
    move-result-object v10

    .line 694
    and-int/lit8 v9, v9, -0x71

    .line 696
    :cond_3d
    if-eqz v13, :cond_3e

    .line 698
    sget-object v13, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    .line 700
    invoke-virtual {v13}, Landroidx/compose/material/u6;->n()Lkotlin/jvm/functions/Function2;

    .line 703
    move-result-object v13

    .line 704
    goto :goto_26

    .line 705
    :cond_3e
    move-object/from16 v13, p2

    .line 707
    :goto_26
    if-eqz v16, :cond_3f

    .line 709
    sget-object v7, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    .line 711
    invoke-virtual {v7}, Landroidx/compose/material/u6;->k()Lkotlin/jvm/functions/Function2;

    .line 714
    move-result-object v7

    .line 715
    :cond_3f
    if-eqz v20, :cond_40

    .line 717
    sget-object v11, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    .line 719
    invoke-virtual {v11}, Landroidx/compose/material/u6;->p()Lkotlin/jvm/functions/Function3;

    .line 722
    move-result-object v11

    .line 723
    :cond_40
    if-eqz v24, :cond_41

    .line 725
    sget-object v12, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    .line 727
    invoke-virtual {v12}, Landroidx/compose/material/u6;->i()Lkotlin/jvm/functions/Function2;

    .line 730
    move-result-object v12

    .line 731
    :cond_41
    if-eqz v28, :cond_42

    .line 733
    sget-object v14, Landroidx/compose/material/eb;->b:Landroidx/compose/material/eb$a;

    .line 735
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 738
    invoke-static {}, Landroidx/compose/material/eb;->b()I

    .line 741
    move-result v14

    .line 742
    :cond_42
    if-eqz v15, :cond_43

    .line 744
    move v15, v3

    .line 745
    goto :goto_27

    .line 746
    :cond_43
    move/from16 v15, p7

    .line 748
    :goto_27
    if-eqz v34, :cond_44

    .line 750
    goto :goto_28

    .line 751
    :cond_44
    move-object/from16 v0, p8

    .line 753
    :goto_28
    if-eqz v35, :cond_45

    .line 755
    goto :goto_29

    .line 756
    :cond_45
    move/from16 v17, p9

    .line 758
    :goto_29
    move/from16 p23, v1

    .line 760
    and-int/lit16 v1, v2, 0x400

    .line 762
    const/4 v3, 0x6

    .line 763
    if-eqz v1, :cond_46

    .line 765
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 767
    invoke-virtual {v1, v4, v3}, Landroidx/compose/material/sc;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/li;

    .line 770
    move-result-object v1

    .line 771
    invoke-virtual {v1}, Landroidx/compose/material/li;->c()Landroidx/compose/foundation/shape/e;

    .line 774
    move-result-object v1

    .line 775
    and-int/lit8 v19, v19, -0xf

    .line 777
    :goto_2a
    move/from16 v38, v19

    .line 779
    goto :goto_2b

    .line 780
    :cond_46
    move-object/from16 v1, p10

    .line 782
    goto :goto_2a

    .line 783
    :goto_2b
    if-eqz v36, :cond_47

    .line 785
    sget-object v19, Landroidx/compose/material/i8;->a:Landroidx/compose/material/i8;

    .line 787
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/material/i8;->c()F

    .line 790
    move-result v19

    .line 791
    goto :goto_2c

    .line 792
    :cond_47
    move/from16 v19, p11

    .line 794
    :goto_2c
    and-int/lit16 v3, v2, 0x1000

    .line 796
    if-eqz v3, :cond_48

    .line 798
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 800
    move-object/from16 p1, v0

    .line 802
    const/4 v0, 0x6

    .line 803
    invoke-virtual {v3, v4, v0}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 806
    move-result-object v3

    .line 807
    invoke-virtual {v3}, Landroidx/compose/material/a6;->n()J

    .line 810
    move-result-wide v20

    .line 811
    move/from16 v0, v38

    .line 813
    and-int/lit16 v0, v0, -0x381

    .line 815
    move v3, v0

    .line 816
    move-object/from16 p2, v1

    .line 818
    move-wide/from16 v0, v20

    .line 820
    goto :goto_2d

    .line 821
    :cond_48
    move-object/from16 p1, v0

    .line 823
    move/from16 v0, v38

    .line 825
    move v3, v0

    .line 826
    move-object/from16 p2, v1

    .line 828
    move-wide/from16 v0, p12

    .line 830
    :goto_2d
    and-int/lit16 v5, v2, 0x2000

    .line 832
    if-eqz v5, :cond_49

    .line 834
    shr-int/lit8 v5, v3, 0x6

    .line 836
    and-int/lit8 v5, v5, 0xe

    .line 838
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 841
    move-result-wide v5

    .line 842
    and-int/lit16 v3, v3, -0x1c01

    .line 844
    goto :goto_2e

    .line 845
    :cond_49
    move-wide/from16 v5, p14

    .line 847
    :goto_2e
    move-wide/from16 v20, v0

    .line 849
    and-int/lit16 v0, v2, 0x4000

    .line 851
    if-eqz v0, :cond_4a

    .line 853
    sget-object v0, Landroidx/compose/material/i8;->a:Landroidx/compose/material/i8;

    .line 855
    const/4 v1, 0x6

    .line 856
    invoke-virtual {v0, v4, v1}, Landroidx/compose/material/i8;->d(Landroidx/compose/runtime/h0;I)J

    .line 859
    move-result-wide v22

    .line 860
    const v0, -0xe001

    .line 863
    and-int/2addr v3, v0

    .line 864
    goto :goto_2f

    .line 865
    :cond_4a
    const/4 v1, 0x6

    .line 866
    move-wide/from16 v22, p16

    .line 868
    :goto_2f
    and-int v0, v2, v18

    .line 870
    if-eqz v0, :cond_4b

    .line 872
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 874
    invoke-virtual {v0, v4, v1}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 877
    move-result-object v0

    .line 878
    invoke-virtual {v0}, Landroidx/compose/material/a6;->c()J

    .line 881
    move-result-wide v0

    .line 882
    const v18, -0x70001

    .line 885
    and-int v3, v3, v18

    .line 887
    goto :goto_30

    .line 888
    :cond_4b
    move-wide/from16 v0, p18

    .line 890
    :goto_30
    and-int v18, v2, v26

    .line 892
    if-eqz v18, :cond_4c

    .line 894
    shr-int/lit8 v18, v3, 0xf

    .line 896
    and-int/lit8 v2, v18, 0xe

    .line 898
    invoke-static {v0, v1, v4, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 901
    move-result-wide v24

    .line 902
    const v2, -0x380001

    .line 905
    and-int/2addr v2, v3

    .line 906
    move/from16 v16, v19

    .line 908
    move-wide/from16 v25, v24

    .line 910
    move-object/from16 v39, v13

    .line 912
    move-object/from16 v13, p1

    .line 914
    move/from16 v40, v15

    .line 916
    move-object/from16 v15, p2

    .line 918
    move-wide/from16 v41, v0

    .line 920
    move v0, v2

    .line 921
    move v1, v9

    .line 922
    move-object v9, v11

    .line 923
    move v11, v14

    .line 924
    move/from16 v14, v17

    .line 926
    move-wide/from16 v17, v20

    .line 928
    move-wide/from16 v21, v22

    .line 930
    const/4 v2, 0x0

    .line 931
    move-wide/from16 v23, v41

    .line 933
    move-wide/from16 v19, v5

    .line 935
    move-object v5, v8

    .line 936
    move-object v6, v10

    .line 937
    move-object v10, v12

    .line 938
    move/from16 v12, v40

    .line 940
    move-object v8, v7

    .line 941
    move-object/from16 v7, v39

    .line 943
    goto :goto_31

    .line 944
    :cond_4c
    move-wide/from16 v25, v0

    .line 946
    move v1, v9

    .line 947
    move-object v9, v11

    .line 948
    move v11, v14

    .line 949
    move/from16 v14, v17

    .line 951
    move-wide/from16 v17, v20

    .line 953
    move-wide/from16 v21, v22

    .line 955
    move-wide/from16 v23, v25

    .line 957
    move-wide/from16 v25, p20

    .line 959
    move v0, v3

    .line 960
    move/from16 v16, v19

    .line 962
    const/4 v2, 0x0

    .line 963
    move-wide/from16 v19, v5

    .line 965
    move-object v5, v8

    .line 966
    move-object v6, v10

    .line 967
    move-object v10, v12

    .line 968
    move v12, v15

    .line 969
    move-object/from16 v15, p2

    .line 971
    move-object v8, v7

    .line 972
    move-object v7, v13

    .line 973
    move-object/from16 v13, p1

    .line 975
    :goto_31
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->i0()V

    .line 978
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 981
    move-result v3

    .line 982
    if-eqz v3, :cond_4d

    .line 984
    const-string v3, "androidx.compose.material.Scaffold (Scaffold.kt:323)"

    .line 986
    const v2, 0x43afe2ad

    .line 989
    invoke-static {v2, v1, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 992
    const/4 v2, 0x0

    .line 993
    :cond_4d
    int-to-float v2, v2

    .line 994
    const/4 v3, 0x0

    .line 995
    const/16 v27, 0x0

    .line 997
    const/16 v28, 0x0

    .line 999
    const/16 v29, 0xe

    .line 1001
    const/16 v30, 0x0

    .line 1003
    move/from16 p0, v2

    .line 1005
    move/from16 p2, v3

    .line 1007
    move/from16 p3, v27

    .line 1009
    move/from16 p1, v28

    .line 1011
    move/from16 p4, v29

    .line 1013
    move-object/from16 p5, v30

    .line 1015
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/layout/ya;->e(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/qa;

    .line 1018
    move-result-object v2

    .line 1019
    shl-int/lit8 v3, v1, 0x3

    .line 1021
    const v27, 0x7ffffff0

    .line 1024
    and-int v29, v3, v27

    .line 1026
    shr-int/lit8 v1, v1, 0x1b

    .line 1028
    and-int/lit8 v1, v1, 0xe

    .line 1030
    shl-int/lit8 v0, v0, 0x3

    .line 1032
    and-int/lit8 v3, v0, 0x70

    .line 1034
    or-int/2addr v1, v3

    .line 1035
    and-int/lit16 v3, v0, 0x380

    .line 1037
    or-int/2addr v1, v3

    .line 1038
    and-int/lit16 v3, v0, 0x1c00

    .line 1040
    or-int/2addr v1, v3

    .line 1041
    const v3, 0xe000

    .line 1044
    and-int/2addr v3, v0

    .line 1045
    or-int/2addr v1, v3

    .line 1046
    const/high16 v3, 0x70000

    .line 1048
    and-int/2addr v3, v0

    .line 1049
    or-int/2addr v1, v3

    .line 1050
    const/high16 v3, 0x380000

    .line 1052
    and-int/2addr v3, v0

    .line 1053
    or-int/2addr v1, v3

    .line 1054
    const/high16 v3, 0x1c00000

    .line 1056
    and-int/2addr v3, v0

    .line 1057
    or-int/2addr v1, v3

    .line 1058
    const/high16 v3, 0xe000000

    .line 1060
    and-int/2addr v0, v3

    .line 1061
    or-int v30, v1, v0

    .line 1063
    const/16 v31, 0x0

    .line 1065
    move-object/from16 v27, p22

    .line 1067
    move-object/from16 v28, v4

    .line 1069
    move-object v4, v2

    .line 1070
    invoke-static/range {v4 .. v31}, Landroidx/compose/material/zh;->p(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 1073
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1076
    move-result v0

    .line 1077
    if-eqz v0, :cond_4e

    .line 1079
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1082
    :cond_4e
    move-object v1, v5

    .line 1083
    move-object v2, v6

    .line 1084
    move-object v3, v7

    .line 1085
    move-object v4, v8

    .line 1086
    move-object v5, v9

    .line 1087
    move-object v6, v10

    .line 1088
    move v7, v11

    .line 1089
    move v8, v12

    .line 1090
    move-object v9, v13

    .line 1091
    move v10, v14

    .line 1092
    move-object v11, v15

    .line 1093
    move/from16 v12, v16

    .line 1095
    move-wide/from16 v13, v17

    .line 1097
    move-wide/from16 v15, v19

    .line 1099
    move-wide/from16 v17, v21

    .line 1101
    move-wide/from16 v19, v23

    .line 1103
    move-wide/from16 v21, v25

    .line 1105
    goto :goto_32

    .line 1106
    :cond_4f
    move-object/from16 v28, v4

    .line 1108
    invoke-interface/range {v28 .. v28}, Landroidx/compose/runtime/h0;->E()V

    .line 1111
    move-object/from16 v3, p2

    .line 1113
    move-object/from16 v9, p8

    .line 1115
    move-wide/from16 v15, p14

    .line 1117
    move-wide/from16 v17, p16

    .line 1119
    move-wide/from16 v19, p18

    .line 1121
    move-wide/from16 v21, p20

    .line 1123
    move-object v4, v7

    .line 1124
    move-object v1, v8

    .line 1125
    move-object v2, v10

    .line 1126
    move-object v5, v11

    .line 1127
    move-object v6, v12

    .line 1128
    move v7, v14

    .line 1129
    move/from16 v8, p7

    .line 1131
    move/from16 v10, p9

    .line 1133
    move-object/from16 v11, p10

    .line 1135
    move/from16 v12, p11

    .line 1137
    move-wide/from16 v13, p12

    .line 1139
    :goto_32
    invoke-interface/range {v28 .. v28}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1142
    move-result-object v27

    .line 1143
    if-eqz v27, :cond_50

    .line 1145
    new-instance v0, Landroidx/compose/material/yh;

    .line 1147
    move-object/from16 v23, p22

    .line 1149
    move/from16 v24, p24

    .line 1151
    move/from16 v25, p25

    .line 1153
    move/from16 v26, p26

    .line 1155
    invoke-direct/range {v0 .. v26}, Landroidx/compose/material/yh;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;III)V

    .line 1158
    move-object/from16 v1, v27

    .line 1160
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1162
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1165
    :cond_50
    return-void
.end method

.method public static final p(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 42
    .param p0    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material/bi;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p23    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p24    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2c0d
        key = 0x2fc112f
        startOffset = 0x211c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material/bi;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material/gk;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;IZ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/ui/graphics/j5;",
            "FJJJJJ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/g8;",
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
    move-object/from16 v1, p0

    move/from16 v0, p25

    move/from16 v2, p26

    move/from16 v3, p27

    const v4, 0x2fc112f

    move-object/from16 v5, p24

    .line 1
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v5

    and-int/lit8 v6, v0, 0x6

    if-nez v6, :cond_1

    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v0

    goto :goto_1

    :cond_1
    move v6, v0

    :goto_1
    and-int/lit8 v9, v3, 0x2

    if-eqz v9, :cond_3

    or-int/lit8 v6, v6, 0x30

    :cond_2
    move-object/from16 v12, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v12, v0, 0x30

    if-nez v12, :cond_2

    move-object/from16 v12, p1

    invoke-interface {v5, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    const/16 v13, 0x20

    goto :goto_2

    :cond_4
    const/16 v13, 0x10

    :goto_2
    or-int/2addr v6, v13

    :goto_3
    and-int/lit16 v13, v0, 0x180

    if-nez v13, :cond_7

    and-int/lit8 v13, v3, 0x4

    if-nez v13, :cond_5

    move-object/from16 v13, p2

    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_6

    const/16 v16, 0x100

    goto :goto_4

    :cond_5
    move-object/from16 v13, p2

    :cond_6
    const/16 v16, 0x80

    :goto_4
    or-int v6, v6, v16

    goto :goto_5

    :cond_7
    move-object/from16 v13, p2

    :goto_5
    and-int/lit8 v16, v3, 0x8

    const/16 v17, 0x400

    const/16 v18, 0x800

    if-eqz v16, :cond_9

    or-int/lit16 v6, v6, 0xc00

    :cond_8
    move-object/from16 v7, p3

    goto :goto_7

    :cond_9
    and-int/lit16 v7, v0, 0xc00

    if-nez v7, :cond_8

    move-object/from16 v7, p3

    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_a

    move/from16 v19, v18

    goto :goto_6

    :cond_a
    move/from16 v19, v17

    :goto_6
    or-int v6, v6, v19

    :goto_7
    and-int/lit8 v19, v3, 0x10

    const/16 v20, 0x4000

    const/16 v21, 0x2000

    if-eqz v19, :cond_c

    or-int/lit16 v6, v6, 0x6000

    :cond_b
    move-object/from16 v10, p4

    goto :goto_9

    :cond_c
    and-int/lit16 v10, v0, 0x6000

    if-nez v10, :cond_b

    move-object/from16 v10, p4

    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v23

    if-eqz v23, :cond_d

    move/from16 v23, v20

    goto :goto_8

    :cond_d
    move/from16 v23, v21

    :goto_8
    or-int v6, v6, v23

    :goto_9
    and-int/lit8 v23, v3, 0x20

    const/high16 v24, 0x30000

    const/high16 v25, 0x10000

    const/high16 v26, 0x20000

    if-eqz v23, :cond_e

    or-int v6, v6, v24

    move-object/from16 v11, p5

    goto :goto_b

    :cond_e
    and-int v27, v0, v24

    move-object/from16 v11, p5

    if-nez v27, :cond_10

    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_f

    move/from16 v28, v26

    goto :goto_a

    :cond_f
    move/from16 v28, v25

    :goto_a
    or-int v6, v6, v28

    :cond_10
    :goto_b
    and-int/lit8 v28, v3, 0x40

    const/high16 v29, 0x180000

    if-eqz v28, :cond_11

    or-int v6, v6, v29

    move-object/from16 v14, p6

    goto :goto_d

    :cond_11
    and-int v30, v0, v29

    move-object/from16 v14, p6

    if-nez v30, :cond_13

    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_12

    const/high16 v31, 0x100000

    goto :goto_c

    :cond_12
    const/high16 v31, 0x80000

    :goto_c
    or-int v6, v6, v31

    :cond_13
    :goto_d
    and-int/lit16 v15, v3, 0x80

    const/high16 v32, 0xc00000

    if-eqz v15, :cond_14

    or-int v6, v6, v32

    move/from16 v8, p7

    goto :goto_f

    :cond_14
    and-int v33, v0, v32

    move/from16 v8, p7

    if-nez v33, :cond_16

    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->T(I)Z

    move-result v34

    if-eqz v34, :cond_15

    const/high16 v34, 0x800000

    goto :goto_e

    :cond_15
    const/high16 v34, 0x400000

    :goto_e
    or-int v6, v6, v34

    :cond_16
    :goto_f
    and-int/lit16 v4, v3, 0x100

    const/high16 v35, 0x6000000

    if-eqz v4, :cond_17

    or-int v6, v6, v35

    move/from16 v0, p8

    goto :goto_11

    :cond_17
    and-int v36, v0, v35

    move/from16 v0, p8

    if-nez v36, :cond_19

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v36

    if-eqz v36, :cond_18

    const/high16 v36, 0x4000000

    goto :goto_10

    :cond_18
    const/high16 v36, 0x2000000

    :goto_10
    or-int v6, v6, v36

    :cond_19
    :goto_11
    and-int/lit16 v0, v3, 0x200

    const/high16 v36, 0x30000000

    if-eqz v0, :cond_1b

    or-int v6, v6, v36

    :cond_1a
    move/from16 v37, v0

    move-object/from16 v0, p9

    goto :goto_13

    :cond_1b
    and-int v37, p25, v36

    if-nez v37, :cond_1a

    move/from16 v37, v0

    move-object/from16 v0, p9

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v38

    if-eqz v38, :cond_1c

    const/high16 v38, 0x20000000

    goto :goto_12

    :cond_1c
    const/high16 v38, 0x10000000

    :goto_12
    or-int v6, v6, v38

    :goto_13
    and-int/lit16 v0, v3, 0x400

    if-eqz v0, :cond_1d

    or-int/lit8 v38, v2, 0x6

    move/from16 v39, v38

    move/from16 v38, v0

    move/from16 v0, p10

    goto :goto_15

    :cond_1d
    and-int/lit8 v38, v2, 0x6

    if-nez v38, :cond_1f

    move/from16 v38, v0

    move/from16 v0, p10

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v39

    if-eqz v39, :cond_1e

    const/16 v39, 0x4

    goto :goto_14

    :cond_1e
    const/16 v39, 0x2

    :goto_14
    or-int v39, v2, v39

    goto :goto_15

    :cond_1f
    move/from16 v38, v0

    move/from16 v0, p10

    move/from16 v39, v2

    :goto_15
    and-int/lit8 v40, v2, 0x30

    if-nez v40, :cond_22

    and-int/lit16 v0, v3, 0x800

    if-nez v0, :cond_20

    move-object/from16 v0, p11

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v40

    if-eqz v40, :cond_21

    const/16 v22, 0x20

    goto :goto_16

    :cond_20
    move-object/from16 v0, p11

    :cond_21
    const/16 v22, 0x10

    :goto_16
    or-int v39, v39, v22

    :goto_17
    move/from16 v0, v39

    goto :goto_18

    :cond_22
    move-object/from16 v0, p11

    goto :goto_17

    :goto_18
    move/from16 v22, v4

    and-int/lit16 v4, v3, 0x1000

    if-eqz v4, :cond_24

    or-int/lit16 v0, v0, 0x180

    move/from16 v27, v0

    :cond_23
    move/from16 v0, p12

    goto :goto_1a

    :cond_24
    move/from16 v27, v0

    and-int/lit16 v0, v2, 0x180

    if-nez v0, :cond_23

    move/from16 v0, p12

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    move-result v39

    if-eqz v39, :cond_25

    const/16 v30, 0x100

    goto :goto_19

    :cond_25
    const/16 v30, 0x80

    :goto_19
    or-int v27, v27, v30

    :goto_1a
    and-int/lit16 v0, v2, 0xc00

    if-nez v0, :cond_27

    and-int/lit16 v0, v3, 0x2000

    move-wide/from16 v7, p13

    if-nez v0, :cond_26

    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v0

    if-eqz v0, :cond_26

    move/from16 v17, v18

    :cond_26
    or-int v27, v27, v17

    goto :goto_1b

    :cond_27
    move-wide/from16 v7, p13

    :goto_1b
    and-int/lit16 v0, v2, 0x6000

    if-nez v0, :cond_29

    and-int/lit16 v0, v3, 0x4000

    move-wide/from16 v7, p15

    if-nez v0, :cond_28

    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v0

    if-eqz v0, :cond_28

    goto :goto_1c

    :cond_28
    move/from16 v20, v21

    :goto_1c
    or-int v27, v27, v20

    goto :goto_1d

    :cond_29
    move-wide/from16 v7, p15

    :goto_1d
    and-int v0, v2, v24

    const v17, 0x8000

    if-nez v0, :cond_2b

    and-int v0, v3, v17

    move-wide/from16 v7, p17

    if-nez v0, :cond_2a

    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v0

    if-eqz v0, :cond_2a

    move/from16 v0, v26

    goto :goto_1e

    :cond_2a
    move/from16 v0, v25

    :goto_1e
    or-int v27, v27, v0

    goto :goto_1f

    :cond_2b
    move-wide/from16 v7, p17

    :goto_1f
    and-int v0, v2, v29

    if-nez v0, :cond_2d

    and-int v0, v3, v25

    move-wide/from16 v7, p19

    if-nez v0, :cond_2c

    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v0

    if-eqz v0, :cond_2c

    const/high16 v0, 0x100000

    goto :goto_20

    :cond_2c
    const/high16 v0, 0x80000

    :goto_20
    or-int v27, v27, v0

    goto :goto_21

    :cond_2d
    move-wide/from16 v7, p19

    :goto_21
    and-int v0, v2, v32

    if-nez v0, :cond_2f

    and-int v0, v3, v26

    move-wide/from16 v7, p21

    if-nez v0, :cond_2e

    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v0

    if-eqz v0, :cond_2e

    const/high16 v0, 0x800000

    goto :goto_22

    :cond_2e
    const/high16 v0, 0x400000

    :goto_22
    or-int v27, v27, v0

    goto :goto_23

    :cond_2f
    move-wide/from16 v7, p21

    :goto_23
    and-int v0, v2, v35

    if-nez v0, :cond_31

    move-object/from16 v0, p23

    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_30

    const/high16 v18, 0x4000000

    goto :goto_24

    :cond_30
    const/high16 v18, 0x2000000

    :goto_24
    or-int v27, v27, v18

    goto :goto_25

    :cond_31
    move-object/from16 v0, p23

    :goto_25
    const v18, 0x12492493

    and-int v0, v6, v18

    const v2, 0x12492492

    move/from16 v18, v4

    const/4 v4, 0x0

    if-ne v0, v2, :cond_33

    const v0, 0x2492493

    and-int v0, v27, v0

    const v2, 0x2492492

    if-eq v0, v2, :cond_32

    goto :goto_26

    :cond_32
    move v0, v4

    goto :goto_27

    :cond_33
    :goto_26
    const/4 v0, 0x1

    :goto_27
    and-int/lit8 v2, v6, 0x1

    invoke-interface {v5, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_54

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, p25, 0x1

    if-eqz v0, :cond_3c

    invoke-interface {v5}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_34

    goto :goto_28

    .line 2
    :cond_34
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit8 v0, v3, 0x4

    if-eqz v0, :cond_35

    and-int/lit16 v6, v6, -0x381

    :cond_35
    and-int/lit16 v0, v3, 0x800

    if-eqz v0, :cond_36

    and-int/lit8 v27, v27, -0x71

    :cond_36
    move/from16 v0, v27

    and-int/lit16 v2, v3, 0x2000

    if-eqz v2, :cond_37

    and-int/lit16 v0, v0, -0x1c01

    :cond_37
    and-int/lit16 v2, v3, 0x4000

    if-eqz v2, :cond_38

    const v2, -0xe001

    and-int/2addr v0, v2

    :cond_38
    and-int v2, v3, v17

    if-eqz v2, :cond_39

    const v2, -0x70001

    and-int/2addr v0, v2

    :cond_39
    and-int v2, v3, v25

    if-eqz v2, :cond_3a

    const v2, -0x380001

    and-int/2addr v0, v2

    :cond_3a
    and-int v2, v3, v26

    if-eqz v2, :cond_3b

    const v2, -0x1c00001

    and-int/2addr v0, v2

    :cond_3b
    move/from16 v15, p8

    move-object/from16 v2, p9

    move/from16 v16, p10

    move-object/from16 v4, p11

    move/from16 v18, p12

    move-wide/from16 v20, p15

    move-wide/from16 v22, p17

    move-wide/from16 v24, p19

    move v3, v0

    move-wide/from16 v26, v7

    move-object v9, v10

    move-object v10, v11

    move-object v11, v14

    move-object/from16 v0, p3

    move/from16 v14, p7

    move v8, v6

    move-wide/from16 v6, p13

    goto/16 :goto_39

    :cond_3c
    :goto_28
    if-eqz v9, :cond_3d

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v12, v0

    :cond_3d
    and-int/lit8 v0, v3, 0x4

    const/4 v2, 0x0

    if-eqz v0, :cond_3e

    const/4 v0, 0x3

    .line 4
    invoke-static {v2, v2, v5, v4, v0}, Landroidx/compose/material/zh;->E(Landroidx/compose/material/w9;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/bi;

    move-result-object v0

    and-int/lit16 v6, v6, -0x381

    move-object v13, v0

    :cond_3e
    if-eqz v16, :cond_3f

    sget-object v0, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    invoke-virtual {v0}, Landroidx/compose/material/u6;->o()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    goto :goto_29

    :cond_3f
    move-object/from16 v0, p3

    :goto_29
    if-eqz v19, :cond_40

    sget-object v9, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    invoke-virtual {v9}, Landroidx/compose/material/u6;->m()Lkotlin/jvm/functions/Function2;

    move-result-object v9

    goto :goto_2a

    :cond_40
    move-object v9, v10

    :goto_2a
    if-eqz v23, :cond_41

    sget-object v10, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    invoke-virtual {v10}, Landroidx/compose/material/u6;->l()Lkotlin/jvm/functions/Function3;

    move-result-object v10

    goto :goto_2b

    :cond_41
    move-object v10, v11

    :goto_2b
    if-eqz v28, :cond_42

    sget-object v11, Landroidx/compose/material/u6;->a:Landroidx/compose/material/u6;

    invoke-virtual {v11}, Landroidx/compose/material/u6;->j()Lkotlin/jvm/functions/Function2;

    move-result-object v11

    goto :goto_2c

    :cond_42
    move-object v11, v14

    :goto_2c
    if-eqz v15, :cond_43

    .line 5
    sget-object v14, Landroidx/compose/material/eb;->b:Landroidx/compose/material/eb$a;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/material/eb;->b()I

    move-result v14

    goto :goto_2d

    :cond_43
    move/from16 v14, p7

    :goto_2d
    if-eqz v22, :cond_44

    move v15, v4

    goto :goto_2e

    :cond_44
    move/from16 v15, p8

    :goto_2e
    if-eqz v37, :cond_45

    goto :goto_2f

    :cond_45
    move-object/from16 v2, p9

    :goto_2f
    if-eqz v38, :cond_46

    const/16 v16, 0x1

    goto :goto_30

    :cond_46
    move/from16 v16, p10

    :goto_30
    and-int/lit16 v4, v3, 0x800

    move-object/from16 p1, v0

    const/4 v0, 0x6

    if-eqz v4, :cond_47

    .line 7
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    invoke-virtual {v4, v5, v0}, Landroidx/compose/material/sc;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/li;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/compose/material/li;->c()Landroidx/compose/foundation/shape/e;

    move-result-object v4

    and-int/lit8 v27, v27, -0x71

    :goto_31
    move/from16 v41, v27

    goto :goto_32

    :cond_47
    move-object/from16 v4, p11

    goto :goto_31

    :goto_32
    if-eqz v18, :cond_48

    .line 8
    sget-object v18, Landroidx/compose/material/i8;->a:Landroidx/compose/material/i8;

    invoke-virtual/range {v18 .. v18}, Landroidx/compose/material/i8;->c()F

    move-result v18

    goto :goto_33

    :cond_48
    move/from16 v18, p12

    :goto_33
    and-int/lit16 v0, v3, 0x2000

    if-eqz v0, :cond_49

    .line 9
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    move-object/from16 p3, v2

    const/4 v2, 0x6

    invoke-virtual {v0, v5, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/material/a6;->n()J

    move-result-wide v20

    move/from16 v0, v41

    and-int/lit16 v0, v0, -0x1c01

    move v2, v6

    move-wide/from16 v6, v20

    move/from16 v41, v0

    goto :goto_34

    :cond_49
    move-object/from16 p3, v2

    move/from16 v0, v41

    move v2, v6

    move-wide/from16 v6, p13

    :goto_34
    and-int/lit16 v0, v3, 0x4000

    if-eqz v0, :cond_4a

    shr-int/lit8 v0, v41, 0x9

    and-int/lit8 v0, v0, 0xe

    .line 10
    invoke-static {v6, v7, v5, v0}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    move-result-wide v20

    const v0, -0xe001

    and-int v41, v41, v0

    goto :goto_35

    :cond_4a
    move-wide/from16 v20, p15

    :goto_35
    and-int v0, v3, v17

    if-eqz v0, :cond_4b

    .line 11
    sget-object v0, Landroidx/compose/material/i8;->a:Landroidx/compose/material/i8;

    const/4 v8, 0x6

    invoke-virtual {v0, v5, v8}, Landroidx/compose/material/i8;->d(Landroidx/compose/runtime/h0;I)J

    move-result-wide v22

    const v0, -0x70001

    and-int v41, v41, v0

    goto :goto_36

    :cond_4b
    const/4 v8, 0x6

    move-wide/from16 v22, p17

    :goto_36
    and-int v0, v3, v25

    if-eqz v0, :cond_4c

    .line 12
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    invoke-virtual {v0, v5, v8}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/material/a6;->c()J

    move-result-wide v24

    const v0, -0x380001

    and-int v0, v41, v0

    move/from16 p2, v2

    move-wide/from16 v2, v24

    goto :goto_37

    :cond_4c
    move/from16 p2, v2

    move/from16 v0, v41

    move-wide/from16 v2, p19

    :goto_37
    and-int v8, p27, v26

    if-eqz v8, :cond_4d

    shr-int/lit8 v8, v0, 0x12

    and-int/lit8 v8, v8, 0xe

    .line 13
    invoke-static {v2, v3, v5, v8}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    move-result-wide v24

    const v8, -0x1c00001

    and-int/2addr v0, v8

    move/from16 v8, p2

    move-wide/from16 v26, v24

    :goto_38
    move-wide/from16 v24, v2

    move-object/from16 v2, p3

    move v3, v0

    move-object/from16 v0, p1

    goto :goto_39

    :cond_4d
    move/from16 v8, p2

    move-wide/from16 v26, p21

    goto :goto_38

    .line 14
    :goto_39
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v17

    move-object/from16 p10, v0

    if-eqz v17, :cond_4e

    const-string v0, "androidx.compose.material.Scaffold (Scaffold.kt:197)"

    move-object/from16 p16, v2

    const v2, 0x2fc112f

    invoke-static {v2, v8, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    goto :goto_3a

    :cond_4e
    move-object/from16 p16, v2

    :goto_3a
    and-int/lit8 v0, v8, 0xe

    const/4 v2, 0x4

    if-ne v0, v2, :cond_4f

    const/16 v19, 0x1

    goto :goto_3b

    :cond_4f
    const/16 v19, 0x0

    .line 15
    :goto_3b
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v0

    if-nez v19, :cond_50

    .line 16
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v0, v2, :cond_51

    .line 17
    :cond_50
    new-instance v0, Landroidx/compose/material/ne;

    invoke-direct {v0, v1}, Landroidx/compose/material/ne;-><init>(Landroidx/compose/foundation/layout/qa;)V

    .line 18
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 19
    :cond_51
    check-cast v0, Landroidx/compose/material/ne;

    .line 20
    new-instance v2, Landroidx/compose/material/qh;

    move-object/from16 p11, p23

    move-object/from16 p2, v0

    move-object/from16 p3, v1

    move-object/from16 p1, v2

    move-object/from16 p13, v9

    move-object/from16 p14, v10

    move-object/from16 p12, v11

    move-object/from16 p15, v13

    move/from16 p9, v14

    move/from16 p8, v15

    move-wide/from16 p4, v24

    move-wide/from16 p6, v26

    invoke-direct/range {p1 .. p15}, Landroidx/compose/material/qh;-><init>(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;)V

    move-object/from16 v0, p1

    move-wide/from16 p18, p4

    move-wide/from16 v24, p6

    move-object/from16 p17, p10

    const/16 v1, 0x36

    const v2, -0x49b75a84

    move/from16 v17, v3

    const/4 v3, 0x1

    invoke-static {v2, v3, v0, v5, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    if-eqz p16, :cond_52

    const v1, 0x53763c0b

    .line 21
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 22
    invoke-virtual {v13}, Landroidx/compose/material/bi;->a()Landroidx/compose/material/w9;

    move-result-object v1

    .line 23
    new-instance v2, Landroidx/compose/material/rh;

    invoke-direct {v2, v0}, Landroidx/compose/material/rh;-><init>(Lkotlin/jvm/functions/Function3;)V

    const/16 v0, 0x36

    move-object/from16 p3, v1

    const v1, -0x708fbccc

    invoke-static {v1, v3, v2, v5, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v0

    shr-int/lit8 v1, v8, 0x1b

    and-int/lit8 v1, v1, 0xe

    or-int v1, v1, v36

    and-int/lit8 v2, v8, 0x70

    or-int/2addr v1, v2

    shl-int/lit8 v2, v17, 0x9

    and-int/lit16 v3, v2, 0x1c00

    or-int/2addr v1, v3

    const v3, 0xe000

    and-int/2addr v3, v2

    or-int/2addr v1, v3

    const/high16 v3, 0x70000

    and-int/2addr v3, v2

    or-int/2addr v1, v3

    const/high16 v3, 0x380000

    and-int/2addr v3, v2

    or-int/2addr v1, v3

    const/high16 v3, 0x1c00000

    and-int/2addr v3, v2

    or-int/2addr v1, v3

    const/high16 v3, 0xe000000

    and-int/2addr v2, v3

    or-int/2addr v1, v2

    const/4 v2, 0x0

    move-object/from16 p1, p16

    move-object/from16 p13, v0

    move/from16 p15, v1

    move/from16 p16, v2

    move-object/from16 p5, v4

    move-object/from16 p14, v5

    move-wide/from16 p7, v6

    move-object/from16 p2, v12

    move/from16 p4, v16

    move/from16 p6, v18

    move-wide/from16 p9, v20

    move-wide/from16 p11, v22

    .line 24
    invoke-static/range {p1 .. p16}, Landroidx/compose/material/o9;->W(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/w9;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    move-object/from16 v2, p1

    move-object/from16 v1, p14

    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_3c

    :cond_52
    move-object/from16 v2, p16

    move-object v1, v5

    const v3, 0x537d9634

    .line 25
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    shr-int/lit8 v3, v8, 0x3

    and-int/lit8 v3, v3, 0xe

    or-int/lit8 v3, v3, 0x30

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    check-cast v0, Landroidx/compose/runtime/internal/z;

    invoke-virtual {v0, v12, v1, v3}, Landroidx/compose/runtime/internal/z;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    :goto_3c
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_53

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_53
    move-object v5, v9

    move-object v3, v13

    move v8, v14

    move v9, v15

    move/from16 v13, v18

    move-wide/from16 v18, v22

    move-wide/from16 v22, v24

    move-wide v14, v6

    move-object v6, v10

    move-object v7, v11

    move/from16 v11, v16

    move-wide/from16 v16, v20

    move-wide/from16 v20, p18

    move-object v10, v2

    move-object v2, v12

    move-object v12, v4

    move-object/from16 v4, p17

    goto :goto_3d

    :cond_54
    move-object v1, v5

    .line 28
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v4, p3

    move/from16 v8, p7

    move/from16 v9, p8

    move-wide/from16 v16, p15

    move-wide/from16 v18, p17

    move-wide/from16 v20, p19

    move-wide/from16 v22, p21

    move-object v5, v10

    move-object v6, v11

    move-object v2, v12

    move-object v3, v13

    move-object v7, v14

    move-object/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move/from16 v13, p12

    move-wide/from16 v14, p13

    .line 29
    :goto_3d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v28

    if-eqz v28, :cond_55

    new-instance v0, Landroidx/compose/material/sh;

    move-object/from16 v1, p0

    move-object/from16 v24, p23

    move/from16 v25, p25

    move/from16 v26, p26

    move/from16 v27, p27

    invoke-direct/range {v0 .. v27}, Landroidx/compose/material/sh;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;III)V

    move-object/from16 v1, v28

    check-cast v1, Landroidx/compose/runtime/m6;

    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_55
    return-void
.end method

.method private static final q(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 20
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x657a
        key = 0x283ddabc
        startOffset = 0x452a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZI",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/g8;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/layout/qa;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v9, p9

    .line 3
    const v0, 0x283ddabc

    .line 6
    move-object/from16 v1, p8

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v9, 0x6

    .line 14
    move/from16 v15, p0

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v9

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v9

    .line 30
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 32
    move/from16 v14, p1

    .line 34
    if-nez v4, :cond_3

    .line 36
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 42
    const/16 v4, 0x20

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v4, 0x10

    .line 47
    :goto_2
    or-int/2addr v2, v4

    .line 48
    :cond_3
    and-int/lit16 v4, v9, 0x180

    .line 50
    const/16 v6, 0x100

    .line 52
    move-object/from16 v11, p2

    .line 54
    if-nez v4, :cond_5

    .line 56
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_4

    .line 62
    move v4, v6

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v4, 0x80

    .line 66
    :goto_3
    or-int/2addr v2, v4

    .line 67
    :cond_5
    and-int/lit16 v4, v9, 0xc00

    .line 69
    if-nez v4, :cond_7

    .line 71
    move-object/from16 v4, p3

    .line 73
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_6

    .line 79
    const/16 v8, 0x800

    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const/16 v8, 0x400

    .line 84
    :goto_4
    or-int/2addr v2, v8

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    move-object/from16 v4, p3

    .line 88
    :goto_5
    and-int/lit16 v8, v9, 0x6000

    .line 90
    move-object/from16 v12, p4

    .line 92
    if-nez v8, :cond_9

    .line 94
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 97
    move-result v8

    .line 98
    if-eqz v8, :cond_8

    .line 100
    const/16 v8, 0x4000

    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/16 v8, 0x2000

    .line 105
    :goto_6
    or-int/2addr v2, v8

    .line 106
    :cond_9
    const/high16 v8, 0x30000

    .line 108
    and-int/2addr v8, v9

    .line 109
    if-nez v8, :cond_b

    .line 111
    move-object/from16 v8, p5

    .line 113
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 116
    move-result v16

    .line 117
    if-eqz v16, :cond_a

    .line 119
    const/high16 v16, 0x20000

    .line 121
    goto :goto_7

    .line 122
    :cond_a
    const/high16 v16, 0x10000

    .line 124
    :goto_7
    or-int v2, v2, v16

    .line 126
    goto :goto_8

    .line 127
    :cond_b
    move-object/from16 v8, p5

    .line 129
    :goto_8
    const/high16 v16, 0x180000

    .line 131
    and-int v16, v9, v16

    .line 133
    move-object/from16 v3, p6

    .line 135
    if-nez v16, :cond_d

    .line 137
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v17

    .line 141
    if-eqz v17, :cond_c

    .line 143
    const/high16 v17, 0x100000

    .line 145
    goto :goto_9

    .line 146
    :cond_c
    const/high16 v17, 0x80000

    .line 148
    :goto_9
    or-int v2, v2, v17

    .line 150
    :cond_d
    const/high16 v17, 0xc00000

    .line 152
    and-int v17, v9, v17

    .line 154
    move-object/from16 v5, p7

    .line 156
    if-nez v17, :cond_f

    .line 158
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 161
    move-result v19

    .line 162
    if-eqz v19, :cond_e

    .line 164
    const/high16 v19, 0x800000

    .line 166
    goto :goto_a

    .line 167
    :cond_e
    const/high16 v19, 0x400000

    .line 169
    :goto_a
    or-int v2, v2, v19

    .line 171
    :cond_f
    const v19, 0x492493

    .line 174
    and-int v13, v2, v19

    .line 176
    const v7, 0x492492

    .line 179
    if-eq v13, v7, :cond_10

    .line 181
    const/4 v7, 0x1

    .line 182
    goto :goto_b

    .line 183
    :cond_10
    const/4 v7, 0x0

    .line 184
    :goto_b
    and-int/lit8 v13, v2, 0x1

    .line 186
    invoke-interface {v1, v7, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 189
    move-result v7

    .line 190
    if-eqz v7, :cond_1d

    .line 192
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 195
    move-result v7

    .line 196
    if-eqz v7, :cond_11

    .line 198
    const/4 v7, -0x1

    .line 199
    const-string v13, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:379)"

    .line 201
    invoke-static {v0, v2, v7, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 204
    :cond_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 207
    move-result-object v0

    .line 208
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 210
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 213
    move-result-object v13

    .line 214
    if-ne v0, v13, :cond_12

    .line 216
    new-instance v0, Landroidx/compose/material/zh$a;

    .line 218
    invoke-direct {v0}, Landroidx/compose/material/zh$a;-><init>()V

    .line 221
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 224
    :cond_12
    check-cast v0, Landroidx/compose/material/zh$a;

    .line 226
    and-int/lit16 v13, v2, 0x380

    .line 228
    if-ne v13, v6, :cond_13

    .line 230
    const/4 v6, 0x1

    .line 231
    goto :goto_c

    .line 232
    :cond_13
    const/4 v6, 0x0

    .line 233
    :goto_c
    const v13, 0xe000

    .line 236
    and-int/2addr v13, v2

    .line 237
    const/16 v10, 0x4000

    .line 239
    if-ne v13, v10, :cond_14

    .line 241
    const/4 v10, 0x1

    .line 242
    goto :goto_d

    .line 243
    :cond_14
    const/4 v10, 0x0

    .line 244
    :goto_d
    or-int/2addr v6, v10

    .line 245
    const/high16 v10, 0x380000

    .line 247
    and-int/2addr v10, v2

    .line 248
    const/high16 v13, 0x100000

    .line 250
    if-ne v10, v13, :cond_15

    .line 252
    const/4 v10, 0x1

    .line 253
    goto :goto_e

    .line 254
    :cond_15
    const/4 v10, 0x0

    .line 255
    :goto_e
    or-int/2addr v6, v10

    .line 256
    const/high16 v10, 0x70000

    .line 258
    and-int/2addr v10, v2

    .line 259
    const/high16 v13, 0x20000

    .line 261
    if-ne v10, v13, :cond_16

    .line 263
    const/4 v10, 0x1

    .line 264
    goto :goto_f

    .line 265
    :cond_16
    const/4 v10, 0x0

    .line 266
    :goto_f
    or-int/2addr v6, v10

    .line 267
    and-int/lit8 v10, v2, 0x70

    .line 269
    const/16 v13, 0x20

    .line 271
    if-ne v10, v13, :cond_17

    .line 273
    const/4 v10, 0x1

    .line 274
    goto :goto_10

    .line 275
    :cond_17
    const/4 v10, 0x0

    .line 276
    :goto_10
    or-int/2addr v6, v10

    .line 277
    and-int/lit8 v10, v2, 0xe

    .line 279
    const/4 v13, 0x4

    .line 280
    if-ne v10, v13, :cond_18

    .line 282
    const/4 v10, 0x1

    .line 283
    goto :goto_11

    .line 284
    :cond_18
    const/4 v10, 0x0

    .line 285
    :goto_11
    or-int/2addr v6, v10

    .line 286
    const/high16 v10, 0x1c00000

    .line 288
    and-int/2addr v10, v2

    .line 289
    const/high16 v13, 0x800000

    .line 291
    if-ne v10, v13, :cond_19

    .line 293
    const/4 v10, 0x1

    .line 294
    goto :goto_12

    .line 295
    :cond_19
    const/4 v10, 0x0

    .line 296
    :goto_12
    or-int/2addr v6, v10

    .line 297
    and-int/lit16 v2, v2, 0x1c00

    .line 299
    const/16 v10, 0x800

    .line 301
    if-ne v2, v10, :cond_1a

    .line 303
    const/4 v2, 0x1

    .line 304
    goto :goto_13

    .line 305
    :cond_1a
    const/4 v2, 0x0

    .line 306
    :goto_13
    or-int/2addr v2, v6

    .line 307
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 310
    move-result-object v6

    .line 311
    if-nez v2, :cond_1c

    .line 313
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 316
    move-result-object v2

    .line 317
    if-ne v6, v2, :cond_1b

    .line 319
    goto :goto_14

    .line 320
    :cond_1b
    const/4 v0, 0x0

    .line 321
    goto :goto_15

    .line 322
    :cond_1c
    :goto_14
    new-instance v10, Landroidx/compose/material/th;

    .line 324
    move-object/from16 v17, v0

    .line 326
    move-object/from16 v16, v3

    .line 328
    move-object/from16 v19, v4

    .line 330
    move-object/from16 v18, v5

    .line 332
    move-object v13, v8

    .line 333
    const/4 v0, 0x0

    .line 334
    invoke-direct/range {v10 .. v19}, Landroidx/compose/material/th;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/foundation/layout/qa;Landroidx/compose/material/zh$a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V

    .line 337
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 340
    move-object v6, v10

    .line 341
    :goto_15
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 343
    const/4 v2, 0x0

    .line 344
    const/4 v3, 0x1

    .line 345
    invoke-static {v2, v6, v1, v0, v3}, Landroidx/compose/ui/layout/k3;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 348
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_1e

    .line 354
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 357
    goto :goto_16

    .line 358
    :cond_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 361
    :cond_1e
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 364
    move-result-object v10

    .line 365
    if-eqz v10, :cond_1f

    .line 367
    new-instance v0, Landroidx/compose/material/uh;

    .line 369
    move/from16 v1, p0

    .line 371
    move/from16 v2, p1

    .line 373
    move-object/from16 v3, p2

    .line 375
    move-object/from16 v4, p3

    .line 377
    move-object/from16 v5, p4

    .line 379
    move-object/from16 v6, p5

    .line 381
    move-object/from16 v7, p6

    .line 383
    move-object/from16 v8, p7

    .line 385
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/uh;-><init>(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;I)V

    .line 388
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 390
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 393
    :cond_1f
    return-void
.end method

.method private static final r(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/foundation/layout/qa;Landroidx/compose/material/zh$a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 25

    .prologue
    .line 1
    move/from16 v0, p3

    .line 3
    move/from16 v1, p4

    .line 5
    move-object/from16 v2, p5

    .line 7
    move-object/from16 v3, p6

    .line 9
    move-object/from16 v4, p9

    .line 11
    invoke-virtual/range {p10 .. p10}, Landroidx/compose/ui/unit/c;->x()J

    .line 14
    move-result-wide v5

    .line 15
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 18
    move-result v5

    .line 19
    invoke-virtual/range {p10 .. p10}, Landroidx/compose/ui/unit/c;->x()J

    .line 22
    move-result-wide v6

    .line 23
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 26
    move-result v15

    .line 27
    invoke-virtual/range {p10 .. p10}, Landroidx/compose/ui/unit/c;->x()J

    .line 30
    move-result-wide v6

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    const/16 v12, 0xa

    .line 37
    const/4 v13, 0x0

    .line 38
    invoke-static/range {v6 .. v13}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 41
    move-result-wide v17

    .line 42
    sget-object v6, Landroidx/compose/material/ai;->TopBar:Landroidx/compose/material/ai;

    .line 44
    move-object/from16 v7, p0

    .line 46
    invoke-interface {v4, v6, v7}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 49
    move-result-object v6

    .line 50
    new-instance v10, Ljava/util/ArrayList;

    .line 52
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 55
    move-result v7

    .line 56
    invoke-direct {v10, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 59
    move-object v7, v6

    .line 60
    check-cast v7, Ljava/util/Collection;

    .line 62
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 65
    move-result v7

    .line 66
    move v9, v8

    .line 67
    :goto_0
    if-ge v9, v7, :cond_0

    .line 69
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v11

    .line 73
    move-object/from16 v16, v11

    .line 75
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 77
    const/16 v21, 0x1

    .line 79
    move/from16 v20, v9

    .line 81
    move-object/from16 v19, v10

    .line 83
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 86
    move-result v9

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    move-object v12, v10

    .line 89
    move-wide/from16 v10, v17

    .line 91
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 94
    move-result v6

    .line 95
    const/4 v7, 0x1

    .line 96
    if-eqz v6, :cond_1

    .line 98
    const/4 v6, 0x0

    .line 99
    goto :goto_2

    .line 100
    :cond_1
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 103
    move-result-object v6

    .line 104
    move-object v13, v6

    .line 105
    check-cast v13, Landroidx/compose/ui/layout/t2;

    .line 107
    invoke-virtual {v13}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 110
    move-result v13

    .line 111
    invoke-static {v12}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 114
    move-result v14

    .line 115
    if-gt v7, v14, :cond_3

    .line 117
    move v9, v7

    .line 118
    :goto_1
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    move-result-object v16

    .line 122
    move-object/from16 v17, v16

    .line 124
    check-cast v17, Landroidx/compose/ui/layout/t2;

    .line 126
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 129
    move-result v7

    .line 130
    if-ge v13, v7, :cond_2

    .line 132
    move v13, v7

    .line 133
    move-object/from16 v6, v16

    .line 135
    :cond_2
    if-eq v9, v14, :cond_3

    .line 137
    add-int/lit8 v9, v9, 0x1

    .line 139
    const/4 v7, 0x1

    .line 140
    goto :goto_1

    .line 141
    :cond_3
    :goto_2
    check-cast v6, Landroidx/compose/ui/layout/t2;

    .line 143
    if-eqz v6, :cond_4

    .line 145
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 148
    move-result v6

    .line 149
    move v14, v6

    .line 150
    goto :goto_3

    .line 151
    :cond_4
    move v14, v8

    .line 152
    :goto_3
    sget-object v6, Landroidx/compose/material/ai;->Snackbar:Landroidx/compose/material/ai;

    .line 154
    move-object/from16 v7, p1

    .line 156
    invoke-interface {v4, v6, v7}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 159
    move-result-object v6

    .line 160
    new-instance v7, Ljava/util/ArrayList;

    .line 162
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 165
    move-result v9

    .line 166
    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 169
    move-object v9, v6

    .line 170
    check-cast v9, Ljava/util/Collection;

    .line 172
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 175
    move-result v9

    .line 176
    move v13, v8

    .line 177
    :goto_4
    if-ge v13, v9, :cond_5

    .line 179
    invoke-interface {v6, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    move-result-object v16

    .line 183
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 185
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 188
    move-result-object v8

    .line 189
    invoke-interface {v2, v4, v8}, Landroidx/compose/foundation/layout/qa;->d(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 192
    move-result v8

    .line 193
    move/from16 v23, v5

    .line 195
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 198
    move-result-object v5

    .line 199
    invoke-interface {v2, v4, v5}, Landroidx/compose/foundation/layout/qa;->b(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 202
    move-result v5

    .line 203
    move/from16 p1, v5

    .line 205
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 208
    move-result v5

    .line 209
    neg-int v8, v8

    .line 210
    sub-int v8, v8, p1

    .line 212
    neg-int v5, v5

    .line 213
    invoke-static {v10, v11, v8, v5}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 216
    move-result-wide v17

    .line 217
    const/16 v21, 0x1

    .line 219
    move-object/from16 v19, v7

    .line 221
    move/from16 v20, v13

    .line 223
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 226
    move-result v13

    .line 227
    move/from16 v5, v23

    .line 229
    const/4 v8, 0x0

    .line 230
    goto :goto_4

    .line 231
    :cond_5
    move/from16 v23, v5

    .line 233
    move-object v5, v7

    .line 234
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 237
    move-result v6

    .line 238
    if-eqz v6, :cond_6

    .line 240
    move-object/from16 v24, v5

    .line 242
    const/4 v7, 0x0

    .line 243
    goto :goto_6

    .line 244
    :cond_6
    const/4 v6, 0x0

    .line 245
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    move-result-object v7

    .line 249
    move-object v6, v7

    .line 250
    check-cast v6, Landroidx/compose/ui/layout/t2;

    .line 252
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 255
    move-result v6

    .line 256
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 259
    move-result v8

    .line 260
    const/4 v9, 0x1

    .line 261
    if-gt v9, v8, :cond_9

    .line 263
    move-object v9, v7

    .line 264
    move v7, v6

    .line 265
    const/4 v6, 0x1

    .line 266
    :goto_5
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 269
    move-result-object v13

    .line 270
    move-object/from16 v16, v13

    .line 272
    check-cast v16, Landroidx/compose/ui/layout/t2;

    .line 274
    move-object/from16 v24, v5

    .line 276
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 279
    move-result v5

    .line 280
    if-ge v7, v5, :cond_7

    .line 282
    move v7, v5

    .line 283
    move-object v9, v13

    .line 284
    :cond_7
    if-eq v6, v8, :cond_8

    .line 286
    add-int/lit8 v6, v6, 0x1

    .line 288
    move-object/from16 v5, v24

    .line 290
    goto :goto_5

    .line 291
    :cond_8
    move-object v7, v9

    .line 292
    goto :goto_6

    .line 293
    :cond_9
    move-object/from16 v24, v5

    .line 295
    :goto_6
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 297
    if-eqz v7, :cond_a

    .line 299
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 302
    move-result v5

    .line 303
    move v6, v5

    .line 304
    goto :goto_7

    .line 305
    :cond_a
    const/4 v6, 0x0

    .line 306
    :goto_7
    sget-object v5, Landroidx/compose/material/ai;->Fab:Landroidx/compose/material/ai;

    .line 308
    move-object/from16 v7, p2

    .line 310
    invoke-interface {v4, v5, v7}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 313
    move-result-object v5

    .line 314
    new-instance v13, Ljava/util/ArrayList;

    .line 316
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 319
    move-result v7

    .line 320
    invoke-direct {v13, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 323
    move-object v7, v5

    .line 324
    check-cast v7, Ljava/util/Collection;

    .line 326
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 329
    move-result v7

    .line 330
    const/4 v8, 0x0

    .line 331
    :goto_8
    if-ge v8, v7, :cond_b

    .line 333
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 336
    move-result-object v9

    .line 337
    move-object/from16 v16, v9

    .line 339
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 341
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 344
    move-result-object v9

    .line 345
    invoke-interface {v2, v4, v9}, Landroidx/compose/foundation/layout/qa;->d(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 348
    move-result v9

    .line 349
    move-object/from16 p1, v5

    .line 351
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 354
    move-result-object v5

    .line 355
    invoke-interface {v2, v4, v5}, Landroidx/compose/foundation/layout/qa;->b(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I

    .line 358
    move-result v5

    .line 359
    move/from16 p2, v5

    .line 361
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 364
    move-result v5

    .line 365
    neg-int v9, v9

    .line 366
    sub-int v9, v9, p2

    .line 368
    neg-int v5, v5

    .line 369
    invoke-static {v10, v11, v9, v5}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 372
    move-result-wide v17

    .line 373
    const/16 v21, 0x1

    .line 375
    move/from16 v20, v8

    .line 377
    move-object/from16 v19, v13

    .line 379
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 382
    move-result v8

    .line 383
    move-object/from16 v5, p1

    .line 385
    goto :goto_8

    .line 386
    :cond_b
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 389
    move-result v5

    .line 390
    if-nez v5, :cond_1b

    .line 392
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 395
    move-result v5

    .line 396
    if-eqz v5, :cond_c

    .line 398
    move/from16 p1, v6

    .line 400
    const/4 v7, 0x0

    .line 401
    goto :goto_a

    .line 402
    :cond_c
    const/4 v5, 0x0

    .line 403
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 406
    move-result-object v7

    .line 407
    move-object v5, v7

    .line 408
    check-cast v5, Landroidx/compose/ui/layout/t2;

    .line 410
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 413
    move-result v5

    .line 414
    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 417
    move-result v8

    .line 418
    const/4 v9, 0x1

    .line 419
    if-gt v9, v8, :cond_f

    .line 421
    move-object v9, v7

    .line 422
    move v7, v5

    .line 423
    const/4 v5, 0x1

    .line 424
    :goto_9
    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 427
    move-result-object v16

    .line 428
    move-object/from16 v17, v16

    .line 430
    check-cast v17, Landroidx/compose/ui/layout/t2;

    .line 432
    move/from16 p1, v6

    .line 434
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 437
    move-result v6

    .line 438
    if-ge v7, v6, :cond_d

    .line 440
    move v7, v6

    .line 441
    move-object/from16 v9, v16

    .line 443
    :cond_d
    if-eq v5, v8, :cond_e

    .line 445
    add-int/lit8 v5, v5, 0x1

    .line 447
    move/from16 v6, p1

    .line 449
    goto :goto_9

    .line 450
    :cond_e
    move-object v7, v9

    .line 451
    goto :goto_a

    .line 452
    :cond_f
    move/from16 p1, v6

    .line 454
    :goto_a
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 456
    if-eqz v7, :cond_10

    .line 458
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 461
    move-result v5

    .line 462
    goto :goto_b

    .line 463
    :cond_10
    const/4 v5, 0x0

    .line 464
    :goto_b
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 467
    move-result v6

    .line 468
    if-eqz v6, :cond_11

    .line 470
    const/4 v7, 0x0

    .line 471
    goto :goto_e

    .line 472
    :cond_11
    const/4 v6, 0x0

    .line 473
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 476
    move-result-object v7

    .line 477
    move-object v6, v7

    .line 478
    check-cast v6, Landroidx/compose/ui/layout/t2;

    .line 480
    invoke-virtual {v6}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 483
    move-result v6

    .line 484
    invoke-static {v13}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 487
    move-result v8

    .line 488
    const/4 v9, 0x1

    .line 489
    if-gt v9, v8, :cond_14

    .line 491
    move-object v9, v7

    .line 492
    move v7, v6

    .line 493
    const/4 v6, 0x1

    .line 494
    :goto_c
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 497
    move-result-object v16

    .line 498
    move-object/from16 v17, v16

    .line 500
    check-cast v17, Landroidx/compose/ui/layout/t2;

    .line 502
    move-object/from16 p2, v9

    .line 504
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 507
    move-result v9

    .line 508
    if-ge v7, v9, :cond_12

    .line 510
    move v7, v9

    .line 511
    move-object/from16 v9, v16

    .line 513
    goto :goto_d

    .line 514
    :cond_12
    move-object/from16 v9, p2

    .line 516
    :goto_d
    if-eq v6, v8, :cond_13

    .line 518
    add-int/lit8 v6, v6, 0x1

    .line 520
    goto :goto_c

    .line 521
    :cond_13
    move-object v7, v9

    .line 522
    :cond_14
    :goto_e
    check-cast v7, Landroidx/compose/ui/layout/t2;

    .line 524
    if-eqz v7, :cond_15

    .line 526
    invoke-virtual {v7}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 529
    move-result v6

    .line 530
    goto :goto_f

    .line 531
    :cond_15
    const/4 v6, 0x0

    .line 532
    :goto_f
    if-eqz v5, :cond_1a

    .line 534
    if-eqz v6, :cond_1a

    .line 536
    sget-object v7, Landroidx/compose/material/eb;->b:Landroidx/compose/material/eb$a;

    .line 538
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 541
    invoke-static {}, Landroidx/compose/material/eb;->c()I

    .line 544
    move-result v7

    .line 545
    if-ne v0, v7, :cond_17

    .line 547
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 550
    move-result-object v0

    .line 551
    sget-object v7, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 553
    if-ne v0, v7, :cond_16

    .line 555
    sget v0, Landroidx/compose/material/zh;->b:F

    .line 557
    invoke-interface {v4, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 560
    move-result v0

    .line 561
    goto :goto_11

    .line 562
    :cond_16
    sget v0, Landroidx/compose/material/zh;->b:F

    .line 564
    invoke-interface {v4, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 567
    move-result v0

    .line 568
    :goto_10
    sub-int v0, v23, v0

    .line 570
    sub-int/2addr v0, v5

    .line 571
    goto :goto_11

    .line 572
    :cond_17
    invoke-static {}, Landroidx/compose/material/eb;->b()I

    .line 575
    move-result v7

    .line 576
    if-ne v0, v7, :cond_19

    .line 578
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 581
    move-result-object v0

    .line 582
    sget-object v7, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 584
    if-ne v0, v7, :cond_18

    .line 586
    sget v0, Landroidx/compose/material/zh;->b:F

    .line 588
    invoke-interface {v4, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 591
    move-result v0

    .line 592
    goto :goto_10

    .line 593
    :cond_18
    sget v0, Landroidx/compose/material/zh;->b:F

    .line 595
    invoke-interface {v4, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 598
    move-result v0

    .line 599
    goto :goto_11

    .line 600
    :cond_19
    sub-int v0, v23, v5

    .line 602
    div-int/lit8 v0, v0, 0x2

    .line 604
    :goto_11
    new-instance v7, Landroidx/compose/material/db;

    .line 606
    invoke-direct {v7, v1, v0, v5, v6}, Landroidx/compose/material/db;-><init>(ZIII)V

    .line 609
    goto :goto_13

    .line 610
    :cond_1a
    :goto_12
    const/4 v7, 0x0

    .line 611
    goto :goto_13

    .line 612
    :cond_1b
    move/from16 p1, v6

    .line 614
    goto :goto_12

    .line 615
    :goto_13
    sget-object v0, Landroidx/compose/material/ai;->BottomBar:Landroidx/compose/material/ai;

    .line 617
    new-instance v5, Landroidx/compose/material/nh;

    .line 619
    move-object/from16 v6, p7

    .line 621
    invoke-direct {v5, v7, v6}, Landroidx/compose/material/nh;-><init>(Landroidx/compose/material/db;Lkotlin/jvm/functions/Function2;)V

    .line 624
    new-instance v6, Landroidx/compose/runtime/internal/z;

    .line 626
    const v8, -0x1df5ddbb

    .line 629
    const/4 v9, 0x1

    .line 630
    invoke-direct {v6, v8, v9, v5}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 633
    invoke-interface {v4, v0, v6}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 636
    move-result-object v0

    .line 637
    new-instance v5, Ljava/util/ArrayList;

    .line 639
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 642
    move-result v6

    .line 643
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 646
    move-object v6, v0

    .line 647
    check-cast v6, Ljava/util/Collection;

    .line 649
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 652
    move-result v6

    .line 653
    const/4 v8, 0x0

    .line 654
    :goto_14
    if-ge v8, v6, :cond_1c

    .line 656
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 659
    move-result-object v9

    .line 660
    move-object/from16 v16, v9

    .line 662
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 664
    const/16 v21, 0x1

    .line 666
    move-object/from16 v19, v5

    .line 668
    move/from16 v20, v8

    .line 670
    move-wide/from16 v17, v10

    .line 672
    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 675
    move-result v8

    .line 676
    move-object v10, v12

    .line 677
    move-wide/from16 v10, v17

    .line 679
    goto :goto_14

    .line 680
    :cond_1c
    move-wide/from16 v17, v10

    .line 682
    move-object v10, v12

    .line 683
    move-object v12, v5

    .line 684
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 687
    move-result v0

    .line 688
    if-eqz v0, :cond_1d

    .line 690
    const/4 v0, 0x0

    .line 691
    goto :goto_16

    .line 692
    :cond_1d
    const/4 v6, 0x0

    .line 693
    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 696
    move-result-object v0

    .line 697
    move-object v5, v0

    .line 698
    check-cast v5, Landroidx/compose/ui/layout/t2;

    .line 700
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 703
    move-result v5

    .line 704
    invoke-static {v12}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 707
    move-result v6

    .line 708
    const/4 v9, 0x1

    .line 709
    if-gt v9, v6, :cond_1f

    .line 711
    const/4 v9, 0x1

    .line 712
    :goto_15
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 715
    move-result-object v8

    .line 716
    move-object v11, v8

    .line 717
    check-cast v11, Landroidx/compose/ui/layout/t2;

    .line 719
    invoke-virtual {v11}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 722
    move-result v11

    .line 723
    if-ge v5, v11, :cond_1e

    .line 725
    move-object v0, v8

    .line 726
    move v5, v11

    .line 727
    :cond_1e
    if-eq v9, v6, :cond_1f

    .line 729
    add-int/lit8 v9, v9, 0x1

    .line 731
    goto :goto_15

    .line 732
    :cond_1f
    :goto_16
    check-cast v0, Landroidx/compose/ui/layout/t2;

    .line 734
    if-eqz v0, :cond_20

    .line 736
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 739
    move-result v0

    .line 740
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 743
    move-result-object v0

    .line 744
    goto :goto_17

    .line 745
    :cond_20
    const/4 v0, 0x0

    .line 746
    :goto_17
    if-eqz v7, :cond_23

    .line 748
    if-nez v0, :cond_21

    .line 750
    invoke-virtual {v7}, Landroidx/compose/material/db;->a()I

    .line 753
    move-result v1

    .line 754
    sget v5, Landroidx/compose/material/zh;->b:F

    .line 756
    invoke-interface {v4, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 759
    move-result v5

    .line 760
    add-int/2addr v5, v1

    .line 761
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 764
    move-result v1

    .line 765
    :goto_18
    add-int/2addr v1, v5

    .line 766
    goto :goto_19

    .line 767
    :cond_21
    if-eqz v1, :cond_22

    .line 769
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 772
    move-result v1

    .line 773
    invoke-virtual {v7}, Landroidx/compose/material/db;->a()I

    .line 776
    move-result v5

    .line 777
    div-int/lit8 v5, v5, 0x2

    .line 779
    add-int/2addr v1, v5

    .line 780
    goto :goto_19

    .line 781
    :cond_22
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 784
    move-result v1

    .line 785
    invoke-virtual {v7}, Landroidx/compose/material/db;->a()I

    .line 788
    move-result v5

    .line 789
    add-int/2addr v5, v1

    .line 790
    sget v1, Landroidx/compose/material/zh;->b:F

    .line 792
    invoke-interface {v4, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 795
    move-result v1

    .line 796
    goto :goto_18

    .line 797
    :goto_19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 800
    move-result-object v9

    .line 801
    move-object/from16 v19, v9

    .line 803
    goto :goto_1a

    .line 804
    :cond_23
    const/16 v19, 0x0

    .line 806
    :goto_1a
    if-eqz p1, :cond_26

    .line 808
    if-eqz v19, :cond_24

    .line 810
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Integer;->intValue()I

    .line 813
    move-result v1

    .line 814
    goto :goto_1b

    .line 815
    :cond_24
    if-eqz v0, :cond_25

    .line 817
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 820
    move-result v1

    .line 821
    goto :goto_1b

    .line 822
    :cond_25
    invoke-interface {v2, v4}, Landroidx/compose/foundation/layout/qa;->c(Landroidx/compose/ui/unit/e;)I

    .line 825
    move-result v1

    .line 826
    :goto_1b
    add-int v6, p1, v1

    .line 828
    move/from16 v16, v6

    .line 830
    goto :goto_1c

    .line 831
    :cond_26
    const/16 v16, 0x0

    .line 833
    :goto_1c
    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/ya;->i(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/layout/g8;

    .line 836
    move-result-object v1

    .line 837
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 840
    move-result v2

    .line 841
    if-eqz v2, :cond_27

    .line 843
    invoke-interface {v1}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 846
    move-result v2

    .line 847
    const/4 v6, 0x0

    .line 848
    goto :goto_1d

    .line 849
    :cond_27
    const/4 v6, 0x0

    .line 850
    int-to-float v2, v6

    .line 851
    :goto_1d
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 854
    move-result v5

    .line 855
    if-nez v5, :cond_29

    .line 857
    if-nez v0, :cond_28

    .line 859
    goto :goto_1e

    .line 860
    :cond_28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 863
    move-result v5

    .line 864
    invoke-interface {v4, v5}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 867
    move-result v5

    .line 868
    goto :goto_1f

    .line 869
    :cond_29
    :goto_1e
    invoke-interface {v1}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 872
    move-result v5

    .line 873
    :goto_1f
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 876
    move-result-object v8

    .line 877
    invoke-static {v1, v8}, Landroidx/compose/foundation/layout/d8;->o(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 880
    move-result v8

    .line 881
    invoke-interface {v4}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 884
    move-result-object v9

    .line 885
    invoke-static {v1, v9}, Landroidx/compose/foundation/layout/d8;->n(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 888
    move-result v1

    .line 889
    invoke-static {v8, v2, v1, v5}, Landroidx/compose/foundation/layout/d8;->i(FFFF)Landroidx/compose/foundation/layout/g8;

    .line 892
    move-result-object v1

    .line 893
    invoke-virtual {v3, v1}, Landroidx/compose/material/zh$a;->f(Landroidx/compose/foundation/layout/g8;)V

    .line 896
    sub-int v1, v15, v14

    .line 898
    sget-object v2, Landroidx/compose/material/ai;->MainContent:Landroidx/compose/material/ai;

    .line 900
    new-instance v5, Landroidx/compose/material/oh;

    .line 902
    move-object/from16 v8, p8

    .line 904
    invoke-direct {v5, v8, v3}, Landroidx/compose/material/oh;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/zh$a;)V

    .line 907
    new-instance v3, Landroidx/compose/runtime/internal/z;

    .line 909
    const v8, -0x223ea6ea

    .line 912
    const/4 v9, 0x1

    .line 913
    invoke-direct {v3, v8, v9, v5}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 916
    invoke-interface {v4, v2, v3}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 919
    move-result-object v2

    .line 920
    new-instance v9, Ljava/util/ArrayList;

    .line 922
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 925
    move-result v3

    .line 926
    invoke-direct {v9, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 929
    move-object v3, v2

    .line 930
    check-cast v3, Ljava/util/Collection;

    .line 932
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 935
    move-result v3

    .line 936
    move v8, v6

    .line 937
    :goto_20
    if-ge v8, v3, :cond_2a

    .line 939
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 942
    move-result-object v5

    .line 943
    check-cast v5, Landroidx/compose/ui/layout/e1;

    .line 945
    const/4 v6, 0x0

    .line 946
    const/4 v11, 0x0

    .line 947
    const/16 v20, 0x0

    .line 949
    const/16 v21, 0x7

    .line 951
    const/16 v22, 0x0

    .line 953
    move/from16 p5, v1

    .line 955
    move/from16 p3, v6

    .line 957
    move/from16 p4, v11

    .line 959
    move-wide/from16 p0, v17

    .line 961
    move/from16 p2, v20

    .line 963
    move/from16 p6, v21

    .line 965
    move-object/from16 p7, v22

    .line 967
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 970
    move-result-wide v17

    .line 971
    move-wide/from16 v20, p0

    .line 973
    const/4 v6, 0x1

    .line 974
    move-object/from16 p0, v5

    .line 976
    move/from16 p5, v6

    .line 978
    move/from16 p4, v8

    .line 980
    move-object/from16 p3, v9

    .line 982
    move-wide/from16 p1, v17

    .line 984
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 987
    move-result v8

    .line 988
    move-wide/from16 v17, v20

    .line 990
    goto :goto_20

    .line 991
    :cond_2a
    new-instance v8, Landroidx/compose/material/ph;

    .line 993
    move-object/from16 v17, v0

    .line 995
    move-object/from16 v18, v7

    .line 997
    move-object/from16 v11, v24

    .line 999
    invoke-direct/range {v8 .. v19}, Landroidx/compose/material/ph;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIILjava/lang/Integer;Landroidx/compose/material/db;Ljava/lang/Integer;)V

    .line 1002
    const/4 v0, 0x0

    .line 1003
    const/4 v1, 0x0

    .line 1004
    const/4 v2, 0x4

    .line 1005
    move-object/from16 p6, v0

    .line 1007
    move-object/from16 p3, v1

    .line 1009
    move/from16 p5, v2

    .line 1011
    move-object/from16 p0, v4

    .line 1013
    move-object/from16 p4, v8

    .line 1015
    move/from16 p2, v15

    .line 1017
    move/from16 p1, v23

    .line 1019
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 1022
    move-result-object v0

    .line 1023
    return-object v0
.end method

.method private static final s(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/zh$a;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x61f9
        key = -0x223ea6ea
        startOffset = 0x61de
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 11
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:535)"

    .line 26
    const v2, -0x223ea6ea

    .line 29
    invoke-static {v2, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    const/4 p3, 0x6

    .line 33
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p3

    .line 37
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 53
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    return-object p0
.end method

.method private static final t(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIILjava/lang/Integer;Landroidx/compose/material/db;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    move-object v5, v0

    .line 12
    check-cast v5, Ljava/util/Collection;

    .line 14
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 17
    move-result v5

    .line 18
    const/4 v6, 0x0

    .line 19
    move v7, v6

    .line 20
    :goto_0
    if-ge v7, v5, :cond_0

    .line 22
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v8

    .line 26
    move-object v10, v8

    .line 27
    check-cast v10, Landroidx/compose/ui/layout/t2;

    .line 29
    const/4 v14, 0x4

    .line 30
    const/4 v15, 0x0

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v13, 0x0

    .line 33
    move/from16 v12, p5

    .line 35
    move-object/from16 v9, p11

    .line 37
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 40
    add-int/lit8 v7, v7, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v1

    .line 44
    check-cast v0, Ljava/util/Collection;

    .line 46
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 49
    move-result v0

    .line 50
    move v5, v6

    .line 51
    :goto_1
    if-ge v5, v0, :cond_1

    .line 53
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v7

    .line 57
    move-object v9, v7

    .line 58
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 60
    const/4 v13, 0x4

    .line 61
    const/4 v14, 0x0

    .line 62
    const/4 v10, 0x0

    .line 63
    const/4 v11, 0x0

    .line 64
    const/4 v12, 0x0

    .line 65
    move-object/from16 v8, p11

    .line 67
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 70
    add-int/lit8 v5, v5, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v0, v2

    .line 74
    check-cast v0, Ljava/util/Collection;

    .line 76
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 79
    move-result v0

    .line 80
    move v1, v6

    .line 81
    :goto_2
    if-ge v1, v0, :cond_2

    .line 83
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    move-result-object v5

    .line 87
    move-object v9, v5

    .line 88
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 90
    sub-int v11, p6, p7

    .line 92
    const/4 v13, 0x4

    .line 93
    const/4 v14, 0x0

    .line 94
    const/4 v10, 0x0

    .line 95
    const/4 v12, 0x0

    .line 96
    move-object/from16 v8, p11

    .line 98
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 101
    add-int/lit8 v1, v1, 0x1

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    move-object v0, v3

    .line 105
    check-cast v0, Ljava/util/Collection;

    .line 107
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 110
    move-result v0

    .line 111
    move v1, v6

    .line 112
    :goto_3
    if-ge v1, v0, :cond_4

    .line 114
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    move-result-object v2

    .line 118
    move-object v9, v2

    .line 119
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 121
    if-eqz p8, :cond_3

    .line 123
    invoke-virtual/range {p8 .. p8}, Ljava/lang/Integer;->intValue()I

    .line 126
    move-result v2

    .line 127
    goto :goto_4

    .line 128
    :cond_3
    move v2, v6

    .line 129
    :goto_4
    sub-int v11, p6, v2

    .line 131
    const/4 v13, 0x4

    .line 132
    const/4 v14, 0x0

    .line 133
    const/4 v10, 0x0

    .line 134
    const/4 v12, 0x0

    .line 135
    move-object/from16 v8, p11

    .line 137
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 140
    add-int/lit8 v1, v1, 0x1

    .line 142
    goto :goto_3

    .line 143
    :cond_4
    move-object v0, v4

    .line 144
    check-cast v0, Ljava/util/Collection;

    .line 146
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 149
    move-result v0

    .line 150
    move v1, v6

    .line 151
    :goto_5
    if-ge v1, v0, :cond_7

    .line 153
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    move-result-object v2

    .line 157
    move-object v9, v2

    .line 158
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 160
    if-eqz p9, :cond_5

    .line 162
    invoke-virtual/range {p9 .. p9}, Landroidx/compose/material/db;->b()I

    .line 165
    move-result v2

    .line 166
    move v10, v2

    .line 167
    goto :goto_6

    .line 168
    :cond_5
    move v10, v6

    .line 169
    :goto_6
    if-eqz p10, :cond_6

    .line 171
    invoke-virtual/range {p10 .. p10}, Ljava/lang/Integer;->intValue()I

    .line 174
    move-result v2

    .line 175
    goto :goto_7

    .line 176
    :cond_6
    move v2, v6

    .line 177
    :goto_7
    sub-int v11, p6, v2

    .line 179
    const/4 v13, 0x4

    .line 180
    const/4 v14, 0x0

    .line 181
    const/4 v12, 0x0

    .line 182
    move-object/from16 v8, p11

    .line 184
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 187
    add-int/lit8 v1, v1, 0x1

    .line 189
    goto :goto_5

    .line 190
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    return-object v0
.end method

.method private static final u(Landroidx/compose/material/db;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5903
        key = -0x1df5ddbb
        startOffset = 0x583e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 11
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const-string v0, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:476)"

    .line 25
    const v1, -0x1df5ddbb

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p3, Landroidx/compose/material/zh;->a:Landroidx/compose/runtime/g6;

    .line 34
    invoke-virtual {p3, p0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 37
    move-result-object p0

    .line 38
    sget p3, Landroidx/compose/runtime/h6;->i:I

    .line 40
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_3

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 56
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object p0
.end method

.method private static final v(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move-object/from16 v8, p7

    .line 18
    move-object/from16 v9, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material/zh;->q(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final w(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 28

    .prologue
    .line 1
    or-int/lit8 v0, p23, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v25

    .line 7
    invoke-static/range {p24 .. p24}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v26

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move/from16 v12, p11

    .line 35
    move-wide/from16 v13, p12

    .line 37
    move-wide/from16 v15, p14

    .line 39
    move-wide/from16 v17, p16

    .line 41
    move-wide/from16 v19, p18

    .line 43
    move-wide/from16 v21, p20

    .line 45
    move-object/from16 v23, p22

    .line 47
    move/from16 v27, p25

    .line 49
    move-object/from16 v24, p26

    .line 51
    invoke-static/range {v1 .. v27}, Landroidx/compose/material/zh;->o(Landroidx/compose/ui/g0;Landroidx/compose/material/bi;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 54
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object v0
.end method

.method private static final x(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29cd
        key = -0x49b75a84
        startOffset = 0x25cd
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p14

    .line 3
    move-object/from16 v10, p15

    .line 5
    and-int/lit8 v2, p16, 0x6

    .line 7
    if-nez v2, :cond_1

    .line 9
    invoke-interface {v10, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    const/4 v2, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x2

    .line 18
    :goto_0
    or-int v2, p16, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move/from16 v2, p16

    .line 23
    :goto_1
    and-int/lit8 v3, v2, 0x13

    .line 25
    const/16 v4, 0x12

    .line 27
    const/4 v11, 0x1

    .line 28
    if-eq v3, v4, :cond_2

    .line 30
    move v3, v11

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/4 v3, 0x0

    .line 33
    :goto_2
    and-int/lit8 v4, v2, 0x1

    .line 35
    invoke-interface {v10, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_6

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_3

    .line 47
    const-string v3, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:201)"

    .line 49
    const v4, -0x49b75a84

    .line 52
    const/4 v5, -0x1

    .line 53
    invoke-static {v4, v2, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 56
    :cond_3
    invoke-interface {v10, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v2

    .line 60
    invoke-interface {v10, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 63
    move-result v3

    .line 64
    or-int/2addr v2, v3

    .line 65
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 68
    move-result-object v3

    .line 69
    if-nez v2, :cond_4

    .line 71
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 73
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 76
    move-result-object v2

    .line 77
    if-ne v3, v2, :cond_5

    .line 79
    :cond_4
    new-instance v3, Landroidx/compose/material/vh;

    .line 81
    invoke-direct {v3, p0, p1}, Landroidx/compose/material/vh;-><init>(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;)V

    .line 84
    invoke-interface {v10, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 87
    :cond_5
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 89
    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/nb;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 92
    move-result-object v12

    .line 93
    new-instance v0, Landroidx/compose/material/wh;

    .line 95
    move-object v6, p0

    .line 96
    move/from16 v1, p6

    .line 98
    move/from16 v2, p7

    .line 100
    move-object/from16 v3, p8

    .line 102
    move-object/from16 v4, p9

    .line 104
    move-object/from16 v5, p10

    .line 106
    move-object/from16 v7, p11

    .line 108
    move-object/from16 v8, p12

    .line 110
    move-object/from16 v9, p13

    .line 112
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/wh;-><init>(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;)V

    .line 115
    const/16 v1, 0x36

    .line 117
    const v2, -0x68f9b348

    .line 120
    invoke-static {v2, v11, v0, v10, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 123
    move-result-object v8

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v7, 0x0

    .line 126
    const/4 v1, 0x0

    .line 127
    const/high16 v10, 0x180000

    .line 129
    const/16 v11, 0x32

    .line 131
    move-wide v2, p2

    .line 132
    move-wide/from16 v4, p4

    .line 134
    move-object/from16 v9, p15

    .line 136
    move-object v0, v12

    .line 137
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 140
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_7

    .line 146
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    invoke-interface/range {p15 .. p15}, Landroidx/compose/runtime/h0;->E()V

    .line 153
    :cond_7
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    return-object v0
.end method

.method private static final y(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/ya;->j(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/material/ne;->f(Landroidx/compose/foundation/layout/qa;)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final z(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ne;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29c3
        key = -0x68f9b348
        startOffset = 0x27d3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p9

    .line 3
    move/from16 v0, p10

    .line 5
    and-int/lit8 v1, v0, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 11
    move v1, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 16
    invoke-interface {v8, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    const/4 v1, -0x1

    .line 29
    const-string v2, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:211)"

    .line 31
    const v4, -0x68f9b348

    .line 34
    invoke-static {v4, v0, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    new-instance v0, Landroidx/compose/material/xh;

    .line 39
    move-object/from16 v1, p7

    .line 41
    move-object/from16 v2, p8

    .line 43
    invoke-direct {v0, v1, v2}, Landroidx/compose/material/xh;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;)V

    .line 46
    const/16 v1, 0x36

    .line 48
    const v2, 0x20811187

    .line 51
    invoke-static {v2, v3, v0, v8, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 54
    move-result-object v4

    .line 55
    const/16 v9, 0x6000

    .line 57
    move v0, p0

    .line 58
    move v1, p1

    .line 59
    move-object v2, p2

    .line 60
    move-object v3, p3

    .line 61
    move-object v5, p4

    .line 62
    move-object v6, p5

    .line 63
    move-object/from16 v7, p6

    .line 65
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/zh;->q(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 68
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 71
    move-result p0

    .line 72
    if-eqz p0, :cond_3

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-interface/range {p9 .. p9}, Landroidx/compose/runtime/h0;->E()V

    .line 81
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    return-object p0
.end method
