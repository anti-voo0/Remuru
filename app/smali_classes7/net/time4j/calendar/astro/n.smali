.class public final enum Lnet/time4j/calendar/astro/n;
.super Ljava/lang/Enum;
.source "Zodiac.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/astro/n$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/astro/n;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/astro/n;

.field public static final enum AQUARIUS:Lnet/time4j/calendar/astro/n;

.field public static final enum ARIES:Lnet/time4j/calendar/astro/n;

.field public static final enum CANCER:Lnet/time4j/calendar/astro/n;

.field public static final enum CAPRICORNUS:Lnet/time4j/calendar/astro/n;

.field public static final enum GEMINI:Lnet/time4j/calendar/astro/n;

.field private static final LANG_TO_NAMES:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum LEO:Lnet/time4j/calendar/astro/n;

.field public static final enum LIBRA:Lnet/time4j/calendar/astro/n;

.field private static final MEAN_SYNODIC_MONTH:D = 29.530588861

.field private static final MEAN_TROPICAL_YEAR:D = 365.242189

.field public static final enum OPHIUCHUS:Lnet/time4j/calendar/astro/n;

.field public static final enum PISCES:Lnet/time4j/calendar/astro/n;

.field public static final enum SAGITTARIUS:Lnet/time4j/calendar/astro/n;

.field public static final enum SCORPIUS:Lnet/time4j/calendar/astro/n;

.field public static final enum TAURUS:Lnet/time4j/calendar/astro/n;

.field public static final enum VIRGO:Lnet/time4j/calendar/astro/n;


# instance fields
.field private final transient entry:Lnet/time4j/calendar/astro/c;

.field private final transient symbol:C


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/astro/n;

    .line 3
    const-wide v4, 0x403ac4189374bc6aL    # 26.766

    .line 8
    const-wide v6, 0x4026189374bc6a7fL    # 11.048

    .line 13
    const-string v1, "ARIES"

    .line 15
    const/4 v2, 0x0

    .line 16
    const/16 v3, 0x2648

    .line 18
    invoke-direct/range {v0 .. v7}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 21
    sput-object v0, Lnet/time4j/calendar/astro/n;->ARIES:Lnet/time4j/calendar/astro/n;

    .line 23
    new-instance v1, Lnet/time4j/calendar/astro/n;

    .line 25
    const-wide v5, 0x40498e76c8b43958L    # 51.113

    .line 30
    const-wide v7, 0x4032a5e353f7ced9L    # 18.648

    .line 35
    const-string v2, "TAURUS"

    .line 37
    const/4 v3, 0x1

    .line 38
    const/16 v4, 0x2649

    .line 40
    invoke-direct/range {v1 .. v8}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 43
    sput-object v1, Lnet/time4j/calendar/astro/n;->TAURUS:Lnet/time4j/calendar/astro/n;

    .line 45
    new-instance v2, Lnet/time4j/calendar/astro/n;

    .line 47
    const-wide v6, 0x40568df3b645a1cbL    # 90.218

    .line 52
    const-wide v8, 0x403770624dd2f1aaL    # 23.439

    .line 57
    const-string v3, "GEMINI"

    .line 59
    const/4 v4, 0x2

    .line 60
    const/16 v5, 0x264a

    .line 62
    invoke-direct/range {v2 .. v9}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 65
    sput-object v2, Lnet/time4j/calendar/astro/n;->GEMINI:Lnet/time4j/calendar/astro/n;

    .line 67
    new-instance v3, Lnet/time4j/calendar/astro/n;

    .line 69
    const-wide v7, 0x405e0cac083126e9L    # 120.198

    .line 74
    const-wide v9, 0x40348ac083126e98L    # 20.542

    .line 79
    const-string v4, "CANCER"

    .line 81
    const/4 v5, 0x3

    .line 82
    const/16 v6, 0x264b

    .line 84
    invoke-direct/range {v3 .. v10}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 87
    sput-object v3, Lnet/time4j/calendar/astro/n;->CANCER:Lnet/time4j/calendar/astro/n;

    .line 89
    new-instance v4, Lnet/time4j/calendar/astro/n;

    .line 91
    const-wide v8, 0x406194624dd2f1aaL    # 140.637

    .line 96
    const-wide v10, 0x402ec00000000000L    # 15.375

    .line 101
    const-string v5, "LEO"

    .line 103
    const/4 v6, 0x4

    .line 104
    const/16 v7, 0x264c

    .line 106
    invoke-direct/range {v4 .. v11}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 109
    sput-object v4, Lnet/time4j/calendar/astro/n;->LEO:Lnet/time4j/calendar/astro/n;

    .line 111
    new-instance v5, Lnet/time4j/calendar/astro/n;

    .line 113
    const-wide v9, 0x4065cccccccccccdL    # 174.4

    .line 118
    const-wide v11, 0x4003624dd2f1a9fcL    # 2.423

    .line 123
    const-string v6, "VIRGO"

    .line 125
    const/4 v7, 0x5

    .line 126
    const/16 v8, 0x264d

    .line 128
    invoke-direct/range {v5 .. v12}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 131
    sput-object v5, Lnet/time4j/calendar/astro/n;->VIRGO:Lnet/time4j/calendar/astro/n;

    .line 133
    new-instance v6, Lnet/time4j/calendar/astro/n;

    .line 135
    const-wide v10, 0x406af449ba5e353fL    # 215.634

    .line 140
    const-wide v12, -0x3fd3a5e353f7ced9L    # -14.176

    .line 145
    const-string v7, "LIBRA"

    .line 147
    const/4 v8, 0x6

    .line 148
    const/16 v9, 0x264e

    .line 150
    invoke-direct/range {v6 .. v13}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 153
    sput-object v6, Lnet/time4j/calendar/astro/n;->LIBRA:Lnet/time4j/calendar/astro/n;

    .line 155
    new-instance v7, Lnet/time4j/calendar/astro/n;

    .line 157
    const-wide v11, 0x406ddb8d4fdf3b64L    # 238.861

    .line 162
    const-wide v13, -0x3fcba4189374bc6aL    # -20.359

    .line 167
    const-string v8, "SCORPIUS"

    .line 169
    const/4 v9, 0x7

    .line 170
    const/16 v10, 0x264f

    .line 172
    invoke-direct/range {v7 .. v14}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 175
    sput-object v7, Lnet/time4j/calendar/astro/n;->SCORPIUS:Lnet/time4j/calendar/astro/n;

    .line 177
    new-instance v8, Lnet/time4j/calendar/astro/n;

    .line 179
    const-wide v12, 0x406ebd47ae147ae1L    # 245.915

    .line 184
    const-wide v14, -0x3fca67ef9db22d0eL    # -21.594

    .line 189
    const-string v9, "OPHIUCHUS"

    .line 191
    const/16 v10, 0x8

    .line 193
    const/16 v11, 0x26ce

    .line 195
    invoke-direct/range {v8 .. v15}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 198
    sput-object v8, Lnet/time4j/calendar/astro/n;->OPHIUCHUS:Lnet/time4j/calendar/astro/n;

    .line 200
    new-instance v9, Lnet/time4j/calendar/astro/n;

    .line 202
    const-wide v13, 0x40709f7ced916873L    # 265.968

    .line 207
    const-wide v15, -0x3fc89cac083126e9L    # -23.388

    .line 212
    const-string v10, "SAGITTARIUS"

    .line 214
    const/16 v11, 0x9

    .line 216
    const/16 v12, 0x2650

    .line 218
    invoke-direct/range {v9 .. v16}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 221
    sput-object v9, Lnet/time4j/calendar/astro/n;->SAGITTARIUS:Lnet/time4j/calendar/astro/n;

    .line 223
    new-instance v10, Lnet/time4j/calendar/astro/n;

    .line 225
    const-wide v14, 0x4072dde76c8b4396L    # 301.869

    .line 230
    const-wide v16, -0x3fcbc9374bc6a7f0L    # -20.214

    .line 235
    const-string v11, "CAPRICORNUS"

    .line 237
    const/16 v12, 0xa

    .line 239
    const/16 v13, 0x2651

    .line 241
    invoke-direct/range {v10 .. v17}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 244
    sput-object v10, Lnet/time4j/calendar/astro/n;->CAPRICORNUS:Lnet/time4j/calendar/astro/n;

    .line 246
    new-instance v11, Lnet/time4j/calendar/astro/n;

    .line 248
    const-wide v15, 0x40749ca3d70a3d71L    # 329.79

    .line 253
    const-wide v17, -0x3fd76353f7ced917L    # -12.306

    .line 258
    const-string v12, "AQUARIUS"

    .line 260
    const/16 v13, 0xb

    .line 262
    const/16 v14, 0x2652

    .line 264
    invoke-direct/range {v11 .. v18}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 267
    sput-object v11, Lnet/time4j/calendar/astro/n;->AQUARIUS:Lnet/time4j/calendar/astro/n;

    .line 269
    new-instance v12, Lnet/time4j/calendar/astro/n;

    .line 271
    const-wide v16, 0x4076048b43958106L    # 352.284

    .line 276
    const-wide v18, -0x3ff55a1cac083127L    # -3.331

    .line 281
    const-string v13, "PISCES"

    .line 283
    const/16 v14, 0xc

    .line 285
    const/16 v15, 0x2653

    .line 287
    invoke-direct/range {v12 .. v19}, Lnet/time4j/calendar/astro/n;-><init>(Ljava/lang/String;ICDD)V

    .line 290
    sput-object v12, Lnet/time4j/calendar/astro/n;->PISCES:Lnet/time4j/calendar/astro/n;

    .line 292
    filled-new-array/range {v0 .. v12}, [Lnet/time4j/calendar/astro/n;

    .line 295
    move-result-object v0

    .line 296
    sput-object v0, Lnet/time4j/calendar/astro/n;->$VALUES:[Lnet/time4j/calendar/astro/n;

    .line 298
    new-instance v0, Ljava/util/HashMap;

    .line 300
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 303
    const-string v12, "Aquarius"

    .line 305
    const-string v13, "Pisces"

    .line 307
    const-string v1, "Aries"

    .line 309
    const-string v2, "Taurus"

    .line 311
    const-string v3, "Gemini"

    .line 313
    const-string v4, "Cancer"

    .line 315
    const-string v5, "Leo"

    .line 317
    const-string v6, "Virgo"

    .line 319
    const-string v7, "Libra"

    .line 321
    const-string v8, "Scorpius"

    .line 323
    const-string v9, "Ophiuchus"

    .line 325
    const-string v10, "Sagittarius"

    .line 327
    const-string v11, "Capricornus"

    .line 329
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 332
    move-result-object v1

    .line 333
    const-string v2, ""

    .line 335
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    const-string v14, "Vandmanden"

    .line 340
    const-string v15, "Fiskene"

    .line 342
    const-string v3, "V\u00e6dderen"

    .line 344
    const-string v4, "Tyren"

    .line 346
    const-string v5, "Tvillingerne"

    .line 348
    const-string v6, "Krebsen"

    .line 350
    const-string v7, "L\u00f8ven"

    .line 352
    const-string v8, "Jomfruen"

    .line 354
    const-string v9, "V\u00e6gten"

    .line 356
    const-string v10, "Skorpionen"

    .line 358
    const-string v11, "Slangeb\u00e6reren"

    .line 360
    const-string v12, "Skytten"

    .line 362
    const-string v13, "Stenbukken"

    .line 364
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 367
    move-result-object v1

    .line 368
    const-string v2, "da"

    .line 370
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 373
    const-string v14, "Wassermann"

    .line 375
    const-string v15, "Fische"

    .line 377
    const-string v3, "Widder"

    .line 379
    const-string v4, "Stier"

    .line 381
    const-string v5, "Zwillinge"

    .line 383
    const-string v6, "Krebs"

    .line 385
    const-string v7, "L\u00f6we"

    .line 387
    const-string v8, "Jungfrau"

    .line 389
    const-string v9, "Waage"

    .line 391
    const-string v10, "Skorpion"

    .line 393
    const-string v11, "Schlangentr\u00e4ger"

    .line 395
    const-string v12, "Sch\u00fctze"

    .line 397
    const-string v13, "Steinbock"

    .line 399
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 402
    move-result-object v1

    .line 403
    const-string v2, "de"

    .line 405
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 408
    const-string v14, "Water-bearer"

    .line 410
    const-string v15, "Fish"

    .line 412
    const-string v3, "Ram"

    .line 414
    const-string v4, "Bull"

    .line 416
    const-string v5, "Twins"

    .line 418
    const-string v6, "Crab"

    .line 420
    const-string v7, "Lion"

    .line 422
    const-string v8, "Maiden"

    .line 424
    const-string v9, "Scales"

    .line 426
    const-string v10, "Scorpion"

    .line 428
    const-string v11, "Serpent-bearer"

    .line 430
    const-string v12, "Archer"

    .line 432
    const-string v13, "Capricorn"

    .line 434
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 437
    move-result-object v1

    .line 438
    const-string v2, "en"

    .line 440
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 443
    const-string v14, "Acuario"

    .line 445
    const-string v15, "Piscis"

    .line 447
    const-string v3, "Aries"

    .line 449
    const-string v4, "Tauro"

    .line 451
    const-string v5, "G\u00e9minis"

    .line 453
    const-string v6, "C\u00e1ncer"

    .line 455
    const-string v7, "Leo"

    .line 457
    const-string v8, "Virgo"

    .line 459
    const-string v9, "Libra"

    .line 461
    const-string v10, "Escorpio"

    .line 463
    const-string v11, "Ofiuco"

    .line 465
    const-string v12, "Sagitario"

    .line 467
    const-string v13, "Capricornio"

    .line 469
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 472
    move-result-object v1

    .line 473
    const-string v2, "es"

    .line 475
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 478
    const-string v14, "Verseau"

    .line 480
    const-string v15, "Poissons"

    .line 482
    const-string v3, "B\u00e9lier"

    .line 484
    const-string v4, "Taureau"

    .line 486
    const-string v5, "G\u00e9meaux"

    .line 488
    const-string v6, "Cancer"

    .line 490
    const-string v7, "Lion"

    .line 492
    const-string v8, "Vierge"

    .line 494
    const-string v9, "Balance"

    .line 496
    const-string v10, "Scorpion"

    .line 498
    const-string v11, "Serpentaire"

    .line 500
    const-string v12, "Sagittaire"

    .line 502
    const-string v13, "Capricorne"

    .line 504
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 507
    move-result-object v1

    .line 508
    const-string v2, "fr"

    .line 510
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 513
    const-string v14, "Acquario"

    .line 515
    const-string v15, "Pesci"

    .line 517
    const-string v3, "Ariete"

    .line 519
    const-string v4, "Toro"

    .line 521
    const-string v5, "Gemelli"

    .line 523
    const-string v6, "Cancro"

    .line 525
    const-string v7, "Leone"

    .line 527
    const-string v8, "Vergine"

    .line 529
    const-string v9, "Bilancia"

    .line 531
    const-string v10, "Scorpione"

    .line 533
    const-string v11, "Ofiuco"

    .line 535
    const-string v12, "Sagittario"

    .line 537
    const-string v13, "Capricorno"

    .line 539
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 542
    move-result-object v1

    .line 543
    const-string v2, "it"

    .line 545
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    const-string v14, "Waterman"

    .line 550
    const-string v15, "Vissen"

    .line 552
    const-string v3, "Ram"

    .line 554
    const-string v4, "Stier"

    .line 556
    const-string v5, "Tweelingen"

    .line 558
    const-string v6, "Kreeft"

    .line 560
    const-string v7, "Leeuw"

    .line 562
    const-string v8, "Maagd"

    .line 564
    const-string v9, "Weegschaal"

    .line 566
    const-string v10, "Schorpioen"

    .line 568
    const-string v11, "Slangendrager"

    .line 570
    const-string v12, "Schutter"

    .line 572
    const-string v13, "Steenbok"

    .line 574
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 577
    move-result-object v1

    .line 578
    const-string v2, "nl"

    .line 580
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 583
    const-string v14, "\u0412\u043e\u0434\u043e\u043b\u0435\u0439"

    .line 585
    const-string v15, "\u0420\u044b\u0431\u044b"

    .line 587
    const-string v3, "\u041e\u0432\u0435\u043d"

    .line 589
    const-string v4, "\u0422\u0435\u043b\u0435\u0446"

    .line 591
    const-string v5, "\u0411\u043b\u0438\u0437\u043d\u0435\u0446\u044b"

    .line 593
    const-string v6, "\u0420\u0430\u043a"

    .line 595
    const-string v7, "\u041b\u0435\u0432"

    .line 597
    const-string v8, "\u0414\u0435\u0432\u0430"

    .line 599
    const-string v9, "\u0412\u0435\u0441\u044b"

    .line 601
    const-string v10, "\u0421\u043a\u043e\u0440\u043f\u0438\u043e\u043d"

    .line 603
    const-string v11, "\u0417\u043c\u0435\u0435\u043d\u043e\u0441\u0435\u0446"

    .line 605
    const-string v12, "\u0421\u0442\u0440\u0435\u043b\u0435\u0446"

    .line 607
    const-string v13, "\u041a\u043e\u0437\u0435\u0440\u043e\u0433"

    .line 609
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 612
    move-result-object v1

    .line 613
    const-string v2, "ru"

    .line 615
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 618
    const-string v14, "Kova"

    .line 620
    const-string v15, "Bal\u0131k"

    .line 622
    const-string v3, "Ko\u00e7"

    .line 624
    const-string v4, "Bo\u011fa"

    .line 626
    const-string v5, "\u0130kizler"

    .line 628
    const-string v6, "Yenge\u00e7"

    .line 630
    const-string v7, "Aslan"

    .line 632
    const-string v8, "Ba\u015fak"

    .line 634
    const-string v9, "Terazi"

    .line 636
    const-string v10, "Akrep"

    .line 638
    const-string v11, "Ophiuchus"

    .line 640
    const-string v12, "Yay"

    .line 642
    const-string v13, "O\u011flak"

    .line 644
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 647
    move-result-object v1

    .line 648
    const-string v2, "tr"

    .line 650
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 653
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 656
    move-result-object v0

    .line 657
    sput-object v0, Lnet/time4j/calendar/astro/n;->LANG_TO_NAMES:Ljava/util/Map;

    .line 659
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ICDD)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(CDD)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-char p3, p0, Lnet/time4j/calendar/astro/n;->symbol:C

    .line 6
    new-instance p1, Lnet/time4j/calendar/astro/i;

    .line 8
    invoke-direct {p1, p4, p5, p6, p7}, Lnet/time4j/calendar/astro/i;-><init>(DD)V

    .line 11
    iput-object p1, p0, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 13
    return-void
.end method

.method static synthetic a(D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/n;->i(D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static b(D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/h;->t(D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method static synthetic c(Lnet/time4j/calendar/astro/n;)Lnet/time4j/calendar/astro/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lnet/time4j/d0;DD)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lnet/time4j/calendar/astro/n;->p(Lnet/time4j/d0;DD)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static e(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x4c

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1}, Lnet/time4j/calendar/astro/n;->l(CLnet/time4j/d0;Z)Lnet/time4j/calendar/astro/n;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static f(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x53

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1}, Lnet/time4j/calendar/astro/n;->l(CLnet/time4j/d0;Z)Lnet/time4j/calendar/astro/n;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private static h(D)D
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/astro/h;->t(D)D

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static i(D)D
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/k;->TIME4J:Lnet/time4j/calendar/astro/k;

    .line 3
    const-string v1, "solar-longitude"

    .line 5
    invoke-virtual {v0, p0, p1, v1}, Lnet/time4j/calendar/astro/k;->f(DLjava/lang/String;)D

    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method private static l(CLnet/time4j/d0;Z)Lnet/time4j/calendar/astro/n;
    .locals 17

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/d0;->v:Lnet/time4j/engine/q;

    .line 3
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 5
    move-object/from16 v2, p1

    .line 7
    invoke-virtual {v2, v0, v1}, Lnet/time4j/engine/r;->J(Lnet/time4j/engine/q;Ljava/lang/Object;)Lnet/time4j/engine/r;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lnet/time4j/d0;

    .line 13
    invoke-static {v0}, Lnet/time4j/calendar/astro/e;->k(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/e;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lnet/time4j/calendar/astro/e;->e()D

    .line 20
    move-result-wide v1

    .line 21
    const/16 v3, 0x53

    .line 23
    move/from16 v4, p0

    .line 25
    if-ne v4, v3, :cond_0

    .line 27
    invoke-static {v1, v2}, Lnet/time4j/calendar/astro/n;->i(D)D

    .line 30
    move-result-wide v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {v1, v2}, Lnet/time4j/calendar/astro/h;->t(D)D

    .line 35
    move-result-wide v1

    .line 36
    :goto_0
    invoke-static {}, Lnet/time4j/calendar/astro/n;->values()[Lnet/time4j/calendar/astro/n;

    .line 39
    move-result-object v3

    .line 40
    array-length v4, v3

    .line 41
    const/4 v5, 0x0

    .line 42
    move v6, v5

    .line 43
    :goto_1
    if-ge v6, v4, :cond_8

    .line 45
    aget-object v7, v3, v6

    .line 47
    invoke-virtual {v7}, Lnet/time4j/calendar/astro/n;->k()Lnet/time4j/calendar/astro/n;

    .line 50
    move-result-object v8

    .line 51
    if-eqz p2, :cond_5

    .line 53
    sget-object v9, Lnet/time4j/calendar/astro/n;->OPHIUCHUS:Lnet/time4j/calendar/astro/n;

    .line 55
    if-ne v7, v9, :cond_1

    .line 57
    goto :goto_4

    .line 58
    :cond_1
    if-ne v8, v9, :cond_2

    .line 60
    sget-object v8, Lnet/time4j/calendar/astro/n;->SAGITTARIUS:Lnet/time4j/calendar/astro/n;

    .line 62
    :cond_2
    invoke-virtual {v7, v9}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 65
    move-result v10

    .line 66
    const/4 v11, -0x1

    .line 67
    if-gez v10, :cond_3

    .line 69
    move v10, v5

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    move v10, v11

    .line 72
    :goto_2
    invoke-virtual {v8, v9}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 75
    move-result v9

    .line 76
    if-gez v9, :cond_4

    .line 78
    move v11, v5

    .line 79
    :cond_4
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 82
    move-result v9

    .line 83
    add-int/2addr v9, v10

    .line 84
    mul-int/lit8 v9, v9, 0x1e

    .line 86
    int-to-double v9, v9

    .line 87
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 90
    move-result v8

    .line 91
    add-int/2addr v8, v11

    .line 92
    mul-int/lit8 v8, v8, 0x1e

    .line 94
    int-to-double v11, v8

    .line 95
    goto :goto_3

    .line 96
    :cond_5
    iget-object v9, v7, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 98
    invoke-interface {v9}, Lnet/time4j/calendar/astro/c;->a()D

    .line 101
    move-result-wide v9

    .line 102
    iget-object v11, v7, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 104
    invoke-interface {v11}, Lnet/time4j/calendar/astro/c;->b()D

    .line 107
    move-result-wide v11

    .line 108
    invoke-static {v0, v9, v10, v11, v12}, Lnet/time4j/calendar/astro/n;->p(Lnet/time4j/d0;DD)D

    .line 111
    move-result-wide v9

    .line 112
    iget-object v11, v8, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 114
    invoke-interface {v11}, Lnet/time4j/calendar/astro/c;->a()D

    .line 117
    move-result-wide v11

    .line 118
    iget-object v8, v8, Lnet/time4j/calendar/astro/n;->entry:Lnet/time4j/calendar/astro/c;

    .line 120
    invoke-interface {v8}, Lnet/time4j/calendar/astro/c;->b()D

    .line 123
    move-result-wide v13

    .line 124
    invoke-static {v0, v11, v12, v13, v14}, Lnet/time4j/calendar/astro/n;->p(Lnet/time4j/d0;DD)D

    .line 127
    move-result-wide v11

    .line 128
    :goto_3
    cmpg-double v8, v11, v9

    .line 130
    if-gez v8, :cond_6

    .line 132
    const-wide v13, 0x4076800000000000L    # 360.0

    .line 137
    add-double/2addr v11, v13

    .line 138
    const-wide v15, 0x4066800000000000L    # 180.0

    .line 143
    cmpg-double v8, v1, v15

    .line 145
    if-gez v8, :cond_6

    .line 147
    add-double/2addr v1, v13

    .line 148
    :cond_6
    cmpl-double v8, v1, v9

    .line 150
    if-ltz v8, :cond_7

    .line 152
    cmpg-double v8, v1, v11

    .line 154
    if-gez v8, :cond_7

    .line 156
    return-object v7

    .line 157
    :cond_7
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 159
    goto :goto_1

    .line 160
    :cond_8
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 162
    const-string v1, "Unable to determine zodiac."

    .line 164
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 167
    throw v0
.end method

.method public static n(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x4c

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p0, v1}, Lnet/time4j/calendar/astro/n;->l(CLnet/time4j/d0;Z)Lnet/time4j/calendar/astro/n;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static o(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x53

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p0, v1}, Lnet/time4j/calendar/astro/n;->l(CLnet/time4j/d0;Z)Lnet/time4j/calendar/astro/n;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method private static p(Lnet/time4j/d0;DD)D
    .locals 20

    .prologue
    .line 1
    invoke-static/range {p0 .. p0}, Lnet/time4j/calendar/astro/e;->p(Lnet/time4j/d0;)Lnet/time4j/calendar/astro/e;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/calendar/astro/e;->b()D

    .line 8
    move-result-wide v0

    .line 9
    invoke-static {v0, v1}, Lnet/time4j/calendar/astro/k;->l(D)D

    .line 12
    move-result-wide v2

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 16
    move-result-wide v4

    .line 17
    const-wide v2, 0x3f926e115592d98cL    # 0.017998

    .line 22
    mul-double/2addr v2, v0

    .line 23
    const-wide v6, 0x3fd352007dd44135L    # 0.30188

    .line 28
    add-double/2addr v2, v6

    .line 29
    mul-double/2addr v2, v0

    .line 30
    const-wide v6, 0x40a2046faacd9e84L    # 2306.2181

    .line 35
    add-double/2addr v2, v6

    .line 36
    mul-double/2addr v2, v0

    .line 37
    const-wide v8, 0x40ac200000000000L    # 3600.0

    .line 42
    div-double/2addr v2, v8

    .line 43
    const-wide v10, 0x3f92a3cea6c1a049L    # 0.018203

    .line 48
    mul-double/2addr v10, v0

    .line 49
    const-wide v12, 0x3ff183cf2cf95d4fL    # 1.09468

    .line 54
    add-double/2addr v10, v12

    .line 55
    mul-double/2addr v10, v0

    .line 56
    add-double/2addr v10, v6

    .line 57
    mul-double/2addr v10, v0

    .line 58
    div-double/2addr v10, v8

    .line 59
    const-wide v6, 0x3fa56b228dc981bfL    # 0.041833

    .line 64
    mul-double/2addr v6, v0

    .line 65
    const-wide v12, 0x3fdb4e3bcd35a858L    # 0.42665

    .line 70
    add-double/2addr v6, v12

    .line 71
    mul-double/2addr v6, v0

    .line 72
    const-wide v12, 0x409f513e5c91d14eL    # 2004.3109

    .line 77
    sub-double/2addr v12, v6

    .line 78
    mul-double/2addr v12, v0

    .line 79
    div-double/2addr v12, v8

    .line 80
    add-double v0, p1, v2

    .line 82
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 85
    move-result-wide v0

    .line 86
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 89
    move-result-wide v2

    .line 90
    invoke-static {v12, v13}, Ljava/lang/Math;->toRadians(D)D

    .line 93
    move-result-wide v6

    .line 94
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 97
    move-result-wide v6

    .line 98
    invoke-static {v12, v13}, Ljava/lang/Math;->toRadians(D)D

    .line 101
    move-result-wide v8

    .line 102
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 105
    move-result-wide v8

    .line 106
    invoke-static/range {p3 .. p4}, Ljava/lang/Math;->toRadians(D)D

    .line 109
    move-result-wide v12

    .line 110
    invoke-static {v12, v13}, Ljava/lang/Math;->cos(D)D

    .line 113
    move-result-wide v12

    .line 114
    invoke-static/range {p3 .. p4}, Ljava/lang/Math;->toRadians(D)D

    .line 117
    move-result-wide v14

    .line 118
    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    .line 121
    move-result-wide v14

    .line 122
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 125
    move-result-wide v0

    .line 126
    mul-double/2addr v0, v12

    .line 127
    mul-double v16, v6, v12

    .line 129
    mul-double v16, v16, v2

    .line 131
    mul-double v18, v8, v14

    .line 133
    move-wide/from16 p0, v2

    .line 135
    sub-double v2, v16, v18

    .line 137
    mul-double/2addr v8, v12

    .line 138
    mul-double v8, v8, p0

    .line 140
    mul-double/2addr v6, v14

    .line 141
    add-double/2addr v6, v8

    .line 142
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->atan2(DD)D

    .line 145
    move-result-wide v0

    .line 146
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 149
    move-result-wide v0

    .line 150
    add-double/2addr v0, v10

    .line 151
    invoke-static {v0, v1}, Ljava/lang/Math;->toRadians(D)D

    .line 154
    move-result-wide v0

    .line 155
    invoke-static {v6, v7}, Ljava/lang/Math;->asin(D)D

    .line 158
    move-result-wide v2

    .line 159
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 162
    move-result-wide v6

    .line 163
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 166
    move-result-wide v8

    .line 167
    mul-double/2addr v8, v6

    .line 168
    invoke-static {v2, v3}, Ljava/lang/Math;->tan(D)D

    .line 171
    move-result-wide v6

    .line 172
    invoke-static/range {v4 .. v9}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 175
    move-result-wide v2

    .line 176
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 179
    move-result-wide v0

    .line 180
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->atan2(DD)D

    .line 183
    move-result-wide v0

    .line 184
    invoke-static {v0, v1}, Ljava/lang/Math;->toDegrees(D)D

    .line 187
    move-result-wide v0

    .line 188
    const-wide/16 v2, 0x0

    .line 190
    cmpg-double v2, v0, v2

    .line 192
    if-gez v2, :cond_0

    .line 194
    const-wide v2, 0x4076800000000000L    # 360.0

    .line 199
    add-double/2addr v0, v2

    .line 200
    :cond_0
    return-wide v0
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/astro/n;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/astro/n;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/astro/n;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/astro/n;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/n;->$VALUES:[Lnet/time4j/calendar/astro/n;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/astro/n;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/astro/n;

    .line 9
    return-object v0
.end method


# virtual methods
.method public g(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/astro/n;->LANG_TO_NAMES:Ljava/util/Map;

    .line 3
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [Ljava/lang/String;

    .line 13
    if-nez p1, :cond_0

    .line 15
    const-string p1, ""

    .line 17
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, [Ljava/lang/String;

    .line 23
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v0

    .line 27
    aget-object p1, p1, v0

    .line 29
    return-object p1
.end method

.method public j()C
    .locals 1

    .prologue
    .line 1
    iget-char v0, p0, Lnet/time4j/calendar/astro/n;->symbol:C

    .line 3
    return v0
.end method

.method public k()Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/calendar/astro/n;->values()[Lnet/time4j/calendar/astro/n;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, 0x1

    .line 11
    rem-int/lit8 v1, v1, 0xd

    .line 13
    aget-object v0, v0, v1

    .line 15
    return-object v0
.end method

.method public m()Lnet/time4j/calendar/astro/n;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/calendar/astro/n;->values()[Lnet/time4j/calendar/astro/n;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, 0xc

    .line 11
    rem-int/lit8 v1, v1, 0xd

    .line 13
    aget-object v0, v0, v1

    .line 15
    return-object v0
.end method
