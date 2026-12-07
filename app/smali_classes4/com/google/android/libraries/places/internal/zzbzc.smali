.class public final Lcom/google/android/libraries/places/internal/zzbzc;
.super Lcom/google/android/libraries/places/internal/zzbmp;
.source "com.google.android.libraries.places:places@@5.0.0"


# annotations
.annotation build Lcom/google/common/annotations/e;
.end annotation


# instance fields
.field private final zza:Z

.field private final zzb:Lcom/google/android/libraries/places/internal/zzbom;


# direct methods
.method public constructor <init>(ZIILcom/google/android/libraries/places/internal/zzbom;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/android/libraries/places/internal/zzbmp;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/google/android/libraries/places/internal/zzbzc;->zza:Z

    .line 6
    const-string p1, "autoLoadBalancerFactory"

    .line 8
    invoke-static {p4, p1}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iput-object p4, p0, Lcom/google/android/libraries/places/internal/zzbzc;->zzb:Lcom/google/android/libraries/places/internal/zzbom;

    .line 13
    return-void
.end method


# virtual methods
.method public final zza(Ljava/util/Map;)Lcom/google/android/libraries/places/internal/zzbmk;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    :try_start_0
    iget-object v2, v1, Lcom/google/android/libraries/places/internal/zzbzc;->zzb:Lcom/google/android/libraries/places/internal/zzbom;

    .line 7
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbom;->zza(Ljava/util/Map;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 14
    move-object v9, v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbmk;->zzd()Lcom/google/android/libraries/places/internal/zzbng;

    .line 19
    move-result-object v4

    .line 20
    if-eqz v4, :cond_1

    .line 22
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbmk;->zzd()Lcom/google/android/libraries/places/internal/zzbng;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    goto/16 :goto_9

    .line 34
    :cond_1
    invoke-virtual {v2}, Lcom/google/android/libraries/places/internal/zzbmk;->zzc()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    move-object v9, v2

    .line 39
    :goto_0
    iget-boolean v2, v1, Lcom/google/android/libraries/places/internal/zzbzc;->zza:Z

    .line 41
    const/4 v5, 0x1

    .line 42
    if-eqz v2, :cond_2

    .line 44
    if-nez v0, :cond_3

    .line 46
    :cond_2
    :goto_1
    move-object v8, v3

    .line 47
    goto :goto_4

    .line 48
    :cond_3
    const-string v6, "retryThrottling"

    .line 50
    invoke-static {v0, v6}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 53
    move-result-object v6

    .line 54
    if-nez v6, :cond_4

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    const-string v7, "maxTokens"

    .line 59
    invoke-static {v6, v7}, Lcom/google/android/libraries/places/internal/zzbtu;->zze(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {v7}, Ljava/lang/Double;->floatValue()F

    .line 66
    move-result v7

    .line 67
    const-string v8, "tokenRatio"

    .line 69
    invoke-static {v6, v8}, Lcom/google/android/libraries/places/internal/zzbtu;->zze(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v6}, Ljava/lang/Double;->floatValue()F

    .line 76
    move-result v6

    .line 77
    const/4 v8, 0x0

    .line 78
    cmpl-float v10, v7, v8

    .line 80
    if-lez v10, :cond_5

    .line 82
    move v10, v5

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    const/4 v10, 0x0

    .line 85
    :goto_2
    const-string v11, "maxToken should be greater than zero"

    .line 87
    invoke-static {v10, v11}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 90
    cmpl-float v8, v6, v8

    .line 92
    if-lez v8, :cond_6

    .line 94
    move v8, v5

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    const/4 v8, 0x0

    .line 97
    :goto_3
    const-string v10, "tokenRatio should be greater than zero"

    .line 99
    invoke-static {v8, v10}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 102
    new-instance v8, Lcom/google/android/libraries/places/internal/zzbyv;

    .line 104
    invoke-direct {v8, v7, v6}, Lcom/google/android/libraries/places/internal/zzbyv;-><init>(FF)V

    .line 107
    :goto_4
    new-instance v6, Ljava/util/HashMap;

    .line 109
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 112
    new-instance v7, Ljava/util/HashMap;

    .line 114
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 117
    if-nez v0, :cond_7

    .line 119
    move-object v10, v3

    .line 120
    goto :goto_5

    .line 121
    :cond_7
    const-string v10, "healthCheckConfig"

    .line 123
    invoke-static {v0, v10}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 126
    move-result-object v10

    .line 127
    :goto_5
    const-string v11, "methodConfig"

    .line 129
    invoke-static {v0, v11}, Lcom/google/android/libraries/places/internal/zzbtu;->zzb(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;

    .line 132
    move-result-object v11

    .line 133
    if-nez v11, :cond_8

    .line 135
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbvs;

    .line 137
    const/4 v5, 0x0

    .line 138
    invoke-direct/range {v4 .. v10}, Lcom/google/android/libraries/places/internal/zzbvs;-><init>(Lcom/google/android/libraries/places/internal/zzbvq;Ljava/util/Map;Ljava/util/Map;Lcom/google/android/libraries/places/internal/zzbyv;Ljava/lang/Object;Ljava/util/Map;)V

    .line 141
    goto/16 :goto_8

    .line 143
    :cond_8
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 146
    move-result-object v11

    .line 147
    :cond_9
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    move-result v12

    .line 151
    if-eqz v12, :cond_d

    .line 153
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    move-result-object v12

    .line 157
    check-cast v12, Ljava/util/Map;

    .line 159
    new-instance v13, Lcom/google/android/libraries/places/internal/zzbvq;

    .line 161
    const/4 v14, 0x5

    .line 162
    invoke-direct {v13, v12, v2, v14, v14}, Lcom/google/android/libraries/places/internal/zzbvq;-><init>(Ljava/util/Map;ZII)V

    .line 165
    const-string v14, "name"

    .line 167
    invoke-static {v12, v14}, Lcom/google/android/libraries/places/internal/zzbtu;->zzb(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;

    .line 170
    move-result-object v12

    .line 171
    if-eqz v12, :cond_9

    .line 173
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 176
    move-result v14

    .line 177
    if-nez v14, :cond_9

    .line 179
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 182
    move-result-object v12

    .line 183
    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    move-result v14

    .line 187
    if-eqz v14, :cond_9

    .line 189
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    move-result-object v14

    .line 193
    check-cast v14, Ljava/util/Map;

    .line 195
    const-string v15, "service"

    .line 197
    invoke-static {v14, v15}, Lcom/google/android/libraries/places/internal/zzbtu;->zzg(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    move-result-object v15

    .line 201
    const-string v4, "method"

    .line 203
    invoke-static {v14, v4}, Lcom/google/android/libraries/places/internal/zzbtu;->zzg(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 206
    move-result-object v4

    .line 207
    invoke-static {v15}, Lcom/google/common/base/r0;->d(Ljava/lang/String;)Z

    .line 210
    move-result v14

    .line 211
    if-eqz v14, :cond_b

    .line 213
    invoke-static {v4}, Lcom/google/common/base/r0;->d(Ljava/lang/String;)Z

    .line 216
    move-result v14

    .line 217
    const-string v15, "missing service name for method %s"

    .line 219
    invoke-static {v14, v15, v4}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 222
    if-nez v3, :cond_a

    .line 224
    move v3, v5

    .line 225
    goto :goto_7

    .line 226
    :cond_a
    const/4 v3, 0x0

    .line 227
    :goto_7
    const-string v4, "Duplicate default method config in service config %s"

    .line 229
    invoke-static {v3, v4, v0}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 232
    move-object v3, v13

    .line 233
    goto :goto_6

    .line 234
    :cond_b
    invoke-static {v4}, Lcom/google/common/base/r0;->d(Ljava/lang/String;)Z

    .line 237
    move-result v14

    .line 238
    if-eqz v14, :cond_c

    .line 240
    invoke-virtual {v7, v15}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 243
    move-result v4

    .line 244
    xor-int/2addr v4, v5

    .line 245
    const-string v14, "Duplicate service %s"

    .line 247
    invoke-static {v4, v14, v15}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 250
    invoke-virtual {v7, v15, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    goto :goto_6

    .line 254
    :cond_c
    invoke-static {v15, v4}, Lcom/google/android/libraries/places/internal/zzbmf;->zzh(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 257
    move-result-object v4

    .line 258
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 261
    move-result v14

    .line 262
    xor-int/2addr v14, v5

    .line 263
    const-string v15, "Duplicate method name %s"

    .line 265
    invoke-static {v14, v15, v4}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 268
    invoke-virtual {v6, v4, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    goto :goto_6

    .line 272
    :cond_d
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbvs;

    .line 274
    move-object v5, v3

    .line 275
    invoke-direct/range {v4 .. v10}, Lcom/google/android/libraries/places/internal/zzbvs;-><init>(Lcom/google/android/libraries/places/internal/zzbvq;Ljava/util/Map;Ljava/util/Map;Lcom/google/android/libraries/places/internal/zzbyv;Ljava/lang/Object;Ljava/util/Map;)V

    .line 278
    :goto_8
    invoke-static {v4}, Lcom/google/android/libraries/places/internal/zzbmk;->zza(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 281
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 282
    return-object v0

    .line 283
    :goto_9
    sget-object v2, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 285
    const-string v3, "failed to parse service config"

    .line 287
    invoke-virtual {v2, v3}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v2, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 294
    move-result-object v0

    .line 295
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 298
    move-result-object v0

    .line 299
    return-object v0
.end method
