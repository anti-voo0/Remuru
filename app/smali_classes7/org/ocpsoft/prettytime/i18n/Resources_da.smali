.class public Lorg/ocpsoft/prettytime/i18n/Resources_da;
.super Ljava/util/ListResourceBundle;
.source "Resources_da.java"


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
    const-string v3, ""

    .line 13
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v4, "CenturyFutureSuffix"

    .line 19
    const-string v5, " fra nu"

    .line 21
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 24
    move-result-object v4

    .line 25
    const-string v6, "CenturyPastPrefix"

    .line 27
    filled-new-array {v6, v3}, [Ljava/lang/Object;

    .line 30
    move-result-object v6

    .line 31
    const-string v7, "CenturyPastSuffix"

    .line 33
    const-string v8, " siden"

    .line 35
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    const-string v9, "CenturySingularName"

    .line 41
    const-string v10, "\u00e5rhundrede"

    .line 43
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 46
    move-result-object v9

    .line 47
    const-string v10, "CenturyPluralName"

    .line 49
    const-string v11, "\u00e5rhundreder"

    .line 51
    filled-new-array {v10, v11}, [Ljava/lang/Object;

    .line 54
    move-result-object v10

    .line 55
    const-string v11, "DayPattern"

    .line 57
    filled-new-array {v11, v1}, [Ljava/lang/Object;

    .line 60
    move-result-object v11

    .line 61
    const-string v12, "DayFuturePrefix"

    .line 63
    const-string v13, "om "

    .line 65
    filled-new-array {v12, v13}, [Ljava/lang/Object;

    .line 68
    move-result-object v12

    .line 69
    const-string v14, "DayFutureSuffix"

    .line 71
    filled-new-array {v14, v3}, [Ljava/lang/Object;

    .line 74
    move-result-object v14

    .line 75
    const-string v15, "DayPastPrefix"

    .line 77
    filled-new-array {v15, v3}, [Ljava/lang/Object;

    .line 80
    move-result-object v15

    .line 81
    move-object/from16 v16, v0

    .line 83
    const-string v0, "DayPastSuffix"

    .line 85
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 88
    move-result-object v0

    .line 89
    move-object/from16 v17, v0

    .line 91
    const-string v0, "DaySingularName"

    .line 93
    move-object/from16 v18, v2

    .line 95
    const-string v2, "dag"

    .line 97
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 100
    move-result-object v0

    .line 101
    const-string v2, "DayPluralName"

    .line 103
    move-object/from16 v19, v0

    .line 105
    const-string v0, "dage"

    .line 107
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 110
    move-result-object v0

    .line 111
    const-string v2, "DecadePattern"

    .line 113
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 116
    move-result-object v2

    .line 117
    move-object/from16 v20, v0

    .line 119
    const-string v0, "DecadeFuturePrefix"

    .line 121
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 124
    move-result-object v0

    .line 125
    move-object/from16 v21, v0

    .line 127
    const-string v0, "DecadeFutureSuffix"

    .line 129
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 132
    move-result-object v0

    .line 133
    move-object/from16 v22, v0

    .line 135
    const-string v0, "DecadePastPrefix"

    .line 137
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    move-object/from16 v23, v0

    .line 143
    const-string v0, "DecadePastSuffix"

    .line 145
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 148
    move-result-object v0

    .line 149
    move-object/from16 v24, v0

    .line 151
    const-string v0, "DecadeSingularName"

    .line 153
    move-object/from16 v25, v2

    .line 155
    const-string v2, "\u00e5rti"

    .line 157
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 160
    move-result-object v0

    .line 161
    const-string v2, "DecadePluralName"

    .line 163
    move-object/from16 v26, v0

    .line 165
    const-string v0, "\u00e5rtier"

    .line 167
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 170
    move-result-object v0

    .line 171
    const-string v2, "HourPattern"

    .line 173
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 176
    move-result-object v2

    .line 177
    move-object/from16 v27, v0

    .line 179
    const-string v0, "HourFuturePrefix"

    .line 181
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 184
    move-result-object v0

    .line 185
    move-object/from16 v28, v0

    .line 187
    const-string v0, "HourFutureSuffix"

    .line 189
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 192
    move-result-object v0

    .line 193
    move-object/from16 v29, v0

    .line 195
    const-string v0, "HourPastPrefix"

    .line 197
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 200
    move-result-object v0

    .line 201
    move-object/from16 v30, v0

    .line 203
    const-string v0, "HourPastSuffix"

    .line 205
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 208
    move-result-object v0

    .line 209
    move-object/from16 v31, v0

    .line 211
    const-string v0, "HourSingularName"

    .line 213
    move-object/from16 v32, v2

    .line 215
    const-string v2, "time"

    .line 217
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 220
    move-result-object v0

    .line 221
    const-string v2, "HourPluralName"

    .line 223
    move-object/from16 v33, v0

    .line 225
    const-string v0, "timer"

    .line 227
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 230
    move-result-object v0

    .line 231
    const-string v2, "JustNowPattern"

    .line 233
    move-object/from16 v34, v0

    .line 235
    const-string v0, "%u"

    .line 237
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 240
    move-result-object v0

    .line 241
    const-string v2, "JustNowFuturePrefix"

    .line 243
    move-object/from16 v35, v0

    .line 245
    const-string v0, "straks"

    .line 247
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 250
    move-result-object v0

    .line 251
    const-string v2, "JustNowFutureSuffix"

    .line 253
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 256
    move-result-object v2

    .line 257
    move-object/from16 v36, v0

    .line 259
    const-string v0, "JustNowPastPrefix"

    .line 261
    move-object/from16 v37, v2

    .line 263
    const-string v2, "et \u00f8jeblik siden"

    .line 265
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 268
    move-result-object v0

    .line 269
    const-string v2, "JustNowPastSuffix"

    .line 271
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 274
    move-result-object v2

    .line 275
    move-object/from16 v38, v0

    .line 277
    const-string v0, "JustNowSingularName"

    .line 279
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 282
    move-result-object v0

    .line 283
    move-object/from16 v39, v0

    .line 285
    const-string v0, "JustNowPluralName"

    .line 287
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 290
    move-result-object v0

    .line 291
    move-object/from16 v40, v0

    .line 293
    const-string v0, "MillenniumPattern"

    .line 295
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 298
    move-result-object v0

    .line 299
    move-object/from16 v41, v0

    .line 301
    const-string v0, "MillenniumFuturePrefix"

    .line 303
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 306
    move-result-object v0

    .line 307
    move-object/from16 v42, v0

    .line 309
    const-string v0, "MillenniumFutureSuffix"

    .line 311
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 314
    move-result-object v0

    .line 315
    const-string v5, "MillenniumPastPrefix"

    .line 317
    filled-new-array {v5, v3}, [Ljava/lang/Object;

    .line 320
    move-result-object v5

    .line 321
    move-object/from16 v43, v0

    .line 323
    const-string v0, "MillenniumPastSuffix"

    .line 325
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 328
    move-result-object v0

    .line 329
    move-object/from16 v44, v0

    .line 331
    const-string v0, "MillenniumSingularName"

    .line 333
    move-object/from16 v45, v2

    .line 335
    const-string v2, "millennium"

    .line 337
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 340
    move-result-object v0

    .line 341
    const-string v2, "MillenniumPluralName"

    .line 343
    move-object/from16 v46, v0

    .line 345
    const-string v0, "millennier"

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
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v48, v0

    .line 367
    const-string v0, "MillisecondFutureSuffix"

    .line 369
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v49, v0

    .line 375
    const-string v0, "MillisecondPastPrefix"

    .line 377
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v50, v0

    .line 383
    const-string v0, "MillisecondPastSuffix"

    .line 385
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v51, v0

    .line 391
    const-string v0, "MillisecondSingularName"

    .line 393
    move-object/from16 v52, v2

    .line 395
    const-string v2, "millisekund"

    .line 397
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 400
    move-result-object v0

    .line 401
    const-string v2, "MillisecondPluralName"

    .line 403
    move-object/from16 v53, v0

    .line 405
    const-string v0, "millisekunder"

    .line 407
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 410
    move-result-object v0

    .line 411
    const-string v2, "MinutePattern"

    .line 413
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 416
    move-result-object v2

    .line 417
    move-object/from16 v54, v0

    .line 419
    const-string v0, "MinuteFuturePrefix"

    .line 421
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 424
    move-result-object v0

    .line 425
    move-object/from16 v55, v0

    .line 427
    const-string v0, "MinuteFutureSuffix"

    .line 429
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 432
    move-result-object v0

    .line 433
    move-object/from16 v56, v0

    .line 435
    const-string v0, "MinutePastPrefix"

    .line 437
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 440
    move-result-object v0

    .line 441
    move-object/from16 v57, v0

    .line 443
    const-string v0, "MinutePastSuffix"

    .line 445
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 448
    move-result-object v0

    .line 449
    move-object/from16 v58, v0

    .line 451
    const-string v0, "MinuteSingularName"

    .line 453
    move-object/from16 v59, v2

    .line 455
    const-string v2, "minut"

    .line 457
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 460
    move-result-object v0

    .line 461
    const-string v2, "MinutePluralName"

    .line 463
    move-object/from16 v60, v0

    .line 465
    const-string v0, "minutter"

    .line 467
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 470
    move-result-object v0

    .line 471
    const-string v2, "MonthPattern"

    .line 473
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 476
    move-result-object v2

    .line 477
    move-object/from16 v61, v0

    .line 479
    const-string v0, "MonthFuturePrefix"

    .line 481
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 484
    move-result-object v0

    .line 485
    move-object/from16 v62, v0

    .line 487
    const-string v0, "MonthFutureSuffix"

    .line 489
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 492
    move-result-object v0

    .line 493
    move-object/from16 v63, v0

    .line 495
    const-string v0, "MonthPastPrefix"

    .line 497
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 500
    move-result-object v0

    .line 501
    move-object/from16 v64, v0

    .line 503
    const-string v0, "MonthPastSuffix"

    .line 505
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 508
    move-result-object v0

    .line 509
    move-object/from16 v65, v0

    .line 511
    const-string v0, "MonthSingularName"

    .line 513
    move-object/from16 v66, v2

    .line 515
    const-string v2, "m\u00e5ned"

    .line 517
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 520
    move-result-object v0

    .line 521
    const-string v2, "MonthPluralName"

    .line 523
    move-object/from16 v67, v0

    .line 525
    const-string v0, "m\u00e5neder"

    .line 527
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 530
    move-result-object v0

    .line 531
    const-string v2, "SecondPattern"

    .line 533
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 536
    move-result-object v2

    .line 537
    move-object/from16 v68, v0

    .line 539
    const-string v0, "SecondFuturePrefix"

    .line 541
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 544
    move-result-object v0

    .line 545
    move-object/from16 v69, v0

    .line 547
    const-string v0, "SecondFutureSuffix"

    .line 549
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 552
    move-result-object v0

    .line 553
    move-object/from16 v70, v0

    .line 555
    const-string v0, "SecondPastPrefix"

    .line 557
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 560
    move-result-object v0

    .line 561
    move-object/from16 v71, v0

    .line 563
    const-string v0, "SecondPastSuffix"

    .line 565
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 568
    move-result-object v0

    .line 569
    move-object/from16 v72, v0

    .line 571
    const-string v0, "SecondSingularName"

    .line 573
    move-object/from16 v73, v2

    .line 575
    const-string v2, "sekund"

    .line 577
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 580
    move-result-object v0

    .line 581
    const-string v2, "SecondPluralName"

    .line 583
    move-object/from16 v74, v0

    .line 585
    const-string v0, "sekunder"

    .line 587
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 590
    move-result-object v0

    .line 591
    const-string v2, "WeekPattern"

    .line 593
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 596
    move-result-object v2

    .line 597
    move-object/from16 v75, v0

    .line 599
    const-string v0, "WeekFuturePrefix"

    .line 601
    filled-new-array {v0, v13}, [Ljava/lang/Object;

    .line 604
    move-result-object v0

    .line 605
    move-object/from16 v76, v0

    .line 607
    const-string v0, "WeekFutureSuffix"

    .line 609
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 612
    move-result-object v0

    .line 613
    move-object/from16 v77, v0

    .line 615
    const-string v0, "WeekPastPrefix"

    .line 617
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 620
    move-result-object v0

    .line 621
    move-object/from16 v78, v0

    .line 623
    const-string v0, "WeekPastSuffix"

    .line 625
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 628
    move-result-object v0

    .line 629
    move-object/from16 v79, v0

    .line 631
    const-string v0, "WeekSingularName"

    .line 633
    move-object/from16 v80, v2

    .line 635
    const-string v2, "uge"

    .line 637
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 640
    move-result-object v0

    .line 641
    const-string v2, "WeekPluralName"

    .line 643
    move-object/from16 v81, v0

    .line 645
    const-string v0, "uger"

    .line 647
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 650
    move-result-object v0

    .line 651
    const-string v2, "YearPattern"

    .line 653
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 656
    move-result-object v1

    .line 657
    const-string v2, "YearFuturePrefix"

    .line 659
    filled-new-array {v2, v13}, [Ljava/lang/Object;

    .line 662
    move-result-object v2

    .line 663
    const-string v13, "YearFutureSuffix"

    .line 665
    filled-new-array {v13, v3}, [Ljava/lang/Object;

    .line 668
    move-result-object v13

    .line 669
    move-object/from16 v82, v0

    .line 671
    const-string v0, "YearPastPrefix"

    .line 673
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 676
    move-result-object v0

    .line 677
    move-object/from16 v83, v0

    .line 679
    const-string v0, "YearPastSuffix"

    .line 681
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 684
    move-result-object v0

    .line 685
    const-string v8, "YearSingularName"

    .line 687
    move-object/from16 v84, v0

    .line 689
    const-string v0, "\u00e5r"

    .line 691
    filled-new-array {v8, v0}, [Ljava/lang/Object;

    .line 694
    move-result-object v8

    .line 695
    move-object/from16 v85, v1

    .line 697
    const-string v1, "YearPluralName"

    .line 699
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 702
    move-result-object v0

    .line 703
    const-string v1, "AbstractTimeUnitPattern"

    .line 705
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 708
    move-result-object v86

    .line 709
    const-string v1, "AbstractTimeUnitFuturePrefix"

    .line 711
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 714
    move-result-object v87

    .line 715
    const-string v1, "AbstractTimeUnitFutureSuffix"

    .line 717
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 720
    move-result-object v88

    .line 721
    const-string v1, "AbstractTimeUnitPastPrefix"

    .line 723
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 726
    move-result-object v89

    .line 727
    const-string v1, "AbstractTimeUnitPastSuffix"

    .line 729
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 732
    move-result-object v90

    .line 733
    const-string v1, "AbstractTimeUnitSingularName"

    .line 735
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 738
    move-result-object v91

    .line 739
    const-string v1, "AbstractTimeUnitPluralName"

    .line 741
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 744
    move-result-object v92

    .line 745
    move-object/from16 v3, v80

    .line 747
    move-object/from16 v80, v2

    .line 749
    move-object/from16 v2, v18

    .line 751
    move-object/from16 v18, v22

    .line 753
    move-object/from16 v22, v27

    .line 755
    move-object/from16 v27, v31

    .line 757
    move-object/from16 v31, v36

    .line 759
    move-object/from16 v36, v40

    .line 761
    move-object/from16 v40, v5

    .line 763
    move-object v5, v6

    .line 764
    move-object v6, v7

    .line 765
    move-object v7, v9

    .line 766
    move-object v9, v11

    .line 767
    move-object v11, v14

    .line 768
    move-object/from16 v14, v19

    .line 770
    move-object/from16 v19, v23

    .line 772
    move-object/from16 v23, v32

    .line 774
    move-object/from16 v32, v37

    .line 776
    move-object/from16 v37, v41

    .line 778
    move-object/from16 v41, v44

    .line 780
    move-object/from16 v44, v52

    .line 782
    move-object/from16 v52, v55

    .line 784
    move-object/from16 v55, v58

    .line 786
    move-object/from16 v58, v66

    .line 788
    move-object/from16 v66, v69

    .line 790
    move-object/from16 v69, v72

    .line 792
    move-object/from16 v72, v3

    .line 794
    move-object/from16 v3, v84

    .line 796
    move-object/from16 v84, v8

    .line 798
    move-object v8, v10

    .line 799
    move-object v10, v12

    .line 800
    move-object v12, v15

    .line 801
    move-object/from16 v15, v20

    .line 803
    move-object/from16 v20, v24

    .line 805
    move-object/from16 v24, v28

    .line 807
    move-object/from16 v28, v33

    .line 809
    move-object/from16 v33, v38

    .line 811
    move-object/from16 v38, v42

    .line 813
    move-object/from16 v42, v46

    .line 815
    move-object/from16 v46, v49

    .line 817
    move-object/from16 v49, v53

    .line 819
    move-object/from16 v53, v56

    .line 821
    move-object/from16 v56, v60

    .line 823
    move-object/from16 v60, v63

    .line 825
    move-object/from16 v63, v67

    .line 827
    move-object/from16 v67, v70

    .line 829
    move-object/from16 v70, v74

    .line 831
    move-object/from16 v74, v77

    .line 833
    move-object/from16 v77, v81

    .line 835
    move-object/from16 v81, v13

    .line 837
    move-object/from16 v13, v17

    .line 839
    move-object/from16 v17, v21

    .line 841
    move-object/from16 v21, v26

    .line 843
    move-object/from16 v26, v30

    .line 845
    move-object/from16 v30, v35

    .line 847
    move-object/from16 v35, v39

    .line 849
    move-object/from16 v39, v43

    .line 851
    move-object/from16 v43, v47

    .line 853
    move-object/from16 v47, v50

    .line 855
    move-object/from16 v50, v54

    .line 857
    move-object/from16 v54, v57

    .line 859
    move-object/from16 v57, v61

    .line 861
    move-object/from16 v61, v64

    .line 863
    move-object/from16 v64, v68

    .line 865
    move-object/from16 v68, v71

    .line 867
    move-object/from16 v71, v75

    .line 869
    move-object/from16 v75, v78

    .line 871
    move-object/from16 v78, v82

    .line 873
    move-object/from16 v82, v83

    .line 875
    move-object/from16 v83, v3

    .line 877
    move-object/from16 v3, v16

    .line 879
    move-object/from16 v16, v25

    .line 881
    move-object/from16 v25, v29

    .line 883
    move-object/from16 v29, v34

    .line 885
    move-object/from16 v34, v45

    .line 887
    move-object/from16 v45, v48

    .line 889
    move-object/from16 v48, v51

    .line 891
    move-object/from16 v51, v59

    .line 893
    move-object/from16 v59, v62

    .line 895
    move-object/from16 v62, v65

    .line 897
    move-object/from16 v65, v73

    .line 899
    move-object/from16 v73, v76

    .line 901
    move-object/from16 v76, v79

    .line 903
    move-object/from16 v79, v85

    .line 905
    move-object/from16 v85, v0

    .line 907
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 910
    move-result-object v0

    .line 911
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_da;->a:[[Ljava/lang/Object;

    .line 913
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
.method public getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_da;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
