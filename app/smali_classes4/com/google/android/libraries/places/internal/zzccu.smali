.class final Lcom/google/android/libraries/places/internal/zzccu;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"

# interfaces
.implements Lcom/google/android/libraries/places/internal/zzccm;


# instance fields
.field final zza:Lcom/google/android/libraries/places/internal/zzccp;

.field private final zzb:Lcom/google/android/libraries/places/internal/zzcew;

.field private final zzc:Lcom/google/android/libraries/places/internal/zzccs;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzcew;IZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzccu;->zzb:Lcom/google/android/libraries/places/internal/zzcew;

    .line 6
    new-instance p2, Lcom/google/android/libraries/places/internal/zzccs;

    .line 8
    invoke-direct {p2, p1}, Lcom/google/android/libraries/places/internal/zzccs;-><init>(Lcom/google/android/libraries/places/internal/zzcew;)V

    .line 11
    iput-object p2, p0, Lcom/google/android/libraries/places/internal/zzccu;->zzc:Lcom/google/android/libraries/places/internal/zzccs;

    .line 13
    new-instance p1, Lcom/google/android/libraries/places/internal/zzccp;

    .line 15
    const/16 p3, 0x1000

    .line 17
    invoke-direct {p1, p3, p3, p2}, Lcom/google/android/libraries/places/internal/zzccp;-><init>(IILcom/google/android/libraries/places/internal/zzcfk;)V

    .line 20
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzccu;->zza:Lcom/google/android/libraries/places/internal/zzccp;

    .line 22
    return-void
.end method

.method private final zzb(ISBI)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzccu;->zzc:Lcom/google/android/libraries/places/internal/zzccs;

    .line 3
    iput p1, v0, Lcom/google/android/libraries/places/internal/zzccs;->zzd:I

    .line 5
    iput p1, v0, Lcom/google/android/libraries/places/internal/zzccs;->zza:I

    .line 7
    iput-short p2, v0, Lcom/google/android/libraries/places/internal/zzccs;->zze:S

    .line 9
    iput-byte p3, v0, Lcom/google/android/libraries/places/internal/zzccs;->zzb:B

    .line 11
    iput p4, v0, Lcom/google/android/libraries/places/internal/zzccs;->zzc:I

    .line 13
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzccu;->zza:Lcom/google/android/libraries/places/internal/zzccp;

    .line 15
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccp;->zzb()V

    .line 18
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzccp;->zzc()Ljava/util/List;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method private final zzc(Lcom/google/android/libraries/places/internal/zzccl;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/libraries/places/internal/zzccu;->zzb:Lcom/google/android/libraries/places/internal/zzcew;

    .line 3
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 6
    invoke-interface {p1}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 9
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzccu;->zzb:Lcom/google/android/libraries/places/internal/zzcew;

    .line 3
    invoke-interface {v0}, Ljava/nio/channels/Channel;->close()V

    .line 6
    return-void
.end method

.method public final zza(Lcom/google/android/libraries/places/internal/zzccl;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    iget-object v3, v0, Lcom/google/android/libraries/places/internal/zzccu;->zzb:Lcom/google/android/libraries/places/internal/zzcew;

    .line 8
    const-wide/16 v4, 0x9

    .line 10
    invoke-interface {v3, v4, v5}, Lcom/google/android/libraries/places/internal/zzcew;->zzg(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    iget-object v4, v0, Lcom/google/android/libraries/places/internal/zzccu;->zzb:Lcom/google/android/libraries/places/internal/zzcew;

    .line 15
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzccw;->zzf(Lcom/google/android/libraries/places/internal/zzcew;)I

    .line 18
    move-result v6

    .line 19
    const/16 v3, 0x4000

    .line 21
    if-gt v6, v3, :cond_22

    .line 23
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 26
    move-result v5

    .line 27
    and-int/lit16 v5, v5, 0xff

    .line 29
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 32
    move-result v7

    .line 33
    and-int/lit16 v7, v7, 0xff

    .line 35
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 38
    move-result v8

    .line 39
    int-to-byte v5, v5

    .line 40
    int-to-byte v7, v7

    .line 41
    const v9, 0x7fffffff

    .line 44
    and-int/2addr v8, v9

    .line 45
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzccw;->zzg()Ljava/util/logging/Logger;

    .line 48
    move-result-object v10

    .line 49
    sget-object v11, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 51
    invoke-virtual {v10, v11}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 54
    move-result v10

    .line 55
    const/4 v12, 0x1

    .line 56
    if-eqz v10, :cond_0

    .line 58
    invoke-static {v12, v8, v6, v5, v7}, Lcom/google/android/libraries/places/internal/zzcct;->zza(ZIIBB)Ljava/lang/String;

    .line 61
    move-result-object v10

    .line 62
    const-string v13, "nextFrame"

    .line 64
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzccw;->zzg()Ljava/util/logging/Logger;

    .line 67
    move-result-object v14

    .line 68
    const-string v15, "io.grpc.okhttp.internal.framed.Http2$Reader"

    .line 70
    invoke-virtual {v14, v11, v15, v13, v10}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    :cond_0
    const/4 v10, 0x4

    .line 74
    const/16 v11, 0x8

    .line 76
    packed-switch v5, :pswitch_data_0

    .line 79
    int-to-long v1, v6

    .line 80
    invoke-interface {v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzcew;->zzt(J)V

    .line 83
    goto/16 :goto_8

    .line 85
    :pswitch_0
    if-ne v6, v10, :cond_2

    .line 87
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 90
    move-result v3

    .line 91
    int-to-long v3, v3

    .line 92
    const-wide/32 v5, 0x7fffffff

    .line 95
    and-long/2addr v3, v5

    .line 96
    const-wide/16 v5, 0x0

    .line 98
    cmp-long v5, v3, v5

    .line 100
    if-eqz v5, :cond_1

    .line 102
    invoke-interface {v1, v8, v3, v4}, Lcom/google/android/libraries/places/internal/zzccl;->zzg(IJ)V

    .line 105
    goto/16 :goto_8

    .line 107
    :cond_1
    new-array v1, v2, [Ljava/lang/Object;

    .line 109
    const-string v2, "windowSizeIncrement was 0"

    .line 111
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 114
    move-result-object v1

    .line 115
    throw v1

    .line 116
    :cond_2
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v1

    .line 120
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 123
    move-result-object v1

    .line 124
    const-string v2, "TYPE_WINDOW_UPDATE length !=4: %s"

    .line 126
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 129
    move-result-object v1

    .line 130
    throw v1

    .line 131
    :pswitch_1
    if-lt v6, v11, :cond_6

    .line 133
    if-nez v8, :cond_5

    .line 135
    add-int/lit8 v6, v6, -0x8

    .line 137
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 140
    move-result v2

    .line 141
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 144
    move-result v3

    .line 145
    invoke-static {v3}, Lcom/google/android/libraries/places/internal/zzcck;->zza(I)Lcom/google/android/libraries/places/internal/zzcck;

    .line 148
    move-result-object v5

    .line 149
    if-eqz v5, :cond_4

    .line 151
    sget-object v3, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 153
    if-lez v6, :cond_3

    .line 155
    int-to-long v6, v6

    .line 156
    invoke-interface {v4, v6, v7}, Lcom/google/android/libraries/places/internal/zzcew;->zzn(J)Lcom/google/android/libraries/places/internal/zzcey;

    .line 159
    move-result-object v3

    .line 160
    :cond_3
    invoke-interface {v1, v2, v5, v3}, Lcom/google/android/libraries/places/internal/zzccl;->zze(ILcom/google/android/libraries/places/internal/zzcck;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 163
    goto/16 :goto_8

    .line 165
    :cond_4
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    move-result-object v1

    .line 169
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 172
    move-result-object v1

    .line 173
    const-string v2, "TYPE_GOAWAY unexpected error code: %d"

    .line 175
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 178
    move-result-object v1

    .line 179
    throw v1

    .line 180
    :cond_5
    new-array v1, v2, [Ljava/lang/Object;

    .line 182
    const-string v2, "TYPE_GOAWAY streamId != 0"

    .line 184
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 187
    move-result-object v1

    .line 188
    throw v1

    .line 189
    :cond_6
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 192
    move-result-object v1

    .line 193
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 196
    move-result-object v1

    .line 197
    const-string v2, "TYPE_GOAWAY length < 8: %s"

    .line 199
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 202
    move-result-object v1

    .line 203
    throw v1

    .line 204
    :pswitch_2
    if-ne v6, v11, :cond_9

    .line 206
    if-nez v8, :cond_8

    .line 208
    and-int/lit8 v3, v7, 0x1

    .line 210
    if-eq v12, v3, :cond_7

    .line 212
    goto :goto_0

    .line 213
    :cond_7
    move v2, v12

    .line 214
    :goto_0
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 217
    move-result v3

    .line 218
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 221
    move-result v4

    .line 222
    invoke-interface {v1, v2, v3, v4}, Lcom/google/android/libraries/places/internal/zzccl;->zzd(ZII)V

    .line 225
    goto/16 :goto_8

    .line 227
    :cond_8
    new-array v1, v2, [Ljava/lang/Object;

    .line 229
    const-string v2, "TYPE_PING streamId != 0"

    .line 231
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 234
    move-result-object v1

    .line 235
    throw v1

    .line 236
    :cond_9
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    move-result-object v1

    .line 240
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 243
    move-result-object v1

    .line 244
    const-string v2, "TYPE_PING length != 8: %s"

    .line 246
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 249
    move-result-object v1

    .line 250
    throw v1

    .line 251
    :pswitch_3
    if-eqz v8, :cond_b

    .line 253
    and-int/lit8 v3, v7, 0x8

    .line 255
    if-eqz v3, :cond_a

    .line 257
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 260
    move-result v2

    .line 261
    and-int/lit16 v2, v2, 0xff

    .line 263
    :cond_a
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 266
    move-result v3

    .line 267
    and-int/2addr v3, v9

    .line 268
    add-int/lit8 v6, v6, -0x4

    .line 270
    int-to-short v2, v2

    .line 271
    invoke-static {v6, v7, v2}, Lcom/google/android/libraries/places/internal/zzccw;->zze(IBS)I

    .line 274
    move-result v4

    .line 275
    invoke-direct {v0, v4, v2, v7, v8}, Lcom/google/android/libraries/places/internal/zzccu;->zzb(ISBI)Ljava/util/List;

    .line 278
    move-result-object v2

    .line 279
    invoke-interface {v1, v8, v3, v2}, Lcom/google/android/libraries/places/internal/zzccl;->zzf(IILjava/util/List;)V

    .line 282
    goto/16 :goto_8

    .line 284
    :cond_b
    new-array v1, v2, [Ljava/lang/Object;

    .line 286
    const-string v2, "PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0"

    .line 288
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 291
    move-result-object v1

    .line 292
    throw v1

    .line 293
    :pswitch_4
    if-nez v8, :cond_14

    .line 295
    and-int/lit8 v5, v7, 0x1

    .line 297
    if-eqz v5, :cond_d

    .line 299
    if-nez v6, :cond_c

    .line 301
    goto/16 :goto_8

    .line 303
    :cond_c
    new-array v1, v2, [Ljava/lang/Object;

    .line 305
    const-string v2, "FRAME_SIZE_ERROR ack frame should be empty!"

    .line 307
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 310
    move-result-object v1

    .line 311
    throw v1

    .line 312
    :cond_d
    rem-int/lit8 v5, v6, 0x6

    .line 314
    if-nez v5, :cond_13

    .line 316
    new-instance v5, Lcom/google/android/libraries/places/internal/zzccz;

    .line 318
    invoke-direct {v5}, Lcom/google/android/libraries/places/internal/zzccz;-><init>()V

    .line 321
    move v7, v2

    .line 322
    :goto_1
    if-ge v7, v6, :cond_12

    .line 324
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzl()S

    .line 327
    move-result v8

    .line 328
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 331
    move-result v9

    .line 332
    packed-switch v8, :pswitch_data_1

    .line 335
    goto :goto_3

    .line 336
    :pswitch_5
    if-lt v9, v3, :cond_e

    .line 338
    const v11, 0xffffff

    .line 341
    if-gt v9, v11, :cond_e

    .line 343
    goto :goto_2

    .line 344
    :cond_e
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    move-result-object v1

    .line 348
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 351
    move-result-object v1

    .line 352
    const-string v2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s"

    .line 354
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 357
    move-result-object v1

    .line 358
    throw v1

    .line 359
    :pswitch_6
    if-ltz v9, :cond_f

    .line 361
    const/4 v8, 0x7

    .line 362
    goto :goto_2

    .line 363
    :cond_f
    new-array v1, v2, [Ljava/lang/Object;

    .line 365
    const-string v2, "PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1"

    .line 367
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 370
    move-result-object v1

    .line 371
    throw v1

    .line 372
    :pswitch_7
    move v8, v10

    .line 373
    goto :goto_2

    .line 374
    :pswitch_8
    if-eqz v9, :cond_11

    .line 376
    if-ne v9, v12, :cond_10

    .line 378
    goto :goto_2

    .line 379
    :cond_10
    new-array v1, v2, [Ljava/lang/Object;

    .line 381
    const-string v2, "PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1"

    .line 383
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 386
    move-result-object v1

    .line 387
    throw v1

    .line 388
    :cond_11
    :goto_2
    :pswitch_9
    invoke-virtual {v5, v8, v2, v9}, Lcom/google/android/libraries/places/internal/zzccz;->zza(III)Lcom/google/android/libraries/places/internal/zzccz;

    .line 391
    :goto_3
    add-int/lit8 v7, v7, 0x6

    .line 393
    goto :goto_1

    .line 394
    :cond_12
    invoke-interface {v1, v2, v5}, Lcom/google/android/libraries/places/internal/zzccl;->zzc(ZLcom/google/android/libraries/places/internal/zzccz;)V

    .line 397
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccz;->zze()I

    .line 400
    move-result v1

    .line 401
    if-ltz v1, :cond_20

    .line 403
    iget-object v1, v0, Lcom/google/android/libraries/places/internal/zzccu;->zza:Lcom/google/android/libraries/places/internal/zzccp;

    .line 405
    invoke-virtual {v5}, Lcom/google/android/libraries/places/internal/zzccz;->zze()I

    .line 408
    move-result v2

    .line 409
    invoke-virtual {v1, v2}, Lcom/google/android/libraries/places/internal/zzccp;->zza(I)V

    .line 412
    goto/16 :goto_8

    .line 414
    :cond_13
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    move-result-object v1

    .line 418
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 421
    move-result-object v1

    .line 422
    const-string v2, "TYPE_SETTINGS length %% 6 != 0: %s"

    .line 424
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 427
    move-result-object v1

    .line 428
    throw v1

    .line 429
    :cond_14
    new-array v1, v2, [Ljava/lang/Object;

    .line 431
    const-string v2, "TYPE_SETTINGS streamId != 0"

    .line 433
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 436
    move-result-object v1

    .line 437
    throw v1

    .line 438
    :pswitch_a
    if-ne v6, v10, :cond_17

    .line 440
    if-eqz v8, :cond_16

    .line 442
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzm()I

    .line 445
    move-result v2

    .line 446
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcck;->zza(I)Lcom/google/android/libraries/places/internal/zzcck;

    .line 449
    move-result-object v3

    .line 450
    if-eqz v3, :cond_15

    .line 452
    invoke-interface {v1, v8, v3}, Lcom/google/android/libraries/places/internal/zzccl;->zzb(ILcom/google/android/libraries/places/internal/zzcck;)V

    .line 455
    goto/16 :goto_8

    .line 457
    :cond_15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 460
    move-result-object v1

    .line 461
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 464
    move-result-object v1

    .line 465
    const-string v2, "TYPE_RST_STREAM unexpected error code: %d"

    .line 467
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 470
    move-result-object v1

    .line 471
    throw v1

    .line 472
    :cond_16
    new-array v1, v2, [Ljava/lang/Object;

    .line 474
    const-string v2, "TYPE_RST_STREAM streamId == 0"

    .line 476
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 479
    move-result-object v1

    .line 480
    throw v1

    .line 481
    :cond_17
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 484
    move-result-object v1

    .line 485
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 488
    move-result-object v1

    .line 489
    const-string v2, "TYPE_RST_STREAM length: %d != 4"

    .line 491
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 494
    move-result-object v1

    .line 495
    throw v1

    .line 496
    :pswitch_b
    const/4 v3, 0x5

    .line 497
    if-ne v6, v3, :cond_19

    .line 499
    if-eqz v8, :cond_18

    .line 501
    invoke-direct {v0, v1, v8}, Lcom/google/android/libraries/places/internal/zzccu;->zzc(Lcom/google/android/libraries/places/internal/zzccl;I)V

    .line 504
    goto/16 :goto_8

    .line 506
    :cond_18
    new-array v1, v2, [Ljava/lang/Object;

    .line 508
    const-string v2, "TYPE_PRIORITY streamId == 0"

    .line 510
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 513
    move-result-object v1

    .line 514
    throw v1

    .line 515
    :cond_19
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 518
    move-result-object v1

    .line 519
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 522
    move-result-object v1

    .line 523
    const-string v2, "TYPE_PRIORITY length: %d != 5"

    .line 525
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 528
    move-result-object v1

    .line 529
    throw v1

    .line 530
    :pswitch_c
    if-eqz v8, :cond_1d

    .line 532
    and-int/lit8 v3, v7, 0x8

    .line 534
    and-int/lit8 v5, v7, 0x20

    .line 536
    and-int/lit8 v9, v7, 0x1

    .line 538
    if-eqz v3, :cond_1a

    .line 540
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 543
    move-result v3

    .line 544
    and-int/lit16 v3, v3, 0xff

    .line 546
    goto :goto_4

    .line 547
    :cond_1a
    move v3, v2

    .line 548
    :goto_4
    if-eqz v5, :cond_1b

    .line 550
    invoke-direct {v0, v1, v8}, Lcom/google/android/libraries/places/internal/zzccu;->zzc(Lcom/google/android/libraries/places/internal/zzccl;I)V

    .line 553
    add-int/lit8 v6, v6, -0x5

    .line 555
    :cond_1b
    int-to-short v3, v3

    .line 556
    if-eq v12, v9, :cond_1c

    .line 558
    goto :goto_5

    .line 559
    :cond_1c
    move v2, v12

    .line 560
    :goto_5
    invoke-static {v6, v7, v3}, Lcom/google/android/libraries/places/internal/zzccw;->zze(IBS)I

    .line 563
    move-result v4

    .line 564
    invoke-direct {v0, v4, v3, v7, v8}, Lcom/google/android/libraries/places/internal/zzccu;->zzb(ISBI)Ljava/util/List;

    .line 567
    move-result-object v6

    .line 568
    const/4 v7, 0x4

    .line 569
    move v3, v2

    .line 570
    const/4 v2, 0x0

    .line 571
    const/4 v5, -0x1

    .line 572
    move v4, v8

    .line 573
    invoke-interface/range {v1 .. v7}, Lcom/google/android/libraries/places/internal/zzccl;->zzh(ZZIILjava/util/List;I)V

    .line 576
    goto :goto_8

    .line 577
    :cond_1d
    new-array v1, v2, [Ljava/lang/Object;

    .line 579
    const-string v2, "PROTOCOL_ERROR: TYPE_HEADERS streamId == 0"

    .line 581
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 584
    move-result-object v1

    .line 585
    throw v1

    .line 586
    :pswitch_d
    move v3, v8

    .line 587
    and-int/lit8 v1, v7, 0x1

    .line 589
    and-int/lit8 v5, v7, 0x20

    .line 591
    if-nez v5, :cond_21

    .line 593
    and-int/lit8 v5, v7, 0x8

    .line 595
    if-eqz v5, :cond_1e

    .line 597
    invoke-interface {v4}, Lcom/google/android/libraries/places/internal/zzcew;->zzj()B

    .line 600
    move-result v5

    .line 601
    and-int/lit16 v5, v5, 0xff

    .line 603
    move v8, v5

    .line 604
    goto :goto_6

    .line 605
    :cond_1e
    move v8, v2

    .line 606
    :goto_6
    if-eq v12, v1, :cond_1f

    .line 608
    goto :goto_7

    .line 609
    :cond_1f
    move v2, v12

    .line 610
    :goto_7
    int-to-short v1, v8

    .line 611
    invoke-static {v6, v7, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zze(IBS)I

    .line 614
    move-result v5

    .line 615
    move-object/from16 v1, p1

    .line 617
    invoke-interface/range {v1 .. v6}, Lcom/google/android/libraries/places/internal/zzccl;->zza(ZILcom/google/android/libraries/places/internal/zzcew;II)V

    .line 620
    int-to-long v1, v8

    .line 621
    invoke-interface {v4, v1, v2}, Lcom/google/android/libraries/places/internal/zzcew;->zzt(J)V

    .line 624
    :cond_20
    :goto_8
    return v12

    .line 625
    :cond_21
    new-array v1, v2, [Ljava/lang/Object;

    .line 627
    const-string v2, "PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA"

    .line 629
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 632
    move-result-object v1

    .line 633
    throw v1

    .line 634
    :cond_22
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 637
    move-result-object v1

    .line 638
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 641
    move-result-object v1

    .line 642
    const-string v2, "FRAME_SIZE_ERROR: %s"

    .line 644
    invoke-static {v2, v1}, Lcom/google/android/libraries/places/internal/zzccw;->zzd(Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/IOException;

    .line 647
    move-result-object v1

    .line 648
    throw v1

    .line 649
    :catch_0
    return v2

    .line 76
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 332
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_9
    .end packed-switch
.end method
