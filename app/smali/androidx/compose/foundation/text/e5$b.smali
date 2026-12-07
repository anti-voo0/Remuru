.class public final Landroidx/compose/foundation/text/e5$b;
.super Ljava/lang/Object;
.source "KeyMapping.kt"

# interfaces
.implements Landroidx/compose/foundation/text/d5;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/e5;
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
        "androidx/compose/foundation/text/e5$b",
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
.field final synthetic a:Landroidx/compose/foundation/text/d5;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/d5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/e5$b;->a:Landroidx/compose/foundation/text/d5;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;
    .locals 7

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/h5;->a(Landroid/view/KeyEvent;)I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 12
    move-result-wide v1

    .line 13
    sget-object v3, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/input/key/b;->n()J

    .line 21
    move-result-wide v3

    .line 22
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_5

    .line 29
    sget-object v1, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/foundation/text/g5;->i()I

    .line 37
    move-result v1

    .line 38
    if-ne v0, v1, :cond_0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 44
    move-result v1

    .line 45
    if-ne v0, v1, :cond_1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-static {}, Landroidx/compose/foundation/text/g5;->k()I

    .line 51
    move-result v1

    .line 52
    if-ne v0, v1, :cond_2

    .line 54
    :goto_0
    sget-object v0, Landroidx/compose/foundation/text/b5;->DELETE_PREV_CHAR:Landroidx/compose/foundation/text/b5;

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    invoke-static {}, Landroidx/compose/foundation/text/g5;->d()I

    .line 60
    move-result v1

    .line 61
    if-ne v0, v1, :cond_3

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-static {}, Landroidx/compose/foundation/text/g5;->g()I

    .line 67
    move-result v1

    .line 68
    if-ne v0, v1, :cond_4

    .line 70
    :goto_1
    sget-object v0, Landroidx/compose/foundation/text/b5;->DELETE_PREV_WORD:Landroidx/compose/foundation/text/b5;

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move-object v0, v4

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    invoke-static {}, Landroidx/compose/ui/input/key/b;->E0()J

    .line 78
    move-result-wide v5

    .line 79
    invoke-static {v1, v2, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_6

    .line 85
    invoke-static {}, Landroidx/compose/ui/input/key/b;->x2()J

    .line 88
    move-result-wide v5

    .line 89
    invoke-static {v1, v2, v5, v6}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_4

    .line 95
    :cond_6
    sget-object v1, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    invoke-static {}, Landroidx/compose/foundation/text/g5;->i()I

    .line 103
    move-result v1

    .line 104
    if-ne v0, v1, :cond_7

    .line 106
    goto :goto_2

    .line 107
    :cond_7
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 110
    move-result v1

    .line 111
    if-ne v0, v1, :cond_8

    .line 113
    goto :goto_2

    .line 114
    :cond_8
    invoke-static {}, Landroidx/compose/foundation/text/g5;->d()I

    .line 117
    move-result v1

    .line 118
    if-ne v0, v1, :cond_9

    .line 120
    goto :goto_2

    .line 121
    :cond_9
    invoke-static {}, Landroidx/compose/foundation/text/g5;->g()I

    .line 124
    move-result v1

    .line 125
    if-ne v0, v1, :cond_4

    .line 127
    :goto_2
    sget-object v0, Landroidx/compose/foundation/text/b5;->NEW_LINE:Landroidx/compose/foundation/text/b5;

    .line 129
    :goto_3
    if-eqz v0, :cond_a

    .line 131
    return-object v0

    .line 132
    :cond_a
    invoke-static {p1}, Landroidx/compose/foundation/text/h5;->a(Landroid/view/KeyEvent;)I

    .line 135
    move-result v0

    .line 136
    sget-object v1, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 138
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    invoke-static {}, Landroidx/compose/foundation/text/g5;->g()I

    .line 144
    move-result v1

    .line 145
    if-ne v0, v1, :cond_12

    .line 147
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 150
    move-result v0

    .line 151
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 154
    move-result-wide v0

    .line 155
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 158
    move-result-wide v2

    .line 159
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 162
    move-result v2

    .line 163
    if-nez v2, :cond_11

    .line 165
    invoke-static {}, Landroidx/compose/ui/input/key/b;->s2()J

    .line 168
    move-result-wide v2

    .line 169
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_b

    .line 175
    goto :goto_6

    .line 176
    :cond_b
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 179
    move-result-wide v2

    .line 180
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 183
    move-result v2

    .line 184
    if-nez v2, :cond_10

    .line 186
    invoke-static {}, Landroidx/compose/ui/input/key/b;->t2()J

    .line 189
    move-result-wide v2

    .line 190
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_c

    .line 196
    goto :goto_5

    .line 197
    :cond_c
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 200
    move-result-wide v2

    .line 201
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 204
    move-result v2

    .line 205
    if-nez v2, :cond_f

    .line 207
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u2()J

    .line 210
    move-result-wide v2

    .line 211
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_d

    .line 217
    goto :goto_4

    .line 218
    :cond_d
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 221
    move-result-wide v2

    .line 222
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 225
    move-result v2

    .line 226
    if-nez v2, :cond_e

    .line 228
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r2()J

    .line 231
    move-result-wide v2

    .line 232
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_22

    .line 238
    :cond_e
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_NEXT_PARAGRAPH:Landroidx/compose/foundation/text/b5;

    .line 240
    goto/16 :goto_c

    .line 242
    :cond_f
    :goto_4
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_PREV_PARAGRAPH:Landroidx/compose/foundation/text/b5;

    .line 244
    goto/16 :goto_c

    .line 246
    :cond_10
    :goto_5
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_RIGHT_WORD:Landroidx/compose/foundation/text/b5;

    .line 248
    goto/16 :goto_c

    .line 250
    :cond_11
    :goto_6
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_LEFT_WORD:Landroidx/compose/foundation/text/b5;

    .line 252
    goto/16 :goto_c

    .line 254
    :cond_12
    invoke-static {}, Landroidx/compose/foundation/text/g5;->d()I

    .line 257
    move-result v1

    .line 258
    if-ne v0, v1, :cond_1d

    .line 260
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 263
    move-result v0

    .line 264
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 267
    move-result-wide v0

    .line 268
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 271
    move-result-wide v2

    .line 272
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 275
    move-result v2

    .line 276
    if-nez v2, :cond_1c

    .line 278
    invoke-static {}, Landroidx/compose/ui/input/key/b;->s2()J

    .line 281
    move-result-wide v2

    .line 282
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 285
    move-result v2

    .line 286
    if-eqz v2, :cond_13

    .line 288
    goto/16 :goto_a

    .line 290
    :cond_13
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 293
    move-result-wide v2

    .line 294
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 297
    move-result v2

    .line 298
    if-nez v2, :cond_1b

    .line 300
    invoke-static {}, Landroidx/compose/ui/input/key/b;->t2()J

    .line 303
    move-result-wide v2

    .line 304
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 307
    move-result v2

    .line 308
    if-eqz v2, :cond_14

    .line 310
    goto :goto_9

    .line 311
    :cond_14
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 314
    move-result-wide v2

    .line 315
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 318
    move-result v2

    .line 319
    if-nez v2, :cond_1a

    .line 321
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u2()J

    .line 324
    move-result-wide v2

    .line 325
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 328
    move-result v2

    .line 329
    if-eqz v2, :cond_15

    .line 331
    goto :goto_8

    .line 332
    :cond_15
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 335
    move-result-wide v2

    .line 336
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 339
    move-result v2

    .line 340
    if-nez v2, :cond_19

    .line 342
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r2()J

    .line 345
    move-result-wide v2

    .line 346
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_16

    .line 352
    goto :goto_7

    .line 353
    :cond_16
    invoke-static {}, Landroidx/compose/ui/input/key/b;->d1()J

    .line 356
    move-result-wide v2

    .line 357
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 360
    move-result v2

    .line 361
    if-eqz v2, :cond_17

    .line 363
    sget-object v4, Landroidx/compose/foundation/text/b5;->DELETE_PREV_CHAR:Landroidx/compose/foundation/text/b5;

    .line 365
    goto/16 :goto_c

    .line 367
    :cond_17
    invoke-static {}, Landroidx/compose/ui/input/key/b;->p0()J

    .line 370
    move-result-wide v2

    .line 371
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 374
    move-result v2

    .line 375
    if-eqz v2, :cond_18

    .line 377
    sget-object v4, Landroidx/compose/foundation/text/b5;->DELETE_NEXT_WORD:Landroidx/compose/foundation/text/b5;

    .line 379
    goto/16 :goto_c

    .line 381
    :cond_18
    invoke-static {}, Landroidx/compose/ui/input/key/b;->m()J

    .line 384
    move-result-wide v2

    .line 385
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 388
    move-result v0

    .line 389
    if-eqz v0, :cond_22

    .line 391
    sget-object v4, Landroidx/compose/foundation/text/b5;->DESELECT:Landroidx/compose/foundation/text/b5;

    .line 393
    goto :goto_c

    .line 394
    :cond_19
    :goto_7
    sget-object v4, Landroidx/compose/foundation/text/b5;->NEXT_PARAGRAPH:Landroidx/compose/foundation/text/b5;

    .line 396
    goto :goto_c

    .line 397
    :cond_1a
    :goto_8
    sget-object v4, Landroidx/compose/foundation/text/b5;->PREV_PARAGRAPH:Landroidx/compose/foundation/text/b5;

    .line 399
    goto :goto_c

    .line 400
    :cond_1b
    :goto_9
    sget-object v4, Landroidx/compose/foundation/text/b5;->RIGHT_WORD:Landroidx/compose/foundation/text/b5;

    .line 402
    goto :goto_c

    .line 403
    :cond_1c
    :goto_a
    sget-object v4, Landroidx/compose/foundation/text/b5;->LEFT_WORD:Landroidx/compose/foundation/text/b5;

    .line 405
    goto :goto_c

    .line 406
    :cond_1d
    invoke-static {}, Landroidx/compose/foundation/text/g5;->j()I

    .line 409
    move-result v1

    .line 410
    if-ne v0, v1, :cond_21

    .line 412
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 415
    move-result v0

    .line 416
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 419
    move-result-wide v0

    .line 420
    invoke-static {}, Landroidx/compose/ui/input/key/b;->S1()J

    .line 423
    move-result-wide v2

    .line 424
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 427
    move-result v2

    .line 428
    if-nez v2, :cond_20

    .line 430
    invoke-static {}, Landroidx/compose/ui/input/key/b;->C2()J

    .line 433
    move-result-wide v2

    .line 434
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 437
    move-result v2

    .line 438
    if-eqz v2, :cond_1e

    .line 440
    goto :goto_b

    .line 441
    :cond_1e
    invoke-static {}, Landroidx/compose/ui/input/key/b;->R1()J

    .line 444
    move-result-wide v2

    .line 445
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 448
    move-result v2

    .line 449
    if-nez v2, :cond_1f

    .line 451
    invoke-static {}, Landroidx/compose/ui/input/key/b;->B2()J

    .line 454
    move-result-wide v2

    .line 455
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 458
    move-result v0

    .line 459
    if-eqz v0, :cond_22

    .line 461
    :cond_1f
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_LINE_END:Landroidx/compose/foundation/text/b5;

    .line 463
    goto :goto_c

    .line 464
    :cond_20
    :goto_b
    sget-object v4, Landroidx/compose/foundation/text/b5;->SELECT_LINE_START:Landroidx/compose/foundation/text/b5;

    .line 466
    goto :goto_c

    .line 467
    :cond_21
    invoke-static {}, Landroidx/compose/foundation/text/g5;->a()I

    .line 470
    move-result v1

    .line 471
    if-ne v0, v1, :cond_22

    .line 473
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 476
    move-result v0

    .line 477
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 480
    move-result-wide v0

    .line 481
    invoke-static {}, Landroidx/compose/ui/input/key/b;->p0()J

    .line 484
    move-result-wide v2

    .line 485
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 488
    move-result v0

    .line 489
    if-eqz v0, :cond_22

    .line 491
    sget-object v4, Landroidx/compose/foundation/text/b5;->DELETE_TO_LINE_END:Landroidx/compose/foundation/text/b5;

    .line 493
    :cond_22
    :goto_c
    if-nez v4, :cond_23

    .line 495
    iget-object v0, p0, Landroidx/compose/foundation/text/e5$b;->a:Landroidx/compose/foundation/text/d5;

    .line 497
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/d5;->a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;

    .line 500
    move-result-object p1

    .line 501
    return-object p1

    .line 502
    :cond_23
    return-object v4
.end method
