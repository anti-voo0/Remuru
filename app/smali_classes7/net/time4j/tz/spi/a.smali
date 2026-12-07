.class public Lnet/time4j/tz/spi/a;
.super Ljava/lang/Object;
.source "TimezoneRepositoryProviderSPI.java"

# interfaces
.implements Lnet/time4j/tz/r;
.implements Lnet/time4j/scale/c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lnet/time4j/l0;

.field private final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lnet/time4j/base/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const-string v0, "Classloader cannot access tz-repository: "

    .line 5
    const-string v2, "Path to tz-repository not found: "

    .line 7
    const-string v3, "tzrepo/"

    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    const-string v4, ""

    .line 14
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 17
    move-result-object v5

    .line 18
    invoke-virtual {v5}, Lnet/time4j/engine/j0;->n0()Lnet/time4j/engine/m0;

    .line 21
    move-result-object v5

    .line 22
    check-cast v5, Lnet/time4j/l0;

    .line 24
    new-instance v6, Ljava/util/HashMap;

    .line 26
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 29
    new-instance v7, Ljava/util/HashMap;

    .line 31
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 34
    const-string v8, "net.time4j.scale.leapseconds.path"

    .line 36
    invoke-static {v8}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v8

    .line 40
    const/4 v9, 0x1

    .line 41
    const/4 v10, 0x0

    .line 42
    if-eqz v8, :cond_0

    .line 44
    move v8, v9

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move v8, v10

    .line 47
    :goto_0
    if-eqz v8, :cond_1

    .line 49
    sget-object v11, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 51
    iput-object v11, v1, Lnet/time4j/tz/spi/a;->f:Ljava/util/Map;

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    new-instance v11, Ljava/util/LinkedHashMap;

    .line 56
    const/16 v12, 0x32

    .line 58
    invoke-direct {v11, v12}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 61
    iput-object v11, v1, Lnet/time4j/tz/spi/a;->f:Ljava/util/Map;

    .line 63
    :goto_1
    const-string v11, "net.time4j.tz.repository.path"

    .line 65
    invoke-static {v11}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object v11

    .line 69
    const-string v12, "net.time4j.tz.repository.version"

    .line 71
    invoke-static {v12}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v12

    .line 75
    const-string v13, "tzdata"

    .line 77
    if-nez v12, :cond_2

    .line 79
    const-string v12, "tzdata.repository"

    .line 81
    goto :goto_2

    .line 82
    :cond_2
    const-string v14, ".repository"

    .line 84
    invoke-static {v13, v12, v14}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v12

    .line 88
    :goto_2
    :try_start_0
    new-instance v15, Ljava/lang/StringBuilder;

    .line 90
    invoke-direct {v15, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    move-result-object v3

    .line 100
    if-eqz v11, :cond_5

    .line 102
    new-instance v15, Ljava/io/File;

    .line 104
    invoke-direct {v15, v11, v12}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    invoke-virtual {v15}, Ljava/io/File;->isAbsolute()Z

    .line 110
    move-result v11

    .line 111
    if-eqz v11, :cond_4

    .line 113
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 116
    move-result v11

    .line 117
    if-eqz v11, :cond_3

    .line 119
    invoke-virtual {v15}, Ljava/io/File;->toURI()Ljava/net/URI;

    .line 122
    move-result-object v2

    .line 123
    goto :goto_3

    .line 124
    :catchall_0
    move-exception v0

    .line 125
    const/4 v14, 0x0

    .line 126
    goto/16 :goto_c

    .line 128
    :catch_0
    move-exception v0

    .line 129
    move-object v2, v4

    .line 130
    const/4 v14, 0x0

    .line 131
    goto/16 :goto_a

    .line 133
    :cond_3
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 135
    new-instance v3, Ljava/lang/StringBuilder;

    .line 137
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    move-result-object v2

    .line 147
    invoke-direct {v0, v2}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 150
    throw v0

    .line 151
    :cond_4
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 154
    move-result-object v2

    .line 155
    invoke-static {}, Lnet/time4j/tz/spi/a;->m()Ljava/lang/Class;

    .line 158
    move-result-object v11

    .line 159
    invoke-virtual {v15}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 162
    move-result-object v12

    .line 163
    invoke-virtual {v2, v13, v11, v12}, Lnet/time4j/base/d;->f(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URI;

    .line 166
    move-result-object v2

    .line 167
    goto :goto_3

    .line 168
    :cond_5
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 171
    move-result-object v2

    .line 172
    invoke-static {}, Lnet/time4j/tz/spi/a;->m()Ljava/lang/Class;

    .line 175
    move-result-object v11

    .line 176
    invoke-virtual {v2, v13, v11, v3}, Lnet/time4j/base/d;->f(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URI;

    .line 179
    move-result-object v2

    .line 180
    :goto_3
    if-eqz v2, :cond_6

    .line 182
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 185
    move-result-object v11

    .line 186
    invoke-virtual {v11, v2, v9}, Lnet/time4j/base/d;->e(Ljava/net/URI;Z)Ljava/io/InputStream;

    .line 189
    move-result-object v9
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 190
    :try_start_1
    invoke-virtual {v2}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 193
    move-result-object v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 194
    goto :goto_5

    .line 195
    :catchall_1
    move-exception v0

    .line 196
    move-object v14, v9

    .line 197
    goto/16 :goto_c

    .line 199
    :catch_1
    move-exception v0

    .line 200
    move-object v2, v4

    .line 201
    :goto_4
    move-object v14, v9

    .line 202
    goto/16 :goto_a

    .line 204
    :cond_6
    move-object v2, v4

    .line 205
    const/4 v9, 0x0

    .line 206
    :goto_5
    if-nez v9, :cond_8

    .line 208
    :try_start_2
    invoke-static {}, Lnet/time4j/tz/spi/a;->m()Ljava/lang/Class;

    .line 211
    move-result-object v11

    .line 212
    invoke-virtual {v11}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 215
    move-result-object v11

    .line 216
    invoke-virtual {v11, v3}, Ljava/lang/ClassLoader;->getResource(Ljava/lang/String;)Ljava/net/URL;

    .line 219
    move-result-object v11

    .line 220
    if-eqz v11, :cond_7

    .line 222
    invoke-virtual {v11}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0, v10}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 229
    invoke-virtual {v0}, Ljava/net/URLConnection;->connect()V

    .line 232
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 235
    move-result-object v9

    .line 236
    invoke-virtual {v11}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 239
    move-result-object v2

    .line 240
    goto :goto_6

    .line 241
    :catch_2
    move-exception v0

    .line 242
    goto :goto_4

    .line 243
    :cond_7
    new-instance v8, Ljava/io/FileNotFoundException;

    .line 245
    new-instance v10, Ljava/lang/StringBuilder;

    .line 247
    invoke-direct {v10, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 250
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    move-result-object v0

    .line 257
    invoke-direct {v8, v0}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 260
    throw v8
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 261
    :cond_8
    :goto_6
    :try_start_3
    new-instance v0, Ljava/io/DataInputStream;

    .line 263
    invoke-direct {v0, v9}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    .line 266
    invoke-static {v0, v2}, Lnet/time4j/tz/spi/a;->j(Ljava/io/DataInputStream;Ljava/lang/String;)V

    .line 269
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 276
    move-result v11

    .line 277
    new-instance v12, Ljava/util/ArrayList;

    .line 279
    invoke-direct {v12, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 282
    move v13, v10

    .line 283
    :goto_7
    if-ge v13, v11, :cond_b

    .line 285
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 288
    move-result-object v15

    .line 289
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readInt()I

    .line 292
    move-result v10

    .line 293
    new-array v14, v10, [B
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 295
    move-object/from16 v16, v2

    .line 297
    move-object/from16 v17, v3

    .line 299
    const/4 v2, 0x0

    .line 300
    :cond_9
    sub-int v3, v10, v2

    .line 302
    :try_start_4
    invoke-virtual {v0, v14, v2, v3}, Ljava/io/DataInputStream;->read([BII)I

    .line 305
    move-result v3

    .line 306
    add-int/2addr v2, v3

    .line 307
    const/4 v3, -0x1

    .line 308
    if-eq v2, v3, :cond_a

    .line 310
    if-gt v10, v2, :cond_9

    .line 312
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    invoke-virtual {v6, v15, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    add-int/lit8 v13, v13, 0x1

    .line 320
    move-object/from16 v2, v16

    .line 322
    move-object/from16 v3, v17

    .line 324
    const/4 v10, 0x0

    .line 325
    goto :goto_7

    .line 326
    :catch_3
    move-exception v0

    .line 327
    move-object v14, v9

    .line 328
    move-object/from16 v2, v16

    .line 330
    goto/16 :goto_a

    .line 332
    :cond_a
    new-instance v0, Ljava/io/EOFException;

    .line 334
    new-instance v2, Ljava/lang/StringBuilder;

    .line 336
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 339
    const-string v3, "Incomplete data: "

    .line 341
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    move-result-object v2

    .line 351
    invoke-direct {v0, v2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 354
    throw v0

    .line 355
    :catch_4
    move-exception v0

    .line 356
    move-object/from16 v16, v2

    .line 358
    goto/16 :goto_4

    .line 360
    :cond_b
    move-object/from16 v16, v2

    .line 362
    move-object/from16 v17, v3

    .line 364
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    .line 367
    move-result v2

    .line 368
    const/4 v3, 0x0

    .line 369
    :goto_8
    if-ge v3, v2, :cond_c

    .line 371
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 374
    move-result-object v10

    .line 375
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    .line 378
    move-result v11

    .line 379
    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 382
    move-result-object v11

    .line 383
    check-cast v11, Ljava/lang/String;

    .line 385
    invoke-virtual {v7, v10, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    add-int/lit8 v3, v3, 0x1

    .line 390
    goto :goto_8

    .line 391
    :cond_c
    if-nez v8, :cond_e

    .line 393
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    .line 396
    move-result v2

    .line 397
    const/4 v10, 0x0

    .line 398
    :goto_9
    if-ge v10, v2, :cond_d

    .line 400
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    .line 403
    move-result v3

    .line 404
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    .line 407
    move-result v8

    .line 408
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    .line 411
    move-result v11

    .line 412
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    .line 415
    move-result v12

    .line 416
    iget-object v13, v1, Lnet/time4j/tz/spi/a;->f:Ljava/util/Map;

    .line 418
    invoke-static {v3, v8, v11}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 421
    move-result-object v3

    .line 422
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 425
    move-result-object v8

    .line 426
    invoke-interface {v13, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    add-int/lit8 v10, v10, 0x1

    .line 431
    goto :goto_9

    .line 432
    :cond_d
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readShort()S

    .line 435
    move-result v2

    .line 436
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    .line 439
    move-result v3

    .line 440
    invoke-virtual {v0}, Ljava/io/DataInputStream;->readByte()B

    .line 443
    move-result v0

    .line 444
    invoke-static {v2, v3, v0}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 447
    move-result-object v5
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 448
    :cond_e
    if-eqz v9, :cond_f

    .line 450
    :try_start_5
    invoke-virtual {v9}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_5

    .line 453
    :catch_5
    :cond_f
    move-object/from16 v2, v16

    .line 455
    move-object/from16 v4, v17

    .line 457
    const/4 v14, 0x0

    .line 458
    goto :goto_b

    .line 459
    :goto_a
    :try_start_6
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 461
    new-instance v8, Ljava/lang/StringBuilder;

    .line 463
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 466
    const-string v9, "[ERROR] TZ-repository not available. => "

    .line 468
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 471
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 474
    move-result-object v9

    .line 475
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    move-result-object v8

    .line 482
    invoke-direct {v3, v8, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 485
    if-eqz v14, :cond_10

    .line 487
    :try_start_7
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    .line 490
    :catch_6
    :cond_10
    move-object v14, v3

    .line 491
    :goto_b
    if-nez v14, :cond_11

    .line 493
    iput-object v4, v1, Lnet/time4j/tz/spi/a;->a:Ljava/lang/String;

    .line 495
    iput-object v2, v1, Lnet/time4j/tz/spi/a;->b:Ljava/lang/String;

    .line 497
    invoke-static {v6}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 500
    move-result-object v0

    .line 501
    iput-object v0, v1, Lnet/time4j/tz/spi/a;->c:Ljava/util/Map;

    .line 503
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 506
    move-result-object v0

    .line 507
    iput-object v0, v1, Lnet/time4j/tz/spi/a;->d:Ljava/util/Map;

    .line 509
    iput-object v5, v1, Lnet/time4j/tz/spi/a;->e:Lnet/time4j/l0;

    .line 511
    return-void

    .line 512
    :cond_11
    throw v14

    .line 513
    :catchall_2
    move-exception v0

    .line 514
    :goto_c
    if-eqz v14, :cond_12

    .line 516
    :try_start_8
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_7

    .line 519
    :catch_7
    :cond_12
    throw v0
.end method

.method private static j(Ljava/io/DataInputStream;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 20
    move-result v4

    .line 21
    invoke-virtual {p0}, Ljava/io/DataInputStream;->readByte()B

    .line 24
    move-result p0

    .line 25
    const/16 v5, 0x74

    .line 27
    if-ne v0, v5, :cond_0

    .line 29
    const/16 v0, 0x7a

    .line 31
    if-ne v1, v0, :cond_0

    .line 33
    const/16 v0, 0x72

    .line 35
    if-ne v2, v0, :cond_0

    .line 37
    const/16 v0, 0x65

    .line 39
    if-ne v3, v0, :cond_0

    .line 41
    const/16 v0, 0x70

    .line 43
    if-ne v4, v0, :cond_0

    .line 45
    const/16 v0, 0x6f

    .line 47
    if-ne p0, v0, :cond_0

    .line 49
    return-void

    .line 50
    :cond_0
    new-instance p0, Ljava/io/IOException;

    .line 52
    const-string v0, "Invalid tz-repository: "

    .line 54
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0
.end method

.method private static m()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "test.environment"

    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->getBoolean(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    :try_start_0
    const-string v0, "net.time4j.tz.spi.RepositoryTest"

    .line 11
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    new-instance v1, Ljava/lang/AssertionError;

    .line 19
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 22
    throw v1

    .line 23
    :cond_0
    const-class v0, Lnet/time4j/tz/spi/a;

    .line 25
    return-object v0
.end method


# virtual methods
.method public a()Lnet/time4j/tz/s;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->f:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 9
    return v0
.end method

.method public bridge synthetic c()Lnet/time4j/base/a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/tz/spi/a;->l()Lnet/time4j/l0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->d:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public bridge synthetic g(III)Lnet/time4j/base/a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/tz/spi/a;->k(III)Lnet/time4j/l0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "TZDB"

    .line 3
    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public h()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->c:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lnet/time4j/base/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->f:Ljava/util/Map;

    .line 3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k(III)Lnet/time4j/l0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l()Lnet/time4j/l0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->e:Lnet/time4j/l0;

    .line 3
    return-object v0
.end method

.method public load(Ljava/lang/String;)Lnet/time4j/tz/m;
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lnet/time4j/tz/spi/a;->c:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, [B

    .line 9
    if-eqz p1, :cond_0

    .line 11
    new-instance v0, Ljava/io/ObjectInputStream;

    .line 13
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 15
    invoke-direct {v1, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 18
    invoke-direct {v0, v1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 21
    invoke-virtual {v0}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lnet/time4j/tz/m;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return-object p1

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :catch_1
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    goto :goto_2

    .line 36
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 39
    :cond_0
    :goto_2
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "TZ-REPOSITORY("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lnet/time4j/tz/spi/a;->a:Ljava/lang/String;

    .line 10
    const-string v2, ")"

    .line 12
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
