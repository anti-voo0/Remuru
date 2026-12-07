.class public final Lcom/amap/api/col/s/c3;
.super Ljava/lang/Object;
.source "ConfigableConst.java"


# static fields
.field public static final a:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "com.amap.api.services"

    .line 3
    const-string v1, "com.amap.api.search.admic"

    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/amap/api/col/s/c3;->a:[Ljava/lang/String;

    .line 11
    return-void
.end method

.method public static a(Z)Lcom/amap/api/col/s/t0;
    .locals 4

    .prologue
    .line 1
    const-string v0, "7.9.0"

    .line 3
    :try_start_0
    new-instance v1, Lcom/amap/api/col/s/t0$a;

    .line 5
    const-string v2, "sea"

    .line 7
    const-string v3, "AMAP SDK Android Search 7.9.0"

    .line 9
    invoke-direct {v1, v2, v0, v3}, Lcom/amap/api/col/s/t0$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    sget-object v2, Lcom/amap/api/col/s/c3;->a:[Ljava/lang/String;

    .line 14
    invoke-virtual {v1, v2}, Lcom/amap/api/col/s/t0$a;->c([Ljava/lang/String;)Lcom/amap/api/col/s/t0$a;

    .line 17
    invoke-virtual {v1, p0}, Lcom/amap/api/col/s/t0$a;->b(Z)Lcom/amap/api/col/s/t0$a;

    .line 20
    invoke-virtual {v1, v0}, Lcom/amap/api/col/s/t0$a;->a(Ljava/lang/String;)Lcom/amap/api/col/s/t0$a;

    .line 23
    invoke-virtual {v1}, Lcom/amap/api/col/s/t0$a;->d()Lcom/amap/api/col/s/t0;

    .line 26
    move-result-object p0
    :try_end_0
    .catch Lcom/amap/api/col/s/bh; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return-object p0

    .line 28
    :catch_0
    move-exception p0

    .line 29
    const-string v0, "ConfigableConst"

    .line 31
    const-string v1, "getSDKInfo"

    .line 33
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static b()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/amap/api/services/core/b;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const-string v0, "http://restsdk.amap.com/v3"

    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "https://restsdk.amap.com/v3"

    .line 17
    return-object v0
.end method

.method public static c()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/amap/api/services/core/b;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const-string v0, "http://restsdk.amap.com/v4"

    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "https://restsdk.amap.com/v4"

    .line 17
    return-object v0
.end method

.method public static d()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/amap/api/services/core/b;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const-string v0, "http://yuntuapi.amap.com"

    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "https://yuntuapi.amap.com"

    .line 17
    return-object v0
.end method

.method public static e()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/amap/api/services/core/b;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const-string v0, "http://restsdk.amap.com/rest/me/cpoint"

    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "https://restsdk.amap.com/rest/me/cpoint"

    .line 17
    return-object v0
.end method

.method public static f()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/amap/api/services/core/b;->c()Lcom/amap/api/services/core/b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/amap/api/services/core/b;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    const-string v0, "http://m5.amap.com/ws/mapapi/shortaddress/transform"

    .line 14
    return-object v0

    .line 15
    :cond_0
    const-string v0, "https://m5.amap.com/ws/mapapi/shortaddress/transform"

    .line 17
    return-object v0
.end method
