.class public Lorg/ocpsoft/prettytime/i18n/Resources_hi;
.super Ljava/util/ListResourceBundle;
.source "Resources_hi.java"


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
    const-string v5, " \u092c\u093e\u0926"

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
    const-string v8, " \u092a\u0939\u0932\u0947"

    .line 35
    filled-new-array {v7, v8}, [Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    const-string v9, "CenturySingularName"

    .line 41
    const-string v10, "\u0938\u0926\u0940"

    .line 43
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 46
    move-result-object v9

    .line 47
    const-string v10, "CenturyPluralName"

    .line 49
    const-string v11, "\u0938\u0926\u093f\u092f\u094b\u0902"

    .line 51
    filled-new-array {v10, v11}, [Ljava/lang/Object;

    .line 54
    move-result-object v10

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
    const-string v2, "\u0926\u093f\u0928"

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
    const-string v2, "\u0926\u0936\u0915"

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
    const-string v2, "\u0918\u0902\u091f\u093e"

    .line 211
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 214
    move-result-object v0

    .line 215
    const-string v2, "HourPluralName"

    .line 217
    move-object/from16 v33, v0

    .line 219
    const-string v0, "\u0918\u0902\u091f\u0947"

    .line 221
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 224
    move-result-object v0

    .line 225
    const-string v2, "JustNowPattern"

    .line 227
    move-object/from16 v34, v0

    .line 229
    const-string v0, "%u"

    .line 231
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 234
    move-result-object v0

    .line 235
    const-string v2, "JustNowFuturePrefix"

    .line 237
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 240
    move-result-object v2

    .line 241
    move-object/from16 v35, v0

    .line 243
    const-string v0, "JustNowFutureSuffix"

    .line 245
    move-object/from16 v36, v2

    .line 247
    const-string v2, "\u0905\u092d\u0940"

    .line 249
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 252
    move-result-object v0

    .line 253
    move-object/from16 v37, v0

    .line 255
    const-string v0, "JustNowPastPrefix"

    .line 257
    filled-new-array {v0, v2}, [Ljava/lang/Object;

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
    const-string v2, "\u0938\u0939\u0938\u094d\u0930\u093e\u092c\u094d\u0926\u0940"

    .line 331
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 334
    move-result-object v0

    .line 335
    const-string v2, "MillenniumPluralName"

    .line 337
    filled-new-array {v2, v11}, [Ljava/lang/Object;

    .line 340
    move-result-object v2

    .line 341
    const-string v11, "MillisecondPattern"

    .line 343
    filled-new-array {v11, v1}, [Ljava/lang/Object;

    .line 346
    move-result-object v11

    .line 347
    move-object/from16 v47, v0

    .line 349
    const-string v0, "MillisecondFuturePrefix"

    .line 351
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 354
    move-result-object v0

    .line 355
    move-object/from16 v48, v0

    .line 357
    const-string v0, "MillisecondFutureSuffix"

    .line 359
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 362
    move-result-object v0

    .line 363
    move-object/from16 v49, v0

    .line 365
    const-string v0, "MillisecondPastPrefix"

    .line 367
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 370
    move-result-object v0

    .line 371
    move-object/from16 v50, v0

    .line 373
    const-string v0, "MillisecondPastSuffix"

    .line 375
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 378
    move-result-object v0

    .line 379
    move-object/from16 v51, v0

    .line 381
    const-string v0, "MillisecondSingularName"

    .line 383
    move-object/from16 v52, v2

    .line 385
    const-string v2, "\u092e\u093f\u0932\u0940\u0938\u0947\u0915\u0902\u0921"

    .line 387
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 390
    move-result-object v0

    .line 391
    move-object/from16 v53, v0

    .line 393
    const-string v0, "MillisecondPluralName"

    .line 395
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 398
    move-result-object v0

    .line 399
    const-string v2, "MinutePattern"

    .line 401
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 404
    move-result-object v2

    .line 405
    move-object/from16 v54, v0

    .line 407
    const-string v0, "MinuteFuturePrefix"

    .line 409
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 412
    move-result-object v0

    .line 413
    move-object/from16 v55, v0

    .line 415
    const-string v0, "MinuteFutureSuffix"

    .line 417
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 420
    move-result-object v0

    .line 421
    move-object/from16 v56, v0

    .line 423
    const-string v0, "MinutePastPrefix"

    .line 425
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 428
    move-result-object v0

    .line 429
    move-object/from16 v57, v0

    .line 431
    const-string v0, "MinutePastSuffix"

    .line 433
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 436
    move-result-object v0

    .line 437
    move-object/from16 v58, v0

    .line 439
    const-string v0, "MinuteSingularName"

    .line 441
    move-object/from16 v59, v2

    .line 443
    const-string v2, "\u092e\u093f\u0928\u091f"

    .line 445
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 448
    move-result-object v0

    .line 449
    move-object/from16 v60, v0

    .line 451
    const-string v0, "MinutePluralName"

    .line 453
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 456
    move-result-object v0

    .line 457
    const-string v2, "MonthPattern"

    .line 459
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 462
    move-result-object v2

    .line 463
    move-object/from16 v61, v0

    .line 465
    const-string v0, "MonthFuturePrefix"

    .line 467
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 470
    move-result-object v0

    .line 471
    move-object/from16 v62, v0

    .line 473
    const-string v0, "MonthFutureSuffix"

    .line 475
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 478
    move-result-object v0

    .line 479
    move-object/from16 v63, v0

    .line 481
    const-string v0, "MonthPastPrefix"

    .line 483
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 486
    move-result-object v0

    .line 487
    move-object/from16 v64, v0

    .line 489
    const-string v0, "MonthPastSuffix"

    .line 491
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 494
    move-result-object v0

    .line 495
    move-object/from16 v65, v0

    .line 497
    const-string v0, "MonthSingularName"

    .line 499
    move-object/from16 v66, v2

    .line 501
    const-string v2, "\u092e\u0939\u0940\u0928\u093e"

    .line 503
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 506
    move-result-object v0

    .line 507
    const-string v2, "MonthPluralName"

    .line 509
    move-object/from16 v67, v0

    .line 511
    const-string v0, "\u092e\u0939\u0940\u0928\u0947"

    .line 513
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v2, "SecondPattern"

    .line 519
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 522
    move-result-object v2

    .line 523
    move-object/from16 v68, v0

    .line 525
    const-string v0, "SecondFuturePrefix"

    .line 527
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 530
    move-result-object v0

    .line 531
    move-object/from16 v69, v0

    .line 533
    const-string v0, "SecondFutureSuffix"

    .line 535
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 538
    move-result-object v0

    .line 539
    move-object/from16 v70, v0

    .line 541
    const-string v0, "SecondPastPrefix"

    .line 543
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 546
    move-result-object v0

    .line 547
    move-object/from16 v71, v0

    .line 549
    const-string v0, "SecondPastSuffix"

    .line 551
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 554
    move-result-object v0

    .line 555
    move-object/from16 v72, v0

    .line 557
    const-string v0, "SecondSingularName"

    .line 559
    move-object/from16 v73, v2

    .line 561
    const-string v2, "\u0938\u0947\u0915\u0923\u094d\u0921"

    .line 563
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 566
    move-result-object v0

    .line 567
    const-string v2, "SecondPluralName"

    .line 569
    move-object/from16 v74, v0

    .line 571
    const-string v0, "\u0938\u0947\u0915\u0902\u0921\u094d\u0938"

    .line 573
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 576
    move-result-object v0

    .line 577
    const-string v2, "WeekPattern"

    .line 579
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 582
    move-result-object v2

    .line 583
    move-object/from16 v75, v0

    .line 585
    const-string v0, "WeekFuturePrefix"

    .line 587
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 590
    move-result-object v0

    .line 591
    move-object/from16 v76, v0

    .line 593
    const-string v0, "WeekFutureSuffix"

    .line 595
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 598
    move-result-object v0

    .line 599
    move-object/from16 v77, v0

    .line 601
    const-string v0, "WeekPastPrefix"

    .line 603
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 606
    move-result-object v0

    .line 607
    move-object/from16 v78, v0

    .line 609
    const-string v0, "WeekPastSuffix"

    .line 611
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 614
    move-result-object v0

    .line 615
    move-object/from16 v79, v0

    .line 617
    const-string v0, "WeekSingularName"

    .line 619
    move-object/from16 v80, v2

    .line 621
    const-string v2, "\u0938\u092a\u094d\u0924\u093e\u0939"

    .line 623
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 626
    move-result-object v0

    .line 627
    move-object/from16 v81, v0

    .line 629
    const-string v0, "WeekPluralName"

    .line 631
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 634
    move-result-object v0

    .line 635
    const-string v2, "YearPattern"

    .line 637
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 640
    move-result-object v1

    .line 641
    const-string v2, "YearFuturePrefix"

    .line 643
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 646
    move-result-object v2

    .line 647
    move-object/from16 v82, v0

    .line 649
    const-string v0, "YearFutureSuffix"

    .line 651
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 654
    move-result-object v0

    .line 655
    const-string v5, "YearPastPrefix"

    .line 657
    filled-new-array {v5, v3}, [Ljava/lang/Object;

    .line 660
    move-result-object v5

    .line 661
    move-object/from16 v83, v0

    .line 663
    const-string v0, "YearPastSuffix"

    .line 665
    filled-new-array {v0, v8}, [Ljava/lang/Object;

    .line 668
    move-result-object v0

    .line 669
    const-string v8, "YearSingularName"

    .line 671
    move-object/from16 v84, v0

    .line 673
    const-string v0, "\u0935\u0930\u094d\u0937"

    .line 675
    filled-new-array {v8, v0}, [Ljava/lang/Object;

    .line 678
    move-result-object v8

    .line 679
    move-object/from16 v85, v1

    .line 681
    const-string v1, "YearPluralName"

    .line 683
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 686
    move-result-object v0

    .line 687
    const-string v1, "AbstractTimeUnitPattern"

    .line 689
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 692
    move-result-object v86

    .line 693
    const-string v1, "AbstractTimeUnitFuturePrefix"

    .line 695
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 698
    move-result-object v87

    .line 699
    const-string v1, "AbstractTimeUnitFutureSuffix"

    .line 701
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 704
    move-result-object v88

    .line 705
    const-string v1, "AbstractTimeUnitPastPrefix"

    .line 707
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 710
    move-result-object v89

    .line 711
    const-string v1, "AbstractTimeUnitPastSuffix"

    .line 713
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 716
    move-result-object v90

    .line 717
    const-string v1, "AbstractTimeUnitSingularName"

    .line 719
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 722
    move-result-object v91

    .line 723
    const-string v1, "AbstractTimeUnitPluralName"

    .line 725
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 728
    move-result-object v92

    .line 729
    move-object/from16 v3, v82

    .line 731
    move-object/from16 v82, v5

    .line 733
    move-object v5, v6

    .line 734
    move-object v6, v7

    .line 735
    move-object v7, v9

    .line 736
    move-object v9, v12

    .line 737
    move-object v12, v15

    .line 738
    move-object/from16 v15, v20

    .line 740
    move-object/from16 v20, v24

    .line 742
    move-object/from16 v24, v28

    .line 744
    move-object/from16 v28, v33

    .line 746
    move-object/from16 v33, v38

    .line 748
    move-object/from16 v38, v42

    .line 750
    move-object/from16 v42, v47

    .line 752
    move-object/from16 v47, v50

    .line 754
    move-object/from16 v50, v54

    .line 756
    move-object/from16 v54, v57

    .line 758
    move-object/from16 v57, v61

    .line 760
    move-object/from16 v61, v64

    .line 762
    move-object/from16 v64, v68

    .line 764
    move-object/from16 v68, v71

    .line 766
    move-object/from16 v71, v75

    .line 768
    move-object/from16 v75, v78

    .line 770
    move-object/from16 v78, v3

    .line 772
    move-object/from16 v3, v16

    .line 774
    move-object/from16 v16, v25

    .line 776
    move-object/from16 v25, v29

    .line 778
    move-object/from16 v29, v34

    .line 780
    move-object/from16 v34, v46

    .line 782
    move-object/from16 v46, v49

    .line 784
    move-object/from16 v49, v53

    .line 786
    move-object/from16 v53, v56

    .line 788
    move-object/from16 v56, v60

    .line 790
    move-object/from16 v60, v63

    .line 792
    move-object/from16 v63, v67

    .line 794
    move-object/from16 v67, v70

    .line 796
    move-object/from16 v70, v74

    .line 798
    move-object/from16 v74, v77

    .line 800
    move-object/from16 v77, v81

    .line 802
    move-object/from16 v81, v83

    .line 804
    move-object/from16 v83, v84

    .line 806
    move-object/from16 v84, v8

    .line 808
    move-object v8, v10

    .line 809
    move-object v10, v13

    .line 810
    move-object/from16 v13, v17

    .line 812
    move-object/from16 v17, v21

    .line 814
    move-object/from16 v21, v26

    .line 816
    move-object/from16 v26, v30

    .line 818
    move-object/from16 v30, v35

    .line 820
    move-object/from16 v35, v39

    .line 822
    move-object/from16 v39, v43

    .line 824
    move-object/from16 v43, v52

    .line 826
    move-object/from16 v52, v55

    .line 828
    move-object/from16 v55, v58

    .line 830
    move-object/from16 v58, v66

    .line 832
    move-object/from16 v66, v69

    .line 834
    move-object/from16 v69, v72

    .line 836
    move-object/from16 v72, v80

    .line 838
    move-object/from16 v80, v2

    .line 840
    move-object/from16 v2, v18

    .line 842
    move-object/from16 v18, v22

    .line 844
    move-object/from16 v22, v27

    .line 846
    move-object/from16 v27, v31

    .line 848
    move-object/from16 v31, v36

    .line 850
    move-object/from16 v36, v40

    .line 852
    move-object/from16 v40, v44

    .line 854
    move-object/from16 v44, v11

    .line 856
    move-object v11, v14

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
    move-object/from16 v45, v48

    .line 871
    move-object/from16 v48, v51

    .line 873
    move-object/from16 v51, v59

    .line 875
    move-object/from16 v59, v62

    .line 877
    move-object/from16 v62, v65

    .line 879
    move-object/from16 v65, v73

    .line 881
    move-object/from16 v73, v76

    .line 883
    move-object/from16 v76, v79

    .line 885
    move-object/from16 v79, v85

    .line 887
    move-object/from16 v85, v0

    .line 889
    filled-new-array/range {v2 .. v92}, [[Ljava/lang/Object;

    .line 892
    move-result-object v0

    .line 893
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_hi;->a:[[Ljava/lang/Object;

    .line 895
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
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_hi;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
