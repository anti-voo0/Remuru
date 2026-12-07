.class public final Landroidx/compose/material3/u90;
.super Ljava/lang/Object;
.source "Tooltip.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,216:1\n113#2:217\n113#2:218\n113#2:219\n113#2:220\n*S KotlinDebug\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n*L\n58#1:217\n59#1:218\n102#1:219\n103#1:220\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001al\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001av\u0010\u0014\u001a\u00020\u000e*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u0090\u0001\u0010\u001b\u001a\u00020\u000e*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0015\u0008\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u00a2\u0006\u0002\u0008\u000f2\u0015\u0008\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u00a2\u0006\u0002\u0008\u000f2\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u009a\u0001\u0010\u001d\u001a\u00020\u000e*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0015\u0008\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u00a2\u0006\u0002\u0008\u000f2\u0015\u0008\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u00a2\u0006\u0002\u0008\u000f2\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/compose/material3/l90;",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/unit/m;",
        "caretSize",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "contentColor",
        "containerColor",
        "Landroidx/compose/ui/unit/i;",
        "tonalElevation",
        "shadowElevation",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "f",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "maxWidth",
        "e",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "title",
        "action",
        "Landroidx/compose/material3/dt;",
        "colors",
        "text",
        "j",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "i",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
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
        "SMAP\nTooltip.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,216:1\n113#2:217\n113#2:218\n113#2:219\n113#2:220\n*S KotlinDebug\n*F\n+ 1 Tooltip.android.kt\nandroidx/compose/material3/Tooltip_androidKt\n*L\n58#1:217\n59#1:218\n102#1:219\n103#1:220\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/u90;->g(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p14}, Landroidx/compose/material3/u90;->l(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/u90;->k(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/u90;->h(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final e(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility."
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "PlainTooltip"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v15, p14

    .line 5
    move/from16 v1, p15

    .line 7
    const v2, 0x56d63fbc

    .line 10
    move-object/from16 v3, p13

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v4, v1, 0x1

    .line 51
    if-eqz v4, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v5, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v5, v15, 0x30

    .line 60
    if-nez v5, :cond_4

    .line 62
    move-object/from16 v5, p1

    .line 64
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_6

    .line 70
    const/16 v6, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v6, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v6

    .line 76
    :goto_4
    and-int/lit16 v6, v15, 0x180

    .line 78
    if-nez v6, :cond_9

    .line 80
    and-int/lit8 v6, v1, 0x2

    .line 82
    if-nez v6, :cond_7

    .line 84
    move-wide/from16 v6, p2

    .line 86
    invoke-interface {v12, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_8

    .line 92
    const/16 v8, 0x100

    .line 94
    goto :goto_5

    .line 95
    :cond_7
    move-wide/from16 v6, p2

    .line 97
    :cond_8
    const/16 v8, 0x80

    .line 99
    :goto_5
    or-int/2addr v3, v8

    .line 100
    goto :goto_6

    .line 101
    :cond_9
    move-wide/from16 v6, p2

    .line 103
    :goto_6
    and-int/lit8 v8, v1, 0x4

    .line 105
    if-eqz v8, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move/from16 v9, p4

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v9, v15, 0xc00

    .line 114
    if-nez v9, :cond_a

    .line 116
    move/from16 v9, p4

    .line 118
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_c

    .line 124
    const/16 v10, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v10, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v10

    .line 130
    :goto_8
    and-int/lit16 v10, v15, 0x6000

    .line 132
    if-nez v10, :cond_f

    .line 134
    and-int/lit8 v10, v1, 0x8

    .line 136
    if-nez v10, :cond_d

    .line 138
    move-object/from16 v10, p5

    .line 140
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_e

    .line 146
    const/16 v11, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move-object/from16 v10, p5

    .line 151
    :cond_e
    const/16 v11, 0x2000

    .line 153
    :goto_9
    or-int/2addr v3, v11

    .line 154
    goto :goto_a

    .line 155
    :cond_f
    move-object/from16 v10, p5

    .line 157
    :goto_a
    const/high16 v11, 0x30000

    .line 159
    and-int/2addr v11, v15

    .line 160
    if-nez v11, :cond_11

    .line 162
    and-int/lit8 v11, v1, 0x10

    .line 164
    move-wide/from16 v13, p6

    .line 166
    if-nez v11, :cond_10

    .line 168
    invoke-interface {v12, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_10

    .line 174
    const/high16 v11, 0x20000

    .line 176
    goto :goto_b

    .line 177
    :cond_10
    const/high16 v11, 0x10000

    .line 179
    :goto_b
    or-int/2addr v3, v11

    .line 180
    goto :goto_c

    .line 181
    :cond_11
    move-wide/from16 v13, p6

    .line 183
    :goto_c
    const/high16 v11, 0x180000

    .line 185
    and-int/2addr v11, v15

    .line 186
    if-nez v11, :cond_13

    .line 188
    and-int/lit8 v11, v1, 0x20

    .line 190
    move/from16 p13, v3

    .line 192
    move-wide/from16 v2, p8

    .line 194
    if-nez v11, :cond_12

    .line 196
    invoke-interface {v12, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 199
    move-result v16

    .line 200
    if-eqz v16, :cond_12

    .line 202
    const/high16 v16, 0x100000

    .line 204
    goto :goto_d

    .line 205
    :cond_12
    const/high16 v16, 0x80000

    .line 207
    :goto_d
    or-int v16, p13, v16

    .line 209
    goto :goto_e

    .line 210
    :cond_13
    move/from16 p13, v3

    .line 212
    move-wide/from16 v2, p8

    .line 214
    move/from16 v16, p13

    .line 216
    :goto_e
    and-int/lit8 v17, v1, 0x40

    .line 218
    const/high16 v18, 0xc00000

    .line 220
    if-eqz v17, :cond_14

    .line 222
    or-int v16, v16, v18

    .line 224
    move/from16 v11, p10

    .line 226
    goto :goto_10

    .line 227
    :cond_14
    and-int v18, v15, v18

    .line 229
    move/from16 v11, p10

    .line 231
    if-nez v18, :cond_16

    .line 233
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 236
    move-result v18

    .line 237
    if-eqz v18, :cond_15

    .line 239
    const/high16 v18, 0x800000

    .line 241
    goto :goto_f

    .line 242
    :cond_15
    const/high16 v18, 0x400000

    .line 244
    :goto_f
    or-int v16, v16, v18

    .line 246
    :cond_16
    :goto_10
    and-int/lit16 v0, v1, 0x80

    .line 248
    const/high16 v18, 0x6000000

    .line 250
    if-eqz v0, :cond_18

    .line 252
    or-int v16, v16, v18

    .line 254
    :cond_17
    move/from16 v18, v0

    .line 256
    move/from16 v0, p11

    .line 258
    goto :goto_12

    .line 259
    :cond_18
    and-int v18, v15, v18

    .line 261
    if-nez v18, :cond_17

    .line 263
    move/from16 v18, v0

    .line 265
    move/from16 v0, p11

    .line 267
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 270
    move-result v19

    .line 271
    if-eqz v19, :cond_19

    .line 273
    const/high16 v19, 0x4000000

    .line 275
    goto :goto_11

    .line 276
    :cond_19
    const/high16 v19, 0x2000000

    .line 278
    :goto_11
    or-int v16, v16, v19

    .line 280
    :goto_12
    and-int/lit16 v0, v1, 0x100

    .line 282
    const/high16 v19, 0x30000000

    .line 284
    if-eqz v0, :cond_1a

    .line 286
    :goto_13
    or-int v16, v16, v19

    .line 288
    :goto_14
    move/from16 v0, v16

    .line 290
    goto :goto_15

    .line 291
    :cond_1a
    and-int v0, v15, v19

    .line 293
    if-nez v0, :cond_1c

    .line 295
    move-object/from16 v0, p12

    .line 297
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 300
    move-result v19

    .line 301
    if-eqz v19, :cond_1b

    .line 303
    const/high16 v19, 0x20000000

    .line 305
    goto :goto_13

    .line 306
    :cond_1b
    const/high16 v19, 0x10000000

    .line 308
    goto :goto_13

    .line 309
    :cond_1c
    move-object/from16 v0, p12

    .line 311
    goto :goto_14

    .line 312
    :goto_15
    const v16, 0x12492493

    .line 315
    and-int v1, v0, v16

    .line 317
    const v2, 0x12492492

    .line 320
    const/4 v3, 0x0

    .line 321
    if-eq v1, v2, :cond_1d

    .line 323
    const/4 v1, 0x1

    .line 324
    goto :goto_16

    .line 325
    :cond_1d
    move v1, v3

    .line 326
    :goto_16
    and-int/lit8 v2, v0, 0x1

    .line 328
    invoke-interface {v12, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 331
    move-result v1

    .line 332
    if-eqz v1, :cond_2e

    .line 334
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u0()V

    .line 337
    and-int/lit8 v1, v15, 0x1

    .line 339
    const v2, -0x380001

    .line 342
    const v16, -0x70001

    .line 345
    const v19, -0xe001

    .line 348
    if-eqz v1, :cond_23

    .line 350
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->H()Z

    .line 353
    move-result v1

    .line 354
    if-eqz v1, :cond_1e

    .line 356
    goto :goto_18

    .line 357
    :cond_1e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 360
    and-int/lit8 v1, p15, 0x2

    .line 362
    if-eqz v1, :cond_1f

    .line 364
    and-int/lit16 v0, v0, -0x381

    .line 366
    :cond_1f
    and-int/lit8 v1, p15, 0x8

    .line 368
    if-eqz v1, :cond_20

    .line 370
    and-int v0, v0, v19

    .line 372
    :cond_20
    and-int/lit8 v1, p15, 0x10

    .line 374
    if-eqz v1, :cond_21

    .line 376
    and-int v0, v0, v16

    .line 378
    :cond_21
    and-int/lit8 v1, p15, 0x20

    .line 380
    if-eqz v1, :cond_22

    .line 382
    and-int/2addr v0, v2

    .line 383
    :cond_22
    move-object v1, v5

    .line 384
    move-wide v2, v6

    .line 385
    move v6, v9

    .line 386
    move-object v4, v10

    .line 387
    move-wide v9, v13

    .line 388
    move-wide/from16 v7, p8

    .line 390
    :goto_17
    move v5, v0

    .line 391
    move/from16 v0, p11

    .line 393
    goto/16 :goto_20

    .line 395
    :cond_23
    :goto_18
    if-eqz v4, :cond_24

    .line 397
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 399
    goto :goto_19

    .line 400
    :cond_24
    move-object v1, v5

    .line 401
    :goto_19
    and-int/lit8 v4, p15, 0x2

    .line 403
    if-eqz v4, :cond_25

    .line 405
    sget-object v4, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 407
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 410
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 413
    move-result-wide v4

    .line 414
    and-int/lit16 v0, v0, -0x381

    .line 416
    goto :goto_1a

    .line 417
    :cond_25
    move-wide v4, v6

    .line 418
    :goto_1a
    if-eqz v8, :cond_26

    .line 420
    sget-object v6, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 422
    invoke-virtual {v6}, Landroidx/compose/material3/v80;->j()F

    .line 425
    move-result v6

    .line 426
    goto :goto_1b

    .line 427
    :cond_26
    move v6, v9

    .line 428
    :goto_1b
    and-int/lit8 v7, p15, 0x8

    .line 430
    const/4 v8, 0x6

    .line 431
    if-eqz v7, :cond_27

    .line 433
    sget-object v7, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 435
    invoke-virtual {v7, v12, v8}, Landroidx/compose/material3/v80;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 438
    move-result-object v7

    .line 439
    and-int v0, v0, v19

    .line 441
    goto :goto_1c

    .line 442
    :cond_27
    move-object v7, v10

    .line 443
    :goto_1c
    and-int/lit8 v9, p15, 0x10

    .line 445
    if-eqz v9, :cond_28

    .line 447
    sget-object v9, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 449
    invoke-virtual {v9, v12, v8}, Landroidx/compose/material3/v80;->i(Landroidx/compose/runtime/h0;I)J

    .line 452
    move-result-wide v9

    .line 453
    and-int v0, v0, v16

    .line 455
    goto :goto_1d

    .line 456
    :cond_28
    move-wide v9, v13

    .line 457
    :goto_1d
    and-int/lit8 v13, p15, 0x20

    .line 459
    if-eqz v13, :cond_29

    .line 461
    sget-object v13, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 463
    invoke-virtual {v13, v12, v8}, Landroidx/compose/material3/v80;->g(Landroidx/compose/runtime/h0;I)J

    .line 466
    move-result-wide v13

    .line 467
    and-int/2addr v0, v2

    .line 468
    goto :goto_1e

    .line 469
    :cond_29
    move-wide/from16 v13, p8

    .line 471
    :goto_1e
    if-eqz v17, :cond_2a

    .line 473
    int-to-float v2, v3

    .line 474
    goto :goto_1f

    .line 475
    :cond_2a
    move v2, v11

    .line 476
    :goto_1f
    if-eqz v18, :cond_2b

    .line 478
    int-to-float v3, v3

    .line 479
    move v11, v2

    .line 480
    move-wide/from16 v20, v4

    .line 482
    move v5, v0

    .line 483
    move v0, v3

    .line 484
    move-wide/from16 v2, v20

    .line 486
    move-object v4, v7

    .line 487
    move-wide v7, v13

    .line 488
    goto :goto_20

    .line 489
    :cond_2b
    move v11, v2

    .line 490
    move-wide v2, v4

    .line 491
    move-object v4, v7

    .line 492
    move-wide v7, v13

    .line 493
    goto :goto_17

    .line 494
    :goto_20
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->i0()V

    .line 497
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 500
    move-result v13

    .line 501
    if-eqz v13, :cond_2c

    .line 503
    const/4 v13, -0x1

    .line 504
    const-string v14, "androidx.compose.material3.PlainTooltipAndroid (Tooltip.android.kt:104)"

    .line 506
    move/from16 p1, v0

    .line 508
    const v0, 0x56d63fbc

    .line 511
    invoke-static {v0, v5, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 514
    goto :goto_21

    .line 515
    :cond_2c
    move/from16 p1, v0

    .line 517
    :goto_21
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 519
    invoke-virtual {v0, v2, v3}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 522
    move-result-object v0

    .line 523
    const v13, 0x7ffffc7e

    .line 526
    and-int/2addr v13, v5

    .line 527
    const/4 v14, 0x0

    .line 528
    move-wide/from16 v16, v2

    .line 530
    move v3, v6

    .line 531
    move-wide v5, v9

    .line 532
    move v9, v11

    .line 533
    move/from16 v10, p1

    .line 535
    move-object/from16 v11, p12

    .line 537
    move-object v2, v0

    .line 538
    move-object/from16 v0, p0

    .line 540
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 543
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 546
    move-result v0

    .line 547
    if-eqz v0, :cond_2d

    .line 549
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 552
    :cond_2d
    move-object v2, v1

    .line 553
    move v11, v9

    .line 554
    move-object v0, v12

    .line 555
    move v12, v10

    .line 556
    move-wide v9, v7

    .line 557
    move-wide v7, v5

    .line 558
    move v5, v3

    .line 559
    move-object v6, v4

    .line 560
    move-wide/from16 v3, v16

    .line 562
    goto :goto_22

    .line 563
    :cond_2e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 566
    move-object v2, v5

    .line 567
    move-wide v3, v6

    .line 568
    move v5, v9

    .line 569
    move-object v6, v10

    .line 570
    move-object v0, v12

    .line 571
    move-wide v7, v13

    .line 572
    move-wide/from16 v9, p8

    .line 574
    move/from16 v12, p11

    .line 576
    :goto_22
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 579
    move-result-object v16

    .line 580
    if-eqz v16, :cond_2f

    .line 582
    new-instance v0, Landroidx/compose/material3/t90;

    .line 584
    move-object/from16 v1, p0

    .line 586
    move-object/from16 v13, p12

    .line 588
    move v14, v15

    .line 589
    move/from16 v15, p15

    .line 591
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/t90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V

    .line 594
    move-object/from16 v1, v16

    .line 596
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 598
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 601
    :cond_2f
    return-void
.end method

.method public static final f(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use overload with maxWidth parameter."
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "PlainTooltip"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v15, p13

    .line 5
    move/from16 v0, p14

    .line 7
    const v2, 0x7e0ee086

    .line 10
    move-object/from16 v3, p12

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v0

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v4, v0, 0x1

    .line 51
    if-eqz v4, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v5, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v5, v15, 0x30

    .line 60
    if-nez v5, :cond_4

    .line 62
    move-object/from16 v5, p1

    .line 64
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_6

    .line 70
    const/16 v6, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v6, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v6

    .line 76
    :goto_4
    and-int/lit16 v6, v15, 0x180

    .line 78
    if-nez v6, :cond_9

    .line 80
    and-int/lit8 v6, v0, 0x2

    .line 82
    if-nez v6, :cond_7

    .line 84
    move-wide/from16 v6, p2

    .line 86
    invoke-interface {v12, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_8

    .line 92
    const/16 v8, 0x100

    .line 94
    goto :goto_5

    .line 95
    :cond_7
    move-wide/from16 v6, p2

    .line 97
    :cond_8
    const/16 v8, 0x80

    .line 99
    :goto_5
    or-int/2addr v3, v8

    .line 100
    goto :goto_6

    .line 101
    :cond_9
    move-wide/from16 v6, p2

    .line 103
    :goto_6
    and-int/lit16 v8, v15, 0xc00

    .line 105
    if-nez v8, :cond_c

    .line 107
    and-int/lit8 v8, v0, 0x4

    .line 109
    if-nez v8, :cond_a

    .line 111
    move-object/from16 v8, p4

    .line 113
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_b

    .line 119
    const/16 v9, 0x800

    .line 121
    goto :goto_7

    .line 122
    :cond_a
    move-object/from16 v8, p4

    .line 124
    :cond_b
    const/16 v9, 0x400

    .line 126
    :goto_7
    or-int/2addr v3, v9

    .line 127
    goto :goto_8

    .line 128
    :cond_c
    move-object/from16 v8, p4

    .line 130
    :goto_8
    and-int/lit16 v9, v15, 0x6000

    .line 132
    if-nez v9, :cond_f

    .line 134
    and-int/lit8 v9, v0, 0x8

    .line 136
    if-nez v9, :cond_d

    .line 138
    move-wide/from16 v9, p5

    .line 140
    invoke-interface {v12, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_e

    .line 146
    const/16 v11, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move-wide/from16 v9, p5

    .line 151
    :cond_e
    const/16 v11, 0x2000

    .line 153
    :goto_9
    or-int/2addr v3, v11

    .line 154
    goto :goto_a

    .line 155
    :cond_f
    move-wide/from16 v9, p5

    .line 157
    :goto_a
    const/high16 v11, 0x30000

    .line 159
    and-int/2addr v11, v15

    .line 160
    if-nez v11, :cond_11

    .line 162
    and-int/lit8 v11, v0, 0x10

    .line 164
    move-wide/from16 v13, p7

    .line 166
    if-nez v11, :cond_10

    .line 168
    invoke-interface {v12, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_10

    .line 174
    const/high16 v11, 0x20000

    .line 176
    goto :goto_b

    .line 177
    :cond_10
    const/high16 v11, 0x10000

    .line 179
    :goto_b
    or-int/2addr v3, v11

    .line 180
    goto :goto_c

    .line 181
    :cond_11
    move-wide/from16 v13, p7

    .line 183
    :goto_c
    and-int/lit8 v11, v0, 0x20

    .line 185
    const/high16 v16, 0x180000

    .line 187
    if-eqz v11, :cond_12

    .line 189
    or-int v3, v3, v16

    .line 191
    move/from16 v2, p9

    .line 193
    goto :goto_e

    .line 194
    :cond_12
    and-int v16, v15, v16

    .line 196
    move/from16 v2, p9

    .line 198
    if-nez v16, :cond_14

    .line 200
    invoke-interface {v12, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 203
    move-result v17

    .line 204
    if-eqz v17, :cond_13

    .line 206
    const/high16 v17, 0x100000

    .line 208
    goto :goto_d

    .line 209
    :cond_13
    const/high16 v17, 0x80000

    .line 211
    :goto_d
    or-int v3, v3, v17

    .line 213
    :cond_14
    :goto_e
    and-int/lit8 v17, v0, 0x40

    .line 215
    const/high16 v18, 0xc00000

    .line 217
    if-eqz v17, :cond_15

    .line 219
    or-int v3, v3, v18

    .line 221
    move/from16 v1, p10

    .line 223
    goto :goto_10

    .line 224
    :cond_15
    and-int v18, v15, v18

    .line 226
    move/from16 v1, p10

    .line 228
    if-nez v18, :cond_17

    .line 230
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 233
    move-result v18

    .line 234
    if-eqz v18, :cond_16

    .line 236
    const/high16 v18, 0x800000

    .line 238
    goto :goto_f

    .line 239
    :cond_16
    const/high16 v18, 0x400000

    .line 241
    :goto_f
    or-int v3, v3, v18

    .line 243
    :cond_17
    :goto_10
    and-int/lit16 v1, v0, 0x80

    .line 245
    const/high16 v18, 0x6000000

    .line 247
    if-eqz v1, :cond_19

    .line 249
    or-int v3, v3, v18

    .line 251
    :cond_18
    move-object/from16 v1, p11

    .line 253
    goto :goto_12

    .line 254
    :cond_19
    and-int v1, v15, v18

    .line 256
    if-nez v1, :cond_18

    .line 258
    move-object/from16 v1, p11

    .line 260
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 263
    move-result v18

    .line 264
    if-eqz v18, :cond_1a

    .line 266
    const/high16 v18, 0x4000000

    .line 268
    goto :goto_11

    .line 269
    :cond_1a
    const/high16 v18, 0x2000000

    .line 271
    :goto_11
    or-int v3, v3, v18

    .line 273
    :goto_12
    const v18, 0x2492493

    .line 276
    and-int v0, v3, v18

    .line 278
    const v1, 0x2492492

    .line 281
    const/4 v2, 0x0

    .line 282
    if-eq v0, v1, :cond_1b

    .line 284
    const/4 v0, 0x1

    .line 285
    goto :goto_13

    .line 286
    :cond_1b
    move v0, v2

    .line 287
    :goto_13
    and-int/lit8 v1, v3, 0x1

    .line 289
    invoke-interface {v12, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_2b

    .line 295
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u0()V

    .line 298
    and-int/lit8 v0, v15, 0x1

    .line 300
    const v1, -0x70001

    .line 303
    const v18, -0xe001

    .line 306
    if-eqz v0, :cond_21

    .line 308
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->H()Z

    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_1c

    .line 314
    goto :goto_14

    .line 315
    :cond_1c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 318
    and-int/lit8 v0, p14, 0x2

    .line 320
    if-eqz v0, :cond_1d

    .line 322
    and-int/lit16 v3, v3, -0x381

    .line 324
    :cond_1d
    and-int/lit8 v0, p14, 0x4

    .line 326
    if-eqz v0, :cond_1e

    .line 328
    and-int/lit16 v3, v3, -0x1c01

    .line 330
    :cond_1e
    and-int/lit8 v0, p14, 0x8

    .line 332
    if-eqz v0, :cond_1f

    .line 334
    and-int v3, v3, v18

    .line 336
    :cond_1f
    and-int/lit8 v0, p14, 0x10

    .line 338
    if-eqz v0, :cond_20

    .line 340
    and-int/2addr v3, v1

    .line 341
    :cond_20
    move v0, v3

    .line 342
    move-object v1, v5

    .line 343
    move-wide v2, v6

    .line 344
    move-object v4, v8

    .line 345
    move-wide v5, v9

    .line 346
    move-wide v7, v13

    .line 347
    move/from16 v9, p9

    .line 349
    move/from16 v10, p10

    .line 351
    goto/16 :goto_17

    .line 353
    :cond_21
    :goto_14
    if-eqz v4, :cond_22

    .line 355
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 357
    move-object v5, v0

    .line 358
    :cond_22
    and-int/lit8 v0, p14, 0x2

    .line 360
    if-eqz v0, :cond_23

    .line 362
    sget-object v0, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 364
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 370
    move-result-wide v6

    .line 371
    and-int/lit16 v3, v3, -0x381

    .line 373
    :cond_23
    and-int/lit8 v0, p14, 0x4

    .line 375
    const/4 v4, 0x6

    .line 376
    if-eqz v0, :cond_24

    .line 378
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 380
    invoke-virtual {v0, v12, v4}, Landroidx/compose/material3/v80;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 383
    move-result-object v0

    .line 384
    and-int/lit16 v3, v3, -0x1c01

    .line 386
    move-object v8, v0

    .line 387
    :cond_24
    and-int/lit8 v0, p14, 0x8

    .line 389
    if-eqz v0, :cond_25

    .line 391
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 393
    invoke-virtual {v0, v12, v4}, Landroidx/compose/material3/v80;->i(Landroidx/compose/runtime/h0;I)J

    .line 396
    move-result-wide v9

    .line 397
    and-int v3, v3, v18

    .line 399
    :cond_25
    and-int/lit8 v0, p14, 0x10

    .line 401
    if-eqz v0, :cond_26

    .line 403
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 405
    invoke-virtual {v0, v12, v4}, Landroidx/compose/material3/v80;->g(Landroidx/compose/runtime/h0;I)J

    .line 408
    move-result-wide v13

    .line 409
    and-int v0, v3, v1

    .line 411
    move v3, v0

    .line 412
    :cond_26
    if-eqz v11, :cond_27

    .line 414
    int-to-float v0, v2

    .line 415
    goto :goto_15

    .line 416
    :cond_27
    move/from16 v0, p9

    .line 418
    :goto_15
    if-eqz v17, :cond_28

    .line 420
    int-to-float v1, v2

    .line 421
    move-object v4, v8

    .line 422
    move-wide/from16 v19, v9

    .line 424
    move v9, v0

    .line 425
    move v10, v1

    .line 426
    move v0, v3

    .line 427
    move-object v1, v5

    .line 428
    :goto_16
    move-wide v2, v6

    .line 429
    move-wide/from16 v5, v19

    .line 431
    move-wide v7, v13

    .line 432
    goto :goto_17

    .line 433
    :cond_28
    move-object v1, v5

    .line 434
    move-object v4, v8

    .line 435
    move-wide/from16 v19, v9

    .line 437
    move/from16 v10, p10

    .line 439
    move v9, v0

    .line 440
    move v0, v3

    .line 441
    goto :goto_16

    .line 442
    :goto_17
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->i0()V

    .line 445
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 448
    move-result v11

    .line 449
    if-eqz v11, :cond_29

    .line 451
    const/4 v11, -0x1

    .line 452
    const-string v13, "androidx.compose.material3.PlainTooltipAndroid (Tooltip.android.kt:61)"

    .line 454
    const v14, 0x7e0ee086

    .line 457
    invoke-static {v14, v0, v11, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 460
    :cond_29
    sget-object v11, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 462
    move-wide v13, v2

    .line 463
    invoke-virtual {v11, v13, v14}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 466
    move-result-object v2

    .line 467
    invoke-virtual {v11}, Landroidx/compose/material3/v80;->j()F

    .line 470
    move-result v3

    .line 471
    and-int/lit8 v11, v0, 0xe

    .line 473
    or-int/lit16 v11, v11, 0xc00

    .line 475
    and-int/lit8 v16, v0, 0x70

    .line 477
    or-int v11, v11, v16

    .line 479
    shl-int/lit8 v0, v0, 0x3

    .line 481
    const v16, 0xe000

    .line 484
    and-int v16, v0, v16

    .line 486
    or-int v11, v11, v16

    .line 488
    const/high16 v16, 0x70000

    .line 490
    and-int v16, v0, v16

    .line 492
    or-int v11, v11, v16

    .line 494
    const/high16 v16, 0x380000

    .line 496
    and-int v16, v0, v16

    .line 498
    or-int v11, v11, v16

    .line 500
    const/high16 v16, 0x1c00000

    .line 502
    and-int v16, v0, v16

    .line 504
    or-int v11, v11, v16

    .line 506
    const/high16 v16, 0xe000000

    .line 508
    and-int v16, v0, v16

    .line 510
    or-int v11, v11, v16

    .line 512
    const/high16 v16, 0x70000000

    .line 514
    and-int v0, v0, v16

    .line 516
    or-int/2addr v0, v11

    .line 517
    move-wide/from16 v16, v13

    .line 519
    const/4 v14, 0x0

    .line 520
    move-object/from16 v11, p11

    .line 522
    move v13, v0

    .line 523
    move-object/from16 v0, p0

    .line 525
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 528
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 531
    move-result v0

    .line 532
    if-eqz v0, :cond_2a

    .line 534
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 537
    :cond_2a
    move-object v2, v1

    .line 538
    move v11, v10

    .line 539
    move v10, v9

    .line 540
    move-wide v8, v7

    .line 541
    move-wide v6, v5

    .line 542
    move-object v5, v4

    .line 543
    move-wide/from16 v3, v16

    .line 545
    goto :goto_18

    .line 546
    :cond_2b
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 549
    move/from16 v11, p10

    .line 551
    move-object v2, v5

    .line 552
    move-wide v3, v6

    .line 553
    move-object v5, v8

    .line 554
    move-wide v6, v9

    .line 555
    move-wide v8, v13

    .line 556
    move/from16 v10, p9

    .line 558
    :goto_18
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 561
    move-result-object v16

    .line 562
    if-eqz v16, :cond_2c

    .line 564
    new-instance v0, Landroidx/compose/material3/s90;

    .line 566
    move-object/from16 v1, p0

    .line 568
    move-object/from16 v12, p11

    .line 570
    move/from16 v14, p14

    .line 572
    move v13, v15

    .line 573
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/s90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V

    .line 576
    move-object/from16 v1, v16

    .line 578
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 580
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 583
    :cond_2c
    return-void
.end method

.method private static final g(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide/from16 v3, p2

    .line 13
    move-object/from16 v5, p4

    .line 15
    move-wide/from16 v6, p5

    .line 17
    move-wide/from16 v8, p7

    .line 19
    move/from16 v10, p9

    .line 21
    move/from16 v11, p10

    .line 23
    move-object/from16 v12, p11

    .line 25
    move/from16 v15, p13

    .line 27
    move-object/from16 v13, p14

    .line 29
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/u90;->f(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object v0
.end method

.method private static final h(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p13, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v15

    .line 7
    move-object/from16 v1, p0

    .line 9
    move-object/from16 v2, p1

    .line 11
    move-wide/from16 v3, p2

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move-wide/from16 v7, p6

    .line 19
    move-wide/from16 v9, p8

    .line 21
    move/from16 v11, p10

    .line 23
    move/from16 v12, p11

    .line 25
    move-object/from16 v13, p12

    .line 27
    move/from16 v16, p14

    .line 29
    move-object/from16 v14, p15

    .line 31
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/u90;->e(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object v0
.end method

.method public static final i(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 25
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility."
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "RichTooltip"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v15, p13

    .line 5
    move/from16 v1, p15

    .line 7
    const v2, -0x35ff8679

    .line 10
    move-object/from16 v3, p12

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v11

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v6, v1, 0x1

    .line 51
    if-eqz v6, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v7, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v7, v15, 0x30

    .line 60
    if-nez v7, :cond_4

    .line 62
    move-object/from16 v7, p1

    .line 64
    invoke-interface {v11, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_6

    .line 70
    const/16 v8, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v8, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v8

    .line 76
    :goto_4
    and-int/lit8 v8, v1, 0x2

    .line 78
    if-eqz v8, :cond_8

    .line 80
    or-int/lit16 v3, v3, 0x180

    .line 82
    :cond_7
    move-object/from16 v9, p2

    .line 84
    goto :goto_6

    .line 85
    :cond_8
    and-int/lit16 v9, v15, 0x180

    .line 87
    if-nez v9, :cond_7

    .line 89
    move-object/from16 v9, p2

    .line 91
    invoke-interface {v11, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_9

    .line 97
    const/16 v10, 0x100

    .line 99
    goto :goto_5

    .line 100
    :cond_9
    const/16 v10, 0x80

    .line 102
    :goto_5
    or-int/2addr v3, v10

    .line 103
    :goto_6
    and-int/lit8 v10, v1, 0x4

    .line 105
    if-eqz v10, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move-object/from16 v12, p3

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v12, v15, 0xc00

    .line 114
    if-nez v12, :cond_a

    .line 116
    move-object/from16 v12, p3

    .line 118
    invoke-interface {v11, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_c

    .line 124
    const/16 v13, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v13, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v13

    .line 130
    :goto_8
    and-int/lit16 v13, v15, 0x6000

    .line 132
    if-nez v13, :cond_f

    .line 134
    and-int/lit8 v13, v1, 0x8

    .line 136
    if-nez v13, :cond_d

    .line 138
    move-wide/from16 v13, p4

    .line 140
    invoke-interface {v11, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 143
    move-result v16

    .line 144
    if-eqz v16, :cond_e

    .line 146
    const/16 v16, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move-wide/from16 v13, p4

    .line 151
    :cond_e
    const/16 v16, 0x2000

    .line 153
    :goto_9
    or-int v3, v3, v16

    .line 155
    goto :goto_a

    .line 156
    :cond_f
    move-wide/from16 v13, p4

    .line 158
    :goto_a
    and-int/lit8 v16, v1, 0x10

    .line 160
    const/high16 v17, 0x30000

    .line 162
    if-eqz v16, :cond_10

    .line 164
    or-int v3, v3, v17

    .line 166
    move/from16 v4, p6

    .line 168
    goto :goto_c

    .line 169
    :cond_10
    and-int v17, v15, v17

    .line 171
    move/from16 v4, p6

    .line 173
    if-nez v17, :cond_12

    .line 175
    invoke-interface {v11, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 178
    move-result v17

    .line 179
    if-eqz v17, :cond_11

    .line 181
    const/high16 v17, 0x20000

    .line 183
    goto :goto_b

    .line 184
    :cond_11
    const/high16 v17, 0x10000

    .line 186
    :goto_b
    or-int v3, v3, v17

    .line 188
    :cond_12
    :goto_c
    const/high16 v17, 0x180000

    .line 190
    and-int v17, v15, v17

    .line 192
    if-nez v17, :cond_14

    .line 194
    and-int/lit8 v17, v1, 0x20

    .line 196
    move-object/from16 v2, p7

    .line 198
    if-nez v17, :cond_13

    .line 200
    invoke-interface {v11, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v18

    .line 204
    if-eqz v18, :cond_13

    .line 206
    const/high16 v18, 0x100000

    .line 208
    goto :goto_d

    .line 209
    :cond_13
    const/high16 v18, 0x80000

    .line 211
    :goto_d
    or-int v3, v3, v18

    .line 213
    goto :goto_e

    .line 214
    :cond_14
    move-object/from16 v2, p7

    .line 216
    :goto_e
    const/high16 v18, 0xc00000

    .line 218
    and-int v18, v15, v18

    .line 220
    if-nez v18, :cond_16

    .line 222
    and-int/lit8 v18, v1, 0x40

    .line 224
    move-object/from16 v5, p8

    .line 226
    if-nez v18, :cond_15

    .line 228
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 231
    move-result v19

    .line 232
    if-eqz v19, :cond_15

    .line 234
    const/high16 v19, 0x800000

    .line 236
    goto :goto_f

    .line 237
    :cond_15
    const/high16 v19, 0x400000

    .line 239
    :goto_f
    or-int v3, v3, v19

    .line 241
    goto :goto_10

    .line 242
    :cond_16
    move-object/from16 v5, p8

    .line 244
    :goto_10
    and-int/lit16 v0, v1, 0x80

    .line 246
    const/high16 v19, 0x6000000

    .line 248
    if-eqz v0, :cond_18

    .line 250
    or-int v3, v3, v19

    .line 252
    :cond_17
    move/from16 v19, v0

    .line 254
    move/from16 v0, p9

    .line 256
    goto :goto_12

    .line 257
    :cond_18
    and-int v19, v15, v19

    .line 259
    if-nez v19, :cond_17

    .line 261
    move/from16 v19, v0

    .line 263
    move/from16 v0, p9

    .line 265
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 268
    move-result v20

    .line 269
    if-eqz v20, :cond_19

    .line 271
    const/high16 v20, 0x4000000

    .line 273
    goto :goto_11

    .line 274
    :cond_19
    const/high16 v20, 0x2000000

    .line 276
    :goto_11
    or-int v3, v3, v20

    .line 278
    :goto_12
    and-int/lit16 v0, v1, 0x100

    .line 280
    const/high16 v20, 0x30000000

    .line 282
    if-eqz v0, :cond_1b

    .line 284
    or-int v3, v3, v20

    .line 286
    :cond_1a
    move/from16 v20, v0

    .line 288
    move/from16 v0, p10

    .line 290
    goto :goto_14

    .line 291
    :cond_1b
    and-int v20, v15, v20

    .line 293
    if-nez v20, :cond_1a

    .line 295
    move/from16 v20, v0

    .line 297
    move/from16 v0, p10

    .line 299
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 302
    move-result v21

    .line 303
    if-eqz v21, :cond_1c

    .line 305
    const/high16 v21, 0x20000000

    .line 307
    goto :goto_13

    .line 308
    :cond_1c
    const/high16 v21, 0x10000000

    .line 310
    :goto_13
    or-int v3, v3, v21

    .line 312
    :goto_14
    and-int/lit16 v0, v1, 0x200

    .line 314
    if-eqz v0, :cond_1d

    .line 316
    or-int/lit8 v0, p14, 0x6

    .line 318
    goto :goto_16

    .line 319
    :cond_1d
    and-int/lit8 v0, p14, 0x6

    .line 321
    if-nez v0, :cond_1f

    .line 323
    move-object/from16 v0, p11

    .line 325
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 328
    move-result v21

    .line 329
    if-eqz v21, :cond_1e

    .line 331
    const/16 v21, 0x4

    .line 333
    goto :goto_15

    .line 334
    :cond_1e
    const/16 v21, 0x2

    .line 336
    :goto_15
    or-int v21, p14, v21

    .line 338
    move/from16 v0, v21

    .line 340
    goto :goto_16

    .line 341
    :cond_1f
    move-object/from16 v0, p11

    .line 343
    move/from16 v0, p14

    .line 345
    :goto_16
    const v21, 0x12492493

    .line 348
    and-int v1, v3, v21

    .line 350
    const v2, 0x12492492

    .line 353
    if-ne v1, v2, :cond_21

    .line 355
    and-int/lit8 v1, v0, 0x3

    .line 357
    const/4 v2, 0x2

    .line 358
    if-eq v1, v2, :cond_20

    .line 360
    goto :goto_17

    .line 361
    :cond_20
    const/4 v1, 0x0

    .line 362
    goto :goto_18

    .line 363
    :cond_21
    :goto_17
    const/4 v1, 0x1

    .line 364
    :goto_18
    and-int/lit8 v2, v3, 0x1

    .line 366
    invoke-interface {v11, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_32

    .line 372
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->u0()V

    .line 375
    and-int/lit8 v1, v15, 0x1

    .line 377
    const v2, -0x1c00001

    .line 380
    const v18, -0x380001

    .line 383
    const v21, -0xe001

    .line 386
    if-eqz v1, :cond_26

    .line 388
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->H()Z

    .line 391
    move-result v1

    .line 392
    if-eqz v1, :cond_22

    .line 394
    goto :goto_19

    .line 395
    :cond_22
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 398
    and-int/lit8 v1, p15, 0x8

    .line 400
    if-eqz v1, :cond_23

    .line 402
    and-int v3, v3, v21

    .line 404
    :cond_23
    and-int/lit8 v1, p15, 0x20

    .line 406
    if-eqz v1, :cond_24

    .line 408
    and-int v3, v3, v18

    .line 410
    :cond_24
    and-int/lit8 v1, p15, 0x40

    .line 412
    if-eqz v1, :cond_25

    .line 414
    and-int/2addr v3, v2

    .line 415
    :cond_25
    move-object v1, v12

    .line 416
    move v12, v3

    .line 417
    move-object v3, v1

    .line 418
    move-object/from16 v10, p7

    .line 420
    move/from16 v8, p9

    .line 422
    move v6, v4

    .line 423
    move-object v1, v7

    .line 424
    move-object v2, v9

    .line 425
    move/from16 v9, p10

    .line 427
    move-object v7, v5

    .line 428
    move-wide v4, v13

    .line 429
    goto/16 :goto_1f

    .line 431
    :cond_26
    :goto_19
    if-eqz v6, :cond_27

    .line 433
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 435
    goto :goto_1a

    .line 436
    :cond_27
    move-object v1, v7

    .line 437
    :goto_1a
    const/4 v6, 0x0

    .line 438
    if-eqz v8, :cond_28

    .line 440
    move-object v9, v6

    .line 441
    :cond_28
    if-eqz v10, :cond_29

    .line 443
    goto :goto_1b

    .line 444
    :cond_29
    move-object v6, v12

    .line 445
    :goto_1b
    and-int/lit8 v7, p15, 0x8

    .line 447
    if-eqz v7, :cond_2a

    .line 449
    sget-object v7, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 451
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 454
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 457
    move-result-wide v7

    .line 458
    and-int v3, v3, v21

    .line 460
    goto :goto_1c

    .line 461
    :cond_2a
    move-wide v7, v13

    .line 462
    :goto_1c
    if-eqz v16, :cond_2b

    .line 464
    sget-object v4, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 466
    invoke-virtual {v4}, Landroidx/compose/material3/v80;->l()F

    .line 469
    move-result v4

    .line 470
    :cond_2b
    and-int/lit8 v10, p15, 0x20

    .line 472
    const/4 v12, 0x6

    .line 473
    if-eqz v10, :cond_2c

    .line 475
    sget-object v10, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 477
    invoke-virtual {v10, v11, v12}, Landroidx/compose/material3/v80;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 480
    move-result-object v10

    .line 481
    and-int v3, v3, v18

    .line 483
    goto :goto_1d

    .line 484
    :cond_2c
    move-object/from16 v10, p7

    .line 486
    :goto_1d
    and-int/lit8 v13, p15, 0x40

    .line 488
    if-eqz v13, :cond_2d

    .line 490
    sget-object v5, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 492
    invoke-virtual {v5, v11, v12}, Landroidx/compose/material3/v80;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;

    .line 495
    move-result-object v5

    .line 496
    and-int/2addr v2, v3

    .line 497
    move v3, v2

    .line 498
    :cond_2d
    if-eqz v19, :cond_2e

    .line 500
    sget-object v2, Lc0/e0;->a:Lc0/e0;

    .line 502
    invoke-virtual {v2}, Lc0/e0;->a()F

    .line 505
    move-result v2

    .line 506
    goto :goto_1e

    .line 507
    :cond_2e
    move/from16 v2, p9

    .line 509
    :goto_1e
    if-eqz v20, :cond_2f

    .line 511
    sget-object v12, Lc0/e2;->a:Lc0/e2;

    .line 513
    invoke-virtual {v12}, Lc0/e2;->g()F

    .line 516
    move-result v12

    .line 517
    move-wide/from16 v22, v7

    .line 519
    move v8, v2

    .line 520
    move-object v7, v5

    .line 521
    move-object v2, v9

    .line 522
    move v9, v12

    .line 523
    move v12, v3

    .line 524
    move-object v3, v6

    .line 525
    move v6, v4

    .line 526
    move-wide/from16 v4, v22

    .line 528
    goto :goto_1f

    .line 529
    :cond_2f
    move v12, v3

    .line 530
    move-object v3, v6

    .line 531
    move v6, v4

    .line 532
    move-object/from16 v22, v9

    .line 534
    move/from16 v9, p10

    .line 536
    move-wide/from16 v23, v7

    .line 538
    move v8, v2

    .line 539
    move-object v7, v5

    .line 540
    move-wide/from16 v4, v23

    .line 542
    move-object/from16 v2, v22

    .line 544
    :goto_1f
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->i0()V

    .line 547
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 550
    move-result v13

    .line 551
    if-eqz v13, :cond_30

    .line 553
    const-string v13, "androidx.compose.material3.RichTooltipAndroid (Tooltip.android.kt:201)"

    .line 555
    const v14, -0x35ff8679

    .line 558
    invoke-static {v14, v12, v0, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 561
    :cond_30
    sget-object v13, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 563
    invoke-virtual {v13, v4, v5}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 566
    move-result-object v13

    .line 567
    const v14, 0x7fff1ffe

    .line 570
    and-int/2addr v12, v14

    .line 571
    and-int/lit8 v0, v0, 0xe

    .line 573
    const/4 v14, 0x0

    .line 574
    move-wide/from16 v16, v4

    .line 576
    move v5, v6

    .line 577
    move-object v6, v10

    .line 578
    move-object v4, v13

    .line 579
    move-object/from16 v10, p11

    .line 581
    move v13, v0

    .line 582
    move-object/from16 v0, p0

    .line 584
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->r(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 587
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 590
    move-result v0

    .line 591
    if-eqz v0, :cond_31

    .line 593
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 596
    :cond_31
    move-object v4, v3

    .line 597
    move v10, v8

    .line 598
    move-object v0, v11

    .line 599
    move-object v3, v2

    .line 600
    move-object v8, v6

    .line 601
    move v11, v9

    .line 602
    move-object v2, v1

    .line 603
    move-object v9, v7

    .line 604
    move v7, v5

    .line 605
    move-wide/from16 v5, v16

    .line 607
    goto :goto_20

    .line 608
    :cond_32
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 611
    move-object/from16 v8, p7

    .line 613
    move/from16 v10, p9

    .line 615
    move-object v2, v7

    .line 616
    move-object v3, v9

    .line 617
    move-object v0, v11

    .line 618
    move/from16 v11, p10

    .line 620
    move v7, v4

    .line 621
    move-object v9, v5

    .line 622
    move-object v4, v12

    .line 623
    move-wide v5, v13

    .line 624
    :goto_20
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 627
    move-result-object v16

    .line 628
    if-eqz v16, :cond_33

    .line 630
    new-instance v0, Landroidx/compose/material3/q90;

    .line 632
    move-object/from16 v1, p0

    .line 634
    move-object/from16 v12, p11

    .line 636
    move/from16 v14, p14

    .line 638
    move v13, v15

    .line 639
    move/from16 v15, p15

    .line 641
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/q90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;III)V

    .line 644
    move-object/from16 v1, v16

    .line 646
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 648
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 651
    :cond_33
    return-void
.end method

.method public static final j(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use overload with maxWidth parameter."
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "RichTooltip"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v15, p12

    .line 5
    move/from16 v1, p13

    .line 7
    const v2, -0xe99014b

    .line 10
    move-object/from16 v3, p11

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v11

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v4, v1, 0x1

    .line 51
    if-eqz v4, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v5, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v5, v15, 0x30

    .line 60
    if-nez v5, :cond_4

    .line 62
    move-object/from16 v5, p1

    .line 64
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_6

    .line 70
    const/16 v6, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v6, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v6

    .line 76
    :goto_4
    and-int/lit8 v6, v1, 0x2

    .line 78
    if-eqz v6, :cond_8

    .line 80
    or-int/lit16 v3, v3, 0x180

    .line 82
    :cond_7
    move-object/from16 v7, p2

    .line 84
    goto :goto_6

    .line 85
    :cond_8
    and-int/lit16 v7, v15, 0x180

    .line 87
    if-nez v7, :cond_7

    .line 89
    move-object/from16 v7, p2

    .line 91
    invoke-interface {v11, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 94
    move-result v8

    .line 95
    if-eqz v8, :cond_9

    .line 97
    const/16 v8, 0x100

    .line 99
    goto :goto_5

    .line 100
    :cond_9
    const/16 v8, 0x80

    .line 102
    :goto_5
    or-int/2addr v3, v8

    .line 103
    :goto_6
    and-int/lit8 v8, v1, 0x4

    .line 105
    if-eqz v8, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move-object/from16 v9, p3

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v9, v15, 0xc00

    .line 114
    if-nez v9, :cond_a

    .line 116
    move-object/from16 v9, p3

    .line 118
    invoke-interface {v11, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_c

    .line 124
    const/16 v10, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v10, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v10

    .line 130
    :goto_8
    and-int/lit16 v10, v15, 0x6000

    .line 132
    if-nez v10, :cond_e

    .line 134
    and-int/lit8 v10, v1, 0x8

    .line 136
    move-wide/from16 v12, p4

    .line 138
    if-nez v10, :cond_d

    .line 140
    invoke-interface {v11, v12, v13}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 143
    move-result v10

    .line 144
    if-eqz v10, :cond_d

    .line 146
    const/16 v10, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    const/16 v10, 0x2000

    .line 151
    :goto_9
    or-int/2addr v3, v10

    .line 152
    goto :goto_a

    .line 153
    :cond_e
    move-wide/from16 v12, p4

    .line 155
    :goto_a
    const/high16 v10, 0x30000

    .line 157
    and-int v14, v15, v10

    .line 159
    if-nez v14, :cond_11

    .line 161
    and-int/lit8 v14, v1, 0x10

    .line 163
    if-nez v14, :cond_f

    .line 165
    move-object/from16 v14, p6

    .line 167
    invoke-interface {v11, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 170
    move-result v16

    .line 171
    if-eqz v16, :cond_10

    .line 173
    const/high16 v16, 0x20000

    .line 175
    goto :goto_b

    .line 176
    :cond_f
    move-object/from16 v14, p6

    .line 178
    :cond_10
    const/high16 v16, 0x10000

    .line 180
    :goto_b
    or-int v3, v3, v16

    .line 182
    goto :goto_c

    .line 183
    :cond_11
    move-object/from16 v14, p6

    .line 185
    :goto_c
    const/high16 v16, 0x180000

    .line 187
    and-int v16, v15, v16

    .line 189
    if-nez v16, :cond_13

    .line 191
    and-int/lit8 v16, v1, 0x20

    .line 193
    move/from16 p11, v10

    .line 195
    move-object/from16 v10, p7

    .line 197
    if-nez v16, :cond_12

    .line 199
    invoke-interface {v11, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 202
    move-result v16

    .line 203
    if-eqz v16, :cond_12

    .line 205
    const/high16 v16, 0x100000

    .line 207
    goto :goto_d

    .line 208
    :cond_12
    const/high16 v16, 0x80000

    .line 210
    :goto_d
    or-int v3, v3, v16

    .line 212
    goto :goto_e

    .line 213
    :cond_13
    move/from16 p11, v10

    .line 215
    move-object/from16 v10, p7

    .line 217
    :goto_e
    and-int/lit8 v16, v1, 0x40

    .line 219
    const/high16 v17, 0xc00000

    .line 221
    if-eqz v16, :cond_14

    .line 223
    or-int v3, v3, v17

    .line 225
    move/from16 v2, p8

    .line 227
    goto :goto_10

    .line 228
    :cond_14
    and-int v17, v15, v17

    .line 230
    move/from16 v2, p8

    .line 232
    if-nez v17, :cond_16

    .line 234
    invoke-interface {v11, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 237
    move-result v18

    .line 238
    if-eqz v18, :cond_15

    .line 240
    const/high16 v18, 0x800000

    .line 242
    goto :goto_f

    .line 243
    :cond_15
    const/high16 v18, 0x400000

    .line 245
    :goto_f
    or-int v3, v3, v18

    .line 247
    :cond_16
    :goto_10
    and-int/lit16 v0, v1, 0x80

    .line 249
    const/high16 v18, 0x6000000

    .line 251
    if-eqz v0, :cond_18

    .line 253
    or-int v3, v3, v18

    .line 255
    :cond_17
    move/from16 v18, v0

    .line 257
    move/from16 v0, p9

    .line 259
    goto :goto_12

    .line 260
    :cond_18
    and-int v18, v15, v18

    .line 262
    if-nez v18, :cond_17

    .line 264
    move/from16 v18, v0

    .line 266
    move/from16 v0, p9

    .line 268
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 271
    move-result v19

    .line 272
    if-eqz v19, :cond_19

    .line 274
    const/high16 v19, 0x4000000

    .line 276
    goto :goto_11

    .line 277
    :cond_19
    const/high16 v19, 0x2000000

    .line 279
    :goto_11
    or-int v3, v3, v19

    .line 281
    :goto_12
    and-int/lit16 v0, v1, 0x100

    .line 283
    const/high16 v19, 0x30000000

    .line 285
    if-eqz v0, :cond_1b

    .line 287
    or-int v3, v3, v19

    .line 289
    :cond_1a
    move-object/from16 v0, p10

    .line 291
    goto :goto_14

    .line 292
    :cond_1b
    and-int v0, v15, v19

    .line 294
    if-nez v0, :cond_1a

    .line 296
    move-object/from16 v0, p10

    .line 298
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 301
    move-result v19

    .line 302
    if-eqz v19, :cond_1c

    .line 304
    const/high16 v19, 0x20000000

    .line 306
    goto :goto_13

    .line 307
    :cond_1c
    const/high16 v19, 0x10000000

    .line 309
    :goto_13
    or-int v3, v3, v19

    .line 311
    :goto_14
    const v19, 0x12492493

    .line 314
    and-int v0, v3, v19

    .line 316
    const v1, 0x12492492

    .line 319
    if-eq v0, v1, :cond_1d

    .line 321
    const/4 v0, 0x1

    .line 322
    goto :goto_15

    .line 323
    :cond_1d
    const/4 v0, 0x0

    .line 324
    :goto_15
    and-int/lit8 v1, v3, 0x1

    .line 326
    invoke-interface {v11, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_2c

    .line 332
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->u0()V

    .line 335
    and-int/lit8 v0, v15, 0x1

    .line 337
    const v1, -0x380001

    .line 340
    const v19, -0x70001

    .line 343
    const v20, -0xe001

    .line 346
    if-eqz v0, :cond_22

    .line 348
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->H()Z

    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_1e

    .line 354
    goto :goto_16

    .line 355
    :cond_1e
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 358
    and-int/lit8 v0, p13, 0x8

    .line 360
    if-eqz v0, :cond_1f

    .line 362
    and-int v3, v3, v20

    .line 364
    :cond_1f
    and-int/lit8 v0, p13, 0x10

    .line 366
    if-eqz v0, :cond_20

    .line 368
    and-int v3, v3, v19

    .line 370
    :cond_20
    and-int/lit8 v0, p13, 0x20

    .line 372
    if-eqz v0, :cond_21

    .line 374
    and-int/2addr v3, v1

    .line 375
    :cond_21
    move v8, v2

    .line 376
    move v0, v3

    .line 377
    move-object v1, v5

    .line 378
    move-object v2, v7

    .line 379
    move-object v3, v9

    .line 380
    move-object v7, v10

    .line 381
    move-wide v4, v12

    .line 382
    move-object v6, v14

    .line 383
    move/from16 v9, p9

    .line 385
    goto :goto_17

    .line 386
    :cond_22
    :goto_16
    if-eqz v4, :cond_23

    .line 388
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 390
    move-object v5, v0

    .line 391
    :cond_23
    const/4 v0, 0x0

    .line 392
    if-eqz v6, :cond_24

    .line 394
    move-object v7, v0

    .line 395
    :cond_24
    if-eqz v8, :cond_25

    .line 397
    move-object v9, v0

    .line 398
    :cond_25
    and-int/lit8 v0, p13, 0x8

    .line 400
    if-eqz v0, :cond_26

    .line 402
    sget-object v0, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 404
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 410
    move-result-wide v12

    .line 411
    and-int v3, v3, v20

    .line 413
    :cond_26
    and-int/lit8 v0, p13, 0x10

    .line 415
    const/4 v4, 0x6

    .line 416
    if-eqz v0, :cond_27

    .line 418
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 420
    invoke-virtual {v0, v11, v4}, Landroidx/compose/material3/v80;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 423
    move-result-object v0

    .line 424
    and-int v3, v3, v19

    .line 426
    move-object v14, v0

    .line 427
    :cond_27
    and-int/lit8 v0, p13, 0x20

    .line 429
    if-eqz v0, :cond_28

    .line 431
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 433
    invoke-virtual {v0, v11, v4}, Landroidx/compose/material3/v80;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;

    .line 436
    move-result-object v0

    .line 437
    and-int/2addr v1, v3

    .line 438
    move-object v10, v0

    .line 439
    move v3, v1

    .line 440
    :cond_28
    if-eqz v16, :cond_29

    .line 442
    sget-object v0, Lc0/e0;->a:Lc0/e0;

    .line 444
    invoke-virtual {v0}, Lc0/e0;->a()F

    .line 447
    move-result v0

    .line 448
    move v2, v0

    .line 449
    :cond_29
    if-eqz v18, :cond_21

    .line 451
    sget-object v0, Lc0/e2;->a:Lc0/e2;

    .line 453
    invoke-virtual {v0}, Lc0/e2;->g()F

    .line 456
    move-result v0

    .line 457
    move-object v1, v9

    .line 458
    move v9, v0

    .line 459
    move v0, v3

    .line 460
    move-object v3, v1

    .line 461
    move v8, v2

    .line 462
    move-object v1, v5

    .line 463
    move-object v2, v7

    .line 464
    move-object v7, v10

    .line 465
    move-wide v4, v12

    .line 466
    move-object v6, v14

    .line 467
    :goto_17
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->i0()V

    .line 470
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 473
    move-result v10

    .line 474
    if-eqz v10, :cond_2a

    .line 476
    const/4 v10, -0x1

    .line 477
    const-string v12, "androidx.compose.material3.RichTooltipAndroid (Tooltip.android.kt:154)"

    .line 479
    const v13, -0xe99014b

    .line 482
    invoke-static {v13, v0, v10, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 485
    :cond_2a
    sget-object v10, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 487
    move-wide v12, v4

    .line 488
    invoke-virtual {v10, v12, v13}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 491
    move-result-object v4

    .line 492
    invoke-virtual {v10}, Landroidx/compose/material3/v80;->l()F

    .line 495
    move-result v5

    .line 496
    and-int/lit8 v10, v0, 0xe

    .line 498
    or-int v10, v10, p11

    .line 500
    and-int/lit8 v14, v0, 0x70

    .line 502
    or-int/2addr v10, v14

    .line 503
    and-int/lit16 v14, v0, 0x380

    .line 505
    or-int/2addr v10, v14

    .line 506
    and-int/lit16 v14, v0, 0x1c00

    .line 508
    or-int/2addr v10, v14

    .line 509
    shl-int/lit8 v14, v0, 0x3

    .line 511
    const/high16 v16, 0x380000

    .line 513
    and-int v16, v14, v16

    .line 515
    or-int v10, v10, v16

    .line 517
    const/high16 v16, 0x1c00000

    .line 519
    and-int v16, v14, v16

    .line 521
    or-int v10, v10, v16

    .line 523
    const/high16 v16, 0xe000000

    .line 525
    and-int v16, v14, v16

    .line 527
    or-int v10, v10, v16

    .line 529
    const/high16 v16, 0x70000000

    .line 531
    and-int v14, v14, v16

    .line 533
    or-int/2addr v10, v14

    .line 534
    shr-int/lit8 v0, v0, 0x1b

    .line 536
    and-int/lit8 v0, v0, 0xe

    .line 538
    const/4 v14, 0x0

    .line 539
    move-wide/from16 v16, v12

    .line 541
    move v13, v0

    .line 542
    move v12, v10

    .line 543
    move-object/from16 v0, p0

    .line 545
    move-object/from16 v10, p10

    .line 547
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->r(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 550
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 553
    move-result v0

    .line 554
    if-eqz v0, :cond_2b

    .line 556
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 559
    :cond_2b
    move-object v4, v3

    .line 560
    move v10, v9

    .line 561
    move-object v3, v2

    .line 562
    move v9, v8

    .line 563
    move-object v2, v1

    .line 564
    move-object v8, v7

    .line 565
    move-object v7, v6

    .line 566
    move-wide/from16 v5, v16

    .line 568
    goto :goto_18

    .line 569
    :cond_2c
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 572
    move-object v3, v7

    .line 573
    move-object v4, v9

    .line 574
    move-object v8, v10

    .line 575
    move-object v7, v14

    .line 576
    move/from16 v10, p9

    .line 578
    move v9, v2

    .line 579
    move-object v2, v5

    .line 580
    move-wide v5, v12

    .line 581
    :goto_18
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 584
    move-result-object v14

    .line 585
    if-eqz v14, :cond_2d

    .line 587
    new-instance v0, Landroidx/compose/material3/r90;

    .line 589
    move-object/from16 v1, p0

    .line 591
    move-object/from16 v11, p10

    .line 593
    move/from16 v13, p13

    .line 595
    move v12, v15

    .line 596
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/r90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;II)V

    .line 599
    check-cast v14, Landroidx/compose/runtime/m6;

    .line 601
    invoke-virtual {v14, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 604
    :cond_2d
    return-void
.end method

.method private static final k(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    invoke-static/range {p13 .. p13}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v15

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-wide/from16 v5, p4

    .line 21
    move/from16 v7, p6

    .line 23
    move-object/from16 v8, p7

    .line 25
    move-object/from16 v9, p8

    .line 27
    move/from16 v10, p9

    .line 29
    move/from16 v11, p10

    .line 31
    move-object/from16 v12, p11

    .line 33
    move/from16 v16, p14

    .line 35
    move-object/from16 v13, p15

    .line 37
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/u90;->i(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final l(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 15

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    move-object v1, p0

    .line 8
    move-object/from16 v2, p1

    .line 10
    move-object/from16 v3, p2

    .line 12
    move-object/from16 v4, p3

    .line 14
    move-wide/from16 v5, p4

    .line 16
    move-object/from16 v7, p6

    .line 18
    move-object/from16 v8, p7

    .line 20
    move/from16 v9, p8

    .line 22
    move/from16 v10, p9

    .line 24
    move-object/from16 v11, p10

    .line 26
    move/from16 v14, p12

    .line 28
    move-object/from16 v12, p13

    .line 30
    invoke-static/range {v1 .. v14}, Landroidx/compose/material3/u90;->j(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p0
.end method
