.class final Lcom/google/zxing/qrcode/encoder/e;
.super Ljava/lang/Object;
.source "MatrixUtil.java"


# static fields
.field private static final a:[[I

.field private static final b:[[I

.field private static final c:[[I

.field private static final d:[[I

.field private static final e:I = 0x1f25

.field private static final f:I = 0x537

.field private static final g:I = 0x5412


# direct methods
.method static constructor <clinit>()V
    .locals 50

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x7

    .line 3
    new-array v2, v1, [I

    .line 5
    fill-array-data v2, :array_0

    .line 8
    const/4 v9, 0x0

    .line 9
    new-array v3, v1, [I

    .line 11
    fill-array-data v3, :array_1

    .line 14
    new-array v4, v1, [I

    .line 16
    fill-array-data v4, :array_2

    .line 19
    new-array v5, v1, [I

    .line 21
    fill-array-data v5, :array_3

    .line 24
    new-array v6, v1, [I

    .line 26
    fill-array-data v6, :array_4

    .line 29
    new-array v7, v1, [I

    .line 31
    fill-array-data v7, :array_5

    .line 34
    new-array v8, v1, [I

    .line 36
    fill-array-data v8, :array_6

    .line 39
    filled-new-array/range {v2 .. v8}, [[I

    .line 42
    move-result-object v2

    .line 43
    sput-object v2, Lcom/google/zxing/qrcode/encoder/e;->a:[[I

    .line 45
    filled-new-array {v0, v0, v0, v0, v0}, [I

    .line 48
    move-result-object v2

    .line 49
    filled-new-array {v0, v9, v9, v9, v0}, [I

    .line 52
    move-result-object v3

    .line 53
    filled-new-array {v0, v9, v0, v9, v0}, [I

    .line 56
    move-result-object v4

    .line 57
    filled-new-array {v0, v9, v9, v9, v0}, [I

    .line 60
    move-result-object v5

    .line 61
    filled-new-array {v0, v0, v0, v0, v0}, [I

    .line 64
    move-result-object v6

    .line 65
    filled-new-array {v2, v3, v4, v5, v6}, [[I

    .line 68
    move-result-object v2

    .line 69
    sput-object v2, Lcom/google/zxing/qrcode/encoder/e;->b:[[I

    .line 71
    new-array v10, v1, [I

    .line 73
    fill-array-data v10, :array_7

    .line 76
    new-array v11, v1, [I

    .line 78
    fill-array-data v11, :array_8

    .line 81
    new-array v12, v1, [I

    .line 83
    fill-array-data v12, :array_9

    .line 86
    new-array v13, v1, [I

    .line 88
    fill-array-data v13, :array_a

    .line 91
    new-array v14, v1, [I

    .line 93
    fill-array-data v14, :array_b

    .line 96
    new-array v15, v1, [I

    .line 98
    fill-array-data v15, :array_c

    .line 101
    new-array v2, v1, [I

    .line 103
    fill-array-data v2, :array_d

    .line 106
    new-array v3, v1, [I

    .line 108
    fill-array-data v3, :array_e

    .line 111
    new-array v4, v1, [I

    .line 113
    fill-array-data v4, :array_f

    .line 116
    new-array v5, v1, [I

    .line 118
    fill-array-data v5, :array_10

    .line 121
    new-array v6, v1, [I

    .line 123
    fill-array-data v6, :array_11

    .line 126
    new-array v7, v1, [I

    .line 128
    fill-array-data v7, :array_12

    .line 131
    new-array v8, v1, [I

    .line 133
    fill-array-data v8, :array_13

    .line 136
    new-array v0, v1, [I

    .line 138
    fill-array-data v0, :array_14

    .line 141
    new-array v9, v1, [I

    .line 143
    fill-array-data v9, :array_15

    .line 146
    move-object/from16 v23, v0

    .line 148
    new-array v0, v1, [I

    .line 150
    fill-array-data v0, :array_16

    .line 153
    move-object/from16 v25, v0

    .line 155
    new-array v0, v1, [I

    .line 157
    fill-array-data v0, :array_17

    .line 160
    move-object/from16 v26, v0

    .line 162
    new-array v0, v1, [I

    .line 164
    fill-array-data v0, :array_18

    .line 167
    move-object/from16 v27, v0

    .line 169
    new-array v0, v1, [I

    .line 171
    fill-array-data v0, :array_19

    .line 174
    move-object/from16 v28, v0

    .line 176
    new-array v0, v1, [I

    .line 178
    fill-array-data v0, :array_1a

    .line 181
    move-object/from16 v29, v0

    .line 183
    new-array v0, v1, [I

    .line 185
    fill-array-data v0, :array_1b

    .line 188
    move-object/from16 v30, v0

    .line 190
    new-array v0, v1, [I

    .line 192
    fill-array-data v0, :array_1c

    .line 195
    move-object/from16 v31, v0

    .line 197
    new-array v0, v1, [I

    .line 199
    fill-array-data v0, :array_1d

    .line 202
    move-object/from16 v32, v0

    .line 204
    new-array v0, v1, [I

    .line 206
    fill-array-data v0, :array_1e

    .line 209
    move-object/from16 v33, v0

    .line 211
    new-array v0, v1, [I

    .line 213
    fill-array-data v0, :array_1f

    .line 216
    move-object/from16 v34, v0

    .line 218
    new-array v0, v1, [I

    .line 220
    fill-array-data v0, :array_20

    .line 223
    move-object/from16 v35, v0

    .line 225
    new-array v0, v1, [I

    .line 227
    fill-array-data v0, :array_21

    .line 230
    move-object/from16 v36, v0

    .line 232
    new-array v0, v1, [I

    .line 234
    fill-array-data v0, :array_22

    .line 237
    move-object/from16 v37, v0

    .line 239
    new-array v0, v1, [I

    .line 241
    fill-array-data v0, :array_23

    .line 244
    move-object/from16 v38, v0

    .line 246
    new-array v0, v1, [I

    .line 248
    fill-array-data v0, :array_24

    .line 251
    move-object/from16 v39, v0

    .line 253
    new-array v0, v1, [I

    .line 255
    fill-array-data v0, :array_25

    .line 258
    move-object/from16 v40, v0

    .line 260
    new-array v0, v1, [I

    .line 262
    fill-array-data v0, :array_26

    .line 265
    move-object/from16 v41, v0

    .line 267
    new-array v0, v1, [I

    .line 269
    fill-array-data v0, :array_27

    .line 272
    move-object/from16 v42, v0

    .line 274
    new-array v0, v1, [I

    .line 276
    fill-array-data v0, :array_28

    .line 279
    move-object/from16 v43, v0

    .line 281
    new-array v0, v1, [I

    .line 283
    fill-array-data v0, :array_29

    .line 286
    move-object/from16 v44, v0

    .line 288
    new-array v0, v1, [I

    .line 290
    fill-array-data v0, :array_2a

    .line 293
    move-object/from16 v45, v0

    .line 295
    new-array v0, v1, [I

    .line 297
    fill-array-data v0, :array_2b

    .line 300
    move-object/from16 v46, v0

    .line 302
    new-array v0, v1, [I

    .line 304
    fill-array-data v0, :array_2c

    .line 307
    move-object/from16 v47, v0

    .line 309
    new-array v0, v1, [I

    .line 311
    fill-array-data v0, :array_2d

    .line 314
    move-object/from16 v48, v0

    .line 316
    new-array v0, v1, [I

    .line 318
    fill-array-data v0, :array_2e

    .line 321
    move-object/from16 v49, v0

    .line 323
    move-object/from16 v16, v2

    .line 325
    move-object/from16 v17, v3

    .line 327
    move-object/from16 v18, v4

    .line 329
    move-object/from16 v19, v5

    .line 331
    move-object/from16 v20, v6

    .line 333
    move-object/from16 v21, v7

    .line 335
    move-object/from16 v22, v8

    .line 337
    move-object/from16 v24, v9

    .line 339
    filled-new-array/range {v10 .. v49}, [[I

    .line 342
    move-result-object v0

    .line 343
    sput-object v0, Lcom/google/zxing/qrcode/encoder/e;->c:[[I

    .line 345
    const/16 v0, 0x8

    .line 347
    const/4 v2, 0x0

    .line 348
    filled-new-array {v0, v2}, [I

    .line 351
    move-result-object v3

    .line 352
    const/4 v2, 0x1

    .line 353
    filled-new-array {v0, v2}, [I

    .line 356
    move-result-object v4

    .line 357
    const/4 v2, 0x2

    .line 358
    filled-new-array {v0, v2}, [I

    .line 361
    move-result-object v5

    .line 362
    const/4 v6, 0x3

    .line 363
    filled-new-array {v0, v6}, [I

    .line 366
    move-result-object v7

    .line 367
    const/4 v8, 0x4

    .line 368
    move-object v9, v7

    .line 369
    filled-new-array {v0, v8}, [I

    .line 372
    move-result-object v7

    .line 373
    const/4 v10, 0x5

    .line 374
    filled-new-array {v0, v10}, [I

    .line 377
    move-result-object v11

    .line 378
    move-object v12, v9

    .line 379
    filled-new-array {v0, v1}, [I

    .line 382
    move-result-object v9

    .line 383
    filled-new-array {v0, v0}, [I

    .line 386
    move-result-object v13

    .line 387
    filled-new-array {v1, v0}, [I

    .line 390
    move-result-object v1

    .line 391
    filled-new-array {v10, v0}, [I

    .line 394
    move-result-object v10

    .line 395
    filled-new-array {v8, v0}, [I

    .line 398
    move-result-object v8

    .line 399
    filled-new-array {v6, v0}, [I

    .line 402
    move-result-object v14

    .line 403
    filled-new-array {v2, v0}, [I

    .line 406
    move-result-object v15

    .line 407
    const/4 v2, 0x1

    .line 408
    filled-new-array {v2, v0}, [I

    .line 411
    move-result-object v16

    .line 412
    const/4 v2, 0x0

    .line 413
    filled-new-array {v2, v0}, [I

    .line 416
    move-result-object v17

    .line 417
    move-object v6, v12

    .line 418
    move-object v12, v10

    .line 419
    move-object v10, v13

    .line 420
    move-object v13, v8

    .line 421
    move-object v8, v11

    .line 422
    move-object v11, v1

    .line 423
    filled-new-array/range {v3 .. v17}, [[I

    .line 426
    move-result-object v0

    .line 427
    sput-object v0, Lcom/google/zxing/qrcode/encoder/e;->d:[[I

    .line 429
    return-void

    .line 5
    nop

    :array_0
    .array-data 4
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
    .end array-data

    .line 11
    :array_1
    .array-data 4
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x1
    .end array-data

    .line 16
    :array_2
    .array-data 4
        0x1
        0x0
        0x1
        0x1
        0x1
        0x0
        0x1
    .end array-data

    .line 21
    :array_3
    .array-data 4
        0x1
        0x0
        0x1
        0x1
        0x1
        0x0
        0x1
    .end array-data

    .line 26
    :array_4
    .array-data 4
        0x1
        0x0
        0x1
        0x1
        0x1
        0x0
        0x1
    .end array-data

    .line 31
    :array_5
    .array-data 4
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x1
    .end array-data

    .line 36
    :array_6
    .array-data 4
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
    .end array-data

    .line 73
    :array_7
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 78
    :array_8
    .array-data 4
        0x6
        0x12
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 83
    :array_9
    .array-data 4
        0x6
        0x16
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 88
    :array_a
    .array-data 4
        0x6
        0x1a
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 93
    :array_b
    .array-data 4
        0x6
        0x1e
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 98
    :array_c
    .array-data 4
        0x6
        0x22
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 103
    :array_d
    .array-data 4
        0x6
        0x16
        0x26
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 108
    :array_e
    .array-data 4
        0x6
        0x18
        0x2a
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 113
    :array_f
    .array-data 4
        0x6
        0x1a
        0x2e
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 118
    :array_10
    .array-data 4
        0x6
        0x1c
        0x32
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 123
    :array_11
    .array-data 4
        0x6
        0x1e
        0x36
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 128
    :array_12
    .array-data 4
        0x6
        0x20
        0x3a
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 133
    :array_13
    .array-data 4
        0x6
        0x22
        0x3e
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 138
    :array_14
    .array-data 4
        0x6
        0x1a
        0x2e
        0x42
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 143
    :array_15
    .array-data 4
        0x6
        0x1a
        0x30
        0x46
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 150
    :array_16
    .array-data 4
        0x6
        0x1a
        0x32
        0x4a
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 157
    :array_17
    .array-data 4
        0x6
        0x1e
        0x36
        0x4e
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 164
    :array_18
    .array-data 4
        0x6
        0x1e
        0x38
        0x52
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 171
    :array_19
    .array-data 4
        0x6
        0x1e
        0x3a
        0x56
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 178
    :array_1a
    .array-data 4
        0x6
        0x22
        0x3e
        0x5a
        -0x1
        -0x1
        -0x1
    .end array-data

    .line 185
    :array_1b
    .array-data 4
        0x6
        0x1c
        0x32
        0x48
        0x5e
        -0x1
        -0x1
    .end array-data

    .line 192
    :array_1c
    .array-data 4
        0x6
        0x1a
        0x32
        0x4a
        0x62
        -0x1
        -0x1
    .end array-data

    .line 199
    :array_1d
    .array-data 4
        0x6
        0x1e
        0x36
        0x4e
        0x66
        -0x1
        -0x1
    .end array-data

    .line 206
    :array_1e
    .array-data 4
        0x6
        0x1c
        0x36
        0x50
        0x6a
        -0x1
        -0x1
    .end array-data

    .line 213
    :array_1f
    .array-data 4
        0x6
        0x20
        0x3a
        0x54
        0x6e
        -0x1
        -0x1
    .end array-data

    .line 220
    :array_20
    .array-data 4
        0x6
        0x1e
        0x3a
        0x56
        0x72
        -0x1
        -0x1
    .end array-data

    .line 227
    :array_21
    .array-data 4
        0x6
        0x22
        0x3e
        0x5a
        0x76
        -0x1
        -0x1
    .end array-data

    .line 234
    :array_22
    .array-data 4
        0x6
        0x1a
        0x32
        0x4a
        0x62
        0x7a
        -0x1
    .end array-data

    .line 241
    :array_23
    .array-data 4
        0x6
        0x1e
        0x36
        0x4e
        0x66
        0x7e
        -0x1
    .end array-data

    .line 248
    :array_24
    .array-data 4
        0x6
        0x1a
        0x34
        0x4e
        0x68
        0x82
        -0x1
    .end array-data

    .line 255
    :array_25
    .array-data 4
        0x6
        0x1e
        0x38
        0x52
        0x6c
        0x86
        -0x1
    .end array-data

    .line 262
    :array_26
    .array-data 4
        0x6
        0x22
        0x3c
        0x56
        0x70
        0x8a
        -0x1
    .end array-data

    .line 269
    :array_27
    .array-data 4
        0x6
        0x1e
        0x3a
        0x56
        0x72
        0x8e
        -0x1
    .end array-data

    .line 276
    :array_28
    .array-data 4
        0x6
        0x22
        0x3e
        0x5a
        0x76
        0x92
        -0x1
    .end array-data

    .line 283
    :array_29
    .array-data 4
        0x6
        0x1e
        0x36
        0x4e
        0x66
        0x7e
        0x96
    .end array-data

    .line 290
    :array_2a
    .array-data 4
        0x6
        0x18
        0x32
        0x4c
        0x66
        0x80
        0x9a
    .end array-data

    .line 297
    :array_2b
    .array-data 4
        0x6
        0x1c
        0x36
        0x50
        0x6a
        0x84
        0x9e
    .end array-data

    .line 304
    :array_2c
    .array-data 4
        0x6
        0x20
        0x3a
        0x54
        0x6e
        0x88
        0xa2
    .end array-data

    .line 311
    :array_2d
    .array-data 4
        0x6
        0x1a
        0x36
        0x52
        0x6e
        0x8a
        0xa6
    .end array-data

    .line 318
    :array_2e
    .array-data 4
        0x6
        0x1e
        0x3a
        0x56
        0x72
        0x8e
        0xaa
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Lcom/google/zxing/common/a;Lcom/google/zxing/qrcode/decoder/f;Lcom/google/zxing/qrcode/decoder/j;ILcom/google/zxing/qrcode/encoder/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p4, v0}, Lcom/google/zxing/qrcode/encoder/b;->a(B)V

    .line 5
    invoke-static {p2, p4}, Lcom/google/zxing/qrcode/encoder/e;->d(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V

    .line 8
    invoke-static {p1, p3, p4}, Lcom/google/zxing/qrcode/encoder/e;->l(Lcom/google/zxing/qrcode/decoder/f;ILcom/google/zxing/qrcode/encoder/b;)V

    .line 11
    invoke-static {p2, p4}, Lcom/google/zxing/qrcode/encoder/e;->s(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V

    .line 14
    invoke-static {p0, p3, p4}, Lcom/google/zxing/qrcode/encoder/e;->f(Lcom/google/zxing/common/a;ILcom/google/zxing/qrcode/encoder/b;)V

    .line 17
    return-void
.end method

.method static b(II)I
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-static {p1}, Lcom/google/zxing/qrcode/encoder/e;->n(I)I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v1, v0, -0x1

    .line 9
    shl-int/2addr p0, v1

    .line 10
    :goto_0
    invoke-static {p0}, Lcom/google/zxing/qrcode/encoder/e;->n(I)I

    .line 13
    move-result v1

    .line 14
    if-lt v1, v0, :cond_0

    .line 16
    invoke-static {p0}, Lcom/google/zxing/qrcode/encoder/e;->n(I)I

    .line 19
    move-result v1

    .line 20
    sub-int/2addr v1, v0

    .line 21
    shl-int v1, p1, v1

    .line 23
    xor-int/2addr p0, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return p0

    .line 26
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 28
    const-string p1, "0 polynomial"

    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p0
.end method

.method static c(Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/google/zxing/qrcode/encoder/b;->a(B)V

    .line 5
    return-void
.end method

.method static d(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/zxing/qrcode/encoder/e;->j(Lcom/google/zxing/qrcode/encoder/b;)V

    .line 4
    invoke-static {p1}, Lcom/google/zxing/qrcode/encoder/e;->e(Lcom/google/zxing/qrcode/encoder/b;)V

    .line 7
    invoke-static {p0, p1}, Lcom/google/zxing/qrcode/encoder/e;->r(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V

    .line 10
    invoke-static {p1}, Lcom/google/zxing/qrcode/encoder/e;->k(Lcom/google/zxing/qrcode/encoder/b;)V

    .line 13
    return-void
.end method

.method private static e(Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 7
    sub-int/2addr v0, v1

    .line 8
    invoke-virtual {p0, v1, v0}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 17
    move-result v0

    .line 18
    sub-int/2addr v0, v1

    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p0, v1, v0, v2}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 26
    invoke-direct {p0}, Lcom/google/zxing/WriterException;-><init>()V

    .line 29
    throw p0
.end method

.method static f(Lcom/google/zxing/common/a;ILcom/google/zxing/qrcode/encoder/b;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    invoke-virtual {p2}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 10
    move-result v1

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, -0x1

    .line 15
    move v4, v2

    .line 16
    move v5, v3

    .line 17
    :goto_0
    if-lez v0, :cond_6

    .line 19
    const/4 v6, 0x6

    .line 20
    if-ne v0, v6, :cond_0

    .line 22
    add-int/lit8 v0, v0, -0x1

    .line 24
    :cond_0
    :goto_1
    if-ltz v1, :cond_5

    .line 26
    invoke-virtual {p2}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 29
    move-result v6

    .line 30
    if-ge v1, v6, :cond_5

    .line 32
    move v6, v2

    .line 33
    :goto_2
    const/4 v7, 0x2

    .line 34
    if-ge v6, v7, :cond_4

    .line 36
    sub-int v7, v0, v6

    .line 38
    invoke-virtual {p2, v7, v1}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 41
    move-result v8

    .line 42
    invoke-static {v8}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_3

    .line 48
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 51
    move-result v8

    .line 52
    if-ge v4, v8, :cond_1

    .line 54
    invoke-virtual {p0, v4}, Lcom/google/zxing/common/a;->h(I)Z

    .line 57
    move-result v8

    .line 58
    add-int/lit8 v4, v4, 0x1

    .line 60
    goto :goto_3

    .line 61
    :cond_1
    move v8, v2

    .line 62
    :goto_3
    if-eq p1, v3, :cond_2

    .line 64
    invoke-static {p1, v7, v1}, Lcom/google/zxing/qrcode/encoder/d;->f(III)Z

    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_2

    .line 70
    xor-int/lit8 v8, v8, 0x1

    .line 72
    :cond_2
    invoke-virtual {p2, v7, v1, v8}, Lcom/google/zxing/qrcode/encoder/b;->h(IIZ)V

    .line 75
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 77
    goto :goto_2

    .line 78
    :cond_4
    add-int/2addr v1, v5

    .line 79
    goto :goto_1

    .line 80
    :cond_5
    neg-int v5, v5

    .line 81
    add-int/2addr v1, v5

    .line 82
    add-int/lit8 v0, v0, -0x2

    .line 84
    goto :goto_0

    .line 85
    :cond_6
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 88
    move-result p1

    .line 89
    if-ne v4, p1, :cond_7

    .line 91
    return-void

    .line 92
    :cond_7
    new-instance p1, Lcom/google/zxing/WriterException;

    .line 94
    new-instance p2, Ljava/lang/StringBuilder;

    .line 96
    const-string v0, "Not all bits consumed: "

    .line 98
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    const/16 v0, 0x2f

    .line 106
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 109
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 112
    move-result p0

    .line 113
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    move-result-object p0

    .line 120
    invoke-direct {p1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 123
    throw p1
.end method

.method private static g(IILcom/google/zxing/qrcode/encoder/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x8

    .line 5
    if-ge v1, v2, :cond_1

    .line 7
    add-int v2, p0, v1

    .line 9
    invoke-virtual {p2, v2, p1}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 12
    move-result v3

    .line 13
    invoke-static {v3}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 19
    invoke-virtual {p2, v2, p1, v0}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 27
    invoke-direct {p0}, Lcom/google/zxing/WriterException;-><init>()V

    .line 30
    throw p0

    .line 31
    :cond_1
    return-void
.end method

.method private static h(IILcom/google/zxing/qrcode/encoder/b;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x5

    .line 4
    if-ge v1, v2, :cond_1

    .line 6
    sget-object v3, Lcom/google/zxing/qrcode/encoder/e;->b:[[I

    .line 8
    aget-object v3, v3, v1

    .line 10
    move v4, v0

    .line 11
    :goto_1
    if-ge v4, v2, :cond_0

    .line 13
    add-int v5, p0, v4

    .line 15
    add-int v6, p1, v1

    .line 17
    aget v7, v3, v4

    .line 19
    invoke-virtual {p2, v5, v6, v7}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method private static i(IILcom/google/zxing/qrcode/encoder/b;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x7

    .line 4
    if-ge v1, v2, :cond_1

    .line 6
    sget-object v3, Lcom/google/zxing/qrcode/encoder/e;->a:[[I

    .line 8
    aget-object v3, v3, v1

    .line 10
    move v4, v0

    .line 11
    :goto_1
    if-ge v4, v2, :cond_0

    .line 13
    add-int v5, p0, v4

    .line 15
    add-int v6, p1, v1

    .line 17
    aget v7, v3, v4

    .line 19
    invoke-virtual {p2, v5, v6, v7}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-void
.end method

.method private static j(Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/zxing/qrcode/encoder/e;->a:[[I

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 6
    array-length v0, v0

    .line 7
    invoke-static {v1, v1, p0}, Lcom/google/zxing/qrcode/encoder/e;->i(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 10
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 13
    move-result v2

    .line 14
    sub-int/2addr v2, v0

    .line 15
    invoke-static {v2, v1, p0}, Lcom/google/zxing/qrcode/encoder/e;->i(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 18
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 21
    move-result v2

    .line 22
    sub-int/2addr v2, v0

    .line 23
    invoke-static {v1, v2, p0}, Lcom/google/zxing/qrcode/encoder/e;->i(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 26
    const/4 v0, 0x7

    .line 27
    invoke-static {v1, v0, p0}, Lcom/google/zxing/qrcode/encoder/e;->g(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 30
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 33
    move-result v2

    .line 34
    add-int/lit8 v2, v2, -0x8

    .line 36
    invoke-static {v2, v0, p0}, Lcom/google/zxing/qrcode/encoder/e;->g(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 39
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 42
    move-result v2

    .line 43
    add-int/lit8 v2, v2, -0x8

    .line 45
    invoke-static {v1, v2, p0}, Lcom/google/zxing/qrcode/encoder/e;->g(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 48
    invoke-static {v0, v1, p0}, Lcom/google/zxing/qrcode/encoder/e;->m(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 51
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 54
    move-result v2

    .line 55
    add-int/lit8 v2, v2, -0x8

    .line 57
    invoke-static {v2, v1, p0}, Lcom/google/zxing/qrcode/encoder/e;->m(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 60
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 63
    move-result v1

    .line 64
    sub-int/2addr v1, v0

    .line 65
    invoke-static {v0, v1, p0}, Lcom/google/zxing/qrcode/encoder/e;->m(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 68
    return-void
.end method

.method private static k(Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    move v1, v0

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 7
    move-result v2

    .line 8
    sub-int/2addr v2, v0

    .line 9
    if-ge v1, v2, :cond_2

    .line 11
    add-int/lit8 v2, v1, 0x1

    .line 13
    rem-int/lit8 v3, v2, 0x2

    .line 15
    const/4 v4, 0x6

    .line 16
    invoke-virtual {p0, v1, v4}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 19
    move-result v5

    .line 20
    invoke-static {v5}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 26
    invoke-virtual {p0, v1, v4, v3}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 29
    :cond_0
    invoke-virtual {p0, v4, v1}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 32
    move-result v5

    .line 33
    invoke-static {v5}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_1

    .line 39
    invoke-virtual {p0, v4, v1, v3}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 42
    :cond_1
    move v1, v2

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method static l(Lcom/google/zxing/qrcode/decoder/f;ILcom/google/zxing/qrcode/encoder/b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/common/a;

    .line 3
    invoke-direct {v0}, Lcom/google/zxing/common/a;-><init>()V

    .line 6
    invoke-static {p0, p1, v0}, Lcom/google/zxing/qrcode/encoder/e;->p(Lcom/google/zxing/qrcode/decoder/f;ILcom/google/zxing/common/a;)V

    .line 9
    const/4 p0, 0x0

    .line 10
    move p1, p0

    .line 11
    :goto_0
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 14
    move-result v1

    .line 15
    if-ge p1, v1, :cond_1

    .line 17
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    sub-int/2addr v1, v2

    .line 23
    sub-int/2addr v1, p1

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 27
    move-result v1

    .line 28
    sget-object v3, Lcom/google/zxing/qrcode/encoder/e;->d:[[I

    .line 30
    aget-object v3, v3, p1

    .line 32
    aget v4, v3, p0

    .line 34
    aget v3, v3, v2

    .line 36
    invoke-virtual {p2, v4, v3, v1}, Lcom/google/zxing/qrcode/encoder/b;->h(IIZ)V

    .line 39
    const/16 v3, 0x8

    .line 41
    if-ge p1, v3, :cond_0

    .line 43
    invoke-virtual {p2}, Lcom/google/zxing/qrcode/encoder/b;->e()I

    .line 46
    move-result v4

    .line 47
    sub-int/2addr v4, p1

    .line 48
    sub-int/2addr v4, v2

    .line 49
    move v5, v4

    .line 50
    move v4, v3

    .line 51
    move v3, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    invoke-virtual {p2}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 56
    move-result v2

    .line 57
    add-int/lit8 v2, v2, -0x7

    .line 59
    add-int/lit8 v4, p1, -0x8

    .line 61
    add-int/2addr v4, v2

    .line 62
    :goto_1
    invoke-virtual {p2, v3, v4, v1}, Lcom/google/zxing/qrcode/encoder/b;->h(IIZ)V

    .line 65
    add-int/lit8 p1, p1, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-void
.end method

.method private static m(IILcom/google/zxing/qrcode/encoder/b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x7

    .line 4
    if-ge v1, v2, :cond_1

    .line 6
    add-int v2, p1, v1

    .line 8
    invoke-virtual {p2, p0, v2}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 11
    move-result v3

    .line 12
    invoke-static {v3}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 18
    invoke-virtual {p2, p0, v2, v0}, Lcom/google/zxing/qrcode/encoder/b;->g(III)V

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 26
    invoke-direct {p0}, Lcom/google/zxing/WriterException;-><init>()V

    .line 29
    throw p0

    .line 30
    :cond_1
    return-void
.end method

.method static n(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->numberOfLeadingZeros(I)I

    .line 4
    move-result p0

    .line 5
    rsub-int/lit8 p0, p0, 0x20

    .line 7
    return p0
.end method

.method private static o(I)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method static p(Lcom/google/zxing/qrcode/decoder/f;ILcom/google/zxing/common/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/zxing/qrcode/encoder/f;->f(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/f;->b()I

    .line 10
    move-result p0

    .line 11
    shl-int/lit8 p0, p0, 0x3

    .line 13
    or-int/2addr p0, p1

    .line 14
    const/4 p1, 0x5

    .line 15
    invoke-virtual {p2, p0, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 18
    const/16 p1, 0x537

    .line 20
    invoke-static {p0, p1}, Lcom/google/zxing/qrcode/encoder/e;->b(II)I

    .line 23
    move-result p0

    .line 24
    const/16 p1, 0xa

    .line 26
    invoke-virtual {p2, p0, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 29
    new-instance p0, Lcom/google/zxing/common/a;

    .line 31
    invoke-direct {p0}, Lcom/google/zxing/common/a;-><init>()V

    .line 34
    const/16 p1, 0x5412

    .line 36
    const/16 v0, 0xf

    .line 38
    invoke-virtual {p0, p1, v0}, Lcom/google/zxing/common/a;->c(II)V

    .line 41
    invoke-virtual {p2, p0}, Lcom/google/zxing/common/a;->u(Lcom/google/zxing/common/a;)V

    .line 44
    invoke-virtual {p2}, Lcom/google/zxing/common/a;->l()I

    .line 47
    move-result p0

    .line 48
    if-ne p0, v0, :cond_0

    .line 50
    return-void

    .line 51
    :cond_0
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 53
    new-instance p1, Ljava/lang/StringBuilder;

    .line 55
    const-string v0, "should not happen but we got: "

    .line 57
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    invoke-virtual {p2}, Lcom/google/zxing/common/a;->l()I

    .line 63
    move-result p2

    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object p1

    .line 71
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 74
    throw p0

    .line 75
    :cond_1
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 77
    const-string p1, "Invalid mask pattern"

    .line 79
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 82
    throw p0
.end method

.method static q(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/common/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-virtual {p1, v0, v1}, Lcom/google/zxing/common/a;->c(II)V

    .line 9
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 12
    move-result p0

    .line 13
    const/16 v0, 0x1f25

    .line 15
    invoke-static {p0, v0}, Lcom/google/zxing/qrcode/encoder/e;->b(II)I

    .line 18
    move-result p0

    .line 19
    const/16 v0, 0xc

    .line 21
    invoke-virtual {p1, p0, v0}, Lcom/google/zxing/common/a;->c(II)V

    .line 24
    invoke-virtual {p1}, Lcom/google/zxing/common/a;->l()I

    .line 27
    move-result p0

    .line 28
    const/16 v0, 0x12

    .line 30
    if-ne p0, v0, :cond_0

    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p0, Lcom/google/zxing/WriterException;

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    const-string v1, "should not happen but we got: "

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {p1}, Lcom/google/zxing/common/a;->l()I

    .line 45
    move-result p1

    .line 46
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 56
    throw p0
.end method

.method private static r(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 12
    move-result p0

    .line 13
    add-int/lit8 p0, p0, -0x1

    .line 15
    sget-object v0, Lcom/google/zxing/qrcode/encoder/e;->c:[[I

    .line 17
    aget-object p0, v0, p0

    .line 19
    array-length v0, p0

    .line 20
    const/4 v1, 0x0

    .line 21
    move v2, v1

    .line 22
    :goto_0
    if-ge v2, v0, :cond_3

    .line 24
    aget v3, p0, v2

    .line 26
    if-ltz v3, :cond_2

    .line 28
    array-length v4, p0

    .line 29
    move v5, v1

    .line 30
    :goto_1
    if-ge v5, v4, :cond_2

    .line 32
    aget v6, p0, v5

    .line 34
    if-ltz v6, :cond_1

    .line 36
    invoke-virtual {p1, v6, v3}, Lcom/google/zxing/qrcode/encoder/b;->b(II)B

    .line 39
    move-result v7

    .line 40
    invoke-static {v7}, Lcom/google/zxing/qrcode/encoder/e;->o(I)Z

    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_1

    .line 46
    add-int/lit8 v6, v6, -0x2

    .line 48
    add-int/lit8 v7, v3, -0x2

    .line 50
    invoke-static {v6, v7, p1}, Lcom/google/zxing/qrcode/encoder/e;->h(IILcom/google/zxing/qrcode/encoder/b;)V

    .line 53
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    :goto_2
    return-void
.end method

.method static s(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/qrcode/encoder/b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/decoder/j;->j()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    goto :goto_2

    .line 9
    :cond_0
    new-instance v0, Lcom/google/zxing/common/a;

    .line 11
    invoke-direct {v0}, Lcom/google/zxing/common/a;-><init>()V

    .line 14
    invoke-static {p0, v0}, Lcom/google/zxing/qrcode/encoder/e;->q(Lcom/google/zxing/qrcode/decoder/j;Lcom/google/zxing/common/a;)V

    .line 17
    const/4 p0, 0x0

    .line 18
    const/16 v1, 0x11

    .line 20
    move v2, p0

    .line 21
    :goto_0
    const/4 v3, 0x6

    .line 22
    if-ge v2, v3, :cond_2

    .line 24
    move v3, p0

    .line 25
    :goto_1
    const/4 v4, 0x3

    .line 26
    if-ge v3, v4, :cond_1

    .line 28
    invoke-virtual {v0, v1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 31
    move-result v4

    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 34
    invoke-virtual {p1}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 37
    move-result v5

    .line 38
    add-int/lit8 v5, v5, -0xb

    .line 40
    add-int/2addr v5, v3

    .line 41
    invoke-virtual {p1, v2, v5, v4}, Lcom/google/zxing/qrcode/encoder/b;->h(IIZ)V

    .line 44
    invoke-virtual {p1}, Lcom/google/zxing/qrcode/encoder/b;->d()I

    .line 47
    move-result v5

    .line 48
    add-int/lit8 v5, v5, -0xb

    .line 50
    add-int/2addr v5, v3

    .line 51
    invoke-virtual {p1, v5, v2, v4}, Lcom/google/zxing/qrcode/encoder/b;->h(IIZ)V

    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_2
    return-void
.end method
