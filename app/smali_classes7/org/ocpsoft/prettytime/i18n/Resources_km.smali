.class public Lorg/ocpsoft/prettytime/i18n/Resources_km;
.super Ljava/util/ListResourceBundle;
.source "Resources_km.java"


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
    const-string v5, " \u1796\u17b8\u17a5\u17a1\u17bc\u179c\u1793\u17c1\u17c7"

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
    const-string v8, " \u1798\u17bb\u1793"

    .line 35
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    const-string v9, "CenturySingularName"

    .line 41
    const-string v10, "\u179f\u178f\u179c\u178f\u17d2\u179f"

    .line 43
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 46
    move-result-object v9

    .line 47
    const-string v11, "CenturyPluralName"

    .line 49
    filled-new-array {v11, v10}, [Ljava/lang/Object;

    .line 52
    move-result-object v10

    .line 53
    const-string v11, "DayPattern"

    .line 55
    filled-new-array {v11, v1}, [Ljava/lang/Object;

    .line 58
    move-result-object v11

    .line 59
    const-string v12, "DayFuturePrefix"

    .line 61
    filled-new-array {v12, v3}, [Ljava/lang/Object;

    .line 64
    move-result-object v12

    .line 65
    const-string v13, "DayFutureSuffix"

    .line 67
    filled-new-array {v13, v5}, [Ljava/lang/Object;

    .line 70
    move-result-object v13

    .line 71
    const-string v14, "DayPastPrefix"

    .line 73
    filled-new-array {v14, v3}, [Ljava/lang/Object;

    .line 76
    move-result-object v14

    .line 77
    const-string v15, "DayPastSuffix"

    .line 79
    filled-new-array {v15, v8}, [Ljava/lang/Object;

    .line 82
    move-result-object v15

    .line 83
    move-object/from16 v16, v0

    .line 85
    const-string v0, "DaySingularName"

    .line 87
    move-object/from16 v17, v2

    .line 89
    const-string v2, "\u1790\u17d2\u1784\u17c3"

    .line 91
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    move-object/from16 v18, v0

    .line 97
    const-string v0, "DayPluralName"

    .line 99
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 102
    move-result-object v0

    .line 103
    const-string v2, "DecadePattern"

    .line 105
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 108
    move-result-object v2

    .line 109
    move-object/from16 v19, v0

    .line 111
    const-string v0, "DecadeFuturePrefix"

    .line 113
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    move-object/from16 v20, v0

    .line 119
    const-string v0, "DecadeFutureSuffix"

    .line 121
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 124
    move-result-object v0

    .line 125
    move-object/from16 v21, v0

    .line 127
    const-string v0, "DecadePastPrefix"

    .line 129
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 132
    move-result-object v0

    .line 133
    move-object/from16 v22, v0

    .line 135
    const-string v0, "DecadePastSuffix"

    .line 137
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    move-object/from16 v23, v0

    .line 143
    const-string v0, "DecadeSingularName"

    .line 145
    move-object/from16 v24, v2

    .line 147
    const-string v2, "\u1791\u179f\u179c\u178f\u17d2\u179f\u179a\u17cd"

    .line 149
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 152
    move-result-object v0

    .line 153
    move-object/from16 v25, v0

    .line 155
    const-string v0, "DecadePluralName"

    .line 157
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 160
    move-result-object v0

    .line 161
    const-string v2, "HourPattern"

    .line 163
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 166
    move-result-object v2

    .line 167
    move-object/from16 v26, v0

    .line 169
    const-string v0, "HourFuturePrefix"

    .line 171
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 174
    move-result-object v0

    .line 175
    move-object/from16 v27, v0

    .line 177
    const-string v0, "HourFutureSuffix"

    .line 179
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 182
    move-result-object v0

    .line 183
    move-object/from16 v28, v0

    .line 185
    const-string v0, "HourPastPrefix"

    .line 187
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v29, v0

    .line 193
    const-string v0, "HourPastSuffix"

    .line 195
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 198
    move-result-object v0

    .line 199
    move-object/from16 v30, v0

    .line 201
    const-string v0, "HourSingularName"

    .line 203
    move-object/from16 v31, v2

    .line 205
    const-string v2, "\u1798\u17c9\u17c4\u1784"

    .line 207
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 210
    move-result-object v0

    .line 211
    move-object/from16 v32, v0

    .line 213
    const-string v0, "HourPluralName"

    .line 215
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 218
    move-result-object v0

    .line 219
    const-string v2, "JustNowPattern"

    .line 221
    move-object/from16 v33, v0

    .line 223
    const-string v0, "%u"

    .line 225
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 228
    move-result-object v0

    .line 229
    const-string v2, "JustNowFuturePrefix"

    .line 231
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 234
    move-result-object v2

    .line 235
    move-object/from16 v34, v0

    .line 237
    const-string v0, "JustNowFutureSuffix"

    .line 239
    move-object/from16 v35, v2

    .line 241
    const-string v2, "\u1794\u1793\u17d2\u178f\u17b7\u1785\u178f\u17b7\u1785\u1793\u17c1\u17c7"

    .line 243
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 246
    move-result-object v0

    .line 247
    const-string v2, "JustNowPastPrefix"

    .line 249
    move-object/from16 v36, v0

    .line 251
    const-string v0, "\u1798\u17bb\u1793\u1793\u17c1\u17c7\u1794\u1793\u17d2\u178f\u17b7\u1785"

    .line 253
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 256
    move-result-object v0

    .line 257
    const-string v2, "JustNowPastSuffix"

    .line 259
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 262
    move-result-object v2

    .line 263
    move-object/from16 v37, v0

    .line 265
    const-string v0, "JustNowSingularName"

    .line 267
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 270
    move-result-object v0

    .line 271
    move-object/from16 v38, v0

    .line 273
    const-string v0, "JustNowPluralName"

    .line 275
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 278
    move-result-object v0

    .line 279
    move-object/from16 v39, v0

    .line 281
    const-string v0, "MillenniumPattern"

    .line 283
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 286
    move-result-object v0

    .line 287
    move-object/from16 v40, v0

    .line 289
    const-string v0, "MillenniumFuturePrefix"

    .line 291
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 294
    move-result-object v0

    .line 295
    move-object/from16 v41, v0

    .line 297
    const-string v0, "MillenniumFutureSuffix"

    .line 299
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 302
    move-result-object v0

    .line 303
    move-object/from16 v42, v0

    .line 305
    const-string v0, "MillenniumPastPrefix"

    .line 307
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 310
    move-result-object v0

    .line 311
    move-object/from16 v43, v0

    .line 313
    const-string v0, "MillenniumPastSuffix"

    .line 315
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 318
    move-result-object v0

    .line 319
    move-object/from16 v44, v0

    .line 321
    const-string v0, "MillenniumSingularName"

    .line 323
    move-object/from16 v45, v2

    .line 325
    const-string v2, "\u179f\u17a0\u179f\u17d2\u179f\u179c\u178f\u17d2\u179f\u17cd"

    .line 327
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 330
    move-result-object v0

    .line 331
    move-object/from16 v46, v0

    .line 333
    const-string v0, "MillenniumPluralName"

    .line 335
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 338
    move-result-object v0

    .line 339
    const-string v2, "MillisecondPattern"

    .line 341
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 344
    move-result-object v2

    .line 345
    move-object/from16 v47, v0

    .line 347
    const-string v0, "MillisecondFuturePrefix"

    .line 349
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 352
    move-result-object v0

    .line 353
    move-object/from16 v48, v0

    .line 355
    const-string v0, "MillisecondFutureSuffix"

    .line 357
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 360
    move-result-object v0

    .line 361
    move-object/from16 v49, v0

    .line 363
    const-string v0, "MillisecondPastPrefix"

    .line 365
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 368
    move-result-object v0

    .line 369
    move-object/from16 v50, v0

    .line 371
    const-string v0, "MillisecondPastSuffix"

    .line 373
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 376
    move-result-object v0

    .line 377
    move-object/from16 v51, v0

    .line 379
    const-string v0, "MillisecondSingularName"

    .line 381
    move-object/from16 v52, v2

    .line 383
    const-string v2, "\u1798\u17b8\u179b\u17b8\u179c\u17b7\u1793\u17b6\u1791\u17b8\u200b"

    .line 385
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v53, v0

    .line 391
    const-string v0, "MillisecondPluralName"

    .line 393
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 396
    move-result-object v0

    .line 397
    const-string v2, "MinutePattern"

    .line 399
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 402
    move-result-object v2

    .line 403
    move-object/from16 v54, v0

    .line 405
    const-string v0, "MinuteFuturePrefix"

    .line 407
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 410
    move-result-object v0

    .line 411
    move-object/from16 v55, v0

    .line 413
    const-string v0, "MinuteFutureSuffix"

    .line 415
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 418
    move-result-object v0

    .line 419
    move-object/from16 v56, v0

    .line 421
    const-string v0, "MinutePastPrefix"

    .line 423
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 426
    move-result-object v0

    .line 427
    move-object/from16 v57, v0

    .line 429
    const-string v0, "MinutePastSuffix"

    .line 431
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 434
    move-result-object v0

    .line 435
    move-object/from16 v58, v0

    .line 437
    const-string v0, "MinuteSingularName"

    .line 439
    move-object/from16 v59, v2

    .line 441
    const-string v2, "\u1793\u17b6\u1791\u17b8"

    .line 443
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 446
    move-result-object v0

    .line 447
    move-object/from16 v60, v0

    .line 449
    const-string v0, "MinutePluralName"

    .line 451
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 454
    move-result-object v0

    .line 455
    const-string v2, "MonthPattern"

    .line 457
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 460
    move-result-object v2

    .line 461
    move-object/from16 v61, v0

    .line 463
    const-string v0, "MonthFuturePrefix"

    .line 465
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 468
    move-result-object v0

    .line 469
    move-object/from16 v62, v0

    .line 471
    const-string v0, "MonthFutureSuffix"

    .line 473
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 476
    move-result-object v0

    .line 477
    move-object/from16 v63, v0

    .line 479
    const-string v0, "MonthPastPrefix"

    .line 481
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 484
    move-result-object v0

    .line 485
    move-object/from16 v64, v0

    .line 487
    const-string v0, "MonthPastSuffix"

    .line 489
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 492
    move-result-object v0

    .line 493
    move-object/from16 v65, v0

    .line 495
    const-string v0, "MonthSingularName"

    .line 497
    move-object/from16 v66, v2

    .line 499
    const-string v2, "\u1781\u17c2"

    .line 501
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 504
    move-result-object v0

    .line 505
    move-object/from16 v67, v0

    .line 507
    const-string v0, "MonthPluralName"

    .line 509
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 512
    move-result-object v0

    .line 513
    const-string v2, "SecondPattern"

    .line 515
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 518
    move-result-object v2

    .line 519
    move-object/from16 v68, v0

    .line 521
    const-string v0, "SecondFuturePrefix"

    .line 523
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 526
    move-result-object v0

    .line 527
    move-object/from16 v69, v0

    .line 529
    const-string v0, "SecondFutureSuffix"

    .line 531
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 534
    move-result-object v0

    .line 535
    move-object/from16 v70, v0

    .line 537
    const-string v0, "SecondPastPrefix"

    .line 539
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 542
    move-result-object v0

    .line 543
    move-object/from16 v71, v0

    .line 545
    const-string v0, "SecondPastSuffix"

    .line 547
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 550
    move-result-object v0

    .line 551
    move-object/from16 v72, v0

    .line 553
    const-string v0, "SecondSingularName"

    .line 555
    move-object/from16 v73, v2

    .line 557
    const-string v2, "\u179c\u17b7\u1793\u17b6\u1791\u17b8"

    .line 559
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 562
    move-result-object v0

    .line 563
    move-object/from16 v74, v0

    .line 565
    const-string v0, "SecondPluralName"

    .line 567
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 570
    move-result-object v0

    .line 571
    const-string v2, "WeekPattern"

    .line 573
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 576
    move-result-object v2

    .line 577
    move-object/from16 v75, v0

    .line 579
    const-string v0, "WeekFuturePrefix"

    .line 581
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 584
    move-result-object v0

    .line 585
    move-object/from16 v76, v0

    .line 587
    const-string v0, "WeekFutureSuffix"

    .line 589
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 592
    move-result-object v0

    .line 593
    move-object/from16 v77, v0

    .line 595
    const-string v0, "WeekPastPrefix"

    .line 597
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v78, v0

    .line 603
    const-string v0, "WeekPastSuffix"

    .line 605
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 608
    move-result-object v0

    .line 609
    move-object/from16 v79, v0

    .line 611
    const-string v0, "WeekSingularName"

    .line 613
    move-object/from16 v80, v2

    .line 615
    const-string v2, "\u179f\u1794\u17d2\u178f\u17b6\u17a0\u17cd"

    .line 617
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 620
    move-result-object v0

    .line 621
    move-object/from16 v81, v0

    .line 623
    const-string v0, "WeekPluralName"

    .line 625
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 628
    move-result-object v0

    .line 629
    const-string v2, "YearPattern"

    .line 631
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 634
    move-result-object v1

    .line 635
    const-string v2, "YearFuturePrefix"

    .line 637
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 640
    move-result-object v2

    .line 641
    move-object/from16 v82, v0

    .line 643
    const-string v0, "YearFutureSuffix"

    .line 645
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 648
    move-result-object v0

    .line 649
    const-string v5, "YearPastPrefix"

    .line 651
    filled-new-array {v5, v3}, [Ljava/lang/Object;

    .line 654
    move-result-object v5

    .line 655
    move-object/from16 v83, v0

    .line 657
    const-string v0, "YearPastSuffix"

    .line 659
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 662
    move-result-object v0

    .line 663
    const-string v8, "YearSingularName"

    .line 665
    move-object/from16 v84, v0

    .line 667
    const-string v0, "\u1786\u17d2\u1793\u17b6\u17c6"

    .line 669
    filled-new-array {v8, v0}, [Ljava/lang/Object;

    .line 672
    move-result-object v8

    .line 673
    move-object/from16 v85, v1

    .line 675
    const-string v1, "YearPluralName"

    .line 677
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 680
    move-result-object v0

    .line 681
    const-string v1, "AbstractTimeUnitPattern"

    .line 683
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 686
    move-result-object v86

    .line 687
    const-string v1, "AbstractTimeUnitFuturePrefix"

    .line 689
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 692
    move-result-object v87

    .line 693
    const-string v1, "AbstractTimeUnitFutureSuffix"

    .line 695
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 698
    move-result-object v88

    .line 699
    const-string v1, "AbstractTimeUnitPastPrefix"

    .line 701
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 704
    move-result-object v89

    .line 705
    const-string v1, "AbstractTimeUnitPastSuffix"

    .line 707
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 710
    move-result-object v90

    .line 711
    const-string v1, "AbstractTimeUnitSingularName"

    .line 713
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 716
    move-result-object v91

    .line 717
    const-string v1, "AbstractTimeUnitPluralName"

    .line 719
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 722
    move-result-object v92

    .line 723
    move-object/from16 v3, v80

    .line 725
    move-object/from16 v80, v2

    .line 727
    move-object/from16 v2, v17

    .line 729
    move-object/from16 v17, v20

    .line 731
    move-object/from16 v20, v23

    .line 733
    move-object/from16 v23, v31

    .line 735
    move-object/from16 v31, v35

    .line 737
    move-object/from16 v35, v38

    .line 739
    move-object/from16 v38, v41

    .line 741
    move-object/from16 v41, v44

    .line 743
    move-object/from16 v44, v52

    .line 745
    move-object/from16 v52, v55

    .line 747
    move-object/from16 v55, v58

    .line 749
    move-object/from16 v58, v66

    .line 751
    move-object/from16 v66, v69

    .line 753
    move-object/from16 v69, v72

    .line 755
    move-object/from16 v72, v3

    .line 757
    move-object/from16 v3, v82

    .line 759
    move-object/from16 v82, v5

    .line 761
    move-object v5, v6

    .line 762
    move-object v6, v7

    .line 763
    move-object v7, v9

    .line 764
    move-object v9, v11

    .line 765
    move-object v11, v13

    .line 766
    move-object v13, v15

    .line 767
    move-object/from16 v15, v19

    .line 769
    move-object/from16 v19, v22

    .line 771
    move-object/from16 v22, v26

    .line 773
    move-object/from16 v26, v29

    .line 775
    move-object/from16 v29, v33

    .line 777
    move-object/from16 v33, v37

    .line 779
    move-object/from16 v37, v40

    .line 781
    move-object/from16 v40, v43

    .line 783
    move-object/from16 v43, v47

    .line 785
    move-object/from16 v47, v50

    .line 787
    move-object/from16 v50, v54

    .line 789
    move-object/from16 v54, v57

    .line 791
    move-object/from16 v57, v61

    .line 793
    move-object/from16 v61, v64

    .line 795
    move-object/from16 v64, v68

    .line 797
    move-object/from16 v68, v71

    .line 799
    move-object/from16 v71, v75

    .line 801
    move-object/from16 v75, v78

    .line 803
    move-object/from16 v78, v3

    .line 805
    move-object/from16 v3, v84

    .line 807
    move-object/from16 v84, v8

    .line 809
    move-object v8, v10

    .line 810
    move-object v10, v12

    .line 811
    move-object v12, v14

    .line 812
    move-object/from16 v14, v18

    .line 814
    move-object/from16 v18, v21

    .line 816
    move-object/from16 v21, v25

    .line 818
    move-object/from16 v25, v28

    .line 820
    move-object/from16 v28, v32

    .line 822
    move-object/from16 v32, v36

    .line 824
    move-object/from16 v36, v39

    .line 826
    move-object/from16 v39, v42

    .line 828
    move-object/from16 v42, v46

    .line 830
    move-object/from16 v46, v49

    .line 832
    move-object/from16 v49, v53

    .line 834
    move-object/from16 v53, v56

    .line 836
    move-object/from16 v56, v60

    .line 838
    move-object/from16 v60, v63

    .line 840
    move-object/from16 v63, v67

    .line 842
    move-object/from16 v67, v70

    .line 844
    move-object/from16 v70, v74

    .line 846
    move-object/from16 v74, v77

    .line 848
    move-object/from16 v77, v81

    .line 850
    move-object/from16 v81, v83

    .line 852
    move-object/from16 v83, v3

    .line 854
    move-object/from16 v3, v16

    .line 856
    move-object/from16 v16, v24

    .line 858
    move-object/from16 v24, v27

    .line 860
    move-object/from16 v27, v30

    .line 862
    move-object/from16 v30, v34

    .line 864
    move-object/from16 v34, v45

    .line 866
    move-object/from16 v45, v48

    .line 868
    move-object/from16 v48, v51

    .line 870
    move-object/from16 v51, v59

    .line 872
    move-object/from16 v59, v62

    .line 874
    move-object/from16 v62, v65

    .line 876
    move-object/from16 v65, v73

    .line 878
    move-object/from16 v73, v76

    .line 880
    move-object/from16 v76, v79

    .line 882
    move-object/from16 v79, v85

    .line 884
    move-object/from16 v85, v0

    .line 886
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 889
    move-result-object v0

    .line 890
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_km;->a:[[Ljava/lang/Object;

    .line 892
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
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_km;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
