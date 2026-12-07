.class public final Lcom/google/android/libraries/places/internal/zzqz;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field private static final zza:Ljava/util/WeakHashMap;

.field private static final zzb:Ljava/util/WeakHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/WeakHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/libraries/places/internal/zzqz;->zza:Ljava/util/WeakHashMap;

    .line 8
    new-instance v0, Ljava/util/WeakHashMap;

    .line 10
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 13
    sput-object v0, Lcom/google/android/libraries/places/internal/zzqz;->zzb:Ljava/util/WeakHashMap;

    .line 15
    return-void
.end method

.method public static zza(Ljava/lang/Throwable;)V
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzqz;->zzb:Ljava/util/WeakHashMap;

    .line 3
    monitor-enter v0

    .line 4
    move-object v1, p0

    .line 5
    :goto_0
    if-eqz v1, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {v0, v1}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto/16 :goto_8

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const/4 v3, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v3, v2

    .line 27
    :goto_1
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v0, p0, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    if-eqz v1, :cond_2

    .line 37
    goto/16 :goto_6

    .line 39
    :cond_2
    sget-object v1, Lcom/google/android/libraries/places/internal/zzqz;->zza:Ljava/util/WeakHashMap;

    .line 41
    monitor-enter v1

    .line 42
    move-object v0, p0

    .line 43
    :goto_2
    if-eqz v0, :cond_3

    .line 45
    :try_start_1
    invoke-virtual {v1, v0}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_3

    .line 51
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 54
    move-result-object v0

    .line 55
    goto :goto_2

    .line 56
    :catchall_1
    move-exception p0

    .line 57
    goto/16 :goto_7

    .line 59
    :cond_3
    const/4 v3, 0x0

    .line 60
    if-nez v0, :cond_4

    .line 62
    monitor-exit v1

    .line 63
    move-object v5, v3

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    invoke-virtual {v1, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Lcom/google/android/libraries/places/internal/zzrv;

    .line 71
    invoke-virtual {v1, p0, v4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 75
    new-instance v5, Lcom/google/android/libraries/places/internal/zzsb;

    .line 77
    invoke-direct {v5, v0, v4}, Lcom/google/android/libraries/places/internal/zzsb;-><init>(Ljava/lang/Throwable;Lcom/google/android/libraries/places/internal/zzrv;)V

    .line 80
    :goto_3
    if-nez v5, :cond_7

    .line 82
    invoke-static {}, Lcom/google/android/libraries/places/internal/zzrd;->zzd()Lcom/google/android/libraries/places/internal/zzrp;

    .line 85
    move-result-object v0

    .line 86
    iget-object v0, v0, Lcom/google/android/libraries/places/internal/zzrp;->zzb:Lcom/google/android/libraries/places/internal/zzrr;

    .line 88
    if-eqz v0, :cond_7

    .line 90
    new-instance v4, Ljava/util/ArrayList;

    .line 92
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 95
    :goto_4
    if-eqz v0, :cond_5

    .line 97
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    move-object v0, v3

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    new-instance v0, Lcom/google/android/libraries/places/internal/zzqu;

    .line 104
    invoke-direct {v0}, Lcom/google/android/libraries/places/internal/zzqu;-><init>()V

    .line 107
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Lcom/google/android/libraries/places/internal/zzrr;

    .line 113
    invoke-interface {v3}, Lcom/google/android/libraries/places/internal/zzrr;->zzc()Ljava/util/UUID;

    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/internal/zzqu;->zzc(Ljava/util/UUID;)Lcom/google/android/libraries/places/internal/zzru;

    .line 120
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    move-result-object v2

    .line 124
    check-cast v2, Lcom/google/android/libraries/places/internal/zzrr;

    .line 126
    invoke-interface {v2}, Lcom/google/android/libraries/places/internal/zzrr;->zzi()J

    .line 129
    const-wide/16 v2, -0x1

    .line 131
    invoke-virtual {v0, v2, v3}, Lcom/google/android/libraries/places/internal/zzqu;->zzd(J)Lcom/google/android/libraries/places/internal/zzru;

    .line 134
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 137
    move-result v2

    .line 138
    invoke-static {v2}, Lcom/google/common/collect/k6;->t(I)Lcom/google/common/collect/k6$a;

    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 145
    move-result v3

    .line 146
    invoke-static {v3}, Lcom/google/common/collect/k6;->t(I)Lcom/google/common/collect/k6$a;

    .line 149
    move-result-object v3

    .line 150
    invoke-static {v4}, Lcom/google/common/collect/w7;->B(Ljava/util/List;)Ljava/util/List;

    .line 153
    move-result-object v4

    .line 154
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 157
    move-result-object v4

    .line 158
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_6

    .line 164
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lcom/google/android/libraries/places/internal/zzrr;

    .line 170
    invoke-interface {v5}, Lcom/google/android/libraries/places/internal/zzrr;->zze()Ljava/lang/String;

    .line 173
    move-result-object v6

    .line 174
    invoke-virtual {v3, v6}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 177
    invoke-interface {v5}, Lcom/google/android/libraries/places/internal/zzrr;->zzg()Lcom/google/android/libraries/places/internal/zzrk;

    .line 180
    move-result-object v5

    .line 181
    invoke-virtual {v2, v5}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 184
    goto :goto_5

    .line 185
    :cond_6
    monitor-enter v1

    .line 186
    :try_start_2
    invoke-virtual {v3}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v0, v3}, Lcom/google/android/libraries/places/internal/zzqu;->zza(Lcom/google/common/collect/k6;)Lcom/google/android/libraries/places/internal/zzru;

    .line 193
    invoke-virtual {v2}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v0, v2}, Lcom/google/android/libraries/places/internal/zzqu;->zzb(Lcom/google/common/collect/k6;)Lcom/google/android/libraries/places/internal/zzru;

    .line 200
    invoke-virtual {v0}, Lcom/google/android/libraries/places/internal/zzqu;->zze()Lcom/google/android/libraries/places/internal/zzrv;

    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v1, p0, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    monitor-exit v1

    .line 208
    return-void

    .line 209
    :catchall_2
    move-exception p0

    .line 210
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 211
    throw p0

    .line 212
    :cond_7
    :goto_6
    return-void

    .line 213
    :goto_7
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 214
    throw p0

    .line 215
    :goto_8
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 216
    throw p0
.end method
