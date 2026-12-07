.class public Lcom/google/android/libraries/places/internal/zzcey;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Comparable;


# static fields
.field public static final zza:Lcom/google/android/libraries/places/internal/zzcey;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final zzb:[B
    .annotation build Lqd/l;
    .end annotation
.end field

.field private transient zzc:I

.field private transient zzd:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcey;

    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [B

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzcey;-><init>([B)V

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 11
    return-void
.end method

.method public constructor <init>([B)V
    .locals 1
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 11
    return-void
.end method


# virtual methods
.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 8

    .prologue
    .line 1
    check-cast p1, Lcom/google/android/libraries/places/internal/zzcey;

    .line 3
    const-string v0, "other"

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzcey;->zzj()I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcey;->zzj()I

    .line 15
    move-result v1

    .line 16
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_0
    const/4 v5, 0x1

    .line 23
    if-ge v4, v2, :cond_1

    .line 25
    invoke-virtual {p0, v4}, Lcom/google/android/libraries/places/internal/zzcey;->zzi(I)B

    .line 28
    move-result v6

    .line 29
    and-int/lit16 v6, v6, 0xff

    .line 31
    invoke-virtual {p1, v4}, Lcom/google/android/libraries/places/internal/zzcey;->zzi(I)B

    .line 34
    move-result v7

    .line 35
    and-int/lit16 v7, v7, 0xff

    .line 37
    if-ne v6, v7, :cond_0

    .line 39
    add-int/lit8 v4, v4, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    if-lt v6, v7, :cond_3

    .line 44
    return v5

    .line 45
    :cond_1
    if-ne v0, v1, :cond_2

    .line 47
    return v3

    .line 48
    :cond_2
    if-lt v0, v1, :cond_3

    .line 50
    return v5

    .line 51
    :cond_3
    const/4 p1, -0x1

    .line 52
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/google/android/libraries/places/internal/zzcey;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 10
    check-cast p1, Lcom/google/android/libraries/places/internal/zzcey;

    .line 12
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzcey;->zzj()I

    .line 15
    move-result v1

    .line 16
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 18
    array-length v4, v3

    .line 19
    if-ne v1, v4, :cond_2

    .line 21
    invoke-virtual {p1, v2, v3, v2, v4}, Lcom/google/android/libraries/places/internal/zzcey;->zzo(I[BII)Z

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 27
    return v2

    .line 28
    :cond_1
    return v0

    .line 29
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzc:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 8
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzc:I

    .line 14
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 23
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 5
    array-length v2, v1

    .line 6
    if-nez v2, :cond_0

    .line 8
    const-string v1, "[size=0]"

    .line 10
    return-object v1

    .line 11
    :cond_0
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    :goto_0
    const/16 v8, 0x40

    .line 16
    if-ge v4, v2, :cond_1f

    .line 18
    aget-byte v10, v1, v4

    .line 20
    if-ltz v10, :cond_7

    .line 22
    add-int/lit8 v11, v5, 0x1

    .line 24
    if-ne v5, v8, :cond_1

    .line 26
    goto/16 :goto_6

    .line 28
    :cond_1
    const/16 v5, 0x7f

    .line 30
    const/16 v12, 0x20

    .line 32
    const/16 v13, 0xd

    .line 34
    const/16 v14, 0xa

    .line 36
    if-eq v10, v14, :cond_3

    .line 38
    if-eq v10, v13, :cond_3

    .line 40
    if-ge v10, v12, :cond_2

    .line 42
    :goto_1
    const/4 v6, -0x1

    .line 43
    goto/16 :goto_6

    .line 45
    :cond_2
    if-lt v10, v5, :cond_3

    .line 47
    goto :goto_1

    .line 48
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 50
    add-int/lit8 v4, v4, 0x1

    .line 52
    :goto_2
    if-ge v4, v2, :cond_6

    .line 54
    aget-byte v10, v1, v4

    .line 56
    if-ltz v10, :cond_6

    .line 58
    add-int/lit8 v4, v4, 0x1

    .line 60
    add-int/lit8 v15, v11, 0x1

    .line 62
    if-eq v11, v8, :cond_1f

    .line 64
    if-eq v10, v14, :cond_5

    .line 66
    if-eq v10, v13, :cond_5

    .line 68
    if-ge v10, v12, :cond_4

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    if-lt v10, v5, :cond_5

    .line 73
    goto :goto_1

    .line 74
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 76
    move v11, v15

    .line 77
    goto :goto_2

    .line 78
    :cond_6
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    :goto_3
    move v5, v11

    .line 81
    goto :goto_0

    .line 82
    :cond_7
    shr-int/lit8 v11, v10, 0x5

    .line 84
    const v12, 0xfffd

    .line 87
    const/high16 v13, 0x10000

    .line 89
    const/4 v14, -0x2

    .line 90
    const/16 v15, 0x80

    .line 92
    const/16 v16, 0x1

    .line 94
    if-ne v11, v14, :cond_e

    .line 96
    add-int/lit8 v11, v4, 0x1

    .line 98
    if-gt v2, v11, :cond_8

    .line 100
    if-eq v5, v8, :cond_1f

    .line 102
    goto :goto_1

    .line 103
    :cond_8
    aget-byte v11, v1, v11

    .line 105
    and-int/lit16 v14, v11, 0xc0

    .line 107
    if-ne v14, v15, :cond_d

    .line 109
    xor-int/lit16 v11, v11, 0xf80

    .line 111
    shl-int/lit8 v10, v10, 0x6

    .line 113
    xor-int/2addr v10, v11

    .line 114
    if-ge v10, v15, :cond_9

    .line 116
    if-eq v5, v8, :cond_1f

    .line 118
    goto :goto_1

    .line 119
    :cond_9
    add-int/lit8 v11, v5, 0x1

    .line 121
    if-eq v5, v8, :cond_1f

    .line 123
    const/16 v5, 0xa0

    .line 125
    if-ge v10, v5, :cond_a

    .line 127
    goto :goto_1

    .line 128
    :cond_a
    if-ne v10, v12, :cond_b

    .line 130
    goto :goto_1

    .line 131
    :cond_b
    add-int/lit8 v4, v4, 0x2

    .line 133
    if-ge v10, v13, :cond_c

    .line 135
    move/from16 v7, v16

    .line 137
    goto :goto_4

    .line 138
    :cond_c
    const/4 v7, 0x2

    .line 139
    :goto_4
    add-int/2addr v6, v7

    .line 140
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    goto :goto_3

    .line 143
    :cond_d
    if-eq v5, v8, :cond_1f

    .line 145
    goto :goto_1

    .line 146
    :cond_e
    shr-int/lit8 v11, v10, 0x4

    .line 148
    const v7, 0xe000

    .line 151
    const v3, 0xd800

    .line 154
    if-ne v11, v14, :cond_16

    .line 156
    add-int/lit8 v11, v4, 0x2

    .line 158
    if-gt v2, v11, :cond_f

    .line 160
    if-eq v5, v8, :cond_1f

    .line 162
    goto :goto_1

    .line 163
    :cond_f
    add-int/lit8 v14, v4, 0x1

    .line 165
    aget-byte v14, v1, v14

    .line 167
    and-int/lit16 v9, v14, 0xc0

    .line 169
    if-ne v9, v15, :cond_15

    .line 171
    aget-byte v9, v1, v11

    .line 173
    and-int/lit16 v11, v9, 0xc0

    .line 175
    if-ne v11, v15, :cond_14

    .line 177
    const v11, -0x1e080

    .line 180
    xor-int/2addr v9, v11

    .line 181
    shl-int/lit8 v11, v14, 0x6

    .line 183
    shl-int/lit8 v10, v10, 0xc

    .line 185
    xor-int/2addr v9, v11

    .line 186
    xor-int/2addr v9, v10

    .line 187
    const/16 v10, 0x800

    .line 189
    if-ge v9, v10, :cond_10

    .line 191
    if-eq v5, v8, :cond_1f

    .line 193
    goto/16 :goto_1

    .line 195
    :cond_10
    if-lt v9, v3, :cond_11

    .line 197
    if-ge v9, v7, :cond_11

    .line 199
    if-eq v5, v8, :cond_1f

    .line 201
    goto/16 :goto_1

    .line 203
    :cond_11
    add-int/lit8 v3, v5, 0x1

    .line 205
    move v11, v3

    .line 206
    if-eq v5, v8, :cond_1f

    .line 208
    if-ne v9, v12, :cond_12

    .line 210
    goto/16 :goto_1

    .line 212
    :cond_12
    add-int/lit8 v4, v4, 0x3

    .line 214
    if-ge v9, v13, :cond_13

    .line 216
    move/from16 v7, v16

    .line 218
    goto :goto_5

    .line 219
    :cond_13
    const/4 v7, 0x2

    .line 220
    :goto_5
    add-int/2addr v6, v7

    .line 221
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    goto/16 :goto_3

    .line 225
    :cond_14
    if-eq v5, v8, :cond_1f

    .line 227
    goto/16 :goto_1

    .line 229
    :cond_15
    if-eq v5, v8, :cond_1f

    .line 231
    goto/16 :goto_1

    .line 233
    :cond_16
    shr-int/lit8 v9, v10, 0x3

    .line 235
    if-ne v9, v14, :cond_1e

    .line 237
    add-int/lit8 v9, v4, 0x3

    .line 239
    if-gt v2, v9, :cond_17

    .line 241
    if-eq v5, v8, :cond_1f

    .line 243
    goto/16 :goto_1

    .line 245
    :cond_17
    add-int/lit8 v11, v4, 0x1

    .line 247
    aget-byte v11, v1, v11

    .line 249
    and-int/lit16 v12, v11, 0xc0

    .line 251
    if-ne v12, v15, :cond_1d

    .line 253
    add-int/lit8 v12, v4, 0x2

    .line 255
    aget-byte v12, v1, v12

    .line 257
    and-int/lit16 v14, v12, 0xc0

    .line 259
    if-ne v14, v15, :cond_1c

    .line 261
    aget-byte v9, v1, v9

    .line 263
    and-int/lit16 v14, v9, 0xc0

    .line 265
    if-ne v14, v15, :cond_1b

    .line 267
    const v14, 0x381f80

    .line 270
    xor-int/2addr v9, v14

    .line 271
    shl-int/lit8 v12, v12, 0x6

    .line 273
    shl-int/lit8 v11, v11, 0xc

    .line 275
    shl-int/lit8 v10, v10, 0x12

    .line 277
    xor-int/2addr v9, v12

    .line 278
    xor-int/2addr v9, v11

    .line 279
    xor-int/2addr v9, v10

    .line 280
    const v10, 0x10ffff

    .line 283
    if-le v9, v10, :cond_18

    .line 285
    if-eq v5, v8, :cond_1f

    .line 287
    goto/16 :goto_1

    .line 289
    :cond_18
    if-lt v9, v3, :cond_19

    .line 291
    if-ge v9, v7, :cond_19

    .line 293
    if-eq v5, v8, :cond_1f

    .line 295
    goto/16 :goto_1

    .line 297
    :cond_19
    if-ge v9, v13, :cond_1a

    .line 299
    if-eq v5, v8, :cond_1f

    .line 301
    goto/16 :goto_1

    .line 303
    :cond_1a
    add-int/lit8 v11, v5, 0x1

    .line 305
    if-eq v5, v8, :cond_1f

    .line 307
    add-int/lit8 v6, v6, 0x2

    .line 309
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 311
    add-int/lit8 v4, v4, 0x4

    .line 313
    goto/16 :goto_3

    .line 315
    :cond_1b
    if-eq v5, v8, :cond_1f

    .line 317
    goto/16 :goto_1

    .line 319
    :cond_1c
    if-eq v5, v8, :cond_1f

    .line 321
    goto/16 :goto_1

    .line 323
    :cond_1d
    if-eq v5, v8, :cond_1f

    .line 325
    goto/16 :goto_1

    .line 327
    :cond_1e
    if-eq v5, v8, :cond_1f

    .line 329
    goto/16 :goto_1

    .line 331
    :cond_1f
    :goto_6
    const-string v2, "]"

    .line 333
    const-string v3, "[size="

    .line 335
    const-string v4, "\u2026]"

    .line 337
    const/4 v5, -0x1

    .line 338
    if-ne v6, v5, :cond_21

    .line 340
    array-length v5, v1

    .line 341
    if-gt v5, v8, :cond_20

    .line 343
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcey;->zzg()Ljava/lang/String;

    .line 346
    move-result-object v1

    .line 347
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 350
    move-result-object v3

    .line 351
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 354
    move-result v3

    .line 355
    add-int/lit8 v3, v3, 0x6

    .line 357
    new-instance v4, Ljava/lang/StringBuilder;

    .line 359
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 362
    const-string v3, "[hex="

    .line 364
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    move-result-object v1

    .line 377
    return-object v1

    .line 378
    :cond_20
    new-instance v2, Lcom/google/android/libraries/places/internal/zzcey;

    .line 380
    const/4 v6, 0x0

    .line 381
    invoke-static {v1, v6, v8}, Lkotlin/collections/ArraysKt;->f1([BII)[B

    .line 384
    move-result-object v1

    .line 385
    invoke-direct {v2, v1}, Lcom/google/android/libraries/places/internal/zzcey;-><init>([B)V

    .line 388
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzcey;->zzg()Ljava/lang/String;

    .line 391
    move-result-object v1

    .line 392
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 395
    move-result-object v2

    .line 396
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 399
    move-result v2

    .line 400
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 403
    move-result-object v6

    .line 404
    add-int/lit8 v2, v2, 0xb

    .line 406
    const/4 v7, 0x2

    .line 407
    invoke-static {v6, v2, v7}, Landroidx/media3/ui/a;->a(Ljava/lang/String;II)I

    .line 410
    move-result v2

    .line 411
    new-instance v6, Ljava/lang/StringBuilder;

    .line 413
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 416
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 422
    const-string v2, " hex="

    .line 424
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    move-result-object v1

    .line 437
    return-object v1

    .line 438
    :cond_21
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzcey;->zze()Ljava/lang/String;

    .line 441
    move-result-object v5

    .line 442
    const/4 v7, 0x0

    .line 443
    invoke-virtual {v5, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 446
    move-result-object v8

    .line 447
    const-string v7, "substring(...)"

    .line 449
    invoke-static {v8, v7}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 452
    const/4 v12, 0x4

    .line 453
    const/4 v13, 0x0

    .line 454
    const-string v9, "\\"

    .line 456
    const-string v10, "\\\\"

    .line 458
    const/4 v11, 0x0

    .line 459
    invoke-static/range {v8 .. v13}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 462
    move-result-object v17

    .line 463
    const/16 v21, 0x4

    .line 465
    const/16 v22, 0x0

    .line 467
    const-string v18, "\n"

    .line 469
    const-string v19, "\\n"

    .line 471
    const/16 v20, 0x0

    .line 473
    invoke-static/range {v17 .. v22}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 476
    move-result-object v7

    .line 477
    const/4 v11, 0x4

    .line 478
    const/4 v12, 0x0

    .line 479
    const-string v8, "\r"

    .line 481
    const-string v9, "\\r"

    .line 483
    const/4 v10, 0x0

    .line 484
    invoke-static/range {v7 .. v12}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 487
    move-result-object v7

    .line 488
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 491
    move-result v5

    .line 492
    if-ge v6, v5, :cond_22

    .line 494
    array-length v1, v1

    .line 495
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 498
    move-result-object v2

    .line 499
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 502
    move-result v2

    .line 503
    add-int/lit8 v2, v2, 0xc

    .line 505
    const/4 v5, 0x2

    .line 506
    invoke-static {v7, v2, v5}, Landroidx/media3/ui/a;->a(Ljava/lang/String;II)I

    .line 509
    move-result v2

    .line 510
    new-instance v5, Ljava/lang/StringBuilder;

    .line 512
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 515
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 521
    const-string v1, " text="

    .line 523
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    move-result-object v1

    .line 536
    return-object v1

    .line 537
    :cond_22
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 540
    move-result v1

    .line 541
    new-instance v3, Ljava/lang/StringBuilder;

    .line 543
    add-int/lit8 v1, v1, 0x7

    .line 545
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 548
    const-string v1, "[text="

    .line 550
    invoke-static {v3, v1, v7, v2}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 553
    move-result-object v1

    .line 554
    return-object v1
.end method

.method public final zza()[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    return-object v0
.end method

.method public final zzb()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzc:I

    .line 3
    return v0
.end method

.method public final zzc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzc:I

    .line 3
    return-void
.end method

.method public final zzd(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzd:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final zze()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzd:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzcey;->zzl()[B

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcfn;->zza([B)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzd:Ljava/lang/String;

    .line 15
    :cond_0
    return-object v0
.end method

.method public final zzf()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-static {v0, v1, v2, v1}, Lcom/google/android/libraries/places/internal/zzcep;->zza([B[BILjava/lang/Object;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public zzg()Ljava/lang/String;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    array-length v1, v0

    .line 4
    add-int v2, v1, v1

    .line 6
    new-array v2, v2, [C

    .line 8
    const/4 v3, 0x0

    .line 9
    move v4, v3

    .line 10
    :goto_0
    if-ge v3, v1, :cond_0

    .line 12
    aget-byte v5, v0, v3

    .line 14
    add-int/lit8 v6, v4, 0x1

    .line 16
    shr-int/lit8 v7, v5, 0x4

    .line 18
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcfp;->zza()[C

    .line 21
    move-result-object v8

    .line 22
    and-int/lit8 v7, v7, 0xf

    .line 24
    aget-char v7, v8, v7

    .line 26
    aput-char v7, v2, v4

    .line 28
    and-int/lit8 v5, v5, 0xf

    .line 30
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzcfp;->zza()[C

    .line 33
    move-result-object v7

    .line 34
    aget-char v5, v7, v5

    .line 36
    aput-char v5, v2, v6

    .line 38
    add-int/lit8 v4, v4, 0x2

    .line 40
    add-int/lit8 v3, v3, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-static {v2}, Lkotlin/text/StringsKt;->L1([C)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method

.method public zzh()Lcom/google/android/libraries/places/internal/zzcey;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_5

    .line 7
    add-int/lit8 v3, v0, 0x1

    .line 9
    aget-byte v4, v1, v0

    .line 11
    const/16 v5, 0x41

    .line 13
    if-lt v4, v5, :cond_4

    .line 15
    const/16 v6, 0x5a

    .line 17
    if-le v4, v6, :cond_0

    .line 19
    goto :goto_3

    .line 20
    :cond_0
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 23
    move-result-object v1

    .line 24
    const-string v2, "copyOf(...)"

    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    add-int/lit8 v4, v4, 0x20

    .line 31
    int-to-byte v2, v4

    .line 32
    aput-byte v2, v1, v0

    .line 34
    :goto_1
    array-length v0, v1

    .line 35
    if-ge v3, v0, :cond_3

    .line 37
    add-int/lit8 v0, v3, 0x1

    .line 39
    aget-byte v2, v1, v3

    .line 41
    if-lt v2, v5, :cond_2

    .line 43
    if-le v2, v6, :cond_1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x20

    .line 48
    int-to-byte v2, v2

    .line 49
    aput-byte v2, v1, v3

    .line 51
    :cond_2
    :goto_2
    move v3, v0

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcey;

    .line 55
    invoke-direct {v0, v1}, Lcom/google/android/libraries/places/internal/zzcey;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_4
    :goto_3
    move v0, v3

    .line 60
    goto :goto_0

    .line 61
    :cond_5
    return-object p0
.end method

.method public zzi(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    aget-byte p1, v0, p1

    .line 5
    return p1
.end method

.method public zzj()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public zzk()[B
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 7
    move-result-object v0

    .line 8
    const-string v1, "copyOf(...)"

    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    return-object v0
.end method

.method public zzl()[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 3
    return-object v0
.end method

.method public zzm(Lcom/google/android/libraries/places/internal/zzceu;II)V
    .locals 1
    .param p1    # Lcom/google/android/libraries/places/internal/zzceu;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p2, "buffer"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p2, v0, p3}, Lcom/google/android/libraries/places/internal/zzceu;->zzz([BII)Lcom/google/android/libraries/places/internal/zzceu;

    .line 12
    return-void
.end method

.method public zzn(ILcom/google/android/libraries/places/internal/zzcey;II)Z
    .locals 0
    .param p2    # Lcom/google/android/libraries/places/internal/zzcey;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p1, "other"

    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 p1, 0x0

    .line 7
    iget-object p3, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 9
    invoke-virtual {p2, p1, p3, p1, p4}, Lcom/google/android/libraries/places/internal/zzcey;->zzo(I[BII)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public zzo(I[BII)Z
    .locals 2
    .param p2    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-ltz p1, :cond_0

    .line 8
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 10
    array-length v1, v0

    .line 11
    sub-int/2addr v1, p4

    .line 12
    if-gt p1, v1, :cond_0

    .line 14
    if-ltz p3, :cond_0

    .line 16
    array-length v1, p2

    .line 17
    sub-int/2addr v1, p4

    .line 18
    if-gt p3, v1, :cond_0

    .line 20
    invoke-static {v0, p1, p2, p3, p4}, Lcom/google/android/libraries/places/internal/zzceq;->zzb([BI[BII)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final zzp(Lcom/google/android/libraries/places/internal/zzcey;)Z
    .locals 2
    .param p1    # Lcom/google/android/libraries/places/internal/zzcey;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "prefix"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p1, Lcom/google/android/libraries/places/internal/zzcey;->zzb:[B

    .line 8
    array-length v0, v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v1, p1, v1, v0}, Lcom/google/android/libraries/places/internal/zzcey;->zzn(ILcom/google/android/libraries/places/internal/zzcey;II)Z

    .line 13
    move-result p1

    .line 14
    return p1
.end method
