.class public final Landroidx/compose/material/af;
.super Ljava/lang/Object;
.source "NavigationRail.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,447:1\n75#2:448\n70#3:449\n68#3,8:450\n77#3:488\n70#3:525\n67#3,9:526\n77#3:565\n70#3:566\n67#3,9:567\n77#3:606\n79#4,6:458\n86#4,3:473\n89#4,2:482\n93#4:487\n79#4:495\n77#4,8:496\n86#4,3:513\n89#4,2:522\n79#4,6:535\n86#4,3:550\n89#4,2:559\n93#4:564\n79#4,6:576\n86#4,3:591\n89#4,2:600\n93#4:605\n93#4:609\n79#4,6:620\n86#4,3:635\n89#4,2:644\n93#4:649\n347#5,9:464\n356#5,3:484\n347#5,9:504\n356#5:524\n347#5,9:541\n356#5,3:561\n347#5,9:582\n356#5,3:602\n357#5,2:607\n347#5,9:626\n356#5,3:646\n4206#6,6:476\n4206#6,6:516\n4206#6,6:553\n4206#6,6:594\n4206#6,6:638\n1047#7,6:489\n87#8:610\n84#8,9:611\n94#8:650\n85#9:651\n113#10:652\n113#10:653\n113#10:654\n113#10:655\n113#10:656\n113#10:657\n113#10:658\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n*L\n211#1:448\n228#1:449\n228#1:450,8\n228#1:488\n320#1:525\n320#1:526,9\n320#1:565\n322#1:566\n322#1:567,9\n322#1:606\n228#1:458,6\n228#1:473,3\n228#1:482,2\n228#1:487\n319#1:495\n319#1:496,8\n319#1:513,3\n319#1:522,2\n320#1:535,6\n320#1:550,3\n320#1:559,2\n320#1:564\n322#1:576,6\n322#1:591,3\n322#1:600,2\n322#1:605\n319#1:609\n116#1:620,6\n116#1:635,3\n116#1:644,2\n116#1:649\n228#1:464,9\n228#1:484,3\n319#1:504,9\n319#1:524\n320#1:541,9\n320#1:561,3\n322#1:582,9\n322#1:602,3\n319#1:607,2\n116#1:626,9\n116#1:646,3\n228#1:476,6\n319#1:516,6\n320#1:553,6\n322#1:594,6\n116#1:638,6\n324#1:489,6\n116#1:610\n116#1:611,9\n116#1:650\n288#1:651\n424#1:652\n427#1:653\n430#1:654\n436#1:655\n439#1:656\n444#1:657\n446#1:658\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u001a\u007f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072 \u0008\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aw\u0010\u0012\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072 \u0008\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u008d\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00162\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00142\u0015\u0008\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00142\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001aO\u0010(\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142&\u0010\u000f\u001a\"\u0012\u0013\u0012\u00110$\u00a2\u0006\u000c\u0008%\u0012\u0008\u0008&\u0012\u0004\u0008\u0008(\'\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000cH\u0003\u00a2\u0006\u0004\u0008(\u0010)\u001aA\u0010+\u001a\u00020\u000b2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016\u00a2\u0006\u0002\u0008\u000c2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0001\u0010*\u001a\u00020$H\u0003\u00a2\u0006\u0004\u0008+\u0010,\u001a#\u00103\u001a\u000202*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002\u00a2\u0006\u0004\u00083\u00104\u001a5\u00106\u001a\u000202*\u00020-2\u0006\u00105\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0008\u0008\u0001\u0010*\u001a\u00020$H\u0002\u00a2\u0006\u0004\u00086\u00107\"\u001a\u0010;\u001a\u0008\u0012\u0004\u0012\u00020$088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:\"\u0014\u0010>\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=\"\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010=\"\u0014\u0010B\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010=\"\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010=\"\u0014\u0010F\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010=\"\u0014\u0010H\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010=\"\u0014\u0010K\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010J\u00a8\u0006L\u00b2\u0006\u000c\u0010\'\u001a\u00020$8\nX\u008a\u0084\u0002"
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
        "Landroidx/compose/foundation/layout/s0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "header",
        "content",
        "m",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "l",
        "(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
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
        "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V",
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
        "NavigationRailAnimationSpec",
        "b",
        "F",
        "NavigationRailItemSize",
        "c",
        "NavigationRailItemCompactSize",
        "d",
        "NavigationRailPadding",
        "e",
        "HeaderPadding",
        "f",
        "ItemLabelBaselineBottomOffset",
        "g",
        "ItemIconTopOffset",
        "h",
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
        "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,447:1\n75#2:448\n70#3:449\n68#3,8:450\n77#3:488\n70#3:525\n67#3,9:526\n77#3:565\n70#3:566\n67#3,9:567\n77#3:606\n79#4,6:458\n86#4,3:473\n89#4,2:482\n93#4:487\n79#4:495\n77#4,8:496\n86#4,3:513\n89#4,2:522\n79#4,6:535\n86#4,3:550\n89#4,2:559\n93#4:564\n79#4,6:576\n86#4,3:591\n89#4,2:600\n93#4:605\n93#4:609\n79#4,6:620\n86#4,3:635\n89#4,2:644\n93#4:649\n347#5,9:464\n356#5,3:484\n347#5,9:504\n356#5:524\n347#5,9:541\n356#5,3:561\n347#5,9:582\n356#5,3:602\n357#5,2:607\n347#5,9:626\n356#5,3:646\n4206#6,6:476\n4206#6,6:516\n4206#6,6:553\n4206#6,6:594\n4206#6,6:638\n1047#7,6:489\n87#8:610\n84#8,9:611\n94#8:650\n85#9:651\n113#10:652\n113#10:653\n113#10:654\n113#10:655\n113#10:656\n113#10:657\n113#10:658\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material/NavigationRailKt\n*L\n211#1:448\n228#1:449\n228#1:450,8\n228#1:488\n320#1:525\n320#1:526,9\n320#1:565\n322#1:566\n322#1:567,9\n322#1:606\n228#1:458,6\n228#1:473,3\n228#1:482,2\n228#1:487\n319#1:495\n319#1:496,8\n319#1:513,3\n319#1:522,2\n320#1:535,6\n320#1:550,3\n320#1:559,2\n320#1:564\n322#1:576,6\n322#1:591,3\n322#1:600,2\n322#1:605\n319#1:609\n116#1:620,6\n116#1:635,3\n116#1:644,2\n116#1:649\n228#1:464,9\n228#1:484,3\n319#1:504,9\n319#1:524\n320#1:541,9\n320#1:561,3\n322#1:582,9\n322#1:602,3\n319#1:607,2\n116#1:626,9\n116#1:646,3\n228#1:476,6\n319#1:516,6\n320#1:553,6\n322#1:594,6\n116#1:638,6\n324#1:489,6\n116#1:610\n116#1:611,9\n116#1:650\n288#1:651\n424#1:652\n427#1:653\n430#1:654\n436#1:655\n439#1:656\n444#1:657\n446#1:658\n*E\n"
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

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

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
    sput-object v0, Landroidx/compose/material/af;->a:Landroidx/compose/animation/core/a4;

    .line 17
    const/16 v0, 0x48

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Landroidx/compose/material/af;->b:F

    .line 22
    const/16 v0, 0x38

    .line 24
    int-to-float v0, v0

    .line 25
    sput v0, Landroidx/compose/material/af;->c:F

    .line 27
    const/16 v0, 0x8

    .line 29
    int-to-float v0, v0

    .line 30
    sput v0, Landroidx/compose/material/af;->d:F

    .line 32
    sput v0, Landroidx/compose/material/af;->e:F

    .line 34
    const/16 v0, 0x10

    .line 36
    int-to-float v0, v0

    .line 37
    sput v0, Landroidx/compose/material/af;->f:F

    .line 39
    const/16 v0, 0xe

    .line 41
    int-to-float v0, v0

    .line 42
    sput v0, Landroidx/compose/material/af;->g:F

    .line 44
    const/4 v0, 0x0

    .line 45
    int-to-float v1, v0

    .line 46
    const/16 v5, 0xe

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/layout/ya;->e(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/qa;

    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Landroidx/compose/material/af;->h:Landroidx/compose/foundation/layout/qa;

    .line 58
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/af;->C(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic B(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/af;->E(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final C(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 9

    .prologue
    .line 1
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    div-int/lit8 v0, v0, 0x2

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 16
    move-result v0

    .line 17
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 20
    move-result v2

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 24
    move-result v3

    .line 25
    sub-int/2addr v2, v3

    .line 26
    div-int/lit8 v2, v2, 0x2

    .line 28
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 31
    move-result v1

    .line 32
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 35
    move-result v3

    .line 36
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 39
    move-result v4

    .line 40
    new-instance v6, Landroidx/compose/material/ze;

    .line 42
    invoke-direct {v6, p1, v0, v1}, Landroidx/compose/material/ze;-><init>(Landroidx/compose/ui/layout/t2;II)V

    .line 45
    const/4 v7, 0x4

    .line 46
    const/4 v8, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    move-object v2, p0

    .line 49
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method

.method private static final D(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move-object v0, p3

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
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p1, v1}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 8
    move-result v1

    .line 9
    sget v2, Landroidx/compose/material/af;->f:F

    .line 11
    invoke-interface {p0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v2

    .line 15
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 18
    move-result v4

    .line 19
    sub-int/2addr v4, v1

    .line 20
    sub-int v5, v4, v2

    .line 22
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-static {p1, v1, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 30
    move-result v4

    .line 31
    sget v1, Landroidx/compose/material/af;->g:F

    .line 33
    invoke-interface {p0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 36
    move-result v9

    .line 37
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 40
    move-result v1

    .line 41
    invoke-static {p2, v1, v2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 44
    move-result v1

    .line 45
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 48
    move-result v6

    .line 49
    invoke-static {p2, v6, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 52
    move-result v8

    .line 53
    sub-int/2addr v1, v9

    .line 54
    int-to-float v1, v1

    .line 55
    const/4 v2, 0x1

    .line 56
    int-to-float v2, v2

    .line 57
    sub-float v2, v2, p5

    .line 59
    mul-float/2addr v2, v1

    .line 60
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 63
    move-result v6

    .line 64
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 67
    move-result v10

    .line 68
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 71
    move-result v11

    .line 72
    new-instance v1, Landroidx/compose/material/se;

    .line 74
    move-object v3, p1

    .line 75
    move-object v7, p2

    .line 76
    move/from16 v2, p5

    .line 78
    invoke-direct/range {v1 .. v9}, Landroidx/compose/material/se;-><init>(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;II)V

    .line 81
    const/4 v5, 0x4

    .line 82
    const/4 v6, 0x0

    .line 83
    const/4 v3, 0x0

    .line 84
    move-object v0, p0

    .line 85
    move-object v4, v1

    .line 86
    move v1, v10

    .line 87
    move v2, v11

    .line 88
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 91
    move-result-object v0

    .line 92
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

.method public static synthetic a(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/af;->y(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(JJZLkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/af;->w(JJZLkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material/af;->x(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material/af;->s(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/af;->D(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/af;->r(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/af;->v(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/af;->z(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/af;->F(FLandroidx/compose/ui/layout/t2;IIILandroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/af;->p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/af;->q(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final l(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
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
        endOffset = 0x1e3d
        key = -0x7e253d57
        startOffset = 0x1c85
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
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
    move/from16 v9, p9

    .line 3
    const v0, -0x7e253d57

    .line 6
    move-object/from16 v1, p8

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p10, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v9, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v9, 0x6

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
    or-int/2addr v4, v9

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v9

    .line 42
    :goto_1
    and-int/lit8 v5, v9, 0x30

    .line 44
    if-nez v5, :cond_5

    .line 46
    and-int/lit8 v5, p10, 0x2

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
    and-int/lit16 v7, v9, 0x180

    .line 71
    if-nez v7, :cond_8

    .line 73
    and-int/lit8 v7, p10, 0x4

    .line 75
    if-nez v7, :cond_6

    .line 77
    move-wide/from16 v7, p3

    .line 79
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v10

    .line 83
    if-eqz v10, :cond_7

    .line 85
    const/16 v10, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p3

    .line 90
    :cond_7
    const/16 v10, 0x80

    .line 92
    :goto_4
    or-int/2addr v4, v10

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p3

    .line 96
    :goto_5
    and-int/lit8 v10, p10, 0x8

    .line 98
    if-eqz v10, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move/from16 v11, p5

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v9, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move/from16 v11, p5

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_b

    .line 117
    const/16 v12, 0x800

    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v12, 0x400

    .line 122
    :goto_6
    or-int/2addr v4, v12

    .line 123
    :goto_7
    and-int/lit8 v12, p10, 0x10

    .line 125
    if-eqz v12, :cond_d

    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 129
    :cond_c
    move-object/from16 v13, p6

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v9, 0x6000

    .line 134
    if-nez v13, :cond_c

    .line 136
    move-object/from16 v13, p6

    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 144
    const/16 v14, 0x4000

    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    const/high16 v14, 0x30000

    .line 152
    and-int/2addr v14, v9

    .line 153
    if-nez v14, :cond_10

    .line 155
    move-object/from16 v14, p7

    .line 157
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 160
    move-result v15

    .line 161
    if-eqz v15, :cond_f

    .line 163
    const/high16 v15, 0x20000

    .line 165
    goto :goto_a

    .line 166
    :cond_f
    const/high16 v15, 0x10000

    .line 168
    :goto_a
    or-int/2addr v4, v15

    .line 169
    goto :goto_b

    .line 170
    :cond_10
    move-object/from16 v14, p7

    .line 172
    :goto_b
    const v15, 0x12493

    .line 175
    and-int/2addr v15, v4

    .line 176
    const v0, 0x12492

    .line 179
    if-eq v15, v0, :cond_11

    .line 181
    const/4 v0, 0x1

    .line 182
    goto :goto_c

    .line 183
    :cond_11
    const/4 v0, 0x0

    .line 184
    :goto_c
    and-int/lit8 v15, v4, 0x1

    .line 186
    invoke-interface {v1, v0, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_1d

    .line 192
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 195
    and-int/lit8 v0, v9, 0x1

    .line 197
    const/4 v15, 0x6

    .line 198
    if-eqz v0, :cond_15

    .line 200
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_12

    .line 206
    goto :goto_d

    .line 207
    :cond_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 210
    and-int/lit8 v0, p10, 0x2

    .line 212
    if-eqz v0, :cond_13

    .line 214
    and-int/lit8 v4, v4, -0x71

    .line 216
    :cond_13
    and-int/lit8 v0, p10, 0x4

    .line 218
    if-eqz v0, :cond_14

    .line 220
    and-int/lit16 v4, v4, -0x381

    .line 222
    :cond_14
    move/from16 v16, v11

    .line 224
    move-object/from16 v17, v13

    .line 226
    move v2, v15

    .line 227
    const v0, -0x7e253d57

    .line 230
    move-object v11, v3

    .line 231
    move-wide v12, v5

    .line 232
    move-wide v14, v7

    .line 233
    goto :goto_10

    .line 234
    :cond_15
    :goto_d
    if-eqz v2, :cond_16

    .line 236
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 238
    goto :goto_e

    .line 239
    :cond_16
    move-object v0, v3

    .line 240
    :goto_e
    and-int/lit8 v2, p10, 0x2

    .line 242
    if-eqz v2, :cond_17

    .line 244
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 246
    invoke-virtual {v2, v1, v15}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {v2}, Landroidx/compose/material/a6;->n()J

    .line 253
    move-result-wide v2

    .line 254
    and-int/lit8 v4, v4, -0x71

    .line 256
    move-wide v5, v2

    .line 257
    :cond_17
    and-int/lit8 v2, p10, 0x4

    .line 259
    if-eqz v2, :cond_18

    .line 261
    shr-int/lit8 v2, v4, 0x3

    .line 263
    and-int/lit8 v2, v2, 0xe

    .line 265
    invoke-static {v5, v6, v1, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 268
    move-result-wide v2

    .line 269
    and-int/lit16 v4, v4, -0x381

    .line 271
    move-wide v7, v2

    .line 272
    :cond_18
    if-eqz v10, :cond_19

    .line 274
    sget-object v2, Landroidx/compose/material/oe;->a:Landroidx/compose/material/oe;

    .line 276
    invoke-virtual {v2}, Landroidx/compose/material/oe;->a()F

    .line 279
    move-result v2

    .line 280
    move v11, v2

    .line 281
    :cond_19
    if-eqz v12, :cond_1a

    .line 283
    const/4 v2, 0x0

    .line 284
    move-object/from16 v17, v2

    .line 286
    move-wide v12, v5

    .line 287
    move/from16 v16, v11

    .line 289
    move v2, v15

    .line 290
    move-object v11, v0

    .line 291
    :goto_f
    move-wide v14, v7

    .line 292
    const v0, -0x7e253d57

    .line 295
    goto :goto_10

    .line 296
    :cond_1a
    move/from16 v16, v11

    .line 298
    move-object/from16 v17, v13

    .line 300
    move v2, v15

    .line 301
    move-object v11, v0

    .line 302
    move-wide v12, v5

    .line 303
    goto :goto_f

    .line 304
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 307
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 310
    move-result v3

    .line 311
    if-eqz v3, :cond_1b

    .line 313
    const/4 v3, -0x1

    .line 314
    const-string v5, "androidx.compose.material.NavigationRail (NavigationRail.kt:172)"

    .line 316
    invoke-static {v0, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 319
    :cond_1b
    sget-object v10, Landroidx/compose/material/af;->h:Landroidx/compose/foundation/layout/qa;

    .line 321
    shl-int/lit8 v0, v4, 0x3

    .line 323
    and-int/lit8 v3, v0, 0x70

    .line 325
    or-int/2addr v2, v3

    .line 326
    and-int/lit16 v3, v0, 0x380

    .line 328
    or-int/2addr v2, v3

    .line 329
    and-int/lit16 v3, v0, 0x1c00

    .line 331
    or-int/2addr v2, v3

    .line 332
    const v3, 0xe000

    .line 335
    and-int/2addr v3, v0

    .line 336
    or-int/2addr v2, v3

    .line 337
    const/high16 v3, 0x70000

    .line 339
    and-int/2addr v3, v0

    .line 340
    or-int/2addr v2, v3

    .line 341
    const/high16 v3, 0x380000

    .line 343
    and-int/2addr v0, v3

    .line 344
    or-int v20, v2, v0

    .line 346
    const/16 v21, 0x0

    .line 348
    move-object/from16 v18, p7

    .line 350
    move-object/from16 v19, v1

    .line 352
    invoke-static/range {v10 .. v21}, Landroidx/compose/material/af;->m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 355
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_1c

    .line 361
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 364
    :cond_1c
    move-object v1, v11

    .line 365
    move-wide v2, v12

    .line 366
    move-wide v4, v14

    .line 367
    move/from16 v6, v16

    .line 369
    move-object/from16 v7, v17

    .line 371
    goto :goto_11

    .line 372
    :cond_1d
    move-object/from16 v19, v1

    .line 374
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 377
    move-object v1, v3

    .line 378
    move-wide v2, v5

    .line 379
    move-wide v4, v7

    .line 380
    move v6, v11

    .line 381
    move-object v7, v13

    .line 382
    :goto_11
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 385
    move-result-object v11

    .line 386
    if-eqz v11, :cond_1e

    .line 388
    new-instance v0, Landroidx/compose/material/we;

    .line 390
    move-object/from16 v8, p7

    .line 392
    move/from16 v10, p10

    .line 394
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material/we;-><init>(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V

    .line 397
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 399
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 402
    :cond_1e
    return-void
.end method

.method public static final m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x15d8
        key = -0xa3f3c75
        startOffset = 0x1214
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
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
    move-object/from16 v9, p8

    .line 5
    move/from16 v10, p10

    .line 7
    const v0, -0xa3f3c75

    .line 10
    move-object/from16 v2, p9

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v10, 0x6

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
    or-int/2addr v3, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v10

    .line 32
    :goto_1
    and-int/lit8 v4, p11, 0x2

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
    and-int/lit8 v5, v10, 0x30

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
    and-int/lit16 v6, v10, 0x180

    .line 61
    if-nez v6, :cond_7

    .line 63
    and-int/lit8 v6, p11, 0x4

    .line 65
    if-nez v6, :cond_5

    .line 67
    move-wide/from16 v6, p2

    .line 69
    invoke-interface {v2, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_6

    .line 75
    const/16 v8, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-wide/from16 v6, p2

    .line 80
    :cond_6
    const/16 v8, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v8

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-wide/from16 v6, p2

    .line 86
    :goto_5
    and-int/lit16 v8, v10, 0xc00

    .line 88
    if-nez v8, :cond_9

    .line 90
    and-int/lit8 v8, p11, 0x8

    .line 92
    move-wide/from16 v11, p4

    .line 94
    if-nez v8, :cond_8

    .line 96
    invoke-interface {v2, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 99
    move-result v8

    .line 100
    if-eqz v8, :cond_8

    .line 102
    const/16 v8, 0x800

    .line 104
    goto :goto_6

    .line 105
    :cond_8
    const/16 v8, 0x400

    .line 107
    :goto_6
    or-int/2addr v3, v8

    .line 108
    goto :goto_7

    .line 109
    :cond_9
    move-wide/from16 v11, p4

    .line 111
    :goto_7
    and-int/lit8 v8, p11, 0x10

    .line 113
    if-eqz v8, :cond_b

    .line 115
    or-int/lit16 v3, v3, 0x6000

    .line 117
    :cond_a
    move/from16 v13, p6

    .line 119
    goto :goto_9

    .line 120
    :cond_b
    and-int/lit16 v13, v10, 0x6000

    .line 122
    if-nez v13, :cond_a

    .line 124
    move/from16 v13, p6

    .line 126
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 129
    move-result v14

    .line 130
    if-eqz v14, :cond_c

    .line 132
    const/16 v14, 0x4000

    .line 134
    goto :goto_8

    .line 135
    :cond_c
    const/16 v14, 0x2000

    .line 137
    :goto_8
    or-int/2addr v3, v14

    .line 138
    :goto_9
    and-int/lit8 v14, p11, 0x20

    .line 140
    const/high16 v15, 0x30000

    .line 142
    if-eqz v14, :cond_e

    .line 144
    or-int/2addr v3, v15

    .line 145
    :cond_d
    move-object/from16 v15, p7

    .line 147
    goto :goto_b

    .line 148
    :cond_e
    and-int/2addr v15, v10

    .line 149
    if-nez v15, :cond_d

    .line 151
    move-object/from16 v15, p7

    .line 153
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 156
    move-result v16

    .line 157
    if-eqz v16, :cond_f

    .line 159
    const/high16 v16, 0x20000

    .line 161
    goto :goto_a

    .line 162
    :cond_f
    const/high16 v16, 0x10000

    .line 164
    :goto_a
    or-int v3, v3, v16

    .line 166
    :goto_b
    const/high16 v16, 0x180000

    .line 168
    and-int v17, v10, v16

    .line 170
    if-nez v17, :cond_11

    .line 172
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 175
    move-result v17

    .line 176
    if-eqz v17, :cond_10

    .line 178
    const/high16 v17, 0x100000

    .line 180
    goto :goto_c

    .line 181
    :cond_10
    const/high16 v17, 0x80000

    .line 183
    :goto_c
    or-int v3, v3, v17

    .line 185
    :cond_11
    const v17, 0x92493

    .line 188
    and-int v0, v3, v17

    .line 190
    move/from16 p9, v4

    .line 192
    const v4, 0x92492

    .line 195
    const/4 v5, 0x1

    .line 196
    if-eq v0, v4, :cond_12

    .line 198
    move v0, v5

    .line 199
    goto :goto_d

    .line 200
    :cond_12
    const/4 v0, 0x0

    .line 201
    :goto_d
    and-int/lit8 v4, v3, 0x1

    .line 203
    invoke-interface {v2, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_1e

    .line 209
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 212
    and-int/lit8 v0, v10, 0x1

    .line 214
    if-eqz v0, :cond_16

    .line 216
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_13

    .line 222
    goto :goto_e

    .line 223
    :cond_13
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 226
    and-int/lit8 v0, p11, 0x4

    .line 228
    if-eqz v0, :cond_14

    .line 230
    and-int/lit16 v3, v3, -0x381

    .line 232
    :cond_14
    and-int/lit8 v0, p11, 0x8

    .line 234
    if-eqz v0, :cond_15

    .line 236
    and-int/lit16 v3, v3, -0x1c01

    .line 238
    :cond_15
    move/from16 v18, v13

    .line 240
    move-object v8, v15

    .line 241
    move/from16 v4, v16

    .line 243
    const v0, -0xa3f3c75

    .line 246
    move-wide v13, v6

    .line 247
    move-wide v15, v11

    .line 248
    move-object/from16 v11, p1

    .line 250
    goto :goto_12

    .line 251
    :cond_16
    :goto_e
    if-eqz p9, :cond_17

    .line 253
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 255
    goto :goto_f

    .line 256
    :cond_17
    move-object/from16 v0, p1

    .line 258
    :goto_f
    and-int/lit8 v4, p11, 0x4

    .line 260
    if-eqz v4, :cond_18

    .line 262
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 264
    const/4 v6, 0x6

    .line 265
    invoke-virtual {v4, v2, v6}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v4}, Landroidx/compose/material/a6;->n()J

    .line 272
    move-result-wide v6

    .line 273
    and-int/lit16 v3, v3, -0x381

    .line 275
    :cond_18
    and-int/lit8 v4, p11, 0x8

    .line 277
    if-eqz v4, :cond_19

    .line 279
    shr-int/lit8 v4, v3, 0x6

    .line 281
    and-int/lit8 v4, v4, 0xe

    .line 283
    invoke-static {v6, v7, v2, v4}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 286
    move-result-wide v11

    .line 287
    and-int/lit16 v3, v3, -0x1c01

    .line 289
    :cond_19
    if-eqz v8, :cond_1a

    .line 291
    sget-object v4, Landroidx/compose/material/oe;->a:Landroidx/compose/material/oe;

    .line 293
    invoke-virtual {v4}, Landroidx/compose/material/oe;->a()F

    .line 296
    move-result v4

    .line 297
    goto :goto_10

    .line 298
    :cond_1a
    move v4, v13

    .line 299
    :goto_10
    if-eqz v14, :cond_1b

    .line 301
    const/4 v8, 0x0

    .line 302
    move/from16 v18, v4

    .line 304
    move-wide v13, v6

    .line 305
    :goto_11
    move/from16 v4, v16

    .line 307
    move-wide v15, v11

    .line 308
    move-object v11, v0

    .line 309
    const v0, -0xa3f3c75

    .line 312
    goto :goto_12

    .line 313
    :cond_1b
    move/from16 v18, v4

    .line 315
    move-wide v13, v6

    .line 316
    move-object v8, v15

    .line 317
    goto :goto_11

    .line 318
    :goto_12
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 321
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 324
    move-result v6

    .line 325
    if-eqz v6, :cond_1c

    .line 327
    const/4 v6, -0x1

    .line 328
    const-string v7, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)"

    .line 330
    invoke-static {v0, v3, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 333
    :cond_1c
    new-instance v0, Landroidx/compose/material/xe;

    .line 335
    invoke-direct {v0, v1, v8, v9}, Landroidx/compose/material/xe;-><init>(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V

    .line 338
    const/16 v6, 0x36

    .line 340
    const v7, 0x15d133c7

    .line 343
    invoke-static {v7, v5, v0, v2, v6}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 346
    move-result-object v19

    .line 347
    shr-int/lit8 v0, v3, 0x3

    .line 349
    and-int/lit8 v0, v0, 0xe

    .line 351
    or-int/2addr v0, v4

    .line 352
    and-int/lit16 v4, v3, 0x380

    .line 354
    or-int/2addr v0, v4

    .line 355
    and-int/lit16 v4, v3, 0x1c00

    .line 357
    or-int/2addr v0, v4

    .line 358
    const/high16 v4, 0x70000

    .line 360
    shl-int/lit8 v3, v3, 0x3

    .line 362
    and-int/2addr v3, v4

    .line 363
    or-int v21, v0, v3

    .line 365
    const/4 v12, 0x0

    .line 366
    const/16 v17, 0x0

    .line 368
    const/16 v22, 0x12

    .line 370
    move-object/from16 v20, v2

    .line 372
    invoke-static/range {v11 .. v22}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 375
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_1d

    .line 381
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 384
    :cond_1d
    move-object v2, v11

    .line 385
    move-wide v3, v13

    .line 386
    move-wide v5, v15

    .line 387
    move/from16 v7, v18

    .line 389
    goto :goto_13

    .line 390
    :cond_1e
    move-object/from16 v20, v2

    .line 392
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 395
    move-object/from16 v2, p1

    .line 397
    move-wide v3, v6

    .line 398
    move-wide v5, v11

    .line 399
    move v7, v13

    .line 400
    move-object v8, v15

    .line 401
    :goto_13
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 404
    move-result-object v12

    .line 405
    if-eqz v12, :cond_1f

    .line 407
    new-instance v0, Landroidx/compose/material/ye;

    .line 409
    move/from16 v11, p11

    .line 411
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/ye;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V

    .line 414
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 416
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 419
    :cond_1f
    return-void
.end method

.method public static final n(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V
    .locals 26
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2c12
        key = 0x4fb0ec3
        startOffset = 0x23c9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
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
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v3, p2

    .line 3
    move/from16 v13, p13

    .line 5
    move/from16 v14, p14

    .line 7
    const v0, 0x4fb0ec3

    .line 10
    move-object/from16 v1, p12

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v2, v13, 0x6

    .line 18
    if-nez v2, :cond_1

    .line 20
    move/from16 v2, p0

    .line 22
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 28
    const/4 v4, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v4, 0x2

    .line 31
    :goto_0
    or-int/2addr v4, v13

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move/from16 v2, p0

    .line 35
    move v4, v13

    .line 36
    :goto_1
    and-int/lit8 v5, v13, 0x30

    .line 38
    if-nez v5, :cond_3

    .line 40
    move-object/from16 v5, p1

    .line 42
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_2

    .line 48
    const/16 v6, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v6, 0x10

    .line 53
    :goto_2
    or-int/2addr v4, v6

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move-object/from16 v5, p1

    .line 57
    :goto_3
    and-int/lit16 v6, v13, 0x180

    .line 59
    if-nez v6, :cond_5

    .line 61
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 64
    move-result v6

    .line 65
    if-eqz v6, :cond_4

    .line 67
    const/16 v6, 0x100

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v6, 0x80

    .line 72
    :goto_4
    or-int/2addr v4, v6

    .line 73
    :cond_5
    and-int/lit8 v6, v14, 0x8

    .line 75
    if-eqz v6, :cond_7

    .line 77
    or-int/lit16 v4, v4, 0xc00

    .line 79
    :cond_6
    move-object/from16 v7, p3

    .line 81
    goto :goto_6

    .line 82
    :cond_7
    and-int/lit16 v7, v13, 0xc00

    .line 84
    if-nez v7, :cond_6

    .line 86
    move-object/from16 v7, p3

    .line 88
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_8

    .line 94
    const/16 v8, 0x800

    .line 96
    goto :goto_5

    .line 97
    :cond_8
    const/16 v8, 0x400

    .line 99
    :goto_5
    or-int/2addr v4, v8

    .line 100
    :goto_6
    and-int/lit8 v8, v14, 0x10

    .line 102
    if-eqz v8, :cond_a

    .line 104
    or-int/lit16 v4, v4, 0x6000

    .line 106
    :cond_9
    move/from16 v9, p4

    .line 108
    goto :goto_8

    .line 109
    :cond_a
    and-int/lit16 v9, v13, 0x6000

    .line 111
    if-nez v9, :cond_9

    .line 113
    move/from16 v9, p4

    .line 115
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 118
    move-result v10

    .line 119
    if-eqz v10, :cond_b

    .line 121
    const/16 v10, 0x4000

    .line 123
    goto :goto_7

    .line 124
    :cond_b
    const/16 v10, 0x2000

    .line 126
    :goto_7
    or-int/2addr v4, v10

    .line 127
    :goto_8
    and-int/lit8 v10, v14, 0x20

    .line 129
    const/high16 v11, 0x30000

    .line 131
    if-eqz v10, :cond_d

    .line 133
    or-int/2addr v4, v11

    .line 134
    :cond_c
    move-object/from16 v11, p5

    .line 136
    goto :goto_a

    .line 137
    :cond_d
    and-int/2addr v11, v13

    .line 138
    if-nez v11, :cond_c

    .line 140
    move-object/from16 v11, p5

    .line 142
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 145
    move-result v12

    .line 146
    if-eqz v12, :cond_e

    .line 148
    const/high16 v12, 0x20000

    .line 150
    goto :goto_9

    .line 151
    :cond_e
    const/high16 v12, 0x10000

    .line 153
    :goto_9
    or-int/2addr v4, v12

    .line 154
    :goto_a
    and-int/lit8 v12, v14, 0x40

    .line 156
    const/high16 v15, 0x180000

    .line 158
    if-eqz v12, :cond_10

    .line 160
    or-int/2addr v4, v15

    .line 161
    :cond_f
    move/from16 v15, p6

    .line 163
    goto :goto_c

    .line 164
    :cond_10
    and-int/2addr v15, v13

    .line 165
    if-nez v15, :cond_f

    .line 167
    move/from16 v15, p6

    .line 169
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 172
    move-result v16

    .line 173
    if-eqz v16, :cond_11

    .line 175
    const/high16 v16, 0x100000

    .line 177
    goto :goto_b

    .line 178
    :cond_11
    const/high16 v16, 0x80000

    .line 180
    :goto_b
    or-int v4, v4, v16

    .line 182
    :goto_c
    and-int/lit16 v0, v14, 0x80

    .line 184
    const/high16 v17, 0xc00000

    .line 186
    if-eqz v0, :cond_13

    .line 188
    or-int v4, v4, v17

    .line 190
    :cond_12
    move/from16 v17, v0

    .line 192
    move-object/from16 v0, p7

    .line 194
    goto :goto_e

    .line 195
    :cond_13
    and-int v17, v13, v17

    .line 197
    if-nez v17, :cond_12

    .line 199
    move/from16 v17, v0

    .line 201
    move-object/from16 v0, p7

    .line 203
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 206
    move-result v18

    .line 207
    if-eqz v18, :cond_14

    .line 209
    const/high16 v18, 0x800000

    .line 211
    goto :goto_d

    .line 212
    :cond_14
    const/high16 v18, 0x400000

    .line 214
    :goto_d
    or-int v4, v4, v18

    .line 216
    :goto_e
    const/high16 v18, 0x6000000

    .line 218
    and-int v18, v13, v18

    .line 220
    if-nez v18, :cond_16

    .line 222
    and-int/lit16 v0, v14, 0x100

    .line 224
    move/from16 p12, v4

    .line 226
    move-wide/from16 v4, p8

    .line 228
    if-nez v0, :cond_15

    .line 230
    invoke-interface {v1, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_15

    .line 236
    const/high16 v0, 0x4000000

    .line 238
    goto :goto_f

    .line 239
    :cond_15
    const/high16 v0, 0x2000000

    .line 241
    :goto_f
    or-int v0, p12, v0

    .line 243
    goto :goto_10

    .line 244
    :cond_16
    move/from16 p12, v4

    .line 246
    move-wide/from16 v4, p8

    .line 248
    move/from16 v0, p12

    .line 250
    :goto_10
    const/high16 v18, 0x30000000

    .line 252
    and-int v18, v13, v18

    .line 254
    if-nez v18, :cond_18

    .line 256
    move/from16 p12, v0

    .line 258
    and-int/lit16 v0, v14, 0x200

    .line 260
    move-wide/from16 v4, p10

    .line 262
    if-nez v0, :cond_17

    .line 264
    invoke-interface {v1, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 267
    move-result v0

    .line 268
    if-eqz v0, :cond_17

    .line 270
    const/high16 v0, 0x20000000

    .line 272
    goto :goto_11

    .line 273
    :cond_17
    const/high16 v0, 0x10000000

    .line 275
    :goto_11
    or-int v0, p12, v0

    .line 277
    goto :goto_12

    .line 278
    :cond_18
    move-wide/from16 v4, p10

    .line 280
    move/from16 p12, v0

    .line 282
    :goto_12
    const v18, 0x12492493

    .line 285
    move/from16 p12, v0

    .line 287
    and-int v0, p12, v18

    .line 289
    const v2, 0x12492492

    .line 292
    const/4 v4, 0x0

    .line 293
    if-eq v0, v2, :cond_19

    .line 295
    const/4 v0, 0x1

    .line 296
    goto :goto_13

    .line 297
    :cond_19
    move v0, v4

    .line 298
    :goto_13
    and-int/lit8 v2, p12, 0x1

    .line 300
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 303
    move-result v0

    .line 304
    if-eqz v0, :cond_2d

    .line 306
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 309
    and-int/lit8 v0, v13, 0x1

    .line 311
    const/4 v5, 0x6

    .line 312
    const v19, -0x70000001

    .line 315
    const v20, -0xe000001

    .line 318
    if-eqz v0, :cond_1d

    .line 320
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 323
    move-result v0

    .line 324
    if-eqz v0, :cond_1a

    .line 326
    goto :goto_15

    .line 327
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 330
    and-int/lit16 v0, v14, 0x100

    .line 332
    if-eqz v0, :cond_1b

    .line 334
    and-int v0, p12, v20

    .line 336
    goto :goto_14

    .line 337
    :cond_1b
    move/from16 v0, p12

    .line 339
    :goto_14
    and-int/lit16 v6, v14, 0x200

    .line 341
    if-eqz v6, :cond_1c

    .line 343
    and-int v0, v0, v19

    .line 345
    :cond_1c
    move-wide/from16 v21, p8

    .line 347
    move-wide/from16 v23, p10

    .line 349
    move v6, v0

    .line 350
    move-object/from16 v0, p7

    .line 352
    goto :goto_18

    .line 353
    :cond_1d
    :goto_15
    if-eqz v6, :cond_1e

    .line 355
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 357
    move-object v7, v0

    .line 358
    :cond_1e
    if-eqz v8, :cond_1f

    .line 360
    const/4 v9, 0x1

    .line 361
    :cond_1f
    if-eqz v10, :cond_20

    .line 363
    const/4 v11, 0x0

    .line 364
    :cond_20
    if-eqz v12, :cond_21

    .line 366
    const/4 v15, 0x1

    .line 367
    :cond_21
    if-eqz v17, :cond_22

    .line 369
    const/4 v0, 0x0

    .line 370
    goto :goto_16

    .line 371
    :cond_22
    move-object/from16 v0, p7

    .line 373
    :goto_16
    and-int/lit16 v6, v14, 0x100

    .line 375
    if-eqz v6, :cond_23

    .line 377
    sget-object v6, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 379
    invoke-virtual {v6, v1, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 382
    move-result-object v6

    .line 383
    invoke-virtual {v6}, Landroidx/compose/material/a6;->j()J

    .line 386
    move-result-wide v21

    .line 387
    and-int v6, p12, v20

    .line 389
    goto :goto_17

    .line 390
    :cond_23
    move-wide/from16 v21, p8

    .line 392
    move/from16 v6, p12

    .line 394
    :goto_17
    and-int/lit16 v8, v14, 0x200

    .line 396
    if-eqz v8, :cond_24

    .line 398
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 401
    move-result-object v8

    .line 402
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 405
    move-result-object v8

    .line 406
    check-cast v8, Landroidx/compose/ui/graphics/h2;

    .line 408
    invoke-virtual {v8}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 411
    move-result-wide v23

    .line 412
    sget-object v8, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 414
    invoke-virtual {v8, v1, v5}, Landroidx/compose/material/a7;->d(Landroidx/compose/runtime/h0;I)F

    .line 417
    move-result v8

    .line 418
    const/4 v10, 0x0

    .line 419
    const/4 v12, 0x0

    .line 420
    const/16 v17, 0x0

    .line 422
    const/16 v20, 0xe

    .line 424
    const/16 v25, 0x0

    .line 426
    move/from16 p5, v8

    .line 428
    move/from16 p7, v10

    .line 430
    move/from16 p8, v12

    .line 432
    move/from16 p6, v17

    .line 434
    move/from16 p9, v20

    .line 436
    move-wide/from16 p3, v23

    .line 438
    move-object/from16 p10, v25

    .line 440
    invoke-static/range {p3 .. p10}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 443
    move-result-wide v23

    .line 444
    and-int v6, v6, v19

    .line 446
    goto :goto_18

    .line 447
    :cond_24
    move-wide/from16 v23, p10

    .line 449
    :goto_18
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 452
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 455
    move-result v8

    .line 456
    if-eqz v8, :cond_25

    .line 458
    const/4 v8, -0x1

    .line 459
    const-string v10, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:211)"

    .line 461
    const v12, 0x4fb0ec3

    .line 464
    invoke-static {v12, v6, v8, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 467
    :cond_25
    const/16 v8, 0x36

    .line 469
    if-nez v11, :cond_26

    .line 471
    const v10, -0x641cebb2

    .line 474
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 477
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 480
    const/16 p12, 0x0

    .line 482
    const/4 v10, 0x0

    .line 483
    goto :goto_19

    .line 484
    :cond_26
    const v10, -0x641cebb1

    .line 487
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->N(I)V

    .line 490
    new-instance v10, Landroidx/compose/material/te;

    .line 492
    invoke-direct {v10, v11}, Landroidx/compose/material/te;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 495
    const v12, -0x28363191

    .line 498
    const/16 p12, 0x0

    .line 500
    const/4 v2, 0x1

    .line 501
    invoke-static {v12, v2, v10, v1, v8}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 504
    move-result-object v10

    .line 505
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 508
    :goto_19
    if-nez v11, :cond_27

    .line 510
    sget v2, Landroidx/compose/material/af;->c:F

    .line 512
    goto :goto_1a

    .line 513
    :cond_27
    sget v2, Landroidx/compose/material/af;->b:F

    .line 515
    :goto_1a
    const/4 v12, 0x0

    .line 516
    const/16 v16, 0x0

    .line 518
    const/16 v17, 0x2

    .line 520
    const/16 v19, 0x0

    .line 522
    move/from16 p3, v12

    .line 524
    move/from16 p4, v16

    .line 526
    move/from16 p7, v17

    .line 528
    move-object/from16 p8, v19

    .line 530
    move-wide/from16 p5, v21

    .line 532
    invoke-static/range {p3 .. p8}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 535
    move-result-object v12

    .line 536
    sget-object v16, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 538
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 541
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 544
    move-result v16

    .line 545
    invoke-static/range {v16 .. v16}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 548
    move-result-object v16

    .line 549
    move/from16 p4, p0

    .line 551
    move-object/from16 p9, p1

    .line 553
    move-object/from16 p5, v0

    .line 555
    move-object/from16 p3, v7

    .line 557
    move/from16 p7, v9

    .line 559
    move-object/from16 p6, v12

    .line 561
    move-object/from16 p8, v16

    .line 563
    invoke-static/range {p3 .. p9}, Landroidx/compose/foundation/selection/e;->b(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 566
    move-result-object v0

    .line 567
    move-object/from16 v9, p5

    .line 569
    move/from16 v12, p7

    .line 571
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 574
    move-result-object v0

    .line 575
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 577
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 580
    move-result-object v2

    .line 581
    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 584
    move-result-object v2

    .line 585
    invoke-static {v1, v4}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 588
    move-result v4

    .line 589
    move/from16 v16, v5

    .line 591
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 594
    move-result-object v5

    .line 595
    invoke-static {v1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 598
    move-result-object v0

    .line 599
    sget-object v8, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 601
    move/from16 v17, v6

    .line 603
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 606
    move-result-object v6

    .line 607
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 610
    move-result-object v19

    .line 611
    if-eqz v19, :cond_2c

    .line 613
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 616
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 619
    move-result v19

    .line 620
    if-eqz v19, :cond_28

    .line 622
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 625
    goto :goto_1b

    .line 626
    :cond_28
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 629
    :goto_1b
    invoke-static {v8, v1, v2, v1, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 632
    move-result-object v2

    .line 633
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 636
    move-result v5

    .line 637
    if-nez v5, :cond_29

    .line 639
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 642
    move-result-object v5

    .line 643
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 646
    move-result-object v6

    .line 647
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 650
    move-result v5

    .line 651
    if-nez v5, :cond_2a

    .line 653
    :cond_29
    invoke-static {v4, v1, v4, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 656
    :cond_2a
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 659
    move-result-object v2

    .line 660
    invoke-static {v1, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 663
    new-instance v0, Landroidx/compose/material/ue;

    .line 665
    invoke-direct {v0, v15, v3, v10}, Landroidx/compose/material/ue;-><init>(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 668
    const v2, 0x12eba078

    .line 671
    const/4 v4, 0x1

    .line 672
    const/16 v5, 0x36

    .line 674
    invoke-static {v2, v4, v0, v1, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 677
    move-result-object v0

    .line 678
    shr-int/lit8 v2, v17, 0x18

    .line 680
    and-int/lit8 v4, v2, 0xe

    .line 682
    or-int/lit16 v4, v4, 0xc00

    .line 684
    and-int/lit8 v2, v2, 0x70

    .line 686
    or-int/2addr v2, v4

    .line 687
    shl-int/lit8 v4, v17, 0x6

    .line 689
    and-int/lit16 v4, v4, 0x380

    .line 691
    or-int/2addr v2, v4

    .line 692
    move/from16 p7, p0

    .line 694
    move-object/from16 p8, v0

    .line 696
    move-object/from16 p9, v1

    .line 698
    move/from16 p10, v2

    .line 700
    move-wide/from16 p3, v21

    .line 702
    move-wide/from16 p5, v23

    .line 704
    invoke-static/range {p3 .. p10}, Landroidx/compose/material/af;->t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 707
    move-object/from16 v0, p9

    .line 709
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 712
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 715
    move-result v1

    .line 716
    if-eqz v1, :cond_2b

    .line 718
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 721
    :cond_2b
    move-object v8, v9

    .line 722
    move-object v6, v11

    .line 723
    move v5, v12

    .line 724
    move-wide/from16 v9, v21

    .line 726
    move-wide/from16 v11, v23

    .line 728
    :goto_1c
    move-object v4, v7

    .line 729
    move v7, v15

    .line 730
    goto :goto_1d

    .line 731
    :cond_2c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 734
    throw p12

    .line 735
    :cond_2d
    move-object v0, v1

    .line 736
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 739
    move-object/from16 v8, p7

    .line 741
    move v5, v9

    .line 742
    move-object v6, v11

    .line 743
    move-wide/from16 v9, p8

    .line 745
    move-wide/from16 v11, p10

    .line 747
    goto :goto_1c

    .line 748
    :goto_1d
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 751
    move-result-object v15

    .line 752
    if-eqz v15, :cond_2e

    .line 754
    new-instance v0, Landroidx/compose/material/ve;

    .line 756
    move/from16 v1, p0

    .line 758
    move-object/from16 v2, p1

    .line 760
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material/ve;-><init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJII)V

    .line 763
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 765
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 768
    :cond_2e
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
        endOffset = 0x3a00
        key = -0x4c1b8e4e
        startOffset = 0x34d6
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
    const v4, -0x4c1b8e4e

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
    and-int/lit8 v7, v3, 0x30

    .line 36
    const/16 v8, 0x20

    .line 38
    if-nez v7, :cond_3

    .line 40
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_2

    .line 46
    move v7, v8

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v7, 0x10

    .line 50
    :goto_2
    or-int/2addr v6, v7

    .line 51
    :cond_3
    and-int/lit16 v7, v3, 0x180

    .line 53
    const/16 v9, 0x100

    .line 55
    if-nez v7, :cond_5

    .line 57
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_4

    .line 63
    move v7, v9

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v7, 0x80

    .line 67
    :goto_3
    or-int/2addr v6, v7

    .line 68
    :cond_5
    and-int/lit16 v7, v6, 0x93

    .line 70
    const/4 v10, 0x1

    .line 71
    const/16 v11, 0x92

    .line 73
    const/4 v12, 0x0

    .line 74
    if-eq v7, v11, :cond_6

    .line 76
    move v7, v10

    .line 77
    goto :goto_4

    .line 78
    :cond_6
    move v7, v12

    .line 79
    :goto_4
    and-int/lit8 v11, v6, 0x1

    .line 81
    invoke-interface {v5, v7, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_19

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result v7

    .line 91
    if-eqz v7, :cond_7

    .line 93
    const/4 v7, -0x1

    .line 94
    const-string v11, "androidx.compose.material.NavigationRailItemBaselineLayout (NavigationRail.kt:317)"

    .line 96
    invoke-static {v4, v6, v7, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 99
    :cond_7
    and-int/lit8 v4, v6, 0x70

    .line 101
    if-ne v4, v8, :cond_8

    .line 103
    move v4, v10

    .line 104
    goto :goto_5

    .line 105
    :cond_8
    move v4, v12

    .line 106
    :goto_5
    and-int/lit16 v7, v6, 0x380

    .line 108
    if-ne v7, v9, :cond_9

    .line 110
    goto :goto_6

    .line 111
    :cond_9
    move v10, v12

    .line 112
    :goto_6
    or-int/2addr v4, v10

    .line 113
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 116
    move-result-object v7

    .line 117
    if-nez v4, :cond_a

    .line 119
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 121
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 124
    move-result-object v4

    .line 125
    if-ne v7, v4, :cond_b

    .line 127
    :cond_a
    new-instance v7, Landroidx/compose/material/af$a;

    .line 129
    invoke-direct {v7, v1, v2}, Landroidx/compose/material/af$a;-><init>(Lkotlin/jvm/functions/Function2;F)V

    .line 132
    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 135
    :cond_b
    check-cast v7, Landroidx/compose/ui/layout/f1;

    .line 137
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 139
    invoke-static {v5, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 142
    move-result v8

    .line 143
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 146
    move-result-object v9

    .line 147
    invoke-static {v5, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 150
    move-result-object v10

    .line 151
    sget-object v11, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 153
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 156
    move-result-object v13

    .line 157
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 160
    move-result-object v14

    .line 161
    const/4 v15, 0x0

    .line 162
    if-eqz v14, :cond_18

    .line 164
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->A()V

    .line 167
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 170
    move-result v14

    .line 171
    if-eqz v14, :cond_c

    .line 173
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 176
    goto :goto_7

    .line 177
    :cond_c
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 180
    :goto_7
    invoke-static {v11, v5, v7, v5, v9}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 183
    move-result-object v7

    .line 184
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 187
    move-result v9

    .line 188
    if-nez v9, :cond_d

    .line 190
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 193
    move-result-object v9

    .line 194
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    move-result-object v13

    .line 198
    invoke-static {v9, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    move-result v9

    .line 202
    if-nez v9, :cond_e

    .line 204
    :cond_d
    invoke-static {v8, v5, v8, v7}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 207
    :cond_e
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 210
    move-result-object v7

    .line 211
    invoke-static {v5, v10, v7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 214
    const-string v7, "icon"

    .line 216
    invoke-static {v4, v7}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 219
    move-result-object v7

    .line 220
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 222
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 225
    move-result-object v9

    .line 226
    invoke-static {v9, v12}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 229
    move-result-object v9

    .line 230
    invoke-static {v5, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 233
    move-result v10

    .line 234
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 237
    move-result-object v13

    .line 238
    invoke-static {v5, v7}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 241
    move-result-object v7

    .line 242
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 245
    move-result-object v14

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
    invoke-interface {v5, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 264
    goto :goto_8

    .line 265
    :cond_f
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 268
    :goto_8
    invoke-static {v11, v5, v9, v5, v13}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 271
    move-result-object v9

    .line 272
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 275
    move-result v13

    .line 276
    if-nez v13, :cond_10

    .line 278
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 281
    move-result-object v13

    .line 282
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    move-result-object v14

    .line 286
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 289
    move-result v13

    .line 290
    if-nez v13, :cond_11

    .line 292
    :cond_10
    invoke-static {v10, v5, v10, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 295
    :cond_11
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 298
    move-result-object v9

    .line 299
    invoke-static {v5, v7, v9}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 302
    and-int/lit8 v7, v6, 0xe

    .line 304
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 307
    move-result-object v7

    .line 308
    invoke-interface {v0, v5, v7}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 311
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->y()V

    .line 314
    if-eqz v1, :cond_16

    .line 316
    const v7, -0x462af881

    .line 319
    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 322
    const-string v7, "label"

    .line 324
    invoke-static {v4, v7}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 327
    move-result-object v4

    .line 328
    invoke-static {v4, v2}, Landroidx/compose/ui/draw/a;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 331
    move-result-object v4

    .line 332
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 335
    move-result-object v7

    .line 336
    invoke-static {v7, v12}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 339
    move-result-object v7

    .line 340
    invoke-static {v5, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 343
    move-result v8

    .line 344
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 347
    move-result-object v9

    .line 348
    invoke-static {v5, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 351
    move-result-object v4

    .line 352
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 355
    move-result-object v10

    .line 356
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 359
    move-result-object v12

    .line 360
    if-eqz v12, :cond_15

    .line 362
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->A()V

    .line 365
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 368
    move-result v12

    .line 369
    if-eqz v12, :cond_12

    .line 371
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 374
    goto :goto_9

    .line 375
    :cond_12
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->v()V

    .line 378
    :goto_9
    invoke-static {v11, v5, v7, v5, v9}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 381
    move-result-object v7

    .line 382
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 385
    move-result v9

    .line 386
    if-nez v9, :cond_13

    .line 388
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 391
    move-result-object v9

    .line 392
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 395
    move-result-object v10

    .line 396
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    move-result v9

    .line 400
    if-nez v9, :cond_14

    .line 402
    :cond_13
    invoke-static {v8, v5, v8, v7}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 405
    :cond_14
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 408
    move-result-object v7

    .line 409
    invoke-static {v5, v4, v7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 412
    shr-int/lit8 v4, v6, 0x3

    .line 414
    and-int/lit8 v4, v4, 0xe

    .line 416
    invoke-static {v4, v1, v5}, Landroidx/compose/foundation/text/contextmenu/internal/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)V

    .line 419
    goto :goto_a

    .line 420
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 423
    throw v15

    .line 424
    :cond_16
    const v4, -0x46297219

    .line 427
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 430
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 433
    :goto_a
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->y()V

    .line 436
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 439
    move-result v4

    .line 440
    if-eqz v4, :cond_1a

    .line 442
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 445
    goto :goto_b

    .line 446
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 449
    throw v15

    .line 450
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 453
    throw v15

    .line 454
    :cond_19
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 457
    :cond_1a
    :goto_b
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 460
    move-result-object v4

    .line 461
    if-eqz v4, :cond_1b

    .line 463
    new-instance v5, Landroidx/compose/material/qe;

    .line 465
    invoke-direct {v5, v0, v1, v2, v3}, Landroidx/compose/material/qe;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FI)V

    .line 468
    check-cast v4, Landroidx/compose/runtime/m6;

    .line 470
    invoke-virtual {v4, v5}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 473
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
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/material/af;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final q(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 37
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x26a9
        key = -0x28363191
        startOffset = 0x2601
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
    const-string v3, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)"

    .line 31
    const v5, -0x28363191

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
        endOffset = 0x2c0a
        key = 0x12eba078
        startOffset = 0x2adb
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
    const-string v1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:242)"

    .line 42
    const v3, 0x12eba078

    .line 45
    invoke-static {v3, p5, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 48
    :cond_3
    if-eqz p0, :cond_4

    .line 50
    const/high16 p3, 0x3f800000    # 1.0f

    .line 52
    :cond_4
    invoke-static {p1, p2, p3, p4, v2}, Landroidx/compose/material/af;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V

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

.method private static final s(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    move/from16 v1, p0

    .line 9
    move-object/from16 v2, p1

    .line 11
    move-object/from16 v3, p2

    .line 13
    move-object/from16 v4, p3

    .line 15
    move/from16 v5, p4

    .line 17
    move-object/from16 v6, p5

    .line 19
    move/from16 v7, p6

    .line 21
    move-object/from16 v8, p7

    .line 23
    move-wide/from16 v9, p8

    .line 25
    move-wide/from16 v11, p10

    .line 27
    move/from16 v15, p13

    .line 29
    move-object/from16 v13, p14

    .line 31
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/af;->n(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJLandroidx/compose/runtime/h0;II)V

    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object v0
.end method

.method private static final t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
    .locals 22
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x32fe
        key = 0x85dabc1
        startOffset = 0x30a4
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
    const v0, 0x85dabc1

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
    const-string v10, "androidx.compose.material.NavigationRailTransition (NavigationRail.kt:285)"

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
    sget-object v9, Landroidx/compose/material/af;->a:Landroidx/compose/animation/core/a4;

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
    invoke-static {v8}, Landroidx/compose/material/af;->u(Landroidx/compose/runtime/d9;)F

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
    new-instance v10, Landroidx/compose/material/pe;

    .line 194
    invoke-direct {v10, v6, v8}, Landroidx/compose/material/pe;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/d9;)V

    .line 197
    const/16 v8, 0x36

    .line 199
    const v11, 0x4f47af01    # 3.350135E9f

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
    new-instance v0, Landroidx/compose/material/re;

    .line 234
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/re;-><init>(JJZLkotlin/jvm/functions/Function3;I)V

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
        endOffset = 0x32fc
        key = 0x4f47af01
        startOffset = 0x32d2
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
    const-string v1, "androidx.compose.material.NavigationRailTransition.<anonymous> (NavigationRail.kt:298)"

    .line 27
    const v3, 0x4f47af01    # 3.350135E9f

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {p1}, Landroidx/compose/material/af;->u(Landroidx/compose/runtime/d9;)F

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
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/af;->t(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final x(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material/af;->l(Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final y(Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x15d6
        key = 0x15d133c7
        startOffset = 0x141c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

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
    and-int/lit8 v1, p4, 0x1

    .line 13
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_7

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)"

    .line 27
    const v1, 0x15d133c7

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p4, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {p4, v0, v3, v1}, Landroidx/compose/foundation/layout/u9;->d(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v4

    .line 42
    invoke-static {v4, p0}, Landroidx/compose/foundation/layout/nb;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object p0

    .line 46
    sget v4, Landroidx/compose/material/af;->d:F

    .line 48
    invoke-static {p0, v0, v4, v3, v1}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 55
    move-result-object p0

    .line 56
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->m()Landroidx/compose/ui/e$b;

    .line 61
    move-result-object v0

    .line 62
    sget-object v3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 64
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 67
    move-result-object v3

    .line 68
    const/16 v4, 0x30

    .line 70
    invoke-static {v3, v0, p3, v4}, Landroidx/compose/foundation/layout/p0;->b(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 73
    move-result-object v0

    .line 74
    invoke-static {p3, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 77
    move-result v2

    .line 78
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 81
    move-result-object v3

    .line 82
    invoke-static {p3, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 85
    move-result-object p0

    .line 86
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 88
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 91
    move-result-object v5

    .line 92
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 95
    move-result-object v6

    .line 96
    if-eqz v6, :cond_6

    .line 98
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 101
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_2

    .line 107
    invoke-interface {p3, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 114
    :goto_1
    invoke-static {v4, p3, v0, p3, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_3

    .line 124
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 127
    move-result-object v1

    .line 128
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    move-result-object v3

    .line 132
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_4

    .line 138
    :cond_3
    invoke-static {v2, p3, v2, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 141
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 144
    move-result-object v0

    .line 145
    invoke-static {p3, p0, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 148
    sget-object p0, Landroidx/compose/foundation/layout/u0;->a:Landroidx/compose/foundation/layout/u0;

    .line 150
    const/4 v0, 0x6

    .line 151
    if-eqz p1, :cond_5

    .line 153
    const v1, -0x65880d6e

    .line 156
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 159
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    move-result-object v1

    .line 163
    invoke-interface {p1, p0, p3, v1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    sget p1, Landroidx/compose/material/af;->e:F

    .line 168
    invoke-static {p4, p1}, Landroidx/compose/foundation/layout/u9;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 171
    move-result-object p1

    .line 172
    invoke-static {p1, p3, v0}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 175
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 178
    goto :goto_2

    .line 179
    :cond_5
    const p1, -0x6586a8cf

    .line 182
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 185
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 188
    :goto_2
    invoke-static {v0, p2, p0, p3}, Landroidx/compose/foundation/contextmenu/e0;->a(ILkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/u0;Landroidx/compose/runtime/h0;)Z

    .line 191
    move-result p0

    .line 192
    if-eqz p0, :cond_8

    .line 194
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 197
    goto :goto_3

    .line 198
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 201
    throw v1

    .line 202
    :cond_7
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 205
    :cond_8
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    return-object p0
.end method

.method private static final z(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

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
    move-object/from16 v9, p8

    .line 18
    move/from16 v12, p10

    .line 20
    move-object/from16 v10, p11

    .line 22
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/af;->m(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method
