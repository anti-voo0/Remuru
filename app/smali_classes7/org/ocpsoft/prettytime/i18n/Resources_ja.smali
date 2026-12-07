.class public Lorg/ocpsoft/prettytime/i18n/Resources_ja;
.super Ljava/util/ListResourceBundle;
.source "Resources_ja.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/impl/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/ocpsoft/prettytime/i18n/Resources_ja$JaTimeFormat;
    }
.end annotation


# static fields
.field private static final b:[[Ljava/lang/Object;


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
    .locals 93

    .prologue
    .line 1
    const-string v0, "CenturyPattern"

    .line 3
    const-string v1, "%n%u"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    const-string v0, "CenturyFuturePrefix"

    .line 11
    const-string v3, "\u4eca\u304b\u3089"

    .line 13
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v4, "CenturyFutureSuffix"

    .line 19
    const-string v5, "\u5f8c"

    .line 21
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    const-string v6, "CenturyPastPrefix"

    .line 27
    const-string v7, ""

    .line 29
    filled-new-array {v6, v7}, [Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    const-string v8, "CenturyPastSuffix"

    .line 35
    const-string v9, "\u524d"

    .line 37
    filled-new-array {v8, v9}, [Ljava/lang/Object;

    .line 40
    move-result-object v8

    .line 41
    const-string v10, "CenturySingularName"

    .line 43
    const-string v11, "\u4e16\u7d00"

    .line 45
    filled-new-array {v10, v11}, [Ljava/lang/Object;

    .line 48
    move-result-object v10

    .line 49
    const-string v12, "CenturyPluralName"

    .line 51
    filled-new-array {v12, v11}, [Ljava/lang/Object;

    .line 54
    move-result-object v11

    .line 55
    const-string v12, "DayPattern"

    .line 57
    filled-new-array {v12, v1}, [Ljava/lang/Object;

    .line 60
    move-result-object v12

    .line 61
    const-string v13, "DayFuturePrefix"

    .line 63
    filled-new-array {v13, v3}, [Ljava/lang/Object;

    .line 66
    move-result-object v13

    .line 67
    const-string v14, "DayFutureSuffix"

    .line 69
    filled-new-array {v14, v5}, [Ljava/lang/Object;

    .line 72
    move-result-object v14

    .line 73
    const-string v15, "DayPastPrefix"

    .line 75
    filled-new-array {v15, v7}, [Ljava/lang/Object;

    .line 78
    move-result-object v15

    .line 79
    move-object/from16 v16, v0

    .line 81
    const-string v0, "DayPastSuffix"

    .line 83
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    move-object/from16 v17, v0

    .line 89
    const-string v0, "DaySingularName"

    .line 91
    move-object/from16 v18, v2

    .line 93
    const-string v2, "\u65e5"

    .line 95
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    move-object/from16 v19, v0

    .line 101
    const-string v0, "DayPluralName"

    .line 103
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    const-string v2, "DecadePattern"

    .line 109
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 112
    move-result-object v2

    .line 113
    move-object/from16 v20, v0

    .line 115
    const-string v0, "DecadeFuturePrefix"

    .line 117
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 120
    move-result-object v0

    .line 121
    move-object/from16 v21, v0

    .line 123
    const-string v0, "DecadeFutureSuffix"

    .line 125
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    move-object/from16 v22, v0

    .line 131
    const-string v0, "DecadePastPrefix"

    .line 133
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 136
    move-result-object v0

    .line 137
    move-object/from16 v23, v0

    .line 139
    const-string v0, "DecadePastSuffix"

    .line 141
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 144
    move-result-object v0

    .line 145
    move-object/from16 v24, v0

    .line 147
    const-string v0, "DecadeSingularName"

    .line 149
    move-object/from16 v25, v2

    .line 151
    const-string v2, "\u5e74"

    .line 153
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 156
    move-result-object v0

    .line 157
    move-object/from16 v26, v0

    .line 159
    const-string v0, "DecadePluralName"

    .line 161
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 164
    move-result-object v0

    .line 165
    move-object/from16 v27, v0

    .line 167
    const-string v0, "HourPattern"

    .line 169
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 172
    move-result-object v0

    .line 173
    move-object/from16 v28, v0

    .line 175
    const-string v0, "HourFuturePrefix"

    .line 177
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 180
    move-result-object v0

    .line 181
    move-object/from16 v29, v0

    .line 183
    const-string v0, "HourFutureSuffix"

    .line 185
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 188
    move-result-object v0

    .line 189
    move-object/from16 v30, v0

    .line 191
    const-string v0, "HourPastPrefix"

    .line 193
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 196
    move-result-object v0

    .line 197
    move-object/from16 v31, v0

    .line 199
    const-string v0, "HourPastSuffix"

    .line 201
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 204
    move-result-object v0

    .line 205
    move-object/from16 v32, v0

    .line 207
    const-string v0, "HourSingularName"

    .line 209
    move-object/from16 v33, v4

    .line 211
    const-string v4, "\u6642\u9593"

    .line 213
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 216
    move-result-object v0

    .line 217
    move-object/from16 v34, v0

    .line 219
    const-string v0, "HourPluralName"

    .line 221
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 224
    move-result-object v0

    .line 225
    const-string v4, "JustNowPattern"

    .line 227
    move-object/from16 v35, v0

    .line 229
    const-string v0, "%u"

    .line 231
    filled-new-array {v4, v0}, [Ljava/lang/Object;

    .line 234
    move-result-object v0

    .line 235
    const-string v4, "JustNowFuturePrefix"

    .line 237
    filled-new-array {v4, v3}, [Ljava/lang/Object;

    .line 240
    move-result-object v4

    .line 241
    move-object/from16 v36, v0

    .line 243
    const-string v0, "JustNowFutureSuffix"

    .line 245
    move-object/from16 v37, v4

    .line 247
    const-string v4, "\u3059\u3050"

    .line 249
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 252
    move-result-object v0

    .line 253
    const-string v4, "JustNowPastPrefix"

    .line 255
    filled-new-array {v4, v7}, [Ljava/lang/Object;

    .line 258
    move-result-object v4

    .line 259
    move-object/from16 v38, v0

    .line 261
    const-string v0, "JustNowPastSuffix"

    .line 263
    move-object/from16 v39, v4

    .line 265
    const-string v4, "\u305f\u3063\u305f\u4eca"

    .line 267
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 270
    move-result-object v0

    .line 271
    const-string v4, "JustNowSingularName"

    .line 273
    filled-new-array {v4, v7}, [Ljava/lang/Object;

    .line 276
    move-result-object v4

    .line 277
    move-object/from16 v40, v0

    .line 279
    const-string v0, "JustNowPluralName"

    .line 281
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 284
    move-result-object v0

    .line 285
    move-object/from16 v41, v0

    .line 287
    const-string v0, "MillenniumPattern"

    .line 289
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 292
    move-result-object v0

    .line 293
    move-object/from16 v42, v0

    .line 295
    const-string v0, "MillenniumFuturePrefix"

    .line 297
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 300
    move-result-object v0

    .line 301
    move-object/from16 v43, v0

    .line 303
    const-string v0, "MillenniumFutureSuffix"

    .line 305
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 308
    move-result-object v0

    .line 309
    move-object/from16 v44, v0

    .line 311
    const-string v0, "MillenniumPastPrefix"

    .line 313
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 316
    move-result-object v0

    .line 317
    move-object/from16 v45, v0

    .line 319
    const-string v0, "MillenniumPastSuffix"

    .line 321
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 324
    move-result-object v0

    .line 325
    move-object/from16 v46, v0

    .line 327
    const-string v0, "MillenniumSingularName"

    .line 329
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 332
    move-result-object v0

    .line 333
    move-object/from16 v47, v0

    .line 335
    const-string v0, "MillenniumPluralName"

    .line 337
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 340
    move-result-object v0

    .line 341
    move-object/from16 v48, v0

    .line 343
    const-string v0, "MillisecondPattern"

    .line 345
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 348
    move-result-object v0

    .line 349
    move-object/from16 v49, v0

    .line 351
    const-string v0, "MillisecondFuturePrefix"

    .line 353
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 356
    move-result-object v0

    .line 357
    move-object/from16 v50, v0

    .line 359
    const-string v0, "MillisecondFutureSuffix"

    .line 361
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v51, v0

    .line 367
    const-string v0, "MillisecondPastPrefix"

    .line 369
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v52, v0

    .line 375
    const-string v0, "MillisecondPastSuffix"

    .line 377
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v53, v0

    .line 383
    const-string v0, "MillisecondSingularName"

    .line 385
    move-object/from16 v54, v4

    .line 387
    const-string v4, "\u30df\u30ea\u79d2"

    .line 389
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 392
    move-result-object v0

    .line 393
    move-object/from16 v55, v0

    .line 395
    const-string v0, "MillisecondPluralName"

    .line 397
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 400
    move-result-object v0

    .line 401
    const-string v4, "MinutePattern"

    .line 403
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 406
    move-result-object v4

    .line 407
    move-object/from16 v56, v0

    .line 409
    const-string v0, "MinuteFuturePrefix"

    .line 411
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 414
    move-result-object v0

    .line 415
    move-object/from16 v57, v0

    .line 417
    const-string v0, "MinuteFutureSuffix"

    .line 419
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 422
    move-result-object v0

    .line 423
    move-object/from16 v58, v0

    .line 425
    const-string v0, "MinutePastPrefix"

    .line 427
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 430
    move-result-object v0

    .line 431
    move-object/from16 v59, v0

    .line 433
    const-string v0, "MinutePastSuffix"

    .line 435
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 438
    move-result-object v0

    .line 439
    move-object/from16 v60, v0

    .line 441
    const-string v0, "MinuteSingularName"

    .line 443
    move-object/from16 v61, v4

    .line 445
    const-string v4, "\u5206"

    .line 447
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 450
    move-result-object v0

    .line 451
    move-object/from16 v62, v0

    .line 453
    const-string v0, "MinutePluralName"

    .line 455
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 458
    move-result-object v0

    .line 459
    const-string v4, "MonthPattern"

    .line 461
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 464
    move-result-object v4

    .line 465
    move-object/from16 v63, v0

    .line 467
    const-string v0, "MonthFuturePrefix"

    .line 469
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 472
    move-result-object v0

    .line 473
    move-object/from16 v64, v0

    .line 475
    const-string v0, "MonthFutureSuffix"

    .line 477
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v65, v0

    .line 483
    const-string v0, "MonthPastPrefix"

    .line 485
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 488
    move-result-object v0

    .line 489
    move-object/from16 v66, v0

    .line 491
    const-string v0, "MonthPastSuffix"

    .line 493
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    move-object/from16 v67, v0

    .line 499
    const-string v0, "MonthSingularName"

    .line 501
    move-object/from16 v68, v4

    .line 503
    const-string v4, "\u30f6\u6708"

    .line 505
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 508
    move-result-object v0

    .line 509
    move-object/from16 v69, v0

    .line 511
    const-string v0, "MonthPluralName"

    .line 513
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v4, "SecondPattern"

    .line 519
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 522
    move-result-object v4

    .line 523
    move-object/from16 v70, v0

    .line 525
    const-string v0, "SecondFuturePrefix"

    .line 527
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 530
    move-result-object v0

    .line 531
    move-object/from16 v71, v0

    .line 533
    const-string v0, "SecondFutureSuffix"

    .line 535
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 538
    move-result-object v0

    .line 539
    move-object/from16 v72, v0

    .line 541
    const-string v0, "SecondPastPrefix"

    .line 543
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 546
    move-result-object v0

    .line 547
    move-object/from16 v73, v0

    .line 549
    const-string v0, "SecondPastSuffix"

    .line 551
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 554
    move-result-object v0

    .line 555
    move-object/from16 v74, v0

    .line 557
    const-string v0, "SecondSingularName"

    .line 559
    move-object/from16 v75, v4

    .line 561
    const-string v4, "\u79d2"

    .line 563
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 566
    move-result-object v0

    .line 567
    move-object/from16 v76, v0

    .line 569
    const-string v0, "SecondPluralName"

    .line 571
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 574
    move-result-object v0

    .line 575
    const-string v4, "WeekPattern"

    .line 577
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 580
    move-result-object v4

    .line 581
    move-object/from16 v77, v0

    .line 583
    const-string v0, "WeekFuturePrefix"

    .line 585
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 588
    move-result-object v0

    .line 589
    move-object/from16 v78, v0

    .line 591
    const-string v0, "WeekFutureSuffix"

    .line 593
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 596
    move-result-object v0

    .line 597
    move-object/from16 v79, v0

    .line 599
    const-string v0, "WeekPastPrefix"

    .line 601
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 604
    move-result-object v0

    .line 605
    move-object/from16 v80, v0

    .line 607
    const-string v0, "WeekPastSuffix"

    .line 609
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 612
    move-result-object v0

    .line 613
    move-object/from16 v81, v0

    .line 615
    const-string v0, "WeekSingularName"

    .line 617
    move-object/from16 v82, v4

    .line 619
    const-string v4, "\u9031\u9593"

    .line 621
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 624
    move-result-object v0

    .line 625
    move-object/from16 v83, v0

    .line 627
    const-string v0, "WeekPluralName"

    .line 629
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 632
    move-result-object v0

    .line 633
    const-string v4, "YearPattern"

    .line 635
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 638
    move-result-object v1

    .line 639
    const-string v4, "YearFuturePrefix"

    .line 641
    filled-new-array {v4, v3}, [Ljava/lang/Object;

    .line 644
    move-result-object v3

    .line 645
    const-string v4, "YearFutureSuffix"

    .line 647
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 650
    move-result-object v4

    .line 651
    const-string v5, "YearPastPrefix"

    .line 653
    filled-new-array {v5, v7}, [Ljava/lang/Object;

    .line 656
    move-result-object v5

    .line 657
    move-object/from16 v84, v0

    .line 659
    const-string v0, "YearPastSuffix"

    .line 661
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 664
    move-result-object v0

    .line 665
    const-string v9, "YearSingularName"

    .line 667
    filled-new-array {v9, v2}, [Ljava/lang/Object;

    .line 670
    move-result-object v9

    .line 671
    move-object/from16 v85, v0

    .line 673
    const-string v0, "YearPluralName"

    .line 675
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 678
    move-result-object v0

    .line 679
    const-string v2, "AbstractTimeUnitPattern"

    .line 681
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 684
    move-result-object v86

    .line 685
    const-string v2, "AbstractTimeUnitFuturePrefix"

    .line 687
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 690
    move-result-object v87

    .line 691
    const-string v2, "AbstractTimeUnitFutureSuffix"

    .line 693
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 696
    move-result-object v88

    .line 697
    const-string v2, "AbstractTimeUnitPastPrefix"

    .line 699
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 702
    move-result-object v89

    .line 703
    const-string v2, "AbstractTimeUnitPastSuffix"

    .line 705
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 708
    move-result-object v90

    .line 709
    const-string v2, "AbstractTimeUnitSingularName"

    .line 711
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 714
    move-result-object v91

    .line 715
    const-string v2, "AbstractTimeUnitPluralName"

    .line 717
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 720
    move-result-object v92

    .line 721
    move-object/from16 v2, v82

    .line 723
    move-object/from16 v82, v5

    .line 725
    move-object v5, v6

    .line 726
    move-object v6, v8

    .line 727
    move-object v8, v11

    .line 728
    move-object v11, v14

    .line 729
    move-object/from16 v14, v19

    .line 731
    move-object/from16 v19, v23

    .line 733
    move-object/from16 v23, v28

    .line 735
    move-object/from16 v28, v34

    .line 737
    move-object/from16 v34, v40

    .line 739
    move-object/from16 v40, v45

    .line 741
    move-object/from16 v45, v50

    .line 743
    move-object/from16 v50, v56

    .line 745
    move-object/from16 v56, v62

    .line 747
    move-object/from16 v62, v67

    .line 749
    move-object/from16 v67, v72

    .line 751
    move-object/from16 v72, v2

    .line 753
    move-object v7, v10

    .line 754
    move-object v10, v13

    .line 755
    move-object/from16 v13, v17

    .line 757
    move-object/from16 v2, v18

    .line 759
    move-object/from16 v17, v21

    .line 761
    move-object/from16 v18, v22

    .line 763
    move-object/from16 v21, v26

    .line 765
    move-object/from16 v22, v27

    .line 767
    move-object/from16 v26, v31

    .line 769
    move-object/from16 v27, v32

    .line 771
    move-object/from16 v31, v37

    .line 773
    move-object/from16 v32, v38

    .line 775
    move-object/from16 v37, v42

    .line 777
    move-object/from16 v38, v43

    .line 779
    move-object/from16 v42, v47

    .line 781
    move-object/from16 v43, v48

    .line 783
    move-object/from16 v47, v52

    .line 785
    move-object/from16 v48, v53

    .line 787
    move-object/from16 v52, v57

    .line 789
    move-object/from16 v53, v58

    .line 791
    move-object/from16 v57, v63

    .line 793
    move-object/from16 v58, v68

    .line 795
    move-object/from16 v63, v69

    .line 797
    move-object/from16 v68, v73

    .line 799
    move-object/from16 v69, v74

    .line 801
    move-object/from16 v73, v78

    .line 803
    move-object/from16 v74, v79

    .line 805
    move-object/from16 v78, v84

    .line 807
    move-object/from16 v79, v1

    .line 809
    move-object/from16 v84, v9

    .line 811
    move-object v9, v12

    .line 812
    move-object v12, v15

    .line 813
    move-object/from16 v15, v20

    .line 815
    move-object/from16 v20, v24

    .line 817
    move-object/from16 v24, v29

    .line 819
    move-object/from16 v29, v35

    .line 821
    move-object/from16 v35, v54

    .line 823
    move-object/from16 v54, v59

    .line 825
    move-object/from16 v59, v64

    .line 827
    move-object/from16 v64, v70

    .line 829
    move-object/from16 v70, v76

    .line 831
    move-object/from16 v76, v81

    .line 833
    move-object/from16 v81, v4

    .line 835
    move-object/from16 v4, v33

    .line 837
    move-object/from16 v33, v39

    .line 839
    move-object/from16 v39, v44

    .line 841
    move-object/from16 v44, v49

    .line 843
    move-object/from16 v49, v55

    .line 845
    move-object/from16 v55, v60

    .line 847
    move-object/from16 v60, v65

    .line 849
    move-object/from16 v65, v75

    .line 851
    move-object/from16 v75, v80

    .line 853
    move-object/from16 v80, v3

    .line 855
    move-object/from16 v3, v16

    .line 857
    move-object/from16 v16, v25

    .line 859
    move-object/from16 v25, v30

    .line 861
    move-object/from16 v30, v36

    .line 863
    move-object/from16 v36, v41

    .line 865
    move-object/from16 v41, v46

    .line 867
    move-object/from16 v46, v51

    .line 869
    move-object/from16 v51, v61

    .line 871
    move-object/from16 v61, v66

    .line 873
    move-object/from16 v66, v71

    .line 875
    move-object/from16 v71, v77

    .line 877
    move-object/from16 v77, v83

    .line 879
    move-object/from16 v83, v85

    .line 881
    move-object/from16 v85, v0

    .line 883
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 886
    move-result-object v0

    .line 887
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->b:[[Ljava/lang/Object;

    .line 889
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
    iput-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Lorg/ocpsoft/prettytime/TimeUnit;)Lorg/ocpsoft/prettytime/TimeFormat;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 11
    new-instance v1, Lorg/ocpsoft/prettytime/i18n/Resources_ja$JaTimeFormat;

    .line 13
    invoke-direct {v1, p0, p1}, Lorg/ocpsoft/prettytime/i18n/Resources_ja$JaTimeFormat;-><init>(Ljava/util/ResourceBundle;Lorg/ocpsoft/prettytime/TimeUnit;)V

    .line 16
    invoke-interface {v0, p1, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :cond_0
    iget-object v0, p0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->a:Ljava/util/concurrent/ConcurrentMap;

    .line 21
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lorg/ocpsoft/prettytime/TimeFormat;

    .line 27
    return-object p1
.end method

.method public getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_ja;->b:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
