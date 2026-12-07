.class public Lcom/qiniu/android/common/g;
.super Ljava/lang/Object;
.source "ZoneInfo.java"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/common/g$a;
    }
.end annotation


# static fields
.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field private static m:I = 0x258


# instance fields
.field public final a:I

.field public final b:Z

.field public final c:Z

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/lang/String;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lorg/json/JSONObject;

.field private final j:Ljava/util/Date;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "sdkDefaultIOHost"

    sput-object v0, Lcom/qiniu/android/common/g;->k:Ljava/lang/String;

    const-string v0, "unknown"

    sput-object v0, Lcom/qiniu/android/common/g;->l:Ljava/lang/String;

    .line 1
    return-void
.end method

.method private constructor <init>(IZZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Date;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZZ",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Date;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/qiniu/android/common/g;->a:I

    .line 6
    iput-boolean p2, p0, Lcom/qiniu/android/common/g;->b:Z

    .line 8
    iput-boolean p3, p0, Lcom/qiniu/android/common/g;->c:Z

    .line 10
    iput-object p4, p0, Lcom/qiniu/android/common/g;->g:Ljava/lang/String;

    .line 12
    iput-object p6, p0, Lcom/qiniu/android/common/g;->d:Ljava/util/List;

    .line 14
    iput-object p5, p0, Lcom/qiniu/android/common/g;->e:Ljava/util/List;

    .line 16
    iput-object p7, p0, Lcom/qiniu/android/common/g;->f:Ljava/util/List;

    .line 18
    if-eqz p8, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p8, Ljava/util/Date;

    .line 23
    invoke-direct {p8}, Ljava/util/Date;-><init>()V

    .line 26
    :goto_0
    iput-object p8, p0, Lcom/qiniu/android/common/g;->j:Ljava/util/Date;

    .line 28
    new-instance p1, Ljava/util/ArrayList;

    .line 30
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    if-eqz p5, :cond_1

    .line 35
    invoke-virtual {p1, p5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 38
    :cond_1
    if-eqz p6, :cond_2

    .line 40
    invoke-virtual {p1, p6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 43
    :cond_2
    if-eqz p7, :cond_3

    .line 45
    invoke-virtual {p1, p7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 48
    :cond_3
    iput-object p1, p0, Lcom/qiniu/android/common/g;->h:Ljava/util/List;

    .line 50
    return-void
.end method

.method public static a(Lorg/json/JSONObject;)Lcom/qiniu/android/common/g;
    .locals 15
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
    const-string v1, "ttl"

    .line 7
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 10
    move-result v3

    .line 11
    const-string v1, "timestamp"

    .line 13
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 16
    move-result v2

    .line 17
    int-to-long v4, v2

    .line 18
    const-wide/16 v6, 0x64

    .line 20
    cmp-long v2, v4, v6

    .line 22
    if-gez v2, :cond_1

    .line 24
    invoke-static {}, Lcom/qiniu/android/utils/z;->b()J

    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {p0, v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :try_start_0
    const-string v2, "features"

    .line 34
    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 37
    move-result-object v2

    .line 38
    const-string v6, "http3"

    .line 40
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 43
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    const-string v7, "enabled"

    .line 46
    if-eqz v6, :cond_2

    .line 48
    :try_start_1
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 51
    move-result v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 52
    goto :goto_0

    .line 53
    :catch_0
    move v6, v1

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move v6, v1

    .line 56
    :goto_0
    :try_start_2
    const-string v8, "ipv6"

    .line 58
    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_3

    .line 64
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 67
    move-result v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 68
    goto :goto_2

    .line 69
    :catch_1
    :cond_3
    :goto_1
    move v2, v1

    .line 70
    :goto_2
    const-string v7, "region"

    .line 72
    const-string v8, "unknown"

    .line 74
    invoke-virtual {p0, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    move-result-object v7

    .line 78
    const-string v8, "up"

    .line 80
    invoke-virtual {p0, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 83
    move-result-object v8

    .line 84
    if-nez v8, :cond_4

    .line 86
    return-object v0

    .line 87
    :cond_4
    move-object v9, v8

    .line 88
    new-instance v8, Ljava/util/ArrayList;

    .line 90
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 93
    const-string v10, "domains"

    .line 95
    invoke-virtual {v9, v10}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 98
    move-result-object v10

    .line 99
    if-eqz v10, :cond_6

    .line 101
    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    .line 104
    move-result v11

    .line 105
    if-lez v11, :cond_6

    .line 107
    move v11, v1

    .line 108
    :goto_3
    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    .line 111
    move-result v12

    .line 112
    if-ge v11, v12, :cond_6

    .line 114
    invoke-virtual {v10, v11}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 117
    move-result-object v12

    .line 118
    invoke-static {v12}, Lcom/qiniu/android/utils/w;->d(Ljava/lang/String;)Z

    .line 121
    move-result v13

    .line 122
    if-nez v13, :cond_5

    .line 124
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 127
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 129
    goto :goto_3

    .line 130
    :cond_6
    move-wide v10, v4

    .line 131
    move v4, v6

    .line 132
    move-object v6, v7

    .line 133
    new-instance v7, Ljava/util/ArrayList;

    .line 135
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 138
    const-string v5, "acc_domains"

    .line 140
    invoke-virtual {v9, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 143
    move-result-object v5

    .line 144
    if-eqz v5, :cond_8

    .line 146
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 149
    move-result v12

    .line 150
    if-lez v12, :cond_8

    .line 152
    move v12, v1

    .line 153
    :goto_4
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 156
    move-result v13

    .line 157
    if-ge v12, v13, :cond_8

    .line 159
    invoke-virtual {v5, v12}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 162
    move-result-object v13

    .line 163
    invoke-static {v13}, Lcom/qiniu/android/utils/w;->d(Ljava/lang/String;)Z

    .line 166
    move-result v14

    .line 167
    if-nez v14, :cond_7

    .line 169
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    :cond_7
    add-int/lit8 v12, v12, 0x1

    .line 174
    goto :goto_4

    .line 175
    :cond_8
    move-object v5, v9

    .line 176
    new-instance v9, Ljava/util/ArrayList;

    .line 178
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 181
    const-string v12, "old"

    .line 183
    invoke-virtual {v5, v12}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 186
    move-result-object v5

    .line 187
    if-eqz v5, :cond_a

    .line 189
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 192
    move-result v12

    .line 193
    if-lez v12, :cond_a

    .line 195
    :goto_5
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    .line 198
    move-result v12

    .line 199
    if-ge v1, v12, :cond_a

    .line 201
    invoke-virtual {v5, v1}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 204
    move-result-object v12

    .line 205
    invoke-static {v12}, Lcom/qiniu/android/utils/w;->d(Ljava/lang/String;)Z

    .line 208
    move-result v13

    .line 209
    if-nez v13, :cond_9

    .line 211
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 216
    goto :goto_5

    .line 217
    :cond_a
    invoke-static {v7}, Lcom/qiniu/android/utils/o;->a(Ljava/util/List;)Z

    .line 220
    move-result v1

    .line 221
    if-eqz v1, :cond_b

    .line 223
    invoke-static {v8}, Lcom/qiniu/android/utils/o;->a(Ljava/util/List;)Z

    .line 226
    move-result v1

    .line 227
    if-eqz v1, :cond_b

    .line 229
    return-object v0

    .line 230
    :cond_b
    move-wide v0, v10

    .line 231
    new-instance v10, Ljava/util/Date;

    .line 233
    const-wide/16 v11, 0x3e8

    .line 235
    mul-long/2addr v0, v11

    .line 236
    invoke-direct {v10, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 239
    move v5, v2

    .line 240
    new-instance v2, Lcom/qiniu/android/common/g;

    .line 242
    invoke-direct/range {v2 .. v10}, Lcom/qiniu/android/common/g;-><init>(IZZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Date;)V

    .line 245
    iput-object p0, v2, Lcom/qiniu/android/common/g;->i:Lorg/json/JSONObject;

    .line 247
    return-object v2
.end method

.method public static b(Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/qiniu/android/common/g;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p0, v0, p1}, Lcom/qiniu/android/common/g;->d(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static c(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/qiniu/android/common/g;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p0, p1, p2}, Lcom/qiniu/android/common/g;->d(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static d(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/qiniu/android/common/g;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    if-nez p1, :cond_0

    .line 6
    return-object v0

    .line 7
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 12
    if-eqz p0, :cond_1

    .line 14
    new-instance v2, Lorg/json/JSONArray;

    .line 16
    invoke-direct {v2, p0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 19
    const-string p0, "acc_domains"

    .line 21
    invoke-virtual {v1, p0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :cond_1
    if-eqz p1, :cond_2

    .line 26
    new-instance p0, Lorg/json/JSONArray;

    .line 28
    invoke-direct {p0, p1}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 31
    const-string p1, "domains"

    .line 33
    invoke-virtual {v1, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    :cond_2
    if-eqz p2, :cond_3

    .line 38
    new-instance p0, Lorg/json/JSONArray;

    .line 40
    invoke-direct {p0, p2}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 43
    const-string p1, "old"

    .line 45
    invoke-virtual {v1, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    :cond_3
    new-instance p0, Lorg/json/JSONObject;

    .line 50
    invoke-direct {p0, v1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 53
    if-nez p3, :cond_4

    .line 55
    const-string p3, "unknown"

    .line 57
    :cond_4
    new-instance p1, Ljava/util/HashMap;

    .line 59
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 62
    const p2, 0x15180

    .line 65
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    move-result-object p2

    .line 69
    const-string v1, "ttl"

    .line 71
    invoke-virtual {p1, v1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    const-string p2, "region"

    .line 76
    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    const-string p2, "up"

    .line 81
    invoke-virtual {p1, p2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    new-instance p0, Lorg/json/JSONObject;

    .line 86
    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 89
    :try_start_0
    invoke-static {p0}, Lcom/qiniu/android/common/g;->a(Lorg/json/JSONObject;)Lcom/qiniu/android/common/g;

    .line 92
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    return-object p0

    .line 94
    :catch_0
    return-object v0
.end method


# virtual methods
.method protected clone()Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/android/common/g;

    .line 3
    iget v1, p0, Lcom/qiniu/android/common/g;->a:I

    .line 5
    iget-boolean v2, p0, Lcom/qiniu/android/common/g;->b:Z

    .line 7
    iget-boolean v3, p0, Lcom/qiniu/android/common/g;->c:Z

    .line 9
    iget-object v4, p0, Lcom/qiniu/android/common/g;->g:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Lcom/qiniu/android/common/g;->e:Ljava/util/List;

    .line 13
    iget-object v6, p0, Lcom/qiniu/android/common/g;->d:Ljava/util/List;

    .line 15
    iget-object v7, p0, Lcom/qiniu/android/common/g;->f:Ljava/util/List;

    .line 17
    iget-object v8, p0, Lcom/qiniu/android/common/g;->j:Ljava/util/Date;

    .line 19
    invoke-direct/range {v0 .. v8}, Lcom/qiniu/android/common/g;-><init>(IZZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Date;)V

    .line 22
    iget-object v1, p0, Lcom/qiniu/android/common/g;->i:Lorg/json/JSONObject;

    .line 24
    iput-object v1, v0, Lcom/qiniu/android/common/g;->i:Lorg/json/JSONObject;

    .line 26
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/common/g;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/common/g;->j:Ljava/util/Date;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {}, Lcom/qiniu/android/utils/z;->b()J

    .line 10
    move-result-wide v2

    .line 11
    long-to-int v0, v2

    .line 12
    iget-object v2, p0, Lcom/qiniu/android/common/g;->j:Ljava/util/Date;

    .line 14
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 17
    move-result-wide v2

    .line 18
    long-to-double v2, v2

    .line 19
    const-wide v4, 0x3f50624dd2f1a9fcL    # 0.001

    .line 24
    mul-double/2addr v2, v4

    .line 25
    double-to-int v2, v2

    .line 26
    iget v3, p0, Lcom/qiniu/android/common/g;->a:I

    .line 28
    sub-int/2addr v0, v2

    .line 29
    if-le v3, v0, :cond_1

    .line 31
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    iget v1, p0, Lcom/qiniu/android/common/g;->a:I

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, "ttl"

    .line 14
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    const-string v1, "allHost"

    .line 19
    iget-object v2, p0, Lcom/qiniu/android/common/g;->h:Ljava/util/List;

    .line 21
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    new-instance v1, Lorg/json/JSONObject;

    .line 26
    invoke-direct {v1, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 29
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
