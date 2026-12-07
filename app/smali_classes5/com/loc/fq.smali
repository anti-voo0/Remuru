.class public final Lcom/loc/fq;
.super Ljava/lang/Object;
.source "LocNetManager.java"


# static fields
.field private static b:Lcom/loc/fq;


# instance fields
.field a:Lcom/loc/bp;

.field private c:Landroid/content/Context;

.field private d:I

.field private e:Z

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/loc/fq;->a:Lcom/loc/bp;

    .line 7
    iput-object v0, p0, Lcom/loc/fq;->c:Landroid/content/Context;

    .line 9
    sget v0, Lcom/loc/fv;->i:I

    .line 11
    iput v0, p0, Lcom/loc/fq;->d:I

    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/loc/fq;->e:Z

    .line 16
    iput v0, p0, Lcom/loc/fq;->f:I

    .line 18
    :try_start_0
    invoke-static {}, Lcom/loc/r;->a()Lcom/loc/r;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lcom/loc/r;->a(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    :catchall_0
    iput-object p1, p0, Lcom/loc/fq;->c:Landroid/content/Context;

    .line 27
    invoke-static {}, Lcom/loc/bp;->a()Lcom/loc/bp;

    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/loc/fq;->a:Lcom/loc/bp;

    .line 33
    return-void
.end method

.method public static a(Landroid/content/Context;)Lcom/loc/fq;
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/loc/fq;->b:Lcom/loc/fq;

    if-nez v0, :cond_0

    new-instance v0, Lcom/loc/fq;

    invoke-direct {v0, p0}, Lcom/loc/fq;-><init>(Landroid/content/Context;)V

    sput-object v0, Lcom/loc/fq;->b:Lcom/loc/fq;

    :cond_0
    sget-object p0, Lcom/loc/fq;->b:Lcom/loc/fq;

    return-object p0
.end method


# virtual methods
.method public final a(Lcom/loc/fr;)Lcom/loc/bv;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/loc/fq;->e:Z

    if-eqz v0, :cond_0

    sget-object v0, Lcom/loc/bu$c;->b:Lcom/loc/bu$c;

    invoke-virtual {p1, v0}, Lcom/loc/bu;->a(Lcom/loc/bu$c;)V

    :cond_0
    invoke-static {p1}, Lcom/loc/bp;->a(Lcom/loc/bu;)Lcom/loc/bv;

    move-result-object p1

    return-object p1
.end method

.method public final a(Landroid/content/Context;[BLjava/lang/String;Ljava/lang/String;Z)Lcom/loc/fr;
    .locals 8

    .prologue
    .line 3
    const-string v0, "1"

    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    const/16 v2, 0x10

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    new-instance v3, Lcom/loc/fr;

    invoke-static {}, Lcom/loc/fv;->c()Lcom/loc/x;

    move-result-object v4

    invoke-direct {v3, p1, v4}, Lcom/loc/fr;-><init>(Landroid/content/Context;Lcom/loc/x;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    const-string v4, "Content-Type"

    const-string v5, "application/octet-stream"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "Accept-Encoding"

    const-string v5, "gzip"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "gzipped"

    invoke-virtual {v1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "Connection"

    const-string v5, "Keep-Alive"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "User-Agent"

    const-string v5, "AMAP_Location_SDK_Android 6.4.5"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "KEY"

    invoke-static {p1}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "enginever"

    sget-object v5, Lcom/loc/fv;->a:Ljava/lang/String;

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/loc/o;->a()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "key="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {p1, v4, v5}, Lcom/loc/o;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "ts"

    invoke-virtual {v1, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "scode"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Lcom/loc/fv;->a:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    const-wide v6, 0x4015333333333333L    # 5.3

    cmpl-double v4, v4, v6

    if-ltz v4, :cond_0

    const-string v4, "aps_s_src"

    const-string v5, "openapi"

    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const-string v4, "encr"

    invoke-virtual {v1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3, v1}, Lcom/loc/fr;->b(Ljava/util/Map;)V

    const-string v0, "loc"

    if-nez p5, :cond_1

    const-string v0, "locf"

    :cond_1
    const/4 v1, 0x1

    invoke-virtual {v3, v1}, Lcom/loc/fr;->c(Z)V

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v5, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s"

    const-string v6, "6.4.5"

    const/4 v7, 0x3

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    filled-new-array {v6, v0, v7}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v4, v5, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/loc/fr;->b(Ljava/lang/String;)V

    invoke-virtual {v3, p5}, Lcom/loc/fr;->b(Z)V

    invoke-virtual {v3, p3}, Lcom/loc/fr;->c(Ljava/lang/String;)V

    invoke-virtual {v3, p4}, Lcom/loc/fr;->d(Ljava/lang/String;)V

    invoke-static {p2}, Lcom/loc/gd;->a([B)[B

    move-result-object p2

    invoke-virtual {v3, p2}, Lcom/loc/fr;->c([B)V

    invoke-static {p1}, Lcom/loc/w;->a(Landroid/content/Context;)Ljava/net/Proxy;

    move-result-object p1

    invoke-virtual {v3, p1}, Lcom/loc/bu;->a(Ljava/net/Proxy;)V

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1, v2}, Ljava/util/HashMap;-><init>(I)V

    const-string p2, "output"

    const-string p3, "bin"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p2, "policy"

    const-string p3, "3103"

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget p2, p0, Lcom/loc/fq;->f:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const-string p3, "custom"

    if-eqz p2, :cond_2

    if-eq p2, v1, :cond_4

    const/4 p4, 0x2

    if-eq p2, p4, :cond_3

    :cond_2
    :try_start_2
    invoke-virtual {p1, p3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    const-string p2, "language:en"

    :goto_0
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    const-string p2, "language:cn"

    goto :goto_0

    :goto_1
    invoke-virtual {v3, p1}, Lcom/loc/fr;->a(Ljava/util/Map;)V

    iget p1, p0, Lcom/loc/fq;->d:I

    invoke-virtual {v3, p1}, Lcom/loc/bu;->a(I)V

    iget p1, p0, Lcom/loc/fq;->d:I

    invoke-virtual {v3, p1}, Lcom/loc/bu;->b(I)V

    iget-boolean p1, p0, Lcom/loc/fq;->e:Z

    if-eqz p1, :cond_5

    sget-object p1, Lcom/loc/bu$c;->b:Lcom/loc/bu$c;

    invoke-virtual {v3, p1}, Lcom/loc/bu;->a(Lcom/loc/bu$c;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_5
    return-object v3

    :catchall_0
    const/4 v3, 0x0

    :catchall_1
    return-object v3
.end method

.method public final a(Landroid/content/Context;DD)Ljava/lang/String;
    .locals 7

    .prologue
    .line 4
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    new-instance v2, Lcom/loc/fr;

    invoke-static {}, Lcom/loc/fv;->c()Lcom/loc/x;

    move-result-object v3

    invoke-direct {v2, p1, v3}, Lcom/loc/fr;-><init>(Landroid/content/Context;Lcom/loc/x;)V

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    const-string v3, "Content-Type"

    const-string v4, "application/x-www-form-urlencoded"

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "Connection"

    const-string v4, "Keep-Alive"

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "User-Agent"

    const-string v4, "AMAP_Location_SDK_Android 6.4.5"

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3, v1}, Ljava/util/HashMap;-><init>(I)V

    const-string v1, "custom"

    const-string v4, "26260A1F00020002"

    invoke-virtual {v3, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "key"

    invoke-static {p1}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget v1, p0, Lcom/loc/fq;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v4, 0x1

    const-string v5, "language"

    if-eqz v1, :cond_0

    if-eq v1, v4, :cond_2

    const/4 v6, 0x2

    if-eq v1, v6, :cond_1

    :cond_0
    :try_start_1
    invoke-virtual {v3, v5}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    const-string v1, "en"

    :goto_0
    invoke-virtual {v3, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    const-string v1, "zh-CN"

    goto :goto_0

    :goto_1
    const-string v1, "curLocationType"

    iget-object v5, p0, Lcom/loc/fq;->c:Landroid/content/Context;

    invoke-static {v5}, Lcom/loc/gd;->m(Landroid/content/Context;)Z

    move-result v5

    if-eqz v5, :cond_3

    const-string v5, "coarseLoc"

    goto :goto_2

    :cond_3
    const-string v5, "fineLoc"

    :goto_2
    invoke-virtual {v3, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lcom/loc/o;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3}, Lcom/loc/y;->b(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v5

    invoke-static {p1, v1, v5}, Lcom/loc/o;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "ts"

    invoke-virtual {v3, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "scode"

    invoke-virtual {v3, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v5, "output=json&radius=1000&extensions=all&location="

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p4, p5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p4, ","

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2, p3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "UTF-8"

    invoke-virtual {p2, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {v2, p2}, Lcom/loc/fr;->b([B)V

    const/4 p2, 0x0

    invoke-virtual {v2, p2}, Lcom/loc/fr;->c(Z)V

    invoke-virtual {v2, v4}, Lcom/loc/fr;->b(Z)V

    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string p3, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s"

    const-string p4, "6.4.5"

    const-string p5, "loc"

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {p4, p5, v1}, [Ljava/lang/Object;

    move-result-object p4

    invoke-static {p2, p3, p4}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2}, Lcom/loc/fr;->b(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/loc/fr;->a(Ljava/util/Map;)V

    invoke-virtual {v2, v0}, Lcom/loc/fr;->b(Ljava/util/Map;)V

    invoke-static {p1}, Lcom/loc/w;->a(Landroid/content/Context;)Ljava/net/Proxy;

    move-result-object p1

    invoke-virtual {v2, p1}, Lcom/loc/bu;->a(Ljava/net/Proxy;)V

    sget p1, Lcom/loc/fv;->i:I

    invoke-virtual {v2, p1}, Lcom/loc/bu;->a(I)V

    sget p1, Lcom/loc/fv;->i:I

    invoke-virtual {v2, p1}, Lcom/loc/bu;->b(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    const-string p1, "http://restsdk.amap.com/v3/geocode/regeo"

    const-string p2, "http://dualstack-arestapi.amap.com/v3/geocode/regeo"

    invoke-virtual {v2, p2}, Lcom/loc/fr;->d(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Lcom/loc/fr;->c(Ljava/lang/String;)V

    iget-boolean p1, p0, Lcom/loc/fq;->e:Z

    if-eqz p1, :cond_4

    sget-object p1, Lcom/loc/bu$c;->b:Lcom/loc/bu$c;

    invoke-virtual {v2, p1}, Lcom/loc/bu;->a(Lcom/loc/bu$c;)V

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_4
    :goto_3
    invoke-static {v2}, Lcom/loc/bp;->a(Lcom/loc/bu;)Lcom/loc/bv;

    move-result-object p1

    new-instance p2, Ljava/lang/String;

    iget-object p1, p1, Lcom/loc/bv;->a:[B

    const-string p3, "utf-8"

    invoke-direct {p2, p1, p3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object p2

    :goto_4
    :try_start_3
    const-string p2, "LocNetManager"

    const-string p3, "post"

    invoke-static {p1, p2, p3}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final a(JZI)V
    .locals 0

    .prologue
    .line 5
    :try_start_0
    iput-boolean p3, p0, Lcom/loc/fq;->e:Z

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->intValue()I

    move-result p1

    iput p1, p0, Lcom/loc/fq;->d:I

    iput p4, p0, Lcom/loc/fq;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    const-string p2, "LocNetManager"

    const-string p3, "setOption"

    invoke-static {p1, p2, p3}, Lcom/loc/fv;->a(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
