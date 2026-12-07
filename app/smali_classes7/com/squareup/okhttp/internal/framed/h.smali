.class final Lcom/squareup/okhttp/internal/framed/h;
.super Ljava/lang/Object;
.source "Hpack.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/okhttp/internal/framed/h$b;,
        Lcom/squareup/okhttp/internal/framed/h$a;
    }
.end annotation


# static fields
.field private static final a:I = 0xf

.field private static final b:I = 0x1f

.field private static final c:I = 0x3f

.field private static final d:I = 0x7f

.field private static final e:[Lcom/squareup/okhttp/internal/framed/f;

.field private static final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lokio/o;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 63

    .prologue
    .line 1
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 3
    sget-object v0, Lcom/squareup/okhttp/internal/framed/f;->h:Lokio/o;

    .line 5
    const-string v2, ""

    .line 7
    invoke-static {v2}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 10
    move-result-object v3

    .line 11
    invoke-direct {v1, v0, v3}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 14
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 16
    sget-object v3, Lcom/squareup/okhttp/internal/framed/f;->e:Lokio/o;

    .line 18
    const-string v4, "GET"

    .line 20
    invoke-static {v4}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 23
    move-result-object v4

    .line 24
    invoke-direct {v0, v3, v4}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 27
    new-instance v4, Lcom/squareup/okhttp/internal/framed/f;

    .line 29
    const-string v5, "POST"

    .line 31
    invoke-static {v5}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 34
    move-result-object v5

    .line 35
    invoke-direct {v4, v3, v5}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 38
    move-object v3, v4

    .line 39
    new-instance v4, Lcom/squareup/okhttp/internal/framed/f;

    .line 41
    sget-object v5, Lcom/squareup/okhttp/internal/framed/f;->f:Lokio/o;

    .line 43
    const-string v6, "/"

    .line 45
    invoke-static {v6}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 48
    move-result-object v6

    .line 49
    invoke-direct {v4, v5, v6}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 52
    new-instance v6, Lcom/squareup/okhttp/internal/framed/f;

    .line 54
    const-string v7, "/index.html"

    .line 56
    invoke-static {v7}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 59
    move-result-object v7

    .line 60
    invoke-direct {v6, v5, v7}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 63
    move-object v5, v6

    .line 64
    new-instance v6, Lcom/squareup/okhttp/internal/framed/f;

    .line 66
    sget-object v7, Lcom/squareup/okhttp/internal/framed/f;->g:Lokio/o;

    .line 68
    const-string v8, "http"

    .line 70
    invoke-static {v8}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 73
    move-result-object v8

    .line 74
    invoke-direct {v6, v7, v8}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 77
    new-instance v8, Lcom/squareup/okhttp/internal/framed/f;

    .line 79
    const-string v9, "https"

    .line 81
    invoke-static {v9}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 84
    move-result-object v9

    .line 85
    invoke-direct {v8, v7, v9}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 88
    move-object v7, v8

    .line 89
    new-instance v8, Lcom/squareup/okhttp/internal/framed/f;

    .line 91
    sget-object v9, Lcom/squareup/okhttp/internal/framed/f;->d:Lokio/o;

    .line 93
    const-string v10, "200"

    .line 95
    invoke-static {v10}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 98
    move-result-object v10

    .line 99
    invoke-direct {v8, v9, v10}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 102
    new-instance v10, Lcom/squareup/okhttp/internal/framed/f;

    .line 104
    const-string v11, "204"

    .line 106
    invoke-static {v11}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 109
    move-result-object v11

    .line 110
    invoke-direct {v10, v9, v11}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 113
    move-object v11, v10

    .line 114
    new-instance v10, Lcom/squareup/okhttp/internal/framed/f;

    .line 116
    const-string v12, "206"

    .line 118
    invoke-static {v12}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 121
    move-result-object v12

    .line 122
    invoke-direct {v10, v9, v12}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 125
    move-object v12, v11

    .line 126
    new-instance v11, Lcom/squareup/okhttp/internal/framed/f;

    .line 128
    const-string v13, "304"

    .line 130
    invoke-static {v13}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 133
    move-result-object v13

    .line 134
    invoke-direct {v11, v9, v13}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 137
    move-object v13, v12

    .line 138
    new-instance v12, Lcom/squareup/okhttp/internal/framed/f;

    .line 140
    const-string v14, "400"

    .line 142
    invoke-static {v14}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 145
    move-result-object v14

    .line 146
    invoke-direct {v12, v9, v14}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 149
    move-object v14, v13

    .line 150
    new-instance v13, Lcom/squareup/okhttp/internal/framed/f;

    .line 152
    const-string v15, "404"

    .line 154
    invoke-static {v15}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 157
    move-result-object v15

    .line 158
    invoke-direct {v13, v9, v15}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 161
    move-object v15, v14

    .line 162
    new-instance v14, Lcom/squareup/okhttp/internal/framed/f;

    .line 164
    const-string v16, "500"

    .line 166
    move-object/from16 v17, v0

    .line 168
    invoke-static/range {v16 .. v16}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 171
    move-result-object v0

    .line 172
    invoke-direct {v14, v9, v0}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Lokio/o;Lokio/o;)V

    .line 175
    move-object v9, v15

    .line 176
    new-instance v15, Lcom/squareup/okhttp/internal/framed/f;

    .line 178
    const-string v0, "accept-charset"

    .line 180
    invoke-direct {v15, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 185
    move-object/from16 v16, v1

    .line 187
    const-string v1, "accept-encoding"

    .line 189
    move-object/from16 v18, v3

    .line 191
    const-string v3, "gzip, deflate"

    .line 193
    invoke-direct {v0, v1, v3}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 198
    const-string v3, "accept-language"

    .line 200
    invoke-direct {v1, v3, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    new-instance v3, Lcom/squareup/okhttp/internal/framed/f;

    .line 205
    move-object/from16 v19, v0

    .line 207
    const-string v0, "accept-ranges"

    .line 209
    invoke-direct {v3, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 212
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 214
    move-object/from16 v20, v1

    .line 216
    const-string v1, "accept"

    .line 218
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 223
    move-object/from16 v21, v0

    .line 225
    const-string v0, "access-control-allow-origin"

    .line 227
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 230
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 232
    move-object/from16 v22, v1

    .line 234
    const-string v1, "age"

    .line 236
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 241
    move-object/from16 v23, v0

    .line 243
    const-string v0, "allow"

    .line 245
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 250
    move-object/from16 v24, v1

    .line 252
    const-string v1, "authorization"

    .line 254
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 259
    move-object/from16 v25, v0

    .line 261
    const-string v0, "cache-control"

    .line 263
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 268
    move-object/from16 v26, v1

    .line 270
    const-string v1, "content-disposition"

    .line 272
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 277
    move-object/from16 v27, v0

    .line 279
    const-string v0, "content-encoding"

    .line 281
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 284
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 286
    move-object/from16 v28, v1

    .line 288
    const-string v1, "content-language"

    .line 290
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 293
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 295
    move-object/from16 v29, v0

    .line 297
    const-string v0, "content-length"

    .line 299
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 302
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 304
    move-object/from16 v30, v1

    .line 306
    const-string v1, "content-location"

    .line 308
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 311
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 313
    move-object/from16 v31, v0

    .line 315
    const-string v0, "content-range"

    .line 317
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 320
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 322
    move-object/from16 v32, v1

    .line 324
    const-string v1, "content-type"

    .line 326
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 331
    move-object/from16 v33, v0

    .line 333
    const-string v0, "cookie"

    .line 335
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 338
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 340
    move-object/from16 v34, v1

    .line 342
    const-string v1, "date"

    .line 344
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 347
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 349
    move-object/from16 v35, v0

    .line 351
    const-string v0, "etag"

    .line 353
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 356
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 358
    move-object/from16 v36, v1

    .line 360
    const-string v1, "expect"

    .line 362
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 365
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 367
    move-object/from16 v37, v0

    .line 369
    const-string v0, "expires"

    .line 371
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 374
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 376
    move-object/from16 v38, v1

    .line 378
    const-string v1, "from"

    .line 380
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 383
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 385
    move-object/from16 v39, v0

    .line 387
    const-string v0, "host"

    .line 389
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 392
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 394
    move-object/from16 v40, v1

    .line 396
    const-string v1, "if-match"

    .line 398
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 401
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 403
    move-object/from16 v41, v0

    .line 405
    const-string v0, "if-modified-since"

    .line 407
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 410
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 412
    move-object/from16 v42, v1

    .line 414
    const-string v1, "if-none-match"

    .line 416
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 421
    move-object/from16 v43, v0

    .line 423
    const-string v0, "if-range"

    .line 425
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 430
    move-object/from16 v44, v1

    .line 432
    const-string v1, "if-unmodified-since"

    .line 434
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 437
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 439
    move-object/from16 v45, v0

    .line 441
    const-string v0, "last-modified"

    .line 443
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 446
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 448
    move-object/from16 v46, v1

    .line 450
    const-string v1, "link"

    .line 452
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 457
    move-object/from16 v47, v0

    .line 459
    const-string v0, "location"

    .line 461
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 464
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 466
    move-object/from16 v48, v1

    .line 468
    const-string v1, "max-forwards"

    .line 470
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 473
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 475
    move-object/from16 v49, v0

    .line 477
    const-string v0, "proxy-authenticate"

    .line 479
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 482
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 484
    move-object/from16 v50, v1

    .line 486
    const-string v1, "proxy-authorization"

    .line 488
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 491
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 493
    move-object/from16 v51, v0

    .line 495
    const-string v0, "range"

    .line 497
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 500
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 502
    move-object/from16 v52, v1

    .line 504
    const-string v1, "referer"

    .line 506
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 509
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 511
    move-object/from16 v53, v0

    .line 513
    const-string v0, "refresh"

    .line 515
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 518
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 520
    move-object/from16 v54, v1

    .line 522
    const-string v1, "retry-after"

    .line 524
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 527
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 529
    move-object/from16 v55, v0

    .line 531
    const-string v0, "server"

    .line 533
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 536
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 538
    move-object/from16 v56, v1

    .line 540
    const-string v1, "set-cookie"

    .line 542
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 545
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 547
    move-object/from16 v57, v0

    .line 549
    const-string v0, "strict-transport-security"

    .line 551
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 554
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 556
    move-object/from16 v58, v1

    .line 558
    const-string v1, "transfer-encoding"

    .line 560
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 563
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 565
    move-object/from16 v59, v0

    .line 567
    const-string v0, "user-agent"

    .line 569
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 572
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 574
    move-object/from16 v60, v1

    .line 576
    const-string v1, "vary"

    .line 578
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 581
    new-instance v1, Lcom/squareup/okhttp/internal/framed/f;

    .line 583
    move-object/from16 v61, v0

    .line 585
    const-string v0, "via"

    .line 587
    invoke-direct {v1, v0, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 590
    new-instance v0, Lcom/squareup/okhttp/internal/framed/f;

    .line 592
    move-object/from16 v62, v1

    .line 594
    const-string v1, "www-authenticate"

    .line 596
    invoke-direct {v0, v1, v2}, Lcom/squareup/okhttp/internal/framed/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 599
    move-object/from16 v1, v18

    .line 601
    move-object/from16 v18, v3

    .line 603
    move-object v3, v1

    .line 604
    move-object/from16 v1, v16

    .line 606
    move-object/from16 v2, v17

    .line 608
    move-object/from16 v16, v19

    .line 610
    move-object/from16 v17, v20

    .line 612
    move-object/from16 v19, v21

    .line 614
    move-object/from16 v20, v22

    .line 616
    move-object/from16 v21, v23

    .line 618
    move-object/from16 v22, v24

    .line 620
    move-object/from16 v23, v25

    .line 622
    move-object/from16 v24, v26

    .line 624
    move-object/from16 v25, v27

    .line 626
    move-object/from16 v26, v28

    .line 628
    move-object/from16 v27, v29

    .line 630
    move-object/from16 v28, v30

    .line 632
    move-object/from16 v29, v31

    .line 634
    move-object/from16 v30, v32

    .line 636
    move-object/from16 v31, v33

    .line 638
    move-object/from16 v32, v34

    .line 640
    move-object/from16 v33, v35

    .line 642
    move-object/from16 v34, v36

    .line 644
    move-object/from16 v35, v37

    .line 646
    move-object/from16 v36, v38

    .line 648
    move-object/from16 v37, v39

    .line 650
    move-object/from16 v38, v40

    .line 652
    move-object/from16 v39, v41

    .line 654
    move-object/from16 v40, v42

    .line 656
    move-object/from16 v41, v43

    .line 658
    move-object/from16 v42, v44

    .line 660
    move-object/from16 v43, v45

    .line 662
    move-object/from16 v44, v46

    .line 664
    move-object/from16 v45, v47

    .line 666
    move-object/from16 v46, v48

    .line 668
    move-object/from16 v47, v49

    .line 670
    move-object/from16 v48, v50

    .line 672
    move-object/from16 v49, v51

    .line 674
    move-object/from16 v50, v52

    .line 676
    move-object/from16 v51, v53

    .line 678
    move-object/from16 v52, v54

    .line 680
    move-object/from16 v53, v55

    .line 682
    move-object/from16 v54, v56

    .line 684
    move-object/from16 v55, v57

    .line 686
    move-object/from16 v56, v58

    .line 688
    move-object/from16 v57, v59

    .line 690
    move-object/from16 v58, v60

    .line 692
    move-object/from16 v59, v61

    .line 694
    move-object/from16 v60, v62

    .line 696
    move-object/from16 v61, v0

    .line 698
    filled-new-array/range {v1 .. v61}, [Lcom/squareup/okhttp/internal/framed/f;

    .line 701
    move-result-object v0

    .line 702
    sput-object v0, Lcom/squareup/okhttp/internal/framed/h;->e:[Lcom/squareup/okhttp/internal/framed/f;

    .line 704
    invoke-static {}, Lcom/squareup/okhttp/internal/framed/h;->e()Ljava/util/Map;

    .line 707
    move-result-object v0

    .line 708
    sput-object v0, Lcom/squareup/okhttp/internal/framed/h;->f:Ljava/util/Map;

    .line 710
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic a()[Lcom/squareup/okhttp/internal/framed/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/squareup/okhttp/internal/framed/h;->e:[Lcom/squareup/okhttp/internal/framed/f;

    .line 3
    return-object v0
.end method

.method static synthetic b(Lokio/o;)Lokio/o;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/squareup/okhttp/internal/framed/h;->d(Lokio/o;)Lokio/o;

    .line 4
    return-object p0
.end method

.method static synthetic c()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/squareup/okhttp/internal/framed/h;->f:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method private static d(Lokio/o;)Lokio/o;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-virtual {p0, v1}, Lokio/o;->G(I)B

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
    invoke-virtual {p0}, Lokio/o;->s0()Ljava/lang/String;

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

.method private static e()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lokio/o;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 3
    sget-object v1, Lcom/squareup/okhttp/internal/framed/h;->e:[Lcom/squareup/okhttp/internal/framed/f;

    .line 5
    array-length v1, v1

    .line 6
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    sget-object v2, Lcom/squareup/okhttp/internal/framed/h;->e:[Lcom/squareup/okhttp/internal/framed/f;

    .line 12
    array-length v3, v2

    .line 13
    if-ge v1, v3, :cond_1

    .line 15
    aget-object v3, v2, v1

    .line 17
    iget-object v3, v3, Lcom/squareup/okhttp/internal/framed/f;->a:Lokio/o;

    .line 19
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 25
    aget-object v2, v2, v1

    .line 27
    iget-object v2, v2, Lcom/squareup/okhttp/internal/framed/f;->a:Lokio/o;

    .line 29
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object v3

    .line 33
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method
