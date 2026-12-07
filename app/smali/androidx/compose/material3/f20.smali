.class public final Landroidx/compose/material3/f20;
.super Ljava/lang/Object;
.source "SwipeToDismissBox.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,394:1\n1282#2,6:395\n1282#2,6:401\n1282#2,6:408\n1282#2,6:414\n1282#2,6:498\n1282#2,6:549\n1282#2,6:555\n75#3:407\n70#4:420\n67#4,9:421\n77#4:548\n79#5,6:430\n86#5,3:445\n89#5,2:454\n79#5,6:467\n86#5,3:482\n89#5,2:491\n93#5:496\n79#5,6:514\n86#5,3:529\n89#5,2:538\n93#5:543\n93#5:547\n347#6,9:436\n356#6:456\n347#6,9:473\n356#6,3:493\n347#6,9:520\n356#6,3:540\n357#6,2:545\n4206#7,6:448\n4206#7,6:485\n4206#7,6:532\n99#8:457\n96#8,9:458\n106#8:497\n99#8:504\n96#8,9:505\n106#8:544\n54#9:561\n85#10:562\n113#11:563\n*S KotlinDebug\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n*L\n247#1:395,6\n271#1:401,6\n283#1:408,6\n312#1:414,6\n335#1:498,6\n351#1:549,6\n389#1:555,6\n275#1:407\n315#1:420\n315#1:421,9\n315#1:548\n315#1:430,6\n315#1:445,3\n315#1:454,2\n331#1:467,6\n331#1:482,3\n331#1:491,2\n331#1:496\n332#1:514,6\n332#1:529,3\n332#1:538,2\n332#1:543\n315#1:547\n315#1:436,9\n315#1:456\n331#1:473,9\n331#1:493,3\n332#1:520,9\n332#1:540,3\n315#1:545,2\n315#1:448,6\n331#1:485,6\n332#1:532,6\n331#1:457\n331#1:458,9\n331#1:497\n332#1:504\n332#1:505,9\n332#1:544\n339#1:561\n339#1:562\n393#1:563\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a>\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002#\u0008\u0002\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001aT\u0010\r\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0008\u0002\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\u00022#\u0008\u0002\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0091\u0001\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00082\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u000b2\u0014\u0008\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00110\u00022\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u0013H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a{\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00082\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u0013H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/compose/material3/n20;",
        "initialValue",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "totalDistance",
        "positionalThreshold",
        "Landroidx/compose/material3/m20;",
        "s",
        "(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;",
        "",
        "confirmValueChange",
        "t",
        "(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;",
        "state",
        "Landroidx/compose/foundation/layout/f9;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "backgroundContent",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enableDismissFromStartToEnd",
        "enableDismissFromEndToStart",
        "gesturesEnabled",
        "onDismiss",
        "content",
        "j",
        "(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "k",
        "(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "DismissVelocityThreshold",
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
        "SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,394:1\n1282#2,6:395\n1282#2,6:401\n1282#2,6:408\n1282#2,6:414\n1282#2,6:498\n1282#2,6:549\n1282#2,6:555\n75#3:407\n70#4:420\n67#4,9:421\n77#4:548\n79#5,6:430\n86#5,3:445\n89#5,2:454\n79#5,6:467\n86#5,3:482\n89#5,2:491\n93#5:496\n79#5,6:514\n86#5,3:529\n89#5,2:538\n93#5:543\n93#5:547\n347#6,9:436\n356#6:456\n347#6,9:473\n356#6,3:493\n347#6,9:520\n356#6,3:540\n357#6,2:545\n4206#7,6:448\n4206#7,6:485\n4206#7,6:532\n99#8:457\n96#8,9:458\n106#8:497\n99#8:504\n96#8,9:505\n106#8:544\n54#9:561\n85#10:562\n113#11:563\n*S KotlinDebug\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxKt\n*L\n247#1:395,6\n271#1:401,6\n283#1:408,6\n312#1:414,6\n335#1:498,6\n351#1:549,6\n389#1:555,6\n275#1:407\n315#1:420\n315#1:421,9\n315#1:548\n315#1:430,6\n315#1:445,3\n315#1:454,2\n331#1:467,6\n331#1:482,3\n331#1:491,2\n331#1:496\n332#1:514,6\n332#1:529,3\n332#1:538,2\n332#1:543\n315#1:547\n315#1:436,9\n315#1:456\n331#1:473,9\n331#1:493,3\n332#1:520,9\n332#1:540,3\n315#1:545,2\n315#1:448,6\n331#1:485,6\n332#1:532,6\n331#1:457\n331#1:458,9\n331#1:497\n332#1:504\n332#1:505,9\n332#1:544\n339#1:561\n339#1:562\n393#1:563\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x7d

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/f20;->a:F

    .line 6
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/n20;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic b(Landroidx/compose/ui/unit/v;ZZLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/f20;->m(Landroidx/compose/ui/unit/v;ZZLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/m20;ZZLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/f20;->l(Landroidx/compose/material3/m20;ZZLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/material3/n20;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/f20;->n(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static g(Landroidx/compose/material3/n20;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static h(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static synthetic i(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/f20;->p(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 30
    .param p0    # Landroidx/compose/material3/m20;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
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
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/m20;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/n20;",
            "Lkotlin/Unit;",
            ">;",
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
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v8, p7

    .line 7
    move/from16 v9, p9

    .line 9
    move/from16 v10, p10

    .line 11
    const v0, -0x2c325226

    .line 14
    move-object/from16 v3, p8

    .line 16
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v15

    .line 20
    and-int/lit8 v3, v10, 0x1

    .line 22
    if-eqz v3, :cond_0

    .line 24
    or-int/lit8 v3, v9, 0x6

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 29
    if-nez v3, :cond_2

    .line 31
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 37
    const/4 v3, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v3, 0x2

    .line 40
    :goto_0
    or-int/2addr v3, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v3, v9

    .line 43
    :goto_1
    and-int/lit8 v4, v10, 0x2

    .line 45
    if-eqz v4, :cond_3

    .line 47
    or-int/lit8 v3, v3, 0x30

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v4, v9, 0x30

    .line 52
    if-nez v4, :cond_5

    .line 54
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 60
    const/16 v4, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v4, 0x10

    .line 65
    :goto_2
    or-int/2addr v3, v4

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v4, v10, 0x4

    .line 68
    if-eqz v4, :cond_7

    .line 70
    or-int/lit16 v3, v3, 0x180

    .line 72
    :cond_6
    move-object/from16 v5, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v5, v9, 0x180

    .line 77
    if-nez v5, :cond_6

    .line 79
    move-object/from16 v5, p2

    .line 81
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_8

    .line 87
    const/16 v6, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v6, 0x80

    .line 92
    :goto_4
    or-int/2addr v3, v6

    .line 93
    :goto_5
    and-int/lit8 v6, v10, 0x8

    .line 95
    if-eqz v6, :cond_a

    .line 97
    or-int/lit16 v3, v3, 0xc00

    .line 99
    :cond_9
    move/from16 v11, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v11, v9, 0xc00

    .line 104
    if-nez v11, :cond_9

    .line 106
    move/from16 v11, p3

    .line 108
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v12

    .line 112
    if-eqz v12, :cond_b

    .line 114
    const/16 v12, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v12, 0x400

    .line 119
    :goto_6
    or-int/2addr v3, v12

    .line 120
    :goto_7
    and-int/lit8 v12, v10, 0x10

    .line 122
    if-eqz v12, :cond_d

    .line 124
    or-int/lit16 v3, v3, 0x6000

    .line 126
    :cond_c
    move/from16 v14, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v14, v9, 0x6000

    .line 131
    if-nez v14, :cond_c

    .line 133
    move/from16 v14, p4

    .line 135
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 138
    move-result v16

    .line 139
    if-eqz v16, :cond_e

    .line 141
    const/16 v16, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v16, 0x2000

    .line 146
    :goto_8
    or-int v3, v3, v16

    .line 148
    :goto_9
    and-int/lit8 v16, v10, 0x20

    .line 150
    const/high16 v17, 0x30000

    .line 152
    if-eqz v16, :cond_f

    .line 154
    or-int v3, v3, v17

    .line 156
    move/from16 v13, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_f
    and-int v17, v9, v17

    .line 161
    move/from16 v13, p5

    .line 163
    if-nez v17, :cond_11

    .line 165
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 168
    move-result v17

    .line 169
    if-eqz v17, :cond_10

    .line 171
    const/high16 v17, 0x20000

    .line 173
    goto :goto_a

    .line 174
    :cond_10
    const/high16 v17, 0x10000

    .line 176
    :goto_a
    or-int v3, v3, v17

    .line 178
    :cond_11
    :goto_b
    and-int/lit8 v17, v10, 0x40

    .line 180
    const/high16 v18, 0x180000

    .line 182
    if-eqz v17, :cond_12

    .line 184
    or-int v3, v3, v18

    .line 186
    move-object/from16 v7, p6

    .line 188
    goto :goto_d

    .line 189
    :cond_12
    and-int v18, v9, v18

    .line 191
    move-object/from16 v7, p6

    .line 193
    if-nez v18, :cond_14

    .line 195
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 198
    move-result v19

    .line 199
    if-eqz v19, :cond_13

    .line 201
    const/high16 v19, 0x100000

    .line 203
    goto :goto_c

    .line 204
    :cond_13
    const/high16 v19, 0x80000

    .line 206
    :goto_c
    or-int v3, v3, v19

    .line 208
    :cond_14
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 210
    const/high16 v20, 0xc00000

    .line 212
    if-eqz v0, :cond_15

    .line 214
    or-int v3, v3, v20

    .line 216
    goto :goto_f

    .line 217
    :cond_15
    and-int v0, v9, v20

    .line 219
    if-nez v0, :cond_17

    .line 221
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_16

    .line 227
    const/high16 v0, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_16
    const/high16 v0, 0x400000

    .line 232
    :goto_e
    or-int/2addr v3, v0

    .line 233
    :cond_17
    :goto_f
    const v0, 0x492493

    .line 236
    and-int/2addr v0, v3

    .line 237
    const v14, 0x492492

    .line 240
    move/from16 v21, v4

    .line 242
    if-eq v0, v14, :cond_18

    .line 244
    const/4 v0, 0x1

    .line 245
    goto :goto_10

    .line 246
    :cond_18
    const/4 v0, 0x0

    .line 247
    :goto_10
    and-int/lit8 v14, v3, 0x1

    .line 249
    invoke-interface {v15, v0, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_36

    .line 255
    if-eqz v21, :cond_19

    .line 257
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 259
    move-object/from16 v21, v0

    .line 261
    goto :goto_11

    .line 262
    :cond_19
    move-object/from16 v21, v5

    .line 264
    :goto_11
    if-eqz v6, :cond_1a

    .line 266
    const/4 v0, 0x1

    .line 267
    goto :goto_12

    .line 268
    :cond_1a
    move v0, v11

    .line 269
    :goto_12
    if-eqz v12, :cond_1b

    .line 271
    const/4 v5, 0x1

    .line 272
    goto :goto_13

    .line 273
    :cond_1b
    move/from16 v5, p4

    .line 275
    :goto_13
    if-eqz v16, :cond_1c

    .line 277
    const/4 v6, 0x1

    .line 278
    goto :goto_14

    .line 279
    :cond_1c
    move v6, v13

    .line 280
    :goto_14
    if-eqz v17, :cond_1e

    .line 282
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 285
    move-result-object v7

    .line 286
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 288
    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 291
    move-result-object v11

    .line 292
    if-ne v7, v11, :cond_1d

    .line 294
    new-instance v7, Landroidx/compose/material3/a20;

    .line 296
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 299
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 302
    :cond_1d
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 304
    :cond_1e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 307
    move-result v11

    .line 308
    if-eqz v11, :cond_1f

    .line 310
    const/4 v11, -0x1

    .line 311
    const-string v12, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:313)"

    .line 313
    const v13, -0x2c325226

    .line 316
    invoke-static {v13, v3, v11, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 319
    :cond_1f
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->f()Landroidx/compose/foundation/gestures/y;

    .line 322
    move-result-object v22

    .line 323
    sget-object v23, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 325
    if-eqz v6, :cond_20

    .line 327
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->m()Landroidx/compose/material3/n20;

    .line 330
    move-result-object v11

    .line 331
    sget-object v12, Landroidx/compose/material3/n20;->Settled:Landroidx/compose/material3/n20;

    .line 333
    if-ne v11, v12, :cond_20

    .line 335
    const/16 v24, 0x1

    .line 337
    goto :goto_15

    .line 338
    :cond_20
    const/16 v24, 0x0

    .line 340
    :goto_15
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->o()Z

    .line 343
    move-result v11

    .line 344
    const/4 v12, 0x0

    .line 345
    if-eqz v11, :cond_21

    .line 347
    const v11, 0x171a04b1

    .line 350
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->N(I)V

    .line 353
    sget-object v11, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    .line 355
    move-object v13, v12

    .line 356
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->f()Landroidx/compose/foundation/gestures/y;

    .line 359
    move-result-object v12

    .line 360
    move-object v14, v13

    .line 361
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->j()Lkotlin/jvm/functions/Function1;

    .line 364
    move-result-object v13

    .line 365
    sget v16, Landroidx/compose/foundation/gestures/c;->e:I

    .line 367
    shl-int/lit8 v16, v16, 0x9

    .line 369
    const/16 v17, 0x4

    .line 371
    move-object/from16 v19, v14

    .line 373
    const/4 v14, 0x0

    .line 374
    const/4 v4, 0x1

    .line 375
    invoke-virtual/range {v11 .. v17}, Landroidx/compose/foundation/gestures/c;->c(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 378
    move-result-object v12

    .line 379
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 382
    move-object/from16 v27, v12

    .line 384
    goto :goto_16

    .line 385
    :cond_21
    const/4 v4, 0x1

    .line 386
    const v11, -0x33d65a5d    # -4.4471948E7f

    .line 389
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->N(I)V

    .line 392
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 395
    const/16 v27, 0x0

    .line 397
    :goto_16
    const/16 v25, 0x0

    .line 399
    const/16 v26, 0x0

    .line 401
    const/16 v28, 0x18

    .line 403
    const/16 v29, 0x0

    .line 405
    invoke-static/range {v21 .. v29}, Landroidx/compose/foundation/gestures/k;->B(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 408
    move-result-object v11

    .line 409
    move-object/from16 v12, v23

    .line 411
    sget-object v13, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 413
    invoke-virtual {v13}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 416
    move-result-object v14

    .line 417
    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 420
    move-result-object v14

    .line 421
    move/from16 p2, v6

    .line 423
    const/4 v4, 0x0

    .line 424
    invoke-static {v15, v4}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 427
    move-result v6

    .line 428
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 431
    move-result-object v4

    .line 432
    invoke-static {v15, v11}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 435
    move-result-object v11

    .line 436
    sget-object v9, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 438
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 441
    move-result-object v10

    .line 442
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 445
    move-result-object v16

    .line 446
    if-eqz v16, :cond_35

    .line 448
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->A()V

    .line 451
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 454
    move-result v16

    .line 455
    if-eqz v16, :cond_22

    .line 457
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 460
    goto :goto_17

    .line 461
    :cond_22
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->v()V

    .line 464
    :goto_17
    invoke-static {v9, v15, v14, v15, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 467
    move-result-object v4

    .line 468
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 471
    move-result v10

    .line 472
    if-nez v10, :cond_23

    .line 474
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 477
    move-result-object v10

    .line 478
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 481
    move-result-object v14

    .line 482
    invoke-static {v10, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 485
    move-result v10

    .line 486
    if-nez v10, :cond_24

    .line 488
    :cond_23
    invoke-static {v6, v15, v6, v4}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 491
    :cond_24
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 494
    move-result-object v4

    .line 495
    invoke-static {v15, v11, v4}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 498
    sget-object v4, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 500
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 502
    invoke-virtual {v4, v6}, Landroidx/compose/foundation/layout/i0;->f(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 505
    move-result-object v4

    .line 506
    shl-int/lit8 v10, v3, 0x6

    .line 508
    and-int/lit16 v10, v10, 0x1c00

    .line 510
    sget-object v11, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 512
    invoke-virtual {v11}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 515
    move-result-object v14

    .line 516
    move/from16 v16, v10

    .line 518
    invoke-virtual {v13}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 521
    move-result-object v10

    .line 522
    move-object/from16 p3, v11

    .line 524
    const/4 v11, 0x0

    .line 525
    invoke-static {v14, v10, v15, v11}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 528
    move-result-object v10

    .line 529
    invoke-static {v15, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 532
    move-result v14

    .line 533
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 536
    move-result-object v11

    .line 537
    invoke-static {v15, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 540
    move-result-object v4

    .line 541
    move-object/from16 p4, v13

    .line 543
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 546
    move-result-object v13

    .line 547
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 550
    move-result-object v17

    .line 551
    if-eqz v17, :cond_34

    .line 553
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->A()V

    .line 556
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 559
    move-result v17

    .line 560
    if-eqz v17, :cond_25

    .line 562
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 565
    goto :goto_18

    .line 566
    :cond_25
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->v()V

    .line 569
    :goto_18
    invoke-static {v9, v15, v10, v15, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 572
    move-result-object v10

    .line 573
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 576
    move-result v11

    .line 577
    if-nez v11, :cond_26

    .line 579
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 582
    move-result-object v11

    .line 583
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 586
    move-result-object v13

    .line 587
    invoke-static {v11, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 590
    move-result v11

    .line 591
    if-nez v11, :cond_27

    .line 593
    :cond_26
    invoke-static {v14, v15, v14, v10}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 596
    :cond_27
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 599
    move-result-object v10

    .line 600
    invoke-static {v15, v4, v10}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 603
    sget-object v4, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 605
    shr-int/lit8 v10, v16, 0x6

    .line 607
    and-int/lit8 v10, v10, 0x70

    .line 609
    or-int/lit8 v10, v10, 0x6

    .line 611
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 614
    move-result-object v10

    .line 615
    invoke-interface {v2, v4, v15, v10}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 618
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->y()V

    .line 621
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->f()Landroidx/compose/foundation/gestures/y;

    .line 624
    move-result-object v10

    .line 625
    and-int/lit16 v11, v3, 0x1c00

    .line 627
    const/16 v13, 0x800

    .line 629
    if-ne v11, v13, :cond_28

    .line 631
    const/4 v14, 0x1

    .line 632
    goto :goto_19

    .line 633
    :cond_28
    const/4 v14, 0x0

    .line 634
    :goto_19
    const v11, 0xe000

    .line 637
    and-int/2addr v11, v3

    .line 638
    const/16 v13, 0x4000

    .line 640
    if-ne v11, v13, :cond_29

    .line 642
    const/4 v11, 0x1

    .line 643
    goto :goto_1a

    .line 644
    :cond_29
    const/4 v11, 0x0

    .line 645
    :goto_1a
    or-int/2addr v11, v14

    .line 646
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 649
    move-result v13

    .line 650
    or-int/2addr v11, v13

    .line 651
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 654
    move-result-object v13

    .line 655
    if-nez v11, :cond_2a

    .line 657
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 659
    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 662
    move-result-object v11

    .line 663
    if-ne v13, v11, :cond_2b

    .line 665
    :cond_2a
    new-instance v13, Landroidx/compose/material3/b20;

    .line 667
    invoke-direct {v13, v1, v0, v5}, Landroidx/compose/material3/b20;-><init>(Landroidx/compose/material3/m20;ZZ)V

    .line 670
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 673
    :cond_2b
    check-cast v13, Lkotlin/jvm/functions/Function2;

    .line 675
    invoke-static {v6, v10, v12, v13}, Landroidx/compose/material3/internal/d2;->a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 678
    move-result-object v6

    .line 679
    shr-int/lit8 v10, v3, 0xc

    .line 681
    and-int/lit16 v10, v10, 0x1c00

    .line 683
    invoke-virtual/range {p3 .. p3}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 686
    move-result-object v11

    .line 687
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 690
    move-result-object v12

    .line 691
    const/4 v13, 0x0

    .line 692
    invoke-static {v11, v12, v15, v13}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 695
    move-result-object v11

    .line 696
    invoke-static {v15, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 699
    move-result v12

    .line 700
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 703
    move-result-object v14

    .line 704
    invoke-static {v15, v6}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 707
    move-result-object v6

    .line 708
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 711
    move-result-object v13

    .line 712
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 715
    move-result-object v16

    .line 716
    if-eqz v16, :cond_33

    .line 718
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->A()V

    .line 721
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 724
    move-result v16

    .line 725
    if-eqz v16, :cond_2c

    .line 727
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 730
    goto :goto_1b

    .line 731
    :cond_2c
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->v()V

    .line 734
    :goto_1b
    invoke-static {v9, v15, v11, v15, v14}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 737
    move-result-object v11

    .line 738
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->Y()Z

    .line 741
    move-result v13

    .line 742
    if-nez v13, :cond_2d

    .line 744
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 747
    move-result-object v13

    .line 748
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 751
    move-result-object v14

    .line 752
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 755
    move-result v13

    .line 756
    if-nez v13, :cond_2e

    .line 758
    :cond_2d
    invoke-static {v12, v15, v12, v11}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 761
    :cond_2e
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 764
    move-result-object v9

    .line 765
    invoke-static {v15, v6, v9}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 768
    shr-int/lit8 v6, v10, 0x6

    .line 770
    and-int/lit8 v6, v6, 0x70

    .line 772
    or-int/lit8 v6, v6, 0x6

    .line 774
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 777
    move-result-object v6

    .line 778
    invoke-interface {v8, v4, v15, v6}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 781
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->y()V

    .line 784
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->y()V

    .line 787
    invoke-virtual {v1}, Landroidx/compose/material3/m20;->m()Landroidx/compose/material3/n20;

    .line 790
    move-result-object v4

    .line 791
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 794
    move-result v6

    .line 795
    const/high16 v9, 0x380000

    .line 797
    and-int/2addr v9, v3

    .line 798
    const/high16 v10, 0x100000

    .line 800
    if-ne v9, v10, :cond_2f

    .line 802
    const/4 v14, 0x1

    .line 803
    goto :goto_1c

    .line 804
    :cond_2f
    const/4 v14, 0x0

    .line 805
    :goto_1c
    or-int/2addr v6, v14

    .line 806
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 809
    move-result-object v9

    .line 810
    if-nez v6, :cond_30

    .line 812
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 814
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 817
    move-result-object v6

    .line 818
    if-ne v9, v6, :cond_31

    .line 820
    :cond_30
    new-instance v9, Landroidx/compose/material3/f20$a;

    .line 822
    const/4 v13, 0x0

    .line 823
    invoke-direct {v9, v1, v7, v13}, Landroidx/compose/material3/f20$a;-><init>(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 826
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 829
    :cond_31
    check-cast v9, Lkotlin/jvm/functions/Function2;

    .line 831
    shr-int/lit8 v3, v3, 0xf

    .line 833
    and-int/lit8 v3, v3, 0x70

    .line 835
    invoke-static {v4, v7, v9, v15, v3}, Landroidx/compose/runtime/y1;->h(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 838
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 841
    move-result v3

    .line 842
    if-eqz v3, :cond_32

    .line 844
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 847
    :cond_32
    move/from16 v6, p2

    .line 849
    move v4, v0

    .line 850
    move-object/from16 v3, v21

    .line 852
    goto :goto_1d

    .line 853
    :cond_33
    const/4 v13, 0x0

    .line 854
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 857
    throw v13

    .line 858
    :cond_34
    const/4 v13, 0x0

    .line 859
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 862
    throw v13

    .line 863
    :cond_35
    const/4 v13, 0x0

    .line 864
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 867
    throw v13

    .line 868
    :cond_36
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 871
    move-object v3, v5

    .line 872
    move v4, v11

    .line 873
    move v6, v13

    .line 874
    move/from16 v5, p4

    .line 876
    :goto_1d
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 879
    move-result-object v11

    .line 880
    if-eqz v11, :cond_37

    .line 882
    new-instance v0, Landroidx/compose/material3/c20;

    .line 884
    move/from16 v9, p9

    .line 886
    move/from16 v10, p10

    .line 888
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/c20;-><init>(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;II)V

    .line 891
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 893
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 896
    :cond_37
    return-void
.end method

.method public static final synthetic k(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use updated signature with onDismissed parameter."
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, -0x6bb4b673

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
    or-int/lit8 v2, v8, 0x6

    .line 18
    move-object/from16 v9, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move-object/from16 v9, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_3

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    move-object/from16 v10, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v8, 0x30

    .line 50
    move-object/from16 v10, p1

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p9, 0x4

    .line 68
    if-eqz v3, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v8, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move/from16 v6, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v8, 0xc00

    .line 104
    if-nez v6, :cond_9

    .line 106
    move/from16 v6, p3

    .line 108
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_b

    .line 114
    const/16 v7, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v7, 0x400

    .line 119
    :goto_6
    or-int/2addr v2, v7

    .line 120
    :goto_7
    and-int/lit8 v7, p9, 0x10

    .line 122
    if-eqz v7, :cond_d

    .line 124
    or-int/lit16 v2, v2, 0x6000

    .line 126
    :cond_c
    move/from16 v11, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v11, v8, 0x6000

    .line 131
    if-nez v11, :cond_c

    .line 133
    move/from16 v11, p4

    .line 135
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_e

    .line 141
    const/16 v12, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v12, 0x2000

    .line 146
    :goto_8
    or-int/2addr v2, v12

    .line 147
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 149
    const/high16 v13, 0x30000

    .line 151
    if-eqz v12, :cond_10

    .line 153
    or-int/2addr v2, v13

    .line 154
    :cond_f
    move/from16 v13, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v13, v8

    .line 158
    if-nez v13, :cond_f

    .line 160
    move/from16 v13, p5

    .line 162
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 165
    move-result v14

    .line 166
    if-eqz v14, :cond_11

    .line 168
    const/high16 v14, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v14, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v14

    .line 174
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 176
    const/high16 v15, 0x180000

    .line 178
    if-eqz v14, :cond_13

    .line 180
    or-int/2addr v2, v15

    .line 181
    :cond_12
    move-object/from16 v14, p6

    .line 183
    goto :goto_d

    .line 184
    :cond_13
    and-int v14, v8, v15

    .line 186
    if-nez v14, :cond_12

    .line 188
    move-object/from16 v14, p6

    .line 190
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 193
    move-result v16

    .line 194
    if-eqz v16, :cond_14

    .line 196
    const/high16 v16, 0x100000

    .line 198
    goto :goto_c

    .line 199
    :cond_14
    const/high16 v16, 0x80000

    .line 201
    :goto_c
    or-int v2, v2, v16

    .line 203
    :goto_d
    const v16, 0x92493

    .line 206
    move/from16 p7, v15

    .line 208
    and-int v15, v2, v16

    .line 210
    const v0, 0x92492

    .line 213
    const/16 v17, 0x1

    .line 215
    if-eq v15, v0, :cond_15

    .line 217
    move/from16 v0, v17

    .line 219
    goto :goto_e

    .line 220
    :cond_15
    const/4 v0, 0x0

    .line 221
    :goto_e
    and-int/lit8 v15, v2, 0x1

    .line 223
    invoke-interface {v1, v0, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_1d

    .line 229
    if-eqz v3, :cond_16

    .line 231
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 233
    move-object v11, v0

    .line 234
    goto :goto_f

    .line 235
    :cond_16
    move-object v11, v4

    .line 236
    :goto_f
    move v0, v12

    .line 237
    if-eqz v5, :cond_17

    .line 239
    move/from16 v12, v17

    .line 241
    goto :goto_10

    .line 242
    :cond_17
    move v12, v6

    .line 243
    :goto_10
    if-eqz v7, :cond_18

    .line 245
    move/from16 v13, v17

    .line 247
    goto :goto_11

    .line 248
    :cond_18
    move/from16 v13, p4

    .line 250
    :goto_11
    if-eqz v0, :cond_19

    .line 252
    move/from16 v14, v17

    .line 254
    goto :goto_12

    .line 255
    :cond_19
    move/from16 v14, p5

    .line 257
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_1a

    .line 263
    const/4 v0, -0x1

    .line 264
    const-string v3, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:381)"

    .line 266
    const v4, -0x6bb4b673

    .line 269
    invoke-static {v4, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 272
    :cond_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 275
    move-result-object v0

    .line 276
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 278
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 281
    move-result-object v3

    .line 282
    if-ne v0, v3, :cond_1b

    .line 284
    new-instance v0, Landroidx/compose/material3/y10;

    .line 286
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 289
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 292
    :cond_1b
    move-object v15, v0

    .line 293
    check-cast v15, Lkotlin/jvm/functions/Function1;

    .line 295
    and-int/lit8 v0, v2, 0xe

    .line 297
    or-int v0, v0, p7

    .line 299
    and-int/lit8 v3, v2, 0x70

    .line 301
    or-int/2addr v0, v3

    .line 302
    and-int/lit16 v3, v2, 0x380

    .line 304
    or-int/2addr v0, v3

    .line 305
    and-int/lit16 v3, v2, 0x1c00

    .line 307
    or-int/2addr v0, v3

    .line 308
    const v3, 0xe000

    .line 311
    and-int/2addr v3, v2

    .line 312
    or-int/2addr v0, v3

    .line 313
    const/high16 v3, 0x70000

    .line 315
    and-int/2addr v3, v2

    .line 316
    or-int/2addr v0, v3

    .line 317
    shl-int/lit8 v2, v2, 0x3

    .line 319
    const/high16 v3, 0x1c00000

    .line 321
    and-int/2addr v2, v3

    .line 322
    or-int v18, v0, v2

    .line 324
    const/16 v19, 0x0

    .line 326
    move-object/from16 v16, p6

    .line 328
    move-object/from16 v17, v1

    .line 330
    invoke-static/range {v9 .. v19}, Landroidx/compose/material3/f20;->j(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 333
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_1c

    .line 339
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 342
    :cond_1c
    move-object v3, v11

    .line 343
    move v4, v12

    .line 344
    move v5, v13

    .line 345
    move v6, v14

    .line 346
    goto :goto_13

    .line 347
    :cond_1d
    move-object/from16 v17, v1

    .line 349
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 352
    move/from16 v5, p4

    .line 354
    move-object v3, v4

    .line 355
    move v4, v6

    .line 356
    move/from16 v6, p5

    .line 358
    :goto_13
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 361
    move-result-object v10

    .line 362
    if-eqz v10, :cond_1e

    .line 364
    new-instance v0, Landroidx/compose/material3/z10;

    .line 366
    move-object/from16 v1, p0

    .line 368
    move-object/from16 v2, p1

    .line 370
    move-object/from16 v7, p6

    .line 372
    move/from16 v9, p9

    .line 374
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/z10;-><init>(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;II)V

    .line 377
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 379
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 382
    :cond_1e
    return-void
.end method

.method private static final l(Landroidx/compose/material3/m20;ZZLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    new-instance p4, Landroidx/compose/material3/d20;

    .line 3
    invoke-direct {p4, p3, p1, p2}, Landroidx/compose/material3/d20;-><init>(Landroidx/compose/ui/unit/v;ZZ)V

    .line 6
    invoke-static {p4}, Landroidx/compose/foundation/gestures/k;->o(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/p2;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Landroidx/compose/material3/m20;->n()Landroidx/compose/material3/n20;

    .line 13
    move-result-object p0

    .line 14
    new-instance p2, Lkotlin/Pair;

    .line 16
    invoke-direct {p2, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    return-object p2
.end method

.method private static final m(Landroidx/compose/ui/unit/v;ZZLandroidx/compose/foundation/gestures/q2;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/unit/v;->q()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 p0, 0x20

    .line 7
    shr-long/2addr v0, p0

    .line 8
    long-to-int p0, v0

    .line 9
    int-to-float p0, p0

    .line 10
    sget-object v0, Landroidx/compose/material3/n20;->Settled:Landroidx/compose/material3/n20;

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p3, v0, v1}, Landroidx/compose/foundation/gestures/q2;->a(Ljava/lang/Object;F)V

    .line 16
    if-eqz p1, :cond_0

    .line 18
    sget-object p1, Landroidx/compose/material3/n20;->StartToEnd:Landroidx/compose/material3/n20;

    .line 20
    invoke-virtual {p3, p1, p0}, Landroidx/compose/foundation/gestures/q2;->a(Ljava/lang/Object;F)V

    .line 23
    :cond_0
    if-eqz p2, :cond_1

    .line 25
    sget-object p1, Landroidx/compose/material3/n20;->EndToStart:Landroidx/compose/material3/n20;

    .line 27
    neg-float p0, p0

    .line 28
    invoke-virtual {p3, p1, p0}, Landroidx/compose/foundation/gestures/q2;->a(Ljava/lang/Object;F)V

    .line 31
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p0
.end method

.method private static final n(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/f20;->j(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final o(Landroidx/compose/material3/n20;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final p(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/f20;->k(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final q(Landroidx/compose/material3/n20;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static final synthetic r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/f20;->a:F

    .line 3
    return v0
.end method

.method public static final s(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;
    .locals 6
    .param p0    # Landroidx/compose/material3/n20;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/n20;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material3/m20;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material3/n20;->Settled:Landroidx/compose/material3/n20;

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    const/4 v0, 0x6

    .line 10
    if-eqz p4, :cond_1

    .line 12
    sget-object p1, Landroidx/compose/material3/v10;->a:Landroidx/compose/material3/v10;

    .line 14
    invoke-virtual {p1, p2, v0}, Landroidx/compose/material3/v10;->c(Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function1;

    .line 17
    move-result-object p1

    .line 18
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result p4

    .line 22
    if-eqz p4, :cond_2

    .line 24
    const-string p4, "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:243)"

    .line 26
    const v1, -0x1c0c5e0c

    .line 29
    const/4 v2, -0x1

    .line 30
    invoke-static {v1, p3, v2, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_2
    const/4 p4, 0x0

    .line 34
    new-array v1, p4, [Ljava/lang/Object;

    .line 36
    sget-object v2, Landroidx/compose/material3/m20;->c:Landroidx/compose/material3/m20$a;

    .line 38
    invoke-virtual {v2, p1}, Landroidx/compose/material3/m20$a;->e(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 41
    move-result-object v2

    .line 42
    and-int/lit8 v3, p3, 0xe

    .line 44
    xor-int/2addr v0, v3

    .line 45
    const/4 v3, 0x1

    .line 46
    const/4 v4, 0x4

    .line 47
    if-le v0, v4, :cond_3

    .line 49
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 52
    move-result v0

    .line 53
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 59
    :cond_3
    and-int/lit8 v0, p3, 0x6

    .line 61
    if-ne v0, v4, :cond_5

    .line 63
    :cond_4
    move v0, v3

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    move v0, p4

    .line 66
    :goto_0
    and-int/lit8 v4, p3, 0x70

    .line 68
    xor-int/lit8 v4, v4, 0x30

    .line 70
    const/16 v5, 0x20

    .line 72
    if-le v4, v5, :cond_6

    .line 74
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_8

    .line 80
    :cond_6
    and-int/lit8 p3, p3, 0x30

    .line 82
    if-ne p3, v5, :cond_7

    .line 84
    goto :goto_1

    .line 85
    :cond_7
    move v3, p4

    .line 86
    :cond_8
    :goto_1
    or-int p3, v0, v3

    .line 88
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 91
    move-result-object v0

    .line 92
    if-nez p3, :cond_9

    .line 94
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 96
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 99
    move-result-object p3

    .line 100
    if-ne v0, p3, :cond_a

    .line 102
    :cond_9
    new-instance v0, Landroidx/compose/material3/e20;

    .line 104
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/e20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 107
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 110
    :cond_a
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 112
    invoke-static {v1, v2, v0, p2, p4}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Landroidx/compose/material3/m20;

    .line 118
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_b

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 127
    :cond_b
    return-object p0
.end method

.method public static final t(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/m20;
    .locals 7
    .param p0    # Landroidx/compose/material3/n20;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/n20;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/n20;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material3/m20;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "rememberSwipeToDismissBoxState(initialValue, positionalThreshold)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material3/n20;->Settled:Landroidx/compose/material3/n20;

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    if-ne p1, v0, :cond_1

    .line 23
    new-instance p1, Landroidx/compose/material3/w10;

    .line 25
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 31
    :cond_1
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 33
    :cond_2
    const/4 v0, 0x4

    .line 34
    and-int/2addr p5, v0

    .line 35
    const/4 v1, 0x6

    .line 36
    if-eqz p5, :cond_3

    .line 38
    sget-object p2, Landroidx/compose/material3/v10;->a:Landroidx/compose/material3/v10;

    .line 40
    invoke-virtual {p2, p3, v1}, Landroidx/compose/material3/v10;->c(Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function1;

    .line 43
    move-result-object p2

    .line 44
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result p5

    .line 48
    if-eqz p5, :cond_4

    .line 50
    const-string p5, "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:273)"

    .line 52
    const v2, -0xeaec7ff

    .line 55
    const/4 v3, -0x1

    .line 56
    invoke-static {v2, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_4
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 62
    move-result-object p5

    .line 63
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 66
    move-result-object p5

    .line 67
    check-cast p5, Landroidx/compose/ui/unit/e;

    .line 69
    const/4 v2, 0x0

    .line 70
    new-array v3, v2, [Ljava/lang/Object;

    .line 72
    sget-object v4, Landroidx/compose/material3/m20;->c:Landroidx/compose/material3/m20$a;

    .line 74
    invoke-virtual {v4, p1, p2, p5}, Landroidx/compose/material3/m20$a;->f(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;

    .line 77
    move-result-object v4

    .line 78
    and-int/lit8 v5, p4, 0xe

    .line 80
    xor-int/2addr v1, v5

    .line 81
    const/4 v5, 0x1

    .line 82
    if-le v1, v0, :cond_5

    .line 84
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 87
    move-result v1

    .line 88
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_6

    .line 94
    :cond_5
    and-int/lit8 v1, p4, 0x6

    .line 96
    if-ne v1, v0, :cond_7

    .line 98
    :cond_6
    move v0, v5

    .line 99
    goto :goto_0

    .line 100
    :cond_7
    move v0, v2

    .line 101
    :goto_0
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v1

    .line 105
    or-int/2addr v0, v1

    .line 106
    and-int/lit8 v1, p4, 0x70

    .line 108
    xor-int/lit8 v1, v1, 0x30

    .line 110
    const/16 v6, 0x20

    .line 112
    if-le v1, v6, :cond_8

    .line 114
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_9

    .line 120
    :cond_8
    and-int/lit8 v1, p4, 0x30

    .line 122
    if-ne v1, v6, :cond_a

    .line 124
    :cond_9
    move v1, v5

    .line 125
    goto :goto_1

    .line 126
    :cond_a
    move v1, v2

    .line 127
    :goto_1
    or-int/2addr v0, v1

    .line 128
    and-int/lit16 v1, p4, 0x380

    .line 130
    xor-int/lit16 v1, v1, 0x180

    .line 132
    const/16 v6, 0x100

    .line 134
    if-le v1, v6, :cond_b

    .line 136
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 139
    move-result v1

    .line 140
    if-nez v1, :cond_d

    .line 142
    :cond_b
    and-int/lit16 p4, p4, 0x180

    .line 144
    if-ne p4, v6, :cond_c

    .line 146
    goto :goto_2

    .line 147
    :cond_c
    move v5, v2

    .line 148
    :cond_d
    :goto_2
    or-int p4, v0, v5

    .line 150
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 153
    move-result-object v0

    .line 154
    if-nez p4, :cond_e

    .line 156
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 158
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 161
    move-result-object p4

    .line 162
    if-ne v0, p4, :cond_f

    .line 164
    :cond_e
    new-instance v0, Landroidx/compose/material3/x10;

    .line 166
    invoke-direct {v0, p0, p5, p1, p2}, Landroidx/compose/material3/x10;-><init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 169
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 172
    :cond_f
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 174
    invoke-static {v3, v4, v0, p3, v2}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 177
    move-result-object p0

    .line 178
    check-cast p0, Landroidx/compose/material3/m20;

    .line 180
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 183
    move-result p1

    .line 184
    if-eqz p1, :cond_10

    .line 186
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 189
    :cond_10
    return-object p0
.end method

.method private static final u(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method private static final v(Landroidx/compose/material3/n20;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final w(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/m20;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m20;

    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method
