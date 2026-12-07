.class public Lorg/ocpsoft/prettytime/i18n/Resources_th;
.super Ljava/util/ListResourceBundle;
.source "Resources_th.java"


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
    const-string v5, "\u0e15\u0e48\u0e2d\u0e08\u0e32\u0e01\u0e19\u0e35\u0e49"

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
    const-string v8, "\u0e01\u0e48\u0e2d\u0e19"

    .line 35
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    const-string v9, "CenturySingularName"

    .line 41
    const-string v10, "\u0e28\u0e15\u0e27\u0e23\u0e23\u0e29"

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
    const-string v14, "\u0e15\u0e48\u0e2d\u0e08\u0e32\u0e01\u0e19\u0e35\u0e49\u0e35\u0e49"

    .line 69
    filled-new-array {v13, v14}, [Ljava/lang/Object;

    .line 72
    move-result-object v13

    .line 73
    const-string v15, "DayPastPrefix"

    .line 75
    filled-new-array {v15, v3}, [Ljava/lang/Object;

    .line 78
    move-result-object v15

    .line 79
    move-object/from16 v16, v0

    .line 81
    const-string v0, "DayPastSuffix"

    .line 83
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    move-object/from16 v17, v0

    .line 89
    const-string v0, "DaySingularName"

    .line 91
    move-object/from16 v18, v2

    .line 93
    const-string v2, "\u0e27\u0e31\u0e19"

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
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 136
    move-result-object v0

    .line 137
    move-object/from16 v23, v0

    .line 139
    const-string v0, "DecadePastSuffix"

    .line 141
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 144
    move-result-object v0

    .line 145
    move-object/from16 v24, v0

    .line 147
    const-string v0, "DecadeSingularName"

    .line 149
    move-object/from16 v25, v2

    .line 151
    const-string v2, "\u0e17\u0e28\u0e27\u0e23\u0e23\u0e29"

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
    const-string v2, "HourPattern"

    .line 167
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 170
    move-result-object v2

    .line 171
    move-object/from16 v27, v0

    .line 173
    const-string v0, "HourFuturePrefix"

    .line 175
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 178
    move-result-object v0

    .line 179
    move-object/from16 v28, v0

    .line 181
    const-string v0, "HourFutureSuffix"

    .line 183
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 186
    move-result-object v0

    .line 187
    move-object/from16 v29, v0

    .line 189
    const-string v0, "HourPastPrefix"

    .line 191
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 194
    move-result-object v0

    .line 195
    move-object/from16 v30, v0

    .line 197
    const-string v0, "HourPastSuffix"

    .line 199
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 202
    move-result-object v0

    .line 203
    move-object/from16 v31, v0

    .line 205
    const-string v0, "HourSingularName"

    .line 207
    move-object/from16 v32, v2

    .line 209
    const-string v2, "\u0e0a\u0e31\u0e48\u0e27\u0e42\u0e21\u0e07"

    .line 211
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 214
    move-result-object v0

    .line 215
    move-object/from16 v33, v0

    .line 217
    const-string v0, "HourPluralName"

    .line 219
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 222
    move-result-object v0

    .line 223
    const-string v2, "JustNowPattern"

    .line 225
    move-object/from16 v34, v0

    .line 227
    const-string v0, "%u"

    .line 229
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 232
    move-result-object v0

    .line 233
    const-string v2, "JustNowFuturePrefix"

    .line 235
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 238
    move-result-object v2

    .line 239
    move-object/from16 v35, v0

    .line 241
    const-string v0, "JustNowFutureSuffix"

    .line 243
    move-object/from16 v36, v2

    .line 245
    const-string v2, "\u0e0a\u0e31\u0e48\u0e27\u0e02\u0e13\u0e30\u0e15\u0e48\u0e2d\u0e08\u0e32\u0e01\u0e19\u0e35\u0e49\u0e49\u0e35\u0e49\u0e49"

    .line 247
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 250
    move-result-object v0

    .line 251
    const-string v2, "JustNowPastPrefix"

    .line 253
    move-object/from16 v37, v0

    .line 255
    const-string v0, "\u0e0a\u0e31\u0e48\u0e27\u0e02\u0e13\u0e30\u0e01\u0e48\u0e2d\u0e19"

    .line 257
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 260
    move-result-object v0

    .line 261
    const-string v2, "JustNowPastSuffix"

    .line 263
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 266
    move-result-object v2

    .line 267
    move-object/from16 v38, v0

    .line 269
    const-string v0, "JustNowSingularName"

    .line 271
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 274
    move-result-object v0

    .line 275
    move-object/from16 v39, v0

    .line 277
    const-string v0, "JustNowPluralName"

    .line 279
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 282
    move-result-object v0

    .line 283
    move-object/from16 v40, v0

    .line 285
    const-string v0, "MillenniumPattern"

    .line 287
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 290
    move-result-object v0

    .line 291
    move-object/from16 v41, v0

    .line 293
    const-string v0, "MillenniumFuturePrefix"

    .line 295
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 298
    move-result-object v0

    .line 299
    move-object/from16 v42, v0

    .line 301
    const-string v0, "MillenniumFutureSuffix"

    .line 303
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 306
    move-result-object v0

    .line 307
    move-object/from16 v43, v0

    .line 309
    const-string v0, "MillenniumPastPrefix"

    .line 311
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 314
    move-result-object v0

    .line 315
    move-object/from16 v44, v0

    .line 317
    const-string v0, "MillenniumPastSuffix"

    .line 319
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 322
    move-result-object v0

    .line 323
    move-object/from16 v45, v0

    .line 325
    const-string v0, "MillenniumSingularName"

    .line 327
    move-object/from16 v46, v2

    .line 329
    const-string v2, "\u0e23\u0e2d\u0e1a\u0e1e\u0e31\u0e19\u0e1b\u0e35"

    .line 331
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 334
    move-result-object v0

    .line 335
    move-object/from16 v47, v0

    .line 337
    const-string v0, "MillenniumPluralName"

    .line 339
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 342
    move-result-object v0

    .line 343
    const-string v2, "MillisecondPattern"

    .line 345
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 348
    move-result-object v2

    .line 349
    move-object/from16 v48, v0

    .line 351
    const-string v0, "MillisecondFuturePrefix"

    .line 353
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 356
    move-result-object v0

    .line 357
    move-object/from16 v49, v0

    .line 359
    const-string v0, "MillisecondFutureSuffix"

    .line 361
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v50, v0

    .line 367
    const-string v0, "MillisecondPastPrefix"

    .line 369
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v51, v0

    .line 375
    const-string v0, "MillisecondPastSuffix"

    .line 377
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v52, v0

    .line 383
    const-string v0, "MillisecondSingularName"

    .line 385
    move-object/from16 v53, v2

    .line 387
    const-string v2, "\u0e2b\u0e19\u0e36\u0e48\u0e07\u0e43\u0e19\u0e1e\u0e31\u0e19\u0e02\u0e2d\u0e07\u0e27\u0e34\u0e19\u0e32\u0e17\u0e35"

    .line 389
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 392
    move-result-object v0

    .line 393
    move-object/from16 v54, v0

    .line 395
    const-string v0, "MillisecondPluralName"

    .line 397
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 400
    move-result-object v0

    .line 401
    const-string v2, "MinutePattern"

    .line 403
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 406
    move-result-object v2

    .line 407
    move-object/from16 v55, v0

    .line 409
    const-string v0, "MinuteFuturePrefix"

    .line 411
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 414
    move-result-object v0

    .line 415
    move-object/from16 v56, v0

    .line 417
    const-string v0, "MinuteFutureSuffix"

    .line 419
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 422
    move-result-object v0

    .line 423
    move-object/from16 v57, v0

    .line 425
    const-string v0, "MinutePastPrefix"

    .line 427
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 430
    move-result-object v0

    .line 431
    move-object/from16 v58, v0

    .line 433
    const-string v0, "MinutePastSuffix"

    .line 435
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 438
    move-result-object v0

    .line 439
    move-object/from16 v59, v0

    .line 441
    const-string v0, "MinuteSingularName"

    .line 443
    move-object/from16 v60, v2

    .line 445
    const-string v2, "\u0e19\u0e32\u0e17\u0e35"

    .line 447
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 450
    move-result-object v0

    .line 451
    move-object/from16 v61, v0

    .line 453
    const-string v0, "MinutePluralName"

    .line 455
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 458
    move-result-object v0

    .line 459
    const-string v2, "MonthPattern"

    .line 461
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 464
    move-result-object v2

    .line 465
    move-object/from16 v62, v0

    .line 467
    const-string v0, "MonthFuturePrefix"

    .line 469
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 472
    move-result-object v0

    .line 473
    move-object/from16 v63, v0

    .line 475
    const-string v0, "MonthFutureSuffix"

    .line 477
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 480
    move-result-object v0

    .line 481
    move-object/from16 v64, v0

    .line 483
    const-string v0, "MonthPastPrefix"

    .line 485
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 488
    move-result-object v0

    .line 489
    move-object/from16 v65, v0

    .line 491
    const-string v0, "MonthPastSuffix"

    .line 493
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    move-object/from16 v66, v0

    .line 499
    const-string v0, "MonthSingularName"

    .line 501
    move-object/from16 v67, v2

    .line 503
    const-string v2, "\u0e40\u0e14\u0e37\u0e2d\u0e19"

    .line 505
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 508
    move-result-object v0

    .line 509
    move-object/from16 v68, v0

    .line 511
    const-string v0, "MonthPluralName"

    .line 513
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v2, "SecondPattern"

    .line 519
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 522
    move-result-object v2

    .line 523
    move-object/from16 v69, v0

    .line 525
    const-string v0, "SecondFuturePrefix"

    .line 527
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 530
    move-result-object v0

    .line 531
    move-object/from16 v70, v0

    .line 533
    const-string v0, "SecondFutureSuffix"

    .line 535
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 538
    move-result-object v0

    .line 539
    move-object/from16 v71, v0

    .line 541
    const-string v0, "SecondPastPrefix"

    .line 543
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 546
    move-result-object v0

    .line 547
    move-object/from16 v72, v0

    .line 549
    const-string v0, "SecondPastSuffix"

    .line 551
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 554
    move-result-object v0

    .line 555
    move-object/from16 v73, v0

    .line 557
    const-string v0, "SecondSingularName"

    .line 559
    move-object/from16 v74, v2

    .line 561
    const-string v2, "\u0e27\u0e34\u0e19\u0e32\u0e17\u0e35"

    .line 563
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 566
    move-result-object v0

    .line 567
    move-object/from16 v75, v0

    .line 569
    const-string v0, "SecondPluralName"

    .line 571
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 574
    move-result-object v0

    .line 575
    const-string v2, "WeekPattern"

    .line 577
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 580
    move-result-object v2

    .line 581
    move-object/from16 v76, v0

    .line 583
    const-string v0, "WeekFuturePrefix"

    .line 585
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 588
    move-result-object v0

    .line 589
    move-object/from16 v77, v0

    .line 591
    const-string v0, "WeekFutureSuffix"

    .line 593
    filled-new-array {v0, v14}, [Ljava/lang/Object;

    .line 596
    move-result-object v0

    .line 597
    const-string v14, "WeekPastPrefix"

    .line 599
    filled-new-array {v14, v3}, [Ljava/lang/Object;

    .line 602
    move-result-object v14

    .line 603
    move-object/from16 v78, v0

    .line 605
    const-string v0, "WeekPastSuffix"

    .line 607
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 610
    move-result-object v0

    .line 611
    move-object/from16 v79, v0

    .line 613
    const-string v0, "WeekSingularName"

    .line 615
    move-object/from16 v80, v2

    .line 617
    const-string v2, "\u0e2d\u0e32\u0e17\u0e34\u0e15\u0e22\u0e4c"

    .line 619
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 622
    move-result-object v0

    .line 623
    move-object/from16 v81, v0

    .line 625
    const-string v0, "WeekPluralName"

    .line 627
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 630
    move-result-object v0

    .line 631
    const-string v2, "YearPattern"

    .line 633
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 636
    move-result-object v1

    .line 637
    const-string v2, "YearFuturePrefix"

    .line 639
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 642
    move-result-object v2

    .line 643
    move-object/from16 v82, v0

    .line 645
    const-string v0, "YearFutureSuffix"

    .line 647
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 650
    move-result-object v0

    .line 651
    const-string v5, "YearPastPrefix"

    .line 653
    filled-new-array {v5, v3}, [Ljava/lang/Object;

    .line 656
    move-result-object v5

    .line 657
    move-object/from16 v83, v0

    .line 659
    const-string v0, "YearPastSuffix"

    .line 661
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 664
    move-result-object v0

    .line 665
    const-string v8, "YearSingularName"

    .line 667
    move-object/from16 v84, v0

    .line 669
    const-string v0, "\u0e1b\u0e35"

    .line 671
    filled-new-array {v8, v0}, [Ljava/lang/Object;

    .line 674
    move-result-object v8

    .line 675
    move-object/from16 v85, v1

    .line 677
    const-string v1, "YearPluralName"

    .line 679
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 682
    move-result-object v0

    .line 683
    const-string v1, "AbstractTimeUnitPattern"

    .line 685
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 688
    move-result-object v86

    .line 689
    const-string v1, "AbstractTimeUnitFuturePrefix"

    .line 691
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 694
    move-result-object v87

    .line 695
    const-string v1, "AbstractTimeUnitFutureSuffix"

    .line 697
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 700
    move-result-object v88

    .line 701
    const-string v1, "AbstractTimeUnitPastPrefix"

    .line 703
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 706
    move-result-object v89

    .line 707
    const-string v1, "AbstractTimeUnitPastSuffix"

    .line 709
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 712
    move-result-object v90

    .line 713
    const-string v1, "AbstractTimeUnitSingularName"

    .line 715
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 718
    move-result-object v91

    .line 719
    const-string v1, "AbstractTimeUnitPluralName"

    .line 721
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 724
    move-result-object v92

    .line 725
    move-object/from16 v3, v82

    .line 727
    move-object/from16 v82, v5

    .line 729
    move-object v5, v6

    .line 730
    move-object v6, v7

    .line 731
    move-object v7, v9

    .line 732
    move-object v9, v11

    .line 733
    move-object v11, v13

    .line 734
    move-object/from16 v13, v17

    .line 736
    move-object/from16 v17, v21

    .line 738
    move-object/from16 v21, v26

    .line 740
    move-object/from16 v26, v30

    .line 742
    move-object/from16 v30, v35

    .line 744
    move-object/from16 v35, v39

    .line 746
    move-object/from16 v39, v43

    .line 748
    move-object/from16 v43, v48

    .line 750
    move-object/from16 v48, v52

    .line 752
    move-object/from16 v52, v56

    .line 754
    move-object/from16 v56, v61

    .line 756
    move-object/from16 v61, v65

    .line 758
    move-object/from16 v65, v74

    .line 760
    move-object/from16 v74, v78

    .line 762
    move-object/from16 v78, v3

    .line 764
    move-object/from16 v3, v84

    .line 766
    move-object/from16 v84, v8

    .line 768
    move-object v8, v10

    .line 769
    move-object v10, v12

    .line 770
    move-object v12, v15

    .line 771
    move-object/from16 v15, v20

    .line 773
    move-object/from16 v20, v24

    .line 775
    move-object/from16 v24, v28

    .line 777
    move-object/from16 v28, v33

    .line 779
    move-object/from16 v33, v38

    .line 781
    move-object/from16 v38, v42

    .line 783
    move-object/from16 v42, v47

    .line 785
    move-object/from16 v47, v51

    .line 787
    move-object/from16 v51, v60

    .line 789
    move-object/from16 v60, v64

    .line 791
    move-object/from16 v64, v69

    .line 793
    move-object/from16 v69, v73

    .line 795
    move-object/from16 v73, v77

    .line 797
    move-object/from16 v77, v81

    .line 799
    move-object/from16 v81, v83

    .line 801
    move-object/from16 v83, v3

    .line 803
    move-object/from16 v3, v16

    .line 805
    move-object/from16 v16, v25

    .line 807
    move-object/from16 v25, v29

    .line 809
    move-object/from16 v29, v34

    .line 811
    move-object/from16 v34, v46

    .line 813
    move-object/from16 v46, v50

    .line 815
    move-object/from16 v50, v55

    .line 817
    move-object/from16 v55, v59

    .line 819
    move-object/from16 v59, v63

    .line 821
    move-object/from16 v63, v68

    .line 823
    move-object/from16 v68, v72

    .line 825
    move-object/from16 v72, v80

    .line 827
    move-object/from16 v80, v2

    .line 829
    move-object/from16 v2, v18

    .line 831
    move-object/from16 v18, v22

    .line 833
    move-object/from16 v22, v27

    .line 835
    move-object/from16 v27, v31

    .line 837
    move-object/from16 v31, v36

    .line 839
    move-object/from16 v36, v40

    .line 841
    move-object/from16 v40, v44

    .line 843
    move-object/from16 v44, v53

    .line 845
    move-object/from16 v53, v57

    .line 847
    move-object/from16 v57, v62

    .line 849
    move-object/from16 v62, v66

    .line 851
    move-object/from16 v66, v70

    .line 853
    move-object/from16 v70, v75

    .line 855
    move-object/from16 v75, v14

    .line 857
    move-object/from16 v14, v19

    .line 859
    move-object/from16 v19, v23

    .line 861
    move-object/from16 v23, v32

    .line 863
    move-object/from16 v32, v37

    .line 865
    move-object/from16 v37, v41

    .line 867
    move-object/from16 v41, v45

    .line 869
    move-object/from16 v45, v49

    .line 871
    move-object/from16 v49, v54

    .line 873
    move-object/from16 v54, v58

    .line 875
    move-object/from16 v58, v67

    .line 877
    move-object/from16 v67, v71

    .line 879
    move-object/from16 v71, v76

    .line 881
    move-object/from16 v76, v79

    .line 883
    move-object/from16 v79, v85

    .line 885
    move-object/from16 v85, v0

    .line 887
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 890
    move-result-object v0

    .line 891
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_th;->a:[[Ljava/lang/Object;

    .line 893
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
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_th;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
