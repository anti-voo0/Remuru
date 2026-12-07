.class Lcom/codebutler/android_websockets/a$c;
.super Lcom/codebutler/android_websockets/a$a;
.source "Base64.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/codebutler/android_websockets/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "c"
.end annotation


# static fields
.field public static final j:I = 0x13

.field private static final k:[B

.field private static final l:[B

.field static final synthetic m:Z


# instance fields
.field private final c:[B

.field d:I

.field private e:I

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field private final i:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    new-array v0, v0, [B

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Lcom/codebutler/android_websockets/a$c;->k:[B

    .line 10
    const/16 v0, 0x40

    .line 12
    new-array v0, v0, [B

    .line 14
    fill-array-data v0, :array_1

    .line 17
    sput-object v0, Lcom/codebutler/android_websockets/a$c;->l:[B

    .line 19
    return-void

    .line 5
    nop

    :array_0
    .array-data 1
        0x41t
        0x42t
        0x43t
        0x44t
        0x45t
        0x46t
        0x47t
        0x48t
        0x49t
        0x4at
        0x4bt
        0x4ct
        0x4dt
        0x4et
        0x4ft
        0x50t
        0x51t
        0x52t
        0x53t
        0x54t
        0x55t
        0x56t
        0x57t
        0x58t
        0x59t
        0x5at
        0x61t
        0x62t
        0x63t
        0x64t
        0x65t
        0x66t
        0x67t
        0x68t
        0x69t
        0x6at
        0x6bt
        0x6ct
        0x6dt
        0x6et
        0x6ft
        0x70t
        0x71t
        0x72t
        0x73t
        0x74t
        0x75t
        0x76t
        0x77t
        0x78t
        0x79t
        0x7at
        0x30t
        0x31t
        0x32t
        0x33t
        0x34t
        0x35t
        0x36t
        0x37t
        0x38t
        0x39t
        0x2bt
        0x2ft
    .end array-data

    .line 14
    :array_1
    .array-data 1
        0x41t
        0x42t
        0x43t
        0x44t
        0x45t
        0x46t
        0x47t
        0x48t
        0x49t
        0x4at
        0x4bt
        0x4ct
        0x4dt
        0x4et
        0x4ft
        0x50t
        0x51t
        0x52t
        0x53t
        0x54t
        0x55t
        0x56t
        0x57t
        0x58t
        0x59t
        0x5at
        0x61t
        0x62t
        0x63t
        0x64t
        0x65t
        0x66t
        0x67t
        0x68t
        0x69t
        0x6at
        0x6bt
        0x6ct
        0x6dt
        0x6et
        0x6ft
        0x70t
        0x71t
        0x72t
        0x73t
        0x74t
        0x75t
        0x76t
        0x77t
        0x78t
        0x79t
        0x7at
        0x30t
        0x31t
        0x32t
        0x33t
        0x34t
        0x35t
        0x36t
        0x37t
        0x38t
        0x39t
        0x2dt
        0x5ft
    .end array-data
.end method

.method public constructor <init>(I[B)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Lcom/codebutler/android_websockets/a$a;->a:[B

    .line 6
    and-int/lit8 p2, p1, 0x1

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez p2, :cond_0

    .line 12
    move p2, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p2, v0

    .line 15
    :goto_0
    iput-boolean p2, p0, Lcom/codebutler/android_websockets/a$c;->f:Z

    .line 17
    and-int/lit8 p2, p1, 0x2

    .line 19
    if-nez p2, :cond_1

    .line 21
    move p2, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p2, v0

    .line 24
    :goto_1
    iput-boolean p2, p0, Lcom/codebutler/android_websockets/a$c;->g:Z

    .line 26
    and-int/lit8 v2, p1, 0x4

    .line 28
    if-eqz v2, :cond_2

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move v1, v0

    .line 32
    :goto_2
    iput-boolean v1, p0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 34
    and-int/lit8 p1, p1, 0x8

    .line 36
    if-nez p1, :cond_3

    .line 38
    sget-object p1, Lcom/codebutler/android_websockets/a$c;->k:[B

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    sget-object p1, Lcom/codebutler/android_websockets/a$c;->l:[B

    .line 43
    :goto_3
    iput-object p1, p0, Lcom/codebutler/android_websockets/a$c;->i:[B

    .line 45
    const/4 p1, 0x2

    .line 46
    new-array p1, p1, [B

    .line 48
    iput-object p1, p0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 50
    iput v0, p0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 52
    if-eqz p2, :cond_4

    .line 54
    const/16 p1, 0x13

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    const/4 p1, -0x1

    .line 58
    :goto_4
    iput p1, p0, Lcom/codebutler/android_websockets/a$c;->e:I

    .line 60
    return-void
.end method


# virtual methods
.method public a(I)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x5

    .line 4
    const/16 v2, 0xa

    .line 6
    invoke-static {p1, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/r;->a(IIII)I

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public b([BIIZ)Z
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/codebutler/android_websockets/a$c;->i:[B

    .line 5
    iget-object v2, v0, Lcom/codebutler/android_websockets/a$a;->a:[B

    .line 7
    iget v3, v0, Lcom/codebutler/android_websockets/a$c;->e:I

    .line 9
    add-int v4, p3, p2

    .line 11
    iget v5, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 13
    const/4 v6, 0x2

    .line 14
    const/4 v7, 0x1

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, -0x1

    .line 17
    if-eq v5, v7, :cond_1

    .line 19
    if-eq v5, v6, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    add-int/lit8 v5, p2, 0x1

    .line 24
    if-gt v5, v4, :cond_2

    .line 26
    iget-object v10, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 28
    aget-byte v11, v10, v8

    .line 30
    and-int/lit16 v11, v11, 0xff

    .line 32
    shl-int/lit8 v11, v11, 0x10

    .line 34
    aget-byte v10, v10, v7

    .line 36
    and-int/lit16 v10, v10, 0xff

    .line 38
    shl-int/lit8 v10, v10, 0x8

    .line 40
    or-int/2addr v10, v11

    .line 41
    aget-byte v11, p1, p2

    .line 43
    and-int/lit16 v11, v11, 0xff

    .line 45
    or-int/2addr v10, v11

    .line 46
    iput v8, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 48
    move v11, v5

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    add-int/lit8 v5, p2, 0x2

    .line 52
    if-gt v5, v4, :cond_2

    .line 54
    iget-object v5, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 56
    aget-byte v5, v5, v8

    .line 58
    and-int/lit16 v5, v5, 0xff

    .line 60
    shl-int/lit8 v5, v5, 0x10

    .line 62
    add-int/lit8 v10, p2, 0x1

    .line 64
    aget-byte v11, p1, p2

    .line 66
    and-int/lit16 v11, v11, 0xff

    .line 68
    shl-int/lit8 v11, v11, 0x8

    .line 70
    or-int/2addr v5, v11

    .line 71
    add-int/lit8 v11, p2, 0x2

    .line 73
    aget-byte v10, p1, v10

    .line 75
    and-int/lit16 v10, v10, 0xff

    .line 77
    or-int/2addr v10, v5

    .line 78
    iput v8, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :goto_0
    move/from16 v11, p2

    .line 83
    move v10, v9

    .line 84
    :goto_1
    const/16 v5, 0x13

    .line 86
    const/16 v12, 0xd

    .line 88
    const/4 v13, 0x4

    .line 89
    const/16 v14, 0xa

    .line 91
    if-eq v10, v9, :cond_5

    .line 93
    shr-int/lit8 v9, v10, 0x12

    .line 95
    and-int/lit8 v9, v9, 0x3f

    .line 97
    aget-byte v9, v1, v9

    .line 99
    aput-byte v9, v2, v8

    .line 101
    shr-int/lit8 v9, v10, 0xc

    .line 103
    and-int/lit8 v9, v9, 0x3f

    .line 105
    aget-byte v9, v1, v9

    .line 107
    aput-byte v9, v2, v7

    .line 109
    shr-int/lit8 v9, v10, 0x6

    .line 111
    and-int/lit8 v9, v9, 0x3f

    .line 113
    aget-byte v9, v1, v9

    .line 115
    aput-byte v9, v2, v6

    .line 117
    and-int/lit8 v9, v10, 0x3f

    .line 119
    aget-byte v9, v1, v9

    .line 121
    const/4 v10, 0x3

    .line 122
    aput-byte v9, v2, v10

    .line 124
    add-int/lit8 v3, v3, -0x1

    .line 126
    if-nez v3, :cond_4

    .line 128
    iget-boolean v3, v0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 130
    if-eqz v3, :cond_3

    .line 132
    aput-byte v12, v2, v13

    .line 134
    const/4 v3, 0x5

    .line 135
    goto :goto_2

    .line 136
    :cond_3
    move v3, v13

    .line 137
    :goto_2
    add-int/lit8 v9, v3, 0x1

    .line 139
    aput-byte v14, v2, v3

    .line 141
    move v3, v5

    .line 142
    goto :goto_3

    .line 143
    :cond_4
    move v9, v13

    .line 144
    goto :goto_3

    .line 145
    :cond_5
    move v9, v8

    .line 146
    :goto_3
    add-int/lit8 v10, v11, 0x3

    .line 148
    if-gt v10, v4, :cond_8

    .line 150
    aget-byte v15, p1, v11

    .line 152
    and-int/lit16 v15, v15, 0xff

    .line 154
    shl-int/lit8 v15, v15, 0x10

    .line 156
    add-int/lit8 v16, v11, 0x1

    .line 158
    move/from16 p3, v6

    .line 160
    aget-byte v6, p1, v16

    .line 162
    and-int/lit16 v6, v6, 0xff

    .line 164
    shl-int/lit8 v6, v6, 0x8

    .line 166
    or-int/2addr v6, v15

    .line 167
    add-int/lit8 v11, v11, 0x2

    .line 169
    aget-byte v11, p1, v11

    .line 171
    and-int/lit16 v11, v11, 0xff

    .line 173
    or-int/2addr v6, v11

    .line 174
    shr-int/lit8 v11, v6, 0x12

    .line 176
    and-int/lit8 v11, v11, 0x3f

    .line 178
    aget-byte v11, v1, v11

    .line 180
    aput-byte v11, v2, v9

    .line 182
    add-int/lit8 v11, v9, 0x1

    .line 184
    shr-int/lit8 v15, v6, 0xc

    .line 186
    and-int/lit8 v15, v15, 0x3f

    .line 188
    aget-byte v15, v1, v15

    .line 190
    aput-byte v15, v2, v11

    .line 192
    add-int/lit8 v11, v9, 0x2

    .line 194
    shr-int/lit8 v15, v6, 0x6

    .line 196
    and-int/lit8 v15, v15, 0x3f

    .line 198
    aget-byte v15, v1, v15

    .line 200
    aput-byte v15, v2, v11

    .line 202
    add-int/lit8 v11, v9, 0x3

    .line 204
    and-int/lit8 v6, v6, 0x3f

    .line 206
    aget-byte v6, v1, v6

    .line 208
    aput-byte v6, v2, v11

    .line 210
    add-int/lit8 v6, v9, 0x4

    .line 212
    add-int/lit8 v3, v3, -0x1

    .line 214
    if-nez v3, :cond_7

    .line 216
    iget-boolean v3, v0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 218
    if-eqz v3, :cond_6

    .line 220
    add-int/lit8 v9, v9, 0x5

    .line 222
    aput-byte v12, v2, v6

    .line 224
    move v6, v9

    .line 225
    :cond_6
    add-int/lit8 v9, v6, 0x1

    .line 227
    aput-byte v14, v2, v6

    .line 229
    move/from16 v6, p3

    .line 231
    move v3, v5

    .line 232
    move v11, v10

    .line 233
    goto :goto_3

    .line 234
    :cond_7
    move v9, v6

    .line 235
    move v11, v10

    .line 236
    move/from16 v6, p3

    .line 238
    goto :goto_3

    .line 239
    :cond_8
    move/from16 p3, v6

    .line 241
    if-eqz p4, :cond_15

    .line 243
    iget v6, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 245
    sub-int v10, v11, v6

    .line 247
    add-int/lit8 v15, v4, -0x1

    .line 249
    const/16 v16, 0x3d

    .line 251
    if-ne v10, v15, :cond_d

    .line 253
    if-lez v6, :cond_9

    .line 255
    iget-object v4, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 257
    aget-byte v4, v4, v8

    .line 259
    move v8, v7

    .line 260
    goto :goto_4

    .line 261
    :cond_9
    aget-byte v4, p1, v11

    .line 263
    :goto_4
    and-int/lit16 v4, v4, 0xff

    .line 265
    shl-int/2addr v4, v13

    .line 266
    sub-int/2addr v6, v8

    .line 267
    iput v6, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 269
    add-int/lit8 v5, v9, 0x1

    .line 271
    shr-int/lit8 v6, v4, 0x6

    .line 273
    and-int/lit8 v6, v6, 0x3f

    .line 275
    aget-byte v6, v1, v6

    .line 277
    aput-byte v6, v2, v9

    .line 279
    add-int/lit8 v6, v9, 0x2

    .line 281
    and-int/lit8 v4, v4, 0x3f

    .line 283
    aget-byte v1, v1, v4

    .line 285
    aput-byte v1, v2, v5

    .line 287
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->f:Z

    .line 289
    if-eqz v1, :cond_a

    .line 291
    add-int/lit8 v1, v9, 0x3

    .line 293
    aput-byte v16, v2, v6

    .line 295
    add-int/lit8 v6, v9, 0x4

    .line 297
    aput-byte v16, v2, v1

    .line 299
    :cond_a
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->g:Z

    .line 301
    if-eqz v1, :cond_c

    .line 303
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 305
    if-eqz v1, :cond_b

    .line 307
    add-int/lit8 v1, v6, 0x1

    .line 309
    aput-byte v12, v2, v6

    .line 311
    move v6, v1

    .line 312
    :cond_b
    add-int/lit8 v1, v6, 0x1

    .line 314
    aput-byte v14, v2, v6

    .line 316
    :goto_5
    move v9, v1

    .line 317
    goto/16 :goto_8

    .line 319
    :cond_c
    move v9, v6

    .line 320
    goto/16 :goto_8

    .line 322
    :cond_d
    sub-int v10, v11, v6

    .line 324
    add-int/lit8 v4, v4, -0x2

    .line 326
    if-ne v10, v4, :cond_13

    .line 328
    if-le v6, v7, :cond_e

    .line 330
    iget-object v4, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 332
    aget-byte v4, v4, v8

    .line 334
    move v8, v7

    .line 335
    goto :goto_6

    .line 336
    :cond_e
    add-int/lit8 v4, v11, 0x1

    .line 338
    aget-byte v5, p1, v11

    .line 340
    move v11, v4

    .line 341
    move v4, v5

    .line 342
    :goto_6
    and-int/lit16 v4, v4, 0xff

    .line 344
    shl-int/2addr v4, v14

    .line 345
    if-lez v6, :cond_f

    .line 347
    iget-object v5, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 349
    add-int/lit8 v10, v8, 0x1

    .line 351
    aget-byte v5, v5, v8

    .line 353
    move v8, v10

    .line 354
    goto :goto_7

    .line 355
    :cond_f
    aget-byte v5, p1, v11

    .line 357
    :goto_7
    and-int/lit16 v5, v5, 0xff

    .line 359
    shl-int/lit8 v5, v5, 0x2

    .line 361
    or-int/2addr v4, v5

    .line 362
    sub-int/2addr v6, v8

    .line 363
    iput v6, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 365
    add-int/lit8 v5, v9, 0x1

    .line 367
    shr-int/lit8 v6, v4, 0xc

    .line 369
    and-int/lit8 v6, v6, 0x3f

    .line 371
    aget-byte v6, v1, v6

    .line 373
    aput-byte v6, v2, v9

    .line 375
    add-int/lit8 v6, v9, 0x2

    .line 377
    shr-int/lit8 v8, v4, 0x6

    .line 379
    and-int/lit8 v8, v8, 0x3f

    .line 381
    aget-byte v8, v1, v8

    .line 383
    aput-byte v8, v2, v5

    .line 385
    add-int/lit8 v5, v9, 0x3

    .line 387
    and-int/lit8 v4, v4, 0x3f

    .line 389
    aget-byte v1, v1, v4

    .line 391
    aput-byte v1, v2, v6

    .line 393
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->f:Z

    .line 395
    if-eqz v1, :cond_10

    .line 397
    add-int/lit8 v9, v9, 0x4

    .line 399
    aput-byte v16, v2, v5

    .line 401
    move v5, v9

    .line 402
    :cond_10
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->g:Z

    .line 404
    if-eqz v1, :cond_12

    .line 406
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 408
    if-eqz v1, :cond_11

    .line 410
    add-int/lit8 v1, v5, 0x1

    .line 412
    aput-byte v12, v2, v5

    .line 414
    move v5, v1

    .line 415
    :cond_11
    add-int/lit8 v1, v5, 0x1

    .line 417
    aput-byte v14, v2, v5

    .line 419
    goto :goto_5

    .line 420
    :cond_12
    move v9, v5

    .line 421
    goto :goto_8

    .line 422
    :cond_13
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->g:Z

    .line 424
    if-eqz v1, :cond_17

    .line 426
    if-lez v9, :cond_17

    .line 428
    if-eq v3, v5, :cond_17

    .line 430
    iget-boolean v1, v0, Lcom/codebutler/android_websockets/a$c;->h:Z

    .line 432
    if-eqz v1, :cond_14

    .line 434
    add-int/lit8 v1, v9, 0x1

    .line 436
    aput-byte v12, v2, v9

    .line 438
    move v9, v1

    .line 439
    :cond_14
    add-int/lit8 v1, v9, 0x1

    .line 441
    aput-byte v14, v2, v9

    .line 443
    goto :goto_5

    .line 444
    :cond_15
    add-int/lit8 v1, v4, -0x1

    .line 446
    if-ne v11, v1, :cond_16

    .line 448
    iget-object v1, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 450
    iget v2, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 452
    add-int/lit8 v4, v2, 0x1

    .line 454
    iput v4, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 456
    aget-byte v4, p1, v11

    .line 458
    aput-byte v4, v1, v2

    .line 460
    goto :goto_8

    .line 461
    :cond_16
    add-int/lit8 v4, v4, -0x2

    .line 463
    if-ne v11, v4, :cond_17

    .line 465
    iget-object v1, v0, Lcom/codebutler/android_websockets/a$c;->c:[B

    .line 467
    iget v2, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 469
    add-int/lit8 v4, v2, 0x1

    .line 471
    iput v4, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 473
    aget-byte v5, p1, v11

    .line 475
    aput-byte v5, v1, v2

    .line 477
    add-int/lit8 v2, v2, 0x2

    .line 479
    iput v2, v0, Lcom/codebutler/android_websockets/a$c;->d:I

    .line 481
    add-int/2addr v11, v7

    .line 482
    aget-byte v2, p1, v11

    .line 484
    aput-byte v2, v1, v4

    .line 486
    :cond_17
    :goto_8
    iput v9, v0, Lcom/codebutler/android_websockets/a$a;->b:I

    .line 488
    iput v3, v0, Lcom/codebutler/android_websockets/a$c;->e:I

    .line 490
    return v7
.end method
