.class public final Landroidx/media3/container/i$e;
.super Ljava/lang/Object;
.source "ObuParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/container/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:Z

.field public final k:I

.field public final l:Z

.field public final m:Z

.field public final n:Z

.field public final o:Z

.field public final p:Z

.field public final q:I

.field public final r:B

.field public final s:B

.field public final t:B


# direct methods
.method private constructor <init>(Landroidx/media3/container/i$d;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/container/i$c;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget v0, p1, Landroidx/media3/container/i$d;->a:I

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v2, :cond_0

    .line 10
    move v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v1

    .line 13
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 16
    iget-object v0, p1, Landroidx/media3/container/i$d;->b:Ljava/nio/ByteBuffer;

    .line 18
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 21
    move-result v0

    .line 22
    new-array v3, v0, [B

    .line 24
    iget-object p1, p1, Landroidx/media3/container/i$d;->b:Ljava/nio/ByteBuffer;

    .line 26
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 33
    new-instance p1, Landroidx/media3/common/util/r0;

    .line 35
    invoke-direct {p1, v3, v0}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 38
    const/4 v0, 0x3

    .line 39
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 42
    move-result v3

    .line 43
    iput v3, p0, Landroidx/media3/container/i$e;->g:I

    .line 45
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 48
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 51
    move-result v3

    .line 52
    iput-boolean v3, p0, Landroidx/media3/container/i$e;->a:Z

    .line 54
    const/4 v4, 0x5

    .line 55
    const/4 v5, 0x4

    .line 56
    if-eqz v3, :cond_1

    .line 58
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 61
    move-result v3

    .line 62
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->b:Z

    .line 64
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->j:Z

    .line 66
    move v8, v1

    .line 67
    move v9, v8

    .line 68
    goto/16 :goto_5

    .line 70
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_2

    .line 76
    invoke-static {p1}, Landroidx/media3/container/i$e;->b(Landroidx/media3/common/util/r0;)V

    .line 79
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 82
    move-result v3

    .line 83
    iput-boolean v3, p0, Landroidx/media3/container/i$e;->b:Z

    .line 85
    if-eqz v3, :cond_3

    .line 87
    const/16 v3, 0x2f

    .line 89
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 92
    goto :goto_1

    .line 93
    :cond_2
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->b:Z

    .line 95
    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 98
    move-result v3

    .line 99
    iput-boolean v3, p0, Landroidx/media3/container/i$e;->j:Z

    .line 101
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 104
    move-result v3

    .line 105
    move v6, v1

    .line 106
    move v7, v6

    .line 107
    move v8, v7

    .line 108
    move v9, v8

    .line 109
    :goto_2
    if-gt v7, v3, :cond_9

    .line 111
    const/16 v10, 0xc

    .line 113
    invoke-virtual {p1, v10}, Landroidx/media3/common/util/r0;->s(I)V

    .line 116
    const/4 v10, 0x7

    .line 117
    if-nez v7, :cond_4

    .line 119
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 122
    move-result v6

    .line 123
    if-le v6, v10, :cond_5

    .line 125
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 128
    move-result v8

    .line 129
    goto :goto_3

    .line 130
    :cond_4
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 133
    move-result v11

    .line 134
    if-le v11, v10, :cond_5

    .line 136
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 139
    :cond_5
    :goto_3
    iget-boolean v10, p0, Landroidx/media3/container/i$e;->b:Z

    .line 141
    if-eqz v10, :cond_6

    .line 143
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 146
    :cond_6
    iget-boolean v10, p0, Landroidx/media3/container/i$e;->j:Z

    .line 148
    if-eqz v10, :cond_8

    .line 150
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 153
    move-result v10

    .line 154
    if-eqz v10, :cond_8

    .line 156
    if-nez v7, :cond_7

    .line 158
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 161
    move-result v9

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 166
    :cond_8
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 168
    goto :goto_2

    .line 169
    :cond_9
    move v3, v6

    .line 170
    :goto_5
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 173
    move-result v4

    .line 174
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 177
    move-result v6

    .line 178
    add-int/2addr v4, v2

    .line 179
    invoke-virtual {p1, v4}, Landroidx/media3/common/util/r0;->s(I)V

    .line 182
    add-int/2addr v6, v2

    .line 183
    invoke-virtual {p1, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 186
    iget-boolean v4, p0, Landroidx/media3/container/i$e;->a:Z

    .line 188
    if-nez v4, :cond_a

    .line 190
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 193
    move-result v4

    .line 194
    iput-boolean v4, p0, Landroidx/media3/container/i$e;->c:Z

    .line 196
    goto :goto_6

    .line 197
    :cond_a
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->c:Z

    .line 199
    :goto_6
    iget-boolean v4, p0, Landroidx/media3/container/i$e;->c:Z

    .line 201
    if-eqz v4, :cond_b

    .line 203
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 206
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 209
    :cond_b
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 212
    iget-boolean v4, p0, Landroidx/media3/container/i$e;->a:Z

    .line 214
    const/4 v6, 0x2

    .line 215
    if-eqz v4, :cond_c

    .line 217
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->e:Z

    .line 219
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->d:Z

    .line 221
    iput v1, p0, Landroidx/media3/container/i$e;->f:I

    .line 223
    goto :goto_9

    .line 224
    :cond_c
    invoke-virtual {p1, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 227
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 230
    move-result v4

    .line 231
    if-eqz v4, :cond_d

    .line 233
    invoke-virtual {p1, v6}, Landroidx/media3/common/util/r0;->s(I)V

    .line 236
    :cond_d
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_e

    .line 242
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->d:Z

    .line 244
    goto :goto_7

    .line 245
    :cond_e
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 248
    move-result v5

    .line 249
    iput-boolean v5, p0, Landroidx/media3/container/i$e;->d:Z

    .line 251
    :goto_7
    iget-boolean v5, p0, Landroidx/media3/container/i$e;->d:Z

    .line 253
    if-eqz v5, :cond_10

    .line 255
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 258
    move-result v5

    .line 259
    if-eqz v5, :cond_f

    .line 261
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->e:Z

    .line 263
    goto :goto_8

    .line 264
    :cond_f
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 267
    move-result v5

    .line 268
    iput-boolean v5, p0, Landroidx/media3/container/i$e;->e:Z

    .line 270
    goto :goto_8

    .line 271
    :cond_10
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->e:Z

    .line 273
    :goto_8
    if-eqz v4, :cond_11

    .line 275
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 278
    move-result v4

    .line 279
    add-int/2addr v4, v2

    .line 280
    iput v4, p0, Landroidx/media3/container/i$e;->f:I

    .line 282
    goto :goto_9

    .line 283
    :cond_11
    iput v1, p0, Landroidx/media3/container/i$e;->f:I

    .line 285
    :goto_9
    iput v3, p0, Landroidx/media3/container/i$e;->h:I

    .line 287
    iput v8, p0, Landroidx/media3/container/i$e;->i:I

    .line 289
    iput v9, p0, Landroidx/media3/container/i$e;->k:I

    .line 291
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 294
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 297
    move-result v0

    .line 298
    iput-boolean v0, p0, Landroidx/media3/container/i$e;->l:Z

    .line 300
    iget v3, p0, Landroidx/media3/container/i$e;->g:I

    .line 302
    if-ne v3, v6, :cond_12

    .line 304
    if-eqz v0, :cond_12

    .line 306
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 309
    move-result v0

    .line 310
    iput-boolean v0, p0, Landroidx/media3/container/i$e;->m:Z

    .line 312
    goto :goto_a

    .line 313
    :cond_12
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->m:Z

    .line 315
    :goto_a
    iget v0, p0, Landroidx/media3/container/i$e;->g:I

    .line 317
    if-eq v0, v2, :cond_13

    .line 319
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 322
    move-result v0

    .line 323
    iput-boolean v0, p0, Landroidx/media3/container/i$e;->n:Z

    .line 325
    goto :goto_b

    .line 326
    :cond_13
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->n:Z

    .line 328
    :goto_b
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 331
    move-result v0

    .line 332
    if-eqz v0, :cond_14

    .line 334
    const/16 v0, 0x8

    .line 336
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 339
    move-result v3

    .line 340
    int-to-byte v3, v3

    .line 341
    iput-byte v3, p0, Landroidx/media3/container/i$e;->r:B

    .line 343
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 346
    move-result v3

    .line 347
    int-to-byte v3, v3

    .line 348
    iput-byte v3, p0, Landroidx/media3/container/i$e;->s:B

    .line 350
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 353
    move-result v0

    .line 354
    int-to-byte v0, v0

    .line 355
    iput-byte v0, p0, Landroidx/media3/container/i$e;->t:B

    .line 357
    goto :goto_c

    .line 358
    :cond_14
    iput-byte v1, p0, Landroidx/media3/container/i$e;->r:B

    .line 360
    iput-byte v1, p0, Landroidx/media3/container/i$e;->s:B

    .line 362
    iput-byte v1, p0, Landroidx/media3/container/i$e;->t:B

    .line 364
    :goto_c
    iget-boolean v0, p0, Landroidx/media3/container/i$e;->n:Z

    .line 366
    if-eqz v0, :cond_15

    .line 368
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 371
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->o:Z

    .line 373
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->p:Z

    .line 375
    iput v1, p0, Landroidx/media3/container/i$e;->q:I

    .line 377
    goto :goto_e

    .line 378
    :cond_15
    iget-byte v0, p0, Landroidx/media3/container/i$e;->r:B

    .line 380
    if-ne v0, v2, :cond_16

    .line 382
    iget-byte v0, p0, Landroidx/media3/container/i$e;->s:B

    .line 384
    const/16 v3, 0xd

    .line 386
    if-ne v0, v3, :cond_16

    .line 388
    iget-byte v0, p0, Landroidx/media3/container/i$e;->t:B

    .line 390
    if-nez v0, :cond_16

    .line 392
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->o:Z

    .line 394
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->p:Z

    .line 396
    iput v1, p0, Landroidx/media3/container/i$e;->q:I

    .line 398
    goto :goto_e

    .line 399
    :cond_16
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 402
    iget v0, p0, Landroidx/media3/container/i$e;->g:I

    .line 404
    if-nez v0, :cond_17

    .line 406
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->o:Z

    .line 408
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->p:Z

    .line 410
    goto :goto_d

    .line 411
    :cond_17
    if-ne v0, v2, :cond_18

    .line 413
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->o:Z

    .line 415
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->p:Z

    .line 417
    goto :goto_d

    .line 418
    :cond_18
    iget-boolean v0, p0, Landroidx/media3/container/i$e;->m:Z

    .line 420
    if-eqz v0, :cond_1a

    .line 422
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 425
    move-result v0

    .line 426
    iput-boolean v0, p0, Landroidx/media3/container/i$e;->o:Z

    .line 428
    if-eqz v0, :cond_19

    .line 430
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->g()Z

    .line 433
    move-result v0

    .line 434
    iput-boolean v0, p0, Landroidx/media3/container/i$e;->p:Z

    .line 436
    goto :goto_d

    .line 437
    :cond_19
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->p:Z

    .line 439
    goto :goto_d

    .line 440
    :cond_1a
    iput-boolean v2, p0, Landroidx/media3/container/i$e;->o:Z

    .line 442
    iput-boolean v1, p0, Landroidx/media3/container/i$e;->p:Z

    .line 444
    :goto_d
    iget-boolean v0, p0, Landroidx/media3/container/i$e;->o:Z

    .line 446
    if-eqz v0, :cond_1b

    .line 448
    iget-boolean v0, p0, Landroidx/media3/container/i$e;->p:Z

    .line 450
    if-eqz v0, :cond_1b

    .line 452
    invoke-virtual {p1, v6}, Landroidx/media3/common/util/r0;->h(I)I

    .line 455
    move-result v0

    .line 456
    iput v0, p0, Landroidx/media3/container/i$e;->q:I

    .line 458
    goto :goto_e

    .line 459
    :cond_1b
    iput v1, p0, Landroidx/media3/container/i$e;->q:I

    .line 461
    :goto_e
    invoke-virtual {p1}, Landroidx/media3/common/util/r0;->r()V

    .line 464
    return-void
.end method

.method public static a(Landroidx/media3/container/i$d;)Landroidx/media3/container/i$e;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Landroidx/media3/container/i$e;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/container/i$e;-><init>(Landroidx/media3/container/i$d;)V
    :try_end_0
    .catch Landroidx/media3/container/i$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-object v0

    .line 7
    :catch_0
    const/4 p0, 0x0

    .line 8
    return-object p0
.end method

.method private static b(Landroidx/media3/common/util/r0;)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-static {p0}, Landroidx/media3/container/i;->a(Landroidx/media3/common/util/r0;)V

    .line 15
    :cond_0
    return-void
.end method
