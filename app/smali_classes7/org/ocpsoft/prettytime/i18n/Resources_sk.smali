.class public Lorg/ocpsoft/prettytime/i18n/Resources_sk;
.super Ljava/util/ListResourceBundle;
.source "Resources_sk.java"

# interfaces
.implements Lorg/ocpsoft/prettytime/impl/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsName;,
        Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;,
        Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;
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
    const-string v3, "o "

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
    const-string v7, "pred "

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
    const-string v10, "storo\u010die"

    .line 43
    filled-new-array {v9, v10}, [Ljava/lang/Object;

    .line 46
    move-result-object v9

    .line 47
    const-string v10, "CenturyPluralName"

    .line 49
    const-string v11, "storo\u010dia"

    .line 51
    filled-new-array {v10, v11}, [Ljava/lang/Object;

    .line 54
    move-result-object v10

    .line 55
    const-string v12, "CenturyPastSingularName"

    .line 57
    const-string v13, "storo\u010d\u00edm"

    .line 59
    filled-new-array {v12, v13}, [Ljava/lang/Object;

    .line 62
    move-result-object v12

    .line 63
    const-string v13, "CenturyPastPluralName"

    .line 65
    const-string v14, "storo\u010diami"

    .line 67
    filled-new-array {v13, v14}, [Ljava/lang/Object;

    .line 70
    move-result-object v13

    .line 71
    const-string v14, "CenturyFutureSingularName"

    .line 73
    const-string v15, "storo\u010d\u00ed"

    .line 75
    filled-new-array {v14, v15}, [Ljava/lang/Object;

    .line 78
    move-result-object v14

    .line 79
    const-string v15, "CenturyFuturePluralName"

    .line 81
    filled-new-array {v15, v11}, [Ljava/lang/Object;

    .line 84
    move-result-object v11

    .line 85
    const-string v15, "DayPattern"

    .line 87
    filled-new-array {v15, v1}, [Ljava/lang/Object;

    .line 90
    move-result-object v15

    .line 91
    move-object/from16 v16, v0

    .line 93
    const-string v0, "DayFuturePrefix"

    .line 95
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 98
    move-result-object v0

    .line 99
    move-object/from16 v17, v0

    .line 101
    const-string v0, "DayFutureSuffix"

    .line 103
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 106
    move-result-object v0

    .line 107
    move-object/from16 v18, v0

    .line 109
    const-string v0, "DayPastPrefix"

    .line 111
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 114
    move-result-object v0

    .line 115
    move-object/from16 v19, v0

    .line 117
    const-string v0, "DayPastSuffix"

    .line 119
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    move-object/from16 v20, v0

    .line 125
    const-string v0, "DaySingularName"

    .line 127
    move-object/from16 v21, v2

    .line 129
    const-string v2, "de\u0148"

    .line 131
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 134
    move-result-object v0

    .line 135
    const-string v2, "DayPluralName"

    .line 137
    move-object/from16 v22, v0

    .line 139
    const-string v0, "dni"

    .line 141
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 144
    move-result-object v0

    .line 145
    const-string v2, "DecadePattern"

    .line 147
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 150
    move-result-object v2

    .line 151
    move-object/from16 v23, v0

    .line 153
    const-string v0, "DecadeFuturePrefix"

    .line 155
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 158
    move-result-object v0

    .line 159
    move-object/from16 v24, v0

    .line 161
    const-string v0, "DecadeFutureSuffix"

    .line 163
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 166
    move-result-object v0

    .line 167
    move-object/from16 v25, v0

    .line 169
    const-string v0, "DecadePastPrefix"

    .line 171
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 174
    move-result-object v0

    .line 175
    move-object/from16 v26, v0

    .line 177
    const-string v0, "DecadePastSuffix"

    .line 179
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 182
    move-result-object v0

    .line 183
    move-object/from16 v27, v0

    .line 185
    const-string v0, "DecadeSingularName"

    .line 187
    move-object/from16 v28, v2

    .line 189
    const-string v2, "desa\u0165ro\u010die"

    .line 191
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 194
    move-result-object v0

    .line 195
    const-string v2, "DecadePluralName"

    .line 197
    move-object/from16 v29, v0

    .line 199
    const-string v0, "desa\u0165ro\u010dia"

    .line 201
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 204
    move-result-object v2

    .line 205
    move-object/from16 v30, v2

    .line 207
    const-string v2, "DecadePastSingularName"

    .line 209
    move-object/from16 v31, v4

    .line 211
    const-string v4, "desa\u0165ro\u010d\u00edm"

    .line 213
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 216
    move-result-object v2

    .line 217
    const-string v4, "DecadePastPluralName"

    .line 219
    move-object/from16 v32, v2

    .line 221
    const-string v2, "desa\u0165ro\u010diami"

    .line 223
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 226
    move-result-object v2

    .line 227
    const-string v4, "DecadeFutureSingularName"

    .line 229
    move-object/from16 v33, v2

    .line 231
    const-string v2, "desa\u0165ro\u010d\u00ed"

    .line 233
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 236
    move-result-object v2

    .line 237
    const-string v4, "DecadeFuturePluralName"

    .line 239
    filled-new-array {v4, v0}, [Ljava/lang/Object;

    .line 242
    move-result-object v0

    .line 243
    const-string v4, "HourPattern"

    .line 245
    filled-new-array {v4, v1}, [Ljava/lang/Object;

    .line 248
    move-result-object v4

    .line 249
    move-object/from16 v34, v0

    .line 251
    const-string v0, "HourFuturePrefix"

    .line 253
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 256
    move-result-object v0

    .line 257
    move-object/from16 v35, v0

    .line 259
    const-string v0, "HourFutureSuffix"

    .line 261
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 264
    move-result-object v0

    .line 265
    move-object/from16 v36, v0

    .line 267
    const-string v0, "HourPastPrefix"

    .line 269
    move-object/from16 v37, v2

    .line 271
    const-string v2, "pred"

    .line 273
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 276
    move-result-object v0

    .line 277
    const-string v2, "HourPastSuffix"

    .line 279
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 282
    move-result-object v2

    .line 283
    move-object/from16 v38, v0

    .line 285
    const-string v0, "HourSingularName"

    .line 287
    move-object/from16 v39, v2

    .line 289
    const-string v2, "hodina"

    .line 291
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 294
    move-result-object v0

    .line 295
    const-string v2, "HourPluralName"

    .line 297
    move-object/from16 v40, v0

    .line 299
    const-string v0, "hodiny"

    .line 301
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 304
    move-result-object v0

    .line 305
    const-string v2, "JustNowPattern"

    .line 307
    move-object/from16 v41, v0

    .line 309
    const-string v0, "%u"

    .line 311
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 314
    move-result-object v0

    .line 315
    const-string v2, "JustNowFuturePrefix"

    .line 317
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 320
    move-result-object v2

    .line 321
    move-object/from16 v42, v0

    .line 323
    const-string v0, "JustNowFutureSuffix"

    .line 325
    move-object/from16 v43, v2

    .line 327
    const-string v2, "o chv\u00ed\u013eu"

    .line 329
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 332
    move-result-object v0

    .line 333
    const-string v2, "JustNowPastPrefix"

    .line 335
    move-object/from16 v44, v0

    .line 337
    const-string v0, "pred chv\u00ed\u013eou"

    .line 339
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 342
    move-result-object v0

    .line 343
    const-string v2, "JustNowPastSuffix"

    .line 345
    filled-new-array {v2, v5}, [Ljava/lang/Object;

    .line 348
    move-result-object v2

    .line 349
    move-object/from16 v45, v0

    .line 351
    const-string v0, "JustNowSingularName"

    .line 353
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 356
    move-result-object v0

    .line 357
    move-object/from16 v46, v0

    .line 359
    const-string v0, "JustNowPluralName"

    .line 361
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 364
    move-result-object v0

    .line 365
    move-object/from16 v47, v0

    .line 367
    const-string v0, "MillenniumPattern"

    .line 369
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 372
    move-result-object v0

    .line 373
    move-object/from16 v48, v0

    .line 375
    const-string v0, "MillenniumFuturePrefix"

    .line 377
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 380
    move-result-object v0

    .line 381
    move-object/from16 v49, v0

    .line 383
    const-string v0, "MillenniumFutureSuffix"

    .line 385
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 388
    move-result-object v0

    .line 389
    move-object/from16 v50, v0

    .line 391
    const-string v0, "MillenniumPastPrefix"

    .line 393
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 396
    move-result-object v0

    .line 397
    move-object/from16 v51, v0

    .line 399
    const-string v0, "MillenniumPastSuffix"

    .line 401
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 404
    move-result-object v0

    .line 405
    move-object/from16 v52, v0

    .line 407
    const-string v0, "MillenniumSingularName"

    .line 409
    move-object/from16 v53, v2

    .line 411
    const-string v2, "t\u00eds\u00edcro\u010die"

    .line 413
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 416
    move-result-object v0

    .line 417
    const-string v2, "MillenniumPluralName"

    .line 419
    move-object/from16 v54, v0

    .line 421
    const-string v0, "tis\u00edcro\u010dia"

    .line 423
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 426
    move-result-object v0

    .line 427
    const-string v2, "MillisecondPattern"

    .line 429
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 432
    move-result-object v2

    .line 433
    move-object/from16 v55, v0

    .line 435
    const-string v0, "MillisecondFuturePrefix"

    .line 437
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 440
    move-result-object v0

    .line 441
    move-object/from16 v56, v0

    .line 443
    const-string v0, "MillisecondFutureSuffix"

    .line 445
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 448
    move-result-object v0

    .line 449
    move-object/from16 v57, v0

    .line 451
    const-string v0, "MillisecondPastPrefix"

    .line 453
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 456
    move-result-object v0

    .line 457
    move-object/from16 v58, v0

    .line 459
    const-string v0, "MillisecondPastSuffix"

    .line 461
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 464
    move-result-object v0

    .line 465
    move-object/from16 v59, v0

    .line 467
    const-string v0, "MillisecondSingularName"

    .line 469
    move-object/from16 v60, v2

    .line 471
    const-string v2, "milisekunda"

    .line 473
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 476
    move-result-object v0

    .line 477
    const-string v2, "MillisecondPluralName"

    .line 479
    move-object/from16 v61, v0

    .line 481
    const-string v0, "milisekundy"

    .line 483
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 486
    move-result-object v0

    .line 487
    const-string v2, "MillisecondPastSingularName"

    .line 489
    move-object/from16 v62, v0

    .line 491
    const-string v0, "milisekundou"

    .line 493
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    const-string v2, "MillisecondPastPluralName"

    .line 499
    move-object/from16 v63, v0

    .line 501
    const-string v0, "milisekundami"

    .line 503
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 506
    move-result-object v0

    .line 507
    const-string v2, "MillisecondFutureSingularName"

    .line 509
    move-object/from16 v64, v0

    .line 511
    const-string v0, "milisekundu"

    .line 513
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 516
    move-result-object v0

    .line 517
    const-string v2, "MillisecondFuturePluralName"

    .line 519
    move-object/from16 v65, v0

    .line 521
    const-string v0, "milisek\u00fand"

    .line 523
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 526
    move-result-object v0

    .line 527
    const-string v2, "MinutePattern"

    .line 529
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 532
    move-result-object v2

    .line 533
    move-object/from16 v66, v0

    .line 535
    const-string v0, "MinuteFuturePrefix"

    .line 537
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 540
    move-result-object v0

    .line 541
    move-object/from16 v67, v0

    .line 543
    const-string v0, "MinuteFutureSuffix"

    .line 545
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 548
    move-result-object v0

    .line 549
    move-object/from16 v68, v0

    .line 551
    const-string v0, "MinutePastPrefix"

    .line 553
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 556
    move-result-object v0

    .line 557
    move-object/from16 v69, v0

    .line 559
    const-string v0, "MinutePastSuffix"

    .line 561
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 564
    move-result-object v0

    .line 565
    move-object/from16 v70, v0

    .line 567
    const-string v0, "MinuteSingularName"

    .line 569
    move-object/from16 v71, v2

    .line 571
    const-string v2, "min\u00fata"

    .line 573
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 576
    move-result-object v0

    .line 577
    const-string v2, "MinutePluralName"

    .line 579
    move-object/from16 v72, v0

    .line 581
    const-string v0, "min\u00faty"

    .line 583
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 586
    move-result-object v0

    .line 587
    const-string v2, "MonthPattern"

    .line 589
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 592
    move-result-object v2

    .line 593
    move-object/from16 v73, v0

    .line 595
    const-string v0, "MonthFuturePrefix"

    .line 597
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 600
    move-result-object v0

    .line 601
    move-object/from16 v74, v0

    .line 603
    const-string v0, "MonthFutureSuffix"

    .line 605
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 608
    move-result-object v0

    .line 609
    move-object/from16 v75, v0

    .line 611
    const-string v0, "MonthPastPrefix"

    .line 613
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 616
    move-result-object v0

    .line 617
    move-object/from16 v76, v0

    .line 619
    const-string v0, "MonthPastSuffix"

    .line 621
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 624
    move-result-object v0

    .line 625
    move-object/from16 v77, v0

    .line 627
    const-string v0, "MonthSingularName"

    .line 629
    move-object/from16 v78, v2

    .line 631
    const-string v2, "mesiac"

    .line 633
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 636
    move-result-object v0

    .line 637
    const-string v2, "MonthPluralName"

    .line 639
    move-object/from16 v79, v0

    .line 641
    const-string v0, "mesiace"

    .line 643
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 646
    move-result-object v0

    .line 647
    const-string v2, "SecondPattern"

    .line 649
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 652
    move-result-object v2

    .line 653
    move-object/from16 v80, v0

    .line 655
    const-string v0, "SecondFuturePrefix"

    .line 657
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 660
    move-result-object v0

    .line 661
    move-object/from16 v81, v0

    .line 663
    const-string v0, "SecondFutureSuffix"

    .line 665
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 668
    move-result-object v0

    .line 669
    move-object/from16 v82, v0

    .line 671
    const-string v0, "SecondPastPrefix"

    .line 673
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 676
    move-result-object v0

    .line 677
    move-object/from16 v83, v0

    .line 679
    const-string v0, "SecondPastSuffix"

    .line 681
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 684
    move-result-object v0

    .line 685
    move-object/from16 v84, v0

    .line 687
    const-string v0, "SecondSingularName"

    .line 689
    move-object/from16 v85, v2

    .line 691
    const-string v2, "sekunda"

    .line 693
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 696
    move-result-object v0

    .line 697
    const-string v2, "SecondPluralName"

    .line 699
    move-object/from16 v86, v0

    .line 701
    const-string v0, "sekundy"

    .line 703
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 706
    move-result-object v0

    .line 707
    const-string v2, "WeekPattern"

    .line 709
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 712
    move-result-object v2

    .line 713
    move-object/from16 v87, v0

    .line 715
    const-string v0, "WeekFuturePrefix"

    .line 717
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 720
    move-result-object v0

    .line 721
    move-object/from16 v88, v0

    .line 723
    const-string v0, "WeekFutureSuffix"

    .line 725
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 728
    move-result-object v0

    .line 729
    move-object/from16 v89, v0

    .line 731
    const-string v0, "WeekPastPrefix"

    .line 733
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 736
    move-result-object v0

    .line 737
    move-object/from16 v90, v0

    .line 739
    const-string v0, "WeekPastSuffix"

    .line 741
    filled-new-array {v0, v5}, [Ljava/lang/Object;

    .line 744
    move-result-object v0

    .line 745
    move-object/from16 v91, v0

    .line 747
    const-string v0, "WeekSingularName"

    .line 749
    move-object/from16 v92, v2

    .line 751
    const-string v2, "t\u00fd\u017ede\u0148"

    .line 753
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 756
    move-result-object v0

    .line 757
    const-string v2, "WeekPluralName"

    .line 759
    move-object/from16 v93, v0

    .line 761
    const-string v0, "t\u00fd\u017edne"

    .line 763
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 766
    move-result-object v0

    .line 767
    const-string v2, "YearPattern"

    .line 769
    filled-new-array {v2, v1}, [Ljava/lang/Object;

    .line 772
    move-result-object v1

    .line 773
    const-string v2, "YearFuturePrefix"

    .line 775
    filled-new-array {v2, v3}, [Ljava/lang/Object;

    .line 778
    move-result-object v2

    .line 779
    const-string v3, "YearFutureSuffix"

    .line 781
    filled-new-array {v3, v5}, [Ljava/lang/Object;

    .line 784
    move-result-object v3

    .line 785
    move-object/from16 v94, v0

    .line 787
    const-string v0, "YearPastPrefix"

    .line 789
    filled-new-array {v0, v7}, [Ljava/lang/Object;

    .line 792
    move-result-object v0

    .line 793
    const-string v7, "YearPastSuffix"

    .line 795
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 798
    move-result-object v95

    .line 799
    const-string v7, "YearSingularName"

    .line 801
    move-object/from16 v96, v0

    .line 803
    const-string v0, "rok"

    .line 805
    filled-new-array {v7, v0}, [Ljava/lang/Object;

    .line 808
    move-result-object v0

    .line 809
    const-string v7, "YearPluralName"

    .line 811
    move-object/from16 v97, v0

    .line 813
    const-string v0, "roky"

    .line 815
    filled-new-array {v7, v0}, [Ljava/lang/Object;

    .line 818
    move-result-object v0

    .line 819
    const-string v7, "AbstractTimeUnitPattern"

    .line 821
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 824
    move-result-object v98

    .line 825
    const-string v7, "AbstractTimeUnitFuturePrefix"

    .line 827
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 830
    move-result-object v99

    .line 831
    const-string v7, "AbstractTimeUnitFutureSuffix"

    .line 833
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 836
    move-result-object v100

    .line 837
    const-string v7, "AbstractTimeUnitPastPrefix"

    .line 839
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 842
    move-result-object v101

    .line 843
    const-string v7, "AbstractTimeUnitPastSuffix"

    .line 845
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 848
    move-result-object v102

    .line 849
    const-string v7, "AbstractTimeUnitSingularName"

    .line 851
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 854
    move-result-object v103

    .line 855
    const-string v7, "AbstractTimeUnitPluralName"

    .line 857
    filled-new-array {v7, v5}, [Ljava/lang/Object;

    .line 860
    move-result-object v104

    .line 861
    move-object/from16 v5, v92

    .line 863
    move-object/from16 v92, v2

    .line 865
    move-object/from16 v2, v21

    .line 867
    move-object/from16 v21, v24

    .line 869
    move-object/from16 v24, v27

    .line 871
    move-object/from16 v27, v32

    .line 873
    move-object/from16 v32, v35

    .line 875
    move-object/from16 v35, v39

    .line 877
    move-object/from16 v39, v43

    .line 879
    move-object/from16 v43, v46

    .line 881
    move-object/from16 v46, v49

    .line 883
    move-object/from16 v49, v52

    .line 885
    move-object/from16 v52, v60

    .line 887
    move-object/from16 v60, v64

    .line 889
    move-object/from16 v64, v67

    .line 891
    move-object/from16 v67, v70

    .line 893
    move-object/from16 v70, v78

    .line 895
    move-object/from16 v78, v81

    .line 897
    move-object/from16 v81, v84

    .line 899
    move-object/from16 v84, v5

    .line 901
    move-object/from16 v5, v31

    .line 903
    move-object/from16 v31, v4

    .line 905
    move-object v4, v5

    .line 906
    move-object v5, v6

    .line 907
    move-object v6, v8

    .line 908
    move-object v7, v9

    .line 909
    move-object v8, v10

    .line 910
    move-object v9, v12

    .line 911
    move-object v10, v13

    .line 912
    move-object v13, v15

    .line 913
    move-object/from16 v15, v18

    .line 915
    move-object/from16 v18, v22

    .line 917
    move-object/from16 v22, v25

    .line 919
    move-object/from16 v25, v29

    .line 921
    move-object/from16 v29, v37

    .line 923
    move-object/from16 v37, v41

    .line 925
    move-object/from16 v41, v45

    .line 927
    move-object/from16 v45, v48

    .line 929
    move-object/from16 v48, v51

    .line 931
    move-object/from16 v51, v55

    .line 933
    move-object/from16 v55, v58

    .line 935
    move-object/from16 v58, v62

    .line 937
    move-object/from16 v62, v66

    .line 939
    move-object/from16 v66, v69

    .line 941
    move-object/from16 v69, v73

    .line 943
    move-object/from16 v73, v76

    .line 945
    move-object/from16 v76, v80

    .line 947
    move-object/from16 v80, v83

    .line 949
    move-object/from16 v83, v87

    .line 951
    move-object/from16 v87, v90

    .line 953
    move-object/from16 v90, v94

    .line 955
    move-object/from16 v94, v96

    .line 957
    move-object/from16 v96, v97

    .line 959
    move-object/from16 v97, v0

    .line 961
    move-object v12, v11

    .line 962
    move-object v11, v14

    .line 963
    move-object/from16 v14, v17

    .line 965
    move-object/from16 v17, v20

    .line 967
    move-object/from16 v20, v28

    .line 969
    move-object/from16 v28, v33

    .line 971
    move-object/from16 v33, v36

    .line 973
    move-object/from16 v36, v40

    .line 975
    move-object/from16 v40, v44

    .line 977
    move-object/from16 v44, v47

    .line 979
    move-object/from16 v47, v50

    .line 981
    move-object/from16 v50, v54

    .line 983
    move-object/from16 v54, v57

    .line 985
    move-object/from16 v57, v61

    .line 987
    move-object/from16 v61, v65

    .line 989
    move-object/from16 v65, v68

    .line 991
    move-object/from16 v68, v72

    .line 993
    move-object/from16 v72, v75

    .line 995
    move-object/from16 v75, v79

    .line 997
    move-object/from16 v79, v82

    .line 999
    move-object/from16 v82, v86

    .line 1001
    move-object/from16 v86, v89

    .line 1003
    move-object/from16 v89, v93

    .line 1005
    move-object/from16 v93, v3

    .line 1007
    move-object/from16 v3, v16

    .line 1009
    move-object/from16 v16, v19

    .line 1011
    move-object/from16 v19, v23

    .line 1013
    move-object/from16 v23, v26

    .line 1015
    move-object/from16 v26, v30

    .line 1017
    move-object/from16 v30, v34

    .line 1019
    move-object/from16 v34, v38

    .line 1021
    move-object/from16 v38, v42

    .line 1023
    move-object/from16 v42, v53

    .line 1025
    move-object/from16 v53, v56

    .line 1027
    move-object/from16 v56, v59

    .line 1029
    move-object/from16 v59, v63

    .line 1031
    move-object/from16 v63, v71

    .line 1033
    move-object/from16 v71, v74

    .line 1035
    move-object/from16 v74, v77

    .line 1037
    move-object/from16 v77, v85

    .line 1039
    move-object/from16 v85, v88

    .line 1041
    move-object/from16 v88, v91

    .line 1043
    move-object/from16 v91, v1

    .line 1045
    filled-new-array/range {v2 .. v104}, [[Ljava/lang/Object;

    .line 1048
    move-result-object v0

    .line 1049
    sput-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_sk;->a:[[Ljava/lang/Object;

    .line 1051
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
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 16
    const-string v0, "Minute"

    .line 18
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    const-string v0, "min\u00fatu"

    .line 23
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 26
    const-string v0, "min\u00faty"

    .line 28
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 31
    const-string v0, "min\u00fat"

    .line 33
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 36
    const-string v0, "min\u00fatou"

    .line 38
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 41
    const-string v0, "min\u00fatami"

    .line 43
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 46
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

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
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 57
    const-string v0, "Hour"

    .line 59
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    const-string v0, "hodinu"

    .line 64
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 67
    const-string v0, "hodiny"

    .line 69
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 72
    const-string v0, "hod\u00edn"

    .line 74
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 77
    const-string v0, "hodinou"

    .line 79
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 82
    const-string v0, "hodinami"

    .line 84
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 87
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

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
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 98
    const-string v0, "Day"

    .line 100
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    const-string v0, "de\u0148"

    .line 105
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 108
    const-string v0, "dni"

    .line 110
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 113
    const-string v0, "dn\u00ed"

    .line 115
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 118
    const-string v0, "d\u0148om"

    .line 120
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 123
    const-string v0, "d\u0148ami"

    .line 125
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 128
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

    .line 131
    move-result-object p1

    .line 132
    return-object p1

    .line 133
    :cond_2
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Week;

    .line 135
    if-eqz v0, :cond_3

    .line 137
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 139
    const-string v0, "Week"

    .line 141
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    const-string v0, "t\u00fd\u017ede\u0148"

    .line 146
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 149
    const-string v0, "t\u00fd\u017edne"

    .line 151
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 154
    const-string v0, "t\u00fd\u017ed\u0148ov"

    .line 156
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 159
    const-string v0, "t\u00fd\u017ed\u0148om"

    .line 161
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 164
    const-string v0, "t\u00fd\u017ed\u0148ami"

    .line 166
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 169
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

    .line 172
    move-result-object p1

    .line 173
    return-object p1

    .line 174
    :cond_3
    instance-of v0, p1, Lorg/ocpsoft/prettytime/units/Month;

    .line 176
    if-eqz v0, :cond_4

    .line 178
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 180
    const-string v0, "Month"

    .line 182
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 185
    const-string v0, "mesiac"

    .line 187
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 190
    const-string v0, "mesiace"

    .line 192
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 195
    const-string v0, "mesiacov"

    .line 197
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 200
    const-string v0, "mesiacom"

    .line 202
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 205
    const-string v0, "mesiacmi"

    .line 207
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 210
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

    .line 213
    move-result-object p1

    .line 214
    return-object p1

    .line 215
    :cond_4
    instance-of p1, p1, Lorg/ocpsoft/prettytime/units/Year;

    .line 217
    if-eqz p1, :cond_5

    .line 219
    new-instance p1, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 221
    const-string v0, "Year"

    .line 223
    invoke-direct {p1, v0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    const-string v0, "rok"

    .line 228
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 231
    const-string v0, "roky"

    .line 233
    invoke-virtual {p1, v0, v1, v2}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 236
    const-string v0, "rokov"

    .line 238
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->a(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 241
    const-string v0, "rokom"

    .line 243
    invoke-virtual {p1, v0, v5, v6}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 246
    const-string v0, "rokmi"

    .line 248
    invoke-virtual {p1, v0, v3, v4}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->c(Ljava/lang/String;J)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;

    .line 251
    invoke-virtual {p1, p0}, Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormatBuilder;->d(Ljava/util/ResourceBundle;)Lorg/ocpsoft/prettytime/i18n/Resources_sk$CsTimeFormat;

    .line 254
    move-result-object p1

    .line 255
    return-object p1

    .line 256
    :cond_5
    const/4 p1, 0x0

    .line 257
    return-object p1
.end method

.method public getContents()[[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lorg/ocpsoft/prettytime/i18n/Resources_sk;->a:[[Ljava/lang/Object;

    .line 3
    return-object v0
.end method
