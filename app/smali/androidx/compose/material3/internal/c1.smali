.class public final Landroidx/compose/material3/internal/c1;
.super Ljava/lang/Object;
.source "BasicTooltip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,462:1\n607#2:463\n604#2,6:464\n607#2:531\n604#2,6:532\n1282#3,3:470\n1285#3,3:474\n1282#3,6:477\n1282#3,6:525\n1282#3,3:538\n1285#3,3:542\n1282#3,6:586\n1282#3,6:592\n605#4:473\n605#4:541\n70#5:483\n66#5,10:484\n77#5:524\n70#5:545\n67#5,9:546\n77#5:585\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n79#6,6:555\n86#6,3:570\n89#6,2:579\n93#6:584\n347#7,9:500\n356#7,3:520\n347#7,9:561\n356#7,3:581\n4206#8,6:512\n4206#8,6:573\n66#9,5:598\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n105#1:463\n105#1:464,6\n148#1:531\n148#1:532,6\n105#1:470,3\n105#1:474,3\n106#1:477,6\n136#1:525,6\n148#1:538,3\n148#1:542,3\n174#1:586,6\n347#1:592,6\n105#1:473\n148#1:541\n113#1:483\n113#1:484,10\n113#1:524\n150#1:545\n150#1:546,9\n150#1:585\n113#1:494,6\n113#1:509,3\n113#1:518,2\n113#1:523\n150#1:555,6\n150#1:570,3\n150#1:579,2\n150#1:584\n113#1:500,9\n113#1:520,3\n150#1:561,9\n150#1:581,3\n113#1:512,6\n150#1:573,6\n136#1:598,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u007f\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aR\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u000e\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a`\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00122\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a3\u0010\u001f\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 \u001aA\u0010!\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000b2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002\u00a2\u0006\u0004\u0008!\u0010\"\u001a-\u0010\'\u001a\u00020\u00062\u0008\u0008\u0002\u0010#\u001a\u00020\u000b2\u0008\u0008\u0002\u0010$\u001a\u00020\u000b2\u0008\u0008\u0002\u0010&\u001a\u00020%H\u0001\u00a2\u0006\u0004\u0008\'\u0010(\u001a-\u0010)\u001a\u00020\u00062\u0008\u0008\u0002\u0010#\u001a\u00020\u000b2\u0008\u0008\u0002\u0010$\u001a\u00020\u000b2\u0008\u0008\u0002\u0010&\u001a\u00020%H\u0001\u00a2\u0006\u0004\u0008)\u0010*\u001a\u0015\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u000b0+H\u0003\u00a2\u0006\u0004\u0008,\u0010-\u00a8\u0006."
    }
    d2 = {
        "Landroidx/compose/ui/window/v;",
        "positionProvider",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "tooltip",
        "Landroidx/compose/material3/o90;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "onDismissRequest",
        "",
        "focusable",
        "enableUserInput",
        "hasAction",
        "content",
        "i",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/runtime/e5;",
        "forceKeyboardFocusable",
        "q",
        "(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "n",
        "(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "enabled",
        "v",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;)Landroidx/compose/ui/g0;",
        "",
        "label",
        "s",
        "(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;",
        "w",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;)Landroidx/compose/ui/g0;",
        "initialIsVisible",
        "isPersistent",
        "Landroidx/compose/foundation/a5;",
        "mutatorMutex",
        "y",
        "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;",
        "l",
        "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;",
        "Landroidx/compose/runtime/d9;",
        "z",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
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
        "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,462:1\n607#2:463\n604#2,6:464\n607#2:531\n604#2,6:532\n1282#3,3:470\n1285#3,3:474\n1282#3,6:477\n1282#3,6:525\n1282#3,3:538\n1285#3,3:542\n1282#3,6:586\n1282#3,6:592\n605#4:473\n605#4:541\n70#5:483\n66#5,10:484\n77#5:524\n70#5:545\n67#5,9:546\n77#5:585\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n79#6,6:555\n86#6,3:570\n89#6,2:579\n93#6:584\n347#7,9:500\n356#7,3:520\n347#7,9:561\n356#7,3:581\n4206#8,6:512\n4206#8,6:573\n66#9,5:598\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n105#1:463\n105#1:464,6\n148#1:531\n148#1:532,6\n105#1:470,3\n105#1:474,3\n106#1:477,6\n136#1:525,6\n148#1:538,3\n148#1:542,3\n174#1:586,6\n347#1:592,6\n105#1:473\n148#1:541\n113#1:483\n113#1:484,10\n113#1:524\n150#1:545\n150#1:546,9\n150#1:585\n113#1:494,6\n113#1:509,3\n113#1:518,2\n113#1:523\n150#1:555,6\n150#1:570,3\n150#1:579,2\n150#1:584\n113#1:500,9\n113#1:520,3\n150#1:561,9\n150#1:581,3\n113#1:512,6\n150#1:573,6\n136#1:598,5\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/o90;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/c1;->p(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/o90;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/internal/c1;->o(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/internal/c1;->u(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic d(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/internal/c1;->t(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/c1;->x(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/internal/c1;->k(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroidx/compose/material3/o90;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/material3/internal/c1$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/material3/internal/c1$a;-><init>(Landroidx/compose/material3/o90;)V

    .line 6
    return-object p1
.end method

.method public static synthetic h(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/internal/c1;->r(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final i(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/o90;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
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
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/o90;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;ZZZ",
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
    move-object/from16 v1, p2

    move/from16 v10, p10

    move/from16 v11, p11

    const v0, -0x48d45f10

    move-object/from16 v2, p9

    .line 1
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v6

    and-int/lit8 v2, v11, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, v10, 0x6

    move v4, v2

    move-object/from16 v2, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v10, 0x6

    if-nez v2, :cond_2

    move-object/from16 v2, p0

    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_0

    :cond_1
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v10

    goto :goto_1

    :cond_2
    move-object/from16 v2, p0

    move v4, v10

    :goto_1
    and-int/lit8 v5, v11, 0x2

    if-eqz v5, :cond_4

    or-int/lit8 v4, v4, 0x30

    :cond_3
    move-object/from16 v5, p1

    goto :goto_3

    :cond_4
    and-int/lit8 v5, v10, 0x30

    if-nez v5, :cond_3

    move-object/from16 v5, p1

    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    const/16 v7, 0x20

    goto :goto_2

    :cond_5
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v4, v7

    :goto_3
    and-int/lit8 v7, v11, 0x4

    if-eqz v7, :cond_6

    or-int/lit16 v4, v4, 0x180

    goto :goto_6

    :cond_6
    and-int/lit16 v7, v10, 0x180

    if-nez v7, :cond_9

    and-int/lit16 v7, v10, 0x200

    if-nez v7, :cond_7

    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v7

    goto :goto_4

    :cond_7
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v7

    :goto_4
    if-eqz v7, :cond_8

    const/16 v7, 0x100

    goto :goto_5

    :cond_8
    const/16 v7, 0x80

    :goto_5
    or-int/2addr v4, v7

    :cond_9
    :goto_6
    and-int/lit8 v7, v11, 0x8

    if-eqz v7, :cond_b

    or-int/lit16 v4, v4, 0xc00

    :cond_a
    move-object/from16 v8, p3

    goto :goto_8

    :cond_b
    and-int/lit16 v8, v10, 0xc00

    if-nez v8, :cond_a

    move-object/from16 v8, p3

    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_c

    const/16 v12, 0x800

    goto :goto_7

    :cond_c
    const/16 v12, 0x400

    :goto_7
    or-int/2addr v4, v12

    :goto_8
    and-int/lit8 v12, v11, 0x10

    if-eqz v12, :cond_e

    or-int/lit16 v4, v4, 0x6000

    :cond_d
    move-object/from16 v13, p4

    goto :goto_a

    :cond_e
    and-int/lit16 v13, v10, 0x6000

    if-nez v13, :cond_d

    move-object/from16 v13, p4

    invoke-interface {v6, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_f

    const/16 v14, 0x4000

    goto :goto_9

    :cond_f
    const/16 v14, 0x2000

    :goto_9
    or-int/2addr v4, v14

    :goto_a
    and-int/lit8 v14, v11, 0x20

    const/high16 v15, 0x30000

    if-eqz v14, :cond_10

    or-int/2addr v4, v15

    move/from16 p9, v15

    move/from16 v15, p5

    goto :goto_c

    :cond_10
    and-int v16, v10, v15

    move/from16 p9, v15

    move/from16 v15, p5

    if-nez v16, :cond_12

    invoke-interface {v6, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x20000

    goto :goto_b

    :cond_11
    const/high16 v16, 0x10000

    :goto_b
    or-int v4, v4, v16

    :cond_12
    :goto_c
    and-int/lit8 v16, v11, 0x40

    const/high16 v17, 0x180000

    if-eqz v16, :cond_13

    or-int v4, v4, v17

    move/from16 v9, p6

    goto :goto_e

    :cond_13
    and-int v17, v10, v17

    move/from16 v9, p6

    if-nez v17, :cond_15

    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v18

    if-eqz v18, :cond_14

    const/high16 v18, 0x100000

    goto :goto_d

    :cond_14
    const/high16 v18, 0x80000

    :goto_d
    or-int v4, v4, v18

    :cond_15
    :goto_e
    and-int/lit16 v3, v11, 0x80

    const/high16 v19, 0xc00000

    if-eqz v3, :cond_16

    or-int v4, v4, v19

    move/from16 v0, p7

    goto :goto_10

    :cond_16
    and-int v19, v10, v19

    move/from16 v0, p7

    if-nez v19, :cond_18

    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v20

    if-eqz v20, :cond_17

    const/high16 v20, 0x800000

    goto :goto_f

    :cond_17
    const/high16 v20, 0x400000

    :goto_f
    or-int v4, v4, v20

    :cond_18
    :goto_10
    and-int/lit16 v0, v11, 0x100

    const/high16 v20, 0x6000000

    if-eqz v0, :cond_1a

    or-int v4, v4, v20

    :cond_19
    move-object/from16 v0, p8

    goto :goto_12

    :cond_1a
    and-int v0, v10, v20

    if-nez v0, :cond_19

    move-object/from16 v0, p8

    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_1b

    const/high16 v20, 0x4000000

    goto :goto_11

    :cond_1b
    const/high16 v20, 0x2000000

    :goto_11
    or-int v4, v4, v20

    :goto_12
    const v20, 0x2492493

    and-int v0, v4, v20

    const/16 v20, 0x1

    const v1, 0x2492492

    const/4 v9, 0x0

    if-eq v0, v1, :cond_1c

    move/from16 v0, v20

    goto :goto_13

    :cond_1c
    move v0, v9

    :goto_13
    and-int/lit8 v1, v4, 0x1

    invoke-interface {v6, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_33

    if-eqz v7, :cond_1d

    .line 2
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object/from16 v21, v0

    goto :goto_14

    :cond_1d
    move-object/from16 v21, v8

    :goto_14
    const/4 v0, 0x0

    if-eqz v12, :cond_1e

    move-object v2, v0

    goto :goto_15

    :cond_1e
    move-object v2, v13

    :goto_15
    if-eqz v14, :cond_1f

    move v15, v9

    :cond_1f
    if-eqz v16, :cond_20

    move/from16 v12, v20

    goto :goto_16

    :cond_20
    move/from16 v12, p6

    :goto_16
    if-eqz v3, :cond_21

    move v13, v9

    goto :goto_17

    :cond_21
    move/from16 v13, p7

    .line 3
    :goto_17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_22

    const/4 v1, -0x1

    const-string v3, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)"

    const v7, -0x48d45f10

    invoke-static {v7, v4, v1, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 4
    :cond_22
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v1

    .line 5
    sget-object v14, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v3

    if-ne v1, v3, :cond_23

    .line 6
    sget-object v1, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 7
    invoke-static {v1, v6}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    move-result-object v1

    .line 8
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 9
    :cond_23
    move-object v3, v1

    check-cast v3, Lkotlinx/coroutines/r0;

    .line 10
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v1

    .line 11
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v7

    if-ne v1, v7, :cond_24

    .line 12
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v7, 0x2

    invoke-static {v1, v0, v7, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object v1

    .line 13
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 14
    :cond_24
    check-cast v1, Landroidx/compose/runtime/e5;

    if-eqz v13, :cond_26

    .line 15
    invoke-static {v6, v9}, Landroidx/compose/material3/internal/c1;->z(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v7

    check-cast v7, Landroidx/compose/material3/internal/x2;

    .line 16
    invoke-virtual {v7}, Landroidx/compose/material3/internal/x2;->Y()Ljava/lang/Boolean;

    move-result-object v7

    .line 17
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-nez v7, :cond_25

    .line 18
    invoke-interface {v1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_26

    :cond_25
    move/from16 v7, v20

    goto :goto_18

    :cond_26
    move v7, v9

    .line 19
    :goto_18
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 20
    sget-object v16, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    move-object/from16 p3, v0

    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    move-result-object v0

    .line 21
    invoke-static {v0, v9}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    move-result-object v0

    move-object/from16 p4, v1

    .line 22
    invoke-static {v6, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v1

    .line 23
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v9

    .line 24
    invoke-static {v6, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v8

    move-object/from16 v18, v2

    .line 25
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    move-object/from16 p5, v3

    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v3

    .line 26
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v19

    if-eqz v19, :cond_32

    .line 27
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->A()V

    .line 28
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v19

    if-eqz v19, :cond_27

    .line 29
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_19

    .line 30
    :cond_27
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->v()V

    .line 31
    :goto_19
    invoke-static {v2, v6, v0, v6, v9}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 32
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v3

    if-nez v3, :cond_28

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_29

    .line 33
    :cond_28
    invoke-static {v1, v6, v1, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 34
    :cond_29
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v6, v8, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    invoke-interface/range {p2 .. p2}, Landroidx/compose/material3/o90;->isVisible()Z

    move-result v0

    if-eqz v0, :cond_2c

    const v0, -0x70ba143f

    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    if-nez v15, :cond_2b

    if-eqz v7, :cond_2a

    goto :goto_1a

    :cond_2a
    move v0, v4

    const/4 v4, 0x0

    goto :goto_1b

    :cond_2b
    :goto_1a
    move v0, v4

    move/from16 v4, v20

    :goto_1b
    and-int/lit8 v1, v0, 0xe

    or-int v1, v1, p9

    shr-int/lit8 v2, v0, 0x3

    and-int/lit8 v2, v2, 0x70

    or-int/2addr v1, v2

    shr-int/lit8 v2, v0, 0x6

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v1, v2

    shl-int/lit8 v2, v0, 0xf

    const/high16 v3, 0x380000

    and-int/2addr v2, v3

    or-int v8, v1, v2

    move-object/from16 v1, p2

    move-object/from16 v3, p5

    move v9, v0

    move-object v7, v6

    move-object/from16 v2, v18

    move-object/from16 v0, p0

    move-object v6, v5

    move-object/from16 v5, p4

    .line 36
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/internal/c1;->n(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    move-object v6, v7

    .line 37
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_1c

    :cond_2c
    move-object/from16 v5, p4

    move v9, v4

    const v0, -0x70b44974

    .line 38
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    :goto_1c
    shr-int/lit8 v0, v9, 0x12

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    shr-int/lit8 v1, v9, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    shr-int/lit8 v1, v9, 0xc

    and-int/lit16 v1, v1, 0x1c00

    or-int/2addr v0, v1

    const v1, 0xe000

    shl-int/lit8 v2, v9, 0x3

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shr-int/lit8 v1, v9, 0x9

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    or-int v7, v0, v1

    const/4 v8, 0x0

    move-object/from16 v1, p2

    move-object v2, v5

    move v0, v12

    move v3, v13

    move-object/from16 v4, v21

    move-object/from16 v5, p8

    .line 39
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/internal/c1;->q(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 40
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    and-int/lit16 v2, v9, 0x380

    const/16 v5, 0x100

    if-eq v2, v5, :cond_2e

    and-int/lit16 v2, v9, 0x200

    if-eqz v2, :cond_2d

    .line 41
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2d

    goto :goto_1d

    :cond_2d
    const/16 v20, 0x0

    .line 42
    :cond_2e
    :goto_1d
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v2

    if-nez v20, :cond_2f

    .line 43
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v5

    if-ne v2, v5, :cond_30

    .line 44
    :cond_2f
    new-instance v2, Landroidx/compose/material3/internal/w0;

    invoke-direct {v2, v1}, Landroidx/compose/material3/internal/w0;-><init>(Landroidx/compose/material3/o90;)V

    .line 45
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 46
    :cond_30
    check-cast v2, Lkotlin/jvm/functions/Function1;

    shr-int/lit8 v5, v9, 0x6

    and-int/lit8 v5, v5, 0xe

    invoke-static {v1, v2, v6, v5}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_31
    move v7, v0

    move v8, v3

    move-object/from16 v5, v18

    :goto_1e
    move-object v0, v6

    move v6, v15

    goto :goto_1f

    .line 47
    :cond_32
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    throw p3

    :cond_33
    move-object/from16 v1, p2

    .line 48
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    move/from16 v7, p6

    move-object v4, v8

    move-object v5, v13

    move/from16 v8, p7

    goto :goto_1e

    .line 49
    :goto_1f
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v12

    if-eqz v12, :cond_34

    new-instance v0, Landroidx/compose/material3/internal/x0;

    move-object/from16 v2, p1

    move-object/from16 v9, p8

    move-object v3, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/internal/x0;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;II)V

    check-cast v12, Landroidx/compose/runtime/m6;

    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_34
    return-void
.end method

.method private static final j(Landroidx/compose/material3/o90;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/material3/internal/c1$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/material3/internal/c1$a;-><init>(Landroidx/compose/material3/o90;)V

    .line 6
    return-object p1
.end method

.method private static final k(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move/from16 v7, p6

    .line 18
    move/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/internal/c1;->i(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static final l(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;
    .locals 1
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/e1;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/material3/internal/e1;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 6
    return-object v0
.end method

.method public static m(ZZLandroidx/compose/foundation/a5;ILjava/lang/Object;)Landroidx/compose/material3/o90;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p3, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p1, 0x1

    .line 11
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 13
    if-eqz p3, :cond_2

    .line 15
    sget-object p2, Landroidx/compose/material3/internal/t0;->a:Landroidx/compose/material3/internal/t0;

    .line 17
    invoke-virtual {p2}, Landroidx/compose/material3/internal/t0;->a()Landroidx/compose/foundation/a5;

    .line 20
    move-result-object p2

    .line 21
    :cond_2
    new-instance p3, Landroidx/compose/material3/internal/e1;

    .line 23
    invoke-direct {p3, p0, p1, p2}, Landroidx/compose/material3/internal/e1;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 26
    return-object p3
.end method

.method private static final n(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 21
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Landroidx/compose/material3/o90;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Z",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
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
    move-object/from16 v2, p1

    .line 3
    move-object/from16 v3, p2

    .line 5
    move-object/from16 v4, p3

    .line 7
    move-object/from16 v6, p5

    .line 9
    move-object/from16 v7, p6

    .line 11
    move/from16 v8, p8

    .line 13
    const v0, -0x5443a8da

    .line 16
    move-object/from16 v1, p7

    .line 18
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v13

    .line 22
    and-int/lit8 v1, v8, 0x6

    .line 24
    move-object/from16 v9, p0

    .line 26
    if-nez v1, :cond_1

    .line 28
    invoke-interface {v13, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 34
    const/4 v1, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v1, 0x2

    .line 37
    :goto_0
    or-int/2addr v1, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v1, v8

    .line 40
    :goto_1
    and-int/lit8 v5, v8, 0x30

    .line 42
    const/16 v10, 0x20

    .line 44
    if-nez v5, :cond_4

    .line 46
    and-int/lit8 v5, v8, 0x40

    .line 48
    if-nez v5, :cond_2

    .line 50
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 53
    move-result v5

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 58
    move-result v5

    .line 59
    :goto_2
    if-eqz v5, :cond_3

    .line 61
    move v5, v10

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v5, 0x10

    .line 65
    :goto_3
    or-int/2addr v1, v5

    .line 66
    :cond_4
    and-int/lit16 v5, v8, 0x180

    .line 68
    const/16 v11, 0x100

    .line 70
    if-nez v5, :cond_6

    .line 72
    invoke-interface {v13, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_5

    .line 78
    move v5, v11

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    const/16 v5, 0x80

    .line 82
    :goto_4
    or-int/2addr v1, v5

    .line 83
    :cond_6
    and-int/lit16 v5, v8, 0xc00

    .line 85
    if-nez v5, :cond_8

    .line 87
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_7

    .line 93
    const/16 v5, 0x800

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    const/16 v5, 0x400

    .line 98
    :goto_5
    or-int/2addr v1, v5

    .line 99
    :cond_8
    and-int/lit16 v5, v8, 0x6000

    .line 101
    move/from16 v15, p4

    .line 103
    if-nez v5, :cond_a

    .line 105
    invoke-interface {v13, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 108
    move-result v5

    .line 109
    if-eqz v5, :cond_9

    .line 111
    const/16 v5, 0x4000

    .line 113
    goto :goto_6

    .line 114
    :cond_9
    const/16 v5, 0x2000

    .line 116
    :goto_6
    or-int/2addr v1, v5

    .line 117
    :cond_a
    const/high16 v5, 0x30000

    .line 119
    and-int/2addr v5, v8

    .line 120
    const/high16 v12, 0x20000

    .line 122
    if-nez v5, :cond_c

    .line 124
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 127
    move-result v5

    .line 128
    if-eqz v5, :cond_b

    .line 130
    move v5, v12

    .line 131
    goto :goto_7

    .line 132
    :cond_b
    const/high16 v5, 0x10000

    .line 134
    :goto_7
    or-int/2addr v1, v5

    .line 135
    :cond_c
    const/high16 v5, 0x180000

    .line 137
    and-int/2addr v5, v8

    .line 138
    if-nez v5, :cond_e

    .line 140
    invoke-interface {v13, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 143
    move-result v5

    .line 144
    if-eqz v5, :cond_d

    .line 146
    const/high16 v5, 0x100000

    .line 148
    goto :goto_8

    .line 149
    :cond_d
    const/high16 v5, 0x80000

    .line 151
    :goto_8
    or-int/2addr v1, v5

    .line 152
    :cond_e
    const v5, 0x92493

    .line 155
    and-int/2addr v5, v1

    .line 156
    const v14, 0x92492

    .line 159
    const/16 v16, 0x0

    .line 161
    if-eq v5, v14, :cond_f

    .line 163
    const/4 v5, 0x1

    .line 164
    goto :goto_9

    .line 165
    :cond_f
    move/from16 v5, v16

    .line 167
    :goto_9
    and-int/lit8 v14, v1, 0x1

    .line 169
    invoke-interface {v13, v5, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_17

    .line 175
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 178
    move-result v5

    .line 179
    if-eqz v5, :cond_10

    .line 181
    const/4 v5, -0x1

    .line 182
    const-string v14, "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.kt:169)"

    .line 184
    invoke-static {v0, v1, v5, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 187
    :cond_10
    sget-object v0, Landroidx/compose/material3/internal/f1;->a:Landroidx/compose/material3/internal/f1;

    .line 189
    const/4 v5, 0x6

    .line 190
    invoke-virtual {v0, v13, v5}, Landroidx/compose/material3/internal/f1;->a(Landroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 193
    move-result-object v0

    .line 194
    and-int/lit16 v5, v1, 0x380

    .line 196
    if-ne v5, v11, :cond_11

    .line 198
    const/4 v5, 0x1

    .line 199
    goto :goto_a

    .line 200
    :cond_11
    move/from16 v5, v16

    .line 202
    :goto_a
    and-int/lit8 v11, v1, 0x70

    .line 204
    if-eq v11, v10, :cond_13

    .line 206
    and-int/lit8 v10, v1, 0x40

    .line 208
    if-eqz v10, :cond_12

    .line 210
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 213
    move-result v10

    .line 214
    if-eqz v10, :cond_12

    .line 216
    goto :goto_b

    .line 217
    :cond_12
    move/from16 v10, v16

    .line 219
    goto :goto_c

    .line 220
    :cond_13
    :goto_b
    const/4 v10, 0x1

    .line 221
    :goto_c
    or-int/2addr v5, v10

    .line 222
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 225
    move-result v10

    .line 226
    or-int/2addr v5, v10

    .line 227
    const/high16 v10, 0x70000

    .line 229
    and-int/2addr v10, v1

    .line 230
    if-ne v10, v12, :cond_14

    .line 232
    const/16 v16, 0x1

    .line 234
    :cond_14
    or-int v5, v5, v16

    .line 236
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 239
    move-result-object v10

    .line 240
    if-nez v5, :cond_15

    .line 242
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 244
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 247
    move-result-object v5

    .line 248
    if-ne v10, v5, :cond_16

    .line 250
    :cond_15
    new-instance v10, Landroidx/compose/material3/internal/u0;

    .line 252
    invoke-direct {v10, v3, v2, v4, v6}, Landroidx/compose/material3/internal/u0;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/o90;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;)V

    .line 255
    invoke-interface {v13, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 258
    :cond_16
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 260
    new-instance v11, Landroidx/compose/ui/window/w;

    .line 262
    const/16 v17, 0x0

    .line 264
    const/16 v18, 0x0

    .line 266
    const/16 v16, 0x0

    .line 268
    const/16 v19, 0xe

    .line 270
    const/16 v20, 0x0

    .line 272
    move-object v14, v11

    .line 273
    const/4 v5, 0x1

    .line 274
    invoke-direct/range {v14 .. v20}, Landroidx/compose/ui/window/w;-><init>(ZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 277
    new-instance v12, Landroidx/compose/material3/internal/c1$c;

    .line 279
    invoke-direct {v12, v0, v7}, Landroidx/compose/material3/internal/c1$c;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 282
    const/16 v0, 0x36

    .line 284
    const v14, -0x4cc0d43c

    .line 287
    invoke-static {v14, v5, v12, v13, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 290
    move-result-object v12

    .line 291
    and-int/lit8 v0, v1, 0xe

    .line 293
    or-int/lit16 v14, v0, 0xc00

    .line 295
    const/4 v15, 0x0

    .line 296
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 299
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 302
    move-result v0

    .line 303
    if-eqz v0, :cond_18

    .line 305
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 308
    goto :goto_d

    .line 309
    :cond_17
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 312
    :cond_18
    :goto_d
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 315
    move-result-object v9

    .line 316
    if-eqz v9, :cond_19

    .line 318
    new-instance v0, Landroidx/compose/material3/internal/v0;

    .line 320
    move-object/from16 v1, p0

    .line 322
    move/from16 v5, p4

    .line 324
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/internal/v0;-><init>(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;I)V

    .line 327
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 329
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 332
    :cond_19
    return-void
.end method

.method private static final o(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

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
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move-object/from16 v8, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/internal/c1;->n(Landroidx/compose/ui/window/v;Landroidx/compose/material3/o90;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final p(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/o90;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/material3/o90;->isVisible()Z

    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_1

    .line 9
    new-instance v3, Landroidx/compose/material3/internal/c1$b;

    .line 11
    const/4 p0, 0x0

    .line 12
    invoke-direct {v3, p1, p0}, Landroidx/compose/material3/internal/c1$b;-><init>(Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v4, 0x3

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v0, p2

    .line 20
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 23
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    invoke-interface {p3, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 32
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final q(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 14
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/material3/o90;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Landroidx/compose/ui/g0;",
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
    move-object/from16 v6, p5

    .line 3
    move/from16 v7, p7

    .line 5
    const v0, 0x6fa740c0

    .line 8
    move-object/from16 v3, p6

    .line 10
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v8

    .line 14
    and-int/lit8 v3, p8, 0x1

    .line 16
    if-eqz v3, :cond_0

    .line 18
    or-int/lit8 v3, v7, 0x6

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v3, v7, 0x6

    .line 23
    if-nez v3, :cond_2

    .line 25
    invoke-interface {v8, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    const/4 v3, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x2

    .line 34
    :goto_0
    or-int/2addr v3, v7

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move v3, v7

    .line 37
    :goto_1
    and-int/lit8 v4, p8, 0x2

    .line 39
    if-eqz v4, :cond_3

    .line 41
    or-int/lit8 v3, v3, 0x30

    .line 43
    goto :goto_4

    .line 44
    :cond_3
    and-int/lit8 v4, v7, 0x30

    .line 46
    if-nez v4, :cond_6

    .line 48
    and-int/lit8 v4, v7, 0x40

    .line 50
    if-nez v4, :cond_4

    .line 52
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 55
    move-result v4

    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 60
    move-result v4

    .line 61
    :goto_2
    if-eqz v4, :cond_5

    .line 63
    const/16 v4, 0x20

    .line 65
    goto :goto_3

    .line 66
    :cond_5
    const/16 v4, 0x10

    .line 68
    :goto_3
    or-int/2addr v3, v4

    .line 69
    :cond_6
    :goto_4
    and-int/lit8 v4, p8, 0x4

    .line 71
    if-eqz v4, :cond_7

    .line 73
    or-int/lit16 v3, v3, 0x180

    .line 75
    move-object/from16 v5, p2

    .line 77
    goto :goto_6

    .line 78
    :cond_7
    and-int/lit16 v4, v7, 0x180

    .line 80
    move-object/from16 v5, p2

    .line 82
    if-nez v4, :cond_9

    .line 84
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_8

    .line 90
    const/16 v4, 0x100

    .line 92
    goto :goto_5

    .line 93
    :cond_8
    const/16 v4, 0x80

    .line 95
    :goto_5
    or-int/2addr v3, v4

    .line 96
    :cond_9
    :goto_6
    and-int/lit8 v4, p8, 0x8

    .line 98
    if-eqz v4, :cond_b

    .line 100
    or-int/lit16 v3, v3, 0xc00

    .line 102
    :cond_a
    move/from16 v4, p3

    .line 104
    goto :goto_8

    .line 105
    :cond_b
    and-int/lit16 v4, v7, 0xc00

    .line 107
    if-nez v4, :cond_a

    .line 109
    move/from16 v4, p3

    .line 111
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 114
    move-result v9

    .line 115
    if-eqz v9, :cond_c

    .line 117
    const/16 v9, 0x800

    .line 119
    goto :goto_7

    .line 120
    :cond_c
    const/16 v9, 0x400

    .line 122
    :goto_7
    or-int/2addr v3, v9

    .line 123
    :goto_8
    and-int/lit8 v9, p8, 0x10

    .line 125
    if-eqz v9, :cond_e

    .line 127
    or-int/lit16 v3, v3, 0x6000

    .line 129
    :cond_d
    move-object/from16 v10, p4

    .line 131
    goto :goto_a

    .line 132
    :cond_e
    and-int/lit16 v10, v7, 0x6000

    .line 134
    if-nez v10, :cond_d

    .line 136
    move-object/from16 v10, p4

    .line 138
    invoke-interface {v8, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 141
    move-result v11

    .line 142
    if-eqz v11, :cond_f

    .line 144
    const/16 v11, 0x4000

    .line 146
    goto :goto_9

    .line 147
    :cond_f
    const/16 v11, 0x2000

    .line 149
    :goto_9
    or-int/2addr v3, v11

    .line 150
    :goto_a
    and-int/lit8 v11, p8, 0x20

    .line 152
    const/high16 v12, 0x30000

    .line 154
    if-eqz v11, :cond_11

    .line 156
    or-int/2addr v3, v12

    .line 157
    :cond_10
    :goto_b
    move v11, v3

    .line 158
    goto :goto_d

    .line 159
    :cond_11
    and-int v11, v7, v12

    .line 161
    if-nez v11, :cond_10

    .line 163
    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 166
    move-result v11

    .line 167
    if-eqz v11, :cond_12

    .line 169
    const/high16 v11, 0x20000

    .line 171
    goto :goto_c

    .line 172
    :cond_12
    const/high16 v11, 0x10000

    .line 174
    :goto_c
    or-int/2addr v3, v11

    .line 175
    goto :goto_b

    .line 176
    :goto_d
    const v3, 0x12493

    .line 179
    and-int/2addr v3, v11

    .line 180
    const v12, 0x12492

    .line 183
    const/4 v13, 0x0

    .line 184
    if-eq v3, v12, :cond_13

    .line 186
    const/4 v3, 0x1

    .line 187
    goto :goto_e

    .line 188
    :cond_13
    move v3, v13

    .line 189
    :goto_e
    and-int/lit8 v12, v11, 0x1

    .line 191
    invoke-interface {v8, v3, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 194
    move-result v3

    .line 195
    if-eqz v3, :cond_1c

    .line 197
    if-eqz v9, :cond_14

    .line 199
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 201
    move-object v10, v3

    .line 202
    :cond_14
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 205
    move-result v3

    .line 206
    if-eqz v3, :cond_15

    .line 208
    const/4 v3, -0x1

    .line 209
    const-string v9, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)"

    .line 211
    invoke-static {v0, v11, v3, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 214
    :cond_15
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 217
    move-result-object v0

    .line 218
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 220
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 223
    move-result-object v3

    .line 224
    if-ne v0, v3, :cond_16

    .line 226
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 228
    invoke-static {v0, v8}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 231
    move-result-object v0

    .line 232
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 235
    :cond_16
    move-object v3, v0

    .line 236
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 238
    sget-object v0, Landroidx/compose/material3/internal/f1;->a:Landroidx/compose/material3/internal/f1;

    .line 240
    const/4 v9, 0x6

    .line 241
    invoke-virtual {v0, v8, v9}, Landroidx/compose/material3/internal/f1;->b(Landroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 244
    move-result-object v0

    .line 245
    invoke-static {v10, p0, p1}, Landroidx/compose/material3/internal/c1;->v(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;)Landroidx/compose/ui/g0;

    .line 248
    move-result-object v9

    .line 249
    invoke-static {v9, v0, p0, p1, v3}, Landroidx/compose/material3/internal/c1;->s(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;

    .line 252
    move-result-object v0

    .line 253
    move v1, p0

    .line 254
    move-object v2, p1

    .line 255
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/internal/c1;->w(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;)Landroidx/compose/ui/g0;

    .line 258
    move-result-object v0

    .line 259
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 261
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 264
    move-result-object v1

    .line 265
    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 268
    move-result-object v1

    .line 269
    invoke-static {v8, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 272
    move-result v2

    .line 273
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 276
    move-result-object v3

    .line 277
    invoke-static {v8, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 280
    move-result-object v0

    .line 281
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 283
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 286
    move-result-object v5

    .line 287
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 290
    move-result-object v9

    .line 291
    if-eqz v9, :cond_1b

    .line 293
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->A()V

    .line 296
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    .line 299
    move-result v9

    .line 300
    if-eqz v9, :cond_17

    .line 302
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 305
    goto :goto_f

    .line 306
    :cond_17
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->v()V

    .line 309
    :goto_f
    invoke-static {v4, v8, v1, v8, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    .line 316
    move-result v3

    .line 317
    if-nez v3, :cond_18

    .line 319
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 322
    move-result-object v3

    .line 323
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    move-result-object v5

    .line 327
    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 330
    move-result v3

    .line 331
    if-nez v3, :cond_19

    .line 333
    :cond_18
    invoke-static {v2, v8, v2, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 336
    :cond_19
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 339
    move-result-object v1

    .line 340
    invoke-static {v8, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 343
    shr-int/lit8 v0, v11, 0xf

    .line 345
    and-int/lit8 v0, v0, 0xe

    .line 347
    invoke-static {v0, v6, v8}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_1a

    .line 353
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 356
    :cond_1a
    :goto_10
    move-object v5, v10

    .line 357
    goto :goto_11

    .line 358
    :cond_1b
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 361
    const/4 v0, 0x0

    .line 362
    throw v0

    .line 363
    :cond_1c
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 366
    goto :goto_10

    .line 367
    :goto_11
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 370
    move-result-object v9

    .line 371
    if-eqz v9, :cond_1d

    .line 373
    new-instance v0, Landroidx/compose/material3/internal/b1;

    .line 375
    move v1, p0

    .line 376
    move-object v2, p1

    .line 377
    move-object/from16 v3, p2

    .line 379
    move/from16 v4, p3

    .line 381
    move/from16 v8, p8

    .line 383
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/internal/b1;-><init>(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;II)V

    .line 386
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 388
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 391
    :cond_1d
    return-void
.end method

.method private static final r(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/internal/c1;->q(ZLandroidx/compose/material3/o90;Landroidx/compose/runtime/e5;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final s(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    new-instance p2, Landroidx/compose/material3/internal/z0;

    .line 5
    invoke-direct {p2, p1, p4, p3}, Landroidx/compose/material3/internal/z0;-><init>(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)V

    .line 8
    invoke-static {p0, p2}, Landroidx/compose/material3/internal/n1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    :cond_0
    return-object p0
.end method

.method private static final t(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/a1;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/material3/internal/a1;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)V

    .line 6
    invoke-static {p3, p0, v0}, Landroidx/compose/ui/semantics/h0;->b1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final u(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)Z
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/material3/internal/c1$d;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p1, v0}, Landroidx/compose/material3/internal/c1$d;-><init>(Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method private static final v(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    new-instance p1, Landroidx/compose/material3/internal/c1$e;

    .line 5
    invoke-direct {p1, p2}, Landroidx/compose/material3/internal/c1$e;-><init>(Landroidx/compose/material3/o90;)V

    .line 8
    invoke-static {p0, p2, p1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Landroidx/compose/material3/internal/c1$f;

    .line 14
    invoke-direct {p1, p2}, Landroidx/compose/material3/internal/c1$f;-><init>(Landroidx/compose/material3/o90;)V

    .line 17
    invoke-static {p0, p2, p1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    :cond_0
    return-object p0
.end method

.method private static final w(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/o90;Lkotlinx/coroutines/r0;ZLandroidx/compose/runtime/e5;)Landroidx/compose/ui/g0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/o90;",
            "Lkotlinx/coroutines/r0;",
            "Z",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    new-instance p1, Landroidx/compose/material3/internal/y0;

    .line 5
    invoke-direct {p1, p3, p2}, Landroidx/compose/material3/internal/y0;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;)V

    .line 8
    invoke-static {p0, p1}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Landroidx/compose/material3/internal/c1$h;

    .line 14
    invoke-direct {p1, p2, p5, p4}, Landroidx/compose/material3/internal/c1$h;-><init>(Landroidx/compose/material3/o90;Landroidx/compose/runtime/e5;Z)V

    .line 17
    invoke-static {p0, p1}, Landroidx/compose/ui/input/key/g;->b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    invoke-interface {p5, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 27
    return-object p0
.end method

.method private static final x(Lkotlinx/coroutines/r0;Landroidx/compose/material3/o90;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/material3/internal/c1$g;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p2, p1, v0}, Landroidx/compose/material3/internal/c1$g;-><init>(Landroidx/compose/ui/focus/v0;Landroidx/compose/material3/o90;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final y(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;
    .locals 4
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 12
    move p1, v2

    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 15
    if-eqz p5, :cond_2

    .line 17
    sget-object p2, Landroidx/compose/material3/internal/t0;->a:Landroidx/compose/material3/internal/t0;

    .line 19
    invoke-virtual {p2}, Landroidx/compose/material3/internal/t0;->a()Landroidx/compose/foundation/a5;

    .line 22
    move-result-object p2

    .line 23
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result p5

    .line 27
    if-eqz p5, :cond_3

    .line 29
    const-string p5, "androidx.compose.material3.internal.rememberBasicTooltipState (BasicTooltip.kt:346)"

    .line 31
    const v0, -0x5865a97b

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v0, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_3
    and-int/lit8 p5, p4, 0x70

    .line 40
    xor-int/lit8 p5, p5, 0x30

    .line 42
    const/16 v0, 0x20

    .line 44
    if-le p5, v0, :cond_4

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 49
    move-result p5

    .line 50
    if-nez p5, :cond_5

    .line 52
    :cond_4
    and-int/lit8 p5, p4, 0x30

    .line 54
    if-ne p5, v0, :cond_6

    .line 56
    :cond_5
    move p5, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_6
    move p5, v1

    .line 59
    :goto_0
    and-int/lit16 v0, p4, 0x380

    .line 61
    xor-int/lit16 v0, v0, 0x180

    .line 63
    const/16 v3, 0x100

    .line 65
    if-le v0, v3, :cond_7

    .line 67
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_8

    .line 73
    :cond_7
    and-int/lit16 p4, p4, 0x180

    .line 75
    if-ne p4, v3, :cond_9

    .line 77
    :cond_8
    move v1, v2

    .line 78
    :cond_9
    or-int p4, p5, v1

    .line 80
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 83
    move-result-object p5

    .line 84
    if-nez p4, :cond_a

    .line 86
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 88
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 91
    move-result-object p4

    .line 92
    if-ne p5, p4, :cond_b

    .line 94
    :cond_a
    new-instance p5, Landroidx/compose/material3/internal/e1;

    .line 96
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/material3/internal/e1;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 99
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 102
    :cond_b
    check-cast p5, Landroidx/compose/material3/internal/e1;

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_c

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 113
    :cond_c
    return-object p5
.end method

.method private static final z(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 9
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.internal.rememberTouchExplorationOrSwitchAccessServiceState (BasicTooltip.kt:456)"

    .line 10
    const v2, 0x74deaff6

    .line 13
    invoke-static {v2, p1, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/16 v7, 0x1b6

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x1

    .line 21
    const/4 v5, 0x0

    .line 22
    move-object v6, p0

    .line 23
    invoke-static/range {v3 .. v8}, Landroidx/compose/material3/internal/h;->n(ZZZLandroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p0
.end method
