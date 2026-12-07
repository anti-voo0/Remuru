.class final Lcom/google/android/gms/measurement/internal/zzgt;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@22.1.0"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Landroidx/annotation/n1;
.end annotation


# instance fields
.field private final zza:Ljava/net/URL;

.field private final zzb:[B

.field private final zzc:Lcom/google/android/gms/measurement/internal/zzgo;

.field private final zzd:Ljava/lang/String;

.field private final zze:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final synthetic zzf:Lcom/google/android/gms/measurement/internal/zzgp;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/measurement/internal/zzgp;Ljava/lang/String;Ljava/net/URL;[BLjava/util/Map;Lcom/google/android/gms/measurement/internal/zzgo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/net/URL;",
            "[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/google/android/gms/measurement/internal/zzgo;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p2}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotEmpty(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    invoke-static {p3}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    invoke-static {p6}, Lcom/google/android/gms/common/internal/Preconditions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iput-object p3, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zza:Ljava/net/URL;

    .line 17
    iput-object p4, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzb:[B

    .line 19
    iput-object p6, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzc:Lcom/google/android/gms/measurement/internal/zzgo;

    .line 21
    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 23
    iput-object p5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zze:Ljava/util/Map;

    .line 25
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .prologue
    .line 1
    const-string v1, "Error closing HTTP compressed POST connection output stream. appId"

    .line 3
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/zzgp;->zzr()V

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zza:Ljava/net/URL;

    .line 12
    invoke-static {}, Lcom/google/android/gms/internal/measurement/zzcv;->zza()Lcom/google/android/gms/internal/measurement/zzcv;

    .line 15
    move-result-object v4

    .line 16
    const-string v5, "client-measurement"

    .line 18
    invoke-virtual {v4, v0, v5}, Lcom/google/android/gms/internal/measurement/zzcv;->zza(Ljava/net/URL;Ljava/lang/String;)Ljava/net/URLConnection;

    .line 21
    move-result-object v0

    .line 22
    instance-of v4, v0, Ljava/net/HttpURLConnection;

    .line 24
    if-eqz v4, :cond_2

    .line 26
    move-object v4, v0

    .line 27
    check-cast v4, Ljava/net/HttpURLConnection;

    .line 29
    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    .line 32
    const v0, 0xea60

    .line 35
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 38
    const v0, 0xee48

    .line 41
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 44
    invoke-virtual {v4, v3}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->setDoInput(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 51
    :try_start_1
    iget-object v5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zze:Ljava/util/Map;

    .line 53
    if-eqz v5, :cond_0

    .line 55
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 62
    move-result-object v5

    .line 63
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_0

    .line 69
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    move-result-object v6

    .line 73
    check-cast v6, Ljava/util/Map$Entry;

    .line 75
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Ljava/lang/String;

    .line 81
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Ljava/lang/String;

    .line 87
    invoke-virtual {v4, v7, v6}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    goto :goto_0

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    move-object v6, v2

    .line 93
    :goto_1
    move-object v13, v6

    .line 94
    :goto_2
    move v10, v3

    .line 95
    :goto_3
    move-object v2, v0

    .line 96
    goto/16 :goto_7

    .line 98
    :catch_0
    move-exception v0

    .line 99
    move-object v8, v0

    .line 100
    move-object v10, v2

    .line 101
    :goto_4
    move v7, v3

    .line 102
    goto/16 :goto_9

    .line 104
    :cond_0
    iget-object v5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzb:[B

    .line 106
    if-eqz v5, :cond_1

    .line 108
    iget-object v5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 110
    invoke-virtual {v5}, Lcom/google/android/gms/measurement/internal/zzgp;->g_()Lcom/google/android/gms/measurement/internal/zzol;

    .line 113
    move-result-object v5

    .line 114
    iget-object v6, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzb:[B

    .line 116
    invoke-virtual {v5, v6}, Lcom/google/android/gms/measurement/internal/zzol;->zzb([B)[B

    .line 119
    move-result-object v5

    .line 120
    iget-object v6, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 122
    invoke-virtual {v6}, Lcom/google/android/gms/measurement/internal/zzgp;->zzj()Lcom/google/android/gms/measurement/internal/zzgi;

    .line 125
    move-result-object v6

    .line 126
    invoke-virtual {v6}, Lcom/google/android/gms/measurement/internal/zzgi;->zzp()Lcom/google/android/gms/measurement/internal/zzgk;

    .line 129
    move-result-object v6

    .line 130
    const-string v7, "Uploading data. size"

    .line 132
    array-length v8, v5

    .line 133
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v6, v7, v8}, Lcom/google/android/gms/measurement/internal/zzgk;->zza(Ljava/lang/String;Ljava/lang/Object;)V

    .line 140
    invoke-virtual {v4, v0}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 143
    const-string v0, "Content-Encoding"

    .line 145
    const-string v6, "gzip"

    .line 147
    invoke-virtual {v4, v0, v6}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    array-length v0, v5

    .line 151
    invoke-virtual {v4, v0}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 154
    invoke-virtual {v4}, Ljava/net/URLConnection;->connect()V

    .line 157
    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 160
    move-result-object v6
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 161
    :try_start_2
    invoke-virtual {v6, v5}, Ljava/io/OutputStream;->write([B)V

    .line 164
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 167
    goto :goto_5

    .line 168
    :catchall_1
    move-exception v0

    .line 169
    move-object v13, v2

    .line 170
    goto :goto_2

    .line 171
    :catch_1
    move-exception v0

    .line 172
    move-object v8, v0

    .line 173
    move-object v10, v2

    .line 174
    move v7, v3

    .line 175
    move-object v2, v6

    .line 176
    goto/16 :goto_9

    .line 178
    :cond_1
    :goto_5
    :try_start_3
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 181
    move-result v8
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 182
    :try_start_4
    invoke-virtual {v4}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 185
    move-result-object v11
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 186
    :try_start_5
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 188
    invoke-static {v0, v4}, Lcom/google/android/gms/measurement/internal/zzgp;->zza(Lcom/google/android/gms/measurement/internal/zzgp;Ljava/net/HttpURLConnection;)[B

    .line 191
    move-result-object v10
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 192
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 195
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 197
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/zzgp;->zzl()Lcom/google/android/gms/measurement/internal/zzhp;

    .line 200
    move-result-object v0

    .line 201
    new-instance v5, Lcom/google/android/gms/measurement/internal/zzgr;

    .line 203
    iget-object v6, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 205
    iget-object v7, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzc:Lcom/google/android/gms/measurement/internal/zzgo;

    .line 207
    const/4 v9, 0x0

    .line 208
    const/4 v12, 0x0

    .line 209
    invoke-direct/range {v5 .. v12}, Lcom/google/android/gms/measurement/internal/zzgr;-><init>(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/zzgo;ILjava/lang/Throwable;[BLjava/util/Map;Lcom/google/android/gms/measurement/internal/zzgq;)V

    .line 212
    invoke-virtual {v0, v5}, Lcom/google/android/gms/measurement/internal/zzhp;->zzb(Ljava/lang/Runnable;)V

    .line 215
    return-void

    .line 216
    :catchall_2
    move-exception v0

    .line 217
    move-object v6, v2

    .line 218
    move v10, v8

    .line 219
    move-object v13, v11

    .line 220
    goto :goto_3

    .line 221
    :catch_2
    move-exception v0

    .line 222
    move v7, v8

    .line 223
    move-object v10, v11

    .line 224
    :goto_6
    move-object v8, v0

    .line 225
    goto :goto_9

    .line 226
    :catchall_3
    move-exception v0

    .line 227
    move-object v6, v2

    .line 228
    move-object v13, v6

    .line 229
    move v10, v8

    .line 230
    goto/16 :goto_3

    .line 232
    :catch_3
    move-exception v0

    .line 233
    move-object v10, v2

    .line 234
    move v7, v8

    .line 235
    goto :goto_6

    .line 236
    :catchall_4
    move-exception v0

    .line 237
    move-object v4, v2

    .line 238
    move-object v6, v4

    .line 239
    goto/16 :goto_1

    .line 241
    :catch_4
    move-exception v0

    .line 242
    move-object v8, v0

    .line 243
    move-object v4, v2

    .line 244
    move-object v10, v4

    .line 245
    goto/16 :goto_4

    .line 247
    :cond_2
    :try_start_6
    new-instance v0, Ljava/io/IOException;

    .line 249
    const-string v4, "Failed to obtain HTTP connection"

    .line 251
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 254
    throw v0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 255
    :goto_7
    if-eqz v6, :cond_3

    .line 257
    :try_start_7
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_5

    .line 260
    goto :goto_8

    .line 261
    :catch_5
    move-exception v0

    .line 262
    iget-object v3, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 264
    invoke-virtual {v3}, Lcom/google/android/gms/measurement/internal/zzgp;->zzj()Lcom/google/android/gms/measurement/internal/zzgi;

    .line 267
    move-result-object v3

    .line 268
    invoke-virtual {v3}, Lcom/google/android/gms/measurement/internal/zzgi;->zzg()Lcom/google/android/gms/measurement/internal/zzgk;

    .line 271
    move-result-object v3

    .line 272
    iget-object v5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 274
    invoke-static {v5}, Lcom/google/android/gms/measurement/internal/zzgi;->zza(Ljava/lang/String;)Ljava/lang/Object;

    .line 277
    move-result-object v5

    .line 278
    invoke-virtual {v3, v1, v5, v0}, Lcom/google/android/gms/measurement/internal/zzgk;->zza(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    :cond_3
    :goto_8
    if-eqz v4, :cond_4

    .line 283
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 286
    :cond_4
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 288
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/zzgp;->zzl()Lcom/google/android/gms/measurement/internal/zzhp;

    .line 291
    move-result-object v0

    .line 292
    new-instance v7, Lcom/google/android/gms/measurement/internal/zzgr;

    .line 294
    iget-object v8, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 296
    iget-object v9, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzc:Lcom/google/android/gms/measurement/internal/zzgo;

    .line 298
    const/4 v12, 0x0

    .line 299
    const/4 v14, 0x0

    .line 300
    const/4 v11, 0x0

    .line 301
    invoke-direct/range {v7 .. v14}, Lcom/google/android/gms/measurement/internal/zzgr;-><init>(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/zzgo;ILjava/lang/Throwable;[BLjava/util/Map;Lcom/google/android/gms/measurement/internal/zzgq;)V

    .line 304
    invoke-virtual {v0, v7}, Lcom/google/android/gms/measurement/internal/zzhp;->zzb(Ljava/lang/Runnable;)V

    .line 307
    throw v2

    .line 308
    :goto_9
    if-eqz v2, :cond_5

    .line 310
    :try_start_8
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6

    .line 313
    goto :goto_a

    .line 314
    :catch_6
    move-exception v0

    .line 315
    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 317
    invoke-virtual {v2}, Lcom/google/android/gms/measurement/internal/zzgp;->zzj()Lcom/google/android/gms/measurement/internal/zzgi;

    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {v2}, Lcom/google/android/gms/measurement/internal/zzgi;->zzg()Lcom/google/android/gms/measurement/internal/zzgk;

    .line 324
    move-result-object v2

    .line 325
    iget-object v3, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 327
    invoke-static {v3}, Lcom/google/android/gms/measurement/internal/zzgi;->zza(Ljava/lang/String;)Ljava/lang/Object;

    .line 330
    move-result-object v3

    .line 331
    invoke-virtual {v2, v1, v3, v0}, Lcom/google/android/gms/measurement/internal/zzgk;->zza(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 334
    :cond_5
    :goto_a
    if-eqz v4, :cond_6

    .line 336
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 339
    :cond_6
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzf:Lcom/google/android/gms/measurement/internal/zzgp;

    .line 341
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/zzgp;->zzl()Lcom/google/android/gms/measurement/internal/zzhp;

    .line 344
    move-result-object v0

    .line 345
    new-instance v4, Lcom/google/android/gms/measurement/internal/zzgr;

    .line 347
    iget-object v5, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzd:Ljava/lang/String;

    .line 349
    iget-object v6, p0, Lcom/google/android/gms/measurement/internal/zzgt;->zzc:Lcom/google/android/gms/measurement/internal/zzgo;

    .line 351
    const/4 v9, 0x0

    .line 352
    const/4 v11, 0x0

    .line 353
    invoke-direct/range {v4 .. v11}, Lcom/google/android/gms/measurement/internal/zzgr;-><init>(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/zzgo;ILjava/lang/Throwable;[BLjava/util/Map;Lcom/google/android/gms/measurement/internal/zzgq;)V

    .line 356
    invoke-virtual {v0, v4}, Lcom/google/android/gms/measurement/internal/zzhp;->zzb(Ljava/lang/Runnable;)V

    .line 359
    return-void
.end method
