.class public final Landroidx/compose/animation/p;
.super Ljava/lang/Object;
.source "AnimatedVisibility.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,877:1\n1047#2,6:878\n1047#2,6:884\n1047#2,6:890\n1047#2,6:896\n1047#2,6:902\n1047#2,6:908\n1047#2,6:914\n1047#2,6:920\n1047#2,6:928\n1047#2,6:937\n1047#2,6:943\n1047#2,6:949\n1047#2,6:955\n1047#2,6:986\n1788#3,2:926\n1790#3,3:934\n81#4,6:961\n88#4,6:976\n96#4:985\n391#5,9:967\n400#5,3:982\n85#6:992\n85#6:993\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n134#1:878,6\n208#1:884,6\n281#1:890,6\n380#1:896,6\n452#1:902,6\n526#1:908,6\n684#1:914,6\n696#1:920,6\n725#1:928,6\n744#1:937,6\n760#1:943,6\n774#1:949,6\n785#1:955,6\n861#1:986,6\n725#1:926,2\n725#1:934,3\n761#1:961,6\n761#1:976,6\n761#1:985\n761#1:967,9\n761#1:982,3\n738#1:992\n741#1:993\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a]\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aa\u0010\u0013\u001a\u00020\u000c*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001aa\u0010\u0016\u001a\u00020\u000c*\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001ac\u0010\u001a\u001a\u00020\u000c2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00182\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001ag\u0010\u001c\u001a\u00020\u000c*\u00020\u00122\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00182\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001ag\u0010\u001e\u001a\u00020\u000c*\u00020\u00152\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u00182\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001ao\u0010\"\u001a\u00020\u000c\"\u0004\u0008\u0000\u0010 *\u0008\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\"\u0010#\u001am\u0010%\u001a\u00020\u000c\"\u0004\u0008\u0000\u0010 2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0001\u00a2\u0006\u0004\u0008%\u0010&\u001a\u0093\u0001\u0010,\u001a\u00020\u000c\"\u0004\u0008\u0000\u0010 2\u000c\u0010$\u001a\u0008\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000\'2\n\u0008\u0002\u0010+\u001a\u0004\u0018\u00010*2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0001\u00a2\u0006\u0004\u0008,\u0010-\u001a;\u0010/\u001a\u00020(\"\u0004\u0008\u0000\u0010 *\u0008\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010.\u001a\u00028\u0000H\u0003\u00a2\u0006\u0004\u0008/\u00100\"\u001e\u00103\u001a\u00020\u0000*\u0008\u0012\u0004\u0012\u00020(0!8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00081\u00102\u00a8\u00066\u00b2\u0006\u001e\u00104\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000\'8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u00105\u001a\u00020\u00008\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "visible",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/animation/n0;",
        "enter",
        "Landroidx/compose/animation/p0;",
        "exit",
        "",
        "label",
        "Lkotlin/Function1;",
        "Landroidx/compose/animation/q;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "j",
        "(ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/layout/f9;",
        "i",
        "(Landroidx/compose/foundation/layout/f9;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/layout/s0;",
        "g",
        "(Landroidx/compose/foundation/layout/s0;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/animation/core/y1;",
        "visibleState",
        "d",
        "(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "h",
        "(Landroidx/compose/foundation/layout/f9;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "f",
        "(Landroidx/compose/foundation/layout/s0;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "T",
        "Landroidx/compose/animation/core/n3;",
        "e",
        "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "transition",
        "k",
        "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V",
        "Lkotlin/Function2;",
        "Landroidx/compose/animation/i0;",
        "shouldDisposeBlock",
        "Landroidx/compose/animation/k1;",
        "onLookaheadMeasured",
        "a",
        "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "targetState",
        "o",
        "(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/i0;",
        "n",
        "(Landroidx/compose/animation/core/n3;)Z",
        "exitFinished",
        "shouldDisposeBlockUpdated",
        "shouldDisposeAfterExit",
        "animation"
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
        "SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,877:1\n1047#2,6:878\n1047#2,6:884\n1047#2,6:890\n1047#2,6:896\n1047#2,6:902\n1047#2,6:908\n1047#2,6:914\n1047#2,6:920\n1047#2,6:928\n1047#2,6:937\n1047#2,6:943\n1047#2,6:949\n1047#2,6:955\n1047#2,6:986\n1788#3,2:926\n1790#3,3:934\n81#4,6:961\n88#4,6:976\n96#4:985\n391#5,9:967\n400#5,3:982\n85#6:992\n85#6:993\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityKt\n*L\n134#1:878,6\n208#1:884,6\n281#1:890,6\n380#1:896,6\n452#1:902,6\n526#1:908,6\n684#1:914,6\n696#1:920,6\n725#1:928,6\n744#1:937,6\n760#1:943,6\n774#1:949,6\n785#1:955,6\n861#1:986,6\n725#1:926,2\n725#1:934,3\n761#1:961,6\n761#1:976,6\n761#1:985\n761#1:967,9\n761#1:982,3\n738#1:992\n741#1:993\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/animation/k1;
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
        endOffset = 0xa95f
        key = 0x72039c2f
        startOffset = 0x9aed
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/animation/core/n3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/animation/i0;",
            "-",
            "Landroidx/compose/animation/i0;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/k1;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p1

    .line 5
    move-object/from16 v7, p2

    .line 7
    move-object/from16 v8, p3

    .line 9
    move-object/from16 v9, p4

    .line 11
    move-object/from16 v10, p5

    .line 13
    move-object/from16 v1, p6

    .line 15
    move-object/from16 v11, p7

    .line 17
    move/from16 v12, p9

    .line 19
    const v2, 0x72039c2f

    .line 22
    move-object/from16 v3, p8

    .line 24
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 27
    move-result-object v4

    .line 28
    and-int/lit8 v3, v12, 0x6

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 38
    const/4 v3, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v3, 0x2

    .line 41
    :goto_0
    or-int/2addr v3, v12

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v3, v12

    .line 44
    :goto_1
    and-int/lit8 v5, v12, 0x30

    .line 46
    if-nez v5, :cond_3

    .line 48
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_2

    .line 54
    const/16 v5, 0x20

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v5, 0x10

    .line 59
    :goto_2
    or-int/2addr v3, v5

    .line 60
    :cond_3
    and-int/lit16 v5, v12, 0x180

    .line 62
    if-nez v5, :cond_5

    .line 64
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_4

    .line 70
    const/16 v5, 0x100

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const/16 v5, 0x80

    .line 75
    :goto_3
    or-int/2addr v3, v5

    .line 76
    :cond_5
    and-int/lit16 v5, v12, 0xc00

    .line 78
    if-nez v5, :cond_7

    .line 80
    invoke-interface {v4, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_6

    .line 86
    const/16 v5, 0x800

    .line 88
    goto :goto_4

    .line 89
    :cond_6
    const/16 v5, 0x400

    .line 91
    :goto_4
    or-int/2addr v3, v5

    .line 92
    :cond_7
    and-int/lit16 v5, v12, 0x6000

    .line 94
    if-nez v5, :cond_9

    .line 96
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_8

    .line 102
    const/16 v5, 0x4000

    .line 104
    goto :goto_5

    .line 105
    :cond_8
    const/16 v5, 0x2000

    .line 107
    :goto_5
    or-int/2addr v3, v5

    .line 108
    :cond_9
    const/high16 v5, 0x30000

    .line 110
    and-int/2addr v5, v12

    .line 111
    if-nez v5, :cond_b

    .line 113
    invoke-interface {v4, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 116
    move-result v5

    .line 117
    if-eqz v5, :cond_a

    .line 119
    const/high16 v5, 0x20000

    .line 121
    goto :goto_6

    .line 122
    :cond_a
    const/high16 v5, 0x10000

    .line 124
    :goto_6
    or-int/2addr v3, v5

    .line 125
    :cond_b
    and-int/lit8 v5, p10, 0x40

    .line 127
    const/high16 v22, 0x200000

    .line 129
    const/high16 v15, 0x180000

    .line 131
    if-eqz v5, :cond_c

    .line 133
    :goto_7
    or-int/2addr v3, v15

    .line 134
    goto :goto_9

    .line 135
    :cond_c
    and-int/2addr v15, v12

    .line 136
    if-nez v15, :cond_f

    .line 138
    and-int v15, v12, v22

    .line 140
    if-nez v15, :cond_d

    .line 142
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 145
    move-result v15

    .line 146
    goto :goto_8

    .line 147
    :cond_d
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 150
    move-result v15

    .line 151
    :goto_8
    if-eqz v15, :cond_e

    .line 153
    const/high16 v15, 0x100000

    .line 155
    goto :goto_7

    .line 156
    :cond_e
    const/high16 v15, 0x80000

    .line 158
    goto :goto_7

    .line 159
    :cond_f
    :goto_9
    const/high16 v15, 0xc00000

    .line 161
    and-int/2addr v15, v12

    .line 162
    if-nez v15, :cond_11

    .line 164
    invoke-interface {v4, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 167
    move-result v15

    .line 168
    if-eqz v15, :cond_10

    .line 170
    const/high16 v15, 0x800000

    .line 172
    goto :goto_a

    .line 173
    :cond_10
    const/high16 v15, 0x400000

    .line 175
    :goto_a
    or-int/2addr v3, v15

    .line 176
    :cond_11
    move v15, v3

    .line 177
    const v3, 0x492493

    .line 180
    and-int/2addr v3, v15

    .line 181
    const/16 v23, 0x1

    .line 183
    const v14, 0x492492

    .line 186
    if-eq v3, v14, :cond_12

    .line 188
    move/from16 v3, v23

    .line 190
    goto :goto_b

    .line 191
    :cond_12
    const/4 v3, 0x0

    .line 192
    :goto_b
    and-int/lit8 v14, v15, 0x1

    .line 194
    invoke-interface {v4, v3, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 197
    move-result v3

    .line 198
    if-eqz v3, :cond_30

    .line 200
    if-eqz v5, :cond_13

    .line 202
    const/4 v1, 0x0

    .line 203
    :cond_13
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 206
    move-result v3

    .line 207
    const/4 v5, -0x1

    .line 208
    if-eqz v3, :cond_14

    .line 210
    const-string v3, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:716)"

    .line 212
    invoke-static {v2, v15, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 215
    :cond_14
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 218
    move-result-object v2

    .line 219
    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    move-result-object v2

    .line 223
    check-cast v2, Ljava/lang/Boolean;

    .line 225
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 228
    move-result v2

    .line 229
    if-nez v2, :cond_16

    .line 231
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 234
    move-result-object v2

    .line 235
    invoke-interface {v6, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    move-result-object v2

    .line 239
    check-cast v2, Ljava/lang/Boolean;

    .line 241
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    move-result v2

    .line 245
    if-nez v2, :cond_16

    .line 247
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->E()Z

    .line 250
    move-result v2

    .line 251
    if-nez v2, :cond_16

    .line 253
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->q()Z

    .line 256
    move-result v2

    .line 257
    if-eqz v2, :cond_15

    .line 259
    goto :goto_c

    .line 260
    :cond_15
    const v2, -0xdabcc8d

    .line 263
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 266
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 269
    move-object v12, v1

    .line 270
    move-object v13, v4

    .line 271
    goto/16 :goto_17

    .line 273
    :cond_16
    :goto_c
    const v2, -0xdd9ee57

    .line 276
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 279
    and-int/lit8 v2, v15, 0xe

    .line 281
    or-int/lit8 v3, v2, 0x30

    .line 283
    and-int/lit8 v14, v3, 0xe

    .line 285
    xor-int/lit8 v5, v14, 0x6

    .line 287
    const/4 v13, 0x4

    .line 288
    if-le v5, v13, :cond_17

    .line 290
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 293
    move-result v5

    .line 294
    if-nez v5, :cond_18

    .line 296
    :cond_17
    and-int/lit8 v3, v3, 0x6

    .line 298
    if-ne v3, v13, :cond_19

    .line 300
    :cond_18
    move/from16 v3, v23

    .line 302
    goto :goto_d

    .line 303
    :cond_19
    const/4 v3, 0x0

    .line 304
    :goto_d
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 307
    move-result-object v5

    .line 308
    if-nez v3, :cond_1a

    .line 310
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 312
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 315
    move-result-object v3

    .line 316
    if-ne v5, v3, :cond_1b

    .line 318
    :cond_1a
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 321
    move-result-object v5

    .line 322
    invoke-interface {v4, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 325
    :cond_1b
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->E()Z

    .line 328
    move-result v3

    .line 329
    if-eqz v3, :cond_1c

    .line 331
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 334
    move-result-object v5

    .line 335
    :cond_1c
    const v3, 0x6defb3b0

    .line 338
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 341
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 344
    move-result v13

    .line 345
    move-object/from16 v19, v1

    .line 347
    const-string v1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:725)"

    .line 349
    move/from16 v20, v2

    .line 351
    if-eqz v13, :cond_1d

    .line 353
    const/4 v2, -0x1

    .line 354
    const/4 v13, 0x0

    .line 355
    invoke-static {v3, v13, v2, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 358
    :cond_1d
    and-int/lit8 v2, v15, 0x7e

    .line 360
    invoke-static {v0, v6, v5, v4, v2}, Landroidx/compose/animation/p;->o(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/i0;

    .line 363
    move-result-object v5

    .line 364
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 367
    move-result v13

    .line 368
    if-eqz v13, :cond_1e

    .line 370
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 373
    :cond_1e
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 376
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 379
    move-result-object v13

    .line 380
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 383
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 386
    move-result v21

    .line 387
    if-eqz v21, :cond_1f

    .line 389
    move-object/from16 v21, v5

    .line 391
    const/4 v5, 0x0

    .line 392
    const/4 v12, -0x1

    .line 393
    invoke-static {v3, v5, v12, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 396
    goto :goto_e

    .line 397
    :cond_1f
    move-object/from16 v21, v5

    .line 399
    :goto_e
    invoke-static {v0, v6, v13, v4, v2}, Landroidx/compose/animation/p;->o(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/i0;

    .line 402
    move-result-object v2

    .line 403
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 406
    move-result v1

    .line 407
    if-eqz v1, :cond_20

    .line 409
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 412
    :cond_20
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 415
    or-int/lit16 v5, v14, 0xc00

    .line 417
    const-string v3, "EnterExitTransition"

    .line 419
    move-object/from16 v12, v19

    .line 421
    move/from16 v13, v20

    .line 423
    move-object/from16 v1, v21

    .line 425
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->x(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/n3;

    .line 428
    move-result-object v1

    .line 429
    shr-int/lit8 v0, v15, 0x6

    .line 431
    and-int/lit8 v0, v0, 0x70

    .line 433
    invoke-static {v1, v8, v4, v0}, Landroidx/compose/animation/l0;->S(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/n0;

    .line 436
    move-result-object v14

    .line 437
    shr-int/lit8 v0, v15, 0x9

    .line 439
    and-int/lit8 v0, v0, 0x70

    .line 441
    invoke-static {v1, v9, v4, v0}, Landroidx/compose/animation/l0;->V(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/p0;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/p0;

    .line 444
    move-result-object v0

    .line 445
    shr-int/lit8 v2, v15, 0xf

    .line 447
    and-int/lit8 v2, v2, 0xe

    .line 449
    invoke-static {v10, v4, v2}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 452
    move-result-object v2

    .line 453
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 456
    move-result-object v3

    .line 457
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 460
    move-result-object v5

    .line 461
    invoke-interface {v10, v3, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 464
    move-result-object v3

    .line 465
    invoke-interface {v4, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 468
    move-result v5

    .line 469
    invoke-interface {v4, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 472
    move-result v19

    .line 473
    or-int v5, v5, v19

    .line 475
    move-object/from16 p6, v0

    .line 477
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 480
    move-result-object v0

    .line 481
    if-nez v5, :cond_22

    .line 483
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 485
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 488
    move-result-object v5

    .line 489
    if-ne v0, v5, :cond_21

    .line 491
    goto :goto_f

    .line 492
    :cond_21
    const/4 v5, 0x0

    .line 493
    goto :goto_10

    .line 494
    :cond_22
    :goto_f
    new-instance v0, Landroidx/compose/animation/p$c;

    .line 496
    const/4 v5, 0x0

    .line 497
    invoke-direct {v0, v1, v2, v5}, Landroidx/compose/animation/p$c;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 500
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 503
    :goto_10
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 505
    const/4 v2, 0x0

    .line 506
    invoke-static {v3, v0, v4, v2}, Landroidx/compose/runtime/t8;->t(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 509
    move-result-object v0

    .line 510
    invoke-static {v1}, Landroidx/compose/animation/p;->n(Landroidx/compose/animation/core/n3;)Z

    .line 513
    move-result v3

    .line 514
    if-eqz v3, :cond_24

    .line 516
    invoke-static {v0}, Landroidx/compose/animation/p;->c(Landroidx/compose/runtime/d9;)Z

    .line 519
    move-result v0

    .line 520
    if-nez v0, :cond_23

    .line 522
    goto :goto_11

    .line 523
    :cond_23
    const v0, -0xdabe3cd

    .line 526
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 529
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->J()V

    .line 532
    move-object v13, v4

    .line 533
    goto/16 :goto_16

    .line 535
    :cond_24
    :goto_11
    const v0, -0xdc032f6

    .line 538
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 541
    const/4 v0, 0x4

    .line 542
    if-ne v13, v0, :cond_25

    .line 544
    move/from16 v13, v23

    .line 546
    goto :goto_12

    .line 547
    :cond_25
    move v13, v2

    .line 548
    :goto_12
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 551
    move-result-object v0

    .line 552
    if-nez v13, :cond_26

    .line 554
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 556
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 559
    move-result-object v3

    .line 560
    if-ne v0, v3, :cond_27

    .line 562
    :cond_26
    new-instance v0, Landroidx/compose/animation/r;

    .line 564
    invoke-direct {v0, v1}, Landroidx/compose/animation/r;-><init>(Landroidx/compose/animation/core/n3;)V

    .line 567
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 570
    :cond_27
    check-cast v0, Landroidx/compose/animation/r;

    .line 572
    const/16 v17, 0x0

    .line 574
    const-string v18, "Built-in"

    .line 576
    const/16 v16, 0x0

    .line 578
    const v20, 0x30c00

    .line 581
    const/16 v21, 0x8

    .line 583
    move-object v3, v5

    .line 584
    move v5, v2

    .line 585
    move-object v2, v3

    .line 586
    move-object v13, v1

    .line 587
    move-object/from16 v19, v4

    .line 589
    move v3, v15

    .line 590
    const/high16 v1, 0x100000

    .line 592
    move-object/from16 v15, p6

    .line 594
    invoke-static/range {v13 .. v21}, Landroidx/compose/animation/l0;->h(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;

    .line 597
    move-result-object v4

    .line 598
    move-object/from16 v13, v19

    .line 600
    if-eqz v12, :cond_2c

    .line 602
    const v14, -0xdb6da64

    .line 605
    invoke-interface {v13, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 608
    sget-object v14, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 610
    const/high16 v15, 0x380000

    .line 612
    and-int/2addr v15, v3

    .line 613
    if-eq v15, v1, :cond_29

    .line 615
    and-int v1, v3, v22

    .line 617
    if-eqz v1, :cond_28

    .line 619
    invoke-interface {v13, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 622
    move-result v1

    .line 623
    if-eqz v1, :cond_28

    .line 625
    goto :goto_13

    .line 626
    :cond_28
    move/from16 v23, v5

    .line 628
    :cond_29
    :goto_13
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 631
    move-result-object v1

    .line 632
    if-nez v23, :cond_2a

    .line 634
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 636
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 639
    move-result-object v15

    .line 640
    if-ne v1, v15, :cond_2b

    .line 642
    :cond_2a
    new-instance v1, Landroidx/compose/animation/p$a;

    .line 644
    invoke-direct {v1, v12}, Landroidx/compose/animation/p$a;-><init>(Landroidx/compose/animation/k1;)V

    .line 647
    invoke-interface {v13, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 650
    :cond_2b
    check-cast v1, Lkotlin/jvm/functions/Function3;

    .line 652
    invoke-static {v14, v1}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 655
    move-result-object v1

    .line 656
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 659
    goto :goto_14

    .line 660
    :cond_2c
    const v1, -0x70fb69

    .line 663
    invoke-interface {v13, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 666
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 669
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 671
    :goto_14
    invoke-interface {v4, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 674
    move-result-object v1

    .line 675
    invoke-interface {v7, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 678
    move-result-object v1

    .line 679
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 682
    move-result-object v4

    .line 683
    sget-object v14, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 685
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 688
    move-result-object v14

    .line 689
    if-ne v4, v14, :cond_2d

    .line 691
    new-instance v4, Landroidx/compose/animation/o;

    .line 693
    invoke-direct {v4, v0}, Landroidx/compose/animation/o;-><init>(Landroidx/compose/animation/r;)V

    .line 696
    invoke-interface {v13, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 699
    :cond_2d
    check-cast v4, Landroidx/compose/animation/o;

    .line 701
    invoke-static {v13, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 704
    move-result-wide v14

    .line 705
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 708
    move-result v5

    .line 709
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 712
    move-result-object v14

    .line 713
    invoke-static {v13, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 716
    move-result-object v1

    .line 717
    sget-object v15, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 719
    move-object/from16 v17, v2

    .line 721
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 724
    move-result-object v2

    .line 725
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 728
    move-result-object v16

    .line 729
    if-eqz v16, :cond_2f

    .line 731
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->A()V

    .line 734
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->Y()Z

    .line 737
    move-result v16

    .line 738
    if-eqz v16, :cond_2e

    .line 740
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 743
    goto :goto_15

    .line 744
    :cond_2e
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->v()V

    .line 747
    :goto_15
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->f()Lkotlin/jvm/functions/Function2;

    .line 750
    move-result-object v2

    .line 751
    invoke-static {v13, v4, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 754
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->h()Lkotlin/jvm/functions/Function2;

    .line 757
    move-result-object v2

    .line 758
    invoke-static {v13, v14, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 761
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 764
    move-result-object v2

    .line 765
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 768
    move-result-object v4

    .line 769
    invoke-static {v13, v2, v4}, Landroidx/compose/runtime/q9;->i(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 772
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->a()Lkotlin/jvm/functions/Function1;

    .line 775
    move-result-object v2

    .line 776
    invoke-static {v13, v2}, Landroidx/compose/runtime/q9;->l(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V

    .line 779
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 782
    move-result-object v2

    .line 783
    invoke-static {v13, v1, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 786
    shr-int/lit8 v1, v3, 0x12

    .line 788
    and-int/lit8 v1, v1, 0x70

    .line 790
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 793
    move-result-object v1

    .line 794
    invoke-interface {v11, v0, v13, v1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 797
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->y()V

    .line 800
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 803
    :goto_16
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->J()V

    .line 806
    :goto_17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 809
    move-result v0

    .line 810
    if-eqz v0, :cond_31

    .line 812
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 815
    goto :goto_18

    .line 816
    :cond_2f
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 819
    throw v17

    .line 820
    :cond_30
    move-object v13, v4

    .line 821
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 824
    move-object v12, v1

    .line 825
    :cond_31
    :goto_18
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 828
    move-result-object v13

    .line 829
    if-eqz v13, :cond_32

    .line 831
    new-instance v0, Landroidx/compose/animation/p$b;

    .line 833
    move-object/from16 v1, p0

    .line 835
    move-object v2, v6

    .line 836
    move-object v3, v7

    .line 837
    move-object v4, v8

    .line 838
    move-object v5, v9

    .line 839
    move-object v6, v10

    .line 840
    move-object v8, v11

    .line 841
    move-object v7, v12

    .line 842
    move/from16 v9, p9

    .line 844
    move/from16 v10, p10

    .line 846
    invoke-direct/range {v0 .. v10}, Landroidx/compose/animation/p$b;-><init>(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;II)V

    .line 849
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 851
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 854
    :cond_32
    return-void
.end method

.method private static final b(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/animation/i0;",
            "-",
            "Landroidx/compose/animation/i0;",
            "Ljava/lang/Boolean;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/animation/i0;",
            "Landroidx/compose/animation/i0;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method private static final c(Landroidx/compose/runtime/d9;)Z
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

.method public static final d(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/animation/core/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x53aa
        key = 0x272964f3
        startOffset = 0x51d0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move/from16 v7, p7

    .line 5
    const v0, 0x272964f3

    .line 8
    move-object/from16 v2, p6

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v2, v7, 0x6

    .line 16
    if-nez v2, :cond_2

    .line 18
    and-int/lit8 v2, v7, 0x8

    .line 20
    if-nez v2, :cond_0

    .line 22
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    :goto_0
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_1
    or-int/2addr v2, v7

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v2, v7

    .line 39
    :goto_2
    and-int/lit8 v3, p8, 0x2

    .line 41
    if-eqz v3, :cond_4

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    and-int/lit8 v4, v7, 0x30

    .line 50
    if-nez v4, :cond_3

    .line 52
    move-object/from16 v4, p1

    .line 54
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 60
    const/16 v5, 0x20

    .line 62
    goto :goto_3

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 65
    :goto_3
    or-int/2addr v2, v5

    .line 66
    :goto_4
    and-int/lit8 v5, p8, 0x4

    .line 68
    if-eqz v5, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 74
    goto :goto_6

    .line 75
    :cond_7
    and-int/lit16 v6, v7, 0x180

    .line 77
    if-nez v6, :cond_6

    .line 79
    move-object/from16 v6, p2

    .line 81
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_8

    .line 87
    const/16 v8, 0x100

    .line 89
    goto :goto_5

    .line 90
    :cond_8
    const/16 v8, 0x80

    .line 92
    :goto_5
    or-int/2addr v2, v8

    .line 93
    :goto_6
    and-int/lit8 v8, p8, 0x8

    .line 95
    if-eqz v8, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move-object/from16 v9, p3

    .line 101
    goto :goto_8

    .line 102
    :cond_a
    and-int/lit16 v9, v7, 0xc00

    .line 104
    if-nez v9, :cond_9

    .line 106
    move-object/from16 v9, p3

    .line 108
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_b

    .line 114
    const/16 v10, 0x800

    .line 116
    goto :goto_7

    .line 117
    :cond_b
    const/16 v10, 0x400

    .line 119
    :goto_7
    or-int/2addr v2, v10

    .line 120
    :goto_8
    and-int/lit8 v10, p8, 0x10

    .line 122
    if-eqz v10, :cond_d

    .line 124
    or-int/lit16 v2, v2, 0x6000

    .line 126
    :cond_c
    move-object/from16 v11, p4

    .line 128
    goto :goto_a

    .line 129
    :cond_d
    and-int/lit16 v11, v7, 0x6000

    .line 131
    if-nez v11, :cond_c

    .line 133
    move-object/from16 v11, p4

    .line 135
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_e

    .line 141
    const/16 v12, 0x4000

    .line 143
    goto :goto_9

    .line 144
    :cond_e
    const/16 v12, 0x2000

    .line 146
    :goto_9
    or-int/2addr v2, v12

    .line 147
    :goto_a
    const/high16 v12, 0x30000

    .line 149
    and-int/2addr v12, v7

    .line 150
    move-object/from16 v13, p5

    .line 152
    if-nez v12, :cond_10

    .line 154
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 157
    move-result v12

    .line 158
    if-eqz v12, :cond_f

    .line 160
    const/high16 v12, 0x20000

    .line 162
    goto :goto_b

    .line 163
    :cond_f
    const/high16 v12, 0x10000

    .line 165
    :goto_b
    or-int/2addr v2, v12

    .line 166
    :cond_10
    const v12, 0x12493

    .line 169
    and-int/2addr v12, v2

    .line 170
    const v15, 0x12492

    .line 173
    const/4 v0, 0x0

    .line 174
    if-eq v12, v15, :cond_11

    .line 176
    const/4 v12, 0x1

    .line 177
    goto :goto_c

    .line 178
    :cond_11
    move v12, v0

    .line 179
    :goto_c
    and-int/lit8 v15, v2, 0x1

    .line 181
    invoke-interface {v14, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 184
    move-result v12

    .line 185
    if-eqz v12, :cond_19

    .line 187
    if-eqz v3, :cond_12

    .line 189
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 191
    move/from16 v22, v10

    .line 193
    move-object v10, v3

    .line 194
    move/from16 v3, v22

    .line 196
    goto :goto_d

    .line 197
    :cond_12
    move v3, v10

    .line 198
    move-object v10, v4

    .line 199
    :goto_d
    const/4 v4, 0x3

    .line 200
    const/4 v12, 0x0

    .line 201
    const/4 v15, 0x0

    .line 202
    if-eqz v5, :cond_13

    .line 204
    invoke-static {v15, v12, v4, v15}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 207
    move-result-object v5

    .line 208
    const/16 v18, 0x0

    .line 210
    const/16 v19, 0x0

    .line 212
    const/16 v16, 0x0

    .line 214
    const/16 v17, 0x0

    .line 216
    const/16 v20, 0xf

    .line 218
    const/16 v21, 0x0

    .line 220
    invoke-static/range {v16 .. v21}, Landroidx/compose/animation/l0;->l(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 223
    move-result-object v6

    .line 224
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 227
    move-result-object v5

    .line 228
    move-object v11, v5

    .line 229
    goto :goto_e

    .line 230
    :cond_13
    move-object v11, v6

    .line 231
    :goto_e
    if-eqz v8, :cond_14

    .line 233
    invoke-static {v15, v12, v4, v15}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 236
    move-result-object v4

    .line 237
    const/16 v18, 0x0

    .line 239
    const/16 v19, 0x0

    .line 241
    const/16 v16, 0x0

    .line 243
    const/16 v17, 0x0

    .line 245
    const/16 v20, 0xf

    .line 247
    const/16 v21, 0x0

    .line 249
    invoke-static/range {v16 .. v21}, Landroidx/compose/animation/l0;->B(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 252
    move-result-object v5

    .line 253
    invoke-virtual {v4, v5}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 256
    move-result-object v4

    .line 257
    move-object v12, v4

    .line 258
    goto :goto_f

    .line 259
    :cond_14
    move-object v12, v9

    .line 260
    :goto_f
    if-eqz v3, :cond_15

    .line 262
    const-string v3, "AnimatedVisibility"

    .line 264
    goto :goto_10

    .line 265
    :cond_15
    move-object/from16 v3, p4

    .line 267
    :goto_10
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 270
    move-result v4

    .line 271
    if-eqz v4, :cond_16

    .line 273
    const/4 v4, -0x1

    .line 274
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:377)"

    .line 276
    const v6, 0x272964f3

    .line 279
    invoke-static {v6, v2, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 282
    :cond_16
    sget v4, Landroidx/compose/animation/core/y1;->e:I

    .line 284
    and-int/lit8 v5, v2, 0xe

    .line 286
    or-int/2addr v4, v5

    .line 287
    shr-int/lit8 v5, v2, 0x9

    .line 289
    and-int/lit8 v5, v5, 0x70

    .line 291
    or-int/2addr v4, v5

    .line 292
    invoke-static {v1, v3, v14, v4, v0}, Landroidx/compose/animation/core/y3;->D(Landroidx/compose/animation/core/z3;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 295
    move-result-object v8

    .line 296
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 299
    move-result-object v0

    .line 300
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 302
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 305
    move-result-object v4

    .line 306
    if-ne v0, v4, :cond_17

    .line 308
    sget-object v0, Landroidx/compose/animation/p$n;->b:Landroidx/compose/animation/p$n;

    .line 310
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 313
    :cond_17
    move-object v9, v0

    .line 314
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 316
    shl-int/lit8 v0, v2, 0x3

    .line 318
    and-int/lit16 v4, v0, 0x380

    .line 320
    or-int/lit8 v4, v4, 0x30

    .line 322
    and-int/lit16 v5, v0, 0x1c00

    .line 324
    or-int/2addr v4, v5

    .line 325
    const v5, 0xe000

    .line 328
    and-int/2addr v0, v5

    .line 329
    or-int/2addr v0, v4

    .line 330
    const/high16 v4, 0x70000

    .line 332
    and-int/2addr v2, v4

    .line 333
    or-int v15, v0, v2

    .line 335
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 338
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 341
    move-result v0

    .line 342
    if-eqz v0, :cond_18

    .line 344
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 347
    :cond_18
    move-object v5, v3

    .line 348
    move-object v2, v10

    .line 349
    move-object v3, v11

    .line 350
    move-object v4, v12

    .line 351
    goto :goto_11

    .line 352
    :cond_19
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 355
    move-object/from16 v5, p4

    .line 357
    move-object v2, v4

    .line 358
    move-object v3, v6

    .line 359
    move-object v4, v9

    .line 360
    :goto_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 363
    move-result-object v9

    .line 364
    if-eqz v9, :cond_1a

    .line 366
    new-instance v0, Landroidx/compose/animation/p$o;

    .line 368
    move-object/from16 v6, p5

    .line 370
    move/from16 v8, p8

    .line 372
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/p$o;-><init>(Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 375
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 377
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 380
    :cond_1a
    return-void
.end method

.method public static final e(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x8760
        key = -0x65501672
        startOffset = 0x85f6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/animation/core/n3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move/from16 v7, p7

    .line 3
    const v0, -0x65501672

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v14

    .line 12
    and-int/lit8 v1, v7, 0x6

    .line 14
    move-object/from16 v8, p0

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    :goto_0
    or-int/2addr v1, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v7

    .line 30
    :goto_1
    and-int/lit8 v2, v7, 0x30

    .line 32
    move-object/from16 v9, p1

    .line 34
    if-nez v2, :cond_3

    .line 36
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 42
    const/16 v2, 0x20

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 47
    :goto_2
    or-int/2addr v1, v2

    .line 48
    :cond_3
    and-int/lit8 v2, p8, 0x2

    .line 50
    if-eqz v2, :cond_5

    .line 52
    or-int/lit16 v1, v1, 0x180

    .line 54
    :cond_4
    move-object/from16 v3, p2

    .line 56
    goto :goto_4

    .line 57
    :cond_5
    and-int/lit16 v3, v7, 0x180

    .line 59
    if-nez v3, :cond_4

    .line 61
    move-object/from16 v3, p2

    .line 63
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_6

    .line 69
    const/16 v4, 0x100

    .line 71
    goto :goto_3

    .line 72
    :cond_6
    const/16 v4, 0x80

    .line 74
    :goto_3
    or-int/2addr v1, v4

    .line 75
    :goto_4
    and-int/lit8 v4, p8, 0x4

    .line 77
    if-eqz v4, :cond_8

    .line 79
    or-int/lit16 v1, v1, 0xc00

    .line 81
    :cond_7
    move-object/from16 v5, p3

    .line 83
    goto :goto_6

    .line 84
    :cond_8
    and-int/lit16 v5, v7, 0xc00

    .line 86
    if-nez v5, :cond_7

    .line 88
    move-object/from16 v5, p3

    .line 90
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_9

    .line 96
    const/16 v6, 0x800

    .line 98
    goto :goto_5

    .line 99
    :cond_9
    const/16 v6, 0x400

    .line 101
    :goto_5
    or-int/2addr v1, v6

    .line 102
    :goto_6
    and-int/lit8 v6, p8, 0x8

    .line 104
    if-eqz v6, :cond_b

    .line 106
    or-int/lit16 v1, v1, 0x6000

    .line 108
    :cond_a
    move-object/from16 v10, p4

    .line 110
    goto :goto_8

    .line 111
    :cond_b
    and-int/lit16 v10, v7, 0x6000

    .line 113
    if-nez v10, :cond_a

    .line 115
    move-object/from16 v10, p4

    .line 117
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 120
    move-result v11

    .line 121
    if-eqz v11, :cond_c

    .line 123
    const/16 v11, 0x4000

    .line 125
    goto :goto_7

    .line 126
    :cond_c
    const/16 v11, 0x2000

    .line 128
    :goto_7
    or-int/2addr v1, v11

    .line 129
    :goto_8
    const/high16 v11, 0x30000

    .line 131
    and-int/2addr v11, v7

    .line 132
    move-object/from16 v13, p5

    .line 134
    if-nez v11, :cond_e

    .line 136
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 139
    move-result v11

    .line 140
    if-eqz v11, :cond_d

    .line 142
    const/high16 v11, 0x20000

    .line 144
    goto :goto_9

    .line 145
    :cond_d
    const/high16 v11, 0x10000

    .line 147
    :goto_9
    or-int/2addr v1, v11

    .line 148
    :cond_e
    const v11, 0x12493

    .line 151
    and-int/2addr v11, v1

    .line 152
    const v12, 0x12492

    .line 155
    if-eq v11, v12, :cond_f

    .line 157
    const/4 v11, 0x1

    .line 158
    goto :goto_a

    .line 159
    :cond_f
    const/4 v11, 0x0

    .line 160
    :goto_a
    and-int/lit8 v12, v1, 0x1

    .line 162
    invoke-interface {v14, v11, v12}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 165
    move-result v11

    .line 166
    if-eqz v11, :cond_15

    .line 168
    if-eqz v2, :cond_10

    .line 170
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 172
    move-object v10, v2

    .line 173
    goto :goto_b

    .line 174
    :cond_10
    move-object v10, v3

    .line 175
    :goto_b
    const/4 v2, 0x3

    .line 176
    const/4 v3, 0x0

    .line 177
    const/4 v11, 0x0

    .line 178
    if-eqz v4, :cond_11

    .line 180
    invoke-static {v11, v3, v2, v11}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 183
    move-result-object v4

    .line 184
    const/16 v17, 0x0

    .line 186
    const/16 v18, 0x0

    .line 188
    const/4 v15, 0x0

    .line 189
    const/16 v16, 0x0

    .line 191
    const/16 v19, 0xf

    .line 193
    const/16 v20, 0x0

    .line 195
    invoke-static/range {v15 .. v20}, Landroidx/compose/animation/l0;->l(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 198
    move-result-object v5

    .line 199
    invoke-virtual {v4, v5}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 202
    move-result-object v4

    .line 203
    goto :goto_c

    .line 204
    :cond_11
    move-object v4, v5

    .line 205
    :goto_c
    if-eqz v6, :cond_12

    .line 207
    const/16 v17, 0x0

    .line 209
    const/16 v18, 0x0

    .line 211
    const/4 v15, 0x0

    .line 212
    const/16 v16, 0x0

    .line 214
    const/16 v19, 0xf

    .line 216
    const/16 v20, 0x0

    .line 218
    invoke-static/range {v15 .. v20}, Landroidx/compose/animation/l0;->B(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 221
    move-result-object v5

    .line 222
    invoke-static {v11, v3, v2, v11}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 225
    move-result-object v2

    .line 226
    invoke-virtual {v5, v2}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 229
    move-result-object v2

    .line 230
    move-object v12, v2

    .line 231
    goto :goto_d

    .line 232
    :cond_12
    move-object/from16 v12, p4

    .line 234
    :goto_d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 237
    move-result v2

    .line 238
    if-eqz v2, :cond_13

    .line 240
    const/4 v2, -0x1

    .line 241
    const-string v3, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:594)"

    .line 243
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 246
    :cond_13
    const v0, 0x7fffe

    .line 249
    and-int v15, v1, v0

    .line 251
    move-object v11, v4

    .line 252
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 255
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_14

    .line 261
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 264
    :cond_14
    move-object v3, v10

    .line 265
    move-object v4, v11

    .line 266
    move-object v5, v12

    .line 267
    goto :goto_e

    .line 268
    :cond_15
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 271
    move-object v4, v5

    .line 272
    move-object/from16 v5, p4

    .line 274
    :goto_e
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 277
    move-result-object v9

    .line 278
    if-eqz v9, :cond_16

    .line 280
    new-instance v0, Landroidx/compose/animation/p$h;

    .line 282
    move-object/from16 v1, p0

    .line 284
    move-object/from16 v2, p1

    .line 286
    move-object/from16 v6, p5

    .line 288
    move/from16 v8, p8

    .line 290
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/p$h;-><init>(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;II)V

    .line 293
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 295
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 298
    :cond_16
    return-void
.end method

.method public static final f(Landroidx/compose/foundation/layout/s0;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/foundation/layout/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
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
        endOffset = 0x76b5
        key = -0x49d6a37d
        startOffset = 0x74c0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/s0;",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move-object/from16 v2, p1

    .line 3
    move/from16 v8, p8

    .line 5
    const v0, -0x49d6a37d

    .line 8
    move-object/from16 v1, p7

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v15

    .line 14
    and-int/lit8 v1, v8, 0x30

    .line 16
    if-nez v1, :cond_2

    .line 18
    and-int/lit8 v1, v8, 0x40

    .line 20
    if-nez v1, :cond_0

    .line 22
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    :goto_0
    if-eqz v1, :cond_1

    .line 33
    const/16 v1, 0x20

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v1, 0x10

    .line 38
    :goto_1
    or-int/2addr v1, v8

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v1, v8

    .line 41
    :goto_2
    and-int/lit8 v3, p9, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 45
    or-int/lit16 v1, v1, 0x180

    .line 47
    :cond_3
    move-object/from16 v4, p2

    .line 49
    goto :goto_4

    .line 50
    :cond_4
    and-int/lit16 v4, v8, 0x180

    .line 52
    if-nez v4, :cond_3

    .line 54
    move-object/from16 v4, p2

    .line 56
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 62
    const/16 v5, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_5
    const/16 v5, 0x80

    .line 67
    :goto_3
    or-int/2addr v1, v5

    .line 68
    :goto_4
    and-int/lit8 v5, p9, 0x4

    .line 70
    if-eqz v5, :cond_7

    .line 72
    or-int/lit16 v1, v1, 0xc00

    .line 74
    :cond_6
    move-object/from16 v6, p3

    .line 76
    goto :goto_6

    .line 77
    :cond_7
    and-int/lit16 v6, v8, 0xc00

    .line 79
    if-nez v6, :cond_6

    .line 81
    move-object/from16 v6, p3

    .line 83
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 89
    const/16 v7, 0x800

    .line 91
    goto :goto_5

    .line 92
    :cond_8
    const/16 v7, 0x400

    .line 94
    :goto_5
    or-int/2addr v1, v7

    .line 95
    :goto_6
    and-int/lit8 v7, p9, 0x8

    .line 97
    if-eqz v7, :cond_a

    .line 99
    or-int/lit16 v1, v1, 0x6000

    .line 101
    :cond_9
    move-object/from16 v9, p4

    .line 103
    goto :goto_8

    .line 104
    :cond_a
    and-int/lit16 v9, v8, 0x6000

    .line 106
    if-nez v9, :cond_9

    .line 108
    move-object/from16 v9, p4

    .line 110
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 113
    move-result v10

    .line 114
    if-eqz v10, :cond_b

    .line 116
    const/16 v10, 0x4000

    .line 118
    goto :goto_7

    .line 119
    :cond_b
    const/16 v10, 0x2000

    .line 121
    :goto_7
    or-int/2addr v1, v10

    .line 122
    :goto_8
    and-int/lit8 v10, p9, 0x10

    .line 124
    const/high16 v11, 0x30000

    .line 126
    if-eqz v10, :cond_d

    .line 128
    or-int/2addr v1, v11

    .line 129
    :cond_c
    move-object/from16 v11, p5

    .line 131
    goto :goto_a

    .line 132
    :cond_d
    and-int/2addr v11, v8

    .line 133
    if-nez v11, :cond_c

    .line 135
    move-object/from16 v11, p5

    .line 137
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v12

    .line 141
    if-eqz v12, :cond_e

    .line 143
    const/high16 v12, 0x20000

    .line 145
    goto :goto_9

    .line 146
    :cond_e
    const/high16 v12, 0x10000

    .line 148
    :goto_9
    or-int/2addr v1, v12

    .line 149
    :goto_a
    const/high16 v12, 0x180000

    .line 151
    and-int/2addr v12, v8

    .line 152
    move-object/from16 v14, p6

    .line 154
    if-nez v12, :cond_10

    .line 156
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 159
    move-result v12

    .line 160
    if-eqz v12, :cond_f

    .line 162
    const/high16 v12, 0x100000

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    const/high16 v12, 0x80000

    .line 167
    :goto_b
    or-int/2addr v1, v12

    .line 168
    :cond_10
    const v12, 0x92491

    .line 171
    and-int/2addr v12, v1

    .line 172
    const v13, 0x92490

    .line 175
    const/4 v0, 0x0

    .line 176
    if-eq v12, v13, :cond_11

    .line 178
    const/4 v12, 0x1

    .line 179
    goto :goto_c

    .line 180
    :cond_11
    move v12, v0

    .line 181
    :goto_c
    and-int/lit8 v13, v1, 0x1

    .line 183
    invoke-interface {v15, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 186
    move-result v12

    .line 187
    if-eqz v12, :cond_19

    .line 189
    if-eqz v3, :cond_12

    .line 191
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 193
    move-object v11, v3

    .line 194
    goto :goto_d

    .line 195
    :cond_12
    move-object v11, v4

    .line 196
    :goto_d
    const/4 v3, 0x3

    .line 197
    const/4 v4, 0x0

    .line 198
    const/4 v12, 0x0

    .line 199
    if-eqz v5, :cond_13

    .line 201
    const/16 v19, 0x0

    .line 203
    const/16 v20, 0x0

    .line 205
    const/16 v17, 0x0

    .line 207
    const/16 v18, 0x0

    .line 209
    const/16 v21, 0xf

    .line 211
    const/16 v22, 0x0

    .line 213
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->n(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 216
    move-result-object v5

    .line 217
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 220
    move-result-object v6

    .line 221
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 224
    move-result-object v5

    .line 225
    move-object v6, v5

    .line 226
    :cond_13
    if-eqz v7, :cond_14

    .line 228
    const/16 v19, 0x0

    .line 230
    const/16 v20, 0x0

    .line 232
    const/16 v17, 0x0

    .line 234
    const/16 v18, 0x0

    .line 236
    const/16 v21, 0xf

    .line 238
    const/16 v22, 0x0

    .line 240
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->D(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 243
    move-result-object v5

    .line 244
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v5, v3}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 251
    move-result-object v3

    .line 252
    move-object v13, v3

    .line 253
    goto :goto_e

    .line 254
    :cond_14
    move-object v13, v9

    .line 255
    :goto_e
    if-eqz v10, :cond_15

    .line 257
    const-string v3, "AnimatedVisibility"

    .line 259
    goto :goto_f

    .line 260
    :cond_15
    move-object/from16 v3, p5

    .line 262
    :goto_f
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 265
    move-result v4

    .line 266
    if-eqz v4, :cond_16

    .line 268
    const/4 v4, -0x1

    .line 269
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:523)"

    .line 271
    const v7, -0x49d6a37d

    .line 274
    invoke-static {v7, v1, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 277
    :cond_16
    sget v4, Landroidx/compose/animation/core/y1;->e:I

    .line 279
    shr-int/lit8 v5, v1, 0x3

    .line 281
    and-int/lit8 v7, v5, 0xe

    .line 283
    or-int/2addr v4, v7

    .line 284
    shr-int/lit8 v7, v1, 0xc

    .line 286
    and-int/lit8 v7, v7, 0x70

    .line 288
    or-int/2addr v4, v7

    .line 289
    invoke-static {v2, v3, v15, v4, v0}, Landroidx/compose/animation/core/y3;->D(Landroidx/compose/animation/core/z3;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 292
    move-result-object v9

    .line 293
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 296
    move-result-object v0

    .line 297
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 299
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 302
    move-result-object v4

    .line 303
    if-ne v0, v4, :cond_17

    .line 305
    sget-object v0, Landroidx/compose/animation/p$f;->b:Landroidx/compose/animation/p$f;

    .line 307
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 310
    :cond_17
    move-object v10, v0

    .line 311
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 313
    and-int/lit16 v0, v1, 0x380

    .line 315
    or-int/lit8 v0, v0, 0x30

    .line 317
    and-int/lit16 v4, v1, 0x1c00

    .line 319
    or-int/2addr v0, v4

    .line 320
    const v4, 0xe000

    .line 323
    and-int/2addr v1, v4

    .line 324
    or-int/2addr v0, v1

    .line 325
    const/high16 v1, 0x70000

    .line 327
    and-int/2addr v1, v5

    .line 328
    or-int v16, v0, v1

    .line 330
    move-object v12, v6

    .line 331
    invoke-static/range {v9 .. v16}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 334
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_18

    .line 340
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 343
    :cond_18
    move-object v6, v3

    .line 344
    move-object v3, v11

    .line 345
    move-object v4, v12

    .line 346
    move-object v5, v13

    .line 347
    goto :goto_10

    .line 348
    :cond_19
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 351
    move-object v3, v4

    .line 352
    move-object v4, v6

    .line 353
    move-object v5, v9

    .line 354
    move-object/from16 v6, p5

    .line 356
    :goto_10
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 359
    move-result-object v10

    .line 360
    if-eqz v10, :cond_1a

    .line 362
    new-instance v0, Landroidx/compose/animation/p$g;

    .line 364
    move-object/from16 v1, p0

    .line 366
    move-object/from16 v7, p6

    .line 368
    move/from16 v9, p9

    .line 370
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/p$g;-><init>(Landroidx/compose/foundation/layout/s0;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 373
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 375
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 378
    :cond_1a
    return-void
.end method

.method public static final g(Landroidx/compose/foundation/layout/s0;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/foundation/layout/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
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
        endOffset = 0x3e4d
        key = 0x6b47faab
        startOffset = 0x3c7e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/s0;",
            "Z",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    const v0, 0x6b47faab

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, v8, 0x30

    .line 14
    move/from16 v2, p1

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/16 v1, 0x20

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v1, 0x10

    .line 29
    :goto_0
    or-int/2addr v1, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v8

    .line 32
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit16 v1, v1, 0x180

    .line 38
    :cond_2
    move-object/from16 v4, p2

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p2

    .line 47
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x100

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x80

    .line 58
    :goto_2
    or-int/2addr v1, v5

    .line 59
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v1, v1, 0xc00

    .line 65
    :cond_5
    move-object/from16 v6, p3

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v8, 0xc00

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p3

    .line 74
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x800

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x400

    .line 85
    :goto_4
    or-int/2addr v1, v7

    .line 86
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v1, v1, 0x6000

    .line 92
    :cond_8
    move-object/from16 v9, p4

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v9, v8, 0x6000

    .line 97
    if-nez v9, :cond_8

    .line 99
    move-object/from16 v9, p4

    .line 101
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_a

    .line 107
    const/16 v10, 0x4000

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v10, 0x2000

    .line 112
    :goto_6
    or-int/2addr v1, v10

    .line 113
    :goto_7
    and-int/lit8 v10, p9, 0x10

    .line 115
    const/high16 v11, 0x30000

    .line 117
    if-eqz v10, :cond_c

    .line 119
    or-int/2addr v1, v11

    .line 120
    :cond_b
    move-object/from16 v11, p5

    .line 122
    goto :goto_9

    .line 123
    :cond_c
    and-int/2addr v11, v8

    .line 124
    if-nez v11, :cond_b

    .line 126
    move-object/from16 v11, p5

    .line 128
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_d

    .line 134
    const/high16 v12, 0x20000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/high16 v12, 0x10000

    .line 139
    :goto_8
    or-int/2addr v1, v12

    .line 140
    :goto_9
    const/high16 v12, 0x180000

    .line 142
    and-int/2addr v12, v8

    .line 143
    move-object/from16 v14, p6

    .line 145
    if-nez v12, :cond_f

    .line 147
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_e

    .line 153
    const/high16 v12, 0x100000

    .line 155
    goto :goto_a

    .line 156
    :cond_e
    const/high16 v12, 0x80000

    .line 158
    :goto_a
    or-int/2addr v1, v12

    .line 159
    :cond_f
    const v12, 0x92491

    .line 162
    and-int/2addr v12, v1

    .line 163
    const v13, 0x92490

    .line 166
    const/4 v0, 0x0

    .line 167
    if-eq v12, v13, :cond_10

    .line 169
    const/4 v12, 0x1

    .line 170
    goto :goto_b

    .line 171
    :cond_10
    move v12, v0

    .line 172
    :goto_b
    and-int/lit8 v13, v1, 0x1

    .line 174
    invoke-interface {v15, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 177
    move-result v12

    .line 178
    if-eqz v12, :cond_18

    .line 180
    if-eqz v3, :cond_11

    .line 182
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 184
    move-object v11, v3

    .line 185
    goto :goto_c

    .line 186
    :cond_11
    move-object v11, v4

    .line 187
    :goto_c
    const/4 v3, 0x3

    .line 188
    const/4 v4, 0x0

    .line 189
    const/4 v12, 0x0

    .line 190
    if-eqz v5, :cond_12

    .line 192
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 195
    move-result-object v5

    .line 196
    const/16 v19, 0x0

    .line 198
    const/16 v20, 0x0

    .line 200
    const/16 v17, 0x0

    .line 202
    const/16 v18, 0x0

    .line 204
    const/16 v21, 0xf

    .line 206
    const/16 v22, 0x0

    .line 208
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->n(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 211
    move-result-object v6

    .line 212
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 215
    move-result-object v5

    .line 216
    move-object v6, v5

    .line 217
    :cond_12
    if-eqz v7, :cond_13

    .line 219
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 222
    move-result-object v3

    .line 223
    const/16 v19, 0x0

    .line 225
    const/16 v20, 0x0

    .line 227
    const/16 v17, 0x0

    .line 229
    const/16 v18, 0x0

    .line 231
    const/16 v21, 0xf

    .line 233
    const/16 v22, 0x0

    .line 235
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->D(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$c;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 238
    move-result-object v4

    .line 239
    invoke-virtual {v3, v4}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 242
    move-result-object v3

    .line 243
    move-object v13, v3

    .line 244
    goto :goto_d

    .line 245
    :cond_13
    move-object v13, v9

    .line 246
    :goto_d
    if-eqz v10, :cond_14

    .line 248
    const-string v3, "AnimatedVisibility"

    .line 250
    goto :goto_e

    .line 251
    :cond_14
    move-object/from16 v3, p5

    .line 253
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_15

    .line 259
    const/4 v4, -0x1

    .line 260
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:278)"

    .line 262
    const v7, 0x6b47faab

    .line 265
    invoke-static {v7, v1, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 268
    :cond_15
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 271
    move-result-object v4

    .line 272
    shr-int/lit8 v5, v1, 0x3

    .line 274
    and-int/lit8 v7, v5, 0xe

    .line 276
    shr-int/lit8 v9, v1, 0xc

    .line 278
    and-int/lit8 v9, v9, 0x70

    .line 280
    or-int/2addr v7, v9

    .line 281
    invoke-static {v4, v3, v15, v7, v0}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 284
    move-result-object v9

    .line 285
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 288
    move-result-object v0

    .line 289
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 291
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 294
    move-result-object v4

    .line 295
    if-ne v0, v4, :cond_16

    .line 297
    sget-object v0, Landroidx/compose/animation/p$l;->b:Landroidx/compose/animation/p$l;

    .line 299
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 302
    :cond_16
    move-object v10, v0

    .line 303
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 305
    and-int/lit16 v0, v1, 0x380

    .line 307
    or-int/lit8 v0, v0, 0x30

    .line 309
    and-int/lit16 v4, v1, 0x1c00

    .line 311
    or-int/2addr v0, v4

    .line 312
    const v4, 0xe000

    .line 315
    and-int/2addr v1, v4

    .line 316
    or-int/2addr v0, v1

    .line 317
    const/high16 v1, 0x70000

    .line 319
    and-int/2addr v1, v5

    .line 320
    or-int v16, v0, v1

    .line 322
    move-object v12, v6

    .line 323
    invoke-static/range {v9 .. v16}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 326
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_17

    .line 332
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 335
    :cond_17
    move-object v6, v3

    .line 336
    move-object v3, v11

    .line 337
    move-object v4, v12

    .line 338
    move-object v5, v13

    .line 339
    goto :goto_f

    .line 340
    :cond_18
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 343
    move-object v3, v4

    .line 344
    move-object v4, v6

    .line 345
    move-object v5, v9

    .line 346
    move-object/from16 v6, p5

    .line 348
    :goto_f
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 351
    move-result-object v10

    .line 352
    if-eqz v10, :cond_19

    .line 354
    new-instance v0, Landroidx/compose/animation/p$m;

    .line 356
    move-object/from16 v1, p0

    .line 358
    move-object/from16 v7, p6

    .line 360
    move/from16 v9, p9

    .line 362
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/p$m;-><init>(Landroidx/compose/foundation/layout/s0;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 365
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 367
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 370
    :cond_19
    return-void
.end method

.method public static final h(Landroidx/compose/foundation/layout/f9;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/foundation/layout/f9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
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
        endOffset = 0x6500
        key = 0x691cbc9b
        startOffset = 0x630a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move-object/from16 v2, p1

    .line 3
    move/from16 v8, p8

    .line 5
    const v0, 0x691cbc9b

    .line 8
    move-object/from16 v1, p7

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v15

    .line 14
    and-int/lit8 v1, v8, 0x30

    .line 16
    if-nez v1, :cond_2

    .line 18
    and-int/lit8 v1, v8, 0x40

    .line 20
    if-nez v1, :cond_0

    .line 22
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    :goto_0
    if-eqz v1, :cond_1

    .line 33
    const/16 v1, 0x20

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v1, 0x10

    .line 38
    :goto_1
    or-int/2addr v1, v8

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v1, v8

    .line 41
    :goto_2
    and-int/lit8 v3, p9, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 45
    or-int/lit16 v1, v1, 0x180

    .line 47
    :cond_3
    move-object/from16 v4, p2

    .line 49
    goto :goto_4

    .line 50
    :cond_4
    and-int/lit16 v4, v8, 0x180

    .line 52
    if-nez v4, :cond_3

    .line 54
    move-object/from16 v4, p2

    .line 56
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 62
    const/16 v5, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_5
    const/16 v5, 0x80

    .line 67
    :goto_3
    or-int/2addr v1, v5

    .line 68
    :goto_4
    and-int/lit8 v5, p9, 0x4

    .line 70
    if-eqz v5, :cond_7

    .line 72
    or-int/lit16 v1, v1, 0xc00

    .line 74
    :cond_6
    move-object/from16 v6, p3

    .line 76
    goto :goto_6

    .line 77
    :cond_7
    and-int/lit16 v6, v8, 0xc00

    .line 79
    if-nez v6, :cond_6

    .line 81
    move-object/from16 v6, p3

    .line 83
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v7

    .line 87
    if-eqz v7, :cond_8

    .line 89
    const/16 v7, 0x800

    .line 91
    goto :goto_5

    .line 92
    :cond_8
    const/16 v7, 0x400

    .line 94
    :goto_5
    or-int/2addr v1, v7

    .line 95
    :goto_6
    and-int/lit8 v7, p9, 0x8

    .line 97
    if-eqz v7, :cond_a

    .line 99
    or-int/lit16 v1, v1, 0x6000

    .line 101
    :cond_9
    move-object/from16 v9, p4

    .line 103
    goto :goto_8

    .line 104
    :cond_a
    and-int/lit16 v9, v8, 0x6000

    .line 106
    if-nez v9, :cond_9

    .line 108
    move-object/from16 v9, p4

    .line 110
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 113
    move-result v10

    .line 114
    if-eqz v10, :cond_b

    .line 116
    const/16 v10, 0x4000

    .line 118
    goto :goto_7

    .line 119
    :cond_b
    const/16 v10, 0x2000

    .line 121
    :goto_7
    or-int/2addr v1, v10

    .line 122
    :goto_8
    and-int/lit8 v10, p9, 0x10

    .line 124
    const/high16 v11, 0x30000

    .line 126
    if-eqz v10, :cond_d

    .line 128
    or-int/2addr v1, v11

    .line 129
    :cond_c
    move-object/from16 v11, p5

    .line 131
    goto :goto_a

    .line 132
    :cond_d
    and-int/2addr v11, v8

    .line 133
    if-nez v11, :cond_c

    .line 135
    move-object/from16 v11, p5

    .line 137
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v12

    .line 141
    if-eqz v12, :cond_e

    .line 143
    const/high16 v12, 0x20000

    .line 145
    goto :goto_9

    .line 146
    :cond_e
    const/high16 v12, 0x10000

    .line 148
    :goto_9
    or-int/2addr v1, v12

    .line 149
    :goto_a
    const/high16 v12, 0x180000

    .line 151
    and-int/2addr v12, v8

    .line 152
    move-object/from16 v14, p6

    .line 154
    if-nez v12, :cond_10

    .line 156
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 159
    move-result v12

    .line 160
    if-eqz v12, :cond_f

    .line 162
    const/high16 v12, 0x100000

    .line 164
    goto :goto_b

    .line 165
    :cond_f
    const/high16 v12, 0x80000

    .line 167
    :goto_b
    or-int/2addr v1, v12

    .line 168
    :cond_10
    const v12, 0x92491

    .line 171
    and-int/2addr v12, v1

    .line 172
    const v13, 0x92490

    .line 175
    const/4 v0, 0x0

    .line 176
    if-eq v12, v13, :cond_11

    .line 178
    const/4 v12, 0x1

    .line 179
    goto :goto_c

    .line 180
    :cond_11
    move v12, v0

    .line 181
    :goto_c
    and-int/lit8 v13, v1, 0x1

    .line 183
    invoke-interface {v15, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 186
    move-result v12

    .line 187
    if-eqz v12, :cond_19

    .line 189
    if-eqz v3, :cond_12

    .line 191
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 193
    move-object v11, v3

    .line 194
    goto :goto_d

    .line 195
    :cond_12
    move-object v11, v4

    .line 196
    :goto_d
    const/4 v3, 0x3

    .line 197
    const/4 v4, 0x0

    .line 198
    const/4 v12, 0x0

    .line 199
    if-eqz v5, :cond_13

    .line 201
    const/16 v19, 0x0

    .line 203
    const/16 v20, 0x0

    .line 205
    const/16 v17, 0x0

    .line 207
    const/16 v18, 0x0

    .line 209
    const/16 v21, 0xf

    .line 211
    const/16 v22, 0x0

    .line 213
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->j(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 216
    move-result-object v5

    .line 217
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 220
    move-result-object v6

    .line 221
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 224
    move-result-object v5

    .line 225
    move-object v6, v5

    .line 226
    :cond_13
    if-eqz v7, :cond_14

    .line 228
    const/16 v19, 0x0

    .line 230
    const/16 v20, 0x0

    .line 232
    const/16 v17, 0x0

    .line 234
    const/16 v18, 0x0

    .line 236
    const/16 v21, 0xf

    .line 238
    const/16 v22, 0x0

    .line 240
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->z(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 243
    move-result-object v5

    .line 244
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v5, v3}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 251
    move-result-object v3

    .line 252
    move-object v13, v3

    .line 253
    goto :goto_e

    .line 254
    :cond_14
    move-object v13, v9

    .line 255
    :goto_e
    if-eqz v10, :cond_15

    .line 257
    const-string v3, "AnimatedVisibility"

    .line 259
    goto :goto_f

    .line 260
    :cond_15
    move-object/from16 v3, p5

    .line 262
    :goto_f
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 265
    move-result v4

    .line 266
    if-eqz v4, :cond_16

    .line 268
    const/4 v4, -0x1

    .line 269
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:449)"

    .line 271
    const v7, 0x691cbc9b

    .line 274
    invoke-static {v7, v1, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 277
    :cond_16
    sget v4, Landroidx/compose/animation/core/y1;->e:I

    .line 279
    shr-int/lit8 v5, v1, 0x3

    .line 281
    and-int/lit8 v7, v5, 0xe

    .line 283
    or-int/2addr v4, v7

    .line 284
    shr-int/lit8 v7, v1, 0xc

    .line 286
    and-int/lit8 v7, v7, 0x70

    .line 288
    or-int/2addr v4, v7

    .line 289
    invoke-static {v2, v3, v15, v4, v0}, Landroidx/compose/animation/core/y3;->D(Landroidx/compose/animation/core/z3;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 292
    move-result-object v9

    .line 293
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 296
    move-result-object v0

    .line 297
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 299
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 302
    move-result-object v4

    .line 303
    if-ne v0, v4, :cond_17

    .line 305
    sget-object v0, Landroidx/compose/animation/p$p;->b:Landroidx/compose/animation/p$p;

    .line 307
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 310
    :cond_17
    move-object v10, v0

    .line 311
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 313
    and-int/lit16 v0, v1, 0x380

    .line 315
    or-int/lit8 v0, v0, 0x30

    .line 317
    and-int/lit16 v4, v1, 0x1c00

    .line 319
    or-int/2addr v0, v4

    .line 320
    const v4, 0xe000

    .line 323
    and-int/2addr v1, v4

    .line 324
    or-int/2addr v0, v1

    .line 325
    const/high16 v1, 0x70000

    .line 327
    and-int/2addr v1, v5

    .line 328
    or-int v16, v0, v1

    .line 330
    move-object v12, v6

    .line 331
    invoke-static/range {v9 .. v16}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 334
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_18

    .line 340
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 343
    :cond_18
    move-object v6, v3

    .line 344
    move-object v3, v11

    .line 345
    move-object v4, v12

    .line 346
    move-object v5, v13

    .line 347
    goto :goto_10

    .line 348
    :cond_19
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 351
    move-object v3, v4

    .line 352
    move-object v4, v6

    .line 353
    move-object v5, v9

    .line 354
    move-object/from16 v6, p5

    .line 356
    :goto_10
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 359
    move-result-object v10

    .line 360
    if-eqz v10, :cond_1a

    .line 362
    new-instance v0, Landroidx/compose/animation/p$e;

    .line 364
    move-object/from16 v1, p0

    .line 366
    move-object/from16 v7, p6

    .line 368
    move/from16 v9, p9

    .line 370
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/p$e;-><init>(Landroidx/compose/foundation/layout/f9;Landroidx/compose/animation/core/y1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 373
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 375
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 378
    :cond_1a
    return-void
.end method

.method public static final i(Landroidx/compose/foundation/layout/f9;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/foundation/layout/f9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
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
        endOffset = 0x2d3e
        key = 0xdf36d93
        startOffset = 0x2b6c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/f9;",
            "Z",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    const v0, 0xdf36d93

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v15

    .line 12
    and-int/lit8 v1, v8, 0x30

    .line 14
    move/from16 v2, p1

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    const/16 v1, 0x20

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/16 v1, 0x10

    .line 29
    :goto_0
    or-int/2addr v1, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v8

    .line 32
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit16 v1, v1, 0x180

    .line 38
    :cond_2
    move-object/from16 v4, p2

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit16 v4, v8, 0x180

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p2

    .line 47
    invoke-interface {v15, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x100

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x80

    .line 58
    :goto_2
    or-int/2addr v1, v5

    .line 59
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v1, v1, 0xc00

    .line 65
    :cond_5
    move-object/from16 v6, p3

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v8, 0xc00

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p3

    .line 74
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_7

    .line 80
    const/16 v7, 0x800

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v7, 0x400

    .line 85
    :goto_4
    or-int/2addr v1, v7

    .line 86
    :goto_5
    and-int/lit8 v7, p9, 0x8

    .line 88
    if-eqz v7, :cond_9

    .line 90
    or-int/lit16 v1, v1, 0x6000

    .line 92
    :cond_8
    move-object/from16 v9, p4

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v9, v8, 0x6000

    .line 97
    if-nez v9, :cond_8

    .line 99
    move-object/from16 v9, p4

    .line 101
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_a

    .line 107
    const/16 v10, 0x4000

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v10, 0x2000

    .line 112
    :goto_6
    or-int/2addr v1, v10

    .line 113
    :goto_7
    and-int/lit8 v10, p9, 0x10

    .line 115
    const/high16 v11, 0x30000

    .line 117
    if-eqz v10, :cond_c

    .line 119
    or-int/2addr v1, v11

    .line 120
    :cond_b
    move-object/from16 v11, p5

    .line 122
    goto :goto_9

    .line 123
    :cond_c
    and-int/2addr v11, v8

    .line 124
    if-nez v11, :cond_b

    .line 126
    move-object/from16 v11, p5

    .line 128
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_d

    .line 134
    const/high16 v12, 0x20000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/high16 v12, 0x10000

    .line 139
    :goto_8
    or-int/2addr v1, v12

    .line 140
    :goto_9
    const/high16 v12, 0x180000

    .line 142
    and-int/2addr v12, v8

    .line 143
    move-object/from16 v14, p6

    .line 145
    if-nez v12, :cond_f

    .line 147
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_e

    .line 153
    const/high16 v12, 0x100000

    .line 155
    goto :goto_a

    .line 156
    :cond_e
    const/high16 v12, 0x80000

    .line 158
    :goto_a
    or-int/2addr v1, v12

    .line 159
    :cond_f
    const v12, 0x92491

    .line 162
    and-int/2addr v12, v1

    .line 163
    const v13, 0x92490

    .line 166
    const/4 v0, 0x0

    .line 167
    if-eq v12, v13, :cond_10

    .line 169
    const/4 v12, 0x1

    .line 170
    goto :goto_b

    .line 171
    :cond_10
    move v12, v0

    .line 172
    :goto_b
    and-int/lit8 v13, v1, 0x1

    .line 174
    invoke-interface {v15, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 177
    move-result v12

    .line 178
    if-eqz v12, :cond_18

    .line 180
    if-eqz v3, :cond_11

    .line 182
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 184
    move-object v11, v3

    .line 185
    goto :goto_c

    .line 186
    :cond_11
    move-object v11, v4

    .line 187
    :goto_c
    const/4 v3, 0x3

    .line 188
    const/4 v4, 0x0

    .line 189
    const/4 v12, 0x0

    .line 190
    if-eqz v5, :cond_12

    .line 192
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 195
    move-result-object v5

    .line 196
    const/16 v19, 0x0

    .line 198
    const/16 v20, 0x0

    .line 200
    const/16 v17, 0x0

    .line 202
    const/16 v18, 0x0

    .line 204
    const/16 v21, 0xf

    .line 206
    const/16 v22, 0x0

    .line 208
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->j(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 211
    move-result-object v6

    .line 212
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 215
    move-result-object v5

    .line 216
    move-object v6, v5

    .line 217
    :cond_12
    if-eqz v7, :cond_13

    .line 219
    invoke-static {v12, v4, v3, v12}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 222
    move-result-object v3

    .line 223
    const/16 v19, 0x0

    .line 225
    const/16 v20, 0x0

    .line 227
    const/16 v17, 0x0

    .line 229
    const/16 v18, 0x0

    .line 231
    const/16 v21, 0xf

    .line 233
    const/16 v22, 0x0

    .line 235
    invoke-static/range {v17 .. v22}, Landroidx/compose/animation/l0;->z(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e$b;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 238
    move-result-object v4

    .line 239
    invoke-virtual {v3, v4}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 242
    move-result-object v3

    .line 243
    move-object v13, v3

    .line 244
    goto :goto_d

    .line 245
    :cond_13
    move-object v13, v9

    .line 246
    :goto_d
    if-eqz v10, :cond_14

    .line 248
    const-string v3, "AnimatedVisibility"

    .line 250
    goto :goto_e

    .line 251
    :cond_14
    move-object/from16 v3, p5

    .line 253
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_15

    .line 259
    const/4 v4, -0x1

    .line 260
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:205)"

    .line 262
    const v7, 0xdf36d93

    .line 265
    invoke-static {v7, v1, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 268
    :cond_15
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 271
    move-result-object v4

    .line 272
    shr-int/lit8 v5, v1, 0x3

    .line 274
    and-int/lit8 v7, v5, 0xe

    .line 276
    shr-int/lit8 v9, v1, 0xc

    .line 278
    and-int/lit8 v9, v9, 0x70

    .line 280
    or-int/2addr v7, v9

    .line 281
    invoke-static {v4, v3, v15, v7, v0}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 284
    move-result-object v9

    .line 285
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 288
    move-result-object v0

    .line 289
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 291
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 294
    move-result-object v4

    .line 295
    if-ne v0, v4, :cond_16

    .line 297
    sget-object v0, Landroidx/compose/animation/p$j;->b:Landroidx/compose/animation/p$j;

    .line 299
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 302
    :cond_16
    move-object v10, v0

    .line 303
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 305
    and-int/lit16 v0, v1, 0x380

    .line 307
    or-int/lit8 v0, v0, 0x30

    .line 309
    and-int/lit16 v4, v1, 0x1c00

    .line 311
    or-int/2addr v0, v4

    .line 312
    const v4, 0xe000

    .line 315
    and-int/2addr v1, v4

    .line 316
    or-int/2addr v0, v1

    .line 317
    const/high16 v1, 0x70000

    .line 319
    and-int/2addr v1, v5

    .line 320
    or-int v16, v0, v1

    .line 322
    move-object v12, v6

    .line 323
    invoke-static/range {v9 .. v16}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 326
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_17

    .line 332
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 335
    :cond_17
    move-object v6, v3

    .line 336
    move-object v3, v11

    .line 337
    move-object v4, v12

    .line 338
    move-object v5, v13

    .line 339
    goto :goto_f

    .line 340
    :cond_18
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 343
    move-object v3, v4

    .line 344
    move-object v4, v6

    .line 345
    move-object v5, v9

    .line 346
    move-object/from16 v6, p5

    .line 348
    :goto_f
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 351
    move-result-object v10

    .line 352
    if-eqz v10, :cond_19

    .line 354
    new-instance v0, Landroidx/compose/animation/p$k;

    .line 356
    move-object/from16 v1, p0

    .line 358
    move-object/from16 v7, p6

    .line 360
    move/from16 v9, p9

    .line 362
    invoke-direct/range {v0 .. v9}, Landroidx/compose/animation/p$k;-><init>(Landroidx/compose/foundation/layout/f9;ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 365
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 367
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 370
    :cond_19
    return-void
.end method

.method public static final j(ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/n0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/p0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1c1c
        key = -0x5659dfc5
        startOffset = 0x1a66
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move/from16 v7, p7

    .line 3
    const v0, -0x5659dfc5

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v14

    .line 12
    and-int/lit8 v1, v7, 0x6

    .line 14
    if-nez v1, :cond_1

    .line 16
    move/from16 v1, p0

    .line 18
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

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
    or-int/2addr v2, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v1, p0

    .line 31
    move v2, v7

    .line 32
    :goto_1
    and-int/lit8 v3, p8, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v4, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v7, 0x30

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p1

    .line 47
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v5

    .line 59
    :goto_3
    and-int/lit8 v5, p8, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v7, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 80
    const/16 v8, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v8

    .line 86
    :goto_5
    and-int/lit8 v8, p8, 0x8

    .line 88
    if-eqz v8, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v9, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v9, v7, 0xc00

    .line 97
    if-nez v9, :cond_8

    .line 99
    move-object/from16 v9, p3

    .line 101
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_a

    .line 107
    const/16 v10, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v10, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v10

    .line 113
    :goto_7
    and-int/lit8 v10, p8, 0x10

    .line 115
    if-eqz v10, :cond_c

    .line 117
    or-int/lit16 v2, v2, 0x6000

    .line 119
    :cond_b
    move-object/from16 v11, p4

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v11, v7, 0x6000

    .line 124
    if-nez v11, :cond_b

    .line 126
    move-object/from16 v11, p4

    .line 128
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_d

    .line 134
    const/16 v12, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v12, 0x2000

    .line 139
    :goto_8
    or-int/2addr v2, v12

    .line 140
    :goto_9
    const/high16 v12, 0x30000

    .line 142
    and-int/2addr v12, v7

    .line 143
    move-object/from16 v13, p5

    .line 145
    if-nez v12, :cond_f

    .line 147
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_e

    .line 153
    const/high16 v12, 0x20000

    .line 155
    goto :goto_a

    .line 156
    :cond_e
    const/high16 v12, 0x10000

    .line 158
    :goto_a
    or-int/2addr v2, v12

    .line 159
    :cond_f
    const v12, 0x12493

    .line 162
    and-int/2addr v12, v2

    .line 163
    const v15, 0x12492

    .line 166
    const/4 v0, 0x0

    .line 167
    if-eq v12, v15, :cond_10

    .line 169
    const/4 v12, 0x1

    .line 170
    goto :goto_b

    .line 171
    :cond_10
    move v12, v0

    .line 172
    :goto_b
    and-int/lit8 v15, v2, 0x1

    .line 174
    invoke-interface {v14, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 177
    move-result v12

    .line 178
    if-eqz v12, :cond_18

    .line 180
    if-eqz v3, :cond_11

    .line 182
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 184
    move/from16 v22, v10

    .line 186
    move-object v10, v3

    .line 187
    move/from16 v3, v22

    .line 189
    goto :goto_c

    .line 190
    :cond_11
    move v3, v10

    .line 191
    move-object v10, v4

    .line 192
    :goto_c
    const/4 v4, 0x3

    .line 193
    const/4 v12, 0x0

    .line 194
    const/4 v15, 0x0

    .line 195
    if-eqz v5, :cond_12

    .line 197
    invoke-static {v15, v12, v4, v15}, Landroidx/compose/animation/l0;->p(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 200
    move-result-object v5

    .line 201
    const/16 v18, 0x0

    .line 203
    const/16 v19, 0x0

    .line 205
    const/16 v16, 0x0

    .line 207
    const/16 v17, 0x0

    .line 209
    const/16 v20, 0xf

    .line 211
    const/16 v21, 0x0

    .line 213
    invoke-static/range {v16 .. v21}, Landroidx/compose/animation/l0;->l(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/n0;

    .line 216
    move-result-object v6

    .line 217
    invoke-virtual {v5, v6}, Landroidx/compose/animation/n0;->c(Landroidx/compose/animation/n0;)Landroidx/compose/animation/n0;

    .line 220
    move-result-object v5

    .line 221
    move-object v11, v5

    .line 222
    goto :goto_d

    .line 223
    :cond_12
    move-object v11, v6

    .line 224
    :goto_d
    if-eqz v8, :cond_13

    .line 226
    const/16 v18, 0x0

    .line 228
    const/16 v19, 0x0

    .line 230
    const/16 v16, 0x0

    .line 232
    const/16 v17, 0x0

    .line 234
    const/16 v20, 0xf

    .line 236
    const/16 v21, 0x0

    .line 238
    invoke-static/range {v16 .. v21}, Landroidx/compose/animation/l0;->B(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 241
    move-result-object v5

    .line 242
    invoke-static {v15, v12, v4, v15}, Landroidx/compose/animation/l0;->r(Landroidx/compose/animation/core/z0;FILjava/lang/Object;)Landroidx/compose/animation/p0;

    .line 245
    move-result-object v4

    .line 246
    invoke-virtual {v5, v4}, Landroidx/compose/animation/p0;->d(Landroidx/compose/animation/p0;)Landroidx/compose/animation/p0;

    .line 249
    move-result-object v4

    .line 250
    move-object v12, v4

    .line 251
    goto :goto_e

    .line 252
    :cond_13
    move-object v12, v9

    .line 253
    :goto_e
    if-eqz v3, :cond_14

    .line 255
    const-string v3, "AnimatedVisibility"

    .line 257
    goto :goto_f

    .line 258
    :cond_14
    move-object/from16 v3, p4

    .line 260
    :goto_f
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 263
    move-result v4

    .line 264
    if-eqz v4, :cond_15

    .line 266
    const/4 v4, -0x1

    .line 267
    const-string v5, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)"

    .line 269
    const v6, -0x5659dfc5

    .line 272
    invoke-static {v6, v2, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 275
    :cond_15
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 278
    move-result-object v4

    .line 279
    and-int/lit8 v5, v2, 0xe

    .line 281
    shr-int/lit8 v6, v2, 0x9

    .line 283
    and-int/lit8 v6, v6, 0x70

    .line 285
    or-int/2addr v5, v6

    .line 286
    invoke-static {v4, v3, v14, v5, v0}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 289
    move-result-object v8

    .line 290
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 293
    move-result-object v0

    .line 294
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 296
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 299
    move-result-object v4

    .line 300
    if-ne v0, v4, :cond_16

    .line 302
    sget-object v0, Landroidx/compose/animation/p$d;->b:Landroidx/compose/animation/p$d;

    .line 304
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 307
    :cond_16
    move-object v9, v0

    .line 308
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 310
    shl-int/lit8 v0, v2, 0x3

    .line 312
    and-int/lit16 v4, v0, 0x380

    .line 314
    or-int/lit8 v4, v4, 0x30

    .line 316
    and-int/lit16 v5, v0, 0x1c00

    .line 318
    or-int/2addr v4, v5

    .line 319
    const v5, 0xe000

    .line 322
    and-int/2addr v0, v5

    .line 323
    or-int/2addr v0, v4

    .line 324
    const/high16 v4, 0x70000

    .line 326
    and-int/2addr v2, v4

    .line 327
    or-int v15, v0, v2

    .line 329
    invoke-static/range {v8 .. v15}, Landroidx/compose/animation/p;->k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 332
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 335
    move-result v0

    .line 336
    if-eqz v0, :cond_17

    .line 338
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 341
    :cond_17
    move-object v5, v3

    .line 342
    move-object v2, v10

    .line 343
    move-object v3, v11

    .line 344
    move-object v4, v12

    .line 345
    goto :goto_10

    .line 346
    :cond_18
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 349
    move-object/from16 v5, p4

    .line 351
    move-object v2, v4

    .line 352
    move-object v3, v6

    .line 353
    move-object v4, v9

    .line 354
    :goto_10
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 357
    move-result-object v9

    .line 358
    if-eqz v9, :cond_19

    .line 360
    new-instance v0, Landroidx/compose/animation/p$i;

    .line 362
    move-object/from16 v6, p5

    .line 364
    move/from16 v8, p8

    .line 366
    invoke-direct/range {v0 .. v8}, Landroidx/compose/animation/p$i;-><init>(ZLandroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;II)V

    .line 369
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 371
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 374
    :cond_19
    return-void
.end method

.method public static final k(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
    .locals 17
    .param p0    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x9a22
        key = 0x65b46798
        startOffset = 0x965b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/animation/core/n3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/n0;",
            "Landroidx/compose/animation/p0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/animation/q;",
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
    move-object/from16 v11, p2

    .line 7
    move/from16 v12, p7

    .line 9
    const v2, 0x65b46798

    .line 12
    move-object/from16 v3, p6

    .line 14
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v8

    .line 18
    and-int/lit8 v3, v12, 0x6

    .line 20
    const/4 v4, 0x4

    .line 21
    if-nez v3, :cond_1

    .line 23
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 29
    move v3, v4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x2

    .line 32
    :goto_0
    or-int/2addr v3, v12

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v3, v12

    .line 35
    :goto_1
    and-int/lit8 v5, v12, 0x30

    .line 37
    const/16 v6, 0x20

    .line 39
    if-nez v5, :cond_3

    .line 41
    invoke-interface {v8, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 47
    move v5, v6

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 51
    :goto_2
    or-int/2addr v3, v5

    .line 52
    :cond_3
    and-int/lit16 v5, v12, 0x180

    .line 54
    if-nez v5, :cond_5

    .line 56
    invoke-interface {v8, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 62
    const/16 v5, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v5, 0x80

    .line 67
    :goto_3
    or-int/2addr v3, v5

    .line 68
    :cond_5
    and-int/lit16 v5, v12, 0xc00

    .line 70
    if-nez v5, :cond_7

    .line 72
    move-object/from16 v5, p3

    .line 74
    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_6

    .line 80
    const/16 v7, 0x800

    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v7, 0x400

    .line 85
    :goto_4
    or-int/2addr v3, v7

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move-object/from16 v5, p3

    .line 89
    :goto_5
    and-int/lit16 v7, v12, 0x6000

    .line 91
    if-nez v7, :cond_9

    .line 93
    move-object/from16 v7, p4

    .line 95
    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_8

    .line 101
    const/16 v9, 0x4000

    .line 103
    goto :goto_6

    .line 104
    :cond_8
    const/16 v9, 0x2000

    .line 106
    :goto_6
    or-int/2addr v3, v9

    .line 107
    goto :goto_7

    .line 108
    :cond_9
    move-object/from16 v7, p4

    .line 110
    :goto_7
    const/high16 v9, 0x30000

    .line 112
    and-int v10, v12, v9

    .line 114
    if-nez v10, :cond_b

    .line 116
    move-object/from16 v10, p5

    .line 118
    invoke-interface {v8, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_a

    .line 124
    const/high16 v13, 0x20000

    .line 126
    goto :goto_8

    .line 127
    :cond_a
    const/high16 v13, 0x10000

    .line 129
    :goto_8
    or-int/2addr v3, v13

    .line 130
    goto :goto_9

    .line 131
    :cond_b
    move-object/from16 v10, p5

    .line 133
    :goto_9
    const v13, 0x12493

    .line 136
    and-int/2addr v13, v3

    .line 137
    const/4 v14, 0x1

    .line 138
    const v15, 0x12492

    .line 141
    const/16 v16, 0x0

    .line 143
    if-eq v13, v15, :cond_c

    .line 145
    move v13, v14

    .line 146
    goto :goto_a

    .line 147
    :cond_c
    move/from16 v13, v16

    .line 149
    :goto_a
    and-int/lit8 v15, v3, 0x1

    .line 151
    invoke-interface {v8, v13, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 154
    move-result v13

    .line 155
    if-eqz v13, :cond_13

    .line 157
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 160
    move-result v13

    .line 161
    if-eqz v13, :cond_d

    .line 163
    const/4 v13, -0x1

    .line 164
    const-string v15, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:678)"

    .line 166
    invoke-static {v2, v3, v13, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 169
    :cond_d
    and-int/lit8 v2, v3, 0x70

    .line 171
    if-ne v2, v6, :cond_e

    .line 173
    move v6, v14

    .line 174
    goto :goto_b

    .line 175
    :cond_e
    move/from16 v6, v16

    .line 177
    :goto_b
    and-int/lit8 v13, v3, 0xe

    .line 179
    if-ne v13, v4, :cond_f

    .line 181
    goto :goto_c

    .line 182
    :cond_f
    move/from16 v14, v16

    .line 184
    :goto_c
    or-int v4, v6, v14

    .line 186
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 189
    move-result-object v6

    .line 190
    if-nez v4, :cond_10

    .line 192
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 194
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 197
    move-result-object v4

    .line 198
    if-ne v6, v4, :cond_11

    .line 200
    :cond_10
    new-instance v6, Landroidx/compose/animation/p$q;

    .line 202
    invoke-direct {v6, v1, v0}, Landroidx/compose/animation/p$q;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n3;)V

    .line 205
    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 208
    :cond_11
    check-cast v6, Lkotlin/jvm/functions/Function3;

    .line 210
    invoke-static {v11, v6}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 213
    move-result-object v4

    .line 214
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 217
    move-result-object v6

    .line 218
    sget-object v14, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 220
    invoke-virtual {v14}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 223
    move-result-object v14

    .line 224
    if-ne v6, v14, :cond_12

    .line 226
    sget-object v6, Landroidx/compose/animation/p$r;->b:Landroidx/compose/animation/p$r;

    .line 228
    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 231
    :cond_12
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 233
    or-int/2addr v9, v13

    .line 234
    or-int/2addr v2, v9

    .line 235
    and-int/lit16 v9, v3, 0x1c00

    .line 237
    or-int/2addr v2, v9

    .line 238
    const v9, 0xe000

    .line 241
    and-int/2addr v9, v3

    .line 242
    or-int/2addr v2, v9

    .line 243
    const/high16 v9, 0x1c00000

    .line 245
    shl-int/lit8 v3, v3, 0x6

    .line 247
    and-int/2addr v3, v9

    .line 248
    or-int v9, v2, v3

    .line 250
    const/16 v10, 0x40

    .line 252
    move-object v5, v6

    .line 253
    const/4 v6, 0x0

    .line 254
    move-object/from16 v3, p3

    .line 256
    move-object v2, v4

    .line 257
    move-object v4, v7

    .line 258
    move-object/from16 v7, p5

    .line 260
    invoke-static/range {v0 .. v10}, Landroidx/compose/animation/p;->a(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/k1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 263
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 266
    move-result v0

    .line 267
    if-eqz v0, :cond_14

    .line 269
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 272
    goto :goto_d

    .line 273
    :cond_13
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 276
    :cond_14
    :goto_d
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 279
    move-result-object v8

    .line 280
    if-eqz v8, :cond_15

    .line 282
    new-instance v0, Landroidx/compose/animation/p$s;

    .line 284
    move-object/from16 v1, p0

    .line 286
    move-object/from16 v2, p1

    .line 288
    move-object/from16 v4, p3

    .line 290
    move-object/from16 v5, p4

    .line 292
    move-object/from16 v6, p5

    .line 294
    move-object v3, v11

    .line 295
    move v7, v12

    .line 296
    invoke-direct/range {v0 .. v7}, Landroidx/compose/animation/p$s;-><init>(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function3;I)V

    .line 299
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 301
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 304
    :cond_15
    return-void
.end method

.method public static final l(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/animation/core/n3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/p;->n(Landroidx/compose/animation/core/n3;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final n(Landroidx/compose/animation/core/n3;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/compose/animation/i0;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/animation/i0;->PostExit:Landroidx/compose/animation/i0;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    if-ne p0, v1, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static final o(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/i0;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xb50e
        key = 0x158d233e
        startOffset = 0xb135
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/animation/core/n3<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;TT;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/i0;"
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
    const-string v0, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:848)"

    .line 9
    const v1, 0x158d233e

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const p4, -0x192ea2d9

    .line 19
    invoke-interface {p3, p4, p0}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 22
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->E()Z

    .line 25
    move-result p4

    .line 26
    if-eqz p4, :cond_3

    .line 28
    const p4, -0xca56761

    .line 31
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 34
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 37
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Ljava/lang/Boolean;

    .line 43
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_1

    .line 49
    sget-object p0, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/Boolean;

    .line 62
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_2

    .line 68
    sget-object p0, Landroidx/compose/animation/i0;->PostExit:Landroidx/compose/animation/i0;

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    sget-object p0, Landroidx/compose/animation/i0;->PreEnter:Landroidx/compose/animation/i0;

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const p4, -0xca1388c

    .line 77
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 80
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 83
    move-result-object p4

    .line 84
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 86
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 89
    move-result-object v0

    .line 90
    if-ne p4, v0, :cond_4

    .line 92
    sget-object p4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 94
    const/4 v0, 0x2

    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-static {p4, v1, v0, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 99
    move-result-object p4

    .line 100
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 103
    :cond_4
    check-cast p4, Landroidx/compose/runtime/e5;

    .line 105
    invoke-virtual {p0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 108
    move-result-object p0

    .line 109
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object p0

    .line 113
    check-cast p0, Ljava/lang/Boolean;

    .line 115
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_5

    .line 121
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 123
    invoke-interface {p4, p0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 126
    :cond_5
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    move-result-object p0

    .line 130
    check-cast p0, Ljava/lang/Boolean;

    .line 132
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_6

    .line 138
    sget-object p0, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 140
    goto :goto_0

    .line 141
    :cond_6
    invoke-interface {p4}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 144
    move-result-object p0

    .line 145
    check-cast p0, Ljava/lang/Boolean;

    .line 147
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 150
    move-result p0

    .line 151
    if-eqz p0, :cond_7

    .line 153
    sget-object p0, Landroidx/compose/animation/i0;->PostExit:Landroidx/compose/animation/i0;

    .line 155
    goto :goto_0

    .line 156
    :cond_7
    sget-object p0, Landroidx/compose/animation/i0;->PreEnter:Landroidx/compose/animation/i0;

    .line 158
    :goto_0
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 161
    :goto_1
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E0()V

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_8

    .line 170
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 173
    :cond_8
    return-object p0
.end method
