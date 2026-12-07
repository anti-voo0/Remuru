.class public final Landroidx/compose/material/q3;
.super Ljava/lang/Object;
.source "BottomNavigation.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,445:1\n75#2:446\n70#3:447\n68#3,8:448\n77#3:486\n70#3:523\n67#3,9:524\n77#3:563\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:456\n86#4,3:471\n89#4,2:480\n93#4:485\n79#4:493\n77#4,8:494\n86#4,3:511\n89#4,2:520\n79#4,6:533\n86#4,3:548\n89#4,2:557\n93#4:562\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n79#4,6:617\n86#4,3:632\n89#4,2:641\n93#4:646\n347#5,9:462\n356#5,3:482\n347#5,9:502\n356#5:522\n347#5,9:539\n356#5,3:559\n347#5,9:580\n356#5,3:600\n357#5,2:605\n347#5,9:623\n356#5,3:643\n4206#6,6:474\n4206#6,6:514\n4206#6,6:551\n4206#6,6:592\n4206#6,6:635\n1047#7,6:487\n99#8:608\n97#8,8:609\n106#8:647\n85#9:648\n113#10:649\n113#10:650\n113#10:651\n113#10:652\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n*L\n207#1:446\n222#1:447\n222#1:448,8\n222#1:486\n314#1:523\n314#1:524,9\n314#1:563\n316#1:564\n316#1:565,9\n316#1:604\n222#1:456,6\n222#1:471,3\n222#1:480,2\n222#1:485\n313#1:493\n313#1:494,8\n313#1:511,3\n313#1:520,2\n314#1:533,6\n314#1:548,3\n314#1:557,2\n314#1:562\n316#1:574,6\n316#1:589,3\n316#1:598,2\n316#1:603\n313#1:607\n114#1:617,6\n114#1:632,3\n114#1:641,2\n114#1:646\n222#1:462,9\n222#1:482,3\n313#1:502,9\n313#1:522\n314#1:539,9\n314#1:559,3\n316#1:580,9\n316#1:600,3\n313#1:605,2\n114#1:623,9\n114#1:643,3\n222#1:474,6\n313#1:514,6\n314#1:551,6\n316#1:592,6\n114#1:635,6\n324#1:487,6\n114#1:608\n114#1:609,8\n114#1:647\n282#1:648\n433#1:649\n436#1:650\n442#1:651\n444#1:652\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u001a]\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aU\u0010\u0011\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0091\u0001\u0010\u001f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00132\u0015\u0008\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00132\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001aO\u0010\'\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132&\u0010\u000e\u001a\"\u0012\u0013\u0012\u00110#\u00a2\u0006\u000c\u0008$\u0012\u0008\u0008%\u0012\u0004\u0008\u0008(&\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000cH\u0003\u00a2\u0006\u0004\u0008\'\u0010(\u001aA\u0010*\u001a\u00020\u000b2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\u0002\u0008\u000c2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0001\u0010)\u001a\u00020#H\u0003\u00a2\u0006\u0004\u0008*\u0010+\u001a#\u00102\u001a\u000201*\u00020,2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00082\u00103\u001a5\u00105\u001a\u000201*\u00020,2\u0006\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0008\u0008\u0001\u0010)\u001a\u00020#H\u0002\u00a2\u0006\u0004\u00085\u00106\"\u001a\u0010:\u001a\u0008\u0012\u0004\u0012\u00020#078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109\"\u0014\u0010=\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\"\u0014\u0010?\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010<\"\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010<\"\u0014\u0010D\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010C\u00a8\u0006E\u00b2\u0006\u000c\u0010&\u001a\u00020#8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "contentColor",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/f9;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "m",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "l",
        "(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "",
        "selected",
        "Lkotlin/Function0;",
        "onClick",
        "icon",
        "enabled",
        "label",
        "alwaysShowLabel",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "selectedContentColor",
        "unselectedContentColor",
        "n",
        "(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;III)V",
        "activeColor",
        "inactiveColor",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "animationProgress",
        "t",
        "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V",
        "iconPositionAnimationProgress",
        "o",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/t2;",
        "iconPlaceable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "C",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;",
        "labelPlaceable",
        "E",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/animation/core/a4;",
        "a",
        "Landroidx/compose/animation/core/a4;",
        "BottomNavigationAnimationSpec",
        "b",
        "F",
        "BottomNavigationHeight",
        "c",
        "BottomNavigationItemHorizontalPadding",
        "d",
        "CombinedItemTextBaseline",
        "e",
        "Landroidx/compose/foundation/layout/qa;",
        "ZeroInsets",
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
        "SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,445:1\n75#2:446\n70#3:447\n68#3,8:448\n77#3:486\n70#3:523\n67#3,9:524\n77#3:563\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:456\n86#4,3:471\n89#4,2:480\n93#4:485\n79#4:493\n77#4,8:494\n86#4,3:511\n89#4,2:520\n79#4,6:533\n86#4,3:548\n89#4,2:557\n93#4:562\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n93#4:607\n79#4,6:617\n86#4,3:632\n89#4,2:641\n93#4:646\n347#5,9:462\n356#5,3:482\n347#5,9:502\n356#5:522\n347#5,9:539\n356#5,3:559\n347#5,9:580\n356#5,3:600\n357#5,2:605\n347#5,9:623\n356#5,3:643\n4206#6,6:474\n4206#6,6:514\n4206#6,6:551\n4206#6,6:592\n4206#6,6:635\n1047#7,6:487\n99#8:608\n97#8,8:609\n106#8:647\n85#9:648\n113#10:649\n113#10:650\n113#10:651\n113#10:652\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt\n*L\n207#1:446\n222#1:447\n222#1:448,8\n222#1:486\n314#1:523\n314#1:524,9\n314#1:563\n316#1:564\n316#1:565,9\n316#1:604\n222#1:456,6\n222#1:471,3\n222#1:480,2\n222#1:485\n313#1:493\n313#1:494,8\n313#1:511,3\n313#1:520,2\n314#1:533,6\n314#1:548,3\n314#1:557,2\n314#1:562\n316#1:574,6\n316#1:589,3\n316#1:598,2\n316#1:603\n313#1:607\n114#1:617,6\n114#1:632,3\n114#1:641,2\n114#1:646\n222#1:462,9\n222#1:482,3\n313#1:502,9\n313#1:522\n314#1:539,9\n314#1:559,3\n316#1:580,9\n316#1:600,3\n313#1:605,2\n114#1:623,9\n114#1:643,3\n222#1:474,6\n313#1:514,6\n314#1:551,6\n316#1:592,6\n114#1:635,6\n324#1:487,6\n114#1:608\n114#1:609,8\n114#1:647\n282#1:648\n433#1:649\n436#1:650\n442#1:651\n444#1:652\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/animation/core/a4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/a4<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/a4;

    .line 3
    invoke-static {}, Landroidx/compose/animation/core/v0;->d()Landroidx/compose/animation/core/l0;

    .line 6
    move-result-object v3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x0

    .line 9
    const/16 v1, 0x12c

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/a4;-><init>(IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    sput-object v0, Landroidx/compose/material/q3;->a:Landroidx/compose/animation/core/a4;

    .line 17
    const/16 v0, 0x38

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Landroidx/compose/material/q3;->b:F

    .line 22
    const/16 v0, 0xc

    .line 24
    int-to-float v0, v0

    .line 25
    sput v0, Landroidx/compose/material/q3;->c:F

    .line 27
    sput v0, Landroidx/compose/material/q3;->d:F

    .line 29
    const/4 v0, 0x0

    .line 30
    int-to-float v0, v0

    .line 31
    invoke-static {v0, v0, v0, v0}, Landroidx/compose/foundation/layout/ya;->d(FFFF)Landroidx/compose/foundation/layout/qa;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Landroidx/compose/material/q3;->e:Landroidx/compose/foundation/layout/qa;

    .line 37
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/q3;->C(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic B(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/q3;->E(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final C(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/q3;->b:F

    .line 3
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result v0

    .line 7
    invoke-static {p2, p3, v0}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 10
    move-result v3

    .line 11
    const/4 p2, 0x2

    .line 12
    invoke-static {p1, v3, p2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 15
    move-result p2

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 19
    move-result v2

    .line 20
    new-instance v5, Landroidx/compose/material/k3;

    .line 22
    invoke-direct {v5, p1, p2}, Landroidx/compose/material/k3;-><init>(Landroidx/compose/ui/layout/t2;I)V

    .line 25
    const/4 v6, 0x4

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v1, p0

    .line 29
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private static final D(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    move-object v1, p0

    .line 6
    move v3, p1

    .line 7
    move-object v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final E(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;
    .locals 12
    .param p5    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 8
    move-result v1

    .line 9
    sget v2, Landroidx/compose/material/q3;->d:F

    .line 11
    invoke-interface {p0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v2

    .line 15
    sub-int/2addr v2, v1

    .line 16
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 23
    move-result v4

    .line 24
    add-int/2addr v4, v1

    .line 25
    add-int/2addr v4, v2

    .line 26
    sget v1, Landroidx/compose/material/q3;->b:F

    .line 28
    invoke-interface {p0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 31
    move-result v1

    .line 32
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 35
    move-result v1

    .line 36
    move-wide v5, p3

    .line 37
    invoke-static {v5, v6, v1}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 40
    move-result v10

    .line 41
    sub-int v1, v10, v4

    .line 43
    const/4 v4, 0x2

    .line 44
    div-int/2addr v1, v4

    .line 45
    if-gez v1, :cond_0

    .line 47
    const/4 v1, 0x0

    .line 48
    :cond_0
    move v9, v1

    .line 49
    invoke-static {p2, v10, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 52
    move-result v1

    .line 53
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 56
    move-result v5

    .line 57
    add-int/2addr v5, v9

    .line 58
    add-int/2addr v5, v2

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 62
    move-result v2

    .line 63
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 66
    move-result v6

    .line 67
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 70
    move-result v11

    .line 71
    invoke-static {p1, v11, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 74
    move-result v2

    .line 75
    invoke-static {p2, v11, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 78
    move-result v8

    .line 79
    sub-int/2addr v1, v9

    .line 80
    int-to-float v1, v1

    .line 81
    const/4 v4, 0x1

    .line 82
    int-to-float v4, v4

    .line 83
    sub-float v4, v4, p5

    .line 85
    mul-float/2addr v4, v1

    .line 86
    invoke-static {v4}, Lkotlin/math/MathKt;->L0(F)I

    .line 89
    move-result v6

    .line 90
    new-instance v1, Landroidx/compose/material/j3;

    .line 92
    move-object v3, p1

    .line 93
    move-object v7, p2

    .line 94
    move v4, v2

    .line 95
    move/from16 v2, p5

    .line 97
    invoke-direct/range {v1 .. v9}, Landroidx/compose/material/j3;-><init>(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;II)V

    .line 100
    const/4 v5, 0x4

    .line 101
    const/4 v6, 0x0

    .line 102
    const/4 v3, 0x0

    .line 103
    move-object v0, p0

    .line 104
    move-object v4, v1

    .line 105
    move v2, v10

    .line 106
    move v1, v11

    .line 107
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 110
    move-result-object v0

    .line 111
    return-object v0
.end method

.method private static final F(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float p0, p0, v0

    .line 4
    if-nez p0, :cond_0

    .line 6
    move-object p0, p8

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int v3, p3, p4

    .line 10
    const/4 v5, 0x4

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v1, p1

    .line 14
    move v2, p2

    .line 15
    move-object v0, p8

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 19
    move-object p0, v0

    .line 20
    :goto_0
    add-int p3, p7, p4

    .line 22
    move-object p1, p5

    .line 23
    const/4 p5, 0x4

    .line 24
    move p2, p6

    .line 25
    const/4 p6, 0x0

    .line 26
    const/4 p4, 0x0

    .line 27
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/q3;->x(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/q3;->r(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material/q3;->z(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p17}, Landroidx/compose/material/q3;->s(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(JJZLkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/q3;->w(JJZLkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/q3;->p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/q3;->D(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/q3;->v(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/q3;->F(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/q3;->q(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/q3;->y(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final l(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1b71
        key = 0x2eb5f209
        startOffset = 0x19f1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    move/from16 v8, p8

    .line 3
    const v0, 0x2eb5f209

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v8, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v8, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v8

    .line 42
    :goto_1
    and-int/lit8 v5, v8, 0x30

    .line 44
    if-nez v5, :cond_5

    .line 46
    and-int/lit8 v5, p9, 0x2

    .line 48
    if-nez v5, :cond_3

    .line 50
    move-wide/from16 v5, p1

    .line 52
    invoke-interface {v1, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_4

    .line 58
    const/16 v7, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-wide/from16 v5, p1

    .line 63
    :cond_4
    const/16 v7, 0x10

    .line 65
    :goto_2
    or-int/2addr v4, v7

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-wide/from16 v5, p1

    .line 69
    :goto_3
    and-int/lit16 v7, v8, 0x180

    .line 71
    if-nez v7, :cond_7

    .line 73
    and-int/lit8 v7, p9, 0x4

    .line 75
    move-wide/from16 v9, p3

    .line 77
    if-nez v7, :cond_6

    .line 79
    invoke-interface {v1, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_6

    .line 85
    const/16 v7, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v7, 0x80

    .line 90
    :goto_4
    or-int/2addr v4, v7

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move-wide/from16 v9, p3

    .line 94
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 96
    if-eqz v7, :cond_9

    .line 98
    or-int/lit16 v4, v4, 0xc00

    .line 100
    :cond_8
    move/from16 v11, p5

    .line 102
    goto :goto_7

    .line 103
    :cond_9
    and-int/lit16 v11, v8, 0xc00

    .line 105
    if-nez v11, :cond_8

    .line 107
    move/from16 v11, p5

    .line 109
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 112
    move-result v12

    .line 113
    if-eqz v12, :cond_a

    .line 115
    const/16 v12, 0x800

    .line 117
    goto :goto_6

    .line 118
    :cond_a
    const/16 v12, 0x400

    .line 120
    :goto_6
    or-int/2addr v4, v12

    .line 121
    :goto_7
    and-int/lit16 v12, v8, 0x6000

    .line 123
    if-nez v12, :cond_c

    .line 125
    move-object/from16 v12, p6

    .line 127
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 130
    move-result v13

    .line 131
    if-eqz v13, :cond_b

    .line 133
    const/16 v13, 0x4000

    .line 135
    goto :goto_8

    .line 136
    :cond_b
    const/16 v13, 0x2000

    .line 138
    :goto_8
    or-int/2addr v4, v13

    .line 139
    goto :goto_9

    .line 140
    :cond_c
    move-object/from16 v12, p6

    .line 142
    :goto_9
    and-int/lit16 v13, v4, 0x2493

    .line 144
    const/16 v14, 0x2492

    .line 146
    if-eq v13, v14, :cond_d

    .line 148
    const/4 v13, 0x1

    .line 149
    goto :goto_a

    .line 150
    :cond_d
    const/4 v13, 0x0

    .line 151
    :goto_a
    and-int/lit8 v14, v4, 0x1

    .line 153
    invoke-interface {v1, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 156
    move-result v13

    .line 157
    if-eqz v13, :cond_18

    .line 159
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 162
    and-int/lit8 v13, v8, 0x1

    .line 164
    const/4 v14, 0x6

    .line 165
    if-eqz v13, :cond_11

    .line 167
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 170
    move-result v13

    .line 171
    if-eqz v13, :cond_e

    .line 173
    goto :goto_b

    .line 174
    :cond_e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 177
    and-int/lit8 v2, p9, 0x2

    .line 179
    if-eqz v2, :cond_f

    .line 181
    and-int/lit8 v4, v4, -0x71

    .line 183
    :cond_f
    and-int/lit8 v2, p9, 0x4

    .line 185
    if-eqz v2, :cond_10

    .line 187
    and-int/lit16 v4, v4, -0x381

    .line 189
    :cond_10
    move v15, v11

    .line 190
    move v2, v14

    .line 191
    move-wide v11, v5

    .line 192
    move-wide v13, v9

    .line 193
    move-object v10, v3

    .line 194
    goto :goto_e

    .line 195
    :cond_11
    :goto_b
    if-eqz v2, :cond_12

    .line 197
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 199
    goto :goto_c

    .line 200
    :cond_12
    move-object v2, v3

    .line 201
    :goto_c
    and-int/lit8 v3, p9, 0x2

    .line 203
    if-eqz v3, :cond_13

    .line 205
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 207
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 210
    move-result-object v3

    .line 211
    invoke-static {v3}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 214
    move-result-wide v5

    .line 215
    and-int/lit8 v4, v4, -0x71

    .line 217
    :cond_13
    and-int/lit8 v3, p9, 0x4

    .line 219
    if-eqz v3, :cond_14

    .line 221
    shr-int/lit8 v3, v4, 0x3

    .line 223
    and-int/lit8 v3, v3, 0xe

    .line 225
    invoke-static {v5, v6, v1, v3}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 228
    move-result-wide v9

    .line 229
    and-int/lit16 v3, v4, -0x381

    .line 231
    move v4, v3

    .line 232
    :cond_14
    if-eqz v7, :cond_15

    .line 234
    sget-object v3, Landroidx/compose/material/c3;->a:Landroidx/compose/material/c3;

    .line 236
    invoke-virtual {v3}, Landroidx/compose/material/c3;->a()F

    .line 239
    move-result v3

    .line 240
    move-wide v11, v9

    .line 241
    move-object v10, v2

    .line 242
    move v2, v14

    .line 243
    move-wide v13, v11

    .line 244
    move v15, v3

    .line 245
    :goto_d
    move-wide v11, v5

    .line 246
    goto :goto_e

    .line 247
    :cond_15
    move-wide/from16 v20, v9

    .line 249
    move-object v10, v2

    .line 250
    move v2, v14

    .line 251
    move-wide/from16 v13, v20

    .line 253
    move v15, v11

    .line 254
    goto :goto_d

    .line 255
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 258
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_16

    .line 264
    const/4 v3, -0x1

    .line 265
    const-string v5, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:161)"

    .line 267
    invoke-static {v0, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 270
    :cond_16
    sget-object v9, Landroidx/compose/material/q3;->e:Landroidx/compose/foundation/layout/qa;

    .line 272
    shl-int/lit8 v0, v4, 0x3

    .line 274
    and-int/lit8 v3, v0, 0x70

    .line 276
    or-int/2addr v2, v3

    .line 277
    and-int/lit16 v3, v0, 0x380

    .line 279
    or-int/2addr v2, v3

    .line 280
    and-int/lit16 v3, v0, 0x1c00

    .line 282
    or-int/2addr v2, v3

    .line 283
    const v3, 0xe000

    .line 286
    and-int/2addr v3, v0

    .line 287
    or-int/2addr v2, v3

    .line 288
    const/high16 v3, 0x70000

    .line 290
    and-int/2addr v0, v3

    .line 291
    or-int v18, v2, v0

    .line 293
    const/16 v19, 0x0

    .line 295
    move-object/from16 v16, p6

    .line 297
    move-object/from16 v17, v1

    .line 299
    invoke-static/range {v9 .. v19}, Landroidx/compose/material/q3;->m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 302
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 305
    move-result v0

    .line 306
    if-eqz v0, :cond_17

    .line 308
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 311
    :cond_17
    move-object v1, v10

    .line 312
    move-wide v2, v11

    .line 313
    move-wide v4, v13

    .line 314
    move v6, v15

    .line 315
    goto :goto_f

    .line 316
    :cond_18
    move-object/from16 v17, v1

    .line 318
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 321
    move-object v1, v3

    .line 322
    move-wide v2, v5

    .line 323
    move-wide v4, v9

    .line 324
    move v6, v11

    .line 325
    :goto_f
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 328
    move-result-object v10

    .line 329
    if-eqz v10, :cond_19

    .line 331
    new-instance v0, Landroidx/compose/material/i3;

    .line 333
    move-object/from16 v7, p6

    .line 335
    move/from16 v9, p9

    .line 337
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/i3;-><init>(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;II)V

    .line 340
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 342
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 345
    :cond_19
    return-void
.end method

.method public static final m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p0    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x147b
        key = -0x25f0dca7
        startOffset = 0x1169
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v8, p7

    .line 5
    move/from16 v9, p9

    .line 7
    const v0, -0x25f0dca7

    .line 10
    move-object/from16 v2, p8

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v9, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v9

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v9

    .line 32
    :goto_1
    and-int/lit8 v4, p10, 0x2

    .line 34
    if-eqz v4, :cond_3

    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 38
    :cond_2
    move-object/from16 v5, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v5, v9, 0x30

    .line 43
    if-nez v5, :cond_2

    .line 45
    move-object/from16 v5, p1

    .line 47
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 53
    const/16 v6, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 58
    :goto_2
    or-int/2addr v3, v6

    .line 59
    :goto_3
    and-int/lit16 v6, v9, 0x180

    .line 61
    if-nez v6, :cond_7

    .line 63
    and-int/lit8 v6, p10, 0x4

    .line 65
    if-nez v6, :cond_5

    .line 67
    move-wide/from16 v6, p2

    .line 69
    invoke-interface {v2, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 72
    move-result v10

    .line 73
    if-eqz v10, :cond_6

    .line 75
    const/16 v10, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-wide/from16 v6, p2

    .line 80
    :cond_6
    const/16 v10, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v10

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-wide/from16 v6, p2

    .line 86
    :goto_5
    and-int/lit16 v10, v9, 0xc00

    .line 88
    if-nez v10, :cond_a

    .line 90
    and-int/lit8 v10, p10, 0x8

    .line 92
    if-nez v10, :cond_8

    .line 94
    move-wide/from16 v10, p4

    .line 96
    invoke-interface {v2, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 99
    move-result v12

    .line 100
    if-eqz v12, :cond_9

    .line 102
    const/16 v12, 0x800

    .line 104
    goto :goto_6

    .line 105
    :cond_8
    move-wide/from16 v10, p4

    .line 107
    :cond_9
    const/16 v12, 0x400

    .line 109
    :goto_6
    or-int/2addr v3, v12

    .line 110
    goto :goto_7

    .line 111
    :cond_a
    move-wide/from16 v10, p4

    .line 113
    :goto_7
    and-int/lit8 v12, p10, 0x10

    .line 115
    if-eqz v12, :cond_c

    .line 117
    or-int/lit16 v3, v3, 0x6000

    .line 119
    :cond_b
    move/from16 v13, p6

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v13, v9, 0x6000

    .line 124
    if-nez v13, :cond_b

    .line 126
    move/from16 v13, p6

    .line 128
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 131
    move-result v14

    .line 132
    if-eqz v14, :cond_d

    .line 134
    const/16 v14, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v14, 0x2000

    .line 139
    :goto_8
    or-int/2addr v3, v14

    .line 140
    :goto_9
    const/high16 v14, 0x30000

    .line 142
    and-int/2addr v14, v9

    .line 143
    if-nez v14, :cond_f

    .line 145
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 148
    move-result v14

    .line 149
    if-eqz v14, :cond_e

    .line 151
    const/high16 v14, 0x20000

    .line 153
    goto :goto_a

    .line 154
    :cond_e
    const/high16 v14, 0x10000

    .line 156
    :goto_a
    or-int/2addr v3, v14

    .line 157
    :cond_f
    const v14, 0x12493

    .line 160
    and-int/2addr v14, v3

    .line 161
    const v15, 0x12492

    .line 164
    const/4 v0, 0x1

    .line 165
    if-eq v14, v15, :cond_10

    .line 167
    move v14, v0

    .line 168
    goto :goto_b

    .line 169
    :cond_10
    const/4 v14, 0x0

    .line 170
    :goto_b
    and-int/lit8 v15, v3, 0x1

    .line 172
    invoke-interface {v2, v14, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 175
    move-result v14

    .line 176
    if-eqz v14, :cond_1a

    .line 178
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 181
    and-int/lit8 v14, v9, 0x1

    .line 183
    if-eqz v14, :cond_14

    .line 185
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 188
    move-result v14

    .line 189
    if-eqz v14, :cond_11

    .line 191
    goto :goto_c

    .line 192
    :cond_11
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 195
    and-int/lit8 v4, p10, 0x4

    .line 197
    if-eqz v4, :cond_12

    .line 199
    and-int/lit16 v3, v3, -0x381

    .line 201
    :cond_12
    and-int/lit8 v4, p10, 0x8

    .line 203
    if-eqz v4, :cond_13

    .line 205
    and-int/lit16 v3, v3, -0x1c01

    .line 207
    :cond_13
    move-wide v14, v10

    .line 208
    move/from16 v17, v13

    .line 210
    move-object v10, v5

    .line 211
    move-wide v12, v6

    .line 212
    goto :goto_d

    .line 213
    :cond_14
    :goto_c
    if-eqz v4, :cond_15

    .line 215
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 217
    move-object v5, v4

    .line 218
    :cond_15
    and-int/lit8 v4, p10, 0x4

    .line 220
    if-eqz v4, :cond_16

    .line 222
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 224
    const/4 v6, 0x6

    .line 225
    invoke-virtual {v4, v2, v6}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 228
    move-result-object v4

    .line 229
    invoke-static {v4}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 232
    move-result-wide v6

    .line 233
    and-int/lit16 v3, v3, -0x381

    .line 235
    :cond_16
    and-int/lit8 v4, p10, 0x8

    .line 237
    if-eqz v4, :cond_17

    .line 239
    shr-int/lit8 v4, v3, 0x6

    .line 241
    and-int/lit8 v4, v4, 0xe

    .line 243
    invoke-static {v6, v7, v2, v4}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 246
    move-result-wide v10

    .line 247
    and-int/lit16 v3, v3, -0x1c01

    .line 249
    :cond_17
    if-eqz v12, :cond_13

    .line 251
    sget-object v4, Landroidx/compose/material/c3;->a:Landroidx/compose/material/c3;

    .line 253
    invoke-virtual {v4}, Landroidx/compose/material/c3;->a()F

    .line 256
    move-result v4

    .line 257
    move/from16 v17, v4

    .line 259
    move-wide v12, v6

    .line 260
    move-wide v14, v10

    .line 261
    move-object v10, v5

    .line 262
    :goto_d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 265
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 268
    move-result v4

    .line 269
    if-eqz v4, :cond_18

    .line 271
    const/4 v4, -0x1

    .line 272
    const-string v5, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:106)"

    .line 274
    const v6, -0x25f0dca7

    .line 277
    invoke-static {v6, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 280
    :cond_18
    new-instance v4, Landroidx/compose/material/d3;

    .line 282
    invoke-direct {v4, v1, v8}, Landroidx/compose/material/d3;-><init>(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;)V

    .line 285
    const/16 v5, 0x36

    .line 287
    const v6, 0x301f8b95

    .line 290
    invoke-static {v6, v0, v4, v2, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 293
    move-result-object v18

    .line 294
    shr-int/lit8 v0, v3, 0x3

    .line 296
    and-int/lit8 v0, v0, 0xe

    .line 298
    const/high16 v4, 0x180000

    .line 300
    or-int/2addr v0, v4

    .line 301
    and-int/lit16 v4, v3, 0x380

    .line 303
    or-int/2addr v0, v4

    .line 304
    and-int/lit16 v4, v3, 0x1c00

    .line 306
    or-int/2addr v0, v4

    .line 307
    const/high16 v4, 0x70000

    .line 309
    shl-int/lit8 v3, v3, 0x3

    .line 311
    and-int/2addr v3, v4

    .line 312
    or-int v20, v0, v3

    .line 314
    const/4 v11, 0x0

    .line 315
    const/16 v16, 0x0

    .line 317
    const/16 v21, 0x12

    .line 319
    move-object/from16 v19, v2

    .line 321
    invoke-static/range {v10 .. v21}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 324
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_19

    .line 330
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 333
    :cond_19
    move-object v2, v10

    .line 334
    move-wide v3, v12

    .line 335
    move-wide v5, v14

    .line 336
    move/from16 v7, v17

    .line 338
    goto :goto_e

    .line 339
    :cond_1a
    move-object/from16 v19, v2

    .line 341
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 344
    move-object v2, v5

    .line 345
    move-wide v3, v6

    .line 346
    move-wide v5, v10

    .line 347
    move v7, v13

    .line 348
    :goto_e
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 351
    move-result-object v11

    .line 352
    if-eqz v11, :cond_1b

    .line 354
    new-instance v0, Landroidx/compose/material/e3;

    .line 356
    move/from16 v10, p10

    .line 358
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material/e3;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;II)V

    .line 361
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 363
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 366
    :cond_1b
    return-void
.end method

.method public static final n(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;III)V
    .locals 24
    .param p0    # Landroidx/compose/foundation/layout/f9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2a1f
        key = -0x67fa6985
        startOffset = 0x22f9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/f9;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/foundation/interaction/j;",
            "JJ",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p3

    .line 3
    move/from16 v14, p14

    .line 5
    move/from16 v0, p16

    .line 7
    const v1, -0x67fa6985

    .line 10
    move-object/from16 v2, p13

    .line 12
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v14, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    move-object/from16 v3, p0

    .line 22
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v7

    .line 26
    if-eqz v7, :cond_0

    .line 28
    const/4 v7, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v7, 0x2

    .line 31
    :goto_0
    or-int/2addr v7, v14

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v3, p0

    .line 35
    move v7, v14

    .line 36
    :goto_1
    and-int/lit8 v8, v14, 0x30

    .line 38
    if-nez v8, :cond_3

    .line 40
    move/from16 v8, p1

    .line 42
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 45
    move-result v9

    .line 46
    if-eqz v9, :cond_2

    .line 48
    const/16 v9, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v9, 0x10

    .line 53
    :goto_2
    or-int/2addr v7, v9

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move/from16 v8, p1

    .line 57
    :goto_3
    and-int/lit16 v9, v14, 0x180

    .line 59
    if-nez v9, :cond_5

    .line 61
    move-object/from16 v9, p2

    .line 63
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_4

    .line 69
    const/16 v10, 0x100

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    const/16 v10, 0x80

    .line 74
    :goto_4
    or-int/2addr v7, v10

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    move-object/from16 v9, p2

    .line 78
    :goto_5
    and-int/lit16 v10, v14, 0xc00

    .line 80
    if-nez v10, :cond_7

    .line 82
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_6

    .line 88
    const/16 v10, 0x800

    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v10, 0x400

    .line 93
    :goto_6
    or-int/2addr v7, v10

    .line 94
    :cond_7
    and-int/lit8 v10, v0, 0x8

    .line 96
    if-eqz v10, :cond_9

    .line 98
    or-int/lit16 v7, v7, 0x6000

    .line 100
    :cond_8
    move-object/from16 v11, p4

    .line 102
    goto :goto_8

    .line 103
    :cond_9
    and-int/lit16 v11, v14, 0x6000

    .line 105
    if-nez v11, :cond_8

    .line 107
    move-object/from16 v11, p4

    .line 109
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 112
    move-result v12

    .line 113
    if-eqz v12, :cond_a

    .line 115
    const/16 v12, 0x4000

    .line 117
    goto :goto_7

    .line 118
    :cond_a
    const/16 v12, 0x2000

    .line 120
    :goto_7
    or-int/2addr v7, v12

    .line 121
    :goto_8
    and-int/lit8 v12, v0, 0x10

    .line 123
    const/high16 v13, 0x30000

    .line 125
    if-eqz v12, :cond_c

    .line 127
    or-int/2addr v7, v13

    .line 128
    :cond_b
    move/from16 v13, p5

    .line 130
    goto :goto_a

    .line 131
    :cond_c
    and-int/2addr v13, v14

    .line 132
    if-nez v13, :cond_b

    .line 134
    move/from16 v13, p5

    .line 136
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 139
    move-result v15

    .line 140
    if-eqz v15, :cond_d

    .line 142
    const/high16 v15, 0x20000

    .line 144
    goto :goto_9

    .line 145
    :cond_d
    const/high16 v15, 0x10000

    .line 147
    :goto_9
    or-int/2addr v7, v15

    .line 148
    :goto_a
    and-int/lit8 v15, v0, 0x20

    .line 150
    const/high16 v16, 0x180000

    .line 152
    if-eqz v15, :cond_e

    .line 154
    or-int v7, v7, v16

    .line 156
    move-object/from16 v5, p6

    .line 158
    goto :goto_c

    .line 159
    :cond_e
    and-int v16, v14, v16

    .line 161
    move-object/from16 v5, p6

    .line 163
    if-nez v16, :cond_10

    .line 165
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 168
    move-result v16

    .line 169
    if-eqz v16, :cond_f

    .line 171
    const/high16 v16, 0x100000

    .line 173
    goto :goto_b

    .line 174
    :cond_f
    const/high16 v16, 0x80000

    .line 176
    :goto_b
    or-int v7, v7, v16

    .line 178
    :cond_10
    :goto_c
    and-int/lit8 v16, v0, 0x40

    .line 180
    const/high16 v17, 0xc00000

    .line 182
    if-eqz v16, :cond_11

    .line 184
    or-int v7, v7, v17

    .line 186
    move/from16 v1, p7

    .line 188
    goto :goto_e

    .line 189
    :cond_11
    and-int v17, v14, v17

    .line 191
    move/from16 v1, p7

    .line 193
    if-nez v17, :cond_13

    .line 195
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 198
    move-result v18

    .line 199
    if-eqz v18, :cond_12

    .line 201
    const/high16 v18, 0x800000

    .line 203
    goto :goto_d

    .line 204
    :cond_12
    const/high16 v18, 0x400000

    .line 206
    :goto_d
    or-int v7, v7, v18

    .line 208
    :cond_13
    :goto_e
    and-int/lit16 v6, v0, 0x80

    .line 210
    const/high16 v19, 0x6000000

    .line 212
    if-eqz v6, :cond_14

    .line 214
    or-int v7, v7, v19

    .line 216
    move-object/from16 v1, p8

    .line 218
    goto :goto_10

    .line 219
    :cond_14
    and-int v19, v14, v19

    .line 221
    move-object/from16 v1, p8

    .line 223
    if-nez v19, :cond_16

    .line 225
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 228
    move-result v19

    .line 229
    if-eqz v19, :cond_15

    .line 231
    const/high16 v19, 0x4000000

    .line 233
    goto :goto_f

    .line 234
    :cond_15
    const/high16 v19, 0x2000000

    .line 236
    :goto_f
    or-int v7, v7, v19

    .line 238
    :cond_16
    :goto_10
    const/high16 v19, 0x30000000

    .line 240
    and-int v19, v14, v19

    .line 242
    if-nez v19, :cond_19

    .line 244
    and-int/lit16 v1, v0, 0x100

    .line 246
    if-nez v1, :cond_17

    .line 248
    move v1, v6

    .line 249
    move-wide/from16 v5, p9

    .line 251
    invoke-interface {v2, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 254
    move-result v19

    .line 255
    if-eqz v19, :cond_18

    .line 257
    const/high16 v19, 0x20000000

    .line 259
    goto :goto_11

    .line 260
    :cond_17
    move v1, v6

    .line 261
    move-wide/from16 v5, p9

    .line 263
    :cond_18
    const/high16 v19, 0x10000000

    .line 265
    :goto_11
    or-int v7, v7, v19

    .line 267
    goto :goto_12

    .line 268
    :cond_19
    move v1, v6

    .line 269
    move-wide/from16 v5, p9

    .line 271
    :goto_12
    and-int/lit8 v19, p15, 0x6

    .line 273
    if-nez v19, :cond_1b

    .line 275
    move/from16 v19, v1

    .line 277
    and-int/lit16 v1, v0, 0x200

    .line 279
    move-wide/from16 v5, p11

    .line 281
    if-nez v1, :cond_1a

    .line 283
    invoke-interface {v2, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 286
    move-result v1

    .line 287
    if-eqz v1, :cond_1a

    .line 289
    const/4 v1, 0x4

    .line 290
    goto :goto_13

    .line 291
    :cond_1a
    const/4 v1, 0x2

    .line 292
    :goto_13
    or-int v1, p15, v1

    .line 294
    goto :goto_14

    .line 295
    :cond_1b
    move-wide/from16 v5, p11

    .line 297
    move/from16 v19, v1

    .line 299
    move/from16 v1, p15

    .line 301
    :goto_14
    const v20, 0x12492493

    .line 304
    move/from16 p13, v1

    .line 306
    and-int v1, v7, v20

    .line 308
    const v3, 0x12492492

    .line 311
    if-ne v1, v3, :cond_1d

    .line 313
    and-int/lit8 v1, p13, 0x3

    .line 315
    const/4 v3, 0x2

    .line 316
    if-eq v1, v3, :cond_1c

    .line 318
    goto :goto_15

    .line 319
    :cond_1c
    const/4 v1, 0x0

    .line 320
    goto :goto_16

    .line 321
    :cond_1d
    :goto_15
    const/4 v1, 0x1

    .line 322
    :goto_16
    and-int/lit8 v3, v7, 0x1

    .line 324
    invoke-interface {v2, v1, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 327
    move-result v1

    .line 328
    if-eqz v1, :cond_30

    .line 330
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 333
    and-int/lit8 v1, v14, 0x1

    .line 335
    const v6, -0x70000001

    .line 338
    if-eqz v1, :cond_21

    .line 340
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 343
    move-result v1

    .line 344
    if-eqz v1, :cond_1e

    .line 346
    goto :goto_18

    .line 347
    :cond_1e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 350
    and-int/lit16 v1, v0, 0x100

    .line 352
    if-eqz v1, :cond_1f

    .line 354
    and-int/2addr v7, v6

    .line 355
    :cond_1f
    and-int/lit16 v1, v0, 0x200

    .line 357
    if-eqz v1, :cond_20

    .line 359
    and-int/lit8 v1, p13, -0xf

    .line 361
    move-object/from16 v10, p6

    .line 363
    move-object/from16 v12, p8

    .line 365
    move-wide/from16 v21, p9

    .line 367
    move-wide/from16 v15, p11

    .line 369
    move v3, v1

    .line 370
    :goto_17
    move-object v1, v11

    .line 371
    const/16 v18, 0x0

    .line 373
    move/from16 v11, p7

    .line 375
    goto/16 :goto_1e

    .line 377
    :cond_20
    move-object/from16 v10, p6

    .line 379
    move-object/from16 v12, p8

    .line 381
    move-wide/from16 v21, p9

    .line 383
    move-wide/from16 v15, p11

    .line 385
    move/from16 v3, p13

    .line 387
    goto :goto_17

    .line 388
    :cond_21
    :goto_18
    if-eqz v10, :cond_22

    .line 390
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 392
    goto :goto_19

    .line 393
    :cond_22
    move-object v1, v11

    .line 394
    :goto_19
    if-eqz v12, :cond_23

    .line 396
    const/4 v13, 0x1

    .line 397
    :cond_23
    if-eqz v15, :cond_24

    .line 399
    const/4 v10, 0x0

    .line 400
    goto :goto_1a

    .line 401
    :cond_24
    move-object/from16 v10, p6

    .line 403
    :goto_1a
    if-eqz v16, :cond_25

    .line 405
    const/4 v11, 0x1

    .line 406
    goto :goto_1b

    .line 407
    :cond_25
    move/from16 v11, p7

    .line 409
    :goto_1b
    if-eqz v19, :cond_26

    .line 411
    const/4 v12, 0x0

    .line 412
    goto :goto_1c

    .line 413
    :cond_26
    move-object/from16 v12, p8

    .line 415
    :goto_1c
    and-int/lit16 v15, v0, 0x100

    .line 417
    if-eqz v15, :cond_27

    .line 419
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 422
    move-result-object v15

    .line 423
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 426
    move-result-object v15

    .line 427
    check-cast v15, Landroidx/compose/ui/graphics/h2;

    .line 429
    invoke-virtual {v15}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 432
    move-result-wide v15

    .line 433
    and-int/2addr v7, v6

    .line 434
    goto :goto_1d

    .line 435
    :cond_27
    move-wide/from16 v15, p9

    .line 437
    :goto_1d
    and-int/lit16 v6, v0, 0x200

    .line 439
    if-eqz v6, :cond_28

    .line 441
    sget-object v6, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 443
    const/16 v18, 0x0

    .line 445
    const/4 v3, 0x6

    .line 446
    invoke-virtual {v6, v2, v3}, Landroidx/compose/material/a7;->d(Landroidx/compose/runtime/h0;I)F

    .line 449
    move-result v3

    .line 450
    const/4 v6, 0x0

    .line 451
    const/16 v19, 0x0

    .line 453
    const/16 v21, 0x0

    .line 455
    const/16 v22, 0xe

    .line 457
    const/16 v23, 0x0

    .line 459
    move/from16 p6, v3

    .line 461
    move/from16 p8, v6

    .line 463
    move-wide/from16 p4, v15

    .line 465
    move/from16 p9, v19

    .line 467
    move/from16 p7, v21

    .line 469
    move/from16 p10, v22

    .line 471
    move-object/from16 p11, v23

    .line 473
    invoke-static/range {p4 .. p11}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 476
    move-result-wide v15

    .line 477
    move-wide/from16 v21, p4

    .line 479
    and-int/lit8 v3, p13, -0xf

    .line 481
    goto :goto_1e

    .line 482
    :cond_28
    move-wide/from16 v21, v15

    .line 484
    const/16 v18, 0x0

    .line 486
    move-wide/from16 v15, p11

    .line 488
    move/from16 v3, p13

    .line 490
    :goto_1e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 493
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 496
    move-result v6

    .line 497
    if-eqz v6, :cond_29

    .line 499
    const-string v6, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)"

    .line 501
    const v5, -0x67fa6985

    .line 504
    invoke-static {v5, v7, v3, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 507
    :cond_29
    const/16 v5, 0x36

    .line 509
    if-nez v10, :cond_2a

    .line 511
    const v6, -0xdb522ca

    .line 514
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 517
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 520
    move-object/from16 p10, v1

    .line 522
    move-object/from16 v0, v18

    .line 524
    goto :goto_1f

    .line 525
    :cond_2a
    const v6, -0xdb522c9

    .line 528
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->N(I)V

    .line 531
    new-instance v6, Landroidx/compose/material/l3;

    .line 533
    invoke-direct {v6, v10}, Landroidx/compose/material/l3;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 536
    const v0, 0x7e68ae4f

    .line 539
    move-object/from16 p10, v1

    .line 541
    const/4 v1, 0x1

    .line 542
    invoke-static {v0, v1, v6, v2, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 545
    move-result-object v0

    .line 546
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 549
    :goto_1f
    const/4 v1, 0x0

    .line 550
    const/4 v6, 0x0

    .line 551
    const/16 v17, 0x2

    .line 553
    const/16 v19, 0x0

    .line 555
    move/from16 p4, v1

    .line 557
    move/from16 p5, v6

    .line 559
    move/from16 p8, v17

    .line 561
    move-object/from16 p9, v19

    .line 563
    move-wide/from16 p6, v21

    .line 565
    invoke-static/range {p4 .. p9}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 568
    move-result-object v1

    .line 569
    sget-object v6, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 571
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 574
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 577
    move-result v6

    .line 578
    invoke-static {v6}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 581
    move-result-object v6

    .line 582
    move-object/from16 p4, p10

    .line 584
    move-object/from16 p7, v1

    .line 586
    move-object/from16 p9, v6

    .line 588
    move/from16 p5, v8

    .line 590
    move-object/from16 p10, v9

    .line 592
    move-object/from16 p6, v12

    .line 594
    move/from16 p8, v13

    .line 596
    invoke-static/range {p4 .. p10}, Landroidx/compose/foundation/selection/e;->b(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 599
    move-result-object v1

    .line 600
    move-object/from16 v6, p4

    .line 602
    const/high16 v8, 0x3f800000    # 1.0f

    .line 604
    const/4 v9, 0x0

    .line 605
    const/16 v17, 0x2

    .line 607
    const/16 v19, 0x0

    .line 609
    move-object/from16 p4, p0

    .line 611
    move-object/from16 p5, v1

    .line 613
    move/from16 p6, v8

    .line 615
    move/from16 p7, v9

    .line 617
    move/from16 p8, v17

    .line 619
    move-object/from16 p9, v19

    .line 621
    invoke-static/range {p4 .. p9}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 624
    move-result-object v1

    .line 625
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 627
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 630
    move-result-object v8

    .line 631
    const/4 v9, 0x0

    .line 632
    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 635
    move-result-object v8

    .line 636
    invoke-static {v2, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 639
    move-result v9

    .line 640
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 643
    move-result-object v5

    .line 644
    invoke-static {v2, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 647
    move-result-object v1

    .line 648
    move/from16 v17, v3

    .line 650
    sget-object v3, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 652
    move-object/from16 p12, v6

    .line 654
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 657
    move-result-object v6

    .line 658
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 661
    move-result-object v19

    .line 662
    if-eqz v19, :cond_2f

    .line 664
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 667
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 670
    move-result v18

    .line 671
    if-eqz v18, :cond_2b

    .line 673
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 676
    goto :goto_20

    .line 677
    :cond_2b
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 680
    :goto_20
    invoke-static {v3, v2, v8, v2, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 683
    move-result-object v5

    .line 684
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 687
    move-result v6

    .line 688
    if-nez v6, :cond_2c

    .line 690
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 693
    move-result-object v6

    .line 694
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 697
    move-result-object v8

    .line 698
    invoke-static {v6, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 701
    move-result v6

    .line 702
    if-nez v6, :cond_2d

    .line 704
    :cond_2c
    invoke-static {v9, v2, v9, v5}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 707
    :cond_2d
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 710
    move-result-object v3

    .line 711
    invoke-static {v2, v1, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 714
    new-instance v1, Landroidx/compose/material/m3;

    .line 716
    invoke-direct {v1, v11, v4, v0}, Landroidx/compose/material/m3;-><init>(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 719
    const v0, 0x77df3fbf

    .line 722
    const/4 v3, 0x1

    .line 723
    const/16 v5, 0x36

    .line 725
    invoke-static {v0, v3, v1, v2, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 728
    move-result-object v0

    .line 729
    shr-int/lit8 v1, v7, 0x1b

    .line 731
    and-int/lit8 v1, v1, 0xe

    .line 733
    or-int/lit16 v1, v1, 0xc00

    .line 735
    shl-int/lit8 v3, v17, 0x3

    .line 737
    and-int/lit8 v3, v3, 0x70

    .line 739
    or-int/2addr v1, v3

    .line 740
    shl-int/lit8 v3, v7, 0x3

    .line 742
    and-int/lit16 v3, v3, 0x380

    .line 744
    or-int/2addr v1, v3

    .line 745
    move/from16 p8, p1

    .line 747
    move-object/from16 p9, v0

    .line 749
    move/from16 p11, v1

    .line 751
    move-object/from16 p10, v2

    .line 753
    move-wide/from16 p6, v15

    .line 755
    move-wide/from16 p4, v21

    .line 757
    invoke-static/range {p4 .. p11}, Landroidx/compose/material/q3;->t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 760
    move-object/from16 v0, p10

    .line 762
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 765
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 768
    move-result v1

    .line 769
    if-eqz v1, :cond_2e

    .line 771
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 774
    :cond_2e
    move-object/from16 v5, p12

    .line 776
    move-object v7, v10

    .line 777
    move v8, v11

    .line 778
    move-object v9, v12

    .line 779
    move v6, v13

    .line 780
    move-wide v12, v15

    .line 781
    move-wide/from16 v10, v21

    .line 783
    goto :goto_21

    .line 784
    :cond_2f
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 787
    throw v18

    .line 788
    :cond_30
    move-object v0, v2

    .line 789
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 792
    move-object/from16 v7, p6

    .line 794
    move/from16 v8, p7

    .line 796
    move-object/from16 v9, p8

    .line 798
    move-object v5, v11

    .line 799
    move v6, v13

    .line 800
    move-wide/from16 v10, p9

    .line 802
    move-wide/from16 v12, p11

    .line 804
    :goto_21
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 807
    move-result-object v17

    .line 808
    if-eqz v17, :cond_31

    .line 810
    new-instance v0, Landroidx/compose/material/n3;

    .line 812
    move-object/from16 v1, p0

    .line 814
    move/from16 v2, p1

    .line 816
    move-object/from16 v3, p2

    .line 818
    move/from16 v15, p15

    .line 820
    move/from16 v16, p16

    .line 822
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material/n3;-><init>(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIII)V

    .line 825
    move-object/from16 v1, v17

    .line 827
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 829
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 832
    :cond_31
    return-void
.end method

.method private static final o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V
    .locals 17
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x38d8
        key = -0x584f3c2e
        startOffset = 0x330c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
            ">;F",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v3, p4

    .line 9
    const v4, -0x584f3c2e

    .line 12
    move-object/from16 v5, p3

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v5

    .line 18
    and-int/lit8 v6, v3, 0x6

    .line 20
    if-nez v6, :cond_1

    .line 22
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result v6

    .line 26
    if-eqz v6, :cond_0

    .line 28
    const/4 v6, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v6, 0x2

    .line 31
    :goto_0
    or-int/2addr v6, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v6, v3

    .line 34
    :goto_1
    and-int/lit8 v8, v3, 0x30

    .line 36
    const/16 v9, 0x20

    .line 38
    if-nez v8, :cond_3

    .line 40
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_2

    .line 46
    move v8, v9

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v8, 0x10

    .line 50
    :goto_2
    or-int/2addr v6, v8

    .line 51
    :cond_3
    and-int/lit16 v8, v3, 0x180

    .line 53
    const/16 v10, 0x100

    .line 55
    if-nez v8, :cond_5

    .line 57
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_4

    .line 63
    move v8, v10

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v8, 0x80

    .line 67
    :goto_3
    or-int/2addr v6, v8

    .line 68
    :cond_5
    and-int/lit16 v8, v6, 0x93

    .line 70
    const/4 v11, 0x1

    .line 71
    const/16 v12, 0x92

    .line 73
    const/4 v13, 0x0

    .line 74
    if-eq v8, v12, :cond_6

    .line 76
    move v8, v11

    .line 77
    goto :goto_4

    .line 78
    :cond_6
    move v8, v13

    .line 79
    :goto_4
    and-int/lit8 v12, v6, 0x1

    .line 81
    invoke-interface {v5, v8, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_19

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result v8

    .line 91
    if-eqz v8, :cond_7

    .line 93
    const/4 v8, -0x1

    .line 94
    const-string v12, "androidx.compose.material.BottomNavigationItemBaselineLayout (BottomNavigation.kt:311)"

    .line 96
    invoke-static {v4, v6, v8, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 99
    :cond_7
    and-int/lit8 v4, v6, 0x70

    .line 101
    if-ne v4, v9, :cond_8

    .line 103
    move v4, v11

    .line 104
    goto :goto_5

    .line 105
    :cond_8
    move v4, v13

    .line 106
    :goto_5
    and-int/lit16 v8, v6, 0x380

    .line 108
    if-ne v8, v10, :cond_9

    .line 110
    goto :goto_6

    .line 111
    :cond_9
    move v11, v13

    .line 112
    :goto_6
    or-int/2addr v4, v11

    .line 113
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 116
    move-result-object v8

    .line 117
    if-nez v4, :cond_a

    .line 119
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 121
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 124
    move-result-object v4

    .line 125
    if-ne v8, v4, :cond_b

    .line 127
    :cond_a
    new-instance v8, Landroidx/compose/material/q3$a;

    .line 129
    invoke-direct {v8, v1, v2}, Landroidx/compose/material/q3$a;-><init>(Lkotlin/jvm/functions/Function2;F)V

    .line 132
    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 135
    :cond_b
    check-cast v8, Landroidx/compose/ui/layout/f1;

    .line 137
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 139
    invoke-static {v5, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 142
    move-result v9

    .line 143
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 146
    move-result-object v10

    .line 147
    invoke-static {v5, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 150
    move-result-object v11

    .line 151
    sget-object v12, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 153
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 156
    move-result-object v14

    .line 157
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 160
    move-result-object v15

    .line 161
    const/4 v7, 0x0

    .line 162
    if-eqz v15, :cond_18

    .line 164
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->A()V

    .line 167
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 170
    move-result v15

    .line 171
    if-eqz v15, :cond_c

    .line 173
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 176
    goto :goto_7

    .line 177
    :cond_c
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 180
    :goto_7
    invoke-static {v12, v5, v8, v5, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 183
    move-result-object v8

    .line 184
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 187
    move-result v10

    .line 188
    if-nez v10, :cond_d

    .line 190
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 193
    move-result-object v10

    .line 194
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    move-result-object v14

    .line 198
    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    move-result v10

    .line 202
    if-nez v10, :cond_e

    .line 204
    :cond_d
    invoke-static {v9, v5, v9, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 207
    :cond_e
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 210
    move-result-object v8

    .line 211
    invoke-static {v5, v11, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 214
    const-string v8, "icon"

    .line 216
    invoke-static {v4, v8}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 219
    move-result-object v8

    .line 220
    sget-object v9, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 222
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 225
    move-result-object v10

    .line 226
    invoke-static {v10, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 229
    move-result-object v10

    .line 230
    invoke-static {v5, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 233
    move-result v11

    .line 234
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 237
    move-result-object v14

    .line 238
    invoke-static {v5, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 241
    move-result-object v8

    .line 242
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 245
    move-result-object v15

    .line 246
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 249
    move-result-object v16

    .line 250
    if-eqz v16, :cond_17

    .line 252
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->A()V

    .line 255
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 258
    move-result v16

    .line 259
    if-eqz v16, :cond_f

    .line 261
    invoke-interface {v5, v15}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 264
    goto :goto_8

    .line 265
    :cond_f
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 268
    :goto_8
    invoke-static {v12, v5, v10, v5, v14}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 271
    move-result-object v10

    .line 272
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 275
    move-result v14

    .line 276
    if-nez v14, :cond_10

    .line 278
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 281
    move-result-object v14

    .line 282
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    move-result-object v15

    .line 286
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 289
    move-result v14

    .line 290
    if-nez v14, :cond_11

    .line 292
    :cond_10
    invoke-static {v11, v5, v11, v10}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 295
    :cond_11
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 298
    move-result-object v10

    .line 299
    invoke-static {v5, v8, v10}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 302
    and-int/lit8 v8, v6, 0xe

    .line 304
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 307
    move-result-object v8

    .line 308
    invoke-interface {v0, v5, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->y()V

    .line 314
    if-eqz v1, :cond_16

    .line 316
    const v8, 0x75e1613f

    .line 319
    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->N(I)V

    .line 322
    const-string v8, "label"

    .line 324
    invoke-static {v4, v8}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 327
    move-result-object v4

    .line 328
    invoke-static {v4, v2}, Landroidx/compose/ui/draw/a;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 331
    move-result-object v4

    .line 332
    sget v8, Landroidx/compose/material/q3;->c:F

    .line 334
    const/4 v10, 0x0

    .line 335
    const/4 v11, 0x2

    .line 336
    invoke-static {v4, v8, v10, v11, v7}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 339
    move-result-object v4

    .line 340
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 343
    move-result-object v8

    .line 344
    invoke-static {v8, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 347
    move-result-object v8

    .line 348
    invoke-static {v5, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 351
    move-result v9

    .line 352
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 355
    move-result-object v10

    .line 356
    invoke-static {v5, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 359
    move-result-object v4

    .line 360
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 363
    move-result-object v11

    .line 364
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 367
    move-result-object v13

    .line 368
    if-eqz v13, :cond_15

    .line 370
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->A()V

    .line 373
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 376
    move-result v7

    .line 377
    if-eqz v7, :cond_12

    .line 379
    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 382
    goto :goto_9

    .line 383
    :cond_12
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 386
    :goto_9
    invoke-static {v12, v5, v8, v5, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 389
    move-result-object v7

    .line 390
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 393
    move-result v8

    .line 394
    if-nez v8, :cond_13

    .line 396
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 399
    move-result-object v8

    .line 400
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 403
    move-result-object v10

    .line 404
    invoke-static {v8, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    move-result v8

    .line 408
    if-nez v8, :cond_14

    .line 410
    :cond_13
    invoke-static {v9, v5, v9, v7}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 413
    :cond_14
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 416
    move-result-object v7

    .line 417
    invoke-static {v5, v4, v7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 420
    shr-int/lit8 v4, v6, 0x3

    .line 422
    and-int/lit8 v4, v4, 0xe

    .line 424
    invoke-static {v4, v1, v5}, Landroidx/compose/foundation/text/contextmenu/internal/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)V

    .line 427
    goto :goto_a

    .line 428
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 431
    throw v7

    .line 432
    :cond_16
    const v4, 0x75e54047

    .line 435
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 438
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 441
    :goto_a
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->y()V

    .line 444
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 447
    move-result v4

    .line 448
    if-eqz v4, :cond_1a

    .line 450
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 453
    goto :goto_b

    .line 454
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 457
    throw v7

    .line 458
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 461
    throw v7

    .line 462
    :cond_19
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 465
    :cond_1a
    :goto_b
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 468
    move-result-object v4

    .line 469
    if-eqz v4, :cond_1b

    .line 471
    new-instance v5, Landroidx/compose/material/f3;

    .line 473
    invoke-direct {v5, v0, v1, v2, v3}, Landroidx/compose/material/f3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FI)V

    .line 476
    check-cast v4, Landroidx/compose/runtime/m6;

    .line 478
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 481
    :cond_1b
    return-void
.end method

.method private static final p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/material/q3;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final q(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 37
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x25dc
        key = 0x7e68ae4f
        startOffset = 0x2534
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eq v2, v3, :cond_0

    .line 11
    const/4 v2, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v4

    .line 14
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 16
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    const/4 v2, -0x1

    .line 29
    const-string v3, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:212)"

    .line 31
    const v5, 0x7e68ae4f

    .line 34
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 39
    const/4 v2, 0x6

    .line 40
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroidx/compose/material/rq;->f()Landroidx/compose/ui/text/v4;

    .line 47
    move-result-object v5

    .line 48
    sget-object v1, Landroidx/compose/ui/text/style/l;->b:Landroidx/compose/ui/text/style/l$a;

    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/text/style/l;->a()I

    .line 56
    move-result v25

    .line 57
    const v35, 0xff7fff

    .line 60
    const/16 v36, 0x0

    .line 62
    const-wide/16 v6, 0x0

    .line 64
    const-wide/16 v8, 0x0

    .line 66
    const/4 v10, 0x0

    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    const-wide/16 v15, 0x0

    .line 73
    const/16 v17, 0x0

    .line 75
    const/16 v18, 0x0

    .line 77
    const/16 v19, 0x0

    .line 79
    const-wide/16 v20, 0x0

    .line 81
    const/16 v22, 0x0

    .line 83
    const/16 v23, 0x0

    .line 85
    const/16 v24, 0x0

    .line 87
    const/16 v26, 0x0

    .line 89
    const-wide/16 v27, 0x0

    .line 91
    const/16 v29, 0x0

    .line 93
    const/16 v30, 0x0

    .line 95
    const/16 v31, 0x0

    .line 97
    const/16 v32, 0x0

    .line 99
    const/16 v33, 0x0

    .line 101
    const/16 v34, 0x0

    .line 103
    invoke-static/range {v5 .. v36}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 106
    move-result-object v1

    .line 107
    move-object/from16 v2, p0

    .line 109
    invoke-static {v1, v2, v0, v4}, Landroidx/compose/material/hq;->l(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 112
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_3

    .line 118
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 121
    goto :goto_1

    .line 122
    :cond_2
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 125
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    return-object v0
.end method

.method private static final r(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2a17
        key = 0x77df3fbf
        startOffset = 0x28e6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p5, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p5, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    const/4 v2, 0x0

    .line 20
    if-eq v0, v1, :cond_2

    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move v0, v2

    .line 25
    :goto_1
    and-int/lit8 v1, p5, 0x1

    .line 27
    invoke-interface {p4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_5

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 39
    const/4 v0, -0x1

    .line 40
    const-string v1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:236)"

    .line 42
    const v3, 0x77df3fbf

    .line 45
    invoke-static {v3, p5, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 48
    :cond_3
    if-eqz p0, :cond_4

    .line 50
    const/high16 p3, 0x3f800000    # 1.0f

    .line 52
    :cond_4
    invoke-static {p1, p2, p3, p4, v2}, Landroidx/compose/material/q3;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V

    .line 55
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_6

    .line 61
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 64
    goto :goto_2

    .line 65
    :cond_5
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->E()V

    .line 68
    :cond_6
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p0
.end method

.method private static final s(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    or-int/lit8 v0, p13, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v15

    .line 7
    invoke-static/range {p14 .. p14}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v16

    .line 11
    move-object/from16 v1, p0

    .line 13
    move/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move/from16 v8, p7

    .line 27
    move-object/from16 v9, p8

    .line 29
    move-wide/from16 v10, p9

    .line 31
    move-wide/from16 v12, p11

    .line 33
    move/from16 v17, p15

    .line 35
    move-object/from16 v14, p16

    .line 37
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/q3;->n(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
    .locals 22
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3132
        key = 0x24c575e1
        startOffset = 0x2ed4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJZ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Float;",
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
    move-wide/from16 v1, p0

    .line 3
    move-wide/from16 v3, p2

    .line 5
    move/from16 v5, p4

    .line 7
    move-object/from16 v6, p5

    .line 9
    move/from16 v7, p7

    .line 11
    const v0, 0x24c575e1

    .line 14
    move-object/from16 v8, p6

    .line 16
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v13

    .line 20
    and-int/lit8 v8, v7, 0x6

    .line 22
    if-nez v8, :cond_1

    .line 24
    invoke-interface {v13, v1, v2}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 27
    move-result v8

    .line 28
    if-eqz v8, :cond_0

    .line 30
    const/4 v8, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v8, 0x2

    .line 33
    :goto_0
    or-int/2addr v8, v7

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v8, v7

    .line 36
    :goto_1
    and-int/lit8 v9, v7, 0x30

    .line 38
    if-nez v9, :cond_3

    .line 40
    invoke-interface {v13, v3, v4}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 43
    move-result v9

    .line 44
    if-eqz v9, :cond_2

    .line 46
    const/16 v9, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v9, 0x10

    .line 51
    :goto_2
    or-int/2addr v8, v9

    .line 52
    :cond_3
    and-int/lit16 v9, v7, 0x180

    .line 54
    if-nez v9, :cond_5

    .line 56
    invoke-interface {v13, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 59
    move-result v9

    .line 60
    if-eqz v9, :cond_4

    .line 62
    const/16 v9, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v9, 0x80

    .line 67
    :goto_3
    or-int/2addr v8, v9

    .line 68
    :cond_5
    and-int/lit16 v9, v7, 0xc00

    .line 70
    if-nez v9, :cond_7

    .line 72
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 75
    move-result v9

    .line 76
    if-eqz v9, :cond_6

    .line 78
    const/16 v9, 0x800

    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v9, 0x400

    .line 83
    :goto_4
    or-int/2addr v8, v9

    .line 84
    :cond_7
    and-int/lit16 v9, v8, 0x493

    .line 86
    const/16 v10, 0x492

    .line 88
    const/4 v11, 0x1

    .line 89
    if-eq v9, v10, :cond_8

    .line 91
    move v9, v11

    .line 92
    goto :goto_5

    .line 93
    :cond_8
    const/4 v9, 0x0

    .line 94
    :goto_5
    and-int/lit8 v10, v8, 0x1

    .line 96
    invoke-interface {v13, v9, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 99
    move-result v9

    .line 100
    if-eqz v9, :cond_b

    .line 102
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 105
    move-result v9

    .line 106
    if-eqz v9, :cond_9

    .line 108
    const/4 v9, -0x1

    .line 109
    const-string v10, "androidx.compose.material.BottomNavigationTransition (BottomNavigation.kt:279)"

    .line 111
    invoke-static {v0, v8, v9, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 114
    :cond_9
    if-eqz v5, :cond_a

    .line 116
    const/high16 v0, 0x3f800000    # 1.0f

    .line 118
    :goto_6
    move v8, v0

    .line 119
    goto :goto_7

    .line 120
    :cond_a
    const/4 v0, 0x0

    .line 121
    goto :goto_6

    .line 122
    :goto_7
    sget-object v9, Landroidx/compose/material/q3;->a:Landroidx/compose/animation/core/a4;

    .line 124
    move v0, v11

    .line 125
    const/4 v11, 0x0

    .line 126
    const/4 v12, 0x0

    .line 127
    const/4 v10, 0x0

    .line 128
    const/16 v14, 0x30

    .line 130
    const/16 v15, 0x1c

    .line 132
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 135
    move-result-object v8

    .line 136
    invoke-static {v8}, Landroidx/compose/material/q3;->u(Landroidx/compose/runtime/d9;)F

    .line 139
    move-result v9

    .line 140
    invoke-static {v3, v4, v1, v2, v9}, Landroidx/compose/ui/graphics/j2;->q(JJF)J

    .line 143
    move-result-wide v14

    .line 144
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 147
    move-result-object v9

    .line 148
    const/16 v18, 0x0

    .line 150
    const/16 v19, 0x0

    .line 152
    const/high16 v16, 0x3f800000    # 1.0f

    .line 154
    const/16 v17, 0x0

    .line 156
    const/16 v20, 0xe

    .line 158
    const/16 v21, 0x0

    .line 160
    invoke-static/range {v14 .. v21}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 163
    move-result-wide v10

    .line 164
    invoke-static {v10, v11}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v9, v10}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 171
    move-result-object v9

    .line 172
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 175
    move-result-object v10

    .line 176
    invoke-static {v14, v15}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 179
    move-result v11

    .line 180
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 183
    move-result-object v11

    .line 184
    invoke-virtual {v10, v11}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 187
    move-result-object v10

    .line 188
    filled-new-array {v9, v10}, [Landroidx/compose/runtime/h6;

    .line 191
    move-result-object v9

    .line 192
    new-instance v10, Landroidx/compose/material/g3;

    .line 194
    invoke-direct {v10, v6, v8}, Landroidx/compose/material/g3;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;)V

    .line 197
    const/16 v8, 0x36

    .line 199
    const v11, 0x147bd921

    .line 202
    invoke-static {v11, v0, v10, v13, v8}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 205
    move-result-object v0

    .line 206
    sget v8, Landroidx/compose/runtime/h6;->i:I

    .line 208
    or-int/lit8 v8, v8, 0x30

    .line 210
    invoke-static {v9, v0, v13, v8}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 213
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_c

    .line 219
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 222
    goto :goto_8

    .line 223
    :cond_b
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 226
    :cond_c
    :goto_8
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 229
    move-result-object v8

    .line 230
    if-eqz v8, :cond_d

    .line 232
    new-instance v0, Landroidx/compose/material/h3;

    .line 234
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/h3;-><init>(JJZLkotlin/jvm/functions/Function3;I)V

    .line 237
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 239
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 242
    :cond_d
    return-void
.end method

.method private static final u(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final v(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3130
        key = 0x147bd921
        startOffset = 0x3106
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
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
    const-string v1, "androidx.compose.material.BottomNavigationTransition.<anonymous> (BottomNavigation.kt:292)"

    .line 27
    const v3, 0x147bd921

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {p1}, Landroidx/compose/material/q3;->u(Landroidx/compose/runtime/d9;)F

    .line 36
    move-result p1

    .line 37
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    move-result-object p1

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object p3

    .line 45
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_3

    .line 54
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 61
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    return-object p0
.end method

.method private static final w(JJZLkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 3
    invoke-static {p6}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v7

    .line 7
    move-wide v0, p0

    .line 8
    move-wide v2, p2

    .line 9
    move v4, p4

    .line 10
    move-object v5, p5

    .line 11
    move-object v6, p7

    .line 12
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/q3;->t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final x(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move/from16 v10, p8

    .line 16
    move-object/from16 v8, p9

    .line 18
    invoke-static/range {v1 .. v10}, Landroidx/compose/material/q3;->l(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method private static final y(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1479
        key = 0x301f8b95
        startOffset = 0x133f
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
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 13
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:113)"

    .line 27
    const v1, 0x301f8b95

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p3, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {p3, v0, v3, v1}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object p3

    .line 42
    invoke-static {p3, p0}, Landroidx/compose/foundation/layout/nb;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object p0

    .line 46
    sget p3, Landroidx/compose/material/q3;->b:F

    .line 48
    invoke-static {p0, v0, p3, v3, v1}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 55
    move-result-object p0

    .line 56
    sget-object p3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 58
    invoke-virtual {p3}, Landroidx/compose/foundation/layout/t;->s()Landroidx/compose/foundation/layout/t$f;

    .line 61
    move-result-object p3

    .line 62
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 67
    move-result-object v0

    .line 68
    const/4 v3, 0x6

    .line 69
    invoke-static {p3, v0, p2, v3}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 72
    move-result-object p3

    .line 73
    invoke-static {p2, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 76
    move-result v0

    .line 77
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 80
    move-result-object v2

    .line 81
    invoke-static {p2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 84
    move-result-object p0

    .line 85
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 87
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 90
    move-result-object v5

    .line 91
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 94
    move-result-object v6

    .line 95
    if-eqz v6, :cond_5

    .line 97
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 100
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_2

    .line 106
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 109
    goto :goto_1

    .line 110
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 113
    :goto_1
    invoke-static {v4, p2, p3, p2, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 116
    move-result-object p3

    .line 117
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 120
    move-result v1

    .line 121
    if-nez v1, :cond_3

    .line 123
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 126
    move-result-object v1

    .line 127
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object v2

    .line 131
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_4

    .line 137
    :cond_3
    invoke-static {v0, p2, v0, p3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 140
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 143
    move-result-object p3

    .line 144
    invoke-static {p2, p0, p3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 147
    sget-object p0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 149
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    move-result-object p3

    .line 153
    invoke-interface {p1, p0, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->y()V

    .line 159
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 162
    move-result p0

    .line 163
    if-eqz p0, :cond_7

    .line 165
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 172
    throw v1

    .line 173
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 176
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    return-object p0
.end method

.method private static final z(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-wide v3, p2

    .line 10
    move-wide/from16 v5, p4

    .line 12
    move/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material/q3;->m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method
