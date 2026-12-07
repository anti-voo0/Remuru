.class public final Lcom/amap/api/col/s/d3;
.super Ljava/lang/Object;
.source "CoreUtil.java"


# direct methods
.method public static a(D)D
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/text/DecimalFormat;

    .line 3
    new-instance v1, Ljava/text/DecimalFormatSymbols;

    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormatSymbols;-><init>(Ljava/util/Locale;)V

    .line 10
    const-string v2, "0.000000"

    .line 12
    invoke-direct {v0, v2, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;Ljava/text/DecimalFormatSymbols;)V

    .line 15
    invoke-virtual {v0, p0, p1}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 22
    move-result-wide p0

    .line 23
    return-wide p0
.end method

.method public static b(Lcom/amap/api/services/core/LatLonPoint;Lcom/amap/api/services/core/LatLonPoint;)F
    .locals 21

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    if-eqz p0, :cond_1

    .line 8
    if-nez p1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 14
    move-result-wide v5

    .line 15
    invoke-virtual/range {p0 .. p0}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 18
    move-result-wide v7

    .line 19
    invoke-virtual/range {p1 .. p1}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 22
    move-result-wide v9

    .line 23
    invoke-virtual/range {p1 .. p1}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 26
    move-result-wide v11

    .line 27
    const-wide v13, 0x3f91df46a2529d37L    # 0.01745329251994329

    .line 32
    mul-double/2addr v5, v13

    .line 33
    mul-double/2addr v7, v13

    .line 34
    mul-double/2addr v9, v13

    .line 35
    mul-double/2addr v11, v13

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 39
    move-result-wide v13

    .line 40
    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    .line 43
    move-result-wide v15

    .line 44
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 47
    move-result-wide v5

    .line 48
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 51
    move-result-wide v7

    .line 52
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 55
    move-result-wide v17

    .line 56
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 59
    move-result-wide v19

    .line 60
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    .line 63
    move-result-wide v9

    .line 64
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 67
    move-result-wide v11

    .line 68
    mul-double/2addr v5, v7

    .line 69
    mul-double/2addr v7, v13

    .line 70
    new-array v13, v0, [D

    .line 72
    aput-wide v5, v13, v3

    .line 74
    aput-wide v7, v13, v2

    .line 76
    aput-wide v15, v13, v1

    .line 78
    mul-double/2addr v9, v11

    .line 79
    mul-double v11, v11, v17

    .line 81
    new-array v0, v0, [D

    .line 83
    aput-wide v9, v0, v3

    .line 85
    aput-wide v11, v0, v2

    .line 87
    aput-wide v19, v0, v1

    .line 89
    aget-wide v5, v13, v3

    .line 91
    aget-wide v7, v0, v3

    .line 93
    sub-double/2addr v5, v7

    .line 94
    mul-double/2addr v5, v5

    .line 95
    aget-wide v7, v13, v2

    .line 97
    aget-wide v2, v0, v2

    .line 99
    sub-double/2addr v7, v2

    .line 100
    mul-double/2addr v7, v7

    .line 101
    add-double/2addr v7, v5

    .line 102
    aget-wide v2, v13, v1

    .line 104
    aget-wide v5, v0, v1

    .line 106
    sub-double/2addr v2, v5

    .line 107
    mul-double/2addr v2, v2

    .line 108
    add-double/2addr v2, v7

    .line 109
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 112
    move-result-wide v0

    .line 113
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 115
    div-double/2addr v0, v2

    .line 116
    invoke-static {v0, v1}, Ljava/lang/Math;->asin(D)D

    .line 119
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    const-wide v2, 0x41684dae328e2ad1L    # 1.27420015798544E7

    .line 125
    mul-double/2addr v0, v2

    .line 126
    double-to-float v0, v0

    .line 127
    return v0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 132
    :cond_1
    :goto_0
    return v4
.end method

.method public static c(Lcom/amap/api/services/core/LatLonPoint;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, ""

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 17
    move-result-wide v2

    .line 18
    invoke-static {v2, v3}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 21
    move-result-wide v2

    .line 22
    new-instance p0, Ljava/lang/StringBuilder;

    .line 24
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 30
    const-string v0, ","

    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public static d(Ljava/util/Date;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 3
    const-string v1, "HH:mm"

    .line 5
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 8
    if-eqz p0, :cond_0

    .line 10
    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    const-string p0, ""

    .line 17
    return-object p0
.end method

.method public static e(Ljava/util/List;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ";"

    .line 3
    invoke-static {p0, v0}, Lcom/amap/api/col/s/d3;->f(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static f(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/amap/api/services/core/LatLonPoint;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const-string p0, ""

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_2

    .line 18
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/amap/api/services/core/LatLonPoint;

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->c()D

    .line 29
    move-result-wide v3

    .line 30
    invoke-static {v3, v4}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {v2}, Lcom/amap/api/services/core/LatLonPoint;->b()D

    .line 37
    move-result-wide v5

    .line 38
    invoke-static {v5, v6}, Lcom/amap/api/col/s/d3;->a(D)D

    .line 41
    move-result-wide v5

    .line 42
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuffer;->append(D)Ljava/lang/StringBuffer;

    .line 45
    const-string v2, ","

    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuffer;->append(D)Ljava/lang/StringBuffer;

    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 62
    move-result p0

    .line 63
    add-int/lit8 p0, p0, -0x1

    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->deleteCharAt(I)Ljava/lang/StringBuffer;

    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method private static g(ILjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;,
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_4

    .line 3
    const/16 v0, 0x55f0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq p0, v0, :cond_3

    .line 8
    const/16 v0, 0x7dc8

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/16 v0, 0x7dc9

    .line 14
    if-eq p0, v0, :cond_1

    .line 16
    packed-switch p0, :pswitch_data_0

    .line 19
    packed-switch p0, :pswitch_data_1

    .line 22
    packed-switch p0, :pswitch_data_2

    .line 25
    packed-switch p0, :pswitch_data_3

    .line 28
    packed-switch p0, :pswitch_data_4

    .line 31
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 37
    if-lez p0, :cond_0

    .line 39
    new-instance v0, Lcom/amap/api/services/core/AMapException;

    .line 41
    invoke-direct {v0, p1, v1, p1, p0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 44
    throw v0

    .line 45
    :cond_0
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 47
    invoke-direct {p0, p1, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 50
    throw p0

    .line 51
    :pswitch_0
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 53
    const-string v0, "\u670d\u52a1\u5668\u7ef4\u62a4\u4e2d"

    .line 55
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 58
    throw p0

    .line 59
    :pswitch_1
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 61
    const-string v0, "ID\u4e0d\u5b58\u5728"

    .line 63
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 66
    throw p0

    .line 67
    :pswitch_2
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 69
    const-string v0, "key\u5bf9\u5e94\u7684tableID\u4e0d\u5b58\u5728"

    .line 71
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 74
    throw p0

    .line 75
    :pswitch_3
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 77
    const-string v0, "\u8bfb\u53d6\u670d\u52a1\u7ed3\u679c\u8d85\u65f6"

    .line 79
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 82
    throw p0

    .line 83
    :pswitch_4
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 85
    const-string v0, "\u670d\u52a1\u7aef\u8bf7\u6c42\u94fe\u63a5\u8d85\u65f6"

    .line 87
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 90
    throw p0

    .line 91
    :pswitch_5
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 93
    const-string v0, "\u5f15\u64ce\u8fd4\u56de\u6570\u636e\u5f02\u5e38"

    .line 95
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 98
    throw p0

    .line 99
    :pswitch_6
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 101
    const-string v0, "\u8bf7\u6c42\u670d\u52a1\u54cd\u5e94\u9519\u8bef"

    .line 103
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    throw p0

    .line 107
    :pswitch_7
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 109
    const-string v0, "\u8d77\u70b9\u7ec8\u70b9\u8ddd\u79bb\u8fc7\u957f"

    .line 111
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 114
    throw p0

    .line 115
    :pswitch_8
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 117
    const-string v0, "\u8def\u7ebf\u8ba1\u7b97\u5931\u8d25\uff0c\u901a\u5e38\u662f\u7531\u4e8e\u9053\u8def\u8fde\u901a\u5173\u7cfb\u5bfc\u81f4"

    .line 119
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 122
    throw p0

    .line 123
    :pswitch_9
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 125
    const-string v0, "\u89c4\u5212\u70b9\uff08\u8d77\u70b9\u3001\u7ec8\u70b9\u3001\u9014\u7ecf\u70b9\uff09\u9644\u8fd1\u641c\u4e0d\u5230\u8def"

    .line 127
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 130
    throw p0

    .line 131
    :pswitch_a
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 133
    const-string v0, "\u89c4\u5212\u70b9\uff08\u5305\u62ec\u8d77\u70b9\u3001\u7ec8\u70b9\u3001\u9014\u7ecf\u70b9\uff09\u4e0d\u5728\u4e2d\u56fd\u9646\u5730\u8303\u56f4\u5185"

    .line 135
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 138
    throw p0

    .line 139
    :pswitch_b
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 141
    const-string v0, "\u5176\u4ed6\u672a\u77e5\u9519\u8bef"

    .line 143
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 146
    throw p0

    .line 147
    :pswitch_c
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 149
    const-string v0, "\u8bf7\u6c42\u534f\u8bae\u975e\u6cd5"

    .line 151
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 154
    throw p0

    .line 155
    :pswitch_d
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 157
    const-string v0, "\u7f3a\u5c11\u5fc5\u586b\u53c2\u6570"

    .line 159
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 162
    throw p0

    .line 163
    :pswitch_e
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 165
    const-string v0, "\u8bf7\u6c42\u53c2\u6570\u975e\u6cd5"

    .line 167
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 170
    throw p0

    .line 171
    :pswitch_f
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 173
    const-string v0, "\u5f00\u53d1\u8005\u5220\u9664\u4e86key\uff0ckey\u88ab\u5220\u9664\u540e\u65e0\u6cd5\u6b63\u5e38\u4f7f\u7528"

    .line 175
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 178
    throw p0

    .line 179
    :pswitch_10
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 181
    const-string v0, "\u6743\u9650\u4e0d\u8db3\uff0c\u670d\u52a1\u8bf7\u6c42\u88ab\u62d2\u7edd"

    .line 183
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 186
    throw p0

    .line 187
    :pswitch_11
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 189
    const-string v0, "\u670d\u52a1\u4e0d\u652f\u6301https\u8bf7\u6c42"

    .line 191
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 194
    throw p0

    .line 195
    :pswitch_12
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 197
    const-string v0, "IP\u8bbf\u95ee\u8d85\u9650"

    .line 199
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 202
    throw p0

    .line 203
    :pswitch_13
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 205
    const-string v0, "\u8bf7\u6c42key\u4e0e\u7ed1\u5b9a\u5e73\u53f0\u4e0d\u7b26"

    .line 207
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 210
    throw p0

    .line 211
    :pswitch_14
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 213
    const-string v0, "\u7528\u6237MD5\u5b89\u5168\u7801\u672a\u901a\u8fc7"

    .line 215
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 218
    throw p0

    .line 219
    :pswitch_15
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 221
    const-string v0, "\u7528\u6237\u7b7e\u540d\u672a\u901a\u8fc7"

    .line 223
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 226
    throw p0

    .line 227
    :pswitch_16
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 229
    const-string v0, "\u7528\u6237\u57df\u540d\u65e0\u6548"

    .line 231
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 234
    throw p0

    .line 235
    :pswitch_17
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 237
    const-string v0, "\u7528\u6237IP\u65e0\u6548"

    .line 239
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 242
    throw p0

    .line 243
    :pswitch_18
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 245
    const-string v0, "\u7528\u6237\u8bbf\u95ee\u8fc7\u4e8e\u9891\u7e41"

    .line 247
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 250
    throw p0

    .line 251
    :pswitch_19
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 253
    const-string v0, "\u8bbf\u95ee\u5df2\u8d85\u51fa\u65e5\u8bbf\u95ee\u91cf"

    .line 255
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 258
    throw p0

    .line 259
    :pswitch_1a
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 261
    const-string v0, "\u8bf7\u6c42\u670d\u52a1\u4e0d\u5b58\u5728"

    .line 263
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 266
    throw p0

    .line 267
    :pswitch_1b
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 269
    const-string v0, "\u7528\u6237key\u4e0d\u6b63\u786e\u6216\u8fc7\u671f"

    .line 271
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 274
    throw p0

    .line 275
    :cond_1
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 277
    const-string v0, "App key\u672a\u5f00\u901a\u201c\u9644\u8fd1\u201d\u529f\u80fd,\u8bf7\u6ce8\u518c\u9644\u8fd1KEY"

    .line 279
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 282
    throw p0

    .line 283
    :cond_2
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 285
    const-string v0, "\u627e\u4e0d\u5230\u5bf9\u5e94\u7684userid\u4fe1\u606f,\u8bf7\u68c0\u67e5\u60a8\u63d0\u4f9b\u7684userid\u662f\u5426\u5b58\u5728"

    .line 287
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 290
    throw p0

    .line 291
    :cond_3
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 293
    const-string v0, "tableID\u683c\u5f0f\u4e0d\u6b63\u786e\u4e0d\u5b58\u5728"

    .line 295
    invoke-direct {p0, v0, v1, p1}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 298
    throw p0

    .line 299
    :cond_4
    :pswitch_1c
    return-void

    .line 16
    nop

    :pswitch_data_0
    .packed-switch 0x2710
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
    .end packed-switch

    .line 19
    :pswitch_data_1
    .packed-switch 0x4e20
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
    .end packed-switch

    .line 22
    :pswitch_data_2
    .packed-switch 0x5140
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
    .end packed-switch

    .line 25
    :pswitch_data_3
    .packed-switch 0x7530
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 28
    :pswitch_data_4
    .packed-switch 0x7d00
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-static {}, Lcom/amap/api/col/s/i1;->p()Lcom/amap/api/col/s/i1;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p0, p1, p2}, Lcom/amap/api/col/s/i1;->m(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 18
    return-void
.end method

.method public static i(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static j(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "0"

    .line 3
    const-string v1, "status"

    .line 5
    const-string v2, "errcode"

    .line 7
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 9
    invoke-direct {v3, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 18
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 21
    move-result p0

    .line 22
    const-string v0, "errmsg"

    .line 24
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0, v0}, Lcom/amap/api/col/s/d3;->g(ILjava/lang/String;)V

    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object p0

    .line 43
    const-string v1, "1"

    .line 45
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    const-string v2, "infocode"

    .line 58
    if-eqz v1, :cond_4

    .line 60
    :try_start_1
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 69
    const-string v0, "\u672a\u77e5\u9519\u8bef"

    .line 71
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 74
    throw p0

    .line 75
    :cond_4
    :goto_0
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 78
    move-result v1

    .line 79
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_5

    .line 85
    const-string p0, "info"

    .line 87
    invoke-virtual {v3, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object p0

    .line 91
    invoke-static {v1, p0}, Lcom/amap/api/col/s/d3;->g(ILjava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 94
    :cond_5
    :goto_1
    return-void

    .line 95
    :catch_0
    move-exception p0

    .line 96
    const-string v0, "CoreUtil"

    .line 98
    const-string v1, "paseAuthFailurJson"

    .line 100
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 105
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 107
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 110
    throw p0
.end method

.method public static k(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amap/api/services/core/AMapException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "infocode"

    .line 3
    const-string v1, "status"

    .line 5
    const-string v2, "errcode"

    .line 7
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 9
    invoke-direct {v3, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 18
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 21
    move-result p0

    .line 22
    const-string v0, "errmsg"

    .line 24
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p0, v0}, Lcom/amap/api/col/s/d3;->g(ILjava/lang/String;)V

    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v3, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_3

    .line 45
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_2

    .line 51
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 54
    move-result p0

    .line 55
    const-string v0, "info"

    .line 57
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    invoke-static {p0, v0}, Lcom/amap/api/col/s/d3;->g(ILjava/lang/String;)V

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 67
    const-string v0, "\u672a\u77e5\u9519\u8bef"

    .line 69
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 72
    throw p0

    .line 73
    :cond_3
    :goto_0
    const-string p0, "code"

    .line 75
    invoke-virtual {v3, p0}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 78
    move-result p0

    .line 79
    if-nez p0, :cond_4

    .line 81
    :goto_1
    return-void

    .line 82
    :cond_4
    const-string v0, "message"

    .line 84
    invoke-virtual {v3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v0

    .line 88
    const-string v1, "1"

    .line 90
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 101
    move-result p0

    .line 102
    new-instance v1, Lcom/amap/api/services/core/AMapException;

    .line 104
    const/4 v2, 0x2

    .line 105
    invoke-direct {v1, v0, v2, v0, p0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    .line 108
    throw v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    :catch_0
    move-exception p0

    .line 110
    const-string v0, "CoreUtil"

    .line 112
    const-string v1, "paseAuthFailurJson"

    .line 114
    invoke-static {p0, v0, v1}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    new-instance p0, Lcom/amap/api/services/core/AMapException;

    .line 119
    const-string v0, "\u534f\u8bae\u89e3\u6790\u9519\u8bef - ProtocolException"

    .line 121
    invoke-direct {p0, v0}, Lcom/amap/api/services/core/AMapException;-><init>(Ljava/lang/String;)V

    .line 124
    throw p0
.end method

.method public static l(Ljava/lang/String;)Ljava/util/Date;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, ""

    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 19
    const-string v2, "HHmm"

    .line 21
    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 24
    :try_start_0
    invoke-virtual {v1, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 27
    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    return-object p0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    const-string v1, "CoreUtil"

    .line 32
    const-string v2, "parseString2Time"

    .line 34
    invoke-static {p0, v1, v2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static m(Ljava/lang/String;)Ljava/util/Date;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, ""

    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Ljava/text/SimpleDateFormat;

    .line 19
    const-string v2, "HH:mm"

    .line 21
    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 24
    :try_start_0
    invoke-virtual {v1, p0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 27
    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    return-object p0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    const-string v1, "CoreUtil"

    .line 32
    const-string v2, "parseTime"

    .line 34
    invoke-static {p0, v1, v2}, Lcom/amap/api/col/s/d3;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    :cond_1
    :goto_0
    return-object v0
.end method
