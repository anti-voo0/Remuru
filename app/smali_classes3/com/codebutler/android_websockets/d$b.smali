.class Lcom/codebutler/android_websockets/d$b;
.super Ljava/lang/Object;
.source "WebSocketClient.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/codebutler/android_websockets/d;->p()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/codebutler/android_websockets/d;


# direct methods
.method constructor <init>(Lcom/codebutler/android_websockets/d;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 15

    .prologue
    .line 1
    const-string v0, "Disconnect "

    .line 3
    const-string v1, "\r\n"

    .line 5
    const-string v2, " "

    .line 7
    const-string v3, "Sec-WebSocket-Key: "

    .line 9
    const-string v4, "Origin: "

    .line 11
    const-string v5, "Host: "

    .line 13
    const-string v6, "GET "

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    :try_start_0
    iget-object v9, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 19
    invoke-static {v9}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 22
    move-result-object v9

    .line 23
    invoke-virtual {v9}, Ljava/net/URI;->getPort()I

    .line 26
    move-result v9
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    const/4 v10, -0x1

    .line 28
    const-string v11, "wss"

    .line 30
    if-eq v9, v10, :cond_0

    .line 32
    :try_start_1
    iget-object v9, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 34
    invoke-static {v9}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 37
    move-result-object v9

    .line 38
    invoke-virtual {v9}, Ljava/net/URI;->getPort()I

    .line 41
    move-result v9

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto/16 :goto_f

    .line 46
    :catch_0
    move-exception v0

    .line 47
    goto/16 :goto_7

    .line 49
    :catch_1
    move-exception v1

    .line 50
    goto/16 :goto_8

    .line 52
    :catch_2
    move-exception v1

    .line 53
    goto/16 :goto_a

    .line 55
    :catch_3
    move-exception v1

    .line 56
    goto/16 :goto_c

    .line 58
    :cond_0
    iget-object v9, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 60
    invoke-static {v9}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 63
    move-result-object v9

    .line 64
    invoke-virtual {v9}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 67
    move-result-object v9

    .line 68
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v9

    .line 72
    if-eqz v9, :cond_1

    .line 74
    const/16 v9, 0x1bb

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const/16 v9, 0x50

    .line 79
    :goto_0
    iget-object v10, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 81
    invoke-static {v10}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 84
    move-result-object v10

    .line 85
    invoke-virtual {v10}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 88
    move-result-object v10

    .line 89
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    move-result v10

    .line 93
    if-eqz v10, :cond_2

    .line 95
    const-string v10, "/"

    .line 97
    goto :goto_1

    .line 98
    :cond_2
    iget-object v10, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 100
    invoke-static {v10}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 103
    move-result-object v10

    .line 104
    invoke-virtual {v10}, Ljava/net/URI;->getPath()Ljava/lang/String;

    .line 107
    move-result-object v10

    .line 108
    :goto_1
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 110
    invoke-static {v12}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 113
    move-result-object v12

    .line 114
    invoke-virtual {v12}, Ljava/net/URI;->getQuery()Ljava/lang/String;

    .line 117
    move-result-object v12

    .line 118
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    move-result v12

    .line 122
    if-nez v12, :cond_3

    .line 124
    new-instance v12, Ljava/lang/StringBuilder;

    .line 126
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    const-string v10, "?"

    .line 134
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    iget-object v10, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 139
    invoke-static {v10}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 142
    move-result-object v10

    .line 143
    invoke-virtual {v10}, Ljava/net/URI;->getQuery()Ljava/lang/String;

    .line 146
    move-result-object v10

    .line 147
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    move-result-object v10

    .line 154
    :cond_3
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 156
    invoke-static {v12}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 159
    move-result-object v12

    .line 160
    invoke-virtual {v12}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 163
    move-result-object v12

    .line 164
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    move-result v12

    .line 168
    if-eqz v12, :cond_4

    .line 170
    const-string v12, "https"

    .line 172
    goto :goto_2

    .line 173
    :cond_4
    const-string v12, "http"

    .line 175
    :goto_2
    new-instance v13, Ljava/net/URI;

    .line 177
    iget-object v14, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 179
    invoke-static {v14}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 182
    move-result-object v14

    .line 183
    invoke-virtual {v14}, Ljava/net/URI;->getSchemeSpecificPart()Ljava/lang/String;

    .line 186
    move-result-object v14

    .line 187
    invoke-direct {v13, v12, v14, v8}, Ljava/net/URI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 192
    invoke-static {v12}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 195
    move-result-object v12

    .line 196
    invoke-virtual {v12}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 199
    move-result-object v12

    .line 200
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    move-result v11

    .line 204
    if-eqz v11, :cond_5

    .line 206
    iget-object v11, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 208
    invoke-static {v11}, Lcom/codebutler/android_websockets/d;->k(Lcom/codebutler/android_websockets/d;)Ljavax/net/ssl/SSLSocketFactory;

    .line 211
    move-result-object v11

    .line 212
    goto :goto_3

    .line 213
    :cond_5
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    .line 216
    move-result-object v11

    .line 217
    :goto_3
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 219
    invoke-virtual {v11}, Ljavax/net/SocketFactory;->createSocket()Ljava/net/Socket;

    .line 222
    move-result-object v11

    .line 223
    invoke-static {v12, v11}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V

    .line 226
    iget-object v11, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 228
    invoke-static {v11}, Lcom/codebutler/android_websockets/d;->g(Lcom/codebutler/android_websockets/d;)I

    .line 231
    move-result v11

    .line 232
    if-nez v11, :cond_6

    .line 234
    iget-object v11, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 236
    const/16 v12, 0x7530

    .line 238
    invoke-static {v11, v12}, Lcom/codebutler/android_websockets/d;->i(Lcom/codebutler/android_websockets/d;I)V

    .line 241
    :cond_6
    iget-object v11, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 243
    invoke-static {v11}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 246
    move-result-object v11

    .line 247
    new-instance v12, Ljava/net/InetSocketAddress;

    .line 249
    iget-object v14, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 251
    invoke-static {v14}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 254
    move-result-object v14

    .line 255
    invoke-virtual {v14}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 258
    move-result-object v14

    .line 259
    invoke-direct {v12, v14, v9}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 262
    iget-object v9, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 264
    invoke-static {v9}, Lcom/codebutler/android_websockets/d;->g(Lcom/codebutler/android_websockets/d;)I

    .line 267
    move-result v9

    .line 268
    invoke-virtual {v11, v12, v9}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    .line 271
    iget-object v9, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 273
    invoke-static {v9}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 276
    move-result-object v9

    .line 277
    const/4 v11, 0x1

    .line 278
    invoke-virtual {v9, v11}, Ljava/net/Socket;->setKeepAlive(Z)V

    .line 281
    sget-object v9, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 283
    new-instance v11, Ljava/lang/StringBuilder;

    .line 285
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 290
    invoke-virtual {v12}, Ljava/lang/Object;->hashCode()I

    .line 293
    move-result v12

    .line 294
    invoke-static {v12}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 297
    move-result-object v12

    .line 298
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    const-string v12, " socket create "

    .line 303
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    iget-object v12, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 308
    invoke-static {v12}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 311
    move-result-object v12

    .line 312
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 315
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    move-result-object v11

    .line 319
    invoke-virtual {v9, v11}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 322
    new-instance v9, Ljava/io/PrintWriter;

    .line 324
    iget-object v11, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 326
    invoke-static {v11}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 329
    move-result-object v11

    .line 330
    invoke-virtual {v11}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 333
    move-result-object v11

    .line 334
    invoke-direct {v9, v11}, Ljava/io/PrintWriter;-><init>(Ljava/io/OutputStream;)V

    .line 337
    new-instance v11, Ljava/lang/StringBuilder;

    .line 339
    invoke-direct {v11, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    const-string v6, " HTTP/1.1\r\n"

    .line 347
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    move-result-object v6

    .line 354
    invoke-virtual {v9, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 357
    const-string v6, "Upgrade: websocket\r\n"

    .line 359
    invoke-virtual {v9, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 362
    const-string v6, "Connection: Upgrade\r\n"

    .line 364
    invoke-virtual {v9, v6}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 367
    new-instance v6, Ljava/lang/StringBuilder;

    .line 369
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 372
    iget-object v5, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 374
    invoke-static {v5}, Lcom/codebutler/android_websockets/d;->f(Lcom/codebutler/android_websockets/d;)Ljava/net/URI;

    .line 377
    move-result-object v5

    .line 378
    invoke-virtual {v5}, Ljava/net/URI;->getHost()Ljava/lang/String;

    .line 381
    move-result-object v5

    .line 382
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    move-result-object v5

    .line 392
    invoke-virtual {v9, v5}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 395
    new-instance v5, Ljava/lang/StringBuilder;

    .line 397
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 400
    invoke-virtual {v13}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 403
    move-result-object v4

    .line 404
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 410
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 413
    move-result-object v4

    .line 414
    invoke-virtual {v9, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 417
    new-instance v4, Ljava/lang/StringBuilder;

    .line 419
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 422
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 424
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->j(Lcom/codebutler/android_websockets/d;)Ljava/lang/String;

    .line 427
    move-result-object v3

    .line 428
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 437
    move-result-object v3

    .line 438
    invoke-virtual {v9, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 441
    const-string v3, "Sec-WebSocket-Version: 13\r\n"

    .line 443
    invoke-virtual {v9, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 446
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 448
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->b(Lcom/codebutler/android_websockets/d;)Ljava/util/List;

    .line 451
    move-result-object v3

    .line 452
    if-eqz v3, :cond_7

    .line 454
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 456
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->b(Lcom/codebutler/android_websockets/d;)Ljava/util/List;

    .line 459
    move-result-object v3

    .line 460
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 463
    move-result-object v3

    .line 464
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 467
    move-result v4

    .line 468
    if-eqz v4, :cond_7

    .line 470
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 473
    move-result-object v4

    .line 474
    check-cast v4, Lorg/apache/http/NameValuePair;

    .line 476
    const-string v5, "%s: %s\r\n"

    .line 478
    invoke-interface {v4}, Lorg/apache/http/NameValuePair;->getName()Ljava/lang/String;

    .line 481
    move-result-object v6

    .line 482
    invoke-interface {v4}, Lorg/apache/http/NameValuePair;->getValue()Ljava/lang/String;

    .line 485
    move-result-object v4

    .line 486
    filled-new-array {v6, v4}, [Ljava/lang/Object;

    .line 489
    move-result-object v4

    .line 490
    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 493
    move-result-object v4

    .line 494
    invoke-virtual {v9, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 497
    goto :goto_4

    .line 498
    :cond_7
    invoke-virtual {v9, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 501
    invoke-virtual {v9}, Ljava/io/PrintWriter;->flush()V

    .line 504
    new-instance v1, Lcom/codebutler/android_websockets/HybiParser$a;

    .line 506
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 508
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 511
    move-result-object v3

    .line 512
    invoke-virtual {v3}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 515
    move-result-object v3

    .line 516
    invoke-direct {v1, v3}, Lcom/codebutler/android_websockets/HybiParser$a;-><init>(Ljava/io/InputStream;)V

    .line 519
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 521
    invoke-static {v3, v1}, Lcom/codebutler/android_websockets/d;->n(Lcom/codebutler/android_websockets/d;Lcom/codebutler/android_websockets/HybiParser$a;)Ljava/lang/String;

    .line 524
    move-result-object v4

    .line 525
    invoke-static {v3, v4}, Lcom/codebutler/android_websockets/d;->m(Lcom/codebutler/android_websockets/d;Ljava/lang/String;)Lorg/apache/http/StatusLine;

    .line 528
    move-result-object v3

    .line 529
    invoke-interface {v3}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 532
    move-result v4

    .line 533
    const/16 v5, 0x65

    .line 535
    if-ne v4, v5, :cond_a

    .line 537
    :goto_5
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 539
    invoke-static {v3, v1}, Lcom/codebutler/android_websockets/d;->n(Lcom/codebutler/android_websockets/d;Lcom/codebutler/android_websockets/HybiParser$a;)Ljava/lang/String;

    .line 542
    move-result-object v3

    .line 543
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 546
    move-result v4

    .line 547
    if-nez v4, :cond_8

    .line 549
    iget-object v4, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 551
    invoke-static {v4, v3}, Lcom/codebutler/android_websockets/d;->l(Lcom/codebutler/android_websockets/d;Ljava/lang/String;)Lorg/apache/http/Header;

    .line 554
    move-result-object v3

    .line 555
    invoke-interface {v3}, Lorg/apache/http/Header;->getName()Ljava/lang/String;

    .line 558
    move-result-object v3

    .line 559
    const-string v4, "Sec-WebSocket-Accept"

    .line 561
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 564
    goto :goto_5

    .line 565
    :cond_8
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 567
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 570
    move-result-object v3

    .line 571
    if-eqz v3, :cond_9

    .line 573
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 575
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 578
    move-result-object v3

    .line 579
    invoke-interface {v3}, Lcom/codebutler/android_websockets/d$c;->a()V

    .line 582
    :cond_9
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 584
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->d(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/HybiParser;

    .line 587
    move-result-object v3

    .line 588
    invoke-virtual {v3, v1}, Lcom/codebutler/android_websockets/HybiParser;->t(Lcom/codebutler/android_websockets/HybiParser$a;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/SocketException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 591
    :try_start_2
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 593
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 596
    move-result-object v0

    .line 597
    if-eqz v0, :cond_12

    .line 599
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 601
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 604
    move-result-object v0

    .line 605
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 608
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 610
    invoke-static {v0, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    .line 613
    return-void

    .line 614
    :catch_4
    move-exception v0

    .line 615
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 617
    new-instance v3, Ljava/lang/StringBuilder;

    .line 619
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 622
    :goto_6
    iget-object v4, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 624
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 627
    move-result v4

    .line 628
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 631
    move-result-object v4

    .line 632
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 641
    move-result-object v0

    .line 642
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 648
    move-result-object v0

    .line 649
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 652
    goto/16 :goto_e

    .line 654
    :cond_a
    :try_start_3
    new-instance v1, Lorg/apache/http/client/HttpResponseException;

    .line 656
    invoke-interface {v3}, Lorg/apache/http/StatusLine;->getStatusCode()I

    .line 659
    move-result v4

    .line 660
    invoke-interface {v3}, Lorg/apache/http/StatusLine;->getReasonPhrase()Ljava/lang/String;

    .line 663
    move-result-object v3

    .line 664
    invoke-direct {v1, v4, v3}, Lorg/apache/http/client/HttpResponseException;-><init>(ILjava/lang/String;)V

    .line 667
    throw v1
    :try_end_3
    .catch Ljava/io/EOFException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljavax/net/ssl/SSLException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/net/SocketException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 668
    :goto_7
    :try_start_4
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 670
    new-instance v3, Ljava/lang/StringBuilder;

    .line 672
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 675
    iget-object v4, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 677
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 680
    move-result v4

    .line 681
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 684
    move-result-object v4

    .line 685
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 688
    const-string v4, " WebSocket error "

    .line 690
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 693
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 696
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 699
    move-result-object v3

    .line 700
    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 703
    iget-object v1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 705
    invoke-static {v1}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 708
    move-result-object v1

    .line 709
    if-eqz v1, :cond_b

    .line 711
    iget-object v1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 713
    invoke-static {v1}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 716
    move-result-object v1

    .line 717
    invoke-interface {v1, v0}, Lcom/codebutler/android_websockets/d$c;->d(Ljava/lang/Exception;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 720
    :cond_b
    :try_start_5
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 722
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 725
    move-result-object v0

    .line 726
    if-eqz v0, :cond_12

    .line 728
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 730
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 733
    move-result-object v0

    .line 734
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 737
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 739
    invoke-static {v0, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_5

    .line 742
    goto/16 :goto_e

    .line 744
    :catch_5
    move-exception v0

    .line 745
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 747
    new-instance v3, Ljava/lang/StringBuilder;

    .line 749
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 752
    goto/16 :goto_6

    .line 754
    :goto_8
    :try_start_6
    sget-object v3, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 756
    new-instance v4, Ljava/lang/StringBuilder;

    .line 758
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 761
    iget-object v5, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 763
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 766
    move-result v5

    .line 767
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 770
    move-result-object v5

    .line 771
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 774
    const-string v5, " Websocket close!"

    .line 776
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 779
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 782
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 785
    move-result-object v4

    .line 786
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 789
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 791
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 794
    move-result-object v3

    .line 795
    if-eqz v3, :cond_d

    .line 797
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 799
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->a(Lcom/codebutler/android_websockets/d;)Z

    .line 802
    move-result v3

    .line 803
    if-eqz v3, :cond_c

    .line 805
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 807
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 810
    move-result-object v3

    .line 811
    new-instance v4, Ljava/lang/StringBuilder;

    .line 813
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 816
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 819
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 822
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 825
    move-result-object v0

    .line 826
    invoke-interface {v3, v7, v0}, Lcom/codebutler/android_websockets/d$c;->c(ILjava/lang/String;)V

    .line 829
    goto :goto_9

    .line 830
    :cond_c
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 832
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 835
    move-result-object v0

    .line 836
    invoke-interface {v0, v7, v1}, Lcom/codebutler/android_websockets/d$c;->f(ILjava/lang/Exception;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 839
    :cond_d
    :goto_9
    :try_start_7
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 841
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 844
    move-result-object v0

    .line 845
    if-eqz v0, :cond_12

    .line 847
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 849
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 852
    move-result-object v0

    .line 853
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 856
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 858
    invoke-static {v0, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_6

    .line 861
    goto/16 :goto_e

    .line 863
    :catch_6
    move-exception v0

    .line 864
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 866
    new-instance v3, Ljava/lang/StringBuilder;

    .line 868
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 871
    goto/16 :goto_6

    .line 873
    :goto_a
    :try_start_8
    sget-object v3, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 875
    new-instance v4, Ljava/lang/StringBuilder;

    .line 877
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 880
    iget-object v5, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 882
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 885
    move-result v5

    .line 886
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 889
    move-result-object v5

    .line 890
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 893
    const-string v5, " Websocket SSL error!"

    .line 895
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 898
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 901
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 904
    move-result-object v4

    .line 905
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 908
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 910
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 913
    move-result-object v3

    .line 914
    if-eqz v3, :cond_f

    .line 916
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 918
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->a(Lcom/codebutler/android_websockets/d;)Z

    .line 921
    move-result v3

    .line 922
    if-eqz v3, :cond_e

    .line 924
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 926
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 929
    move-result-object v3

    .line 930
    new-instance v4, Ljava/lang/StringBuilder;

    .line 932
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 935
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 938
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 941
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 944
    move-result-object v0

    .line 945
    invoke-interface {v3, v7, v0}, Lcom/codebutler/android_websockets/d$c;->c(ILjava/lang/String;)V

    .line 948
    goto :goto_b

    .line 949
    :cond_e
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 951
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 954
    move-result-object v0

    .line 955
    invoke-interface {v0, v7, v1}, Lcom/codebutler/android_websockets/d$c;->f(ILjava/lang/Exception;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 958
    :cond_f
    :goto_b
    :try_start_9
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 960
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 963
    move-result-object v0

    .line 964
    if-eqz v0, :cond_12

    .line 966
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 968
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 971
    move-result-object v0

    .line 972
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 975
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 977
    invoke-static {v0, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_7

    .line 980
    goto/16 :goto_e

    .line 982
    :catch_7
    move-exception v0

    .line 983
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 985
    new-instance v3, Ljava/lang/StringBuilder;

    .line 987
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 990
    goto/16 :goto_6

    .line 992
    :goto_c
    :try_start_a
    sget-object v3, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 994
    new-instance v4, Ljava/lang/StringBuilder;

    .line 996
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 999
    iget-object v5, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1001
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 1004
    move-result v5

    .line 1005
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 1008
    move-result-object v5

    .line 1009
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1012
    const-string v5, " WebSocket EOF! "

    .line 1014
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1017
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1020
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1023
    move-result-object v4

    .line 1024
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 1027
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1029
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 1032
    move-result-object v3

    .line 1033
    if-eqz v3, :cond_11

    .line 1035
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1037
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->a(Lcom/codebutler/android_websockets/d;)Z

    .line 1040
    move-result v3

    .line 1041
    if-eqz v3, :cond_10

    .line 1043
    iget-object v3, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1045
    invoke-static {v3}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 1048
    move-result-object v3

    .line 1049
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1051
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1054
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1057
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1060
    move-result-object v0

    .line 1061
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 1064
    move-result-object v0

    .line 1065
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1068
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1071
    move-result-object v0

    .line 1072
    invoke-interface {v3, v7, v0}, Lcom/codebutler/android_websockets/d$c;->c(ILjava/lang/String;)V

    .line 1075
    goto :goto_d

    .line 1076
    :cond_10
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1078
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->c(Lcom/codebutler/android_websockets/d;)Lcom/codebutler/android_websockets/d$c;

    .line 1081
    move-result-object v0

    .line 1082
    invoke-interface {v0, v7, v1}, Lcom/codebutler/android_websockets/d$c;->f(ILjava/lang/Exception;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 1085
    :cond_11
    :goto_d
    :try_start_b
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1087
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 1090
    move-result-object v0

    .line 1091
    if-eqz v0, :cond_12

    .line 1093
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1095
    invoke-static {v0}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 1098
    move-result-object v0

    .line 1099
    invoke-virtual {v0}, Ljava/net/Socket;->close()V

    .line 1102
    iget-object v0, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1104
    invoke-static {v0, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_8

    .line 1107
    goto :goto_e

    .line 1108
    :catch_8
    move-exception v0

    .line 1109
    sget-object v1, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 1111
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1113
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1116
    goto/16 :goto_6

    .line 1118
    :cond_12
    :goto_e
    return-void

    .line 1119
    :goto_f
    :try_start_c
    iget-object v1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1121
    invoke-static {v1}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 1124
    move-result-object v1

    .line 1125
    if-eqz v1, :cond_13

    .line 1127
    iget-object v1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1129
    invoke-static {v1}, Lcom/codebutler/android_websockets/d;->e(Lcom/codebutler/android_websockets/d;)Ljava/net/Socket;

    .line 1132
    move-result-object v1

    .line 1133
    invoke-virtual {v1}, Ljava/net/Socket;->close()V

    .line 1136
    iget-object v1, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1138
    invoke-static {v1, v8}, Lcom/codebutler/android_websockets/d;->h(Lcom/codebutler/android_websockets/d;Ljava/net/Socket;)V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_9

    .line 1141
    goto :goto_10

    .line 1142
    :catch_9
    move-exception v1

    .line 1143
    sget-object v3, Lcom/codebutler/android_websockets/d;->j:Lorg/apache/log4j/Logger;

    .line 1145
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1147
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1150
    iget-object v5, p0, Lcom/codebutler/android_websockets/d$b;->a:Lcom/codebutler/android_websockets/d;

    .line 1152
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 1155
    move-result v5

    .line 1156
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 1159
    move-result-object v5

    .line 1160
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1163
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1166
    invoke-static {v1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 1169
    move-result-object v1

    .line 1170
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1173
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1176
    move-result-object v1

    .line 1177
    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 1180
    :cond_13
    :goto_10
    throw v0
.end method
