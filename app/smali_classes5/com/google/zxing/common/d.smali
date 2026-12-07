.class public final enum Lcom/google/zxing/common/d;
.super Ljava/lang/Enum;
.source "CharacterSetECI.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/zxing/common/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/zxing/common/d;

.field public static final enum ASCII:Lcom/google/zxing/common/d;

.field public static final enum Big5:Lcom/google/zxing/common/d;

.field public static final enum Cp1250:Lcom/google/zxing/common/d;

.field public static final enum Cp1251:Lcom/google/zxing/common/d;

.field public static final enum Cp1252:Lcom/google/zxing/common/d;

.field public static final enum Cp1256:Lcom/google/zxing/common/d;

.field public static final enum Cp437:Lcom/google/zxing/common/d;

.field public static final enum EUC_KR:Lcom/google/zxing/common/d;

.field public static final enum GB18030:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_1:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_10:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_11:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_13:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_14:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_15:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_16:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_2:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_3:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_4:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_5:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_6:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_7:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_8:Lcom/google/zxing/common/d;

.field public static final enum ISO8859_9:Lcom/google/zxing/common/d;

.field private static final NAME_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/google/zxing/common/d;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum SJIS:Lcom/google/zxing/common/d;

.field public static final enum UTF8:Lcom/google/zxing/common/d;

.field public static final enum UnicodeBigUnmarked:Lcom/google/zxing/common/d;

.field private static final VALUE_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/google/zxing/common/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final otherEncodingNames:[Ljava/lang/String;

.field private final values:[I


# direct methods
.method static constructor <clinit>()V
    .locals 31

    .prologue
    .line 1
    new-instance v1, Lcom/google/zxing/common/d;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    filled-new-array {v0, v2}, [I

    .line 8
    move-result-object v3

    .line 9
    new-array v4, v0, [Ljava/lang/String;

    .line 11
    const-string v5, "Cp437"

    .line 13
    invoke-direct {v1, v5, v0, v3, v4}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 16
    sput-object v1, Lcom/google/zxing/common/d;->Cp437:Lcom/google/zxing/common/d;

    .line 18
    new-instance v3, Lcom/google/zxing/common/d;

    .line 20
    const/4 v4, 0x1

    .line 21
    const/4 v5, 0x3

    .line 22
    filled-new-array {v4, v5}, [I

    .line 25
    move-result-object v6

    .line 26
    const-string v7, "ISO-8859-1"

    .line 28
    filled-new-array {v7}, [Ljava/lang/String;

    .line 31
    move-result-object v7

    .line 32
    const-string v8, "ISO8859_1"

    .line 34
    invoke-direct {v3, v8, v4, v6, v7}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 37
    sput-object v3, Lcom/google/zxing/common/d;->ISO8859_1:Lcom/google/zxing/common/d;

    .line 39
    move-object v4, v3

    .line 40
    new-instance v3, Lcom/google/zxing/common/d;

    .line 42
    const-string v6, "ISO-8859-2"

    .line 44
    filled-new-array {v6}, [Ljava/lang/String;

    .line 47
    move-result-object v6

    .line 48
    const-string v7, "ISO8859_2"

    .line 50
    const/4 v8, 0x4

    .line 51
    invoke-direct {v3, v7, v2, v8, v6}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 54
    sput-object v3, Lcom/google/zxing/common/d;->ISO8859_2:Lcom/google/zxing/common/d;

    .line 56
    move-object v2, v4

    .line 57
    new-instance v4, Lcom/google/zxing/common/d;

    .line 59
    const-string v6, "ISO-8859-3"

    .line 61
    filled-new-array {v6}, [Ljava/lang/String;

    .line 64
    move-result-object v6

    .line 65
    const-string v7, "ISO8859_3"

    .line 67
    const/4 v9, 0x5

    .line 68
    invoke-direct {v4, v7, v5, v9, v6}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 71
    sput-object v4, Lcom/google/zxing/common/d;->ISO8859_3:Lcom/google/zxing/common/d;

    .line 73
    new-instance v5, Lcom/google/zxing/common/d;

    .line 75
    const-string v6, "ISO-8859-4"

    .line 77
    filled-new-array {v6}, [Ljava/lang/String;

    .line 80
    move-result-object v6

    .line 81
    const-string v7, "ISO8859_4"

    .line 83
    const/4 v10, 0x6

    .line 84
    invoke-direct {v5, v7, v8, v10, v6}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 87
    sput-object v5, Lcom/google/zxing/common/d;->ISO8859_4:Lcom/google/zxing/common/d;

    .line 89
    new-instance v6, Lcom/google/zxing/common/d;

    .line 91
    const-string v7, "ISO-8859-5"

    .line 93
    filled-new-array {v7}, [Ljava/lang/String;

    .line 96
    move-result-object v7

    .line 97
    const-string v8, "ISO8859_5"

    .line 99
    const/4 v11, 0x7

    .line 100
    invoke-direct {v6, v8, v9, v11, v7}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 103
    sput-object v6, Lcom/google/zxing/common/d;->ISO8859_5:Lcom/google/zxing/common/d;

    .line 105
    new-instance v7, Lcom/google/zxing/common/d;

    .line 107
    const-string v8, "ISO-8859-6"

    .line 109
    filled-new-array {v8}, [Ljava/lang/String;

    .line 112
    move-result-object v8

    .line 113
    const-string v9, "ISO8859_6"

    .line 115
    const/16 v12, 0x8

    .line 117
    invoke-direct {v7, v9, v10, v12, v8}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 120
    sput-object v7, Lcom/google/zxing/common/d;->ISO8859_6:Lcom/google/zxing/common/d;

    .line 122
    new-instance v8, Lcom/google/zxing/common/d;

    .line 124
    const-string v9, "ISO-8859-7"

    .line 126
    filled-new-array {v9}, [Ljava/lang/String;

    .line 129
    move-result-object v9

    .line 130
    const-string v10, "ISO8859_7"

    .line 132
    const/16 v13, 0x9

    .line 134
    invoke-direct {v8, v10, v11, v13, v9}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 137
    sput-object v8, Lcom/google/zxing/common/d;->ISO8859_7:Lcom/google/zxing/common/d;

    .line 139
    new-instance v9, Lcom/google/zxing/common/d;

    .line 141
    const-string v10, "ISO-8859-8"

    .line 143
    filled-new-array {v10}, [Ljava/lang/String;

    .line 146
    move-result-object v10

    .line 147
    const-string v11, "ISO8859_8"

    .line 149
    const/16 v14, 0xa

    .line 151
    invoke-direct {v9, v11, v12, v14, v10}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 154
    sput-object v9, Lcom/google/zxing/common/d;->ISO8859_8:Lcom/google/zxing/common/d;

    .line 156
    new-instance v10, Lcom/google/zxing/common/d;

    .line 158
    const-string v11, "ISO-8859-9"

    .line 160
    filled-new-array {v11}, [Ljava/lang/String;

    .line 163
    move-result-object v11

    .line 164
    const-string v12, "ISO8859_9"

    .line 166
    const/16 v15, 0xb

    .line 168
    invoke-direct {v10, v12, v13, v15, v11}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 171
    sput-object v10, Lcom/google/zxing/common/d;->ISO8859_9:Lcom/google/zxing/common/d;

    .line 173
    new-instance v11, Lcom/google/zxing/common/d;

    .line 175
    const-string v12, "ISO-8859-10"

    .line 177
    filled-new-array {v12}, [Ljava/lang/String;

    .line 180
    move-result-object v12

    .line 181
    const-string v13, "ISO8859_10"

    .line 183
    const/16 v0, 0xc

    .line 185
    invoke-direct {v11, v13, v14, v0, v12}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 188
    sput-object v11, Lcom/google/zxing/common/d;->ISO8859_10:Lcom/google/zxing/common/d;

    .line 190
    new-instance v12, Lcom/google/zxing/common/d;

    .line 192
    const-string v13, "ISO-8859-11"

    .line 194
    filled-new-array {v13}, [Ljava/lang/String;

    .line 197
    move-result-object v13

    .line 198
    const-string v14, "ISO8859_11"

    .line 200
    const/16 v0, 0xd

    .line 202
    invoke-direct {v12, v14, v15, v0, v13}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 205
    sput-object v12, Lcom/google/zxing/common/d;->ISO8859_11:Lcom/google/zxing/common/d;

    .line 207
    new-instance v13, Lcom/google/zxing/common/d;

    .line 209
    const-string v14, "ISO-8859-13"

    .line 211
    filled-new-array {v14}, [Ljava/lang/String;

    .line 214
    move-result-object v14

    .line 215
    const-string v15, "ISO8859_13"

    .line 217
    const/16 v0, 0xf

    .line 219
    move-object/from16 v18, v1

    .line 221
    const/16 v1, 0xc

    .line 223
    invoke-direct {v13, v15, v1, v0, v14}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 226
    sput-object v13, Lcom/google/zxing/common/d;->ISO8859_13:Lcom/google/zxing/common/d;

    .line 228
    new-instance v14, Lcom/google/zxing/common/d;

    .line 230
    const-string v1, "ISO-8859-14"

    .line 232
    filled-new-array {v1}, [Ljava/lang/String;

    .line 235
    move-result-object v1

    .line 236
    const-string v15, "ISO8859_14"

    .line 238
    const/16 v0, 0x10

    .line 240
    move-object/from16 v19, v2

    .line 242
    const/16 v2, 0xd

    .line 244
    invoke-direct {v14, v15, v2, v0, v1}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 247
    sput-object v14, Lcom/google/zxing/common/d;->ISO8859_14:Lcom/google/zxing/common/d;

    .line 249
    new-instance v15, Lcom/google/zxing/common/d;

    .line 251
    const-string v1, "ISO-8859-15"

    .line 253
    filled-new-array {v1}, [Ljava/lang/String;

    .line 256
    move-result-object v1

    .line 257
    const-string v2, "ISO8859_15"

    .line 259
    const/16 v0, 0xe

    .line 261
    move-object/from16 v20, v3

    .line 263
    const/16 v3, 0x11

    .line 265
    invoke-direct {v15, v2, v0, v3, v1}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 268
    sput-object v15, Lcom/google/zxing/common/d;->ISO8859_15:Lcom/google/zxing/common/d;

    .line 270
    new-instance v0, Lcom/google/zxing/common/d;

    .line 272
    const-string v1, "ISO-8859-16"

    .line 274
    filled-new-array {v1}, [Ljava/lang/String;

    .line 277
    move-result-object v1

    .line 278
    const-string v2, "ISO8859_16"

    .line 280
    const/16 v3, 0x12

    .line 282
    move-object/from16 v22, v4

    .line 284
    const/16 v4, 0xf

    .line 286
    invoke-direct {v0, v2, v4, v3, v1}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 289
    sput-object v0, Lcom/google/zxing/common/d;->ISO8859_16:Lcom/google/zxing/common/d;

    .line 291
    new-instance v1, Lcom/google/zxing/common/d;

    .line 293
    const-string v2, "Shift_JIS"

    .line 295
    filled-new-array {v2}, [Ljava/lang/String;

    .line 298
    move-result-object v2

    .line 299
    const-string v4, "SJIS"

    .line 301
    const/16 v3, 0x14

    .line 303
    move-object/from16 v23, v0

    .line 305
    const/16 v0, 0x10

    .line 307
    invoke-direct {v1, v4, v0, v3, v2}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 310
    sput-object v1, Lcom/google/zxing/common/d;->SJIS:Lcom/google/zxing/common/d;

    .line 312
    new-instance v0, Lcom/google/zxing/common/d;

    .line 314
    const-string v2, "windows-1250"

    .line 316
    filled-new-array {v2}, [Ljava/lang/String;

    .line 319
    move-result-object v2

    .line 320
    const-string v4, "Cp1250"

    .line 322
    const/16 v3, 0x15

    .line 324
    move-object/from16 v24, v1

    .line 326
    const/16 v1, 0x11

    .line 328
    invoke-direct {v0, v4, v1, v3, v2}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 331
    sput-object v0, Lcom/google/zxing/common/d;->Cp1250:Lcom/google/zxing/common/d;

    .line 333
    new-instance v1, Lcom/google/zxing/common/d;

    .line 335
    const-string v2, "windows-1251"

    .line 337
    filled-new-array {v2}, [Ljava/lang/String;

    .line 340
    move-result-object v2

    .line 341
    const-string v4, "Cp1251"

    .line 343
    const/16 v3, 0x16

    .line 345
    move-object/from16 v25, v0

    .line 347
    const/16 v0, 0x12

    .line 349
    invoke-direct {v1, v4, v0, v3, v2}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 352
    sput-object v1, Lcom/google/zxing/common/d;->Cp1251:Lcom/google/zxing/common/d;

    .line 354
    new-instance v0, Lcom/google/zxing/common/d;

    .line 356
    const-string v2, "windows-1252"

    .line 358
    filled-new-array {v2}, [Ljava/lang/String;

    .line 361
    move-result-object v2

    .line 362
    const-string v4, "Cp1252"

    .line 364
    const/16 v3, 0x13

    .line 366
    move-object/from16 v26, v1

    .line 368
    const/16 v1, 0x17

    .line 370
    invoke-direct {v0, v4, v3, v1, v2}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 373
    sput-object v0, Lcom/google/zxing/common/d;->Cp1252:Lcom/google/zxing/common/d;

    .line 375
    new-instance v2, Lcom/google/zxing/common/d;

    .line 377
    const-string v3, "windows-1256"

    .line 379
    filled-new-array {v3}, [Ljava/lang/String;

    .line 382
    move-result-object v3

    .line 383
    const-string v4, "Cp1256"

    .line 385
    const/16 v1, 0x18

    .line 387
    move-object/from16 v28, v0

    .line 389
    const/16 v0, 0x14

    .line 391
    invoke-direct {v2, v4, v0, v1, v3}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 394
    sput-object v2, Lcom/google/zxing/common/d;->Cp1256:Lcom/google/zxing/common/d;

    .line 396
    new-instance v0, Lcom/google/zxing/common/d;

    .line 398
    const-string v1, "UTF-16BE"

    .line 400
    const-string v3, "UnicodeBig"

    .line 402
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 405
    move-result-object v1

    .line 406
    const-string v3, "UnicodeBigUnmarked"

    .line 408
    const/16 v4, 0x19

    .line 410
    move-object/from16 v17, v2

    .line 412
    const/16 v2, 0x15

    .line 414
    invoke-direct {v0, v3, v2, v4, v1}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 417
    sput-object v0, Lcom/google/zxing/common/d;->UnicodeBigUnmarked:Lcom/google/zxing/common/d;

    .line 419
    new-instance v1, Lcom/google/zxing/common/d;

    .line 421
    const-string v2, "UTF-8"

    .line 423
    filled-new-array {v2}, [Ljava/lang/String;

    .line 426
    move-result-object v2

    .line 427
    const-string v3, "UTF8"

    .line 429
    const/16 v4, 0x1a

    .line 431
    move-object/from16 v21, v0

    .line 433
    const/16 v0, 0x16

    .line 435
    invoke-direct {v1, v3, v0, v4, v2}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 438
    sput-object v1, Lcom/google/zxing/common/d;->UTF8:Lcom/google/zxing/common/d;

    .line 440
    new-instance v0, Lcom/google/zxing/common/d;

    .line 442
    const/16 v2, 0x1b

    .line 444
    const/16 v3, 0xaa

    .line 446
    filled-new-array {v2, v3}, [I

    .line 449
    move-result-object v2

    .line 450
    const-string v3, "US-ASCII"

    .line 452
    filled-new-array {v3}, [Ljava/lang/String;

    .line 455
    move-result-object v3

    .line 456
    const-string v4, "ASCII"

    .line 458
    move-object/from16 v16, v1

    .line 460
    const/16 v1, 0x17

    .line 462
    invoke-direct {v0, v4, v1, v2, v3}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    .line 465
    sput-object v0, Lcom/google/zxing/common/d;->ASCII:Lcom/google/zxing/common/d;

    .line 467
    new-instance v1, Lcom/google/zxing/common/d;

    .line 469
    const/16 v2, 0x18

    .line 471
    const/16 v3, 0x1c

    .line 473
    const-string v4, "Big5"

    .line 475
    invoke-direct {v1, v4, v2, v3}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II)V

    .line 478
    sput-object v1, Lcom/google/zxing/common/d;->Big5:Lcom/google/zxing/common/d;

    .line 480
    new-instance v2, Lcom/google/zxing/common/d;

    .line 482
    const-string v3, "EUC_CN"

    .line 484
    const-string v4, "GBK"

    .line 486
    move-object/from16 v27, v0

    .line 488
    const-string v0, "GB2312"

    .line 490
    filled-new-array {v0, v3, v4}, [Ljava/lang/String;

    .line 493
    move-result-object v0

    .line 494
    const-string v3, "GB18030"

    .line 496
    const/16 v4, 0x19

    .line 498
    move-object/from16 v29, v1

    .line 500
    const/16 v1, 0x1d

    .line 502
    invoke-direct {v2, v3, v4, v1, v0}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 505
    sput-object v2, Lcom/google/zxing/common/d;->GB18030:Lcom/google/zxing/common/d;

    .line 507
    new-instance v0, Lcom/google/zxing/common/d;

    .line 509
    const-string v1, "EUC-KR"

    .line 511
    filled-new-array {v1}, [Ljava/lang/String;

    .line 514
    move-result-object v1

    .line 515
    const-string v3, "EUC_KR"

    .line 517
    const/16 v4, 0x1a

    .line 519
    move-object/from16 v30, v2

    .line 521
    const/16 v2, 0x1e

    .line 523
    invoke-direct {v0, v3, v4, v2, v1}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    .line 526
    sput-object v0, Lcom/google/zxing/common/d;->EUC_KR:Lcom/google/zxing/common/d;

    .line 528
    move-object/from16 v1, v23

    .line 530
    move-object/from16 v23, v16

    .line 532
    move-object/from16 v16, v1

    .line 534
    move-object/from16 v1, v18

    .line 536
    move-object/from16 v2, v19

    .line 538
    move-object/from16 v3, v20

    .line 540
    move-object/from16 v4, v22

    .line 542
    move-object/from16 v18, v25

    .line 544
    move-object/from16 v19, v26

    .line 546
    move-object/from16 v20, v28

    .line 548
    move-object/from16 v25, v29

    .line 550
    move-object/from16 v26, v30

    .line 552
    move-object/from16 v22, v21

    .line 554
    move-object/from16 v21, v17

    .line 556
    move-object/from16 v17, v24

    .line 558
    move-object/from16 v24, v27

    .line 560
    move-object/from16 v27, v0

    .line 562
    filled-new-array/range {v1 .. v27}, [Lcom/google/zxing/common/d;

    .line 565
    move-result-object v0

    .line 566
    sput-object v0, Lcom/google/zxing/common/d;->$VALUES:[Lcom/google/zxing/common/d;

    .line 568
    new-instance v0, Ljava/util/HashMap;

    .line 570
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 573
    sput-object v0, Lcom/google/zxing/common/d;->VALUE_TO_ECI:Ljava/util/Map;

    .line 575
    new-instance v0, Ljava/util/HashMap;

    .line 577
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 580
    sput-object v0, Lcom/google/zxing/common/d;->NAME_TO_ECI:Ljava/util/Map;

    .line 582
    invoke-static {}, Lcom/google/zxing/common/d;->values()[Lcom/google/zxing/common/d;

    .line 585
    move-result-object v0

    .line 586
    array-length v1, v0

    .line 587
    const/4 v2, 0x0

    .line 588
    :goto_0
    if-ge v2, v1, :cond_2

    .line 590
    aget-object v3, v0, v2

    .line 592
    iget-object v4, v3, Lcom/google/zxing/common/d;->values:[I

    .line 594
    array-length v5, v4

    .line 595
    const/4 v6, 0x0

    .line 596
    :goto_1
    if-ge v6, v5, :cond_0

    .line 598
    aget v7, v4, v6

    .line 600
    sget-object v8, Lcom/google/zxing/common/d;->VALUE_TO_ECI:Ljava/util/Map;

    .line 602
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 605
    move-result-object v7

    .line 606
    invoke-interface {v8, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    add-int/lit8 v6, v6, 0x1

    .line 611
    goto :goto_1

    .line 612
    :cond_0
    sget-object v4, Lcom/google/zxing/common/d;->NAME_TO_ECI:Ljava/util/Map;

    .line 614
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 617
    move-result-object v5

    .line 618
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    iget-object v4, v3, Lcom/google/zxing/common/d;->otherEncodingNames:[Ljava/lang/String;

    .line 623
    array-length v5, v4

    .line 624
    const/4 v6, 0x0

    .line 625
    :goto_2
    if-ge v6, v5, :cond_1

    .line 627
    aget-object v7, v4, v6

    .line 629
    sget-object v8, Lcom/google/zxing/common/d;->NAME_TO_ECI:Ljava/util/Map;

    .line 631
    invoke-interface {v8, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 634
    add-int/lit8 v6, v6, 0x1

    .line 636
    goto :goto_2

    .line 637
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 639
    goto :goto_0

    .line 640
    :cond_2
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .prologue
    .line 1
    filled-new-array {p3}, [I

    move-result-object p3

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/google/zxing/common/d;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    return-void
.end method

.method private varargs constructor <init>(Ljava/lang/String;II[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    filled-new-array {p3}, [I

    move-result-object p1

    iput-object p1, p0, Lcom/google/zxing/common/d;->values:[I

    .line 4
    iput-object p4, p0, Lcom/google/zxing/common/d;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method private varargs constructor <init>(Ljava/lang/String;I[I[Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([I[",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 6
    iput-object p3, p0, Lcom/google/zxing/common/d;->values:[I

    .line 7
    iput-object p4, p0, Lcom/google/zxing/common/d;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/lang/String;)Lcom/google/zxing/common/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/zxing/common/d;->NAME_TO_ECI:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/zxing/common/d;

    .line 9
    return-object p0
.end method

.method public static b(I)Lcom/google/zxing/common/d;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/FormatException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p0, :cond_0

    .line 3
    const/16 v0, 0x384

    .line 5
    if-ge p0, v0, :cond_0

    .line 7
    sget-object v0, Lcom/google/zxing/common/d;->VALUE_TO_ECI:Ljava/util/Map;

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p0

    .line 13
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/google/zxing/common/d;

    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-static {}, Lcom/google/zxing/FormatException;->a()Lcom/google/zxing/FormatException;

    .line 23
    move-result-object p0

    .line 24
    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/zxing/common/d;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/google/zxing/common/d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/zxing/common/d;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/zxing/common/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/zxing/common/d;->$VALUES:[Lcom/google/zxing/common/d;

    .line 3
    invoke-virtual {v0}, [Lcom/google/zxing/common/d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/zxing/common/d;

    .line 9
    return-object v0
.end method


# virtual methods
.method public c()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/zxing/common/d;->values:[I

    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 6
    return v0
.end method
