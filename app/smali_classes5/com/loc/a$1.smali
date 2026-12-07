.class final Lcom/loc/a$1;
.super Ljava/lang/Object;
.source "GeoFenceManager.java"

# interfaces
.implements Lcom/amap/api/location/AMapLocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/a;


# direct methods
.method constructor <init>(Lcom/loc/a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final onLocationChanged(Lcom/amap/api/location/AMapLocation;)V
    .locals 12

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 3
    iget-boolean v0, v0, Lcom/loc/a;->y:Z

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 11
    iget-boolean v0, v0, Lcom/loc/a;->o:Z

    .line 13
    if-nez v0, :cond_1

    .line 15
    goto/16 :goto_2

    .line 17
    :cond_1
    iget-object v0, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 19
    iput-object p1, v0, Lcom/loc/a;->s:Lcom/amap/api/location/AMapLocation;

    .line 21
    const/4 v0, 0x1

    .line 22
    const-wide/16 v1, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/16 v4, 0x8

    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz p1, :cond_3

    .line 30
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocation;->getErrorCode()I

    .line 33
    move-result v6

    .line 34
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocation;->getErrorCode()I

    .line 37
    move-result v7

    .line 38
    if-nez v7, :cond_2

    .line 40
    iget-object p1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 42
    invoke-static {}, Lcom/loc/gd;->b()J

    .line 45
    move-result-wide v7

    .line 46
    iput-wide v7, p1, Lcom/loc/a;->t:J

    .line 48
    iget-object p1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 50
    const/4 v7, 0x5

    .line 51
    invoke-virtual {p1, v7, v3, v1, v2}, Lcom/loc/a;->a(ILandroid/os/Bundle;J)V

    .line 54
    move p1, v0

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const-string v7, "\u5b9a\u4f4d\u5931\u8d25"

    .line 58
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocation;->getErrorCode()I

    .line 61
    move-result v8

    .line 62
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocation;->getErrorInfo()Ljava/lang/String;

    .line 65
    move-result-object v9

    .line 66
    new-instance v10, Ljava/lang/StringBuilder;

    .line 68
    const-string v11, "locationDetail:"

    .line 70
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    invoke-virtual {p1}, Lcom/amap/api/location/AMapLocation;->getLocationDetail()Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {v10, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    move-result-object p1

    .line 84
    filled-new-array {p1}, [Ljava/lang/String;

    .line 87
    move-result-object p1

    .line 88
    invoke-static {v7, v8, v9, p1}, Lcom/loc/a;->a(Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;)V

    .line 91
    :goto_0
    move p1, v5

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move v6, v4

    .line 94
    goto :goto_0

    .line 95
    :goto_1
    if-eqz p1, :cond_4

    .line 97
    iget-object p1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 99
    iput v5, p1, Lcom/loc/a;->v:I

    .line 101
    const/4 v0, 0x6

    .line 102
    invoke-virtual {p1, v0, v3, v1, v2}, Lcom/loc/a;->a(ILandroid/os/Bundle;J)V

    .line 105
    return-void

    .line 106
    :cond_4
    new-instance p1, Landroid/os/Bundle;

    .line 108
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 111
    iget-object v1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 113
    iget-boolean v1, v1, Lcom/loc/a;->m:Z

    .line 115
    if-nez v1, :cond_5

    .line 117
    iget-object v1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 119
    const/4 v2, 0x7

    .line 120
    invoke-virtual {v1, v2}, Lcom/loc/a;->b(I)V

    .line 123
    const-string v1, "interval"

    .line 125
    const-wide/16 v2, 0x7d0

    .line 127
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 130
    iget-object v1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 132
    invoke-virtual {v1, v4, p1, v2, v3}, Lcom/loc/a;->a(ILandroid/os/Bundle;J)V

    .line 135
    :cond_5
    iget-object v1, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 137
    iget v2, v1, Lcom/loc/a;->v:I

    .line 139
    add-int/2addr v2, v0

    .line 140
    iput v2, v1, Lcom/loc/a;->v:I

    .line 142
    const/4 v0, 0x3

    .line 143
    if-lt v2, v0, :cond_6

    .line 145
    const-string v0, "location_errorcode"

    .line 147
    invoke-virtual {p1, v0, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 150
    iget-object v0, p0, Lcom/loc/a$1;->a:Lcom/loc/a;

    .line 152
    const/16 v1, 0x3ea

    .line 154
    invoke-virtual {v0, v1, p1}, Lcom/loc/a;->a(ILandroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    :catchall_0
    :cond_6
    :goto_2
    return-void
.end method
