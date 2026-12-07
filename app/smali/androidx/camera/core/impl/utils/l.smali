.class public Landroidx/camera/core/impl/utils/l;
.super Ljava/lang/Object;
.source "ExifData.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/impl/utils/l$b;,
        Landroidx/camera/core/impl/utils/l$c;
    }
.end annotation


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Z = false

.field static final e:[Ljava/lang/String;

.field static final f:Ljava/lang/String;

.field static final g:Ljava/lang/String;

.field static final h:Ljava/lang/String;

.field static final i:Ljava/lang/String;

.field private static final j:[Landroidx/camera/core/impl/utils/o;

.field private static final k:[Landroidx/camera/core/impl/utils/o;

.field private static final l:[Landroidx/camera/core/impl/utils/o;

.field static final m:[Landroidx/camera/core/impl/utils/o;

.field private static final n:[Landroidx/camera/core/impl/utils/o;

.field static final o:[[Landroidx/camera/core/impl/utils/o;

.field static final p:I = 0x0

.field static final q:I = 0x1

.field static final r:I = 0x2

.field static final s:I = 0x3

.field static final t:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final u:I = 0x3e8


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/camera/core/impl/utils/k;",
            ">;>;"
        }
    .end annotation
.end field

.field private final b:Ljava/nio/ByteOrder;


# direct methods
.method static constructor <clinit>()V
    .locals 58

    .prologue
    const-string v0, "ExifData"

    sput-object v0, Landroidx/camera/core/impl/utils/l;->c:Ljava/lang/String;

    const-string v0, "ExifIFDPointer"

    sput-object v0, Landroidx/camera/core/impl/utils/l;->f:Ljava/lang/String;

    const-string v0, "GPSInfoIFDPointer"

    sput-object v0, Landroidx/camera/core/impl/utils/l;->g:Ljava/lang/String;

    const-string v0, "InteroperabilityIFDPointer"

    sput-object v0, Landroidx/camera/core/impl/utils/l;->h:Ljava/lang/String;

    const-string v0, "SubIFDPointer"

    sput-object v0, Landroidx/camera/core/impl/utils/l;->i:Ljava/lang/String;

    .line 1
    const-string v12, "DOUBLE"

    .line 3
    const-string v13, "IFD"

    .line 5
    const-string v0, ""

    .line 7
    const-string v1, "BYTE"

    .line 9
    const-string v2, "STRING"

    .line 11
    const-string v3, "USHORT"

    .line 13
    const-string v4, "ULONG"

    .line 15
    const-string v5, "URATIONAL"

    .line 17
    const-string v6, "SBYTE"

    .line 19
    const-string v7, "UNDEFINED"

    .line 21
    const-string v8, "SSHORT"

    .line 23
    const-string v9, "SLONG"

    .line 25
    const-string v10, "SRATIONAL"

    .line 27
    const-string v11, "SINGLE"

    .line 29
    filled-new-array/range {v0 .. v13}, [Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Landroidx/camera/core/impl/utils/l;->e:[Ljava/lang/String;

    .line 35
    new-instance v1, Landroidx/camera/core/impl/utils/o;

    .line 37
    const-string v0, "ImageWidth"

    .line 39
    const/16 v2, 0x100

    .line 41
    const/4 v15, 0x3

    .line 42
    const/4 v3, 0x4

    .line 43
    invoke-direct {v1, v0, v2, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 46
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 48
    const-string v0, "ImageLength"

    .line 50
    const/16 v4, 0x101

    .line 52
    invoke-direct {v2, v0, v4, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 55
    new-instance v0, Landroidx/camera/core/impl/utils/o;

    .line 57
    const-string v4, "Make"

    .line 59
    const/16 v5, 0x10f

    .line 61
    const/4 v6, 0x2

    .line 62
    invoke-direct {v0, v4, v5, v6}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 65
    new-instance v4, Landroidx/camera/core/impl/utils/o;

    .line 67
    const-string v5, "Model"

    .line 69
    const/16 v7, 0x110

    .line 71
    invoke-direct {v4, v5, v7, v6}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 74
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 76
    const-string v7, "Orientation"

    .line 78
    const/16 v8, 0x112

    .line 80
    invoke-direct {v5, v7, v8, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 83
    new-instance v7, Landroidx/camera/core/impl/utils/o;

    .line 85
    const-string v8, "XResolution"

    .line 87
    const/16 v9, 0x11a

    .line 89
    const/4 v10, 0x5

    .line 90
    invoke-direct {v7, v8, v9, v10}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 93
    move-object v8, v7

    .line 94
    new-instance v7, Landroidx/camera/core/impl/utils/o;

    .line 96
    const-string v9, "YResolution"

    .line 98
    const/16 v11, 0x11b

    .line 100
    invoke-direct {v7, v9, v11, v10}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 103
    move-object v9, v8

    .line 104
    new-instance v8, Landroidx/camera/core/impl/utils/o;

    .line 106
    const-string v11, "ResolutionUnit"

    .line 108
    const/16 v12, 0x128

    .line 110
    invoke-direct {v8, v11, v12, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 113
    move-object v11, v9

    .line 114
    new-instance v9, Landroidx/camera/core/impl/utils/o;

    .line 116
    const-string v12, "Software"

    .line 118
    const/16 v13, 0x131

    .line 120
    invoke-direct {v9, v12, v13, v6}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 123
    move v12, v10

    .line 124
    new-instance v10, Landroidx/camera/core/impl/utils/o;

    .line 126
    const-string v13, "DateTime"

    .line 128
    const/16 v14, 0x132

    .line 130
    invoke-direct {v10, v13, v14, v6}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 133
    move v13, v6

    .line 134
    move-object v6, v11

    .line 135
    new-instance v11, Landroidx/camera/core/impl/utils/o;

    .line 137
    const-string v14, "YCbCrPositioning"

    .line 139
    const/16 v12, 0x213

    .line 141
    invoke-direct {v11, v14, v12, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 144
    new-instance v12, Landroidx/camera/core/impl/utils/o;

    .line 146
    const-string v14, "SubIFDPointer"

    .line 148
    const/16 v15, 0x14a

    .line 150
    invoke-direct {v12, v14, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 153
    move/from16 v16, v13

    .line 155
    new-instance v13, Landroidx/camera/core/impl/utils/o;

    .line 157
    const-string v15, "ExifIFDPointer"

    .line 159
    move-object/from16 v17, v0

    .line 161
    const v0, 0x8769

    .line 164
    invoke-direct {v13, v15, v0, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 167
    move-object/from16 v18, v14

    .line 169
    new-instance v14, Landroidx/camera/core/impl/utils/o;

    .line 171
    const-string v0, "GPSInfoIFDPointer"

    .line 173
    move-object/from16 v19, v15

    .line 175
    const v15, 0x8825

    .line 178
    invoke-direct {v14, v0, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 181
    move-object/from16 v3, v17

    .line 183
    move-object/from16 v20, v18

    .line 185
    const/4 v15, 0x5

    .line 186
    filled-new-array/range {v1 .. v14}, [Landroidx/camera/core/impl/utils/o;

    .line 189
    move-result-object v1

    .line 190
    sput-object v1, Landroidx/camera/core/impl/utils/l;->j:[Landroidx/camera/core/impl/utils/o;

    .line 192
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 194
    const v3, 0x829a

    .line 197
    const-string v4, "ExposureTime"

    .line 199
    invoke-direct {v2, v4, v3, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 202
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 204
    const v5, 0x829d

    .line 207
    const-string v6, "FNumber"

    .line 209
    invoke-direct {v3, v6, v5, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 212
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 214
    const-string v7, "ExposureProgram"

    .line 216
    const v8, 0x8822

    .line 219
    const/4 v9, 0x3

    .line 220
    invoke-direct {v5, v7, v8, v9}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 223
    new-instance v7, Landroidx/camera/core/impl/utils/o;

    .line 225
    const-string v8, "PhotographicSensitivity"

    .line 227
    const v10, 0x8827

    .line 230
    invoke-direct {v7, v8, v10, v9}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 233
    new-instance v8, Landroidx/camera/core/impl/utils/o;

    .line 235
    const-string v10, "SensitivityType"

    .line 237
    const v11, 0x8830

    .line 240
    invoke-direct {v8, v10, v11, v9}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 243
    new-instance v9, Landroidx/camera/core/impl/utils/o;

    .line 245
    const-string v10, "ExifVersion"

    .line 247
    const v11, 0x9000

    .line 250
    const/4 v13, 0x2

    .line 251
    invoke-direct {v9, v10, v11, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 254
    new-instance v10, Landroidx/camera/core/impl/utils/o;

    .line 256
    const-string v11, "DateTimeOriginal"

    .line 258
    const v12, 0x9003

    .line 261
    invoke-direct {v10, v11, v12, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 264
    new-instance v11, Landroidx/camera/core/impl/utils/o;

    .line 266
    const-string v12, "DateTimeDigitized"

    .line 268
    const v14, 0x9004

    .line 271
    invoke-direct {v11, v12, v14, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 274
    new-instance v12, Landroidx/camera/core/impl/utils/o;

    .line 276
    const-string v13, "ComponentsConfiguration"

    .line 278
    const v14, 0x9101

    .line 281
    const/4 v15, 0x7

    .line 282
    invoke-direct {v12, v13, v14, v15}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 285
    new-instance v13, Landroidx/camera/core/impl/utils/o;

    .line 287
    const-string v14, "ShutterSpeedValue"

    .line 289
    const v15, 0x9201

    .line 292
    move-object/from16 v21, v2

    .line 294
    const/16 v2, 0xa

    .line 296
    invoke-direct {v13, v14, v15, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 299
    new-instance v14, Landroidx/camera/core/impl/utils/o;

    .line 301
    const-string v15, "ApertureValue"

    .line 303
    const v2, 0x9202

    .line 306
    move-object/from16 v22, v3

    .line 308
    const/4 v3, 0x5

    .line 309
    invoke-direct {v14, v15, v2, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 312
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 314
    const-string v3, "BrightnessValue"

    .line 316
    const v15, 0x9203

    .line 319
    move-object/from16 v23, v5

    .line 321
    const/16 v5, 0xa

    .line 323
    invoke-direct {v2, v3, v15, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 326
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 328
    const-string v15, "ExposureBiasValue"

    .line 330
    move-object/from16 v32, v2

    .line 332
    const v2, 0x9204

    .line 335
    invoke-direct {v3, v15, v2, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 338
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 340
    const-string v5, "MaxApertureValue"

    .line 342
    const v15, 0x9205

    .line 345
    move-object/from16 v33, v3

    .line 347
    const/4 v3, 0x5

    .line 348
    invoke-direct {v2, v5, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 351
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 353
    const-string v5, "MeteringMode"

    .line 355
    const v15, 0x9207

    .line 358
    move-object/from16 v34, v2

    .line 360
    const/4 v2, 0x3

    .line 361
    invoke-direct {v3, v5, v15, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 364
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 366
    const-string v15, "LightSource"

    .line 368
    move-object/from16 v35, v3

    .line 370
    const v3, 0x9208

    .line 373
    invoke-direct {v5, v15, v3, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 376
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 378
    const-string v15, "Flash"

    .line 380
    move-object/from16 v36, v5

    .line 382
    const v5, 0x9209

    .line 385
    invoke-direct {v3, v15, v5, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 388
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 390
    const-string v5, "FocalLength"

    .line 392
    const v15, 0x920a

    .line 395
    move-object/from16 v37, v3

    .line 397
    const/4 v3, 0x5

    .line 398
    invoke-direct {v2, v5, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 401
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 403
    const-string v5, "SubSecTime"

    .line 405
    const v15, 0x9290

    .line 408
    move-object/from16 v38, v2

    .line 410
    const/4 v2, 0x2

    .line 411
    invoke-direct {v3, v5, v15, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 414
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 416
    const-string v15, "SubSecTimeOriginal"

    .line 418
    move-object/from16 v39, v3

    .line 420
    const v3, 0x9291

    .line 423
    invoke-direct {v5, v15, v3, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 426
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 428
    const-string v15, "SubSecTimeDigitized"

    .line 430
    move-object/from16 v40, v5

    .line 432
    const v5, 0x9292

    .line 435
    invoke-direct {v3, v15, v5, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 438
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 440
    const-string v5, "FlashpixVersion"

    .line 442
    const v15, 0xa000

    .line 445
    move-object/from16 v41, v3

    .line 447
    const/4 v3, 0x7

    .line 448
    invoke-direct {v2, v5, v15, v3}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 451
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 453
    const-string v5, "ColorSpace"

    .line 455
    const v15, 0xa001

    .line 458
    move-object/from16 v42, v2

    .line 460
    const/4 v2, 0x3

    .line 461
    invoke-direct {v3, v5, v15, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 464
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 466
    const-string v15, "PixelXDimension"

    .line 468
    move-object/from16 v43, v3

    .line 470
    const v3, 0xa002

    .line 473
    move-object/from16 v24, v7

    .line 475
    const/4 v7, 0x4

    .line 476
    invoke-direct {v5, v15, v3, v2, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 479
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 481
    const-string v15, "PixelYDimension"

    .line 483
    move-object/from16 v44, v5

    .line 485
    const v5, 0xa003

    .line 488
    invoke-direct {v3, v15, v5, v2, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 491
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 493
    const-string v15, "InteroperabilityIFDPointer"

    .line 495
    const v2, 0xa005

    .line 498
    invoke-direct {v5, v15, v2, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 501
    new-instance v7, Landroidx/camera/core/impl/utils/o;

    .line 503
    const-string v2, "FocalPlaneResolutionUnit"

    .line 505
    move-object/from16 v45, v3

    .line 507
    const v3, 0xa210

    .line 510
    move-object/from16 v46, v5

    .line 512
    const/4 v5, 0x3

    .line 513
    invoke-direct {v7, v2, v3, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 516
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 518
    const-string v3, "SensingMethod"

    .line 520
    move-object/from16 v47, v7

    .line 522
    const v7, 0xa217

    .line 525
    invoke-direct {v2, v3, v7, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 528
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 530
    const-string v5, "FileSource"

    .line 532
    const v7, 0xa300

    .line 535
    move-object/from16 v48, v2

    .line 537
    const/4 v2, 0x7

    .line 538
    invoke-direct {v3, v5, v7, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 541
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 543
    const-string v7, "SceneType"

    .line 545
    move-object/from16 v49, v3

    .line 547
    const v3, 0xa301

    .line 550
    invoke-direct {v5, v7, v3, v2}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 553
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 555
    const-string v3, "CustomRendered"

    .line 557
    const v7, 0xa401

    .line 560
    move-object/from16 v50, v5

    .line 562
    const/4 v5, 0x3

    .line 563
    invoke-direct {v2, v3, v7, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 566
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 568
    const-string v7, "ExposureMode"

    .line 570
    move-object/from16 v51, v2

    .line 572
    const v2, 0xa402

    .line 575
    invoke-direct {v3, v7, v2, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 578
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 580
    const-string v7, "WhiteBalance"

    .line 582
    move-object/from16 v52, v3

    .line 584
    const v3, 0xa403

    .line 587
    invoke-direct {v2, v7, v3, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 590
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 592
    const-string v7, "SceneCaptureType"

    .line 594
    move-object/from16 v53, v2

    .line 596
    const v2, 0xa406

    .line 599
    invoke-direct {v3, v7, v2, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 602
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 604
    const-string v7, "Contrast"

    .line 606
    move-object/from16 v54, v3

    .line 608
    const v3, 0xa408

    .line 611
    invoke-direct {v2, v7, v3, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 614
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 616
    const-string v7, "Saturation"

    .line 618
    move-object/from16 v55, v2

    .line 620
    const v2, 0xa409

    .line 623
    invoke-direct {v3, v7, v2, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 626
    new-instance v2, Landroidx/camera/core/impl/utils/o;

    .line 628
    const-string v7, "Sharpness"

    .line 630
    move-object/from16 v56, v3

    .line 632
    const v3, 0xa40a

    .line 635
    invoke-direct {v2, v7, v3, v5}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 638
    move-object/from16 v57, v2

    .line 640
    move-object/from16 v25, v8

    .line 642
    move-object/from16 v26, v9

    .line 644
    move-object/from16 v27, v10

    .line 646
    move-object/from16 v28, v11

    .line 648
    move-object/from16 v29, v12

    .line 650
    move-object/from16 v30, v13

    .line 652
    move-object/from16 v31, v14

    .line 654
    filled-new-array/range {v21 .. v57}, [Landroidx/camera/core/impl/utils/o;

    .line 657
    move-result-object v2

    .line 658
    sput-object v2, Landroidx/camera/core/impl/utils/l;->k:[Landroidx/camera/core/impl/utils/o;

    .line 660
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 662
    const-string v5, "GPSVersionID"

    .line 664
    const/4 v7, 0x0

    .line 665
    const/4 v8, 0x1

    .line 666
    invoke-direct {v3, v5, v7, v8}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 669
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 671
    const-string v7, "GPSLatitudeRef"

    .line 673
    const/4 v13, 0x2

    .line 674
    invoke-direct {v5, v7, v8, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 677
    new-instance v7, Landroidx/camera/core/impl/utils/o;

    .line 679
    const-string v9, "GPSLatitude"

    .line 681
    const/16 v10, 0xa

    .line 683
    const/4 v12, 0x5

    .line 684
    invoke-direct {v7, v9, v13, v12, v10}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 687
    new-instance v9, Landroidx/camera/core/impl/utils/o;

    .line 689
    const-string v11, "GPSLongitudeRef"

    .line 691
    const/4 v14, 0x3

    .line 692
    invoke-direct {v9, v11, v14, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 695
    new-instance v11, Landroidx/camera/core/impl/utils/o;

    .line 697
    const-string v13, "GPSLongitude"

    .line 699
    const/4 v14, 0x4

    .line 700
    invoke-direct {v11, v13, v14, v12, v10}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;III)V

    .line 703
    new-instance v10, Landroidx/camera/core/impl/utils/o;

    .line 705
    const-string v13, "GPSAltitudeRef"

    .line 707
    invoke-direct {v10, v13, v12, v8}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 710
    new-instance v13, Landroidx/camera/core/impl/utils/o;

    .line 712
    const-string v14, "GPSAltitude"

    .line 714
    const/4 v8, 0x6

    .line 715
    invoke-direct {v13, v14, v8, v12}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 718
    new-instance v8, Landroidx/camera/core/impl/utils/o;

    .line 720
    const-string v14, "GPSTimeStamp"

    .line 722
    move-object/from16 v21, v3

    .line 724
    const/4 v3, 0x7

    .line 725
    invoke-direct {v8, v14, v3, v12}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 728
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 730
    const-string v12, "GPSSpeedRef"

    .line 732
    move-object/from16 v22, v5

    .line 734
    const/16 v5, 0xc

    .line 736
    move-object/from16 v23, v7

    .line 738
    const/4 v7, 0x2

    .line 739
    invoke-direct {v3, v12, v5, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 742
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 744
    const-string v12, "GPSTrackRef"

    .line 746
    move-object/from16 v29, v3

    .line 748
    const/16 v3, 0xe

    .line 750
    invoke-direct {v5, v12, v3, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 753
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 755
    const-string v12, "GPSImgDirectionRef"

    .line 757
    move-object/from16 v30, v5

    .line 759
    const/16 v5, 0x10

    .line 761
    invoke-direct {v3, v12, v5, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 764
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 766
    const-string v12, "GPSDestBearingRef"

    .line 768
    move-object/from16 v31, v3

    .line 770
    const/16 v3, 0x17

    .line 772
    invoke-direct {v5, v12, v3, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 775
    new-instance v3, Landroidx/camera/core/impl/utils/o;

    .line 777
    const-string v12, "GPSDestDistanceRef"

    .line 779
    move-object/from16 v32, v5

    .line 781
    const/16 v5, 0x19

    .line 783
    invoke-direct {v3, v12, v5, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 786
    move-object/from16 v33, v3

    .line 788
    move-object/from16 v28, v8

    .line 790
    move-object/from16 v24, v9

    .line 792
    move-object/from16 v26, v10

    .line 794
    move-object/from16 v25, v11

    .line 796
    move-object/from16 v27, v13

    .line 798
    filled-new-array/range {v21 .. v33}, [Landroidx/camera/core/impl/utils/o;

    .line 801
    move-result-object v3

    .line 802
    sput-object v3, Landroidx/camera/core/impl/utils/l;->l:[Landroidx/camera/core/impl/utils/o;

    .line 804
    new-instance v5, Landroidx/camera/core/impl/utils/o;

    .line 806
    move-object/from16 v8, v20

    .line 808
    const/4 v7, 0x4

    .line 809
    const/16 v9, 0x14a

    .line 811
    invoke-direct {v5, v8, v9, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 814
    new-instance v8, Landroidx/camera/core/impl/utils/o;

    .line 816
    move-object/from16 v9, v19

    .line 818
    const v10, 0x8769

    .line 821
    invoke-direct {v8, v9, v10, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 824
    new-instance v9, Landroidx/camera/core/impl/utils/o;

    .line 826
    const v10, 0x8825

    .line 829
    invoke-direct {v9, v0, v10, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 832
    new-instance v0, Landroidx/camera/core/impl/utils/o;

    .line 834
    const v10, 0xa005

    .line 837
    invoke-direct {v0, v15, v10, v7}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 840
    filled-new-array {v5, v8, v9, v0}, [Landroidx/camera/core/impl/utils/o;

    .line 843
    move-result-object v0

    .line 844
    sput-object v0, Landroidx/camera/core/impl/utils/l;->m:[Landroidx/camera/core/impl/utils/o;

    .line 846
    new-instance v0, Landroidx/camera/core/impl/utils/o;

    .line 848
    const-string v5, "InteroperabilityIndex"

    .line 850
    const/4 v7, 0x1

    .line 851
    const/4 v13, 0x2

    .line 852
    invoke-direct {v0, v5, v7, v13}, Landroidx/camera/core/impl/utils/o;-><init>(Ljava/lang/String;II)V

    .line 855
    filled-new-array {v0}, [Landroidx/camera/core/impl/utils/o;

    .line 858
    move-result-object v0

    .line 859
    sput-object v0, Landroidx/camera/core/impl/utils/l;->n:[Landroidx/camera/core/impl/utils/o;

    .line 861
    filled-new-array {v1, v2, v3, v0}, [[Landroidx/camera/core/impl/utils/o;

    .line 864
    move-result-object v0

    .line 865
    sput-object v0, Landroidx/camera/core/impl/utils/l;->o:[[Landroidx/camera/core/impl/utils/o;

    .line 867
    new-instance v0, Ljava/util/HashSet;

    .line 869
    filled-new-array {v6, v4, v14}, [Ljava/lang/String;

    .line 872
    move-result-object v1

    .line 873
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 876
    move-result-object v1

    .line 877
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 880
    sput-object v0, Landroidx/camera/core/impl/utils/l;->t:Ljava/util/HashSet;

    .line 882
    return-void
.end method

.method constructor <init>(Ljava/nio/ByteOrder;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/nio/ByteOrder;",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/camera/core/impl/utils/k;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 7
    move-result v0

    .line 8
    sget-object v1, Landroidx/camera/core/impl/utils/l;->o:[[Landroidx/camera/core/impl/utils/o;

    .line 10
    array-length v1, v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    const-string v1, "Malformed attributes list. Number of IFDs mismatch."

    .line 18
    invoke-static {v0, v1}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 21
    iput-object p1, p0, Landroidx/camera/core/impl/utils/l;->b:Ljava/nio/ByteOrder;

    .line 23
    iput-object p2, p0, Landroidx/camera/core/impl/utils/l;->a:Ljava/util/List;

    .line 25
    return-void
.end method

.method public static a()Landroidx/camera/core/impl/utils/l$b;
    .locals 4
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/impl/utils/l$b;

    .line 3
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 5
    invoke-direct {v0, v1}, Landroidx/camera/core/impl/utils/l$b;-><init>(Ljava/nio/ByteOrder;)V

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    const-string v3, "Orientation"

    .line 15
    invoke-virtual {v0, v3, v2}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 18
    const-string v2, "XResolution"

    .line 20
    const-string v3, "72/1"

    .line 22
    invoke-virtual {v0, v2, v3}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 25
    const-string v2, "YResolution"

    .line 27
    invoke-virtual {v0, v2, v3}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 30
    const/4 v2, 0x2

    .line 31
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 34
    move-result-object v2

    .line 35
    const-string v3, "ResolutionUnit"

    .line 37
    invoke-virtual {v0, v3, v2}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 40
    const-string v2, "YCbCrPositioning"

    .line 42
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v2, v1}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 49
    const-string v1, "Make"

    .line 51
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 53
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 56
    const-string v1, "Model"

    .line 58
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 60
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/utils/l$b;->d(Ljava/lang/String;Ljava/lang/String;)Landroidx/camera/core/impl/utils/l$b;

    .line 63
    return-object v0
.end method

.method public static b(Landroidx/camera/core/c2;I)Landroidx/camera/core/impl/utils/l;
    .locals 2
    .param p0    # Landroidx/camera/core/c2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/utils/l;->a()Landroidx/camera/core/impl/utils/l$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Landroidx/camera/core/c2;->l2()Landroidx/camera/core/y1;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-interface {p0}, Landroidx/camera/core/c2;->l2()Landroidx/camera/core/y1;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1, v0}, Landroidx/camera/core/y1;->b(Landroidx/camera/core/impl/utils/l$b;)V

    .line 18
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/utils/l$b;->n(I)Landroidx/camera/core/impl/utils/l$b;

    .line 21
    invoke-interface {p0}, Landroidx/camera/core/c2;->getWidth()I

    .line 24
    move-result p1

    .line 25
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/utils/l$b;->k(I)Landroidx/camera/core/impl/utils/l$b;

    .line 28
    invoke-interface {p0}, Landroidx/camera/core/c2;->getHeight()I

    .line 31
    move-result p0

    .line 32
    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/utils/l$b;->j(I)Landroidx/camera/core/impl/utils/l$b;

    .line 35
    invoke-virtual {v0}, Landroidx/camera/core/impl/utils/l$b;->a()Landroidx/camera/core/impl/utils/l;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method private f(Ljava/lang/String;)Landroidx/camera/core/impl/utils/k;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const-string v0, "ISOSpeedRatings"

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string p1, "PhotographicSensitivity"

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    sget-object v1, Landroidx/camera/core/impl/utils/l;->o:[[Landroidx/camera/core/impl/utils/o;

    .line 14
    array-length v1, v1

    .line 15
    if-ge v0, v1, :cond_2

    .line 17
    iget-object v1, p0, Landroidx/camera/core/impl/utils/l;->a:Ljava/util/List;

    .line 19
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/util/Map;

    .line 25
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroidx/camera/core/impl/utils/k;

    .line 31
    if-eqz v1, :cond_1

    .line 33
    return-object v1

    .line 34
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method


# virtual methods
.method public c(Ljava/lang/String;)Ljava/lang/String;
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/core/impl/utils/l;->f(Ljava/lang/String;)Landroidx/camera/core/impl/utils/k;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 8
    sget-object v2, Landroidx/camera/core/impl/utils/l;->t:Ljava/util/HashSet;

    .line 10
    invoke-virtual {v2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 16
    iget-object p1, p0, Landroidx/camera/core/impl/utils/l;->b:Ljava/nio/ByteOrder;

    .line 18
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/utils/k;->q(Ljava/nio/ByteOrder;)Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    const-string v2, "GPSTimeStamp"

    .line 25
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_4

    .line 31
    iget p1, v0, Landroidx/camera/core/impl/utils/k;->a:I

    .line 33
    const/4 v2, 0x5

    .line 34
    const-string v3, "ExifData"

    .line 36
    if-eq p1, v2, :cond_1

    .line 38
    const/16 v2, 0xa

    .line 40
    if-eq p1, v2, :cond_1

    .line 42
    new-instance p1, Ljava/lang/StringBuilder;

    .line 44
    const-string v2, "GPS Timestamp format is not rational. format="

    .line 46
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    iget v0, v0, Landroidx/camera/core/impl/utils/k;->a:I

    .line 51
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object p1

    .line 58
    invoke-static {v3, p1}, Landroidx/camera/core/j2;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    return-object v1

    .line 62
    :cond_1
    iget-object p1, p0, Landroidx/camera/core/impl/utils/l;->b:Ljava/nio/ByteOrder;

    .line 64
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/utils/k;->r(Ljava/nio/ByteOrder;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    check-cast p1, [Landroidx/camera/core/impl/utils/p;

    .line 70
    if-eqz p1, :cond_3

    .line 72
    array-length v0, p1

    .line 73
    const/4 v2, 0x3

    .line 74
    if-eq v0, v2, :cond_2

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 79
    const/4 v1, 0x0

    .line 80
    aget-object v2, p1, v1

    .line 82
    invoke-virtual {v2}, Landroidx/camera/core/impl/utils/p;->b()J

    .line 85
    move-result-wide v2

    .line 86
    long-to-float v2, v2

    .line 87
    aget-object v1, p1, v1

    .line 89
    invoke-virtual {v1}, Landroidx/camera/core/impl/utils/p;->a()J

    .line 92
    move-result-wide v3

    .line 93
    long-to-float v1, v3

    .line 94
    div-float/2addr v2, v1

    .line 95
    float-to-int v1, v2

    .line 96
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    move-result-object v1

    .line 100
    const/4 v2, 0x1

    .line 101
    aget-object v3, p1, v2

    .line 103
    invoke-virtual {v3}, Landroidx/camera/core/impl/utils/p;->b()J

    .line 106
    move-result-wide v3

    .line 107
    long-to-float v3, v3

    .line 108
    aget-object v2, p1, v2

    .line 110
    invoke-virtual {v2}, Landroidx/camera/core/impl/utils/p;->a()J

    .line 113
    move-result-wide v4

    .line 114
    long-to-float v2, v4

    .line 115
    div-float/2addr v3, v2

    .line 116
    float-to-int v2, v3

    .line 117
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object v2

    .line 121
    const/4 v3, 0x2

    .line 122
    aget-object v4, p1, v3

    .line 124
    invoke-virtual {v4}, Landroidx/camera/core/impl/utils/p;->b()J

    .line 127
    move-result-wide v4

    .line 128
    long-to-float v4, v4

    .line 129
    aget-object p1, p1, v3

    .line 131
    invoke-virtual {p1}, Landroidx/camera/core/impl/utils/p;->a()J

    .line 134
    move-result-wide v5

    .line 135
    long-to-float p1, v5

    .line 136
    div-float/2addr v4, p1

    .line 137
    float-to-int p1, v4

    .line 138
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    move-result-object p1

    .line 142
    filled-new-array {v1, v2, p1}, [Ljava/lang/Object;

    .line 145
    move-result-object p1

    .line 146
    const-string v1, "%02d:%02d:%02d"

    .line 148
    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    move-result-object p1

    .line 152
    return-object p1

    .line 153
    :cond_3
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 155
    const-string v2, "Invalid GPS Timestamp array. array="

    .line 157
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 160
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    move-result-object p1

    .line 171
    invoke-static {v3, p1}, Landroidx/camera/core/j2;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    return-object v1

    .line 175
    :cond_4
    :try_start_0
    iget-object p1, p0, Landroidx/camera/core/impl/utils/l;->b:Ljava/nio/ByteOrder;

    .line 177
    invoke-virtual {v0, p1}, Landroidx/camera/core/impl/utils/k;->o(Ljava/nio/ByteOrder;)D

    .line 180
    move-result-wide v2

    .line 181
    invoke-static {v2, v3}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    .line 184
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    return-object p1

    .line 186
    :catch_0
    :cond_5
    return-object v1
.end method

.method d(I)Ljava/util/Map;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/camera/core/impl/utils/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/impl/utils/l;->o:[[Landroidx/camera/core/impl/utils/o;

    .line 3
    array-length v0, v0

    .line 4
    const-string v1, "Invalid IFD index: "

    .line 6
    const-string v2, ". Index should be between [0, EXIF_TAGS.length] "

    .line 8
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p1, v2, v0, v1}, Landroidx/core/util/t;->g(IIILjava/lang/String;)I

    .line 16
    iget-object v0, p0, Landroidx/camera/core/impl/utils/l;->a:Ljava/util/List;

    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/util/Map;

    .line 24
    return-object p1
.end method

.method public e()Ljava/nio/ByteOrder;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/l;->b:Ljava/nio/ByteOrder;

    .line 3
    return-object v0
.end method
