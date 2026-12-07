.class public Lorg/ocpsoft/prettytime/i18n/Resources_hr;
.super Ljava/util/ListResourceBundle;
.source "Resources_hr.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/impl/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;,
        Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;,
        Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrName;
    }
.end annotation


# static fields
.field private static final a:[[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 93

    .prologue
    .line 1
    const-string v0, "CenturyPattern"

    .line 3
    const-string v1, "%n %u"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    const-string v0, "CenturyFuturePrefix"

    .line 11
    const-string v3, "za "

    .line 13
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v4, "CenturyFutureSuffix"

    .line 19
    const-string v5, ""

    .line 21
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    const-string v6, "CenturyPastPrefix"

    .line 27
    filled-new-array {v6, v5}, [Ljava/lang/Object;

    .line 30
    move-result-object v6

    .line 31
    const-string v7, "CenturyPastSuffix"

    .line 33
    const-string v8, " unatrag"

    .line 35
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    const-string v8, "CenturySingularName"

    .line 41
    const-string v9, "stolje\u0107e"

    .line 43
    filled-new-array {v8, v9}, [Ljava/lang/Object;

    .line 46
    move-result-object v8

    .line 47
    const-string v9, "CenturyPluralName"

    .line 49
    const-string v10, "stolje\u0107a"

    .line 51
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 54
    move-result-object v9

    .line 55
    const-string v10, "DayPattern"

    .line 57
    filled-new-array {v10, v1}, [Ljava/lang/Object;

    .line 60
    move-result-object v10

    .line 61
    const-string v11, "DayFuturePrefix"

    .line 63
    filled-new-array {v11, v3}, [Ljava/lang/Object;

    .line 66
    move-result-object v11

    .line 67
    const-string v12, "DayFutureSuffix"

    .line 69
    filled-new-array {v12, v5}, [Ljava/lang/Object;

    .line 72
    move-result-object v12

    .line 73
    const-string v13, "DayPastPrefix"

    .line 75
    const-string v14, "prije "

    .line 77
    filled-new-array {v13, v14}, [Ljava/lang/Object;

    .line 80
    move-result-object v13

    .line 81
    const-string v15, "DayPastSuffix"

    .line 83
    filled-new-array {v15, v5}, [Ljava/lang/Object;

    .line 86
    move-result-object v15

    .line 87
    move-object/from16 v16, v0

    .line 89
    const-string v0, "DaySingularName"

    .line 91
    move-object/from16 v17, v2

    .line 93
    const-string v2, "dan"

    .line 95
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    const-string v2, "DayPluralName"

    .line 101
    move-object/from16 v18, v0

    .line 103
    const-string v0, "dana"

    .line 105
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 108
    move-result-object v0

    .line 109
    const-string v2, "DecadePattern"

    .line 111
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 114
    move-result-object v2

    .line 115
    move-object/from16 v19, v0

    .line 117
    const-string v0, "DecadeFuturePrefix"

    .line 119
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    move-object/from16 v20, v0

    .line 125
    const-string v0, "DecadeFutureSuffix"

    .line 127
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 130
    move-result-object v0

    .line 131
    move-object/from16 v21, v0

    .line 133
    const-string v0, "DecadePastPrefix"

    .line 135
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 138
    move-result-object v0

    .line 139
    move-object/from16 v22, v0

    .line 141
    const-string v0, "DecadePastSuffix"

    .line 143
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 146
    move-result-object v0

    .line 147
    move-object/from16 v23, v0

    .line 149
    const-string v0, "DecadeSingularName"

    .line 151
    move-object/from16 v24, v2

    .line 153
    const-string v2, "desetlje\u0107e"

    .line 155
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 158
    move-result-object v0

    .line 159
    const-string v2, "DecadePluralName"

    .line 161
    move-object/from16 v25, v0

    .line 163
    const-string v0, "desetlje\u0107a"

    .line 165
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 168
    move-result-object v0

    .line 169
    const-string v2, "HourPattern"

    .line 171
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 174
    move-result-object v2

    .line 175
    move-object/from16 v26, v0

    .line 177
    const-string v0, "HourFuturePrefix"

    .line 179
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 182
    move-result-object v0

    .line 183
    move-object/from16 v27, v0

    .line 185
    const-string v0, "HourFutureSuffix"

    .line 187
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v28, v0

    .line 193
    const-string v0, "HourPastPrefix"

    .line 195
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 198
    move-result-object v0

    .line 199
    move-object/from16 v29, v0

    .line 201
    const-string v0, "HourPastSuffix"

    .line 203
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 206
    move-result-object v0

    .line 207
    move-object/from16 v30, v0

    .line 209
    const-string v0, "HourSingularName"

    .line 211
    move-object/from16 v31, v2

    .line 213
    const-string v2, "sat"

    .line 215
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 218
    move-result-object v0

    .line 219
    const-string v2, "HourPluralName"

    .line 221
    move-object/from16 v32, v0

    .line 223
    const-string v0, "sati"

    .line 225
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 228
    move-result-object v0

    .line 229
    const-string v2, "JustNowPattern"

    .line 231
    move-object/from16 v33, v0

    .line 233
    const-string v0, "%u"

    .line 235
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 238
    move-result-object v0

    .line 239
    const-string v2, "JustNowFuturePrefix"

    .line 241
    move-object/from16 v34, v0

    .line 243
    const-string v0, "za nekoliko trenutaka"

    .line 245
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 248
    move-result-object v0

    .line 249
    const-string v2, "JustNowFutureSuffix"

    .line 251
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 254
    move-result-object v2

    .line 255
    move-object/from16 v35, v0

    .line 257
    const-string v0, "JustNowPastPrefix"

    .line 259
    move-object/from16 v36, v2

    .line 261
    const-string v2, "prije nekoliko trenutaka"

    .line 263
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 266
    move-result-object v0

    .line 267
    const-string v2, "JustNowPastSuffix"

    .line 269
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 272
    move-result-object v2

    .line 273
    move-object/from16 v37, v0

    .line 275
    const-string v0, "JustNowSingularName"

    .line 277
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 280
    move-result-object v0

    .line 281
    move-object/from16 v38, v0

    .line 283
    const-string v0, "JustNowPluralName"

    .line 285
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 288
    move-result-object v0

    .line 289
    move-object/from16 v39, v0

    .line 291
    const-string v0, "MillenniumPattern"

    .line 293
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 296
    move-result-object v0

    .line 297
    move-object/from16 v40, v0

    .line 299
    const-string v0, "MillenniumFuturePrefix"

    .line 301
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 304
    move-result-object v0

    .line 305
    move-object/from16 v41, v0

    .line 307
    const-string v0, "MillenniumFutureSuffix"

    .line 309
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 312
    move-result-object v0

    .line 313
    move-object/from16 v42, v0

    .line 315
    const-string v0, "MillenniumPastPrefix"

    .line 317
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 320
    move-result-object v0

    .line 321
    move-object/from16 v43, v0

    .line 323
    const-string v0, "MillenniumPastSuffix"

    .line 325
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 328
    move-result-object v0

    .line 329
    move-object/from16 v44, v0

    .line 331
    const-string v0, "MillenniumSingularName"

    .line 333
    move-object/from16 v45, v2

    .line 335
    const-string v2, "tisu\u0107lje\u0107e"

    .line 337
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 340
    move-result-object v0

    .line 341
    const-string v2, "MillenniumPluralName"

    .line 343
    move-object/from16 v46, v0

    .line 345
    const-string v0, "tisu\u0107lje\u0107a"

    .line 347
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 350
    move-result-object v0

    .line 351
    const-string v2, "MillisecondPattern"

    .line 353
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 356
    move-result-object v2

    .line 357
    move-object/from16 v47, v0

    .line 359
    const-string v0, "MillisecondFuturePrefix"

    .line 361
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v48, v0

    .line 367
    const-string v0, "MillisecondFutureSuffix"

    .line 369
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v49, v0

    .line 375
    const-string v0, "MillisecondPastPrefix"

    .line 377
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v50, v0

    .line 383
    const-string v0, "MillisecondPastSuffix"

    .line 385
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v51, v0

    .line 391
    const-string v0, "MillisecondSingularName"

    .line 393
    move-object/from16 v52, v2

    .line 395
    const-string v2, "milisekunda"

    .line 397
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 400
    move-result-object v0

    .line 401
    move-object/from16 v53, v0

    .line 403
    const-string v0, "MillisecondPluralName"

    .line 405
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 408
    move-result-object v0

    .line 409
    const-string v2, "MinutePattern"

    .line 411
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 414
    move-result-object v2

    .line 415
    move-object/from16 v54, v0

    .line 417
    const-string v0, "MinuteFuturePrefix"

    .line 419
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 422
    move-result-object v0

    .line 423
    move-object/from16 v55, v0

    .line 425
    const-string v0, "MinuteFutureSuffix"

    .line 427
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 430
    move-result-object v0

    .line 431
    move-object/from16 v56, v0

    .line 433
    const-string v0, "MinutePastPrefix"

    .line 435
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 438
    move-result-object v0

    .line 439
    move-object/from16 v57, v0

    .line 441
    const-string v0, "MinutePastSuffix"

    .line 443
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 446
    move-result-object v0

    .line 447
    move-object/from16 v58, v0

    .line 449
    const-string v0, "MinuteSingularName"

    .line 451
    move-object/from16 v59, v2

    .line 453
    const-string v2, "minuta"

    .line 455
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 458
    move-result-object v0

    .line 459
    move-object/from16 v60, v0

    .line 461
    const-string v0, "MinutePluralName"

    .line 463
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 466
    move-result-object v0

    .line 467
    const-string v2, "MonthPattern"

    .line 469
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 472
    move-result-object v2

    .line 473
    move-object/from16 v61, v0

    .line 475
    const-string v0, "MonthFuturePrefix"

    .line 477
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v62, v0

    .line 483
    const-string v0, "MonthFutureSuffix"

    .line 485
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 488
    move-result-object v0

    .line 489
    move-object/from16 v63, v0

    .line 491
    const-string v0, "MonthPastPrefix"

    .line 493
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    move-object/from16 v64, v0

    .line 499
    const-string v0, "MonthPastSuffix"

    .line 501
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 504
    move-result-object v0

    .line 505
    move-object/from16 v65, v0

    .line 507
    const-string v0, "MonthSingularName"

    .line 509
    move-object/from16 v66, v2

    .line 511
    const-string v2, "mjesec"

    .line 513
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v2, "MonthPluralName"

    .line 519
    move-object/from16 v67, v0

    .line 521
    const-string v0, "mjeseca"

    .line 523
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 526
    move-result-object v0

    .line 527
    const-string v2, "SecondPattern"

    .line 529
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 532
    move-result-object v2

    .line 533
    move-object/from16 v68, v0

    .line 535
    const-string v0, "SecondFuturePrefix"

    .line 537
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 540
    move-result-object v0

    .line 541
    move-object/from16 v69, v0

    .line 543
    const-string v0, "SecondFutureSuffix"

    .line 545
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 548
    move-result-object v0

    .line 549
    move-object/from16 v70, v0

    .line 551
    const-string v0, "SecondPastPrefix"

    .line 553
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 556
    move-result-object v0

    .line 557
    move-object/from16 v71, v0

    .line 559
    const-string v0, "SecondPastSuffix"

    .line 561
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 564
    move-result-object v0

    .line 565
    move-object/from16 v72, v0

    .line 567
    const-string v0, "SecondSingularName"

    .line 569
    move-object/from16 v73, v2

    .line 571
    const-string v2, "sekunda"

    .line 573
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 576
    move-result-object v0

    .line 577
    const-string v2, "SecondPluralName"

    .line 579
    move-object/from16 v74, v0

    .line 581
    const-string v0, "sekundi"

    .line 583
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 586
    move-result-object v0

    .line 587
    const-string v2, "WeekPattern"

    .line 589
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 592
    move-result-object v2

    .line 593
    move-object/from16 v75, v0

    .line 595
    const-string v0, "WeekFuturePrefix"

    .line 597
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v76, v0

    .line 603
    const-string v0, "WeekFutureSuffix"

    .line 605
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 608
    move-result-object v0

    .line 609
    move-object/from16 v77, v0

    .line 611
    const-string v0, "WeekPastPrefix"

    .line 613
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 616
    move-result-object v0

    .line 617
    move-object/from16 v78, v0

    .line 619
    const-string v0, "WeekPastSuffix"

    .line 621
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 624
    move-result-object v0

    .line 625
    move-object/from16 v79, v0

    .line 627
    const-string v0, "WeekSingularName"

    .line 629
    move-object/from16 v80, v2

    .line 631
    const-string v2, "tjedan"

    .line 633
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 636
    move-result-object v0

    .line 637
    const-string v2, "WeekPluralName"

    .line 639
    move-object/from16 v81, v0

    .line 641
    const-string v0, "tjedna"

    .line 643
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 646
    move-result-object v0

    .line 647
    const-string v2, "YearPattern"

    .line 649
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 652
    move-result-object v1

    .line 653
    const-string v2, "YearFuturePrefix"

    .line 655
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 658
    move-result-object v2

    .line 659
    const-string v3, "YearFutureSuffix"

    .line 661
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 664
    move-result-object v3

    .line 665
    move-object/from16 v82, v0

    .line 667
    const-string v0, "YearPastPrefix"

    .line 669
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 672
    move-result-object v0

    .line 673
    const-string v14, "YearPastSuffix"

    .line 675
    filled-new-array {v14, v5}, [Ljava/lang/Object;

    .line 678
    move-result-object v83

    .line 679
    const-string v14, "YearSingularName"

    .line 681
    move-object/from16 v84, v0

    .line 683
    const-string v0, "godina"

    .line 685
    filled-new-array {v14, v0}, [Ljava/lang/Object;

    .line 688
    move-result-object v14

    .line 689
    move-object/from16 v85, v1

    .line 691
    const-string v1, "YearPluralName"

    .line 693
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 696
    move-result-object v0

    .line 697
    const-string v1, "AbstractTimeUnitPattern"

    .line 699
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 702
    move-result-object v86

    .line 703
    const-string v1, "AbstractTimeUnitFuturePrefix"

    .line 705
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 708
    move-result-object v87

    .line 709
    const-string v1, "AbstractTimeUnitFutureSuffix"

    .line 711
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 714
    move-result-object v88

    .line 715
    const-string v1, "AbstractTimeUnitPastPrefix"

    .line 717
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 720
    move-result-object v89

    .line 721
    const-string v1, "AbstractTimeUnitPastSuffix"

    .line 723
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 726
    move-result-object v90

    .line 727
    const-string v1, "AbstractTimeUnitSingularName"

    .line 729
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 732
    move-result-object v91

    .line 733
    const-string v1, "AbstractTimeUnitPluralName"

    .line 735
    filled-new-array {v1, v5}, [Ljava/lang/Object;

    .line 738
    move-result-object v92

    .line 739
    move-object/from16 v5, v80

    .line 741
    move-object/from16 v80, v2

    .line 743
    move-object/from16 v2, v17

    .line 745
    move-object/from16 v17, v20

    .line 747
    move-object/from16 v20, v23

    .line 749
    move-object/from16 v23, v31

    .line 751
    move-object/from16 v31, v35

    .line 753
    move-object/from16 v35, v38

    .line 755
    move-object/from16 v38, v41

    .line 757
    move-object/from16 v41, v44

    .line 759
    move-object/from16 v44, v52

    .line 761
    move-object/from16 v52, v55

    .line 763
    move-object/from16 v55, v58

    .line 765
    move-object/from16 v58, v66

    .line 767
    move-object/from16 v66, v69

    .line 769
    move-object/from16 v69, v72

    .line 771
    move-object/from16 v72, v5

    .line 773
    move-object v5, v6

    .line 774
    move-object v6, v7

    .line 775
    move-object v7, v8

    .line 776
    move-object v8, v9

    .line 777
    move-object v9, v10

    .line 778
    move-object v10, v11

    .line 779
    move-object v11, v12

    .line 780
    move-object v12, v13

    .line 781
    move-object v13, v15

    .line 782
    move-object/from16 v15, v19

    .line 784
    move-object/from16 v19, v22

    .line 786
    move-object/from16 v22, v26

    .line 788
    move-object/from16 v26, v29

    .line 790
    move-object/from16 v29, v33

    .line 792
    move-object/from16 v33, v37

    .line 794
    move-object/from16 v37, v40

    .line 796
    move-object/from16 v40, v43

    .line 798
    move-object/from16 v43, v47

    .line 800
    move-object/from16 v47, v50

    .line 802
    move-object/from16 v50, v54

    .line 804
    move-object/from16 v54, v57

    .line 806
    move-object/from16 v57, v61

    .line 808
    move-object/from16 v61, v64

    .line 810
    move-object/from16 v64, v68

    .line 812
    move-object/from16 v68, v71

    .line 814
    move-object/from16 v71, v75

    .line 816
    move-object/from16 v75, v78

    .line 818
    move-object/from16 v78, v82

    .line 820
    move-object/from16 v82, v84

    .line 822
    move-object/from16 v84, v14

    .line 824
    move-object/from16 v14, v18

    .line 826
    move-object/from16 v18, v21

    .line 828
    move-object/from16 v21, v25

    .line 830
    move-object/from16 v25, v28

    .line 832
    move-object/from16 v28, v32

    .line 834
    move-object/from16 v32, v36

    .line 836
    move-object/from16 v36, v39

    .line 838
    move-object/from16 v39, v42

    .line 840
    move-object/from16 v42, v46

    .line 842
    move-object/from16 v46, v49

    .line 844
    move-object/from16 v49, v53

    .line 846
    move-object/from16 v53, v56

    .line 848
    move-object/from16 v56, v60

    .line 850
    move-object/from16 v60, v63

    .line 852
    move-object/from16 v63, v67

    .line 854
    move-object/from16 v67, v70

    .line 856
    move-object/from16 v70, v74

    .line 858
    move-object/from16 v74, v77

    .line 860
    move-object/from16 v77, v81

    .line 862
    move-object/from16 v81, v3

    .line 864
    move-object/from16 v3, v16

    .line 866
    move-object/from16 v16, v24

    .line 868
    move-object/from16 v24, v27

    .line 870
    move-object/from16 v27, v30

    .line 872
    move-object/from16 v30, v34

    .line 874
    move-object/from16 v34, v45

    .line 876
    move-object/from16 v45, v48

    .line 878
    move-object/from16 v48, v51

    .line 880
    move-object/from16 v51, v59

    .line 882
    move-object/from16 v59, v62

    .line 884
    move-object/from16 v62, v65

    .line 886
    move-object/from16 v65, v73

    .line 888
    move-object/from16 v73, v76

    .line 890
    move-object/from16 v76, v79

    .line 892
    move-object/from16 v79, v85

    .line 894
    move-object/from16 v85, v0

    .line 896
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 899
    move-result-object v0

    .line 900
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_hr;->a:[[Ljava/lang/Object;

    .line 902
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/ListResourceBundle;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Lorg/ocpsoft/prettytime/TimeUnit;)Lorg/ocpsoft/prettytime/TimeFormat;
    .locals 7

    .prologue
    .line 1
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Minute;

    .line 3
    const-wide/16 v1, 0x4

    .line 5
    const-wide v3, 0x7fffffffffffffffL

    .line 10
    const-wide/16 v5, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 16
    const-string v0, "Minute"

    .line 18
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    const-string v0, "minutu"

    .line 23
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 26
    const-string v0, "minute"

    .line 28
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 31
    const-string v0, "minuta"

    .line 33
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 36
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_0
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Hour;

    .line 43
    if-eqz v0, :cond_1

    .line 45
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 47
    const-string v0, "Hour"

    .line 49
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    const-string v0, "sat"

    .line 54
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 57
    const-string v0, "sata"

    .line 59
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 62
    const-string v0, "sati"

    .line 64
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 67
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_1
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Day;

    .line 74
    if-eqz v0, :cond_2

    .line 76
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 78
    const-string v0, "Day"

    .line 80
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    const-string v0, "dan"

    .line 85
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 88
    const-string v0, "dana"

    .line 90
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 93
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 96
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_2
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Week;

    .line 103
    if-eqz v0, :cond_3

    .line 105
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 107
    const-string v0, "Week"

    .line 109
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    const-string v0, "tjedan"

    .line 114
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 117
    const-string v0, "tjedna"

    .line 119
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 122
    const-string v0, "tjedana"

    .line 124
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 127
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 130
    move-result-object p1

    .line 131
    return-object p1

    .line 132
    :cond_3
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Month;

    .line 134
    if-eqz v0, :cond_4

    .line 136
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 138
    const-string v0, "Month"

    .line 140
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 143
    const-string v0, "mjesec"

    .line 145
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 148
    const-string v0, "mjeseca"

    .line 150
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 153
    const-string v0, "mjeseci"

    .line 155
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 158
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 161
    move-result-object p1

    .line 162
    return-object p1

    .line 163
    :cond_4
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Year;

    .line 165
    if-eqz v0, :cond_5

    .line 167
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 169
    const-string v0, "Year"

    .line 171
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 174
    const-string v0, "godinu"

    .line 176
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 179
    const-string v0, "godine"

    .line 181
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 184
    const-string v0, "godina"

    .line 186
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 189
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 192
    move-result-object p1

    .line 193
    return-object p1

    .line 194
    :cond_5
    instance-of p1, p1, Lorg/ocpsoft/prettytime/units/Millennium;

    .line 196
    if-eqz p1, :cond_6

    .line 198
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 200
    const-string v0, "Millennium"

    .line 202
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    const-string v0, "tisu\u0107lje\u0107e"

    .line 207
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 210
    const-string v0, "tisu\u0107lje\u0107a"

    .line 212
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->b(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;

    .line 215
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormatBuilder;->c(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_hr$HrTimeFormat;

    .line 218
    move-result-object p1

    .line 219
    return-object p1

    .line 220
    :cond_6
    const/4 p1, 0x0

    .line 221
    return-object p1
.end method

.method public getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_hr;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
