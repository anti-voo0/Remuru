.class public final Lokhttp3/internal/http/b;
.super Ljava/lang/Object;
.source "CallServerInterceptor.kt"

# interfaces
.implements Lokhttp3/w;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lokhttp3/internal/http/b;",
        "Lokhttp3/w;",
        "",
        "forWebSocket",
        "<init>",
        "(Z)V",
        "",
        "code",
        "b",
        "(I)Z",
        "Lokhttp3/w$a;",
        "chain",
        "Lokhttp3/f0;",
        "a",
        "(Lokhttp3/w$a;)Lokhttp3/f0;",
        "Z",
        "okhttp"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final b:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lokhttp3/internal/http/b;->b:Z

    .line 6
    return-void
.end method

.method private final b(I)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x64

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/16 v0, 0x66

    .line 9
    if-gt v0, p1, :cond_1

    .line 11
    const/16 v0, 0xc8

    .line 13
    if-ge p1, v0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method


# virtual methods
.method public a(Lokhttp3/w$a;)Lokhttp3/f0;
    .locals 14
    .param p1    # Lokhttp3/w$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Connection"

    .line 3
    const-string v1, "close"

    .line 5
    const-string v2, "HTTP "

    .line 7
    const-string v3, "chain"

    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast p1, Lokhttp3/internal/http/g;

    .line 14
    invoke-virtual {p1}, Lokhttp3/internal/http/g;->l()Lokhttp3/internal/connection/c;

    .line 17
    move-result-object v3

    .line 18
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 21
    invoke-virtual {p1}, Lokhttp3/internal/http/g;->n()Lokhttp3/d0;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lokhttp3/d0;->f()Lokhttp3/e0;

    .line 28
    move-result-object v4

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    move-result-wide v5

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x1

    .line 36
    :try_start_0
    invoke-virtual {v3, p1}, Lokhttp3/internal/connection/c;->x(Lokhttp3/d0;)V

    .line 39
    invoke-virtual {p1}, Lokhttp3/d0;->m()Ljava/lang/String;

    .line 42
    move-result-object v10

    .line 43
    invoke-static {v10}, Lokhttp3/internal/http/f;->b(Ljava/lang/String;)Z

    .line 46
    move-result v10

    .line 47
    if-eqz v10, :cond_2

    .line 49
    if-eqz v4, :cond_2

    .line 51
    const-string v10, "100-continue"

    .line 53
    const-string v11, "Expect"

    .line 55
    invoke-virtual {p1, v11}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    move-result-object v11

    .line 59
    invoke-static {v10, v11, v9}, Lkotlin/text/StringsKt;->c2(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 62
    move-result v10

    .line 63
    if-eqz v10, :cond_0

    .line 65
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->f()V

    .line 68
    invoke-virtual {v3, v9}, Lokhttp3/internal/connection/c;->r(Z)Lokhttp3/f0$a;

    .line 71
    move-result-object v10
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 72
    :try_start_1
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->t()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 75
    move v11, v7

    .line 76
    goto :goto_1

    .line 77
    :catch_0
    move-exception v4

    .line 78
    :goto_0
    move v11, v9

    .line 79
    goto :goto_3

    .line 80
    :catch_1
    move-exception v4

    .line 81
    move-object v10, v8

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    move-object v10, v8

    .line 84
    move v11, v9

    .line 85
    :goto_1
    if-nez v10, :cond_1

    .line 87
    :try_start_2
    invoke-virtual {v3, p1, v7}, Lokhttp3/internal/connection/c;->c(Lokhttp3/d0;Z)Lokio/a1;

    .line 90
    move-result-object v12

    .line 91
    invoke-static {v12}, Lokio/m0;->d(Lokio/a1;)Lokio/m;

    .line 94
    move-result-object v12

    .line 95
    invoke-virtual {v4, v12}, Lokhttp3/e0;->r(Lokio/m;)V

    .line 98
    check-cast v12, Lokio/v0;

    .line 100
    invoke-virtual {v12}, Lokio/v0;->close()V

    .line 103
    goto :goto_2

    .line 104
    :catch_2
    move-exception v4

    .line 105
    goto :goto_3

    .line 106
    :cond_1
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->p()V

    .line 109
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->h()Lokhttp3/internal/connection/f;

    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v4}, Lokhttp3/internal/connection/f;->z()Z

    .line 116
    move-result v4

    .line 117
    if-nez v4, :cond_3

    .line 119
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->o()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 122
    goto :goto_2

    .line 123
    :cond_2
    :try_start_3
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->p()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 126
    move-object v10, v8

    .line 127
    move v11, v9

    .line 128
    :cond_3
    :goto_2
    :try_start_4
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->e()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 131
    move-object v4, v8

    .line 132
    goto :goto_4

    .line 133
    :goto_3
    instance-of v12, v4, Lokhttp3/internal/http2/ConnectionShutdownException;

    .line 135
    if-nez v12, :cond_10

    .line 137
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->k()Z

    .line 140
    move-result v12

    .line 141
    if-eqz v12, :cond_f

    .line 143
    :goto_4
    if-nez v10, :cond_4

    .line 145
    :try_start_5
    invoke-virtual {v3, v7}, Lokhttp3/internal/connection/c;->r(Z)Lokhttp3/f0$a;

    .line 148
    move-result-object v10

    .line 149
    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 152
    if-eqz v11, :cond_4

    .line 154
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->t()V

    .line 157
    move v11, v7

    .line 158
    goto :goto_5

    .line 159
    :catch_3
    move-exception p1

    .line 160
    goto/16 :goto_8

    .line 162
    :cond_4
    :goto_5
    invoke-virtual {v10, p1}, Lokhttp3/f0$a;->E(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 165
    move-result-object v10

    .line 166
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->h()Lokhttp3/internal/connection/f;

    .line 169
    move-result-object v12

    .line 170
    invoke-virtual {v12}, Lokhttp3/internal/connection/f;->b()Lokhttp3/t;

    .line 173
    move-result-object v12

    .line 174
    invoke-virtual {v10, v12}, Lokhttp3/f0$a;->u(Lokhttp3/t;)Lokhttp3/f0$a;

    .line 177
    move-result-object v10

    .line 178
    invoke-virtual {v10, v5, v6}, Lokhttp3/f0$a;->F(J)Lokhttp3/f0$a;

    .line 181
    move-result-object v10

    .line 182
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 185
    move-result-wide v12

    .line 186
    invoke-virtual {v10, v12, v13}, Lokhttp3/f0$a;->C(J)Lokhttp3/f0$a;

    .line 189
    move-result-object v10

    .line 190
    invoke-virtual {v10}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 193
    move-result-object v10

    .line 194
    invoke-virtual {v10}, Lokhttp3/f0;->y()I

    .line 197
    move-result v12

    .line 198
    invoke-direct {p0, v12}, Lokhttp3/internal/http/b;->b(I)Z

    .line 201
    move-result v13

    .line 202
    if-eqz v13, :cond_6

    .line 204
    invoke-virtual {v3, v7}, Lokhttp3/internal/connection/c;->r(Z)Lokhttp3/f0$a;

    .line 207
    move-result-object v7

    .line 208
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 211
    if-eqz v11, :cond_5

    .line 213
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->t()V

    .line 216
    :cond_5
    invoke-virtual {v7, p1}, Lokhttp3/f0$a;->E(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 219
    move-result-object p1

    .line 220
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->h()Lokhttp3/internal/connection/f;

    .line 223
    move-result-object v7

    .line 224
    invoke-virtual {v7}, Lokhttp3/internal/connection/f;->b()Lokhttp3/t;

    .line 227
    move-result-object v7

    .line 228
    invoke-virtual {p1, v7}, Lokhttp3/f0$a;->u(Lokhttp3/t;)Lokhttp3/f0$a;

    .line 231
    move-result-object p1

    .line 232
    invoke-virtual {p1, v5, v6}, Lokhttp3/f0$a;->F(J)Lokhttp3/f0$a;

    .line 235
    move-result-object p1

    .line 236
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 239
    move-result-wide v5

    .line 240
    invoke-virtual {p1, v5, v6}, Lokhttp3/f0$a;->C(J)Lokhttp3/f0$a;

    .line 243
    move-result-object p1

    .line 244
    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 247
    move-result-object v10

    .line 248
    invoke-virtual {v10}, Lokhttp3/f0;->y()I

    .line 251
    move-result v12

    .line 252
    :cond_6
    invoke-virtual {v3, v10}, Lokhttp3/internal/connection/c;->s(Lokhttp3/f0;)V

    .line 255
    iget-boolean p1, p0, Lokhttp3/internal/http/b;->b:Z

    .line 257
    if-eqz p1, :cond_7

    .line 259
    const/16 p1, 0x65

    .line 261
    if-ne v12, p1, :cond_7

    .line 263
    new-instance p1, Lokhttp3/f0$a;

    .line 265
    invoke-direct {p1, v10}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 268
    sget-object v5, Lgc/f;->c:Lokhttp3/g0;

    .line 270
    invoke-virtual {p1, v5}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 273
    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 276
    move-result-object p1

    .line 277
    goto :goto_6

    .line 278
    :cond_7
    new-instance p1, Lokhttp3/f0$a;

    .line 280
    invoke-direct {p1, v10}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 283
    invoke-virtual {v3, v10}, Lokhttp3/internal/connection/c;->q(Lokhttp3/f0;)Lokhttp3/g0;

    .line 286
    move-result-object v5

    .line 287
    invoke-virtual {p1, v5}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 290
    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    .line 293
    move-result-object p1

    .line 294
    :goto_6
    invoke-virtual {p1}, Lokhttp3/f0;->a0()Lokhttp3/d0;

    .line 297
    move-result-object v5

    .line 298
    invoke-virtual {v5, v0}, Lokhttp3/d0;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 301
    move-result-object v5

    .line 302
    invoke-static {v1, v5, v9}, Lkotlin/text/StringsKt;->c2(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 305
    move-result v5

    .line 306
    if-nez v5, :cond_8

    .line 308
    invoke-virtual {p1, v0, v8}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 311
    move-result-object v0

    .line 312
    invoke-static {v1, v0, v9}, Lkotlin/text/StringsKt;->c2(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_9

    .line 318
    :cond_8
    invoke-virtual {v3}, Lokhttp3/internal/connection/c;->o()V

    .line 321
    :cond_9
    const/16 v0, 0xcc

    .line 323
    if-eq v12, v0, :cond_a

    .line 325
    const/16 v0, 0xcd

    .line 327
    if-ne v12, v0, :cond_d

    .line 329
    :cond_a
    invoke-virtual {p1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 332
    move-result-object v0

    .line 333
    if-eqz v0, :cond_b

    .line 335
    invoke-virtual {v0}, Lokhttp3/g0;->g()J

    .line 338
    move-result-wide v0

    .line 339
    goto :goto_7

    .line 340
    :cond_b
    const-wide/16 v0, -0x1

    .line 342
    :goto_7
    const-wide/16 v5, 0x0

    .line 344
    cmp-long v0, v0, v5

    .line 346
    if-lez v0, :cond_d

    .line 348
    new-instance v0, Ljava/net/ProtocolException;

    .line 350
    new-instance v1, Ljava/lang/StringBuilder;

    .line 352
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 355
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 358
    const-string v2, " had non-zero Content-Length: "

    .line 360
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    invoke-virtual {p1}, Lokhttp3/f0;->t()Lokhttp3/g0;

    .line 366
    move-result-object p1

    .line 367
    if-eqz p1, :cond_c

    .line 369
    invoke-virtual {p1}, Lokhttp3/g0;->g()J

    .line 372
    move-result-wide v2

    .line 373
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 376
    move-result-object v8

    .line 377
    :cond_c
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 380
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 383
    move-result-object p1

    .line 384
    invoke-direct {v0, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 387
    throw v0
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 388
    :cond_d
    return-object p1

    .line 389
    :goto_8
    if-eqz v4, :cond_e

    .line 391
    invoke-static {v4, p1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 394
    throw v4

    .line 395
    :cond_e
    throw p1

    .line 396
    :cond_f
    throw v4

    .line 397
    :cond_10
    throw v4
.end method
