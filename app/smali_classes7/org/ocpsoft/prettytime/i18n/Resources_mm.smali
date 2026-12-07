.class public Lorg/ocpsoft/prettytime/i18n/Resources_mm;
.super Ljava/util/ListResourceBundle;
.source "Resources_mm.java"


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
    const-string v3, " \u101a\u1001\u102f\u1019\u103e"

    .line 13
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v4, "CenturyFutureSuffix"

    .line 19
    const-string v5, " \u1021\u1000\u103c\u102c"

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
    const-string v9, " \u1021\u1000\u103c\u102c\u1000"

    .line 37
    filled-new-array {v8, v9}, [Ljava/lang/Object;

    .line 40
    move-result-object v8

    .line 41
    const-string v10, "CenturySingularName"

    .line 43
    const-string v11, "\u101b\u102c\u1005\u102f "

    .line 45
    filled-new-array {v10, v11}, [Ljava/lang/Object;

    .line 48
    move-result-object v10

    .line 49
    const-string v11, "CenturyPluralName"

    .line 51
    const-string v12, " \u101b\u102c\u1005\u102f "

    .line 53
    filled-new-array {v11, v12}, [Ljava/lang/Object;

    .line 56
    move-result-object v11

    .line 57
    const-string v12, "DayPattern"

    .line 59
    filled-new-array {v12, v1}, [Ljava/lang/Object;

    .line 62
    move-result-object v12

    .line 63
    const-string v13, "DayFuturePrefix"

    .line 65
    filled-new-array {v13, v3}, [Ljava/lang/Object;

    .line 68
    move-result-object v13

    .line 69
    const-string v14, "DayFutureSuffix"

    .line 71
    filled-new-array {v14, v5}, [Ljava/lang/Object;

    .line 74
    move-result-object v14

    .line 75
    const-string v15, "DayPastPrefix"

    .line 77
    filled-new-array {v15, v7}, [Ljava/lang/Object;

    .line 80
    move-result-object v15

    .line 81
    move-object/from16 v16, v0

    .line 83
    const-string v0, "DayPastSuffix"

    .line 85
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 88
    move-result-object v0

    .line 89
    move-object/from16 v17, v0

    .line 91
    const-string v0, "DaySingularName"

    .line 93
    move-object/from16 v18, v2

    .line 95
    const-string v2, "\u101b\u1000\u103a"

    .line 97
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 100
    move-result-object v0

    .line 101
    move-object/from16 v19, v0

    .line 103
    const-string v0, "DayPluralName"

    .line 105
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 108
    move-result-object v0

    .line 109
    const-string v2, "DecadePattern"

    .line 111
    move-object/from16 v20, v0

    .line 113
    const-string v0, "%u %n"

    .line 115
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 118
    move-result-object v2

    .line 119
    move-object/from16 v21, v2

    .line 121
    const-string v2, "DecadeFuturePrefix"

    .line 123
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 126
    move-result-object v2

    .line 127
    move-object/from16 v22, v2

    .line 129
    const-string v2, "DecadeFutureSuffix"

    .line 131
    move-object/from16 v23, v4

    .line 133
    const-string v4, " \u1014\u103e\u1005\u103a\u1021\u1000\u103c\u102c"

    .line 135
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 138
    move-result-object v2

    .line 139
    move-object/from16 v24, v2

    .line 141
    const-string v2, "DecadePastPrefix"

    .line 143
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 146
    move-result-object v2

    .line 147
    move-object/from16 v25, v2

    .line 149
    const-string v2, "DecadePastSuffix"

    .line 151
    move-object/from16 v26, v6

    .line 153
    const-string v6, " \u1014\u103e\u1005\u103a\u1021\u1000\u103c\u102c\u1000"

    .line 155
    filled-new-array {v2, v6}, [Ljava/lang/Object;

    .line 158
    move-result-object v2

    .line 159
    move-object/from16 v27, v2

    .line 161
    const-string v2, "DecadeSingularName"

    .line 163
    move-object/from16 v28, v8

    .line 165
    const-string v8, "\u1006\u101a\u103a\u1005\u102f\u1014\u103e\u1005\u103a"

    .line 167
    filled-new-array {v2, v8}, [Ljava/lang/Object;

    .line 170
    move-result-object v2

    .line 171
    move-object/from16 v29, v2

    .line 173
    const-string v2, "DecadePluralName"

    .line 175
    filled-new-array {v2, v8}, [Ljava/lang/Object;

    .line 178
    move-result-object v2

    .line 179
    const-string v8, "HourPattern"

    .line 181
    filled-new-array {v8, v1}, [Ljava/lang/Object;

    .line 184
    move-result-object v8

    .line 185
    move-object/from16 v30, v2

    .line 187
    const-string v2, "HourFuturePrefix"

    .line 189
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 192
    move-result-object v2

    .line 193
    move-object/from16 v31, v2

    .line 195
    const-string v2, "HourFutureSuffix"

    .line 197
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 200
    move-result-object v2

    .line 201
    move-object/from16 v32, v2

    .line 203
    const-string v2, "HourPastPrefix"

    .line 205
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 208
    move-result-object v2

    .line 209
    move-object/from16 v33, v2

    .line 211
    const-string v2, "HourPastSuffix"

    .line 213
    filled-new-array {v2, v9}, [Ljava/lang/Object;

    .line 216
    move-result-object v2

    .line 217
    move-object/from16 v34, v2

    .line 219
    const-string v2, "HourSingularName"

    .line 221
    move-object/from16 v35, v8

    .line 223
    const-string v8, "\u1014\u102c\u101b\u102e"

    .line 225
    filled-new-array {v2, v8}, [Ljava/lang/Object;

    .line 228
    move-result-object v2

    .line 229
    move-object/from16 v36, v2

    .line 231
    const-string v2, "HourPluralName"

    .line 233
    filled-new-array {v2, v8}, [Ljava/lang/Object;

    .line 236
    move-result-object v2

    .line 237
    const-string v8, "JustNowPattern"

    .line 239
    move-object/from16 v37, v2

    .line 241
    const-string v2, "%u"

    .line 243
    filled-new-array {v8, v2}, [Ljava/lang/Object;

    .line 246
    move-result-object v2

    .line 247
    const-string v8, "JustNowFuturePrefix"

    .line 249
    move-object/from16 v38, v2

    .line 251
    const-string v2, " \u1001\u1031\u1010\u1039\u1010"

    .line 253
    filled-new-array {v8, v2}, [Ljava/lang/Object;

    .line 256
    move-result-object v2

    .line 257
    const-string v8, "JustNowFutureSuffix"

    .line 259
    move-object/from16 v39, v2

    .line 261
    const-string v2, " \u1019\u1000\u103c\u102c\u1019\u102e"

    .line 263
    filled-new-array {v8, v2}, [Ljava/lang/Object;

    .line 266
    move-result-object v2

    .line 267
    const-string v8, "JustNowPastPrefix"

    .line 269
    move-object/from16 v40, v2

    .line 271
    const-string v2, " \u1021\u1001\u102f"

    .line 273
    filled-new-array {v8, v2}, [Ljava/lang/Object;

    .line 276
    move-result-object v2

    .line 277
    const-string v8, "JustNowPastSuffix"

    .line 279
    move-object/from16 v41, v2

    .line 281
    const-string v2, " \u101c\u1031\u1038\u1010\u1004\u103a"

    .line 283
    filled-new-array {v8, v2}, [Ljava/lang/Object;

    .line 286
    move-result-object v2

    .line 287
    const-string v8, "JustNowSingularName"

    .line 289
    filled-new-array {v8, v7}, [Ljava/lang/Object;

    .line 292
    move-result-object v8

    .line 293
    move-object/from16 v42, v2

    .line 295
    const-string v2, "JustNowPluralName"

    .line 297
    filled-new-array {v2, v7}, [Ljava/lang/Object;

    .line 300
    move-result-object v2

    .line 301
    move-object/from16 v43, v2

    .line 303
    const-string v2, "MillenniumPattern"

    .line 305
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 308
    move-result-object v0

    .line 309
    const-string v2, "MillenniumFuturePrefix"

    .line 311
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 314
    move-result-object v2

    .line 315
    move-object/from16 v44, v0

    .line 317
    const-string v0, "MillenniumFutureSuffix"

    .line 319
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 322
    move-result-object v0

    .line 323
    const-string v4, "MillenniumPastPrefix"

    .line 325
    filled-new-array {v4, v7}, [Ljava/lang/Object;

    .line 328
    move-result-object v4

    .line 329
    move-object/from16 v45, v0

    .line 331
    const-string v0, "MillenniumPastSuffix"

    .line 333
    filled-new-array {v0, v6}, [Ljava/lang/Object;

    .line 336
    move-result-object v0

    .line 337
    const-string v6, "MillenniumSingularName"

    .line 339
    move-object/from16 v46, v0

    .line 341
    const-string v0, "\u1011\u1031\u102c\u1004\u103a\u1005\u102f\u1014\u103e\u1005\u103a"

    .line 343
    filled-new-array {v6, v0}, [Ljava/lang/Object;

    .line 346
    move-result-object v6

    .line 347
    move-object/from16 v47, v2

    .line 349
    const-string v2, "MillenniumPluralName"

    .line 351
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 354
    move-result-object v0

    .line 355
    const-string v2, "MillisecondPattern"

    .line 357
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 360
    move-result-object v2

    .line 361
    move-object/from16 v48, v0

    .line 363
    const-string v0, "MillisecondFuturePrefix"

    .line 365
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 368
    move-result-object v0

    .line 369
    move-object/from16 v49, v0

    .line 371
    const-string v0, "MillisecondFutureSuffix"

    .line 373
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 376
    move-result-object v0

    .line 377
    move-object/from16 v50, v0

    .line 379
    const-string v0, "MillisecondPastPrefix"

    .line 381
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 384
    move-result-object v0

    .line 385
    move-object/from16 v51, v0

    .line 387
    const-string v0, "MillisecondPastSuffix"

    .line 389
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 392
    move-result-object v0

    .line 393
    move-object/from16 v52, v0

    .line 395
    const-string v0, "MillisecondSingularName"

    .line 397
    move-object/from16 v53, v2

    .line 399
    const-string v2, "\u1019\u102e\u101c\u102e\u1005\u1000\u1039\u1000\u1014\u103a\u1037"

    .line 401
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 404
    move-result-object v0

    .line 405
    move-object/from16 v54, v0

    .line 407
    const-string v0, "MillisecondPluralName"

    .line 409
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 412
    move-result-object v0

    .line 413
    const-string v2, "MinutePattern"

    .line 415
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 418
    move-result-object v2

    .line 419
    move-object/from16 v55, v0

    .line 421
    const-string v0, "MinuteFuturePrefix"

    .line 423
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 426
    move-result-object v0

    .line 427
    move-object/from16 v56, v0

    .line 429
    const-string v0, "MinuteFutureSuffix"

    .line 431
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 434
    move-result-object v0

    .line 435
    move-object/from16 v57, v0

    .line 437
    const-string v0, "MinutePastPrefix"

    .line 439
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 442
    move-result-object v0

    .line 443
    move-object/from16 v58, v0

    .line 445
    const-string v0, "MinutePastSuffix"

    .line 447
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 450
    move-result-object v0

    .line 451
    move-object/from16 v59, v0

    .line 453
    const-string v0, "MinuteSingularName"

    .line 455
    move-object/from16 v60, v2

    .line 457
    const-string v2, "\u1019\u102d\u1014\u1005\u103a"

    .line 459
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 462
    move-result-object v0

    .line 463
    move-object/from16 v61, v0

    .line 465
    const-string v0, "MinutePluralName"

    .line 467
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 470
    move-result-object v0

    .line 471
    const-string v2, "MonthPattern"

    .line 473
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 476
    move-result-object v2

    .line 477
    move-object/from16 v62, v0

    .line 479
    const-string v0, "MonthFuturePrefix"

    .line 481
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 484
    move-result-object v0

    .line 485
    move-object/from16 v63, v0

    .line 487
    const-string v0, "MonthFutureSuffix"

    .line 489
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 492
    move-result-object v0

    .line 493
    move-object/from16 v64, v0

    .line 495
    const-string v0, "MonthPastPrefix"

    .line 497
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 500
    move-result-object v0

    .line 501
    move-object/from16 v65, v0

    .line 503
    const-string v0, "MonthPastSuffix"

    .line 505
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 508
    move-result-object v0

    .line 509
    move-object/from16 v66, v0

    .line 511
    const-string v0, "MonthSingularName"

    .line 513
    move-object/from16 v67, v2

    .line 515
    const-string v2, "\u101c"

    .line 517
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 520
    move-result-object v0

    .line 521
    move-object/from16 v68, v0

    .line 523
    const-string v0, "MonthPluralName"

    .line 525
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 528
    move-result-object v0

    .line 529
    const-string v2, "SecondPattern"

    .line 531
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 534
    move-result-object v2

    .line 535
    move-object/from16 v69, v0

    .line 537
    const-string v0, "SecondFuturePrefix"

    .line 539
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 542
    move-result-object v0

    .line 543
    move-object/from16 v70, v0

    .line 545
    const-string v0, "SecondFutureSuffix"

    .line 547
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 550
    move-result-object v0

    .line 551
    move-object/from16 v71, v0

    .line 553
    const-string v0, "SecondPastPrefix"

    .line 555
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 558
    move-result-object v0

    .line 559
    move-object/from16 v72, v0

    .line 561
    const-string v0, "SecondPastSuffix"

    .line 563
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 566
    move-result-object v0

    .line 567
    move-object/from16 v73, v0

    .line 569
    const-string v0, "SecondSingularName"

    .line 571
    move-object/from16 v74, v2

    .line 573
    const-string v2, "\u1005\u1000\u1039\u1000\u1014\u103a\u1037"

    .line 575
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 578
    move-result-object v0

    .line 579
    move-object/from16 v75, v0

    .line 581
    const-string v0, "SecondPluralName"

    .line 583
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 586
    move-result-object v0

    .line 587
    const-string v2, "WeekPattern"

    .line 589
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 592
    move-result-object v2

    .line 593
    move-object/from16 v76, v0

    .line 595
    const-string v0, "WeekFuturePrefix"

    .line 597
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v77, v0

    .line 603
    const-string v0, "WeekFutureSuffix"

    .line 605
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 608
    move-result-object v0

    .line 609
    move-object/from16 v78, v0

    .line 611
    const-string v0, "WeekPastPrefix"

    .line 613
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 616
    move-result-object v0

    .line 617
    move-object/from16 v79, v0

    .line 619
    const-string v0, "WeekPastSuffix"

    .line 621
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 624
    move-result-object v0

    .line 625
    move-object/from16 v80, v0

    .line 627
    const-string v0, "WeekSingularName"

    .line 629
    move-object/from16 v81, v2

    .line 631
    const-string v2, "\u101b\u1000\u103a\u101e\u1010\u1039\u1010\u1015\u1010\u103a"

    .line 633
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 636
    move-result-object v0

    .line 637
    move-object/from16 v82, v0

    .line 639
    const-string v0, "WeekPluralName"

    .line 641
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 644
    move-result-object v0

    .line 645
    const-string v2, "YearPattern"

    .line 647
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 650
    move-result-object v1

    .line 651
    const-string v2, "YearFuturePrefix"

    .line 653
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 656
    move-result-object v2

    .line 657
    move-object/from16 v83, v0

    .line 659
    const-string v0, "YearFutureSuffix"

    .line 661
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 664
    move-result-object v0

    .line 665
    move-object/from16 v84, v0

    .line 667
    const-string v0, "YearPastPrefix"

    .line 669
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 672
    move-result-object v0

    .line 673
    move-object/from16 v85, v0

    .line 675
    const-string v0, "YearPastSuffix"

    .line 677
    filled-new-array {v0, v9}, [Ljava/lang/Object;

    .line 680
    move-result-object v0

    .line 681
    const-string v9, "YearSingularName"

    .line 683
    move-object/from16 v86, v0

    .line 685
    const-string v0, "\u1014\u103e\u1005\u103a"

    .line 687
    filled-new-array {v9, v0}, [Ljava/lang/Object;

    .line 690
    move-result-object v9

    .line 691
    move-object/from16 v87, v1

    .line 693
    const-string v1, "YearPluralName"

    .line 695
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 698
    move-result-object v0

    .line 699
    const-string v1, "AbstractTimeUnitPattern"

    .line 701
    filled-new-array {v1, v7}, [Ljava/lang/Object;

    .line 704
    move-result-object v1

    .line 705
    move-object/from16 v88, v0

    .line 707
    const-string v0, "AbstractTimeUnitFuturePrefix"

    .line 709
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 712
    move-result-object v0

    .line 713
    const-string v3, "AbstractTimeUnitFutureSuffix"

    .line 715
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 718
    move-result-object v3

    .line 719
    const-string v5, "AbstractTimeUnitPastPrefix"

    .line 721
    filled-new-array {v5, v7}, [Ljava/lang/Object;

    .line 724
    move-result-object v89

    .line 725
    const-string v5, "AbstractTimeUnitPastSuffix"

    .line 727
    filled-new-array {v5, v7}, [Ljava/lang/Object;

    .line 730
    move-result-object v90

    .line 731
    const-string v5, "AbstractTimeUnitSingularName"

    .line 733
    filled-new-array {v5, v7}, [Ljava/lang/Object;

    .line 736
    move-result-object v91

    .line 737
    const-string v5, "AbstractTimeUnitPluralName"

    .line 739
    filled-new-array {v5, v7}, [Ljava/lang/Object;

    .line 742
    move-result-object v92

    .line 743
    move-object/from16 v5, v80

    .line 745
    move-object/from16 v80, v2

    .line 747
    move-object/from16 v2, v18

    .line 749
    move-object/from16 v18, v24

    .line 751
    move-object/from16 v24, v31

    .line 753
    move-object/from16 v31, v39

    .line 755
    move-object/from16 v39, v45

    .line 757
    move-object/from16 v45, v49

    .line 759
    move-object/from16 v49, v54

    .line 761
    move-object/from16 v54, v58

    .line 763
    move-object/from16 v58, v67

    .line 765
    move-object/from16 v67, v71

    .line 767
    move-object/from16 v71, v76

    .line 769
    move-object/from16 v76, v5

    .line 771
    move-object/from16 v5, v40

    .line 773
    move-object/from16 v40, v4

    .line 775
    move-object/from16 v4, v23

    .line 777
    move-object/from16 v23, v35

    .line 779
    move-object/from16 v35, v8

    .line 781
    move-object v8, v11

    .line 782
    move-object v11, v14

    .line 783
    move-object/from16 v14, v19

    .line 785
    move-object/from16 v19, v25

    .line 787
    move-object/from16 v25, v32

    .line 789
    move-object/from16 v32, v5

    .line 791
    move-object v7, v10

    .line 792
    move-object v10, v13

    .line 793
    move-object/from16 v13, v17

    .line 795
    move-object/from16 v17, v22

    .line 797
    move-object/from16 v5, v26

    .line 799
    move-object/from16 v22, v30

    .line 801
    move-object/from16 v26, v33

    .line 803
    move-object/from16 v30, v38

    .line 805
    move-object/from16 v33, v41

    .line 807
    move-object/from16 v41, v46

    .line 809
    move-object/from16 v38, v47

    .line 811
    move-object/from16 v46, v50

    .line 813
    move-object/from16 v47, v51

    .line 815
    move-object/from16 v50, v55

    .line 817
    move-object/from16 v55, v59

    .line 819
    move-object/from16 v51, v60

    .line 821
    move-object/from16 v59, v63

    .line 823
    move-object/from16 v60, v64

    .line 825
    move-object/from16 v63, v68

    .line 827
    move-object/from16 v64, v69

    .line 829
    move-object/from16 v68, v72

    .line 831
    move-object/from16 v69, v73

    .line 833
    move-object/from16 v73, v77

    .line 835
    move-object/from16 v72, v81

    .line 837
    move-object/from16 v77, v82

    .line 839
    move-object/from16 v81, v84

    .line 841
    move-object/from16 v82, v85

    .line 843
    move-object/from16 v85, v88

    .line 845
    move-object/from16 v88, v3

    .line 847
    move-object/from16 v84, v9

    .line 849
    move-object v9, v12

    .line 850
    move-object v12, v15

    .line 851
    move-object/from16 v3, v16

    .line 853
    move-object/from16 v15, v20

    .line 855
    move-object/from16 v16, v21

    .line 857
    move-object/from16 v20, v27

    .line 859
    move-object/from16 v21, v29

    .line 861
    move-object/from16 v27, v34

    .line 863
    move-object/from16 v29, v37

    .line 865
    move-object/from16 v34, v42

    .line 867
    move-object/from16 v37, v44

    .line 869
    move-object/from16 v44, v53

    .line 871
    move-object/from16 v53, v57

    .line 873
    move-object/from16 v57, v62

    .line 875
    move-object/from16 v62, v66

    .line 877
    move-object/from16 v66, v70

    .line 879
    move-object/from16 v70, v75

    .line 881
    move-object/from16 v75, v79

    .line 883
    move-object/from16 v79, v87

    .line 885
    move-object/from16 v87, v0

    .line 887
    move-object/from16 v42, v6

    .line 889
    move-object/from16 v6, v28

    .line 891
    move-object/from16 v28, v36

    .line 893
    move-object/from16 v36, v43

    .line 895
    move-object/from16 v43, v48

    .line 897
    move-object/from16 v48, v52

    .line 899
    move-object/from16 v52, v56

    .line 901
    move-object/from16 v56, v61

    .line 903
    move-object/from16 v61, v65

    .line 905
    move-object/from16 v65, v74

    .line 907
    move-object/from16 v74, v78

    .line 909
    move-object/from16 v78, v83

    .line 911
    move-object/from16 v83, v86

    .line 913
    move-object/from16 v86, v1

    .line 915
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 918
    move-result-object v0

    .line 919
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_mm;->a:[[Ljava/lang/Object;

    .line 921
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
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_mm;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
