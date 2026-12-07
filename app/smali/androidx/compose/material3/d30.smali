.class public final Landroidx/compose/material3/d30;
.super Ljava/lang/Object;
.source "Tab.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,439:1\n75#2:440\n75#2:441\n75#2:442\n67#3:443\n65#3,5:444\n71#3:455\n1247#4,6:449\n1282#4,6:463\n1832#5,7:456\n79#6:469\n77#6,8:470\n86#6,3:487\n89#6,2:496\n79#6,6:509\n86#6,3:524\n89#6,2:533\n93#6:538\n79#6,6:550\n86#6,3:565\n89#6,2:574\n93#6:579\n93#6:583\n347#7,9:478\n356#7:498\n347#7,9:515\n356#7,3:535\n347#7,9:556\n356#7,3:576\n357#7,2:581\n4206#8,6:490\n4206#8,6:527\n4206#8,6:568\n70#9:499\n67#9,9:500\n77#9:539\n70#9:540\n67#9,9:541\n77#9:580\n85#10:584\n113#11:585\n113#11:586\n113#11:587\n113#11:588\n113#11:589\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n*L\n98#1:440\n162#1:441\n234#1:442\n279#1:443\n279#1:444,5\n279#1:455\n279#1:449,6\n309#1:463,6\n279#1:456,7\n302#1:469\n302#1:470,8\n302#1:487,3\n302#1:496,2\n304#1:509,6\n304#1:524,3\n304#1:533,2\n304#1:538\n307#1:550,6\n307#1:565,3\n307#1:574,2\n307#1:579\n302#1:583\n302#1:478,9\n302#1:498\n304#1:515,9\n304#1:535,3\n307#1:556,9\n307#1:576,3\n302#1:581,2\n302#1:490,6\n304#1:527,6\n307#1:568,6\n304#1:499\n304#1:500,9\n304#1:539\n307#1:540\n307#1:541,9\n307#1:580\n279#1:584\n421#1:585\n424#1:586\n428#1:587\n432#1:588\n438#1:589\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0087\u0001\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0015\u0008\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0002\u0008\u00082\u0015\u0008\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0002\u0008\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u007f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00082\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00082\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001aw\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u001c\u0010\u0017\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0014\u00a2\u0006\u0002\u0008\u0008\u00a2\u0006\u0002\u0008\u0016H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a:\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0008H\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\u00032\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0002\u0008\u00082\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u00a2\u0006\u0002\u0008\u0008H\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a#\u0010%\u001a\u00020\u0003*\u00020 2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001aK\u0010.\u001a\u00020\u0003*\u00020 2\u0006\u0010(\u001a\u00020\'2\u0006\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008.\u0010/\"\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00102\"\u001a\u00109\u001a\u0002008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00086\u00102\u001a\u0004\u00087\u00108\"\u0014\u0010;\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u00102\"\u0014\u0010=\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u00102\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010?\"\u0014\u0010B\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u00102\u00a8\u0006D\u00b2\u0006\u000c\u0010C\u001a\u00020\u000b8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "selected",
        "Lkotlin/Function0;",
        "",
        "onClick",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "Landroidx/compose/runtime/q;",
        "text",
        "icon",
        "Landroidx/compose/ui/graphics/h2;",
        "selectedContentColor",
        "unselectedContentColor",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "i",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "f",
        "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "h",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "activeColor",
        "inactiveColor",
        "l",
        "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "j",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/layout/t2$a;",
        "Landroidx/compose/ui/layout/t2;",
        "textOrIconPlaceable",
        "",
        "tabHeight",
        "z",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "textPlaceable",
        "iconPlaceable",
        "tabWidth",
        "firstBaseline",
        "lastBaseline",
        "y",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "SmallTabHeight",
        "b",
        "LargeTabHeight",
        "c",
        "x",
        "()F",
        "HorizontalTextPadding",
        "d",
        "SingleLineTextBaselineWithIcon",
        "e",
        "DoubleLineTextBaselineWithIcon",
        "Landroidx/compose/ui/unit/a0;",
        "J",
        "IconDistanceFromBaseline",
        "g",
        "TextDistanceFromLeadingIcon",
        "color",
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
        "SMAP\nTab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,439:1\n75#2:440\n75#2:441\n75#2:442\n67#3:443\n65#3,5:444\n71#3:455\n1247#4,6:449\n1282#4,6:463\n1832#5,7:456\n79#6:469\n77#6,8:470\n86#6,3:487\n89#6,2:496\n79#6,6:509\n86#6,3:524\n89#6,2:533\n93#6:538\n79#6,6:550\n86#6,3:565\n89#6,2:574\n93#6:579\n93#6:583\n347#7,9:478\n356#7:498\n347#7,9:515\n356#7,3:535\n347#7,9:556\n356#7,3:576\n357#7,2:581\n4206#8,6:490\n4206#8,6:527\n4206#8,6:568\n70#9:499\n67#9,9:500\n77#9:539\n70#9:540\n67#9,9:541\n77#9:580\n85#10:584\n113#11:585\n113#11:586\n113#11:587\n113#11:588\n113#11:589\n*S KotlinDebug\n*F\n+ 1 Tab.kt\nandroidx/compose/material3/TabKt\n*L\n98#1:440\n162#1:441\n234#1:442\n279#1:443\n279#1:444,5\n279#1:455\n279#1:449,6\n309#1:463,6\n279#1:456,7\n302#1:469\n302#1:470,8\n302#1:487,3\n302#1:496,2\n304#1:509,6\n304#1:524,3\n304#1:533,2\n304#1:538\n307#1:550,6\n307#1:565,3\n307#1:574,2\n307#1:579\n302#1:583\n302#1:478,9\n302#1:498\n304#1:515,9\n304#1:535,3\n307#1:556,9\n307#1:576,3\n302#1:581,2\n302#1:490,6\n304#1:527,6\n307#1:568,6\n304#1:499\n304#1:500,9\n304#1:539\n307#1:540\n307#1:541,9\n307#1:580\n279#1:584\n421#1:585\n424#1:586\n428#1:587\n432#1:588\n438#1:589\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:J

.field private static final g:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lc0/b2;->a:Lc0/b2;

    .line 3
    invoke-virtual {v0}, Lc0/b2;->n()F

    .line 6
    move-result v0

    .line 7
    sput v0, Landroidx/compose/material3/d30;->a:F

    .line 9
    const/16 v0, 0x48

    .line 11
    int-to-float v0, v0

    .line 12
    sput v0, Landroidx/compose/material3/d30;->b:F

    .line 14
    const/16 v0, 0x10

    .line 16
    int-to-float v0, v0

    .line 17
    sput v0, Landroidx/compose/material3/d30;->c:F

    .line 19
    const/16 v0, 0xe

    .line 21
    int-to-float v0, v0

    .line 22
    sput v0, Landroidx/compose/material3/d30;->d:F

    .line 24
    const/4 v0, 0x6

    .line 25
    int-to-float v0, v0

    .line 26
    sput v0, Landroidx/compose/material3/d30;->e:F

    .line 28
    const/16 v0, 0x14

    .line 30
    invoke-static {v0}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 33
    move-result-wide v0

    .line 34
    sput-wide v0, Landroidx/compose/material3/d30;->f:J

    .line 36
    const/16 v0, 0x8

    .line 38
    int-to-float v0, v0

    .line 39
    sput v0, Landroidx/compose/material3/d30;->g:F

    .line 41
    return-void
.end method

.method public static synthetic a(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p14}, Landroidx/compose/material3/d30;->p(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/d30;->k(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p14}, Landroidx/compose/material3/d30;->g(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(JJZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/d30;->n(JJZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/d30;->o(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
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
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZJJ",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v12, p12

    .line 3
    move/from16 v13, p13

    .line 5
    const v0, -0x24734ada

    .line 8
    move-object/from16 v1, p11

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v13, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v12, 0x6

    .line 20
    move/from16 v5, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v12, 0x6

    .line 25
    move/from16 v5, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v12

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v12

    .line 41
    :goto_1
    and-int/lit8 v3, v13, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v9, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v12, 0x30

    .line 52
    move-object/from16 v9, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v13, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v3, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v3, v12, 0x180

    .line 79
    if-nez v3, :cond_6

    .line 81
    move-object/from16 v3, p2

    .line 83
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_8

    .line 89
    const/16 v4, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v4, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v4

    .line 95
    :goto_5
    and-int/lit8 v4, v13, 0x8

    .line 97
    if-eqz v4, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move-object/from16 v4, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v4, v12, 0xc00

    .line 106
    if-nez v4, :cond_9

    .line 108
    move-object/from16 v4, p3

    .line 110
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_b

    .line 116
    const/16 v6, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v6, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v6

    .line 122
    :goto_7
    and-int/lit8 v6, v13, 0x10

    .line 124
    if-eqz v6, :cond_d

    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 128
    :cond_c
    move-object/from16 v7, p4

    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v7, v12, 0x6000

    .line 133
    if-nez v7, :cond_c

    .line 135
    move-object/from16 v7, p4

    .line 137
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_e

    .line 143
    const/16 v8, 0x4000

    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v8, 0x2000

    .line 148
    :goto_8
    or-int/2addr v2, v8

    .line 149
    :goto_9
    and-int/lit8 v8, v13, 0x20

    .line 151
    const/high16 v10, 0x30000

    .line 153
    if-eqz v8, :cond_10

    .line 155
    or-int/2addr v2, v10

    .line 156
    :cond_f
    move/from16 v10, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v10, v12

    .line 160
    if-nez v10, :cond_f

    .line 162
    move/from16 v10, p5

    .line 164
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_11

    .line 170
    const/high16 v11, 0x20000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v11, 0x10000

    .line 175
    :goto_a
    or-int/2addr v2, v11

    .line 176
    :goto_b
    const/high16 v11, 0x180000

    .line 178
    and-int/2addr v11, v12

    .line 179
    if-nez v11, :cond_13

    .line 181
    and-int/lit8 v11, v13, 0x40

    .line 183
    move-wide/from16 v14, p6

    .line 185
    if-nez v11, :cond_12

    .line 187
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 190
    move-result v11

    .line 191
    if-eqz v11, :cond_12

    .line 193
    const/high16 v11, 0x100000

    .line 195
    goto :goto_c

    .line 196
    :cond_12
    const/high16 v11, 0x80000

    .line 198
    :goto_c
    or-int/2addr v2, v11

    .line 199
    goto :goto_d

    .line 200
    :cond_13
    move-wide/from16 v14, p6

    .line 202
    :goto_d
    const/high16 v11, 0xc00000

    .line 204
    and-int/2addr v11, v12

    .line 205
    if-nez v11, :cond_15

    .line 207
    and-int/lit16 v11, v13, 0x80

    .line 209
    move/from16 p11, v2

    .line 211
    move-wide/from16 v2, p8

    .line 213
    if-nez v11, :cond_14

    .line 215
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 218
    move-result v11

    .line 219
    if-eqz v11, :cond_14

    .line 221
    const/high16 v11, 0x800000

    .line 223
    goto :goto_e

    .line 224
    :cond_14
    const/high16 v11, 0x400000

    .line 226
    :goto_e
    or-int v11, p11, v11

    .line 228
    goto :goto_f

    .line 229
    :cond_15
    move/from16 p11, v2

    .line 231
    move-wide/from16 v2, p8

    .line 233
    move/from16 v11, p11

    .line 235
    :goto_f
    and-int/lit16 v0, v13, 0x100

    .line 237
    const/high16 v17, 0x6000000

    .line 239
    if-eqz v0, :cond_17

    .line 241
    or-int v11, v11, v17

    .line 243
    :cond_16
    move/from16 v17, v0

    .line 245
    move-object/from16 v0, p10

    .line 247
    goto :goto_11

    .line 248
    :cond_17
    and-int v17, v12, v17

    .line 250
    if-nez v17, :cond_16

    .line 252
    move/from16 v17, v0

    .line 254
    move-object/from16 v0, p10

    .line 256
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 259
    move-result v18

    .line 260
    if-eqz v18, :cond_18

    .line 262
    const/high16 v18, 0x4000000

    .line 264
    goto :goto_10

    .line 265
    :cond_18
    const/high16 v18, 0x2000000

    .line 267
    :goto_10
    or-int v11, v11, v18

    .line 269
    :goto_11
    const v18, 0x2492493

    .line 272
    and-int v0, v11, v18

    .line 274
    const v2, 0x2492492

    .line 277
    const/4 v3, 0x1

    .line 278
    if-eq v0, v2, :cond_19

    .line 280
    move v0, v3

    .line 281
    goto :goto_12

    .line 282
    :cond_19
    const/4 v0, 0x0

    .line 283
    :goto_12
    and-int/lit8 v2, v11, 0x1

    .line 285
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_25

    .line 291
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 294
    and-int/lit8 v0, v12, 0x1

    .line 296
    const v2, -0x1c00001

    .line 299
    const v18, -0x380001

    .line 302
    if-eqz v0, :cond_1e

    .line 304
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_1a

    .line 310
    goto :goto_14

    .line 311
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 314
    and-int/lit8 v0, v13, 0x40

    .line 316
    if-eqz v0, :cond_1b

    .line 318
    and-int v11, v11, v18

    .line 320
    :cond_1b
    and-int/lit16 v0, v13, 0x80

    .line 322
    if-eqz v0, :cond_1c

    .line 324
    and-int/2addr v11, v2

    .line 325
    :cond_1c
    move-wide/from16 v18, p8

    .line 327
    :cond_1d
    move-object/from16 v6, p10

    .line 329
    :goto_13
    move v8, v10

    .line 330
    move v0, v11

    .line 331
    goto :goto_16

    .line 332
    :cond_1e
    :goto_14
    if-eqz v6, :cond_1f

    .line 334
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 336
    move-object v7, v0

    .line 337
    :cond_1f
    if-eqz v8, :cond_20

    .line 339
    move v10, v3

    .line 340
    :cond_20
    and-int/lit8 v0, v13, 0x40

    .line 342
    if-eqz v0, :cond_21

    .line 344
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 347
    move-result-object v0

    .line 348
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 351
    move-result-object v0

    .line 352
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 354
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 357
    move-result-wide v14

    .line 358
    and-int v11, v11, v18

    .line 360
    :cond_21
    and-int/lit16 v0, v13, 0x80

    .line 362
    if-eqz v0, :cond_22

    .line 364
    and-int v0, v11, v2

    .line 366
    move v11, v0

    .line 367
    move-wide/from16 v18, v14

    .line 369
    goto :goto_15

    .line 370
    :cond_22
    move-wide/from16 v18, p8

    .line 372
    :goto_15
    if-eqz v17, :cond_1d

    .line 374
    const/4 v0, 0x0

    .line 375
    move-object v6, v0

    .line 376
    goto :goto_13

    .line 377
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 380
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result v2

    .line 384
    if-eqz v2, :cond_23

    .line 386
    const/4 v2, -0x1

    .line 387
    const-string v10, "androidx.compose.material3.LeadingIconTab (Tab.kt:164)"

    .line 389
    const v11, -0x24734ada

    .line 392
    invoke-static {v11, v0, v2, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 395
    :cond_23
    const/4 v2, 0x1

    .line 396
    const/4 v10, 0x0

    .line 397
    const/4 v11, 0x2

    .line 398
    const/16 v16, 0x0

    .line 400
    move/from16 p4, v2

    .line 402
    move/from16 p5, v10

    .line 404
    move/from16 p8, v11

    .line 406
    move-wide/from16 p6, v14

    .line 408
    move-object/from16 p9, v16

    .line 410
    invoke-static/range {p4 .. p9}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 413
    move-result-object v2

    .line 414
    move v10, v3

    .line 415
    new-instance v3, Landroidx/compose/material3/d30$a;

    .line 417
    move-object v11, v7

    .line 418
    move-object v7, v2

    .line 419
    move v2, v10

    .line 420
    move-object v10, v4

    .line 421
    move-object v4, v11

    .line 422
    move-object/from16 v11, p2

    .line 424
    invoke-direct/range {v3 .. v11}, Landroidx/compose/material3/d30$a;-><init>(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 427
    const/16 v5, 0x36

    .line 429
    const v7, 0x6d22fbea

    .line 432
    invoke-static {v7, v2, v3, v1, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 435
    move-result-object v2

    .line 436
    shr-int/lit8 v3, v0, 0x12

    .line 438
    and-int/lit8 v5, v3, 0xe

    .line 440
    or-int/lit16 v5, v5, 0xc00

    .line 442
    and-int/lit8 v3, v3, 0x70

    .line 444
    or-int/2addr v3, v5

    .line 445
    shl-int/lit8 v0, v0, 0x6

    .line 447
    and-int/lit16 v0, v0, 0x380

    .line 449
    or-int/2addr v0, v3

    .line 450
    move/from16 p8, p0

    .line 452
    move/from16 p11, v0

    .line 454
    move-object/from16 p10, v1

    .line 456
    move-object/from16 p9, v2

    .line 458
    move-wide/from16 p4, v14

    .line 460
    move-wide/from16 p6, v18

    .line 462
    invoke-static/range {p4 .. p11}, Landroidx/compose/material3/d30;->l(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 465
    move-object/from16 v0, p10

    .line 467
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 470
    move-result v1

    .line 471
    if-eqz v1, :cond_24

    .line 473
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 476
    :cond_24
    move-object v5, v4

    .line 477
    move-object v11, v6

    .line 478
    move v6, v8

    .line 479
    move-wide/from16 v9, v18

    .line 481
    :goto_17
    move-wide v7, v14

    .line 482
    goto :goto_18

    .line 483
    :cond_25
    move-object v0, v1

    .line 484
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 487
    move-object/from16 v11, p10

    .line 489
    move-object v5, v7

    .line 490
    move v6, v10

    .line 491
    move-wide/from16 v9, p8

    .line 493
    goto :goto_17

    .line 494
    :goto_18
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 497
    move-result-object v14

    .line 498
    if-eqz v14, :cond_26

    .line 500
    new-instance v0, Landroidx/compose/material3/a30;

    .line 502
    move/from16 v1, p0

    .line 504
    move-object/from16 v2, p1

    .line 506
    move-object/from16 v3, p2

    .line 508
    move-object/from16 v4, p3

    .line 510
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/a30;-><init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;II)V

    .line 513
    check-cast v14, Landroidx/compose/runtime/m6;

    .line 515
    invoke-virtual {v14, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 518
    :cond_26
    return-void
.end method

.method private static final g(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 15

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    move v1, p0

    .line 8
    move-object/from16 v2, p1

    .line 10
    move-object/from16 v3, p2

    .line 12
    move-object/from16 v4, p3

    .line 14
    move-object/from16 v5, p4

    .line 16
    move/from16 v6, p5

    .line 18
    move-wide/from16 v7, p6

    .line 20
    move-wide/from16 v9, p8

    .line 22
    move-object/from16 v11, p10

    .line 24
    move/from16 v14, p12

    .line 26
    move-object/from16 v12, p13

    .line 28
    invoke-static/range {v1 .. v14}, Landroidx/compose/material3/d30;->f(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p0
.end method

.method public static final h(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZJJ",
            "Landroidx/compose/foundation/interaction/j;",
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
    move/from16 v11, p11

    .line 3
    move/from16 v12, p12

    .line 5
    const v0, -0x5dc429d5

    .line 8
    move-object/from16 v1, p10

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v1, v12, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    or-int/lit8 v1, v11, 0x6

    .line 20
    move/from16 v5, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v1, v11, 0x6

    .line 25
    move/from16 v5, p0

    .line 27
    if-nez v1, :cond_2

    .line 29
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int/2addr v1, v11

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v1, v11

    .line 41
    :goto_1
    and-int/lit8 v2, v12, 0x2

    .line 43
    if-eqz v2, :cond_4

    .line 45
    or-int/lit8 v1, v1, 0x30

    .line 47
    :cond_3
    move-object/from16 v2, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v2, v11, 0x30

    .line 52
    if-nez v2, :cond_3

    .line 54
    move-object/from16 v2, p1

    .line 56
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_5

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v1, v3

    .line 68
    :goto_3
    and-int/lit8 v3, v12, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v1, v1, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v11, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_8

    .line 89
    const/16 v6, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v6, 0x80

    .line 94
    :goto_4
    or-int/2addr v1, v6

    .line 95
    :goto_5
    and-int/lit8 v6, v12, 0x8

    .line 97
    if-eqz v6, :cond_a

    .line 99
    or-int/lit16 v1, v1, 0xc00

    .line 101
    :cond_9
    move/from16 v8, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v8, v11, 0xc00

    .line 106
    if-nez v8, :cond_9

    .line 108
    move/from16 v8, p3

    .line 110
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v9

    .line 114
    if-eqz v9, :cond_b

    .line 116
    const/16 v9, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v9, 0x400

    .line 121
    :goto_6
    or-int/2addr v1, v9

    .line 122
    :goto_7
    and-int/lit16 v9, v11, 0x6000

    .line 124
    if-nez v9, :cond_e

    .line 126
    and-int/lit8 v9, v12, 0x10

    .line 128
    if-nez v9, :cond_c

    .line 130
    move-wide/from16 v9, p4

    .line 132
    invoke-interface {v7, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 135
    move-result v13

    .line 136
    if-eqz v13, :cond_d

    .line 138
    const/16 v13, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-wide/from16 v9, p4

    .line 143
    :cond_d
    const/16 v13, 0x2000

    .line 145
    :goto_8
    or-int/2addr v1, v13

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-wide/from16 v9, p4

    .line 149
    :goto_9
    const/high16 v13, 0x30000

    .line 151
    and-int/2addr v13, v11

    .line 152
    if-nez v13, :cond_11

    .line 154
    and-int/lit8 v13, v12, 0x20

    .line 156
    if-nez v13, :cond_f

    .line 158
    move-wide/from16 v13, p6

    .line 160
    invoke-interface {v7, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 163
    move-result v15

    .line 164
    if-eqz v15, :cond_10

    .line 166
    const/high16 v15, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    move-wide/from16 v13, p6

    .line 171
    :cond_10
    const/high16 v15, 0x10000

    .line 173
    :goto_a
    or-int/2addr v1, v15

    .line 174
    goto :goto_b

    .line 175
    :cond_11
    move-wide/from16 v13, p6

    .line 177
    :goto_b
    and-int/lit8 v15, v12, 0x40

    .line 179
    const/high16 v16, 0x180000

    .line 181
    if-eqz v15, :cond_12

    .line 183
    or-int v1, v1, v16

    .line 185
    move-object/from16 v0, p8

    .line 187
    goto :goto_d

    .line 188
    :cond_12
    and-int v16, v11, v16

    .line 190
    move-object/from16 v0, p8

    .line 192
    if-nez v16, :cond_14

    .line 194
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 197
    move-result v17

    .line 198
    if-eqz v17, :cond_13

    .line 200
    const/high16 v17, 0x100000

    .line 202
    goto :goto_c

    .line 203
    :cond_13
    const/high16 v17, 0x80000

    .line 205
    :goto_c
    or-int v1, v1, v17

    .line 207
    :cond_14
    :goto_d
    and-int/lit16 v0, v12, 0x80

    .line 209
    const/high16 v17, 0xc00000

    .line 211
    if-eqz v0, :cond_16

    .line 213
    or-int v1, v1, v17

    .line 215
    :cond_15
    move-object/from16 v0, p9

    .line 217
    goto :goto_f

    .line 218
    :cond_16
    and-int v0, v11, v17

    .line 220
    if-nez v0, :cond_15

    .line 222
    move-object/from16 v0, p9

    .line 224
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 227
    move-result v17

    .line 228
    if-eqz v17, :cond_17

    .line 230
    const/high16 v17, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_17
    const/high16 v17, 0x400000

    .line 235
    :goto_e
    or-int v1, v1, v17

    .line 237
    :goto_f
    const v17, 0x492493

    .line 240
    and-int v0, v1, v17

    .line 242
    move/from16 p10, v1

    .line 244
    const v1, 0x492492

    .line 247
    const/4 v2, 0x1

    .line 248
    if-eq v0, v1, :cond_18

    .line 250
    move v0, v2

    .line 251
    goto :goto_10

    .line 252
    :cond_18
    const/4 v0, 0x0

    .line 253
    :goto_10
    and-int/lit8 v1, p10, 0x1

    .line 255
    invoke-interface {v7, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_23

    .line 261
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u0()V

    .line 264
    and-int/lit8 v0, v11, 0x1

    .line 266
    const v1, -0x70001

    .line 269
    const v17, -0xe001

    .line 272
    if-eqz v0, :cond_1c

    .line 274
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->H()Z

    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_19

    .line 280
    goto :goto_13

    .line 281
    :cond_19
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 284
    and-int/lit8 v0, v12, 0x10

    .line 286
    if-eqz v0, :cond_1a

    .line 288
    and-int v0, p10, v17

    .line 290
    goto :goto_11

    .line 291
    :cond_1a
    move/from16 v0, p10

    .line 293
    :goto_11
    and-int/lit8 v3, v12, 0x20

    .line 295
    if-eqz v3, :cond_1b

    .line 297
    and-int/2addr v0, v1

    .line 298
    :cond_1b
    move-wide/from16 v21, v13

    .line 300
    move-object v14, v4

    .line 301
    move-wide/from16 v3, v21

    .line 303
    move-object/from16 v16, p8

    .line 305
    :goto_12
    move/from16 v18, v8

    .line 307
    const v1, -0x5dc429d5

    .line 310
    goto :goto_15

    .line 311
    :cond_1c
    :goto_13
    if-eqz v3, :cond_1d

    .line 313
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 315
    move-object v4, v0

    .line 316
    :cond_1d
    if-eqz v6, :cond_1e

    .line 318
    move v8, v2

    .line 319
    :cond_1e
    and-int/lit8 v0, v12, 0x10

    .line 321
    if-eqz v0, :cond_1f

    .line 323
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 326
    move-result-object v0

    .line 327
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 333
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 336
    move-result-wide v9

    .line 337
    and-int v0, p10, v17

    .line 339
    goto :goto_14

    .line 340
    :cond_1f
    move/from16 v0, p10

    .line 342
    :goto_14
    and-int/lit8 v3, v12, 0x20

    .line 344
    if-eqz v3, :cond_20

    .line 346
    and-int/2addr v0, v1

    .line 347
    move-wide v13, v9

    .line 348
    :cond_20
    if-eqz v15, :cond_1b

    .line 350
    const/4 v1, 0x0

    .line 351
    move-wide/from16 v21, v13

    .line 353
    move-object v14, v4

    .line 354
    move-wide/from16 v3, v21

    .line 356
    move-object/from16 v16, v1

    .line 358
    goto :goto_12

    .line 359
    :goto_15
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->i0()V

    .line 362
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 365
    move-result v6

    .line 366
    if-eqz v6, :cond_21

    .line 368
    const/4 v6, -0x1

    .line 369
    const-string v8, "androidx.compose.material3.Tab (Tab.kt:237)"

    .line 371
    invoke-static {v1, v0, v6, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 374
    :cond_21
    const/4 v1, 0x1

    .line 375
    const/4 v6, 0x0

    .line 376
    const/4 v8, 0x2

    .line 377
    const/4 v13, 0x0

    .line 378
    move/from16 p2, v1

    .line 380
    move/from16 p3, v6

    .line 382
    move/from16 p6, v8

    .line 384
    move-wide/from16 p4, v9

    .line 386
    move-object/from16 p7, v13

    .line 388
    invoke-static/range {p2 .. p7}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 391
    move-result-object v17

    .line 392
    new-instance v13, Landroidx/compose/material3/d30$c;

    .line 394
    move-object/from16 v19, p1

    .line 396
    move-object/from16 v20, p9

    .line 398
    move v15, v5

    .line 399
    invoke-direct/range {v13 .. v20}, Landroidx/compose/material3/d30$c;-><init>(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V

    .line 402
    const/16 v1, 0x36

    .line 404
    const v5, 0x434457e7

    .line 407
    invoke-static {v5, v2, v13, v7, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 410
    move-result-object v6

    .line 411
    shr-int/lit8 v1, v0, 0xc

    .line 413
    and-int/lit8 v2, v1, 0xe

    .line 415
    or-int/lit16 v2, v2, 0xc00

    .line 417
    and-int/lit8 v1, v1, 0x70

    .line 419
    or-int/2addr v1, v2

    .line 420
    shl-int/lit8 v0, v0, 0x6

    .line 422
    and-int/lit16 v0, v0, 0x380

    .line 424
    or-int v8, v1, v0

    .line 426
    move/from16 v5, p0

    .line 428
    move-wide v1, v9

    .line 429
    invoke-static/range {v1 .. v8}, Landroidx/compose/material3/d30;->l(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 432
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 435
    move-result v0

    .line 436
    if-eqz v0, :cond_22

    .line 438
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 441
    :cond_22
    move-object v0, v7

    .line 442
    move-wide v5, v9

    .line 443
    move-object/from16 v9, v16

    .line 445
    move-wide v7, v3

    .line 446
    move-object v3, v14

    .line 447
    move/from16 v4, v18

    .line 449
    goto :goto_16

    .line 450
    :cond_23
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 453
    move-object v3, v4

    .line 454
    move-object v0, v7

    .line 455
    move v4, v8

    .line 456
    move-wide v5, v9

    .line 457
    move-wide v7, v13

    .line 458
    move-object/from16 v9, p8

    .line 460
    :goto_16
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 463
    move-result-object v13

    .line 464
    if-eqz v13, :cond_24

    .line 466
    new-instance v0, Landroidx/compose/material3/y20;

    .line 468
    move/from16 v1, p0

    .line 470
    move-object/from16 v2, p1

    .line 472
    move-object/from16 v10, p9

    .line 474
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/y20;-><init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;II)V

    .line 477
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 479
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 482
    :cond_24
    return-void
.end method

.method public static final i(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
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
            "Landroidx/compose/ui/g0;",
            "Z",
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
            ">;JJ",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v12, p12

    .line 3
    move/from16 v13, p13

    .line 5
    const v0, 0x3c7ff1ed

    .line 8
    move-object/from16 v1, p11

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v13, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v12, 0x6

    .line 20
    move/from16 v14, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v12, 0x6

    .line 25
    move/from16 v14, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v12

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v12

    .line 41
    :goto_1
    and-int/lit8 v3, v13, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v15, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v12, 0x30

    .line 52
    move-object/from16 v15, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v13, 0x4

    .line 70
    if-eqz v3, :cond_7

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    :cond_6
    move-object/from16 v4, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v4, v12, 0x180

    .line 79
    if-nez v4, :cond_6

    .line 81
    move-object/from16 v4, p2

    .line 83
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v13, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    :cond_9
    move/from16 v6, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v12, 0xc00

    .line 106
    if-nez v6, :cond_9

    .line 108
    move/from16 v6, p3

    .line 110
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 116
    const/16 v7, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v7

    .line 122
    :goto_7
    and-int/lit8 v7, v13, 0x10

    .line 124
    if-eqz v7, :cond_d

    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 128
    :cond_c
    move-object/from16 v8, p4

    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v8, v12, 0x6000

    .line 133
    if-nez v8, :cond_c

    .line 135
    move-object/from16 v8, p4

    .line 137
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 140
    move-result v9

    .line 141
    if-eqz v9, :cond_e

    .line 143
    const/16 v9, 0x4000

    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v9, 0x2000

    .line 148
    :goto_8
    or-int/2addr v2, v9

    .line 149
    :goto_9
    and-int/lit8 v9, v13, 0x20

    .line 151
    const/high16 v10, 0x30000

    .line 153
    if-eqz v9, :cond_10

    .line 155
    or-int/2addr v2, v10

    .line 156
    :cond_f
    move-object/from16 v10, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v10, v12

    .line 160
    if-nez v10, :cond_f

    .line 162
    move-object/from16 v10, p5

    .line 164
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_11

    .line 170
    const/high16 v11, 0x20000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v11, 0x10000

    .line 175
    :goto_a
    or-int/2addr v2, v11

    .line 176
    :goto_b
    const/high16 v11, 0x180000

    .line 178
    and-int/2addr v11, v12

    .line 179
    if-nez v11, :cond_14

    .line 181
    and-int/lit8 v11, v13, 0x40

    .line 183
    if-nez v11, :cond_12

    .line 185
    move v11, v2

    .line 186
    move/from16 p11, v3

    .line 188
    move-wide/from16 v2, p6

    .line 190
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 193
    move-result v16

    .line 194
    if-eqz v16, :cond_13

    .line 196
    const/high16 v16, 0x100000

    .line 198
    goto :goto_c

    .line 199
    :cond_12
    move v11, v2

    .line 200
    move/from16 p11, v3

    .line 202
    move-wide/from16 v2, p6

    .line 204
    :cond_13
    const/high16 v16, 0x80000

    .line 206
    :goto_c
    or-int v11, v11, v16

    .line 208
    goto :goto_d

    .line 209
    :cond_14
    move v11, v2

    .line 210
    move/from16 p11, v3

    .line 212
    move-wide/from16 v2, p6

    .line 214
    :goto_d
    const/high16 v16, 0xc00000

    .line 216
    and-int v17, v12, v16

    .line 218
    if-nez v17, :cond_16

    .line 220
    and-int/lit16 v0, v13, 0x80

    .line 222
    move-wide/from16 v2, p8

    .line 224
    if-nez v0, :cond_15

    .line 226
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_15

    .line 232
    const/high16 v0, 0x800000

    .line 234
    goto :goto_e

    .line 235
    :cond_15
    const/high16 v0, 0x400000

    .line 237
    :goto_e
    or-int/2addr v11, v0

    .line 238
    goto :goto_f

    .line 239
    :cond_16
    move-wide/from16 v2, p8

    .line 241
    :goto_f
    and-int/lit16 v0, v13, 0x100

    .line 243
    const/high16 v18, 0x6000000

    .line 245
    if-eqz v0, :cond_18

    .line 247
    or-int v11, v11, v18

    .line 249
    :cond_17
    move/from16 v18, v0

    .line 251
    move-object/from16 v0, p10

    .line 253
    goto :goto_11

    .line 254
    :cond_18
    and-int v18, v12, v18

    .line 256
    if-nez v18, :cond_17

    .line 258
    move/from16 v18, v0

    .line 260
    move-object/from16 v0, p10

    .line 262
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 265
    move-result v19

    .line 266
    if-eqz v19, :cond_19

    .line 268
    const/high16 v19, 0x4000000

    .line 270
    goto :goto_10

    .line 271
    :cond_19
    const/high16 v19, 0x2000000

    .line 273
    :goto_10
    or-int v11, v11, v19

    .line 275
    :goto_11
    const v19, 0x2492493

    .line 278
    and-int v0, v11, v19

    .line 280
    const v2, 0x2492492

    .line 283
    const/4 v3, 0x1

    .line 284
    if-eq v0, v2, :cond_1a

    .line 286
    move v0, v3

    .line 287
    goto :goto_12

    .line 288
    :cond_1a
    const/4 v0, 0x0

    .line 289
    :goto_12
    and-int/lit8 v2, v11, 0x1

    .line 291
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 294
    move-result v0

    .line 295
    if-eqz v0, :cond_29

    .line 297
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 300
    and-int/lit8 v0, v12, 0x1

    .line 302
    const v2, -0x1c00001

    .line 305
    const v19, -0x380001

    .line 308
    const/16 v20, 0x0

    .line 310
    if-eqz v0, :cond_1e

    .line 312
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_1b

    .line 318
    goto :goto_13

    .line 319
    :cond_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 322
    and-int/lit8 v0, v13, 0x40

    .line 324
    if-eqz v0, :cond_1c

    .line 326
    and-int v11, v11, v19

    .line 328
    :cond_1c
    and-int/lit16 v0, v13, 0x80

    .line 330
    if-eqz v0, :cond_1d

    .line 332
    and-int/2addr v11, v2

    .line 333
    :cond_1d
    move-wide/from16 v18, p6

    .line 335
    move-object/from16 v22, p10

    .line 337
    move/from16 v17, v6

    .line 339
    move-object/from16 v2, v20

    .line 341
    const v0, 0x3c7ff1ed

    .line 344
    move-wide/from16 v20, p8

    .line 346
    goto :goto_16

    .line 347
    :cond_1e
    :goto_13
    if-eqz p11, :cond_1f

    .line 349
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 351
    move-object v4, v0

    .line 352
    :cond_1f
    if-eqz v5, :cond_20

    .line 354
    move v6, v3

    .line 355
    :cond_20
    if-eqz v7, :cond_21

    .line 357
    move-object/from16 v8, v20

    .line 359
    :cond_21
    if-eqz v9, :cond_22

    .line 361
    move-object/from16 v10, v20

    .line 363
    :cond_22
    and-int/lit8 v0, v13, 0x40

    .line 365
    if-eqz v0, :cond_23

    .line 367
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 370
    move-result-object v0

    .line 371
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 374
    move-result-object v0

    .line 375
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 377
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 380
    move-result-wide v21

    .line 381
    and-int v11, v11, v19

    .line 383
    goto :goto_14

    .line 384
    :cond_23
    move-wide/from16 v21, p6

    .line 386
    :goto_14
    and-int/lit16 v0, v13, 0x80

    .line 388
    if-eqz v0, :cond_24

    .line 390
    and-int v0, v11, v2

    .line 392
    move v11, v0

    .line 393
    move-wide/from16 v23, v21

    .line 395
    goto :goto_15

    .line 396
    :cond_24
    move-wide/from16 v23, p8

    .line 398
    :goto_15
    move/from16 v17, v6

    .line 400
    move-object/from16 v2, v20

    .line 402
    if-eqz v18, :cond_25

    .line 404
    move-wide/from16 v18, v21

    .line 406
    const v0, 0x3c7ff1ed

    .line 409
    move-object/from16 v22, v2

    .line 411
    move-wide/from16 v20, v23

    .line 413
    goto :goto_16

    .line 414
    :cond_25
    move-wide/from16 v18, v21

    .line 416
    move-wide/from16 v20, v23

    .line 418
    const v0, 0x3c7ff1ed

    .line 421
    move-object/from16 v22, p10

    .line 423
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 426
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 429
    move-result v5

    .line 430
    if-eqz v5, :cond_26

    .line 432
    const/4 v5, -0x1

    .line 433
    const-string v6, "androidx.compose.material3.Tab (Tab.kt:100)"

    .line 435
    invoke-static {v0, v11, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 438
    :cond_26
    const/16 v0, 0x36

    .line 440
    if-nez v8, :cond_27

    .line 442
    const v5, 0x6d214fd5

    .line 445
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 448
    :goto_17
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 451
    move/from16 v5, v16

    .line 453
    goto :goto_18

    .line 454
    :cond_27
    const v2, 0x6d214fd6

    .line 457
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 460
    new-instance v2, Landroidx/compose/material3/d30$d;

    .line 462
    invoke-direct {v2, v8}, Landroidx/compose/material3/d30$d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 465
    const v5, -0x680681c4

    .line 468
    invoke-static {v5, v3, v2, v1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 471
    move-result-object v2

    .line 472
    goto :goto_17

    .line 473
    :goto_18
    invoke-static {v4}, Landroidx/compose/material3/k2;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 476
    move-result-object v16

    .line 477
    new-instance v6, Landroidx/compose/material3/d30$b;

    .line 479
    invoke-direct {v6, v2, v10}, Landroidx/compose/material3/d30$b;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 482
    const v2, -0x3601c460    # -2082676.0f

    .line 485
    invoke-static {v2, v3, v6, v1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 488
    move-result-object v23

    .line 489
    and-int/lit8 v0, v11, 0xe

    .line 491
    or-int/2addr v0, v5

    .line 492
    and-int/lit8 v2, v11, 0x70

    .line 494
    or-int/2addr v0, v2

    .line 495
    and-int/lit16 v2, v11, 0x1c00

    .line 497
    or-int/2addr v0, v2

    .line 498
    shr-int/lit8 v2, v11, 0x6

    .line 500
    const v3, 0xe000

    .line 503
    and-int/2addr v3, v2

    .line 504
    or-int/2addr v0, v3

    .line 505
    const/high16 v3, 0x70000

    .line 507
    and-int/2addr v3, v2

    .line 508
    or-int/2addr v0, v3

    .line 509
    const/high16 v3, 0x380000

    .line 511
    and-int/2addr v2, v3

    .line 512
    or-int v25, v0, v2

    .line 514
    const/16 v26, 0x0

    .line 516
    move-object/from16 v24, v1

    .line 518
    invoke-static/range {v14 .. v26}, Landroidx/compose/material3/d30;->h(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 521
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 524
    move-result v0

    .line 525
    if-eqz v0, :cond_28

    .line 527
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 530
    :cond_28
    move-object v3, v4

    .line 531
    move-object v5, v8

    .line 532
    move-object v6, v10

    .line 533
    move/from16 v4, v17

    .line 535
    move-wide/from16 v7, v18

    .line 537
    move-wide/from16 v9, v20

    .line 539
    move-object/from16 v11, v22

    .line 541
    goto :goto_19

    .line 542
    :cond_29
    move-object/from16 v24, v1

    .line 544
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->E()V

    .line 547
    move-object/from16 v11, p10

    .line 549
    move-object v3, v4

    .line 550
    move v4, v6

    .line 551
    move-object v5, v8

    .line 552
    move-object v6, v10

    .line 553
    move-wide/from16 v7, p6

    .line 555
    move-wide/from16 v9, p8

    .line 557
    :goto_19
    invoke-interface/range {v24 .. v24}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 560
    move-result-object v14

    .line 561
    if-eqz v14, :cond_2a

    .line 563
    new-instance v0, Landroidx/compose/material3/z20;

    .line 565
    move/from16 v1, p0

    .line 567
    move-object/from16 v2, p1

    .line 569
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/z20;-><init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;II)V

    .line 572
    check-cast v14, Landroidx/compose/runtime/m6;

    .line 574
    invoke-virtual {v14, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 577
    :cond_2a
    return-void
.end method

.method private static final j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 16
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
            ">;",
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
    move/from16 v2, p3

    .line 7
    const v3, -0x5075dc56

    .line 10
    move-object/from16 v4, p2

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v2, 0x6

    .line 18
    const/4 v6, 0x2

    .line 19
    const/4 v7, 0x4

    .line 20
    if-nez v5, :cond_1

    .line 22
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_0

    .line 28
    move v5, v7

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v5, v6

    .line 31
    :goto_0
    or-int/2addr v5, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v2

    .line 34
    :goto_1
    and-int/lit8 v8, v2, 0x30

    .line 36
    const/16 v9, 0x20

    .line 38
    if-nez v8, :cond_3

    .line 40
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    or-int/2addr v5, v8

    .line 51
    :cond_3
    and-int/lit8 v8, v5, 0x13

    .line 53
    const/4 v10, 0x1

    .line 54
    const/16 v11, 0x12

    .line 56
    const/4 v12, 0x0

    .line 57
    if-eq v8, v11, :cond_4

    .line 59
    move v8, v10

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v8, v12

    .line 62
    :goto_3
    and-int/lit8 v11, v5, 0x1

    .line 64
    invoke-interface {v4, v8, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_18

    .line 70
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 73
    move-result v8

    .line 74
    if-eqz v8, :cond_5

    .line 76
    const/4 v8, -0x1

    .line 77
    const-string v11, "androidx.compose.material3.TabBaselineLayout (Tab.kt:300)"

    .line 79
    invoke-static {v3, v5, v8, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 82
    :cond_5
    and-int/lit8 v3, v5, 0xe

    .line 84
    if-ne v3, v7, :cond_6

    .line 86
    move v7, v10

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move v7, v12

    .line 89
    :goto_4
    and-int/lit8 v8, v5, 0x70

    .line 91
    if-ne v8, v9, :cond_7

    .line 93
    goto :goto_5

    .line 94
    :cond_7
    move v10, v12

    .line 95
    :goto_5
    or-int/2addr v7, v10

    .line 96
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 99
    move-result-object v8

    .line 100
    if-nez v7, :cond_8

    .line 102
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 104
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 107
    move-result-object v7

    .line 108
    if-ne v8, v7, :cond_9

    .line 110
    :cond_8
    new-instance v8, Landroidx/compose/material3/d30$e;

    .line 112
    invoke-direct {v8, v0, v1}, Landroidx/compose/material3/d30$e;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 115
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 118
    :cond_9
    check-cast v8, Landroidx/compose/ui/layout/f1;

    .line 120
    sget-object v7, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 122
    invoke-static {v4, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 125
    move-result v9

    .line 126
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 129
    move-result-object v10

    .line 130
    invoke-static {v4, v7}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 133
    move-result-object v11

    .line 134
    sget-object v13, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 136
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 139
    move-result-object v14

    .line 140
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 143
    move-result-object v15

    .line 144
    const/4 v12, 0x0

    .line 145
    if-eqz v15, :cond_17

    .line 147
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 150
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 153
    move-result v15

    .line 154
    if-eqz v15, :cond_a

    .line 156
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 159
    goto :goto_6

    .line 160
    :cond_a
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 163
    :goto_6
    invoke-static {v13, v4, v8, v4, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 166
    move-result-object v8

    .line 167
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 170
    move-result v10

    .line 171
    if-nez v10, :cond_b

    .line 173
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 176
    move-result-object v10

    .line 177
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    move-result-object v14

    .line 181
    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 184
    move-result v10

    .line 185
    if-nez v10, :cond_c

    .line 187
    :cond_b
    invoke-static {v9, v4, v9, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 190
    :cond_c
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 193
    move-result-object v8

    .line 194
    invoke-static {v4, v11, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 197
    if-eqz v0, :cond_11

    .line 199
    const v8, 0x33e0a8f4

    .line 202
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->N(I)V

    .line 205
    const-string v8, "text"

    .line 207
    invoke-static {v7, v8}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 210
    move-result-object v8

    .line 211
    sget v9, Landroidx/compose/material3/d30;->c:F

    .line 213
    const/4 v10, 0x0

    .line 214
    invoke-static {v8, v9, v10, v6, v12}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 217
    move-result-object v6

    .line 218
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 220
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 223
    move-result-object v8

    .line 224
    const/4 v9, 0x0

    .line 225
    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 228
    move-result-object v8

    .line 229
    invoke-static {v4, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 232
    move-result v10

    .line 233
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 236
    move-result-object v9

    .line 237
    invoke-static {v4, v6}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 240
    move-result-object v6

    .line 241
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 244
    move-result-object v11

    .line 245
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 248
    move-result-object v14

    .line 249
    if-eqz v14, :cond_10

    .line 251
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 254
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 257
    move-result v14

    .line 258
    if-eqz v14, :cond_d

    .line 260
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 263
    goto :goto_7

    .line 264
    :cond_d
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 267
    :goto_7
    invoke-static {v13, v4, v8, v4, v9}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 270
    move-result-object v8

    .line 271
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 274
    move-result v9

    .line 275
    if-nez v9, :cond_e

    .line 277
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 280
    move-result-object v9

    .line 281
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    move-result-object v11

    .line 285
    invoke-static {v9, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 288
    move-result v9

    .line 289
    if-nez v9, :cond_f

    .line 291
    :cond_e
    invoke-static {v10, v4, v10, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 294
    :cond_f
    invoke-static {v13, v4, v6, v3}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 297
    move-result-object v3

    .line 298
    invoke-interface {v0, v4, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->y()V

    .line 304
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 307
    goto :goto_8

    .line 308
    :cond_10
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 311
    throw v12

    .line 312
    :cond_11
    const v3, 0x33e24221

    .line 315
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 318
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 321
    :goto_8
    if-eqz v1, :cond_16

    .line 323
    const v3, 0x33e2b2a0

    .line 326
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 329
    const-string v3, "icon"

    .line 331
    invoke-static {v7, v3}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 334
    move-result-object v3

    .line 335
    sget-object v6, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 337
    invoke-virtual {v6}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 340
    move-result-object v6

    .line 341
    const/4 v9, 0x0

    .line 342
    invoke-static {v6, v9}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 345
    move-result-object v6

    .line 346
    invoke-static {v4, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 349
    move-result v7

    .line 350
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 353
    move-result-object v8

    .line 354
    invoke-static {v4, v3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 361
    move-result-object v9

    .line 362
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 365
    move-result-object v10

    .line 366
    if-eqz v10, :cond_15

    .line 368
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 371
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 374
    move-result v10

    .line 375
    if-eqz v10, :cond_12

    .line 377
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 380
    goto :goto_9

    .line 381
    :cond_12
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 384
    :goto_9
    invoke-static {v13, v4, v6, v4, v8}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 387
    move-result-object v6

    .line 388
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 391
    move-result v8

    .line 392
    if-nez v8, :cond_13

    .line 394
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 397
    move-result-object v8

    .line 398
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 401
    move-result-object v9

    .line 402
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 405
    move-result v8

    .line 406
    if-nez v8, :cond_14

    .line 408
    :cond_13
    invoke-static {v7, v4, v7, v6}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 411
    :cond_14
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 414
    move-result-object v6

    .line 415
    invoke-static {v4, v3, v6}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 418
    shr-int/lit8 v3, v5, 0x3

    .line 420
    and-int/lit8 v3, v3, 0xe

    .line 422
    invoke-static {v3, v1, v4}, Landroidx/compose/foundation/text/contextmenu/internal/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)V

    .line 425
    goto :goto_a

    .line 426
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 429
    throw v12

    .line 430
    :cond_16
    const v3, 0x33e3a6a1

    .line 433
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 436
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 439
    :goto_a
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->y()V

    .line 442
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 445
    move-result v3

    .line 446
    if-eqz v3, :cond_19

    .line 448
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 451
    goto :goto_b

    .line 452
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 455
    throw v12

    .line 456
    :cond_18
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 459
    :cond_19
    :goto_b
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 462
    move-result-object v3

    .line 463
    if-eqz v3, :cond_1a

    .line 465
    new-instance v4, Landroidx/compose/material3/c30;

    .line 467
    invoke-direct {v4, v0, v1, v2}, Landroidx/compose/material3/c30;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V

    .line 470
    check-cast v3, Landroidx/compose/runtime/m6;

    .line 472
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 475
    :cond_1a
    return-void
.end method

.method private static final k(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1, p3, p2}, Landroidx/compose/material3/d30;->j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final l(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 19
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJZ",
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
    move-object/from16 v6, p5

    .line 3
    move/from16 v7, p7

    .line 5
    const v0, -0x31a8c985

    .line 8
    move-object/from16 v1, p6

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v1, v7, 0x6

    .line 16
    const/4 v2, 0x2

    .line 17
    move-wide/from16 v3, p0

    .line 19
    if-nez v1, :cond_1

    .line 21
    invoke-interface {v14, v3, v4}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    const/4 v1, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v2

    .line 30
    :goto_0
    or-int/2addr v1, v7

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v1, v7

    .line 33
    :goto_1
    and-int/lit8 v5, v7, 0x30

    .line 35
    move-wide/from16 v8, p2

    .line 37
    if-nez v5, :cond_3

    .line 39
    invoke-interface {v14, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_2

    .line 45
    const/16 v5, 0x20

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v5, 0x10

    .line 50
    :goto_2
    or-int/2addr v1, v5

    .line 51
    :cond_3
    and-int/lit16 v5, v7, 0x180

    .line 53
    if-nez v5, :cond_5

    .line 55
    move/from16 v5, p4

    .line 57
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 60
    move-result v10

    .line 61
    if-eqz v10, :cond_4

    .line 63
    const/16 v10, 0x100

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v10, 0x80

    .line 68
    :goto_3
    or-int/2addr v1, v10

    .line 69
    goto :goto_4

    .line 70
    :cond_5
    move/from16 v5, p4

    .line 72
    :goto_4
    and-int/lit16 v10, v7, 0xc00

    .line 74
    if-nez v10, :cond_7

    .line 76
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 79
    move-result v10

    .line 80
    if-eqz v10, :cond_6

    .line 82
    const/16 v10, 0x800

    .line 84
    goto :goto_5

    .line 85
    :cond_6
    const/16 v10, 0x400

    .line 87
    :goto_5
    or-int/2addr v1, v10

    .line 88
    :cond_7
    and-int/lit16 v10, v1, 0x493

    .line 90
    const/16 v11, 0x492

    .line 92
    const/4 v12, 0x0

    .line 93
    if-eq v10, v11, :cond_8

    .line 95
    const/4 v10, 0x1

    .line 96
    goto :goto_6

    .line 97
    :cond_8
    move v10, v12

    .line 98
    :goto_6
    and-int/lit8 v11, v1, 0x1

    .line 100
    invoke-interface {v14, v10, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_15

    .line 106
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 109
    move-result v10

    .line 110
    const/4 v11, -0x1

    .line 111
    if-eqz v10, :cond_9

    .line 113
    const-string v10, "androidx.compose.material3.TabTransition (Tab.kt:274)"

    .line 115
    invoke-static {v0, v1, v11, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 118
    :cond_9
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 121
    move-result-object v0

    .line 122
    shr-int/lit8 v1, v1, 0x6

    .line 124
    and-int/lit8 v10, v1, 0xe

    .line 126
    const/4 v13, 0x0

    .line 127
    invoke-static {v0, v13, v14, v10, v2}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 130
    move-result-object v0

    .line 131
    sget-object v2, Landroidx/compose/material3/d30$f;->a:Landroidx/compose/material3/d30$f;

    .line 133
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 136
    move-result-object v10

    .line 137
    check-cast v10, Ljava/lang/Boolean;

    .line 139
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    move-result v10

    .line 143
    const v13, -0x3fbb3b28

    .line 146
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 149
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 152
    move-result v15

    .line 153
    move-object/from16 p6, v0

    .line 155
    const-string v0, "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:289)"

    .line 157
    if-eqz v15, :cond_a

    .line 159
    invoke-static {v13, v12, v11, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 162
    :cond_a
    if-eqz v10, :cond_b

    .line 164
    move-wide v15, v3

    .line 165
    goto :goto_7

    .line 166
    :cond_b
    move-wide v15, v8

    .line 167
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 170
    move-result v10

    .line 171
    if-eqz v10, :cond_c

    .line 173
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 176
    :cond_c
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 179
    invoke-static/range {v15 .. v16}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 182
    move-result-object v10

    .line 183
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v15

    .line 187
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 190
    move-result-object v11

    .line 191
    if-nez v15, :cond_d

    .line 193
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 195
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 198
    move-result-object v15

    .line 199
    if-ne v11, v15, :cond_e

    .line 201
    :cond_d
    sget-object v11, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 203
    invoke-static {v11}, Landroidx/compose/animation/c0;->a(Landroidx/compose/ui/graphics/h2$a;)Lkotlin/jvm/functions/Function1;

    .line 206
    move-result-object v11

    .line 207
    invoke-interface {v11, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    move-result-object v10

    .line 211
    move-object v11, v10

    .line 212
    check-cast v11, Landroidx/compose/animation/core/b4;

    .line 214
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 217
    :cond_e
    check-cast v11, Landroidx/compose/animation/core/b4;

    .line 219
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 222
    move-result-object v10

    .line 223
    check-cast v10, Ljava/lang/Boolean;

    .line 225
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    move-result v10

    .line 229
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 232
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 235
    move-result v15

    .line 236
    if-eqz v15, :cond_f

    .line 238
    const/4 v15, -0x1

    .line 239
    invoke-static {v13, v12, v15, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 242
    :cond_f
    if-eqz v10, :cond_10

    .line 244
    move-wide/from16 v17, v3

    .line 246
    goto :goto_8

    .line 247
    :cond_10
    move-wide/from16 v17, v8

    .line 249
    :goto_8
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 252
    move-result v10

    .line 253
    if-eqz v10, :cond_11

    .line 255
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 258
    :cond_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 261
    invoke-static/range {v17 .. v18}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 264
    move-result-object v10

    .line 265
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 268
    move-result-object v15

    .line 269
    check-cast v15, Ljava/lang/Boolean;

    .line 271
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 274
    move-result v15

    .line 275
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->N(I)V

    .line 278
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 281
    move-result v17

    .line 282
    if-eqz v17, :cond_12

    .line 284
    move/from16 v17, v1

    .line 286
    const/4 v1, -0x1

    .line 287
    invoke-static {v13, v12, v1, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 290
    goto :goto_9

    .line 291
    :cond_12
    move/from16 v17, v1

    .line 293
    :goto_9
    if-eqz v15, :cond_13

    .line 295
    move-wide v0, v3

    .line 296
    goto :goto_a

    .line 297
    :cond_13
    move-wide v0, v8

    .line 298
    :goto_a
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 301
    move-result v13

    .line 302
    if-eqz v13, :cond_14

    .line 304
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 307
    :cond_14
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 310
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 313
    move-result-object v0

    .line 314
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 317
    move-result-object v1

    .line 318
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 321
    move-result-object v12

    .line 322
    invoke-virtual {v2, v1, v14, v12}, Landroidx/compose/material3/d30$f;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 325
    move-result-object v1

    .line 326
    check-cast v1, Landroidx/compose/animation/core/z0;

    .line 328
    const/4 v15, 0x0

    .line 329
    const-string v13, "ColorAnimation"

    .line 331
    move-object/from16 v8, p6

    .line 333
    move-object v9, v10

    .line 334
    move-object v12, v11

    .line 335
    move-object v10, v0

    .line 336
    move-object v11, v1

    .line 337
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 340
    move-result-object v0

    .line 341
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 344
    move-result-object v1

    .line 345
    invoke-static {v0}, Landroidx/compose/material3/d30;->m(Landroidx/compose/runtime/d9;)J

    .line 348
    move-result-wide v8

    .line 349
    invoke-static {v8, v9}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 356
    move-result-object v0

    .line 357
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 359
    and-int/lit8 v2, v17, 0x70

    .line 361
    or-int/2addr v1, v2

    .line 362
    invoke-static {v0, v6, v14, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 365
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 368
    move-result v0

    .line 369
    if-eqz v0, :cond_16

    .line 371
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 374
    goto :goto_b

    .line 375
    :cond_15
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 378
    :cond_16
    :goto_b
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 381
    move-result-object v8

    .line 382
    if-eqz v8, :cond_17

    .line 384
    new-instance v0, Landroidx/compose/material3/b30;

    .line 386
    move-wide v1, v3

    .line 387
    move-wide/from16 v3, p2

    .line 389
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/b30;-><init>(JJZLkotlin/jvm/functions/Function2;I)V

    .line 392
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 394
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 397
    :cond_17
    return-void
.end method

.method private static final m(Landroidx/compose/runtime/d9;)J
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

.method private static final n(JJZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/d30;->l(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final o(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move/from16 v4, p3

    .line 13
    move-wide/from16 v5, p4

    .line 15
    move-wide/from16 v7, p6

    .line 17
    move-object/from16 v9, p8

    .line 19
    move-object/from16 v10, p9

    .line 21
    move/from16 v13, p11

    .line 23
    move-object/from16 v11, p12

    .line 25
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/d30;->h(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private static final p(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 15

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    move v1, p0

    .line 8
    move-object/from16 v2, p1

    .line 10
    move-object/from16 v3, p2

    .line 12
    move/from16 v4, p3

    .line 14
    move-object/from16 v5, p4

    .line 16
    move-object/from16 v6, p5

    .line 18
    move-wide/from16 v7, p6

    .line 20
    move-wide/from16 v9, p8

    .line 22
    move-object/from16 v11, p10

    .line 24
    move/from16 v14, p12

    .line 26
    move-object/from16 v12, p13

    .line 28
    invoke-static/range {v1 .. v14}, Landroidx/compose/material3/d30;->i(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p0
.end method

.method public static final synthetic q(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/d30;->j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic r()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/material3/d30;->f:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic s()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/d30;->b:F

    .line 3
    return v0
.end method

.method public static final synthetic t()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/d30;->a:F

    .line 3
    return v0
.end method

.method public static final synthetic u()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/d30;->g:F

    .line 3
    return v0
.end method

.method public static final synthetic v(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/d30;->y(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V

    .line 4
    return-void
.end method

.method public static final synthetic w(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/d30;->z(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V

    .line 4
    return-void
.end method

.method public static final x()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/d30;->c:F

    .line 3
    return v0
.end method

.method private static final y(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIII)V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p4

    .line 5
    move/from16 v2, p6

    .line 7
    move/from16 v3, p7

    .line 9
    if-ne v2, v3, :cond_0

    .line 11
    sget v4, Landroidx/compose/material3/d30;->d:F

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget v4, Landroidx/compose/material3/d30;->e:F

    .line 16
    :goto_0
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 19
    move-result v4

    .line 20
    sget-object v5, Lc0/b2;->a:Lc0/b2;

    .line 22
    invoke-virtual {v5}, Lc0/b2;->g()F

    .line 25
    move-result v5

    .line 26
    invoke-interface {v0, v5}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 29
    move-result v5

    .line 30
    add-int/2addr v5, v4

    .line 31
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 34
    move-result v4

    .line 35
    sget-wide v6, Landroidx/compose/material3/d30;->f:J

    .line 37
    invoke-interface {v0, v6, v7}, Landroidx/compose/ui/unit/e;->Ha(J)I

    .line 40
    move-result v0

    .line 41
    add-int/2addr v0, v4

    .line 42
    sub-int/2addr v0, v2

    .line 43
    const/4 v2, 0x2

    .line 44
    move-object/from16 v7, p2

    .line 46
    invoke-static {v7, v1, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 49
    move-result v8

    .line 50
    sub-int v3, p5, v3

    .line 52
    sub-int v9, v3, v5

    .line 54
    const/4 v11, 0x4

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v10, 0x0

    .line 57
    move-object/from16 v6, p0

    .line 59
    invoke-static/range {v6 .. v12}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 62
    move-object/from16 v14, p3

    .line 64
    invoke-static {v14, v1, v2}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 67
    move-result v15

    .line 68
    sub-int v16, v9, v0

    .line 70
    const/16 v18, 0x4

    .line 72
    const/16 v19, 0x0

    .line 74
    const/16 v17, 0x0

    .line 76
    move-object/from16 v13, p0

    .line 78
    invoke-static/range {v13 .. v19}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 81
    return-void
.end method

.method private static final z(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;I)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {p1, p2, v0}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 5
    move-result v4

    .line 6
    const/4 v6, 0x4

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 15
    return-void
.end method
