.class Landroidx/work/impl/model/k$b;
.super Ljava/lang/Object;
.source "RawWorkInfoDao_Impl.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/model/k;->a(Lv3/g;)Lkotlinx/coroutines/flow/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Landroidx/work/impl/model/x$c;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lv3/g;

.field final synthetic b:Landroidx/work/impl/model/k;


# direct methods
.method constructor <init>(Landroidx/work/impl/model/k;Lv3/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$query"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/model/k$b;->b:Landroidx/work/impl/model/k;

    .line 3
    iput-object p2, p0, Landroidx/work/impl/model/k$b;->a:Lv3/g;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 64
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/impl/model/x$c;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/work/impl/model/k$b;->b:Landroidx/work/impl/model/k;

    .line 5
    invoke-static {v0}, Landroidx/work/impl/model/k;->h(Landroidx/work/impl/model/k;)Landroidx/room/u1;

    .line 8
    move-result-object v0

    .line 9
    iget-object v2, v1, Landroidx/work/impl/model/k$b;->a:Lv3/g;

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-static {v0, v2, v3, v4}, Landroidx/room/util/c;->l(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 16
    move-result-object v2

    .line 17
    :try_start_0
    const-string v0, "id"

    .line 19
    invoke-static {v2, v0}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 22
    move-result v0

    .line 23
    const-string v5, "state"

    .line 25
    invoke-static {v2, v5}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 28
    move-result v5

    .line 29
    const-string v6, "output"

    .line 31
    invoke-static {v2, v6}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 34
    move-result v6

    .line 35
    const-string v7, "initial_delay"

    .line 37
    invoke-static {v2, v7}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 40
    move-result v7

    .line 41
    const-string v8, "interval_duration"

    .line 43
    invoke-static {v2, v8}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 46
    move-result v8

    .line 47
    const-string v9, "flex_duration"

    .line 49
    invoke-static {v2, v9}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 52
    move-result v9

    .line 53
    const-string v10, "run_attempt_count"

    .line 55
    invoke-static {v2, v10}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 58
    move-result v10

    .line 59
    const-string v11, "backoff_policy"

    .line 61
    invoke-static {v2, v11}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 64
    move-result v11

    .line 65
    const-string v12, "backoff_delay_duration"

    .line 67
    invoke-static {v2, v12}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 70
    move-result v12

    .line 71
    const-string v13, "last_enqueue_time"

    .line 73
    invoke-static {v2, v13}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 76
    move-result v13

    .line 77
    const-string v14, "period_count"

    .line 79
    invoke-static {v2, v14}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 82
    move-result v14

    .line 83
    const-string v15, "generation"

    .line 85
    invoke-static {v2, v15}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 88
    move-result v15

    .line 89
    const-string v3, "next_schedule_time_override"

    .line 91
    invoke-static {v2, v3}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 94
    move-result v3

    .line 95
    const-string v4, "stop_reason"

    .line 97
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 100
    move-result v4

    .line 101
    move/from16 v16, v4

    .line 103
    const-string v4, "required_network_type"

    .line 105
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 108
    move-result v4

    .line 109
    move/from16 v17, v4

    .line 111
    const-string v4, "required_network_request"

    .line 113
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 116
    move-result v4

    .line 117
    move/from16 v18, v4

    .line 119
    const-string v4, "requires_charging"

    .line 121
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 124
    move-result v4

    .line 125
    move/from16 v19, v4

    .line 127
    const-string v4, "requires_device_idle"

    .line 129
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 132
    move-result v4

    .line 133
    move/from16 v20, v4

    .line 135
    const-string v4, "requires_battery_not_low"

    .line 137
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 140
    move-result v4

    .line 141
    move/from16 v21, v4

    .line 143
    const-string v4, "requires_storage_not_low"

    .line 145
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 148
    move-result v4

    .line 149
    move/from16 v22, v4

    .line 151
    const-string v4, "trigger_content_update_delay"

    .line 153
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 156
    move-result v4

    .line 157
    move/from16 v23, v4

    .line 159
    const-string v4, "trigger_max_content_delay"

    .line 161
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 164
    move-result v4

    .line 165
    move/from16 v24, v4

    .line 167
    const-string v4, "content_uri_triggers"

    .line 169
    invoke-static {v2, v4}, Landroidx/room/util/b;->d(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 172
    move-result v4

    .line 173
    move/from16 v25, v4

    .line 175
    new-instance v4, Ljava/util/HashMap;

    .line 177
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 180
    move/from16 v26, v3

    .line 182
    new-instance v3, Ljava/util/HashMap;

    .line 184
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 187
    :goto_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 190
    move-result v27

    .line 191
    if-eqz v27, :cond_2

    .line 193
    move/from16 v27, v15

    .line 195
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 198
    move-result-object v15

    .line 199
    invoke-virtual {v4, v15}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 202
    move-result v28

    .line 203
    if-nez v28, :cond_0

    .line 205
    move/from16 v28, v14

    .line 207
    new-instance v14, Ljava/util/ArrayList;

    .line 209
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 212
    invoke-virtual {v4, v15, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    goto :goto_1

    .line 216
    :catchall_0
    move-exception v0

    .line 217
    goto/16 :goto_2a

    .line 219
    :cond_0
    move/from16 v28, v14

    .line 221
    :goto_1
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 224
    move-result-object v14

    .line 225
    invoke-virtual {v3, v14}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 228
    move-result v15

    .line 229
    if-nez v15, :cond_1

    .line 231
    new-instance v15, Ljava/util/ArrayList;

    .line 233
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 236
    invoke-virtual {v3, v14, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    :cond_1
    move/from16 v15, v27

    .line 241
    move/from16 v14, v28

    .line 243
    goto :goto_0

    .line 244
    :cond_2
    move/from16 v28, v14

    .line 246
    move/from16 v27, v15

    .line 248
    const/4 v14, -0x1

    .line 249
    invoke-interface {v2, v14}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 252
    iget-object v15, v1, Landroidx/work/impl/model/k$b;->b:Landroidx/work/impl/model/k;

    .line 254
    invoke-static {v15, v4}, Landroidx/work/impl/model/k;->i(Landroidx/work/impl/model/k;Ljava/util/HashMap;)V

    .line 257
    iget-object v15, v1, Landroidx/work/impl/model/k$b;->b:Landroidx/work/impl/model/k;

    .line 259
    invoke-static {v15, v3}, Landroidx/work/impl/model/k;->j(Landroidx/work/impl/model/k;Ljava/util/HashMap;)V

    .line 262
    new-instance v15, Ljava/util/ArrayList;

    .line 264
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 267
    move-result v14

    .line 268
    invoke-direct {v15, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 271
    :goto_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 274
    move-result v14

    .line 275
    if-eqz v14, :cond_1e

    .line 277
    const/4 v14, -0x1

    .line 278
    if-ne v0, v14, :cond_3

    .line 280
    const/16 v31, 0x0

    .line 282
    goto :goto_3

    .line 283
    :cond_3
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 286
    move-result-object v29

    .line 287
    move-object/from16 v31, v29

    .line 289
    :goto_3
    if-ne v5, v14, :cond_4

    .line 291
    const/16 v32, 0x0

    .line 293
    goto :goto_4

    .line 294
    :cond_4
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 297
    move-result v29

    .line 298
    invoke-static/range {v29 .. v29}, Landroidx/work/impl/model/h0;->g(I)Landroidx/work/z0$c;

    .line 301
    move-result-object v29

    .line 302
    move-object/from16 v32, v29

    .line 304
    :goto_4
    if-ne v6, v14, :cond_5

    .line 306
    const/16 v33, 0x0

    .line 308
    goto :goto_5

    .line 309
    :cond_5
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getBlob(I)[B

    .line 312
    move-result-object v29

    .line 313
    invoke-static/range {v29 .. v29}, Landroidx/work/g;->b([B)Landroidx/work/g;

    .line 316
    move-result-object v29

    .line 317
    move-object/from16 v33, v29

    .line 319
    :goto_5
    const-wide/16 v29, 0x0

    .line 321
    if-ne v7, v14, :cond_6

    .line 323
    move-wide/from16 v34, v29

    .line 325
    goto :goto_6

    .line 326
    :cond_6
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 329
    move-result-wide v34

    .line 330
    :goto_6
    if-ne v8, v14, :cond_7

    .line 332
    move-wide/from16 v36, v29

    .line 334
    goto :goto_7

    .line 335
    :cond_7
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 338
    move-result-wide v36

    .line 339
    :goto_7
    if-ne v9, v14, :cond_8

    .line 341
    move-wide/from16 v38, v29

    .line 343
    goto :goto_8

    .line 344
    :cond_8
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 347
    move-result-wide v38

    .line 348
    :goto_8
    const/16 v40, 0x0

    .line 350
    if-ne v10, v14, :cond_9

    .line 352
    move/from16 v41, v40

    .line 354
    goto :goto_9

    .line 355
    :cond_9
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 358
    move-result v41

    .line 359
    :goto_9
    if-ne v11, v14, :cond_a

    .line 361
    const/16 v42, 0x0

    .line 363
    goto :goto_a

    .line 364
    :cond_a
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 367
    move-result v42

    .line 368
    invoke-static/range {v42 .. v42}, Landroidx/work/impl/model/h0;->d(I)Landroidx/work/a;

    .line 371
    move-result-object v42

    .line 372
    :goto_a
    if-ne v12, v14, :cond_b

    .line 374
    move-wide/from16 v43, v29

    .line 376
    goto :goto_b

    .line 377
    :cond_b
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 380
    move-result-wide v43

    .line 381
    :goto_b
    if-ne v13, v14, :cond_c

    .line 383
    move-wide/from16 v45, v29

    .line 385
    :goto_c
    move/from16 v1, v28

    .line 387
    goto :goto_d

    .line 388
    :cond_c
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 391
    move-result-wide v45

    .line 392
    goto :goto_c

    .line 393
    :goto_d
    if-ne v1, v14, :cond_d

    .line 395
    move/from16 v47, v40

    .line 397
    :goto_e
    move/from16 v28, v1

    .line 399
    move/from16 v1, v27

    .line 401
    goto :goto_f

    .line 402
    :cond_d
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 405
    move-result v28

    .line 406
    move/from16 v47, v28

    .line 408
    goto :goto_e

    .line 409
    :goto_f
    if-ne v1, v14, :cond_e

    .line 411
    move/from16 v48, v40

    .line 413
    :goto_10
    move/from16 v27, v1

    .line 415
    move/from16 v1, v26

    .line 417
    goto :goto_11

    .line 418
    :cond_e
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 421
    move-result v27

    .line 422
    move/from16 v48, v27

    .line 424
    goto :goto_10

    .line 425
    :goto_11
    if-ne v1, v14, :cond_f

    .line 427
    move-wide/from16 v49, v29

    .line 429
    :goto_12
    move/from16 v26, v1

    .line 431
    move/from16 v1, v16

    .line 433
    goto :goto_13

    .line 434
    :cond_f
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 437
    move-result-wide v49

    .line 438
    goto :goto_12

    .line 439
    :goto_13
    if-ne v1, v14, :cond_10

    .line 441
    move/from16 v51, v40

    .line 443
    :goto_14
    move/from16 v16, v1

    .line 445
    move/from16 v1, v17

    .line 447
    goto :goto_15

    .line 448
    :cond_10
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 451
    move-result v16

    .line 452
    move/from16 v51, v16

    .line 454
    goto :goto_14

    .line 455
    :goto_15
    if-ne v1, v14, :cond_11

    .line 457
    const/16 v54, 0x0

    .line 459
    :goto_16
    move/from16 v17, v1

    .line 461
    move/from16 v1, v18

    .line 463
    goto :goto_17

    .line 464
    :cond_11
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 467
    move-result v17

    .line 468
    invoke-static/range {v17 .. v17}, Landroidx/work/impl/model/h0;->e(I)Landroidx/work/f0;

    .line 471
    move-result-object v17

    .line 472
    move-object/from16 v54, v17

    .line 474
    goto :goto_16

    .line 475
    :goto_17
    if-ne v1, v14, :cond_12

    .line 477
    const/16 v53, 0x0

    .line 479
    :goto_18
    move/from16 v18, v1

    .line 481
    move/from16 v1, v19

    .line 483
    goto :goto_19

    .line 484
    :cond_12
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 487
    move-result-object v18

    .line 488
    invoke-static/range {v18 .. v18}, Landroidx/work/impl/model/h0;->l([B)Landroidx/work/impl/utils/d0;

    .line 491
    move-result-object v18

    .line 492
    move-object/from16 v53, v18

    .line 494
    goto :goto_18

    .line 495
    :goto_19
    if-ne v1, v14, :cond_13

    .line 497
    move/from16 v55, v40

    .line 499
    :goto_1a
    move/from16 v19, v1

    .line 501
    move/from16 v1, v20

    .line 503
    goto :goto_1c

    .line 504
    :cond_13
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 507
    move-result v19

    .line 508
    if-eqz v19, :cond_14

    .line 510
    const/16 v19, 0x1

    .line 512
    goto :goto_1b

    .line 513
    :cond_14
    move/from16 v19, v40

    .line 515
    :goto_1b
    move/from16 v55, v19

    .line 517
    goto :goto_1a

    .line 518
    :goto_1c
    if-ne v1, v14, :cond_15

    .line 520
    move/from16 v56, v40

    .line 522
    :goto_1d
    move/from16 v20, v1

    .line 524
    move/from16 v1, v21

    .line 526
    goto :goto_1f

    .line 527
    :cond_15
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 530
    move-result v20

    .line 531
    if-eqz v20, :cond_16

    .line 533
    const/16 v20, 0x1

    .line 535
    goto :goto_1e

    .line 536
    :cond_16
    move/from16 v20, v40

    .line 538
    :goto_1e
    move/from16 v56, v20

    .line 540
    goto :goto_1d

    .line 541
    :goto_1f
    if-ne v1, v14, :cond_17

    .line 543
    move/from16 v57, v40

    .line 545
    :goto_20
    move/from16 v21, v1

    .line 547
    move/from16 v1, v22

    .line 549
    goto :goto_22

    .line 550
    :cond_17
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 553
    move-result v21

    .line 554
    if-eqz v21, :cond_18

    .line 556
    const/16 v21, 0x1

    .line 558
    goto :goto_21

    .line 559
    :cond_18
    move/from16 v21, v40

    .line 561
    :goto_21
    move/from16 v57, v21

    .line 563
    goto :goto_20

    .line 564
    :goto_22
    if-ne v1, v14, :cond_1a

    .line 566
    :cond_19
    :goto_23
    move/from16 v22, v1

    .line 568
    move/from16 v1, v23

    .line 570
    move/from16 v58, v40

    .line 572
    goto :goto_24

    .line 573
    :cond_1a
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    .line 576
    move-result v22

    .line 577
    if-eqz v22, :cond_19

    .line 579
    const/16 v40, 0x1

    .line 581
    goto :goto_23

    .line 582
    :goto_24
    if-ne v1, v14, :cond_1b

    .line 584
    move-wide/from16 v59, v29

    .line 586
    :goto_25
    move/from16 v23, v1

    .line 588
    move/from16 v1, v24

    .line 590
    goto :goto_26

    .line 591
    :cond_1b
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 594
    move-result-wide v59

    .line 595
    goto :goto_25

    .line 596
    :goto_26
    if-ne v1, v14, :cond_1c

    .line 598
    :goto_27
    move/from16 v24, v1

    .line 600
    move/from16 v1, v25

    .line 602
    move-wide/from16 v61, v29

    .line 604
    goto :goto_28

    .line 605
    :cond_1c
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 608
    move-result-wide v29

    .line 609
    goto :goto_27

    .line 610
    :goto_28
    if-ne v1, v14, :cond_1d

    .line 612
    const/16 v63, 0x0

    .line 614
    goto :goto_29

    .line 615
    :cond_1d
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getBlob(I)[B

    .line 618
    move-result-object v25

    .line 619
    invoke-static/range {v25 .. v25}, Landroidx/work/impl/model/h0;->b([B)Ljava/util/Set;

    .line 622
    move-result-object v25

    .line 623
    move-object/from16 v63, v25

    .line 625
    :goto_29
    new-instance v52, Landroidx/work/e;

    .line 627
    invoke-direct/range {v52 .. v63}, Landroidx/work/e;-><init>(Landroidx/work/impl/utils/d0;Landroidx/work/f0;ZZZZJJLjava/util/Set;)V

    .line 630
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 633
    move-result-object v14

    .line 634
    invoke-virtual {v4, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 637
    move-result-object v14

    .line 638
    check-cast v14, Ljava/util/ArrayList;

    .line 640
    move/from16 v25, v1

    .line 642
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 645
    move-result-object v1

    .line 646
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 649
    move-result-object v1

    .line 650
    move-object/from16 v53, v1

    .line 652
    check-cast v53, Ljava/util/ArrayList;

    .line 654
    new-instance v30, Landroidx/work/impl/model/x$c;

    .line 656
    move-object/from16 v40, v52

    .line 658
    move-object/from16 v52, v14

    .line 660
    invoke-direct/range {v30 .. v53}, Landroidx/work/impl/model/x$c;-><init>(Ljava/lang/String;Landroidx/work/z0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V

    .line 663
    move-object/from16 v1, v30

    .line 665
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 668
    move-object/from16 v1, p0

    .line 670
    goto/16 :goto_2

    .line 672
    :cond_1e
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 675
    return-object v15

    .line 676
    :goto_2a
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 679
    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/work/impl/model/k$b;->a()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
