.class public Lp9/l;
.super Lcom/sand/common/Jsonable;
.source "GoPushMsgDatasWrapper.java"


# static fields
.field private static sGoPushMsgDatasWrapper:Lp9/l;


# instance fields
.field private mGson:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/sand/common/Jsonable;-><init>()V

    .line 4
    return-void
.end method

.method public static getInstance()Lp9/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lp9/l;->sGoPushMsgDatasWrapper:Lp9/l;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lp9/l;

    .line 7
    invoke-direct {v0}, Lp9/l;-><init>()V

    .line 10
    sput-object v0, Lp9/l;->sGoPushMsgDatasWrapper:Lp9/l;

    .line 12
    :cond_0
    sget-object v0, Lp9/l;->sGoPushMsgDatasWrapper:Lp9/l;

    .line 14
    return-object v0
.end method


# virtual methods
.method public createGoPushMsgFromBody(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "deviceid",
            "ptype",
            "body",
            "etype",
            "pkey",
            "bussID",
            "versionCode"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    :try_start_0
    const-string v1, "{\"from\":\"phone\",\"ver\":\"[VER]\",\"deviceid\":\"[DID]\",\"ptype\":\"[TYPE]\",\"bid\":\"[BID]\",\"etype\":\"[ETYPE]\",\"pkey\":\"[PKEY]\",\"body\":\"[BODY]\"}"

    .line 5
    const-string v2, "0"

    .line 7
    invoke-static {p4, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    const-string v1, "{\"from\":\"phone\",\"ver\":\"[VER]\",\"deviceid\":\"[DID]\",\"ptype\":\"[TYPE]\",\"bid\":\"[BID]\",\"etype\":\"[ETYPE]\",\"pkey\":\"[PKEY]\",\"body\":[BODY]}"

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    const-string v2, "[DID]"

    .line 20
    invoke-virtual {v1, v2, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    const-string v1, "[VER]"

    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    invoke-virtual {v2, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object p7

    .line 41
    invoke-virtual {p1, v1, p7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    const-string p7, "[TYPE]"

    .line 47
    invoke-virtual {p1, p7, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    const-string p2, "[BID]"

    .line 53
    invoke-virtual {p1, p2, p6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    const-string p2, "[ETYPE]"

    .line 59
    invoke-virtual {p1, p2, p4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    const-string p2, "[PKEY]"

    .line 65
    invoke-virtual {p1, p2, p5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 68
    move-result-object p1

    .line 69
    const-string p2, "[BODY]"

    .line 71
    invoke-virtual {p1, p2, p3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 74
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    return-object p1

    .line 76
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 79
    return-object v0
.end method

.method public getAirMirrorUnsupportBody(ZII)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "isNewAirMirror",
            "screencap",
            "suinput"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, ""

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    move-result-wide v2

    .line 12
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    const-string v2, "{\"pid\":[PID],\"uri\":\"/cfunc/airmirror_unsupport/\",\"new\":\"[NEW]\",\"screencap\":\"[SCREENCAP]\",\"suinput\":\"[SUINPUT]\",\"rominfo\":\"[ROMINFO]\"}"

    .line 21
    const-string v3, "[PID]"

    .line 23
    invoke-virtual {v2, v3, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    new-instance v2, Ljava/lang/StringBuilder;

    .line 29
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    const-string v2, "[NEW]"

    .line 41
    invoke-virtual {v0, v2, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object p2

    .line 57
    const-string v0, "[SCREENCAP]"

    .line 59
    invoke-virtual {p1, v0, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    new-instance p2, Ljava/lang/StringBuilder;

    .line 65
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object p2

    .line 75
    const-string p3, "[SUINPUT]"

    .line 77
    invoke-virtual {p1, p3, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 80
    move-result-object p1

    .line 81
    const-string p2, "[ROMINFO]"

    .line 83
    sget-object p3, Landroid/os/Build;->DISPLAY:Ljava/lang/String;

    .line 85
    invoke-virtual {p1, p2, p3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    return-object p1
.end method

.method public getBindStateChangedPacket(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "deviceId"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 3
    const-string v0, ""

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    const-string v0, "{\"pid\":[PID],\"uri\":\"/bind_state/changed/\"}"

    .line 21
    const-string v1, "[PID]"

    .line 23
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public getKidNoticeDataRefresh(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IIJJ)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "channelId",
            "parentDeviceId",
            "afterIdOrder",
            "beforeIdOrder",
            "afterTime",
            "beforeTime"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;

    .line 3
    invoke-direct {v0}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;-><init>()V

    .line 6
    iput-object p2, v0, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->channel_id:Ljava/lang/String;

    .line 8
    iput-object p3, v0, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->p_device_id:Ljava/lang/String;

    .line 10
    invoke-static {p1}, Lcom/sand/airdroidkid/common/d;->b(Landroid/content/Context;)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {v0, p1}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->setP_device_type(I)V

    .line 17
    invoke-virtual {v0, p4}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->setAfter_id_order(I)V

    .line 20
    invoke-virtual {v0, p5}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->setBefore_id_order(I)V

    .line 23
    invoke-virtual {v0, p6, p7}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->setAfter_time(J)V

    .line 26
    invoke-virtual {v0, p8, p9}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->setBefore_time(J)V

    .line 29
    invoke-virtual {v0}, Lcom/sand/airdroidkid/common/servers/event/beans/KidNoticeDataRefreshMsg;->toString()Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public getServerInfo(Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "accountid"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "[DEVICEID]"

    .line 3
    const-string v1, "ip_port_changed"

    .line 5
    const-string v2, "{\"msg\":\"{\\\"from\\\":\\\"phone\\\",\\\"deviceid\\\":[DEVICEID],\\\"ptype\\\":\\\"comm_function\\\",\\\"body\\\":{\\\"pid\\\":[PID],\\\"uri\\\":\\\"/cfunc/server_info_request/\\\",\\\"channel_id\\\": [CHANNEL_ID]} }\",\"mid\":[MID],\"gid\":0}"

    .line 7
    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    move-result-wide v2

    .line 20
    const-wide/16 v4, 0x3e8

    .line 22
    div-long/2addr v2, v4

    .line 23
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, ""

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v1

    .line 35
    const-string v3, "[PID]"

    .line 37
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    const-string v1, "[CHANNEL_ID]"

    .line 43
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    move-result-wide v3

    .line 56
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    const-string v1, "[MID]"

    .line 68
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public getServerInfoRequsetPacket(Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "deviceId"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, ""

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    const-string v1, "{\"pid\":[PID],\"channel_id\":\"[CHANNEL_ID]\",\"uri\":\"/cfunc/server_info_request/\"}"

    .line 21
    const-string v2, "[PID]"

    .line 23
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    const-string v1, "[CHANNEL_ID]"

    .line 29
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public getUpdateDeviceNameInfo(Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "accountid"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "[DEVICEID]"

    .line 3
    const-string v1, "ip_port_changed"

    .line 5
    const-string v2, "{\"msg\":\"{\\\"from\\\":\\\"phone\\\",\\\"deviceid\\\":[DEVICEID],\\\"ptype\\\":\\\"comm_function\\\",\\\"body\\\":{\\\"pid\\\":[PID],\\\"uri\\\":\\\"/cfunc/update_device_name/\\\",\\\"channel_id\\\": [CHANNEL_ID]} }\",\"mid\":[MID],\"gid\":0}"

    .line 7
    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    move-result-wide v2

    .line 20
    const-wide/16 v4, 0x3e8

    .line 22
    div-long/2addr v2, v4

    .line 23
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    const-string v2, ""

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v1

    .line 35
    const-string v3, "[PID]"

    .line 37
    invoke-virtual {v0, v3, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    const-string v1, "[CHANNEL_ID]"

    .line 43
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    move-result-wide v3

    .line 56
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    const-string v1, "[MID]"

    .line 68
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method
