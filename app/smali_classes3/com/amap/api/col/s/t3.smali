.class public final Lcom/amap/api/col/s/t3;
.super Lcom/amap/api/col/s/r3;
.source "PoiSearchKeywordsHandler.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/amap/api/col/s/r3<",
        "Lcom/amap/api/col/s/c;",
        "Lcom/amap/api/services/poisearch/a;",
        ">;"
    }
.end annotation


# instance fields
.field private t:I

.field private u:Z

.field private v:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private w:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/amap/api/col/s/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/amap/api/col/s/a;-><init>(Landroid/content/Context;Ljava/lang/Object;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/amap/api/col/s/t3;->t:I

    .line 7
    iput-boolean p1, p0, Lcom/amap/api/col/s/t3;->u:Z

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    iput-object p1, p0, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;

    .line 16
    new-instance p1, Ljava/util/ArrayList;

    .line 18
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    iput-object p1, p0, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 23
    return-void
.end method

.method private O(Z)Ljava/lang/String;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "output=json"

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 12
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 14
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 16
    const-string v3, "&sortrule="

    .line 18
    const-string v4, "&location="

    .line 20
    const-string v5, ","

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 27
    move-result-object v2

    .line 28
    const-string v6, "Bound"

    .line 30
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 36
    if-eqz p1, :cond_0

    .line 38
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 40
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 42
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 44
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->b()Lcom/amap/api/services/core/LatLonPoint;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 51
    move-result-wide v6

    .line 52
    invoke-static {v6, v7}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 55
    move-result-wide v6

    .line 56
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 58
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 60
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 62
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->b()Lcom/amap/api/services/core/LatLonPoint;

    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 69
    move-result-wide v8

    .line 70
    invoke-static {v8, v9}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 73
    move-result-wide v8

    .line 74
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    new-instance v2, Ljava/lang/StringBuilder;

    .line 79
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v2, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    :cond_0
    const-string v2, "&radius="

    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 105
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 107
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 109
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->e()I

    .line 112
    move-result v2

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 121
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 123
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 125
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->h()Z

    .line 128
    move-result v2

    .line 129
    invoke-static {v2}, Lcom/amap/api/col/s/t3;->P(Z)Ljava/lang/String;

    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    :cond_1
    move-object v8, v3

    .line 137
    goto/16 :goto_0

    .line 139
    :cond_2
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 141
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 143
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 145
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 148
    move-result-object v2

    .line 149
    const-string v6, "Rectangle"

    .line 151
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    move-result v2

    .line 155
    const-string v6, ";"

    .line 157
    const-string v7, "&polygon="

    .line 159
    if-eqz v2, :cond_3

    .line 161
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 163
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 165
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 167
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->c()Lcom/amap/api/services/core/LatLonPoint;

    .line 170
    move-result-object v2

    .line 171
    iget-object v8, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 173
    check-cast v8, Lcom/amap/api/col/s/c;

    .line 175
    iget-object v8, v8, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 177
    invoke-virtual {v8}, Lcom/amap/api/services/poisearch/b$c;->g()Lcom/amap/api/services/core/LatLonPoint;

    .line 180
    move-result-object v8

    .line 181
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 184
    move-result-wide v9

    .line 185
    invoke-static {v9, v10}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 188
    move-result-wide v9

    .line 189
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 192
    move-result-wide v11

    .line 193
    invoke-static {v11, v12}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 196
    move-result-wide v11

    .line 197
    invoke-virtual {v8}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 200
    move-result-wide v13

    .line 201
    invoke-static {v13, v14}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 204
    move-result-wide v13

    .line 205
    invoke-virtual {v8}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 208
    move-result-wide v15

    .line 209
    move-object v8, v3

    .line 210
    invoke-static/range {v15 .. v16}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 213
    move-result-wide v2

    .line 214
    new-instance v15, Ljava/lang/StringBuilder;

    .line 216
    invoke-direct {v15, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 219
    invoke-virtual {v15, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 222
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    invoke-virtual {v15, v9, v10}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 228
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {v15, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 234
    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    invoke-virtual {v15, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 240
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    move-result-object v2

    .line 244
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    goto :goto_0

    .line 248
    :cond_3
    move-object v8, v3

    .line 249
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 251
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 253
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 255
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 258
    move-result-object v2

    .line 259
    const-string v3, "Polygon"

    .line 261
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 264
    move-result v2

    .line 265
    if-eqz v2, :cond_4

    .line 267
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 269
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 271
    iget-object v2, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 273
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$c;->d()Ljava/util/List;

    .line 276
    move-result-object v2

    .line 277
    if-eqz v2, :cond_4

    .line 279
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 282
    move-result v3

    .line 283
    if-lez v3, :cond_4

    .line 285
    new-instance v3, Ljava/lang/StringBuilder;

    .line 287
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 290
    invoke-static {v2, v6}, Lcom/amap/api/col/s/d3;->f(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 300
    move-result-object v2

    .line 301
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    :cond_4
    :goto_0
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 306
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 308
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 310
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->d()Ljava/lang/String;

    .line 313
    move-result-object v2

    .line 314
    invoke-static {v2}, Lcom/amap/api/col/s/r3;->N(Ljava/lang/String;)Z

    .line 317
    move-result v3

    .line 318
    if-nez v3, :cond_5

    .line 320
    invoke-static {v2}, Lcom/amap/api/col/s/c0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    move-result-object v2

    .line 324
    const-string v3, "&city="

    .line 326
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    :cond_5
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 334
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 336
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 338
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->k()Ljava/lang/String;

    .line 341
    move-result-object v2

    .line 342
    invoke-static {v2}, Lcom/amap/api/col/s/c0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    move-result-object v2

    .line 346
    invoke-static {v2}, Lcom/amap/api/col/s/r3;->N(Ljava/lang/String;)Z

    .line 349
    move-result v3

    .line 350
    if-nez v3, :cond_6

    .line 352
    const-string v3, "&keywords="

    .line 354
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    :cond_6
    const-string v2, "&offset="

    .line 362
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 367
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 369
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 371
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->i()I

    .line 374
    move-result v2

    .line 375
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 378
    const-string v2, "&page="

    .line 380
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 385
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 387
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 389
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->h()I

    .line 392
    move-result v2

    .line 393
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 396
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 398
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 400
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 402
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->b()Ljava/lang/String;

    .line 405
    move-result-object v2

    .line 406
    if-eqz v2, :cond_7

    .line 408
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 411
    move-result-object v2

    .line 412
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 415
    move-result v2

    .line 416
    if-lez v2, :cond_7

    .line 418
    const-string v2, "&building="

    .line 420
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 425
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 427
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 429
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->b()Ljava/lang/String;

    .line 432
    move-result-object v2

    .line 433
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    :cond_7
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 438
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 440
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 442
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->c()Ljava/lang/String;

    .line 445
    move-result-object v2

    .line 446
    invoke-static {v2}, Lcom/amap/api/col/s/c0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 449
    move-result-object v2

    .line 450
    invoke-static {v2}, Lcom/amap/api/col/s/r3;->N(Ljava/lang/String;)Z

    .line 453
    move-result v3

    .line 454
    if-nez v3, :cond_8

    .line 456
    const-string v3, "&types="

    .line 458
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    :cond_8
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 466
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 468
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 470
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->f()Ljava/lang/String;

    .line 473
    move-result-object v2

    .line 474
    invoke-static {v2}, Lcom/amap/api/col/s/r3;->N(Ljava/lang/String;)Z

    .line 477
    move-result v2

    .line 478
    if-nez v2, :cond_9

    .line 480
    const-string v2, "&extensions="

    .line 482
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 485
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 487
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 489
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 491
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->f()Ljava/lang/String;

    .line 494
    move-result-object v2

    .line 495
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 498
    goto :goto_1

    .line 499
    :cond_9
    const-string v2, "&extensions=base"

    .line 501
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    :goto_1
    const-string v2, "&key="

    .line 506
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 509
    iget-object v2, v0, Lcom/amap/api/col/s/a;->q:Landroid/content/Context;

    .line 511
    invoke-static {v2}, Lcom/amap/api/col/s/k0;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 514
    move-result-object v2

    .line 515
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 520
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 522
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 524
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->e()Z

    .line 527
    move-result v2

    .line 528
    if-eqz v2, :cond_a

    .line 530
    const-string v2, "&citylimit=true"

    .line 532
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    goto :goto_2

    .line 536
    :cond_a
    const-string v2, "&citylimit=false"

    .line 538
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    :goto_2
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 543
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 545
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 547
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->m()Z

    .line 550
    move-result v2

    .line 551
    if-eqz v2, :cond_b

    .line 553
    const-string v2, "&children=1"

    .line 555
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    goto :goto_3

    .line 559
    :cond_b
    const-string v2, "&children=0"

    .line 561
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    :goto_3
    iget-boolean v2, v0, Lcom/amap/api/col/s/t3;->u:Z

    .line 566
    if-eqz v2, :cond_d

    .line 568
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 570
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 572
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 574
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->n()Z

    .line 577
    move-result v2

    .line 578
    if-eqz v2, :cond_c

    .line 580
    const-string v2, "&special=1"

    .line 582
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    goto :goto_4

    .line 586
    :cond_c
    const-string v2, "&special=0"

    .line 588
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 591
    :cond_d
    :goto_4
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 593
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 595
    iget-object v3, v2, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 597
    if-nez v3, :cond_e

    .line 599
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 601
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->g()Lcom/amap/api/services/core/LatLonPoint;

    .line 604
    move-result-object v2

    .line 605
    if-eqz v2, :cond_e

    .line 607
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 610
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 612
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 614
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 616
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->l()Z

    .line 619
    move-result v2

    .line 620
    invoke-static {v2}, Lcom/amap/api/col/s/t3;->P(Z)Ljava/lang/String;

    .line 623
    move-result-object v2

    .line 624
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 627
    iget-object v2, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 629
    check-cast v2, Lcom/amap/api/col/s/c;

    .line 631
    iget-object v2, v2, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 633
    invoke-virtual {v2}, Lcom/amap/api/services/poisearch/b$b;->g()Lcom/amap/api/services/core/LatLonPoint;

    .line 636
    move-result-object v2

    .line 637
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 640
    move-result-wide v2

    .line 641
    invoke-static {v2, v3}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 644
    move-result-wide v2

    .line 645
    iget-object v6, v0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 647
    check-cast v6, Lcom/amap/api/col/s/c;

    .line 649
    iget-object v6, v6, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 651
    invoke-virtual {v6}, Lcom/amap/api/services/poisearch/b$b;->g()Lcom/amap/api/services/core/LatLonPoint;

    .line 654
    move-result-object v6

    .line 655
    invoke-virtual {v6}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 658
    move-result-wide v6

    .line 659
    invoke-static {v6, v7}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 662
    move-result-wide v6

    .line 663
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 666
    new-instance v4, Ljava/lang/StringBuilder;

    .line 668
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 671
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 674
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 677
    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 680
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 683
    move-result-object v2

    .line 684
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 687
    :cond_e
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 690
    move-result-object v1

    .line 691
    return-object v1
.end method

.method private static P(Z)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const-string p0, "distance"

    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "weight"

    .line 8
    return-object p0
.end method

.method private Q(Ljava/lang/String;)Lcom/amap/api/services/poisearch/a;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    const-string v2, "PoiSearchKeywordHandler"

    .line 7
    const-string v3, "suggestion"

    .line 9
    new-instance v10, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 14
    if-nez v0, :cond_0

    .line 16
    iget-object v0, v1, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 18
    check-cast v0, Lcom/amap/api/col/s/c;

    .line 20
    iget-object v4, v0, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 22
    iget-object v5, v0, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 24
    iget-object v6, v1, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;

    .line 26
    iget-object v7, v1, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 28
    invoke-virtual {v4}, Lcom/amap/api/services/poisearch/b$b;->i()I

    .line 31
    move-result v8

    .line 32
    iget v9, v1, Lcom/amap/api/col/s/t3;->t:I

    .line 34
    invoke-static/range {v4 .. v10}, Lcom/amap/api/services/poisearch/a;->a(Lcom/amap/api/services/poisearch/b$b;Lcom/amap/api/services/poisearch/b$c;Ljava/util/List;Ljava/util/List;IILjava/util/ArrayList;)Lcom/amap/api/services/poisearch/a;

    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_0
    :try_start_0
    new-instance v4, Lorg/json/JSONObject;

    .line 41
    invoke-direct {v4, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 44
    const-string v0, "count"

    .line 46
    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 49
    move-result v0

    .line 50
    iput v0, v1, Lcom/amap/api/col/s/t3;->t:I

    .line 52
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->u(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 55
    move-result-object v17
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 56
    :try_start_1
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_1

    .line 62
    iget-object v0, v1, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 64
    move-object v3, v0

    .line 65
    check-cast v3, Lcom/amap/api/col/s/c;

    .line 67
    iget-object v11, v3, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 69
    move-object v3, v0

    .line 70
    check-cast v3, Lcom/amap/api/col/s/c;

    .line 72
    iget-object v12, v3, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 74
    iget-object v13, v1, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;

    .line 76
    iget-object v14, v1, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 78
    check-cast v0, Lcom/amap/api/col/s/c;

    .line 80
    iget-object v0, v0, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 82
    invoke-virtual {v0}, Lcom/amap/api/services/poisearch/b$b;->i()I

    .line 85
    move-result v15

    .line 86
    iget v0, v1, Lcom/amap/api/col/s/t3;->t:I

    .line 88
    move/from16 v16, v0

    .line 90
    invoke-static/range {v11 .. v17}, Lcom/amap/api/services/poisearch/a;->a(Lcom/amap/api/services/poisearch/b$b;Lcom/amap/api/services/poisearch/b$c;Ljava/util/List;Ljava/util/List;IILjava/util/ArrayList;)Lcom/amap/api/services/poisearch/a;

    .line 93
    move-result-object v0

    .line 94
    return-object v0

    .line 95
    :catch_0
    move-exception v0

    .line 96
    move-object/from16 v10, v17

    .line 98
    goto :goto_0

    .line 99
    :catch_1
    move-exception v0

    .line 100
    move-object/from16 v10, v17

    .line 102
    goto :goto_2

    .line 103
    :cond_1
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 106
    move-result-object v0

    .line 107
    if-nez v0, :cond_2

    .line 109
    iget-object v0, v1, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 111
    move-object v3, v0

    .line 112
    check-cast v3, Lcom/amap/api/col/s/c;

    .line 114
    iget-object v11, v3, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 116
    move-object v3, v0

    .line 117
    check-cast v3, Lcom/amap/api/col/s/c;

    .line 119
    iget-object v12, v3, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 121
    iget-object v13, v1, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;

    .line 123
    iget-object v14, v1, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 125
    check-cast v0, Lcom/amap/api/col/s/c;

    .line 127
    iget-object v0, v0, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 129
    invoke-virtual {v0}, Lcom/amap/api/services/poisearch/b$b;->i()I

    .line 132
    move-result v15

    .line 133
    iget v0, v1, Lcom/amap/api/col/s/t3;->t:I

    .line 135
    move/from16 v16, v0

    .line 137
    invoke-static/range {v11 .. v17}, Lcom/amap/api/services/poisearch/a;->a(Lcom/amap/api/services/poisearch/b$b;Lcom/amap/api/services/poisearch/b$c;Ljava/util/List;Ljava/util/List;IILjava/util/ArrayList;)Lcom/amap/api/services/poisearch/a;

    .line 140
    move-result-object v0

    .line 141
    return-object v0

    .line 142
    :cond_2
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->c(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 145
    move-result-object v3

    .line 146
    iput-object v3, v1, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 148
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->o(Lorg/json/JSONObject;)Ljava/util/ArrayList;

    .line 151
    move-result-object v0

    .line 152
    iput-object v0, v1, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 154
    goto :goto_3

    .line 155
    :catch_2
    move-exception v0

    .line 156
    goto :goto_0

    .line 157
    :catch_3
    move-exception v0

    .line 158
    goto :goto_2

    .line 159
    :goto_0
    const-string v3, "paseJSONException"

    .line 161
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    :goto_1
    move-object/from16 v17, v10

    .line 166
    goto :goto_3

    .line 167
    :goto_2
    const-string v3, "paseJSONJSONException"

    .line 169
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    goto :goto_1

    .line 173
    :goto_3
    iget-object v0, v1, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 175
    check-cast v0, Lcom/amap/api/col/s/c;

    .line 177
    iget-object v11, v0, Lcom/amap/api/col/s/c;->a:Lcom/amap/api/services/poisearch/b$b;

    .line 179
    iget-object v12, v0, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 181
    iget-object v13, v1, Lcom/amap/api/col/s/t3;->v:Ljava/util/List;

    .line 183
    iget-object v14, v1, Lcom/amap/api/col/s/t3;->w:Ljava/util/List;

    .line 185
    invoke-virtual {v11}, Lcom/amap/api/services/poisearch/b$b;->i()I

    .line 188
    move-result v15

    .line 189
    iget v0, v1, Lcom/amap/api/col/s/t3;->t:I

    .line 191
    move/from16 v16, v0

    .line 193
    invoke-static/range {v11 .. v17}, Lcom/amap/api/services/poisearch/a;->a(Lcom/amap/api/services/poisearch/b$b;Lcom/amap/api/services/poisearch/b$c;Ljava/util/List;Ljava/util/List;IILjava/util/ArrayList;)Lcom/amap/api/services/poisearch/a;

    .line 196
    move-result-object v0

    .line 197
    return-object v0
.end method


# virtual methods
.method public final synthetic E(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/amap/api/col/s/t3;->Q(Ljava/lang/String;)Lcom/amap/api/services/poisearch/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected final G()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/amap/api/col/s/t3;->O(Z)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method protected final I()Lcom/amap/api/col/s/e$b;
    .locals 12

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/col/s/e$b;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/col/s/e$b;-><init>()V

    .line 6
    iget-boolean v1, p0, Lcom/amap/api/col/s/t3;->u:Z

    .line 8
    const-string v2, "language="

    .line 10
    if-eqz v1, :cond_3

    .line 12
    invoke-static {}, Lcom/amap/api/col/s/e;->b()Lcom/amap/api/col/s/e;

    .line 15
    move-result-object v1

    .line 16
    const-string v3, "regeo"

    .line 18
    invoke-virtual {v1, v3}, Lcom/amap/api/col/s/e;->c(Ljava/lang/String;)Lcom/amap/api/col/s/f;

    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 24
    const/4 v1, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    check-cast v1, Lcom/amap/api/col/s/g;

    .line 28
    :goto_0
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Lcom/amap/api/col/s/g;->j()D

    .line 33
    move-result-wide v3

    .line 34
    :goto_1
    move-wide v10, v3

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    const-wide/16 v3, 0x0

    .line 38
    goto :goto_1

    .line 39
    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    invoke-virtual {p0}, Lcom/amap/api/col/s/t3;->q()Ljava/lang/String;

    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {p0, v3}, Lcom/amap/api/col/s/t3;->O(Z)Ljava/lang/String;

    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Lcom/amap/api/services/core/b;->d()Ljava/lang/String;

    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    iput-object v1, v0, Lcom/amap/api/col/s/e$b;->a:Ljava/lang/String;

    .line 79
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 81
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 83
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 85
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 88
    move-result-object v1

    .line 89
    const-string v2, "Bound"

    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_2

    .line 97
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 99
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 101
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 103
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->b()Lcom/amap/api/services/core/LatLonPoint;

    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 110
    move-result-wide v1

    .line 111
    invoke-static {v1, v2}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 114
    move-result-wide v8

    .line 115
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 117
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 119
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 121
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->b()Lcom/amap/api/services/core/LatLonPoint;

    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v1}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 128
    move-result-wide v1

    .line 129
    invoke-static {v1, v2}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 132
    move-result-wide v6

    .line 133
    new-instance v5, Lcom/amap/api/col/s/g$a;

    .line 135
    invoke-direct/range {v5 .. v11}, Lcom/amap/api/col/s/g$a;-><init>(DDD)V

    .line 138
    iput-object v5, v0, Lcom/amap/api/col/s/e$b;->b:Ljava/lang/Object;

    .line 140
    :cond_2
    return-object v0

    .line 141
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 143
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    invoke-virtual {p0}, Lcom/amap/api/col/s/t3;->q()Ljava/lang/String;

    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    const/4 v3, 0x1

    .line 154
    invoke-direct {p0, v3}, Lcom/amap/api/col/s/t3;->O(Z)Ljava/lang/String;

    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {v2}, Lcom/amap/api/services/core/b;->d()Ljava/lang/String;

    .line 171
    move-result-object v2

    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    move-result-object v1

    .line 179
    iput-object v1, v0, Lcom/amap/api/col/s/e$b;->a:Ljava/lang/String;

    .line 181
    return-object v0
.end method

.method public final q()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/col/s/c3;->b()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "/place"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 13
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 15
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 17
    if-nez v1, :cond_0

    .line 19
    const-string v1, "/text?"

    .line 21
    invoke-static {v0, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    const-string v2, "Bound"

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 38
    const-string v1, "/around?"

    .line 40
    invoke-static {v0, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    const/4 v1, 0x1

    .line 45
    iput-boolean v1, p0, Lcom/amap/api/col/s/t3;->u:Z

    .line 47
    return-object v0

    .line 48
    :cond_1
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 50
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 52
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 54
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    const-string v2, "Rectangle"

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_3

    .line 66
    iget-object v1, p0, Lcom/amap/api/col/s/a;->n:Ljava/lang/Object;

    .line 68
    check-cast v1, Lcom/amap/api/col/s/c;

    .line 70
    iget-object v1, v1, Lcom/amap/api/col/s/c;->b:Lcom/amap/api/services/poisearch/b$c;

    .line 72
    invoke-virtual {v1}, Lcom/amap/api/services/poisearch/b$c;->f()Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    const-string v2, "Polygon"

    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    return-object v0

    .line 86
    :cond_3
    :goto_0
    const-string v1, "/polygon?"

    .line 88
    invoke-static {v0, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method
