.class final Lcom/android/volley/toolbox/v;
.super Ljava/lang/Object;
.source "NetworkUtility.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/android/volley/toolbox/v$b;
    }
.end annotation


# static fields
.field private static final a:I = 0xbb8


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Lcom/android/volley/n;Lcom/android/volley/toolbox/v$b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/volley/n<",
            "*>;",
            "Lcom/android/volley/toolbox/v$b;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/android/volley/VolleyError;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/android/volley/n;->getRetryPolicy()Lcom/android/volley/s;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/android/volley/n;->getTimeoutMs()I

    .line 8
    move-result v1

    .line 9
    :try_start_0
    invoke-static {p1}, Lcom/android/volley/toolbox/v$b;->a(Lcom/android/volley/toolbox/v$b;)Lcom/android/volley/VolleyError;

    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0, v2}, Lcom/android/volley/s;->b(Lcom/android/volley/VolleyError;)V
    :try_end_0
    .catch Lcom/android/volley/VolleyError; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    invoke-static {p1}, Lcom/android/volley/toolbox/v$b;->b(Lcom/android/volley/toolbox/v$b;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v0

    .line 24
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    const-string v0, "%s-retry [timeout=%s]"

    .line 30
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, Lcom/android/volley/n;->addMarker(Ljava/lang/String;)V

    .line 37
    return-void

    .line 38
    :catch_0
    move-exception v0

    .line 39
    invoke-static {p1}, Lcom/android/volley/toolbox/v$b;->b(Lcom/android/volley/toolbox/v$b;)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object v1

    .line 47
    filled-new-array {p1, v1}, [Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    const-string v1, "%s-timeout-giveup [timeout=%s]"

    .line 53
    invoke-static {v1, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lcom/android/volley/n;->addMarker(Ljava/lang/String;)V

    .line 60
    throw v0
.end method

.method static b(Lcom/android/volley/n;JLjava/util/List;)Lcom/android/volley/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/volley/n<",
            "*>;J",
            "Ljava/util/List<",
            "Lcom/android/volley/i;",
            ">;)",
            "Lcom/android/volley/l;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/android/volley/n;->getCacheEntry()Lcom/android/volley/e$a;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    new-instance v0, Lcom/android/volley/l;

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    const/16 v1, 0x130

    .line 13
    move-wide v4, p1

    .line 14
    move-object v6, p3

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/android/volley/l;-><init>(I[BZJLjava/util/List;)V

    .line 18
    return-object v0

    .line 19
    :cond_0
    move-wide v4, p1

    .line 20
    move-object v6, p3

    .line 21
    invoke-static {v6, p0}, Lcom/android/volley/toolbox/m;->a(Ljava/util/List;Lcom/android/volley/e$a;)Ljava/util/List;

    .line 24
    move-result-object v7

    .line 25
    new-instance v1, Lcom/android/volley/l;

    .line 27
    iget-object v3, p0, Lcom/android/volley/e$a;->a:[B

    .line 29
    move-wide v5, v4

    .line 30
    const/4 v4, 0x1

    .line 31
    const/16 v2, 0x130

    .line 33
    invoke-direct/range {v1 .. v7}, Lcom/android/volley/l;-><init>(I[BZJLjava/util/List;)V

    .line 36
    return-object v1
.end method

.method static c(Ljava/io/InputStream;ILcom/android/volley/toolbox/h;)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Error occurred when closing InputStream"

    .line 3
    new-instance v1, Lcom/android/volley/toolbox/y;

    .line 5
    invoke-direct {v1, p2, p1}, Lcom/android/volley/toolbox/y;-><init>(Lcom/android/volley/toolbox/h;I)V

    .line 8
    const/16 p1, 0x400

    .line 10
    const/4 v2, 0x0

    .line 11
    :try_start_0
    invoke-virtual {p2, p1}, Lcom/android/volley/toolbox/h;->a(I)[B

    .line 14
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :goto_0
    :try_start_1
    invoke-virtual {p0, p1}, Ljava/io/InputStream;->read([B)I

    .line 18
    move-result v3

    .line 19
    const/4 v4, -0x1

    .line 20
    if-eq v3, v4, :cond_0

    .line 22
    invoke-virtual {v1, p1, v2, v3}, Lcom/android/volley/toolbox/y;->write([BII)V

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v3

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 31
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :try_start_2
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 35
    goto :goto_1

    .line 36
    :catch_0
    new-array p0, v2, [Ljava/lang/Object;

    .line 38
    invoke-static {v0, p0}, Lcom/android/volley/t;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 41
    :goto_1
    invoke-virtual {p2, p1}, Lcom/android/volley/toolbox/h;->b([B)V

    .line 44
    invoke-virtual {v1}, Lcom/android/volley/toolbox/y;->close()V

    .line 47
    return-object v3

    .line 48
    :catchall_1
    move-exception v3

    .line 49
    const/4 p1, 0x0

    .line 50
    :goto_2
    if-eqz p0, :cond_1

    .line 52
    :try_start_3
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 55
    goto :goto_3

    .line 56
    :catch_1
    new-array p0, v2, [Ljava/lang/Object;

    .line 58
    invoke-static {v0, p0}, Lcom/android/volley/t;->f(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 61
    :cond_1
    :goto_3
    invoke-virtual {p2, p1}, Lcom/android/volley/toolbox/h;->b([B)V

    .line 64
    invoke-virtual {v1}, Lcom/android/volley/toolbox/y;->close()V

    .line 67
    throw v3
.end method

.method static d(JLcom/android/volley/n;[BI)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/android/volley/n<",
            "*>;[BI)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lcom/android/volley/t;->b:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    const-wide/16 v0, 0xbb8

    .line 7
    cmp-long v0, p0, v0

    .line 9
    if-lez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    move-result-object p0

    .line 17
    if-eqz p3, :cond_2

    .line 19
    array-length p1, p3

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object p1

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    const-string p1, "null"

    .line 27
    :goto_1
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p2}, Lcom/android/volley/n;->getRetryPolicy()Lcom/android/volley/s;

    .line 34
    move-result-object p4

    .line 35
    invoke-interface {p4}, Lcom/android/volley/s;->a()I

    .line 38
    move-result p4

    .line 39
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 42
    move-result-object p4

    .line 43
    filled-new-array {p2, p0, p1, p3, p4}, [Ljava/lang/Object;

    .line 46
    move-result-object p0

    .line 47
    const-string p1, "HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]"

    .line 49
    invoke-static {p1, p0}, Lcom/android/volley/t;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 52
    return-void
.end method

.method static e(Lcom/android/volley/n;Ljava/io/IOException;JLcom/android/volley/toolbox/n;[B)Lcom/android/volley/toolbox/v$b;
    .locals 9
    .param p4    # Lcom/android/volley/toolbox/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/volley/n<",
            "*>;",
            "Ljava/io/IOException;",
            "J",
            "Lcom/android/volley/toolbox/n;",
            "[B)",
            "Lcom/android/volley/toolbox/v$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/android/volley/VolleyError;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/net/SocketTimeoutException;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    new-instance p0, Lcom/android/volley/toolbox/v$b;

    .line 8
    new-instance p1, Lcom/android/volley/TimeoutError;

    .line 10
    invoke-direct {p1}, Lcom/android/volley/TimeoutError;-><init>()V

    .line 13
    const-string p2, "socket"

    .line 15
    invoke-direct {p0, p2, p1, v1}, Lcom/android/volley/toolbox/v$b;-><init>(Ljava/lang/String;Lcom/android/volley/VolleyError;Lcom/android/volley/toolbox/v$a;)V

    .line 18
    return-object p0

    .line 19
    :cond_0
    instance-of v0, p1, Ljava/net/MalformedURLException;

    .line 21
    if-nez v0, :cond_9

    .line 23
    if-eqz p4, :cond_7

    .line 25
    invoke-virtual {p4}, Lcom/android/volley/toolbox/n;->e()I

    .line 28
    move-result v3

    .line 29
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0}, Lcom/android/volley/n;->getUrl()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    const-string v0, "Unexpected response code %d for %s"

    .line 43
    invoke-static {v0, p1}, Lcom/android/volley/t;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 46
    if-eqz p5, :cond_6

    .line 48
    invoke-virtual {p4}, Lcom/android/volley/toolbox/n;->d()Ljava/util/List;

    .line 51
    move-result-object v8

    .line 52
    new-instance v2, Lcom/android/volley/l;

    .line 54
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 57
    move-result-wide v4

    .line 58
    sub-long v6, v4, p2

    .line 60
    const/4 v5, 0x0

    .line 61
    move-object v4, p5

    .line 62
    invoke-direct/range {v2 .. v8}, Lcom/android/volley/l;-><init>(I[BZJLjava/util/List;)V

    .line 65
    const/16 p1, 0x191

    .line 67
    if-eq v3, p1, :cond_5

    .line 69
    const/16 p1, 0x193

    .line 71
    if-ne v3, p1, :cond_1

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/16 p1, 0x190

    .line 76
    if-lt v3, p1, :cond_3

    .line 78
    const/16 p1, 0x1f3

    .line 80
    if-le v3, p1, :cond_2

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    new-instance p0, Lcom/android/volley/ClientError;

    .line 85
    invoke-direct {p0, v2}, Lcom/android/volley/VolleyError;-><init>(Lcom/android/volley/l;)V

    .line 88
    throw p0

    .line 89
    :cond_3
    :goto_0
    const/16 p1, 0x1f4

    .line 91
    if-lt v3, p1, :cond_4

    .line 93
    const/16 p1, 0x257

    .line 95
    if-gt v3, p1, :cond_4

    .line 97
    invoke-virtual {p0}, Lcom/android/volley/n;->shouldRetryServerErrors()Z

    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_4

    .line 103
    new-instance p0, Lcom/android/volley/toolbox/v$b;

    .line 105
    new-instance p1, Lcom/android/volley/ServerError;

    .line 107
    invoke-direct {p1, v2}, Lcom/android/volley/VolleyError;-><init>(Lcom/android/volley/l;)V

    .line 110
    const-string p2, "server"

    .line 112
    invoke-direct {p0, p2, p1, v1}, Lcom/android/volley/toolbox/v$b;-><init>(Ljava/lang/String;Lcom/android/volley/VolleyError;Lcom/android/volley/toolbox/v$a;)V

    .line 115
    return-object p0

    .line 116
    :cond_4
    new-instance p0, Lcom/android/volley/ServerError;

    .line 118
    invoke-direct {p0, v2}, Lcom/android/volley/VolleyError;-><init>(Lcom/android/volley/l;)V

    .line 121
    throw p0

    .line 122
    :cond_5
    :goto_1
    new-instance p0, Lcom/android/volley/toolbox/v$b;

    .line 124
    new-instance p1, Lcom/android/volley/AuthFailureError;

    .line 126
    invoke-direct {p1, v2}, Lcom/android/volley/VolleyError;-><init>(Lcom/android/volley/l;)V

    .line 129
    const-string p2, "auth"

    .line 131
    invoke-direct {p0, p2, p1, v1}, Lcom/android/volley/toolbox/v$b;-><init>(Ljava/lang/String;Lcom/android/volley/VolleyError;Lcom/android/volley/toolbox/v$a;)V

    .line 134
    return-object p0

    .line 135
    :cond_6
    new-instance p0, Lcom/android/volley/toolbox/v$b;

    .line 137
    new-instance p1, Lcom/android/volley/NetworkError;

    .line 139
    invoke-direct {p1}, Lcom/android/volley/NetworkError;-><init>()V

    .line 142
    const-string p2, "network"

    .line 144
    invoke-direct {p0, p2, p1, v1}, Lcom/android/volley/toolbox/v$b;-><init>(Ljava/lang/String;Lcom/android/volley/VolleyError;Lcom/android/volley/toolbox/v$a;)V

    .line 147
    return-object p0

    .line 148
    :cond_7
    invoke-virtual {p0}, Lcom/android/volley/n;->shouldRetryConnectionErrors()Z

    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_8

    .line 154
    new-instance p0, Lcom/android/volley/toolbox/v$b;

    .line 156
    new-instance p1, Lcom/android/volley/NoConnectionError;

    .line 158
    invoke-direct {p1}, Lcom/android/volley/NoConnectionError;-><init>()V

    .line 161
    const-string p2, "connection"

    .line 163
    invoke-direct {p0, p2, p1, v1}, Lcom/android/volley/toolbox/v$b;-><init>(Ljava/lang/String;Lcom/android/volley/VolleyError;Lcom/android/volley/toolbox/v$a;)V

    .line 166
    return-object p0

    .line 167
    :cond_8
    new-instance p0, Lcom/android/volley/NoConnectionError;

    .line 169
    invoke-direct {p0, p1}, Lcom/android/volley/VolleyError;-><init>(Ljava/lang/Throwable;)V

    .line 172
    throw p0

    .line 173
    :cond_9
    new-instance p2, Ljava/lang/RuntimeException;

    .line 175
    new-instance p3, Ljava/lang/StringBuilder;

    .line 177
    const-string p4, "Bad URL "

    .line 179
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 182
    invoke-virtual {p0}, Lcom/android/volley/n;->getUrl()Ljava/lang/String;

    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    move-result-object p0

    .line 193
    invoke-direct {p2, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 196
    throw p2
.end method
