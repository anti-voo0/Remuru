.class Lcom/github/gzuliyujiang/oaid/impl/o;
.super Ljava/lang/Object;
.source "SamsungImpl.java"

# interfaces
.implements Lcom/github/gzuliyujiang/oaid/f;


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "context"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/github/gzuliyujiang/oaid/impl/o;->a:Landroid/content/Context;

    .line 6
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/github/gzuliyujiang/oaid/impl/o;->a:Landroid/content/Context;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 10
    move-result-object v0

    .line 11
    const-string v2, "com.samsung.android.deviceidservice"

    .line 13
    invoke-virtual {v0, v2, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 16
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_1
    return v1

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/github/gzuliyujiang/oaid/g;->b(Ljava/lang/Object;)V

    .line 26
    return v1
.end method

.method public b(Lcom/github/gzuliyujiang/oaid/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "getter"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/github/gzuliyujiang/oaid/impl/o;->a:Landroid/content/Context;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    if-nez p1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 10
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 13
    const-string v1, "com.samsung.android.deviceidservice"

    .line 15
    const-string v2, "com.samsung.android.deviceidservice.DeviceIdService"

    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    iget-object v1, p0, Lcom/github/gzuliyujiang/oaid/impl/o;->a:Landroid/content/Context;

    .line 22
    new-instance v2, Lcom/github/gzuliyujiang/oaid/impl/o$a;

    .line 24
    invoke-direct {v2, p0}, Lcom/github/gzuliyujiang/oaid/impl/o$a;-><init>(Lcom/github/gzuliyujiang/oaid/impl/o;)V

    .line 27
    invoke-static {v1, v0, p1, v2}, Lcom/github/gzuliyujiang/oaid/impl/m;->a(Landroid/content/Context;Landroid/content/Intent;Lcom/github/gzuliyujiang/oaid/e;Lcom/github/gzuliyujiang/oaid/impl/m$a;)V

    .line 30
    :cond_1
    :goto_0
    return-void
.end method
