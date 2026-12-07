.class public final Landroidx/compose/material/rm;
.super Ljava/lang/Object;
.source "Switch.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,422:1\n1047#2,6:423\n1047#2,6:431\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:494\n1047#2,6:504\n1047#2,6:510\n1047#2,6:516\n1047#2,6:525\n75#3:429\n75#3:437\n75#3:456\n75#3:522\n75#3:523\n1#4:430\n70#5:457\n67#5,9:458\n77#5:503\n79#6,6:467\n86#6,3:482\n89#6,2:491\n93#6:502\n347#7,9:473\n356#7:493\n357#7,2:500\n4206#8,6:485\n49#9:524\n52#9:560\n69#10:531\n69#10:538\n70#11:532\n53#11,3:535\n70#11:539\n53#11,3:542\n80#11:551\n22#12:533\n22#12:540\n30#13:534\n30#13:541\n85#14:545\n117#14,2:546\n85#14:548\n85#14:549\n85#14:552\n85#14:553\n85#14:554\n32#15:550\n113#16:555\n113#16:556\n113#16:557\n113#16:558\n113#16:559\n113#16:561\n113#16:562\n113#16:563\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n*L\n102#1:423,6\n109#1:431,6\n112#1:438,6\n127#1:444,6\n136#1:450,6\n182#1:494,6\n221#1:504,6\n223#1:510,6\n244#1:516,6\n260#1:525,6\n104#1:429\n110#1:437\n141#1:456\n248#1:522\n249#1:523\n156#1:457\n156#1:458,9\n156#1:503\n156#1:467,6\n156#1:482,3\n156#1:491,2\n156#1:502\n156#1:473,9\n156#1:493\n156#1:500,2\n156#1:485,6\n249#1:524\n291#1:560\n275#1:531\n276#1:538\n275#1:532\n275#1:535,3\n276#1:539\n276#1:542,3\n260#1:551\n275#1:533\n276#1:540\n275#1:534\n276#1:541\n109#1:545\n109#1:546,2\n125#1:548\n126#1:549\n243#1:552\n247#1:553\n251#1:554\n260#1:550\n282#1:555\n283#1:556\n284#1:557\n286#1:558\n288#1:559\n295#1:561\n296#1:562\n421#1:563\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u001aW\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001aA\u0010\u0013\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a+\u0010\u001a\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\"\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u001a\u0010#\u001a\u00020\u001c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001e\u001a\u0004\u0008\u001e\u0010 \"\u001a\u0010&\u001a\u00020\u001c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u001e\u001a\u0004\u0008%\u0010 \"\u0014\u0010(\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010\u001e\"\u0014\u0010*\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010\u001e\"\u0014\u0010,\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010\u001e\"\u0014\u0010.\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010\u001e\"\u0014\u00100\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010\u001e\"\u001a\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u0010018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u00102\"\u0014\u00105\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u0010\u001e\"\u0014\u00107\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010\u001e\"\u0014\u00109\u001a\u00020\u00108\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00088\u0010\u001e\"\u0014\u0010;\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010\u001e\u00a8\u0006A\u00b2\u0006\u000e\u0010<\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002\u00b2\u0006\u001a\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010>\u001a\u00020\u00008\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010?\u001a\u00020\u00168\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010@\u001a\u00020\u00168\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "checked",
        "Lkotlin/Function1;",
        "",
        "onCheckedChange",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/material/gm;",
        "colors",
        "i",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/layout/h0;",
        "Lkotlin/Function0;",
        "",
        "thumbValue",
        "Landroidx/compose/foundation/interaction/h;",
        "s",
        "(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/graphics/h2;",
        "trackColor",
        "trackWidth",
        "strokeWidth",
        "D",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFF)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "G",
        "()F",
        "TrackWidth",
        "b",
        "TrackStrokeWidth",
        "c",
        "E",
        "ThumbDiameter",
        "d",
        "ThumbRippleRadius",
        "e",
        "DefaultSwitchPadding",
        "f",
        "SwitchWidth",
        "g",
        "SwitchHeight",
        "h",
        "ThumbPathLength",
        "Landroidx/compose/animation/core/a4;",
        "Landroidx/compose/animation/core/a4;",
        "AnimationSpec",
        "j",
        "ThumbDefaultElevation",
        "k",
        "ThumbPressedElevation",
        "l",
        "SwitchPositionalThreshold",
        "m",
        "SwitchVelocityThreshold",
        "forceAnimationCheck",
        "currentOnCheckedChange",
        "currentChecked",
        "thumbColor",
        "resolvedThumbColor",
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
        "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,422:1\n1047#2,6:423\n1047#2,6:431\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:494\n1047#2,6:504\n1047#2,6:510\n1047#2,6:516\n1047#2,6:525\n75#3:429\n75#3:437\n75#3:456\n75#3:522\n75#3:523\n1#4:430\n70#5:457\n67#5,9:458\n77#5:503\n79#6,6:467\n86#6,3:482\n89#6,2:491\n93#6:502\n347#7,9:473\n356#7:493\n357#7,2:500\n4206#8,6:485\n49#9:524\n52#9:560\n69#10:531\n69#10:538\n70#11:532\n53#11,3:535\n70#11:539\n53#11,3:542\n80#11:551\n22#12:533\n22#12:540\n30#13:534\n30#13:541\n85#14:545\n117#14,2:546\n85#14:548\n85#14:549\n85#14:552\n85#14:553\n85#14:554\n32#15:550\n113#16:555\n113#16:556\n113#16:557\n113#16:558\n113#16:559\n113#16:561\n113#16:562\n113#16:563\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n*L\n102#1:423,6\n109#1:431,6\n112#1:438,6\n127#1:444,6\n136#1:450,6\n182#1:494,6\n221#1:504,6\n223#1:510,6\n244#1:516,6\n260#1:525,6\n104#1:429\n110#1:437\n141#1:456\n248#1:522\n249#1:523\n156#1:457\n156#1:458,9\n156#1:503\n156#1:467,6\n156#1:482,3\n156#1:491,2\n156#1:502\n156#1:473,9\n156#1:493\n156#1:500,2\n156#1:485,6\n249#1:524\n291#1:560\n275#1:531\n276#1:538\n275#1:532\n275#1:535,3\n276#1:539\n276#1:542,3\n260#1:551\n275#1:533\n276#1:540\n275#1:534\n276#1:541\n109#1:545\n109#1:546,2\n125#1:548\n126#1:549\n243#1:552\n247#1:553\n251#1:554\n260#1:550\n282#1:555\n283#1:556\n284#1:557\n286#1:558\n288#1:559\n295#1:561\n296#1:562\n421#1:563\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field private static final i:Landroidx/compose/animation/core/a4;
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

.field private static final j:F

.field private static final k:F

.field private static final l:F = 0.7f

.field private static final m:F


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const/16 v0, 0x22

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/rm;->a:F

    .line 6
    const/16 v1, 0xe

    .line 8
    int-to-float v1, v1

    .line 9
    sput v1, Landroidx/compose/material/rm;->b:F

    .line 11
    const/16 v1, 0x14

    .line 13
    int-to-float v1, v1

    .line 14
    sput v1, Landroidx/compose/material/rm;->c:F

    .line 16
    const/16 v2, 0x18

    .line 18
    int-to-float v2, v2

    .line 19
    sput v2, Landroidx/compose/material/rm;->d:F

    .line 21
    const/4 v2, 0x2

    .line 22
    int-to-float v2, v2

    .line 23
    sput v2, Landroidx/compose/material/rm;->e:F

    .line 25
    sput v0, Landroidx/compose/material/rm;->f:F

    .line 27
    sput v1, Landroidx/compose/material/rm;->g:F

    .line 29
    sub-float/2addr v0, v1

    .line 30
    sput v0, Landroidx/compose/material/rm;->h:F

    .line 32
    new-instance v1, Landroidx/compose/animation/core/a4;

    .line 34
    const/4 v5, 0x6

    .line 35
    const/4 v6, 0x0

    .line 36
    const/16 v2, 0x64

    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct/range {v1 .. v6}, Landroidx/compose/animation/core/a4;-><init>(IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 43
    sput-object v1, Landroidx/compose/material/rm;->i:Landroidx/compose/animation/core/a4;

    .line 45
    const/4 v0, 0x1

    .line 46
    int-to-float v0, v0

    .line 47
    sput v0, Landroidx/compose/material/rm;->j:F

    .line 49
    const/4 v0, 0x6

    .line 50
    int-to-float v0, v0

    .line 51
    sput v0, Landroidx/compose/material/rm;->k:F

    .line 53
    const/16 v0, 0x7d

    .line 55
    int-to-float v0, v0

    .line 56
    sput v0, Landroidx/compose/material/rm;->m:F

    .line 58
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/runtime/e5;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/rm;->m(Landroidx/compose/runtime/e5;Z)V

    .line 4
    return-void
.end method

.method public static final B(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 7
    return-object p0
.end method

.method public static final synthetic C(Landroidx/compose/runtime/d9;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/rm;->r(Landroidx/compose/runtime/d9;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final D(Landroidx/compose/ui/graphics/drawscope/f;JFF)V
    .locals 23

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    div-float v0, p4, v0

    .line 5
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 8
    move-result-wide v1

    .line 9
    const-wide v3, 0xffffffffL

    .line 14
    and-long/2addr v1, v3

    .line 15
    long-to-int v1, v1

    .line 16
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v1

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    move-result v2

    .line 24
    int-to-long v5, v2

    .line 25
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    move-result v1

    .line 29
    int-to-long v1, v1

    .line 30
    const/16 v7, 0x20

    .line 32
    shl-long/2addr v5, v7

    .line 33
    and-long/2addr v1, v3

    .line 34
    or-long v11, v5, v1

    .line 36
    sub-float v0, p3, v0

    .line 38
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 41
    move-result-wide v1

    .line 42
    and-long/2addr v1, v3

    .line 43
    long-to-int v1, v1

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result v1

    .line 48
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 51
    move-result v0

    .line 52
    int-to-long v5, v0

    .line 53
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 56
    move-result v0

    .line 57
    int-to-long v0, v0

    .line 58
    shl-long/2addr v5, v7

    .line 59
    and-long/2addr v0, v3

    .line 60
    or-long v13, v5, v0

    .line 62
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->b()I

    .line 70
    move-result v16

    .line 71
    const/16 v21, 0x1e0

    .line 73
    const/16 v22, 0x0

    .line 75
    const/16 v17, 0x0

    .line 77
    const/16 v18, 0x0

    .line 79
    const/16 v19, 0x0

    .line 81
    const/16 v20, 0x0

    .line 83
    move-object/from16 v8, p0

    .line 85
    move-wide/from16 v9, p1

    .line 87
    move/from16 v15, p4

    .line 89
    invoke-static/range {v8 .. v22}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 92
    return-void
.end method

.method public static final E()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/rm;->c:F

    .line 3
    return v0
.end method

.method public static final F()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/rm;->b:F

    .line 3
    return v0
.end method

.method public static final G()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/rm;->a:F

    .line 3
    return v0
.end method

.method public static synthetic a(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/rm;->y(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/rm;->x(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/rm;->k(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroidx/compose/material/z;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/z;->K()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static f(F)F
    .locals 1

    .prologue
    .line 1
    const v0, 0x3f333333    # 0.7f

    .line 4
    mul-float/2addr p0, v0

    .line 5
    return p0
.end method

.method public static synthetic g(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/rm;->u(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(FFLandroidx/compose/material/e8;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/rm;->n(FFLandroidx/compose/material/e8;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final i(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;Landroidx/compose/runtime/h0;II)V
    .locals 36
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material/gm;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1f44
        key = 0x18ab249
        startOffset = 0x10be
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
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
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/material/gm;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v7, p7

    .line 7
    const v0, 0x18ab249

    .line 10
    move-object/from16 v3, p6

    .line 12
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v14

    .line 16
    and-int/lit8 v3, v7, 0x6

    .line 18
    const/4 v4, 0x2

    .line 19
    if-nez v3, :cond_1

    .line 21
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 27
    const/4 v3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v3, v4

    .line 30
    :goto_0
    or-int/2addr v3, v7

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v3, v7

    .line 33
    :goto_1
    and-int/lit8 v6, v7, 0x30

    .line 35
    if-nez v6, :cond_3

    .line 37
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v6

    .line 41
    if-eqz v6, :cond_2

    .line 43
    const/16 v6, 0x20

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v6, 0x10

    .line 48
    :goto_2
    or-int/2addr v3, v6

    .line 49
    :cond_3
    and-int/lit8 v6, p8, 0x4

    .line 51
    if-eqz v6, :cond_5

    .line 53
    or-int/lit16 v3, v3, 0x180

    .line 55
    :cond_4
    move-object/from16 v8, p2

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit16 v8, v7, 0x180

    .line 60
    if-nez v8, :cond_4

    .line 62
    move-object/from16 v8, p2

    .line 64
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_6

    .line 70
    const/16 v9, 0x100

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v9, 0x80

    .line 75
    :goto_3
    or-int/2addr v3, v9

    .line 76
    :goto_4
    and-int/lit8 v9, p8, 0x8

    .line 78
    if-eqz v9, :cond_8

    .line 80
    or-int/lit16 v3, v3, 0xc00

    .line 82
    :cond_7
    move/from16 v10, p3

    .line 84
    goto :goto_6

    .line 85
    :cond_8
    and-int/lit16 v10, v7, 0xc00

    .line 87
    if-nez v10, :cond_7

    .line 89
    move/from16 v10, p3

    .line 91
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 94
    move-result v11

    .line 95
    if-eqz v11, :cond_9

    .line 97
    const/16 v11, 0x800

    .line 99
    goto :goto_5

    .line 100
    :cond_9
    const/16 v11, 0x400

    .line 102
    :goto_5
    or-int/2addr v3, v11

    .line 103
    :goto_6
    and-int/lit8 v11, p8, 0x10

    .line 105
    if-eqz v11, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0x6000

    .line 109
    :cond_a
    move-object/from16 v12, p4

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v12, v7, 0x6000

    .line 114
    if-nez v12, :cond_a

    .line 116
    move-object/from16 v12, p4

    .line 118
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_c

    .line 124
    const/16 v13, 0x4000

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v13, 0x2000

    .line 129
    :goto_7
    or-int/2addr v3, v13

    .line 130
    :goto_8
    const/high16 v13, 0x30000

    .line 132
    and-int/2addr v13, v7

    .line 133
    if-nez v13, :cond_f

    .line 135
    and-int/lit8 v13, p8, 0x20

    .line 137
    if-nez v13, :cond_d

    .line 139
    move-object/from16 v13, p5

    .line 141
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v15

    .line 145
    if-eqz v15, :cond_e

    .line 147
    const/high16 v15, 0x20000

    .line 149
    goto :goto_9

    .line 150
    :cond_d
    move-object/from16 v13, p5

    .line 152
    :cond_e
    const/high16 v15, 0x10000

    .line 154
    :goto_9
    or-int/2addr v3, v15

    .line 155
    goto :goto_a

    .line 156
    :cond_f
    move-object/from16 v13, p5

    .line 158
    :goto_a
    const v15, 0x12493

    .line 161
    and-int/2addr v15, v3

    .line 162
    const/16 v31, 0x1

    .line 164
    const v5, 0x12492

    .line 167
    move/from16 v32, v3

    .line 169
    if-eq v15, v5, :cond_10

    .line 171
    move/from16 v5, v31

    .line 173
    goto :goto_b

    .line 174
    :cond_10
    const/4 v5, 0x0

    .line 175
    :goto_b
    and-int/lit8 v15, v32, 0x1

    .line 177
    invoke-interface {v14, v5, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 180
    move-result v5

    .line 181
    if-eqz v5, :cond_2e

    .line 183
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u0()V

    .line 186
    and-int/lit8 v5, v7, 0x1

    .line 188
    const/4 v15, 0x0

    .line 189
    const v33, -0x70001

    .line 192
    if-eqz v5, :cond_13

    .line 194
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->H()Z

    .line 197
    move-result v5

    .line 198
    if-eqz v5, :cond_11

    .line 200
    goto :goto_d

    .line 201
    :cond_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 204
    and-int/lit8 v5, p8, 0x20

    .line 206
    if-eqz v5, :cond_12

    .line 208
    and-int v5, v32, v33

    .line 210
    move v9, v5

    .line 211
    move-object/from16 v34, v12

    .line 213
    move-object v11, v13

    .line 214
    move-object v3, v15

    .line 215
    goto/16 :goto_11

    .line 217
    :cond_12
    move-object/from16 v34, v12

    .line 219
    move-object v11, v13

    .line 220
    move-object v3, v15

    .line 221
    :goto_c
    move/from16 v9, v32

    .line 223
    goto/16 :goto_11

    .line 225
    :cond_13
    :goto_d
    if-eqz v6, :cond_14

    .line 227
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 229
    goto :goto_e

    .line 230
    :cond_14
    move-object v5, v8

    .line 231
    :goto_e
    if-eqz v9, :cond_15

    .line 233
    move/from16 v6, v31

    .line 235
    goto :goto_f

    .line 236
    :cond_15
    move v6, v10

    .line 237
    :goto_f
    if-eqz v11, :cond_16

    .line 239
    move-object/from16 v34, v15

    .line 241
    goto :goto_10

    .line 242
    :cond_16
    move-object/from16 v34, v12

    .line 244
    :goto_10
    and-int/lit8 v8, p8, 0x20

    .line 246
    if-eqz v8, :cond_17

    .line 248
    sget-object v8, Landroidx/compose/material/hm;->a:Landroidx/compose/material/hm;

    .line 250
    const-wide/16 v25, 0x0

    .line 252
    const/16 v28, 0x0

    .line 254
    const-wide/16 v9, 0x0

    .line 256
    const-wide/16 v11, 0x0

    .line 258
    const/4 v13, 0x0

    .line 259
    move-object/from16 v27, v14

    .line 261
    move-object/from16 v16, v15

    .line 263
    const-wide/16 v14, 0x0

    .line 265
    move-object/from16 v18, v16

    .line 267
    const-wide/16 v16, 0x0

    .line 269
    move-object/from16 v19, v18

    .line 271
    const/16 v18, 0x0

    .line 273
    move-object/from16 v21, v19

    .line 275
    const-wide/16 v19, 0x0

    .line 277
    move-object/from16 v23, v21

    .line 279
    const-wide/16 v21, 0x0

    .line 281
    move-object/from16 v29, v23

    .line 283
    const-wide/16 v23, 0x0

    .line 285
    move-object/from16 v30, v29

    .line 287
    const/16 v29, 0x6

    .line 289
    move-object/from16 v35, v30

    .line 291
    const/16 v30, 0x3ff

    .line 293
    move-object/from16 v3, v35

    .line 295
    invoke-virtual/range {v8 .. v30}, Landroidx/compose/material/hm;->a(JJFJJFJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/gm;

    .line 298
    move-result-object v8

    .line 299
    move-object/from16 v14, v27

    .line 301
    and-int v9, v32, v33

    .line 303
    move v10, v6

    .line 304
    move-object v11, v8

    .line 305
    move-object v8, v5

    .line 306
    goto :goto_11

    .line 307
    :cond_17
    move-object v3, v15

    .line 308
    move-object v8, v5

    .line 309
    move v10, v6

    .line 310
    move-object v11, v13

    .line 311
    goto :goto_c

    .line 312
    :goto_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->i0()V

    .line 315
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 318
    move-result v5

    .line 319
    if-eqz v5, :cond_18

    .line 321
    const/4 v5, -0x1

    .line 322
    const-string v6, "androidx.compose.material.Switch (Switch.kt:99)"

    .line 324
    invoke-static {v0, v9, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 327
    :cond_18
    if-nez v34, :cond_1a

    .line 329
    const v0, 0x6b4653f2

    .line 332
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 335
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 338
    move-result-object v0

    .line 339
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 341
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 344
    move-result-object v5

    .line 345
    if-ne v0, v5, :cond_19

    .line 347
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 350
    move-result-object v0

    .line 351
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 354
    :cond_19
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    .line 356
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 359
    move-object v13, v0

    .line 360
    goto :goto_12

    .line 361
    :cond_1a
    const v0, -0x3658947b

    .line 364
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 367
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 370
    move-object/from16 v13, v34

    .line 372
    :goto_12
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 375
    move-result-object v0

    .line 376
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 379
    move-result-object v0

    .line 380
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 382
    sget v5, Landroidx/compose/material/rm;->h:F

    .line 384
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 387
    move-result v0

    .line 388
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 391
    move-result-object v5

    .line 392
    sget-object v12, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 394
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 397
    move-result-object v6

    .line 398
    if-ne v5, v6, :cond_1b

    .line 400
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 402
    invoke-static {v5, v3, v4, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 405
    move-result-object v5

    .line 406
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 409
    :cond_1b
    move-object/from16 v19, v5

    .line 411
    check-cast v19, Landroidx/compose/runtime/e5;

    .line 413
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 416
    move-result-object v5

    .line 417
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 420
    move-result-object v5

    .line 421
    check-cast v5, Landroidx/compose/ui/unit/e;

    .line 423
    sget v6, Landroidx/compose/material/rm;->m:F

    .line 425
    invoke-interface {v5, v6}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 428
    move-result v5

    .line 429
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 432
    move-result v6

    .line 433
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 436
    move-result v15

    .line 437
    or-int/2addr v6, v15

    .line 438
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 441
    move-result-object v15

    .line 442
    if-nez v6, :cond_1c

    .line 444
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 447
    move-result-object v6

    .line 448
    if-ne v15, v6, :cond_1d

    .line 450
    :cond_1c
    sget-object v25, Landroidx/compose/material/rm;->i:Landroidx/compose/animation/core/a4;

    .line 452
    new-instance v6, Landroidx/compose/material/im;

    .line 454
    const/4 v15, 0x0

    .line 455
    invoke-direct {v6, v15, v0}, Landroidx/compose/material/im;-><init>(FF)V

    .line 458
    invoke-static {v6}, Landroidx/compose/material/r;->a(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material/d8;

    .line 461
    move-result-object v22

    .line 462
    new-instance v20, Landroidx/compose/material/z;

    .line 464
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 467
    move-result-object v21

    .line 468
    new-instance v23, Landroidx/compose/material/jm;

    .line 470
    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    .line 473
    new-instance v0, Landroidx/compose/material/km;

    .line 475
    invoke-direct {v0, v5}, Landroidx/compose/material/km;-><init>(F)V

    .line 478
    const/16 v28, 0x0

    .line 480
    const/16 v26, 0x0

    .line 482
    const/16 v27, 0x20

    .line 484
    move-object/from16 v24, v0

    .line 486
    invoke-direct/range {v20 .. v28}, Landroidx/compose/material/z;-><init>(Ljava/lang/Object;Landroidx/compose/material/d8;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 489
    move-object/from16 v15, v20

    .line 491
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 494
    :cond_1d
    check-cast v15, Landroidx/compose/material/z;

    .line 496
    shr-int/lit8 v0, v9, 0x3

    .line 498
    and-int/lit8 v5, v0, 0xe

    .line 500
    invoke-static {v2, v14, v5}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 503
    move-result-object v5

    .line 504
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 507
    move-result-object v6

    .line 508
    and-int/lit8 v4, v9, 0xe

    .line 510
    invoke-static {v6, v14, v4}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 513
    move-result-object v6

    .line 514
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 517
    move-result v16

    .line 518
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 521
    move-result v17

    .line 522
    or-int v16, v16, v17

    .line 524
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 527
    move-result v17

    .line 528
    or-int v16, v16, v17

    .line 530
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 533
    move-result-object v3

    .line 534
    move/from16 p2, v0

    .line 536
    if-nez v16, :cond_1e

    .line 538
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 541
    move-result-object v0

    .line 542
    if-ne v3, v0, :cond_1f

    .line 544
    :cond_1e
    move-object/from16 v16, v15

    .line 546
    goto :goto_13

    .line 547
    :cond_1f
    move-object v0, v15

    .line 548
    goto :goto_14

    .line 549
    :goto_13
    new-instance v15, Landroidx/compose/material/rm$a;

    .line 551
    const/16 v20, 0x0

    .line 553
    move-object/from16 v18, v5

    .line 555
    move-object/from16 v17, v6

    .line 557
    invoke-direct/range {v15 .. v20}, Landroidx/compose/material/rm$a;-><init>(Landroidx/compose/material/z;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 560
    move-object/from16 v0, v16

    .line 562
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 565
    move-object v3, v15

    .line 566
    :goto_14
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 568
    const/4 v5, 0x0

    .line 569
    invoke-static {v0, v3, v14, v5}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 572
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 575
    move-result-object v3

    .line 576
    invoke-static/range {v19 .. v19}, Landroidx/compose/material/rm;->l(Landroidx/compose/runtime/e5;)Z

    .line 579
    move-result v6

    .line 580
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 583
    move-result-object v6

    .line 584
    const/4 v15, 0x4

    .line 585
    if-ne v4, v15, :cond_20

    .line 587
    move/from16 v15, v31

    .line 589
    goto :goto_15

    .line 590
    :cond_20
    move v15, v5

    .line 591
    :goto_15
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 594
    move-result v16

    .line 595
    or-int v15, v15, v16

    .line 597
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 600
    move-result-object v5

    .line 601
    if-nez v15, :cond_22

    .line 603
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 606
    move-result-object v15

    .line 607
    if-ne v5, v15, :cond_21

    .line 609
    goto :goto_16

    .line 610
    :cond_21
    const/4 v15, 0x0

    .line 611
    goto :goto_17

    .line 612
    :cond_22
    :goto_16
    new-instance v5, Landroidx/compose/material/rm$b;

    .line 614
    const/4 v15, 0x0

    .line 615
    invoke-direct {v5, v1, v0, v15}, Landroidx/compose/material/rm$b;-><init>(ZLandroidx/compose/material/z;Lkotlin/coroutines/Continuation;)V

    .line 618
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 621
    :goto_17
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 623
    invoke-static {v3, v6, v5, v14, v4}, Landroidx/compose/runtime/y1;->h(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 626
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 629
    move-result-object v3

    .line 630
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 633
    move-result-object v3

    .line 634
    sget-object v4, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 636
    if-ne v3, v4, :cond_23

    .line 638
    move/from16 v19, v31

    .line 640
    goto :goto_18

    .line 641
    :cond_23
    const/16 v19, 0x0

    .line 643
    :goto_18
    if-eqz v2, :cond_24

    .line 645
    move-object/from16 v16, v0

    .line 647
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 649
    sget-object v3, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 651
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 654
    invoke-static {}, Landroidx/compose/ui/semantics/n;->g()I

    .line 657
    move-result v3

    .line 658
    invoke-static {v3}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 661
    move-result-object v5

    .line 662
    const/4 v3, 0x0

    .line 663
    move-object v6, v2

    .line 664
    move v4, v10

    .line 665
    move-object v2, v13

    .line 666
    move-object/from16 v23, v15

    .line 668
    const/4 v10, 0x2

    .line 669
    const/4 v13, 0x0

    .line 670
    move/from16 v15, p2

    .line 672
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 675
    move-result-object v0

    .line 676
    goto :goto_19

    .line 677
    :cond_24
    move-object/from16 v16, v0

    .line 679
    move v4, v10

    .line 680
    move-object v2, v13

    .line 681
    move-object/from16 v23, v15

    .line 683
    const/4 v10, 0x2

    .line 684
    const/4 v13, 0x0

    .line 685
    move/from16 v15, p2

    .line 687
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 689
    :goto_19
    if-eqz p1, :cond_25

    .line 691
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 693
    invoke-static {v1}, Landroidx/compose/material/ec;->h(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 696
    move-result-object v1

    .line 697
    goto :goto_1a

    .line 698
    :cond_25
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 700
    :goto_1a
    invoke-interface {v8, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 703
    move-result-object v1

    .line 704
    invoke-interface {v1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 707
    move-result-object v0

    .line 708
    sget-object v17, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 710
    if-eqz v4, :cond_26

    .line 712
    if-eqz p1, :cond_26

    .line 714
    move/from16 v18, v31

    .line 716
    goto :goto_1b

    .line 717
    :cond_26
    move/from16 v18, v13

    .line 719
    :goto_1b
    const/16 v21, 0x0

    .line 721
    move v3, v15

    .line 722
    move-object v15, v0

    .line 723
    move v0, v3

    .line 724
    move-object/from16 v20, v2

    .line 726
    move-object/from16 v3, v23

    .line 728
    invoke-static/range {v15 .. v21}, Landroidx/compose/material/r;->d(Landroidx/compose/ui/g0;Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Z)Landroidx/compose/ui/g0;

    .line 731
    move-result-object v1

    .line 732
    move-object/from16 v15, v16

    .line 734
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 736
    invoke-virtual {v5}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 739
    move-result-object v6

    .line 740
    invoke-static {v1, v6, v13, v10, v3}, Landroidx/compose/foundation/layout/u9;->H(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 743
    move-result-object v1

    .line 744
    sget v6, Landroidx/compose/material/rm;->e:F

    .line 746
    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/d8;->s(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 749
    move-result-object v1

    .line 750
    sget v6, Landroidx/compose/material/rm;->f:F

    .line 752
    sget v10, Landroidx/compose/material/rm;->g:F

    .line 754
    invoke-static {v1, v6, v10}, Landroidx/compose/foundation/layout/u9;->q(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 757
    move-result-object v1

    .line 758
    invoke-virtual {v5}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 761
    move-result-object v5

    .line 762
    invoke-static {v5, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 765
    move-result-object v5

    .line 766
    invoke-static {v14, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 769
    move-result v6

    .line 770
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 773
    move-result-object v10

    .line 774
    invoke-static {v14, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 777
    move-result-object v1

    .line 778
    sget-object v13, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 780
    move-object/from16 v16, v3

    .line 782
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 785
    move-result-object v3

    .line 786
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 789
    move-result-object v17

    .line 790
    if-eqz v17, :cond_2d

    .line 792
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->A()V

    .line 795
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 798
    move-result v16

    .line 799
    if-eqz v16, :cond_27

    .line 801
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 804
    goto :goto_1c

    .line 805
    :cond_27
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->v()V

    .line 808
    :goto_1c
    invoke-static {v13, v14, v5, v14, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 811
    move-result-object v3

    .line 812
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 815
    move-result v5

    .line 816
    if-nez v5, :cond_28

    .line 818
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 821
    move-result-object v5

    .line 822
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 825
    move-result-object v10

    .line 826
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 829
    move-result v5

    .line 830
    if-nez v5, :cond_29

    .line 832
    :cond_28
    invoke-static {v6, v14, v6, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 835
    :cond_29
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 838
    move-result-object v3

    .line 839
    invoke-static {v14, v1, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 842
    move-object v5, v8

    .line 843
    sget-object v8, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 845
    invoke-virtual {v15}, Landroidx/compose/material/z;->F()Ljava/lang/Object;

    .line 848
    move-result-object v1

    .line 849
    check-cast v1, Ljava/lang/Boolean;

    .line 851
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 854
    move-result v1

    .line 855
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 858
    move-result v3

    .line 859
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 862
    move-result-object v6

    .line 863
    if-nez v3, :cond_2a

    .line 865
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 868
    move-result-object v3

    .line 869
    if-ne v6, v3, :cond_2b

    .line 871
    :cond_2a
    new-instance v6, Landroidx/compose/material/lm;

    .line 873
    invoke-direct {v6, v15}, Landroidx/compose/material/lm;-><init>(Landroidx/compose/material/z;)V

    .line 876
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 879
    :cond_2b
    move-object v12, v6

    .line 880
    check-cast v12, Lkotlin/jvm/functions/Function0;

    .line 882
    and-int/lit16 v0, v0, 0x380

    .line 884
    const/4 v3, 0x6

    .line 885
    or-int/2addr v0, v3

    .line 886
    shr-int/lit8 v3, v9, 0x6

    .line 888
    and-int/lit16 v3, v3, 0x1c00

    .line 890
    or-int v15, v0, v3

    .line 892
    move v9, v1

    .line 893
    move-object v13, v2

    .line 894
    move v10, v4

    .line 895
    invoke-static/range {v8 .. v15}, Landroidx/compose/material/rm;->s(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)V

    .line 898
    move-object/from16 v27, v14

    .line 900
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->y()V

    .line 903
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 906
    move-result v0

    .line 907
    if-eqz v0, :cond_2c

    .line 909
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 912
    :cond_2c
    move-object v3, v5

    .line 913
    move-object v6, v11

    .line 914
    move-object/from16 v5, v34

    .line 916
    goto :goto_1d

    .line 917
    :cond_2d
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 920
    throw v16

    .line 921
    :cond_2e
    move-object/from16 v27, v14

    .line 923
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->E()V

    .line 926
    move-object v3, v8

    .line 927
    move v4, v10

    .line 928
    move-object v5, v12

    .line 929
    move-object v6, v13

    .line 930
    :goto_1d
    invoke-interface/range {v27 .. v27}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 933
    move-result-object v9

    .line 934
    if-eqz v9, :cond_2f

    .line 936
    new-instance v0, Landroidx/compose/material/mm;

    .line 938
    move/from16 v1, p0

    .line 940
    move-object/from16 v2, p1

    .line 942
    move/from16 v8, p8

    .line 944
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/mm;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;II)V

    .line 947
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 949
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 952
    :cond_2f
    return-void
.end method

.method private static final j(Landroidx/compose/material/z;)F
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/z;->K()F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final k(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/rm;->i(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final l(Landroidx/compose/runtime/e5;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final m(Landroidx/compose/runtime/e5;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method private static final n(FFLandroidx/compose/material/e8;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 3
    invoke-virtual {p2, v0, p0}, Landroidx/compose/material/e8;->a(Ljava/lang/Object;F)V

    .line 6
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    invoke-virtual {p2, p0, p1}, Landroidx/compose/material/e8;->a(Ljava/lang/Object;F)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final o(F)F
    .locals 1

    .prologue
    .line 1
    const v0, 0x3f333333    # 0.7f

    .line 4
    mul-float/2addr p0, v0

    .line 5
    return p0
.end method

.method private static final p(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method private static final q(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 7
    return-object p0
.end method

.method private static final r(Landroidx/compose/runtime/d9;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final s(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)V
    .locals 29
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2b65
        key = 0x439fbf2
        startOffset = 0x22b1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/h0;",
            "ZZ",
            "Landroidx/compose/material/gm;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v2, p1

    .line 5
    move/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v5, p4

    .line 11
    move-object/from16 v6, p5

    .line 13
    move/from16 v7, p7

    .line 15
    const v0, 0x439fbf2

    .line 18
    move-object/from16 v8, p6

    .line 20
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 23
    move-result-object v12

    .line 24
    and-int/lit8 v8, v7, 0x6

    .line 26
    if-nez v8, :cond_1

    .line 28
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v8

    .line 32
    if-eqz v8, :cond_0

    .line 34
    const/4 v8, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v8, 0x2

    .line 37
    :goto_0
    or-int/2addr v8, v7

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v8, v7

    .line 40
    :goto_1
    and-int/lit8 v9, v7, 0x30

    .line 42
    if-nez v9, :cond_3

    .line 44
    invoke-interface {v12, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 47
    move-result v9

    .line 48
    if-eqz v9, :cond_2

    .line 50
    const/16 v9, 0x20

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v9, 0x10

    .line 55
    :goto_2
    or-int/2addr v8, v9

    .line 56
    :cond_3
    and-int/lit16 v9, v7, 0x180

    .line 58
    if-nez v9, :cond_5

    .line 60
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_4

    .line 66
    const/16 v9, 0x100

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v9, 0x80

    .line 71
    :goto_3
    or-int/2addr v8, v9

    .line 72
    :cond_5
    and-int/lit16 v9, v7, 0xc00

    .line 74
    if-nez v9, :cond_7

    .line 76
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v9

    .line 80
    if-eqz v9, :cond_6

    .line 82
    const/16 v9, 0x800

    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const/16 v9, 0x400

    .line 87
    :goto_4
    or-int/2addr v8, v9

    .line 88
    :cond_7
    and-int/lit16 v9, v7, 0x6000

    .line 90
    if-nez v9, :cond_9

    .line 92
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 95
    move-result v9

    .line 96
    if-eqz v9, :cond_8

    .line 98
    const/16 v9, 0x4000

    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v9, 0x2000

    .line 103
    :goto_5
    or-int/2addr v8, v9

    .line 104
    :cond_9
    const/high16 v9, 0x30000

    .line 106
    and-int/2addr v9, v7

    .line 107
    const/high16 v10, 0x20000

    .line 109
    if-nez v9, :cond_b

    .line 111
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 114
    move-result v9

    .line 115
    if-eqz v9, :cond_a

    .line 117
    move v9, v10

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v9, 0x10000

    .line 121
    :goto_6
    or-int/2addr v8, v9

    .line 122
    :cond_b
    move v15, v8

    .line 123
    const v8, 0x12493

    .line 126
    and-int/2addr v8, v15

    .line 127
    const/4 v9, 0x1

    .line 128
    const v11, 0x12492

    .line 131
    if-eq v8, v11, :cond_c

    .line 133
    move v8, v9

    .line 134
    goto :goto_7

    .line 135
    :cond_c
    const/4 v8, 0x0

    .line 136
    :goto_7
    and-int/lit8 v11, v15, 0x1

    .line 138
    invoke-interface {v12, v8, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_19

    .line 144
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 147
    move-result v8

    .line 148
    if-eqz v8, :cond_d

    .line 150
    const/4 v8, -0x1

    .line 151
    const-string v11, "androidx.compose.material.SwitchImpl (Switch.kt:219)"

    .line 153
    invoke-static {v0, v15, v8, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 156
    :cond_d
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 159
    move-result-object v0

    .line 160
    sget-object v16, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 162
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 165
    move-result-object v8

    .line 166
    if-ne v0, v8, :cond_e

    .line 168
    new-instance v0, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 170
    invoke-direct {v0}, Landroidx/compose/runtime/snapshots/SnapshotStateList;-><init>()V

    .line 173
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 176
    :cond_e
    check-cast v0, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 178
    const/high16 v8, 0x70000

    .line 180
    and-int/2addr v8, v15

    .line 181
    if-ne v8, v10, :cond_f

    .line 183
    move v8, v9

    .line 184
    goto :goto_8

    .line 185
    :cond_f
    const/4 v8, 0x0

    .line 186
    :goto_8
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 189
    move-result-object v10

    .line 190
    const/4 v11, 0x0

    .line 191
    if-nez v8, :cond_10

    .line 193
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 196
    move-result-object v8

    .line 197
    if-ne v10, v8, :cond_11

    .line 199
    :cond_10
    new-instance v10, Landroidx/compose/material/rm$c;

    .line 201
    invoke-direct {v10, v6, v0, v11}, Landroidx/compose/material/rm$c;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/snapshots/SnapshotStateList;Lkotlin/coroutines/Continuation;)V

    .line 204
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 207
    :cond_11
    check-cast v10, Lkotlin/jvm/functions/Function2;

    .line 209
    shr-int/lit8 v8, v15, 0xf

    .line 211
    and-int/lit8 v8, v8, 0xe

    .line 213
    invoke-static {v6, v10, v12, v8}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 216
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->isEmpty()Z

    .line 219
    move-result v0

    .line 220
    if-nez v0, :cond_12

    .line 222
    sget v0, Landroidx/compose/material/rm;->k:F

    .line 224
    :goto_9
    move/from16 v18, v0

    .line 226
    goto :goto_a

    .line 227
    :cond_12
    sget v0, Landroidx/compose/material/rm;->j:F

    .line 229
    goto :goto_9

    .line 230
    :goto_a
    shr-int/lit8 v0, v15, 0x6

    .line 232
    and-int/lit8 v0, v0, 0xe

    .line 234
    and-int/lit8 v8, v15, 0x70

    .line 236
    or-int/2addr v0, v8

    .line 237
    shr-int/lit8 v8, v15, 0x3

    .line 239
    and-int/lit16 v8, v8, 0x380

    .line 241
    or-int/2addr v0, v8

    .line 242
    invoke-interface {v4, v3, v2, v12, v0}, Landroidx/compose/material/gm;->a(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 245
    move-result-object v8

    .line 246
    sget-object v10, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 248
    sget-object v17, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 250
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 253
    move-result-object v14

    .line 254
    invoke-interface {v1, v10, v14}, Landroidx/compose/foundation/layout/h0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 257
    move-result-object v14

    .line 258
    const/4 v13, 0x0

    .line 259
    invoke-static {v14, v13, v9, v11}, Landroidx/compose/foundation/layout/u9;->f(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 262
    move-result-object v11

    .line 263
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 266
    move-result v13

    .line 267
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 270
    move-result-object v14

    .line 271
    if-nez v13, :cond_13

    .line 273
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 276
    move-result-object v13

    .line 277
    if-ne v14, v13, :cond_14

    .line 279
    :cond_13
    new-instance v14, Landroidx/compose/material/nm;

    .line 281
    invoke-direct {v14, v8}, Landroidx/compose/material/nm;-><init>(Landroidx/compose/runtime/d9;)V

    .line 284
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 287
    :cond_14
    check-cast v14, Lkotlin/jvm/functions/Function1;

    .line 289
    const/4 v8, 0x0

    .line 290
    invoke-static {v11, v14, v12, v8}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 293
    invoke-interface {v4, v3, v2, v12, v0}, Landroidx/compose/material/gm;->b(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 296
    move-result-object v0

    .line 297
    invoke-static {}, Landroidx/compose/material/fa;->h()Landroidx/compose/runtime/g6;

    .line 300
    move-result-object v11

    .line 301
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 304
    move-result-object v11

    .line 305
    check-cast v11, Landroidx/compose/material/ca;

    .line 307
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 310
    move-result-object v13

    .line 311
    invoke-interface {v12, v13}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 314
    move-result-object v13

    .line 315
    check-cast v13, Landroidx/compose/ui/unit/i;

    .line 317
    invoke-virtual {v13}, Landroidx/compose/ui/unit/i;->u()F

    .line 320
    move-result v13

    .line 321
    add-float v13, v13, v18

    .line 323
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 326
    move-result-object v14

    .line 327
    check-cast v14, Landroidx/compose/ui/graphics/h2;

    .line 329
    invoke-virtual {v14}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 332
    move-result-wide v8

    .line 333
    sget-object v14, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 335
    move-object/from16 v21, v0

    .line 337
    const/4 v0, 0x6

    .line 338
    invoke-virtual {v14, v12, v0}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {v0}, Landroidx/compose/material/a6;->n()J

    .line 345
    move-result-wide v2

    .line 346
    invoke-static {v8, v9, v2, v3}, Lkotlin/ULong;->o(JJ)Z

    .line 349
    move-result v0

    .line 350
    if-eqz v0, :cond_15

    .line 352
    if-eqz v11, :cond_15

    .line 354
    const v0, -0x28393dc5

    .line 357
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 360
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 363
    move-result-object v0

    .line 364
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 366
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 369
    move-result-wide v2

    .line 370
    move-object v8, v11

    .line 371
    move v11, v13

    .line 372
    const/4 v13, 0x0

    .line 373
    move-wide/from16 v27, v2

    .line 375
    move-object v2, v10

    .line 376
    move-wide/from16 v9, v27

    .line 378
    const/4 v0, 0x0

    .line 379
    const/16 v19, 0x1

    .line 381
    invoke-interface/range {v8 .. v13}, Landroidx/compose/material/ca;->a(JFLandroidx/compose/runtime/h0;I)J

    .line 384
    move-result-wide v8

    .line 385
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 388
    goto :goto_b

    .line 389
    :cond_15
    move-object v2, v10

    .line 390
    const/4 v0, 0x0

    .line 391
    const/16 v19, 0x1

    .line 393
    const v3, -0x2837e25a

    .line 396
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 399
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 402
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 405
    move-result-object v3

    .line 406
    check-cast v3, Landroidx/compose/ui/graphics/h2;

    .line 408
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 411
    move-result-wide v8

    .line 412
    :goto_b
    const/4 v11, 0x0

    .line 413
    move-object v13, v12

    .line 414
    const/4 v12, 0x0

    .line 415
    const/4 v10, 0x0

    .line 416
    const/4 v14, 0x0

    .line 417
    move v3, v15

    .line 418
    const/16 v15, 0xe

    .line 420
    move/from16 v20, v3

    .line 422
    const/16 v3, 0x4000

    .line 424
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 427
    move-result-object v8

    .line 428
    move-object v12, v13

    .line 429
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 432
    move-result-object v9

    .line 433
    invoke-interface {v1, v2, v9}, Landroidx/compose/foundation/layout/h0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 436
    move-result-object v2

    .line 437
    const v9, 0xe000

    .line 440
    and-int v9, v20, v9

    .line 442
    if-ne v9, v3, :cond_16

    .line 444
    move/from16 v9, v19

    .line 446
    goto :goto_c

    .line 447
    :cond_16
    move v9, v0

    .line 448
    :goto_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 451
    move-result-object v3

    .line 452
    if-nez v9, :cond_17

    .line 454
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 457
    move-result-object v9

    .line 458
    if-ne v3, v9, :cond_18

    .line 460
    :cond_17
    new-instance v3, Landroidx/compose/material/om;

    .line 462
    invoke-direct {v3, v5}, Landroidx/compose/material/om;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 465
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 468
    :cond_18
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 470
    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/q7;->j(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 473
    move-result-object v2

    .line 474
    sget v20, Landroidx/compose/material/rm;->d:F

    .line 476
    const/16 v19, 0x0

    .line 478
    const-wide/16 v21, 0x0

    .line 480
    const/16 v23, 0x4

    .line 482
    const/16 v24, 0x0

    .line 484
    invoke-static/range {v19 .. v24}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 487
    move-result-object v3

    .line 488
    invoke-static {v2, v6, v3}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 491
    move-result-object v2

    .line 492
    sget v3, Landroidx/compose/material/rm;->c:F

    .line 494
    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/u9;->o(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 497
    move-result-object v17

    .line 498
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 501
    move-result-object v19

    .line 502
    const-wide/16 v23, 0x0

    .line 504
    const/16 v20, 0x0

    .line 506
    const/16 v25, 0x18

    .line 508
    const/16 v26, 0x0

    .line 510
    invoke-static/range {v17 .. v26}, Landroidx/compose/ui/draw/f0;->h(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;ZJJILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 513
    move-result-object v2

    .line 514
    invoke-static {v8}, Landroidx/compose/material/rm;->w(Landroidx/compose/runtime/d9;)J

    .line 517
    move-result-wide v8

    .line 518
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 521
    move-result-object v3

    .line 522
    invoke-static {v2, v8, v9, v3}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 525
    move-result-object v2

    .line 526
    invoke-static {v2, v12, v0}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 529
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 532
    move-result v0

    .line 533
    if-eqz v0, :cond_1a

    .line 535
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 538
    goto :goto_d

    .line 539
    :cond_19
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 542
    :cond_1a
    :goto_d
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 545
    move-result-object v8

    .line 546
    if-eqz v8, :cond_1b

    .line 548
    new-instance v0, Landroidx/compose/material/pm;

    .line 550
    move/from16 v2, p1

    .line 552
    move/from16 v3, p2

    .line 554
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/pm;-><init>(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;I)V

    .line 557
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 559
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 562
    :cond_1b
    return-void
.end method

.method private static final t(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final u(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/rm;->t(Landroidx/compose/runtime/d9;)J

    .line 4
    move-result-wide v0

    .line 5
    sget p0, Landroidx/compose/material/rm;->a:F

    .line 7
    invoke-interface {p1, p0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result p0

    .line 11
    sget v2, Landroidx/compose/material/rm;->b:F

    .line 13
    invoke-interface {p1, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 16
    move-result v2

    .line 17
    invoke-static {p1, v0, v1, p0, v2}, Landroidx/compose/material/rm;->D(Landroidx/compose/ui/graphics/drawscope/f;JFF)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final v(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final w(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final x(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 14
    move-result p0

    .line 15
    int-to-long p0, p0

    .line 16
    const/16 v0, 0x20

    .line 18
    shl-long/2addr p0, v0

    .line 19
    const/4 v0, 0x0

    .line 20
    int-to-long v0, v0

    .line 21
    const-wide v2, 0xffffffffL

    .line 26
    and-long/2addr v0, v2

    .line 27
    or-long/2addr p0, v0

    .line 28
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method private static final y(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p6, p6, 0x1

    .line 3
    invoke-static {p6}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v7

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p5

    .line 13
    move-object v6, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/rm;->s(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

.method public static final synthetic z(Landroidx/compose/runtime/e5;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/rm;->l(Landroidx/compose/runtime/e5;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method
