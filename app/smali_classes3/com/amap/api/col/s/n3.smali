.class public final Lcom/amap/api/col/s/n3;
.super Landroid/os/Handler;
.source "MessageHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/amap/api/col/s/n3$j;,
        Lcom/amap/api/col/s/n3$k;,
        Lcom/amap/api/col/s/n3$l;,
        Lcom/amap/api/col/s/n3$c;,
        Lcom/amap/api/col/s/n3$d;,
        Lcom/amap/api/col/s/n3$f;,
        Lcom/amap/api/col/s/n3$i;,
        Lcom/amap/api/col/s/n3$e;,
        Lcom/amap/api/col/s/n3$h;,
        Lcom/amap/api/col/s/n3$g;,
        Lcom/amap/api/col/s/n3$b;,
        Lcom/amap/api/col/s/n3$a;
    }
.end annotation


# static fields
.field private static a:Lcom/amap/api/col/s/n3;


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method

.method private constructor <init>(Landroid/os/Looper;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method

.method public static declared-synchronized a()Lcom/amap/api/col/s/n3;
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/amap/api/col/s/n3;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/amap/api/col/s/n3;->a:Lcom/amap/api/col/s/n3;

    .line 6
    if-nez v1, :cond_2

    .line 8
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_1

    .line 14
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 21
    move-result-object v2

    .line 22
    if-eq v1, v2, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Lcom/amap/api/col/s/n3;

    .line 27
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 30
    sput-object v1, Lcom/amap/api/col/s/n3;->a:Lcom/amap/api/col/s/n3;

    .line 32
    goto :goto_1

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    :goto_0
    new-instance v1, Lcom/amap/api/col/s/n3;

    .line 37
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 44
    sput-object v1, Lcom/amap/api/col/s/n3;->a:Lcom/amap/api/col/s/n3;

    .line 46
    :cond_2
    :goto_1
    sget-object v1, Lcom/amap/api/col/s/n3;->a:Lcom/amap/api/col/s/n3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    monitor-exit v0

    .line 49
    return-object v1

    .line 50
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v1
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 6

    .prologue
    .line 1
    :try_start_0
    iget v0, p1, Landroid/os/Message;->arg1:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v1, 0x68

    const/16 v2, 0x3e8

    const/4 v3, 0x0

    const-string v4, "result"

    const-string v5, "errorCode"

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    goto/16 :goto_3

    .line 2
    :pswitch_1
    :try_start_1
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/route/RouteSearch$a;

    if-eqz v0, :cond_f

    .line 3
    iget v1, p1, Landroid/os/Message;->what:I

    const/16 v2, 0x69

    if-ne v1, v2, :cond_f

    .line 4
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 5
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 6
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/DriveRoutePlanResult;

    .line 7
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$a;->a(Lcom/amap/api/services/route/DriveRoutePlanResult;I)V

    return-void

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 8
    :pswitch_2
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/route/RouteSearch$c;

    if-eqz v0, :cond_f

    .line 9
    iget v2, p1, Landroid/os/Message;->what:I

    if-ne v2, v1, :cond_f

    .line 10
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 11
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/TruckRouteRestult;

    .line 13
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$c;->a(Lcom/amap/api/services/route/TruckRouteRestult;I)V

    return-void

    .line 14
    :pswitch_3
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/route/DistanceSearch$a;

    if-eqz v0, :cond_f

    .line 15
    iget v1, p1, Landroid/os/Message;->what:I

    const/16 v2, 0x190

    if-ne v1, v2, :cond_f

    .line 16
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 17
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 18
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/DistanceResult;

    .line 19
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/DistanceSearch$a;->a(Lcom/amap/api/services/route/DistanceResult;I)V

    return-void

    .line 20
    :pswitch_4
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$j;

    if-eqz v0, :cond_f

    .line 21
    iget-object v1, v0, Lcom/amap/api/col/s/n3$j;->b:Lcom/amap/api/services/routepoisearch/a$a;

    if-eqz v1, :cond_f

    .line 22
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 23
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 24
    iget-object v0, v0, Lcom/amap/api/col/s/n3$j;->a:Lcom/amap/api/services/routepoisearch/c;

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/routepoisearch/a$a;->a(Lcom/amap/api/services/routepoisearch/c;I)V

    return-void

    .line 25
    :pswitch_5
    iget v0, p1, Landroid/os/Message;->what:I

    const/16 v1, 0x515

    if-ne v0, v1, :cond_0

    .line 26
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$l;

    if-eqz v0, :cond_f

    .line 27
    iget-object v1, v0, Lcom/amap/api/col/s/n3$l;->b:Lcom/amap/api/services/weather/c$a;

    if-eqz v1, :cond_f

    .line 28
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 29
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 30
    iget-object v0, v0, Lcom/amap/api/col/s/n3$l;->a:Lcom/amap/api/services/weather/b;

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/weather/c$a;->a(Lcom/amap/api/services/weather/b;I)V

    return-void

    :cond_0
    const/16 v1, 0x516

    if-ne v0, v1, :cond_f

    .line 31
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$k;

    if-eqz v0, :cond_f

    .line 32
    iget-object v1, v0, Lcom/amap/api/col/s/n3$k;->b:Lcom/amap/api/services/weather/c$a;

    if-eqz v1, :cond_f

    .line 33
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 34
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 35
    iget-object v0, v0, Lcom/amap/api/col/s/n3$k;->a:Lcom/amap/api/services/weather/a;

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/weather/c$a;->b(Lcom/amap/api/services/weather/a;I)V

    return-void

    .line 36
    :pswitch_6
    iget v0, p1, Landroid/os/Message;->what:I

    const/16 v1, 0x2bc

    if-ne v0, v1, :cond_1

    .line 37
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$d;

    if-eqz v0, :cond_f

    .line 38
    iget-object v1, v0, Lcom/amap/api/col/s/n3$d;->b:Lcom/amap/api/services/cloud/b$a;

    .line 39
    iget-object v0, v0, Lcom/amap/api/col/s/n3$d;->a:Lcom/amap/api/services/cloud/a;

    .line 40
    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/cloud/b$a;->b(Lcom/amap/api/services/cloud/a;I)V

    return-void

    :cond_1
    const/16 v1, 0x2bd

    if-ne v0, v1, :cond_f

    .line 41
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$c;

    if-eqz v0, :cond_f

    .line 42
    iget-object v1, v0, Lcom/amap/api/col/s/n3$c;->b:Lcom/amap/api/services/cloud/b$a;

    .line 43
    iget-object v0, v0, Lcom/amap/api/col/s/n3$c;->a:Lcom/amap/api/services/cloud/CloudItemDetail;

    .line 44
    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/cloud/b$a;->a(Lcom/amap/api/services/cloud/CloudItemDetail;I)V

    return-void

    .line 45
    :pswitch_7
    iget v0, p1, Landroid/os/Message;->arg2:I

    .line 46
    iget-object v1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lu4/a$a;

    .line 47
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v2

    .line 48
    const-string v3, "shareurlkey"

    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_f

    .line 49
    iget p1, p1, Landroid/os/Message;->what:I

    packed-switch p1, :pswitch_data_1

    goto/16 :goto_3

    .line 50
    :pswitch_8
    invoke-interface {v1, v2, v0}, Lu4/a$a;->d(Ljava/lang/String;I)V

    return-void

    .line 51
    :pswitch_9
    invoke-interface {v1, v2, v0}, Lu4/a$a;->a(Ljava/lang/String;I)V

    return-void

    .line 52
    :pswitch_a
    invoke-interface {v1, v2, v0}, Lu4/a$a;->f(Ljava/lang/String;I)V

    return-void

    .line 53
    :pswitch_b
    invoke-interface {v1, v2, v0}, Lu4/a$a;->b(Ljava/lang/String;I)V

    return-void

    .line 54
    :pswitch_c
    invoke-interface {v1, v2, v0}, Lu4/a$a;->c(Ljava/lang/String;I)V

    return-void

    .line 55
    :pswitch_d
    invoke-interface {v1, v2, v0}, Lu4/a$a;->e(Ljava/lang/String;I)V

    return-void

    .line 56
    :pswitch_e
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_f

    .line 57
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_3

    .line 58
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/amap/api/services/nearby/b$b;

    .line 59
    iget v2, p1, Landroid/os/Message;->what:I

    invoke-interface {v1, v2}, Lcom/amap/api/services/nearby/b$b;->a(I)V

    goto :goto_0

    .line 60
    :pswitch_f
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$f;

    if-eqz v0, :cond_f

    .line 61
    iget-object v1, v0, Lcom/amap/api/col/s/n3$f;->a:Ljava/util/List;

    if-eqz v1, :cond_f

    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    if-nez v4, :cond_3

    goto/16 :goto_3

    .line 63
    :cond_3
    iget v4, p1, Landroid/os/Message;->what:I

    if-ne v4, v2, :cond_4

    .line 64
    iget-object v3, v0, Lcom/amap/api/col/s/n3$f;->b:Lcom/amap/api/services/nearby/d;

    .line 65
    :cond_4
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/amap/api/services/nearby/b$b;

    .line 66
    iget v2, p1, Landroid/os/Message;->what:I

    invoke-interface {v1, v3, v2}, Lcom/amap/api/services/nearby/b$b;->b(Lcom/amap/api/services/nearby/d;I)V

    goto :goto_1

    .line 67
    :pswitch_10
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_f

    .line 68
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_3

    .line 69
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/amap/api/services/nearby/b$b;

    .line 70
    iget v2, p1, Landroid/os/Message;->what:I

    invoke-interface {v1, v2}, Lcom/amap/api/services/nearby/b$b;->c(I)V

    goto :goto_2

    .line 71
    :pswitch_11
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$b;

    if-eqz v0, :cond_f

    .line 72
    iget-object v1, v0, Lcom/amap/api/col/s/n3$b;->b:Lcom/amap/api/services/busline/f$a;

    if-eqz v1, :cond_f

    .line 73
    iget p1, p1, Landroid/os/Message;->what:I

    if-ne p1, v2, :cond_6

    .line 74
    iget-object v3, v0, Lcom/amap/api/col/s/n3$b;->a:Lcom/amap/api/services/busline/e;

    .line 75
    :cond_6
    invoke-interface {v1, v3, p1}, Lcom/amap/api/services/busline/f$a;->a(Lcom/amap/api/services/busline/e;I)V

    return-void

    .line 76
    :pswitch_12
    iget v0, p1, Landroid/os/Message;->what:I

    const/16 v1, 0x258

    if-ne v0, v1, :cond_7

    .line 77
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$h;

    if-eqz v0, :cond_f

    .line 78
    iget-object v1, v0, Lcom/amap/api/col/s/n3$h;->b:Lcom/amap/api/services/poisearch/b$a;

    if-eqz v1, :cond_f

    .line 79
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 80
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result p1

    .line 81
    iget-object v0, v0, Lcom/amap/api/col/s/n3$h;->a:Lcom/amap/api/services/poisearch/a;

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/poisearch/b$a;->a(Lcom/amap/api/services/poisearch/a;I)V

    return-void

    :cond_7
    const/16 v1, 0x25a

    if-ne v0, v1, :cond_f

    .line 82
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$g;

    if-eqz v0, :cond_f

    .line 83
    iget-object v0, v0, Lcom/amap/api/col/s/n3$g;->b:Lcom/amap/api/services/poisearch/b$a;

    .line 84
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_f

    .line 85
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 86
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    .line 87
    :pswitch_13
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/help/a$a;

    if-eqz v0, :cond_f

    .line 88
    iget v1, p1, Landroid/os/Message;->what:I

    if-ne v1, v2, :cond_8

    .line 89
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v3

    .line 90
    :cond_8
    iget p1, p1, Landroid/os/Message;->what:I

    invoke-interface {v0, v3, p1}, Lcom/amap/api/services/help/a$a;->a(Ljava/util/List;I)V

    return-void

    .line 91
    :pswitch_14
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/district/a$a;

    if-eqz v0, :cond_f

    .line 92
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/district/DistrictResult;

    .line 93
    invoke-interface {v0, p1}, Lcom/amap/api/services/district/a$a;->a(Lcom/amap/api/services/district/DistrictResult;)V

    return-void

    .line 94
    :pswitch_15
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$a;

    if-eqz v0, :cond_f

    .line 95
    iget-object v1, v0, Lcom/amap/api/col/s/n3$a;->b:Lcom/amap/api/services/busline/c$a;

    if-eqz v1, :cond_f

    .line 96
    iget p1, p1, Landroid/os/Message;->what:I

    if-ne p1, v2, :cond_9

    .line 97
    iget-object v3, v0, Lcom/amap/api/col/s/n3$a;->a:Lcom/amap/api/services/busline/b;

    .line 98
    :cond_9
    invoke-interface {v1, v3, p1}, Lcom/amap/api/services/busline/c$a;->a(Lcom/amap/api/services/busline/b;I)V

    return-void

    .line 99
    :pswitch_16
    iget v0, p1, Landroid/os/Message;->what:I

    const/16 v1, 0xc9

    if-ne v0, v1, :cond_a

    .line 100
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$i;

    if-eqz v0, :cond_f

    .line 101
    iget-object v1, v0, Lcom/amap/api/col/s/n3$i;->b:Lcom/amap/api/services/geocoder/c$a;

    if-eqz v1, :cond_f

    .line 102
    iget-object v0, v0, Lcom/amap/api/col/s/n3$i;->a:Lcom/amap/api/services/geocoder/e;

    .line 103
    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/geocoder/c$a;->a(Lcom/amap/api/services/geocoder/e;I)V

    return-void

    :cond_a
    const/16 v1, 0xc8

    if-ne v0, v1, :cond_f

    .line 104
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/col/s/n3$e;

    if-eqz v0, :cond_f

    .line 105
    iget-object v1, v0, Lcom/amap/api/col/s/n3$e;->b:Lcom/amap/api/services/geocoder/c$a;

    if-eqz v1, :cond_f

    .line 106
    iget-object v0, v0, Lcom/amap/api/col/s/n3$e;->a:Lcom/amap/api/services/geocoder/b;

    .line 107
    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-interface {v1, v0, p1}, Lcom/amap/api/services/geocoder/c$a;->b(Lcom/amap/api/services/geocoder/b;I)V

    return-void

    .line 108
    :pswitch_17
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Lcom/amap/api/services/route/RouteSearch$b;

    if-eqz v0, :cond_f

    .line 109
    iget v2, p1, Landroid/os/Message;->what:I

    const/16 v3, 0x64

    if-ne v2, v3, :cond_b

    .line 110
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 111
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 112
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/BusRouteResult;

    .line 113
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$b;->b(Lcom/amap/api/services/route/BusRouteResult;I)V

    return-void

    :cond_b
    const/16 v3, 0x65

    if-ne v2, v3, :cond_c

    .line 114
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 115
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 116
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/DriveRouteResult;

    .line 117
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$b;->d(Lcom/amap/api/services/route/DriveRouteResult;I)V

    return-void

    :cond_c
    const/16 v3, 0x66

    if-ne v2, v3, :cond_d

    .line 118
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 119
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 120
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    .line 121
    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/WalkRouteResult;

    .line 122
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$b;->c(Lcom/amap/api/services/route/WalkRouteResult;I)V

    return-void

    :cond_d
    const/16 v3, 0x67

    if-ne v2, v3, :cond_e

    .line 123
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 124
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 125
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/RideRouteResult;

    .line 126
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$b;->a(Lcom/amap/api/services/route/RideRouteResult;I)V

    return-void

    :cond_e
    if-ne v2, v1, :cond_f

    .line 127
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 128
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 129
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/amap/api/services/route/RideRouteResult;

    .line 130
    invoke-interface {v0, p1, v1}, Lcom/amap/api/services/route/RouteSearch$b;->a(Lcom/amap/api/services/route/RideRouteResult;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_f
    :goto_3
    return-void

    .line 131
    :goto_4
    const-string v0, "MessageHandler"

    const-string v1, "handleMessage"

    invoke-static {p1, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 49
    :pswitch_data_1
    .packed-switch 0x44c
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method
