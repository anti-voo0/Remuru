.class public final Landroidx/compose/foundation/lazy/h0;
.super Ljava/lang/Object;
.source "LazyList.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n1047#3,3:431\n1050#3,3:435\n1047#3,6:440\n613#4:434\n75#5:438\n75#5:439\n27#6,5:446\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n90#1:424\n90#1:425,6\n90#1:431,3\n90#1:435,3\n188#1:440,6\n90#1:434\n91#1:438\n92#1:439\n404#1:446,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u00a4\u0001\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018\u00a2\u0006\u0002\u0008\u001bH\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u0087\u0001\u0010)\u001a\u00020(2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0008\u0010\'\u001a\u0004\u0018\u00010&H\u0003\u00a2\u0006\u0004\u0008)\u0010*\u001a)\u00101\u001a\u00020\u001a*\u00020+2\u000c\u0010.\u001a\u0008\u0012\u0004\u0012\u00020-0,2\u0006\u00100\u001a\u00020/H\u0002\u00a2\u0006\u0004\u00081\u00102\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/lazy/o1;",
        "state",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "",
        "reverseLayout",
        "isVertical",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "userScrollEnabled",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "",
        "beyondBoundsItemCount",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/lazy/b1;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "b",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V",
        "Lkotlin/Function0;",
        "Landroidx/compose/foundation/lazy/y;",
        "itemProviderLambda",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "Landroidx/compose/foundation/lazy/layout/n3;",
        "stickyItemsPlacement",
        "Landroidx/compose/foundation/lazy/layout/f1;",
        "f",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZILandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;",
        "Landroidx/compose/foundation/lazy/layout/i;",
        "",
        "Landroidx/compose/foundation/lazy/q0;",
        "visibleItemsList",
        "Landroidx/compose/foundation/lazy/s0;",
        "measuredItemProvider",
        "e",
        "(Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;Landroidx/compose/foundation/lazy/s0;)V",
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
        "SMAP\nLazyList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n1047#3,3:431\n1050#3,3:435\n1047#3,6:440\n613#4:434\n75#5:438\n75#5:439\n27#6,5:446\n*S KotlinDebug\n*F\n+ 1 LazyList.kt\nandroidx/compose/foundation/lazy/LazyListKt\n*L\n90#1:424\n90#1:425,6\n90#1:431,3\n90#1:435,3\n188#1:440,6\n90#1:434\n91#1:438\n92#1:439\n404#1:446,5\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p18}, Landroidx/compose/foundation/lazy/h0;->c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V
    .locals 27
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/lazy/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1a67
        key = 0x37213af3
        startOffset = 0xa53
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
            "Landroidx/compose/foundation/lazy/o1;",
            "Landroidx/compose/foundation/layout/g8;",
            "ZZ",
            "Landroidx/compose/foundation/gestures/y2;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "I",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/lazy/b1;",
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
    move-object/from16 v3, p1

    .line 5
    move/from16 v7, p3

    .line 7
    move/from16 v5, p4

    .line 9
    move/from16 v0, p6

    .line 11
    move-object/from16 v2, p13

    .line 13
    move/from16 v4, p15

    .line 15
    move/from16 v6, p16

    .line 17
    move/from16 v8, p17

    .line 19
    const v9, 0x37213af3

    .line 22
    move-object/from16 v10, p14

    .line 24
    invoke-interface {v10, v9}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 27
    move-result-object v15

    .line 28
    and-int/lit8 v10, v4, 0x6

    .line 30
    if-nez v10, :cond_1

    .line 32
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v10

    .line 36
    if-eqz v10, :cond_0

    .line 38
    const/4 v10, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v10, 0x2

    .line 41
    :goto_0
    or-int/2addr v10, v4

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v10, v4

    .line 44
    :goto_1
    and-int/lit8 v13, v4, 0x30

    .line 46
    const/16 v16, 0x20

    .line 48
    if-nez v13, :cond_3

    .line 50
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 53
    move-result v13

    .line 54
    if-eqz v13, :cond_2

    .line 56
    move/from16 v13, v16

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v13, 0x10

    .line 61
    :goto_2
    or-int/2addr v10, v13

    .line 62
    :cond_3
    and-int/lit16 v13, v4, 0x180

    .line 64
    const/16 v17, 0x100

    .line 66
    const/16 v18, 0x80

    .line 68
    if-nez v13, :cond_5

    .line 70
    move-object/from16 v13, p2

    .line 72
    invoke-interface {v15, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 75
    move-result v19

    .line 76
    if-eqz v19, :cond_4

    .line 78
    move/from16 v19, v17

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    move/from16 v19, v18

    .line 83
    :goto_3
    or-int v10, v10, v19

    .line 85
    goto :goto_4

    .line 86
    :cond_5
    move-object/from16 v13, p2

    .line 88
    :goto_4
    and-int/lit16 v11, v4, 0xc00

    .line 90
    const/16 v19, 0x800

    .line 92
    const/16 v20, 0x400

    .line 94
    if-nez v11, :cond_7

    .line 96
    invoke-interface {v15, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 99
    move-result v11

    .line 100
    if-eqz v11, :cond_6

    .line 102
    move/from16 v11, v19

    .line 104
    goto :goto_5

    .line 105
    :cond_6
    move/from16 v11, v20

    .line 107
    :goto_5
    or-int/2addr v10, v11

    .line 108
    :cond_7
    and-int/lit16 v11, v4, 0x6000

    .line 110
    if-nez v11, :cond_9

    .line 112
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 115
    move-result v11

    .line 116
    if-eqz v11, :cond_8

    .line 118
    const/16 v11, 0x4000

    .line 120
    goto :goto_6

    .line 121
    :cond_8
    const/16 v11, 0x2000

    .line 123
    :goto_6
    or-int/2addr v10, v11

    .line 124
    :cond_9
    const/high16 v11, 0x30000

    .line 126
    and-int/2addr v11, v4

    .line 127
    if-nez v11, :cond_b

    .line 129
    move-object/from16 v11, p5

    .line 131
    invoke-interface {v15, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 134
    move-result v21

    .line 135
    if-eqz v21, :cond_a

    .line 137
    const/high16 v21, 0x20000

    .line 139
    goto :goto_7

    .line 140
    :cond_a
    const/high16 v21, 0x10000

    .line 142
    :goto_7
    or-int v10, v10, v21

    .line 144
    goto :goto_8

    .line 145
    :cond_b
    move-object/from16 v11, p5

    .line 147
    :goto_8
    const/high16 v21, 0x180000

    .line 149
    and-int v21, v4, v21

    .line 151
    if-nez v21, :cond_d

    .line 153
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 156
    move-result v21

    .line 157
    if-eqz v21, :cond_c

    .line 159
    const/high16 v21, 0x100000

    .line 161
    goto :goto_9

    .line 162
    :cond_c
    const/high16 v21, 0x80000

    .line 164
    :goto_9
    or-int v10, v10, v21

    .line 166
    :cond_d
    const/high16 v21, 0xc00000

    .line 168
    and-int v21, v4, v21

    .line 170
    move-object/from16 v9, p7

    .line 172
    if-nez v21, :cond_f

    .line 174
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 177
    move-result v22

    .line 178
    if-eqz v22, :cond_e

    .line 180
    const/high16 v22, 0x800000

    .line 182
    goto :goto_a

    .line 183
    :cond_e
    const/high16 v22, 0x400000

    .line 185
    :goto_a
    or-int v10, v10, v22

    .line 187
    :cond_f
    const/high16 v22, 0x6000000

    .line 189
    and-int v22, v4, v22

    .line 191
    if-nez v22, :cond_12

    .line 193
    and-int/lit16 v12, v8, 0x100

    .line 195
    if-nez v12, :cond_10

    .line 197
    move/from16 v12, p8

    .line 199
    invoke-interface {v15, v12}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 202
    move-result v23

    .line 203
    if-eqz v23, :cond_11

    .line 205
    const/high16 v23, 0x4000000

    .line 207
    goto :goto_b

    .line 208
    :cond_10
    move/from16 v12, p8

    .line 210
    :cond_11
    const/high16 v23, 0x2000000

    .line 212
    :goto_b
    or-int v10, v10, v23

    .line 214
    goto :goto_c

    .line 215
    :cond_12
    move/from16 v12, p8

    .line 217
    :goto_c
    and-int/lit16 v14, v8, 0x200

    .line 219
    const/high16 v24, 0x30000000

    .line 221
    if-eqz v14, :cond_13

    .line 223
    or-int v10, v10, v24

    .line 225
    move-object/from16 v0, p9

    .line 227
    goto :goto_e

    .line 228
    :cond_13
    and-int v24, v4, v24

    .line 230
    move-object/from16 v0, p9

    .line 232
    if-nez v24, :cond_15

    .line 234
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 237
    move-result v24

    .line 238
    if-eqz v24, :cond_14

    .line 240
    const/high16 v24, 0x20000000

    .line 242
    goto :goto_d

    .line 243
    :cond_14
    const/high16 v24, 0x10000000

    .line 245
    :goto_d
    or-int v10, v10, v24

    .line 247
    :cond_15
    :goto_e
    and-int/lit16 v0, v8, 0x400

    .line 249
    if-eqz v0, :cond_16

    .line 251
    or-int/lit8 v22, v6, 0x6

    .line 253
    move/from16 v24, v0

    .line 255
    move-object/from16 v0, p10

    .line 257
    goto :goto_10

    .line 258
    :cond_16
    and-int/lit8 v24, v6, 0x6

    .line 260
    if-nez v24, :cond_18

    .line 262
    move/from16 v24, v0

    .line 264
    move-object/from16 v0, p10

    .line 266
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 269
    move-result v25

    .line 270
    if-eqz v25, :cond_17

    .line 272
    const/16 v22, 0x4

    .line 274
    goto :goto_f

    .line 275
    :cond_17
    const/16 v22, 0x2

    .line 277
    :goto_f
    or-int v22, v6, v22

    .line 279
    goto :goto_10

    .line 280
    :cond_18
    move/from16 v24, v0

    .line 282
    move-object/from16 v0, p10

    .line 284
    move/from16 v22, v6

    .line 286
    :goto_10
    and-int/lit16 v0, v8, 0x800

    .line 288
    if-eqz v0, :cond_19

    .line 290
    or-int/lit8 v22, v22, 0x30

    .line 292
    move/from16 v25, v0

    .line 294
    :goto_11
    move/from16 v0, v22

    .line 296
    goto :goto_13

    .line 297
    :cond_19
    and-int/lit8 v25, v6, 0x30

    .line 299
    if-nez v25, :cond_1b

    .line 301
    move/from16 v25, v0

    .line 303
    move-object/from16 v0, p11

    .line 305
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 308
    move-result v26

    .line 309
    if-eqz v26, :cond_1a

    .line 311
    goto :goto_12

    .line 312
    :cond_1a
    const/16 v16, 0x10

    .line 314
    :goto_12
    or-int v22, v22, v16

    .line 316
    goto :goto_11

    .line 317
    :cond_1b
    move/from16 v25, v0

    .line 319
    move-object/from16 v0, p11

    .line 321
    goto :goto_11

    .line 322
    :goto_13
    and-int/lit16 v4, v8, 0x1000

    .line 324
    if-eqz v4, :cond_1d

    .line 326
    or-int/lit16 v0, v0, 0x180

    .line 328
    move/from16 v16, v0

    .line 330
    :cond_1c
    move-object/from16 v0, p12

    .line 332
    goto :goto_15

    .line 333
    :cond_1d
    move/from16 v16, v0

    .line 335
    and-int/lit16 v0, v6, 0x180

    .line 337
    if-nez v0, :cond_1c

    .line 339
    move-object/from16 v0, p12

    .line 341
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 344
    move-result v22

    .line 345
    if-eqz v22, :cond_1e

    .line 347
    goto :goto_14

    .line 348
    :cond_1e
    move/from16 v17, v18

    .line 350
    :goto_14
    or-int v16, v16, v17

    .line 352
    :goto_15
    and-int/lit16 v0, v6, 0xc00

    .line 354
    if-nez v0, :cond_20

    .line 356
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 359
    move-result v0

    .line 360
    if-eqz v0, :cond_1f

    .line 362
    goto :goto_16

    .line 363
    :cond_1f
    move/from16 v19, v20

    .line 365
    :goto_16
    or-int v16, v16, v19

    .line 367
    :cond_20
    move/from16 v0, v16

    .line 369
    const v16, 0x12492493

    .line 372
    move/from16 v17, v4

    .line 374
    and-int v4, v10, v16

    .line 376
    const v6, 0x12492492

    .line 379
    const/4 v7, 0x0

    .line 380
    if-ne v4, v6, :cond_22

    .line 382
    and-int/lit16 v4, v0, 0x493

    .line 384
    const/16 v6, 0x492

    .line 386
    if-eq v4, v6, :cond_21

    .line 388
    goto :goto_17

    .line 389
    :cond_21
    move v4, v7

    .line 390
    goto :goto_18

    .line 391
    :cond_22
    :goto_17
    const/4 v4, 0x1

    .line 392
    :goto_18
    and-int/lit8 v6, v10, 0x1

    .line 394
    invoke-interface {v15, v4, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 397
    move-result v4

    .line 398
    if-eqz v4, :cond_31

    .line 400
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->u0()V

    .line 403
    and-int/lit8 v4, p15, 0x1

    .line 405
    const v6, -0xe000001

    .line 408
    const/16 v16, 0x0

    .line 410
    if-eqz v4, :cond_26

    .line 412
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->H()Z

    .line 415
    move-result v4

    .line 416
    if-eqz v4, :cond_23

    .line 418
    goto :goto_19

    .line 419
    :cond_23
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 422
    and-int/lit16 v4, v8, 0x100

    .line 424
    if-eqz v4, :cond_24

    .line 426
    and-int/2addr v10, v6

    .line 427
    :cond_24
    move-object/from16 v8, p9

    .line 429
    move-object/from16 v11, p10

    .line 431
    move-object/from16 v9, p11

    .line 433
    move v4, v10

    .line 434
    move v7, v12

    .line 435
    :cond_25
    move-object/from16 v10, p12

    .line 437
    goto :goto_1e

    .line 438
    :cond_26
    :goto_19
    and-int/lit16 v4, v8, 0x100

    .line 440
    if-eqz v4, :cond_27

    .line 442
    invoke-static {v15, v7}, Landroidx/compose/foundation/lazy/u1;->a(Landroidx/compose/runtime/h0;I)I

    .line 445
    and-int/2addr v10, v6

    .line 446
    goto :goto_1a

    .line 447
    :cond_27
    move v7, v12

    .line 448
    :goto_1a
    if-eqz v14, :cond_28

    .line 450
    move-object/from16 v4, v16

    .line 452
    goto :goto_1b

    .line 453
    :cond_28
    move-object/from16 v4, p9

    .line 455
    :goto_1b
    if-eqz v24, :cond_29

    .line 457
    move-object/from16 v6, v16

    .line 459
    goto :goto_1c

    .line 460
    :cond_29
    move-object/from16 v6, p10

    .line 462
    :goto_1c
    if-eqz v25, :cond_2a

    .line 464
    move-object/from16 v12, v16

    .line 466
    goto :goto_1d

    .line 467
    :cond_2a
    move-object/from16 v12, p11

    .line 469
    :goto_1d
    move-object v8, v4

    .line 470
    move-object v11, v6

    .line 471
    move v4, v10

    .line 472
    move-object v9, v12

    .line 473
    if-eqz v17, :cond_25

    .line 475
    move-object/from16 v10, v16

    .line 477
    :goto_1e
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->i0()V

    .line 480
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 483
    move-result v6

    .line 484
    if-eqz v6, :cond_2b

    .line 486
    const-string v6, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:85)"

    .line 488
    const v12, 0x37213af3

    .line 491
    invoke-static {v12, v4, v0, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 494
    :cond_2b
    shr-int/lit8 v6, v4, 0x3

    .line 496
    and-int/lit8 v18, v6, 0xe

    .line 498
    shr-int/lit8 v6, v0, 0x6

    .line 500
    and-int/lit8 v6, v6, 0x70

    .line 502
    or-int v6, v18, v6

    .line 504
    invoke-static {v3, v2, v15, v6}, Landroidx/compose/foundation/lazy/e0;->c(Landroidx/compose/foundation/lazy/o1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;

    .line 507
    move-result-object v6

    .line 508
    shr-int/lit8 v12, v4, 0x9

    .line 510
    and-int/lit8 v14, v12, 0x70

    .line 512
    or-int v14, v18, v14

    .line 514
    invoke-static {v3, v5, v15, v14}, Landroidx/compose/foundation/lazy/f1;->a(Landroidx/compose/foundation/lazy/o1;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/b2;

    .line 517
    move-result-object v19

    .line 518
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 521
    move-result-object v14

    .line 522
    sget-object v17, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 524
    move/from16 v20, v0

    .line 526
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 529
    move-result-object v0

    .line 530
    if-ne v14, v0, :cond_2c

    .line 532
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 534
    invoke-static {v0, v15}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 537
    move-result-object v14

    .line 538
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 541
    :cond_2c
    check-cast v14, Lkotlinx/coroutines/r0;

    .line 543
    invoke-static {}, Landroidx/compose/ui/platform/o1;->r()Landroidx/compose/runtime/g6;

    .line 546
    move-result-object v0

    .line 547
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 550
    move-result-object v0

    .line 551
    check-cast v0, Landroidx/compose/ui/graphics/f3;

    .line 553
    move-object/from16 p8, v0

    .line 555
    invoke-static {}, Landroidx/compose/ui/platform/o1;->A()Landroidx/compose/runtime/r0;

    .line 558
    move-result-object v0

    .line 559
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 562
    move-result-object v0

    .line 563
    check-cast v0, Ljava/lang/Boolean;

    .line 565
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 568
    move-result v0

    .line 569
    if-nez v0, :cond_2d

    .line 571
    sget-object v0, Landroidx/compose/foundation/lazy/layout/n3;->a:Landroidx/compose/foundation/lazy/layout/n3$a;

    .line 573
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/n3$a;->a()Landroidx/compose/foundation/lazy/layout/n3;

    .line 576
    move-result-object v16

    .line 577
    :cond_2d
    const v0, 0xfff0

    .line 580
    and-int/2addr v0, v4

    .line 581
    const/high16 v21, 0x70000

    .line 583
    and-int v17, v12, v21

    .line 585
    or-int v0, v0, v17

    .line 587
    const/high16 v17, 0x380000

    .line 589
    and-int v12, v12, v17

    .line 591
    or-int/2addr v0, v12

    .line 592
    shl-int/lit8 v12, v20, 0x12

    .line 594
    const/high16 v17, 0x1c00000

    .line 596
    and-int v17, v12, v17

    .line 598
    or-int v0, v0, v17

    .line 600
    const/high16 v17, 0xe000000

    .line 602
    and-int v12, v12, v17

    .line 604
    or-int/2addr v0, v12

    .line 605
    shl-int/lit8 v12, v20, 0x1b

    .line 607
    const/high16 v17, 0x70000000

    .line 609
    and-int v12, v12, v17

    .line 611
    or-int/2addr v0, v12

    .line 612
    const/16 v17, 0x0

    .line 614
    move-object v2, v6

    .line 615
    move-object v12, v14

    .line 616
    move-object/from16 v14, v16

    .line 618
    move/from16 v16, v0

    .line 620
    move v0, v4

    .line 621
    move v6, v5

    .line 622
    move-object v4, v13

    .line 623
    move/from16 v5, p3

    .line 625
    move-object/from16 v13, p8

    .line 627
    invoke-static/range {v2 .. v17}, Landroidx/compose/foundation/lazy/h0;->f(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZILandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;

    .line 630
    move-result-object v13

    .line 631
    move v14, v7

    .line 632
    move-object/from16 v16, v8

    .line 634
    move-object/from16 v17, v9

    .line 636
    move-object/from16 v20, v10

    .line 638
    move-object/from16 v22, v11

    .line 640
    move-object v10, v3

    .line 641
    move v7, v5

    .line 642
    if-eqz p4, :cond_2e

    .line 644
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 646
    :goto_1f
    move-object v4, v3

    .line 647
    goto :goto_20

    .line 648
    :cond_2e
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 650
    goto :goto_1f

    .line 651
    :goto_20
    if-eqz p6, :cond_2f

    .line 653
    const v3, -0x7bcec0e8

    .line 656
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 659
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 661
    shr-int/lit8 v5, v0, 0x15

    .line 663
    and-int/lit8 v5, v5, 0x70

    .line 665
    or-int v5, v18, v5

    .line 667
    invoke-static {v10, v14, v15, v5}, Landroidx/compose/foundation/lazy/m;->a(Landroidx/compose/foundation/lazy/o1;ILandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/z;

    .line 670
    move-result-object v5

    .line 671
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/o1;->G()Landroidx/compose/foundation/lazy/layout/u;

    .line 674
    move-result-object v6

    .line 675
    invoke-static {v3, v5, v6, v7, v4}, Landroidx/compose/foundation/lazy/layout/w;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/z;Landroidx/compose/foundation/lazy/layout/u;ZLandroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;

    .line 678
    move-result-object v3

    .line 679
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 682
    :goto_21
    move-object v11, v3

    .line 683
    goto :goto_22

    .line 684
    :cond_2f
    const v3, -0x7bc835d1

    .line 687
    invoke-interface {v15, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 690
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->J()V

    .line 693
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 695
    goto :goto_21

    .line 696
    :goto_22
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/o1;->a0()Landroidx/compose/ui/layout/b3;

    .line 699
    move-result-object v3

    .line 700
    invoke-interface {v1, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 703
    move-result-object v3

    .line 704
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/o1;->F()Landroidx/compose/foundation/lazy/layout/e;

    .line 707
    move-result-object v5

    .line 708
    invoke-interface {v3, v5}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 711
    move-result-object v3

    .line 712
    shr-int/lit8 v5, v0, 0x6

    .line 714
    const v6, 0xe000

    .line 717
    and-int/2addr v5, v6

    .line 718
    shl-int/lit8 v0, v0, 0x6

    .line 720
    and-int v0, v0, v21

    .line 722
    or-int v9, v5, v0

    .line 724
    move-object v5, v3

    .line 725
    move-object v3, v2

    .line 726
    move-object v2, v5

    .line 727
    move/from16 v6, p6

    .line 729
    move-object v5, v4

    .line 730
    move-object v8, v15

    .line 731
    move-object/from16 v4, v19

    .line 733
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/lazy/layout/c2;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 736
    move-result-object v0

    .line 737
    move-object/from16 v18, v3

    .line 739
    move-object v4, v5

    .line 740
    invoke-interface {v0, v11}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 743
    move-result-object v0

    .line 744
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/o1;->N()Landroidx/compose/foundation/lazy/layout/k0;

    .line 747
    move-result-object v2

    .line 748
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/layout/k0;->j()Landroidx/compose/ui/g0;

    .line 751
    move-result-object v2

    .line 752
    invoke-interface {v0, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 755
    move-result-object v2

    .line 756
    invoke-virtual {v10}, Landroidx/compose/foundation/lazy/o1;->M()Landroidx/compose/foundation/interaction/j;

    .line 759
    move-result-object v9

    .line 760
    const/4 v12, 0x0

    .line 761
    const/4 v10, 0x0

    .line 762
    const/16 v11, 0x80

    .line 764
    move-object/from16 v3, p1

    .line 766
    move/from16 v7, p3

    .line 768
    move-object/from16 v8, p5

    .line 770
    move-object/from16 v5, p7

    .line 772
    invoke-static/range {v2 .. v12}, Landroidx/compose/foundation/o6;->c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 775
    move-result-object v0

    .line 776
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/foundation/lazy/o1;->V()Landroidx/compose/foundation/lazy/layout/t1;

    .line 779
    move-result-object v4

    .line 780
    const/4 v7, 0x0

    .line 781
    const/4 v8, 0x0

    .line 782
    move-object v3, v0

    .line 783
    move-object v5, v13

    .line 784
    move-object v6, v15

    .line 785
    move-object/from16 v2, v18

    .line 787
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/lazy/layout/e1;->g(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/foundation/lazy/layout/f1;Landroidx/compose/runtime/h0;II)V

    .line 790
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 793
    move-result v0

    .line 794
    if-eqz v0, :cond_30

    .line 796
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 799
    :cond_30
    move v9, v14

    .line 800
    move-object/from16 v10, v16

    .line 802
    move-object/from16 v12, v17

    .line 804
    move-object/from16 v13, v20

    .line 806
    move-object/from16 v11, v22

    .line 808
    goto :goto_23

    .line 809
    :cond_31
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->E()V

    .line 812
    move-object/from16 v10, p9

    .line 814
    move-object/from16 v11, p10

    .line 816
    move-object/from16 v13, p12

    .line 818
    move v9, v12

    .line 819
    move-object/from16 v12, p11

    .line 821
    :goto_23
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 824
    move-result-object v18

    .line 825
    if-eqz v18, :cond_32

    .line 827
    new-instance v0, Landroidx/compose/foundation/lazy/f0;

    .line 829
    move-object/from16 v2, p1

    .line 831
    move-object/from16 v3, p2

    .line 833
    move/from16 v4, p3

    .line 835
    move/from16 v5, p4

    .line 837
    move-object/from16 v6, p5

    .line 839
    move/from16 v7, p6

    .line 841
    move-object/from16 v8, p7

    .line 843
    move-object/from16 v14, p13

    .line 845
    move/from16 v15, p15

    .line 847
    move/from16 v16, p16

    .line 849
    move/from16 v17, p17

    .line 851
    invoke-direct/range {v0 .. v17}, Landroidx/compose/foundation/lazy/f0;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;III)V

    .line 854
    move-object/from16 v1, v18

    .line 856
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 858
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 861
    :cond_32
    return-void
.end method

.method private static final c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 19

    .prologue
    .line 1
    or-int/lit8 v0, p14, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v16

    .line 7
    invoke-static/range {p15 .. p15}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v17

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
    move/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move-object/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move/from16 v18, p16

    .line 41
    move-object/from16 v15, p17

    .line 43
    invoke-static/range {v1 .. v18}, Landroidx/compose/foundation/lazy/h0;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;ILandroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V

    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object v0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;Landroidx/compose/foundation/lazy/s0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/h0;->e(Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;Landroidx/compose/foundation/lazy/s0;)V

    .line 4
    return-void
.end method

.method private static final e(Landroidx/compose/foundation/lazy/layout/i;Ljava/util/List;Landroidx/compose/foundation/lazy/s0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/i;",
            "Ljava/util/List<",
            "Landroidx/compose/foundation/lazy/q0;",
            ">;",
            "Landroidx/compose/foundation/lazy/s0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "compose:lazy:cache_window:keepAroundItems"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/i;->u()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Ljava/util/Collection;

    .line 15
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/compose/foundation/lazy/q0;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 30
    move-result v0

    .line 31
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/compose/foundation/lazy/q0;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/q0;->getIndex()I

    .line 40
    move-result p1

    .line 41
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/i;->t()I

    .line 44
    move-result v1

    .line 45
    :goto_0
    if-ge v1, v0, :cond_0

    .line 47
    invoke-virtual {p2, v1}, Landroidx/compose/foundation/lazy/s0;->j(I)V

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 55
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/i;->s()I

    .line 58
    move-result p0

    .line 59
    if-gt p1, p0, :cond_1

    .line 61
    :goto_1
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/lazy/s0;->j(I)V

    .line 64
    if-eq p1, p0, :cond_1

    .line 66
    add-int/lit8 p1, p1, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception p0

    .line 76
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 79
    throw p0
.end method

.method private static final f(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZZILandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;
    .locals 21
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x45cc
        key = 0x183598f4
        startOffset = 0x1a98
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/lazy/y;",
            ">;",
            "Landroidx/compose/foundation/lazy/o1;",
            "Landroidx/compose/foundation/layout/g8;",
            "ZZI",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/ui/graphics/f3;",
            "Landroidx/compose/foundation/lazy/layout/n3;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/foundation/lazy/layout/f1;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p13

    .line 3
    move/from16 v1, p14

    .line 5
    move/from16 v2, p15

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    const v3, 0x183598f4

    .line 16
    const-string v4, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:187)"

    .line 18
    invoke-static {v3, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 21
    :cond_0
    and-int/lit8 v3, v1, 0x70

    .line 23
    xor-int/lit8 v3, v3, 0x30

    .line 25
    const/16 v4, 0x20

    .line 27
    move-object/from16 v8, p1

    .line 29
    if-le v3, v4, :cond_1

    .line 31
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 37
    :cond_1
    and-int/lit8 v3, v1, 0x30

    .line 39
    if-ne v3, v4, :cond_3

    .line 41
    :cond_2
    const/4 v3, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const/4 v3, 0x0

    .line 44
    :goto_0
    and-int/lit16 v4, v1, 0x380

    .line 46
    xor-int/lit16 v4, v4, 0x180

    .line 48
    const/16 v7, 0x100

    .line 50
    move-object/from16 v10, p2

    .line 52
    if-le v4, v7, :cond_4

    .line 54
    invoke-interface {v0, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v4

    .line 58
    if-nez v4, :cond_5

    .line 60
    :cond_4
    and-int/lit16 v4, v1, 0x180

    .line 62
    if-ne v4, v7, :cond_6

    .line 64
    :cond_5
    const/4 v4, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_6
    const/4 v4, 0x0

    .line 67
    :goto_1
    or-int/2addr v3, v4

    .line 68
    and-int/lit16 v4, v1, 0x1c00

    .line 70
    xor-int/lit16 v4, v4, 0xc00

    .line 72
    const/16 v9, 0x800

    .line 74
    move/from16 v11, p3

    .line 76
    if-le v4, v9, :cond_7

    .line 78
    invoke-interface {v0, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_8

    .line 84
    :cond_7
    and-int/lit16 v4, v1, 0xc00

    .line 86
    if-ne v4, v9, :cond_9

    .line 88
    :cond_8
    const/4 v4, 0x1

    .line 89
    goto :goto_2

    .line 90
    :cond_9
    const/4 v4, 0x0

    .line 91
    :goto_2
    or-int/2addr v3, v4

    .line 92
    const v4, 0xe000

    .line 95
    and-int/2addr v4, v1

    .line 96
    xor-int/lit16 v4, v4, 0x6000

    .line 98
    const/16 v9, 0x4000

    .line 100
    if-le v4, v9, :cond_a

    .line 102
    move/from16 v4, p4

    .line 104
    invoke-interface {v0, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 107
    move-result v12

    .line 108
    if-nez v12, :cond_b

    .line 110
    goto :goto_3

    .line 111
    :cond_a
    move/from16 v4, p4

    .line 113
    :goto_3
    and-int/lit16 v12, v1, 0x6000

    .line 115
    if-ne v12, v9, :cond_c

    .line 117
    :cond_b
    const/4 v9, 0x1

    .line 118
    goto :goto_4

    .line 119
    :cond_c
    const/4 v9, 0x0

    .line 120
    :goto_4
    or-int/2addr v3, v9

    .line 121
    const/high16 v9, 0x70000

    .line 123
    and-int/2addr v9, v1

    .line 124
    const/high16 v12, 0x30000

    .line 126
    xor-int/2addr v9, v12

    .line 127
    const/high16 v13, 0x20000

    .line 129
    move/from16 v15, p5

    .line 131
    if-le v9, v13, :cond_d

    .line 133
    invoke-interface {v0, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 136
    move-result v9

    .line 137
    if-nez v9, :cond_e

    .line 139
    :cond_d
    and-int v9, v1, v12

    .line 141
    if-ne v9, v13, :cond_f

    .line 143
    :cond_e
    const/4 v9, 0x1

    .line 144
    goto :goto_5

    .line 145
    :cond_f
    const/4 v9, 0x0

    .line 146
    :goto_5
    or-int/2addr v3, v9

    .line 147
    const/high16 v9, 0x380000

    .line 149
    and-int/2addr v9, v1

    .line 150
    const/high16 v12, 0x180000

    .line 152
    xor-int/2addr v9, v12

    .line 153
    const/high16 v13, 0x100000

    .line 155
    if-le v9, v13, :cond_10

    .line 157
    move-object/from16 v9, p6

    .line 159
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 162
    move-result v14

    .line 163
    if-nez v14, :cond_11

    .line 165
    goto :goto_6

    .line 166
    :cond_10
    move-object/from16 v9, p6

    .line 168
    :goto_6
    and-int/2addr v12, v1

    .line 169
    if-ne v12, v13, :cond_12

    .line 171
    :cond_11
    const/4 v12, 0x1

    .line 172
    goto :goto_7

    .line 173
    :cond_12
    const/4 v12, 0x0

    .line 174
    :goto_7
    or-int/2addr v3, v12

    .line 175
    const/high16 v12, 0x1c00000

    .line 177
    and-int/2addr v12, v1

    .line 178
    const/high16 v13, 0xc00000

    .line 180
    xor-int/2addr v12, v13

    .line 181
    const/high16 v14, 0x800000

    .line 183
    if-le v12, v14, :cond_13

    .line 185
    move-object/from16 v12, p7

    .line 187
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 190
    move-result v16

    .line 191
    if-nez v16, :cond_14

    .line 193
    goto :goto_8

    .line 194
    :cond_13
    move-object/from16 v12, p7

    .line 196
    :goto_8
    and-int/2addr v13, v1

    .line 197
    if-ne v13, v14, :cond_15

    .line 199
    :cond_14
    const/4 v13, 0x1

    .line 200
    goto :goto_9

    .line 201
    :cond_15
    const/4 v13, 0x0

    .line 202
    :goto_9
    or-int/2addr v3, v13

    .line 203
    const/high16 v13, 0xe000000

    .line 205
    and-int/2addr v13, v1

    .line 206
    const/high16 v14, 0x6000000

    .line 208
    xor-int/2addr v13, v14

    .line 209
    const/high16 v5, 0x4000000

    .line 211
    if-le v13, v5, :cond_16

    .line 213
    move-object/from16 v13, p8

    .line 215
    invoke-interface {v0, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 218
    move-result v17

    .line 219
    if-nez v17, :cond_17

    .line 221
    goto :goto_a

    .line 222
    :cond_16
    move-object/from16 v13, p8

    .line 224
    :goto_a
    and-int/2addr v14, v1

    .line 225
    if-ne v14, v5, :cond_18

    .line 227
    :cond_17
    const/4 v5, 0x1

    .line 228
    goto :goto_b

    .line 229
    :cond_18
    const/4 v5, 0x0

    .line 230
    :goto_b
    or-int/2addr v3, v5

    .line 231
    const/high16 v5, 0x70000000

    .line 233
    and-int/2addr v5, v1

    .line 234
    const/high16 v14, 0x30000000

    .line 236
    xor-int/2addr v5, v14

    .line 237
    const/high16 v6, 0x20000000

    .line 239
    if-le v5, v6, :cond_19

    .line 241
    move-object/from16 v5, p9

    .line 243
    invoke-interface {v0, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 246
    move-result v18

    .line 247
    if-nez v18, :cond_1a

    .line 249
    goto :goto_c

    .line 250
    :cond_19
    move-object/from16 v5, p9

    .line 252
    :goto_c
    and-int/2addr v1, v14

    .line 253
    if-ne v1, v6, :cond_1b

    .line 255
    :cond_1a
    const/4 v1, 0x1

    .line 256
    goto :goto_d

    .line 257
    :cond_1b
    const/4 v1, 0x0

    .line 258
    :goto_d
    or-int/2addr v1, v3

    .line 259
    move-object/from16 v3, p11

    .line 261
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 264
    move-result v6

    .line 265
    or-int/2addr v1, v6

    .line 266
    and-int/lit16 v6, v2, 0x380

    .line 268
    xor-int/lit16 v6, v6, 0x180

    .line 270
    if-le v6, v7, :cond_1c

    .line 272
    move-object/from16 v6, p12

    .line 274
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 277
    move-result v14

    .line 278
    if-nez v14, :cond_1d

    .line 280
    goto :goto_e

    .line 281
    :cond_1c
    move-object/from16 v6, p12

    .line 283
    :goto_e
    and-int/lit16 v2, v2, 0x180

    .line 285
    if-ne v2, v7, :cond_1e

    .line 287
    :cond_1d
    const/16 v16, 0x1

    .line 289
    goto :goto_f

    .line 290
    :cond_1e
    const/16 v16, 0x0

    .line 292
    :goto_f
    or-int v1, v1, v16

    .line 294
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 297
    move-result-object v2

    .line 298
    if-nez v1, :cond_1f

    .line 300
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 302
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 305
    move-result-object v1

    .line 306
    if-ne v2, v1, :cond_20

    .line 308
    :cond_1f
    new-instance v7, Landroidx/compose/foundation/lazy/h0$a;

    .line 310
    move-object/from16 v16, p10

    .line 312
    move-object/from16 v17, v3

    .line 314
    move-object/from16 v18, v6

    .line 316
    move-object/from16 v19, v9

    .line 318
    move-object/from16 v20, v12

    .line 320
    move-object v14, v13

    .line 321
    move-object/from16 v12, p0

    .line 323
    move v9, v4

    .line 324
    move-object v13, v5

    .line 325
    invoke-direct/range {v7 .. v20}, Landroidx/compose/foundation/lazy/h0$a;-><init>(Landroidx/compose/foundation/lazy/o1;ZLandroidx/compose/foundation/layout/g8;ZLkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;)V

    .line 328
    invoke-interface {v0, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 331
    move-object v2, v7

    .line 332
    :cond_20
    check-cast v2, Landroidx/compose/foundation/lazy/layout/f1;

    .line 334
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_21

    .line 340
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 343
    :cond_21
    return-object v2
.end method
