.class public final Landroidx/compose/material/hm;
.super Ljava/lang/Object;
.source "Switch.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Js\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\t\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/material/hm;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/h2;",
        "checkedThumbColor",
        "checkedTrackColor",
        "",
        "checkedTrackAlpha",
        "uncheckedThumbColor",
        "uncheckedTrackColor",
        "uncheckedTrackAlpha",
        "disabledCheckedThumbColor",
        "disabledCheckedTrackColor",
        "disabledUncheckedThumbColor",
        "disabledUncheckedTrackColor",
        "Landroidx/compose/material/gm;",
        "a",
        "(JJFJJFJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/gm;",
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
.field public static final a:Landroidx/compose/material/hm;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/hm;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/hm;->a:Landroidx/compose/material/hm;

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
.method public final a(JJFJJFJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/gm;
    .locals 21
    .param p19    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3a4b
        key = -0x3d85042e
        startOffset = 0x3331
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p19

    .line 3
    move/from16 v1, p22

    .line 5
    and-int/lit8 v2, v1, 0x1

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
    invoke-virtual {v2}, Landroidx/compose/material/a6;->m()J

    .line 19
    move-result-wide v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-wide/from16 v4, p1

    .line 23
    :goto_0
    and-int/lit8 v2, v1, 0x2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    move-wide v6, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-wide/from16 v6, p3

    .line 31
    :goto_1
    and-int/lit8 v2, v1, 0x4

    .line 33
    if-eqz v2, :cond_2

    .line 35
    const v2, 0x3f0a3d71    # 0.54f

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move/from16 v2, p5

    .line 41
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 43
    if-eqz v8, :cond_3

    .line 45
    sget-object v8, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 47
    invoke-virtual {v8, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 50
    move-result-object v8

    .line 51
    invoke-virtual {v8}, Landroidx/compose/material/a6;->n()J

    .line 54
    move-result-wide v8

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-wide/from16 v8, p6

    .line 58
    :goto_3
    and-int/lit8 v10, v1, 0x10

    .line 60
    if-eqz v10, :cond_4

    .line 62
    sget-object v10, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 64
    invoke-virtual {v10, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 67
    move-result-object v10

    .line 68
    invoke-virtual {v10}, Landroidx/compose/material/a6;->i()J

    .line 71
    move-result-wide v10

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move-wide/from16 v10, p8

    .line 75
    :goto_4
    and-int/lit8 v12, v1, 0x20

    .line 77
    if-eqz v12, :cond_5

    .line 79
    const v12, 0x3ec28f5c    # 0.38f

    .line 82
    goto :goto_5

    .line 83
    :cond_5
    move/from16 v12, p10

    .line 85
    :goto_5
    and-int/lit8 v13, v1, 0x40

    .line 87
    if-eqz v13, :cond_6

    .line 89
    sget-object v13, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 91
    invoke-virtual {v13, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 94
    move-result v13

    .line 95
    const/16 v14, 0xe

    .line 97
    const/4 v15, 0x0

    .line 98
    const/16 v16, 0x0

    .line 100
    const/16 v17, 0x0

    .line 102
    const/16 v18, 0x0

    .line 104
    move-wide/from16 p1, v4

    .line 106
    move/from16 p3, v13

    .line 108
    move/from16 p7, v14

    .line 110
    move-object/from16 p8, v15

    .line 112
    move/from16 p4, v16

    .line 114
    move/from16 p5, v17

    .line 116
    move/from16 p6, v18

    .line 118
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 121
    move-result-wide v4

    .line 122
    move-wide/from16 v13, p1

    .line 124
    sget-object v15, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 126
    invoke-virtual {v15, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 129
    move-result-object v15

    .line 130
    move-wide/from16 p1, v6

    .line 132
    invoke-virtual {v15}, Landroidx/compose/material/a6;->n()J

    .line 135
    move-result-wide v6

    .line 136
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 139
    move-result-wide v4

    .line 140
    goto :goto_6

    .line 141
    :cond_6
    move-wide v13, v4

    .line 142
    move-wide/from16 p1, v6

    .line 144
    move-wide/from16 v4, p11

    .line 146
    :goto_6
    and-int/lit16 v6, v1, 0x80

    .line 148
    if-eqz v6, :cond_7

    .line 150
    sget-object v6, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 152
    invoke-virtual {v6, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 155
    move-result v6

    .line 156
    const/16 v7, 0xe

    .line 158
    const/4 v15, 0x0

    .line 159
    const/16 v16, 0x0

    .line 161
    const/16 v17, 0x0

    .line 163
    const/16 v18, 0x0

    .line 165
    move/from16 p3, v6

    .line 167
    move/from16 p7, v7

    .line 169
    move-object/from16 p8, v15

    .line 171
    move/from16 p4, v16

    .line 173
    move/from16 p5, v17

    .line 175
    move/from16 p6, v18

    .line 177
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 180
    move-result-wide v6

    .line 181
    move-wide/from16 v15, p1

    .line 183
    move/from16 v17, v2

    .line 185
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 187
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 190
    move-result-object v2

    .line 191
    move-wide/from16 p10, v4

    .line 193
    invoke-virtual {v2}, Landroidx/compose/material/a6;->n()J

    .line 196
    move-result-wide v3

    .line 197
    invoke-static {v6, v7, v3, v4}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 200
    move-result-wide v2

    .line 201
    goto :goto_7

    .line 202
    :cond_7
    move-wide/from16 v15, p1

    .line 204
    move/from16 v17, v2

    .line 206
    move-wide/from16 p10, v4

    .line 208
    move-wide/from16 v2, p13

    .line 210
    :goto_7
    and-int/lit16 v4, v1, 0x100

    .line 212
    if-eqz v4, :cond_8

    .line 214
    sget-object v4, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 216
    const/4 v5, 0x6

    .line 217
    invoke-virtual {v4, v0, v5}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 220
    move-result v4

    .line 221
    const/16 v6, 0xe

    .line 223
    const/4 v7, 0x0

    .line 224
    const/16 v18, 0x0

    .line 226
    const/16 v19, 0x0

    .line 228
    const/16 v20, 0x0

    .line 230
    move/from16 p3, v4

    .line 232
    move/from16 p7, v6

    .line 234
    move-object/from16 p8, v7

    .line 236
    move-wide/from16 p1, v8

    .line 238
    move/from16 p4, v18

    .line 240
    move/from16 p5, v19

    .line 242
    move/from16 p6, v20

    .line 244
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 247
    move-result-wide v6

    .line 248
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 250
    invoke-virtual {v4, v0, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 253
    move-result-object v4

    .line 254
    move-wide/from16 p12, v2

    .line 256
    invoke-virtual {v4}, Landroidx/compose/material/a6;->n()J

    .line 259
    move-result-wide v2

    .line 260
    invoke-static {v6, v7, v2, v3}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 263
    move-result-wide v2

    .line 264
    goto :goto_8

    .line 265
    :cond_8
    move-wide/from16 p12, v2

    .line 267
    const/4 v5, 0x6

    .line 268
    move-wide/from16 v2, p15

    .line 270
    :goto_8
    and-int/lit16 v1, v1, 0x200

    .line 272
    if-eqz v1, :cond_9

    .line 274
    sget-object v1, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 276
    invoke-virtual {v1, v0, v5}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 279
    move-result v1

    .line 280
    const/16 v4, 0xe

    .line 282
    const/4 v6, 0x0

    .line 283
    const/4 v7, 0x0

    .line 284
    const/16 v18, 0x0

    .line 286
    const/16 v19, 0x0

    .line 288
    move/from16 p3, v1

    .line 290
    move/from16 p7, v4

    .line 292
    move-object/from16 p8, v6

    .line 294
    move/from16 p4, v7

    .line 296
    move-wide/from16 p1, v10

    .line 298
    move/from16 p5, v18

    .line 300
    move/from16 p6, v19

    .line 302
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 305
    move-result-wide v6

    .line 306
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 308
    invoke-virtual {v1, v0, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 311
    move-result-object v0

    .line 312
    invoke-virtual {v0}, Landroidx/compose/material/a6;->n()J

    .line 315
    move-result-wide v0

    .line 316
    invoke-static {v6, v7, v0, v1}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 319
    move-result-wide v0

    .line 320
    goto :goto_9

    .line 321
    :cond_9
    move-wide/from16 v0, p17

    .line 323
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_a

    .line 329
    const v4, -0x3d85042e

    .line 332
    const-string v5, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:341)"

    .line 334
    move/from16 v6, p20

    .line 336
    move/from16 v7, p21

    .line 338
    invoke-static {v4, v6, v7, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 341
    :cond_a
    new-instance v4, Landroidx/compose/material/o7;

    .line 343
    const/16 v5, 0xe

    .line 345
    const/4 v6, 0x0

    .line 346
    const/4 v7, 0x0

    .line 347
    const/16 v18, 0x0

    .line 349
    const/16 v19, 0x0

    .line 351
    move/from16 p7, v5

    .line 353
    move-object/from16 p8, v6

    .line 355
    move/from16 p4, v7

    .line 357
    move-wide/from16 p1, v15

    .line 359
    move/from16 p3, v17

    .line 361
    move/from16 p5, v18

    .line 363
    move/from16 p6, v19

    .line 365
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 368
    move-result-wide v5

    .line 369
    const/16 v7, 0xe

    .line 371
    const/4 v15, 0x0

    .line 372
    const/16 v16, 0x0

    .line 374
    move/from16 p7, v7

    .line 376
    move-wide/from16 p1, v10

    .line 378
    move/from16 p3, v12

    .line 380
    move-object/from16 p8, v15

    .line 382
    move/from16 p4, v16

    .line 384
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 387
    move-result-wide v10

    .line 388
    move-wide/from16 p1, p12

    .line 390
    move/from16 p3, v17

    .line 392
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 395
    move-result-wide v15

    .line 396
    const/16 v17, 0x0

    .line 398
    const/16 v20, 0x0

    .line 400
    move-wide/from16 p1, v0

    .line 402
    move/from16 p3, v12

    .line 404
    move-object/from16 p8, v17

    .line 406
    move/from16 p4, v18

    .line 408
    move/from16 p5, v19

    .line 410
    move/from16 p6, v20

    .line 412
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 415
    move-result-wide v0

    .line 416
    const/4 v7, 0x0

    .line 417
    move-wide/from16 p16, v0

    .line 419
    move-wide/from16 p14, v2

    .line 421
    move-object/from16 p1, v4

    .line 423
    move-wide/from16 p4, v5

    .line 425
    move-object/from16 p18, v7

    .line 427
    move-wide/from16 p6, v8

    .line 429
    move-wide/from16 p8, v10

    .line 431
    move-wide/from16 p2, v13

    .line 433
    move-wide/from16 p12, v15

    .line 435
    invoke-direct/range {p1 .. p18}, Landroidx/compose/material/o7;-><init>(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 438
    move-object/from16 v0, p1

    .line 440
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 443
    move-result v1

    .line 444
    if-eqz v1, :cond_b

    .line 446
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 449
    :cond_b
    return-object v0
.end method
