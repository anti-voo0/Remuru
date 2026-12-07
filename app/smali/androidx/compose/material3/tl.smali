.class public final Landroidx/compose/material3/tl;
.super Ljava/lang/Object;
.source "ModalBottomSheet.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,655:1\n113#2:656\n75#3:657\n75#3:658\n75#3:659\n1282#4,6:660\n1282#4,3:673\n1285#4,3:677\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n607#5:666\n604#5,6:667\n605#6:676\n85#7:698\n66#8,5:699\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n337#1:656\n371#1:657\n372#1:658\n373#1:659\n376#1:660,6\n377#1:673,3\n377#1:677,3\n379#1:680,6\n398#1:686,6\n407#1:692,6\n377#1:666\n377#1:667,6\n377#1:676\n375#1:698\n401#1:699,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u001a\u00b6\u0001\u0010\u001a\u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000b2\u0015\u0008\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0002\u0008\u0018H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aT\u0010 \u001a\u00020\u00012\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u0010H\u0001\u00a2\u0006\u0004\u0008 \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000\u00a2\u0006\u0004\u0008$\u0010%\u001a\u0013\u0010&\u001a\u00020#*\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008&\u0010\'\u00a8\u0006)\u00b2\u0006\u0017\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00108\nX\u008a\u0084\u0002"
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
        "windowInsets",
        "Landroidx/compose/material3/nl;",
        "properties",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "f",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V",
        "Landroidx/compose/animation/core/c;",
        "",
        "Landroidx/compose/animation/core/r;",
        "predictiveBackProgress",
        "g",
        "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroid/view/View;",
        "",
        "p",
        "(Landroid/view/View;)Z",
        "o",
        "(J)Z",
        "currentContent",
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
        "SMAP\nModalBottomSheet.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,655:1\n113#2:656\n75#3:657\n75#3:658\n75#3:659\n1282#4,6:660\n1282#4,3:673\n1285#4,3:677\n1282#4,6:680\n1282#4,6:686\n1282#4,6:692\n607#5:666\n604#5,6:667\n605#6:676\n85#7:698\n66#8,5:699\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.android.kt\nandroidx/compose/material3/ModalBottomSheet_androidKt\n*L\n337#1:656\n371#1:657\n372#1:658\n373#1:659\n376#1:660,6\n377#1:673,3\n377#1:677,3\n379#1:680,6\n398#1:686,6\n407#1:692,6\n377#1:666\n377#1:667,6\n377#1:676\n375#1:698\n401#1:699,5\n*E\n"
    }
.end annotation


# direct methods
.method public static a()Ljava/util/UUID;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p20}, Landroidx/compose/material3/tl;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/material3/kk;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p5}, Landroidx/compose/material3/kk;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/tl;->j(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/kk;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/tl;->l(Landroidx/compose/material3/kk;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
    .locals 28
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use constructor with contentWindowInsets parameter."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "ModalBottomSheet(onDismissRequest,modifier,sheetState,sheetMaxWidth,shape,containerColor,contentColor,tonalElevation,scrimColor,dragHandle,{ windowInsets },properties,content,)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p17

    .line 3
    move/from16 v1, p18

    .line 5
    move/from16 v2, p19

    .line 7
    const v3, 0x4ffe1f38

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
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    const p16, -0xe000001

    .line 442
    const/4 v3, 0x3

    .line 443
    const v18, -0x70001

    .line 446
    const v19, -0xe001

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
    move-object/from16 v19, p14

    .line 500
    move v1, v3

    .line 501
    move-object v9, v7

    .line 502
    move-object v5, v12

    .line 503
    move-object v6, v13

    .line 504
    move-wide v12, v14

    .line 505
    move/from16 v7, p3

    .line 507
    move/from16 v14, p9

    .line 509
    move-wide/from16 v15, p10

    .line 511
    move-object/from16 v3, p13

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
    and-int v6, v8, p16

    .line 603
    move v8, v6

    .line 604
    goto :goto_21

    .line 605
    :cond_35
    move-wide/from16 v17, p10

    .line 607
    :goto_21
    if-eqz v23, :cond_36

    .line 609
    sget-object v6, Landroidx/compose/material3/w6;->a:Landroidx/compose/material3/w6;

    .line 611
    invoke-virtual {v6}, Landroidx/compose/material3/w6;->a()Lkotlin/jvm/functions/Function2;

    .line 614
    move-result-object v6

    .line 615
    goto :goto_22

    .line 616
    :cond_36
    move-object/from16 v6, p12

    .line 618
    :goto_22
    and-int/lit16 v11, v2, 0x400

    .line 620
    if-eqz v11, :cond_37

    .line 622
    sget-object v11, Landroidx/compose/material3/y2;->a:Landroidx/compose/material3/y2;

    .line 624
    invoke-virtual {v11, v4, v3}, Landroidx/compose/material3/y2;->o(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 627
    move-result-object v3

    .line 628
    and-int/lit8 v0, v0, -0xf

    .line 630
    goto :goto_23

    .line 631
    :cond_37
    move-object/from16 v3, p13

    .line 633
    :goto_23
    if-eqz v24, :cond_38

    .line 635
    sget-object v11, Landroidx/compose/material3/gk;->a:Landroidx/compose/material3/gk;

    .line 637
    invoke-virtual {v11}, Landroidx/compose/material3/gk;->a()Landroidx/compose/material3/nl;

    .line 640
    move-result-object v11

    .line 641
    move-object/from16 v19, v11

    .line 643
    :goto_24
    move-wide v10, v9

    .line 644
    move-object v9, v7

    .line 645
    move v7, v1

    .line 646
    move/from16 v1, v16

    .line 648
    move-wide/from16 v26, v14

    .line 650
    move v14, v5

    .line 651
    move-object v5, v12

    .line 652
    move-wide/from16 v15, v17

    .line 654
    move-object/from16 v17, v6

    .line 656
    move-object v6, v13

    .line 657
    move-wide/from16 v12, v26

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
    move-result v18

    .line 670
    move/from16 p1, v1

    .line 672
    if-eqz v18, :cond_39

    .line 674
    const-string v1, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:343)"

    .line 676
    const v2, 0x4ffe1f38

    .line 679
    invoke-static {v2, v8, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 682
    :cond_39
    new-instance v1, Landroidx/compose/material3/tl$a;

    .line 684
    invoke-direct {v1, v3}, Landroidx/compose/material3/tl$a;-><init>(Landroidx/compose/foundation/layout/qa;)V

    .line 687
    and-int/lit16 v2, v8, 0x1ffe

    .line 689
    shl-int/lit8 v18, v8, 0x3

    .line 691
    const/high16 v20, 0x70000

    .line 693
    and-int v20, v18, v20

    .line 695
    or-int v2, v2, v20

    .line 697
    const/high16 v20, 0x380000

    .line 699
    and-int v20, v18, v20

    .line 701
    or-int v2, v2, v20

    .line 703
    const/high16 v20, 0x1c00000

    .line 705
    and-int v20, v18, v20

    .line 707
    or-int v2, v2, v20

    .line 709
    const/high16 v20, 0xe000000

    .line 711
    and-int v20, v18, v20

    .line 713
    or-int v2, v2, v20

    .line 715
    const/high16 v20, 0x70000000

    .line 717
    and-int v18, v18, v20

    .line 719
    or-int v22, v2, v18

    .line 721
    shr-int/lit8 v2, v8, 0x1b

    .line 723
    and-int/lit8 v2, v2, 0xe

    .line 725
    shl-int/lit8 v0, v0, 0x3

    .line 727
    and-int/lit16 v8, v0, 0x380

    .line 729
    or-int/2addr v2, v8

    .line 730
    and-int/lit16 v0, v0, 0x1c00

    .line 732
    or-int v23, v2, v0

    .line 734
    const/16 v24, 0x10

    .line 736
    const/4 v8, 0x0

    .line 737
    move-object/from16 v20, p15

    .line 739
    move-object/from16 v18, v1

    .line 741
    move-object/from16 v21, v4

    .line 743
    move-object/from16 v4, p0

    .line 745
    invoke-static/range {v4 .. v24}, Landroidx/compose/material3/el;->t(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 748
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 751
    move-result v0

    .line 752
    if-eqz v0, :cond_3a

    .line 754
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 757
    :cond_3a
    move-object v2, v5

    .line 758
    move v4, v7

    .line 759
    move-object v5, v9

    .line 760
    move-wide v8, v12

    .line 761
    move-object/from16 v13, v17

    .line 763
    move/from16 v26, v14

    .line 765
    move-object v14, v3

    .line 766
    move-object v3, v6

    .line 767
    move-wide v6, v10

    .line 768
    move/from16 v10, v26

    .line 770
    move-wide v11, v15

    .line 771
    move-object/from16 v15, v19

    .line 773
    goto :goto_26

    .line 774
    :cond_3b
    move-object/from16 v21, v4

    .line 776
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 779
    move/from16 v4, p3

    .line 781
    move-object v5, v7

    .line 782
    move-wide v6, v10

    .line 783
    move-object v2, v12

    .line 784
    move-object v3, v13

    .line 785
    move-wide v8, v14

    .line 786
    move/from16 v10, p9

    .line 788
    move-wide/from16 v11, p10

    .line 790
    move-object/from16 v13, p12

    .line 792
    move-object/from16 v14, p13

    .line 794
    move-object/from16 v15, p14

    .line 796
    :goto_26
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 799
    move-result-object v20

    .line 800
    if-eqz v20, :cond_3c

    .line 802
    new-instance v0, Landroidx/compose/material3/sl;

    .line 804
    move-object/from16 v1, p0

    .line 806
    move-object/from16 v16, p15

    .line 808
    move/from16 v17, p17

    .line 810
    move/from16 v18, p18

    .line 812
    move/from16 v19, p19

    .line 814
    invoke-direct/range {v0 .. v19}, Landroidx/compose/material3/sl;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;III)V

    .line 817
    move-object/from16 v1, v20

    .line 819
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 821
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 824
    :cond_3c
    return-void
.end method

.method public static final g(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 22
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/material3/nl;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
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
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;J",
            "Landroidx/compose/material3/nl;",
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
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
    move-object/from16 v9, p4

    .line 3
    move-object/from16 v12, p5

    .line 5
    move/from16 v13, p7

    .line 7
    const v0, 0x2db43478

    .line 10
    move-object/from16 v1, p6

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v14

    .line 16
    and-int/lit8 v1, v13, 0x6

    .line 18
    if-nez v1, :cond_1

    .line 20
    move-object/from16 v1, p0

    .line 22
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    const/4 v2, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v2, 0x2

    .line 31
    :goto_0
    or-int/2addr v2, v13

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v1, p0

    .line 35
    move v2, v13

    .line 36
    :goto_1
    and-int/lit8 v3, v13, 0x30

    .line 38
    move-wide/from16 v6, p1

    .line 40
    if-nez v3, :cond_3

    .line 42
    invoke-interface {v14, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v3

    .line 54
    :cond_3
    and-int/lit16 v3, v13, 0x180

    .line 56
    if-nez v3, :cond_5

    .line 58
    move-object/from16 v3, p3

    .line 60
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 63
    move-result v8

    .line 64
    if-eqz v8, :cond_4

    .line 66
    const/16 v8, 0x100

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v8, 0x80

    .line 71
    :goto_3
    or-int/2addr v2, v8

    .line 72
    goto :goto_4

    .line 73
    :cond_5
    move-object/from16 v3, p3

    .line 75
    :goto_4
    and-int/lit16 v8, v13, 0xc00

    .line 77
    if-nez v8, :cond_8

    .line 79
    and-int/lit16 v8, v13, 0x1000

    .line 81
    if-nez v8, :cond_6

    .line 83
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v8

    .line 87
    goto :goto_5

    .line 88
    :cond_6
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v8

    .line 92
    :goto_5
    if-eqz v8, :cond_7

    .line 94
    const/16 v8, 0x800

    .line 96
    goto :goto_6

    .line 97
    :cond_7
    const/16 v8, 0x400

    .line 99
    :goto_6
    or-int/2addr v2, v8

    .line 100
    :cond_8
    and-int/lit16 v8, v13, 0x6000

    .line 102
    if-nez v8, :cond_a

    .line 104
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 107
    move-result v8

    .line 108
    if-eqz v8, :cond_9

    .line 110
    const/16 v8, 0x4000

    .line 112
    goto :goto_7

    .line 113
    :cond_9
    const/16 v8, 0x2000

    .line 115
    :goto_7
    or-int/2addr v2, v8

    .line 116
    :cond_a
    and-int/lit16 v8, v2, 0x2493

    .line 118
    const/16 v11, 0x2492

    .line 120
    const/4 v15, 0x0

    .line 121
    if-eq v8, v11, :cond_b

    .line 123
    const/4 v8, 0x1

    .line 124
    goto :goto_8

    .line 125
    :cond_b
    move v8, v15

    .line 126
    :goto_8
    and-int/lit8 v11, v2, 0x1

    .line 128
    invoke-interface {v14, v8, v11}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 131
    move-result v8

    .line 132
    if-eqz v8, :cond_18

    .line 134
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_c

    .line 140
    const/4 v8, -0x1

    .line 141
    const-string v11, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:369)"

    .line 143
    invoke-static {v0, v2, v8, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 146
    :cond_c
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 149
    move-result-object v0

    .line 150
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Landroid/view/View;

    .line 156
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 159
    move-result-object v8

    .line 160
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 163
    move-result-object v8

    .line 164
    check-cast v8, Landroidx/compose/ui/unit/e;

    .line 166
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 169
    move-result-object v11

    .line 170
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 173
    move-result-object v11

    .line 174
    check-cast v11, Landroidx/compose/ui/unit/x;

    .line 176
    move-object/from16 v16, v11

    .line 178
    invoke-static {v14, v15}, Landroidx/compose/runtime/a0;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;

    .line 181
    move-result-object v11

    .line 182
    shr-int/lit8 v17, v2, 0xc

    .line 184
    and-int/lit8 v4, v17, 0xe

    .line 186
    invoke-static {v12, v14, v4}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 189
    move-result-object v4

    .line 190
    new-array v5, v15, [Ljava/lang/Object;

    .line 192
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 195
    move-result-object v10

    .line 196
    sget-object v18, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 198
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 201
    move-result-object v15

    .line 202
    if-ne v10, v15, :cond_d

    .line 204
    new-instance v10, Landroidx/compose/material3/ol;

    .line 206
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 209
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 212
    :cond_d
    check-cast v10, Lkotlin/jvm/functions/Function0;

    .line 214
    const/16 v15, 0x30

    .line 216
    invoke-static {v5, v10, v14, v15}, Landroidx/compose/runtime/saveable/j;->m([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 219
    move-result-object v5

    .line 220
    check-cast v5, Ljava/util/UUID;

    .line 222
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 225
    move-result-object v10

    .line 226
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 229
    move-result-object v15

    .line 230
    if-ne v10, v15, :cond_e

    .line 232
    sget-object v10, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 234
    invoke-static {v10, v14}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 237
    move-result-object v10

    .line 238
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 241
    :cond_e
    check-cast v10, Lkotlinx/coroutines/r0;

    .line 243
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 246
    move-result v15

    .line 247
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 250
    move-result v19

    .line 251
    or-int v15, v15, v19

    .line 253
    move-object/from16 v19, v0

    .line 255
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 258
    move-result-object v0

    .line 259
    if-nez v15, :cond_10

    .line 261
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 264
    move-result-object v15

    .line 265
    if-ne v0, v15, :cond_f

    .line 267
    goto :goto_9

    .line 268
    :cond_f
    move/from16 v20, v2

    .line 270
    move-object/from16 v8, v16

    .line 272
    const/4 v4, 0x1

    .line 273
    goto :goto_a

    .line 274
    :cond_10
    :goto_9
    new-instance v0, Landroidx/compose/material3/kk;

    .line 276
    move-object v15, v11

    .line 277
    const/4 v11, 0x0

    .line 278
    move/from16 v20, v2

    .line 280
    move-object v2, v3

    .line 281
    move-object/from16 v21, v15

    .line 283
    move-object v15, v4

    .line 284
    move-wide v3, v6

    .line 285
    move-object v7, v8

    .line 286
    move-object/from16 v6, v16

    .line 288
    move-object v8, v5

    .line 289
    move-object/from16 v5, v19

    .line 291
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/kk;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 294
    move-object v8, v6

    .line 295
    new-instance v1, Landroidx/compose/material3/tl$b;

    .line 297
    invoke-direct {v1, v15}, Landroidx/compose/material3/tl$b;-><init>(Landroidx/compose/runtime/d9;)V

    .line 300
    new-instance v2, Landroidx/compose/runtime/internal/z;

    .line 302
    const v3, -0x3eaaaf9b

    .line 305
    const/4 v4, 0x1

    .line 306
    invoke-direct {v2, v3, v4, v1}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 309
    move-object/from16 v15, v21

    .line 311
    invoke-virtual {v0, v15, v2}, Landroidx/compose/material3/kk;->r(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V

    .line 314
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 317
    :goto_a
    move-object v3, v0

    .line 318
    check-cast v3, Landroidx/compose/material3/kk;

    .line 320
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 323
    move-result v0

    .line 324
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 327
    move-result-object v1

    .line 328
    if-nez v0, :cond_11

    .line 330
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 333
    move-result-object v0

    .line 334
    if-ne v1, v0, :cond_12

    .line 336
    :cond_11
    new-instance v1, Landroidx/compose/material3/pl;

    .line 338
    invoke-direct {v1, v3}, Landroidx/compose/material3/pl;-><init>(Landroidx/compose/material3/kk;)V

    .line 341
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 344
    :cond_12
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 346
    const/4 v0, 0x0

    .line 347
    invoke-static {v3, v1, v14, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 350
    invoke-interface {v14, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 353
    move-result v0

    .line 354
    move/from16 v2, v20

    .line 356
    and-int/lit8 v1, v2, 0xe

    .line 358
    const/4 v5, 0x4

    .line 359
    if-ne v1, v5, :cond_13

    .line 361
    move v10, v4

    .line 362
    goto :goto_b

    .line 363
    :cond_13
    const/4 v10, 0x0

    .line 364
    :goto_b
    or-int/2addr v0, v10

    .line 365
    and-int/lit16 v1, v2, 0x380

    .line 367
    const/16 v5, 0x100

    .line 369
    if-ne v1, v5, :cond_14

    .line 371
    move v10, v4

    .line 372
    goto :goto_c

    .line 373
    :cond_14
    const/4 v10, 0x0

    .line 374
    :goto_c
    or-int/2addr v0, v10

    .line 375
    and-int/lit8 v1, v2, 0x70

    .line 377
    const/16 v2, 0x20

    .line 379
    if-ne v1, v2, :cond_15

    .line 381
    move v10, v4

    .line 382
    goto :goto_d

    .line 383
    :cond_15
    const/4 v10, 0x0

    .line 384
    :goto_d
    or-int/2addr v0, v10

    .line 385
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 388
    move-result v1

    .line 389
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 392
    move-result v1

    .line 393
    or-int/2addr v0, v1

    .line 394
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 397
    move-result-object v1

    .line 398
    if-nez v0, :cond_16

    .line 400
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 403
    move-result-object v0

    .line 404
    if-ne v1, v0, :cond_17

    .line 406
    :cond_16
    new-instance v2, Landroidx/compose/material3/ql;

    .line 408
    move-object/from16 v4, p0

    .line 410
    move-wide/from16 v6, p1

    .line 412
    move-object/from16 v5, p3

    .line 414
    invoke-direct/range {v2 .. v8}, Landroidx/compose/material3/ql;-><init>(Landroidx/compose/material3/kk;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V

    .line 417
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 420
    move-object v1, v2

    .line 421
    :cond_17
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 423
    const/4 v0, 0x0

    .line 424
    invoke-static {v1, v14, v0}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 427
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_19

    .line 433
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 436
    goto :goto_e

    .line 437
    :cond_18
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 440
    :cond_19
    :goto_e
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 443
    move-result-object v8

    .line 444
    if-eqz v8, :cond_1a

    .line 446
    new-instance v0, Landroidx/compose/material3/rl;

    .line 448
    move-object/from16 v1, p0

    .line 450
    move-wide/from16 v2, p1

    .line 452
    move-object/from16 v4, p3

    .line 454
    move-object/from16 v5, p4

    .line 456
    move-object v6, v12

    .line 457
    move v7, v13

    .line 458
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/rl;-><init>(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;I)V

    .line 461
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 463
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 466
    :cond_1a
    return-void
.end method

.method private static final h(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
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
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method private static final i(Landroidx/compose/material3/kk;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p5}, Landroidx/compose/material3/kk;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final j(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    move-object v6, p7

    .line 13
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/tl;->g(Lkotlin/jvm/functions/Function0;JLandroidx/compose/material3/nl;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final k()Ljava/util/UUID;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final l(Landroidx/compose/material3/kk;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 4
    new-instance p1, Landroidx/compose/material3/tl$c;

    .line 6
    invoke-direct {p1, p0}, Landroidx/compose/material3/tl$c;-><init>(Landroidx/compose/material3/kk;)V

    .line 9
    return-object p1
.end method

.method private static final m(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v20}, Landroidx/compose/material3/tl;->f(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V

    .line 44
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object v0
.end method

.method public static final n(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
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

.method public static final o(J)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lkotlin/ULong;->o(JJ)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/j2;->r(J)F

    .line 19
    move-result p0

    .line 20
    float-to-double p0, p0

    .line 21
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 23
    cmpg-double p0, p0, v0

    .line 25
    if-gtz p0, :cond_0

    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public static final p(Landroid/view/View;)Z
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_1

    .line 20
    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 22
    and-int/lit16 p0, p0, 0x2000

    .line 24
    if-eqz p0, :cond_1

    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    return v0
.end method
