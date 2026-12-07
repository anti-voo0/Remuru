.class public final Landroidx/compose/material/e5;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,482:1\n1047#2,6:483\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n*L\n227#1:483,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JA\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/material/e5;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "checkedColor",
        "uncheckedColor",
        "checkmarkColor",
        "disabledColor",
        "disabledIndeterminateColor",
        "Landroidx/compose/material/d5;",
        "a",
        "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/d5;",
        "material"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,482:1\n1047#2,6:483\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n*L\n227#1:483,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/e5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/e5;->a:Landroidx/compose/material/e5;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/d5;
    .locals 30
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29b8
        key = 0x1bfc5e88
        startOffset = 0x2455
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p11

    .line 3
    move/from16 v1, p12

    .line 5
    and-int/lit8 v2, p13, 0x1

    .line 7
    const/4 v3, 0x6

    .line 8
    if-eqz v2, :cond_0

    .line 10
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 12
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroidx/compose/material/a6;->l()J

    .line 19
    move-result-wide v4

    .line 20
    move-wide v11, v4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v11, p1

    .line 24
    :goto_0
    and-int/lit8 v2, p13, 0x2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 30
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Landroidx/compose/material/a6;->i()J

    .line 37
    move-result-wide v13

    .line 38
    const/16 v17, 0x0

    .line 40
    const/16 v18, 0x0

    .line 42
    const v15, 0x3f19999a    # 0.6f

    .line 45
    const/16 v16, 0x0

    .line 47
    const/16 v19, 0xe

    .line 49
    const/16 v20, 0x0

    .line 51
    invoke-static/range {v13 .. v20}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 54
    move-result-wide v4

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-wide/from16 v4, p3

    .line 58
    :goto_1
    and-int/lit8 v2, p13, 0x4

    .line 60
    if-eqz v2, :cond_2

    .line 62
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 64
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Landroidx/compose/material/a6;->n()J

    .line 71
    move-result-wide v6

    .line 72
    move-wide v7, v6

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move-wide/from16 v7, p5

    .line 76
    :goto_2
    and-int/lit8 v2, p13, 0x8

    .line 78
    if-eqz v2, :cond_3

    .line 80
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 82
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Landroidx/compose/material/a6;->i()J

    .line 89
    move-result-wide v9

    .line 90
    sget-object v2, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 92
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 95
    move-result v2

    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v13, 0x0

    .line 98
    const/4 v14, 0x0

    .line 99
    const/16 v15, 0xe

    .line 101
    const/16 v16, 0x0

    .line 103
    move/from16 p3, v2

    .line 105
    move/from16 p5, v6

    .line 107
    move-wide/from16 p1, v9

    .line 109
    move/from16 p6, v13

    .line 111
    move/from16 p4, v14

    .line 113
    move/from16 p7, v15

    .line 115
    move-object/from16 p8, v16

    .line 117
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 120
    move-result-wide v9

    .line 121
    goto :goto_3

    .line 122
    :cond_3
    move-wide/from16 v9, p7

    .line 124
    :goto_3
    and-int/lit8 v2, p13, 0x10

    .line 126
    if-eqz v2, :cond_4

    .line 128
    sget-object v2, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 130
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 133
    move-result v2

    .line 134
    const/4 v6, 0x0

    .line 135
    const/4 v13, 0x0

    .line 136
    const/4 v14, 0x0

    .line 137
    const/16 v15, 0xe

    .line 139
    const/16 v16, 0x0

    .line 141
    move/from16 p3, v2

    .line 143
    move/from16 p5, v6

    .line 145
    move-wide/from16 p1, v11

    .line 147
    move/from16 p6, v13

    .line 149
    move/from16 p4, v14

    .line 151
    move/from16 p7, v15

    .line 153
    move-object/from16 p8, v16

    .line 155
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 158
    move-result-wide v11

    .line 159
    move-wide/from16 v13, p1

    .line 161
    goto :goto_4

    .line 162
    :cond_4
    move-wide v13, v11

    .line 163
    move-wide/from16 v11, p9

    .line 165
    :goto_4
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 168
    move-result v2

    .line 169
    if-eqz v2, :cond_5

    .line 171
    const-string v2, "androidx.compose.material.CheckboxDefaults.colors (Checkbox.kt:225)"

    .line 173
    const v6, 0x1bfc5e88

    .line 176
    const/4 v15, -0x1

    .line 177
    invoke-static {v6, v1, v15, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 180
    :cond_5
    and-int/lit8 v2, v1, 0xe

    .line 182
    xor-int/2addr v2, v3

    .line 183
    const/4 v3, 0x4

    .line 184
    const/4 v15, 0x0

    .line 185
    if-le v2, v3, :cond_6

    .line 187
    invoke-interface {v0, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 190
    move-result v2

    .line 191
    if-nez v2, :cond_7

    .line 193
    :cond_6
    and-int/lit8 v2, v1, 0x6

    .line 195
    if-ne v2, v3, :cond_8

    .line 197
    :cond_7
    const/4 v2, 0x1

    .line 198
    goto :goto_5

    .line 199
    :cond_8
    move v2, v15

    .line 200
    :goto_5
    and-int/lit8 v3, v1, 0x70

    .line 202
    xor-int/lit8 v3, v3, 0x30

    .line 204
    const/16 v6, 0x20

    .line 206
    if-le v3, v6, :cond_9

    .line 208
    invoke-interface {v0, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 211
    move-result v3

    .line 212
    if-nez v3, :cond_a

    .line 214
    :cond_9
    and-int/lit8 v3, v1, 0x30

    .line 216
    if-ne v3, v6, :cond_b

    .line 218
    :cond_a
    const/4 v3, 0x1

    .line 219
    goto :goto_6

    .line 220
    :cond_b
    move v3, v15

    .line 221
    :goto_6
    or-int/2addr v2, v3

    .line 222
    and-int/lit16 v3, v1, 0x380

    .line 224
    xor-int/lit16 v3, v3, 0x180

    .line 226
    const/16 v6, 0x100

    .line 228
    if-le v3, v6, :cond_c

    .line 230
    invoke-interface {v0, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 233
    move-result v3

    .line 234
    if-nez v3, :cond_d

    .line 236
    :cond_c
    and-int/lit16 v3, v1, 0x180

    .line 238
    if-ne v3, v6, :cond_e

    .line 240
    :cond_d
    const/4 v3, 0x1

    .line 241
    goto :goto_7

    .line 242
    :cond_e
    move v3, v15

    .line 243
    :goto_7
    or-int/2addr v2, v3

    .line 244
    and-int/lit16 v3, v1, 0x1c00

    .line 246
    xor-int/lit16 v3, v3, 0xc00

    .line 248
    const/16 v6, 0x800

    .line 250
    if-le v3, v6, :cond_f

    .line 252
    invoke-interface {v0, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 255
    move-result v3

    .line 256
    if-nez v3, :cond_10

    .line 258
    :cond_f
    and-int/lit16 v3, v1, 0xc00

    .line 260
    if-ne v3, v6, :cond_11

    .line 262
    :cond_10
    const/4 v3, 0x1

    .line 263
    goto :goto_8

    .line 264
    :cond_11
    move v3, v15

    .line 265
    :goto_8
    or-int/2addr v2, v3

    .line 266
    const v3, 0xe000

    .line 269
    and-int/2addr v3, v1

    .line 270
    xor-int/lit16 v3, v3, 0x6000

    .line 272
    const/16 v6, 0x4000

    .line 274
    if-le v3, v6, :cond_12

    .line 276
    invoke-interface {v0, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 279
    move-result v3

    .line 280
    if-nez v3, :cond_13

    .line 282
    :cond_12
    and-int/lit16 v1, v1, 0x6000

    .line 284
    if-ne v1, v6, :cond_14

    .line 286
    :cond_13
    const/4 v6, 0x1

    .line 287
    goto :goto_9

    .line 288
    :cond_14
    move v6, v15

    .line 289
    :goto_9
    or-int v1, v2, v6

    .line 291
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 294
    move-result-object v2

    .line 295
    if-nez v1, :cond_15

    .line 297
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 299
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 302
    move-result-object v1

    .line 303
    if-ne v2, v1, :cond_16

    .line 305
    :cond_15
    const/4 v1, 0x0

    .line 306
    const/4 v2, 0x0

    .line 307
    const/4 v3, 0x0

    .line 308
    const/4 v6, 0x0

    .line 309
    const/16 v15, 0xe

    .line 311
    const/16 v16, 0x0

    .line 313
    move/from16 p5, v1

    .line 315
    move/from16 p6, v2

    .line 317
    move/from16 p3, v3

    .line 319
    move/from16 p4, v6

    .line 321
    move-wide/from16 p1, v7

    .line 323
    move/from16 p7, v15

    .line 325
    move-object/from16 p8, v16

    .line 327
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 330
    move-result-wide v1

    .line 331
    const/4 v15, 0x0

    .line 332
    const/16 v16, 0x0

    .line 334
    const/16 v17, 0xe

    .line 336
    const/16 v18, 0x0

    .line 338
    move/from16 p5, v3

    .line 340
    move/from16 p6, v6

    .line 342
    move-wide/from16 p1, v13

    .line 344
    move/from16 p3, v15

    .line 346
    move/from16 p4, v16

    .line 348
    move/from16 p7, v17

    .line 350
    move-object/from16 p8, v18

    .line 352
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 355
    move-result-wide v13

    .line 356
    move-wide/from16 v15, p1

    .line 358
    const/16 v17, 0x0

    .line 360
    const/16 v18, 0x0

    .line 362
    const/16 v19, 0xe

    .line 364
    const/16 v20, 0x0

    .line 366
    move-wide/from16 p1, v9

    .line 368
    move/from16 p3, v17

    .line 370
    move/from16 p4, v18

    .line 372
    move/from16 p7, v19

    .line 374
    move-object/from16 p8, v20

    .line 376
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 379
    move-result-wide v17

    .line 380
    new-instance v6, Landroidx/compose/material/g7;

    .line 382
    const/16 v29, 0x0

    .line 384
    move-wide/from16 v21, v15

    .line 386
    move-wide/from16 v25, v9

    .line 388
    move-wide/from16 v27, v11

    .line 390
    move-wide/from16 v23, v4

    .line 392
    move-wide/from16 v19, v11

    .line 394
    move-wide v11, v15

    .line 395
    move-wide v15, v9

    .line 396
    move-wide v9, v1

    .line 397
    invoke-direct/range {v6 .. v29}, Landroidx/compose/material/g7;-><init>(JJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 400
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 403
    move-object v2, v6

    .line 404
    :cond_16
    check-cast v2, Landroidx/compose/material/g7;

    .line 406
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_17

    .line 412
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 415
    :cond_17
    return-object v2
.end method
