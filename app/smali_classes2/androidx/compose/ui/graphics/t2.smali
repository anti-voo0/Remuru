.class final Landroidx/compose/ui/graphics/t2;
.super Ljava/lang/Object;
.source "AndroidColorSpace.android.kt"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c3\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\u0008\u001a\u00020\u0004*\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/t2;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/colorspace/c;",
        "Landroid/graphics/ColorSpace;",
        "e",
        "(Landroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/ColorSpace;",
        "h",
        "(Landroid/graphics/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/c;",
        "ui-graphics"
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
.field public static final a:Landroidx/compose/ui/graphics/t2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/t2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/t2;->a:Landroidx/compose/ui/graphics/t2;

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

.method public static synthetic a(Lkotlin/jvm/functions/Function1;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/t2;->f(Lkotlin/jvm/functions/Function1;D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/t2;->g(Lkotlin/jvm/functions/Function1;D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic c(Landroid/graphics/ColorSpace;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/t2;->i(Landroid/graphics/ColorSpace;D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic d(Landroid/graphics/ColorSpace;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/t2;->j(Landroid/graphics/ColorSpace;D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final e(Landroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/ColorSpace;
    .locals 22
    .param p0    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 8
    move-result-object v2

    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    sget-object v0, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 17
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->m()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 25
    move-result-object v2

    .line 26
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 32
    sget-object v0, Landroid/graphics/ColorSpace$Named;->ACES:Landroid/graphics/ColorSpace$Named;

    .line 34
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_1
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->n()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 42
    move-result-object v2

    .line 43
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 49
    sget-object v0, Landroid/graphics/ColorSpace$Named;->ACESCG:Landroid/graphics/ColorSpace$Named;

    .line 51
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_2
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->o()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 59
    move-result-object v2

    .line 60
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_3

    .line 66
    sget-object v0, Landroid/graphics/ColorSpace$Named;->ADOBE_RGB:Landroid/graphics/ColorSpace$Named;

    .line 68
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->p()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 76
    move-result-object v2

    .line 77
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_4

    .line 83
    sget-object v0, Landroid/graphics/ColorSpace$Named;->BT2020:Landroid/graphics/ColorSpace$Named;

    .line 85
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 88
    move-result-object v0

    .line 89
    return-object v0

    .line 90
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->v()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 93
    move-result-object v2

    .line 94
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_5

    .line 100
    sget-object v0, Landroid/graphics/ColorSpace$Named;->BT709:Landroid/graphics/ColorSpace$Named;

    .line 102
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 105
    move-result-object v0

    .line 106
    return-object v0

    .line 107
    :cond_5
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->w()Landroidx/compose/ui/graphics/colorspace/c;

    .line 110
    move-result-object v2

    .line 111
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_6

    .line 117
    sget-object v0, Landroid/graphics/ColorSpace$Named;->CIE_LAB:Landroid/graphics/ColorSpace$Named;

    .line 119
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :cond_6
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->x()Landroidx/compose/ui/graphics/colorspace/c;

    .line 127
    move-result-object v2

    .line 128
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_7

    .line 134
    sget-object v0, Landroid/graphics/ColorSpace$Named;->CIE_XYZ:Landroid/graphics/ColorSpace$Named;

    .line 136
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 139
    move-result-object v0

    .line 140
    return-object v0

    .line 141
    :cond_7
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->A()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 144
    move-result-object v2

    .line 145
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 148
    move-result v2

    .line 149
    if-eqz v2, :cond_8

    .line 151
    sget-object v0, Landroid/graphics/ColorSpace$Named;->DCI_P3:Landroid/graphics/ColorSpace$Named;

    .line 153
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 156
    move-result-object v0

    .line 157
    return-object v0

    .line 158
    :cond_8
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->B()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 161
    move-result-object v2

    .line 162
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_9

    .line 168
    sget-object v0, Landroid/graphics/ColorSpace$Named;->DISPLAY_P3:Landroid/graphics/ColorSpace$Named;

    .line 170
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 173
    move-result-object v0

    .line 174
    return-object v0

    .line 175
    :cond_9
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->C()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 178
    move-result-object v2

    .line 179
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_a

    .line 185
    sget-object v0, Landroid/graphics/ColorSpace$Named;->EXTENDED_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 187
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 190
    move-result-object v0

    .line 191
    return-object v0

    .line 192
    :cond_a
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->D()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 195
    move-result-object v2

    .line 196
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_b

    .line 202
    sget-object v0, Landroid/graphics/ColorSpace$Named;->LINEAR_EXTENDED_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 204
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 207
    move-result-object v0

    .line 208
    return-object v0

    .line 209
    :cond_b
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->E()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 212
    move-result-object v2

    .line 213
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_c

    .line 219
    sget-object v0, Landroid/graphics/ColorSpace$Named;->LINEAR_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 221
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 224
    move-result-object v0

    .line 225
    return-object v0

    .line 226
    :cond_c
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->F()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 229
    move-result-object v2

    .line 230
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    move-result v2

    .line 234
    if-eqz v2, :cond_d

    .line 236
    sget-object v0, Landroid/graphics/ColorSpace$Named;->NTSC_1953:Landroid/graphics/ColorSpace$Named;

    .line 238
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 241
    move-result-object v0

    .line 242
    return-object v0

    .line 243
    :cond_d
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->I()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 246
    move-result-object v2

    .line 247
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_e

    .line 253
    sget-object v0, Landroid/graphics/ColorSpace$Named;->PRO_PHOTO_RGB:Landroid/graphics/ColorSpace$Named;

    .line 255
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 258
    move-result-object v0

    .line 259
    return-object v0

    .line 260
    :cond_e
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/k;->J()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 263
    move-result-object v1

    .line 264
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 267
    move-result v1

    .line 268
    if-eqz v1, :cond_f

    .line 270
    sget-object v0, Landroid/graphics/ColorSpace$Named;->SMPTE_C:Landroid/graphics/ColorSpace$Named;

    .line 272
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 275
    move-result-object v0

    .line 276
    return-object v0

    .line 277
    :cond_f
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 279
    const/16 v2, 0x22

    .line 281
    if-lt v1, v2, :cond_10

    .line 283
    invoke-static {v0}, Landroidx/compose/ui/graphics/w2;->a(Landroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/ColorSpace;

    .line 286
    move-result-object v1

    .line 287
    if-eqz v1, :cond_10

    .line 289
    return-object v1

    .line 290
    :cond_10
    instance-of v1, v0, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 292
    if-eqz v1, :cond_15

    .line 294
    move-object v1, v0

    .line 295
    check-cast v1, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 297
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->a0()Landroidx/compose/ui/graphics/colorspace/o0;

    .line 300
    move-result-object v2

    .line 301
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/o0;->g()[F

    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->W()Landroidx/compose/ui/graphics/colorspace/m0;

    .line 308
    move-result-object v2

    .line 309
    if-eqz v2, :cond_11

    .line 311
    new-instance v7, Landroid/graphics/ColorSpace$Rgb$TransferParameters;

    .line 313
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->j()D

    .line 316
    move-result-wide v8

    .line 317
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->k()D

    .line 320
    move-result-wide v10

    .line 321
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->l()D

    .line 324
    move-result-wide v12

    .line 325
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->m()D

    .line 328
    move-result-wide v14

    .line 329
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->n()D

    .line 332
    move-result-wide v16

    .line 333
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->o()D

    .line 336
    move-result-wide v18

    .line 337
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/m0;->p()D

    .line 340
    move-result-wide v20

    .line 341
    invoke-direct/range {v7 .. v21}, Landroid/graphics/ColorSpace$Rgb$TransferParameters;-><init>(DDDDDDD)V

    .line 344
    goto :goto_0

    .line 345
    :cond_11
    const/4 v7, 0x0

    .line 346
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->Z()[F

    .line 349
    move-result-object v2

    .line 350
    const/4 v3, 0x0

    .line 351
    if-eqz v7, :cond_14

    .line 353
    new-instance v4, Landroid/graphics/ColorSpace$Rgb;

    .line 355
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->h()Ljava/lang/String;

    .line 358
    move-result-object v5

    .line 359
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->V()[F

    .line 362
    move-result-object v1

    .line 363
    invoke-direct {v4, v5, v1, v6, v7}, Landroid/graphics/ColorSpace$Rgb;-><init>(Ljava/lang/String;[F[FLandroid/graphics/ColorSpace$Rgb$TransferParameters;)V

    .line 366
    aget v1, v2, v3

    .line 368
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 371
    move-result v1

    .line 372
    if-eqz v1, :cond_12

    .line 374
    goto :goto_1

    .line 375
    :cond_12
    invoke-virtual {v4}, Landroid/graphics/ColorSpace$Rgb;->getTransform()[F

    .line 378
    move-result-object v1

    .line 379
    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([F[F)Z

    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_13

    .line 385
    :goto_1
    return-object v4

    .line 386
    :cond_13
    new-instance v1, Landroid/graphics/ColorSpace$Rgb;

    .line 388
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->h()Ljava/lang/String;

    .line 391
    move-result-object v0

    .line 392
    invoke-direct {v1, v0, v2, v7}, Landroid/graphics/ColorSpace$Rgb;-><init>(Ljava/lang/String;[FLandroid/graphics/ColorSpace$Rgb$TransferParameters;)V

    .line 395
    return-object v1

    .line 396
    :cond_14
    new-instance v2, Landroid/graphics/ColorSpace$Rgb;

    .line 398
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->h()Ljava/lang/String;

    .line 401
    move-result-object v4

    .line 402
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->V()[F

    .line 405
    move-result-object v5

    .line 406
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->Q()Lkotlin/jvm/functions/Function1;

    .line 409
    move-result-object v0

    .line 410
    new-instance v7, Landroidx/compose/ui/graphics/p2;

    .line 412
    invoke-direct {v7, v0}, Landroidx/compose/ui/graphics/p2;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 415
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/colorspace/j0;->K()Lkotlin/jvm/functions/Function1;

    .line 418
    move-result-object v0

    .line 419
    new-instance v8, Landroidx/compose/ui/graphics/q2;

    .line 421
    invoke-direct {v8, v0}, Landroidx/compose/ui/graphics/q2;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 424
    invoke-virtual {v1, v3}, Landroidx/compose/ui/graphics/colorspace/j0;->f(I)F

    .line 427
    move-result v9

    .line 428
    invoke-virtual {v1, v3}, Landroidx/compose/ui/graphics/colorspace/j0;->e(I)F

    .line 431
    move-result v10

    .line 432
    move-object v3, v2

    .line 433
    invoke-direct/range {v3 .. v10}, Landroid/graphics/ColorSpace$Rgb;-><init>(Ljava/lang/String;[F[FLjava/util/function/DoubleUnaryOperator;Ljava/util/function/DoubleUnaryOperator;FF)V

    .line 436
    return-object v3

    .line 437
    :cond_15
    sget-object v0, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 439
    invoke-static {v0}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 442
    move-result-object v0

    .line 443
    return-object v0
.end method

.method private static final f(Lkotlin/jvm/functions/Function1;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Number;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method private static final g(Lkotlin/jvm/functions/Function1;D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Number;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final h(Landroid/graphics/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/c;
    .locals 26
    .param p0    # Landroid/graphics/ColorSpace;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroid/graphics/ColorSpace;->getId()I

    .line 6
    move-result v1

    .line 7
    sget-object v2, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 12
    move-result v2

    .line 13
    if-ne v1, v2, :cond_0

    .line 15
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 20
    move-result-object v0

    .line 21
    return-object v0

    .line 22
    :cond_0
    sget-object v2, Landroid/graphics/ColorSpace$Named;->ACES:Landroid/graphics/ColorSpace$Named;

    .line 24
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 27
    move-result v2

    .line 28
    if-ne v1, v2, :cond_1

    .line 30
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->m()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_1
    sget-object v2, Landroid/graphics/ColorSpace$Named;->ACESCG:Landroid/graphics/ColorSpace$Named;

    .line 39
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 42
    move-result v2

    .line 43
    if-ne v1, v2, :cond_2

    .line 45
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->n()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :cond_2
    sget-object v2, Landroid/graphics/ColorSpace$Named;->ADOBE_RGB:Landroid/graphics/ColorSpace$Named;

    .line 54
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 57
    move-result v2

    .line 58
    if-ne v1, v2, :cond_3

    .line 60
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 62
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->o()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 65
    move-result-object v0

    .line 66
    return-object v0

    .line 67
    :cond_3
    sget-object v2, Landroid/graphics/ColorSpace$Named;->BT2020:Landroid/graphics/ColorSpace$Named;

    .line 69
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 72
    move-result v2

    .line 73
    if-ne v1, v2, :cond_4

    .line 75
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 77
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->p()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :cond_4
    sget-object v2, Landroid/graphics/ColorSpace$Named;->BT709:Landroid/graphics/ColorSpace$Named;

    .line 84
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 87
    move-result v2

    .line 88
    if-ne v1, v2, :cond_5

    .line 90
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 92
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->v()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 95
    move-result-object v0

    .line 96
    return-object v0

    .line 97
    :cond_5
    sget-object v2, Landroid/graphics/ColorSpace$Named;->CIE_LAB:Landroid/graphics/ColorSpace$Named;

    .line 99
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 102
    move-result v2

    .line 103
    if-ne v1, v2, :cond_6

    .line 105
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 107
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->w()Landroidx/compose/ui/graphics/colorspace/c;

    .line 110
    move-result-object v0

    .line 111
    return-object v0

    .line 112
    :cond_6
    sget-object v2, Landroid/graphics/ColorSpace$Named;->CIE_XYZ:Landroid/graphics/ColorSpace$Named;

    .line 114
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 117
    move-result v2

    .line 118
    if-ne v1, v2, :cond_7

    .line 120
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 122
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->x()Landroidx/compose/ui/graphics/colorspace/c;

    .line 125
    move-result-object v0

    .line 126
    return-object v0

    .line 127
    :cond_7
    sget-object v2, Landroid/graphics/ColorSpace$Named;->DCI_P3:Landroid/graphics/ColorSpace$Named;

    .line 129
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 132
    move-result v2

    .line 133
    if-ne v1, v2, :cond_8

    .line 135
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 137
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->A()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 140
    move-result-object v0

    .line 141
    return-object v0

    .line 142
    :cond_8
    sget-object v2, Landroid/graphics/ColorSpace$Named;->DISPLAY_P3:Landroid/graphics/ColorSpace$Named;

    .line 144
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 147
    move-result v2

    .line 148
    if-ne v1, v2, :cond_9

    .line 150
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 152
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->B()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 155
    move-result-object v0

    .line 156
    return-object v0

    .line 157
    :cond_9
    sget-object v2, Landroid/graphics/ColorSpace$Named;->EXTENDED_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 159
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 162
    move-result v2

    .line 163
    if-ne v1, v2, :cond_a

    .line 165
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 167
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->C()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 170
    move-result-object v0

    .line 171
    return-object v0

    .line 172
    :cond_a
    sget-object v2, Landroid/graphics/ColorSpace$Named;->LINEAR_EXTENDED_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 174
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 177
    move-result v2

    .line 178
    if-ne v1, v2, :cond_b

    .line 180
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 182
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->D()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 185
    move-result-object v0

    .line 186
    return-object v0

    .line 187
    :cond_b
    sget-object v2, Landroid/graphics/ColorSpace$Named;->LINEAR_SRGB:Landroid/graphics/ColorSpace$Named;

    .line 189
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 192
    move-result v2

    .line 193
    if-ne v1, v2, :cond_c

    .line 195
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 197
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->E()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 200
    move-result-object v0

    .line 201
    return-object v0

    .line 202
    :cond_c
    sget-object v2, Landroid/graphics/ColorSpace$Named;->NTSC_1953:Landroid/graphics/ColorSpace$Named;

    .line 204
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 207
    move-result v2

    .line 208
    if-ne v1, v2, :cond_d

    .line 210
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 212
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->F()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 215
    move-result-object v0

    .line 216
    return-object v0

    .line 217
    :cond_d
    sget-object v2, Landroid/graphics/ColorSpace$Named;->PRO_PHOTO_RGB:Landroid/graphics/ColorSpace$Named;

    .line 219
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 222
    move-result v2

    .line 223
    if-ne v1, v2, :cond_e

    .line 225
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 227
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->I()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 230
    move-result-object v0

    .line 231
    return-object v0

    .line 232
    :cond_e
    sget-object v2, Landroid/graphics/ColorSpace$Named;->SMPTE_C:Landroid/graphics/ColorSpace$Named;

    .line 234
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 237
    move-result v2

    .line 238
    if-ne v1, v2, :cond_f

    .line 240
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 242
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->J()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 245
    move-result-object v0

    .line 246
    return-object v0

    .line 247
    :cond_f
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 249
    const/16 v2, 0x22

    .line 251
    if-lt v1, v2, :cond_10

    .line 253
    invoke-virtual {v0}, Landroid/graphics/ColorSpace;->getId()I

    .line 256
    move-result v1

    .line 257
    invoke-static {v1}, Landroidx/compose/ui/graphics/w2;->b(I)Landroidx/compose/ui/graphics/colorspace/c;

    .line 260
    move-result-object v1

    .line 261
    sget-object v2, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 263
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/colorspace/k;->N()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 266
    move-result-object v2

    .line 267
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    move-result v2

    .line 271
    if-nez v2, :cond_10

    .line 273
    return-object v1

    .line 274
    :cond_10
    instance-of v1, v0, Landroid/graphics/ColorSpace$Rgb;

    .line 276
    if-eqz v1, :cond_13

    .line 278
    move-object v1, v0

    .line 279
    check-cast v1, Landroid/graphics/ColorSpace$Rgb;

    .line 281
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getTransferParameters()Landroid/graphics/ColorSpace$Rgb$TransferParameters;

    .line 284
    move-result-object v2

    .line 285
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 288
    move-result-object v3

    .line 289
    array-length v3, v3

    .line 290
    const/4 v4, 0x3

    .line 291
    const/4 v5, 0x1

    .line 292
    const/4 v6, 0x0

    .line 293
    if-ne v3, v4, :cond_11

    .line 295
    new-instance v3, Landroidx/compose/ui/graphics/colorspace/o0;

    .line 297
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 300
    move-result-object v4

    .line 301
    aget v4, v4, v6

    .line 303
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 306
    move-result-object v7

    .line 307
    aget v5, v7, v5

    .line 309
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 312
    move-result-object v7

    .line 313
    const/4 v8, 0x2

    .line 314
    aget v7, v7, v8

    .line 316
    invoke-direct {v3, v4, v5, v7}, Landroidx/compose/ui/graphics/colorspace/o0;-><init>(FFF)V

    .line 319
    :goto_0
    move-object v10, v3

    .line 320
    goto :goto_1

    .line 321
    :cond_11
    new-instance v3, Landroidx/compose/ui/graphics/colorspace/o0;

    .line 323
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 326
    move-result-object v4

    .line 327
    aget v4, v4, v6

    .line 329
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getWhitePoint()[F

    .line 332
    move-result-object v7

    .line 333
    aget v5, v7, v5

    .line 335
    invoke-direct {v3, v4, v5}, Landroidx/compose/ui/graphics/colorspace/o0;-><init>(FF)V

    .line 338
    goto :goto_0

    .line 339
    :goto_1
    if-eqz v2, :cond_12

    .line 341
    new-instance v11, Landroidx/compose/ui/graphics/colorspace/m0;

    .line 343
    iget-wide v12, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->g:D

    .line 345
    iget-wide v14, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->a:D

    .line 347
    iget-wide v3, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->b:D

    .line 349
    iget-wide v7, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->c:D

    .line 351
    move-wide/from16 v18, v7

    .line 353
    iget-wide v6, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->d:D

    .line 355
    iget-wide v8, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->e:D

    .line 357
    move-wide/from16 v20, v6

    .line 359
    iget-wide v5, v2, Landroid/graphics/ColorSpace$Rgb$TransferParameters;->f:D

    .line 361
    move-wide/from16 v16, v3

    .line 363
    move-wide/from16 v24, v5

    .line 365
    move-wide/from16 v22, v8

    .line 367
    invoke-direct/range {v11 .. v25}, Landroidx/compose/ui/graphics/colorspace/m0;-><init>(DDDDDDD)V

    .line 370
    :goto_2
    move-object/from16 v16, v11

    .line 372
    goto :goto_3

    .line 373
    :cond_12
    const/4 v11, 0x0

    .line 374
    goto :goto_2

    .line 375
    :goto_3
    new-instance v7, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 377
    invoke-virtual {v1}, Landroid/graphics/ColorSpace;->getName()Ljava/lang/String;

    .line 380
    move-result-object v8

    .line 381
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getPrimaries()[F

    .line 384
    move-result-object v9

    .line 385
    invoke-virtual {v1}, Landroid/graphics/ColorSpace$Rgb;->getTransform()[F

    .line 388
    move-result-object v11

    .line 389
    new-instance v12, Landroidx/compose/ui/graphics/r2;

    .line 391
    invoke-direct {v12, v0}, Landroidx/compose/ui/graphics/r2;-><init>(Landroid/graphics/ColorSpace;)V

    .line 394
    new-instance v13, Landroidx/compose/ui/graphics/s2;

    .line 396
    invoke-direct {v13, v0}, Landroidx/compose/ui/graphics/s2;-><init>(Landroid/graphics/ColorSpace;)V

    .line 399
    const/4 v5, 0x0

    .line 400
    invoke-virtual {v1, v5}, Landroid/graphics/ColorSpace$Rgb;->getMinValue(I)F

    .line 403
    move-result v14

    .line 404
    invoke-virtual {v1, v5}, Landroid/graphics/ColorSpace$Rgb;->getMaxValue(I)F

    .line 407
    move-result v15

    .line 408
    invoke-virtual {v1}, Landroid/graphics/ColorSpace;->getId()I

    .line 411
    move-result v17

    .line 412
    invoke-direct/range {v7 .. v17}, Landroidx/compose/ui/graphics/colorspace/j0;-><init>(Ljava/lang/String;[FLandroidx/compose/ui/graphics/colorspace/o0;[FLandroidx/compose/ui/graphics/colorspace/n;Landroidx/compose/ui/graphics/colorspace/n;FFLandroidx/compose/ui/graphics/colorspace/m0;I)V

    .line 415
    return-object v7

    .line 416
    :cond_13
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 418
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 421
    move-result-object v0

    .line 422
    return-object v0
.end method

.method private static final i(Landroid/graphics/ColorSpace;D)D
    .locals 0

    .prologue
    .line 1
    check-cast p0, Landroid/graphics/ColorSpace$Rgb;

    .line 3
    invoke-virtual {p0}, Landroid/graphics/ColorSpace$Rgb;->getOetf()Ljava/util/function/DoubleUnaryOperator;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, Ljava/util/function/DoubleUnaryOperator;->applyAsDouble(D)D

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method private static final j(Landroid/graphics/ColorSpace;D)D
    .locals 0

    .prologue
    .line 1
    check-cast p0, Landroid/graphics/ColorSpace$Rgb;

    .line 3
    invoke-virtual {p0}, Landroid/graphics/ColorSpace$Rgb;->getEotf()Ljava/util/function/DoubleUnaryOperator;

    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0, p1, p2}, Ljava/util/function/DoubleUnaryOperator;->applyAsDouble(D)D

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method
