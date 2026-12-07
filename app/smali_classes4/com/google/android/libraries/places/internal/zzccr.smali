.class final Lcom/google/android/libraries/places/internal/zzccr;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Lcom/google/android/libraries/places/internal/zzcey;

.field private static final zzb:[Lcom/google/android/libraries/places/internal/zzcco;

.field private static final zzc:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 63

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcey;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 3
    const-string v0, ":"

    .line 5
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 11
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 13
    sget-object v0, Lcom/google/android/libraries/places/internal/zzcco;->zze:Lcom/google/android/libraries/places/internal/zzcey;

    .line 15
    const-string v2, ""

    .line 17
    invoke-static {v2}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 20
    move-result-object v3

    .line 21
    invoke-direct {v1, v0, v3}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 24
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 26
    sget-object v3, Lcom/google/android/libraries/places/internal/zzcco;->zzb:Lcom/google/android/libraries/places/internal/zzcey;

    .line 28
    const-string v4, "GET"

    .line 30
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 33
    move-result-object v4

    .line 34
    invoke-direct {v0, v3, v4}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 37
    new-instance v4, Lcom/google/android/libraries/places/internal/zzcco;

    .line 39
    const-string v5, "POST"

    .line 41
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 44
    move-result-object v5

    .line 45
    invoke-direct {v4, v3, v5}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 48
    move-object v3, v4

    .line 49
    new-instance v4, Lcom/google/android/libraries/places/internal/zzcco;

    .line 51
    sget-object v5, Lcom/google/android/libraries/places/internal/zzcco;->zzc:Lcom/google/android/libraries/places/internal/zzcey;

    .line 53
    const-string v6, "/"

    .line 55
    invoke-static {v6}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 58
    move-result-object v6

    .line 59
    invoke-direct {v4, v5, v6}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 62
    new-instance v6, Lcom/google/android/libraries/places/internal/zzcco;

    .line 64
    const-string v7, "/index.html"

    .line 66
    invoke-static {v7}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 69
    move-result-object v7

    .line 70
    invoke-direct {v6, v5, v7}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 73
    move-object v5, v6

    .line 74
    new-instance v6, Lcom/google/android/libraries/places/internal/zzcco;

    .line 76
    sget-object v7, Lcom/google/android/libraries/places/internal/zzcco;->zzd:Lcom/google/android/libraries/places/internal/zzcey;

    .line 78
    const-string v8, "http"

    .line 80
    invoke-static {v8}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 83
    move-result-object v8

    .line 84
    invoke-direct {v6, v7, v8}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 87
    new-instance v8, Lcom/google/android/libraries/places/internal/zzcco;

    .line 89
    const-string v9, "https"

    .line 91
    invoke-static {v9}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 94
    move-result-object v9

    .line 95
    invoke-direct {v8, v7, v9}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 98
    move-object v7, v8

    .line 99
    new-instance v8, Lcom/google/android/libraries/places/internal/zzcco;

    .line 101
    sget-object v9, Lcom/google/android/libraries/places/internal/zzcco;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 103
    const-string v10, "200"

    .line 105
    invoke-static {v10}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 108
    move-result-object v10

    .line 109
    invoke-direct {v8, v9, v10}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 112
    new-instance v10, Lcom/google/android/libraries/places/internal/zzcco;

    .line 114
    const-string v11, "204"

    .line 116
    invoke-static {v11}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 119
    move-result-object v11

    .line 120
    invoke-direct {v10, v9, v11}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 123
    move-object v11, v10

    .line 124
    new-instance v10, Lcom/google/android/libraries/places/internal/zzcco;

    .line 126
    const-string v12, "206"

    .line 128
    invoke-static {v12}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 131
    move-result-object v12

    .line 132
    invoke-direct {v10, v9, v12}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 135
    move-object v12, v11

    .line 136
    new-instance v11, Lcom/google/android/libraries/places/internal/zzcco;

    .line 138
    const-string v13, "304"

    .line 140
    invoke-static {v13}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 143
    move-result-object v13

    .line 144
    invoke-direct {v11, v9, v13}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 147
    move-object v13, v12

    .line 148
    new-instance v12, Lcom/google/android/libraries/places/internal/zzcco;

    .line 150
    const-string v14, "400"

    .line 152
    invoke-static {v14}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 155
    move-result-object v14

    .line 156
    invoke-direct {v12, v9, v14}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 159
    move-object v14, v13

    .line 160
    new-instance v13, Lcom/google/android/libraries/places/internal/zzcco;

    .line 162
    const-string v15, "404"

    .line 164
    invoke-static {v15}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 167
    move-result-object v15

    .line 168
    invoke-direct {v13, v9, v15}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 171
    move-object v15, v14

    .line 172
    new-instance v14, Lcom/google/android/libraries/places/internal/zzcco;

    .line 174
    const-string v16, "500"

    .line 176
    move-object/from16 v17, v0

    .line 178
    invoke-static/range {v16 .. v16}, Lcom/google/android/libraries/places/internal/zzcex;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzcey;

    .line 181
    move-result-object v0

    .line 182
    invoke-direct {v14, v9, v0}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Lcom/google/android/libraries/places/internal/zzcey;Lcom/google/android/libraries/places/internal/zzcey;)V

    .line 185
    move-object v9, v15

    .line 186
    new-instance v15, Lcom/google/android/libraries/places/internal/zzcco;

    .line 188
    const-string v0, "accept-charset"

    .line 190
    invoke-direct {v15, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 195
    move-object/from16 v16, v1

    .line 197
    const-string v1, "accept-encoding"

    .line 199
    move-object/from16 v18, v3

    .line 201
    const-string v3, "gzip, deflate"

    .line 203
    invoke-direct {v0, v1, v3}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 208
    const-string v3, "accept-language"

    .line 210
    invoke-direct {v1, v3, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    new-instance v3, Lcom/google/android/libraries/places/internal/zzcco;

    .line 215
    move-object/from16 v19, v0

    .line 217
    const-string v0, "accept-ranges"

    .line 219
    invoke-direct {v3, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 224
    move-object/from16 v20, v1

    .line 226
    const-string v1, "accept"

    .line 228
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 233
    move-object/from16 v21, v0

    .line 235
    const-string v0, "access-control-allow-origin"

    .line 237
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 242
    move-object/from16 v22, v1

    .line 244
    const-string v1, "age"

    .line 246
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 249
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 251
    move-object/from16 v23, v0

    .line 253
    const-string v0, "allow"

    .line 255
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 258
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 260
    move-object/from16 v24, v1

    .line 262
    const-string v1, "authorization"

    .line 264
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 269
    move-object/from16 v25, v0

    .line 271
    const-string v0, "cache-control"

    .line 273
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 278
    move-object/from16 v26, v1

    .line 280
    const-string v1, "content-disposition"

    .line 282
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 285
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 287
    move-object/from16 v27, v0

    .line 289
    const-string v0, "content-encoding"

    .line 291
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 294
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 296
    move-object/from16 v28, v1

    .line 298
    const-string v1, "content-language"

    .line 300
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 303
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 305
    move-object/from16 v29, v0

    .line 307
    const-string v0, "content-length"

    .line 309
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 312
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 314
    move-object/from16 v30, v1

    .line 316
    const-string v1, "content-location"

    .line 318
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 323
    move-object/from16 v31, v0

    .line 325
    const-string v0, "content-range"

    .line 327
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 332
    move-object/from16 v32, v1

    .line 334
    const-string v1, "content-type"

    .line 336
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 339
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 341
    move-object/from16 v33, v0

    .line 343
    const-string v0, "cookie"

    .line 345
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 348
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 350
    move-object/from16 v34, v1

    .line 352
    const-string v1, "date"

    .line 354
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 357
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 359
    move-object/from16 v35, v0

    .line 361
    const-string v0, "etag"

    .line 363
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 366
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 368
    move-object/from16 v36, v1

    .line 370
    const-string v1, "expect"

    .line 372
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 375
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 377
    move-object/from16 v37, v0

    .line 379
    const-string v0, "expires"

    .line 381
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 384
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 386
    move-object/from16 v38, v1

    .line 388
    const-string v1, "from"

    .line 390
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 393
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 395
    move-object/from16 v39, v0

    .line 397
    const-string v0, "host"

    .line 399
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 402
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 404
    move-object/from16 v40, v1

    .line 406
    const-string v1, "if-match"

    .line 408
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 411
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 413
    move-object/from16 v41, v0

    .line 415
    const-string v0, "if-modified-since"

    .line 417
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 420
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 422
    move-object/from16 v42, v1

    .line 424
    const-string v1, "if-none-match"

    .line 426
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 429
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 431
    move-object/from16 v43, v0

    .line 433
    const-string v0, "if-range"

    .line 435
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 438
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 440
    move-object/from16 v44, v1

    .line 442
    const-string v1, "if-unmodified-since"

    .line 444
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 447
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 449
    move-object/from16 v45, v0

    .line 451
    const-string v0, "last-modified"

    .line 453
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 458
    move-object/from16 v46, v1

    .line 460
    const-string v1, "link"

    .line 462
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 465
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 467
    move-object/from16 v47, v0

    .line 469
    const-string v0, "location"

    .line 471
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 474
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 476
    move-object/from16 v48, v1

    .line 478
    const-string v1, "max-forwards"

    .line 480
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 483
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 485
    move-object/from16 v49, v0

    .line 487
    const-string v0, "proxy-authenticate"

    .line 489
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 492
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 494
    move-object/from16 v50, v1

    .line 496
    const-string v1, "proxy-authorization"

    .line 498
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 501
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 503
    move-object/from16 v51, v0

    .line 505
    const-string v0, "range"

    .line 507
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 510
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 512
    move-object/from16 v52, v1

    .line 514
    const-string v1, "referer"

    .line 516
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 519
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 521
    move-object/from16 v53, v0

    .line 523
    const-string v0, "refresh"

    .line 525
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 528
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 530
    move-object/from16 v54, v1

    .line 532
    const-string v1, "retry-after"

    .line 534
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 537
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 539
    move-object/from16 v55, v0

    .line 541
    const-string v0, "server"

    .line 543
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 546
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 548
    move-object/from16 v56, v1

    .line 550
    const-string v1, "set-cookie"

    .line 552
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 555
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 557
    move-object/from16 v57, v0

    .line 559
    const-string v0, "strict-transport-security"

    .line 561
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 564
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 566
    move-object/from16 v58, v1

    .line 568
    const-string v1, "transfer-encoding"

    .line 570
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 573
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 575
    move-object/from16 v59, v0

    .line 577
    const-string v0, "user-agent"

    .line 579
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 582
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 584
    move-object/from16 v60, v1

    .line 586
    const-string v1, "vary"

    .line 588
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 591
    new-instance v1, Lcom/google/android/libraries/places/internal/zzcco;

    .line 593
    move-object/from16 v61, v0

    .line 595
    const-string v0, "via"

    .line 597
    invoke-direct {v1, v0, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 600
    new-instance v0, Lcom/google/android/libraries/places/internal/zzcco;

    .line 602
    move-object/from16 v62, v1

    .line 604
    const-string v1, "www-authenticate"

    .line 606
    invoke-direct {v0, v1, v2}, Lcom/google/android/libraries/places/internal/zzcco;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 609
    move-object/from16 v1, v18

    .line 611
    move-object/from16 v18, v3

    .line 613
    move-object v3, v1

    .line 614
    move-object/from16 v1, v16

    .line 616
    move-object/from16 v2, v17

    .line 618
    move-object/from16 v16, v19

    .line 620
    move-object/from16 v17, v20

    .line 622
    move-object/from16 v19, v21

    .line 624
    move-object/from16 v20, v22

    .line 626
    move-object/from16 v21, v23

    .line 628
    move-object/from16 v22, v24

    .line 630
    move-object/from16 v23, v25

    .line 632
    move-object/from16 v24, v26

    .line 634
    move-object/from16 v25, v27

    .line 636
    move-object/from16 v26, v28

    .line 638
    move-object/from16 v27, v29

    .line 640
    move-object/from16 v28, v30

    .line 642
    move-object/from16 v29, v31

    .line 644
    move-object/from16 v30, v32

    .line 646
    move-object/from16 v31, v33

    .line 648
    move-object/from16 v32, v34

    .line 650
    move-object/from16 v33, v35

    .line 652
    move-object/from16 v34, v36

    .line 654
    move-object/from16 v35, v37

    .line 656
    move-object/from16 v36, v38

    .line 658
    move-object/from16 v37, v39

    .line 660
    move-object/from16 v38, v40

    .line 662
    move-object/from16 v39, v41

    .line 664
    move-object/from16 v40, v42

    .line 666
    move-object/from16 v41, v43

    .line 668
    move-object/from16 v42, v44

    .line 670
    move-object/from16 v43, v45

    .line 672
    move-object/from16 v44, v46

    .line 674
    move-object/from16 v45, v47

    .line 676
    move-object/from16 v46, v48

    .line 678
    move-object/from16 v47, v49

    .line 680
    move-object/from16 v48, v50

    .line 682
    move-object/from16 v49, v51

    .line 684
    move-object/from16 v50, v52

    .line 686
    move-object/from16 v51, v53

    .line 688
    move-object/from16 v52, v54

    .line 690
    move-object/from16 v53, v55

    .line 692
    move-object/from16 v54, v56

    .line 694
    move-object/from16 v55, v57

    .line 696
    move-object/from16 v56, v58

    .line 698
    move-object/from16 v57, v59

    .line 700
    move-object/from16 v58, v60

    .line 702
    move-object/from16 v59, v61

    .line 704
    move-object/from16 v60, v62

    .line 706
    move-object/from16 v61, v0

    .line 708
    filled-new-array/range {v1 .. v61}, [Lcom/google/android/libraries/places/internal/zzcco;

    .line 711
    move-result-object v0

    .line 712
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zzb:[Lcom/google/android/libraries/places/internal/zzcco;

    .line 714
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 716
    const/16 v1, 0x3d

    .line 718
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 721
    const/4 v2, 0x0

    .line 722
    :goto_0
    sget-object v3, Lcom/google/android/libraries/places/internal/zzccr;->zzb:[Lcom/google/android/libraries/places/internal/zzcco;

    .line 724
    array-length v4, v3

    .line 725
    if-ge v2, v1, :cond_1

    .line 727
    aget-object v4, v3, v2

    .line 729
    iget-object v4, v4, Lcom/google/android/libraries/places/internal/zzcco;->zzf:Lcom/google/android/libraries/places/internal/zzcey;

    .line 731
    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 734
    move-result v4

    .line 735
    if-nez v4, :cond_0

    .line 737
    aget-object v3, v3, v2

    .line 739
    iget-object v3, v3, Lcom/google/android/libraries/places/internal/zzcco;->zzf:Lcom/google/android/libraries/places/internal/zzcey;

    .line 741
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 744
    move-result-object v4

    .line 745
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 748
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 750
    goto :goto_0

    .line 751
    :cond_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 754
    move-result-object v0

    .line 755
    sput-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zzc:Ljava/util/Map;

    .line 757
    return-void
.end method

.method static synthetic zza(Lcom/google/android/libraries/places/internal/zzcey;)Lcom/google/android/libraries/places/internal/zzcey;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzcey;->zzj()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-virtual {p0, v1}, Lcom/google/android/libraries/places/internal/zzcey;->zzi(I)B

    .line 11
    move-result v2

    .line 12
    const/16 v3, 0x41

    .line 14
    if-lt v2, v3, :cond_1

    .line 16
    const/16 v3, 0x5a

    .line 18
    if-le v2, v3, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 23
    invoke-virtual {p0}, Lcom/google/android/libraries/places/internal/zzcey;->zze()Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    const-string v1, "PROTOCOL_ERROR response malformed: mixed case name: "

    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 36
    throw v0

    .line 37
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return-object p0
.end method

.method static synthetic zzb()Lcom/google/android/libraries/places/internal/zzcey;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zza:Lcom/google/android/libraries/places/internal/zzcey;

    .line 3
    return-object v0
.end method

.method static synthetic zzc()[Lcom/google/android/libraries/places/internal/zzcco;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zzb:[Lcom/google/android/libraries/places/internal/zzcco;

    .line 3
    return-object v0
.end method

.method static synthetic zzd()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzccr;->zzc:Ljava/util/Map;

    .line 3
    return-object v0
.end method
