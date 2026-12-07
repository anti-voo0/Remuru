.class public final Lcom/google/zxing/datamatrix/decoder/e;
.super Ljava/lang/Object;
.source "Version.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/zxing/datamatrix/decoder/e$b;,
        Lcom/google/zxing/datamatrix/decoder/e$c;
    }
.end annotation


# static fields
.field private static final h:[Lcom/google/zxing/datamatrix/decoder/e;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:I

.field private final e:I

.field private final f:Lcom/google/zxing/datamatrix/decoder/e$c;

.field private final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/zxing/datamatrix/decoder/e;->a()[Lcom/google/zxing/datamatrix/decoder/e;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/google/zxing/datamatrix/decoder/e;->h:[Lcom/google/zxing/datamatrix/decoder/e;

    .line 7
    return-void
.end method

.method private constructor <init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/google/zxing/datamatrix/decoder/e;->a:I

    .line 6
    iput p2, p0, Lcom/google/zxing/datamatrix/decoder/e;->b:I

    .line 8
    iput p3, p0, Lcom/google/zxing/datamatrix/decoder/e;->c:I

    .line 10
    iput p4, p0, Lcom/google/zxing/datamatrix/decoder/e;->d:I

    .line 12
    iput p5, p0, Lcom/google/zxing/datamatrix/decoder/e;->e:I

    .line 14
    iput-object p6, p0, Lcom/google/zxing/datamatrix/decoder/e;->f:Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 16
    invoke-virtual {p6}, Lcom/google/zxing/datamatrix/decoder/e$c;->b()I

    .line 19
    move-result p1

    .line 20
    invoke-virtual {p6}, Lcom/google/zxing/datamatrix/decoder/e$c;->a()[Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 23
    move-result-object p2

    .line 24
    array-length p3, p2

    .line 25
    const/4 p4, 0x0

    .line 26
    move p5, p4

    .line 27
    :goto_0
    if-ge p4, p3, :cond_0

    .line 29
    aget-object p6, p2, p4

    .line 31
    invoke-virtual {p6}, Lcom/google/zxing/datamatrix/decoder/e$b;->a()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {p6}, Lcom/google/zxing/datamatrix/decoder/e$b;->b()I

    .line 38
    move-result p6

    .line 39
    add-int/2addr p6, p1

    .line 40
    mul-int/2addr p6, v0

    .line 41
    add-int/2addr p5, p6

    .line 42
    add-int/lit8 p4, p4, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iput p5, p0, Lcom/google/zxing/datamatrix/decoder/e;->g:I

    .line 47
    return-void
.end method

.method private static a()[Lcom/google/zxing/datamatrix/decoder/e;
    .locals 64

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/datamatrix/decoder/e;

    .line 3
    new-instance v6, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 5
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 7
    const/4 v7, 0x1

    .line 8
    const/4 v2, 0x3

    .line 9
    const/4 v8, 0x0

    .line 10
    invoke-direct {v1, v7, v2, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 13
    const/4 v9, 0x5

    .line 14
    invoke-direct {v6, v9, v1, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 17
    const/4 v1, 0x1

    .line 18
    const/16 v2, 0xa

    .line 20
    const/16 v3, 0xa

    .line 22
    const/16 v4, 0x8

    .line 24
    const/16 v5, 0x8

    .line 26
    invoke-direct/range {v0 .. v6}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 29
    new-instance v2, Lcom/google/zxing/datamatrix/decoder/e;

    .line 31
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 33
    new-instance v3, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 35
    invoke-direct {v3, v7, v9, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 38
    const/4 v4, 0x7

    .line 39
    invoke-direct {v1, v4, v3, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 42
    const/4 v11, 0x2

    .line 43
    const/16 v12, 0xc

    .line 45
    const/16 v13, 0xc

    .line 47
    const/16 v14, 0xa

    .line 49
    const/16 v15, 0xa

    .line 51
    move-object/from16 v16, v1

    .line 53
    move-object v10, v2

    .line 54
    invoke-direct/range {v10 .. v16}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 57
    new-instance v3, Lcom/google/zxing/datamatrix/decoder/e;

    .line 59
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 61
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 63
    const/16 v6, 0x8

    .line 65
    invoke-direct {v5, v7, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 68
    const/16 v10, 0xa

    .line 70
    invoke-direct {v1, v10, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 73
    const/4 v11, 0x3

    .line 74
    const/16 v12, 0xe

    .line 76
    const/16 v13, 0xe

    .line 78
    const/16 v14, 0xc

    .line 80
    const/16 v15, 0xc

    .line 82
    move-object/from16 v16, v1

    .line 84
    move v1, v10

    .line 85
    move-object v10, v3

    .line 86
    invoke-direct/range {v10 .. v16}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 89
    new-instance v10, Lcom/google/zxing/datamatrix/decoder/e;

    .line 91
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 93
    new-instance v11, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 95
    const/16 v12, 0xc

    .line 97
    invoke-direct {v11, v7, v12, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 100
    invoke-direct {v5, v12, v11, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 103
    const/4 v11, 0x4

    .line 104
    const/16 v12, 0x10

    .line 106
    const/16 v13, 0x10

    .line 108
    const/16 v14, 0xe

    .line 110
    const/16 v15, 0xe

    .line 112
    move-object/from16 v16, v5

    .line 114
    invoke-direct/range {v10 .. v16}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 117
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e;

    .line 119
    new-instance v11, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 121
    new-instance v12, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 123
    const/16 v13, 0x12

    .line 125
    invoke-direct {v12, v7, v13, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 128
    invoke-direct {v11, v14, v12, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 131
    const/4 v12, 0x5

    .line 132
    move v15, v13

    .line 133
    move/from16 v16, v14

    .line 135
    const/16 v14, 0x12

    .line 137
    move/from16 v17, v15

    .line 139
    const/16 v15, 0x10

    .line 141
    move/from16 v18, v16

    .line 143
    const/16 v16, 0x10

    .line 145
    move-object/from16 v63, v11

    .line 147
    move-object v11, v5

    .line 148
    move/from16 v5, v17

    .line 150
    move-object/from16 v17, v63

    .line 152
    invoke-direct/range {v11 .. v17}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 155
    new-instance v12, Lcom/google/zxing/datamatrix/decoder/e;

    .line 157
    new-instance v13, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 159
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 161
    const/16 v15, 0x16

    .line 163
    invoke-direct {v14, v7, v15, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 166
    invoke-direct {v13, v5, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 169
    move-object/from16 v18, v13

    .line 171
    const/4 v13, 0x6

    .line 172
    const/16 v14, 0x14

    .line 174
    move/from16 v16, v15

    .line 176
    const/16 v15, 0x14

    .line 178
    move/from16 v17, v16

    .line 180
    const/16 v16, 0x12

    .line 182
    move/from16 v19, v17

    .line 184
    const/16 v17, 0x12

    .line 186
    move/from16 v5, v19

    .line 188
    invoke-direct/range {v12 .. v18}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 191
    new-instance v13, Lcom/google/zxing/datamatrix/decoder/e;

    .line 193
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 195
    new-instance v15, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 197
    const/16 v5, 0x1e

    .line 199
    invoke-direct {v15, v7, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 202
    const/16 v5, 0x14

    .line 204
    invoke-direct {v14, v5, v15, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 207
    move-object/from16 v19, v14

    .line 209
    const/4 v14, 0x7

    .line 210
    const/16 v15, 0x16

    .line 212
    const/16 v16, 0x16

    .line 214
    const/16 v17, 0x14

    .line 216
    const/16 v18, 0x14

    .line 218
    invoke-direct/range {v13 .. v19}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 221
    new-instance v22, Lcom/google/zxing/datamatrix/decoder/e;

    .line 223
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 225
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 227
    const/16 v15, 0x24

    .line 229
    invoke-direct {v14, v7, v15, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 232
    const/16 v1, 0x18

    .line 234
    invoke-direct {v5, v1, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 237
    const/16 v23, 0x8

    .line 239
    const/16 v24, 0x18

    .line 241
    const/16 v25, 0x18

    .line 243
    const/16 v26, 0x16

    .line 245
    const/16 v27, 0x16

    .line 247
    move-object/from16 v28, v5

    .line 249
    invoke-direct/range {v22 .. v28}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 252
    new-instance v23, Lcom/google/zxing/datamatrix/decoder/e;

    .line 254
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 256
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 258
    const/16 v1, 0x2c

    .line 260
    invoke-direct {v14, v7, v1, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 263
    const/16 v1, 0x1c

    .line 265
    invoke-direct {v5, v1, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 268
    const/16 v24, 0x9

    .line 270
    const/16 v25, 0x1a

    .line 272
    const/16 v26, 0x1a

    .line 274
    const/16 v27, 0x18

    .line 276
    const/16 v28, 0x18

    .line 278
    move-object/from16 v29, v5

    .line 280
    invoke-direct/range {v23 .. v29}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 283
    new-instance v24, Lcom/google/zxing/datamatrix/decoder/e;

    .line 285
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 287
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 289
    const/16 v1, 0x3e

    .line 291
    invoke-direct {v14, v7, v1, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 294
    invoke-direct {v5, v15, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 297
    const/16 v25, 0xa

    .line 299
    const/16 v26, 0x20

    .line 301
    const/16 v27, 0x20

    .line 303
    const/16 v28, 0xe

    .line 305
    const/16 v29, 0xe

    .line 307
    move-object/from16 v30, v5

    .line 309
    invoke-direct/range {v24 .. v30}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 312
    new-instance v31, Lcom/google/zxing/datamatrix/decoder/e;

    .line 314
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 316
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 318
    const/16 v4, 0x56

    .line 320
    invoke-direct {v14, v7, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 323
    const/16 v4, 0x2a

    .line 325
    invoke-direct {v5, v4, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 328
    const/16 v32, 0xb

    .line 330
    const/16 v33, 0x24

    .line 332
    const/16 v34, 0x24

    .line 334
    const/16 v35, 0x10

    .line 336
    const/16 v36, 0x10

    .line 338
    move-object/from16 v37, v5

    .line 340
    invoke-direct/range {v31 .. v37}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 343
    new-instance v32, Lcom/google/zxing/datamatrix/decoder/e;

    .line 345
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 347
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 349
    const/16 v9, 0x72

    .line 351
    invoke-direct {v14, v7, v9, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 354
    const/16 v1, 0x30

    .line 356
    invoke-direct {v5, v1, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 359
    const/16 v33, 0xc

    .line 361
    const/16 v34, 0x28

    .line 363
    const/16 v35, 0x28

    .line 365
    const/16 v36, 0x12

    .line 367
    const/16 v37, 0x12

    .line 369
    move-object/from16 v38, v5

    .line 371
    invoke-direct/range {v32 .. v38}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 374
    new-instance v33, Lcom/google/zxing/datamatrix/decoder/e;

    .line 376
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 378
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 380
    const/16 v6, 0x90

    .line 382
    invoke-direct {v14, v7, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 385
    const/16 v6, 0x38

    .line 387
    invoke-direct {v5, v6, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 390
    const/16 v34, 0xd

    .line 392
    const/16 v35, 0x2c

    .line 394
    const/16 v36, 0x2c

    .line 396
    const/16 v37, 0x14

    .line 398
    const/16 v38, 0x14

    .line 400
    move-object/from16 v39, v5

    .line 402
    invoke-direct/range {v33 .. v39}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 405
    new-instance v34, Lcom/google/zxing/datamatrix/decoder/e;

    .line 407
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 409
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 411
    const/16 v1, 0xae

    .line 413
    invoke-direct {v14, v7, v1, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 416
    const/16 v1, 0x44

    .line 418
    invoke-direct {v5, v1, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 421
    const/16 v35, 0xe

    .line 423
    const/16 v36, 0x30

    .line 425
    const/16 v37, 0x30

    .line 427
    const/16 v38, 0x16

    .line 429
    const/16 v39, 0x16

    .line 431
    move-object/from16 v40, v5

    .line 433
    invoke-direct/range {v34 .. v40}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 436
    new-instance v35, Lcom/google/zxing/datamatrix/decoder/e;

    .line 438
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 440
    new-instance v14, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 442
    const/16 v7, 0x66

    .line 444
    const/4 v1, 0x2

    .line 445
    invoke-direct {v14, v1, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 448
    invoke-direct {v5, v4, v14, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 451
    const/16 v36, 0xf

    .line 453
    const/16 v37, 0x34

    .line 455
    const/16 v38, 0x34

    .line 457
    const/16 v39, 0x18

    .line 459
    const/16 v40, 0x18

    .line 461
    move-object/from16 v41, v5

    .line 463
    invoke-direct/range {v35 .. v41}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 466
    new-instance v43, Lcom/google/zxing/datamatrix/decoder/e;

    .line 468
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 470
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 472
    const/16 v7, 0x8c

    .line 474
    invoke-direct {v5, v1, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 477
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 480
    const/16 v44, 0x10

    .line 482
    const/16 v45, 0x40

    .line 484
    const/16 v46, 0x40

    .line 486
    const/16 v47, 0xe

    .line 488
    const/16 v48, 0xe

    .line 490
    move-object/from16 v49, v4

    .line 492
    invoke-direct/range {v43 .. v49}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 495
    new-instance v44, Lcom/google/zxing/datamatrix/decoder/e;

    .line 497
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 499
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 501
    const/16 v7, 0x5c

    .line 503
    const/4 v14, 0x4

    .line 504
    invoke-direct {v5, v14, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 507
    invoke-direct {v4, v15, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 510
    const/16 v45, 0x11

    .line 512
    const/16 v46, 0x48

    .line 514
    const/16 v47, 0x48

    .line 516
    const/16 v48, 0x10

    .line 518
    const/16 v49, 0x10

    .line 520
    move-object/from16 v50, v4

    .line 522
    invoke-direct/range {v44 .. v50}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 525
    new-instance v45, Lcom/google/zxing/datamatrix/decoder/e;

    .line 527
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 529
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 531
    invoke-direct {v5, v14, v9, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 534
    const/16 v7, 0x30

    .line 536
    invoke-direct {v4, v7, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 539
    const/16 v46, 0x12

    .line 541
    const/16 v47, 0x50

    .line 543
    const/16 v48, 0x50

    .line 545
    const/16 v49, 0x12

    .line 547
    const/16 v50, 0x12

    .line 549
    move-object/from16 v51, v4

    .line 551
    invoke-direct/range {v45 .. v51}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 554
    new-instance v46, Lcom/google/zxing/datamatrix/decoder/e;

    .line 556
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 558
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 560
    const/16 v7, 0x90

    .line 562
    invoke-direct {v5, v14, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 565
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 568
    const/16 v47, 0x13

    .line 570
    const/16 v48, 0x58

    .line 572
    const/16 v49, 0x58

    .line 574
    const/16 v50, 0x14

    .line 576
    const/16 v51, 0x14

    .line 578
    move-object/from16 v52, v4

    .line 580
    invoke-direct/range {v46 .. v52}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 583
    new-instance v47, Lcom/google/zxing/datamatrix/decoder/e;

    .line 585
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 587
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 589
    const/16 v7, 0xae

    .line 591
    invoke-direct {v5, v14, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 594
    const/16 v7, 0x44

    .line 596
    invoke-direct {v4, v7, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 599
    const/16 v48, 0x14

    .line 601
    const/16 v49, 0x60

    .line 603
    const/16 v50, 0x60

    .line 605
    const/16 v51, 0x16

    .line 607
    const/16 v52, 0x16

    .line 609
    move-object/from16 v53, v4

    .line 611
    invoke-direct/range {v47 .. v53}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 614
    new-instance v48, Lcom/google/zxing/datamatrix/decoder/e;

    .line 616
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 618
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 620
    const/4 v7, 0x6

    .line 621
    const/16 v9, 0x88

    .line 623
    invoke-direct {v5, v7, v9, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 626
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 629
    const/16 v49, 0x15

    .line 631
    const/16 v50, 0x68

    .line 633
    const/16 v51, 0x68

    .line 635
    const/16 v52, 0x18

    .line 637
    const/16 v53, 0x18

    .line 639
    move-object/from16 v54, v4

    .line 641
    invoke-direct/range {v48 .. v54}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 644
    new-instance v49, Lcom/google/zxing/datamatrix/decoder/e;

    .line 646
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 648
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 650
    const/4 v6, 0x6

    .line 651
    const/16 v7, 0xaf

    .line 653
    invoke-direct {v5, v6, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 656
    const/16 v7, 0x44

    .line 658
    invoke-direct {v4, v7, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 661
    const/16 v50, 0x16

    .line 663
    const/16 v51, 0x78

    .line 665
    const/16 v52, 0x78

    .line 667
    const/16 v53, 0x12

    .line 669
    const/16 v54, 0x12

    .line 671
    move-object/from16 v55, v4

    .line 673
    invoke-direct/range {v49 .. v55}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 676
    new-instance v36, Lcom/google/zxing/datamatrix/decoder/e;

    .line 678
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 680
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 682
    const/16 v6, 0xa3

    .line 684
    const/16 v7, 0x8

    .line 686
    invoke-direct {v5, v7, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 689
    const/16 v6, 0x3e

    .line 691
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 694
    const/16 v37, 0x17

    .line 696
    const/16 v38, 0x84

    .line 698
    const/16 v39, 0x84

    .line 700
    const/16 v40, 0x14

    .line 702
    const/16 v41, 0x14

    .line 704
    move-object/from16 v42, v4

    .line 706
    invoke-direct/range {v36 .. v42}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 709
    new-instance v50, Lcom/google/zxing/datamatrix/decoder/e;

    .line 711
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 713
    new-instance v5, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 715
    const/16 v6, 0x9c

    .line 717
    const/16 v7, 0x8

    .line 719
    invoke-direct {v5, v7, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 722
    new-instance v6, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 724
    const/16 v7, 0x9b

    .line 726
    invoke-direct {v6, v1, v7, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 729
    const/16 v1, 0x3e

    .line 731
    invoke-direct {v4, v1, v5, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 734
    const/16 v51, 0x18

    .line 736
    const/16 v52, 0x90

    .line 738
    const/16 v53, 0x90

    .line 740
    const/16 v54, 0x16

    .line 742
    const/16 v55, 0x16

    .line 744
    move-object/from16 v56, v4

    .line 746
    invoke-direct/range {v50 .. v56}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 749
    new-instance v51, Lcom/google/zxing/datamatrix/decoder/e;

    .line 751
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 753
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 755
    const/4 v5, 0x1

    .line 756
    const/4 v6, 0x5

    .line 757
    invoke-direct {v4, v5, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 760
    const/4 v6, 0x7

    .line 761
    invoke-direct {v1, v6, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 764
    const/16 v52, 0x19

    .line 766
    const/16 v53, 0x8

    .line 768
    const/16 v54, 0x12

    .line 770
    const/16 v55, 0x6

    .line 772
    const/16 v56, 0x10

    .line 774
    move-object/from16 v57, v1

    .line 776
    invoke-direct/range {v51 .. v57}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 779
    new-instance v52, Lcom/google/zxing/datamatrix/decoder/e;

    .line 781
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 783
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 785
    const/16 v6, 0xa

    .line 787
    invoke-direct {v4, v5, v6, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 790
    const/16 v5, 0xb

    .line 792
    invoke-direct {v1, v5, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 795
    const/16 v53, 0x1a

    .line 797
    const/16 v54, 0x8

    .line 799
    const/16 v55, 0x20

    .line 801
    const/16 v56, 0x6

    .line 803
    const/16 v57, 0xe

    .line 805
    move-object/from16 v58, v1

    .line 807
    invoke-direct/range {v52 .. v58}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 810
    new-instance v53, Lcom/google/zxing/datamatrix/decoder/e;

    .line 812
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 814
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 816
    const/16 v5, 0x10

    .line 818
    const/4 v6, 0x1

    .line 819
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 822
    const/16 v5, 0xe

    .line 824
    invoke-direct {v1, v5, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 827
    const/16 v54, 0x1b

    .line 829
    const/16 v55, 0xc

    .line 831
    const/16 v56, 0x1a

    .line 833
    const/16 v57, 0xa

    .line 835
    const/16 v58, 0x18

    .line 837
    move-object/from16 v59, v1

    .line 839
    invoke-direct/range {v53 .. v59}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 842
    new-instance v54, Lcom/google/zxing/datamatrix/decoder/e;

    .line 844
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 846
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 848
    const/16 v5, 0x16

    .line 850
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 853
    const/16 v5, 0x12

    .line 855
    invoke-direct {v1, v5, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 858
    const/16 v55, 0x1c

    .line 860
    const/16 v56, 0xc

    .line 862
    const/16 v57, 0x24

    .line 864
    const/16 v58, 0xa

    .line 866
    const/16 v59, 0x10

    .line 868
    move-object/from16 v60, v1

    .line 870
    invoke-direct/range {v54 .. v60}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 873
    new-instance v55, Lcom/google/zxing/datamatrix/decoder/e;

    .line 875
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 877
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 879
    const/16 v5, 0x20

    .line 881
    const/4 v6, 0x1

    .line 882
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 885
    const/16 v5, 0x18

    .line 887
    invoke-direct {v1, v5, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 890
    const/16 v56, 0x1d

    .line 892
    const/16 v57, 0x10

    .line 894
    const/16 v58, 0x24

    .line 896
    const/16 v59, 0xe

    .line 898
    const/16 v60, 0x10

    .line 900
    move-object/from16 v61, v1

    .line 902
    invoke-direct/range {v55 .. v61}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 905
    new-instance v56, Lcom/google/zxing/datamatrix/decoder/e;

    .line 907
    new-instance v1, Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 909
    new-instance v4, Lcom/google/zxing/datamatrix/decoder/e$b;

    .line 911
    const/16 v5, 0x31

    .line 913
    const/4 v6, 0x1

    .line 914
    invoke-direct {v4, v6, v5, v8}, Lcom/google/zxing/datamatrix/decoder/e$b;-><init>(IILcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 917
    const/16 v5, 0x1c

    .line 919
    invoke-direct {v1, v5, v4, v8}, Lcom/google/zxing/datamatrix/decoder/e$c;-><init>(ILcom/google/zxing/datamatrix/decoder/e$b;Lcom/google/zxing/datamatrix/decoder/e$a;)V

    .line 922
    const/16 v57, 0x1e

    .line 924
    const/16 v58, 0x10

    .line 926
    const/16 v59, 0x30

    .line 928
    const/16 v60, 0xe

    .line 930
    const/16 v61, 0x16

    .line 932
    move-object/from16 v62, v1

    .line 934
    invoke-direct/range {v56 .. v62}, Lcom/google/zxing/datamatrix/decoder/e;-><init>(IIIIILcom/google/zxing/datamatrix/decoder/e$c;)V

    .line 937
    move-object v1, v0

    .line 938
    move-object v4, v10

    .line 939
    move-object v5, v11

    .line 940
    move-object v6, v12

    .line 941
    move-object v7, v13

    .line 942
    move-object/from16 v8, v22

    .line 944
    move-object/from16 v9, v23

    .line 946
    move-object/from16 v10, v24

    .line 948
    move-object/from16 v11, v31

    .line 950
    move-object/from16 v12, v32

    .line 952
    move-object/from16 v13, v33

    .line 954
    move-object/from16 v14, v34

    .line 956
    move-object/from16 v15, v35

    .line 958
    move-object/from16 v23, v36

    .line 960
    move-object/from16 v16, v43

    .line 962
    move-object/from16 v17, v44

    .line 964
    move-object/from16 v18, v45

    .line 966
    move-object/from16 v19, v46

    .line 968
    move-object/from16 v20, v47

    .line 970
    move-object/from16 v21, v48

    .line 972
    move-object/from16 v22, v49

    .line 974
    move-object/from16 v24, v50

    .line 976
    move-object/from16 v25, v51

    .line 978
    move-object/from16 v26, v52

    .line 980
    move-object/from16 v27, v53

    .line 982
    move-object/from16 v28, v54

    .line 984
    move-object/from16 v29, v55

    .line 986
    move-object/from16 v30, v56

    .line 988
    filled-new-array/range {v1 .. v30}, [Lcom/google/zxing/datamatrix/decoder/e;

    .line 991
    move-result-object v0

    .line 992
    return-object v0
.end method

.method public static h(II)Lcom/google/zxing/datamatrix/decoder/e;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p0, 0x1

    .line 3
    if-nez v0, :cond_2

    .line 5
    and-int/lit8 v0, p1, 0x1

    .line 7
    if-nez v0, :cond_2

    .line 9
    sget-object v0, Lcom/google/zxing/datamatrix/decoder/e;->h:[Lcom/google/zxing/datamatrix/decoder/e;

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    aget-object v3, v0, v2

    .line 17
    iget v4, v3, Lcom/google/zxing/datamatrix/decoder/e;->b:I

    .line 19
    if-ne v4, p0, :cond_0

    .line 21
    iget v4, v3, Lcom/google/zxing/datamatrix/decoder/e;->c:I

    .line 23
    if-ne v4, p1, :cond_0

    .line 25
    return-object v3

    .line 26
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {}, Lcom/google/zxing/FormatException;->a()Lcom/google/zxing/FormatException;

    .line 32
    move-result-object p0

    .line 33
    throw p0

    .line 34
    :cond_2
    invoke-static {}, Lcom/google/zxing/FormatException;->a()Lcom/google/zxing/FormatException;

    .line 37
    move-result-object p0

    .line 38
    throw p0
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->e:I

    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->d:I

    .line 3
    return v0
.end method

.method d()Lcom/google/zxing/datamatrix/decoder/e$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->f:Lcom/google/zxing/datamatrix/decoder/e$c;

    .line 3
    return-object v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->c:I

    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->b:I

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->g:I

    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->a:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/zxing/datamatrix/decoder/e;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
