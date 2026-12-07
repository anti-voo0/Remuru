.class public final Lcom/google/android/libraries/places/internal/zzbom;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Lcom/google/android/libraries/places/internal/zzblp;

.field private final zzb:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/google/android/libraries/places/internal/zzblp;Ljava/lang/String;)V
    .locals 0
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string p2, "registry"

    .line 6
    invoke-static {p1, p2}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbom;->zza:Lcom/google/android/libraries/places/internal/zzblp;

    .line 11
    const-string p1, "pick_first"

    .line 13
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzbom;->zzb:Ljava/lang/String;

    .line 15
    return-void
.end method


# virtual methods
.method final zza(Ljava/util/Map;)Lcom/google/android/libraries/places/internal/zzbmk;
    .locals 11
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    const-string v2, "loadBalancingConfig"

    .line 11
    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    invoke-static {p1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzb(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    move-object p1, v0

    .line 27
    goto/16 :goto_4

    .line 29
    :cond_0
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const-string v2, "loadBalancingPolicy"

    .line 37
    invoke-static {p1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzg(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 43
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 45
    invoke-virtual {p1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 48
    move-result-object p1

    .line 49
    sget-object v2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 51
    invoke-static {p1, v2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    :cond_1
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 61
    move-result-object p1

    .line 62
    if-nez p1, :cond_3

    .line 64
    :cond_2
    move-object p1, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 68
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 71
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 74
    move-result-object p1

    .line 75
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_5

    .line 81
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Ljava/util/Map;

    .line 87
    const-string v3, "There are "

    .line 89
    const-string v4, " fields in a LoadBalancingConfig object. Exactly one is expected. Config="

    .line 91
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 94
    move-result v5

    .line 95
    const/4 v6, 0x1

    .line 96
    if-ne v5, v6, :cond_4

    .line 98
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 101
    move-result-object v3

    .line 102
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    move-result-object v3

    .line 110
    check-cast v3, Ljava/util/Map$Entry;

    .line 112
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Ljava/lang/String;

    .line 118
    new-instance v4, Lcom/google/android/libraries/places/internal/zzbzi;

    .line 120
    invoke-static {v2, v3}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 123
    move-result-object v2

    .line 124
    invoke-direct {v4, v3, v2}, Lcom/google/android/libraries/places/internal/zzbzi;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 127
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 133
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 136
    move-result v0

    .line 137
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    move-result-object v1

    .line 141
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 148
    move-result v2

    .line 149
    add-int/lit8 v2, v2, 0x53

    .line 151
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 154
    move-result v5

    .line 155
    add-int/2addr v2, v5

    .line 156
    new-instance v5, Ljava/lang/StringBuilder;

    .line 158
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 161
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    move-result-object v0

    .line 177
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 180
    throw p1

    .line 181
    :cond_5
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 184
    move-result-object p1

    .line 185
    :goto_2
    if-eqz p1, :cond_a

    .line 187
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_a

    .line 193
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbom;->zza:Lcom/google/android/libraries/places/internal/zzblp;

    .line 195
    const-string v1, "None of "

    .line 197
    const-string v2, " specified by Service Config are available."

    .line 199
    new-instance v8, Ljava/util/ArrayList;

    .line 201
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 204
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 207
    move-result-object p1

    .line 208
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    move-result v3

    .line 212
    if-eqz v3, :cond_9

    .line 214
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    move-result-object v3

    .line 218
    move-object v9, v3

    .line 219
    check-cast v9, Lcom/google/android/libraries/places/internal/zzbzi;

    .line 221
    invoke-virtual {v9}, Lcom/google/android/libraries/places/internal/zzbzi;->zza()Ljava/lang/String;

    .line 224
    move-result-object v3

    .line 225
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/internal/zzblp;->zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbln;

    .line 228
    move-result-object v10

    .line 229
    if-nez v10, :cond_6

    .line 231
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    goto :goto_3

    .line 235
    :cond_6
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 238
    move-result p1

    .line 239
    if-nez p1, :cond_7

    .line 241
    const-class p1, Lcom/google/android/libraries/places/internal/zzbzk;

    .line 243
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 246
    move-result-object p1

    .line 247
    invoke-static {p1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 250
    move-result-object v3

    .line 251
    sget-object v4, Ljava/util/logging/Level;->FINEST:Ljava/util/logging/Level;

    .line 253
    const-string v5, "io.grpc.internal.ServiceConfigUtil"

    .line 255
    const-string v6, "selectLbPolicyFromList"

    .line 257
    const-string v7, "{0} specified by Service Config are not available"

    .line 259
    invoke-virtual/range {v3 .. v8}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 262
    :cond_7
    invoke-virtual {v9}, Lcom/google/android/libraries/places/internal/zzbzi;->zzb()Ljava/util/Map;

    .line 265
    move-result-object p1

    .line 266
    invoke-virtual {v10, p1}, Lcom/google/android/libraries/places/internal/zzbln;->zze(Ljava/util/Map;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 269
    move-result-object p1

    .line 270
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmk;->zzd()Lcom/google/android/libraries/places/internal/zzbng;

    .line 273
    move-result-object v0

    .line 274
    if-nez v0, :cond_8

    .line 276
    new-instance v0, Lcom/google/android/libraries/places/internal/zzbzj;

    .line 278
    invoke-virtual {p1}, Lcom/google/android/libraries/places/internal/zzbmk;->zzc()Ljava/lang/Object;

    .line 281
    move-result-object p1

    .line 282
    invoke-direct {v0, v10, p1}, Lcom/google/android/libraries/places/internal/zzbzj;-><init>(Lcom/google/android/libraries/places/internal/zzbln;Ljava/lang/Object;)V

    .line 285
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbmk;->zza(Ljava/lang/Object;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 288
    move-result-object p1

    .line 289
    :cond_8
    return-object p1

    .line 290
    :cond_9
    sget-object p1, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 292
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 299
    move-result v3

    .line 300
    add-int/lit8 v3, v3, 0x33

    .line 302
    new-instance v4, Ljava/lang/StringBuilder;

    .line 304
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 307
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {p1, v0}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 323
    move-result-object p1

    .line 324
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 327
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 328
    return-object p1

    .line 329
    :goto_4
    sget-object v0, Lcom/google/android/libraries/places/internal/zzbng;->zzc:Lcom/google/android/libraries/places/internal/zzbng;

    .line 331
    const-string v1, "can\'t parse load balancer configuration"

    .line 333
    invoke-virtual {v0, v1}, Lcom/google/android/libraries/places/internal/zzbng;->zze(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 336
    move-result-object v0

    .line 337
    invoke-virtual {v0, p1}, Lcom/google/android/libraries/places/internal/zzbng;->zzd(Ljava/lang/Throwable;)Lcom/google/android/libraries/places/internal/zzbng;

    .line 340
    move-result-object p1

    .line 341
    invoke-static {p1}, Lcom/google/android/libraries/places/internal/zzbmk;->zzb(Lcom/google/android/libraries/places/internal/zzbng;)Lcom/google/android/libraries/places/internal/zzbmk;

    .line 344
    move-result-object p1

    .line 345
    return-object p1

    .line 346
    :cond_a
    return-object v0
.end method

.method final synthetic zzb(Ljava/lang/String;Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbln;
    .locals 3

    .prologue
    .line 1
    iget-object p2, p0, Lcom/google/android/libraries/places/internal/zzbom;->zza:Lcom/google/android/libraries/places/internal/zzblp;

    .line 3
    invoke-virtual {p2, p1}, Lcom/google/android/libraries/places/internal/zzblp;->zzb(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbln;

    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 9
    return-object p2

    .line 10
    :cond_0
    new-instance p2, Lcom/google/android/libraries/places/internal/zzbol;

    .line 12
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    move-result v0

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    add-int/lit8 v0, v0, 0x44

    .line 24
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 27
    const-string v0, "Trying to load \'"

    .line 29
    const-string v2, "\' because using default policy, but it\'s unavailable"

    .line 31
    invoke-static {v1, v0, p1, v2}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {p2, p1, v0}, Lcom/google/android/libraries/places/internal/zzbol;-><init>(Ljava/lang/String;[B)V

    .line 39
    throw p2
.end method

.method final synthetic zzc()Lcom/google/android/libraries/places/internal/zzblp;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbom;->zza:Lcom/google/android/libraries/places/internal/zzblp;

    .line 3
    return-object v0
.end method

.method final synthetic zzd()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbom;->zzb:Ljava/lang/String;

    .line 3
    return-object v0
.end method
