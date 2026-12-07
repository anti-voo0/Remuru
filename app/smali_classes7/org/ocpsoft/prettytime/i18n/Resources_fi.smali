.class public Lorg/ocpsoft/prettytime/i18n/Resources_fi;
.super Ljava/util/ListResourceBundle;
.source "Resources_fi.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/impl/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/ocpsoft/prettytime/i18n/Resources_fi$FiTimeFormat;
    }
.end annotation


# static fields
.field private static final b:I = 0x32

.field private static c:[[Ljava/lang/Object;


# instance fields
.field private volatile a:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Lorg/ocpsoft/prettytime/TimeUnit;",
            "Lorg/ocpsoft/prettytime/TimeFormat;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 86

    .prologue
    .line 1
    const-string v0, "JustNowPattern"

    .line 3
    const-string v1, "%u"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    const-string v0, "JustNowPastSingularName"

    .line 11
    const-string v3, "hetki"

    .line 13
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    const-string v0, "JustNowFutureSingularName"

    .line 19
    const-string v4, "hetken"

    .line 21
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    const-string v0, "JustNowPastSuffix"

    .line 27
    const-string v5, "sitten"

    .line 29
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 32
    move-result-object v0

    .line 33
    const-string v6, "JustNowFutureSuffix"

    .line 35
    const-string v7, "p\u00e4\u00e4st\u00e4"

    .line 37
    filled-new-array {v6, v7}, [Ljava/lang/Object;

    .line 40
    move-result-object v6

    .line 41
    const-string v8, "MillisecondPattern"

    .line 43
    filled-new-array {v8, v1}, [Ljava/lang/Object;

    .line 46
    move-result-object v8

    .line 47
    const-string v9, "MillisecondPluralPattern"

    .line 49
    const-string v10, "%n %u"

    .line 51
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 54
    move-result-object v9

    .line 55
    const-string v11, "MillisecondPastSingularName"

    .line 57
    const-string v12, "millisekunti"

    .line 59
    filled-new-array {v11, v12}, [Ljava/lang/Object;

    .line 62
    move-result-object v11

    .line 63
    const-string v12, "MillisecondPastPluralName"

    .line 65
    const-string v13, "millisekuntia"

    .line 67
    filled-new-array {v12, v13}, [Ljava/lang/Object;

    .line 70
    move-result-object v12

    .line 71
    const-string v13, "MillisecondFutureSingularName"

    .line 73
    const-string v14, "millisekunnin"

    .line 75
    filled-new-array {v13, v14}, [Ljava/lang/Object;

    .line 78
    move-result-object v13

    .line 79
    const-string v14, "MillisecondPastSuffix"

    .line 81
    filled-new-array {v14, v5}, [Ljava/lang/Object;

    .line 84
    move-result-object v14

    .line 85
    const-string v15, "MillisecondFutureSuffix"

    .line 87
    filled-new-array {v15, v7}, [Ljava/lang/Object;

    .line 90
    move-result-object v15

    .line 91
    move-object/from16 v16, v0

    .line 93
    const-string v0, "SecondPattern"

    .line 95
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    move-object/from16 v17, v0

    .line 101
    const-string v0, "SecondPluralPattern"

    .line 103
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    move-object/from16 v18, v0

    .line 109
    const-string v0, "SecondPastSingularName"

    .line 111
    move-object/from16 v19, v2

    .line 113
    const-string v2, "sekunti"

    .line 115
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    const-string v2, "SecondPastPluralName"

    .line 121
    move-object/from16 v20, v0

    .line 123
    const-string v0, "sekuntia"

    .line 125
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    const-string v2, "SecondFutureSingularName"

    .line 131
    move-object/from16 v21, v0

    .line 133
    const-string v0, "sekunnin"

    .line 135
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 138
    move-result-object v0

    .line 139
    const-string v2, "SecondPastSuffix"

    .line 141
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 144
    move-result-object v2

    .line 145
    move-object/from16 v22, v0

    .line 147
    const-string v0, "SecondFutureSuffix"

    .line 149
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 152
    move-result-object v0

    .line 153
    move-object/from16 v23, v0

    .line 155
    const-string v0, "MinutePattern"

    .line 157
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 160
    move-result-object v0

    .line 161
    move-object/from16 v24, v0

    .line 163
    const-string v0, "MinutePluralPattern"

    .line 165
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 168
    move-result-object v0

    .line 169
    move-object/from16 v25, v0

    .line 171
    const-string v0, "MinutePastSingularName"

    .line 173
    move-object/from16 v26, v2

    .line 175
    const-string v2, "minuutti"

    .line 177
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 180
    move-result-object v0

    .line 181
    const-string v2, "MinutePastPluralName"

    .line 183
    move-object/from16 v27, v0

    .line 185
    const-string v0, "minuuttia"

    .line 187
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 190
    move-result-object v0

    .line 191
    const-string v2, "MinuteFutureSingularName"

    .line 193
    move-object/from16 v28, v0

    .line 195
    const-string v0, "minuutin"

    .line 197
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 200
    move-result-object v0

    .line 201
    const-string v2, "MinutePastSuffix"

    .line 203
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 206
    move-result-object v2

    .line 207
    move-object/from16 v29, v0

    .line 209
    const-string v0, "MinuteFutureSuffix"

    .line 211
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 214
    move-result-object v0

    .line 215
    move-object/from16 v30, v0

    .line 217
    const-string v0, "HourPattern"

    .line 219
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 222
    move-result-object v0

    .line 223
    move-object/from16 v31, v0

    .line 225
    const-string v0, "HourPluralPattern"

    .line 227
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 230
    move-result-object v0

    .line 231
    move-object/from16 v32, v0

    .line 233
    const-string v0, "HourPastSingularName"

    .line 235
    move-object/from16 v33, v2

    .line 237
    const-string v2, "tunti"

    .line 239
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 242
    move-result-object v0

    .line 243
    const-string v2, "HourPastPluralName"

    .line 245
    move-object/from16 v34, v0

    .line 247
    const-string v0, "tuntia"

    .line 249
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 252
    move-result-object v0

    .line 253
    const-string v2, "HourFutureSingularName"

    .line 255
    move-object/from16 v35, v0

    .line 257
    const-string v0, "tunnin"

    .line 259
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 262
    move-result-object v0

    .line 263
    const-string v2, "HourPastSuffix"

    .line 265
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 268
    move-result-object v2

    .line 269
    move-object/from16 v36, v0

    .line 271
    const-string v0, "HourFutureSuffix"

    .line 273
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 276
    move-result-object v0

    .line 277
    move-object/from16 v37, v0

    .line 279
    const-string v0, "DayPattern"

    .line 281
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 284
    move-result-object v0

    .line 285
    move-object/from16 v38, v0

    .line 287
    const-string v0, "DayPluralPattern"

    .line 289
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 292
    move-result-object v0

    .line 293
    move-object/from16 v39, v0

    .line 295
    const-string v0, "DayPastSingularName"

    .line 297
    move-object/from16 v40, v2

    .line 299
    const-string v2, "eilen"

    .line 301
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 304
    move-result-object v0

    .line 305
    const-string v2, "DayPastPluralName"

    .line 307
    move-object/from16 v41, v0

    .line 309
    const-string v0, "p\u00e4iv\u00e4\u00e4"

    .line 311
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 314
    move-result-object v0

    .line 315
    const-string v2, "DayFutureSingularName"

    .line 317
    move-object/from16 v42, v0

    .line 319
    const-string v0, "huomenna"

    .line 321
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 324
    move-result-object v0

    .line 325
    const-string v2, "DayFuturePluralName"

    .line 327
    move-object/from16 v43, v0

    .line 329
    const-string v0, "p\u00e4iv\u00e4n"

    .line 331
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 334
    move-result-object v0

    .line 335
    const-string v2, "DayPastSuffix"

    .line 337
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 340
    move-result-object v2

    .line 341
    move-object/from16 v44, v0

    .line 343
    const-string v0, "DayFutureSuffix"

    .line 345
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 348
    move-result-object v0

    .line 349
    move-object/from16 v45, v0

    .line 351
    const-string v0, "WeekPattern"

    .line 353
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 356
    move-result-object v0

    .line 357
    move-object/from16 v46, v0

    .line 359
    const-string v0, "WeekPluralPattern"

    .line 361
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v47, v0

    .line 367
    const-string v0, "WeekPastSingularName"

    .line 369
    move-object/from16 v48, v2

    .line 371
    const-string v2, "viikko"

    .line 373
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 376
    move-result-object v0

    .line 377
    const-string v2, "WeekPastPluralName"

    .line 379
    move-object/from16 v49, v0

    .line 381
    const-string v0, "viikkoa"

    .line 383
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 386
    move-result-object v0

    .line 387
    const-string v2, "WeekFutureSingularName"

    .line 389
    move-object/from16 v50, v0

    .line 391
    const-string v0, "viikon"

    .line 393
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 396
    move-result-object v2

    .line 397
    move-object/from16 v51, v2

    .line 399
    const-string v2, "WeekFuturePluralName"

    .line 401
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 404
    move-result-object v0

    .line 405
    const-string v2, "WeekPastSuffix"

    .line 407
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 410
    move-result-object v2

    .line 411
    move-object/from16 v52, v0

    .line 413
    const-string v0, "WeekFutureSuffix"

    .line 415
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 418
    move-result-object v0

    .line 419
    move-object/from16 v53, v0

    .line 421
    const-string v0, "MonthPattern"

    .line 423
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 426
    move-result-object v0

    .line 427
    move-object/from16 v54, v0

    .line 429
    const-string v0, "MonthPluralPattern"

    .line 431
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 434
    move-result-object v0

    .line 435
    move-object/from16 v55, v0

    .line 437
    const-string v0, "MonthPastSingularName"

    .line 439
    move-object/from16 v56, v2

    .line 441
    const-string v2, "kuukausi"

    .line 443
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 446
    move-result-object v0

    .line 447
    const-string v2, "MonthPastPluralName"

    .line 449
    move-object/from16 v57, v0

    .line 451
    const-string v0, "kuukautta"

    .line 453
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 456
    move-result-object v0

    .line 457
    const-string v2, "MonthFutureSingularName"

    .line 459
    move-object/from16 v58, v0

    .line 461
    const-string v0, "kuukauden"

    .line 463
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 466
    move-result-object v0

    .line 467
    const-string v2, "MonthPastSuffix"

    .line 469
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 472
    move-result-object v2

    .line 473
    move-object/from16 v59, v0

    .line 475
    const-string v0, "MonthFutureSuffix"

    .line 477
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v60, v0

    .line 483
    const-string v0, "YearPattern"

    .line 485
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 488
    move-result-object v0

    .line 489
    move-object/from16 v61, v0

    .line 491
    const-string v0, "YearPluralPattern"

    .line 493
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    move-object/from16 v62, v0

    .line 499
    const-string v0, "YearPastSingularName"

    .line 501
    move-object/from16 v63, v2

    .line 503
    const-string v2, "vuosi"

    .line 505
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 508
    move-result-object v0

    .line 509
    const-string v2, "YearPastPluralName"

    .line 511
    move-object/from16 v64, v0

    .line 513
    const-string v0, "vuotta"

    .line 515
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 518
    move-result-object v0

    .line 519
    const-string v2, "YearFutureSingularName"

    .line 521
    move-object/from16 v65, v0

    .line 523
    const-string v0, "vuoden"

    .line 525
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 528
    move-result-object v0

    .line 529
    const-string v2, "YearPastSuffix"

    .line 531
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 534
    move-result-object v2

    .line 535
    move-object/from16 v66, v0

    .line 537
    const-string v0, "YearFutureSuffix"

    .line 539
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 542
    move-result-object v0

    .line 543
    move-object/from16 v67, v0

    .line 545
    const-string v0, "DecadePattern"

    .line 547
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 550
    move-result-object v0

    .line 551
    move-object/from16 v68, v0

    .line 553
    const-string v0, "DecadePluralPattern"

    .line 555
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 558
    move-result-object v0

    .line 559
    move-object/from16 v69, v0

    .line 561
    const-string v0, "DecadePastSingularName"

    .line 563
    move-object/from16 v70, v2

    .line 565
    const-string v2, "vuosikymmen"

    .line 567
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 570
    move-result-object v0

    .line 571
    const-string v2, "DecadePastPluralName"

    .line 573
    move-object/from16 v71, v0

    .line 575
    const-string v0, "vuosikymment\u00e4"

    .line 577
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 580
    move-result-object v0

    .line 581
    const-string v2, "DecadeFutureSingularName"

    .line 583
    move-object/from16 v72, v0

    .line 585
    const-string v0, "vuosikymmenen"

    .line 587
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 590
    move-result-object v0

    .line 591
    const-string v2, "DecadePastSuffix"

    .line 593
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 596
    move-result-object v2

    .line 597
    move-object/from16 v73, v0

    .line 599
    const-string v0, "DecadeFutureSuffix"

    .line 601
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 604
    move-result-object v0

    .line 605
    move-object/from16 v74, v0

    .line 607
    const-string v0, "CenturyPattern"

    .line 609
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 612
    move-result-object v0

    .line 613
    move-object/from16 v75, v0

    .line 615
    const-string v0, "CenturyPluralPattern"

    .line 617
    filled-new-array {v0, v10}, [Ljava/lang/Object;

    .line 620
    move-result-object v0

    .line 621
    move-object/from16 v76, v0

    .line 623
    const-string v0, "CenturyPastSingularName"

    .line 625
    move-object/from16 v77, v2

    .line 627
    const-string v2, "vuosisata"

    .line 629
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 632
    move-result-object v0

    .line 633
    const-string v2, "CenturyPastPluralName"

    .line 635
    move-object/from16 v78, v0

    .line 637
    const-string v0, "vuosisataa"

    .line 639
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 642
    move-result-object v0

    .line 643
    const-string v2, "CenturyFutureSingularName"

    .line 645
    move-object/from16 v79, v0

    .line 647
    const-string v0, "vuosisadan"

    .line 649
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 652
    move-result-object v0

    .line 653
    const-string v2, "CenturyPastSuffix"

    .line 655
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 658
    move-result-object v2

    .line 659
    move-object/from16 v80, v0

    .line 661
    const-string v0, "CenturyFutureSuffix"

    .line 663
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 666
    move-result-object v0

    .line 667
    move-object/from16 v81, v0

    .line 669
    const-string v0, "MillenniumPattern"

    .line 671
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 674
    move-result-object v0

    .line 675
    const-string v1, "MillenniumPluralPattern"

    .line 677
    filled-new-array {v1, v10}, [Ljava/lang/Object;

    .line 680
    move-result-object v1

    .line 681
    const-string v10, "MillenniumPastSingularName"

    .line 683
    move-object/from16 v82, v0

    .line 685
    const-string v0, "vuosituhat"

    .line 687
    filled-new-array {v10, v0}, [Ljava/lang/Object;

    .line 690
    move-result-object v0

    .line 691
    const-string v10, "MillenniumPastPluralName"

    .line 693
    move-object/from16 v83, v0

    .line 695
    const-string v0, "vuosituhatta"

    .line 697
    filled-new-array {v10, v0}, [Ljava/lang/Object;

    .line 700
    move-result-object v0

    .line 701
    const-string v10, "MillenniumFutureSingularName"

    .line 703
    move-object/from16 v84, v0

    .line 705
    const-string v0, "vuosituhannen"

    .line 707
    filled-new-array {v10, v0}, [Ljava/lang/Object;

    .line 710
    move-result-object v0

    .line 711
    const-string v10, "MillenniumPastSuffix"

    .line 713
    filled-new-array {v10, v5}, [Ljava/lang/Object;

    .line 716
    move-result-object v5

    .line 717
    const-string v10, "MillenniumFutureSuffix"

    .line 719
    filled-new-array {v10, v7}, [Ljava/lang/Object;

    .line 722
    move-result-object v85

    .line 723
    move-object v7, v8

    .line 724
    move-object v8, v9

    .line 725
    move-object v9, v11

    .line 726
    move-object v10, v12

    .line 727
    move-object v11, v13

    .line 728
    move-object v12, v14

    .line 729
    move-object v13, v15

    .line 730
    move-object/from16 v14, v17

    .line 732
    move-object/from16 v15, v18

    .line 734
    move-object/from16 v17, v21

    .line 736
    move-object/from16 v18, v22

    .line 738
    move-object/from16 v21, v24

    .line 740
    move-object/from16 v22, v25

    .line 742
    move-object/from16 v24, v28

    .line 744
    move-object/from16 v25, v29

    .line 746
    move-object/from16 v28, v31

    .line 748
    move-object/from16 v29, v32

    .line 750
    move-object/from16 v31, v35

    .line 752
    move-object/from16 v32, v36

    .line 754
    move-object/from16 v35, v38

    .line 756
    move-object/from16 v36, v39

    .line 758
    move-object/from16 v38, v42

    .line 760
    move-object/from16 v39, v43

    .line 762
    move-object/from16 v42, v45

    .line 764
    move-object/from16 v43, v46

    .line 766
    move-object/from16 v45, v49

    .line 768
    move-object/from16 v46, v50

    .line 770
    move-object/from16 v50, v53

    .line 772
    move-object/from16 v49, v56

    .line 774
    move-object/from16 v53, v57

    .line 776
    move-object/from16 v57, v60

    .line 778
    move-object/from16 v56, v63

    .line 780
    move-object/from16 v60, v64

    .line 782
    move-object/from16 v64, v67

    .line 784
    move-object/from16 v63, v70

    .line 786
    move-object/from16 v67, v71

    .line 788
    move-object/from16 v71, v74

    .line 790
    move-object/from16 v70, v77

    .line 792
    move-object/from16 v74, v78

    .line 794
    move-object/from16 v78, v81

    .line 796
    move-object/from16 v81, v83

    .line 798
    move-object/from16 v83, v0

    .line 800
    move-object/from16 v77, v2

    .line 802
    move-object/from16 v2, v19

    .line 804
    move-object/from16 v19, v26

    .line 806
    move-object/from16 v26, v33

    .line 808
    move-object/from16 v33, v40

    .line 810
    move-object/from16 v40, v44

    .line 812
    move-object/from16 v44, v47

    .line 814
    move-object/from16 v47, v51

    .line 816
    move-object/from16 v51, v54

    .line 818
    move-object/from16 v54, v58

    .line 820
    move-object/from16 v58, v61

    .line 822
    move-object/from16 v61, v65

    .line 824
    move-object/from16 v65, v68

    .line 826
    move-object/from16 v68, v72

    .line 828
    move-object/from16 v72, v75

    .line 830
    move-object/from16 v75, v79

    .line 832
    move-object/from16 v79, v82

    .line 834
    move-object/from16 v82, v84

    .line 836
    move-object/from16 v84, v5

    .line 838
    move-object/from16 v5, v16

    .line 840
    move-object/from16 v16, v20

    .line 842
    move-object/from16 v20, v23

    .line 844
    move-object/from16 v23, v27

    .line 846
    move-object/from16 v27, v30

    .line 848
    move-object/from16 v30, v34

    .line 850
    move-object/from16 v34, v37

    .line 852
    move-object/from16 v37, v41

    .line 854
    move-object/from16 v41, v48

    .line 856
    move-object/from16 v48, v52

    .line 858
    move-object/from16 v52, v55

    .line 860
    move-object/from16 v55, v59

    .line 862
    move-object/from16 v59, v62

    .line 864
    move-object/from16 v62, v66

    .line 866
    move-object/from16 v66, v69

    .line 868
    move-object/from16 v69, v73

    .line 870
    move-object/from16 v73, v76

    .line 872
    move-object/from16 v76, v80

    .line 874
    move-object/from16 v80, v1

    .line 876
    filled-new-array/range {v2 .. v85}, [[Ljava/lang/Object;

    .line 879
    move-result-object v0

    .line 880
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->c:[[Ljava/lang/Object;

    .line 882
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/ListResourceBundle;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 9
    iput-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Lorg/ocpsoft/prettytime/TimeUnit;)Lorg/ocpsoft/prettytime/TimeFormat;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 11
    new-instance v1, Lorg/ocpsoft/prettytime/i18n/Resources_fi$FiTimeFormat;

    .line 13
    invoke-direct {v1, p0, p1}, Lorg/ocpsoft/prettytime/i18n/Resources_fi$FiTimeFormat;-><init>(Ljava/util/ResourceBundle;Lorg/ocpsoft/prettytime/TimeUnit;)V

    .line 16
    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :cond_0
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 21
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lorg/ocpsoft/prettytime/TimeFormat;

    .line 27
    return-object p1
.end method

.method protected getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_fi;->c:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
