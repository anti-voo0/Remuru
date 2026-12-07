.class public final Lcom/amap/api/col/s/bh;
.super Ljava/lang/Exception;
.source "AMapCoreException.java"


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:I

.field private g:I

.field private volatile h:Z

.field private i:Ljava/lang/String;

.field private j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 16

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    invoke-direct/range {p0 .. p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    const-string v2, "\u672a\u77e5\u7684\u9519\u8bef"

    iput-object v2, v0, Lcom/amap/api/col/s/bh;->a:Ljava/lang/String;

    .line 3
    const-string v3, ""

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->b:Ljava/lang/String;

    .line 4
    iput-object v3, v0, Lcom/amap/api/col/s/bh;->c:Ljava/lang/String;

    .line 5
    const-string v3, "1900"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 6
    const-string v3, "UnknownError"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    const/4 v3, -0x1

    .line 7
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 8
    iput v3, v0, Lcom/amap/api/col/s/bh;->g:I

    const/4 v4, 0x0

    .line 9
    iput-boolean v4, v0, Lcom/amap/api/col/s/bh;->h:Z

    .line 10
    iput-object v1, v0, Lcom/amap/api/col/s/bh;->a:Ljava/lang/String;

    .line 11
    const-string v4, "IO \u64cd\u4f5c\u5f02\u5e38 - IOException"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const-string v6, "DNS\u89e3\u6790\u5931\u8d25"

    const/4 v7, 0x7

    const/4 v8, 0x2

    const-string v9, "http\u8fde\u63a5\u5931\u8d25 - ConnectionException"

    const-string v10, "\u672a\u77e5\u4e3b\u673a - UnKnowHostException"

    const-string v11, "socket \u8fde\u63a5\u8d85\u65f6 - SocketTimeoutException"

    const-string v12, "socket \u8fde\u63a5\u5f02\u5e38 - SocketException"

    const/4 v13, 0x6

    const/4 v14, 0x3

    if-eqz v5, :cond_0

    const/16 v3, 0x15

    .line 12
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 13
    const-string v3, "1902"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 14
    const-string v3, "IOException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 15
    :cond_0
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v3, 0x16

    .line 16
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto/16 :goto_0

    .line 17
    :cond_1
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v3, 0x17

    .line 18
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 19
    const-string v3, "1802"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 20
    const-string v3, "SocketTimeoutException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 21
    :cond_2
    const-string v5, "\u65e0\u6548\u7684\u53c2\u6570 - IllegalArgumentException"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v3, 0x18

    .line 22
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 23
    const-string v3, "1901"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 24
    const-string v3, "IllegalArgumentException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 25
    :cond_3
    const-string v5, "\u7a7a\u6307\u9488\u5f02\u5e38 - NullPointException"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v3, 0x19

    .line 26
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 27
    const-string v3, "1903"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 28
    const-string v3, "NullPointException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 29
    :cond_4
    const-string v5, "url\u5f02\u5e38 - MalformedURLException"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v3, 0x1a

    .line 30
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 31
    const-string v3, "1803"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 32
    const-string v3, "MalformedURLException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 33
    :cond_5
    invoke-virtual {v10, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v3, 0x1b

    .line 34
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 35
    const-string v3, "1804"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 36
    const-string v3, "UnknownHostException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 37
    :cond_6
    const-string v5, "\u670d\u52a1\u5668\u8fde\u63a5\u5931\u8d25 - UnknownServiceException"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    const/16 v3, 0x1c

    .line 38
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 39
    const-string v3, "1805"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 40
    const-string v3, "CannotConnectToHostException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 41
    :cond_7
    const-string v5, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v3, 0x1d

    .line 42
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 43
    const-string v3, "1801"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 44
    const-string v3, "ProtocolException"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 45
    :cond_8
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const-string v15, "ConnectionException"

    const/16 v3, 0x1e

    if-eqz v5, :cond_9

    .line 46
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 47
    const-string v3, "1806"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 48
    iput-object v15, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 49
    :cond_9
    const-string v5, "\u670d\u52a1QPS\u8d85\u9650"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_a

    .line 50
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 51
    const-string v3, "2001"

    iput-object v3, v0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 52
    iput-object v15, v0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    goto/16 :goto_0

    .line 53
    :cond_a
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    const/16 v3, 0x1f

    .line 54
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto/16 :goto_0

    .line 55
    :cond_b
    const-string v3, "key\u9274\u6743\u5931\u8d25"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_c

    const/16 v3, 0x20

    .line 56
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto/16 :goto_0

    .line 57
    :cond_c
    const-string v3, "requeust is null"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    const/4 v3, 0x1

    .line 58
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto/16 :goto_0

    .line 59
    :cond_d
    const-string v3, "request url is empty"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_e

    .line 60
    iput v8, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 61
    :cond_e
    const-string v3, "response is null"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f

    .line 62
    iput v14, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 63
    :cond_f
    const-string v3, "thread pool has exception"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_10

    const/4 v3, 0x4

    .line 64
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 65
    :cond_10
    const-string v3, "sdk name is invalid"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_11

    const/4 v3, 0x5

    .line 66
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 67
    :cond_11
    const-string v3, "sdk info is null"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_12

    .line 68
    iput v13, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 69
    :cond_12
    const-string v3, "sdk packages is null"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    .line 70
    iput v7, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 71
    :cond_13
    const-string v3, "\u7ebf\u7a0b\u6c60\u4e3a\u7a7a"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_14

    const/16 v3, 0x8

    .line 72
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 73
    :cond_14
    const-string v3, "\u83b7\u53d6\u5bf9\u8c61\u9519\u8bef"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_15

    const/16 v3, 0x65

    .line 74
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    .line 75
    :cond_15
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_16

    .line 76
    iput v14, v0, Lcom/amap/api/col/s/bh;->f:I

    goto :goto_0

    :cond_16
    const/4 v3, -0x1

    .line 77
    iput v3, v0, Lcom/amap/api/col/s/bh;->f:I

    .line 78
    :goto_0
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_17

    .line 79
    iput v7, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void

    .line 80
    :cond_17
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_18

    .line 81
    iput v13, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void

    .line 82
    :cond_18
    invoke-virtual {v11, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_19

    .line 83
    iput v8, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void

    .line 84
    :cond_19
    invoke-virtual {v10, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1b

    .line 85
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1a

    .line 86
    iput v13, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void

    .line 87
    :cond_1a
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1b

    .line 88
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    .line 89
    iput v14, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void

    :cond_1b
    const/16 v1, 0x9

    .line 90
    iput v1, v0, Lcom/amap/api/col/s/bh;->g:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 91
    invoke-direct {p0, p1}, Lcom/amap/api/col/s/bh;-><init>(Ljava/lang/String;)V

    .line 92
    iput-object p2, p0, Lcom/amap/api/col/s/bh;->b:Ljava/lang/String;

    .line 93
    iput-object p3, p0, Lcom/amap/api/col/s/bh;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/col/s/bh;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final b(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/amap/api/col/s/bh;->i:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final c(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/amap/api/col/s/bh;->j:Ljava/util/Map;

    .line 3
    return-void
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/col/s/bh;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/col/s/bh;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/col/s/bh;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/amap/api/col/s/bh;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/bh;->f:I

    .line 3
    return v0
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/amap/api/col/s/bh;->g:I

    .line 3
    return v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    iput v0, p0, Lcom/amap/api/col/s/bh;->g:I

    .line 5
    return v0
.end method

.method public final k()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/amap/api/col/s/bh;->h:Z

    .line 3
    return v0
.end method

.method public final l()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/amap/api/col/s/bh;->h:Z

    .line 4
    return-void
.end method
