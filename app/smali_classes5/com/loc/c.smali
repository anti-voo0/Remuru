.class public final Lcom/loc/c;
.super Ljava/lang/Object;
.source "GeoFenceSearchResultParser.java"


# static fields
.field private static a:J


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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(Lcom/amap/api/location/DPoint;Lcom/amap/api/location/DPoint;Lcom/amap/api/location/DPoint;)D
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v0

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v2

    sub-double/2addr v0, v2

    invoke-virtual {p0}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v2

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v4

    sub-double/2addr v2, v4

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v4

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v6

    sub-double/2addr v4, v6

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v6

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v8

    sub-double/2addr v6, v8

    mul-double/2addr v0, v4

    mul-double/2addr v2, v6

    add-double/2addr v2, v0

    mul-double v0, v4, v4

    mul-double v8, v6, v6

    add-double/2addr v8, v0

    div-double/2addr v2, v8

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v0

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v8

    cmpl-double v0, v0, v8

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v0

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v8

    cmpl-double v0, v0, v8

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-wide/16 v8, 0x0

    cmpg-double v1, v2, v8

    if-ltz v1, :cond_3

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    cmpl-double v0, v2, v0

    if-lez v0, :cond_2

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v0

    invoke-virtual {p2}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide p1

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v0

    mul-double/2addr v4, v2

    add-double/2addr v0, v4

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide p1

    mul-double/2addr v2, v6

    add-double/2addr p1, v2

    goto :goto_2

    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v0

    invoke-virtual {p1}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide p1

    :goto_2
    new-instance v2, Lcom/amap/api/location/DPoint;

    invoke-virtual {p0}, Lcom/amap/api/location/DPoint;->getLatitude()D

    move-result-wide v3

    invoke-virtual {p0}, Lcom/amap/api/location/DPoint;->getLongitude()D

    move-result-wide v5

    invoke-direct {v2, v3, v4, v5, v6}, Lcom/amap/api/location/DPoint;-><init>(DD)V

    new-instance p0, Lcom/amap/api/location/DPoint;

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/amap/api/location/DPoint;-><init>(DD)V

    invoke-static {v2, p0}, Lcom/loc/gd;->a(Lcom/amap/api/location/DPoint;Lcom/amap/api/location/DPoint;)F

    move-result p0

    float-to-double p0, p0

    return-wide p0
.end method

.method public static a(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)I
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/amap/api/fence/GeoFence;",
            ">;",
            "Landroid/os/Bundle;",
            ")I"
        }
    .end annotation

    .prologue
    .line 2
    move-object/from16 v0, p1

    move-object/from16 v1, p2

    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    move-object/from16 v3, p0

    invoke-direct {v2, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "status"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v3

    const-string v5, "infocode"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v5

    const/4 v6, 0x1

    if-ne v3, v6, :cond_3

    const-string v3, "pois"

    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    if-eqz v2, :cond_3

    move v3, v4

    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v7

    if-ge v3, v7, :cond_3

    new-instance v7, Lcom/amap/api/fence/GeoFence;

    invoke-direct {v7}, Lcom/amap/api/fence/GeoFence;-><init>()V

    new-instance v8, Lcom/amap/api/fence/PoiItem;

    invoke-direct {v8}, Lcom/amap/api/fence/PoiItem;-><init>()V

    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v9

    const-string v10, "id"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/amap/api/fence/PoiItem;->setPoiId(Ljava/lang/String;)V

    const-string v10, "name"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/amap/api/fence/PoiItem;->setPoiName(Ljava/lang/String;)V

    const-string v10, "type"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/amap/api/fence/PoiItem;->setPoiType(Ljava/lang/String;)V

    const-string v10, "typecode"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/amap/api/fence/PoiItem;->setTypeCode(Ljava/lang/String;)V

    const-string v10, "address"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lcom/amap/api/fence/PoiItem;->setAddress(Ljava/lang/String;)V

    const-string v10, "location"

    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_0

    const-string v11, ","

    invoke-virtual {v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    aget-object v11, v10, v4

    invoke-static {v11}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v11

    invoke-virtual {v8, v11, v12}, Lcom/amap/api/fence/PoiItem;->setLongitude(D)V

    aget-object v10, v10, v6

    invoke-static {v10}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v10

    invoke-virtual {v8, v10, v11}, Lcom/amap/api/fence/PoiItem;->setLatitude(D)V

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    new-instance v12, Lcom/amap/api/location/DPoint;

    invoke-virtual {v8}, Lcom/amap/api/fence/PoiItem;->getLatitude()D

    move-result-wide v13

    move v15, v5

    invoke-virtual {v8}, Lcom/amap/api/fence/PoiItem;->getLongitude()D

    move-result-wide v4

    invoke-direct {v12, v13, v14, v4, v5}, Lcom/amap/api/location/DPoint;-><init>(DD)V

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v7, v10}, Lcom/amap/api/fence/GeoFence;->setPointList(Ljava/util/List;)V

    invoke-virtual {v7, v12}, Lcom/amap/api/fence/GeoFence;->setCenter(Lcom/amap/api/location/DPoint;)V

    goto :goto_1

    :cond_0
    move v15, v5

    :goto_1
    const-string v4, "tel"

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lcom/amap/api/fence/PoiItem;->setTel(Ljava/lang/String;)V

    const-string v4, "pname"

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lcom/amap/api/fence/PoiItem;->setProvince(Ljava/lang/String;)V

    const-string v4, "cityname"

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lcom/amap/api/fence/PoiItem;->setCity(Ljava/lang/String;)V

    const-string v4, "adname"

    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lcom/amap/api/fence/PoiItem;->setAdname(Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Lcom/amap/api/fence/GeoFence;->setPoiItem(Lcom/amap/api/fence/PoiItem;)V

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/loc/c;->a()J

    move-result-wide v8

    invoke-virtual {v4, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setFenceId(Ljava/lang/String;)V

    if-eqz v1, :cond_1

    const-string v4, "customId"

    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setCustomId(Ljava/lang/String;)V

    const-string v4, "pendingIntentAction"

    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setPendingIntentAction(Ljava/lang/String;)V

    const/4 v4, 0x2

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setType(I)V

    const-string v4, "fenceRadius"

    invoke-virtual {v1, v4}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v4

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setRadius(F)V

    const-string v4, "expiration"

    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Lcom/amap/api/fence/GeoFence;->setExpiration(J)V

    const-string v4, "activatesAction"

    invoke-virtual {v1, v4, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {v7, v4}, Lcom/amap/api/fence/GeoFence;->setActivatesAction(I)V

    :cond_1
    if-eqz v0, :cond_2

    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    add-int/lit8 v3, v3, 0x1

    move v5, v15

    const/4 v4, 0x0

    goto/16 :goto_0

    :cond_3
    move v15, v5

    return v15

    :catchall_0
    const/4 v0, 0x5

    return v0
.end method

.method public static declared-synchronized a()J
    .locals 6

    .prologue
    .line 3
    const-class v0, Lcom/loc/c;

    monitor-enter v0

    :try_start_0
    invoke-static {}, Lcom/loc/gd;->b()J

    move-result-wide v1

    sget-wide v3, Lcom/loc/c;->a:J

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    sput-wide v1, Lcom/loc/c;->a:J

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    const-wide/16 v1, 0x1

    add-long/2addr v3, v1

    sput-wide v3, Lcom/loc/c;->a:J

    :goto_0
    sget-wide v1, Lcom/loc/c;->a:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-wide v1

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method private a(Ljava/util/List;F)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/amap/api/location/DPoint;",
            ">;F)",
            "Ljava/util/List<",
            "Lcom/amap/api/location/DPoint;",
            ">;"
        }
    .end annotation

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x2

    if-gt v0, v1, :cond_1

    return-object p1

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/amap/api/location/DPoint;

    const/4 v3, 0x1

    .line 4
    invoke-static {p1, v3}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v4

    .line 5
    check-cast v4, Lcom/amap/api/location/DPoint;

    const-wide/16 v5, 0x0

    move v8, v1

    move v7, v3

    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v9

    sub-int/2addr v9, v3

    if-ge v7, v9, :cond_3

    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/amap/api/location/DPoint;

    invoke-static {v9, v2, v4}, Lcom/loc/c;->a(Lcom/amap/api/location/DPoint;Lcom/amap/api/location/DPoint;Lcom/amap/api/location/DPoint;)D

    move-result-wide v9

    cmpl-double v11, v9, v5

    if-lez v11, :cond_2

    move v8, v7

    move-wide v5, v9

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_3
    float-to-double v9, p2

    cmpg-double v5, v5, v9

    if-gez v5, :cond_4

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v0

    :cond_4
    add-int/lit8 v2, v8, 0x1

    invoke-interface {p1, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1, p2}, Lcom/loc/c;->a(Ljava/util/List;F)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {p1, v8, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/loc/c;->a(Ljava/util/List;F)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p2

    sub-int/2addr p2, v3

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

.method public static b(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/amap/api/fence/GeoFence;",
            ">;",
            "Landroid/os/Bundle;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/loc/c;->a(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;Ljava/util/List;Landroid/os/Bundle;)I
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/amap/api/fence/GeoFence;",
            ">;",
            "Landroid/os/Bundle;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 5
    move-object/from16 v2, p1

    .line 7
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    const-string v2, "status"

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 16
    move-result v2

    .line 17
    const-string v4, "infocode"

    .line 19
    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 22
    move-result v4

    .line 23
    const-string v5, "customId"

    .line 25
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v5

    .line 29
    const-string v6, "pendingIntentAction"

    .line 31
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object v6

    .line 35
    const-string v7, "fenceRadius"

    .line 37
    invoke-virtual {v0, v7}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 40
    move-result v7

    .line 41
    const-string v8, "expiration"

    .line 43
    invoke-virtual {v0, v8}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 46
    move-result-wide v8

    .line 47
    const-string v10, "activatesAction"

    .line 49
    const/4 v11, 0x1

    .line 50
    invoke-virtual {v0, v10, v11}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 53
    move-result v0

    .line 54
    if-ne v2, v11, :cond_6

    .line 56
    const-string v2, "districts"

    .line 58
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_6

    .line 64
    move v2, v3

    .line 65
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 68
    move-result v10

    .line 69
    if-ge v2, v10, :cond_6

    .line 71
    new-instance v10, Ljava/util/ArrayList;

    .line 73
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 76
    new-instance v12, Ljava/util/ArrayList;

    .line 78
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 81
    new-instance v13, Lcom/amap/api/fence/GeoFence;

    .line 83
    invoke-direct {v13}, Lcom/amap/api/fence/GeoFence;-><init>()V

    .line 86
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 89
    move-result-object v14

    .line 90
    const-string v15, "citycode"

    .line 92
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v15

    .line 96
    move/from16 p1, v3

    .line 98
    const-string v3, "adcode"

    .line 100
    invoke-virtual {v14, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    move-result-object v3

    .line 104
    move/from16 v16, v11

    .line 106
    const-string v11, "name"

    .line 108
    invoke-virtual {v14, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    move-result-object v11

    .line 112
    move-object/from16 p3, v1

    .line 114
    const-string v1, "center"

    .line 116
    invoke-virtual {v14, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    move-result-object v1

    .line 120
    move/from16 v17, v2

    .line 122
    new-instance v2, Lcom/amap/api/location/DPoint;

    .line 124
    invoke-direct {v2}, Lcom/amap/api/location/DPoint;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 127
    move/from16 v18, v4

    .line 129
    const-string v4, ","

    .line 131
    if-eqz v1, :cond_0

    .line 133
    :try_start_1
    invoke-virtual {v1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 136
    move-result-object v1

    .line 137
    aget-object v19, v1, v16

    .line 139
    move-object/from16 v20, v10

    .line 141
    move-object/from16 v21, v11

    .line 143
    invoke-static/range {v19 .. v19}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 146
    move-result-wide v10

    .line 147
    invoke-virtual {v2, v10, v11}, Lcom/amap/api/location/DPoint;->setLatitude(D)V

    .line 150
    aget-object v1, v1, p1

    .line 152
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 155
    move-result-wide v10

    .line 156
    invoke-virtual {v2, v10, v11}, Lcom/amap/api/location/DPoint;->setLongitude(D)V

    .line 159
    invoke-virtual {v13, v2}, Lcom/amap/api/fence/GeoFence;->setCenter(Lcom/amap/api/location/DPoint;)V

    .line 162
    goto :goto_1

    .line 163
    :catchall_0
    move-object/from16 v0, p0

    .line 165
    goto/16 :goto_7

    .line 167
    :cond_0
    move-object/from16 v20, v10

    .line 169
    move-object/from16 v21, v11

    .line 171
    :goto_1
    invoke-virtual {v13, v5}, Lcom/amap/api/fence/GeoFence;->setCustomId(Ljava/lang/String;)V

    .line 174
    invoke-virtual {v13, v6}, Lcom/amap/api/fence/GeoFence;->setPendingIntentAction(Ljava/lang/String;)V

    .line 177
    const/4 v1, 0x3

    .line 178
    invoke-virtual {v13, v1}, Lcom/amap/api/fence/GeoFence;->setType(I)V

    .line 181
    invoke-virtual {v13, v7}, Lcom/amap/api/fence/GeoFence;->setRadius(F)V

    .line 184
    invoke-virtual {v13, v8, v9}, Lcom/amap/api/fence/GeoFence;->setExpiration(J)V

    .line 187
    invoke-virtual {v13, v0}, Lcom/amap/api/fence/GeoFence;->setActivatesAction(I)V

    .line 190
    new-instance v1, Ljava/lang/StringBuilder;

    .line 192
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    invoke-static {}, Lcom/loc/c;->a()J

    .line 198
    move-result-wide v10

    .line 199
    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 202
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v13, v1}, Lcom/amap/api/fence/GeoFence;->setFenceId(Ljava/lang/String;)V

    .line 209
    const-string v1, "polyline"

    .line 211
    invoke-virtual {v14, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 214
    move-result-object v1

    .line 215
    if-eqz v1, :cond_5

    .line 217
    const-string v10, "\\|"

    .line 219
    invoke-virtual {v1, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 222
    move-result-object v1

    .line 223
    array-length v10, v1

    .line 224
    const/4 v11, 0x1

    .line 225
    const v14, 0x7f7fffff    # Float.MAX_VALUE

    .line 228
    move/from16 v19, v0

    .line 230
    move/from16 v0, p1

    .line 232
    :goto_2
    if-ge v0, v10, :cond_4

    .line 234
    move/from16 v22, v0

    .line 236
    aget-object v0, v1, v22

    .line 238
    move-object/from16 v23, v1

    .line 240
    new-instance v1, Lcom/amap/api/fence/DistrictItem;

    .line 242
    invoke-direct {v1}, Lcom/amap/api/fence/DistrictItem;-><init>()V

    .line 245
    move-object/from16 v24, v5

    .line 247
    new-instance v5, Ljava/util/ArrayList;

    .line 249
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 252
    invoke-virtual {v1, v15}, Lcom/amap/api/fence/DistrictItem;->setCitycode(Ljava/lang/String;)V

    .line 255
    invoke-virtual {v1, v3}, Lcom/amap/api/fence/DistrictItem;->setAdcode(Ljava/lang/String;)V

    .line 258
    move-object/from16 v25, v3

    .line 260
    move-object/from16 v3, v21

    .line 262
    invoke-virtual {v1, v3}, Lcom/amap/api/fence/DistrictItem;->setDistrictName(Ljava/lang/String;)V

    .line 265
    move-object/from16 v21, v3

    .line 267
    const-string v3, ";"

    .line 269
    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 272
    move-result-object v0

    .line 273
    move/from16 v3, p1

    .line 275
    move-object/from16 v26, v6

    .line 277
    :goto_3
    array-length v6, v0

    .line 278
    if-ge v3, v6, :cond_2

    .line 280
    aget-object v6, v0, v3

    .line 282
    invoke-virtual {v6, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 285
    move-result-object v6

    .line 286
    move-object/from16 v27, v0

    .line 288
    array-length v0, v6

    .line 289
    move/from16 v28, v3

    .line 291
    move/from16 v3, v16

    .line 293
    if-le v0, v3, :cond_1

    .line 295
    aget-object v0, v6, v3

    .line 297
    aget-object v6, v6, p1

    .line 299
    new-instance v3, Lcom/amap/api/location/DPoint;

    .line 301
    move-object/from16 v30, v6

    .line 303
    move/from16 v29, v7

    .line 305
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 308
    move-result-wide v6

    .line 309
    move-wide/from16 v31, v8

    .line 311
    invoke-static/range {v30 .. v30}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 314
    move-result-wide v8

    .line 315
    invoke-direct {v3, v6, v7, v8, v9}, Lcom/amap/api/location/DPoint;-><init>(DD)V

    .line 318
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    goto :goto_4

    .line 322
    :cond_1
    move/from16 v29, v7

    .line 324
    move-wide/from16 v31, v8

    .line 326
    :goto_4
    add-int/lit8 v3, v28, 0x1

    .line 328
    move-object/from16 v0, v27

    .line 330
    move/from16 v7, v29

    .line 332
    move-wide/from16 v8, v31

    .line 334
    const/16 v16, 0x1

    .line 336
    goto :goto_3

    .line 337
    :cond_2
    move/from16 v29, v7

    .line 339
    move-wide/from16 v31, v8

    .line 341
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 344
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 345
    int-to-float v0, v0

    .line 346
    const/high16 v3, 0x42c80000    # 100.0f

    .line 348
    cmpl-float v0, v0, v3

    .line 350
    if-lez v0, :cond_3

    .line 352
    move-object/from16 v0, p0

    .line 354
    :try_start_2
    invoke-direct {v0, v5, v3}, Lcom/loc/c;->a(Ljava/util/List;F)Ljava/util/List;

    .line 357
    move-result-object v5

    .line 358
    goto :goto_5

    .line 359
    :cond_3
    move-object/from16 v0, p0

    .line 361
    :goto_5
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    invoke-virtual {v1, v5}, Lcom/amap/api/fence/DistrictItem;->setPolyline(Ljava/util/List;)V

    .line 367
    move-object/from16 v3, v20

    .line 369
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 372
    invoke-static {v2, v5}, Lcom/loc/a;->b(Lcom/amap/api/location/DPoint;Ljava/util/List;)F

    .line 375
    move-result v1

    .line 376
    invoke-static {v11, v1}, Ljava/lang/Math;->max(FF)F

    .line 379
    move-result v11

    .line 380
    invoke-static {v2, v5}, Lcom/loc/a;->a(Lcom/amap/api/location/DPoint;Ljava/util/List;)F

    .line 383
    move-result v1

    .line 384
    invoke-static {v14, v1}, Ljava/lang/Math;->min(FF)F

    .line 387
    move-result v14

    .line 388
    add-int/lit8 v1, v22, 0x1

    .line 390
    move v0, v1

    .line 391
    move-object/from16 v20, v3

    .line 393
    move-object/from16 v1, v23

    .line 395
    move-object/from16 v5, v24

    .line 397
    move-object/from16 v3, v25

    .line 399
    move-object/from16 v6, v26

    .line 401
    move/from16 v7, v29

    .line 403
    move-wide/from16 v8, v31

    .line 405
    const/16 v16, 0x1

    .line 407
    goto/16 :goto_2

    .line 409
    :cond_4
    move-object/from16 v0, p0

    .line 411
    move-object/from16 v24, v5

    .line 413
    move-object/from16 v26, v6

    .line 415
    move/from16 v29, v7

    .line 417
    move-wide/from16 v31, v8

    .line 419
    move-object/from16 v3, v20

    .line 421
    invoke-virtual {v13, v11}, Lcom/amap/api/fence/GeoFence;->setMaxDis2Center(F)V

    .line 424
    invoke-virtual {v13, v14}, Lcom/amap/api/fence/GeoFence;->setMinDis2Center(F)V

    .line 427
    invoke-virtual {v13, v3}, Lcom/amap/api/fence/GeoFence;->setDistrictItemList(Ljava/util/List;)V

    .line 430
    invoke-virtual {v13, v12}, Lcom/amap/api/fence/GeoFence;->setPointList(Ljava/util/List;)V

    .line 433
    move-object/from16 v1, p2

    .line 435
    invoke-interface {v1, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 438
    goto :goto_6

    .line 439
    :cond_5
    move-object/from16 v1, p2

    .line 441
    move/from16 v19, v0

    .line 443
    move-object/from16 v24, v5

    .line 445
    move-object/from16 v26, v6

    .line 447
    move/from16 v29, v7

    .line 449
    move-wide/from16 v31, v8

    .line 451
    move-object/from16 v0, p0

    .line 453
    :goto_6
    add-int/lit8 v2, v17, 0x1

    .line 455
    move/from16 v3, p1

    .line 457
    move-object/from16 v1, p3

    .line 459
    move/from16 v4, v18

    .line 461
    move/from16 v0, v19

    .line 463
    move-object/from16 v5, v24

    .line 465
    move-object/from16 v6, v26

    .line 467
    move/from16 v7, v29

    .line 469
    move-wide/from16 v8, v31

    .line 471
    const/4 v11, 0x1

    .line 472
    goto/16 :goto_0

    .line 474
    :cond_6
    move-object/from16 v0, p0

    .line 476
    move/from16 v18, v4

    .line 478
    return v18

    .line 479
    :catchall_1
    :goto_7
    const/4 v1, 0x5

    .line 480
    return v1
.end method
