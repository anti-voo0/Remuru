.class public final Lcom/loc/df;
.super Ljava/lang/Object;
.source "CollectionUploader.java"


# direct methods
.method public static a([B)Z
    .locals 6

    .prologue
    .line 1
    const-string v0, "cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&"

    .line 3
    if-eqz p0, :cond_3

    .line 5
    :try_start_0
    new-instance v1, Lcom/loc/em;

    .line 7
    invoke-direct {v1}, Lcom/loc/em;-><init>()V

    .line 10
    iget-object v2, v1, Lcom/loc/em;->b:Ljava/util/Map;

    .line 12
    const-string v3, "Content-Type"

    .line 14
    const-string v4, "application/octet-stream"

    .line 16
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object v2, v1, Lcom/loc/em;->b:Ljava/util/Map;

    .line 21
    const-string v3, "aps_c_src"

    .line 23
    invoke-static {}, Lcom/loc/em;->a()Ljava/lang/String;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    .line 30
    move-result-object v4

    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-static {v4, v5}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    iget-object v2, v1, Lcom/loc/em;->b:Ljava/util/Map;

    .line 41
    const-string v3, "aps_c_key"

    .line 43
    invoke-static {}, Lcom/loc/em;->b()Ljava/lang/String;

    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    .line 50
    move-result-object v4

    .line 51
    invoke-static {v4, v5}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    iput-object p0, v1, Lcom/loc/em;->d:[B

    .line 60
    sget-boolean p0, Lcom/loc/cw;->a:Z

    .line 62
    if-eqz p0, :cond_0

    .line 64
    const-string p0, "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&"

    .line 66
    :goto_0
    iput-object p0, v1, Lcom/loc/em;->a:Ljava/lang/String;

    .line 68
    goto :goto_2

    .line 69
    :cond_0
    sget-boolean p0, Lcom/loc/cw;->b:Z

    .line 71
    if-eqz p0, :cond_1

    .line 73
    const-string p0, "https://"

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const-string p0, "http://"

    .line 78
    :goto_1
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    move-result-object p0

    .line 82
    goto :goto_0

    .line 83
    :goto_2
    invoke-static {}, Lcom/loc/ea;->b()Lcom/loc/eo;

    .line 86
    move-result-object p0

    .line 87
    invoke-interface {p0, v1}, Lcom/loc/eo;->a(Lcom/loc/em;)Lcom/loc/en;

    .line 90
    move-result-object p0

    .line 91
    if-eqz p0, :cond_2

    .line 93
    iget v0, p0, Lcom/loc/en;->a:I

    .line 95
    const/16 v1, 0xc8

    .line 97
    if-ne v0, v1, :cond_2

    .line 99
    iget-object p0, p0, Lcom/loc/en;->c:[B

    .line 101
    goto :goto_3

    .line 102
    :cond_2
    const/4 p0, 0x0

    .line 103
    :goto_3
    if-eqz p0, :cond_3

    .line 105
    const-string v0, "true"

    .line 107
    new-instance v1, Ljava/lang/String;

    .line 109
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 111
    invoke-direct {v1, p0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 114
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 118
    if-eqz p0, :cond_3

    .line 120
    const/4 p0, 0x1

    .line 121
    return p0

    .line 122
    :catch_0
    move-exception p0

    .line 123
    invoke-static {p0}, Lcom/loc/el;->a(Ljava/lang/Throwable;)V

    .line 126
    :cond_3
    const/4 p0, 0x0

    .line 127
    return p0
.end method
