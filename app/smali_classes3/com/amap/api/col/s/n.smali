.class public final Lcom/amap/api/col/s/n;
.super Ljava/lang/Object;
.source "StatisticsUtil.java"


# static fields
.field static a:Lcom/amap/api/col/s/i2;


# direct methods
.method private static a(Ljava/lang/String;JZ)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    const-string v0, ",\"Success\":"

    .line 3
    const-string v1, "\",\"ResponseTime\":"

    .line 5
    const-string v2, "{\"RequestPath\":\""

    .line 7
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 9
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    const-string p0, "}"

    .line 29
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    return-object p0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    const-string p1, "StatisticsUtil"

    .line 40
    const-string p2, "generateNetWorkResponseStatisticsEntity"

    .line 42
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method private static b(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    const-string v0, "\",\"IsCacheRequest\":"

    .line 3
    const-string v1, "\",\"RequestParm\":\""

    .line 5
    const-string v2, "{\"RequestPath\":\""

    .line 7
    :try_start_0
    const-string v3, "?"

    .line 9
    const-string v4, ""

    .line 11
    invoke-virtual {p0, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 18
    move-result v5

    .line 19
    if-lez v3, :cond_1

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-virtual {p0, v6, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    move-result-object v6

    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 28
    if-ge v3, v5, :cond_0

    .line 30
    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 33
    move-result-object v4

    .line 34
    :cond_0
    move-object p0, v6

    .line 35
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 37
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 55
    const-string p0, "}"

    .line 57
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    return-object p0

    .line 65
    :catchall_0
    move-exception p0

    .line 66
    const-string p1, "StatisticsUtil"

    .line 68
    const-string v0, "generateNetWorkResponseStatisticsEntity"

    .line 70
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    const/4 p0, 0x0

    .line 74
    return-object p0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;JZ)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1, p2, p3, p4}, Lcom/amap/api/col/s/n;->a(Ljava/lang/String;JZ)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_2

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    move-result p2

    .line 11
    if-gtz p2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p2, Lcom/amap/api/col/s/n;->a:Lcom/amap/api/col/s/i2;

    .line 16
    if-nez p2, :cond_1

    .line 18
    new-instance p2, Lcom/amap/api/col/s/i2;

    .line 20
    const-string p3, "sea"

    .line 22
    const-string p4, "7.9.0"

    .line 24
    const-string v0, "O002"

    .line 26
    invoke-direct {p2, p0, p3, p4, v0}, Lcom/amap/api/col/s/i2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    sput-object p2, Lcom/amap/api/col/s/n;->a:Lcom/amap/api/col/s/i2;

    .line 31
    :cond_1
    sget-object p2, Lcom/amap/api/col/s/n;->a:Lcom/amap/api/col/s/i2;

    .line 33
    invoke-virtual {p2, p1}, Lcom/amap/api/col/s/i2;->a(Ljava/lang/String;)V

    .line 36
    sget-object p1, Lcom/amap/api/col/s/n;->a:Lcom/amap/api/col/s/i2;

    .line 38
    invoke-static {p1, p0}, Lcom/amap/api/col/s/j2;->d(Lcom/amap/api/col/s/i2;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :cond_2
    :goto_0
    return-void

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    const-string p1, "StatisticsUtil"

    .line 45
    const-string p2, "recordResponseAction"

    .line 47
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    return-void
.end method

.method public static d(Landroid/content/Context;Ljava/lang/String;Z)V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1, p2}, Lcom/amap/api/col/s/n;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    move-result p2

    .line 11
    if-gtz p2, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p2, Lcom/amap/api/col/s/i2;

    .line 16
    const-string v0, "sea"

    .line 18
    const-string v1, "7.9.0"

    .line 20
    const-string v2, "O006"

    .line 22
    invoke-direct {p2, p0, v0, v1, v2}, Lcom/amap/api/col/s/i2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    invoke-virtual {p2, p1}, Lcom/amap/api/col/s/i2;->a(Ljava/lang/String;)V

    .line 28
    invoke-static {p2, p0}, Lcom/amap/api/col/s/j2;->d(Lcom/amap/api/col/s/i2;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    :cond_1
    :goto_0
    return-void

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    const-string p1, "StatisticsUtil"

    .line 35
    const-string p2, "recordResponseAction"

    .line 37
    invoke-static {p0, p1, p2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    return-void
.end method
