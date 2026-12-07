.class public final Landroidx/compose/material/il;
.super Ljava/lang/Object;
.source "Surface.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,493:1\n113#2:494\n113#2:497\n113#2:500\n113#2:503\n75#3:495\n75#3:498\n75#3:501\n75#3:504\n75#3:506\n75#3:560\n75#3:602\n75#3:644\n49#4:496\n49#4:499\n49#4:502\n49#4:505\n1047#5,6:507\n1047#5,6:513\n70#6:519\n67#6,9:520\n77#6:559\n70#6:561\n67#6,9:562\n77#6:601\n70#6:603\n67#6,9:604\n77#6:643\n70#6:645\n67#6,9:646\n77#6:685\n79#7,6:529\n86#7,3:544\n89#7,2:553\n93#7:558\n79#7,6:571\n86#7,3:586\n89#7,2:595\n93#7:600\n79#7,6:613\n86#7,3:628\n89#7,2:637\n93#7:642\n79#7,6:655\n86#7,3:670\n89#7,2:679\n93#7:684\n347#8,9:535\n356#8,3:555\n347#8,9:577\n356#8,3:597\n347#8,9:619\n356#8,3:639\n347#8,9:661\n356#8,3:681\n4206#9,6:547\n4206#9,6:589\n4206#9,6:631\n4206#9,6:673\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n*L\n100#1:494\n207#1:497\n319#1:500\n432#1:503\n103#1:495\n211#1:498\n323#1:501\n436#1:504\n116#1:506\n225#1:560\n337#1:602\n450#1:644\n103#1:496\n211#1:499\n323#1:502\n436#1:505\n122#1:507,6\n126#1:513,6\n108#1:519\n108#1:520,9\n108#1:559\n216#1:561\n216#1:562,9\n216#1:601\n328#1:603\n328#1:604,9\n328#1:643\n441#1:645\n441#1:646,9\n441#1:685\n108#1:529,6\n108#1:544,3\n108#1:553,2\n108#1:558\n216#1:571,6\n216#1:586,3\n216#1:595,2\n216#1:600\n328#1:613,6\n328#1:628,3\n328#1:637,2\n328#1:642\n441#1:655,6\n441#1:670,3\n441#1:679,2\n441#1:684\n108#1:535,9\n108#1:555,3\n216#1:577,9\n216#1:597,3\n328#1:619,9\n328#1:639,3\n441#1:661,9\n441#1:681,3\n108#1:547,6\n216#1:589,6\n328#1:631,6\n441#1:673,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a`\u0010\u000f\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u0084\u0001\u0010\u0016\u001a\u00020\u000c2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u008c\u0001\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u00122\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u0092\u0001\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000c0\u001c2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a5\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008!\u0010\"\u001a)\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\tH\u0003\u00a2\u0006\u0004\u0008&\u0010\'\u00a8\u0006("
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "contentColor",
        "Landroidx/compose/foundation/l1;",
        "border",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "j",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "onClick",
        "",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "k",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "selected",
        "l",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "checked",
        "Lkotlin/Function1;",
        "onCheckedChange",
        "m",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "backgroundColor",
        "w",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;",
        "Landroidx/compose/material/ca;",
        "elevationOverlay",
        "absoluteElevation",
        "x",
        "(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J",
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
        "SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,493:1\n113#2:494\n113#2:497\n113#2:500\n113#2:503\n75#3:495\n75#3:498\n75#3:501\n75#3:504\n75#3:506\n75#3:560\n75#3:602\n75#3:644\n49#4:496\n49#4:499\n49#4:502\n49#4:505\n1047#5,6:507\n1047#5,6:513\n70#6:519\n67#6,9:520\n77#6:559\n70#6:561\n67#6,9:562\n77#6:601\n70#6:603\n67#6,9:604\n77#6:643\n70#6:645\n67#6,9:646\n77#6:685\n79#7,6:529\n86#7,3:544\n89#7,2:553\n93#7:558\n79#7,6:571\n86#7,3:586\n89#7,2:595\n93#7:600\n79#7,6:613\n86#7,3:628\n89#7,2:637\n93#7:642\n79#7,6:655\n86#7,3:670\n89#7,2:679\n93#7:684\n347#8,9:535\n356#8,3:555\n347#8,9:577\n356#8,3:597\n347#8,9:619\n356#8,3:639\n347#8,9:661\n356#8,3:681\n4206#9,6:547\n4206#9,6:589\n4206#9,6:631\n4206#9,6:673\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n*L\n100#1:494\n207#1:497\n319#1:500\n432#1:503\n103#1:495\n211#1:498\n323#1:501\n436#1:504\n116#1:506\n225#1:560\n337#1:602\n450#1:644\n103#1:496\n211#1:499\n323#1:502\n436#1:505\n122#1:507,6\n126#1:513,6\n108#1:519\n108#1:520,9\n108#1:559\n216#1:561\n216#1:562,9\n216#1:601\n328#1:603\n328#1:604,9\n328#1:643\n441#1:645\n441#1:646,9\n441#1:685\n108#1:529,6\n108#1:544,3\n108#1:553,2\n108#1:558\n216#1:571,6\n216#1:586,3\n216#1:595,2\n216#1:600\n328#1:613,6\n328#1:628,3\n328#1:637,2\n328#1:642\n441#1:655,6\n441#1:670,3\n441#1:679,2\n441#1:684\n108#1:535,9\n108#1:555,3\n216#1:577,9\n216#1:597,3\n328#1:619,9\n328#1:639,3\n441#1:661,9\n441#1:681,3\n108#1:547,6\n216#1:589,6\n328#1:631,6\n441#1:673,6\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/il;->u(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/il;->o(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p17}, Landroidx/compose/material/il;->t(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/il;->p(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/il;->q(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p17}, Landroidx/compose/material/il;->v(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/il;->s(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material/il;->r(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/il;->n(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 26
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x189d
        key = 0xa6081e7
        startOffset = 0x133b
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
            "Landroidx/compose/ui/graphics/j5;",
            "JJ",
            "Landroidx/compose/foundation/l1;",
            "F",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v10, p10

    .line 3
    const v0, 0xa6081e7

    .line 6
    move-object/from16 v1, p9

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p11, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v10, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v10, 0x6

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
    or-int/2addr v4, v10

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v10

    .line 42
    :goto_1
    and-int/lit8 v5, p11, 0x2

    .line 44
    if-eqz v5, :cond_4

    .line 46
    or-int/lit8 v4, v4, 0x30

    .line 48
    :cond_3
    move-object/from16 v6, p1

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    and-int/lit8 v6, v10, 0x30

    .line 53
    if-nez v6, :cond_3

    .line 55
    move-object/from16 v6, p1

    .line 57
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_5

    .line 63
    const/16 v7, 0x20

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 v7, 0x10

    .line 68
    :goto_2
    or-int/2addr v4, v7

    .line 69
    :goto_3
    and-int/lit16 v7, v10, 0x180

    .line 71
    if-nez v7, :cond_8

    .line 73
    and-int/lit8 v7, p11, 0x4

    .line 75
    if-nez v7, :cond_6

    .line 77
    move-wide/from16 v7, p2

    .line 79
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_7

    .line 85
    const/16 v9, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p2

    .line 90
    :cond_7
    const/16 v9, 0x80

    .line 92
    :goto_4
    or-int/2addr v4, v9

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p2

    .line 96
    :goto_5
    and-int/lit16 v9, v10, 0xc00

    .line 98
    if-nez v9, :cond_a

    .line 100
    and-int/lit8 v9, p11, 0x8

    .line 102
    move-wide/from16 v11, p4

    .line 104
    if-nez v9, :cond_9

    .line 106
    invoke-interface {v1, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 109
    move-result v9

    .line 110
    if-eqz v9, :cond_9

    .line 112
    const/16 v9, 0x800

    .line 114
    goto :goto_6

    .line 115
    :cond_9
    const/16 v9, 0x400

    .line 117
    :goto_6
    or-int/2addr v4, v9

    .line 118
    goto :goto_7

    .line 119
    :cond_a
    move-wide/from16 v11, p4

    .line 121
    :goto_7
    and-int/lit8 v9, p11, 0x10

    .line 123
    if-eqz v9, :cond_c

    .line 125
    or-int/lit16 v4, v4, 0x6000

    .line 127
    :cond_b
    move-object/from16 v13, p6

    .line 129
    goto :goto_9

    .line 130
    :cond_c
    and-int/lit16 v13, v10, 0x6000

    .line 132
    if-nez v13, :cond_b

    .line 134
    move-object/from16 v13, p6

    .line 136
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 139
    move-result v14

    .line 140
    if-eqz v14, :cond_d

    .line 142
    const/16 v14, 0x4000

    .line 144
    goto :goto_8

    .line 145
    :cond_d
    const/16 v14, 0x2000

    .line 147
    :goto_8
    or-int/2addr v4, v14

    .line 148
    :goto_9
    and-int/lit8 v14, p11, 0x20

    .line 150
    const/high16 v15, 0x30000

    .line 152
    if-eqz v14, :cond_f

    .line 154
    or-int/2addr v4, v15

    .line 155
    :cond_e
    move/from16 v15, p7

    .line 157
    goto :goto_b

    .line 158
    :cond_f
    and-int/2addr v15, v10

    .line 159
    if-nez v15, :cond_e

    .line 161
    move/from16 v15, p7

    .line 163
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 166
    move-result v16

    .line 167
    if-eqz v16, :cond_10

    .line 169
    const/high16 v16, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_10
    const/high16 v16, 0x10000

    .line 174
    :goto_a
    or-int v4, v4, v16

    .line 176
    :goto_b
    const/high16 v16, 0x180000

    .line 178
    and-int v16, v10, v16

    .line 180
    move-object/from16 v0, p8

    .line 182
    if-nez v16, :cond_12

    .line 184
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 187
    move-result v17

    .line 188
    if-eqz v17, :cond_11

    .line 190
    const/high16 v17, 0x100000

    .line 192
    goto :goto_c

    .line 193
    :cond_11
    const/high16 v17, 0x80000

    .line 195
    :goto_c
    or-int v4, v4, v17

    .line 197
    :cond_12
    const v17, 0x92493

    .line 200
    and-int v0, v4, v17

    .line 202
    move/from16 p9, v2

    .line 204
    const v2, 0x92492

    .line 207
    const/4 v3, 0x0

    .line 208
    if-eq v0, v2, :cond_13

    .line 210
    const/4 v0, 0x1

    .line 211
    goto :goto_d

    .line 212
    :cond_13
    move v0, v3

    .line 213
    :goto_d
    and-int/lit8 v2, v4, 0x1

    .line 215
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_20

    .line 221
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 224
    and-int/lit8 v0, v10, 0x1

    .line 226
    if-eqz v0, :cond_17

    .line 228
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_14

    .line 234
    goto :goto_f

    .line 235
    :cond_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 238
    and-int/lit8 v0, p11, 0x4

    .line 240
    if-eqz v0, :cond_15

    .line 242
    and-int/lit16 v4, v4, -0x381

    .line 244
    :cond_15
    and-int/lit8 v0, p11, 0x8

    .line 246
    if-eqz v0, :cond_16

    .line 248
    and-int/lit16 v4, v4, -0x1c01

    .line 250
    :cond_16
    move-object/from16 v18, p0

    .line 252
    :goto_e
    move-object/from16 v19, v6

    .line 254
    move-wide/from16 v20, v7

    .line 256
    move-object/from16 v23, v13

    .line 258
    move/from16 v24, v15

    .line 260
    goto :goto_11

    .line 261
    :cond_17
    :goto_f
    if-eqz p9, :cond_18

    .line 263
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 265
    goto :goto_10

    .line 266
    :cond_18
    move-object/from16 v0, p0

    .line 268
    :goto_10
    if-eqz v5, :cond_19

    .line 270
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 273
    move-result-object v2

    .line 274
    move-object v6, v2

    .line 275
    :cond_19
    and-int/lit8 v2, p11, 0x4

    .line 277
    if-eqz v2, :cond_1a

    .line 279
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 281
    const/4 v5, 0x6

    .line 282
    invoke-virtual {v2, v1, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v2}, Landroidx/compose/material/a6;->n()J

    .line 289
    move-result-wide v7

    .line 290
    and-int/lit16 v4, v4, -0x381

    .line 292
    :cond_1a
    and-int/lit8 v2, p11, 0x8

    .line 294
    if-eqz v2, :cond_1b

    .line 296
    shr-int/lit8 v2, v4, 0x6

    .line 298
    and-int/lit8 v2, v2, 0xe

    .line 300
    invoke-static {v7, v8, v1, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 303
    move-result-wide v11

    .line 304
    and-int/lit16 v2, v4, -0x1c01

    .line 306
    move v4, v2

    .line 307
    :cond_1b
    if-eqz v9, :cond_1c

    .line 309
    const/4 v2, 0x0

    .line 310
    move-object v13, v2

    .line 311
    :cond_1c
    if-eqz v14, :cond_1d

    .line 313
    int-to-float v2, v3

    .line 314
    move-object/from16 v18, v0

    .line 316
    move/from16 v24, v2

    .line 318
    move-object/from16 v19, v6

    .line 320
    move-wide/from16 v20, v7

    .line 322
    move-object/from16 v23, v13

    .line 324
    goto :goto_11

    .line 325
    :cond_1d
    move-object/from16 v18, v0

    .line 327
    goto :goto_e

    .line 328
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 331
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_1e

    .line 337
    const/4 v0, -0x1

    .line 338
    const-string v2, "androidx.compose.material.Surface (Surface.kt:101)"

    .line 340
    const v3, 0xa6081e7

    .line 343
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 346
    :cond_1e
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 349
    move-result-object v0

    .line 350
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 353
    move-result-object v0

    .line 354
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 356
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 359
    move-result v0

    .line 360
    add-float v22, v0, v24

    .line 362
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 365
    move-result-object v0

    .line 366
    invoke-static {v11, v12}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 373
    move-result-object v0

    .line 374
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 377
    move-result-object v2

    .line 378
    invoke-static/range {v22 .. v22}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 381
    move-result-object v3

    .line 382
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 385
    move-result-object v2

    .line 386
    filled-new-array {v0, v2}, [Landroidx/compose/runtime/h6;

    .line 389
    move-result-object v0

    .line 390
    new-instance v17, Landroidx/compose/material/al;

    .line 392
    move-object/from16 v25, p8

    .line 394
    invoke-direct/range {v17 .. v25}, Landroidx/compose/material/al;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;)V

    .line 397
    move-object/from16 v2, v17

    .line 399
    const/16 v3, 0x36

    .line 401
    const v4, -0x7776e959

    .line 404
    const/4 v5, 0x1

    .line 405
    invoke-static {v4, v5, v2, v1, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 408
    move-result-object v2

    .line 409
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 411
    or-int/lit8 v3, v3, 0x30

    .line 413
    invoke-static {v0, v2, v1, v3}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 416
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 419
    move-result v0

    .line 420
    if-eqz v0, :cond_1f

    .line 422
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 425
    :cond_1f
    move-object/from16 v2, v19

    .line 427
    move-wide/from16 v3, v20

    .line 429
    move-object/from16 v7, v23

    .line 431
    move/from16 v8, v24

    .line 433
    :goto_12
    move-wide v5, v11

    .line 434
    goto :goto_13

    .line 435
    :cond_20
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 438
    move-object/from16 v18, p0

    .line 440
    move-object v2, v6

    .line 441
    move-wide v3, v7

    .line 442
    move-object v7, v13

    .line 443
    move v8, v15

    .line 444
    goto :goto_12

    .line 445
    :goto_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 448
    move-result-object v12

    .line 449
    if-eqz v12, :cond_21

    .line 451
    new-instance v0, Landroidx/compose/material/bl;

    .line 453
    move-object/from16 v9, p8

    .line 455
    move/from16 v11, p11

    .line 457
    move-object/from16 v1, v18

    .line 459
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/bl;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;II)V

    .line 462
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 464
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 467
    :cond_21
    return-void
.end method

.method public static final k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2fd1
        key = 0x7fa1c77a
        startOffset = 0x29a7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "JJ",
            "Landroidx/compose/foundation/l1;",
            "F",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v13, p13

    .line 3
    move/from16 v14, p14

    .line 5
    const v0, 0x7fa1c77a

    .line 8
    move-object/from16 v1, p12

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v13, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    move-object/from16 v2, p0

    .line 20
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    or-int/2addr v3, v13

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 33
    move v3, v13

    .line 34
    :goto_1
    and-int/lit8 v4, v14, 0x2

    .line 36
    if-eqz v4, :cond_3

    .line 38
    or-int/lit8 v3, v3, 0x30

    .line 40
    :cond_2
    move-object/from16 v5, p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v5, v13, 0x30

    .line 45
    if-nez v5, :cond_2

    .line 47
    move-object/from16 v5, p1

    .line 49
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 55
    const/16 v6, 0x20

    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v6, 0x10

    .line 60
    :goto_2
    or-int/2addr v3, v6

    .line 61
    :goto_3
    and-int/lit8 v6, v14, 0x4

    .line 63
    if-eqz v6, :cond_6

    .line 65
    or-int/lit16 v3, v3, 0x180

    .line 67
    :cond_5
    move/from16 v7, p2

    .line 69
    goto :goto_5

    .line 70
    :cond_6
    and-int/lit16 v7, v13, 0x180

    .line 72
    if-nez v7, :cond_5

    .line 74
    move/from16 v7, p2

    .line 76
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_7

    .line 82
    const/16 v8, 0x100

    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/16 v8, 0x80

    .line 87
    :goto_4
    or-int/2addr v3, v8

    .line 88
    :goto_5
    and-int/lit8 v8, v14, 0x8

    .line 90
    if-eqz v8, :cond_9

    .line 92
    or-int/lit16 v3, v3, 0xc00

    .line 94
    :cond_8
    move-object/from16 v9, p3

    .line 96
    goto :goto_7

    .line 97
    :cond_9
    and-int/lit16 v9, v13, 0xc00

    .line 99
    if-nez v9, :cond_8

    .line 101
    move-object/from16 v9, p3

    .line 103
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v10

    .line 107
    if-eqz v10, :cond_a

    .line 109
    const/16 v10, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_a
    const/16 v10, 0x400

    .line 114
    :goto_6
    or-int/2addr v3, v10

    .line 115
    :goto_7
    and-int/lit16 v10, v13, 0x6000

    .line 117
    if-nez v10, :cond_d

    .line 119
    and-int/lit8 v10, v14, 0x10

    .line 121
    if-nez v10, :cond_b

    .line 123
    move-wide/from16 v10, p4

    .line 125
    invoke-interface {v1, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 128
    move-result v12

    .line 129
    if-eqz v12, :cond_c

    .line 131
    const/16 v12, 0x4000

    .line 133
    goto :goto_8

    .line 134
    :cond_b
    move-wide/from16 v10, p4

    .line 136
    :cond_c
    const/16 v12, 0x2000

    .line 138
    :goto_8
    or-int/2addr v3, v12

    .line 139
    goto :goto_9

    .line 140
    :cond_d
    move-wide/from16 v10, p4

    .line 142
    :goto_9
    const/high16 v12, 0x30000

    .line 144
    and-int/2addr v12, v13

    .line 145
    if-nez v12, :cond_f

    .line 147
    and-int/lit8 v12, v14, 0x20

    .line 149
    move/from16 p12, v3

    .line 151
    move-wide/from16 v2, p6

    .line 153
    if-nez v12, :cond_e

    .line 155
    invoke-interface {v1, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_e

    .line 161
    const/high16 v12, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_e
    const/high16 v12, 0x10000

    .line 166
    :goto_a
    or-int v12, p12, v12

    .line 168
    goto :goto_b

    .line 169
    :cond_f
    move/from16 p12, v3

    .line 171
    move-wide/from16 v2, p6

    .line 173
    move/from16 v12, p12

    .line 175
    :goto_b
    and-int/lit8 v15, v14, 0x40

    .line 177
    const/high16 v16, 0x180000

    .line 179
    if-eqz v15, :cond_10

    .line 181
    or-int v12, v12, v16

    .line 183
    move-object/from16 v0, p8

    .line 185
    goto :goto_d

    .line 186
    :cond_10
    and-int v16, v13, v16

    .line 188
    move-object/from16 v0, p8

    .line 190
    if-nez v16, :cond_12

    .line 192
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 195
    move-result v17

    .line 196
    if-eqz v17, :cond_11

    .line 198
    const/high16 v17, 0x100000

    .line 200
    goto :goto_c

    .line 201
    :cond_11
    const/high16 v17, 0x80000

    .line 203
    :goto_c
    or-int v12, v12, v17

    .line 205
    :cond_12
    :goto_d
    and-int/lit16 v0, v14, 0x80

    .line 207
    const/high16 v17, 0xc00000

    .line 209
    if-eqz v0, :cond_14

    .line 211
    or-int v12, v12, v17

    .line 213
    :cond_13
    move/from16 v17, v0

    .line 215
    move/from16 v0, p9

    .line 217
    goto :goto_f

    .line 218
    :cond_14
    and-int v17, v13, v17

    .line 220
    if-nez v17, :cond_13

    .line 222
    move/from16 v17, v0

    .line 224
    move/from16 v0, p9

    .line 226
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 229
    move-result v18

    .line 230
    if-eqz v18, :cond_15

    .line 232
    const/high16 v18, 0x800000

    .line 234
    goto :goto_e

    .line 235
    :cond_15
    const/high16 v18, 0x400000

    .line 237
    :goto_e
    or-int v12, v12, v18

    .line 239
    :goto_f
    and-int/lit16 v0, v14, 0x100

    .line 241
    const/high16 v18, 0x6000000

    .line 243
    if-eqz v0, :cond_17

    .line 245
    or-int v12, v12, v18

    .line 247
    :cond_16
    move/from16 v18, v0

    .line 249
    move-object/from16 v0, p10

    .line 251
    goto :goto_11

    .line 252
    :cond_17
    and-int v18, v13, v18

    .line 254
    if-nez v18, :cond_16

    .line 256
    move/from16 v18, v0

    .line 258
    move-object/from16 v0, p10

    .line 260
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 263
    move-result v19

    .line 264
    if-eqz v19, :cond_18

    .line 266
    const/high16 v19, 0x4000000

    .line 268
    goto :goto_10

    .line 269
    :cond_18
    const/high16 v19, 0x2000000

    .line 271
    :goto_10
    or-int v12, v12, v19

    .line 273
    :goto_11
    const/high16 v19, 0x30000000

    .line 275
    and-int v19, v13, v19

    .line 277
    move-object/from16 v0, p11

    .line 279
    if-nez v19, :cond_1a

    .line 281
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 284
    move-result v19

    .line 285
    if-eqz v19, :cond_19

    .line 287
    const/high16 v19, 0x20000000

    .line 289
    goto :goto_12

    .line 290
    :cond_19
    const/high16 v19, 0x10000000

    .line 292
    :goto_12
    or-int v12, v12, v19

    .line 294
    :cond_1a
    const v19, 0x12492493

    .line 297
    and-int v0, v12, v19

    .line 299
    const v3, 0x12492492

    .line 302
    const/4 v2, 0x0

    .line 303
    if-eq v0, v3, :cond_1b

    .line 305
    const/4 v0, 0x1

    .line 306
    goto :goto_13

    .line 307
    :cond_1b
    move v0, v2

    .line 308
    :goto_13
    and-int/lit8 v3, v12, 0x1

    .line 310
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_2a

    .line 316
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 319
    and-int/lit8 v0, v13, 0x1

    .line 321
    const v3, -0x70001

    .line 324
    const v19, -0xe001

    .line 327
    if-eqz v0, :cond_1f

    .line 329
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 332
    move-result v0

    .line 333
    if-eqz v0, :cond_1c

    .line 335
    goto :goto_15

    .line 336
    :cond_1c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 339
    and-int/lit8 v0, v14, 0x10

    .line 341
    if-eqz v0, :cond_1d

    .line 343
    and-int v12, v12, v19

    .line 345
    :cond_1d
    and-int/lit8 v0, v14, 0x20

    .line 347
    if-eqz v0, :cond_1e

    .line 349
    and-int/2addr v12, v3

    .line 350
    :cond_1e
    move-wide/from16 v2, p6

    .line 352
    move-object/from16 v21, p8

    .line 354
    move/from16 v22, p9

    .line 356
    move-object/from16 v23, p10

    .line 358
    move/from16 v24, v7

    .line 360
    move-object/from16 v17, v9

    .line 362
    :goto_14
    move-wide/from16 v18, v10

    .line 364
    goto :goto_1a

    .line 365
    :cond_1f
    :goto_15
    if-eqz v4, :cond_20

    .line 367
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 369
    move-object v5, v0

    .line 370
    :cond_20
    if-eqz v6, :cond_21

    .line 372
    const/4 v7, 0x1

    .line 373
    :cond_21
    if-eqz v8, :cond_22

    .line 375
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 378
    move-result-object v0

    .line 379
    move-object v9, v0

    .line 380
    :cond_22
    and-int/lit8 v0, v14, 0x10

    .line 382
    if-eqz v0, :cond_23

    .line 384
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 386
    const/4 v4, 0x6

    .line 387
    invoke-virtual {v0, v1, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0}, Landroidx/compose/material/a6;->n()J

    .line 394
    move-result-wide v10

    .line 395
    and-int v12, v12, v19

    .line 397
    :cond_23
    and-int/lit8 v0, v14, 0x20

    .line 399
    if-eqz v0, :cond_24

    .line 401
    shr-int/lit8 v0, v12, 0xc

    .line 403
    and-int/lit8 v0, v0, 0xe

    .line 405
    invoke-static {v10, v11, v1, v0}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 408
    move-result-wide v19

    .line 409
    and-int v0, v12, v3

    .line 411
    move v12, v0

    .line 412
    goto :goto_16

    .line 413
    :cond_24
    move-wide/from16 v19, p6

    .line 415
    :goto_16
    const/4 v0, 0x0

    .line 416
    if-eqz v15, :cond_25

    .line 418
    move-object v3, v0

    .line 419
    goto :goto_17

    .line 420
    :cond_25
    move-object/from16 v3, p8

    .line 422
    :goto_17
    if-eqz v17, :cond_26

    .line 424
    int-to-float v2, v2

    .line 425
    goto :goto_18

    .line 426
    :cond_26
    move/from16 v2, p9

    .line 428
    :goto_18
    if-eqz v18, :cond_27

    .line 430
    move-object/from16 v23, v0

    .line 432
    :goto_19
    move/from16 v22, v2

    .line 434
    move-object/from16 v21, v3

    .line 436
    move/from16 v24, v7

    .line 438
    move-object/from16 v17, v9

    .line 440
    move-wide/from16 v2, v19

    .line 442
    goto :goto_14

    .line 443
    :cond_27
    move-object/from16 v23, p10

    .line 445
    goto :goto_19

    .line 446
    :goto_1a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 449
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 452
    move-result v0

    .line 453
    if-eqz v0, :cond_28

    .line 455
    const/4 v0, -0x1

    .line 456
    const-string v4, "androidx.compose.material.Surface (Surface.kt:209)"

    .line 458
    const v6, 0x7fa1c77a

    .line 461
    invoke-static {v6, v12, v0, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 464
    :cond_28
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 467
    move-result-object v0

    .line 468
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 471
    move-result-object v0

    .line 472
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 474
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 477
    move-result v0

    .line 478
    add-float v20, v0, v22

    .line 480
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 483
    move-result-object v0

    .line 484
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 487
    move-result-object v4

    .line 488
    invoke-virtual {v0, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 491
    move-result-object v0

    .line 492
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 495
    move-result-object v4

    .line 496
    invoke-static/range {v20 .. v20}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 499
    move-result-object v6

    .line 500
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 503
    move-result-object v4

    .line 504
    filled-new-array {v0, v4}, [Landroidx/compose/runtime/h6;

    .line 507
    move-result-object v0

    .line 508
    new-instance v15, Landroidx/compose/material/gl;

    .line 510
    move-object/from16 v25, p0

    .line 512
    move-object/from16 v26, p11

    .line 514
    move-object/from16 v16, v5

    .line 516
    invoke-direct/range {v15 .. v26}, Landroidx/compose/material/gl;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V

    .line 519
    const/16 v4, 0x36

    .line 521
    const v5, -0x694c4546

    .line 524
    const/4 v6, 0x1

    .line 525
    invoke-static {v5, v6, v15, v1, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 528
    move-result-object v4

    .line 529
    sget v5, Landroidx/compose/runtime/h6;->i:I

    .line 531
    or-int/lit8 v5, v5, 0x30

    .line 533
    invoke-static {v0, v4, v1, v5}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 536
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 539
    move-result v0

    .line 540
    if-eqz v0, :cond_29

    .line 542
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 545
    :cond_29
    move-wide v7, v2

    .line 546
    move-object/from16 v2, v16

    .line 548
    move-object/from16 v4, v17

    .line 550
    move-wide/from16 v5, v18

    .line 552
    move-object/from16 v9, v21

    .line 554
    move/from16 v10, v22

    .line 556
    move-object/from16 v11, v23

    .line 558
    move/from16 v3, v24

    .line 560
    goto :goto_1b

    .line 561
    :cond_2a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 564
    move-object v2, v5

    .line 565
    move v3, v7

    .line 566
    move-object v4, v9

    .line 567
    move-wide v5, v10

    .line 568
    move-wide/from16 v7, p6

    .line 570
    move-object/from16 v9, p8

    .line 572
    move/from16 v10, p9

    .line 574
    move-object/from16 v11, p10

    .line 576
    :goto_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 579
    move-result-object v15

    .line 580
    if-eqz v15, :cond_2b

    .line 582
    new-instance v0, Landroidx/compose/material/hl;

    .line 584
    move-object/from16 v1, p0

    .line 586
    move-object/from16 v12, p11

    .line 588
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material/hl;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V

    .line 591
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 593
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 596
    :cond_2b
    return-void
.end method

.method public static final l(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 28
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x478b
        key = -0xf6fb262
        startOffset = 0x411c
    .end annotation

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
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "JJ",
            "Landroidx/compose/foundation/l1;",
            "F",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v14, p14

    .line 3
    move/from16 v0, p16

    .line 5
    const v1, -0xf6fb262

    .line 8
    move-object/from16 v2, p13

    .line 10
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v14, 0x6

    .line 16
    if-nez v3, :cond_1

    .line 18
    move/from16 v3, p0

    .line 20
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 26
    const/4 v6, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v6, 0x2

    .line 29
    :goto_0
    or-int/2addr v6, v14

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v3, p0

    .line 33
    move v6, v14

    .line 34
    :goto_1
    and-int/lit8 v7, v14, 0x30

    .line 36
    if-nez v7, :cond_3

    .line 38
    move-object/from16 v7, p1

    .line 40
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_2

    .line 46
    const/16 v8, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v8, 0x10

    .line 51
    :goto_2
    or-int/2addr v6, v8

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v7, p1

    .line 55
    :goto_3
    and-int/lit8 v8, v0, 0x4

    .line 57
    if-eqz v8, :cond_5

    .line 59
    or-int/lit16 v6, v6, 0x180

    .line 61
    :cond_4
    move-object/from16 v9, p2

    .line 63
    goto :goto_5

    .line 64
    :cond_5
    and-int/lit16 v9, v14, 0x180

    .line 66
    if-nez v9, :cond_4

    .line 68
    move-object/from16 v9, p2

    .line 70
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 73
    move-result v10

    .line 74
    if-eqz v10, :cond_6

    .line 76
    const/16 v10, 0x100

    .line 78
    goto :goto_4

    .line 79
    :cond_6
    const/16 v10, 0x80

    .line 81
    :goto_4
    or-int/2addr v6, v10

    .line 82
    :goto_5
    and-int/lit8 v10, v0, 0x8

    .line 84
    if-eqz v10, :cond_8

    .line 86
    or-int/lit16 v6, v6, 0xc00

    .line 88
    :cond_7
    move/from16 v11, p3

    .line 90
    goto :goto_7

    .line 91
    :cond_8
    and-int/lit16 v11, v14, 0xc00

    .line 93
    if-nez v11, :cond_7

    .line 95
    move/from16 v11, p3

    .line 97
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 100
    move-result v12

    .line 101
    if-eqz v12, :cond_9

    .line 103
    const/16 v12, 0x800

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    const/16 v12, 0x400

    .line 108
    :goto_6
    or-int/2addr v6, v12

    .line 109
    :goto_7
    and-int/lit8 v12, v0, 0x10

    .line 111
    if-eqz v12, :cond_b

    .line 113
    or-int/lit16 v6, v6, 0x6000

    .line 115
    :cond_a
    move-object/from16 v13, p4

    .line 117
    goto :goto_9

    .line 118
    :cond_b
    and-int/lit16 v13, v14, 0x6000

    .line 120
    if-nez v13, :cond_a

    .line 122
    move-object/from16 v13, p4

    .line 124
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 127
    move-result v15

    .line 128
    if-eqz v15, :cond_c

    .line 130
    const/16 v15, 0x4000

    .line 132
    goto :goto_8

    .line 133
    :cond_c
    const/16 v15, 0x2000

    .line 135
    :goto_8
    or-int/2addr v6, v15

    .line 136
    :goto_9
    const/high16 v15, 0x30000

    .line 138
    and-int/2addr v15, v14

    .line 139
    if-nez v15, :cond_f

    .line 141
    and-int/lit8 v15, v0, 0x20

    .line 143
    if-nez v15, :cond_d

    .line 145
    move v15, v6

    .line 146
    move-wide/from16 v5, p5

    .line 148
    invoke-interface {v2, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 151
    move-result v16

    .line 152
    if-eqz v16, :cond_e

    .line 154
    const/high16 v16, 0x20000

    .line 156
    goto :goto_a

    .line 157
    :cond_d
    move v15, v6

    .line 158
    move-wide/from16 v5, p5

    .line 160
    :cond_e
    const/high16 v16, 0x10000

    .line 162
    :goto_a
    or-int v15, v15, v16

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    move v15, v6

    .line 166
    move-wide/from16 v5, p5

    .line 168
    :goto_b
    const/high16 v16, 0x180000

    .line 170
    and-int v16, v14, v16

    .line 172
    if-nez v16, :cond_11

    .line 174
    and-int/lit8 v16, v0, 0x40

    .line 176
    move-wide/from16 v4, p7

    .line 178
    if-nez v16, :cond_10

    .line 180
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_10

    .line 186
    const/high16 v6, 0x100000

    .line 188
    goto :goto_c

    .line 189
    :cond_10
    const/high16 v6, 0x80000

    .line 191
    :goto_c
    or-int/2addr v15, v6

    .line 192
    goto :goto_d

    .line 193
    :cond_11
    move-wide/from16 v4, p7

    .line 195
    :goto_d
    and-int/lit16 v6, v0, 0x80

    .line 197
    const/high16 v17, 0xc00000

    .line 199
    if-eqz v6, :cond_12

    .line 201
    or-int v15, v15, v17

    .line 203
    move-object/from16 v1, p9

    .line 205
    goto :goto_f

    .line 206
    :cond_12
    and-int v17, v14, v17

    .line 208
    move-object/from16 v1, p9

    .line 210
    if-nez v17, :cond_14

    .line 212
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 215
    move-result v18

    .line 216
    if-eqz v18, :cond_13

    .line 218
    const/high16 v18, 0x800000

    .line 220
    goto :goto_e

    .line 221
    :cond_13
    const/high16 v18, 0x400000

    .line 223
    :goto_e
    or-int v15, v15, v18

    .line 225
    :cond_14
    :goto_f
    and-int/lit16 v1, v0, 0x100

    .line 227
    const/high16 v18, 0x6000000

    .line 229
    if-eqz v1, :cond_16

    .line 231
    or-int v15, v15, v18

    .line 233
    :cond_15
    move/from16 v18, v1

    .line 235
    move/from16 v1, p10

    .line 237
    goto :goto_11

    .line 238
    :cond_16
    and-int v18, v14, v18

    .line 240
    if-nez v18, :cond_15

    .line 242
    move/from16 v18, v1

    .line 244
    move/from16 v1, p10

    .line 246
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 249
    move-result v19

    .line 250
    if-eqz v19, :cond_17

    .line 252
    const/high16 v19, 0x4000000

    .line 254
    goto :goto_10

    .line 255
    :cond_17
    const/high16 v19, 0x2000000

    .line 257
    :goto_10
    or-int v15, v15, v19

    .line 259
    :goto_11
    and-int/lit16 v1, v0, 0x200

    .line 261
    const/high16 v19, 0x30000000

    .line 263
    if-eqz v1, :cond_18

    .line 265
    or-int v15, v15, v19

    .line 267
    move-object/from16 v0, p11

    .line 269
    goto :goto_13

    .line 270
    :cond_18
    and-int v19, v14, v19

    .line 272
    move-object/from16 v0, p11

    .line 274
    if-nez v19, :cond_1a

    .line 276
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 279
    move-result v19

    .line 280
    if-eqz v19, :cond_19

    .line 282
    const/high16 v19, 0x20000000

    .line 284
    goto :goto_12

    .line 285
    :cond_19
    const/high16 v19, 0x10000000

    .line 287
    :goto_12
    or-int v15, v15, v19

    .line 289
    :cond_1a
    :goto_13
    and-int/lit8 v19, p15, 0x6

    .line 291
    move-object/from16 v0, p12

    .line 293
    if-nez v19, :cond_1c

    .line 295
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 298
    move-result v19

    .line 299
    if-eqz v19, :cond_1b

    .line 301
    const/16 v19, 0x4

    .line 303
    goto :goto_14

    .line 304
    :cond_1b
    const/16 v19, 0x2

    .line 306
    :goto_14
    or-int v19, p15, v19

    .line 308
    move/from16 v0, v19

    .line 310
    goto :goto_15

    .line 311
    :cond_1c
    move/from16 v0, p15

    .line 313
    :goto_15
    const v19, 0x12492493

    .line 316
    move/from16 v20, v1

    .line 318
    and-int v1, v15, v19

    .line 320
    const v3, 0x12492492

    .line 323
    const/4 v4, 0x0

    .line 324
    if-ne v1, v3, :cond_1e

    .line 326
    and-int/lit8 v1, v0, 0x3

    .line 328
    const/4 v3, 0x2

    .line 329
    if-eq v1, v3, :cond_1d

    .line 331
    goto :goto_16

    .line 332
    :cond_1d
    move v1, v4

    .line 333
    goto :goto_17

    .line 334
    :cond_1e
    :goto_16
    const/4 v1, 0x1

    .line 335
    :goto_17
    and-int/lit8 v3, v15, 0x1

    .line 337
    invoke-interface {v2, v1, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 340
    move-result v1

    .line 341
    if-eqz v1, :cond_2d

    .line 343
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 346
    and-int/lit8 v1, v14, 0x1

    .line 348
    const v3, -0x380001

    .line 351
    const v5, -0x70001

    .line 354
    if-eqz v1, :cond_22

    .line 356
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_1f

    .line 362
    goto :goto_18

    .line 363
    :cond_1f
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 366
    and-int/lit8 v1, p16, 0x20

    .line 368
    if-eqz v1, :cond_20

    .line 370
    and-int/2addr v15, v5

    .line 371
    :cond_20
    and-int/lit8 v1, p16, 0x40

    .line 373
    if-eqz v1, :cond_21

    .line 375
    and-int/2addr v15, v3

    .line 376
    :cond_21
    move-wide/from16 v18, p5

    .line 378
    move-object/from16 v21, p9

    .line 380
    move/from16 v22, p10

    .line 382
    move-object/from16 v24, p11

    .line 384
    move-object/from16 v16, v9

    .line 386
    move/from16 v25, v11

    .line 388
    move-object/from16 v17, v13

    .line 390
    const v1, -0xf6fb262

    .line 393
    move-wide/from16 v12, p7

    .line 395
    goto/16 :goto_20

    .line 397
    :cond_22
    :goto_18
    if-eqz v8, :cond_23

    .line 399
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 401
    goto :goto_19

    .line 402
    :cond_23
    move-object v1, v9

    .line 403
    :goto_19
    if-eqz v10, :cond_24

    .line 405
    const/4 v11, 0x1

    .line 406
    :cond_24
    if-eqz v12, :cond_25

    .line 408
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 411
    move-result-object v8

    .line 412
    goto :goto_1a

    .line 413
    :cond_25
    move-object v8, v13

    .line 414
    :goto_1a
    and-int/lit8 v9, p16, 0x20

    .line 416
    if-eqz v9, :cond_26

    .line 418
    sget-object v9, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 420
    const/4 v10, 0x6

    .line 421
    invoke-virtual {v9, v2, v10}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 424
    move-result-object v9

    .line 425
    invoke-virtual {v9}, Landroidx/compose/material/a6;->n()J

    .line 428
    move-result-wide v9

    .line 429
    and-int/2addr v15, v5

    .line 430
    goto :goto_1b

    .line 431
    :cond_26
    move-wide/from16 v9, p5

    .line 433
    :goto_1b
    and-int/lit8 v5, p16, 0x40

    .line 435
    if-eqz v5, :cond_27

    .line 437
    shr-int/lit8 v5, v15, 0xf

    .line 439
    and-int/lit8 v5, v5, 0xe

    .line 441
    invoke-static {v9, v10, v2, v5}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 444
    move-result-wide v12

    .line 445
    and-int/2addr v3, v15

    .line 446
    move v15, v3

    .line 447
    goto :goto_1c

    .line 448
    :cond_27
    move-wide/from16 v12, p7

    .line 450
    :goto_1c
    const/4 v3, 0x0

    .line 451
    if-eqz v6, :cond_28

    .line 453
    move-object v5, v3

    .line 454
    goto :goto_1d

    .line 455
    :cond_28
    move-object/from16 v5, p9

    .line 457
    :goto_1d
    if-eqz v18, :cond_29

    .line 459
    int-to-float v4, v4

    .line 460
    goto :goto_1e

    .line 461
    :cond_29
    move/from16 v4, p10

    .line 463
    :goto_1e
    if-eqz v20, :cond_2a

    .line 465
    move-object/from16 v16, v1

    .line 467
    move-object/from16 v24, v3

    .line 469
    :goto_1f
    move/from16 v22, v4

    .line 471
    move-object/from16 v21, v5

    .line 473
    move-object/from16 v17, v8

    .line 475
    move-wide/from16 v18, v9

    .line 477
    move/from16 v25, v11

    .line 479
    const v1, -0xf6fb262

    .line 482
    goto :goto_20

    .line 483
    :cond_2a
    move-object/from16 v24, p11

    .line 485
    move-object/from16 v16, v1

    .line 487
    goto :goto_1f

    .line 488
    :goto_20
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 491
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 494
    move-result v3

    .line 495
    if-eqz v3, :cond_2b

    .line 497
    const-string v3, "androidx.compose.material.Surface (Surface.kt:321)"

    .line 499
    invoke-static {v1, v15, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 502
    :cond_2b
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 505
    move-result-object v0

    .line 506
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 509
    move-result-object v0

    .line 510
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 512
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 515
    move-result v0

    .line 516
    add-float v20, v0, v22

    .line 518
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 521
    move-result-object v0

    .line 522
    invoke-static {v12, v13}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 525
    move-result-object v1

    .line 526
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 529
    move-result-object v0

    .line 530
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 533
    move-result-object v1

    .line 534
    invoke-static/range {v20 .. v20}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 537
    move-result-object v3

    .line 538
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 541
    move-result-object v1

    .line 542
    filled-new-array {v0, v1}, [Landroidx/compose/runtime/h6;

    .line 545
    move-result-object v0

    .line 546
    new-instance v15, Landroidx/compose/material/cl;

    .line 548
    move/from16 v23, p0

    .line 550
    move-object/from16 v27, p12

    .line 552
    move-object/from16 v26, v7

    .line 554
    invoke-direct/range {v15 .. v27}, Landroidx/compose/material/cl;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V

    .line 557
    const/16 v1, 0x36

    .line 559
    const v3, 0x6d1b00de

    .line 562
    const/4 v4, 0x1

    .line 563
    invoke-static {v3, v4, v15, v2, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 566
    move-result-object v1

    .line 567
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 569
    or-int/lit8 v3, v3, 0x30

    .line 571
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 574
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 577
    move-result v0

    .line 578
    if-eqz v0, :cond_2c

    .line 580
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 583
    :cond_2c
    move-wide v8, v12

    .line 584
    move-object/from16 v3, v16

    .line 586
    move-object/from16 v5, v17

    .line 588
    move-wide/from16 v6, v18

    .line 590
    move-object/from16 v10, v21

    .line 592
    move/from16 v11, v22

    .line 594
    move-object/from16 v12, v24

    .line 596
    move/from16 v4, v25

    .line 598
    goto :goto_21

    .line 599
    :cond_2d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 602
    move-wide/from16 v6, p5

    .line 604
    move-object/from16 v10, p9

    .line 606
    move-object/from16 v12, p11

    .line 608
    move-object v3, v9

    .line 609
    move v4, v11

    .line 610
    move-object v5, v13

    .line 611
    move-wide/from16 v8, p7

    .line 613
    move/from16 v11, p10

    .line 615
    :goto_21
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 618
    move-result-object v17

    .line 619
    if-eqz v17, :cond_2e

    .line 621
    new-instance v0, Landroidx/compose/material/dl;

    .line 623
    move/from16 v1, p0

    .line 625
    move-object/from16 v2, p1

    .line 627
    move-object/from16 v13, p12

    .line 629
    move/from16 v15, p15

    .line 631
    move/from16 v16, p16

    .line 633
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material/dl;-><init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;III)V

    .line 636
    move-object/from16 v1, v17

    .line 638
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 640
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 643
    :cond_2e
    return-void
.end method

.method public static final m(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 28
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5f99
        key = -0x1752cc03
        startOffset = 0x5912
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
            "Z",
            "Landroidx/compose/ui/graphics/j5;",
            "JJ",
            "Landroidx/compose/foundation/l1;",
            "F",
            "Landroidx/compose/foundation/interaction/j;",
            "Lkotlin/jvm/functions/Function2<",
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
    move/from16 v14, p14

    .line 3
    move/from16 v0, p16

    .line 5
    const v1, -0x1752cc03

    .line 8
    move-object/from16 v2, p13

    .line 10
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v14, 0x6

    .line 16
    if-nez v3, :cond_1

    .line 18
    move/from16 v3, p0

    .line 20
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 26
    const/4 v6, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v6, 0x2

    .line 29
    :goto_0
    or-int/2addr v6, v14

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move/from16 v3, p0

    .line 33
    move v6, v14

    .line 34
    :goto_1
    and-int/lit8 v7, v14, 0x30

    .line 36
    if-nez v7, :cond_3

    .line 38
    move-object/from16 v7, p1

    .line 40
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v8

    .line 44
    if-eqz v8, :cond_2

    .line 46
    const/16 v8, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v8, 0x10

    .line 51
    :goto_2
    or-int/2addr v6, v8

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v7, p1

    .line 55
    :goto_3
    and-int/lit8 v8, v0, 0x4

    .line 57
    if-eqz v8, :cond_5

    .line 59
    or-int/lit16 v6, v6, 0x180

    .line 61
    :cond_4
    move-object/from16 v9, p2

    .line 63
    goto :goto_5

    .line 64
    :cond_5
    and-int/lit16 v9, v14, 0x180

    .line 66
    if-nez v9, :cond_4

    .line 68
    move-object/from16 v9, p2

    .line 70
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 73
    move-result v10

    .line 74
    if-eqz v10, :cond_6

    .line 76
    const/16 v10, 0x100

    .line 78
    goto :goto_4

    .line 79
    :cond_6
    const/16 v10, 0x80

    .line 81
    :goto_4
    or-int/2addr v6, v10

    .line 82
    :goto_5
    and-int/lit8 v10, v0, 0x8

    .line 84
    if-eqz v10, :cond_8

    .line 86
    or-int/lit16 v6, v6, 0xc00

    .line 88
    :cond_7
    move/from16 v11, p3

    .line 90
    goto :goto_7

    .line 91
    :cond_8
    and-int/lit16 v11, v14, 0xc00

    .line 93
    if-nez v11, :cond_7

    .line 95
    move/from16 v11, p3

    .line 97
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 100
    move-result v12

    .line 101
    if-eqz v12, :cond_9

    .line 103
    const/16 v12, 0x800

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    const/16 v12, 0x400

    .line 108
    :goto_6
    or-int/2addr v6, v12

    .line 109
    :goto_7
    and-int/lit8 v12, v0, 0x10

    .line 111
    if-eqz v12, :cond_b

    .line 113
    or-int/lit16 v6, v6, 0x6000

    .line 115
    :cond_a
    move-object/from16 v13, p4

    .line 117
    goto :goto_9

    .line 118
    :cond_b
    and-int/lit16 v13, v14, 0x6000

    .line 120
    if-nez v13, :cond_a

    .line 122
    move-object/from16 v13, p4

    .line 124
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 127
    move-result v15

    .line 128
    if-eqz v15, :cond_c

    .line 130
    const/16 v15, 0x4000

    .line 132
    goto :goto_8

    .line 133
    :cond_c
    const/16 v15, 0x2000

    .line 135
    :goto_8
    or-int/2addr v6, v15

    .line 136
    :goto_9
    const/high16 v15, 0x30000

    .line 138
    and-int/2addr v15, v14

    .line 139
    if-nez v15, :cond_f

    .line 141
    and-int/lit8 v15, v0, 0x20

    .line 143
    if-nez v15, :cond_d

    .line 145
    move v15, v6

    .line 146
    move-wide/from16 v5, p5

    .line 148
    invoke-interface {v2, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 151
    move-result v16

    .line 152
    if-eqz v16, :cond_e

    .line 154
    const/high16 v16, 0x20000

    .line 156
    goto :goto_a

    .line 157
    :cond_d
    move v15, v6

    .line 158
    move-wide/from16 v5, p5

    .line 160
    :cond_e
    const/high16 v16, 0x10000

    .line 162
    :goto_a
    or-int v15, v15, v16

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    move v15, v6

    .line 166
    move-wide/from16 v5, p5

    .line 168
    :goto_b
    const/high16 v16, 0x180000

    .line 170
    and-int v16, v14, v16

    .line 172
    if-nez v16, :cond_11

    .line 174
    and-int/lit8 v16, v0, 0x40

    .line 176
    move-wide/from16 v4, p7

    .line 178
    if-nez v16, :cond_10

    .line 180
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 183
    move-result v6

    .line 184
    if-eqz v6, :cond_10

    .line 186
    const/high16 v6, 0x100000

    .line 188
    goto :goto_c

    .line 189
    :cond_10
    const/high16 v6, 0x80000

    .line 191
    :goto_c
    or-int/2addr v15, v6

    .line 192
    goto :goto_d

    .line 193
    :cond_11
    move-wide/from16 v4, p7

    .line 195
    :goto_d
    and-int/lit16 v6, v0, 0x80

    .line 197
    const/high16 v17, 0xc00000

    .line 199
    if-eqz v6, :cond_12

    .line 201
    or-int v15, v15, v17

    .line 203
    move-object/from16 v1, p9

    .line 205
    goto :goto_f

    .line 206
    :cond_12
    and-int v17, v14, v17

    .line 208
    move-object/from16 v1, p9

    .line 210
    if-nez v17, :cond_14

    .line 212
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 215
    move-result v18

    .line 216
    if-eqz v18, :cond_13

    .line 218
    const/high16 v18, 0x800000

    .line 220
    goto :goto_e

    .line 221
    :cond_13
    const/high16 v18, 0x400000

    .line 223
    :goto_e
    or-int v15, v15, v18

    .line 225
    :cond_14
    :goto_f
    and-int/lit16 v1, v0, 0x100

    .line 227
    const/high16 v18, 0x6000000

    .line 229
    if-eqz v1, :cond_16

    .line 231
    or-int v15, v15, v18

    .line 233
    :cond_15
    move/from16 v18, v1

    .line 235
    move/from16 v1, p10

    .line 237
    goto :goto_11

    .line 238
    :cond_16
    and-int v18, v14, v18

    .line 240
    if-nez v18, :cond_15

    .line 242
    move/from16 v18, v1

    .line 244
    move/from16 v1, p10

    .line 246
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 249
    move-result v19

    .line 250
    if-eqz v19, :cond_17

    .line 252
    const/high16 v19, 0x4000000

    .line 254
    goto :goto_10

    .line 255
    :cond_17
    const/high16 v19, 0x2000000

    .line 257
    :goto_10
    or-int v15, v15, v19

    .line 259
    :goto_11
    and-int/lit16 v1, v0, 0x200

    .line 261
    const/high16 v19, 0x30000000

    .line 263
    if-eqz v1, :cond_18

    .line 265
    or-int v15, v15, v19

    .line 267
    move-object/from16 v0, p11

    .line 269
    goto :goto_13

    .line 270
    :cond_18
    and-int v19, v14, v19

    .line 272
    move-object/from16 v0, p11

    .line 274
    if-nez v19, :cond_1a

    .line 276
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 279
    move-result v19

    .line 280
    if-eqz v19, :cond_19

    .line 282
    const/high16 v19, 0x20000000

    .line 284
    goto :goto_12

    .line 285
    :cond_19
    const/high16 v19, 0x10000000

    .line 287
    :goto_12
    or-int v15, v15, v19

    .line 289
    :cond_1a
    :goto_13
    and-int/lit8 v19, p15, 0x6

    .line 291
    move-object/from16 v0, p12

    .line 293
    if-nez v19, :cond_1c

    .line 295
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 298
    move-result v19

    .line 299
    if-eqz v19, :cond_1b

    .line 301
    const/16 v19, 0x4

    .line 303
    goto :goto_14

    .line 304
    :cond_1b
    const/16 v19, 0x2

    .line 306
    :goto_14
    or-int v19, p15, v19

    .line 308
    move/from16 v0, v19

    .line 310
    goto :goto_15

    .line 311
    :cond_1c
    move/from16 v0, p15

    .line 313
    :goto_15
    const v19, 0x12492493

    .line 316
    move/from16 v20, v1

    .line 318
    and-int v1, v15, v19

    .line 320
    const v3, 0x12492492

    .line 323
    const/4 v4, 0x0

    .line 324
    if-ne v1, v3, :cond_1e

    .line 326
    and-int/lit8 v1, v0, 0x3

    .line 328
    const/4 v3, 0x2

    .line 329
    if-eq v1, v3, :cond_1d

    .line 331
    goto :goto_16

    .line 332
    :cond_1d
    move v1, v4

    .line 333
    goto :goto_17

    .line 334
    :cond_1e
    :goto_16
    const/4 v1, 0x1

    .line 335
    :goto_17
    and-int/lit8 v3, v15, 0x1

    .line 337
    invoke-interface {v2, v1, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 340
    move-result v1

    .line 341
    if-eqz v1, :cond_2d

    .line 343
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 346
    and-int/lit8 v1, v14, 0x1

    .line 348
    const v3, -0x380001

    .line 351
    const v5, -0x70001

    .line 354
    if-eqz v1, :cond_22

    .line 356
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_1f

    .line 362
    goto :goto_18

    .line 363
    :cond_1f
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 366
    and-int/lit8 v1, p16, 0x20

    .line 368
    if-eqz v1, :cond_20

    .line 370
    and-int/2addr v15, v5

    .line 371
    :cond_20
    and-int/lit8 v1, p16, 0x40

    .line 373
    if-eqz v1, :cond_21

    .line 375
    and-int/2addr v15, v3

    .line 376
    :cond_21
    move-wide/from16 v18, p5

    .line 378
    move-object/from16 v21, p9

    .line 380
    move/from16 v22, p10

    .line 382
    move-object/from16 v24, p11

    .line 384
    move-object/from16 v16, v9

    .line 386
    move/from16 v25, v11

    .line 388
    move-object/from16 v17, v13

    .line 390
    const v1, -0x1752cc03

    .line 393
    move-wide/from16 v12, p7

    .line 395
    goto/16 :goto_20

    .line 397
    :cond_22
    :goto_18
    if-eqz v8, :cond_23

    .line 399
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 401
    goto :goto_19

    .line 402
    :cond_23
    move-object v1, v9

    .line 403
    :goto_19
    if-eqz v10, :cond_24

    .line 405
    const/4 v11, 0x1

    .line 406
    :cond_24
    if-eqz v12, :cond_25

    .line 408
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 411
    move-result-object v8

    .line 412
    goto :goto_1a

    .line 413
    :cond_25
    move-object v8, v13

    .line 414
    :goto_1a
    and-int/lit8 v9, p16, 0x20

    .line 416
    if-eqz v9, :cond_26

    .line 418
    sget-object v9, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 420
    const/4 v10, 0x6

    .line 421
    invoke-virtual {v9, v2, v10}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 424
    move-result-object v9

    .line 425
    invoke-virtual {v9}, Landroidx/compose/material/a6;->n()J

    .line 428
    move-result-wide v9

    .line 429
    and-int/2addr v15, v5

    .line 430
    goto :goto_1b

    .line 431
    :cond_26
    move-wide/from16 v9, p5

    .line 433
    :goto_1b
    and-int/lit8 v5, p16, 0x40

    .line 435
    if-eqz v5, :cond_27

    .line 437
    shr-int/lit8 v5, v15, 0xf

    .line 439
    and-int/lit8 v5, v5, 0xe

    .line 441
    invoke-static {v9, v10, v2, v5}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 444
    move-result-wide v12

    .line 445
    and-int/2addr v3, v15

    .line 446
    move v15, v3

    .line 447
    goto :goto_1c

    .line 448
    :cond_27
    move-wide/from16 v12, p7

    .line 450
    :goto_1c
    const/4 v3, 0x0

    .line 451
    if-eqz v6, :cond_28

    .line 453
    move-object v5, v3

    .line 454
    goto :goto_1d

    .line 455
    :cond_28
    move-object/from16 v5, p9

    .line 457
    :goto_1d
    if-eqz v18, :cond_29

    .line 459
    int-to-float v4, v4

    .line 460
    goto :goto_1e

    .line 461
    :cond_29
    move/from16 v4, p10

    .line 463
    :goto_1e
    if-eqz v20, :cond_2a

    .line 465
    move-object/from16 v16, v1

    .line 467
    move-object/from16 v24, v3

    .line 469
    :goto_1f
    move/from16 v22, v4

    .line 471
    move-object/from16 v21, v5

    .line 473
    move-object/from16 v17, v8

    .line 475
    move-wide/from16 v18, v9

    .line 477
    move/from16 v25, v11

    .line 479
    const v1, -0x1752cc03

    .line 482
    goto :goto_20

    .line 483
    :cond_2a
    move-object/from16 v24, p11

    .line 485
    move-object/from16 v16, v1

    .line 487
    goto :goto_1f

    .line 488
    :goto_20
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 491
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 494
    move-result v3

    .line 495
    if-eqz v3, :cond_2b

    .line 497
    const-string v3, "androidx.compose.material.Surface (Surface.kt:434)"

    .line 499
    invoke-static {v1, v15, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 502
    :cond_2b
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 505
    move-result-object v0

    .line 506
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 509
    move-result-object v0

    .line 510
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 512
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 515
    move-result v0

    .line 516
    add-float v20, v0, v22

    .line 518
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 521
    move-result-object v0

    .line 522
    invoke-static {v12, v13}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 525
    move-result-object v1

    .line 526
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 529
    move-result-object v0

    .line 530
    invoke-static {}, Landroidx/compose/material/fa;->g()Landroidx/compose/runtime/g6;

    .line 533
    move-result-object v1

    .line 534
    invoke-static/range {v20 .. v20}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 537
    move-result-object v3

    .line 538
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 541
    move-result-object v1

    .line 542
    filled-new-array {v0, v1}, [Landroidx/compose/runtime/h6;

    .line 545
    move-result-object v0

    .line 546
    new-instance v15, Landroidx/compose/material/el;

    .line 548
    move/from16 v23, p0

    .line 550
    move-object/from16 v27, p12

    .line 552
    move-object/from16 v26, v7

    .line 554
    invoke-direct/range {v15 .. v27}, Landroidx/compose/material/el;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V

    .line 557
    const/16 v1, 0x36

    .line 559
    const v3, 0x6537e73d

    .line 562
    const/4 v4, 0x1

    .line 563
    invoke-static {v3, v4, v15, v2, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 566
    move-result-object v1

    .line 567
    sget v3, Landroidx/compose/runtime/h6;->i:I

    .line 569
    or-int/lit8 v3, v3, 0x30

    .line 571
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/y0;->g([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 574
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 577
    move-result v0

    .line 578
    if-eqz v0, :cond_2c

    .line 580
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 583
    :cond_2c
    move-wide v8, v12

    .line 584
    move-object/from16 v3, v16

    .line 586
    move-object/from16 v5, v17

    .line 588
    move-wide/from16 v6, v18

    .line 590
    move-object/from16 v10, v21

    .line 592
    move/from16 v11, v22

    .line 594
    move-object/from16 v12, v24

    .line 596
    move/from16 v4, v25

    .line 598
    goto :goto_21

    .line 599
    :cond_2d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 602
    move-wide/from16 v6, p5

    .line 604
    move-object/from16 v10, p9

    .line 606
    move-object/from16 v12, p11

    .line 608
    move-object v3, v9

    .line 609
    move v4, v11

    .line 610
    move-object v5, v13

    .line 611
    move-wide/from16 v8, p7

    .line 613
    move/from16 v11, p10

    .line 615
    :goto_21
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 618
    move-result-object v17

    .line 619
    if-eqz v17, :cond_2e

    .line 621
    new-instance v0, Landroidx/compose/material/fl;

    .line 623
    move/from16 v1, p0

    .line 625
    move-object/from16 v2, p1

    .line 627
    move-object/from16 v13, p12

    .line 629
    move/from16 v15, p15

    .line 631
    move/from16 v16, p16

    .line 633
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material/fl;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;III)V

    .line 636
    move-object/from16 v1, v17

    .line 638
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 640
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 643
    :cond_2e
    return-void
.end method

.method private static final n(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x189b
        key = -0x7776e959
        startOffset = 0x152d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p8

    .line 3
    move/from16 v0, p9

    .line 5
    and-int/lit8 v1, v0, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v7, 0x0

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    move v1, v6

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v7

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 17
    invoke-interface {v4, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_8

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    const-string v1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)"

    .line 31
    const v2, -0x7776e959

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v2, v0, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    invoke-static {}, Landroidx/compose/material/fa;->h()Landroidx/compose/runtime/g6;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    move-object v2, v0

    .line 47
    check-cast v2, Landroidx/compose/material/ca;

    .line 49
    const/4 v5, 0x0

    .line 50
    move-wide/from16 v0, p2

    .line 52
    move/from16 v3, p4

    .line 54
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/il;->x(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J

    .line 57
    move-result-wide v10

    .line 58
    move-object v8, p0

    .line 59
    move-object v9, p1

    .line 60
    move-object/from16 v12, p5

    .line 62
    move/from16 v13, p6

    .line 64
    invoke-static/range {v8 .. v13}, Landroidx/compose/material/il;->w(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;

    .line 67
    move-result-object p0

    .line 68
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 71
    move-result-object p1

    .line 72
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 74
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 77
    move-result-object v1

    .line 78
    if-ne p1, v1, :cond_2

    .line 80
    new-instance p1, Landroidx/compose/material/zk;

    .line 82
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 85
    invoke-interface {v4, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 88
    :cond_2
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 90
    invoke-static {p0, v7, p1}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 93
    move-result-object p0

    .line 94
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 103
    move-result-object v0

    .line 104
    if-ne v1, v0, :cond_3

    .line 106
    sget-object v1, Landroidx/compose/material/il$a;->a:Landroidx/compose/material/il$a;

    .line 108
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 111
    :cond_3
    check-cast v1, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 113
    invoke-static {p0, p1, v1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 116
    move-result-object p0

    .line 117
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 119
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1, v6}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 126
    move-result-object p1

    .line 127
    invoke-static {v4, v7}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 130
    move-result v0

    .line 131
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 134
    move-result-object v1

    .line 135
    invoke-static {v4, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 138
    move-result-object p0

    .line 139
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 141
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 144
    move-result-object v3

    .line 145
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 148
    move-result-object v5

    .line 149
    if-eqz v5, :cond_7

    .line 151
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 154
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 157
    move-result v5

    .line 158
    if-eqz v5, :cond_4

    .line 160
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 163
    goto :goto_1

    .line 164
    :cond_4
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 167
    :goto_1
    invoke-static {v2, v4, p1, v4, v1}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 170
    move-result-object p1

    .line 171
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_5

    .line 177
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 180
    move-result-object v1

    .line 181
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    move-result-object v3

    .line 185
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    move-result v1

    .line 189
    if-nez v1, :cond_6

    .line 191
    :cond_5
    invoke-static {v0, v4, v0, p1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 194
    :cond_6
    invoke-static {v2, v4, p0, v7}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 197
    move-result-object p0

    .line 198
    move-object/from16 p1, p7

    .line 200
    invoke-static {p1, v4, p0}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 203
    move-result p0

    .line 204
    if-eqz p0, :cond_9

    .line 206
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 209
    goto :goto_2

    .line 210
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 213
    const/4 p0, 0x0

    .line 214
    throw p0

    .line 215
    :cond_8
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 218
    :cond_9
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    return-object p0
.end method

.method private static final o(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->B1(Landroidx/compose/ui/semantics/k0;Z)V

    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    return-object p0
.end method

.method private static final p(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v7, p6

    .line 14
    move/from16 v8, p7

    .line 16
    move-object/from16 v9, p8

    .line 18
    move/from16 v12, p10

    .line 20
    move-object/from16 v10, p11

    .line 22
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method private static final q(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 21
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2fcf
        key = -0x694c4546
        startOffset = 0x2c08
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p11

    .line 3
    move/from16 v0, p12

    .line 5
    and-int/lit8 v1, v0, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    move v1, v7

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v6

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 17
    invoke-interface {v4, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_6

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    const-string v1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:215)"

    .line 31
    const v2, -0x694c4546

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v2, v0, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    invoke-static/range {p0 .. p0}, Landroidx/compose/material/ec;->h(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v8

    .line 42
    invoke-static {}, Landroidx/compose/material/fa;->h()Landroidx/compose/runtime/g6;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    move-object v2, v0

    .line 51
    check-cast v2, Landroidx/compose/material/ca;

    .line 53
    const/4 v5, 0x0

    .line 54
    move-wide/from16 v0, p2

    .line 56
    move/from16 v3, p4

    .line 58
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/il;->x(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J

    .line 61
    move-result-wide v10

    .line 62
    move-object/from16 v9, p1

    .line 64
    move-object/from16 v12, p5

    .line 66
    move/from16 v13, p6

    .line 68
    invoke-static/range {v8 .. v13}, Landroidx/compose/material/il;->w(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;

    .line 71
    move-result-object v12

    .line 72
    const/4 v0, 0x0

    .line 73
    const-wide/16 v1, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/4 v5, 0x7

    .line 77
    const/4 v8, 0x0

    .line 78
    move/from16 p1, v0

    .line 80
    move-wide/from16 p2, v1

    .line 82
    move/from16 p0, v3

    .line 84
    move/from16 p4, v5

    .line 86
    move-object/from16 p5, v8

    .line 88
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 91
    move-result-object v14

    .line 92
    const/16 v16, 0x0

    .line 94
    const/16 v17, 0x0

    .line 96
    const/16 v19, 0x18

    .line 98
    const/16 v20, 0x0

    .line 100
    move-object/from16 v13, p7

    .line 102
    move/from16 v15, p8

    .line 104
    move-object/from16 v18, p9

    .line 106
    invoke-static/range {v12 .. v20}, Landroidx/compose/foundation/a2;->o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 109
    move-result-object v0

    .line 110
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 112
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 119
    move-result-object v1

    .line 120
    invoke-static {v4, v6}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 123
    move-result v2

    .line 124
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 127
    move-result-object v3

    .line 128
    invoke-static {v4, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v0

    .line 132
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 134
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 137
    move-result-object v7

    .line 138
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 141
    move-result-object v8

    .line 142
    if-eqz v8, :cond_5

    .line 144
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 147
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_2

    .line 153
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 156
    goto :goto_1

    .line 157
    :cond_2
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 160
    :goto_1
    invoke-static {v5, v4, v1, v4, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 163
    move-result-object v1

    .line 164
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 167
    move-result v3

    .line 168
    if-nez v3, :cond_3

    .line 170
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 173
    move-result-object v3

    .line 174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    move-result-object v7

    .line 178
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    move-result v3

    .line 182
    if-nez v3, :cond_4

    .line 184
    :cond_3
    invoke-static {v2, v4, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 187
    :cond_4
    invoke-static {v5, v4, v0, v6}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v1, p10

    .line 193
    invoke-static {v1, v4, v0}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_7

    .line 199
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 202
    goto :goto_2

    .line 203
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 206
    const/4 v0, 0x0

    .line 207
    throw v0

    .line 208
    :cond_6
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 211
    :cond_7
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    return-object v0
.end method

.method private static final r(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    move-object/from16 v1, p0

    .line 9
    move-object/from16 v2, p1

    .line 11
    move/from16 v3, p2

    .line 13
    move-object/from16 v4, p3

    .line 15
    move-wide/from16 v5, p4

    .line 17
    move-wide/from16 v7, p6

    .line 19
    move-object/from16 v9, p8

    .line 21
    move/from16 v10, p9

    .line 23
    move-object/from16 v11, p10

    .line 25
    move-object/from16 v12, p11

    .line 27
    move/from16 v15, p13

    .line 29
    move-object/from16 v13, p14

    .line 31
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/il;->k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object v0
.end method

.method private static final s(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 21
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4789
        key = 0x6d1b00de
        startOffset = 0x4394
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p12

    .line 3
    move/from16 v0, p13

    .line 5
    and-int/lit8 v1, v0, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    move v1, v7

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v6

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 17
    invoke-interface {v4, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_6

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    const-string v1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:327)"

    .line 31
    const v2, 0x6d1b00de

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v2, v0, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    invoke-static/range {p0 .. p0}, Landroidx/compose/material/ec;->h(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v8

    .line 42
    invoke-static {}, Landroidx/compose/material/fa;->h()Landroidx/compose/runtime/g6;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    move-object v2, v0

    .line 51
    check-cast v2, Landroidx/compose/material/ca;

    .line 53
    const/4 v5, 0x0

    .line 54
    move-wide/from16 v0, p2

    .line 56
    move/from16 v3, p4

    .line 58
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/il;->x(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J

    .line 61
    move-result-wide v10

    .line 62
    move-object/from16 v9, p1

    .line 64
    move-object/from16 v12, p5

    .line 66
    move/from16 v13, p6

    .line 68
    invoke-static/range {v8 .. v13}, Landroidx/compose/material/il;->w(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;

    .line 71
    move-result-object v12

    .line 72
    const/4 v0, 0x0

    .line 73
    const-wide/16 v1, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/4 v5, 0x7

    .line 77
    const/4 v8, 0x0

    .line 78
    move/from16 p1, v0

    .line 80
    move-wide/from16 p2, v1

    .line 82
    move/from16 p0, v3

    .line 84
    move/from16 p4, v5

    .line 86
    move-object/from16 p5, v8

    .line 88
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 91
    move-result-object v15

    .line 92
    const/16 v20, 0x0

    .line 94
    const/16 v17, 0x0

    .line 96
    const/16 v19, 0x10

    .line 98
    move/from16 v13, p7

    .line 100
    move-object/from16 v14, p8

    .line 102
    move/from16 v16, p9

    .line 104
    move-object/from16 v18, p10

    .line 106
    invoke-static/range {v12 .. v20}, Landroidx/compose/foundation/selection/e;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 109
    move-result-object v0

    .line 110
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 112
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 119
    move-result-object v1

    .line 120
    invoke-static {v4, v6}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 123
    move-result v2

    .line 124
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 127
    move-result-object v3

    .line 128
    invoke-static {v4, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v0

    .line 132
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 134
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 137
    move-result-object v7

    .line 138
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 141
    move-result-object v8

    .line 142
    if-eqz v8, :cond_5

    .line 144
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 147
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_2

    .line 153
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 156
    goto :goto_1

    .line 157
    :cond_2
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 160
    :goto_1
    invoke-static {v5, v4, v1, v4, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 163
    move-result-object v1

    .line 164
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 167
    move-result v3

    .line 168
    if-nez v3, :cond_3

    .line 170
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 173
    move-result-object v3

    .line 174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    move-result-object v7

    .line 178
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    move-result v3

    .line 182
    if-nez v3, :cond_4

    .line 184
    :cond_3
    invoke-static {v2, v4, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 187
    :cond_4
    invoke-static {v5, v4, v0, v6}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v1, p11

    .line 193
    invoke-static {v1, v4, v0}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_7

    .line 199
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 202
    goto :goto_2

    .line 203
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 206
    const/4 v0, 0x0

    .line 207
    throw v0

    .line 208
    :cond_6
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 211
    :cond_7
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    return-object v0
.end method

.method private static final t(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-wide/from16 v6, p5

    .line 23
    move-wide/from16 v8, p7

    .line 25
    move-object/from16 v10, p9

    .line 27
    move/from16 v11, p10

    .line 29
    move-object/from16 v12, p11

    .line 31
    move-object/from16 v13, p12

    .line 33
    move/from16 v17, p15

    .line 35
    move-object/from16 v14, p16

    .line 37
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/il;->l(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final u(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 21
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5f97
        key = 0x6537e73d
        startOffset = 0x5b98
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v4, p12

    .line 3
    move/from16 v0, p13

    .line 5
    and-int/lit8 v1, v0, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    move v1, v7

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v6

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 17
    invoke-interface {v4, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_6

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    const-string v1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:440)"

    .line 31
    const v2, 0x6537e73d

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v2, v0, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    invoke-static/range {p0 .. p0}, Landroidx/compose/material/ec;->h(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object v8

    .line 42
    invoke-static {}, Landroidx/compose/material/fa;->h()Landroidx/compose/runtime/g6;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    move-object v2, v0

    .line 51
    check-cast v2, Landroidx/compose/material/ca;

    .line 53
    const/4 v5, 0x0

    .line 54
    move-wide/from16 v0, p2

    .line 56
    move/from16 v3, p4

    .line 58
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/il;->x(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J

    .line 61
    move-result-wide v10

    .line 62
    move-object/from16 v9, p1

    .line 64
    move-object/from16 v12, p5

    .line 66
    move/from16 v13, p6

    .line 68
    invoke-static/range {v8 .. v13}, Landroidx/compose/material/il;->w(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;

    .line 71
    move-result-object v12

    .line 72
    const/4 v0, 0x0

    .line 73
    const-wide/16 v1, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/4 v5, 0x7

    .line 77
    const/4 v8, 0x0

    .line 78
    move/from16 p1, v0

    .line 80
    move-wide/from16 p2, v1

    .line 82
    move/from16 p0, v3

    .line 84
    move/from16 p4, v5

    .line 86
    move-object/from16 p5, v8

    .line 88
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 91
    move-result-object v15

    .line 92
    const/16 v20, 0x0

    .line 94
    const/16 v17, 0x0

    .line 96
    const/16 v19, 0x10

    .line 98
    move/from16 v13, p7

    .line 100
    move-object/from16 v14, p8

    .line 102
    move/from16 v16, p9

    .line 104
    move-object/from16 v18, p10

    .line 106
    invoke-static/range {v12 .. v20}, Landroidx/compose/foundation/selection/j;->d(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 109
    move-result-object v0

    .line 110
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 112
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 119
    move-result-object v1

    .line 120
    invoke-static {v4, v6}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 123
    move-result v2

    .line 124
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 127
    move-result-object v3

    .line 128
    invoke-static {v4, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v0

    .line 132
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 134
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 137
    move-result-object v7

    .line 138
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 141
    move-result-object v8

    .line 142
    if-eqz v8, :cond_5

    .line 144
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->A()V

    .line 147
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 150
    move-result v8

    .line 151
    if-eqz v8, :cond_2

    .line 153
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 156
    goto :goto_1

    .line 157
    :cond_2
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->v()V

    .line 160
    :goto_1
    invoke-static {v5, v4, v1, v4, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 163
    move-result-object v1

    .line 164
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->Y()Z

    .line 167
    move-result v3

    .line 168
    if-nez v3, :cond_3

    .line 170
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 173
    move-result-object v3

    .line 174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    move-result-object v7

    .line 178
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    move-result v3

    .line 182
    if-nez v3, :cond_4

    .line 184
    :cond_3
    invoke-static {v2, v4, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 187
    :cond_4
    invoke-static {v5, v4, v0, v6}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v1, p11

    .line 193
    invoke-static {v1, v4, v0}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_7

    .line 199
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 202
    goto :goto_2

    .line 203
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 206
    const/4 v0, 0x0

    .line 207
    throw v0

    .line 208
    :cond_6
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 211
    :cond_7
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    return-object v0
.end method

.method private static final v(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-wide/from16 v6, p5

    .line 23
    move-wide/from16 v8, p7

    .line 25
    move-object/from16 v10, p9

    .line 27
    move/from16 v11, p10

    .line 29
    move-object/from16 v12, p11

    .line 31
    move-object/from16 v13, p12

    .line 33
    move/from16 v17, p15

    .line 35
    move-object/from16 v14, p16

    .line 37
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/il;->m(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final w(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;
    .locals 10

    .prologue
    .line 1
    const-wide/16 v4, 0x0

    .line 3
    const-wide/16 v6, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/16 v8, 0x18

    .line 8
    const/4 v9, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    move v1, p5

    .line 12
    invoke-static/range {v0 .. v9}, Landroidx/compose/ui/draw/f0;->h(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;ZJJILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 18
    if-eqz p4, :cond_0

    .line 20
    invoke-virtual {p4}, Landroidx/compose/foundation/l1;->d()F

    .line 23
    move-result p5

    .line 24
    invoke-virtual {p4}, Landroidx/compose/foundation/l1;->c()Landroidx/compose/ui/graphics/x1;

    .line 27
    move-result-object p4

    .line 28
    invoke-static {p1, p5, p4, v2}, Landroidx/compose/foundation/c1;->k(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 31
    move-result-object p1

    .line 32
    :cond_0
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0, p2, p3, v2}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, v2}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private static final x(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x622c
        key = 0x5d144bf8
        startOffset = 0x60ff
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:485)"

    .line 9
    const v1, 0x5d144bf8

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p5, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 18
    const/4 v1, 0x6

    .line 19
    invoke-virtual {v0, p4, v1}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/compose/material/a6;->n()J

    .line 26
    move-result-wide v0

    .line 27
    invoke-static {p0, p1, v0, v1}, Lkotlin/ULong;->o(JJ)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    if-eqz p2, :cond_1

    .line 35
    const v0, -0x43084136

    .line 38
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 41
    and-int/lit8 v0, p5, 0xe

    .line 43
    shr-int/lit8 v1, p5, 0x3

    .line 45
    and-int/lit8 v1, v1, 0x70

    .line 47
    or-int/2addr v0, v1

    .line 48
    shl-int/lit8 p5, p5, 0x3

    .line 50
    and-int/lit16 p5, p5, 0x380

    .line 52
    or-int v6, v0, p5

    .line 54
    move-wide v2, p0

    .line 55
    move-object v1, p2

    .line 56
    move v4, p3

    .line 57
    move-object v5, p4

    .line 58
    invoke-interface/range {v1 .. v6}, Landroidx/compose/material/ca;->a(JFLandroidx/compose/runtime/h0;I)J

    .line 61
    move-result-wide p0

    .line 62
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move-wide v2, p0

    .line 67
    move-object v5, p4

    .line 68
    const p0, -0x4307372b

    .line 71
    invoke-interface {v5, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 74
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->J()V

    .line 77
    move-wide p0, v2

    .line 78
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_2

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 87
    :cond_2
    return-wide p0
.end method
