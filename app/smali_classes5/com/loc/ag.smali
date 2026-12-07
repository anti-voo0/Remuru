.class public Lcom/loc/ag;
.super Lcom/loc/s;
.source "BaseAAIDRequest.java"


# instance fields
.field public k:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/loc/s;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 6
    const/16 p1, 0x1388

    .line 8
    invoke-virtual {p0, p1}, Lcom/loc/bu;->a(I)V

    .line 11
    invoke-virtual {p0, p1}, Lcom/loc/bu;->b(I)V

    .line 14
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Content-Type"

    .line 3
    const-string v1, "application/json"

    .line 5
    const-string v2, "Accept-Encoding"

    .line 7
    const-string v3, "gzip"

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "User-Agent"

    .line 15
    const-string v2, "AMAP SDK Android core 4.3.13"

    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    const-string v1, "4.3.13"

    .line 22
    const-string v2, "core"

    .line 24
    filled-new-array {v1, v2}, [Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    const-string v2, "platform=Android&sdkversion=%s&product=%s"

    .line 30
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    const-string v2, "platinfo"

    .line 36
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    const-string v1, "logversion"

    .line 41
    const-string v2, "2.1"

    .line 43
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/loc/r;->a()Lcom/loc/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/loc/r;->b()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const-string v0, "https://restapi.amap.com/rest/aaid/get"

    .line 13
    return-object v0

    .line 14
    :cond_0
    const-string v0, "http://restapi.amap.com/rest/aaid/get"

    .line 16
    return-object v0
.end method

.method public final c_()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "core"

    .line 3
    return-object v0
.end method

.method public final e()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 8
    invoke-static {v1}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, "key"

    .line 14
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    invoke-static {}, Lcom/loc/o;->a()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 23
    invoke-static {v0}, Lcom/loc/y;->b(Ljava/util/Map;)Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-static {v2, v1, v3}, Lcom/loc/o;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object v2

    .line 31
    const-string v3, "ts"

    .line 33
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    const-string v1, "scode"

    .line 38
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    return-object v0
.end method
