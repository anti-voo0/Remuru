.class public final Landroidx/compose/material/b8;
.super Ljava/lang/Object;
.source "Divider.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,68:1\n113#2:69\n113#2:70\n123#2:72\n75#3:71\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n*L\n49#1:69\n50#1:70\n60#1:72\n60#1:71\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a7\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/unit/i;",
        "thickness",
        "startIndent",
        "",
        "b",
        "(Landroidx/compose/ui/g0;JFFLandroidx/compose/runtime/h0;II)V",
        "",
        "a",
        "F",
        "DividerAlpha",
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
        "SMAP\nDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,68:1\n113#2:69\n113#2:70\n123#2:72\n75#3:71\n*S KotlinDebug\n*F\n+ 1 Divider.kt\nandroidx/compose/material/DividerKt\n*L\n49#1:69\n50#1:70\n60#1:72\n60#1:71\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 0.12f


# direct methods
.method public static synthetic a(Landroidx/compose/ui/g0;JFFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material/b8;->c(Landroidx/compose/ui/g0;JFFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;JFFLandroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x93f
        key = -0x4a783646
        startOffset = 0x6e0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v6, p6

    .line 3
    const v0, -0x4a783646

    .line 6
    move-object/from16 v1, p5

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p7, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v6, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v6, 0x6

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
    or-int/2addr v4, v6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v6

    .line 42
    :goto_1
    and-int/lit8 v5, v6, 0x30

    .line 44
    if-nez v5, :cond_4

    .line 46
    and-int/lit8 v5, p7, 0x2

    .line 48
    move-wide/from16 v7, p1

    .line 50
    if-nez v5, :cond_3

    .line 52
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_3

    .line 58
    const/16 v5, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/16 v5, 0x10

    .line 63
    :goto_2
    or-int/2addr v4, v5

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    move-wide/from16 v7, p1

    .line 67
    :goto_3
    and-int/lit8 v5, p7, 0x4

    .line 69
    if-eqz v5, :cond_6

    .line 71
    or-int/lit16 v4, v4, 0x180

    .line 73
    :cond_5
    move/from16 v9, p3

    .line 75
    goto :goto_5

    .line 76
    :cond_6
    and-int/lit16 v9, v6, 0x180

    .line 78
    if-nez v9, :cond_5

    .line 80
    move/from16 v9, p3

    .line 82
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_7

    .line 88
    const/16 v10, 0x100

    .line 90
    goto :goto_4

    .line 91
    :cond_7
    const/16 v10, 0x80

    .line 93
    :goto_4
    or-int/2addr v4, v10

    .line 94
    :goto_5
    and-int/lit8 v10, p7, 0x8

    .line 96
    if-eqz v10, :cond_9

    .line 98
    or-int/lit16 v4, v4, 0xc00

    .line 100
    :cond_8
    move/from16 v11, p4

    .line 102
    goto :goto_7

    .line 103
    :cond_9
    and-int/lit16 v11, v6, 0xc00

    .line 105
    if-nez v11, :cond_8

    .line 107
    move/from16 v11, p4

    .line 109
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 112
    move-result v12

    .line 113
    if-eqz v12, :cond_a

    .line 115
    const/16 v12, 0x800

    .line 117
    goto :goto_6

    .line 118
    :cond_a
    const/16 v12, 0x400

    .line 120
    :goto_6
    or-int/2addr v4, v12

    .line 121
    :goto_7
    and-int/lit16 v12, v4, 0x493

    .line 123
    const/4 v13, 0x1

    .line 124
    const/16 v14, 0x492

    .line 126
    const/4 v15, 0x0

    .line 127
    if-eq v12, v14, :cond_b

    .line 129
    move v12, v13

    .line 130
    goto :goto_8

    .line 131
    :cond_b
    move v12, v15

    .line 132
    :goto_8
    and-int/lit8 v14, v4, 0x1

    .line 134
    invoke-interface {v1, v12, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 137
    move-result v12

    .line 138
    if-eqz v12, :cond_17

    .line 140
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 143
    and-int/lit8 v12, v6, 0x1

    .line 145
    if-eqz v12, :cond_f

    .line 147
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_c

    .line 153
    goto :goto_9

    .line 154
    :cond_c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 157
    and-int/lit8 v2, p7, 0x2

    .line 159
    if-eqz v2, :cond_d

    .line 161
    and-int/lit8 v4, v4, -0x71

    .line 163
    :cond_d
    move-object v2, v3

    .line 164
    :cond_e
    move/from16 v17, v11

    .line 166
    goto :goto_b

    .line 167
    :cond_f
    :goto_9
    if-eqz v2, :cond_10

    .line 169
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 171
    goto :goto_a

    .line 172
    :cond_10
    move-object v2, v3

    .line 173
    :goto_a
    and-int/lit8 v3, p7, 0x2

    .line 175
    if-eqz v3, :cond_11

    .line 177
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 179
    const/4 v7, 0x6

    .line 180
    invoke-virtual {v3, v1, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v3}, Landroidx/compose/material/a6;->i()J

    .line 187
    move-result-wide v16

    .line 188
    const/16 v20, 0x0

    .line 190
    const/16 v21, 0x0

    .line 192
    const v18, 0x3df5c28f    # 0.12f

    .line 195
    const/16 v19, 0x0

    .line 197
    const/16 v22, 0xe

    .line 199
    const/16 v23, 0x0

    .line 201
    invoke-static/range {v16 .. v23}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 204
    move-result-wide v7

    .line 205
    and-int/lit8 v4, v4, -0x71

    .line 207
    :cond_11
    if-eqz v5, :cond_12

    .line 209
    int-to-float v3, v13

    .line 210
    move v9, v3

    .line 211
    :cond_12
    if-eqz v10, :cond_e

    .line 213
    int-to-float v3, v15

    .line 214
    move/from16 v17, v3

    .line 216
    :goto_b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 219
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 222
    move-result v3

    .line 223
    if-eqz v3, :cond_13

    .line 225
    const/4 v3, -0x1

    .line 226
    const-string v5, "androidx.compose.material.Divider (Divider.kt:50)"

    .line 228
    invoke-static {v0, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 231
    :cond_13
    const/4 v0, 0x0

    .line 232
    cmpg-float v3, v17, v0

    .line 234
    if-nez v3, :cond_14

    .line 236
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 238
    goto :goto_c

    .line 239
    :cond_14
    sget-object v16, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 241
    const/16 v19, 0x0

    .line 243
    const/16 v20, 0x0

    .line 245
    const/16 v18, 0x0

    .line 247
    const/16 v21, 0xe

    .line 249
    const/16 v22, 0x0

    .line 251
    invoke-static/range {v16 .. v22}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 254
    move-result-object v3

    .line 255
    :goto_c
    sget-object v4, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 257
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    invoke-static {}, Landroidx/compose/ui/unit/i;->a()F

    .line 263
    move-result v4

    .line 264
    invoke-static {v9, v4}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 267
    move-result v4

    .line 268
    if-eqz v4, :cond_15

    .line 270
    const v4, -0x1b2db316

    .line 273
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 276
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 279
    move-result-object v4

    .line 280
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 283
    move-result-object v4

    .line 284
    check-cast v4, Landroidx/compose/ui/unit/e;

    .line 286
    invoke-interface {v4}, Landroidx/compose/ui/unit/e;->a()F

    .line 289
    move-result v4

    .line 290
    const/high16 v5, 0x3f800000    # 1.0f

    .line 292
    div-float/2addr v5, v4

    .line 293
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 296
    goto :goto_d

    .line 297
    :cond_15
    const v4, -0x1b2caf19

    .line 300
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 303
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 306
    move v5, v9

    .line 307
    :goto_d
    invoke-interface {v2, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 310
    move-result-object v3

    .line 311
    const/4 v4, 0x0

    .line 312
    invoke-static {v3, v0, v13, v4}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 315
    move-result-object v0

    .line 316
    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/u9;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 319
    move-result-object v0

    .line 320
    const/4 v3, 0x0

    .line 321
    const/4 v5, 0x2

    .line 322
    move-object/from16 p0, v0

    .line 324
    move-object/from16 p5, v3

    .line 326
    move-object/from16 p3, v4

    .line 328
    move/from16 p4, v5

    .line 330
    move-wide/from16 p1, v7

    .line 332
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/y;->d(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 335
    move-result-object v0

    .line 336
    invoke-static {v0, v1, v15}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 339
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 342
    move-result v0

    .line 343
    if-eqz v0, :cond_16

    .line 345
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 348
    :cond_16
    move/from16 v5, v17

    .line 350
    :goto_e
    move v4, v9

    .line 351
    goto :goto_f

    .line 352
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 355
    move-object v2, v3

    .line 356
    move v5, v11

    .line 357
    goto :goto_e

    .line 358
    :goto_f
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 361
    move-result-object v9

    .line 362
    if-eqz v9, :cond_18

    .line 364
    new-instance v0, Landroidx/compose/material/a8;

    .line 366
    move-object v1, v2

    .line 367
    move-wide v2, v7

    .line 368
    move/from16 v7, p7

    .line 370
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material/a8;-><init>(Landroidx/compose/ui/g0;JFFII)V

    .line 373
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 375
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 378
    :cond_18
    return-void
.end method

.method private static final c(Landroidx/compose/ui/g0;JFFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move v3, p3

    .line 10
    move v4, p4

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/b8;->b(Landroidx/compose/ui/g0;JFFLandroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method
