.class public final Landroidx/compose/foundation/text/selection/l;
.super Ljava/lang/Object;
.source "AndroidSelectionHandles.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,231:1\n1047#2,6:232\n1047#2,6:268\n1047#2,6:309\n1047#2,6:319\n1047#2,6:349\n75#3:238\n75#3:348\n33#4:239\n33#4:252\n53#5,3:240\n53#5,3:253\n53#5,3:257\n60#5:346\n536#6,9:243\n545#6,8:260\n30#7:256\n273#7:274\n273#7:275\n273#7:276\n368#8:277\n99#9:278\n97#9,8:279\n106#9:318\n81#10,6:287\n88#10,6:302\n96#10:317\n402#11,9:293\n411#11:308\n412#11,2:315\n167#12,6:325\n249#12,14:331\n57#13:345\n23#14:347\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n72#1:232,6\n222#1:268,6\n107#1:309,6\n114#1:319,6\n131#1:349,6\n84#1:238\n130#1:348\n201#1:239\n208#1:252\n201#1:240,3\n208#1:253,3\n210#1:257,3\n132#1:346\n197#1:243,9\n197#1:260,8\n210#1:256\n79#1:274\n107#1:275\n114#1:276\n87#1:277\n97#1:278\n97#1:279,8\n97#1:318\n97#1:287,6\n97#1:302,6\n97#1:317\n97#1:293,9\n97#1:308\n97#1:315,2\n140#1:325,6\n140#1:331,14\n132#1:345\n132#1:347\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u000b*\u00020\u000b2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a2\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\r0\u0010\u00a2\u0006\u0002\u0008\u001fH\u0001\u00a2\u0006\u0004\u0008!\u0010\"\u00a8\u0006#"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/a0;",
        "offsetProvider",
        "",
        "isStartHandle",
        "Landroidx/compose/ui/text/style/k;",
        "direction",
        "handlesCrossed",
        "Landroidx/compose/ui/unit/m;",
        "minTouchTargetSize",
        "",
        "lineHeight",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "n",
        "(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V",
        "Lkotlin/Function0;",
        "iconVisible",
        "isLeft",
        "o",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V",
        "x",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/draw/k;",
        "radius",
        "Landroidx/compose/ui/graphics/l3;",
        "w",
        "(Landroidx/compose/ui/draw/k;F)Landroidx/compose/ui/graphics/l3;",
        "positionProvider",
        "Landroidx/compose/ui/e;",
        "handleReferencePoint",
        "Landroidx/compose/runtime/q;",
        "content",
        "l",
        "(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "foundation"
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
        "SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,231:1\n1047#2,6:232\n1047#2,6:268\n1047#2,6:309\n1047#2,6:319\n1047#2,6:349\n75#3:238\n75#3:348\n33#4:239\n33#4:252\n53#5,3:240\n53#5,3:253\n53#5,3:257\n60#5:346\n536#6,9:243\n545#6,8:260\n30#7:256\n273#7:274\n273#7:275\n273#7:276\n368#8:277\n99#9:278\n97#9,8:279\n106#9:318\n81#10,6:287\n88#10,6:302\n96#10:317\n402#11,9:293\n411#11:308\n412#11,2:315\n167#12,6:325\n249#12,14:331\n57#13:345\n23#14:347\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n72#1:232,6\n222#1:268,6\n107#1:309,6\n114#1:319,6\n131#1:349,6\n84#1:238\n130#1:348\n201#1:239\n208#1:252\n201#1:240,3\n208#1:253,3\n210#1:257,3\n132#1:346\n197#1:243,9\n197#1:260,8\n210#1:256\n79#1:274\n107#1:275\n114#1:276\n87#1:277\n97#1:278\n97#1:279,8\n97#1:318\n97#1:287,6\n97#1:302,6\n97#1:317\n97#1:293,9\n97#1:308\n97#1:315,2\n140#1:325,6\n140#1:331,14\n132#1:345\n132#1:347\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    invoke-interface/range {p4 .. p4}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    invoke-interface/range {p0 .. p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ljava/lang/Boolean;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object v0

    .line 19
    :cond_0
    if-eqz p1, :cond_1

    .line 21
    invoke-interface/range {p4 .. p4}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 24
    move-result-wide v0

    .line 25
    invoke-interface/range {p4 .. p4}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 32
    move-result-wide v3

    .line 33
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 36
    move-result-object v5

    .line 37
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 40
    :try_start_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 43
    move-result-object v5

    .line 44
    const/high16 v6, -0x40800000    # -1.0f

    .line 46
    const/high16 v7, 0x3f800000    # 1.0f

    .line 48
    invoke-interface {v5, v6, v7, v0, v1}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V

    .line 51
    const/4 v13, 0x0

    .line 52
    const/4 v15, 0x0

    .line 53
    const/16 v16, 0x2e

    .line 55
    const/16 v17, 0x0

    .line 57
    const-wide/16 v10, 0x0

    .line 59
    const/4 v12, 0x0

    .line 60
    move-object/from16 v9, p2

    .line 62
    move-object/from16 v14, p3

    .line 64
    move-object/from16 v8, p4

    .line 66
    invoke-static/range {v8 .. v17}, Landroidx/compose/ui/graphics/drawscope/f;->B3(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    invoke-static {v2, v3, v4}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 77
    throw v0

    .line 78
    :cond_1
    const/4 v10, 0x0

    .line 79
    const/4 v12, 0x0

    .line 80
    const-wide/16 v7, 0x0

    .line 82
    const/4 v9, 0x0

    .line 83
    const/16 v13, 0x2e

    .line 85
    const/4 v14, 0x0

    .line 86
    move-object/from16 v6, p2

    .line 88
    move-object/from16 v11, p3

    .line 90
    move-object/from16 v5, p4

    .line 92
    invoke-static/range {v5 .. v14}, Landroidx/compose/ui/graphics/drawscope/f;->B3(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 95
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    return-object v0
.end method

.method public static synthetic a(Landroidx/compose/foundation/text/selection/a0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/l;->t(Landroidx/compose/foundation/text/selection/a0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/text/selection/l;->s(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/l;->m(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/l;->p(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/l;->A(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/l;->y(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/text/selection/l;->v(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/selection/a0;ZZLandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/l;->q(Landroidx/compose/foundation/text/selection/a0;ZZLandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/selection/a0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/l;->u(Landroidx/compose/foundation/text/selection/a0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic j(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/text/selection/l;->r(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/l;->z(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final l(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 19
    .param p0    # Landroidx/compose/foundation/text/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x23ec
        key = -0x40fab302
        startOffset = 0x21f3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/a0;",
            "Landroidx/compose/ui/e;",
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
    move-object/from16 v5, p2

    .line 7
    move/from16 v9, p4

    .line 9
    const v2, -0x40fab302

    .line 12
    move-object/from16 v3, p3

    .line 14
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v6

    .line 18
    and-int/lit8 v3, v9, 0x6

    .line 20
    const/4 v4, 0x4

    .line 21
    if-nez v3, :cond_2

    .line 23
    and-int/lit8 v3, v9, 0x8

    .line 25
    if-nez v3, :cond_0

    .line 27
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 30
    move-result v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    :goto_0
    if-eqz v3, :cond_1

    .line 38
    move v3, v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v3, 0x2

    .line 41
    :goto_1
    or-int/2addr v3, v9

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move v3, v9

    .line 44
    :goto_2
    and-int/lit8 v7, v9, 0x30

    .line 46
    const/16 v8, 0x20

    .line 48
    if-nez v7, :cond_4

    .line 50
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_3

    .line 56
    move v7, v8

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const/16 v7, 0x10

    .line 60
    :goto_3
    or-int/2addr v3, v7

    .line 61
    :cond_4
    and-int/lit16 v7, v9, 0x180

    .line 63
    if-nez v7, :cond_6

    .line 65
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_5

    .line 71
    const/16 v7, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_5
    const/16 v7, 0x80

    .line 76
    :goto_4
    or-int/2addr v3, v7

    .line 77
    :cond_6
    and-int/lit16 v7, v3, 0x93

    .line 79
    const/4 v10, 0x1

    .line 80
    const/16 v11, 0x92

    .line 82
    const/4 v12, 0x0

    .line 83
    if-eq v7, v11, :cond_7

    .line 85
    move v7, v10

    .line 86
    goto :goto_5

    .line 87
    :cond_7
    move v7, v12

    .line 88
    :goto_5
    and-int/lit8 v11, v3, 0x1

    .line 90
    invoke-interface {v6, v7, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_e

    .line 96
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_8

    .line 102
    const/4 v7, -0x1

    .line 103
    const-string v11, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)"

    .line 105
    invoke-static {v2, v3, v7, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 108
    :cond_8
    and-int/lit8 v2, v3, 0x70

    .line 110
    if-ne v2, v8, :cond_9

    .line 112
    move v2, v10

    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move v2, v12

    .line 115
    :goto_6
    and-int/lit8 v7, v3, 0xe

    .line 117
    if-eq v7, v4, :cond_b

    .line 119
    and-int/lit8 v4, v3, 0x8

    .line 121
    if-eqz v4, :cond_a

    .line 123
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 126
    move-result v4

    .line 127
    if-eqz v4, :cond_a

    .line 129
    goto :goto_7

    .line 130
    :cond_a
    move v10, v12

    .line 131
    :cond_b
    :goto_7
    or-int/2addr v2, v10

    .line 132
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 135
    move-result-object v4

    .line 136
    if-nez v2, :cond_c

    .line 138
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 140
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 143
    move-result-object v2

    .line 144
    if-ne v4, v2, :cond_d

    .line 146
    :cond_c
    new-instance v4, Landroidx/compose/foundation/text/selection/u;

    .line 148
    invoke-direct {v4, v1, v0}, Landroidx/compose/foundation/text/selection/u;-><init>(Landroidx/compose/ui/e;Landroidx/compose/foundation/text/selection/a0;)V

    .line 151
    invoke-interface {v6, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 154
    :cond_d
    move-object v2, v4

    .line 155
    check-cast v2, Landroidx/compose/foundation/text/selection/u;

    .line 157
    new-instance v4, Landroidx/compose/ui/window/w;

    .line 159
    const/4 v15, 0x1

    .line 160
    const/16 v16, 0x0

    .line 162
    const/4 v11, 0x0

    .line 163
    const/4 v12, 0x0

    .line 164
    const/4 v13, 0x0

    .line 165
    const/4 v14, 0x0

    .line 166
    const/16 v17, 0xf

    .line 168
    const/16 v18, 0x0

    .line 170
    move-object v10, v4

    .line 171
    invoke-direct/range {v10 .. v18}, Landroidx/compose/ui/window/w;-><init>(ZZZLandroidx/compose/ui/window/x;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 174
    shl-int/lit8 v3, v3, 0x3

    .line 176
    and-int/lit16 v3, v3, 0x1c00

    .line 178
    or-int/lit16 v7, v3, 0x180

    .line 180
    const/4 v8, 0x2

    .line 181
    const/4 v3, 0x0

    .line 182
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 185
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 188
    move-result v2

    .line 189
    if-eqz v2, :cond_f

    .line 191
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 194
    goto :goto_8

    .line 195
    :cond_e
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 198
    :cond_f
    :goto_8
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 201
    move-result-object v2

    .line 202
    if-eqz v2, :cond_10

    .line 204
    new-instance v3, Landroidx/compose/foundation/text/selection/a;

    .line 206
    invoke-direct {v3, v0, v1, v5, v9}, Landroidx/compose/foundation/text/selection/a;-><init>(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;I)V

    .line 209
    check-cast v2, Landroidx/compose/runtime/m6;

    .line 211
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 214
    :cond_10
    return-void
.end method

.method private static final m(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/foundation/text/selection/l;->l(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final n(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
    .locals 19
    .param p0    # Landroidx/compose/foundation/text/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/style/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x13a2
        key = -0x1bcadee8
        startOffset = 0x9ca
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p0

    .line 3
    move/from16 v7, p1

    .line 5
    move-object/from16 v8, p7

    .line 7
    move/from16 v9, p9

    .line 9
    const v0, -0x1bcadee8

    .line 12
    move-object/from16 v1, p8

    .line 14
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v10

    .line 18
    and-int/lit8 v1, v9, 0x6

    .line 20
    const/4 v2, 0x4

    .line 21
    if-nez v1, :cond_2

    .line 23
    and-int/lit8 v1, v9, 0x8

    .line 25
    if-nez v1, :cond_0

    .line 27
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 35
    move-result v1

    .line 36
    :goto_0
    if-eqz v1, :cond_1

    .line 38
    move v1, v2

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v1, 0x2

    .line 41
    :goto_1
    or-int/2addr v1, v9

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move v1, v9

    .line 44
    :goto_2
    and-int/lit8 v3, v9, 0x30

    .line 46
    const/16 v4, 0x20

    .line 48
    if-nez v3, :cond_4

    .line 50
    invoke-interface {v10, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 56
    move v3, v4

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    const/16 v3, 0x10

    .line 60
    :goto_3
    or-int/2addr v1, v3

    .line 61
    :cond_4
    and-int/lit16 v3, v9, 0x180

    .line 63
    if-nez v3, :cond_6

    .line 65
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    .line 68
    move-result v3

    .line 69
    invoke-interface {v10, v3}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_5

    .line 75
    const/16 v3, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    const/16 v3, 0x80

    .line 80
    :goto_4
    or-int/2addr v1, v3

    .line 81
    :cond_6
    and-int/lit16 v3, v9, 0xc00

    .line 83
    move/from16 v11, p3

    .line 85
    if-nez v3, :cond_8

    .line 87
    invoke-interface {v10, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_7

    .line 93
    const/16 v3, 0x800

    .line 95
    goto :goto_5

    .line 96
    :cond_7
    const/16 v3, 0x400

    .line 98
    :goto_5
    or-int/2addr v1, v3

    .line 99
    :cond_8
    and-int/lit16 v3, v9, 0x6000

    .line 101
    if-nez v3, :cond_a

    .line 103
    and-int/lit8 v3, p10, 0x10

    .line 105
    move-wide/from16 v12, p4

    .line 107
    if-nez v3, :cond_9

    .line 109
    invoke-interface {v10, v12, v13}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_9

    .line 115
    const/16 v3, 0x4000

    .line 117
    goto :goto_6

    .line 118
    :cond_9
    const/16 v3, 0x2000

    .line 120
    :goto_6
    or-int/2addr v1, v3

    .line 121
    goto :goto_7

    .line 122
    :cond_a
    move-wide/from16 v12, p4

    .line 124
    :goto_7
    const/high16 v3, 0x180000

    .line 126
    and-int/2addr v3, v9

    .line 127
    if-nez v3, :cond_c

    .line 129
    invoke-interface {v10, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 132
    move-result v3

    .line 133
    if-eqz v3, :cond_b

    .line 135
    const/high16 v3, 0x100000

    .line 137
    goto :goto_8

    .line 138
    :cond_b
    const/high16 v3, 0x80000

    .line 140
    :goto_8
    or-int/2addr v1, v3

    .line 141
    :cond_c
    const v3, 0x82493

    .line 144
    and-int/2addr v3, v1

    .line 145
    const/4 v14, 0x1

    .line 146
    const v5, 0x82492

    .line 149
    const/4 v15, 0x0

    .line 150
    if-eq v3, v5, :cond_d

    .line 152
    move v3, v14

    .line 153
    goto :goto_9

    .line 154
    :cond_d
    move v3, v15

    .line 155
    :goto_9
    and-int/lit8 v5, v1, 0x1

    .line 157
    invoke-interface {v10, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_19

    .line 163
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u0()V

    .line 166
    and-int/lit8 v3, v9, 0x1

    .line 168
    const v5, -0xe001

    .line 171
    if-eqz v3, :cond_f

    .line 173
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->H()Z

    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_e

    .line 179
    goto :goto_b

    .line 180
    :cond_e
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 183
    and-int/lit8 v3, p10, 0x10

    .line 185
    if-eqz v3, :cond_10

    .line 187
    :goto_a
    and-int/2addr v1, v5

    .line 188
    goto :goto_c

    .line 189
    :cond_f
    :goto_b
    and-int/lit8 v3, p10, 0x10

    .line 191
    if-eqz v3, :cond_10

    .line 193
    sget-object v3, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 195
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 201
    move-result-wide v12

    .line 202
    goto :goto_a

    .line 203
    :cond_10
    :goto_c
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->i0()V

    .line 206
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 209
    move-result v3

    .line 210
    if-eqz v3, :cond_11

    .line 212
    const/4 v3, -0x1

    .line 213
    const-string v5, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:65)"

    .line 215
    invoke-static {v0, v1, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 218
    :cond_11
    invoke-static/range {p1 .. p3}, Landroidx/compose/foundation/text/selection/d2;->f(ZLandroidx/compose/ui/text/style/k;Z)Z

    .line 221
    move-result v0

    .line 222
    sget-object v3, Landroidx/compose/ui/a;->a:Landroidx/compose/ui/a;

    .line 224
    if-eqz v0, :cond_12

    .line 226
    invoke-virtual {v3}, Landroidx/compose/ui/a;->o()Landroidx/compose/ui/e;

    .line 229
    move-result-object v3

    .line 230
    goto :goto_d

    .line 231
    :cond_12
    invoke-virtual {v3}, Landroidx/compose/ui/a;->m()Landroidx/compose/ui/e;

    .line 234
    move-result-object v3

    .line 235
    :goto_d
    and-int/lit8 v5, v1, 0xe

    .line 237
    if-eq v5, v2, :cond_14

    .line 239
    and-int/lit8 v2, v1, 0x8

    .line 241
    if-eqz v2, :cond_13

    .line 243
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 246
    move-result v2

    .line 247
    if-eqz v2, :cond_13

    .line 249
    goto :goto_e

    .line 250
    :cond_13
    move v2, v15

    .line 251
    goto :goto_f

    .line 252
    :cond_14
    :goto_e
    move v2, v14

    .line 253
    :goto_f
    and-int/lit8 v1, v1, 0x70

    .line 255
    if-ne v1, v4, :cond_15

    .line 257
    move v1, v14

    .line 258
    goto :goto_10

    .line 259
    :cond_15
    move v1, v15

    .line 260
    :goto_10
    or-int/2addr v1, v2

    .line 261
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 264
    move-result v2

    .line 265
    or-int/2addr v1, v2

    .line 266
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 269
    move-result-object v2

    .line 270
    if-nez v1, :cond_16

    .line 272
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 274
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 277
    move-result-object v1

    .line 278
    if-ne v2, v1, :cond_17

    .line 280
    :cond_16
    new-instance v2, Landroidx/compose/foundation/text/selection/c;

    .line 282
    invoke-direct {v2, v6, v7, v0}, Landroidx/compose/foundation/text/selection/c;-><init>(Landroidx/compose/foundation/text/selection/a0;ZZ)V

    .line 285
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 288
    :cond_17
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 290
    const/4 v1, 0x0

    .line 291
    invoke-static {v8, v15, v2, v14, v1}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 294
    move-result-object v1

    .line 295
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 298
    move-result-object v2

    .line 299
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 302
    move-result-object v2

    .line 303
    check-cast v2, Landroidx/compose/ui/platform/l5;

    .line 305
    move v4, v0

    .line 306
    new-instance v0, Landroidx/compose/foundation/text/selection/d;

    .line 308
    move/from16 v16, v5

    .line 310
    move-object v5, v1

    .line 311
    move-object v1, v2

    .line 312
    move-wide/from16 v17, v12

    .line 314
    move-object v12, v3

    .line 315
    move/from16 v13, v16

    .line 317
    move-wide/from16 v2, v17

    .line 319
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/d;-><init>(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;)V

    .line 322
    const/16 v1, 0x36

    .line 324
    const v4, 0x515e2041

    .line 327
    invoke-static {v4, v14, v0, v10, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 330
    move-result-object v0

    .line 331
    or-int/lit16 v1, v13, 0x180

    .line 333
    invoke-static {v6, v12, v0, v10, v1}, Landroidx/compose/foundation/text/selection/l;->l(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 336
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 339
    move-result v0

    .line 340
    if-eqz v0, :cond_18

    .line 342
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 345
    :cond_18
    move-wide v12, v2

    .line 346
    goto :goto_11

    .line 347
    :cond_19
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 350
    :goto_11
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 353
    move-result-object v14

    .line 354
    if-eqz v14, :cond_1a

    .line 356
    new-instance v0, Landroidx/compose/foundation/text/selection/e;

    .line 358
    move-object/from16 v3, p2

    .line 360
    move/from16 v10, p10

    .line 362
    move-object v1, v6

    .line 363
    move v2, v7

    .line 364
    move v4, v11

    .line 365
    move-wide v5, v12

    .line 366
    move/from16 v7, p6

    .line 368
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/text/selection/e;-><init>(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;II)V

    .line 371
    check-cast v14, Landroidx/compose/runtime/m6;

    .line 373
    invoke-virtual {v14, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 376
    :cond_1a
    return-void
.end method

.method public static final o(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V
    .locals 5
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x148a
        key = 0x7ddd909a
        startOffset = 0x13d0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;Z",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x7ddd909a

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 58
    const/16 v3, 0x92

    .line 60
    const/4 v4, 0x0

    .line 61
    if-eq v2, v3, :cond_6

    .line 63
    const/4 v2, 0x1

    .line 64
    goto :goto_4

    .line 65
    :cond_6
    move v2, v4

    .line 66
    :goto_4
    and-int/lit8 v3, v1, 0x1

    .line 68
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_8

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_7

    .line 80
    const/4 v2, -0x1

    .line 81
    const-string v3, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)"

    .line 83
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 86
    :cond_7
    invoke-static {}, Landroidx/compose/foundation/text/selection/d2;->c()F

    .line 89
    move-result v0

    .line 90
    invoke-static {}, Landroidx/compose/foundation/text/selection/d2;->b()F

    .line 93
    move-result v1

    .line 94
    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/u9;->y(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 97
    move-result-object v0

    .line 98
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/l;->x(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/g0;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0, p3, v4}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_9

    .line 111
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 114
    goto :goto_5

    .line 115
    :cond_8
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 118
    :cond_9
    :goto_5
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 121
    move-result-object p3

    .line 122
    if-eqz p3, :cond_a

    .line 124
    new-instance v0, Landroidx/compose/foundation/text/selection/g;

    .line 126
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/foundation/text/selection/g;-><init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZI)V

    .line 129
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 131
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 134
    :cond_a
    return-void
.end method

.method private static final p(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/foundation/text/selection/l;->o(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final q(Landroidx/compose/foundation/text/selection/a0;ZZLandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/a0;->a()J

    .line 4
    move-result-wide v2

    .line 5
    invoke-static {}, Landroidx/compose/foundation/text/selection/d2;->d()Landroidx/compose/ui/semantics/j0;

    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Landroidx/compose/foundation/text/selection/c2;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    sget-object p1, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 15
    :goto_0
    move-object v1, p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object p1, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    if-eqz p2, :cond_1

    .line 22
    sget-object p1, Landroidx/compose/foundation/text/selection/b2;->Left:Landroidx/compose/foundation/text/selection/b2;

    .line 24
    :goto_2
    move-object v4, p1

    .line 25
    goto :goto_3

    .line 26
    :cond_1
    sget-object p1, Landroidx/compose/foundation/text/selection/b2;->Right:Landroidx/compose/foundation/text/selection/b2;

    .line 28
    goto :goto_2

    .line 29
    :goto_3
    const-wide p1, 0x7fffffff7fffffffL

    .line 34
    and-long/2addr p1, v2

    .line 35
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 40
    cmp-long p1, p1, v5

    .line 42
    if-eqz p1, :cond_2

    .line 44
    const/4 p1, 0x1

    .line 45
    :goto_4
    move v5, p1

    .line 46
    goto :goto_5

    .line 47
    :cond_2
    const/4 p1, 0x0

    .line 48
    goto :goto_4

    .line 49
    :goto_5
    const/4 v6, 0x0

    .line 50
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/c2;-><init>(Landroidx/compose/foundation/text/m4;JLandroidx/compose/foundation/text/selection/b2;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 53
    invoke-interface {p3, p0, v0}, Landroidx/compose/ui/semantics/k0;->b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V

    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object p0
.end method

.method private static final r(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x13a0
        key = 0x515e2041
        startOffset = 0xe5e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    move/from16 v1, p7

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v2, v3, :cond_0

    .line 11
    move v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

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
    const-string v2, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)"

    .line 30
    const v3, 0x515e2041

    .line 33
    const/4 v5, -0x1

    .line 34
    invoke-static {v3, v1, v5, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->G()Landroidx/compose/runtime/g6;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, p0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 44
    move-result-object p0

    .line 45
    new-instance v5, Landroidx/compose/foundation/text/selection/f;

    .line 47
    move-wide v6, p1

    .line 48
    move v8, p3

    .line 49
    move-object v9, p4

    .line 50
    move-object/from16 v10, p5

    .line 52
    invoke-direct/range {v5 .. v10}, Landroidx/compose/foundation/text/selection/f;-><init>(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;)V

    .line 55
    const/16 p1, 0x36

    .line 57
    const p2, 0x4b1ac501    # 1.0142977E7f

    .line 60
    invoke-static {p2, v4, v5, v0, p1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 63
    move-result-object p1

    .line 64
    sget p2, Landroidx/compose/runtime/h6;->i:I

    .line 66
    or-int/lit8 p2, p2, 0x30

    .line 68
    invoke-static {p0, p1, v0, p2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_3

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 84
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    return-object p0
.end method

.method private static final s(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x139a
        key = 0x4b1ac501
        startOffset = 0xeb4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    move-object/from16 v1, p4

    .line 5
    move-object/from16 v2, p5

    .line 7
    move/from16 v3, p6

    .line 9
    and-int/lit8 v4, v3, 0x3

    .line 11
    const/4 v5, 0x2

    .line 12
    const/4 v6, 0x0

    .line 13
    if-eq v4, v5, :cond_0

    .line 15
    const/4 v4, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v4, v6

    .line 18
    :goto_0
    and-int/lit8 v5, v3, 0x1

    .line 20
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_a

    .line 26
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 32
    const-string v4, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)"

    .line 34
    const v5, 0x4b1ac501    # 1.0142977E7f

    .line 37
    const/4 v7, -0x1

    .line 38
    invoke-static {v5, v3, v7, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 41
    :cond_1
    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 46
    cmp-long v3, p0, v3

    .line 48
    if-eqz v3, :cond_7

    .line 50
    const v3, 0x34c4c6

    .line 53
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 56
    if-eqz v0, :cond_2

    .line 58
    sget-object v3, Landroidx/compose/foundation/layout/t$a;->a:Landroidx/compose/foundation/layout/t$a;

    .line 60
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t$a;->j()Landroidx/compose/foundation/layout/t$e;

    .line 63
    move-result-object v3

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    sget-object v3, Landroidx/compose/foundation/layout/t$a;->a:Landroidx/compose/foundation/layout/t$a;

    .line 67
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t$a;->h()Landroidx/compose/foundation/layout/t$e;

    .line 70
    move-result-object v3

    .line 71
    :goto_1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/m;->p(J)F

    .line 74
    move-result v8

    .line 75
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/m;->m(J)F

    .line 78
    move-result v9

    .line 79
    const/4 v10, 0x0

    .line 80
    const/4 v11, 0x0

    .line 81
    const/16 v12, 0xc

    .line 83
    const/4 v13, 0x0

    .line 84
    move-object/from16 v7, p3

    .line 86
    invoke-static/range {v7 .. v13}, Landroidx/compose/foundation/layout/u9;->s(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 89
    move-result-object p0

    .line 90
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 92
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 95
    move-result-object p1

    .line 96
    invoke-static {v3, p1, v2, v6}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 99
    move-result-object p1

    .line 100
    invoke-static {v2, v6}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 103
    move-result-wide v3

    .line 104
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 107
    move-result v3

    .line 108
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 111
    move-result-object v4

    .line 112
    invoke-static {v2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 115
    move-result-object p0

    .line 116
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 118
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 121
    move-result-object v6

    .line 122
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 125
    move-result-object v7

    .line 126
    if-eqz v7, :cond_6

    .line 128
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 131
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_3

    .line 137
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 140
    goto :goto_2

    .line 141
    :cond_3
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 144
    :goto_2
    invoke-static {v5, v2, p1, v2, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 147
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    move-result-object p1

    .line 151
    invoke-static {v5, v2, p1, v2}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 154
    move-result-object p1

    .line 155
    invoke-static {v2, p0, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 158
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 160
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 163
    move-result p1

    .line 164
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 167
    move-result-object v3

    .line 168
    if-nez p1, :cond_4

    .line 170
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 172
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 175
    move-result-object p1

    .line 176
    if-ne v3, p1, :cond_5

    .line 178
    :cond_4
    new-instance v3, Landroidx/compose/foundation/text/selection/k;

    .line 180
    invoke-direct {v3, v1}, Landroidx/compose/foundation/text/selection/k;-><init>(Landroidx/compose/foundation/text/selection/a0;)V

    .line 183
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 186
    :cond_5
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 188
    const/4 p1, 0x6

    .line 189
    invoke-static {p0, v3, v0, v2, p1}, Landroidx/compose/foundation/text/selection/l;->o(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V

    .line 192
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 195
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 198
    goto :goto_3

    .line 199
    :cond_6
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 202
    const/4 p0, 0x0

    .line 203
    throw p0

    .line 204
    :cond_7
    const p0, 0x42f938

    .line 207
    invoke-interface {v2, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 210
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 213
    move-result p0

    .line 214
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 217
    move-result-object p1

    .line 218
    if-nez p0, :cond_8

    .line 220
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 222
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 225
    move-result-object p0

    .line 226
    if-ne p1, p0, :cond_9

    .line 228
    :cond_8
    new-instance p1, Landroidx/compose/foundation/text/selection/b;

    .line 230
    invoke-direct {p1, v1}, Landroidx/compose/foundation/text/selection/b;-><init>(Landroidx/compose/foundation/text/selection/a0;)V

    .line 233
    invoke-interface {v2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 236
    :cond_9
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 238
    move-object/from16 v7, p3

    .line 240
    invoke-static {v7, p1, v0, v2, v6}, Landroidx/compose/foundation/text/selection/l;->o(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V

    .line 243
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 246
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 249
    move-result p0

    .line 250
    if-eqz p0, :cond_b

    .line 252
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 255
    goto :goto_4

    .line 256
    :cond_a
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 259
    :cond_b
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    return-object p0
.end method

.method private static final t(Landroidx/compose/foundation/text/selection/a0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/a0;->a()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long p0, v0, v2

    .line 18
    if-eqz p0, :cond_0

    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private static final u(Landroidx/compose/foundation/text/selection/a0;)Z
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/text/selection/a0;->a()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    cmp-long p0, v0, v2

    .line 18
    if-eqz p0, :cond_0

    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private static final v(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-wide/from16 v5, p4

    .line 13
    move/from16 v7, p6

    .line 15
    move-object/from16 v8, p7

    .line 17
    move/from16 v11, p9

    .line 19
    move-object/from16 v9, p10

    .line 21
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/text/selection/l;->n(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method public static final w(Landroidx/compose/ui/draw/k;F)Landroidx/compose/ui/graphics/l3;
    .locals 34
    .param p0    # Landroidx/compose/ui/draw/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v3, p1

    .line 3
    float-to-double v0, v3

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 7
    move-result-wide v0

    .line 8
    double-to-float v0, v0

    .line 9
    float-to-int v0, v0

    .line 10
    mul-int/lit8 v4, v0, 0x2

    .line 12
    sget-object v0, Landroidx/compose/foundation/text/selection/t;->a:Landroidx/compose/foundation/text/selection/t;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/t;->c()Landroidx/compose/ui/graphics/l3;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/t;->a()Landroidx/compose/ui/graphics/z1;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/t;->b()Landroidx/compose/ui/graphics/drawscope/a;

    .line 25
    move-result-object v11

    .line 26
    if-eqz v1, :cond_1

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-interface {v1}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 33
    move-result v5

    .line 34
    if-gt v4, v5, :cond_1

    .line 36
    invoke-interface {v1}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 39
    move-result v5

    .line 40
    if-le v4, v5, :cond_0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    move-object v12, v1

    .line 44
    move-object v13, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_1
    sget-object v1, Landroidx/compose/ui/graphics/m3;->b:Landroidx/compose/ui/graphics/m3$a;

    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/graphics/m3;->a()I

    .line 54
    move-result v6

    .line 55
    const/16 v9, 0x18

    .line 57
    const/4 v10, 0x0

    .line 58
    const/4 v7, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    move v5, v4

    .line 61
    invoke-static/range {v4 .. v10}, Landroidx/compose/ui/graphics/n3;->b(IIIZLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)Landroidx/compose/ui/graphics/l3;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/t;->f(Landroidx/compose/ui/graphics/l3;)V

    .line 68
    invoke-static {v1}, Landroidx/compose/ui/graphics/h0;->a(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v0, v2}, Landroidx/compose/foundation/text/selection/t;->d(Landroidx/compose/ui/graphics/z1;)V

    .line 75
    goto :goto_0

    .line 76
    :goto_2
    if-nez v11, :cond_2

    .line 78
    new-instance v11, Landroidx/compose/ui/graphics/drawscope/a;

    .line 80
    invoke-direct {v11}, Landroidx/compose/ui/graphics/drawscope/a;-><init>()V

    .line 83
    invoke-virtual {v0, v11}, Landroidx/compose/foundation/text/selection/t;->e(Landroidx/compose/ui/graphics/drawscope/a;)V

    .line 86
    :cond_2
    move-object v14, v11

    .line 87
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/draw/k;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 90
    move-result-object v0

    .line 91
    invoke-interface {v12}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 94
    move-result v1

    .line 95
    int-to-float v1, v1

    .line 96
    invoke-interface {v12}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 99
    move-result v2

    .line 100
    int-to-float v2, v2

    .line 101
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 104
    move-result v1

    .line 105
    int-to-long v4, v1

    .line 106
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 109
    move-result v1

    .line 110
    int-to-long v1, v1

    .line 111
    const/16 v6, 0x20

    .line 113
    shl-long/2addr v4, v6

    .line 114
    const-wide v7, 0xffffffffL

    .line 119
    and-long/2addr v1, v7

    .line 120
    or-long/2addr v1, v4

    .line 121
    invoke-virtual {v14}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/drawscope/a$a;->a()Landroidx/compose/ui/unit/e;

    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/drawscope/a$a;->b()Landroidx/compose/ui/unit/x;

    .line 132
    move-result-object v9

    .line 133
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/drawscope/a$a;->c()Landroidx/compose/ui/graphics/z1;

    .line 136
    move-result-object v10

    .line 137
    move v11, v6

    .line 138
    move-wide/from16 v27, v7

    .line 140
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/drawscope/a$a;->d()J

    .line 143
    move-result-wide v6

    .line 144
    invoke-virtual {v14}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 147
    move-result-object v4

    .line 148
    move-object/from16 v8, p0

    .line 150
    invoke-virtual {v4, v8}, Landroidx/compose/ui/graphics/drawscope/a$a;->l(Landroidx/compose/ui/unit/e;)V

    .line 153
    invoke-virtual {v4, v0}, Landroidx/compose/ui/graphics/drawscope/a$a;->m(Landroidx/compose/ui/unit/x;)V

    .line 156
    invoke-virtual {v4, v13}, Landroidx/compose/ui/graphics/drawscope/a$a;->k(Landroidx/compose/ui/graphics/z1;)V

    .line 159
    invoke-virtual {v4, v1, v2}, Landroidx/compose/ui/graphics/drawscope/a$a;->n(J)V

    .line 162
    invoke-interface {v13}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 165
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 167
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->a()J

    .line 173
    move-result-wide v15

    .line 174
    invoke-interface {v14}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 177
    move-result-wide v19

    .line 178
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 180
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->a()I

    .line 186
    move-result v24

    .line 187
    const/16 v25, 0x3a

    .line 189
    const/16 v26, 0x0

    .line 191
    const-wide/16 v17, 0x0

    .line 193
    const/16 v21, 0x0

    .line 195
    const/16 v22, 0x0

    .line 197
    const/16 v23, 0x0

    .line 199
    invoke-static/range {v14 .. v26}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 202
    const-wide v0, 0xff000000L

    .line 207
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 210
    move-result-wide v15

    .line 211
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 213
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    invoke-static {}, Lo0/g;->c()J

    .line 219
    move-result-wide v17

    .line 220
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 223
    move-result v2

    .line 224
    move-wide/from16 v29, v0

    .line 226
    int-to-long v0, v2

    .line 227
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 230
    move-result v2

    .line 231
    move v4, v11

    .line 232
    move-object/from16 v31, v12

    .line 234
    int-to-long v11, v2

    .line 235
    shl-long/2addr v0, v4

    .line 236
    and-long v11, v11, v27

    .line 238
    or-long v19, v0, v11

    .line 240
    const/16 v25, 0x78

    .line 242
    const/16 v26, 0x0

    .line 244
    const/16 v21, 0x0

    .line 246
    const/16 v22, 0x0

    .line 248
    const/16 v23, 0x0

    .line 250
    const/16 v24, 0x0

    .line 252
    invoke-static/range {v14 .. v26}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 255
    invoke-static/range {v29 .. v30}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 258
    move-result-wide v1

    .line 259
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 262
    move-result v0

    .line 263
    int-to-long v11, v0

    .line 264
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 267
    move-result v0

    .line 268
    move/from16 p0, v4

    .line 270
    move-object v8, v5

    .line 271
    int-to-long v4, v0

    .line 272
    shl-long v11, v11, p0

    .line 274
    and-long v4, v4, v27

    .line 276
    or-long/2addr v4, v11

    .line 277
    move-object v0, v10

    .line 278
    const/16 v10, 0x78

    .line 280
    const/4 v11, 0x0

    .line 281
    move-wide v15, v6

    .line 282
    const/4 v6, 0x0

    .line 283
    const/4 v7, 0x0

    .line 284
    move-object v12, v8

    .line 285
    const/4 v8, 0x0

    .line 286
    move-object/from16 v17, v9

    .line 288
    const/4 v9, 0x0

    .line 289
    move-wide/from16 v32, v15

    .line 291
    move-object v15, v0

    .line 292
    move-object v0, v14

    .line 293
    move-object/from16 v14, v17

    .line 295
    invoke-static/range {v0 .. v11}, Landroidx/compose/ui/graphics/drawscope/f;->X5(Landroidx/compose/ui/graphics/drawscope/f;JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 298
    invoke-interface {v13}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 301
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/a;->S()Landroidx/compose/ui/graphics/drawscope/a$a;

    .line 304
    move-result-object v0

    .line 305
    invoke-virtual {v0, v12}, Landroidx/compose/ui/graphics/drawscope/a$a;->l(Landroidx/compose/ui/unit/e;)V

    .line 308
    invoke-virtual {v0, v14}, Landroidx/compose/ui/graphics/drawscope/a$a;->m(Landroidx/compose/ui/unit/x;)V

    .line 311
    invoke-virtual {v0, v15}, Landroidx/compose/ui/graphics/drawscope/a$a;->k(Landroidx/compose/ui/graphics/z1;)V

    .line 314
    move-wide/from16 v1, v32

    .line 316
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/a$a;->n(J)V

    .line 319
    return-object v31
.end method

.method public static final x(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;Z)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/h;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/text/selection/h;-><init>(Lkotlin/jvm/functions/Function0;Z)V

    .line 6
    const/4 p1, 0x1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-static {p0, p2, v0, p1, p2}, Landroidx/compose/ui/n;->k(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method private static final y(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x180c
        key = -0xbba9706
        startOffset = 0x14fc
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, -0xbba9706

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)"

    .line 16
    invoke-static {v0, p4, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/selection/x5;->c()Landroidx/compose/runtime/g6;

    .line 22
    move-result-object p4

    .line 23
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 26
    move-result-object p4

    .line 27
    check-cast p4, Landroidx/compose/foundation/text/selection/v5;

    .line 29
    invoke-virtual {p4}, Landroidx/compose/foundation/text/selection/v5;->b()J

    .line 32
    move-result-wide v0

    .line 33
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 36
    move-result p4

    .line 37
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 40
    move-result v2

    .line 41
    or-int/2addr p4, v2

    .line 42
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 45
    move-result v2

    .line 46
    or-int/2addr p4, v2

    .line 47
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    if-nez p4, :cond_1

    .line 53
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 55
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 58
    move-result-object p4

    .line 59
    if-ne v2, p4, :cond_2

    .line 61
    :cond_1
    new-instance v2, Landroidx/compose/foundation/text/selection/i;

    .line 63
    invoke-direct {v2, v0, v1, p0, p1}, Landroidx/compose/foundation/text/selection/i;-><init>(JLkotlin/jvm/functions/Function0;Z)V

    .line 66
    invoke-interface {p3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 69
    :cond_2
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 71
    invoke-static {p2, v2}, Landroidx/compose/ui/draw/q;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 74
    move-result-object p0

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_3

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 84
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 87
    return-object p0
.end method

.method private static final z(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/ui/draw/k;->e()J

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
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    div-float/2addr v0, v1

    .line 16
    invoke-static {p4, v0}, Landroidx/compose/foundation/text/selection/l;->w(Landroidx/compose/ui/draw/k;F)Landroidx/compose/ui/graphics/l3;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Landroidx/compose/ui/graphics/i2;->b:Landroidx/compose/ui/graphics/i2$a;

    .line 22
    const/4 v5, 0x2

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    move-wide v2, p0

    .line 26
    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/graphics/i2$a;->d(Landroidx/compose/ui/graphics/i2$a;JIILjava/lang/Object;)Landroidx/compose/ui/graphics/i2;

    .line 29
    move-result-object p0

    .line 30
    new-instance p1, Landroidx/compose/foundation/text/selection/j;

    .line 32
    invoke-direct {p1, p2, p3, v0, p0}, Landroidx/compose/foundation/text/selection/j;-><init>(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;)V

    .line 35
    invoke-virtual {p4, p1}, Landroidx/compose/ui/draw/k;->O(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/r;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method
