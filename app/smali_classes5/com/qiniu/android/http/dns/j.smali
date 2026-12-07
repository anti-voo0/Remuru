.class public Lcom/qiniu/android/http/dns/j;
.super Lcom/qiniu/android/http/dns/a;
.source "HttpDns.java"

# interfaces
.implements Lcom/qiniu/android/http/dns/b;


# instance fields
.field private c:Lcom/qiniu/android/dns/c;

.field private d:Lcom/qiniu/android/dns/c;


# direct methods
.method public constructor <init>(I)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/qiniu/android/http/dns/a;-><init>()V

    .line 4
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/qiniu/android/storage/g;->b()[Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 15
    array-length v2, v0

    .line 16
    if-lez v2, :cond_0

    .line 18
    new-instance v2, Lcom/qiniu/android/dns/dns/f;

    .line 20
    sget-object v3, Lcom/qiniu/android/http/dns/a;->b:Ljava/util/concurrent/ExecutorService;

    .line 22
    invoke-direct {v2, v0, v1, p1, v3}, Lcom/qiniu/android/dns/dns/c;-><init>([Ljava/lang/String;IILjava/util/concurrent/ExecutorService;)V

    .line 25
    iput-object v2, p0, Lcom/qiniu/android/http/dns/j;->c:Lcom/qiniu/android/dns/c;

    .line 27
    :cond_0
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/qiniu/android/storage/g;->c()[Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    array-length v2, v0

    .line 38
    if-lez v2, :cond_1

    .line 40
    new-instance v2, Lcom/qiniu/android/dns/dns/f;

    .line 42
    sget-object v3, Lcom/qiniu/android/http/dns/a;->b:Ljava/util/concurrent/ExecutorService;

    .line 44
    invoke-direct {v2, v0, v1, p1, v3}, Lcom/qiniu/android/dns/dns/c;-><init>([Ljava/lang/String;IILjava/util/concurrent/ExecutorService;)V

    .line 47
    iput-object v2, p0, Lcom/qiniu/android/http/dns/j;->d:Lcom/qiniu/android/dns/c;

    .line 49
    :cond_1
    return-void
.end method


# virtual methods
.method public lookup(Ljava/lang/String;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/qiniu/android/http/dns/k;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/qiniu/android/storage/g;->d()Lcom/qiniu/android/storage/g;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, Lcom/qiniu/android/storage/g;->k:Z

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto/16 :goto_5

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/http/dns/j;->c:Lcom/qiniu/android/dns/c;

    .line 14
    if-nez v0, :cond_2

    .line 16
    iget-object v2, p0, Lcom/qiniu/android/http/dns/j;->d:Lcom/qiniu/android/dns/c;

    .line 18
    if-eqz v2, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance p1, Ljava/net/UnknownHostException;

    .line 23
    const-string v0, "resolver server is invalid"

    .line 25
    invoke-direct {p1, v0}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_2
    :goto_0
    const/4 v2, 0x0

    .line 30
    if-eqz v0, :cond_3

    .line 32
    :try_start_0
    new-instance v3, Lcom/qiniu/android/dns/b;

    .line 34
    invoke-direct {v3, p1, v2, v2, v2}, Lcom/qiniu/android/dns/b;-><init>(Ljava/lang/String;ZZI)V

    .line 37
    invoke-interface {v0, v3, v1}, Lcom/qiniu/android/dns/c;->a(Lcom/qiniu/android/dns/b;Lcom/qiniu/android/dns/e;)[Lcom/qiniu/android/dns/f;

    .line 40
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    goto :goto_1

    .line 42
    :catch_0
    :cond_3
    move-object v0, v1

    .line 43
    :goto_1
    if-eqz v0, :cond_4

    .line 45
    array-length v3, v0

    .line 46
    if-nez v3, :cond_5

    .line 48
    :cond_4
    iget-object v3, p0, Lcom/qiniu/android/http/dns/j;->d:Lcom/qiniu/android/dns/c;

    .line 50
    if-eqz v3, :cond_5

    .line 52
    :try_start_1
    new-instance v4, Lcom/qiniu/android/dns/b;

    .line 54
    invoke-direct {v4, p1, v2, v2, v2}, Lcom/qiniu/android/dns/b;-><init>(Ljava/lang/String;ZZI)V

    .line 57
    invoke-interface {v3, v4, v1}, Lcom/qiniu/android/dns/c;->a(Lcom/qiniu/android/dns/b;Lcom/qiniu/android/dns/e;)[Lcom/qiniu/android/dns/f;

    .line 60
    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 61
    :catch_1
    :cond_5
    if-eqz v0, :cond_9

    .line 63
    array-length v3, v0

    .line 64
    if-nez v3, :cond_6

    .line 66
    goto :goto_5

    .line 67
    :cond_6
    new-instance v1, Ljava/util/ArrayList;

    .line 69
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 72
    array-length v3, v0

    .line 73
    :goto_2
    if-ge v2, v3, :cond_9

    .line 75
    aget-object v4, v0, v2

    .line 77
    invoke-virtual {v4}, Lcom/qiniu/android/dns/f;->a()Z

    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_8

    .line 83
    invoke-virtual {v4}, Lcom/qiniu/android/dns/f;->b()Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_7

    .line 89
    goto :goto_3

    .line 90
    :cond_7
    move-object v9, p1

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    :goto_3
    new-instance v5, Ljava/lang/StringBuilder;

    .line 94
    const-string v6, "doh:<"

    .line 96
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    iget-object v6, v4, Lcom/qiniu/android/dns/f;->f:Ljava/lang/String;

    .line 101
    const-string v7, ">"

    .line 103
    invoke-static {v5, v6, v7}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    move-result-object v12

    .line 107
    new-instance v8, Lcom/qiniu/android/http/dns/e;

    .line 109
    iget-object v10, v4, Lcom/qiniu/android/dns/f;->a:Ljava/lang/String;

    .line 111
    iget-wide v5, v4, Lcom/qiniu/android/dns/f;->d:J

    .line 113
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 116
    move-result-object v11

    .line 117
    iget-wide v4, v4, Lcom/qiniu/android/dns/f;->d:J

    .line 119
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 122
    move-result-object v13

    .line 123
    move-object v9, p1

    .line 124
    invoke-direct/range {v8 .. v13}, Lcom/qiniu/android/http/dns/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V

    .line 127
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 132
    move-object p1, v9

    .line 133
    goto :goto_2

    .line 134
    :cond_9
    :goto_5
    return-object v1
.end method
