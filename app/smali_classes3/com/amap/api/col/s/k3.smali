.class public final Lcom/amap/api/col/s/k3;
.super Ljava/lang/Object;
.source "JSONHelper.java"


# static fields
.field private static a:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    const-string v4, "1852"

    .line 3
    const-string v5, "1853"

    .line 5
    const-string v0, "010"

    .line 7
    const-string v1, "021"

    .line 9
    const-string v2, "022"

    .line 11
    const-string v3, "023"

    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/amap/api/col/s/k3;->a:[Ljava/lang/String;

    .line 19
    return-void
.end method

.method public static A(Ljava/lang/String;)Lcom/amap/api/services/weather/LocalWeatherForecast;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "casts"

    .line 3
    const-string v1, "forecasts"

    .line 5
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 7
    invoke-direct {v2, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Lcom/amap/api/services/weather/LocalWeatherForecast;

    .line 20
    invoke-direct {p0}, Lcom/amap/api/services/weather/LocalWeatherForecast;-><init>()V

    .line 23
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_8

    .line 29
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 32
    move-result v2

    .line 33
    if-gtz v2, :cond_1

    .line 35
    goto/16 :goto_2

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 41
    move-result-object v1

    .line 42
    if-nez v1, :cond_2

    .line 44
    goto/16 :goto_2

    .line 46
    :cond_2
    const-string v3, "city"

    .line 48
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->g(Ljava/lang/String;)V

    .line 55
    const-string v3, "adcode"

    .line 57
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->f(Ljava/lang/String;)V

    .line 64
    const-string v3, "province"

    .line 66
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->h(Ljava/lang/String;)V

    .line 73
    const-string v3, "reporttime"

    .line 75
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->i(Ljava/lang/String;)V

    .line 82
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_3

    .line 88
    goto/16 :goto_2

    .line 90
    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    .line 92
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 95
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_7

    .line 101
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 104
    move-result v1

    .line 105
    if-gtz v1, :cond_4

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 111
    move-result v1

    .line 112
    if-ge v2, v1, :cond_6

    .line 114
    new-instance v1, Lcom/amap/api/services/weather/LocalDayWeatherForecast;

    .line 116
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 119
    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 122
    move-result-object v4

    .line 123
    if-eqz v4, :cond_5

    .line 125
    const-string v5, "date"

    .line 127
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->k(Ljava/lang/String;)V

    .line 134
    const-string v5, "week"

    .line 136
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->t(Ljava/lang/String;)V

    .line 143
    const-string v5, "dayweather"

    .line 145
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 148
    move-result-object v5

    .line 149
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->m(Ljava/lang/String;)V

    .line 152
    const-string v5, "nightweather"

    .line 154
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->q(Ljava/lang/String;)V

    .line 161
    const-string v5, "daytemp"

    .line 163
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 166
    move-result-object v5

    .line 167
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->l(Ljava/lang/String;)V

    .line 170
    const-string v5, "nighttemp"

    .line 172
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 175
    move-result-object v5

    .line 176
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->p(Ljava/lang/String;)V

    .line 179
    const-string v5, "daywind"

    .line 181
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    move-result-object v5

    .line 185
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->n(Ljava/lang/String;)V

    .line 188
    const-string v5, "nightwind"

    .line 190
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 193
    move-result-object v5

    .line 194
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->r(Ljava/lang/String;)V

    .line 197
    const-string v5, "daypower"

    .line 199
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {v1, v5}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->o(Ljava/lang/String;)V

    .line 206
    const-string v5, "nightpower"

    .line 208
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {v1, v4}, Lcom/amap/api/services/weather/LocalDayWeatherForecast;->s(Ljava/lang/String;)V

    .line 215
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 220
    goto :goto_0

    .line 221
    :cond_6
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->j(Ljava/util/List;)V

    .line 224
    return-object p0

    .line 225
    :cond_7
    :goto_1
    invoke-virtual {p0, v3}, Lcom/amap/api/services/weather/LocalWeatherForecast;->j(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 228
    :cond_8
    :goto_2
    return-object p0

    .line 229
    :catch_0
    move-exception p0

    .line 230
    const-string v0, "JSONHelper"

    .line 232
    const-string v1, "WeatherForecastResult"

    .line 234
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 237
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 239
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 241
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 244
    throw p0
.end method

.method public static B(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/busline/BusStationItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "busstops"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_2

    .line 14
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_2

    .line 28
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_1

    .line 34
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->M(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static C(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/busline/BusLineItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "buslines"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->T(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusLineItem;

    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static D(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const-string v0, ""

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static E(Ljava/lang/String;)Lcom/amap/api/services/route/RideRouteResult;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "path"

    .line 3
    const-string v1, "data"

    .line 5
    const-string v2, "paths"

    .line 7
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 9
    invoke-direct {v3, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance p0, Lcom/amap/api/services/route/RideRouteResult;

    .line 22
    invoke-direct {p0}, Lcom/amap/api/services/route/RideRouteResult;-><init>()V

    .line 25
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 28
    move-result-object v1

    .line 29
    const-string v3, "origin"

    .line 31
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p0, v3}, Lcom/amap/api/services/route/RouteResult;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 38
    const-string v3, "destination"

    .line 40
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p0, v3}, Lcom/amap/api/services/route/RouteResult;->d(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 47
    new-instance v3, Ljava/util/ArrayList;

    .line 49
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 52
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    move-result-object v4

    .line 56
    if-nez v4, :cond_1

    .line 58
    invoke-virtual {p0, v3}, Lcom/amap/api/services/route/RideRouteResult;->g(Ljava/util/List;)V

    .line 61
    return-object p0

    .line 62
    :cond_1
    instance-of v5, v4, Lorg/json/JSONArray;

    .line 64
    if-eqz v5, :cond_3

    .line 66
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 69
    move-result-object v0

    .line 70
    const/4 v1, 0x0

    .line 71
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 74
    move-result v2

    .line 75
    if-ge v1, v2, :cond_5

    .line 77
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 80
    move-result-object v2

    .line 81
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->j0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RidePath;

    .line 84
    move-result-object v2

    .line 85
    if-eqz v2, :cond_2

    .line 87
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    instance-of v4, v4, Lorg/json/JSONObject;

    .line 95
    if-eqz v4, :cond_5

    .line 97
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_4

    .line 107
    invoke-virtual {p0, v3}, Lcom/amap/api/services/route/RideRouteResult;->g(Ljava/util/List;)V

    .line 110
    return-object p0

    .line 111
    :cond_4
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 114
    move-result-object v0

    .line 115
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->j0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RidePath;

    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_5

    .line 121
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    :cond_5
    invoke-virtual {p0, v3}, Lcom/amap/api/services/route/RideRouteResult;->g(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    return-object p0

    .line 128
    :catch_0
    move-exception p0

    .line 129
    const-string v0, "JSONHelper"

    .line 131
    const-string v1, "parseRideRoute"

    .line 133
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 138
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 140
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 143
    throw p0
.end method

.method public static F(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/geocoder/GeocodeAddress;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "geocodes"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_2

    .line 14
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    goto/16 :goto_1

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 26
    move-result v2

    .line 27
    if-ge v1, v2, :cond_2

    .line 29
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    new-instance v3, Lcom/amap/api/services/geocoder/GeocodeAddress;

    .line 37
    invoke-direct {v3}, Lcom/amap/api/services/geocoder/GeocodeAddress;-><init>()V

    .line 40
    const-string v4, "formatted_address"

    .line 42
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->r(Ljava/lang/String;)V

    .line 49
    const-string v4, "province"

    .line 51
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->w(Ljava/lang/String;)V

    .line 58
    const-string v4, "city"

    .line 60
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->o(Ljava/lang/String;)V

    .line 67
    const-string v4, "district"

    .line 69
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->q(Ljava/lang/String;)V

    .line 76
    const-string v4, "township"

    .line 78
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->x(Ljava/lang/String;)V

    .line 85
    const-string v4, "neighborhood"

    .line 87
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 90
    move-result-object v4

    .line 91
    const-string v5, "name"

    .line 93
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->u(Ljava/lang/String;)V

    .line 100
    const-string v4, "building"

    .line 102
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 105
    move-result-object v4

    .line 106
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->n(Ljava/lang/String;)V

    .line 113
    const-string v4, "adcode"

    .line 115
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->m(Ljava/lang/String;)V

    .line 122
    const-string v4, "location"

    .line 124
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->s(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 131
    const-string v4, "level"

    .line 133
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->t(Ljava/lang/String;)V

    .line 140
    const-string v4, "country"

    .line 142
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v3, v4}, Lcom/amap/api/services/geocoder/GeocodeAddress;->p(Ljava/lang/String;)V

    .line 149
    const-string v4, "postcode"

    .line 151
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v3, v2}, Lcom/amap/api/services/geocoder/GeocodeAddress;->v(Ljava/lang/String;)V

    .line 158
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 163
    goto/16 :goto_0

    .line 165
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static G(Ljava/lang/String;)Lcom/amap/api/services/route/DistanceResult;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "results"

    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 5
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Lcom/amap/api/services/route/DistanceResult;

    .line 18
    invoke-direct {p0}, Lcom/amap/api/services/route/DistanceResult;-><init>()V

    .line 21
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 30
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    if-ge v3, v2, :cond_2

    .line 37
    new-instance v4, Lcom/amap/api/services/route/DistanceItem;

    .line 39
    invoke-direct {v4}, Lcom/amap/api/services/route/DistanceItem;-><init>()V

    .line 42
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 45
    move-result-object v5

    .line 46
    const-string v6, "origin_id"

    .line 48
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v6

    .line 52
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 55
    move-result v6

    .line 56
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/DistanceItem;->l(I)V

    .line 59
    const-string v6, "dest_id"

    .line 61
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    move-result-object v6

    .line 65
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 68
    move-result v6

    .line 69
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/DistanceItem;->g(I)V

    .line 72
    const-string v6, "distance"

    .line 74
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    move-result-object v6

    .line 78
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 81
    move-result v6

    .line 82
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/DistanceItem;->h(F)V

    .line 85
    const-string v6, "duration"

    .line 87
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object v6

    .line 91
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 94
    move-result v6

    .line 95
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/DistanceItem;->i(F)V

    .line 98
    const-string v6, "info"

    .line 100
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    move-result-object v6

    .line 104
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 107
    move-result v7

    .line 108
    if-nez v7, :cond_1

    .line 110
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/DistanceItem;->k(Ljava/lang/String;)V

    .line 113
    const-string v6, "code"

    .line 115
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 118
    move-result-object v5

    .line 119
    invoke-static {v5}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 122
    move-result v5

    .line 123
    invoke-virtual {v4, v5}, Lcom/amap/api/services/route/DistanceItem;->j(I)V

    .line 126
    :cond_1
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 129
    add-int/lit8 v3, v3, 0x1

    .line 131
    goto :goto_0

    .line 132
    :cond_2
    invoke-virtual {p0, v1}, Lcom/amap/api/services/route/DistanceResult;->d(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 135
    return-object p0

    .line 136
    :catch_0
    move-exception p0

    .line 137
    const-string v0, "JSONHelper"

    .line 139
    const-string v1, "parseRouteDistance"

    .line 141
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 146
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 148
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 151
    throw p0
.end method

.method public static H(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/help/Tip;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "tips"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 14
    goto/16 :goto_1

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    move v2, v1

    .line 18
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 21
    move-result v3

    .line 22
    if-ge v2, v3, :cond_3

    .line 24
    new-instance v3, Lcom/amap/api/services/help/Tip;

    .line 26
    invoke-direct {v3}, Lcom/amap/api/services/help/Tip;-><init>()V

    .line 29
    invoke-virtual {p0, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 32
    move-result-object v4

    .line 33
    if-eqz v4, :cond_2

    .line 35
    const-string v5, "name"

    .line 37
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->l(Ljava/lang/String;)V

    .line 44
    const-string v5, "district"

    .line 46
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v5

    .line 50
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->j(Ljava/lang/String;)V

    .line 53
    const-string v5, "adcode"

    .line 55
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->h(Ljava/lang/String;)V

    .line 62
    const-string v5, "id"

    .line 64
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->k(Ljava/lang/String;)V

    .line 71
    const-string v5, "address"

    .line 73
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->i(Ljava/lang/String;)V

    .line 80
    const-string v5, "typecode"

    .line 82
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->n(Ljava/lang/String;)V

    .line 89
    const-string v5, "location"

    .line 91
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    move-result-object v4

    .line 95
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 98
    move-result v5

    .line 99
    if-nez v5, :cond_1

    .line 101
    const-string v5, ","

    .line 103
    invoke-virtual {v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 106
    move-result-object v4

    .line 107
    array-length v5, v4

    .line 108
    const/4 v6, 0x2

    .line 109
    if-ne v5, v6, :cond_1

    .line 111
    new-instance v5, Lcom/amap/api/services/core/LatLonPoint;

    .line 113
    const/4 v6, 0x1

    .line 114
    aget-object v6, v4, v6

    .line 116
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 119
    move-result-wide v6

    .line 120
    aget-object v4, v4, v1

    .line 122
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 125
    move-result-wide v8

    .line 126
    invoke-direct {v5, v6, v7, v8, v9}, Lcom/amap/api/services/core/LatLonPoint;-><init>(DD)V

    .line 129
    invoke-virtual {v3, v5}, Lcom/amap/api/services/help/Tip;->m(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 132
    :cond_1
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 135
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 137
    goto :goto_0

    .line 138
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static I(Ljava/lang/String;)Lcom/amap/api/services/route/TruckRouteRestult;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "toll_distance"

    .line 3
    const-string v1, "tolls"

    .line 5
    const-string v2, "duration"

    .line 7
    const-string v3, "distance"

    .line 9
    const-string v4, "paths"

    .line 11
    const-string v5, "data"

    .line 13
    :try_start_0
    new-instance v6, Lorg/json/JSONObject;

    .line 15
    move-object/from16 v7, p0

    .line 17
    invoke-direct {v6, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 23
    move-result v7

    .line 24
    if-nez v7, :cond_0

    .line 26
    const/4 v0, 0x0

    .line 27
    return-object v0

    .line 28
    :cond_0
    new-instance v7, Lcom/amap/api/services/route/TruckRouteRestult;

    .line 30
    invoke-direct {v7}, Lcom/amap/api/services/route/TruckRouteRestult;-><init>()V

    .line 33
    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 36
    move-result-object v5

    .line 37
    const-string v6, "route"

    .line 39
    invoke-virtual {v5, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 42
    move-result-object v5

    .line 43
    const-string v6, "origin"

    .line 45
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v7, v6}, Lcom/amap/api/services/route/TruckRouteRestult;->f(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 52
    const-string v6, "destination"

    .line 54
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v7, v6}, Lcom/amap/api/services/route/TruckRouteRestult;->g(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 61
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 64
    move-result v6

    .line 65
    if-nez v6, :cond_1

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 71
    move-result-object v4

    .line 72
    if-nez v4, :cond_2

    .line 74
    :goto_0
    return-object v7

    .line 75
    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    .line 77
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 80
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 83
    move-result v6

    .line 84
    const/4 v9, 0x0

    .line 85
    :goto_1
    if-ge v9, v6, :cond_6

    .line 87
    new-instance v10, Lcom/amap/api/services/route/TruckPath;

    .line 89
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 92
    invoke-virtual {v4, v9}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 95
    move-result-object v11

    .line 96
    invoke-static {v11, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    move-result-object v12

    .line 100
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 103
    move-result v12

    .line 104
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->i(F)V

    .line 107
    invoke-static {v11, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object v12

    .line 111
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 114
    move-result-wide v12

    .line 115
    invoke-virtual {v10, v12, v13}, Lcom/amap/api/services/route/TruckPath;->j(J)V

    .line 118
    const-string v12, "strategy"

    .line 120
    invoke-static {v11, v12}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    move-result-object v12

    .line 124
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->m(Ljava/lang/String;)V

    .line 127
    invoke-static {v11, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    move-result-object v12

    .line 131
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 134
    move-result v12

    .line 135
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->o(F)V

    .line 138
    invoke-static {v11, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 141
    move-result-object v12

    .line 142
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 145
    move-result v12

    .line 146
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->n(F)V

    .line 149
    const-string v12, "traffic_lights"

    .line 151
    invoke-static {v11, v12}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    move-result-object v12

    .line 155
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 158
    move-result v12

    .line 159
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->p(I)V

    .line 162
    const-string v12, "restriction"

    .line 164
    invoke-static {v11, v12}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    move-result-object v12

    .line 168
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 171
    move-result v12

    .line 172
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->k(I)V

    .line 175
    const-string v12, "steps"

    .line 177
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 180
    move-result-object v11

    .line 181
    if-eqz v11, :cond_5

    .line 183
    new-instance v12, Ljava/util/ArrayList;

    .line 185
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 188
    const/4 v13, 0x0

    .line 189
    :goto_2
    invoke-virtual {v11}, Lorg/json/JSONArray;->length()I

    .line 192
    move-result v14

    .line 193
    if-ge v13, v14, :cond_4

    .line 195
    new-instance v14, Lcom/amap/api/services/route/TruckStep;

    .line 197
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 200
    invoke-virtual {v11, v13}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 203
    move-result-object v15

    .line 204
    if-eqz v15, :cond_3

    .line 206
    const-string v8, "instruction"

    .line 208
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    move-result-object v8

    .line 212
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->r(Ljava/lang/String;)V

    .line 215
    const-string v8, "orientation"

    .line 217
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 220
    move-result-object v8

    .line 221
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->s(Ljava/lang/String;)V

    .line 224
    const-string v8, "road"

    .line 226
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 229
    move-result-object v8

    .line 230
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->u(Ljava/lang/String;)V

    .line 233
    invoke-static {v15, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 236
    move-result-object v8

    .line 237
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 240
    move-result v8

    .line 241
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->p(F)V

    .line 244
    invoke-static {v15, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 247
    move-result-object v8

    .line 248
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 251
    move-result v8

    .line 252
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->z(F)V

    .line 255
    invoke-static {v15, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 258
    move-result-object v8

    .line 259
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 262
    move-result v8

    .line 263
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->x(F)V

    .line 266
    const-string v8, "toll_road"

    .line 268
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 271
    move-result-object v8

    .line 272
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->y(Ljava/lang/String;)V

    .line 275
    invoke-static {v15, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 278
    move-result-object v8

    .line 279
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 282
    move-result v8

    .line 283
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->q(F)V

    .line 286
    const-string v8, "polyline"

    .line 288
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 291
    move-result-object v8

    .line 292
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->t(Ljava/util/List;)V

    .line 295
    const-string v8, "action"

    .line 297
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 300
    move-result-object v8

    .line 301
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->n(Ljava/lang/String;)V

    .line 304
    const-string v8, "assistant_action"

    .line 306
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 309
    move-result-object v8

    .line 310
    invoke-virtual {v14, v8}, Lcom/amap/api/services/route/TruckStep;->o(Ljava/lang/String;)V

    .line 313
    invoke-static {v14, v15}, Lcom/amap/api/col/s/k3;->i(Lcom/amap/api/services/route/TruckStep;Lorg/json/JSONObject;)V

    .line 316
    invoke-static {v14, v15}, Lcom/amap/api/col/s/k3;->r(Lcom/amap/api/services/route/TruckStep;Lorg/json/JSONObject;)V

    .line 319
    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 322
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 324
    goto/16 :goto_2

    .line 326
    :cond_4
    invoke-virtual {v10, v12}, Lcom/amap/api/services/route/TruckPath;->l(Ljava/util/List;)V

    .line 329
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 332
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 334
    goto/16 :goto_1

    .line 336
    :cond_6
    invoke-virtual {v7, v5}, Lcom/amap/api/services/route/TruckRouteRestult;->e(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 339
    return-object v7

    .line 340
    :catch_0
    move-exception v0

    .line 341
    const-string v1, "JSONHelper"

    .line 343
    const-string v2, "parseTruckRoute"

    .line 345
    invoke-static {v0, v1, v2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 348
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 350
    const-string v1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 352
    invoke-direct {v0, v1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 355
    throw v0
.end method

.method public static J(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/routepoisearch/RoutePOIItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "pois"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Lorg/json/JSONArray;

    .line 14
    if-eqz v3, :cond_2

    .line 16
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_3

    .line 22
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 33
    move-result v2

    .line 34
    if-ge v1, v2, :cond_3

    .line 36
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_1

    .line 42
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->i0(Lorg/json/JSONObject;)Lcom/amap/api/services/routepoisearch/RoutePOIItem;

    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    instance-of p0, v2, Lorg/json/JSONObject;

    .line 54
    if-eqz p0, :cond_3

    .line 56
    check-cast v2, Lorg/json/JSONObject;

    .line 58
    const-string p0, "poi"

    .line 60
    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->i0(Lorg/json/JSONObject;)Lcom/amap/api/services/routepoisearch/RoutePOIItem;

    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static K(Lorg/json/JSONObject;)Lcom/amap/api/services/poisearch/SubPoiItem;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "parseSubPoiItem"

    .line 3
    const-string v1, "JSONHelper"

    .line 5
    const-string v2, "id"

    .line 7
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v2

    .line 11
    const-string v3, "location"

    .line 13
    invoke-static {p0, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 16
    move-result-object v3

    .line 17
    const-string v4, "name"

    .line 19
    invoke-static {p0, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object v4

    .line 23
    const-string v5, "address"

    .line 25
    invoke-static {p0, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v5

    .line 29
    new-instance v6, Lcom/amap/api/services/poisearch/SubPoiItem;

    .line 31
    invoke-direct {v6, v2, v3, v4, v5}, Lcom/amap/api/services/poisearch/SubPoiItem;-><init>(Ljava/lang/String;Lcom/amap/api/services/core/LatLonPoint;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    const-string v2, "sname"

    .line 36
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v6, v2}, Lcom/amap/api/services/poisearch/SubPoiItem;->l(Ljava/lang/String;)V

    .line 43
    const-string v2, "subtype"

    .line 45
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v6, v2}, Lcom/amap/api/services/poisearch/SubPoiItem;->m(Ljava/lang/String;)V

    .line 52
    const-string v2, "distance"

    .line 54
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_0

    .line 60
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->D(Ljava/lang/String;)Z

    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_0

    .line 70
    :try_start_0
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 73
    move-result p0

    .line 74
    float-to-int p0, p0

    .line 75
    invoke-virtual {v6, p0}, Lcom/amap/api/services/poisearch/SubPoiItem;->h(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    return-object v6

    .line 79
    :catch_0
    move-exception p0

    .line 80
    goto :goto_0

    .line 81
    :catch_1
    move-exception p0

    .line 82
    goto :goto_1

    .line 83
    :goto_0
    invoke-static {p0, v1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    goto :goto_2

    .line 87
    :goto_1
    invoke-static {p0, v1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    :cond_0
    :goto_2
    return-object v6
.end method

.method public static L(Ljava/lang/String;)Lcom/amap/api/services/route/DriveRoutePlanResult;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 3
    const-string v2, "JSONHelper"

    .line 5
    const-string v0, "starttime"

    .line 7
    const-string v3, "time_infos"

    .line 9
    const-string v4, "paths"

    .line 11
    const-string v5, "data"

    .line 13
    const-string v6, "errcode"

    .line 15
    :try_start_0
    new-instance v7, Lorg/json/JSONObject;

    .line 17
    move-object/from16 v8, p0

    .line 19
    invoke-direct {v7, v8}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 25
    move-result v8

    .line 26
    if-eqz v8, :cond_0

    .line 28
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 31
    const-string v6, "errmsg"

    .line 33
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    const-string v6, "errdetail"

    .line 38
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    goto/16 :goto_10

    .line 45
    :catch_0
    move-exception v0

    .line 46
    goto/16 :goto_11

    .line 48
    :cond_0
    :goto_0
    invoke-virtual {v7, v5}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_1

    .line 54
    const/4 v0, 0x0

    .line 55
    return-object v0

    .line 56
    :cond_1
    new-instance v6, Lcom/amap/api/services/route/DriveRoutePlanResult;

    .line 58
    invoke-direct {v6}, Lcom/amap/api/services/route/DriveRoutePlanResult;-><init>()V

    .line 61
    invoke-virtual {v7, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 64
    move-result-object v5

    .line 65
    if-nez v5, :cond_2

    .line 67
    goto/16 :goto_7

    .line 69
    :cond_2
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 72
    move-result v7

    .line 73
    if-nez v7, :cond_3

    .line 75
    goto/16 :goto_7

    .line 77
    :cond_3
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 80
    move-result-object v4

    .line 81
    if-nez v4, :cond_4

    .line 83
    goto/16 :goto_7

    .line 85
    :cond_4
    new-instance v7, Ljava/util/ArrayList;

    .line 87
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 90
    const/4 v9, 0x0

    .line 91
    :goto_1
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 94
    move-result v10
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    const-string v12, "polyline"

    .line 97
    const-string v13, "distance"

    .line 99
    if-ge v9, v10, :cond_9

    .line 101
    :try_start_1
    new-instance v10, Lcom/amap/api/services/route/DrivePlanPath;

    .line 103
    invoke-direct {v10}, Lcom/amap/api/services/route/DrivePlanPath;-><init>()V

    .line 106
    invoke-virtual {v4, v9}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 109
    move-result-object v14

    .line 110
    if-eqz v14, :cond_8

    .line 112
    invoke-static {v14, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    move-result-object v15

    .line 116
    invoke-static {v15}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 119
    move-result v15

    .line 120
    invoke-virtual {v10, v15}, Lcom/amap/api/services/route/DrivePlanPath;->d(F)V

    .line 123
    const-string v15, "traffic_lights"

    .line 125
    invoke-static {v14, v15}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    move-result-object v15

    .line 129
    invoke-static {v15}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 132
    move-result v15

    .line 133
    invoke-virtual {v10, v15}, Lcom/amap/api/services/route/DrivePlanPath;->f(I)V

    .line 136
    const-string v15, "steps"

    .line 138
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 141
    move-result-object v14

    .line 142
    if-eqz v14, :cond_8

    .line 144
    new-instance v15, Ljava/util/ArrayList;

    .line 146
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 149
    const/4 v8, 0x0

    .line 150
    :goto_2
    invoke-virtual {v14}, Lorg/json/JSONArray;->length()I

    .line 153
    move-result v11

    .line 154
    if-ge v8, v11, :cond_7

    .line 156
    new-instance v11, Lcom/amap/api/services/route/DrivePlanStep;

    .line 158
    invoke-direct {v11}, Lcom/amap/api/services/route/DrivePlanStep;-><init>()V

    .line 161
    move-object/from16 v16, v4

    .line 163
    invoke-virtual {v14, v8}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 166
    move-result-object v4

    .line 167
    if-eqz v4, :cond_6

    .line 169
    move/from16 v17, v8

    .line 171
    const-string v8, "adcode"

    .line 173
    invoke-static {v4, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    move-result-object v8

    .line 177
    invoke-virtual {v11, v8}, Lcom/amap/api/services/route/DrivePlanStep;->f(Ljava/lang/String;)V

    .line 180
    const-string v8, "road"

    .line 182
    invoke-static {v4, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    move-result-object v8

    .line 186
    invoke-virtual {v11, v8}, Lcom/amap/api/services/route/DrivePlanStep;->i(Ljava/lang/String;)V

    .line 189
    invoke-static {v4, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 192
    move-result-object v8

    .line 193
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 196
    move-result v8

    .line 197
    invoke-virtual {v11, v8}, Lcom/amap/api/services/route/DrivePlanStep;->g(F)V

    .line 200
    const-string v8, "toll"

    .line 202
    invoke-static {v4, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 205
    move-result-object v8

    .line 206
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 209
    move-result v8

    .line 210
    move/from16 v18, v9

    .line 212
    const/4 v9, 0x1

    .line 213
    if-ne v8, v9, :cond_5

    .line 215
    move v8, v9

    .line 216
    goto :goto_3

    .line 217
    :cond_5
    const/4 v8, 0x0

    .line 218
    :goto_3
    invoke-virtual {v11, v8}, Lcom/amap/api/services/route/DrivePlanStep;->j(Z)V

    .line 221
    invoke-static {v4, v12}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 224
    move-result-object v4

    .line 225
    invoke-virtual {v11, v4}, Lcom/amap/api/services/route/DrivePlanStep;->h(Ljava/util/List;)V

    .line 228
    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    goto :goto_4

    .line 232
    :cond_6
    move/from16 v17, v8

    .line 234
    move/from16 v18, v9

    .line 236
    const/4 v9, 0x1

    .line 237
    :goto_4
    add-int/lit8 v8, v17, 0x1

    .line 239
    move-object/from16 v4, v16

    .line 241
    move/from16 v9, v18

    .line 243
    goto :goto_2

    .line 244
    :cond_7
    move-object/from16 v16, v4

    .line 246
    move/from16 v18, v9

    .line 248
    invoke-virtual {v10, v15}, Lcom/amap/api/services/route/DrivePlanPath;->e(Ljava/util/List;)V

    .line 251
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    goto :goto_5

    .line 255
    :cond_8
    move-object/from16 v16, v4

    .line 257
    move/from16 v18, v9

    .line 259
    :goto_5
    add-int/lit8 v9, v18, 0x1

    .line 261
    move-object/from16 v4, v16

    .line 263
    goto/16 :goto_1

    .line 265
    :cond_9
    const/4 v9, 0x1

    .line 266
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/DriveRoutePlanResult;->h(Ljava/util/List;)V

    .line 269
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 272
    move-result v4

    .line 273
    if-nez v4, :cond_a

    .line 275
    goto :goto_7

    .line 276
    :cond_a
    invoke-virtual {v5, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 279
    move-result-object v3

    .line 280
    if-nez v3, :cond_b

    .line 282
    goto :goto_7

    .line 283
    :cond_b
    new-instance v4, Ljava/util/ArrayList;

    .line 285
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 288
    const/4 v5, 0x0

    .line 289
    :goto_6
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 292
    move-result v7

    .line 293
    if-ge v5, v7, :cond_15

    .line 295
    new-instance v7, Lcom/amap/api/services/route/TimeInfo;

    .line 297
    invoke-direct {v7}, Lcom/amap/api/services/route/TimeInfo;-><init>()V

    .line 300
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 303
    move-result-object v8

    .line 304
    if-eqz v8, :cond_14

    .line 306
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 309
    move-result v10

    .line 310
    if-nez v10, :cond_c

    .line 312
    :goto_7
    return-object v6

    .line 313
    :cond_c
    invoke-static {v8, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 316
    move-result-object v10

    .line 317
    invoke-static {v10}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 320
    move-result-wide v10

    .line 321
    invoke-virtual {v7, v10, v11}, Lcom/amap/api/services/route/TimeInfo;->d(J)V

    .line 324
    const-string v10, "elements"

    .line 326
    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 329
    move-result-object v8

    .line 330
    if-eqz v8, :cond_14

    .line 332
    new-instance v10, Ljava/util/ArrayList;

    .line 334
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 337
    const/4 v11, 0x0

    .line 338
    :goto_8
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 341
    move-result v14

    .line 342
    if-ge v11, v14, :cond_13

    .line 344
    new-instance v14, Lcom/amap/api/services/route/TimeInfosElement;

    .line 346
    invoke-direct {v14}, Lcom/amap/api/services/route/TimeInfosElement;-><init>()V

    .line 349
    invoke-virtual {v8, v11}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 352
    move-result-object v15

    .line 353
    if-eqz v15, :cond_12

    .line 355
    const-string v9, "pathindex"

    .line 357
    invoke-static {v15, v9}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 360
    move-result-object v9

    .line 361
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 364
    move-result v9

    .line 365
    invoke-virtual {v14, v9}, Lcom/amap/api/services/route/TimeInfosElement;->g(I)V

    .line 368
    const-string v9, "duration"

    .line 370
    invoke-static {v15, v9}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 373
    move-result-object v9

    .line 374
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 377
    move-result v9

    .line 378
    invoke-virtual {v14, v9}, Lcom/amap/api/services/route/TimeInfosElement;->f(F)V

    .line 381
    const-string v9, "tolls"

    .line 383
    invoke-static {v15, v9}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    move-result-object v9

    .line 387
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 390
    move-result v9

    .line 391
    invoke-virtual {v14, v9}, Lcom/amap/api/services/route/TimeInfosElement;->j(F)V

    .line 394
    const-string v9, "restriction"

    .line 396
    invoke-static {v15, v9}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 399
    move-result-object v9

    .line 400
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 403
    move-result v9

    .line 404
    move-object/from16 v16, v0

    .line 406
    const/4 v0, 0x2

    .line 407
    if-eq v9, v0, :cond_e

    .line 409
    const/4 v0, -0x1

    .line 410
    if-ne v9, v0, :cond_d

    .line 412
    goto :goto_9

    .line 413
    :cond_d
    const/4 v0, 0x1

    .line 414
    goto :goto_a

    .line 415
    :cond_e
    :goto_9
    const/4 v0, 0x0

    .line 416
    :goto_a
    invoke-virtual {v14, v0}, Lcom/amap/api/services/route/TimeInfosElement;->h(I)V

    .line 419
    const-string v0, "tmcs"

    .line 421
    invoke-virtual {v15, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 424
    move-result-object v0

    .line 425
    if-eqz v0, :cond_11

    .line 427
    new-instance v9, Ljava/util/ArrayList;

    .line 429
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 432
    move-object/from16 v17, v3

    .line 434
    const/4 v15, 0x0

    .line 435
    :goto_b
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 438
    move-result v3

    .line 439
    if-ge v15, v3, :cond_10

    .line 441
    new-instance v3, Lcom/amap/api/services/route/TMC;

    .line 443
    invoke-direct {v3}, Lcom/amap/api/services/route/TMC;-><init>()V

    .line 446
    move/from16 v18, v5

    .line 448
    invoke-virtual {v0, v15}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 451
    move-result-object v5

    .line 452
    if-eqz v5, :cond_f

    .line 454
    move-object/from16 v19, v0

    .line 456
    const-string v0, "status"

    .line 458
    invoke-static {v5, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 461
    move-result-object v0

    .line 462
    invoke-virtual {v3, v0}, Lcom/amap/api/services/route/TMC;->f(Ljava/lang/String;)V

    .line 465
    invoke-static {v5, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 468
    move-result-object v0

    .line 469
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 472
    move-result v0

    .line 473
    invoke-virtual {v3, v0}, Lcom/amap/api/services/route/TMC;->d(I)V

    .line 476
    invoke-static {v5, v12}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 479
    move-result-object v0

    .line 480
    invoke-virtual {v3, v0}, Lcom/amap/api/services/route/TMC;->e(Ljava/util/List;)V

    .line 483
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 486
    goto :goto_c

    .line 487
    :cond_f
    move-object/from16 v19, v0

    .line 489
    :goto_c
    add-int/lit8 v15, v15, 0x1

    .line 491
    move/from16 v5, v18

    .line 493
    move-object/from16 v0, v19

    .line 495
    goto :goto_b

    .line 496
    :cond_10
    move/from16 v18, v5

    .line 498
    invoke-virtual {v14, v9}, Lcom/amap/api/services/route/TimeInfosElement;->i(Ljava/util/List;)V

    .line 501
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 504
    goto :goto_e

    .line 505
    :cond_11
    :goto_d
    move-object/from16 v17, v3

    .line 507
    move/from16 v18, v5

    .line 509
    goto :goto_e

    .line 510
    :cond_12
    move-object/from16 v16, v0

    .line 512
    goto :goto_d

    .line 513
    :goto_e
    add-int/lit8 v11, v11, 0x1

    .line 515
    move-object/from16 v0, v16

    .line 517
    move-object/from16 v3, v17

    .line 519
    move/from16 v5, v18

    .line 521
    const/4 v9, 0x1

    .line 522
    goto/16 :goto_8

    .line 524
    :cond_13
    move-object/from16 v16, v0

    .line 526
    move-object/from16 v17, v3

    .line 528
    move/from16 v18, v5

    .line 530
    invoke-virtual {v7, v10}, Lcom/amap/api/services/route/TimeInfo;->c(Ljava/util/List;)V

    .line 533
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 536
    goto :goto_f

    .line 537
    :cond_14
    move-object/from16 v16, v0

    .line 539
    move-object/from16 v17, v3

    .line 541
    move/from16 v18, v5

    .line 543
    :goto_f
    add-int/lit8 v5, v18, 0x1

    .line 545
    move-object/from16 v0, v16

    .line 547
    move-object/from16 v3, v17

    .line 549
    const/4 v9, 0x1

    .line 550
    goto/16 :goto_6

    .line 552
    :cond_15
    invoke-virtual {v6, v4}, Lcom/amap/api/services/route/DriveRoutePlanResult;->i(Ljava/util/List;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 555
    return-object v6

    .line 556
    :goto_10
    const-string v3, "parseDriveRouteThrowable"

    .line 558
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 561
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 563
    invoke-direct {v0, v1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 566
    throw v0

    .line 567
    :goto_11
    const-string v3, "parseDriveRoute"

    .line 569
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 572
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 574
    invoke-direct {v0, v1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 577
    throw v0
.end method

.method private static M(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->O(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "adcode"

    .line 7
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->h(Ljava/lang/String;)V

    .line 14
    const-string v1, "citycode"

    .line 16
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->l(Ljava/lang/String;)V

    .line 23
    const-string v1, "buslines"

    .line 25
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 28
    move-result-object p0

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    if-nez p0, :cond_0

    .line 36
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->i(Ljava/util/List;)V

    .line 39
    return-object v0

    .line 40
    :cond_0
    const/4 v2, 0x0

    .line 41
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 44
    move-result v3

    .line 45
    if-ge v2, v3, :cond_2

    .line 47
    invoke-virtual {p0, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 50
    move-result-object v3

    .line 51
    if-eqz v3, :cond_1

    .line 53
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->Q(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusLineItem;

    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->i(Ljava/util/List;)V

    .line 66
    return-object v0
.end method

.method private static N(Ljava/lang/String;)Z
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 7
    move-result v1

    .line 8
    if-gtz v1, :cond_0

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object v1, Lcom/amap/api/col/s/k3;->a:[Ljava/lang/String;

    .line 13
    array-length v2, v1

    .line 14
    move v3, v0

    .line 15
    :goto_0
    if-ge v3, v2, :cond_2

    .line 17
    aget-object v4, v1, v3

    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 33
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    return v0
.end method

.method private static O(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/busline/BusStationItem;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/services/busline/BusStationItem;-><init>()V

    .line 6
    const-string v1, "id"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->j(Ljava/lang/String;)V

    .line 15
    const-string v1, "location"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->m(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 24
    const-string v1, "name"

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v0, p0}, Lcom/amap/api/services/busline/BusStationItem;->k(Ljava/lang/String;)V

    .line 33
    return-object v0
.end method

.method private static P(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, ";"

    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    array-length v2, p0

    .line 14
    if-ge v1, v2, :cond_0

    .line 16
    aget-object v2, p0, v1

    .line 18
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->R(Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v0
.end method

.method private static Q(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusLineItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/busline/BusLineItem;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/services/busline/BusLineItem;-><init>()V

    .line 6
    const-string v1, "id"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->s(Ljava/lang/String;)V

    .line 15
    const-string v1, "type"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->u(Ljava/lang/String;)V

    .line 24
    const-string v1, "name"

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->t(Ljava/lang/String;)V

    .line 33
    const-string v1, "polyline"

    .line 35
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->x(Ljava/util/List;)V

    .line 42
    const-string v1, "citycode"

    .line 44
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->w(Ljava/lang/String;)V

    .line 51
    const-string v1, "start_stop"

    .line 53
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->B(Ljava/lang/String;)V

    .line 60
    const-string v1, "end_stop"

    .line 62
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p0}, Lcom/amap/api/services/busline/BusLineItem;->C(Ljava/lang/String;)V

    .line 69
    return-object v0
.end method

.method private static R(Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 4
    const-string v1, ""

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_2

    .line 12
    const-string v1, "[]"

    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v1, ",| "

    .line 23
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    array-length v1, p0

    .line 28
    const/4 v2, 0x2

    .line 29
    if-eq v1, v2, :cond_1

    .line 31
    return-object v0

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    aget-object v0, p0, v0

    .line 35
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 38
    move-result-wide v0

    .line 39
    const/4 v2, 0x1

    .line 40
    aget-object p0, p0, v2

    .line 42
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 45
    move-result-wide v2

    .line 46
    new-instance p0, Lcom/amap/api/services/core/LatLonPoint;

    .line 48
    invoke-direct {p0, v2, v3, v0, v1}, Lcom/amap/api/services/core/LatLonPoint;-><init>(DD)V

    .line 51
    return-object p0

    .line 52
    :cond_2
    :goto_0
    return-object v0
.end method

.method private static S(Ljava/lang/String;)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    const-string v1, ""

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 12
    const-string v1, "[]"

    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 24
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    return p0

    .line 26
    :catch_0
    move-exception p0

    .line 27
    const-string v1, "JSONHelper"

    .line 29
    const-string v2, "str2int"

    .line 31
    invoke-static {p0, v1, v2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method private static T(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusLineItem;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->Q(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusLineItem;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "start_time"

    .line 7
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lcom/amap/api/col/s/d3;->l(Ljava/lang/String;)Ljava/util/Date;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->z(Ljava/util/Date;)V

    .line 18
    const-string v1, "end_time"

    .line 20
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lcom/amap/api/col/s/d3;->l(Ljava/lang/String;)Ljava/util/Date;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->A(Ljava/util/Date;)V

    .line 31
    const-string v1, "company"

    .line 33
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->r(Ljava/lang/String;)V

    .line 40
    const-string v1, "distance"

    .line 42
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->y(F)V

    .line 53
    const-string v1, "basic_price"

    .line 55
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 62
    move-result v1

    .line 63
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->p(F)V

    .line 66
    const-string v1, "total_price"

    .line 68
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 75
    move-result v1

    .line 76
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->D(F)V

    .line 79
    const-string v1, "bounds"

    .line 81
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->q(Ljava/util/List;)V

    .line 88
    new-instance v1, Ljava/util/ArrayList;

    .line 90
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 93
    const-string v2, "busstops"

    .line 95
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 98
    move-result-object p0

    .line 99
    if-nez p0, :cond_0

    .line 101
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->v(Ljava/util/List;)V

    .line 104
    return-object v0

    .line 105
    :cond_0
    const/4 v2, 0x0

    .line 106
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 109
    move-result v3

    .line 110
    if-ge v2, v3, :cond_2

    .line 112
    invoke-virtual {p0, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 115
    move-result-object v3

    .line 116
    if-eqz v3, :cond_1

    .line 118
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->O(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 125
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusLineItem;->v(Ljava/util/List;)V

    .line 131
    return-object v0
.end method

.method private static U(Ljava/lang/String;)F
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    const-string v1, ""

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 12
    const-string v1, "[]"

    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 24
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    return p0

    .line 26
    :catch_0
    move-exception p0

    .line 27
    const-string v1, "JSONHelper"

    .line 29
    const-string v2, "str2float"

    .line 31
    invoke-static {p0, v1, v2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    :cond_1
    :goto_0
    return v0
.end method

.method private static V(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RouteBusWalkItem;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 7
    invoke-direct {v0}, Lcom/amap/api/services/route/RouteBusWalkItem;-><init>()V

    .line 10
    const-string v1, "origin"

    .line 12
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RouteBusWalkItem;->l(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 19
    const-string v1, "destination"

    .line 21
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RouteBusWalkItem;->k(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 28
    const-string v1, "distance"

    .line 30
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 37
    move-result v2

    .line 38
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/Path;->d(F)V

    .line 41
    const-string v2, "duration"

    .line 43
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object v3

    .line 47
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 50
    move-result-wide v3

    .line 51
    invoke-virtual {v0, v3, v4}, Lcom/amap/api/services/route/Path;->e(J)V

    .line 54
    const-string v3, "steps"

    .line 56
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 66
    move-result-object p0

    .line 67
    if-nez p0, :cond_2

    .line 69
    :goto_0
    return-object v0

    .line 70
    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    .line 72
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 75
    const/4 v4, 0x0

    .line 76
    :goto_1
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 79
    move-result v5

    .line 80
    if-ge v4, v5, :cond_4

    .line 82
    invoke-virtual {p0, v4}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 85
    move-result-object v5

    .line 86
    if-eqz v5, :cond_3

    .line 88
    new-instance v6, Lcom/amap/api/services/route/WalkStep;

    .line 90
    invoke-direct {v6}, Lcom/amap/api/services/route/WalkStep;-><init>()V

    .line 93
    const-string v7, "instruction"

    .line 95
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->m(Ljava/lang/String;)V

    .line 102
    const-string v7, "orientation"

    .line 104
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    move-result-object v7

    .line 108
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->n(Ljava/lang/String;)V

    .line 111
    const-string v7, "road"

    .line 113
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->p(Ljava/lang/String;)V

    .line 120
    invoke-static {v5, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    move-result-object v7

    .line 124
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 127
    move-result v7

    .line 128
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->k(F)V

    .line 131
    invoke-static {v5, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 134
    move-result-object v7

    .line 135
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 138
    move-result v7

    .line 139
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->l(F)V

    .line 142
    const-string v7, "polyline"

    .line 144
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 147
    move-result-object v7

    .line 148
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->o(Ljava/util/List;)V

    .line 151
    const-string v7, "action"

    .line 153
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 156
    move-result-object v7

    .line 157
    invoke-virtual {v6, v7}, Lcom/amap/api/services/route/WalkStep;->i(Ljava/lang/String;)V

    .line 160
    const-string v7, "assistant_action"

    .line 162
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {v6, v5}, Lcom/amap/api/services/route/WalkStep;->j(Ljava/lang/String;)V

    .line 169
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 174
    goto :goto_1

    .line 175
    :cond_4
    invoke-virtual {v0, v3}, Lcom/amap/api/services/route/WalkPath;->h(Ljava/util/List;)V

    .line 178
    invoke-static {v0, v3}, Lcom/amap/api/col/s/k3;->g(Lcom/amap/api/services/route/Path;Ljava/util/List;)V

    .line 181
    return-object v0
.end method

.method private static W(Ljava/lang/String;)D
    .locals 4

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    if-eqz p0, :cond_1

    .line 5
    const-string v2, ""

    .line 7
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 13
    const-string v2, "[]"

    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 25
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return-wide v0

    .line 27
    :catch_0
    move-exception p0

    .line 28
    const-string v2, "JSONHelper"

    .line 30
    const-string v3, "str2float"

    .line 32
    invoke-static {p0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    :cond_1
    :goto_0
    return-wide v0
.end method

.method private static X(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/RouteBusLineItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto/16 :goto_1

    .line 10
    :cond_0
    const-string v1, "buslines"

    .line 12
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 15
    move-result-object p0

    .line 16
    if-nez p0, :cond_1

    .line 18
    goto/16 :goto_1

    .line 20
    :cond_1
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 24
    move-result v2

    .line 25
    if-ge v1, v2, :cond_3

    .line 27
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_2

    .line 33
    new-instance v3, Lcom/amap/api/services/route/RouteBusLineItem;

    .line 35
    invoke-direct {v3}, Lcom/amap/api/services/route/RouteBusLineItem;-><init>()V

    .line 38
    const-string v4, "departure_stop"

    .line 40
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 43
    move-result-object v4

    .line 44
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->c0(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/RouteBusLineItem;->L(Lcom/amap/api/services/busline/BusStationItem;)V

    .line 51
    const-string v4, "arrival_stop"

    .line 53
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 56
    move-result-object v4

    .line 57
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->c0(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/RouteBusLineItem;->K(Lcom/amap/api/services/busline/BusStationItem;)V

    .line 64
    const-string v4, "name"

    .line 66
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->t(Ljava/lang/String;)V

    .line 73
    const-string v4, "id"

    .line 75
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->s(Ljava/lang/String;)V

    .line 82
    const-string v4, "type"

    .line 84
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->u(Ljava/lang/String;)V

    .line 91
    const-string v4, "distance"

    .line 93
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    move-result-object v4

    .line 97
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 100
    move-result v4

    .line 101
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->y(F)V

    .line 104
    const-string v4, "duration"

    .line 106
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    move-result-object v4

    .line 110
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 113
    move-result v4

    .line 114
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/RouteBusLineItem;->M(F)V

    .line 117
    const-string v4, "polyline"

    .line 119
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/RouteBusLineItem;->P(Ljava/util/List;)V

    .line 126
    const-string v4, "start_time"

    .line 128
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    move-result-object v4

    .line 132
    invoke-static {v4}, Lcom/amap/api/col/s/d3;->l(Ljava/lang/String;)Ljava/util/Date;

    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->z(Ljava/util/Date;)V

    .line 139
    const-string v4, "end_time"

    .line 141
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    move-result-object v4

    .line 145
    invoke-static {v4}, Lcom/amap/api/col/s/d3;->l(Ljava/lang/String;)Ljava/util/Date;

    .line 148
    move-result-object v4

    .line 149
    invoke-virtual {v3, v4}, Lcom/amap/api/services/busline/BusLineItem;->A(Ljava/util/Date;)V

    .line 152
    const-string v4, "via_num"

    .line 154
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    move-result-object v4

    .line 158
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 161
    move-result v4

    .line 162
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/RouteBusLineItem;->N(I)V

    .line 165
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->a0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v3, v2}, Lcom/amap/api/services/route/RouteBusLineItem;->O(Ljava/util/List;)V

    .line 172
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 177
    goto/16 :goto_0

    .line 179
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static Y(Ljava/lang/String;)J
    .locals 4

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    if-eqz p0, :cond_1

    .line 5
    const-string v2, ""

    .line 7
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 13
    const-string v2, "[]"

    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 25
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return-wide v0

    .line 27
    :catch_0
    move-exception p0

    .line 28
    const-string v2, "JSONHelper"

    .line 30
    const-string v3, "str2long"

    .line 32
    invoke-static {p0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    :cond_1
    :goto_0
    return-wide v0
.end method

.method private static Z(Lorg/json/JSONObject;)Lcom/amap/api/services/route/Doorway;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/route/Doorway;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/services/route/Doorway;-><init>()V

    .line 6
    const-string v1, "name"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/Doorway;->d(Ljava/lang/String;)V

    .line 15
    const-string v1, "location"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Lcom/amap/api/services/route/Doorway;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 24
    return-object v0
.end method

.method public static a(Ljava/lang/String;)Lcom/amap/api/services/route/BusRouteResult;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "transits"

    .line 3
    const-string v1, "route"

    .line 5
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 7
    invoke-direct {v2, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 16
    const/4 p0, 0x0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p0, Lcom/amap/api/services/route/BusRouteResult;

    .line 20
    invoke-direct {p0}, Lcom/amap/api/services/route/BusRouteResult;-><init>()V

    .line 23
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 26
    move-result-object v1

    .line 27
    if-nez v1, :cond_1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v2, "origin"

    .line 32
    invoke-static {v1, v2}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0, v2}, Lcom/amap/api/services/route/RouteResult;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 39
    const-string v2, "destination"

    .line 41
    invoke-static {v1, v2}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p0, v2}, Lcom/amap/api/services/route/RouteResult;->d(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 48
    const-string v2, "taxi_cost"

    .line 50
    invoke-static {v1, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 57
    move-result v2

    .line 58
    invoke-virtual {p0, v2}, Lcom/amap/api/services/route/BusRouteResult;->j(F)V

    .line 61
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_2

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 71
    move-result-object v0

    .line 72
    if-nez v0, :cond_3

    .line 74
    :goto_0
    return-object p0

    .line 75
    :cond_3
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->e(Lorg/json/JSONArray;)Ljava/util/List;

    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/BusRouteResult;->i(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    return-object p0

    .line 83
    :catch_0
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 85
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 87
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 90
    throw p0
.end method

.method private static a0(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/busline/BusStationItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "via_stops"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_3

    .line 25
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 31
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->c0(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    if-nez p0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "[]"

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 24
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    return-object v0
.end method

.method private static b0(Ljava/lang/String;)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    const-string v1, ""

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 12
    const-string v1, "[]"

    .line 14
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    const-string v1, "0"

    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v1, "1"

    .line 31
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_1

    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_1
    :goto_0
    return v0
.end method

.method public static c(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/core/c;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;,
            Ljava/lang/NumberFormatException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "cities"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 26
    move-result v2

    .line 27
    if-ge v1, v2, :cond_3

    .line 29
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_2

    .line 35
    const-string v3, "name"

    .line 37
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    const-string v4, "citycode"

    .line 43
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object v4

    .line 47
    const-string v5, "adcode"

    .line 49
    invoke-static {v2, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    move-result-object v5

    .line 53
    const-string v6, "num"

    .line 55
    invoke-static {v2, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 62
    move-result v2

    .line 63
    new-instance v6, Lcom/amap/api/services/core/c;

    .line 65
    invoke-direct {v6, v3, v4, v5, v2}, Lcom/amap/api/services/core/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 68
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static c0(Lorg/json/JSONObject;)Lcom/amap/api/services/busline/BusStationItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/busline/BusStationItem;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/services/busline/BusStationItem;-><init>()V

    .line 6
    const-string v1, "name"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->k(Ljava/lang/String;)V

    .line 15
    const-string v1, "id"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/amap/api/services/busline/BusStationItem;->j(Ljava/lang/String;)V

    .line 24
    const-string v1, "location"

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v0, p0}, Lcom/amap/api/services/busline/BusStationItem;->m(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 33
    return-object v0
.end method

.method public static d(Lorg/json/JSONObject;Z)Ljava/util/ArrayList;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Z)",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/nearby/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "datas"

    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_4

    .line 9
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto/16 :goto_3

    .line 17
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    move v3, v2

    .line 28
    :goto_0
    if-ge v3, v1, :cond_3

    .line 30
    invoke-virtual {p0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 33
    move-result-object v4

    .line 34
    const-string v5, "userid"

    .line 36
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v5

    .line 40
    const-string v6, "location"

    .line 42
    invoke-static {v4, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object v6

    .line 46
    if-eqz v6, :cond_1

    .line 48
    const-string v7, ","

    .line 50
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 53
    move-result-object v6

    .line 54
    array-length v7, v6

    .line 55
    const/4 v8, 0x2

    .line 56
    if-ne v7, v8, :cond_1

    .line 58
    aget-object v7, v6, v2

    .line 60
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->W(Ljava/lang/String;)D

    .line 63
    move-result-wide v7

    .line 64
    const/4 v9, 0x1

    .line 65
    aget-object v6, v6, v9

    .line 67
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->W(Ljava/lang/String;)D

    .line 70
    move-result-wide v9

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const-wide/16 v7, 0x0

    .line 74
    move-wide v9, v7

    .line 75
    :goto_1
    const-string v6, "distance"

    .line 77
    invoke-static {v4, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    move-result-object v6

    .line 81
    const-string v11, "updatetime"

    .line 83
    invoke-static {v4, v11}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    move-result-object v4

    .line 87
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 90
    move-result-wide v11

    .line 91
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 94
    move-result v4

    .line 95
    new-instance v6, Lcom/amap/api/services/core/LatLonPoint;

    .line 97
    invoke-direct {v6, v9, v10, v7, v8}, Lcom/amap/api/services/core/LatLonPoint;-><init>(DD)V

    .line 100
    new-instance v7, Lcom/amap/api/services/nearby/a;

    .line 102
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 105
    invoke-virtual {v7, v5}, Lcom/amap/api/services/nearby/a;->j(Ljava/lang/String;)V

    .line 108
    invoke-virtual {v7, v11, v12}, Lcom/amap/api/services/nearby/a;->i(J)V

    .line 111
    invoke-virtual {v7, v6}, Lcom/amap/api/services/nearby/a;->h(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 114
    if-eqz p1, :cond_2

    .line 116
    invoke-virtual {v7, v4}, Lcom/amap/api/services/nearby/a;->g(I)V

    .line 119
    goto :goto_2

    .line 120
    :cond_2
    invoke-virtual {v7, v4}, Lcom/amap/api/services/nearby/a;->f(I)V

    .line 123
    :goto_2
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    add-int/lit8 v3, v3, 0x1

    .line 128
    goto :goto_0

    .line 129
    :cond_3
    return-object v0

    .line 130
    :cond_4
    :goto_3
    new-instance p0, Ljava/util/ArrayList;

    .line 132
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 135
    return-object p0
.end method

.method private static d0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RailwayStationItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/route/RailwayStationItem;

    .line 3
    invoke-direct {v0}, Lcom/amap/api/services/route/RailwayStationItem;-><init>()V

    .line 6
    const-string v1, "id"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->j(Ljava/lang/String;)V

    .line 15
    const-string v1, "name"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->l(Ljava/lang/String;)V

    .line 24
    const-string v1, "location"

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->k(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 33
    const-string v1, "adcode"

    .line 35
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->i(Ljava/lang/String;)V

    .line 42
    const-string v1, "time"

    .line 44
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->m(Ljava/lang/String;)V

    .line 51
    const-string v1, "start"

    .line 53
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->b0(Ljava/lang/String;)Z

    .line 60
    move-result v1

    .line 61
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->p(Z)V

    .line 64
    const-string v1, "end"

    .line 66
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->b0(Ljava/lang/String;)Z

    .line 73
    move-result v1

    .line 74
    invoke-virtual {v0, v1}, Lcom/amap/api/services/route/RailwayStationItem;->o(Z)V

    .line 77
    const-string v1, "wait"

    .line 79
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 86
    move-result p0

    .line 87
    invoke-virtual {v0, p0}, Lcom/amap/api/services/route/RailwayStationItem;->n(F)V

    .line 90
    return-object v0
.end method

.method private static e(Lorg/json/JSONArray;)Ljava/util/List;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/BusPath;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto/16 :goto_6

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 16
    move-result v4

    .line 17
    if-ge v3, v4, :cond_f

    .line 19
    new-instance v4, Lcom/amap/api/services/route/BusPath;

    .line 21
    invoke-direct {v4}, Lcom/amap/api/services/route/BusPath;-><init>()V

    .line 24
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 27
    move-result-object v5

    .line 28
    if-eqz v5, :cond_e

    .line 30
    const-string v6, "cost"

    .line 32
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object v6

    .line 36
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 39
    move-result v6

    .line 40
    invoke-virtual {v4, v6}, Lcom/amap/api/services/route/BusPath;->m(F)V

    .line 43
    const-string v6, "duration"

    .line 45
    invoke-static {v5, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object v7

    .line 49
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 52
    move-result-wide v7

    .line 53
    invoke-virtual {v4, v7, v8}, Lcom/amap/api/services/route/Path;->e(J)V

    .line 56
    const-string v7, "nightflag"

    .line 58
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object v7

    .line 62
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->b0(Ljava/lang/String;)Z

    .line 65
    move-result v7

    .line 66
    invoke-virtual {v4, v7}, Lcom/amap/api/services/route/BusPath;->n(Z)V

    .line 69
    const-string v7, "walking_distance"

    .line 71
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v7

    .line 75
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 78
    move-result v7

    .line 79
    invoke-virtual {v4, v7}, Lcom/amap/api/services/route/BusPath;->p(F)V

    .line 82
    const-string v7, "distance"

    .line 84
    invoke-static {v5, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v8

    .line 88
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 91
    move-result v8

    .line 92
    invoke-virtual {v4, v8}, Lcom/amap/api/services/route/Path;->d(F)V

    .line 95
    const-string v8, "segments"

    .line 97
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 100
    move-result-object v5

    .line 101
    if-eqz v5, :cond_e

    .line 103
    new-instance v8, Ljava/util/ArrayList;

    .line 105
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 108
    const/4 v9, 0x0

    .line 109
    move v10, v9

    .line 110
    const/4 v11, 0x0

    .line 111
    :goto_1
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 114
    move-result v12

    .line 115
    if-ge v11, v12, :cond_d

    .line 117
    invoke-virtual {v5, v11}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 120
    move-result-object v12

    .line 121
    if-eqz v12, :cond_c

    .line 123
    new-instance v13, Lcom/amap/api/services/route/BusStep;

    .line 125
    invoke-direct {v13}, Lcom/amap/api/services/route/BusStep;-><init>()V

    .line 128
    const-string v14, "walking"

    .line 130
    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 133
    move-result-object v14

    .line 134
    if-eqz v14, :cond_1

    .line 136
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->V(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 139
    move-result-object v14

    .line 140
    invoke-virtual {v13, v14}, Lcom/amap/api/services/route/BusStep;->n(Lcom/amap/api/services/route/RouteBusWalkItem;)V

    .line 143
    :cond_1
    const-string v14, "bus"

    .line 145
    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 148
    move-result-object v14

    .line 149
    if-eqz v14, :cond_2

    .line 151
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->X(Lorg/json/JSONObject;)Ljava/util/List;

    .line 154
    move-result-object v14

    .line 155
    invoke-virtual {v13, v14}, Lcom/amap/api/services/route/BusStep;->i(Ljava/util/List;)V

    .line 158
    :cond_2
    const-string v14, "entrance"

    .line 160
    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 163
    move-result-object v14

    .line 164
    if-eqz v14, :cond_3

    .line 166
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->Z(Lorg/json/JSONObject;)Lcom/amap/api/services/route/Doorway;

    .line 169
    move-result-object v14

    .line 170
    invoke-virtual {v13, v14}, Lcom/amap/api/services/route/BusStep;->j(Lcom/amap/api/services/route/Doorway;)V

    .line 173
    :cond_3
    const-string v14, "exit"

    .line 175
    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_4

    .line 181
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->Z(Lorg/json/JSONObject;)Lcom/amap/api/services/route/Doorway;

    .line 184
    move-result-object v14

    .line 185
    invoke-virtual {v13, v14}, Lcom/amap/api/services/route/BusStep;->k(Lcom/amap/api/services/route/Doorway;)V

    .line 188
    :cond_4
    const-string v14, "railway"

    .line 190
    invoke-virtual {v12, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 193
    move-result-object v14

    .line 194
    if-eqz v14, :cond_7

    .line 196
    const-string v15, "id"

    .line 198
    invoke-virtual {v14, v15}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 201
    move-result v16

    .line 202
    if-eqz v16, :cond_6

    .line 204
    const-string v2, "name"

    .line 206
    invoke-virtual {v14, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 209
    move-result v17

    .line 210
    if-nez v17, :cond_5

    .line 212
    goto :goto_2

    .line 213
    :cond_5
    new-instance v0, Lcom/amap/api/services/route/RouteRailwayItem;

    .line 215
    invoke-direct {v0}, Lcom/amap/api/services/route/RouteRailwayItem;-><init>()V

    .line 218
    invoke-static {v14, v15}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    move-result-object v15

    .line 222
    invoke-virtual {v0, v15}, Lcom/amap/api/services/route/Railway;->c(Ljava/lang/String;)V

    .line 225
    invoke-static {v14, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 228
    move-result-object v2

    .line 229
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/Railway;->d(Ljava/lang/String;)V

    .line 232
    const-string v2, "time"

    .line 234
    invoke-static {v14, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->s(Ljava/lang/String;)V

    .line 241
    const-string v2, "trip"

    .line 243
    invoke-static {v14, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->t(Ljava/lang/String;)V

    .line 250
    invoke-static {v14, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    move-result-object v2

    .line 254
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 257
    move-result v2

    .line 258
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->q(F)V

    .line 261
    const-string v2, "type"

    .line 263
    invoke-static {v14, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->u(Ljava/lang/String;)V

    .line 270
    const-string v2, "departure_stop"

    .line 272
    invoke-virtual {v14, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 275
    move-result-object v2

    .line 276
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->d0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RailwayStationItem;

    .line 279
    move-result-object v2

    .line 280
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->p(Lcom/amap/api/services/route/RailwayStationItem;)V

    .line 283
    const-string v2, "arrival_stop"

    .line 285
    invoke-virtual {v14, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 288
    move-result-object v2

    .line 289
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->d0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RailwayStationItem;

    .line 292
    move-result-object v2

    .line 293
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->o(Lcom/amap/api/services/route/RailwayStationItem;)V

    .line 296
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->e0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->v(Ljava/util/List;)V

    .line 303
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->f0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->n(Ljava/util/List;)V

    .line 310
    invoke-static {v14}, Lcom/amap/api/col/s/k3;->g0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 313
    move-result-object v2

    .line 314
    invoke-virtual {v0, v2}, Lcom/amap/api/services/route/RouteRailwayItem;->r(Ljava/util/List;)V

    .line 317
    goto :goto_3

    .line 318
    :cond_6
    :goto_2
    const/4 v0, 0x0

    .line 319
    :goto_3
    invoke-virtual {v13, v0}, Lcom/amap/api/services/route/BusStep;->l(Lcom/amap/api/services/route/RouteRailwayItem;)V

    .line 322
    :cond_7
    const-string v0, "taxi"

    .line 324
    invoke-virtual {v12, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 327
    move-result-object v0

    .line 328
    if-eqz v0, :cond_8

    .line 330
    new-instance v2, Lcom/amap/api/services/route/TaxiItem;

    .line 332
    invoke-direct {v2}, Lcom/amap/api/services/route/TaxiItem;-><init>()V

    .line 335
    const-string v12, "origin"

    .line 337
    invoke-static {v0, v12}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 340
    move-result-object v12

    .line 341
    invoke-virtual {v2, v12}, Lcom/amap/api/services/route/TaxiItem;->j(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 344
    const-string v12, "destination"

    .line 346
    invoke-static {v0, v12}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 349
    move-result-object v12

    .line 350
    invoke-virtual {v2, v12}, Lcom/amap/api/services/route/TaxiItem;->g(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 353
    invoke-static {v0, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 356
    move-result-object v12

    .line 357
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 360
    move-result v12

    .line 361
    invoke-virtual {v2, v12}, Lcom/amap/api/services/route/TaxiItem;->h(F)V

    .line 364
    invoke-static {v0, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 367
    move-result-object v12

    .line 368
    invoke-static {v12}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 371
    move-result v12

    .line 372
    invoke-virtual {v2, v12}, Lcom/amap/api/services/route/TaxiItem;->i(F)V

    .line 375
    const-string v12, "sname"

    .line 377
    invoke-static {v0, v12}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 380
    move-result-object v12

    .line 381
    invoke-virtual {v2, v12}, Lcom/amap/api/services/route/TaxiItem;->k(Ljava/lang/String;)V

    .line 384
    const-string v12, "tname"

    .line 386
    invoke-static {v0, v12}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 389
    move-result-object v0

    .line 390
    invoke-virtual {v2, v0}, Lcom/amap/api/services/route/TaxiItem;->l(Ljava/lang/String;)V

    .line 393
    invoke-virtual {v13, v2}, Lcom/amap/api/services/route/BusStep;->m(Lcom/amap/api/services/route/TaxiItem;)V

    .line 396
    :cond_8
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->g()Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 399
    move-result-object v0

    .line 400
    if-eqz v0, :cond_9

    .line 402
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->g()Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 405
    move-result-object v0

    .line 406
    invoke-virtual {v0}, Lcom/amap/api/services/route/WalkPath;->g()Ljava/util/List;

    .line 409
    move-result-object v0

    .line 410
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 413
    move-result v0

    .line 414
    if-nez v0, :cond_a

    .line 416
    :cond_9
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->b()Ljava/util/List;

    .line 419
    move-result-object v0

    .line 420
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 423
    move-result v0

    .line 424
    if-nez v0, :cond_a

    .line 426
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->e()Lcom/amap/api/services/route/RouteRailwayItem;

    .line 429
    move-result-object v0

    .line 430
    if-nez v0, :cond_a

    .line 432
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->f()Lcom/amap/api/services/route/TaxiItem;

    .line 435
    move-result-object v0

    .line 436
    if-nez v0, :cond_a

    .line 438
    const/4 v13, 0x0

    .line 439
    :cond_a
    if-eqz v13, :cond_c

    .line 441
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 444
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->g()Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 447
    move-result-object v0

    .line 448
    if-eqz v0, :cond_b

    .line 450
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->g()Lcom/amap/api/services/route/RouteBusWalkItem;

    .line 453
    move-result-object v0

    .line 454
    invoke-virtual {v0}, Lcom/amap/api/services/route/Path;->a()F

    .line 457
    move-result v0

    .line 458
    add-float/2addr v10, v0

    .line 459
    :cond_b
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->b()Ljava/util/List;

    .line 462
    move-result-object v0

    .line 463
    if-eqz v0, :cond_c

    .line 465
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->b()Ljava/util/List;

    .line 468
    move-result-object v0

    .line 469
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 472
    move-result v0

    .line 473
    if-lez v0, :cond_c

    .line 475
    invoke-virtual {v13}, Lcom/amap/api/services/route/BusStep;->b()Ljava/util/List;

    .line 478
    move-result-object v0

    .line 479
    const/4 v2, 0x0

    .line 480
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 483
    move-result-object v0

    .line 484
    check-cast v0, Lcom/amap/api/services/route/RouteBusLineItem;

    .line 486
    invoke-virtual {v0}, Lcom/amap/api/services/busline/BusLineItem;->j()F

    .line 489
    move-result v0

    .line 490
    add-float/2addr v0, v9

    .line 491
    move v9, v0

    .line 492
    goto :goto_4

    .line 493
    :cond_c
    const/4 v2, 0x0

    .line 494
    :goto_4
    add-int/lit8 v11, v11, 0x1

    .line 496
    move-object/from16 v0, p0

    .line 498
    goto/16 :goto_1

    .line 500
    :cond_d
    const/4 v2, 0x0

    .line 501
    invoke-virtual {v4, v8}, Lcom/amap/api/services/route/BusPath;->o(Ljava/util/List;)V

    .line 504
    invoke-virtual {v4, v9}, Lcom/amap/api/services/route/BusPath;->l(F)V

    .line 507
    invoke-virtual {v4, v10}, Lcom/amap/api/services/route/BusPath;->p(F)V

    .line 510
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 513
    goto :goto_5

    .line 514
    :cond_e
    const/4 v2, 0x0

    .line 515
    :goto_5
    add-int/lit8 v3, v3, 0x1

    .line 517
    move-object/from16 v0, p0

    .line 519
    goto/16 :goto_0

    .line 521
    :cond_f
    :goto_6
    return-object v1
.end method

.method private static e0(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/RailwayStationItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "via_stops"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_3

    .line 25
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 31
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->d0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RailwayStationItem;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static f(Lcom/amap/api/services/route/DriveStep;Lorg/json/JSONObject;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "tmcs"

    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    new-instance v2, Lcom/amap/api/services/route/TMC;

    .line 24
    invoke-direct {v2}, Lcom/amap/api/services/route/TMC;-><init>()V

    .line 27
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 33
    const-string v4, "distance"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 42
    move-result v4

    .line 43
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/TMC;->d(I)V

    .line 46
    const-string v4, "status"

    .line 48
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/TMC;->f(Ljava/lang/String;)V

    .line 55
    const-string v4, "polyline"

    .line 57
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v2, v3}, Lcom/amap/api/services/route/TMC;->e(Ljava/util/List;)V

    .line 64
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/DriveStep;->w(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    return-void

    .line 74
    :catch_0
    move-exception p0

    .line 75
    const-string p1, "JSONHelper"

    .line 77
    const-string v0, "parseTMCs"

    .line 79
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 84
    const-string p1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 86
    invoke-direct {p0, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 89
    throw p0
.end method

.method private static f0(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/Railway;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "alters"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_3

    .line 25
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 31
    new-instance v3, Lcom/amap/api/services/route/Railway;

    .line 33
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 36
    const-string v4, "id"

    .line 38
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/Railway;->c(Ljava/lang/String;)V

    .line 45
    const-string v4, "name"

    .line 47
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v3, v2}, Lcom/amap/api/services/route/Railway;->d(Ljava/lang/String;)V

    .line 54
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static g(Lcom/amap/api/services/route/Path;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amap/api/services/route/Path;",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/WalkStep;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/amap/api/services/route/Path;->c()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p1

    .line 16
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/amap/api/services/route/WalkStep;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Lcom/amap/api/services/route/WalkStep;->g()Ljava/util/List;

    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-virtual {v1}, Lcom/amap/api/services/route/WalkStep;->g()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/Path;->f(Ljava/util/List;)V

    .line 47
    return-void
.end method

.method private static g0(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/RailwaySpace;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "spaces"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 22
    move-result v2

    .line 23
    if-ge v1, v2, :cond_3

    .line 25
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_2

    .line 31
    const-string v3, "code"

    .line 33
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    move-result-object v3

    .line 37
    const-string v4, "cost"

    .line 39
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 46
    move-result v2

    .line 47
    new-instance v4, Lcom/amap/api/services/route/RailwaySpace;

    .line 49
    invoke-direct {v4, v3, v2}, Lcom/amap/api/services/route/RailwaySpace;-><init>(Ljava/lang/String;F)V

    .line 52
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static h(Lcom/amap/api/services/route/RouteSearchCity;Lorg/json/JSONObject;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "districts"

    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_1

    .line 21
    invoke-virtual {p0, v1}, Lcom/amap/api/services/route/RouteSearchCity;->h(Ljava/util/List;)V

    .line 24
    return-void

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 29
    move-result v2

    .line 30
    if-ge v0, v2, :cond_3

    .line 32
    new-instance v2, Lcom/amap/api/services/route/District;

    .line 34
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 37
    invoke-virtual {p1, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 40
    move-result-object v3

    .line 41
    if-eqz v3, :cond_2

    .line 43
    const-string v4, "name"

    .line 45
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/District;->d(Ljava/lang/String;)V

    .line 52
    const-string v4, "adcode"

    .line 54
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v3}, Lcom/amap/api/services/route/District;->c(Ljava/lang/String;)V

    .line 61
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-virtual {p0, v1}, Lcom/amap/api/services/route/RouteSearchCity;->h(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    return-void

    .line 71
    :catch_0
    move-exception p0

    .line 72
    const-string p1, "JSONHelper"

    .line 74
    const-string v0, "parseCrossDistricts"

    .line 76
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 81
    const-string p1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 83
    invoke-direct {p0, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 86
    throw p0
.end method

.method private static h0(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lcom/amap/api/services/poisearch/Photo;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "photos"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 21
    move-result-object p0

    .line 22
    const/4 v1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 26
    move-result v2

    .line 27
    if-ge v1, v2, :cond_2

    .line 29
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 32
    move-result-object v2

    .line 33
    new-instance v3, Lcom/amap/api/services/poisearch/Photo;

    .line 35
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 38
    const-string v4, "title"

    .line 40
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lcom/amap/api/services/poisearch/Photo;->c(Ljava/lang/String;)V

    .line 47
    const-string v4, "url"

    .line 49
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v3, v2}, Lcom/amap/api/services/poisearch/Photo;->d(Ljava/lang/String;)V

    .line 56
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    add-int/lit8 v1, v1, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_1
    return-object v0
.end method

.method private static i(Lcom/amap/api/services/route/TruckStep;Lorg/json/JSONObject;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "cities"

    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    new-instance v2, Lcom/amap/api/services/route/RouteSearchCity;

    .line 24
    invoke-direct {v2}, Lcom/amap/api/services/route/RouteSearchCity;-><init>()V

    .line 27
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 33
    const-string v4, "name"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->d(Ljava/lang/String;)V

    .line 42
    const-string v4, "citycode"

    .line 44
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->e(Ljava/lang/String;)V

    .line 51
    const-string v4, "adcode"

    .line 53
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->f(Ljava/lang/String;)V

    .line 60
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->h(Lcom/amap/api/services/route/RouteSearchCity;Lorg/json/JSONObject;)V

    .line 63
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/TruckStep;->v(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    return-void

    .line 73
    :catch_0
    move-exception p0

    .line 74
    const-string p1, "JSONHelper"

    .line 76
    const-string v0, "parseCrossCity"

    .line 78
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 83
    const-string p1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 85
    invoke-direct {p0, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p0
.end method

.method private static i0(Lorg/json/JSONObject;)Lcom/amap/api/services/routepoisearch/RoutePOIItem;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/amap/api/services/routepoisearch/RoutePOIItem;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "id"

    .line 8
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/amap/api/services/routepoisearch/RoutePOIItem;->h(Ljava/lang/String;)V

    .line 15
    const-string v1, "name"

    .line 17
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/amap/api/services/routepoisearch/RoutePOIItem;->j(Ljava/lang/String;)V

    .line 24
    const-string v1, "location"

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/amap/api/services/routepoisearch/RoutePOIItem;->i(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 33
    const-string v1, "distance"

    .line 35
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/amap/api/services/routepoisearch/RoutePOIItem;->f(F)V

    .line 46
    const-string v1, "duration"

    .line 48
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 55
    move-result p0

    .line 56
    invoke-virtual {v0, p0}, Lcom/amap/api/services/routepoisearch/RoutePOIItem;->g(F)V

    .line 59
    return-object v0
.end method

.method public static j(Lorg/json/JSONArray;Lcom/amap/api/services/geocoder/RegeocodeAddress;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 13
    new-instance v2, Lcom/amap/api/services/road/Crossroad;

    .line 15
    invoke-direct {v2}, Lcom/amap/api/services/road/Crossroad;-><init>()V

    .line 18
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const-string v4, "id"

    .line 26
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Road;->i(Ljava/lang/String;)V

    .line 33
    const-string v4, "direction"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Crossroad;->s(Ljava/lang/String;)V

    .line 42
    const-string v4, "distance"

    .line 44
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v4

    .line 48
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 51
    move-result v4

    .line 52
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Crossroad;->t(F)V

    .line 55
    const-string v4, "location"

    .line 57
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Road;->g(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 64
    const-string v4, "first_id"

    .line 66
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Crossroad;->u(Ljava/lang/String;)V

    .line 73
    const-string v4, "first_name"

    .line 75
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Crossroad;->v(Ljava/lang/String;)V

    .line 82
    const-string v4, "second_id"

    .line 84
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v2, v4}, Lcom/amap/api/services/road/Crossroad;->w(Ljava/lang/String;)V

    .line 91
    const-string v4, "second_name"

    .line 93
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v2, v3}, Lcom/amap/api/services/road/Crossroad;->x(Ljava/lang/String;)V

    .line 100
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 105
    goto :goto_0

    .line 106
    :cond_1
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->A(Ljava/util/List;)V

    .line 109
    return-void
.end method

.method private static j0(Lorg/json/JSONObject;)Lcom/amap/api/services/route/RidePath;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "steps"

    .line 3
    const-string v1, "duration"

    .line 5
    const-string v2, "distance"

    .line 7
    new-instance v3, Lcom/amap/api/services/route/RidePath;

    .line 9
    invoke-direct {v3}, Lcom/amap/api/services/route/RidePath;-><init>()V

    .line 12
    if-nez p0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_0
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object v4

    .line 19
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 22
    move-result v4

    .line 23
    invoke-virtual {v3, v4}, Lcom/amap/api/services/route/Path;->d(F)V

    .line 26
    invoke-static {p0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v4

    .line 30
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 33
    move-result-wide v4

    .line 34
    invoke-virtual {v3, v4, v5}, Lcom/amap/api/services/route/Path;->e(J)V

    .line 37
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_4

    .line 43
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 46
    move-result-object p0

    .line 47
    new-instance v0, Ljava/util/ArrayList;

    .line 49
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 52
    if-nez p0, :cond_1

    .line 54
    :goto_0
    const/4 p0, 0x0

    .line 55
    return-object p0

    .line 56
    :cond_1
    const/4 v4, 0x0

    .line 57
    :goto_1
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 60
    move-result v5

    .line 61
    if-ge v4, v5, :cond_3

    .line 63
    new-instance v5, Lcom/amap/api/services/route/RideStep;

    .line 65
    invoke-direct {v5}, Lcom/amap/api/services/route/RideStep;-><init>()V

    .line 68
    invoke-virtual {p0, v4}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 71
    move-result-object v6

    .line 72
    if-eqz v6, :cond_2

    .line 74
    const-string v7, "instruction"

    .line 76
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    move-result-object v7

    .line 80
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->m(Ljava/lang/String;)V

    .line 83
    const-string v7, "orientation"

    .line 85
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->n(Ljava/lang/String;)V

    .line 92
    const-string v7, "road"

    .line 94
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->p(Ljava/lang/String;)V

    .line 101
    invoke-static {v6, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    move-result-object v7

    .line 105
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 108
    move-result v7

    .line 109
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->k(F)V

    .line 112
    invoke-static {v6, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    move-result-object v7

    .line 116
    invoke-static {v7}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 119
    move-result v7

    .line 120
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->l(F)V

    .line 123
    const-string v7, "polyline"

    .line 125
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 128
    move-result-object v7

    .line 129
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->o(Ljava/util/List;)V

    .line 132
    const-string v7, "action"

    .line 134
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 137
    move-result-object v7

    .line 138
    invoke-virtual {v5, v7}, Lcom/amap/api/services/route/RideStep;->i(Ljava/lang/String;)V

    .line 141
    const-string v7, "assistant_action"

    .line 143
    invoke-static {v6, v7}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    move-result-object v6

    .line 147
    invoke-virtual {v5, v6}, Lcom/amap/api/services/route/RideStep;->j(Ljava/lang/String;)V

    .line 150
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 155
    goto :goto_1

    .line 156
    :cond_3
    invoke-virtual {v3, v0}, Lcom/amap/api/services/route/RidePath;->h(Ljava/util/List;)V

    .line 159
    invoke-static {v3, v0}, Lcom/amap/api/col/s/k3;->w(Lcom/amap/api/services/route/Path;Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    :cond_4
    return-object v3

    .line 163
    :catch_0
    move-exception p0

    .line 164
    const-string v0, "JSONHelper"

    .line 166
    const-string v1, "parseRidePath"

    .line 168
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 173
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 175
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 178
    throw p0
.end method

.method public static k(Lorg/json/JSONArray;Ljava/util/ArrayList;Lcom/amap/api/services/district/DistrictItem;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/district/DistrictItem;",
            ">;",
            "Lcom/amap/api/services/district/DistrictItem;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 9
    move-result v1

    .line 10
    if-ge v0, v1, :cond_3

    .line 12
    invoke-virtual {p0, v0}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_2

    .line 18
    new-instance v2, Lcom/amap/api/services/district/DistrictItem;

    .line 20
    invoke-direct {v2}, Lcom/amap/api/services/district/DistrictItem;-><init>()V

    .line 23
    const-string v3, "citycode"

    .line 25
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->j(Ljava/lang/String;)V

    .line 32
    const-string v3, "adcode"

    .line 34
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->h(Ljava/lang/String;)V

    .line 41
    const-string v3, "name"

    .line 43
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->m(Ljava/lang/String;)V

    .line 50
    const-string v3, "level"

    .line 52
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->l(Ljava/lang/String;)V

    .line 59
    const-string v3, "center"

    .line 61
    invoke-static {v1, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->i(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 68
    const-string v3, "polyline"

    .line 70
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_1

    .line 76
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    move-result-object v3

    .line 80
    if-eqz v3, :cond_1

    .line 82
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 85
    move-result v4

    .line 86
    if-lez v4, :cond_1

    .line 88
    const-string v4, "\\|"

    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v2, v3}, Lcom/amap/api/services/district/DistrictItem;->k([Ljava/lang/String;)V

    .line 97
    :cond_1
    const-string v3, "districts"

    .line 99
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 102
    move-result-object v1

    .line 103
    new-instance v3, Ljava/util/ArrayList;

    .line 105
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 108
    invoke-static {v1, v3, v2}, Lcom/amap/api/col/s/k3;->k(Lorg/json/JSONArray;Ljava/util/ArrayList;Lcom/amap/api/services/district/DistrictItem;)V

    .line 111
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 116
    goto :goto_0

    .line 117
    :cond_3
    if-eqz p2, :cond_4

    .line 119
    invoke-virtual {p2, p1}, Lcom/amap/api/services/district/DistrictItem;->n(Ljava/util/ArrayList;)V

    .line 122
    :cond_4
    :goto_1
    return-void
.end method

.method public static l(Lorg/json/JSONObject;Lcom/amap/api/services/geocoder/RegeocodeAddress;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "country"

    .line 3
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->y(Ljava/lang/String;)V

    .line 10
    const-string v0, "countrycode"

    .line 12
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->z(Ljava/lang/String;)V

    .line 19
    const-string v0, "province"

    .line 21
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->F(Ljava/lang/String;)V

    .line 28
    const-string v0, "city"

    .line 30
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->w(Ljava/lang/String;)V

    .line 37
    const-string v0, "citycode"

    .line 39
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->x(Ljava/lang/String;)V

    .line 46
    const-string v0, "adcode"

    .line 48
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->s(Ljava/lang/String;)V

    .line 55
    const-string v0, "district"

    .line 57
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->B(Ljava/lang/String;)V

    .line 64
    const-string v0, "township"

    .line 66
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->J(Ljava/lang/String;)V

    .line 73
    const-string v0, "neighborhood"

    .line 75
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 78
    move-result-object v0

    .line 79
    const-string v1, "name"

    .line 81
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->D(Ljava/lang/String;)V

    .line 88
    const-string v0, "building"

    .line 90
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->u(Ljava/lang/String;)V

    .line 101
    new-instance v0, Lcom/amap/api/services/geocoder/StreetNumber;

    .line 103
    invoke-direct {v0}, Lcom/amap/api/services/geocoder/StreetNumber;-><init>()V

    .line 106
    const-string v2, "streetNumber"

    .line 108
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 111
    move-result-object v2

    .line 112
    const-string v3, "street"

    .line 114
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v0, v3}, Lcom/amap/api/services/geocoder/StreetNumber;->j(Ljava/lang/String;)V

    .line 121
    const-string v3, "number"

    .line 123
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v0, v3}, Lcom/amap/api/services/geocoder/StreetNumber;->i(Ljava/lang/String;)V

    .line 130
    const-string v3, "location"

    .line 132
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v0, v4}, Lcom/amap/api/services/geocoder/StreetNumber;->h(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 139
    const-string v4, "direction"

    .line 141
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v0, v4}, Lcom/amap/api/services/geocoder/StreetNumber;->f(Ljava/lang/String;)V

    .line 148
    const-string v4, "distance"

    .line 150
    invoke-static {v2, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    move-result-object v2

    .line 154
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 157
    move-result v2

    .line 158
    invoke-virtual {v0, v2}, Lcom/amap/api/services/geocoder/StreetNumber;->g(F)V

    .line 161
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->H(Lcom/amap/api/services/geocoder/StreetNumber;)V

    .line 164
    new-instance v0, Ljava/util/ArrayList;

    .line 166
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 169
    const-string v2, "businessAreas"

    .line 171
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 174
    move-result-object v2

    .line 175
    if-eqz v2, :cond_2

    .line 177
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 180
    move-result v4

    .line 181
    if-nez v4, :cond_0

    .line 183
    goto :goto_1

    .line 184
    :cond_0
    const/4 v4, 0x0

    .line 185
    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 188
    move-result v5

    .line 189
    if-ge v4, v5, :cond_2

    .line 191
    new-instance v5, Lcom/amap/api/services/geocoder/BusinessArea;

    .line 193
    invoke-direct {v5}, Lcom/amap/api/services/geocoder/BusinessArea;-><init>()V

    .line 196
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 199
    move-result-object v6

    .line 200
    if-eqz v6, :cond_1

    .line 202
    invoke-static {v6, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 205
    move-result-object v7

    .line 206
    invoke-virtual {v5, v7}, Lcom/amap/api/services/geocoder/BusinessArea;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 209
    invoke-static {v6, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    move-result-object v6

    .line 213
    invoke-virtual {v5, v6}, Lcom/amap/api/services/geocoder/BusinessArea;->d(Ljava/lang/String;)V

    .line 216
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 219
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 221
    goto :goto_0

    .line 222
    :cond_2
    :goto_1
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->v(Ljava/util/List;)V

    .line 225
    const-string v0, "towncode"

    .line 227
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p1, p0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->I(Ljava/lang/String;)V

    .line 234
    invoke-virtual {p1}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->e()Ljava/lang/String;

    .line 237
    move-result-object p0

    .line 238
    if-eqz p0, :cond_3

    .line 240
    invoke-virtual {p1}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->e()Ljava/lang/String;

    .line 243
    move-result-object p0

    .line 244
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 247
    move-result p0

    .line 248
    if-gtz p0, :cond_4

    .line 250
    :cond_3
    invoke-virtual {p1}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->f()Ljava/lang/String;

    .line 253
    move-result-object p0

    .line 254
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->N(Ljava/lang/String;)Z

    .line 257
    move-result p0

    .line 258
    if-eqz p0, :cond_4

    .line 260
    invoke-virtual {p1}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->n()Ljava/lang/String;

    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {p1, p0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->w(Ljava/lang/String;)V

    .line 267
    :cond_4
    return-void
.end method

.method private static m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 11
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->R(Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    return-object v0
.end method

.method public static n(Ljava/lang/String;)Lcom/amap/api/services/route/DriveRouteResult;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 3
    const-string v2, "JSONHelper"

    .line 5
    const-string v0, "toll_distance"

    .line 7
    const-string v3, "tolls"

    .line 9
    const-string v4, "duration"

    .line 11
    const-string v5, "distance"

    .line 13
    const-string v6, "paths"

    .line 15
    const-string v7, "route"

    .line 17
    :try_start_0
    new-instance v8, Lorg/json/JSONObject;

    .line 19
    move-object/from16 v9, p0

    .line 21
    invoke-direct {v8, v9}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v8, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 27
    move-result v9

    .line 28
    if-nez v9, :cond_0

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v9, Lcom/amap/api/services/route/DriveRouteResult;

    .line 34
    invoke-direct {v9}, Lcom/amap/api/services/route/DriveRouteResult;-><init>()V

    .line 37
    invoke-virtual {v8, v7}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 40
    move-result-object v7

    .line 41
    if-nez v7, :cond_1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const-string v8, "origin"

    .line 46
    invoke-static {v7, v8}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 49
    move-result-object v8

    .line 50
    invoke-virtual {v9, v8}, Lcom/amap/api/services/route/RouteResult;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 53
    const-string v8, "destination"

    .line 55
    invoke-static {v7, v8}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v9, v8}, Lcom/amap/api/services/route/RouteResult;->d(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 62
    const-string v8, "taxi_cost"

    .line 64
    invoke-static {v7, v8}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    move-result-object v8

    .line 68
    invoke-static {v8}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 71
    move-result v8

    .line 72
    invoke-virtual {v9, v8}, Lcom/amap/api/services/route/DriveRouteResult;->j(F)V

    .line 75
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 78
    move-result v8

    .line 79
    if-nez v8, :cond_2

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {v7, v6}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 85
    move-result-object v6

    .line 86
    if-nez v6, :cond_3

    .line 88
    :goto_0
    return-object v9

    .line 89
    :cond_3
    new-instance v7, Ljava/util/ArrayList;

    .line 91
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 94
    const/4 v10, 0x0

    .line 95
    :goto_1
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 98
    move-result v11

    .line 99
    if-ge v10, v11, :cond_7

    .line 101
    new-instance v11, Lcom/amap/api/services/route/DrivePath;

    .line 103
    invoke-direct {v11}, Lcom/amap/api/services/route/DrivePath;-><init>()V

    .line 106
    invoke-virtual {v6, v10}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 109
    move-result-object v12

    .line 110
    if-eqz v12, :cond_6

    .line 112
    invoke-static {v12, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 115
    move-result-object v13

    .line 116
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 119
    move-result v13

    .line 120
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/Path;->d(F)V

    .line 123
    invoke-static {v12, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    move-result-object v13

    .line 127
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 130
    move-result-wide v13

    .line 131
    invoke-virtual {v11, v13, v14}, Lcom/amap/api/services/route/Path;->e(J)V

    .line 134
    const-string v13, "strategy"

    .line 136
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 139
    move-result-object v13

    .line 140
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->o(Ljava/lang/String;)V

    .line 143
    invoke-static {v12, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 146
    move-result-object v13

    .line 147
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 150
    move-result v13

    .line 151
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->q(F)V

    .line 154
    invoke-static {v12, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    move-result-object v13

    .line 158
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 161
    move-result v13

    .line 162
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->p(F)V

    .line 165
    const-string v13, "traffic_lights"

    .line 167
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 170
    move-result-object v13

    .line 171
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 174
    move-result v13

    .line 175
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->r(I)V

    .line 178
    const-string v13, "restriction"

    .line 180
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 183
    move-result-object v13

    .line 184
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 187
    move-result v13

    .line 188
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->m(I)V

    .line 191
    const-string v13, "steps"

    .line 193
    invoke-virtual {v12, v13}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 196
    move-result-object v12

    .line 197
    if-eqz v12, :cond_6

    .line 199
    new-instance v13, Ljava/util/ArrayList;

    .line 201
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 204
    const/4 v14, 0x0

    .line 205
    :goto_2
    invoke-virtual {v12}, Lorg/json/JSONArray;->length()I

    .line 208
    move-result v15

    .line 209
    if-ge v14, v15, :cond_5

    .line 211
    new-instance v15, Lcom/amap/api/services/route/DriveStep;

    .line 213
    invoke-direct {v15}, Lcom/amap/api/services/route/DriveStep;-><init>()V

    .line 216
    invoke-virtual {v12, v14}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 219
    move-result-object v8

    .line 220
    if-eqz v8, :cond_4

    .line 222
    move-object/from16 v16, v6

    .line 224
    const-string v6, "instruction"

    .line 226
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 229
    move-result-object v6

    .line 230
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->r(Ljava/lang/String;)V

    .line 233
    const-string v6, "orientation"

    .line 235
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    move-result-object v6

    .line 239
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->s(Ljava/lang/String;)V

    .line 242
    const-string v6, "road"

    .line 244
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 247
    move-result-object v6

    .line 248
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->u(Ljava/lang/String;)V

    .line 251
    invoke-static {v8, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 254
    move-result-object v6

    .line 255
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 258
    move-result v6

    .line 259
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->p(F)V

    .line 262
    invoke-static {v8, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 265
    move-result-object v6

    .line 266
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 269
    move-result v6

    .line 270
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->z(F)V

    .line 273
    invoke-static {v8, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 276
    move-result-object v6

    .line 277
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 280
    move-result v6

    .line 281
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->x(F)V

    .line 284
    const-string v6, "toll_road"

    .line 286
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 289
    move-result-object v6

    .line 290
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->y(Ljava/lang/String;)V

    .line 293
    invoke-static {v8, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 296
    move-result-object v6

    .line 297
    invoke-static {v6}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 300
    move-result v6

    .line 301
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->q(F)V

    .line 304
    const-string v6, "polyline"

    .line 306
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 309
    move-result-object v6

    .line 310
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->t(Ljava/util/List;)V

    .line 313
    const-string v6, "action"

    .line 315
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 318
    move-result-object v6

    .line 319
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->n(Ljava/lang/String;)V

    .line 322
    const-string v6, "assistant_action"

    .line 324
    invoke-static {v8, v6}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 327
    move-result-object v6

    .line 328
    invoke-virtual {v15, v6}, Lcom/amap/api/services/route/DriveStep;->o(Ljava/lang/String;)V

    .line 331
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->p(Lcom/amap/api/services/route/DriveStep;Lorg/json/JSONObject;)V

    .line 334
    invoke-static {v15, v8}, Lcom/amap/api/col/s/k3;->f(Lcom/amap/api/services/route/DriveStep;Lorg/json/JSONObject;)V

    .line 337
    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 340
    goto :goto_3

    .line 341
    :catchall_0
    move-exception v0

    .line 342
    goto :goto_5

    .line 343
    :catch_0
    move-exception v0

    .line 344
    goto :goto_6

    .line 345
    :cond_4
    move-object/from16 v16, v6

    .line 347
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 349
    move-object/from16 v6, v16

    .line 351
    goto/16 :goto_2

    .line 353
    :cond_5
    move-object/from16 v16, v6

    .line 355
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/DrivePath;->n(Ljava/util/List;)V

    .line 358
    invoke-static {v11, v13}, Lcom/amap/api/col/s/k3;->q(Lcom/amap/api/services/route/Path;Ljava/util/List;)V

    .line 361
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    goto :goto_4

    .line 365
    :cond_6
    move-object/from16 v16, v6

    .line 367
    :goto_4
    add-int/lit8 v10, v10, 0x1

    .line 369
    move-object/from16 v6, v16

    .line 371
    goto/16 :goto_1

    .line 373
    :cond_7
    invoke-virtual {v9, v7}, Lcom/amap/api/services/route/DriveRouteResult;->i(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 376
    return-object v9

    .line 377
    :goto_5
    const-string v3, "parseDriveRouteThrowable"

    .line 379
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 384
    invoke-direct {v0, v1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 387
    throw v0

    .line 388
    :goto_6
    const-string v3, "parseDriveRoute"

    .line 390
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 393
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 395
    invoke-direct {v0, v1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 398
    throw v0
.end method

.method public static o(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "keywords"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_1

    .line 22
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    return-object v0
.end method

.method private static p(Lcom/amap/api/services/route/DriveStep;Lorg/json/JSONObject;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "cities"

    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    new-instance v2, Lcom/amap/api/services/route/RouteSearchCity;

    .line 24
    invoke-direct {v2}, Lcom/amap/api/services/route/RouteSearchCity;-><init>()V

    .line 27
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 33
    const-string v4, "name"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->d(Ljava/lang/String;)V

    .line 42
    const-string v4, "citycode"

    .line 44
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->e(Ljava/lang/String;)V

    .line 51
    const-string v4, "adcode"

    .line 53
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/SearchCity;->f(Ljava/lang/String;)V

    .line 60
    invoke-static {v2, v3}, Lcom/amap/api/col/s/k3;->h(Lcom/amap/api/services/route/RouteSearchCity;Lorg/json/JSONObject;)V

    .line 63
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/DriveStep;->v(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    return-void

    .line 73
    :catch_0
    move-exception p0

    .line 74
    const-string p1, "JSONHelper"

    .line 76
    const-string v0, "parseCrossCity"

    .line 78
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 83
    const-string p1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 85
    invoke-direct {p0, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p0
.end method

.method private static q(Lcom/amap/api/services/route/Path;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amap/api/services/route/Path;",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/DriveStep;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/amap/api/services/route/Path;->c()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p1

    .line 16
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/amap/api/services/route/DriveStep;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Lcom/amap/api/services/route/DriveStep;->g()Ljava/util/List;

    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-virtual {v1}, Lcom/amap/api/services/route/DriveStep;->g()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/Path;->f(Ljava/util/List;)V

    .line 47
    return-void
.end method

.method private static r(Lcom/amap/api/services/route/TruckStep;Lorg/json/JSONObject;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const-string v1, "tmcs"

    .line 8
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 22
    new-instance v2, Lcom/amap/api/services/route/TMC;

    .line 24
    invoke-direct {v2}, Lcom/amap/api/services/route/TMC;-><init>()V

    .line 27
    invoke-virtual {p1, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 33
    const-string v4, "distance"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-static {v4}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 42
    move-result v4

    .line 43
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/TMC;->d(I)V

    .line 46
    const-string v4, "status"

    .line 48
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v2, v4}, Lcom/amap/api/services/route/TMC;->f(Ljava/lang/String;)V

    .line 55
    const-string v4, "polyline"

    .line 57
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v2, v3}, Lcom/amap/api/services/route/TMC;->e(Ljava/util/List;)V

    .line 64
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/TruckStep;->w(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    return-void

    .line 74
    :catch_0
    move-exception p0

    .line 75
    const-string p1, "JSONHelper"

    .line 77
    const-string v0, "parseTMCs"

    .line 79
    invoke-static {p0, p1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 84
    const-string p1, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 86
    invoke-direct {p0, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 89
    throw p0
.end method

.method public static s(Lorg/json/JSONArray;Lcom/amap/api/services/geocoder/RegeocodeAddress;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 13
    new-instance v2, Lcom/amap/api/services/geocoder/RegeocodeRoad;

    .line 15
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 18
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const-string v4, "id"

    .line 26
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/RegeocodeRoad;->h(Ljava/lang/String;)V

    .line 33
    const-string v4, "name"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/RegeocodeRoad;->j(Ljava/lang/String;)V

    .line 42
    const-string v4, "location"

    .line 44
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/RegeocodeRoad;->i(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 51
    const-string v4, "direction"

    .line 53
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/RegeocodeRoad;->f(Ljava/lang/String;)V

    .line 60
    const-string v4, "distance"

    .line 62
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object v3

    .line 66
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 69
    move-result v3

    .line 70
    invoke-virtual {v2, v3}, Lcom/amap/api/services/geocoder/RegeocodeRoad;->g(F)V

    .line 73
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->G(Ljava/util/List;)V

    .line 82
    return-void
.end method

.method public static t(Ljava/lang/String;)Lcom/amap/api/services/route/WalkRouteResult;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "steps"

    .line 3
    const-string v1, "duration"

    .line 5
    const-string v2, "distance"

    .line 7
    const-string v3, "paths"

    .line 9
    const-string v4, "route"

    .line 11
    :try_start_0
    new-instance v5, Lorg/json/JSONObject;

    .line 13
    invoke-direct {v5, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 22
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :cond_0
    new-instance p0, Lcom/amap/api/services/route/WalkRouteResult;

    .line 26
    invoke-direct {p0}, Lcom/amap/api/services/route/WalkRouteResult;-><init>()V

    .line 29
    invoke-virtual {v5, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 32
    move-result-object v4

    .line 33
    const-string v5, "origin"

    .line 35
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {p0, v5}, Lcom/amap/api/services/route/RouteResult;->c(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 42
    const-string v5, "destination"

    .line 44
    invoke-static {v4, v5}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {p0, v5}, Lcom/amap/api/services/route/RouteResult;->d(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 51
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 54
    move-result v5

    .line 55
    if-nez v5, :cond_1

    .line 57
    return-object p0

    .line 58
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 60
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 63
    invoke-virtual {v4, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 66
    move-result-object v3

    .line 67
    if-nez v3, :cond_2

    .line 69
    invoke-virtual {p0, v5}, Lcom/amap/api/services/route/WalkRouteResult;->g(Ljava/util/List;)V

    .line 72
    return-object p0

    .line 73
    :cond_2
    const/4 v4, 0x0

    .line 74
    move v6, v4

    .line 75
    :goto_0
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 78
    move-result v7

    .line 79
    if-ge v6, v7, :cond_7

    .line 81
    new-instance v7, Lcom/amap/api/services/route/WalkPath;

    .line 83
    invoke-direct {v7}, Lcom/amap/api/services/route/WalkPath;-><init>()V

    .line 86
    invoke-virtual {v3, v6}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 89
    move-result-object v8

    .line 90
    if-eqz v8, :cond_6

    .line 92
    invoke-static {v8, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v9

    .line 96
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 99
    move-result v9

    .line 100
    invoke-virtual {v7, v9}, Lcom/amap/api/services/route/Path;->d(F)V

    .line 103
    invoke-static {v8, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    move-result-object v9

    .line 107
    invoke-static {v9}, Lcom/amap/api/col/s/k3;->Y(Ljava/lang/String;)J

    .line 110
    move-result-wide v9

    .line 111
    invoke-virtual {v7, v9, v10}, Lcom/amap/api/services/route/Path;->e(J)V

    .line 114
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_5

    .line 120
    invoke-virtual {v8, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 123
    move-result-object v8

    .line 124
    new-instance v9, Ljava/util/ArrayList;

    .line 126
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 129
    if-eqz v8, :cond_6

    .line 131
    move v10, v4

    .line 132
    :goto_1
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 135
    move-result v11

    .line 136
    if-ge v10, v11, :cond_4

    .line 138
    new-instance v11, Lcom/amap/api/services/route/WalkStep;

    .line 140
    invoke-direct {v11}, Lcom/amap/api/services/route/WalkStep;-><init>()V

    .line 143
    invoke-virtual {v8, v10}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 146
    move-result-object v12

    .line 147
    if-eqz v12, :cond_3

    .line 149
    const-string v13, "instruction"

    .line 151
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    move-result-object v13

    .line 155
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->m(Ljava/lang/String;)V

    .line 158
    const-string v13, "orientation"

    .line 160
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    move-result-object v13

    .line 164
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->n(Ljava/lang/String;)V

    .line 167
    const-string v13, "road"

    .line 169
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    move-result-object v13

    .line 173
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->p(Ljava/lang/String;)V

    .line 176
    invoke-static {v12, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 179
    move-result-object v13

    .line 180
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 183
    move-result v13

    .line 184
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->k(F)V

    .line 187
    invoke-static {v12, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 190
    move-result-object v13

    .line 191
    invoke-static {v13}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 194
    move-result v13

    .line 195
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->l(F)V

    .line 198
    const-string v13, "polyline"

    .line 200
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 203
    move-result-object v13

    .line 204
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->o(Ljava/util/List;)V

    .line 207
    const-string v13, "action"

    .line 209
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    move-result-object v13

    .line 213
    invoke-virtual {v11, v13}, Lcom/amap/api/services/route/WalkStep;->i(Ljava/lang/String;)V

    .line 216
    const-string v13, "assistant_action"

    .line 218
    invoke-static {v12, v13}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    move-result-object v12

    .line 222
    invoke-virtual {v11, v12}, Lcom/amap/api/services/route/WalkStep;->j(Ljava/lang/String;)V

    .line 225
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 230
    goto :goto_1

    .line 231
    :cond_4
    invoke-virtual {v7, v9}, Lcom/amap/api/services/route/WalkPath;->h(Ljava/util/List;)V

    .line 234
    invoke-static {v7, v9}, Lcom/amap/api/col/s/k3;->g(Lcom/amap/api/services/route/Path;Ljava/util/List;)V

    .line 237
    :cond_5
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 242
    goto/16 :goto_0

    .line 244
    :cond_7
    invoke-virtual {p0, v5}, Lcom/amap/api/services/route/WalkRouteResult;->g(Ljava/util/List;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 247
    return-object p0

    .line 248
    :catch_0
    move-exception p0

    .line 249
    const-string v0, "JSONHelper"

    .line 251
    const-string v1, "parseWalkRoute"

    .line 253
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 256
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 258
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 260
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 263
    throw p0
.end method

.method public static u(Lorg/json/JSONObject;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/core/PoiItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    if-nez p0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const-string v1, "pois"

    .line 11
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_3

    .line 17
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 28
    move-result v2

    .line 29
    if-ge v1, v2, :cond_3

    .line 31
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_2

    .line 37
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->y(Lorg/json/JSONObject;)Lcom/amap/api/services/core/PoiItem;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    :goto_1
    return-object v0
.end method

.method private static v(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->P(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method private static w(Lcom/amap/api/services/route/Path;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amap/api/services/route/Path;",
            "Ljava/util/List<",
            "Lcom/amap/api/services/route/RideStep;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/amap/api/services/route/Path;->c()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p1

    .line 16
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 22
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/amap/api/services/route/RideStep;

    .line 28
    if-eqz v1, :cond_1

    .line 30
    invoke-virtual {v1}, Lcom/amap/api/services/route/RideStep;->g()Ljava/util/List;

    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    invoke-virtual {v1}, Lcom/amap/api/services/route/RideStep;->g()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-virtual {p0, v0}, Lcom/amap/api/services/route/Path;->f(Ljava/util/List;)V

    .line 47
    return-void
.end method

.method public static x(Lorg/json/JSONArray;Lcom/amap/api/services/geocoder/RegeocodeAddress;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 13
    new-instance v2, Lcom/amap/api/services/geocoder/AoiItem;

    .line 15
    invoke-direct {v2}, Lcom/amap/api/services/geocoder/AoiItem;-><init>()V

    .line 18
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const-string v4, "id"

    .line 26
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/AoiItem;->h(Ljava/lang/String;)V

    .line 33
    const-string v4, "name"

    .line 35
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/AoiItem;->j(Ljava/lang/String;)V

    .line 42
    const-string v4, "adcode"

    .line 44
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/AoiItem;->f(Ljava/lang/String;)V

    .line 51
    const-string v4, "location"

    .line 53
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v2, v4}, Lcom/amap/api/services/geocoder/AoiItem;->i(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 60
    const-string v4, "area"

    .line 62
    invoke-static {v3, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object v3

    .line 66
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->U(Ljava/lang/String;)F

    .line 69
    move-result v3

    .line 70
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v2, v3}, Lcom/amap/api/services/geocoder/AoiItem;->g(Ljava/lang/Float;)V

    .line 77
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-virtual {p1, v0}, Lcom/amap/api/services/geocoder/RegeocodeAddress;->t(Ljava/util/List;)V

    .line 86
    return-void
.end method

.method public static y(Lorg/json/JSONObject;)Lcom/amap/api/services/core/PoiItem;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "parseBasePoi"

    .line 3
    const-string v1, "JSONHelper"

    .line 5
    const-string v2, "id"

    .line 7
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object v2

    .line 11
    const-string v3, "location"

    .line 13
    invoke-static {p0, v3}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 16
    move-result-object v3

    .line 17
    const-string v4, "name"

    .line 19
    invoke-static {p0, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object v4

    .line 23
    const-string v5, "address"

    .line 25
    invoke-static {p0, v5}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    move-result-object v5

    .line 29
    new-instance v6, Lcom/amap/api/services/core/PoiItem;

    .line 31
    invoke-direct {v6, v2, v3, v4, v5}, Lcom/amap/api/services/core/PoiItem;-><init>(Ljava/lang/String;Lcom/amap/api/services/core/LatLonPoint;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    const-string v2, "adcode"

    .line 36
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->C(Ljava/lang/String;)V

    .line 43
    const-string v2, "pname"

    .line 45
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->U(Ljava/lang/String;)V

    .line 52
    const-string v2, "cityname"

    .line 54
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->G(Ljava/lang/String;)V

    .line 61
    const-string v2, "adname"

    .line 63
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->D(Ljava/lang/String;)V

    .line 70
    const-string v2, "citycode"

    .line 72
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->F(Ljava/lang/String;)V

    .line 79
    const-string v2, "pcode"

    .line 81
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->T(Ljava/lang/String;)V

    .line 88
    const-string v2, "direction"

    .line 90
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->H(Ljava/lang/String;)V

    .line 97
    const-string v2, "distance"

    .line 99
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_0

    .line 105
    invoke-static {p0, v2}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2}, Lcom/amap/api/col/s/k3;->D(Ljava/lang/String;)Z

    .line 112
    move-result v3

    .line 113
    if-nez v3, :cond_0

    .line 115
    :try_start_0
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 118
    move-result v2

    .line 119
    float-to-int v2, v2

    .line 120
    invoke-virtual {v6, v2}, Lcom/amap/api/services/core/PoiItem;->I(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    goto :goto_2

    .line 124
    :catch_0
    move-exception v2

    .line 125
    goto :goto_0

    .line 126
    :catch_1
    move-exception v2

    .line 127
    goto :goto_1

    .line 128
    :goto_0
    invoke-static {v2, v1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    goto :goto_2

    .line 132
    :goto_1
    invoke-static {v2, v1, v0}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    :cond_0
    :goto_2
    const-string v0, "tel"

    .line 137
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->X(Ljava/lang/String;)V

    .line 144
    const-string v0, "type"

    .line 146
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->Z(Ljava/lang/String;)V

    .line 153
    const-string v0, "entr_location"

    .line 155
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->K(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 162
    const-string v0, "exit_location"

    .line 164
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->m(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/amap/api/services/core/LatLonPoint;

    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->L(Lcom/amap/api/services/core/LatLonPoint;)V

    .line 171
    const-string v0, "website"

    .line 173
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->a0(Ljava/lang/String;)V

    .line 180
    const-string v0, "postcode"

    .line 182
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->S(Ljava/lang/String;)V

    .line 189
    const-string v0, "business_area"

    .line 191
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    move-result-object v0

    .line 195
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->D(Ljava/lang/String;)Z

    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_1

    .line 201
    const-string v0, "businessarea"

    .line 203
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    move-result-object v0

    .line 207
    :cond_1
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->E(Ljava/lang/String;)V

    .line 210
    const-string v0, "email"

    .line 212
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->J(Ljava/lang/String;)V

    .line 219
    const-string v0, "indoor_map"

    .line 221
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 224
    move-result-object v0

    .line 225
    const/4 v1, 0x0

    .line 226
    const-string v2, ""

    .line 228
    if-eqz v0, :cond_3

    .line 230
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    move-result v3

    .line 234
    if-nez v3, :cond_3

    .line 236
    const-string v3, "0"

    .line 238
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_2

    .line 244
    goto :goto_3

    .line 245
    :cond_2
    const/4 v0, 0x1

    .line 246
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->N(Z)V

    .line 249
    goto :goto_4

    .line 250
    :cond_3
    :goto_3
    invoke-virtual {v6, v1}, Lcom/amap/api/services/core/PoiItem;->N(Z)V

    .line 253
    :goto_4
    const-string v0, "parking_type"

    .line 255
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 258
    move-result-object v0

    .line 259
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->O(Ljava/lang/String;)V

    .line 262
    new-instance v0, Ljava/util/ArrayList;

    .line 264
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 267
    const-string v3, "children"

    .line 269
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 272
    move-result v4

    .line 273
    if-eqz v4, :cond_6

    .line 275
    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 278
    move-result-object v3

    .line 279
    if-eqz v3, :cond_5

    .line 281
    move v4, v1

    .line 282
    :goto_5
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 285
    move-result v5

    .line 286
    if-ge v4, v5, :cond_5

    .line 288
    invoke-virtual {v3, v4}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 291
    move-result-object v5

    .line 292
    if-eqz v5, :cond_4

    .line 294
    invoke-static {v5}, Lcom/amap/api/col/s/k3;->K(Lorg/json/JSONObject;)Lcom/amap/api/services/poisearch/SubPoiItem;

    .line 297
    move-result-object v5

    .line 298
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 303
    goto :goto_5

    .line 304
    :cond_5
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->W(Ljava/util/List;)V

    .line 307
    :cond_6
    const-string v0, "indoor_data"

    .line 309
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 312
    move-result v3

    .line 313
    if-eqz v3, :cond_7

    .line 315
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 318
    move-result-object v0

    .line 319
    if-eqz v0, :cond_7

    .line 321
    const-string v3, "cpid"

    .line 323
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_7

    .line 329
    const-string v4, "floor"

    .line 331
    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 334
    move-result v5

    .line 335
    if-eqz v5, :cond_7

    .line 337
    invoke-static {v0, v3}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 340
    move-result-object v1

    .line 341
    invoke-static {v0, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 344
    move-result-object v3

    .line 345
    invoke-static {v3}, Lcom/amap/api/col/s/k3;->S(Ljava/lang/String;)I

    .line 348
    move-result v3

    .line 349
    const-string v4, "truefloor"

    .line 351
    invoke-static {v0, v4}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 354
    move-result-object v0

    .line 355
    goto :goto_6

    .line 356
    :cond_7
    move v3, v1

    .line 357
    move-object v0, v2

    .line 358
    move-object v1, v0

    .line 359
    :goto_6
    new-instance v4, Lcom/amap/api/services/poisearch/IndoorData;

    .line 361
    invoke-direct {v4, v1, v3, v0}, Lcom/amap/api/services/poisearch/IndoorData;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 364
    invoke-virtual {v6, v4}, Lcom/amap/api/services/core/PoiItem;->M(Lcom/amap/api/services/poisearch/IndoorData;)V

    .line 367
    const-string v0, "biz_ext"

    .line 369
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 372
    move-result v1

    .line 373
    if-eqz v1, :cond_8

    .line 375
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 378
    move-result-object v0

    .line 379
    if-eqz v0, :cond_8

    .line 381
    const-string v1, "open_time"

    .line 383
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    move-result-object v2

    .line 387
    const-string v1, "rating"

    .line 389
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 392
    move-result-object v0

    .line 393
    goto :goto_7

    .line 394
    :cond_8
    move-object v0, v2

    .line 395
    :goto_7
    new-instance v1, Lcom/amap/api/services/poisearch/PoiItemExtension;

    .line 397
    invoke-direct {v1, v2, v0}, Lcom/amap/api/services/poisearch/PoiItemExtension;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 400
    invoke-virtual {v6, v1}, Lcom/amap/api/services/core/PoiItem;->R(Lcom/amap/api/services/poisearch/PoiItemExtension;)V

    .line 403
    const-string v0, "typecode"

    .line 405
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 408
    move-result-object v0

    .line 409
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->Y(Ljava/lang/String;)V

    .line 412
    const-string v0, "shopid"

    .line 414
    invoke-static {p0, v0}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 417
    move-result-object v0

    .line 418
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->V(Ljava/lang/String;)V

    .line 421
    const-string v0, "deep_info"

    .line 423
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 426
    move-result-object v0

    .line 427
    invoke-static {v0}, Lcom/amap/api/col/s/k3;->h0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 430
    move-result-object v0

    .line 431
    move-object v1, v0

    .line 432
    check-cast v1, Ljava/util/ArrayList;

    .line 434
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 437
    move-result v1

    .line 438
    if-nez v1, :cond_9

    .line 440
    invoke-static {p0}, Lcom/amap/api/col/s/k3;->h0(Lorg/json/JSONObject;)Ljava/util/List;

    .line 443
    move-result-object v0

    .line 444
    :cond_9
    invoke-virtual {v6, v0}, Lcom/amap/api/services/core/PoiItem;->P(Ljava/util/List;)V

    .line 447
    return-object v6
.end method

.method public static z(Ljava/lang/String;)Lcom/amap/api/services/weather/LocalWeatherLive;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "lives"

    .line 3
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 5
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 14
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Lcom/amap/api/services/weather/LocalWeatherLive;

    .line 18
    invoke-direct {p0}, Lcom/amap/api/services/weather/LocalWeatherLive;-><init>()V

    .line 21
    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_3

    .line 27
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 30
    move-result v1

    .line 31
    if-gtz v1, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v1, 0x0

    .line 35
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_2

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string v1, "adcode"

    .line 44
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->j(Ljava/lang/String;)V

    .line 51
    const-string v1, "province"

    .line 53
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->m(Ljava/lang/String;)V

    .line 60
    const-string v1, "city"

    .line 62
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->k(Ljava/lang/String;)V

    .line 69
    const-string v1, "weather"

    .line 71
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->p(Ljava/lang/String;)V

    .line 78
    const-string v1, "temperature"

    .line 80
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->o(Ljava/lang/String;)V

    .line 87
    const-string v1, "winddirection"

    .line 89
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->q(Ljava/lang/String;)V

    .line 96
    const-string v1, "windpower"

    .line 98
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->r(Ljava/lang/String;)V

    .line 105
    const-string v1, "humidity"

    .line 107
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {p0, v1}, Lcom/amap/api/services/weather/LocalWeatherLive;->l(Ljava/lang/String;)V

    .line 114
    const-string v1, "reporttime"

    .line 116
    invoke-static {v0, v1}, Lcom/amap/api/col/s/k3;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p0, v0}, Lcom/amap/api/services/weather/LocalWeatherLive;->n(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    :cond_3
    :goto_0
    return-object p0

    .line 124
    :catch_0
    move-exception p0

    .line 125
    const-string v0, "JSONHelper"

    .line 127
    const-string v1, "WeatherForecastResult"

    .line 129
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 134
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 136
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p0
.end method
