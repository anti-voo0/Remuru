.class public Lorg/ocpsoft/prettytime/i18n/Resources_cs;
.super Ljava/util/ListResourceBundle;
.source "Resources_cs.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/impl/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsName;,
        Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;,
        Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;
    }
.end annotation


# static fields
.field private static final a:[[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 105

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
    const-string v7, "p\u0159ed "

    .line 29
    filled-new-array {v6, v7}, [Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    const-string v8, "CenturyPastSuffix"

    .line 35
    filled-new-array {v8, v5}, [Ljava/lang/Object;

    .line 38
    move-result-object v8

    .line 39
    const-string v9, "CenturySingularName"

    .line 41
    const-string v10, "stolet\u00ed"

    .line 43
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 46
    move-result-object v9

    .line 47
    const-string v11, "CenturyPluralName"

    .line 49
    filled-new-array {v11, v10}, [Ljava/lang/Object;

    .line 52
    move-result-object v11

    .line 53
    const-string v12, "CenturyPastSingularName"

    .line 55
    const-string v13, "stolet\u00edm"

    .line 57
    filled-new-array {v12, v13}, [Ljava/lang/Object;

    .line 60
    move-result-object v12

    .line 61
    const-string v13, "CenturyPastPluralName"

    .line 63
    const-string v14, "stolet\u00edmi"

    .line 65
    filled-new-array {v13, v14}, [Ljava/lang/Object;

    .line 68
    move-result-object v13

    .line 69
    const-string v14, "CenturyFutureSingularName"

    .line 71
    filled-new-array {v14, v10}, [Ljava/lang/Object;

    .line 74
    move-result-object v14

    .line 75
    const-string v15, "CenturyFuturePluralName"

    .line 77
    filled-new-array {v15, v10}, [Ljava/lang/Object;

    .line 80
    move-result-object v10

    .line 81
    const-string v15, "DayPattern"

    .line 83
    filled-new-array {v15, v1}, [Ljava/lang/Object;

    .line 86
    move-result-object v15

    .line 87
    move-object/from16 v16, v0

    .line 89
    const-string v0, "DayFuturePrefix"

    .line 91
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    move-object/from16 v17, v0

    .line 97
    const-string v0, "DayFutureSuffix"

    .line 99
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 102
    move-result-object v0

    .line 103
    move-object/from16 v18, v0

    .line 105
    const-string v0, "DayPastPrefix"

    .line 107
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 110
    move-result-object v0

    .line 111
    move-object/from16 v19, v0

    .line 113
    const-string v0, "DayPastSuffix"

    .line 115
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    move-object/from16 v20, v0

    .line 121
    const-string v0, "DaySingularName"

    .line 123
    move-object/from16 v21, v2

    .line 125
    const-string v2, "den"

    .line 127
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 130
    move-result-object v0

    .line 131
    const-string v2, "DayPluralName"

    .line 133
    move-object/from16 v22, v0

    .line 135
    const-string v0, "dny"

    .line 137
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 140
    move-result-object v0

    .line 141
    const-string v2, "DecadePattern"

    .line 143
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 146
    move-result-object v2

    .line 147
    move-object/from16 v23, v0

    .line 149
    const-string v0, "DecadeFuturePrefix"

    .line 151
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 154
    move-result-object v0

    .line 155
    move-object/from16 v24, v0

    .line 157
    const-string v0, "DecadeFutureSuffix"

    .line 159
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 162
    move-result-object v0

    .line 163
    move-object/from16 v25, v0

    .line 165
    const-string v0, "DecadePastPrefix"

    .line 167
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 170
    move-result-object v0

    .line 171
    move-object/from16 v26, v0

    .line 173
    const-string v0, "DecadePastSuffix"

    .line 175
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 178
    move-result-object v0

    .line 179
    move-object/from16 v27, v0

    .line 181
    const-string v0, "DecadeSingularName"

    .line 183
    move-object/from16 v28, v2

    .line 185
    const-string v2, "desetilet\u00ed"

    .line 187
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 190
    move-result-object v0

    .line 191
    move-object/from16 v29, v0

    .line 193
    const-string v0, "DecadePluralName"

    .line 195
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 198
    move-result-object v0

    .line 199
    move-object/from16 v30, v0

    .line 201
    const-string v0, "DecadePastSingularName"

    .line 203
    move-object/from16 v31, v4

    .line 205
    const-string v4, "desetilet\u00edm"

    .line 207
    filled-new-array {v0, v4}, [Ljava/lang/Object;

    .line 210
    move-result-object v0

    .line 211
    const-string v4, "DecadePastPluralName"

    .line 213
    move-object/from16 v32, v0

    .line 215
    const-string v0, "desetilet\u00edmi"

    .line 217
    filled-new-array {v4, v0}, [Ljava/lang/Object;

    .line 220
    move-result-object v0

    .line 221
    const-string v4, "DecadeFutureSingularName"

    .line 223
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 226
    move-result-object v4

    .line 227
    move-object/from16 v33, v0

    .line 229
    const-string v0, "DecadeFuturePluralName"

    .line 231
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 234
    move-result-object v0

    .line 235
    const-string v2, "HourPattern"

    .line 237
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 240
    move-result-object v2

    .line 241
    move-object/from16 v34, v0

    .line 243
    const-string v0, "HourFuturePrefix"

    .line 245
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 248
    move-result-object v0

    .line 249
    move-object/from16 v35, v0

    .line 251
    const-string v0, "HourFutureSuffix"

    .line 253
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 256
    move-result-object v0

    .line 257
    move-object/from16 v36, v0

    .line 259
    const-string v0, "HourPastPrefix"

    .line 261
    move-object/from16 v37, v2

    .line 263
    const-string v2, "p\u0159ed"

    .line 265
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 268
    move-result-object v0

    .line 269
    const-string v2, "HourPastSuffix"

    .line 271
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 274
    move-result-object v2

    .line 275
    move-object/from16 v38, v0

    .line 277
    const-string v0, "HourSingularName"

    .line 279
    move-object/from16 v39, v2

    .line 281
    const-string v2, "hodina"

    .line 283
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 286
    move-result-object v0

    .line 287
    const-string v2, "HourPluralName"

    .line 289
    move-object/from16 v40, v0

    .line 291
    const-string v0, "hodiny"

    .line 293
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 296
    move-result-object v0

    .line 297
    const-string v2, "JustNowPattern"

    .line 299
    move-object/from16 v41, v0

    .line 301
    const-string v0, "%u"

    .line 303
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 306
    move-result-object v0

    .line 307
    const-string v2, "JustNowFuturePrefix"

    .line 309
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 312
    move-result-object v2

    .line 313
    move-object/from16 v42, v0

    .line 315
    const-string v0, "JustNowFutureSuffix"

    .line 317
    move-object/from16 v43, v2

    .line 319
    const-string v2, "za chv\u00edli"

    .line 321
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 324
    move-result-object v0

    .line 325
    const-string v2, "JustNowPastPrefix"

    .line 327
    move-object/from16 v44, v0

    .line 329
    const-string v0, "p\u0159ed chv\u00edl\u00ed"

    .line 331
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 334
    move-result-object v0

    .line 335
    const-string v2, "JustNowPastSuffix"

    .line 337
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 340
    move-result-object v2

    .line 341
    move-object/from16 v45, v0

    .line 343
    const-string v0, "JustNowSingularName"

    .line 345
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 348
    move-result-object v0

    .line 349
    move-object/from16 v46, v0

    .line 351
    const-string v0, "JustNowPluralName"

    .line 353
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 356
    move-result-object v0

    .line 357
    move-object/from16 v47, v0

    .line 359
    const-string v0, "MillenniumPattern"

    .line 361
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v48, v0

    .line 367
    const-string v0, "MillenniumFuturePrefix"

    .line 369
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v49, v0

    .line 375
    const-string v0, "MillenniumFutureSuffix"

    .line 377
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v50, v0

    .line 383
    const-string v0, "MillenniumPastPrefix"

    .line 385
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v51, v0

    .line 391
    const-string v0, "MillenniumPastSuffix"

    .line 393
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 396
    move-result-object v0

    .line 397
    move-object/from16 v52, v0

    .line 399
    const-string v0, "MillenniumSingularName"

    .line 401
    move-object/from16 v53, v2

    .line 403
    const-string v2, "tis\u00edcilet\u00ed"

    .line 405
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 408
    move-result-object v0

    .line 409
    move-object/from16 v54, v0

    .line 411
    const-string v0, "MillenniumPluralName"

    .line 413
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 416
    move-result-object v0

    .line 417
    const-string v2, "MillisecondPattern"

    .line 419
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 422
    move-result-object v2

    .line 423
    move-object/from16 v55, v0

    .line 425
    const-string v0, "MillisecondFuturePrefix"

    .line 427
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 430
    move-result-object v0

    .line 431
    move-object/from16 v56, v0

    .line 433
    const-string v0, "MillisecondFutureSuffix"

    .line 435
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 438
    move-result-object v0

    .line 439
    move-object/from16 v57, v0

    .line 441
    const-string v0, "MillisecondPastPrefix"

    .line 443
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 446
    move-result-object v0

    .line 447
    move-object/from16 v58, v0

    .line 449
    const-string v0, "MillisecondPastSuffix"

    .line 451
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 454
    move-result-object v0

    .line 455
    move-object/from16 v59, v0

    .line 457
    const-string v0, "MillisecondSingularName"

    .line 459
    move-object/from16 v60, v2

    .line 461
    const-string v2, "milisekunda"

    .line 463
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 466
    move-result-object v0

    .line 467
    const-string v2, "MillisecondPluralName"

    .line 469
    move-object/from16 v61, v0

    .line 471
    const-string v0, "milisekundy"

    .line 473
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 476
    move-result-object v0

    .line 477
    const-string v2, "MillisecondPastSingularName"

    .line 479
    move-object/from16 v62, v0

    .line 481
    const-string v0, "milisekundou"

    .line 483
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 486
    move-result-object v0

    .line 487
    const-string v2, "MillisecondPastPluralName"

    .line 489
    move-object/from16 v63, v0

    .line 491
    const-string v0, "milisekundami"

    .line 493
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    const-string v2, "MillisecondFutureSingularName"

    .line 499
    move-object/from16 v64, v0

    .line 501
    const-string v0, "milisekundu"

    .line 503
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 506
    move-result-object v0

    .line 507
    const-string v2, "MillisecondFuturePluralName"

    .line 509
    move-object/from16 v65, v0

    .line 511
    const-string v0, "milisekund"

    .line 513
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v2, "MinutePattern"

    .line 519
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 522
    move-result-object v2

    .line 523
    move-object/from16 v66, v0

    .line 525
    const-string v0, "MinuteFuturePrefix"

    .line 527
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 530
    move-result-object v0

    .line 531
    move-object/from16 v67, v0

    .line 533
    const-string v0, "MinuteFutureSuffix"

    .line 535
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 538
    move-result-object v0

    .line 539
    move-object/from16 v68, v0

    .line 541
    const-string v0, "MinutePastPrefix"

    .line 543
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 546
    move-result-object v0

    .line 547
    move-object/from16 v69, v0

    .line 549
    const-string v0, "MinutePastSuffix"

    .line 551
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 554
    move-result-object v0

    .line 555
    move-object/from16 v70, v0

    .line 557
    const-string v0, "MinuteSingularName"

    .line 559
    move-object/from16 v71, v2

    .line 561
    const-string v2, "minuta"

    .line 563
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 566
    move-result-object v0

    .line 567
    const-string v2, "MinutePluralName"

    .line 569
    move-object/from16 v72, v0

    .line 571
    const-string v0, "minuty"

    .line 573
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 576
    move-result-object v0

    .line 577
    const-string v2, "MonthPattern"

    .line 579
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 582
    move-result-object v2

    .line 583
    move-object/from16 v73, v0

    .line 585
    const-string v0, "MonthFuturePrefix"

    .line 587
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 590
    move-result-object v0

    .line 591
    move-object/from16 v74, v0

    .line 593
    const-string v0, "MonthFutureSuffix"

    .line 595
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 598
    move-result-object v0

    .line 599
    move-object/from16 v75, v0

    .line 601
    const-string v0, "MonthPastPrefix"

    .line 603
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 606
    move-result-object v0

    .line 607
    move-object/from16 v76, v0

    .line 609
    const-string v0, "MonthPastSuffix"

    .line 611
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 614
    move-result-object v0

    .line 615
    move-object/from16 v77, v0

    .line 617
    const-string v0, "MonthSingularName"

    .line 619
    move-object/from16 v78, v2

    .line 621
    const-string v2, "m\u011bs\u00edc"

    .line 623
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 626
    move-result-object v0

    .line 627
    const-string v2, "MonthPluralName"

    .line 629
    move-object/from16 v79, v0

    .line 631
    const-string v0, "m\u011bs\u00edce"

    .line 633
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 636
    move-result-object v0

    .line 637
    const-string v2, "SecondPattern"

    .line 639
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 642
    move-result-object v2

    .line 643
    move-object/from16 v80, v0

    .line 645
    const-string v0, "SecondFuturePrefix"

    .line 647
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 650
    move-result-object v0

    .line 651
    move-object/from16 v81, v0

    .line 653
    const-string v0, "SecondFutureSuffix"

    .line 655
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 658
    move-result-object v0

    .line 659
    move-object/from16 v82, v0

    .line 661
    const-string v0, "SecondPastPrefix"

    .line 663
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 666
    move-result-object v0

    .line 667
    move-object/from16 v83, v0

    .line 669
    const-string v0, "SecondPastSuffix"

    .line 671
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 674
    move-result-object v0

    .line 675
    move-object/from16 v84, v0

    .line 677
    const-string v0, "SecondSingularName"

    .line 679
    move-object/from16 v85, v2

    .line 681
    const-string v2, "sekunda"

    .line 683
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 686
    move-result-object v0

    .line 687
    const-string v2, "SecondPluralName"

    .line 689
    move-object/from16 v86, v0

    .line 691
    const-string v0, "sekundy"

    .line 693
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 696
    move-result-object v0

    .line 697
    const-string v2, "WeekPattern"

    .line 699
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 702
    move-result-object v2

    .line 703
    move-object/from16 v87, v0

    .line 705
    const-string v0, "WeekFuturePrefix"

    .line 707
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 710
    move-result-object v0

    .line 711
    move-object/from16 v88, v0

    .line 713
    const-string v0, "WeekFutureSuffix"

    .line 715
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 718
    move-result-object v0

    .line 719
    move-object/from16 v89, v0

    .line 721
    const-string v0, "WeekPastPrefix"

    .line 723
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 726
    move-result-object v0

    .line 727
    move-object/from16 v90, v0

    .line 729
    const-string v0, "WeekPastSuffix"

    .line 731
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 734
    move-result-object v0

    .line 735
    move-object/from16 v91, v0

    .line 737
    const-string v0, "WeekSingularName"

    .line 739
    move-object/from16 v92, v2

    .line 741
    const-string v2, "t\u00fdden"

    .line 743
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 746
    move-result-object v0

    .line 747
    const-string v2, "WeekPluralName"

    .line 749
    move-object/from16 v93, v0

    .line 751
    const-string v0, "t\u00fddny"

    .line 753
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 756
    move-result-object v0

    .line 757
    const-string v2, "YearPattern"

    .line 759
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 762
    move-result-object v1

    .line 763
    const-string v2, "YearFuturePrefix"

    .line 765
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 768
    move-result-object v2

    .line 769
    const-string v3, "YearFutureSuffix"

    .line 771
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 774
    move-result-object v3

    .line 775
    move-object/from16 v94, v0

    .line 777
    const-string v0, "YearPastPrefix"

    .line 779
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 782
    move-result-object v0

    .line 783
    const-string v7, "YearPastSuffix"

    .line 785
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 788
    move-result-object v95

    .line 789
    const-string v7, "YearSingularName"

    .line 791
    move-object/from16 v96, v0

    .line 793
    const-string v0, "rok"

    .line 795
    filled-new-array {v7, v0}, [Ljava/lang/Object;

    .line 798
    move-result-object v0

    .line 799
    const-string v7, "YearPluralName"

    .line 801
    move-object/from16 v97, v0

    .line 803
    const-string v0, "roky"

    .line 805
    filled-new-array {v7, v0}, [Ljava/lang/Object;

    .line 808
    move-result-object v0

    .line 809
    const-string v7, "AbstractTimeUnitPattern"

    .line 811
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 814
    move-result-object v98

    .line 815
    const-string v7, "AbstractTimeUnitFuturePrefix"

    .line 817
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 820
    move-result-object v99

    .line 821
    const-string v7, "AbstractTimeUnitFutureSuffix"

    .line 823
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 826
    move-result-object v100

    .line 827
    const-string v7, "AbstractTimeUnitPastPrefix"

    .line 829
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 832
    move-result-object v101

    .line 833
    const-string v7, "AbstractTimeUnitPastSuffix"

    .line 835
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 838
    move-result-object v102

    .line 839
    const-string v7, "AbstractTimeUnitSingularName"

    .line 841
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 844
    move-result-object v103

    .line 845
    const-string v7, "AbstractTimeUnitPluralName"

    .line 847
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 850
    move-result-object v104

    .line 851
    move-object/from16 v5, v92

    .line 853
    move-object/from16 v92, v2

    .line 855
    move-object/from16 v2, v21

    .line 857
    move-object/from16 v21, v24

    .line 859
    move-object/from16 v24, v27

    .line 861
    move-object/from16 v27, v32

    .line 863
    move-object/from16 v32, v35

    .line 865
    move-object/from16 v35, v39

    .line 867
    move-object/from16 v39, v43

    .line 869
    move-object/from16 v43, v46

    .line 871
    move-object/from16 v46, v49

    .line 873
    move-object/from16 v49, v52

    .line 875
    move-object/from16 v52, v60

    .line 877
    move-object/from16 v60, v64

    .line 879
    move-object/from16 v64, v67

    .line 881
    move-object/from16 v67, v70

    .line 883
    move-object/from16 v70, v78

    .line 885
    move-object/from16 v78, v81

    .line 887
    move-object/from16 v81, v84

    .line 889
    move-object/from16 v84, v5

    .line 891
    move-object v5, v6

    .line 892
    move-object v6, v8

    .line 893
    move-object v7, v9

    .line 894
    move-object v8, v11

    .line 895
    move-object v9, v12

    .line 896
    move-object v11, v14

    .line 897
    move-object/from16 v14, v17

    .line 899
    move-object/from16 v17, v20

    .line 901
    move-object/from16 v20, v28

    .line 903
    move-object/from16 v28, v33

    .line 905
    move-object/from16 v33, v36

    .line 907
    move-object/from16 v36, v40

    .line 909
    move-object/from16 v40, v44

    .line 911
    move-object/from16 v44, v47

    .line 913
    move-object/from16 v47, v50

    .line 915
    move-object/from16 v50, v54

    .line 917
    move-object/from16 v54, v57

    .line 919
    move-object/from16 v57, v61

    .line 921
    move-object/from16 v61, v65

    .line 923
    move-object/from16 v65, v68

    .line 925
    move-object/from16 v68, v72

    .line 927
    move-object/from16 v72, v75

    .line 929
    move-object/from16 v75, v79

    .line 931
    move-object/from16 v79, v82

    .line 933
    move-object/from16 v82, v86

    .line 935
    move-object/from16 v86, v89

    .line 937
    move-object/from16 v89, v93

    .line 939
    move-object/from16 v93, v3

    .line 941
    move-object v12, v10

    .line 942
    move-object v10, v13

    .line 943
    move-object v13, v15

    .line 944
    move-object/from16 v3, v16

    .line 946
    move-object/from16 v15, v18

    .line 948
    move-object/from16 v16, v19

    .line 950
    move-object/from16 v18, v22

    .line 952
    move-object/from16 v19, v23

    .line 954
    move-object/from16 v22, v25

    .line 956
    move-object/from16 v23, v26

    .line 958
    move-object/from16 v25, v29

    .line 960
    move-object/from16 v26, v30

    .line 962
    move-object/from16 v30, v34

    .line 964
    move-object/from16 v34, v38

    .line 966
    move-object/from16 v38, v42

    .line 968
    move-object/from16 v42, v53

    .line 970
    move-object/from16 v53, v56

    .line 972
    move-object/from16 v56, v59

    .line 974
    move-object/from16 v59, v63

    .line 976
    move-object/from16 v63, v71

    .line 978
    move-object/from16 v71, v74

    .line 980
    move-object/from16 v74, v77

    .line 982
    move-object/from16 v77, v85

    .line 984
    move-object/from16 v85, v88

    .line 986
    move-object/from16 v88, v91

    .line 988
    move-object/from16 v91, v1

    .line 990
    move-object/from16 v29, v4

    .line 992
    move-object/from16 v4, v31

    .line 994
    move-object/from16 v31, v37

    .line 996
    move-object/from16 v37, v41

    .line 998
    move-object/from16 v41, v45

    .line 1000
    move-object/from16 v45, v48

    .line 1002
    move-object/from16 v48, v51

    .line 1004
    move-object/from16 v51, v55

    .line 1006
    move-object/from16 v55, v58

    .line 1008
    move-object/from16 v58, v62

    .line 1010
    move-object/from16 v62, v66

    .line 1012
    move-object/from16 v66, v69

    .line 1014
    move-object/from16 v69, v73

    .line 1016
    move-object/from16 v73, v76

    .line 1018
    move-object/from16 v76, v80

    .line 1020
    move-object/from16 v80, v83

    .line 1022
    move-object/from16 v83, v87

    .line 1024
    move-object/from16 v87, v90

    .line 1026
    move-object/from16 v90, v94

    .line 1028
    move-object/from16 v94, v96

    .line 1030
    move-object/from16 v96, v97

    .line 1032
    move-object/from16 v97, v0

    .line 1034
    filled-new-array/range {v2 .. v104}, [[Ljava/lang/Object;

    .line 1037
    move-result-object v0

    .line 1038
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_cs;->a:[[Ljava/lang/Object;

    .line 1040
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
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 16
    const-string v0, "Minute"

    .line 18
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    const-string v0, "minutu"

    .line 23
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 26
    const-string v0, "minuty"

    .line 28
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 31
    const-string v0, "minut"

    .line 33
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 36
    const-string v0, "minutou"

    .line 38
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 41
    const-string v0, "minutami"

    .line 43
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 46
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_0
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Hour;

    .line 53
    if-eqz v0, :cond_1

    .line 55
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 57
    const-string v0, "Hour"

    .line 59
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    const-string v0, "hodinu"

    .line 64
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 67
    const-string v0, "hodiny"

    .line 69
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 72
    const-string v0, "hodin"

    .line 74
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 77
    const-string v0, "hodinou"

    .line 79
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 82
    const-string v0, "hodinami"

    .line 84
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 87
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_1
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Day;

    .line 94
    if-eqz v0, :cond_2

    .line 96
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 98
    const-string v0, "Day"

    .line 100
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    const-string v0, "den"

    .line 105
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 108
    const-string v0, "dny"

    .line 110
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 113
    const-string v1, "dn\u00ed"

    .line 115
    invoke-virtual {p1, v1, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 118
    const-string v1, "dnem"

    .line 120
    invoke-virtual {p1, v1, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 123
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 126
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :cond_2
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Week;

    .line 133
    if-eqz v0, :cond_3

    .line 135
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 137
    const-string v0, "Week"

    .line 139
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 142
    const-string v0, "t\u00fdden"

    .line 144
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 147
    const-string v0, "t\u00fddny"

    .line 149
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 152
    const-string v1, "t\u00fddn\u016f"

    .line 154
    invoke-virtual {p1, v1, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 157
    const-string v1, "t\u00fddnem"

    .line 159
    invoke-virtual {p1, v1, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 162
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 165
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 168
    move-result-object p1

    .line 169
    return-object p1

    .line 170
    :cond_3
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Month;

    .line 172
    if-eqz v0, :cond_4

    .line 174
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 176
    const-string v0, "Month"

    .line 178
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    const-string v0, "m\u011bs\u00edc"

    .line 183
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 186
    const-string v0, "m\u011bs\u00edce"

    .line 188
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 191
    const-string v0, "m\u011bs\u00edc\u016f"

    .line 193
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 196
    const-string v0, "m\u011bs\u00edcem"

    .line 198
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 201
    const-string v0, "m\u011bs\u00edci"

    .line 203
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 206
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 209
    move-result-object p1

    .line 210
    return-object p1

    .line 211
    :cond_4
    instance-of p1, p1, Lorg/ocpsoft/prettytime/units/Year;

    .line 213
    if-eqz p1, :cond_5

    .line 215
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 217
    const-string v0, "Year"

    .line 219
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 222
    const-string v0, "rok"

    .line 224
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 227
    const-string v0, "roky"

    .line 229
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 232
    const-string v1, "let"

    .line 234
    invoke-virtual {p1, v1, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 237
    const-string v1, "rokem"

    .line 239
    invoke-virtual {p1, v1, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 242
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;

    .line 245
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_cs$CsTimeFormat;

    .line 248
    move-result-object p1

    .line 249
    return-object p1

    .line 250
    :cond_5
    const/4 p1, 0x0

    .line 251
    return-object p1
.end method

.method public getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_cs;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
