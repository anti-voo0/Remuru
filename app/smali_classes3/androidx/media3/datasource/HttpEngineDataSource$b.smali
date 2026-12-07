.class final Landroidx/media3/datasource/HttpEngineDataSource$b;
.super Ljava/lang/Object;
.source "HttpEngineDataSource.java"

# interfaces
.implements Landroid/net/http/UrlRequest$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/datasource/HttpEngineDataSource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "b"
.end annotation


# instance fields
.field private volatile a:Z

.field final synthetic b:Landroidx/media3/datasource/HttpEngineDataSource;


# direct methods
.method constructor <init>(Landroidx/media3/datasource/HttpEngineDataSource;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z

    .line 9
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z

    .line 4
    return-void
.end method

.method public declared-synchronized onCanceled(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;)V
    .locals 0
    .param p2    # Landroid/net/http/UrlResponseInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    monitor-exit p0

    .line 3
    return-void
.end method

.method public declared-synchronized onFailed(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;Landroid/net/http/HttpException;)V
    .locals 0
    .param p2    # Landroid/net/http/UrlResponseInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {p3}, Landroidx/media3/datasource/t0;->a(Ljava/lang/Object;)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    invoke-static {p3}, Landroidx/media3/datasource/u0;->a(Ljava/lang/Object;)Landroid/net/http/NetworkException;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Landroidx/media3/datasource/v0;->a(Landroid/net/http/NetworkException;)I

    .line 21
    move-result p1

    .line 22
    const/4 p2, 0x1

    .line 23
    if-ne p1, p2, :cond_1

    .line 25
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 27
    new-instance p2, Ljava/net/UnknownHostException;

    .line 29
    invoke-direct {p2}, Ljava/net/UnknownHostException;-><init>()V

    .line 32
    invoke-static {p1, p2}, Landroidx/media3/datasource/HttpEngineDataSource;->A(Landroidx/media3/datasource/HttpEngineDataSource;Ljava/io/IOException;)Ljava/io/IOException;

    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 40
    invoke-static {p1, p3}, Landroidx/media3/datasource/HttpEngineDataSource;->A(Landroidx/media3/datasource/HttpEngineDataSource;Ljava/io/IOException;)Ljava/io/IOException;

    .line 43
    :goto_0
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 45
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->B(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/common/util/p;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    monitor-exit p0

    .line 53
    return-void

    .line 54
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    throw p1
.end method

.method public declared-synchronized onReadCompleted(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;Ljava/nio/ByteBuffer;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 10
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->B(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/common/util/p;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    throw p1
.end method

.method public declared-synchronized onRedirectReceived(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;Ljava/lang/String;)V
    .locals 8

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 10
    invoke-static {v0}, Landroidx/media3/datasource/HttpEngineDataSource;->y(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/datasource/v;

    .line 13
    move-result-object v6

    .line 14
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {p2}, Landroidx/media3/datasource/e0;->a(Landroid/net/http/UrlResponseInfo;)I

    .line 20
    move-result v2

    .line 21
    iget v0, v6, Landroidx/media3/datasource/v;->c:I

    .line 23
    const/4 v1, 0x2

    .line 24
    if-ne v0, v1, :cond_2

    .line 26
    const/16 v0, 0x133

    .line 28
    if-eq v2, v0, :cond_1

    .line 30
    const/16 v0, 0x134

    .line 32
    if-ne v2, v0, :cond_2

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 36
    new-instance v1, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    .line 38
    invoke-static {p2}, Landroidx/media3/datasource/j0;->a(Landroid/net/http/UrlResponseInfo;)Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    invoke-static {p2}, Landroidx/media3/datasource/l0;->a(Landroid/net/http/UrlResponseInfo;)Landroid/net/http/HeaderBlock;

    .line 45
    move-result-object p2

    .line 46
    invoke-static {p2}, Landroidx/media3/datasource/h0;->a(Landroid/net/http/HeaderBlock;)Ljava/util/Map;

    .line 49
    move-result-object v5

    .line 50
    sget-object v7, Landroidx/media3/common/util/r1;->f:[B

    .line 52
    const/4 v4, 0x0

    .line 53
    invoke-direct/range {v1 .. v7}, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;-><init>(ILjava/lang/String;Ljava/io/IOException;Ljava/util/Map;Landroidx/media3/datasource/v;[B)V

    .line 56
    invoke-static {p1, v1}, Landroidx/media3/datasource/HttpEngineDataSource;->A(Landroidx/media3/datasource/HttpEngineDataSource;Ljava/io/IOException;)Ljava/io/IOException;

    .line 59
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 61
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->B(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/common/util/p;

    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    move-object p1, v0

    .line 72
    goto/16 :goto_2

    .line 74
    :cond_2
    :try_start_2
    iget-object v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 76
    invoke-static {v0}, Landroidx/media3/datasource/HttpEngineDataSource;->C(Landroidx/media3/datasource/HttpEngineDataSource;)Z

    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_3

    .line 82
    iget-object v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 84
    invoke-static {v0}, Landroidx/media3/datasource/HttpEngineDataSource;->D(Landroidx/media3/datasource/HttpEngineDataSource;)V

    .line 87
    :cond_3
    invoke-static {}, Ljava/net/CookieHandler;->getDefault()Ljava/net/CookieHandler;

    .line 90
    move-result-object v0

    .line 91
    if-nez v0, :cond_4

    .line 93
    iget-object v3, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 95
    invoke-static {v3}, Landroidx/media3/datasource/HttpEngineDataSource;->E(Landroidx/media3/datasource/HttpEngineDataSource;)Z

    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_4

    .line 101
    new-instance v0, Ljava/net/CookieManager;

    .line 103
    invoke-direct {v0}, Ljava/net/CookieManager;-><init>()V

    .line 106
    :cond_4
    invoke-static {p2}, Landroidx/media3/datasource/k0;->a(Landroid/net/http/UrlResponseInfo;)Ljava/lang/String;

    .line 109
    move-result-object v3

    .line 110
    invoke-static {p2}, Landroidx/media3/datasource/l0;->a(Landroid/net/http/UrlResponseInfo;)Landroid/net/http/HeaderBlock;

    .line 113
    move-result-object p2

    .line 114
    invoke-static {p2}, Landroidx/media3/datasource/h0;->a(Landroid/net/http/HeaderBlock;)Ljava/util/Map;

    .line 117
    move-result-object p2

    .line 118
    invoke-static {v3, p2, v0}, Landroidx/media3/datasource/c1;->e(Ljava/lang/String;Ljava/util/Map;Ljava/net/CookieHandler;)V

    .line 121
    invoke-static {v3, p2, v0}, Landroidx/media3/datasource/c1;->c(Ljava/lang/String;Ljava/util/Map;Ljava/net/CookieHandler;)Ljava/lang/String;

    .line 124
    move-result-object p2

    .line 125
    iget-object v0, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 127
    invoke-static {v0}, Landroidx/media3/datasource/HttpEngineDataSource;->F(Landroidx/media3/datasource/HttpEngineDataSource;)Z

    .line 130
    move-result v0

    .line 131
    const/4 v3, 0x1

    .line 132
    if-eqz v0, :cond_5

    .line 134
    iget v0, v6, Landroidx/media3/datasource/v;->c:I

    .line 136
    if-ne v0, v1, :cond_5

    .line 138
    const/16 v0, 0x12e

    .line 140
    if-ne v2, v0, :cond_5

    .line 142
    move v0, v3

    .line 143
    goto :goto_0

    .line 144
    :cond_5
    const/4 v0, 0x0

    .line 145
    :goto_0
    if-nez v0, :cond_7

    .line 147
    iget-object v2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 149
    invoke-static {v2}, Landroidx/media3/datasource/HttpEngineDataSource;->E(Landroidx/media3/datasource/HttpEngineDataSource;)Z

    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_6

    .line 155
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 158
    move-result v2

    .line 159
    if-eqz v2, :cond_7

    .line 161
    :cond_6
    invoke-static {p1}, Landroidx/media3/datasource/w0;->a(Landroid/net/http/UrlRequest;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 164
    monitor-exit p0

    .line 165
    return-void

    .line 166
    :cond_7
    :try_start_3
    invoke-static {p1}, Landroidx/media3/datasource/x0;->a(Landroid/net/http/UrlRequest;)V

    .line 169
    if-nez v0, :cond_8

    .line 171
    iget p1, v6, Landroidx/media3/datasource/v;->c:I

    .line 173
    if-ne p1, v1, :cond_8

    .line 175
    invoke-virtual {v6}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1, p3}, Landroidx/media3/datasource/v$b;->k(Ljava/lang/String;)Landroidx/media3/datasource/v$b;

    .line 182
    invoke-virtual {p1, v3}, Landroidx/media3/datasource/v$b;->e(I)Landroidx/media3/datasource/v$b;

    .line 185
    const/4 p3, 0x0

    .line 186
    invoke-virtual {p1, p3}, Landroidx/media3/datasource/v$b;->d([B)Landroidx/media3/datasource/v$b;

    .line 189
    invoke-virtual {p1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 192
    move-result-object p1

    .line 193
    goto :goto_1

    .line 194
    :cond_8
    invoke-static {p3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {v6, p1}, Landroidx/media3/datasource/v;->i(Landroid/net/Uri;)Landroidx/media3/datasource/v;

    .line 201
    move-result-object p1

    .line 202
    :goto_1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 205
    move-result p3

    .line 206
    if-nez p3, :cond_9

    .line 208
    new-instance p3, Ljava/util/HashMap;

    .line 210
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 213
    iget-object v0, v6, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 215
    invoke-virtual {p3, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 218
    const-string v0, "Cookie"

    .line 220
    invoke-virtual {p3, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    invoke-virtual {p1}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p1, p3}, Landroidx/media3/datasource/v$b;->f(Ljava/util/Map;)Landroidx/media3/datasource/v$b;

    .line 230
    invoke-virtual {p1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 233
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 234
    :cond_9
    :try_start_4
    iget-object p2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 236
    invoke-static {p2, p1}, Landroidx/media3/datasource/HttpEngineDataSource;->G(Landroidx/media3/datasource/HttpEngineDataSource;Landroidx/media3/datasource/v;)Landroidx/media3/datasource/HttpEngineDataSource$c;

    .line 239
    move-result-object p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 240
    :try_start_5
    iget-object p2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 242
    invoke-static {p2}, Landroidx/media3/datasource/HttpEngineDataSource;->H(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/datasource/HttpEngineDataSource$c;

    .line 245
    move-result-object p2

    .line 246
    if-eqz p2, :cond_a

    .line 248
    iget-object p2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 250
    invoke-static {p2}, Landroidx/media3/datasource/HttpEngineDataSource;->H(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/datasource/HttpEngineDataSource$c;

    .line 253
    move-result-object p2

    .line 254
    invoke-virtual {p2}, Landroidx/media3/datasource/HttpEngineDataSource$c;->a()V

    .line 257
    :cond_a
    iget-object p2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 259
    invoke-static {p2, p1}, Landroidx/media3/datasource/HttpEngineDataSource;->I(Landroidx/media3/datasource/HttpEngineDataSource;Landroidx/media3/datasource/HttpEngineDataSource$c;)Landroidx/media3/datasource/HttpEngineDataSource$c;

    .line 262
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 264
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->H(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/datasource/HttpEngineDataSource$c;

    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {p1}, Landroidx/media3/datasource/HttpEngineDataSource$c;->e()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 271
    monitor-exit p0

    .line 272
    return-void

    .line 273
    :catch_0
    move-exception v0

    .line 274
    move-object p1, v0

    .line 275
    :try_start_6
    iget-object p2, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 277
    invoke-static {p2, p1}, Landroidx/media3/datasource/HttpEngineDataSource;->A(Landroidx/media3/datasource/HttpEngineDataSource;Ljava/io/IOException;)Ljava/io/IOException;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 280
    monitor-exit p0

    .line 281
    return-void

    .line 282
    :goto_2
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 283
    throw p1
.end method

.method public declared-synchronized onResponseStarted(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;)V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {p2}, Landroidx/media3/datasource/k0;->a(Landroid/net/http/UrlResponseInfo;)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p2}, Landroidx/media3/datasource/l0;->a(Landroid/net/http/UrlResponseInfo;)Landroid/net/http/HeaderBlock;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroidx/media3/datasource/h0;->a(Landroid/net/http/HeaderBlock;)Ljava/util/Map;

    .line 19
    move-result-object v0

    .line 20
    invoke-static {}, Ljava/net/CookieHandler;->getDefault()Ljava/net/CookieHandler;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {p1, v0, v1}, Landroidx/media3/datasource/c1;->e(Ljava/lang/String;Ljava/util/Map;Ljava/net/CookieHandler;)V

    .line 27
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 29
    invoke-static {p1, p2}, Landroidx/media3/datasource/HttpEngineDataSource;->J(Landroidx/media3/datasource/HttpEngineDataSource;Landroid/net/http/UrlResponseInfo;)Landroid/net/http/UrlResponseInfo;

    .line 32
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 34
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->B(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/common/util/p;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    throw p1
.end method

.method public declared-synchronized onSucceeded(Landroid/net/http/UrlRequest;Landroid/net/http/UrlResponseInfo;)V
    .locals 0

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-static {p1, p2}, Landroidx/media3/datasource/HttpEngineDataSource;->z(Landroidx/media3/datasource/HttpEngineDataSource;Z)Z

    .line 14
    iget-object p1, p0, Landroidx/media3/datasource/HttpEngineDataSource$b;->b:Landroidx/media3/datasource/HttpEngineDataSource;

    .line 16
    invoke-static {p1}, Landroidx/media3/datasource/HttpEngineDataSource;->B(Landroidx/media3/datasource/HttpEngineDataSource;)Landroidx/media3/common/util/p;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroidx/media3/common/util/p;->g()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    throw p1
.end method
