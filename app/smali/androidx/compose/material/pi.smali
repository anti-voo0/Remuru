.class public final Landroidx/compose/material/pi;
.super Ljava/lang/Object;
.source "Slider.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u000c\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Js\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00128\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0014\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/material/pi;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "thumbColor",
        "disabledThumbColor",
        "activeTrackColor",
        "inactiveTrackColor",
        "disabledActiveTrackColor",
        "disabledInactiveTrackColor",
        "activeTickColor",
        "inactiveTickColor",
        "disabledActiveTickColor",
        "disabledInactiveTickColor",
        "Landroidx/compose/material/oi;",
        "a",
        "(JJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/oi;",
        "",
        "b",
        "F",
        "InactiveTrackAlpha",
        "c",
        "DisabledInactiveTrackAlpha",
        "d",
        "DisabledActiveTrackAlpha",
        "e",
        "TickAlpha",
        "f",
        "DisabledTickAlpha",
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


# static fields
.field public static final a:Landroidx/compose/material/pi;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:F = 0.24f

.field public static final c:F = 0.12f

.field public static final d:F = 0.32f

.field public static final e:F = 0.54f

.field public static final f:F = 0.12f

.field public static final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/pi;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/pi;->a:Landroidx/compose/material/pi;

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
.method public final a(JJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/oi;
    .locals 25
    .param p21    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x6ad3
        key = 0x19fd1a17
        startOffset = 0x6460
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p21

    .line 3
    move/from16 v1, p22

    .line 5
    move/from16 v2, p24

    .line 7
    and-int/lit8 v3, v2, 0x1

    .line 9
    const/4 v4, 0x6

    .line 10
    if-eqz v3, :cond_0

    .line 12
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 14
    invoke-virtual {v3, v0, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Landroidx/compose/material/a6;->j()J

    .line 21
    move-result-wide v5

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-wide/from16 v5, p1

    .line 25
    :goto_0
    and-int/lit8 v3, v2, 0x2

    .line 27
    if-eqz v3, :cond_1

    .line 29
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 31
    invoke-virtual {v3, v0, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 34
    move-result-object v7

    .line 35
    invoke-virtual {v7}, Landroidx/compose/material/a6;->i()J

    .line 38
    move-result-wide v8

    .line 39
    sget-object v7, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 41
    invoke-virtual {v7, v0, v4}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 44
    move-result v10

    .line 45
    const/16 v14, 0xe

    .line 47
    const/4 v15, 0x0

    .line 48
    const/4 v11, 0x0

    .line 49
    const/4 v12, 0x0

    .line 50
    const/4 v13, 0x0

    .line 51
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 54
    move-result-wide v7

    .line 55
    invoke-virtual {v3, v0, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Landroidx/compose/material/a6;->n()J

    .line 62
    move-result-wide v9

    .line 63
    invoke-static {v7, v8, v9, v10}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 66
    move-result-wide v7

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move-wide/from16 v7, p3

    .line 70
    :goto_1
    and-int/lit8 v3, v2, 0x4

    .line 72
    if-eqz v3, :cond_2

    .line 74
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 76
    invoke-virtual {v3, v0, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3}, Landroidx/compose/material/a6;->j()J

    .line 83
    move-result-wide v9

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move-wide/from16 v9, p5

    .line 87
    :goto_2
    and-int/lit8 v3, v2, 0x8

    .line 89
    if-eqz v3, :cond_3

    .line 91
    const/16 v3, 0xe

    .line 93
    const/4 v11, 0x0

    .line 94
    const v12, 0x3e75c28f    # 0.24f

    .line 97
    const/4 v13, 0x0

    .line 98
    const/4 v14, 0x0

    .line 99
    const/4 v15, 0x0

    .line 100
    move/from16 p7, v3

    .line 102
    move-wide/from16 p1, v9

    .line 104
    move-object/from16 p8, v11

    .line 106
    move/from16 p3, v12

    .line 108
    move/from16 p4, v13

    .line 110
    move/from16 p5, v14

    .line 112
    move/from16 p6, v15

    .line 114
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 117
    move-result-wide v9

    .line 118
    move-wide/from16 v11, p1

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    move-wide v11, v9

    .line 122
    move-wide/from16 v9, p7

    .line 124
    :goto_3
    and-int/lit8 v3, v2, 0x10

    .line 126
    if-eqz v3, :cond_4

    .line 128
    sget-object v3, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 130
    invoke-virtual {v3, v0, v4}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v3}, Landroidx/compose/material/a6;->i()J

    .line 137
    move-result-wide v3

    .line 138
    const/16 v13, 0xe

    .line 140
    const/4 v14, 0x0

    .line 141
    const v15, 0x3ea3d70a    # 0.32f

    .line 144
    const/16 v16, 0x0

    .line 146
    const/16 v17, 0x0

    .line 148
    const/16 v18, 0x0

    .line 150
    move-wide/from16 p1, v3

    .line 152
    move/from16 p7, v13

    .line 154
    move-object/from16 p8, v14

    .line 156
    move/from16 p3, v15

    .line 158
    move/from16 p4, v16

    .line 160
    move/from16 p5, v17

    .line 162
    move/from16 p6, v18

    .line 164
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 167
    move-result-wide v3

    .line 168
    goto :goto_4

    .line 169
    :cond_4
    move-wide/from16 v3, p9

    .line 171
    :goto_4
    and-int/lit8 v13, v2, 0x20

    .line 173
    if-eqz v13, :cond_5

    .line 175
    const/16 v13, 0xe

    .line 177
    const/4 v14, 0x0

    .line 178
    const v15, 0x3df5c28f    # 0.12f

    .line 181
    const/16 v16, 0x0

    .line 183
    const/16 v17, 0x0

    .line 185
    const/16 v18, 0x0

    .line 187
    move-wide/from16 p1, v3

    .line 189
    move/from16 p7, v13

    .line 191
    move-object/from16 p8, v14

    .line 193
    move/from16 p3, v15

    .line 195
    move/from16 p4, v16

    .line 197
    move/from16 p5, v17

    .line 199
    move/from16 p6, v18

    .line 201
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 204
    move-result-wide v3

    .line 205
    move-wide/from16 v13, p1

    .line 207
    goto :goto_5

    .line 208
    :cond_5
    move-wide v13, v3

    .line 209
    move-wide/from16 v3, p11

    .line 211
    :goto_5
    and-int/lit8 v15, v2, 0x40

    .line 213
    if-eqz v15, :cond_6

    .line 215
    shr-int/lit8 v15, v1, 0x6

    .line 217
    and-int/lit8 v15, v15, 0xe

    .line 219
    invoke-static {v11, v12, v0, v15}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 222
    move-result-wide v15

    .line 223
    const/16 v0, 0xe

    .line 225
    const/16 v17, 0x0

    .line 227
    const v18, 0x3f0a3d71    # 0.54f

    .line 230
    const/16 v19, 0x0

    .line 232
    const/16 v20, 0x0

    .line 234
    const/16 v21, 0x0

    .line 236
    move/from16 p7, v0

    .line 238
    move-wide/from16 p1, v15

    .line 240
    move-object/from16 p8, v17

    .line 242
    move/from16 p3, v18

    .line 244
    move/from16 p4, v19

    .line 246
    move/from16 p5, v20

    .line 248
    move/from16 p6, v21

    .line 250
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 253
    move-result-wide v15

    .line 254
    goto :goto_6

    .line 255
    :cond_6
    move-wide/from16 v15, p13

    .line 257
    :goto_6
    and-int/lit16 v0, v2, 0x80

    .line 259
    if-eqz v0, :cond_7

    .line 261
    const/16 v0, 0xe

    .line 263
    const/16 v17, 0x0

    .line 265
    const v18, 0x3f0a3d71    # 0.54f

    .line 268
    const/16 v19, 0x0

    .line 270
    const/16 v20, 0x0

    .line 272
    const/16 v21, 0x0

    .line 274
    move/from16 p7, v0

    .line 276
    move-wide/from16 p1, v11

    .line 278
    move-object/from16 p8, v17

    .line 280
    move/from16 p3, v18

    .line 282
    move/from16 p4, v19

    .line 284
    move/from16 p5, v20

    .line 286
    move/from16 p6, v21

    .line 288
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 291
    move-result-wide v11

    .line 292
    move-wide/from16 v17, p1

    .line 294
    goto :goto_7

    .line 295
    :cond_7
    move-wide/from16 v17, v11

    .line 297
    move-wide/from16 v11, p15

    .line 299
    :goto_7
    and-int/lit16 v0, v2, 0x100

    .line 301
    if-eqz v0, :cond_8

    .line 303
    const/16 v0, 0xe

    .line 305
    const/16 v19, 0x0

    .line 307
    const v20, 0x3df5c28f    # 0.12f

    .line 310
    const/16 v21, 0x0

    .line 312
    const/16 v22, 0x0

    .line 314
    const/16 v23, 0x0

    .line 316
    move/from16 p7, v0

    .line 318
    move-wide/from16 p1, v15

    .line 320
    move-object/from16 p8, v19

    .line 322
    move/from16 p3, v20

    .line 324
    move/from16 p4, v21

    .line 326
    move/from16 p5, v22

    .line 328
    move/from16 p6, v23

    .line 330
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 333
    move-result-wide v15

    .line 334
    move-wide/from16 v19, p1

    .line 336
    goto :goto_8

    .line 337
    :cond_8
    move-wide/from16 v19, v15

    .line 339
    move-wide/from16 v15, p17

    .line 341
    :goto_8
    and-int/lit16 v0, v2, 0x200

    .line 343
    if-eqz v0, :cond_9

    .line 345
    const/16 v0, 0xe

    .line 347
    const/4 v2, 0x0

    .line 348
    const v21, 0x3df5c28f    # 0.12f

    .line 351
    const/16 v22, 0x0

    .line 353
    const/16 v23, 0x0

    .line 355
    const/16 v24, 0x0

    .line 357
    move/from16 p7, v0

    .line 359
    move-object/from16 p8, v2

    .line 361
    move-wide/from16 p1, v3

    .line 363
    move/from16 p3, v21

    .line 365
    move/from16 p4, v22

    .line 367
    move/from16 p5, v23

    .line 369
    move/from16 p6, v24

    .line 371
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 374
    move-result-wide v2

    .line 375
    move-wide/from16 v21, p1

    .line 377
    goto :goto_9

    .line 378
    :cond_9
    move-wide/from16 v21, v3

    .line 380
    move-wide/from16 v2, p19

    .line 382
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 385
    move-result v0

    .line 386
    if-eqz v0, :cond_a

    .line 388
    const v0, 0x19fd1a17

    .line 391
    const-string v4, "androidx.compose.material.SliderDefaults.colors (Slider.kt:605)"

    .line 393
    move-wide/from16 p20, v2

    .line 395
    move/from16 v2, p23

    .line 397
    invoke-static {v0, v1, v2, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 400
    goto :goto_a

    .line 401
    :cond_a
    move-wide/from16 p20, v2

    .line 403
    :goto_a
    new-instance v0, Landroidx/compose/material/n7;

    .line 405
    const/4 v1, 0x0

    .line 406
    move-object/from16 p1, v0

    .line 408
    move-object/from16 p22, v1

    .line 410
    move-wide/from16 p2, v5

    .line 412
    move-wide/from16 p4, v7

    .line 414
    move-wide/from16 p8, v9

    .line 416
    move-wide/from16 p16, v11

    .line 418
    move-wide/from16 p10, v13

    .line 420
    move-wide/from16 p18, v15

    .line 422
    move-wide/from16 p6, v17

    .line 424
    move-wide/from16 p14, v19

    .line 426
    move-wide/from16 p12, v21

    .line 428
    invoke-direct/range {p1 .. p22}, Landroidx/compose/material/n7;-><init>(JJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 431
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 434
    move-result v1

    .line 435
    if-eqz v1, :cond_b

    .line 437
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 440
    :cond_b
    return-object v0
.end method
