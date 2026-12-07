.class final Lcom/google/android/libraries/places/internal/zzbvq;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field static final zza:Lcom/google/android/libraries/places/internal/zzbin;


# instance fields
.field final zzb:Ljava/lang/Long;

.field final zzc:Ljava/lang/Boolean;

.field final zzd:Ljava/lang/Integer;

.field final zze:Ljava/lang/Integer;

.field final zzf:Lcom/google/android/libraries/places/internal/zzbyx;

.field final zzg:Lcom/google/android/libraries/places/internal/zzbsr;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "io.grpc.internal.ManagedChannelServiceConfig.MethodInfo"

    .line 3
    invoke-static {v0}, Lcom/google/android/libraries/places/internal/zzbin;->zza(Ljava/lang/String;)Lcom/google/android/libraries/places/internal/zzbin;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/libraries/places/internal/zzbvq;->zza:Lcom/google/android/libraries/places/internal/zzbin;

    .line 9
    return-void
.end method

.method constructor <init>(Ljava/util/Map;ZII)V
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    const-string v2, "timeout"

    .line 10
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzh(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 13
    move-result-object v2

    .line 14
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zzb:Ljava/lang/Long;

    .line 16
    const-string v2, "waitForReady"

    .line 18
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzi(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;

    .line 21
    move-result-object v2

    .line 22
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zzc:Ljava/lang/Boolean;

    .line 24
    const-string v2, "maxResponseMessageBytes"

    .line 26
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzf(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 29
    move-result-object v2

    .line 30
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zzd:Ljava/lang/Integer;

    .line 32
    if-eqz v2, :cond_1

    .line 34
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result v5

    .line 38
    if-ltz v5, :cond_0

    .line 40
    const/4 v5, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v5, 0x0

    .line 43
    :goto_0
    const-string v6, "maxInboundMessageSize %s exceeds bounds"

    .line 45
    invoke-static {v5, v6, v2}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 48
    :cond_1
    const-string v2, "maxRequestMessageBytes"

    .line 50
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzf(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 53
    move-result-object v2

    .line 54
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zze:Ljava/lang/Integer;

    .line 56
    if-eqz v2, :cond_3

    .line 58
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 61
    move-result v5

    .line 62
    if-ltz v5, :cond_2

    .line 64
    const/4 v5, 0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v5, 0x0

    .line 67
    :goto_1
    const-string v6, "maxOutboundMessageSize %s exceeds bounds"

    .line 69
    invoke-static {v5, v6, v2}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 72
    :cond_3
    if-eqz p2, :cond_4

    .line 74
    const-string v5, "retryPolicy"

    .line 76
    invoke-static {v1, v5}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 79
    move-result-object v5

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    const/4 v5, 0x0

    .line 82
    :goto_2
    const/4 v6, 0x5

    .line 83
    const-string v7, "maxAttempts must be greater than 1: %s"

    .line 85
    const/4 v8, 0x2

    .line 86
    const-string v9, "maxAttempts cannot be empty"

    .line 88
    const-string v10, "maxAttempts"

    .line 90
    const-wide/16 v11, 0x0

    .line 92
    if-nez v5, :cond_5

    .line 94
    move-wide/from16 v25, v11

    .line 96
    const/4 v15, 0x0

    .line 97
    goto/16 :goto_a

    .line 99
    :cond_5
    invoke-static {v5, v10}, Lcom/google/android/libraries/places/internal/zzbtu;->zzf(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 102
    move-result-object v13

    .line 103
    invoke-static {v13, v9}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 109
    move-result v13

    .line 110
    if-lt v13, v8, :cond_6

    .line 112
    const/4 v14, 0x1

    .line 113
    goto :goto_3

    .line 114
    :cond_6
    const/4 v14, 0x0

    .line 115
    :goto_3
    invoke-static {v14, v7, v13}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 118
    invoke-static {v13, v6}, Ljava/lang/Math;->min(II)I

    .line 121
    move-result v16

    .line 122
    const-string v13, "initialBackoff"

    .line 124
    invoke-static {v5, v13}, Lcom/google/android/libraries/places/internal/zzbtu;->zzh(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 127
    move-result-object v13

    .line 128
    const-string v14, "initialBackoff cannot be empty"

    .line 130
    invoke-static {v13, v14}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    invoke-virtual {v13}, Ljava/lang/Long;->longValue()J

    .line 136
    move-result-wide v13

    .line 137
    cmp-long v15, v13, v11

    .line 139
    if-lez v15, :cond_7

    .line 141
    const/4 v15, 0x1

    .line 142
    goto :goto_4

    .line 143
    :cond_7
    const/4 v15, 0x0

    .line 144
    :goto_4
    const-string v2, "initialBackoffNanos must be greater than 0: %s"

    .line 146
    invoke-static {v15, v2, v13, v14}, Lcom/google/common/base/j0;->p(ZLjava/lang/String;J)V

    .line 149
    const-string v2, "maxBackoff"

    .line 151
    invoke-static {v5, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzh(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 154
    move-result-object v2

    .line 155
    const-string v15, "maxBackoff cannot be empty"

    .line 157
    invoke-static {v2, v15}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 163
    move-result-wide v3

    .line 164
    cmp-long v2, v3, v11

    .line 166
    if-lez v2, :cond_8

    .line 168
    const/4 v2, 0x1

    .line 169
    goto :goto_5

    .line 170
    :cond_8
    const/4 v2, 0x0

    .line 171
    :goto_5
    const-string v15, "maxBackoff must be greater than 0: %s"

    .line 173
    invoke-static {v2, v15, v3, v4}, Lcom/google/common/base/j0;->p(ZLjava/lang/String;J)V

    .line 176
    const-string v2, "backoffMultiplier"

    .line 178
    invoke-static {v5, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zze(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Double;

    .line 181
    move-result-object v2

    .line 182
    const-string v15, "backoffMultiplier cannot be empty"

    .line 184
    invoke-static {v2, v15}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 190
    move-result-wide v21

    .line 191
    const-wide/16 v17, 0x0

    .line 193
    cmpl-double v15, v21, v17

    .line 195
    if-lez v15, :cond_9

    .line 197
    const/4 v15, 0x1

    .line 198
    :goto_6
    move-wide/from16 v25, v11

    .line 200
    goto :goto_7

    .line 201
    :cond_9
    const/4 v15, 0x0

    .line 202
    goto :goto_6

    .line 203
    :goto_7
    const-string v11, "backoffMultiplier must be greater than 0: %s"

    .line 205
    invoke-static {v15, v11, v2}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 208
    const-string v2, "perAttemptRecvTimeout"

    .line 210
    invoke-static {v5, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzh(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 213
    move-result-object v2

    .line 214
    if-eqz v2, :cond_a

    .line 216
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 219
    move-result-wide v11

    .line 220
    cmp-long v11, v11, v25

    .line 222
    if-ltz v11, :cond_b

    .line 224
    :cond_a
    const/4 v11, 0x1

    .line 225
    goto :goto_8

    .line 226
    :cond_b
    const/4 v11, 0x0

    .line 227
    :goto_8
    const-string v12, "perAttemptRecvTimeout cannot be negative: %s"

    .line 229
    invoke-static {v11, v12, v2}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 232
    invoke-static {v5}, Lcom/google/android/libraries/places/internal/zzbzk;->zza(Ljava/util/Map;)Ljava/util/Set;

    .line 235
    move-result-object v24

    .line 236
    if-nez v2, :cond_c

    .line 238
    invoke-interface/range {v24 .. v24}, Ljava/util/Set;->isEmpty()Z

    .line 241
    move-result v5

    .line 242
    if-nez v5, :cond_d

    .line 244
    :cond_c
    const/4 v5, 0x1

    .line 245
    goto :goto_9

    .line 246
    :cond_d
    const/4 v5, 0x0

    .line 247
    :goto_9
    const-string v11, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout"

    .line 249
    invoke-static {v5, v11}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 252
    new-instance v15, Lcom/google/android/libraries/places/internal/zzbyx;

    .line 254
    move-object/from16 v23, v2

    .line 256
    move-wide/from16 v19, v3

    .line 258
    move-wide/from16 v17, v13

    .line 260
    invoke-direct/range {v15 .. v24}, Lcom/google/android/libraries/places/internal/zzbyx;-><init>(IJJDLjava/lang/Long;Ljava/util/Set;)V

    .line 263
    :goto_a
    iput-object v15, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zzf:Lcom/google/android/libraries/places/internal/zzbyx;

    .line 265
    if-eqz p2, :cond_e

    .line 267
    const-string v2, "hedgingPolicy"

    .line 269
    invoke-static {v1, v2}, Lcom/google/android/libraries/places/internal/zzbtu;->zzd(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;

    .line 272
    move-result-object v1

    .line 273
    goto :goto_b

    .line 274
    :cond_e
    const/4 v1, 0x0

    .line 275
    :goto_b
    if-nez v1, :cond_f

    .line 277
    const/4 v2, 0x0

    .line 278
    goto :goto_e

    .line 279
    :cond_f
    invoke-static {v1, v10}, Lcom/google/android/libraries/places/internal/zzbtu;->zzf(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;

    .line 282
    move-result-object v2

    .line 283
    invoke-static {v2, v9}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 289
    move-result v2

    .line 290
    if-lt v2, v8, :cond_10

    .line 292
    const/4 v3, 0x1

    .line 293
    goto :goto_c

    .line 294
    :cond_10
    const/4 v3, 0x0

    .line 295
    :goto_c
    invoke-static {v3, v7, v2}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 298
    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    .line 301
    move-result v2

    .line 302
    const-string v3, "hedgingDelay"

    .line 304
    invoke-static {v1, v3}, Lcom/google/android/libraries/places/internal/zzbtu;->zzh(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;

    .line 307
    move-result-object v3

    .line 308
    const-string v4, "hedgingDelay cannot be empty"

    .line 310
    invoke-static {v3, v4}, Lcom/google/common/base/j0;->F(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 316
    move-result-wide v3

    .line 317
    cmp-long v5, v3, v25

    .line 319
    if-ltz v5, :cond_11

    .line 321
    const/4 v5, 0x1

    .line 322
    goto :goto_d

    .line 323
    :cond_11
    const/4 v5, 0x0

    .line 324
    :goto_d
    const-string v6, "hedgingDelay must not be negative: %s"

    .line 326
    invoke-static {v5, v6, v3, v4}, Lcom/google/common/base/j0;->p(ZLjava/lang/String;J)V

    .line 329
    new-instance v5, Lcom/google/android/libraries/places/internal/zzbsr;

    .line 331
    invoke-static {v1}, Lcom/google/android/libraries/places/internal/zzbzk;->zzb(Ljava/util/Map;)Ljava/util/Set;

    .line 334
    move-result-object v1

    .line 335
    invoke-direct {v5, v2, v3, v4, v1}, Lcom/google/android/libraries/places/internal/zzbsr;-><init>(IJLjava/util/Set;)V

    .line 338
    move-object v2, v5

    .line 339
    :goto_e
    iput-object v2, v0, Lcom/google/android/libraries/places/internal/zzbvq;->zzg:Lcom/google/android/libraries/places/internal/zzbsr;

    .line 341
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/libraries/places/internal/zzbvq;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/google/android/libraries/places/internal/zzbvq;

    .line 9
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzb:Ljava/lang/Long;

    .line 11
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zzb:Ljava/lang/Long;

    .line 13
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzc:Ljava/lang/Boolean;

    .line 21
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zzc:Ljava/lang/Boolean;

    .line 23
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzd:Ljava/lang/Integer;

    .line 31
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zzd:Ljava/lang/Integer;

    .line 33
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 39
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zze:Ljava/lang/Integer;

    .line 41
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zze:Ljava/lang/Integer;

    .line 43
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzf:Lcom/google/android/libraries/places/internal/zzbyx;

    .line 51
    iget-object v2, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zzf:Lcom/google/android/libraries/places/internal/zzbyx;

    .line 53
    invoke-static {v0, v2}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 59
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzg:Lcom/google/android/libraries/places/internal/zzbsr;

    .line 61
    iget-object p1, p1, Lcom/google/android/libraries/places/internal/zzbvq;->zzg:Lcom/google/android/libraries/places/internal/zzbsr;

    .line 63
    invoke-static {v0, p1}, Lcom/google/common/base/d0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_1

    .line 69
    const/4 p1, 0x1

    .line 70
    return p1

    .line 71
    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzb:Ljava/lang/Long;

    .line 3
    iget-object v1, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzc:Ljava/lang/Boolean;

    .line 5
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzd:Ljava/lang/Integer;

    .line 7
    iget-object v3, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zze:Ljava/lang/Integer;

    .line 9
    iget-object v4, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzf:Lcom/google/android/libraries/places/internal/zzbyx;

    .line 11
    iget-object v5, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzg:Lcom/google/android/libraries/places/internal/zzbsr;

    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/b0;->c(Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "timeoutNanos"

    .line 7
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzb:Ljava/lang/Long;

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 12
    const-string v1, "waitForReady"

    .line 14
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzc:Ljava/lang/Boolean;

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 19
    const-string v1, "maxInboundMessageSize"

    .line 21
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzd:Ljava/lang/Integer;

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 26
    const-string v1, "maxOutboundMessageSize"

    .line 28
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zze:Ljava/lang/Integer;

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 33
    const-string v1, "retryPolicy"

    .line 35
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzf:Lcom/google/android/libraries/places/internal/zzbyx;

    .line 37
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 40
    const-string v1, "hedgingPolicy"

    .line 42
    iget-object v2, p0, Lcom/google/android/libraries/places/internal/zzbvq;->zzg:Lcom/google/android/libraries/places/internal/zzbsr;

    .line 44
    invoke-virtual {v0, v1, v2}, Lcom/google/common/base/b0$b;->f(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/common/base/b0$b;

    .line 47
    invoke-virtual {v0}, Lcom/google/common/base/b0$b;->toString()Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method
