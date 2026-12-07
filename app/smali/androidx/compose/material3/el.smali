.class public final Landroidx/compose/material3/el;
.super Ljava/lang/Object;
.source "ModalBottomSheet.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/el$n;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,557:1\n113#2:558\n113#2:609\n113#2:683\n113#2:684\n1282#3,6:559\n1282#3,3:572\n1285#3,3:576\n1282#3,6:579\n1282#3,6:585\n1282#3,6:591\n1282#3,6:597\n1282#3,6:603\n1282#3,6:611\n1282#3,6:617\n1282#3,6:623\n1282#3,6:629\n1282#3,6:635\n1282#3,6:647\n1282#3,6:655\n1282#3,6:661\n1282#3,6:667\n607#4:565\n604#4,6:566\n605#5:575\n186#6:610\n264#6:654\n57#7:641\n61#7:644\n61#7:679\n60#8:642\n70#8:645\n90#8:674\n90#8:676\n90#8:678\n70#8:680\n22#9:643\n22#9:646\n22#9:681\n635#10:653\n59#11:673\n59#11:675\n59#11:677\n85#12:682\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n*L\n132#1:558\n231#1:609\n554#1:683\n555#1:684\n145#1:559,6\n150#1:572,3\n150#1:576,3\n151#1:579,6\n162#1:585,6\n168#1:591,6\n173#1:597,6\n213#1:603,6\n285#1:611,6\n295#1:617,6\n332#1:623,6\n334#1:629,6\n339#1:635,6\n501#1:647,6\n526#1:655,6\n527#1:661,6\n538#1:667,6\n150#1:565\n150#1:566,6\n150#1:575\n274#1:610\n523#1:654\n439#1:641\n448#1:644\n341#1:679\n439#1:642\n448#1:645\n302#1:674\n306#1:676\n307#1:678\n341#1:680\n439#1:643\n448#1:646\n341#1:681\n517#1:653\n302#1:673\n306#1:675\n307#1:677\n519#1:682\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u00cb\u0001\u0010\u001c\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0011\u001a\u00020\r2\u0015\u0008\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00122\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000\u00a2\u0006\u0002\u0008\u00122\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u001aH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u00c1\u0001\u0010\u001e\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0011\u001a\u00020\r2\u0015\u0008\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00122\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000\u00a2\u0006\u0002\u0008\u00122\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u001aH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u00fa\u0001\u0010,\u001a\u00020\u0001*\u00020 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010&\u001a\u00020%2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\"\u00a2\u0006\u000c\u0008(\u0012\u0008\u0008)\u0012\u0004\u0008\u0008(*\u0012\u0004\u0012\u00020\u00010\u00182\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u00072\u0015\u0008\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00122\u0013\u0008\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000\u00a2\u0006\u0002\u0008\u00122\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u001aH\u0001\u00a2\u0006\u0004\u0008,\u0010-\u001a\u001b\u00100\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u00080\u00101\u001a\u001b\u00102\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u00082\u00101\u001a/\u00106\u001a\u00020\u00052\u0008\u0008\u0002\u00103\u001a\u00020\t2\u0014\u0008\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\t0\u0018H\u0007\u00a2\u0006\u0004\u00086\u00107\u001a5\u0010;\u001a\u00020\u00012\u0006\u00108\u001a\u00020\r2\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0003\u00a2\u0006\u0004\u0008;\u0010<\"\u0014\u0010?\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008=\u0010>\"\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010>\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010D\u00a8\u0006G\u00b2\u0006\u000c\u0010F\u001a\u00020\"8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/material3/sx;",
        "sheetState",
        "Landroidx/compose/ui/unit/i;",
        "sheetMaxWidth",
        "",
        "sheetGesturesEnabled",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "tonalElevation",
        "scrimColor",
        "Landroidx/compose/runtime/q;",
        "dragHandle",
        "Landroidx/compose/foundation/layout/qa;",
        "contentWindowInsets",
        "Landroidx/compose/material3/nl;",
        "properties",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "t",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "u",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/foundation/layout/h0;",
        "Landroidx/compose/animation/core/c;",
        "",
        "Landroidx/compose/animation/core/r;",
        "predictiveBackProgress",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "animateToDismiss",
        "Lkotlin/ParameterName;",
        "name",
        "velocity",
        "settleToDismiss",
        "v",
        "(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/ui/graphics/j3;",
        "progress",
        "U",
        "(Landroidx/compose/ui/graphics/j3;F)F",
        "V",
        "skipPartiallyExpanded",
        "Landroidx/compose/material3/ux;",
        "confirmValueChange",
        "W",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;",
        "color",
        "visible",
        "dismissEnabled",
        "K",
        "(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V",
        "a",
        "F",
        "PredictiveBackMaxScaleXDistance",
        "b",
        "PredictiveBackMaxScaleYDistance",
        "Landroidx/compose/ui/graphics/s5;",
        "c",
        "J",
        "PredictiveBackChildTransformOrigin",
        "alpha",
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
        "SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,557:1\n113#2:558\n113#2:609\n113#2:683\n113#2:684\n1282#3,6:559\n1282#3,3:572\n1285#3,3:576\n1282#3,6:579\n1282#3,6:585\n1282#3,6:591\n1282#3,6:597\n1282#3,6:603\n1282#3,6:611\n1282#3,6:617\n1282#3,6:623\n1282#3,6:629\n1282#3,6:635\n1282#3,6:647\n1282#3,6:655\n1282#3,6:661\n1282#3,6:667\n607#4:565\n604#4,6:566\n605#5:575\n186#6:610\n264#6:654\n57#7:641\n61#7:644\n61#7:679\n60#8:642\n70#8:645\n90#8:674\n90#8:676\n90#8:678\n70#8:680\n22#9:643\n22#9:646\n22#9:681\n635#10:653\n59#11:673\n59#11:675\n59#11:677\n85#12:682\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n*L\n132#1:558\n231#1:609\n554#1:683\n555#1:684\n145#1:559,6\n150#1:572,3\n150#1:576,3\n151#1:579,6\n162#1:585,6\n168#1:591,6\n173#1:597,6\n213#1:603,6\n285#1:611,6\n295#1:617,6\n332#1:623,6\n334#1:629,6\n339#1:635,6\n501#1:647,6\n526#1:655,6\n527#1:661,6\n538#1:667,6\n150#1:565\n150#1:566,6\n150#1:575\n274#1:610\n523#1:654\n439#1:641\n448#1:644\n341#1:679\n439#1:642\n448#1:645\n302#1:674\n306#1:676\n307#1:678\n341#1:680\n439#1:643\n448#1:646\n341#1:681\n517#1:653\n302#1:673\n306#1:675\n307#1:677\n519#1:682\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x30

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/el;->a:F

    .line 6
    const/16 v0, 0x18

    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Landroidx/compose/material3/el;->b:F

    .line 11
    const/high16 v0, 0x3f000000    # 0.5f

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/t5;->a(FF)J

    .line 17
    move-result-wide v0

    .line 18
    sput-wide v0, Landroidx/compose/material3/el;->c:J

    .line 20
    return-void
.end method

.method private static final A(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 23

    .prologue
    .line 1
    or-int/lit8 v0, p18, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v20

    .line 7
    invoke-static/range {p19 .. p19}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v21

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
    move-wide/from16 v11, p10

    .line 33
    move-wide/from16 v13, p12

    .line 35
    move/from16 v15, p14

    .line 37
    move-object/from16 v16, p15

    .line 39
    move-object/from16 v17, p16

    .line 41
    move-object/from16 v18, p17

    .line 43
    move/from16 v22, p20

    .line 45
    move-object/from16 v19, p21

    .line 47
    invoke-static/range {v1 .. v22}, Landroidx/compose/material3/el;->v(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 50
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    return-object v0
.end method

.method private static final B(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/sx;->J(Landroidx/compose/animation/core/z0;)V

    .line 4
    invoke-virtual {p0, p2}, Landroidx/compose/material3/sx;->I(Landroidx/compose/animation/core/z0;)V

    .line 7
    invoke-virtual {p0, p3}, Landroidx/compose/material3/sx;->G(Landroidx/compose/animation/core/n;)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final C(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/compose/material3/sx;->s()Landroidx/compose/material3/ux;

    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v1, v2, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/compose/material3/sx;->u()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    new-instance v7, Landroidx/compose/material3/el$b;

    .line 20
    move-object/from16 v1, p2

    .line 22
    invoke-direct {v7, v1, v3}, Landroidx/compose/material3/el$b;-><init>(Landroidx/compose/animation/core/c;Lkotlin/coroutines/Continuation;)V

    .line 25
    const/4 v8, 0x3

    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    move-object/from16 v4, p1

    .line 31
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 34
    new-instance v13, Landroidx/compose/material3/el$c;

    .line 36
    invoke-direct {v13, v0, v3}, Landroidx/compose/material3/el$c;-><init>(Landroidx/compose/material3/sx;Lkotlin/coroutines/Continuation;)V

    .line 39
    const/4 v14, 0x3

    .line 40
    const/4 v15, 0x0

    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x0

    .line 43
    move-object/from16 v10, p1

    .line 45
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v13, Landroidx/compose/material3/el$d;

    .line 51
    invoke-direct {v13, v0, v3}, Landroidx/compose/material3/el$d;-><init>(Landroidx/compose/material3/sx;Lkotlin/coroutines/Continuation;)V

    .line 54
    const/4 v14, 0x3

    .line 55
    const/4 v15, 0x0

    .line 56
    const/4 v11, 0x0

    .line 57
    const/4 v12, 0x0

    .line 58
    move-object/from16 v10, p1

    .line 60
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 63
    move-result-object v0

    .line 64
    new-instance v1, Landroidx/compose/material3/pk;

    .line 66
    move-object/from16 v2, p3

    .line 68
    invoke-direct {v1, v2}, Landroidx/compose/material3/pk;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 71
    invoke-interface {v0, v1}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 74
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    return-object v0
.end method

.method private static final D(Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final E(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 22

    .prologue
    .line 1
    or-int/lit8 v0, p17, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v19

    .line 7
    invoke-static/range {p18 .. p18}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v20

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move-wide/from16 v7, p6

    .line 25
    move-wide/from16 v9, p8

    .line 27
    move/from16 v11, p10

    .line 29
    move-wide/from16 v12, p11

    .line 31
    move-object/from16 v14, p13

    .line 33
    move-object/from16 v15, p14

    .line 35
    move-object/from16 v16, p15

    .line 37
    move-object/from16 v17, p16

    .line 39
    move/from16 v21, p19

    .line 41
    move-object/from16 v18, p20

    .line 43
    invoke-static/range {v1 .. v21}, Landroidx/compose/material3/el;->t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method

.method private static final F(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/material3/internal/a0;->x()Lkotlin/jvm/functions/Function1;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 11
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    new-instance v4, Landroidx/compose/material3/el$h;

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {v4, p0, v0}, Landroidx/compose/material3/el$h;-><init>(Landroidx/compose/material3/sx;Lkotlin/coroutines/Continuation;)V

    .line 29
    const/4 v5, 0x3

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    move-object v1, p1

    .line 34
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 37
    move-result-object p1

    .line 38
    new-instance v0, Landroidx/compose/material3/lk;

    .line 40
    invoke-direct {v0, p0, p2}, Landroidx/compose/material3/lk;-><init>(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;)V

    .line 43
    invoke-interface {p1, v0}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 46
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p0
.end method

.method private static final G(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->D()Z

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final H(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;F)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/material3/el$i;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p1, p3, v0}, Landroidx/compose/material3/el$i;-><init>(Landroidx/compose/material3/sx;FLkotlin/coroutines/Continuation;)V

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
    move-result-object p0

    .line 16
    new-instance p3, Landroidx/compose/material3/qk;

    .line 18
    invoke-direct {p3, p1, p2}, Landroidx/compose/material3/qk;-><init>(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;)V

    .line 21
    invoke-interface {p0, p3}, Lkotlinx/coroutines/m2;->A(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method private static final I(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->D()Z

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final J(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 21

    .prologue
    .line 1
    or-int/lit8 v0, p16, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v18

    .line 7
    invoke-static/range {p17 .. p17}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v19

    .line 11
    move-object/from16 v1, p0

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
    move/from16 v10, p9

    .line 27
    move-wide/from16 v11, p10

    .line 29
    move-object/from16 v13, p12

    .line 31
    move-object/from16 v14, p13

    .line 33
    move-object/from16 v15, p14

    .line 35
    move-object/from16 v16, p15

    .line 37
    move/from16 v20, p18

    .line 39
    move-object/from16 v17, p19

    .line 41
    invoke-static/range {v1 .. v20}, Landroidx/compose/material3/el;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 44
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object v0
.end method

.method private static final K(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V
    .locals 20
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;ZZ",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v1, p0

    .line 3
    move-object/from16 v3, p2

    .line 5
    move/from16 v4, p3

    .line 7
    move/from16 v5, p4

    .line 9
    move/from16 v6, p6

    .line 11
    const v0, -0x17578dd7

    .line 14
    move-object/from16 v7, p5

    .line 16
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v12

    .line 20
    and-int/lit8 v7, v6, 0x6

    .line 22
    if-nez v7, :cond_1

    .line 24
    invoke-interface {v12, v1, v2}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 27
    move-result v7

    .line 28
    if-eqz v7, :cond_0

    .line 30
    const/4 v7, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v7, 0x2

    .line 33
    :goto_0
    or-int/2addr v7, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v7, v6

    .line 36
    :goto_1
    and-int/lit8 v8, v6, 0x30

    .line 38
    const/16 v9, 0x20

    .line 40
    if-nez v8, :cond_3

    .line 42
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_2

    .line 48
    move v8, v9

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v8, 0x10

    .line 52
    :goto_2
    or-int/2addr v7, v8

    .line 53
    :cond_3
    and-int/lit16 v8, v6, 0x180

    .line 55
    if-nez v8, :cond_5

    .line 57
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 60
    move-result v8

    .line 61
    if-eqz v8, :cond_4

    .line 63
    const/16 v8, 0x100

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/16 v8, 0x80

    .line 68
    :goto_3
    or-int/2addr v7, v8

    .line 69
    :cond_5
    and-int/lit16 v8, v6, 0xc00

    .line 71
    if-nez v8, :cond_7

    .line 73
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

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
    or-int/2addr v7, v8

    .line 85
    :cond_7
    and-int/lit16 v8, v7, 0x493

    .line 87
    const/4 v10, 0x1

    .line 88
    const/16 v11, 0x492

    .line 90
    const/4 v13, 0x0

    .line 91
    if-eq v8, v11, :cond_8

    .line 93
    move v8, v10

    .line 94
    goto :goto_5

    .line 95
    :cond_8
    move v8, v13

    .line 96
    :goto_5
    and-int/lit8 v11, v7, 0x1

    .line 98
    invoke-interface {v12, v8, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_16

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 107
    move-result v8

    .line 108
    if-eqz v8, :cond_9

    .line 110
    const/4 v8, -0x1

    .line 111
    const-string v11, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:514)"

    .line 113
    invoke-static {v0, v7, v8, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 116
    :cond_9
    const-wide/16 v16, 0x10

    .line 118
    cmp-long v0, v1, v16

    .line 120
    if-eqz v0, :cond_15

    .line 122
    const v0, -0x55bf0636

    .line 125
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 128
    if-eqz v4, :cond_a

    .line 130
    const/high16 v8, 0x3f800000    # 1.0f

    .line 132
    goto :goto_6

    .line 133
    :cond_a
    const/4 v8, 0x0

    .line 134
    :goto_6
    sget-object v11, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 136
    const/4 v14, 0x6

    .line 137
    invoke-static {v11, v12, v14}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 140
    move-result-object v11

    .line 141
    move v14, v10

    .line 142
    const/4 v10, 0x0

    .line 143
    move/from16 v16, v7

    .line 145
    move v7, v8

    .line 146
    move-object v8, v11

    .line 147
    const/4 v11, 0x0

    .line 148
    move/from16 v17, v9

    .line 150
    const/4 v9, 0x0

    .line 151
    move/from16 v18, v13

    .line 153
    const/4 v13, 0x0

    .line 154
    move/from16 v19, v14

    .line 156
    const/16 v14, 0x1c

    .line 158
    move/from16 v0, v17

    .line 160
    move/from16 v15, v18

    .line 162
    move/from16 v17, v16

    .line 164
    invoke-static/range {v7 .. v14}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 167
    move-result-object v7

    .line 168
    sget v8, Landroidx/compose/ui/i0$c;->c:I

    .line 170
    invoke-static {v8, v12, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 173
    move-result-object v8

    .line 174
    if-eqz v5, :cond_11

    .line 176
    const v9, -0x55ba773b

    .line 179
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 182
    sget-object v9, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 184
    and-int/lit8 v10, v17, 0x70

    .line 186
    if-ne v10, v0, :cond_b

    .line 188
    const/4 v11, 0x1

    .line 189
    goto :goto_7

    .line 190
    :cond_b
    move v11, v15

    .line 191
    :goto_7
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 194
    move-result-object v13

    .line 195
    if-nez v11, :cond_c

    .line 197
    sget-object v11, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 199
    invoke-virtual {v11}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 202
    move-result-object v11

    .line 203
    if-ne v13, v11, :cond_d

    .line 205
    :cond_c
    new-instance v13, Landroidx/compose/material3/el$m;

    .line 207
    invoke-direct {v13, v3}, Landroidx/compose/material3/el$m;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 210
    invoke-interface {v12, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 213
    :cond_d
    check-cast v13, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 215
    invoke-static {v9, v3, v13}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 218
    move-result-object v9

    .line 219
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 222
    move-result v11

    .line 223
    if-ne v10, v0, :cond_e

    .line 225
    const/4 v10, 0x1

    .line 226
    goto :goto_8

    .line 227
    :cond_e
    move v10, v15

    .line 228
    :goto_8
    or-int v0, v11, v10

    .line 230
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 233
    move-result-object v10

    .line 234
    if-nez v0, :cond_f

    .line 236
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 238
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 241
    move-result-object v0

    .line 242
    if-ne v10, v0, :cond_10

    .line 244
    :cond_f
    new-instance v10, Landroidx/compose/material3/zk;

    .line 246
    invoke-direct {v10, v8, v3}, Landroidx/compose/material3/zk;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 249
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 252
    :cond_10
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 254
    const/4 v14, 0x1

    .line 255
    invoke-static {v9, v14, v10}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 258
    move-result-object v0

    .line 259
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 262
    goto :goto_9

    .line 263
    :cond_11
    const/4 v14, 0x1

    .line 264
    const v0, -0x55b3f66f

    .line 267
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 270
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 273
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 275
    :goto_9
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 277
    const/4 v9, 0x0

    .line 278
    const/4 v10, 0x0

    .line 279
    invoke-static {v8, v10, v14, v9}, Landroidx/compose/foundation/layout/u9;->f(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 282
    move-result-object v8

    .line 283
    invoke-interface {v8, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 286
    move-result-object v0

    .line 287
    and-int/lit8 v8, v17, 0xe

    .line 289
    const/4 v9, 0x4

    .line 290
    if-ne v8, v9, :cond_12

    .line 292
    move v10, v14

    .line 293
    goto :goto_a

    .line 294
    :cond_12
    move v10, v15

    .line 295
    :goto_a
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 298
    move-result v8

    .line 299
    or-int/2addr v8, v10

    .line 300
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 303
    move-result-object v9

    .line 304
    if-nez v8, :cond_13

    .line 306
    sget-object v8, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 308
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 311
    move-result-object v8

    .line 312
    if-ne v9, v8, :cond_14

    .line 314
    :cond_13
    new-instance v9, Landroidx/compose/material3/al;

    .line 316
    invoke-direct {v9, v1, v2, v7}, Landroidx/compose/material3/al;-><init>(JLandroidx/compose/runtime/d9;)V

    .line 319
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 322
    :cond_14
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 324
    invoke-static {v0, v9, v12, v15}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 327
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 330
    goto :goto_b

    .line 331
    :cond_15
    const v0, -0x55b13247

    .line 334
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 337
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 340
    :goto_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_17

    .line 346
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 349
    goto :goto_c

    .line 350
    :cond_16
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 353
    :cond_17
    :goto_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 356
    move-result-object v7

    .line 357
    if-eqz v7, :cond_18

    .line 359
    new-instance v0, Landroidx/compose/material3/bl;

    .line 361
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/bl;-><init>(JLkotlin/jvm/functions/Function0;ZZI)V

    .line 364
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 366
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 369
    :cond_18
    return-void
.end method

.method private static final L(Landroidx/compose/runtime/d9;)F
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

.method private static final M(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-static {p2, v0}, Landroidx/compose/ui/semantics/h0;->n2(Landroidx/compose/ui/semantics/k0;F)V

    .line 6
    invoke-static {p2, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 9
    new-instance p0, Landroidx/compose/material3/yk;

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/material3/yk;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 14
    const/4 p1, 0x1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-static {p2, v0, p0, p1, v0}, Landroidx/compose/ui/semantics/h0;->W0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method private static final N(Lkotlin/jvm/functions/Function0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private static final O(JLandroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    invoke-static/range {p2 .. p2}, Landroidx/compose/material3/el;->L(Landroidx/compose/runtime/d9;)F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 8
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 11
    move-result v10

    .line 12
    const/16 v14, 0x76

    .line 14
    const/4 v15, 0x0

    .line 15
    const-wide/16 v6, 0x0

    .line 17
    const-wide/16 v8, 0x0

    .line 19
    const/4 v11, 0x0

    .line 20
    const/4 v12, 0x0

    .line 21
    const/4 v13, 0x0

    .line 22
    move-wide/from16 v4, p0

    .line 24
    move-object/from16 v3, p3

    .line 26
    invoke-static/range {v3 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 29
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object v0
.end method

.method private static final P(JLkotlin/jvm/functions/Function0;ZZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-wide v0, p0

    .line 8
    move-object v2, p2

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move-object v5, p6

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/el;->K(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final synthetic Q(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/el;->K(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic R(Landroidx/compose/ui/graphics/j3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/el;->U(Landroidx/compose/ui/graphics/j3;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic S(Landroidx/compose/ui/graphics/j3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/el;->V(Landroidx/compose/ui/graphics/j3;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic T()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/material3/el;->c:J

    .line 3
    return-wide v0
.end method

.method private static final U(Landroidx/compose/ui/graphics/j3;F)F
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    if-nez v1, :cond_1

    .line 21
    const/4 v1, 0x0

    .line 22
    cmpg-float v3, v0, v1

    .line 24
    if-nez v3, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget v3, Landroidx/compose/material3/el;->a:F

    .line 29
    invoke-interface {p0, v3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 32
    move-result p0

    .line 33
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 36
    move-result p0

    .line 37
    invoke-static {v1, p0, p1}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 40
    move-result p0

    .line 41
    div-float/2addr p0, v0

    .line 42
    sub-float/2addr v2, p0

    .line 43
    :cond_1
    :goto_0
    return v2
.end method

.method private static final V(Landroidx/compose/ui/graphics/j3;F)F
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0xffffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v0, v0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 19
    move-result v1

    .line 20
    const/high16 v2, 0x3f800000    # 1.0f

    .line 22
    if-nez v1, :cond_1

    .line 24
    const/4 v1, 0x0

    .line 25
    cmpg-float v3, v0, v1

    .line 27
    if-nez v3, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget v3, Landroidx/compose/material3/el;->b:F

    .line 32
    invoke-interface {p0, v3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 35
    move-result p0

    .line 36
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 39
    move-result p0

    .line 40
    invoke-static {v1, p0, p1}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 43
    move-result p0

    .line 44
    div-float/2addr p0, v0

    .line 45
    sub-float/2addr v2, p0

    .line 46
    :cond_1
    :goto_0
    return v2
.end method

.method public static final W(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;
    .locals 9
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/ux;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material3/sx;"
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
    const/4 p0, 0x0

    .line 6
    :cond_0
    move v0, p0

    .line 7
    and-int/lit8 p0, p4, 0x2

    .line 9
    if-eqz p0, :cond_2

    .line 11
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 17
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    if-ne p0, p1, :cond_1

    .line 23
    new-instance p0, Landroidx/compose/material3/xk;

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 31
    :cond_1
    move-object p1, p0

    .line 32
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 34
    :cond_2
    move-object v1, p1

    .line 35
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_3

    .line 41
    const-string p0, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:502)"

    .line 43
    const p1, -0x2e63272e

    .line 46
    const/4 p4, -0x1

    .line 47
    invoke-static {p1, p3, p4, p0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 50
    :cond_3
    sget-object v2, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 52
    and-int/lit8 p0, p3, 0xe

    .line 54
    or-int/lit16 p0, p0, 0x180

    .line 56
    and-int/lit8 p1, p3, 0x70

    .line 58
    or-int v7, p0, p1

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    const/16 v8, 0x38

    .line 65
    move-object v6, p2

    .line 66
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/jx;->k(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/ux;ZFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 69
    move-result-object p0

    .line 70
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_4

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 79
    :cond_4
    return-object p0
.end method

.method private static final X(Landroidx/compose/material3/ux;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic a(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p22}, Landroidx/compose/material3/el;->A(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/el;->C(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p21}, Landroidx/compose/material3/el;->E(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/el;->B(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(JLandroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/el;->O(JLandroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p20}, Landroidx/compose/material3/el;->J(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/material3/ux;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic h(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/el;->H(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->F(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/material3/sx;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->w(Landroidx/compose/material3/sx;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->I(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/el;->y(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->M(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(JLkotlin/jvm/functions/Function0;ZZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/el;->P(JLkotlin/jvm/functions/Function0;ZZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o(Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic p(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;Landroidx/compose/material3/internal/a2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/el;->x(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;Landroidx/compose/material3/internal/a2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->G(Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic r(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/el;->z(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static s(Lkotlin/jvm/functions/Function0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static final t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 47
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/sx;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p14    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/material3/nl;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material3/sx;",
            "FZ",
            "Landroidx/compose/ui/graphics/j5;",
            "JJFJ",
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
            "+",
            "Landroidx/compose/foundation/layout/qa;",
            ">;",
            "Landroidx/compose/material3/nl;",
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
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p18

    .line 5
    move/from16 v2, p19

    .line 7
    move/from16 v3, p20

    .line 9
    const v4, 0x7188eb30

    .line 12
    move-object/from16 v5, p17

    .line 14
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v5

    .line 18
    and-int/lit8 v6, v3, 0x1

    .line 20
    if-eqz v6, :cond_0

    .line 22
    or-int/lit8 v6, v0, 0x6

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v6, v0, 0x6

    .line 27
    if-nez v6, :cond_2

    .line 29
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 35
    const/4 v6, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v6, 0x2

    .line 38
    :goto_0
    or-int/2addr v6, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v6, v0

    .line 41
    :goto_1
    and-int/lit8 v9, v3, 0x2

    .line 43
    if-eqz v9, :cond_4

    .line 45
    or-int/lit8 v6, v6, 0x30

    .line 47
    :cond_3
    move-object/from16 v12, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_4
    and-int/lit8 v12, v0, 0x30

    .line 52
    if-nez v12, :cond_3

    .line 54
    move-object/from16 v12, p1

    .line 56
    invoke-interface {v5, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v13

    .line 60
    if-eqz v13, :cond_5

    .line 62
    const/16 v13, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const/16 v13, 0x10

    .line 67
    :goto_2
    or-int/2addr v6, v13

    .line 68
    :goto_3
    and-int/lit16 v13, v0, 0x180

    .line 70
    if-nez v13, :cond_8

    .line 72
    and-int/lit8 v13, v3, 0x4

    .line 74
    if-nez v13, :cond_6

    .line 76
    move-object/from16 v13, p2

    .line 78
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v16

    .line 82
    if-eqz v16, :cond_7

    .line 84
    const/16 v16, 0x100

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    move-object/from16 v13, p2

    .line 89
    :cond_7
    const/16 v16, 0x80

    .line 91
    :goto_4
    or-int v6, v6, v16

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-object/from16 v13, p2

    .line 96
    :goto_5
    and-int/lit8 v16, v3, 0x8

    .line 98
    const/16 v17, 0x400

    .line 100
    const/16 v18, 0x800

    .line 102
    if-eqz v16, :cond_a

    .line 104
    or-int/lit16 v6, v6, 0xc00

    .line 106
    :cond_9
    move/from16 v10, p3

    .line 108
    goto :goto_7

    .line 109
    :cond_a
    and-int/lit16 v10, v0, 0xc00

    .line 111
    if-nez v10, :cond_9

    .line 113
    move/from16 v10, p3

    .line 115
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 118
    move-result v19

    .line 119
    if-eqz v19, :cond_b

    .line 121
    move/from16 v19, v18

    .line 123
    goto :goto_6

    .line 124
    :cond_b
    move/from16 v19, v17

    .line 126
    :goto_6
    or-int v6, v6, v19

    .line 128
    :goto_7
    and-int/lit8 v19, v3, 0x10

    .line 130
    if-eqz v19, :cond_d

    .line 132
    or-int/lit16 v6, v6, 0x6000

    .line 134
    :cond_c
    move/from16 v11, p4

    .line 136
    goto :goto_9

    .line 137
    :cond_d
    and-int/lit16 v11, v0, 0x6000

    .line 139
    if-nez v11, :cond_c

    .line 141
    move/from16 v11, p4

    .line 143
    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 146
    move-result v21

    .line 147
    if-eqz v21, :cond_e

    .line 149
    const/16 v21, 0x4000

    .line 151
    goto :goto_8

    .line 152
    :cond_e
    const/16 v21, 0x2000

    .line 154
    :goto_8
    or-int v6, v6, v21

    .line 156
    :goto_9
    const/high16 v21, 0x30000

    .line 158
    and-int v21, v0, v21

    .line 160
    if-nez v21, :cond_10

    .line 162
    and-int/lit8 v21, v3, 0x20

    .line 164
    move-object/from16 v15, p5

    .line 166
    if-nez v21, :cond_f

    .line 168
    invoke-interface {v5, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 171
    move-result v22

    .line 172
    if-eqz v22, :cond_f

    .line 174
    const/high16 v22, 0x20000

    .line 176
    goto :goto_a

    .line 177
    :cond_f
    const/high16 v22, 0x10000

    .line 179
    :goto_a
    or-int v6, v6, v22

    .line 181
    goto :goto_b

    .line 182
    :cond_10
    move-object/from16 v15, p5

    .line 184
    :goto_b
    const/high16 v22, 0x180000

    .line 186
    and-int v22, v0, v22

    .line 188
    if-nez v22, :cond_12

    .line 190
    and-int/lit8 v22, v3, 0x40

    .line 192
    move-wide/from16 v7, p6

    .line 194
    if-nez v22, :cond_11

    .line 196
    invoke-interface {v5, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 199
    move-result v23

    .line 200
    if-eqz v23, :cond_11

    .line 202
    const/high16 v23, 0x100000

    .line 204
    goto :goto_c

    .line 205
    :cond_11
    const/high16 v23, 0x80000

    .line 207
    :goto_c
    or-int v6, v6, v23

    .line 209
    goto :goto_d

    .line 210
    :cond_12
    move-wide/from16 v7, p6

    .line 212
    :goto_d
    const/high16 v23, 0xc00000

    .line 214
    and-int v23, v0, v23

    .line 216
    if-nez v23, :cond_14

    .line 218
    and-int/lit16 v14, v3, 0x80

    .line 220
    move v8, v6

    .line 221
    move-wide/from16 v6, p8

    .line 223
    if-nez v14, :cond_13

    .line 225
    invoke-interface {v5, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 228
    move-result v14

    .line 229
    if-eqz v14, :cond_13

    .line 231
    const/high16 v14, 0x800000

    .line 233
    goto :goto_e

    .line 234
    :cond_13
    const/high16 v14, 0x400000

    .line 236
    :goto_e
    or-int/2addr v8, v14

    .line 237
    goto :goto_f

    .line 238
    :cond_14
    move v8, v6

    .line 239
    move-wide/from16 v6, p8

    .line 241
    :goto_f
    and-int/lit16 v14, v3, 0x100

    .line 243
    const/high16 v24, 0x6000000

    .line 245
    if-eqz v14, :cond_15

    .line 247
    or-int v8, v8, v24

    .line 249
    move/from16 v4, p10

    .line 251
    goto :goto_11

    .line 252
    :cond_15
    and-int v24, v0, v24

    .line 254
    move/from16 v4, p10

    .line 256
    if-nez v24, :cond_17

    .line 258
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 261
    move-result v25

    .line 262
    if-eqz v25, :cond_16

    .line 264
    const/high16 v25, 0x4000000

    .line 266
    goto :goto_10

    .line 267
    :cond_16
    const/high16 v25, 0x2000000

    .line 269
    :goto_10
    or-int v8, v8, v25

    .line 271
    :cond_17
    :goto_11
    const/high16 v25, 0x30000000

    .line 273
    and-int v25, v0, v25

    .line 275
    if-nez v25, :cond_19

    .line 277
    and-int/lit16 v0, v3, 0x200

    .line 279
    move-wide/from16 v6, p11

    .line 281
    if-nez v0, :cond_18

    .line 283
    invoke-interface {v5, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_18

    .line 289
    const/high16 v0, 0x20000000

    .line 291
    goto :goto_12

    .line 292
    :cond_18
    const/high16 v0, 0x10000000

    .line 294
    :goto_12
    or-int/2addr v8, v0

    .line 295
    goto :goto_13

    .line 296
    :cond_19
    move-wide/from16 v6, p11

    .line 298
    :goto_13
    and-int/lit16 v0, v3, 0x400

    .line 300
    if-eqz v0, :cond_1a

    .line 302
    or-int/lit8 v25, v2, 0x6

    .line 304
    move/from16 v26, v25

    .line 306
    move/from16 v25, v0

    .line 308
    move-object/from16 v0, p13

    .line 310
    goto :goto_15

    .line 311
    :cond_1a
    and-int/lit8 v25, v2, 0x6

    .line 313
    if-nez v25, :cond_1c

    .line 315
    move/from16 v25, v0

    .line 317
    move-object/from16 v0, p13

    .line 319
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 322
    move-result v26

    .line 323
    if-eqz v26, :cond_1b

    .line 325
    const/16 v26, 0x4

    .line 327
    goto :goto_14

    .line 328
    :cond_1b
    const/16 v26, 0x2

    .line 330
    :goto_14
    or-int v26, v2, v26

    .line 332
    goto :goto_15

    .line 333
    :cond_1c
    move/from16 v25, v0

    .line 335
    move-object/from16 v0, p13

    .line 337
    move/from16 v26, v2

    .line 339
    :goto_15
    and-int/lit8 v27, v2, 0x30

    .line 341
    if-nez v27, :cond_1f

    .line 343
    and-int/lit16 v0, v3, 0x800

    .line 345
    if-nez v0, :cond_1d

    .line 347
    move-object/from16 v0, p14

    .line 349
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 352
    move-result v27

    .line 353
    if-eqz v27, :cond_1e

    .line 355
    const/16 v20, 0x20

    .line 357
    goto :goto_16

    .line 358
    :cond_1d
    move-object/from16 v0, p14

    .line 360
    :cond_1e
    const/16 v20, 0x10

    .line 362
    :goto_16
    or-int v26, v26, v20

    .line 364
    :goto_17
    move/from16 v0, v26

    .line 366
    goto :goto_18

    .line 367
    :cond_1f
    move-object/from16 v0, p14

    .line 369
    goto :goto_17

    .line 370
    :goto_18
    and-int/lit16 v4, v3, 0x1000

    .line 372
    if-eqz v4, :cond_20

    .line 374
    or-int/lit16 v0, v0, 0x180

    .line 376
    goto :goto_1b

    .line 377
    :cond_20
    move/from16 v20, v0

    .line 379
    and-int/lit16 v0, v2, 0x180

    .line 381
    if-nez v0, :cond_22

    .line 383
    move-object/from16 v0, p15

    .line 385
    invoke-interface {v5, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 388
    move-result v26

    .line 389
    if-eqz v26, :cond_21

    .line 391
    const/16 v21, 0x100

    .line 393
    goto :goto_19

    .line 394
    :cond_21
    const/16 v21, 0x80

    .line 396
    :goto_19
    or-int v20, v20, v21

    .line 398
    :goto_1a
    move/from16 v0, v20

    .line 400
    goto :goto_1b

    .line 401
    :cond_22
    move-object/from16 v0, p15

    .line 403
    goto :goto_1a

    .line 404
    :goto_1b
    move/from16 v20, v4

    .line 406
    and-int/lit16 v4, v3, 0x2000

    .line 408
    if-eqz v4, :cond_24

    .line 410
    or-int/lit16 v0, v0, 0xc00

    .line 412
    :cond_23
    move-object/from16 v4, p16

    .line 414
    goto :goto_1c

    .line 415
    :cond_24
    and-int/lit16 v4, v2, 0xc00

    .line 417
    if-nez v4, :cond_23

    .line 419
    move-object/from16 v4, p16

    .line 421
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 424
    move-result v21

    .line 425
    if-eqz v21, :cond_25

    .line 427
    move/from16 v17, v18

    .line 429
    :cond_25
    or-int v0, v0, v17

    .line 431
    :goto_1c
    const v17, 0x12492493

    .line 434
    and-int v2, v8, v17

    .line 436
    const v4, 0x12492492

    .line 439
    const/4 v6, 0x0

    .line 440
    if-ne v2, v4, :cond_27

    .line 442
    and-int/lit16 v2, v0, 0x493

    .line 444
    const/16 v4, 0x492

    .line 446
    if-eq v2, v4, :cond_26

    .line 448
    goto :goto_1d

    .line 449
    :cond_26
    move v2, v6

    .line 450
    goto :goto_1e

    .line 451
    :cond_27
    :goto_1d
    const/4 v2, 0x1

    .line 452
    :goto_1e
    and-int/lit8 v4, v8, 0x1

    .line 454
    invoke-interface {v5, v2, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 457
    move-result v2

    .line 458
    if-eqz v2, :cond_5d

    .line 460
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u0()V

    .line 463
    and-int/lit8 v2, p18, 0x1

    .line 465
    const v17, -0x70001

    .line 468
    const v18, -0x1c00001

    .line 471
    const/4 v4, 0x6

    .line 472
    const v21, -0x380001

    .line 475
    const/4 v7, 0x0

    .line 476
    if-eqz v2, :cond_2f

    .line 478
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->H()Z

    .line 481
    move-result v2

    .line 482
    if-eqz v2, :cond_28

    .line 484
    goto :goto_1f

    .line 485
    :cond_28
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 488
    and-int/lit8 v2, v3, 0x4

    .line 490
    if-eqz v2, :cond_29

    .line 492
    and-int/lit16 v8, v8, -0x381

    .line 494
    :cond_29
    and-int/lit8 v2, v3, 0x20

    .line 496
    if-eqz v2, :cond_2a

    .line 498
    and-int v8, v8, v17

    .line 500
    :cond_2a
    and-int/lit8 v2, v3, 0x40

    .line 502
    if-eqz v2, :cond_2b

    .line 504
    and-int v8, v8, v21

    .line 506
    :cond_2b
    and-int/lit16 v2, v3, 0x80

    .line 508
    if-eqz v2, :cond_2c

    .line 510
    and-int v8, v8, v18

    .line 512
    :cond_2c
    and-int/lit16 v2, v3, 0x200

    .line 514
    if-eqz v2, :cond_2d

    .line 516
    const v2, -0x70000001

    .line 519
    and-int/2addr v8, v2

    .line 520
    :cond_2d
    and-int/lit16 v2, v3, 0x800

    .line 522
    if-eqz v2, :cond_2e

    .line 524
    and-int/lit8 v0, v0, -0x71

    .line 526
    :cond_2e
    move-wide/from16 v39, p6

    .line 528
    move-wide/from16 v41, p8

    .line 530
    move/from16 v43, p10

    .line 532
    move-wide/from16 v27, p11

    .line 534
    move-object/from16 v44, p13

    .line 536
    move-object/from16 v45, p14

    .line 538
    move-object/from16 v31, p15

    .line 540
    move/from16 v36, v10

    .line 542
    move/from16 v37, v11

    .line 544
    move-object/from16 v35, v12

    .line 546
    move-object/from16 v38, v15

    .line 548
    goto/16 :goto_28

    .line 550
    :cond_2f
    :goto_1f
    if-eqz v9, :cond_30

    .line 552
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 554
    move-object v12, v2

    .line 555
    :cond_30
    and-int/lit8 v2, v3, 0x4

    .line 557
    if-eqz v2, :cond_31

    .line 559
    const/4 v2, 0x3

    .line 560
    invoke-static {v6, v7, v5, v6, v2}, Landroidx/compose/material3/el;->W(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 563
    move-result-object v2

    .line 564
    and-int/lit16 v8, v8, -0x381

    .line 566
    move-object v13, v2

    .line 567
    :cond_31
    if-eqz v16, :cond_32

    .line 569
    sget-object v2, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 571
    invoke-virtual {v2}, Landroidx/compose/material3/y2;->l()F

    .line 574
    move-result v2

    .line 575
    goto :goto_20

    .line 576
    :cond_32
    move v2, v10

    .line 577
    :goto_20
    if-eqz v19, :cond_33

    .line 579
    const/4 v11, 0x1

    .line 580
    :cond_33
    and-int/lit8 v9, v3, 0x20

    .line 582
    if-eqz v9, :cond_34

    .line 584
    sget-object v9, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 586
    invoke-virtual {v9, v5, v4}, Landroidx/compose/material3/y2;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 589
    move-result-object v9

    .line 590
    and-int v8, v8, v17

    .line 592
    move-object v15, v9

    .line 593
    :cond_34
    and-int/lit8 v9, v3, 0x40

    .line 595
    if-eqz v9, :cond_35

    .line 597
    sget-object v9, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 599
    invoke-virtual {v9, v5, v4}, Landroidx/compose/material3/y2;->f(Landroidx/compose/runtime/h0;I)J

    .line 602
    move-result-wide v9

    .line 603
    and-int v8, v8, v21

    .line 605
    goto :goto_21

    .line 606
    :cond_35
    move-wide/from16 v9, p6

    .line 608
    :goto_21
    and-int/lit16 v7, v3, 0x80

    .line 610
    if-eqz v7, :cond_36

    .line 612
    shr-int/lit8 v7, v8, 0x12

    .line 614
    and-int/lit8 v7, v7, 0xe

    .line 616
    invoke-static {v9, v10, v5, v7}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 619
    move-result-wide v26

    .line 620
    and-int v8, v8, v18

    .line 622
    goto :goto_22

    .line 623
    :cond_36
    move-wide/from16 v26, p8

    .line 625
    :goto_22
    if-eqz v14, :cond_37

    .line 627
    int-to-float v7, v6

    .line 628
    goto :goto_23

    .line 629
    :cond_37
    move/from16 v7, p10

    .line 631
    :goto_23
    and-int/lit16 v14, v3, 0x200

    .line 633
    if-eqz v14, :cond_38

    .line 635
    sget-object v14, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 637
    invoke-virtual {v14, v5, v4}, Landroidx/compose/material3/y2;->k(Landroidx/compose/runtime/h0;I)J

    .line 640
    move-result-wide v17

    .line 641
    const v14, -0x70000001

    .line 644
    and-int/2addr v8, v14

    .line 645
    goto :goto_24

    .line 646
    :cond_38
    move-wide/from16 v17, p11

    .line 648
    :goto_24
    if-eqz v25, :cond_39

    .line 650
    sget-object v14, Landroidx/compose/material3/v6;->a:Landroidx/compose/material3/v6;

    .line 652
    invoke-virtual {v14}, Landroidx/compose/material3/v6;->b()Lkotlin/jvm/functions/Function2;

    .line 655
    move-result-object v14

    .line 656
    goto :goto_25

    .line 657
    :cond_39
    move-object/from16 v14, p13

    .line 659
    :goto_25
    and-int/lit16 v4, v3, 0x800

    .line 661
    if-eqz v4, :cond_3a

    .line 663
    sget-object v4, Landroidx/compose/material3/el$a;->a:Landroidx/compose/material3/el$a;

    .line 665
    and-int/lit8 v0, v0, -0x71

    .line 667
    goto :goto_26

    .line 668
    :cond_3a
    move-object/from16 v4, p14

    .line 670
    :goto_26
    move/from16 p1, v0

    .line 672
    if-eqz v20, :cond_3b

    .line 674
    new-instance v0, Landroidx/compose/material3/nl;

    .line 676
    move/from16 p2, v2

    .line 678
    const/4 v2, 0x3

    .line 679
    const/4 v3, 0x0

    .line 680
    invoke-direct {v0, v6, v6, v2, v3}, Landroidx/compose/material3/nl;-><init>(ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 683
    move/from16 v36, p2

    .line 685
    move-object/from16 v31, v0

    .line 687
    move-object/from16 v45, v4

    .line 689
    move/from16 v43, v7

    .line 691
    move-wide/from16 v39, v9

    .line 693
    move/from16 v37, v11

    .line 695
    move-object/from16 v35, v12

    .line 697
    move-object/from16 v44, v14

    .line 699
    move-object/from16 v38, v15

    .line 701
    move-wide/from16 v41, v26

    .line 703
    move/from16 v0, p1

    .line 705
    :goto_27
    move-wide/from16 v27, v17

    .line 707
    goto :goto_28

    .line 708
    :cond_3b
    move/from16 p2, v2

    .line 710
    move/from16 v36, p2

    .line 712
    move-object/from16 v31, p15

    .line 714
    move-object/from16 v45, v4

    .line 716
    move/from16 v43, v7

    .line 718
    move-wide/from16 v39, v9

    .line 720
    move/from16 v37, v11

    .line 722
    move-object/from16 v35, v12

    .line 724
    move-object/from16 v44, v14

    .line 726
    move-object/from16 v38, v15

    .line 728
    move-wide/from16 v41, v26

    .line 730
    goto :goto_27

    .line 731
    :goto_28
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->i0()V

    .line 734
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 737
    move-result v2

    .line 738
    if-eqz v2, :cond_3c

    .line 740
    const-string v2, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)"

    .line 742
    const v3, 0x7188eb30

    .line 745
    invoke-static {v3, v8, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 748
    :cond_3c
    sget-object v2, Lc0/h1;->DefaultSpatial:Lc0/h1;

    .line 750
    const/4 v3, 0x6

    .line 751
    invoke-static {v2, v5, v3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 754
    move-result-object v4

    .line 755
    invoke-static {v2, v5, v3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 758
    move-result-object v2

    .line 759
    sget-object v7, Lc0/h1;->FastEffects:Lc0/h1;

    .line 761
    invoke-static {v7, v5, v3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 764
    move-result-object v7

    .line 765
    and-int/lit16 v3, v8, 0x380

    .line 767
    xor-int/lit16 v3, v3, 0x180

    .line 769
    const/16 v9, 0x100

    .line 771
    if-le v3, v9, :cond_3d

    .line 773
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 776
    move-result v10

    .line 777
    if-nez v10, :cond_3e

    .line 779
    :cond_3d
    and-int/lit16 v10, v8, 0x180

    .line 781
    if-ne v10, v9, :cond_3f

    .line 783
    :cond_3e
    const/4 v9, 0x1

    .line 784
    goto :goto_29

    .line 785
    :cond_3f
    move v9, v6

    .line 786
    :goto_29
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 789
    move-result v10

    .line 790
    or-int/2addr v9, v10

    .line 791
    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 794
    move-result v10

    .line 795
    or-int/2addr v9, v10

    .line 796
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 799
    move-result v10

    .line 800
    or-int/2addr v9, v10

    .line 801
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 804
    move-result-object v10

    .line 805
    if-nez v9, :cond_40

    .line 807
    sget-object v9, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 809
    invoke-virtual {v9}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 812
    move-result-object v9

    .line 813
    if-ne v10, v9, :cond_41

    .line 815
    :cond_40
    new-instance v10, Landroidx/compose/material3/cl;

    .line 817
    invoke-direct {v10, v13, v2, v7, v4}, Landroidx/compose/material3/cl;-><init>(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V

    .line 820
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 823
    :cond_41
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 825
    invoke-static {v10, v5, v6}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 828
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 831
    move-result-object v2

    .line 832
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 834
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 837
    move-result-object v7

    .line 838
    if-ne v2, v7, :cond_42

    .line 840
    sget-object v2, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 842
    invoke-static {v2, v5}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 845
    move-result-object v2

    .line 846
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 849
    :cond_42
    check-cast v2, Lkotlinx/coroutines/r0;

    .line 851
    const/16 v9, 0x100

    .line 853
    if-le v3, v9, :cond_43

    .line 855
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 858
    move-result v7

    .line 859
    if-nez v7, :cond_44

    .line 861
    :cond_43
    and-int/lit16 v7, v8, 0x180

    .line 863
    if-ne v7, v9, :cond_45

    .line 865
    :cond_44
    const/4 v7, 0x1

    .line 866
    goto :goto_2a

    .line 867
    :cond_45
    move v7, v6

    .line 868
    :goto_2a
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 871
    move-result v9

    .line 872
    or-int/2addr v7, v9

    .line 873
    and-int/lit8 v9, v8, 0xe

    .line 875
    const/4 v10, 0x4

    .line 876
    if-ne v9, v10, :cond_46

    .line 878
    const/4 v10, 0x1

    .line 879
    goto :goto_2b

    .line 880
    :cond_46
    move v10, v6

    .line 881
    :goto_2b
    or-int/2addr v7, v10

    .line 882
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 885
    move-result-object v10

    .line 886
    if-nez v7, :cond_47

    .line 888
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 891
    move-result-object v7

    .line 892
    if-ne v10, v7, :cond_48

    .line 894
    :cond_47
    new-instance v10, Landroidx/compose/material3/dl;

    .line 896
    invoke-direct {v10, v13, v2, v1}, Landroidx/compose/material3/dl;-><init>(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)V

    .line 899
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 902
    :cond_48
    move-object/from16 v29, v10

    .line 904
    check-cast v29, Lkotlin/jvm/functions/Function0;

    .line 906
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 909
    move-result v7

    .line 910
    const/16 v10, 0x100

    .line 912
    if-le v3, v10, :cond_49

    .line 914
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 917
    move-result v11

    .line 918
    if-nez v11, :cond_4a

    .line 920
    :cond_49
    and-int/lit16 v11, v8, 0x180

    .line 922
    if-ne v11, v10, :cond_4b

    .line 924
    :cond_4a
    const/4 v10, 0x1

    .line 925
    goto :goto_2c

    .line 926
    :cond_4b
    move v10, v6

    .line 927
    :goto_2c
    or-int/2addr v7, v10

    .line 928
    const/4 v10, 0x4

    .line 929
    if-ne v9, v10, :cond_4c

    .line 931
    const/4 v10, 0x1

    .line 932
    goto :goto_2d

    .line 933
    :cond_4c
    move v10, v6

    .line 934
    :goto_2d
    or-int/2addr v7, v10

    .line 935
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 938
    move-result-object v10

    .line 939
    if-nez v7, :cond_4d

    .line 941
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 944
    move-result-object v7

    .line 945
    if-ne v10, v7, :cond_4e

    .line 947
    :cond_4d
    new-instance v10, Landroidx/compose/material3/mk;

    .line 949
    invoke-direct {v10, v2, v13, v1}, Landroidx/compose/material3/mk;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;)V

    .line 952
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 955
    :cond_4e
    move-object/from16 v34, v10

    .line 957
    check-cast v34, Lkotlin/jvm/functions/Function1;

    .line 959
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 962
    move-result-object v7

    .line 963
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 966
    move-result-object v10

    .line 967
    if-ne v7, v10, :cond_4f

    .line 969
    const/4 v7, 0x0

    .line 970
    const/4 v10, 0x0

    .line 971
    const/4 v11, 0x2

    .line 972
    const/4 v12, 0x0

    .line 973
    invoke-static {v7, v10, v11, v12}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 976
    move-result-object v7

    .line 977
    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 980
    :cond_4f
    check-cast v7, Landroidx/compose/animation/core/c;

    .line 982
    const/16 v10, 0x100

    .line 984
    if-le v3, v10, :cond_50

    .line 986
    invoke-interface {v5, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 989
    move-result v11

    .line 990
    if-nez v11, :cond_51

    .line 992
    :cond_50
    and-int/lit16 v11, v8, 0x180

    .line 994
    if-ne v11, v10, :cond_52

    .line 996
    :cond_51
    const/4 v10, 0x1

    .line 997
    goto :goto_2e

    .line 998
    :cond_52
    move v10, v6

    .line 999
    :goto_2e
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 1002
    move-result v11

    .line 1003
    or-int/2addr v10, v11

    .line 1004
    invoke-interface {v5, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 1007
    move-result v11

    .line 1008
    or-int/2addr v10, v11

    .line 1009
    const/4 v11, 0x4

    .line 1010
    if-ne v9, v11, :cond_53

    .line 1012
    const/4 v9, 0x1

    .line 1013
    goto :goto_2f

    .line 1014
    :cond_53
    move v9, v6

    .line 1015
    :goto_2f
    or-int/2addr v9, v10

    .line 1016
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1019
    move-result-object v10

    .line 1020
    if-nez v9, :cond_54

    .line 1022
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1025
    move-result-object v9

    .line 1026
    if-ne v10, v9, :cond_55

    .line 1028
    :cond_54
    new-instance v10, Landroidx/compose/material3/nk;

    .line 1030
    invoke-direct {v10, v13, v2, v7, v1}, Landroidx/compose/material3/nk;-><init>(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)V

    .line 1033
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1036
    :cond_55
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 1038
    new-instance v26, Landroidx/compose/material3/el$e;

    .line 1040
    move-object/from16 v46, p16

    .line 1042
    move-object/from16 v33, v2

    .line 1044
    move-object/from16 v32, v7

    .line 1046
    move-object/from16 v30, v13

    .line 1048
    invoke-direct/range {v26 .. v46}, Landroidx/compose/material3/el$e;-><init>(JLkotlin/jvm/functions/Function0;Landroidx/compose/material3/sx;Landroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V

    .line 1051
    move-object/from16 v2, v26

    .line 1053
    const/16 v7, 0x36

    .line 1055
    const v9, 0x3c33c970

    .line 1058
    const/4 v11, 0x1

    .line 1059
    invoke-static {v9, v11, v2, v5, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 1062
    move-result-object v2

    .line 1063
    shr-int/lit8 v7, v8, 0x12

    .line 1065
    and-int/lit8 v7, v7, 0x70

    .line 1067
    or-int/lit16 v7, v7, 0x6000

    .line 1069
    and-int/lit16 v0, v0, 0x380

    .line 1071
    or-int/2addr v0, v7

    .line 1072
    sget v7, Landroidx/compose/animation/core/c;->o:I

    .line 1074
    shl-int/lit8 v7, v7, 0x9

    .line 1076
    or-int/2addr v0, v7

    .line 1077
    move/from16 p8, v0

    .line 1079
    move-object/from16 p6, v2

    .line 1081
    move-object/from16 p7, v5

    .line 1083
    move-object/from16 p1, v10

    .line 1085
    move-object/from16 p4, v31

    .line 1087
    move-object/from16 p5, v32

    .line 1089
    move-wide/from16 p2, v41

    .line 1091
    invoke-static/range {p1 .. p8}, Landroidx/compose/material3/tl;->g(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 1094
    move-object/from16 v0, p7

    .line 1096
    invoke-virtual {v13}, Landroidx/compose/material3/sx;->t()Z

    .line 1099
    move-result v2

    .line 1100
    if-eqz v2, :cond_5b

    .line 1102
    const v2, 0x2c9c96f2

    .line 1105
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1108
    const/16 v9, 0x100

    .line 1110
    if-le v3, v9, :cond_56

    .line 1112
    invoke-interface {v0, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 1115
    move-result v2

    .line 1116
    if-nez v2, :cond_58

    .line 1118
    :cond_56
    and-int/lit16 v2, v8, 0x180

    .line 1120
    if-ne v2, v9, :cond_57

    .line 1122
    goto :goto_30

    .line 1123
    :cond_57
    move v11, v6

    .line 1124
    :cond_58
    :goto_30
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1127
    move-result-object v2

    .line 1128
    if-nez v11, :cond_59

    .line 1130
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1133
    move-result-object v3

    .line 1134
    if-ne v2, v3, :cond_5a

    .line 1136
    :cond_59
    new-instance v2, Landroidx/compose/material3/el$f;

    .line 1138
    const/4 v12, 0x0

    .line 1139
    invoke-direct {v2, v13, v12}, Landroidx/compose/material3/el$f;-><init>(Landroidx/compose/material3/sx;Lkotlin/coroutines/Continuation;)V

    .line 1142
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1145
    :cond_5a
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 1147
    const/16 v19, 0x6

    .line 1149
    shr-int/lit8 v3, v8, 0x6

    .line 1151
    and-int/lit8 v3, v3, 0xe

    .line 1153
    invoke-static {v13, v2, v0, v3}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 1156
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 1159
    goto :goto_31

    .line 1160
    :cond_5b
    const v2, 0x2c9d8732

    .line 1163
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 1166
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 1169
    :goto_31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1172
    move-result v2

    .line 1173
    if-eqz v2, :cond_5c

    .line 1175
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1178
    :cond_5c
    move-object v3, v13

    .line 1179
    move-wide/from16 v12, v27

    .line 1181
    move-object/from16 v16, v31

    .line 1183
    move-object/from16 v2, v35

    .line 1185
    move/from16 v4, v36

    .line 1187
    move/from16 v5, v37

    .line 1189
    move-object/from16 v6, v38

    .line 1191
    move-wide/from16 v7, v39

    .line 1193
    move-wide/from16 v9, v41

    .line 1195
    move/from16 v11, v43

    .line 1197
    move-object/from16 v14, v44

    .line 1199
    move-object/from16 v15, v45

    .line 1201
    goto :goto_32

    .line 1202
    :cond_5d
    move-object v0, v5

    .line 1203
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 1206
    move-wide/from16 v7, p6

    .line 1208
    move-object/from16 v14, p13

    .line 1210
    move-object/from16 v16, p15

    .line 1212
    move v4, v10

    .line 1213
    move v5, v11

    .line 1214
    move-object v2, v12

    .line 1215
    move-object v3, v13

    .line 1216
    move-object v6, v15

    .line 1217
    move-wide/from16 v9, p8

    .line 1219
    move/from16 v11, p10

    .line 1221
    move-wide/from16 v12, p11

    .line 1223
    move-object/from16 v15, p14

    .line 1225
    :goto_32
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1228
    move-result-object v21

    .line 1229
    if-eqz v21, :cond_5e

    .line 1231
    new-instance v0, Landroidx/compose/material3/ok;

    .line 1233
    move-object/from16 v17, p16

    .line 1235
    move/from16 v18, p18

    .line 1237
    move/from16 v19, p19

    .line 1239
    move/from16 v20, p20

    .line 1241
    invoke-direct/range {v0 .. v20}, Landroidx/compose/material3/ok;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;III)V

    .line 1244
    move-object/from16 v1, v21

    .line 1246
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1248
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1251
    :cond_5e
    return-void
.end method

.method public static final u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 30
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for Binary compatibility. Use overload with sheetGesturesEnabled param."
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p17

    .line 3
    move/from16 v1, p18

    .line 5
    move/from16 v2, p19

    .line 7
    const v3, 0x38db610c

    .line 10
    move-object/from16 v4, p16

    .line 12
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v2, 0x1

    .line 18
    if-eqz v5, :cond_0

    .line 20
    or-int/lit8 v5, v0, 0x6

    .line 22
    move v8, v5

    .line 23
    move-object/from16 v5, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v5, v0, 0x6

    .line 28
    if-nez v5, :cond_2

    .line 30
    move-object/from16 v5, p0

    .line 32
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 35
    move-result v8

    .line 36
    if-eqz v8, :cond_1

    .line 38
    const/4 v8, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v8, 0x2

    .line 41
    :goto_0
    or-int/2addr v8, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v5, p0

    .line 45
    move v8, v0

    .line 46
    :goto_1
    and-int/lit8 v9, v2, 0x2

    .line 48
    if-eqz v9, :cond_4

    .line 50
    or-int/lit8 v8, v8, 0x30

    .line 52
    :cond_3
    move-object/from16 v12, p1

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    and-int/lit8 v12, v0, 0x30

    .line 57
    if-nez v12, :cond_3

    .line 59
    move-object/from16 v12, p1

    .line 61
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result v13

    .line 65
    if-eqz v13, :cond_5

    .line 67
    const/16 v13, 0x20

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v13, 0x10

    .line 72
    :goto_2
    or-int/2addr v8, v13

    .line 73
    :goto_3
    and-int/lit16 v13, v0, 0x180

    .line 75
    if-nez v13, :cond_8

    .line 77
    and-int/lit8 v13, v2, 0x4

    .line 79
    if-nez v13, :cond_6

    .line 81
    move-object/from16 v13, p2

    .line 83
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v16

    .line 87
    if-eqz v16, :cond_7

    .line 89
    const/16 v16, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_6
    move-object/from16 v13, p2

    .line 94
    :cond_7
    const/16 v16, 0x80

    .line 96
    :goto_4
    or-int v8, v8, v16

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    move-object/from16 v13, p2

    .line 101
    :goto_5
    and-int/lit8 v16, v2, 0x8

    .line 103
    if-eqz v16, :cond_a

    .line 105
    or-int/lit16 v8, v8, 0xc00

    .line 107
    :cond_9
    move/from16 v6, p3

    .line 109
    goto :goto_7

    .line 110
    :cond_a
    and-int/lit16 v6, v0, 0xc00

    .line 112
    if-nez v6, :cond_9

    .line 114
    move/from16 v6, p3

    .line 116
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 119
    move-result v17

    .line 120
    if-eqz v17, :cond_b

    .line 122
    const/16 v17, 0x800

    .line 124
    goto :goto_6

    .line 125
    :cond_b
    const/16 v17, 0x400

    .line 127
    :goto_6
    or-int v8, v8, v17

    .line 129
    :goto_7
    and-int/lit16 v7, v0, 0x6000

    .line 131
    if-nez v7, :cond_e

    .line 133
    and-int/lit8 v7, v2, 0x10

    .line 135
    if-nez v7, :cond_c

    .line 137
    move-object/from16 v7, p4

    .line 139
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 142
    move-result v18

    .line 143
    if-eqz v18, :cond_d

    .line 145
    const/16 v18, 0x4000

    .line 147
    goto :goto_8

    .line 148
    :cond_c
    move-object/from16 v7, p4

    .line 150
    :cond_d
    const/16 v18, 0x2000

    .line 152
    :goto_8
    or-int v8, v8, v18

    .line 154
    goto :goto_9

    .line 155
    :cond_e
    move-object/from16 v7, p4

    .line 157
    :goto_9
    const/high16 v18, 0x30000

    .line 159
    and-int v18, v0, v18

    .line 161
    if-nez v18, :cond_10

    .line 163
    and-int/lit8 v18, v2, 0x20

    .line 165
    move-wide/from16 v10, p5

    .line 167
    if-nez v18, :cond_f

    .line 169
    invoke-interface {v4, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 172
    move-result v20

    .line 173
    if-eqz v20, :cond_f

    .line 175
    const/high16 v20, 0x20000

    .line 177
    goto :goto_a

    .line 178
    :cond_f
    const/high16 v20, 0x10000

    .line 180
    :goto_a
    or-int v8, v8, v20

    .line 182
    goto :goto_b

    .line 183
    :cond_10
    move-wide/from16 v10, p5

    .line 185
    :goto_b
    const/high16 v20, 0x180000

    .line 187
    and-int v20, v0, v20

    .line 189
    if-nez v20, :cond_12

    .line 191
    and-int/lit8 v20, v2, 0x40

    .line 193
    move-wide/from16 v14, p7

    .line 195
    if-nez v20, :cond_11

    .line 197
    invoke-interface {v4, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 200
    move-result v22

    .line 201
    if-eqz v22, :cond_11

    .line 203
    const/high16 v22, 0x100000

    .line 205
    goto :goto_c

    .line 206
    :cond_11
    const/high16 v22, 0x80000

    .line 208
    :goto_c
    or-int v8, v8, v22

    .line 210
    goto :goto_d

    .line 211
    :cond_12
    move-wide/from16 v14, p7

    .line 213
    :goto_d
    and-int/lit16 v3, v2, 0x80

    .line 215
    const/high16 v23, 0xc00000

    .line 217
    if-eqz v3, :cond_13

    .line 219
    or-int v8, v8, v23

    .line 221
    move/from16 v0, p9

    .line 223
    goto :goto_f

    .line 224
    :cond_13
    and-int v23, v0, v23

    .line 226
    move/from16 v0, p9

    .line 228
    if-nez v23, :cond_15

    .line 230
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 233
    move-result v23

    .line 234
    if-eqz v23, :cond_14

    .line 236
    const/high16 v23, 0x800000

    .line 238
    goto :goto_e

    .line 239
    :cond_14
    const/high16 v23, 0x400000

    .line 241
    :goto_e
    or-int v8, v8, v23

    .line 243
    :cond_15
    :goto_f
    const/high16 v23, 0x6000000

    .line 245
    and-int v23, p17, v23

    .line 247
    if-nez v23, :cond_17

    .line 249
    and-int/lit16 v0, v2, 0x100

    .line 251
    move-wide/from16 v5, p10

    .line 253
    if-nez v0, :cond_16

    .line 255
    invoke-interface {v4, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_16

    .line 261
    const/high16 v0, 0x4000000

    .line 263
    goto :goto_10

    .line 264
    :cond_16
    const/high16 v0, 0x2000000

    .line 266
    :goto_10
    or-int/2addr v8, v0

    .line 267
    goto :goto_11

    .line 268
    :cond_17
    move-wide/from16 v5, p10

    .line 270
    :goto_11
    and-int/lit16 v0, v2, 0x200

    .line 272
    const/high16 v23, 0x30000000

    .line 274
    if-eqz v0, :cond_19

    .line 276
    or-int v8, v8, v23

    .line 278
    :cond_18
    move/from16 v23, v0

    .line 280
    move-object/from16 v0, p12

    .line 282
    goto :goto_13

    .line 283
    :cond_19
    and-int v23, p17, v23

    .line 285
    if-nez v23, :cond_18

    .line 287
    move/from16 v23, v0

    .line 289
    move-object/from16 v0, p12

    .line 291
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 294
    move-result v24

    .line 295
    if-eqz v24, :cond_1a

    .line 297
    const/high16 v24, 0x20000000

    .line 299
    goto :goto_12

    .line 300
    :cond_1a
    const/high16 v24, 0x10000000

    .line 302
    :goto_12
    or-int v8, v8, v24

    .line 304
    :goto_13
    and-int/lit8 v24, v1, 0x6

    .line 306
    if-nez v24, :cond_1d

    .line 308
    and-int/lit16 v0, v2, 0x400

    .line 310
    if-nez v0, :cond_1b

    .line 312
    move-object/from16 v0, p13

    .line 314
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 317
    move-result v24

    .line 318
    if-eqz v24, :cond_1c

    .line 320
    const/16 v17, 0x4

    .line 322
    goto :goto_14

    .line 323
    :cond_1b
    move-object/from16 v0, p13

    .line 325
    :cond_1c
    const/16 v17, 0x2

    .line 327
    :goto_14
    or-int v17, v1, v17

    .line 329
    goto :goto_15

    .line 330
    :cond_1d
    move-object/from16 v0, p13

    .line 332
    move/from16 v17, v1

    .line 334
    :goto_15
    and-int/lit16 v0, v2, 0x800

    .line 336
    if-eqz v0, :cond_1e

    .line 338
    or-int/lit8 v17, v17, 0x30

    .line 340
    move/from16 v24, v0

    .line 342
    :goto_16
    move/from16 v0, v17

    .line 344
    goto :goto_18

    .line 345
    :cond_1e
    and-int/lit8 v24, v1, 0x30

    .line 347
    if-nez v24, :cond_20

    .line 349
    move/from16 v24, v0

    .line 351
    move-object/from16 v0, p14

    .line 353
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 356
    move-result v25

    .line 357
    if-eqz v25, :cond_1f

    .line 359
    const/16 v18, 0x20

    .line 361
    goto :goto_17

    .line 362
    :cond_1f
    const/16 v18, 0x10

    .line 364
    :goto_17
    or-int v17, v17, v18

    .line 366
    goto :goto_16

    .line 367
    :cond_20
    move/from16 v24, v0

    .line 369
    move-object/from16 v0, p14

    .line 371
    goto :goto_16

    .line 372
    :goto_18
    move/from16 v17, v3

    .line 374
    and-int/lit16 v3, v2, 0x1000

    .line 376
    if-eqz v3, :cond_22

    .line 378
    or-int/lit16 v0, v0, 0x180

    .line 380
    :cond_21
    move-object/from16 v3, p15

    .line 382
    goto :goto_1a

    .line 383
    :cond_22
    and-int/lit16 v3, v1, 0x180

    .line 385
    if-nez v3, :cond_21

    .line 387
    move-object/from16 v3, p15

    .line 389
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 392
    move-result v18

    .line 393
    if-eqz v18, :cond_23

    .line 395
    const/16 v20, 0x100

    .line 397
    goto :goto_19

    .line 398
    :cond_23
    const/16 v20, 0x80

    .line 400
    :goto_19
    or-int v0, v0, v20

    .line 402
    :goto_1a
    const v18, 0x12492493

    .line 405
    and-int v1, v8, v18

    .line 407
    const v3, 0x12492492

    .line 410
    const/4 v5, 0x0

    .line 411
    if-ne v1, v3, :cond_25

    .line 413
    and-int/lit16 v1, v0, 0x93

    .line 415
    const/16 v3, 0x92

    .line 417
    if-eq v1, v3, :cond_24

    .line 419
    goto :goto_1b

    .line 420
    :cond_24
    move v1, v5

    .line 421
    goto :goto_1c

    .line 422
    :cond_25
    :goto_1b
    const/4 v1, 0x1

    .line 423
    :goto_1c
    and-int/lit8 v3, v8, 0x1

    .line 425
    invoke-interface {v4, v1, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 428
    move-result v1

    .line 429
    if-eqz v1, :cond_3b

    .line 431
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 434
    and-int/lit8 v1, p17, 0x1

    .line 436
    const v6, -0x380001

    .line 439
    const v18, -0x70001

    .line 442
    const v19, -0xe001

    .line 445
    const p16, -0xe000001

    .line 448
    const/4 v3, 0x3

    .line 449
    if-eqz v1, :cond_2d

    .line 451
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 454
    move-result v1

    .line 455
    if-eqz v1, :cond_26

    .line 457
    goto :goto_1d

    .line 458
    :cond_26
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 461
    and-int/lit8 v1, v2, 0x4

    .line 463
    if-eqz v1, :cond_27

    .line 465
    and-int/lit16 v8, v8, -0x381

    .line 467
    :cond_27
    and-int/lit8 v1, v2, 0x10

    .line 469
    if-eqz v1, :cond_28

    .line 471
    and-int v8, v8, v19

    .line 473
    :cond_28
    and-int/lit8 v1, v2, 0x20

    .line 475
    if-eqz v1, :cond_29

    .line 477
    and-int v8, v8, v18

    .line 479
    :cond_29
    and-int/lit8 v1, v2, 0x40

    .line 481
    if-eqz v1, :cond_2a

    .line 483
    and-int/2addr v8, v6

    .line 484
    :cond_2a
    and-int/lit16 v1, v2, 0x100

    .line 486
    if-eqz v1, :cond_2b

    .line 488
    and-int v8, v8, p16

    .line 490
    :cond_2b
    and-int/lit16 v1, v2, 0x400

    .line 492
    if-eqz v1, :cond_2c

    .line 494
    and-int/lit8 v0, v0, -0xf

    .line 496
    :cond_2c
    move-object/from16 v17, p12

    .line 498
    move-object/from16 v18, p13

    .line 500
    move-object/from16 v19, p14

    .line 502
    move v1, v3

    .line 503
    move-object v9, v7

    .line 504
    move-object v5, v12

    .line 505
    move-object v6, v13

    .line 506
    move-wide v12, v14

    .line 507
    move/from16 v7, p3

    .line 509
    move/from16 v14, p9

    .line 511
    move-wide/from16 v15, p10

    .line 513
    goto/16 :goto_25

    .line 515
    :cond_2d
    :goto_1d
    if-eqz v9, :cond_2e

    .line 517
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 519
    move-object v12, v1

    .line 520
    :cond_2e
    and-int/lit8 v1, v2, 0x4

    .line 522
    if-eqz v1, :cond_2f

    .line 524
    const/4 v1, 0x0

    .line 525
    invoke-static {v5, v1, v4, v5, v3}, Landroidx/compose/material3/el;->W(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 528
    move-result-object v1

    .line 529
    and-int/lit16 v8, v8, -0x381

    .line 531
    move-object v13, v1

    .line 532
    :cond_2f
    if-eqz v16, :cond_30

    .line 534
    sget-object v1, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 536
    invoke-virtual {v1}, Landroidx/compose/material3/y2;->l()F

    .line 539
    move-result v1

    .line 540
    goto :goto_1e

    .line 541
    :cond_30
    move/from16 v1, p3

    .line 543
    :goto_1e
    and-int/lit8 v9, v2, 0x10

    .line 545
    move/from16 v16, v3

    .line 547
    const/4 v3, 0x6

    .line 548
    if-eqz v9, :cond_31

    .line 550
    sget-object v7, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 552
    invoke-virtual {v7, v4, v3}, Landroidx/compose/material3/y2;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 555
    move-result-object v7

    .line 556
    and-int v8, v8, v19

    .line 558
    :cond_31
    and-int/lit8 v9, v2, 0x20

    .line 560
    if-eqz v9, :cond_32

    .line 562
    sget-object v9, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 564
    invoke-virtual {v9, v4, v3}, Landroidx/compose/material3/y2;->f(Landroidx/compose/runtime/h0;I)J

    .line 567
    move-result-wide v9

    .line 568
    and-int v8, v8, v18

    .line 570
    goto :goto_1f

    .line 571
    :cond_32
    move-wide v9, v10

    .line 572
    :goto_1f
    and-int/lit8 v11, v2, 0x40

    .line 574
    if-eqz v11, :cond_33

    .line 576
    shr-int/lit8 v11, v8, 0xf

    .line 578
    and-int/lit8 v11, v11, 0xe

    .line 580
    invoke-static {v9, v10, v4, v11}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 583
    move-result-wide v14

    .line 584
    and-int/2addr v8, v6

    .line 585
    :cond_33
    if-eqz v17, :cond_34

    .line 587
    int-to-float v5, v5

    .line 588
    goto :goto_20

    .line 589
    :cond_34
    move/from16 v5, p9

    .line 591
    :goto_20
    and-int/lit16 v6, v2, 0x100

    .line 593
    if-eqz v6, :cond_35

    .line 595
    sget-object v6, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 597
    invoke-virtual {v6, v4, v3}, Landroidx/compose/material3/y2;->k(Landroidx/compose/runtime/h0;I)J

    .line 600
    move-result-wide v17

    .line 601
    and-int v3, v8, p16

    .line 603
    move v8, v3

    .line 604
    goto :goto_21

    .line 605
    :cond_35
    move-wide/from16 v17, p10

    .line 607
    :goto_21
    if-eqz v23, :cond_36

    .line 609
    sget-object v3, Landroidx/compose/material3/v6;->a:Landroidx/compose/material3/v6;

    .line 611
    invoke-virtual {v3}, Landroidx/compose/material3/v6;->a()Lkotlin/jvm/functions/Function2;

    .line 614
    move-result-object v3

    .line 615
    goto :goto_22

    .line 616
    :cond_36
    move-object/from16 v3, p12

    .line 618
    :goto_22
    and-int/lit16 v6, v2, 0x400

    .line 620
    if-eqz v6, :cond_37

    .line 622
    sget-object v6, Landroidx/compose/material3/el$g;->a:Landroidx/compose/material3/el$g;

    .line 624
    and-int/lit8 v0, v0, -0xf

    .line 626
    goto :goto_23

    .line 627
    :cond_37
    move-object/from16 v6, p13

    .line 629
    :goto_23
    if-eqz v24, :cond_38

    .line 631
    sget-object v11, Landroidx/compose/material3/gk;->a:Landroidx/compose/material3/gk;

    .line 633
    invoke-virtual {v11}, Landroidx/compose/material3/gk;->a()Landroidx/compose/material3/nl;

    .line 636
    move-result-object v11

    .line 637
    move-object/from16 v19, v11

    .line 639
    :goto_24
    move-wide v10, v9

    .line 640
    move-object v9, v7

    .line 641
    move v7, v1

    .line 642
    move/from16 v1, v16

    .line 644
    move-wide/from16 v26, v17

    .line 646
    move-object/from16 v17, v3

    .line 648
    move-object/from16 v18, v6

    .line 650
    move-object v6, v13

    .line 651
    move-wide/from16 v28, v14

    .line 653
    move v14, v5

    .line 654
    move-object v5, v12

    .line 655
    move-wide/from16 v12, v28

    .line 657
    move-wide/from16 v15, v26

    .line 659
    goto :goto_25

    .line 660
    :cond_38
    move-object/from16 v19, p14

    .line 662
    goto :goto_24

    .line 663
    :goto_25
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->i0()V

    .line 666
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 669
    move-result v3

    .line 670
    if-eqz v3, :cond_39

    .line 672
    const-string v3, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:237)"

    .line 674
    move/from16 p1, v1

    .line 676
    const v1, 0x38db610c

    .line 679
    invoke-static {v1, v8, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 682
    goto :goto_26

    .line 683
    :cond_39
    move/from16 p1, v1

    .line 685
    :goto_26
    and-int/lit8 v1, v8, 0xe

    .line 687
    or-int/lit16 v1, v1, 0x6000

    .line 689
    and-int/lit8 v3, v8, 0x70

    .line 691
    or-int/2addr v1, v3

    .line 692
    and-int/lit16 v3, v8, 0x380

    .line 694
    or-int/2addr v1, v3

    .line 695
    and-int/lit16 v3, v8, 0x1c00

    .line 697
    or-int/2addr v1, v3

    .line 698
    shl-int/lit8 v3, v8, 0x3

    .line 700
    const/high16 v20, 0x70000

    .line 702
    and-int v20, v3, v20

    .line 704
    or-int v1, v1, v20

    .line 706
    const/high16 v20, 0x380000

    .line 708
    and-int v20, v3, v20

    .line 710
    or-int v1, v1, v20

    .line 712
    const/high16 v20, 0x1c00000

    .line 714
    and-int v20, v3, v20

    .line 716
    or-int v1, v1, v20

    .line 718
    const/high16 v20, 0xe000000

    .line 720
    and-int v20, v3, v20

    .line 722
    or-int v1, v1, v20

    .line 724
    const/high16 v20, 0x70000000

    .line 726
    and-int v3, v3, v20

    .line 728
    or-int v22, v1, v3

    .line 730
    shr-int/lit8 v1, v8, 0x1b

    .line 732
    and-int/lit8 v1, v1, 0xe

    .line 734
    shl-int/lit8 v0, v0, 0x3

    .line 736
    and-int/lit8 v3, v0, 0x70

    .line 738
    or-int/2addr v1, v3

    .line 739
    and-int/lit16 v3, v0, 0x380

    .line 741
    or-int/2addr v1, v3

    .line 742
    and-int/lit16 v0, v0, 0x1c00

    .line 744
    or-int v23, v1, v0

    .line 746
    const/16 v24, 0x0

    .line 748
    const/4 v8, 0x1

    .line 749
    move-object/from16 v20, p15

    .line 751
    move-object/from16 v21, v4

    .line 753
    move-object/from16 v4, p0

    .line 755
    invoke-static/range {v4 .. v24}, Landroidx/compose/material3/el;->t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 758
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 761
    move-result v0

    .line 762
    if-eqz v0, :cond_3a

    .line 764
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 767
    :cond_3a
    move-wide v3, v12

    .line 768
    move-object v12, v5

    .line 769
    move-object v5, v9

    .line 770
    move-wide v8, v3

    .line 771
    move-object v3, v6

    .line 772
    move v4, v7

    .line 773
    move-wide v6, v10

    .line 774
    move v10, v14

    .line 775
    move-object/from16 v13, v17

    .line 777
    move-object/from16 v14, v18

    .line 779
    goto :goto_27

    .line 780
    :cond_3b
    move-object/from16 v21, v4

    .line 782
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 785
    move/from16 v4, p3

    .line 787
    move-object/from16 v19, p14

    .line 789
    move-object v5, v7

    .line 790
    move-wide v6, v10

    .line 791
    move-object v3, v13

    .line 792
    move-wide v8, v14

    .line 793
    move/from16 v10, p9

    .line 795
    move-wide/from16 v15, p10

    .line 797
    move-object/from16 v13, p12

    .line 799
    move-object/from16 v14, p13

    .line 801
    :goto_27
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 804
    move-result-object v20

    .line 805
    if-eqz v20, :cond_3c

    .line 807
    new-instance v0, Landroidx/compose/material3/wk;

    .line 809
    move-object/from16 v1, v19

    .line 811
    move/from16 v19, v2

    .line 813
    move-object v2, v12

    .line 814
    move-wide v11, v15

    .line 815
    move-object v15, v1

    .line 816
    move-object/from16 v1, p0

    .line 818
    move-object/from16 v16, p15

    .line 820
    move/from16 v17, p17

    .line 822
    move/from16 v18, p18

    .line 824
    invoke-direct/range {v0 .. v19}, Landroidx/compose/material3/wk;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;III)V

    .line 827
    move-object/from16 v1, v20

    .line 829
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 831
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 834
    :cond_3c
    return-void
.end method

.method public static final v(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 43
    .param p0    # Landroidx/compose/foundation/layout/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/sx;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p16    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p17    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p18    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/h0;",
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material3/sx;",
            "FZ",
            "Landroidx/compose/ui/graphics/j5;",
            "JJF",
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
            "+",
            "Landroidx/compose/foundation/layout/qa;",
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
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v5, p4

    .line 7
    move/from16 v0, p19

    .line 9
    move/from16 v3, p20

    .line 11
    move/from16 v4, p21

    .line 13
    const v6, -0x23aaf70

    .line 16
    move-object/from16 v7, p18

    .line 18
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v7

    .line 22
    const/high16 v8, -0x80000000

    .line 24
    and-int/2addr v8, v4

    .line 25
    if-eqz v8, :cond_0

    .line 27
    or-int/lit8 v8, v0, 0x6

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    and-int/lit8 v8, v0, 0x6

    .line 32
    if-nez v8, :cond_2

    .line 34
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 37
    move-result v8

    .line 38
    if-eqz v8, :cond_1

    .line 40
    const/4 v8, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v8, 0x2

    .line 43
    :goto_0
    or-int/2addr v8, v0

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move v8, v0

    .line 46
    :goto_1
    and-int/lit8 v11, v4, 0x1

    .line 48
    if-eqz v11, :cond_3

    .line 50
    or-int/lit8 v8, v8, 0x30

    .line 52
    goto :goto_4

    .line 53
    :cond_3
    and-int/lit8 v11, v0, 0x30

    .line 55
    if-nez v11, :cond_6

    .line 57
    and-int/lit8 v11, v0, 0x40

    .line 59
    if-nez v11, :cond_4

    .line 61
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result v11

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 69
    move-result v11

    .line 70
    :goto_2
    if-eqz v11, :cond_5

    .line 72
    const/16 v11, 0x20

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/16 v11, 0x10

    .line 77
    :goto_3
    or-int/2addr v8, v11

    .line 78
    :cond_6
    :goto_4
    and-int/lit8 v11, v4, 0x2

    .line 80
    if-eqz v11, :cond_8

    .line 82
    or-int/lit16 v8, v8, 0x180

    .line 84
    :cond_7
    move-object/from16 v11, p2

    .line 86
    goto :goto_6

    .line 87
    :cond_8
    and-int/lit16 v11, v0, 0x180

    .line 89
    if-nez v11, :cond_7

    .line 91
    move-object/from16 v11, p2

    .line 93
    invoke-interface {v7, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 96
    move-result v16

    .line 97
    if-eqz v16, :cond_9

    .line 99
    const/16 v16, 0x100

    .line 101
    goto :goto_5

    .line 102
    :cond_9
    const/16 v16, 0x80

    .line 104
    :goto_5
    or-int v8, v8, v16

    .line 106
    :goto_6
    and-int/lit8 v16, v4, 0x4

    .line 108
    const/16 v17, 0x800

    .line 110
    const/16 v18, 0x400

    .line 112
    if-eqz v16, :cond_b

    .line 114
    or-int/lit16 v8, v8, 0xc00

    .line 116
    :cond_a
    move-object/from16 v9, p3

    .line 118
    goto :goto_8

    .line 119
    :cond_b
    and-int/lit16 v9, v0, 0xc00

    .line 121
    if-nez v9, :cond_a

    .line 123
    move-object/from16 v9, p3

    .line 125
    invoke-interface {v7, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 128
    move-result v16

    .line 129
    if-eqz v16, :cond_c

    .line 131
    move/from16 v16, v17

    .line 133
    goto :goto_7

    .line 134
    :cond_c
    move/from16 v16, v18

    .line 136
    :goto_7
    or-int v8, v8, v16

    .line 138
    :goto_8
    and-int/lit8 v16, v4, 0x8

    .line 140
    const/16 v20, 0x2000

    .line 142
    if-eqz v16, :cond_d

    .line 144
    or-int/lit16 v8, v8, 0x6000

    .line 146
    goto :goto_a

    .line 147
    :cond_d
    and-int/lit16 v14, v0, 0x6000

    .line 149
    if-nez v14, :cond_f

    .line 151
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 154
    move-result v14

    .line 155
    if-eqz v14, :cond_e

    .line 157
    const/16 v14, 0x4000

    .line 159
    goto :goto_9

    .line 160
    :cond_e
    move/from16 v14, v20

    .line 162
    :goto_9
    or-int/2addr v8, v14

    .line 163
    :cond_f
    :goto_a
    and-int/lit8 v14, v4, 0x10

    .line 165
    const/high16 v21, 0x10000

    .line 167
    const/high16 v22, 0x20000

    .line 169
    const/high16 v23, 0x30000

    .line 171
    if-eqz v14, :cond_10

    .line 173
    or-int v8, v8, v23

    .line 175
    move-object/from16 v15, p5

    .line 177
    goto :goto_c

    .line 178
    :cond_10
    and-int v24, v0, v23

    .line 180
    move-object/from16 v15, p5

    .line 182
    if-nez v24, :cond_12

    .line 184
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 187
    move-result v25

    .line 188
    if-eqz v25, :cond_11

    .line 190
    move/from16 v25, v22

    .line 192
    goto :goto_b

    .line 193
    :cond_11
    move/from16 v25, v21

    .line 195
    :goto_b
    or-int v8, v8, v25

    .line 197
    :cond_12
    :goto_c
    const/high16 v25, 0x180000

    .line 199
    and-int v26, v0, v25

    .line 201
    if-nez v26, :cond_14

    .line 203
    and-int/lit8 v26, v4, 0x20

    .line 205
    move-object/from16 v12, p6

    .line 207
    if-nez v26, :cond_13

    .line 209
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 212
    move-result v27

    .line 213
    if-eqz v27, :cond_13

    .line 215
    const/high16 v27, 0x100000

    .line 217
    goto :goto_d

    .line 218
    :cond_13
    const/high16 v27, 0x80000

    .line 220
    :goto_d
    or-int v8, v8, v27

    .line 222
    goto :goto_e

    .line 223
    :cond_14
    move-object/from16 v12, p6

    .line 225
    :goto_e
    and-int/lit8 v27, v4, 0x40

    .line 227
    const/high16 v28, 0xc00000

    .line 229
    if-eqz v27, :cond_15

    .line 231
    or-int v8, v8, v28

    .line 233
    move/from16 v10, p7

    .line 235
    goto :goto_10

    .line 236
    :cond_15
    and-int v29, v0, v28

    .line 238
    move/from16 v10, p7

    .line 240
    if-nez v29, :cond_17

    .line 242
    invoke-interface {v7, v10}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 245
    move-result v30

    .line 246
    if-eqz v30, :cond_16

    .line 248
    const/high16 v30, 0x800000

    .line 250
    goto :goto_f

    .line 251
    :cond_16
    const/high16 v30, 0x400000

    .line 253
    :goto_f
    or-int v8, v8, v30

    .line 255
    :cond_17
    :goto_10
    and-int/lit16 v13, v4, 0x80

    .line 257
    const/high16 v31, 0x6000000

    .line 259
    if-eqz v13, :cond_18

    .line 261
    or-int v8, v8, v31

    .line 263
    move/from16 v6, p8

    .line 265
    goto :goto_12

    .line 266
    :cond_18
    and-int v31, v0, v31

    .line 268
    move/from16 v6, p8

    .line 270
    if-nez v31, :cond_1a

    .line 272
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 275
    move-result v32

    .line 276
    if-eqz v32, :cond_19

    .line 278
    const/high16 v32, 0x4000000

    .line 280
    goto :goto_11

    .line 281
    :cond_19
    const/high16 v32, 0x2000000

    .line 283
    :goto_11
    or-int v8, v8, v32

    .line 285
    :cond_1a
    :goto_12
    const/high16 v32, 0x30000000

    .line 287
    and-int v32, v0, v32

    .line 289
    if-nez v32, :cond_1d

    .line 291
    and-int/lit16 v0, v4, 0x100

    .line 293
    if-nez v0, :cond_1b

    .line 295
    move-object/from16 v0, p9

    .line 297
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 300
    move-result v32

    .line 301
    if-eqz v32, :cond_1c

    .line 303
    const/high16 v32, 0x20000000

    .line 305
    goto :goto_13

    .line 306
    :cond_1b
    move-object/from16 v0, p9

    .line 308
    :cond_1c
    const/high16 v32, 0x10000000

    .line 310
    :goto_13
    or-int v8, v8, v32

    .line 312
    goto :goto_14

    .line 313
    :cond_1d
    move-object/from16 v0, p9

    .line 315
    :goto_14
    and-int/lit8 v32, v3, 0x6

    .line 317
    if-nez v32, :cond_20

    .line 319
    and-int/lit16 v0, v4, 0x200

    .line 321
    if-nez v0, :cond_1e

    .line 323
    move v0, v8

    .line 324
    move-wide/from16 v8, p10

    .line 326
    invoke-interface {v7, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 329
    move-result v32

    .line 330
    if-eqz v32, :cond_1f

    .line 332
    const/16 v32, 0x4

    .line 334
    goto :goto_15

    .line 335
    :cond_1e
    move v0, v8

    .line 336
    move-wide/from16 v8, p10

    .line 338
    :cond_1f
    const/16 v32, 0x2

    .line 340
    :goto_15
    or-int v32, v3, v32

    .line 342
    goto :goto_16

    .line 343
    :cond_20
    move v0, v8

    .line 344
    move-wide/from16 v8, p10

    .line 346
    move/from16 v32, v3

    .line 348
    :goto_16
    and-int/lit8 v33, v3, 0x30

    .line 350
    if-nez v33, :cond_22

    .line 352
    move/from16 p18, v0

    .line 354
    and-int/lit16 v0, v4, 0x400

    .line 356
    move-wide/from16 v8, p12

    .line 358
    if-nez v0, :cond_21

    .line 360
    invoke-interface {v7, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 363
    move-result v0

    .line 364
    if-eqz v0, :cond_21

    .line 366
    const/16 v19, 0x20

    .line 368
    goto :goto_17

    .line 369
    :cond_21
    const/16 v19, 0x10

    .line 371
    :goto_17
    or-int v32, v32, v19

    .line 373
    :goto_18
    move/from16 v0, v32

    .line 375
    goto :goto_19

    .line 376
    :cond_22
    move-wide/from16 v8, p12

    .line 378
    move/from16 p18, v0

    .line 380
    goto :goto_18

    .line 381
    :goto_19
    and-int/lit16 v6, v4, 0x800

    .line 383
    if-eqz v6, :cond_23

    .line 385
    or-int/lit16 v0, v0, 0x180

    .line 387
    goto :goto_1b

    .line 388
    :cond_23
    move/from16 v19, v0

    .line 390
    and-int/lit16 v0, v3, 0x180

    .line 392
    if-nez v0, :cond_25

    .line 394
    move/from16 v0, p14

    .line 396
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 399
    move-result v32

    .line 400
    if-eqz v32, :cond_24

    .line 402
    const/16 v16, 0x100

    .line 404
    goto :goto_1a

    .line 405
    :cond_24
    const/16 v16, 0x80

    .line 407
    :goto_1a
    or-int v16, v19, v16

    .line 409
    move/from16 v0, v16

    .line 411
    goto :goto_1b

    .line 412
    :cond_25
    move/from16 v0, p14

    .line 414
    move/from16 v0, v19

    .line 416
    :goto_1b
    move/from16 v16, v6

    .line 418
    and-int/lit16 v6, v4, 0x1000

    .line 420
    if-eqz v6, :cond_26

    .line 422
    or-int/lit16 v0, v0, 0xc00

    .line 424
    move/from16 v17, v0

    .line 426
    move-object/from16 v0, p15

    .line 428
    goto :goto_1d

    .line 429
    :cond_26
    move/from16 v19, v0

    .line 431
    and-int/lit16 v0, v3, 0xc00

    .line 433
    if-nez v0, :cond_28

    .line 435
    move-object/from16 v0, p15

    .line 437
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 440
    move-result v24

    .line 441
    if-eqz v24, :cond_27

    .line 443
    goto :goto_1c

    .line 444
    :cond_27
    move/from16 v17, v18

    .line 446
    :goto_1c
    or-int v17, v19, v17

    .line 448
    goto :goto_1d

    .line 449
    :cond_28
    move-object/from16 v0, p15

    .line 451
    move/from16 v17, v19

    .line 453
    :goto_1d
    and-int/lit16 v0, v3, 0x6000

    .line 455
    if-nez v0, :cond_2b

    .line 457
    and-int/lit16 v0, v4, 0x2000

    .line 459
    if-nez v0, :cond_29

    .line 461
    move-object/from16 v0, p16

    .line 463
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 466
    move-result v18

    .line 467
    if-eqz v18, :cond_2a

    .line 469
    const/16 v20, 0x4000

    .line 471
    goto :goto_1e

    .line 472
    :cond_29
    move-object/from16 v0, p16

    .line 474
    :cond_2a
    :goto_1e
    or-int v17, v17, v20

    .line 476
    goto :goto_1f

    .line 477
    :cond_2b
    move-object/from16 v0, p16

    .line 479
    :goto_1f
    and-int/lit16 v0, v4, 0x4000

    .line 481
    if-eqz v0, :cond_2d

    .line 483
    or-int v17, v17, v23

    .line 485
    :cond_2c
    move-object/from16 v0, p17

    .line 487
    goto :goto_20

    .line 488
    :cond_2d
    and-int v0, v3, v23

    .line 490
    if-nez v0, :cond_2c

    .line 492
    move-object/from16 v0, p17

    .line 494
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 497
    move-result v18

    .line 498
    if-eqz v18, :cond_2e

    .line 500
    move/from16 v21, v22

    .line 502
    :cond_2e
    or-int v17, v17, v21

    .line 504
    :goto_20
    const v18, 0x12492493

    .line 507
    and-int v0, p18, v18

    .line 509
    const v3, 0x12492492

    .line 512
    move/from16 v19, v6

    .line 514
    const/4 v6, 0x0

    .line 515
    if-ne v0, v3, :cond_30

    .line 517
    const v0, 0x12493

    .line 520
    and-int v0, v17, v0

    .line 522
    const v3, 0x12492

    .line 525
    if-eq v0, v3, :cond_2f

    .line 527
    goto :goto_21

    .line 528
    :cond_2f
    move v0, v6

    .line 529
    goto :goto_22

    .line 530
    :cond_30
    :goto_21
    const/4 v0, 0x1

    .line 531
    :goto_22
    and-int/lit8 v3, p18, 0x1

    .line 533
    invoke-interface {v7, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 536
    move-result v0

    .line 537
    if-eqz v0, :cond_5d

    .line 539
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u0()V

    .line 542
    and-int/lit8 v0, p19, 0x1

    .line 544
    const/4 v3, 0x0

    .line 545
    if-eqz v0, :cond_37

    .line 547
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->H()Z

    .line 550
    move-result v0

    .line 551
    if-eqz v0, :cond_31

    .line 553
    goto :goto_24

    .line 554
    :cond_31
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 557
    and-int/lit8 v0, v4, 0x20

    .line 559
    if-eqz v0, :cond_32

    .line 561
    const v0, -0x380001

    .line 564
    and-int v0, p18, v0

    .line 566
    goto :goto_23

    .line 567
    :cond_32
    move/from16 v0, p18

    .line 569
    :goto_23
    and-int/lit16 v13, v4, 0x100

    .line 571
    if-eqz v13, :cond_33

    .line 573
    const v13, -0x70000001

    .line 576
    and-int/2addr v0, v13

    .line 577
    :cond_33
    and-int/lit16 v13, v4, 0x200

    .line 579
    if-eqz v13, :cond_34

    .line 581
    and-int/lit8 v17, v17, -0xf

    .line 583
    :cond_34
    and-int/lit16 v13, v4, 0x400

    .line 585
    if-eqz v13, :cond_35

    .line 587
    and-int/lit8 v17, v17, -0x71

    .line 589
    :cond_35
    and-int/lit16 v13, v4, 0x2000

    .line 591
    if-eqz v13, :cond_36

    .line 593
    const v13, -0xe001

    .line 596
    and-int v17, v17, v13

    .line 598
    :cond_36
    move/from16 v13, p8

    .line 600
    move-object/from16 v14, p15

    .line 602
    move v4, v0

    .line 603
    move-wide/from16 v22, v8

    .line 605
    move v3, v10

    .line 606
    move-object v0, v15

    .line 607
    move/from16 v6, v17

    .line 609
    move-object/from16 v8, p9

    .line 611
    move-wide/from16 v9, p10

    .line 613
    move-object/from16 v15, p16

    .line 615
    goto/16 :goto_2d

    .line 617
    :cond_37
    :goto_24
    if-eqz v14, :cond_38

    .line 619
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 621
    move-object v15, v0

    .line 622
    :cond_38
    and-int/lit8 v0, v4, 0x20

    .line 624
    if-eqz v0, :cond_39

    .line 626
    const/4 v0, 0x3

    .line 627
    invoke-static {v6, v3, v7, v6, v0}, Landroidx/compose/material3/el;->W(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;

    .line 630
    move-result-object v0

    .line 631
    const v12, -0x380001

    .line 634
    and-int v12, p18, v12

    .line 636
    move/from16 v42, v12

    .line 638
    move-object v12, v0

    .line 639
    move/from16 v0, v42

    .line 641
    goto :goto_25

    .line 642
    :cond_39
    move/from16 v0, p18

    .line 644
    :goto_25
    if-eqz v27, :cond_3a

    .line 646
    sget-object v10, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 648
    invoke-virtual {v10}, Landroidx/compose/material3/y2;->l()F

    .line 651
    move-result v10

    .line 652
    :cond_3a
    if-eqz v13, :cond_3b

    .line 654
    const/4 v13, 0x1

    .line 655
    goto :goto_26

    .line 656
    :cond_3b
    move/from16 v13, p8

    .line 658
    :goto_26
    and-int/lit16 v14, v4, 0x100

    .line 660
    if-eqz v14, :cond_3c

    .line 662
    sget-object v14, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 664
    const/4 v3, 0x6

    .line 665
    invoke-virtual {v14, v7, v3}, Landroidx/compose/material3/y2;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 668
    move-result-object v14

    .line 669
    const v20, -0x70000001

    .line 672
    and-int v0, v0, v20

    .line 674
    goto :goto_27

    .line 675
    :cond_3c
    const/4 v3, 0x6

    .line 676
    move-object/from16 v14, p9

    .line 678
    :goto_27
    and-int/lit16 v6, v4, 0x200

    .line 680
    if-eqz v6, :cond_3d

    .line 682
    sget-object v6, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 684
    invoke-virtual {v6, v7, v3}, Landroidx/compose/material3/y2;->f(Landroidx/compose/runtime/h0;I)J

    .line 687
    move-result-wide v22

    .line 688
    and-int/lit8 v17, v17, -0xf

    .line 690
    move-wide/from16 v8, v22

    .line 692
    goto :goto_28

    .line 693
    :cond_3d
    move-wide/from16 v8, p10

    .line 695
    :goto_28
    and-int/lit16 v3, v4, 0x400

    .line 697
    if-eqz v3, :cond_3e

    .line 699
    and-int/lit8 v3, v17, 0xe

    .line 701
    invoke-static {v8, v9, v7, v3}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 704
    move-result-wide v22

    .line 705
    and-int/lit8 v3, v17, -0x71

    .line 707
    move/from16 v17, v3

    .line 709
    goto :goto_29

    .line 710
    :cond_3e
    move-wide/from16 v22, p12

    .line 712
    :goto_29
    if-eqz v16, :cond_3f

    .line 714
    sget-object v3, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 716
    invoke-virtual {v3}, Landroidx/compose/material3/y2;->g()F

    .line 719
    move-result v3

    .line 720
    goto :goto_2a

    .line 721
    :cond_3f
    move/from16 v3, p14

    .line 723
    :goto_2a
    if-eqz v19, :cond_40

    .line 725
    sget-object v6, Landroidx/compose/material3/v6;->a:Landroidx/compose/material3/v6;

    .line 727
    invoke-virtual {v6}, Landroidx/compose/material3/v6;->c()Lkotlin/jvm/functions/Function2;

    .line 730
    move-result-object v6

    .line 731
    goto :goto_2b

    .line 732
    :cond_40
    move-object/from16 v6, p15

    .line 734
    :goto_2b
    move/from16 p5, v0

    .line 736
    and-int/lit16 v0, v4, 0x2000

    .line 738
    if-eqz v0, :cond_41

    .line 740
    sget-object v0, Landroidx/compose/material3/el$j;->a:Landroidx/compose/material3/el$j;

    .line 742
    const v16, -0xe001

    .line 745
    and-int v17, v17, v16

    .line 747
    move-object/from16 p14, v15

    .line 749
    move-object v15, v0

    .line 750
    move-object/from16 v0, p14

    .line 752
    move/from16 v4, p5

    .line 754
    move/from16 p14, v3

    .line 756
    move v3, v10

    .line 757
    :goto_2c
    move-wide v9, v8

    .line 758
    move-object v8, v14

    .line 759
    move-object v14, v6

    .line 760
    move/from16 v6, v17

    .line 762
    goto :goto_2d

    .line 763
    :cond_41
    move/from16 v4, p5

    .line 765
    move/from16 p14, v3

    .line 767
    move v3, v10

    .line 768
    move-object v0, v15

    .line 769
    move-object/from16 v15, p16

    .line 771
    goto :goto_2c

    .line 772
    :goto_2d
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->i0()V

    .line 775
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 778
    move-result v16

    .line 779
    move-object/from16 p15, v8

    .line 781
    if-eqz v16, :cond_42

    .line 783
    const-string v8, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)"

    .line 785
    move-wide/from16 v16, v9

    .line 787
    const v9, -0x23aaf70

    .line 790
    invoke-static {v9, v4, v6, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 793
    goto :goto_2e

    .line 794
    :cond_42
    move-wide/from16 v16, v9

    .line 796
    :goto_2e
    sget v8, Landroidx/compose/material3/qs$b;->e:I

    .line 798
    const/4 v9, 0x0

    .line 799
    invoke-static {v8, v7, v9}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 802
    move-result-object v8

    .line 803
    sget-object v9, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 805
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->y()Landroidx/compose/ui/e;

    .line 808
    move-result-object v9

    .line 809
    invoke-interface {v1, v0, v9}, Landroidx/compose/foundation/layout/h0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 812
    move-result-object v9

    .line 813
    const/4 v10, 0x0

    .line 814
    move-object/from16 v24, v0

    .line 816
    const/4 v0, 0x1

    .line 817
    const/4 v1, 0x0

    .line 818
    invoke-static {v9, v10, v3, v0, v1}, Landroidx/compose/foundation/layout/u9;->D(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 821
    move-result-object v9

    .line 822
    invoke-static {v9, v10, v0, v1}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 825
    move-result-object v9

    .line 826
    if-eqz v13, :cond_48

    .line 828
    const v0, -0x5e4bf1b7

    .line 831
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 834
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 836
    const/high16 v1, 0x380000

    .line 838
    and-int/2addr v1, v4

    .line 839
    xor-int v1, v1, v25

    .line 841
    const/high16 v10, 0x100000

    .line 843
    if-le v1, v10, :cond_43

    .line 845
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 848
    move-result v1

    .line 849
    if-nez v1, :cond_44

    .line 851
    :cond_43
    and-int v1, v4, v25

    .line 853
    if-ne v1, v10, :cond_45

    .line 855
    :cond_44
    const/4 v1, 0x1

    .line 856
    goto :goto_2f

    .line 857
    :cond_45
    const/4 v1, 0x0

    .line 858
    :goto_2f
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 861
    move-result-object v10

    .line 862
    if-nez v1, :cond_46

    .line 864
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 866
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 869
    move-result-object v1

    .line 870
    if-ne v10, v1, :cond_47

    .line 872
    :cond_46
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 874
    invoke-static {v12, v1, v5}, Landroidx/compose/material3/jx;->f(Landroidx/compose/material3/sx;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/a;

    .line 877
    move-result-object v10

    .line 878
    invoke-interface {v7, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 881
    :cond_47
    check-cast v10, Landroidx/compose/ui/input/nestedscroll/a;

    .line 883
    move/from16 v27, v3

    .line 885
    const/4 v1, 0x2

    .line 886
    const/4 v3, 0x0

    .line 887
    invoke-static {v0, v10, v3, v1, v3}, Landroidx/compose/ui/input/nestedscroll/d;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 890
    move-result-object v0

    .line 891
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 894
    goto :goto_30

    .line 895
    :cond_48
    move/from16 v27, v3

    .line 897
    const v0, -0x5e4bb908

    .line 900
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 903
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 906
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 908
    :goto_30
    invoke-interface {v9, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 911
    move-result-object v0

    .line 912
    invoke-virtual {v12}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 915
    move-result-object v1

    .line 916
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 918
    const/high16 v9, 0x380000

    .line 920
    and-int/2addr v9, v4

    .line 921
    xor-int v9, v9, v25

    .line 923
    const/high16 v10, 0x100000

    .line 925
    if-le v9, v10, :cond_49

    .line 927
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 930
    move-result v19

    .line 931
    if-nez v19, :cond_4a

    .line 933
    :cond_49
    move/from16 v19, v4

    .line 935
    goto :goto_31

    .line 936
    :cond_4a
    move/from16 v19, v4

    .line 938
    goto :goto_32

    .line 939
    :goto_31
    and-int v4, v19, v25

    .line 941
    if-ne v4, v10, :cond_4b

    .line 943
    :goto_32
    const/4 v4, 0x1

    .line 944
    goto :goto_33

    .line 945
    :cond_4b
    const/4 v4, 0x0

    .line 946
    :goto_33
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 949
    move-result-object v10

    .line 950
    if-nez v4, :cond_4c

    .line 952
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 954
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 957
    move-result-object v4

    .line 958
    if-ne v10, v4, :cond_4d

    .line 960
    :cond_4c
    new-instance v10, Landroidx/compose/material3/rk;

    .line 962
    invoke-direct {v10, v12}, Landroidx/compose/material3/rk;-><init>(Landroidx/compose/material3/sx;)V

    .line 965
    invoke-interface {v7, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 968
    :cond_4d
    check-cast v10, Lkotlin/jvm/functions/Function2;

    .line 970
    invoke-static {v0, v1, v3, v10}, Landroidx/compose/material3/internal/s;->h(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/a0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 973
    move-result-object v31

    .line 974
    invoke-virtual {v12}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 977
    move-result-object v0

    .line 978
    invoke-virtual {v0}, Landroidx/compose/material3/internal/a0;->A()Landroidx/compose/foundation/gestures/x2;

    .line 981
    move-result-object v32

    .line 982
    if-eqz v13, :cond_4e

    .line 984
    invoke-virtual {v12}, Landroidx/compose/material3/sx;->D()Z

    .line 987
    move-result v0

    .line 988
    if-eqz v0, :cond_4e

    .line 990
    const/16 v34, 0x1

    .line 992
    goto :goto_34

    .line 993
    :cond_4e
    const/16 v34, 0x0

    .line 995
    :goto_34
    invoke-virtual {v12}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 998
    move-result-object v0

    .line 999
    invoke-virtual {v0}, Landroidx/compose/material3/internal/a0;->H()Z

    .line 1002
    move-result v36

    .line 1003
    const v0, 0xe000

    .line 1006
    and-int v0, v19, v0

    .line 1008
    const/16 v1, 0x4000

    .line 1010
    if-ne v0, v1, :cond_4f

    .line 1012
    const/4 v0, 0x1

    .line 1013
    goto :goto_35

    .line 1014
    :cond_4f
    const/4 v0, 0x0

    .line 1015
    :goto_35
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1018
    move-result-object v1

    .line 1019
    if-nez v0, :cond_50

    .line 1021
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 1023
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1026
    move-result-object v0

    .line 1027
    if-ne v1, v0, :cond_51

    .line 1029
    :cond_50
    new-instance v1, Landroidx/compose/material3/el$k;

    .line 1031
    const/4 v0, 0x0

    .line 1032
    invoke-direct {v1, v5, v0}, Landroidx/compose/material3/el$k;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 1035
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1038
    :cond_51
    move-object/from16 v38, v1

    .line 1040
    check-cast v38, Lkotlin/jvm/functions/Function3;

    .line 1042
    const/16 v37, 0x0

    .line 1044
    const/16 v39, 0x0

    .line 1046
    const/16 v35, 0x0

    .line 1048
    const/16 v40, 0xa8

    .line 1050
    const/16 v41, 0x0

    .line 1052
    move-object/from16 v33, v3

    .line 1054
    invoke-static/range {v31 .. v41}, Landroidx/compose/foundation/gestures/u2;->g(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 1057
    move-result-object v0

    .line 1058
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 1061
    move-result v1

    .line 1062
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1065
    move-result-object v3

    .line 1066
    if-nez v1, :cond_52

    .line 1068
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 1070
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1073
    move-result-object v1

    .line 1074
    if-ne v3, v1, :cond_53

    .line 1076
    :cond_52
    new-instance v3, Landroidx/compose/material3/sk;

    .line 1078
    invoke-direct {v3, v8}, Landroidx/compose/material3/sk;-><init>(Ljava/lang/String;)V

    .line 1081
    invoke-interface {v7, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1084
    :cond_53
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 1086
    const/4 v1, 0x0

    .line 1087
    const/4 v4, 0x1

    .line 1088
    const/4 v8, 0x0

    .line 1089
    invoke-static {v0, v1, v3, v4, v8}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 1092
    move-result-object v0

    .line 1093
    invoke-virtual {v12}, Landroidx/compose/material3/sx;->w()F

    .line 1096
    move-result v3

    .line 1097
    float-to-int v3, v3

    .line 1098
    if-gez v3, :cond_54

    .line 1100
    move v3, v1

    .line 1101
    :cond_54
    const/4 v4, 0x0

    .line 1102
    const/4 v8, 0x0

    .line 1103
    const/4 v10, 0x0

    .line 1104
    const/16 v21, 0xd

    .line 1106
    const/16 v26, 0x0

    .line 1108
    move/from16 p6, v3

    .line 1110
    move/from16 p7, v4

    .line 1112
    move/from16 p8, v8

    .line 1114
    move/from16 p5, v10

    .line 1116
    move/from16 p9, v21

    .line 1118
    move-object/from16 p10, v26

    .line 1120
    invoke-static/range {p5 .. p10}, Landroidx/compose/foundation/layout/ya;->c(IIIIILjava/lang/Object;)Landroidx/compose/foundation/layout/qa;

    .line 1123
    move-result-object v3

    .line 1124
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/nb;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 1127
    move-result-object v0

    .line 1128
    const/high16 v10, 0x100000

    .line 1130
    if-le v9, v10, :cond_55

    .line 1132
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 1135
    move-result v3

    .line 1136
    if-nez v3, :cond_56

    .line 1138
    :cond_55
    and-int v3, v19, v25

    .line 1140
    if-ne v3, v10, :cond_57

    .line 1142
    :cond_56
    const/4 v9, 0x1

    .line 1143
    goto :goto_36

    .line 1144
    :cond_57
    move v9, v1

    .line 1145
    :goto_36
    and-int/lit8 v3, v19, 0x70

    .line 1147
    const/16 v4, 0x20

    .line 1149
    if-eq v3, v4, :cond_58

    .line 1151
    and-int/lit8 v3, v19, 0x40

    .line 1153
    if-eqz v3, :cond_59

    .line 1155
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 1158
    move-result v3

    .line 1159
    if-eqz v3, :cond_59

    .line 1161
    :cond_58
    const/4 v1, 0x1

    .line 1162
    :cond_59
    or-int/2addr v1, v9

    .line 1163
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 1166
    move-result-object v3

    .line 1167
    if-nez v1, :cond_5a

    .line 1169
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 1171
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 1174
    move-result-object v1

    .line 1175
    if-ne v3, v1, :cond_5b

    .line 1177
    :cond_5a
    new-instance v3, Landroidx/compose/material3/tk;

    .line 1179
    invoke-direct {v3, v12, v2}, Landroidx/compose/material3/tk;-><init>(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;)V

    .line 1182
    invoke-interface {v7, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 1185
    :cond_5b
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 1187
    invoke-static {v0, v3}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 1190
    move-result-object v0

    .line 1191
    invoke-static {v0, v12}, Landroidx/compose/material3/k3;->B(Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;)Landroidx/compose/ui/g0;

    .line 1194
    move-result-object v0

    .line 1195
    new-instance v1, Landroidx/compose/material3/el$l;

    .line 1197
    move-object/from16 p11, p3

    .line 1199
    move-object/from16 p10, p17

    .line 1201
    move-object/from16 p5, v1

    .line 1203
    move-object/from16 p7, v2

    .line 1205
    move-object/from16 p12, v11

    .line 1207
    move-object/from16 p8, v12

    .line 1209
    move/from16 p13, v13

    .line 1211
    move-object/from16 p9, v14

    .line 1213
    move-object/from16 p6, v15

    .line 1215
    invoke-direct/range {p5 .. p13}, Landroidx/compose/material3/el$l;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/core/c;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/r0;Z)V

    .line 1218
    move-object/from16 v8, p5

    .line 1220
    move-object/from16 v4, p6

    .line 1222
    move-object/from16 v2, p8

    .line 1224
    move-object/from16 v3, p9

    .line 1226
    move/from16 v1, p13

    .line 1228
    const/16 v9, 0x36

    .line 1230
    const v10, 0x2b6fbd6b

    .line 1233
    const/4 v11, 0x1

    .line 1234
    invoke-static {v10, v11, v8, v7, v9}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 1237
    move-result-object v8

    .line 1238
    shr-int/lit8 v9, v19, 0x18

    .line 1240
    and-int/lit8 v9, v9, 0x70

    .line 1242
    or-int v9, v9, v28

    .line 1244
    const/16 v20, 0x6

    .line 1246
    shl-int/lit8 v6, v6, 0x6

    .line 1248
    and-int/lit16 v10, v6, 0x380

    .line 1250
    or-int/2addr v9, v10

    .line 1251
    and-int/lit16 v10, v6, 0x1c00

    .line 1253
    or-int/2addr v9, v10

    .line 1254
    const v10, 0xe000

    .line 1257
    and-int/2addr v6, v10

    .line 1258
    or-int v18, v9, v6

    .line 1260
    const/4 v14, 0x0

    .line 1261
    const/4 v15, 0x0

    .line 1262
    const/16 v19, 0x60

    .line 1264
    move/from16 v13, p14

    .line 1266
    move-wide/from16 v9, v16

    .line 1268
    move-wide/from16 v11, v22

    .line 1270
    move-object/from16 v17, v7

    .line 1272
    move-object/from16 v16, v8

    .line 1274
    move-object/from16 v8, p15

    .line 1276
    move-object v7, v0

    .line 1277
    invoke-static/range {v7 .. v19}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 1280
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1283
    move-result v0

    .line 1284
    if-eqz v0, :cond_5c

    .line 1286
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1289
    :cond_5c
    move-object v7, v2

    .line 1290
    move-object/from16 v16, v3

    .line 1292
    move v15, v13

    .line 1293
    move-object/from16 v0, v17

    .line 1295
    move-object/from16 v6, v24

    .line 1297
    move-object/from16 v17, v4

    .line 1299
    move-wide v13, v11

    .line 1300
    move-wide v11, v9

    .line 1301
    move v9, v1

    .line 1302
    move-object v10, v8

    .line 1303
    move/from16 v8, v27

    .line 1305
    goto :goto_37

    .line 1306
    :cond_5d
    move-object/from16 v17, v7

    .line 1308
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 1311
    move/from16 v9, p8

    .line 1313
    move-wide/from16 v13, p12

    .line 1315
    move-object/from16 v16, p15

    .line 1317
    move v8, v10

    .line 1318
    move-object v7, v12

    .line 1319
    move-object v6, v15

    .line 1320
    move-object/from16 v0, v17

    .line 1322
    move-object/from16 v10, p9

    .line 1324
    move-wide/from16 v11, p10

    .line 1326
    move/from16 v15, p14

    .line 1328
    move-object/from16 v17, p16

    .line 1330
    :goto_37
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1333
    move-result-object v22

    .line 1334
    if-eqz v22, :cond_5e

    .line 1336
    new-instance v0, Landroidx/compose/material3/uk;

    .line 1338
    move-object/from16 v1, p0

    .line 1340
    move-object/from16 v2, p1

    .line 1342
    move-object/from16 v3, p2

    .line 1344
    move-object/from16 v4, p3

    .line 1346
    move-object/from16 v18, p17

    .line 1348
    move/from16 v19, p19

    .line 1350
    move/from16 v20, p20

    .line 1352
    move/from16 v21, p21

    .line 1354
    invoke-direct/range {v0 .. v21}, Landroidx/compose/material3/uk;-><init>(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;III)V

    .line 1357
    move-object/from16 v1, v22

    .line 1359
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1361
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1364
    :cond_5e
    return-void
.end method

.method private static final w(Landroidx/compose/material3/sx;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 8
    move-result p2

    .line 9
    int-to-float p2, p2

    .line 10
    new-instance v0, Landroidx/compose/material3/vk;

    .line 12
    invoke-direct {v0, p2, p1, p0}, Landroidx/compose/material3/vk;-><init>(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;)V

    .line 15
    invoke-static {v0}, Landroidx/compose/material3/internal/s;->a(Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/internal/z1;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->F()Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Landroidx/compose/material3/ux;

    .line 29
    sget-object p2, Landroidx/compose/material3/el$n;->a:[I

    .line 31
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 34
    move-result p0

    .line 35
    aget p0, p2, p0

    .line 37
    const/4 p2, 0x1

    .line 38
    if-eq p0, p2, :cond_5

    .line 40
    const/4 p2, 0x2

    .line 41
    if-eq p0, p2, :cond_2

    .line 43
    const/4 p2, 0x3

    .line 44
    if-ne p0, p2, :cond_1

    .line 46
    sget-object p0, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 48
    invoke-interface {p1, p0}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 51
    move-result p2

    .line 52
    if-eqz p2, :cond_0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    sget-object p0, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 60
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 63
    throw p0

    .line 64
    :cond_2
    sget-object p0, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 66
    invoke-interface {p1, p0}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    sget-object p0, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 75
    invoke-interface {p1, p0}, Landroidx/compose/material3/internal/z1;->d(Ljava/lang/Object;)Z

    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_4

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    sget-object p0, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    sget-object p0, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 87
    :goto_0
    new-instance p2, Lkotlin/Pair;

    .line 89
    invoke-direct {p2, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    return-object p2
.end method

.method private static final x(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;Landroidx/compose/material3/internal/a2;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ux;->Hidden:Landroidx/compose/material3/ux;

    .line 3
    invoke-virtual {p3, v0, p0}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 9
    move-result-wide v0

    .line 10
    const-wide v2, 0xffffffffL

    .line 15
    and-long/2addr v0, v2

    .line 16
    long-to-int v0, v0

    .line 17
    int-to-float v0, v0

    .line 18
    const/4 v1, 0x2

    .line 19
    int-to-float v1, v1

    .line 20
    div-float v1, p0, v1

    .line 22
    cmpl-float v0, v0, v1

    .line 24
    if-lez v0, :cond_0

    .line 26
    invoke-virtual {p2}, Landroidx/compose/material3/sx;->z()Z

    .line 29
    move-result p2

    .line 30
    if-nez p2, :cond_0

    .line 32
    sget-object p2, Landroidx/compose/material3/ux;->PartiallyExpanded:Landroidx/compose/material3/ux;

    .line 34
    const/high16 v0, 0x40000000    # 2.0f

    .line 36
    div-float v0, p0, v0

    .line 38
    invoke-virtual {p3, p2, v0}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 41
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 44
    move-result-wide v0

    .line 45
    and-long/2addr v0, v2

    .line 46
    long-to-int p2, v0

    .line 47
    if-eqz p2, :cond_1

    .line 49
    sget-object p2, Landroidx/compose/material3/ux;->Expanded:Landroidx/compose/material3/ux;

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 54
    move-result-wide v0

    .line 55
    and-long/2addr v0, v2

    .line 56
    long-to-int p1, v0

    .line 57
    int-to-float p1, p1

    .line 58
    sub-float/2addr p0, p1

    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-static {p1, p0}, Ljava/lang/Math;->max(FF)F

    .line 63
    move-result p0

    .line 64
    invoke-virtual {p3, p2, p0}, Landroidx/compose/material3/internal/a2;->a(Ljava/lang/Object;F)V

    .line 67
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    return-object p0
.end method

.method private static final y(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->Q1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->n2(Landroidx/compose/ui/semantics/k0;F)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final z(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/sx;->q()Landroidx/compose/material3/internal/a0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/material3/internal/a0;->C()F

    .line 8
    move-result p0

    .line 9
    invoke-interface {p2}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 12
    move-result-wide v0

    .line 13
    const-wide v2, 0xffffffffL

    .line 18
    and-long/2addr v0, v2

    .line 19
    long-to-int v0, v0

    .line 20
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 23
    move-result v0

    .line 24
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 30
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 36
    const/4 v1, 0x0

    .line 37
    cmpg-float v1, v0, v1

    .line 39
    if-nez v1, :cond_0

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Ljava/lang/Number;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 51
    move-result p1

    .line 52
    invoke-static {p2, p1}, Landroidx/compose/material3/el;->U(Landroidx/compose/ui/graphics/j3;F)F

    .line 55
    move-result v1

    .line 56
    invoke-interface {p2, v1}, Landroidx/compose/ui/graphics/j3;->A(F)V

    .line 59
    invoke-static {p2, p1}, Landroidx/compose/material3/el;->V(Landroidx/compose/ui/graphics/j3;F)F

    .line 62
    move-result p1

    .line 63
    invoke-interface {p2, p1}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 66
    add-float/2addr p0, v0

    .line 67
    div-float/2addr p0, v0

    .line 68
    const/high16 p1, 0x3f000000    # 0.5f

    .line 70
    invoke-static {p1, p0}, Landroidx/compose/ui/graphics/t5;->a(FF)J

    .line 73
    move-result-wide p0

    .line 74
    invoke-interface {p2, p0, p1}, Landroidx/compose/ui/graphics/j3;->D2(J)V

    .line 77
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    return-object p0
.end method
