.class public final Landroidx/compose/foundation/text/e5$a;
.super Ljava/lang/Object;
.source "KeyMapping.kt"

# interfaces
.implements Landroidx/compose/foundation/text/d5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/e5;->a(I)Landroidx/compose/foundation/text/d5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/compose/foundation/text/e5$a",
        "Landroidx/compose/foundation/text/d5;",
        "Landroidx/compose/ui/input/key/c;",
        "event",
        "Landroidx/compose/foundation/text/b5;",
        "a",
        "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/text/e5$a;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;
    .locals 6

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/h5;->a(Landroid/view/KeyEvent;)I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/foundation/text/e5$a;->a:I

    .line 7
    sget-object v2, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 15
    move-result v3

    .line 16
    or-int/2addr v1, v3

    .line 17
    const/4 v3, 0x0

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 27
    move-result-wide v0

    .line 28
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/input/key/b;->H4()J

    .line 36
    move-result-wide v4

    .line 37
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 43
    sget-object p1, Landroidx/compose/foundation/text/b5;->REDO:Landroidx/compose/foundation/text/b5;

    .line 45
    return-object p1

    .line 46
    :cond_0
    return-object v3

    .line 47
    :cond_1
    iget v1, p0, Landroidx/compose/foundation/text/e5$a;->a:I

    .line 49
    if-ne v0, v1, :cond_9

    .line 51
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 54
    move-result p1

    .line 55
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 58
    move-result-wide v0

    .line 59
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    invoke-static {}, Landroidx/compose/ui/input/key/b;->Y()J

    .line 67
    move-result-wide v4

    .line 68
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_8

    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Landroidx/compose/ui/input/key/b;->k1()J

    .line 80
    move-result-wide v4

    .line 81
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_8

    .line 87
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {}, Landroidx/compose/ui/input/key/b;->z2()J

    .line 93
    move-result-wide v4

    .line 94
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_2

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w4()J

    .line 107
    move-result-wide v4

    .line 108
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_3

    .line 114
    sget-object p1, Landroidx/compose/foundation/text/b5;->PASTE:Landroidx/compose/foundation/text/b5;

    .line 116
    return-object p1

    .line 117
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E4()J

    .line 123
    move-result-wide v4

    .line 124
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_4

    .line 130
    sget-object p1, Landroidx/compose/foundation/text/b5;->CUT:Landroidx/compose/foundation/text/b5;

    .line 132
    return-object p1

    .line 133
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    invoke-static {}, Landroidx/compose/ui/input/key/b;->a()J

    .line 139
    move-result-wide v4

    .line 140
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_5

    .line 146
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_ALL:Landroidx/compose/foundation/text/b5;

    .line 148
    return-object p1

    .line 149
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    invoke-static {}, Landroidx/compose/ui/input/key/b;->F4()J

    .line 155
    move-result-wide v4

    .line 156
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_6

    .line 162
    sget-object p1, Landroidx/compose/foundation/text/b5;->REDO:Landroidx/compose/foundation/text/b5;

    .line 164
    return-object p1

    .line 165
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    invoke-static {}, Landroidx/compose/ui/input/key/b;->H4()J

    .line 171
    move-result-wide v4

    .line 172
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 175
    move-result p1

    .line 176
    if-eqz p1, :cond_7

    .line 178
    sget-object p1, Landroidx/compose/foundation/text/b5;->UNDO:Landroidx/compose/foundation/text/b5;

    .line 180
    return-object p1

    .line 181
    :cond_7
    return-object v3

    .line 182
    :cond_8
    :goto_0
    sget-object p1, Landroidx/compose/foundation/text/b5;->COPY:Landroidx/compose/foundation/text/b5;

    .line 184
    return-object p1

    .line 185
    :cond_9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 191
    move-result v1

    .line 192
    if-ne v0, v1, :cond_1c

    .line 194
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 197
    move-result p1

    .line 198
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 201
    move-result-wide v0

    .line 202
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 204
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 210
    move-result-wide v4

    .line 211
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 214
    move-result v2

    .line 215
    if-nez v2, :cond_1b

    .line 217
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 220
    invoke-static {}, Landroidx/compose/ui/input/key/b;->s2()J

    .line 223
    move-result-wide v4

    .line 224
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_a

    .line 230
    goto/16 :goto_9

    .line 232
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 238
    move-result-wide v4

    .line 239
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 242
    move-result v2

    .line 243
    if-nez v2, :cond_1a

    .line 245
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    invoke-static {}, Landroidx/compose/ui/input/key/b;->t2()J

    .line 251
    move-result-wide v4

    .line 252
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 255
    move-result v2

    .line 256
    if-eqz v2, :cond_b

    .line 258
    goto/16 :goto_8

    .line 260
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 266
    move-result-wide v4

    .line 267
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 270
    move-result v2

    .line 271
    if-nez v2, :cond_19

    .line 273
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u2()J

    .line 279
    move-result-wide v4

    .line 280
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_c

    .line 286
    goto/16 :goto_7

    .line 288
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 291
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 294
    move-result-wide v4

    .line 295
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 298
    move-result v2

    .line 299
    if-nez v2, :cond_18

    .line 301
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r2()J

    .line 307
    move-result-wide v4

    .line 308
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 311
    move-result v2

    .line 312
    if-eqz v2, :cond_d

    .line 314
    goto/16 :goto_6

    .line 316
    :cond_d
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 322
    move-result-wide v4

    .line 323
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 326
    move-result v2

    .line 327
    if-nez v2, :cond_17

    .line 329
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 332
    invoke-static {}, Landroidx/compose/ui/input/key/b;->F2()J

    .line 335
    move-result-wide v4

    .line 336
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_e

    .line 342
    goto/16 :goto_5

    .line 344
    :cond_e
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 350
    move-result-wide v4

    .line 351
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 354
    move-result v2

    .line 355
    if-nez v2, :cond_16

    .line 357
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 360
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E2()J

    .line 363
    move-result-wide v4

    .line 364
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 367
    move-result v2

    .line 368
    if-eqz v2, :cond_f

    .line 370
    goto :goto_4

    .line 371
    :cond_f
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 374
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 377
    move-result-wide v4

    .line 378
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 381
    move-result v2

    .line 382
    if-nez v2, :cond_15

    .line 384
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    invoke-static {}, Landroidx/compose/ui/input/key/b;->C2()J

    .line 390
    move-result-wide v4

    .line 391
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 394
    move-result v2

    .line 395
    if-eqz v2, :cond_10

    .line 397
    goto :goto_3

    .line 398
    :cond_10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 401
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 404
    move-result-wide v4

    .line 405
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 408
    move-result v2

    .line 409
    if-nez v2, :cond_14

    .line 411
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 414
    invoke-static {}, Landroidx/compose/ui/input/key/b;->B2()J

    .line 417
    move-result-wide v4

    .line 418
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 421
    move-result v2

    .line 422
    if-eqz v2, :cond_11

    .line 424
    goto :goto_2

    .line 425
    :cond_11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    invoke-static {}, Landroidx/compose/ui/input/key/b;->k1()J

    .line 431
    move-result-wide v4

    .line 432
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 435
    move-result v2

    .line 436
    if-nez v2, :cond_13

    .line 438
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 441
    invoke-static {}, Landroidx/compose/ui/input/key/b;->z2()J

    .line 444
    move-result-wide v4

    .line 445
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 448
    move-result p1

    .line 449
    if-eqz p1, :cond_12

    .line 451
    goto :goto_1

    .line 452
    :cond_12
    return-object v3

    .line 453
    :cond_13
    :goto_1
    sget-object p1, Landroidx/compose/foundation/text/b5;->PASTE:Landroidx/compose/foundation/text/b5;

    .line 455
    return-object p1

    .line 456
    :cond_14
    :goto_2
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_LINE_END:Landroidx/compose/foundation/text/b5;

    .line 458
    return-object p1

    .line 459
    :cond_15
    :goto_3
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_LINE_START:Landroidx/compose/foundation/text/b5;

    .line 461
    return-object p1

    .line 462
    :cond_16
    :goto_4
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_PAGE_DOWN:Landroidx/compose/foundation/text/b5;

    .line 464
    return-object p1

    .line 465
    :cond_17
    :goto_5
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_PAGE_UP:Landroidx/compose/foundation/text/b5;

    .line 467
    return-object p1

    .line 468
    :cond_18
    :goto_6
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_DOWN:Landroidx/compose/foundation/text/b5;

    .line 470
    return-object p1

    .line 471
    :cond_19
    :goto_7
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_UP:Landroidx/compose/foundation/text/b5;

    .line 473
    return-object p1

    .line 474
    :cond_1a
    :goto_8
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_RIGHT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 476
    return-object p1

    .line 477
    :cond_1b
    :goto_9
    sget-object p1, Landroidx/compose/foundation/text/b5;->SELECT_LEFT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 479
    return-object p1

    .line 480
    :cond_1c
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 483
    invoke-static {}, Landroidx/compose/foundation/text/g5;->i()I

    .line 486
    move-result v1

    .line 487
    if-ne v0, v1, :cond_36

    .line 489
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 492
    move-result p1

    .line 493
    invoke-static {p1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 496
    move-result-wide v0

    .line 497
    sget-object p1, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 499
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 502
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 505
    move-result-wide v4

    .line 506
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 509
    move-result v2

    .line 510
    if-nez v2, :cond_35

    .line 512
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 515
    invoke-static {}, Landroidx/compose/ui/input/key/b;->s2()J

    .line 518
    move-result-wide v4

    .line 519
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 522
    move-result v2

    .line 523
    if-eqz v2, :cond_1d

    .line 525
    goto/16 :goto_12

    .line 527
    :cond_1d
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 530
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 533
    move-result-wide v4

    .line 534
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 537
    move-result v2

    .line 538
    if-nez v2, :cond_34

    .line 540
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 543
    invoke-static {}, Landroidx/compose/ui/input/key/b;->t2()J

    .line 546
    move-result-wide v4

    .line 547
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 550
    move-result v2

    .line 551
    if-eqz v2, :cond_1e

    .line 553
    goto/16 :goto_11

    .line 555
    :cond_1e
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 558
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 561
    move-result-wide v4

    .line 562
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 565
    move-result v2

    .line 566
    if-nez v2, :cond_33

    .line 568
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 571
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u2()J

    .line 574
    move-result-wide v4

    .line 575
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 578
    move-result v2

    .line 579
    if-eqz v2, :cond_1f

    .line 581
    goto/16 :goto_10

    .line 583
    :cond_1f
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 586
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 589
    move-result-wide v4

    .line 590
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 593
    move-result v2

    .line 594
    if-nez v2, :cond_32

    .line 596
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 599
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r2()J

    .line 602
    move-result-wide v4

    .line 603
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 606
    move-result v2

    .line 607
    if-eqz v2, :cond_20

    .line 609
    goto/16 :goto_f

    .line 611
    :cond_20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 614
    invoke-static {}, Landroidx/compose/ui/input/key/b;->q0()J

    .line 617
    move-result-wide v4

    .line 618
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 621
    move-result v2

    .line 622
    if-eqz v2, :cond_21

    .line 624
    sget-object p1, Landroidx/compose/foundation/text/b5;->CENTER:Landroidx/compose/foundation/text/b5;

    .line 626
    return-object p1

    .line 627
    :cond_21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 630
    invoke-static {}, Landroidx/compose/ui/input/key/b;->N2()J

    .line 633
    move-result-wide v4

    .line 634
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 637
    move-result v2

    .line 638
    if-nez v2, :cond_31

    .line 640
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 643
    invoke-static {}, Landroidx/compose/ui/input/key/b;->F2()J

    .line 646
    move-result-wide v4

    .line 647
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 650
    move-result v2

    .line 651
    if-eqz v2, :cond_22

    .line 653
    goto/16 :goto_e

    .line 655
    :cond_22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 658
    invoke-static {}, Landroidx/compose/ui/input/key/b;->M2()J

    .line 661
    move-result-wide v4

    .line 662
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 665
    move-result v2

    .line 666
    if-nez v2, :cond_30

    .line 668
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 671
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E2()J

    .line 674
    move-result-wide v4

    .line 675
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 678
    move-result v2

    .line 679
    if-eqz v2, :cond_23

    .line 681
    goto/16 :goto_d

    .line 683
    :cond_23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 686
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 689
    move-result-wide v4

    .line 690
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 693
    move-result v2

    .line 694
    if-nez v2, :cond_2f

    .line 696
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 699
    invoke-static {}, Landroidx/compose/ui/input/key/b;->C2()J

    .line 702
    move-result-wide v4

    .line 703
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 706
    move-result v2

    .line 707
    if-eqz v2, :cond_24

    .line 709
    goto/16 :goto_c

    .line 711
    :cond_24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 714
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 717
    move-result-wide v4

    .line 718
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 721
    move-result v2

    .line 722
    if-nez v2, :cond_2e

    .line 724
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 727
    invoke-static {}, Landroidx/compose/ui/input/key/b;->B2()J

    .line 730
    move-result-wide v4

    .line 731
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 734
    move-result v2

    .line 735
    if-eqz v2, :cond_25

    .line 737
    goto/16 :goto_b

    .line 739
    :cond_25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 742
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E0()J

    .line 745
    move-result-wide v4

    .line 746
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 749
    move-result v2

    .line 750
    if-nez v2, :cond_2d

    .line 752
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 755
    invoke-static {}, Landroidx/compose/ui/input/key/b;->x2()J

    .line 758
    move-result-wide v4

    .line 759
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 762
    move-result v2

    .line 763
    if-eqz v2, :cond_26

    .line 765
    goto :goto_a

    .line 766
    :cond_26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 769
    invoke-static {}, Landroidx/compose/ui/input/key/b;->n()J

    .line 772
    move-result-wide v4

    .line 773
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 776
    move-result v2

    .line 777
    if-eqz v2, :cond_27

    .line 779
    sget-object p1, Landroidx/compose/foundation/text/b5;->DELETE_PREV_CHAR:Landroidx/compose/foundation/text/b5;

    .line 781
    return-object p1

    .line 782
    :cond_27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 785
    invoke-static {}, Landroidx/compose/ui/input/key/b;->p0()J

    .line 788
    move-result-wide v4

    .line 789
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 792
    move-result v2

    .line 793
    if-eqz v2, :cond_28

    .line 795
    sget-object p1, Landroidx/compose/foundation/text/b5;->DELETE_NEXT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 797
    return-object p1

    .line 798
    :cond_28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 801
    invoke-static {}, Landroidx/compose/ui/input/key/b;->P2()J

    .line 804
    move-result-wide v4

    .line 805
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 808
    move-result v2

    .line 809
    if-eqz v2, :cond_29

    .line 811
    sget-object p1, Landroidx/compose/foundation/text/b5;->PASTE:Landroidx/compose/foundation/text/b5;

    .line 813
    return-object p1

    .line 814
    :cond_29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 817
    invoke-static {}, Landroidx/compose/ui/input/key/b;->n0()J

    .line 820
    move-result-wide v4

    .line 821
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 824
    move-result v2

    .line 825
    if-eqz v2, :cond_2a

    .line 827
    sget-object p1, Landroidx/compose/foundation/text/b5;->CUT:Landroidx/compose/foundation/text/b5;

    .line 829
    return-object p1

    .line 830
    :cond_2a
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 833
    invoke-static {}, Landroidx/compose/ui/input/key/b;->k0()J

    .line 836
    move-result-wide v4

    .line 837
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 840
    move-result v2

    .line 841
    if-eqz v2, :cond_2b

    .line 843
    sget-object p1, Landroidx/compose/foundation/text/b5;->COPY:Landroidx/compose/foundation/text/b5;

    .line 845
    return-object p1

    .line 846
    :cond_2b
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 849
    invoke-static {}, Landroidx/compose/ui/input/key/b;->J3()J

    .line 852
    move-result-wide v4

    .line 853
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 856
    move-result p1

    .line 857
    if-eqz p1, :cond_2c

    .line 859
    sget-object p1, Landroidx/compose/foundation/text/b5;->TAB:Landroidx/compose/foundation/text/b5;

    .line 861
    return-object p1

    .line 862
    :cond_2c
    return-object v3

    .line 863
    :cond_2d
    :goto_a
    sget-object p1, Landroidx/compose/foundation/text/b5;->NEW_LINE:Landroidx/compose/foundation/text/b5;

    .line 865
    return-object p1

    .line 866
    :cond_2e
    :goto_b
    sget-object p1, Landroidx/compose/foundation/text/b5;->LINE_END:Landroidx/compose/foundation/text/b5;

    .line 868
    return-object p1

    .line 869
    :cond_2f
    :goto_c
    sget-object p1, Landroidx/compose/foundation/text/b5;->LINE_START:Landroidx/compose/foundation/text/b5;

    .line 871
    return-object p1

    .line 872
    :cond_30
    :goto_d
    sget-object p1, Landroidx/compose/foundation/text/b5;->PAGE_DOWN:Landroidx/compose/foundation/text/b5;

    .line 874
    return-object p1

    .line 875
    :cond_31
    :goto_e
    sget-object p1, Landroidx/compose/foundation/text/b5;->PAGE_UP:Landroidx/compose/foundation/text/b5;

    .line 877
    return-object p1

    .line 878
    :cond_32
    :goto_f
    sget-object p1, Landroidx/compose/foundation/text/b5;->DOWN:Landroidx/compose/foundation/text/b5;

    .line 880
    return-object p1

    .line 881
    :cond_33
    :goto_10
    sget-object p1, Landroidx/compose/foundation/text/b5;->UP:Landroidx/compose/foundation/text/b5;

    .line 883
    return-object p1

    .line 884
    :cond_34
    :goto_11
    sget-object p1, Landroidx/compose/foundation/text/b5;->RIGHT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 886
    return-object p1

    .line 887
    :cond_35
    :goto_12
    sget-object p1, Landroidx/compose/foundation/text/b5;->LEFT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 889
    return-object p1

    .line 890
    :cond_36
    return-object v3
.end method
